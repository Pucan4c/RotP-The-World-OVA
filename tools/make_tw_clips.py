#!/usr/bin/env python3
"""Builds the regular The World clips in the same shape the OVA pics project uses.

Two outputs are made from one game clip file:
  * an animation file, which Blockbench takes in through Import Animation;
  * a whole project with the clips already inside, the way
    "the world gecko anims.bbmodel" has them.

Bone names are matched against the project they are meant for, so the clips work both
for the model whose limbs are called leftArm/leftLeg and for the one that uses
leftArmBone/leftLegBone. Bones the clip file has and the model has too are kept as they
are, including the service *XRot ones.

Usage:
  make_tw_clips.py <the_world.animation.json> <model.bbmodel> <out.animation.json> [out.bbmodel]
"""
import json
import sys
import uuid
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = Path(sys.argv[1])
MODEL = Path(sys.argv[2])
OUT_JSON = Path(sys.argv[3])
OUT_PROJECT = Path(sys.argv[4]) if len(sys.argv) > 4 else None
TEMPLATE = ROOT / 'blockbench/the_world_ova.bbmodel'
REFERENCE = ROOT / 'blockbench/reference_the_world_anims.bbmodel'
OVA_ONLY = ('finisherPunch', 'timeStop')

# the game asks for these names when the limb bones are spelled the other way round
BONE_ALIASES = {'leftArm': 'leftArmBone', 'rightArm': 'rightArmBone',
                'leftLeg': 'leftLegBone', 'rightLeg': 'rightLegBone'}
BONE_ALIASES.update({v: k for k, v in list(BONE_ALIASES.items())})
LOOPS = {'idle': 'loop', 'kick': 'once'}
TIMELINE = {
    'attack1': 'phase = WINDUP;', 'attack2': 'phase = WINDUP;',
    'armsOnly_attack1': 'phase = WINDUP;', 'armsOnly_attack2': 'phase = WINDUP;',
    'heavyPunch': 'phase = WINDUP;', 'kick': 'phase = WINDUP;',
    'timeBreaker': 'phase = WINDUP;',
    'barrage': 'barrage = TWO_HANDED;\nphase = PERFORM;\nphase.loopBack = 0;',
}
MIRROR = {'rotation': (0, 1), 'position': (0,)}


def new_uuid():
    return str(uuid.uuid4())


def model_groups(data):
    groups = {}

    def walk(node):
        if isinstance(node, str):
            return
        groups.setdefault(node['name'], node)
        for child in node.get('children', []):
            walk(child)

    for node in data.get('outliner', []):
        walk(node)
    return groups


def resolve(bone, groups):
    """Bone name as the clip file writes it -> bone name as the project has it."""
    if bone in groups:
        return bone
    alias = BONE_ALIASES.get(bone)
    return alias if alias in groups else bone


def entries(block):
    if isinstance(block, dict) and 'vector' in block:
        return [(0.0, block)]
    return sorted((float(t), v) for t, v in block.items())


def number(value):
    if isinstance(value, (int, float)):
        text = ('%f' % value).rstrip('0').rstrip('.')
        return text if text not in ('', '-0') else '0'
    return value


def mirrored(vec, channel):
    """Blockbench flips these axes when it reads an animation file."""
    out = list(vec)
    for axis in MIRROR.get(channel, ()):
        if isinstance(out[axis], (int, float)):
            out[axis] = -out[axis]
    return out


def build_json(src, groups):
    out = {'format_version': src.get('format_version', '1.8.0'), 'animations': {}}
    unplaced = set()
    for clip_name, clip in src['animations'].items():
        new_clip = {k: v for k, v in clip.items() if k != 'bones'}
        tracks = {}
        for bone_name, track in clip.get('bones', {}).items():
            target = resolve(bone_name, groups)
            if target not in groups:
                unplaced.add(target)
                continue
            converted = {}
            for channel in ('rotation', 'position'):
                block = track.get(channel)
                if not block:
                    continue
                converted[channel] = {
                    str(time): {'vector': mirrored(value['vector'], channel),
                                'easing': value.get('easing', 'linear')}
                    for time, value in entries(block)
                }
            if converted:
                tracks[target] = converted
        new_clip['bones'] = tracks
        out['animations'][clip_name] = new_clip
    return out, unplaced


def add_service_groups(project, groups):
    """Wraps each limb the way the game does: limbXRot -> limb.

    The game poses limbs through a service bone, and the clips drive it, so the project
    needs the same bone for the poses to land. In the game it sits above the limb and
    inherits its rotation, which is a parent group here.
    """
    limbs = {'leftArm': ('leftArmXRot', 'upperPart'), 'rightArm': ('rightArmXRot', 'upperPart'),
             'leftLeg': ('leftLegXRot', 'body'), 'rightLeg': ('rightLegXRot', 'body')}

    def find(node, name):
        if isinstance(node, str):
            return None
        if node.get('name') == name:
            return node
        for child in node.get('children', []):
            hit = find(child, name)
            if hit:
                return hit
        return None

    def rebuild(node):
        """Puts the service group between a limb and its parent."""
        if isinstance(node, str):
            return node
        children = node.get('children', [])
        rebuilt = []
        for child in children:
            if isinstance(child, dict) and child.get('name') in limbs:
                service, _ = limbs[child['name']]
                if service not in groups:
                    service_node = {
                        'name': service, 'origin': list(child.get('origin', [0, 0, 0])),
                        'color': 0, 'uuid': new_uuid(), 'export': True, 'mirror_uv': False,
                        'isOpen': True, 'locked': False, 'visibility': True, 'autouv': 0,
                        'selected': False, 'children': [child],
                    }
                    groups[service] = service_node
                    rebuilt.append(service_node)
                    continue
            rebuilt.append(rebuild(child) if isinstance(child, dict) else child)
        node['children'] = rebuilt
        return node

    for name, (service, _) in limbs.items():
        for root in project['outliner']:
            find(root, name)
    for root in project['outliner']:
        rebuild(root)


def build_project(src, project, groups):
    root = next((n for n in project['outliner'] if n.get('name') == 'root'), None)
    animations = []
    unplaced = set()
    for clip_name, clip in src['animations'].items():
        anim = {
            'uuid': new_uuid(), 'name': clip_name, 'loop': LOOPS.get(clip_name, 'hold'),
            'override': False, 'length': clip.get('animation_length'), 'snapping': 10,
            'selected': False, 'saved': True, 'path': str(SRC),
            'anim_time_update': '', 'blend_weight': '', 'start_delay': '',
            'loop_delay': '', 'animators': {},
        }
        for bone_name, track in clip.get('bones', {}).items():
            target = resolve(bone_name, groups)
            group = groups.get(target)
            if not group:
                unplaced.add(target)
                continue
            keyframes = []
            for channel in ('rotation', 'position'):
                block = track.get(channel)
                if not block:
                    continue
                for time, value in entries(block):
                    vec = value['vector']
                    keyframes.append({
                        'channel': channel,
                        'data_points': [{'x': number(vec[0]), 'y': number(vec[1]), 'z': number(vec[2])}],
                        'uuid': new_uuid(), 'time': time, 'color': -1,
                        'interpolation': value.get('easing', 'linear'), 'easing': 'linear',
                    })
            if keyframes:
                anim['animators'][group['uuid']] = {
                    'name': target, 'type': 'bone', 'keyframes': keyframes,
                }
        if clip_name in TIMELINE:
            anim['animators'][new_uuid()] = {
                'name': 'Effects', 'type': 'effect',
                'keyframes': [{
                    'channel': 'timeline',
                    'data_points': [{'script': TIMELINE[clip_name]}],
                    'uuid': new_uuid(), 'time': 0, 'color': -1, 'interpolation': 'linear',
                }],
            }
        animations.append(anim)
    project['animations'] = animations
    # the head tracks are driven by these two, the reference project declares them too
    placeholders = 'query.head_x_rotation=0\nquery.head_y_rotation=0'
    project['variable_placeholders'] = placeholders
    project['animation_variable_placeholders'] = placeholders

    # root is the pivot the clips turn; the template may not have it yet
    if root is None:
        pivot_uuid = new_uuid()
        project['elements'].append({
            'name': 'root', 'box_uv': False, 'rescale': False, 'locked': False,
            'light_emission': 0, 'render_order': 'default', 'allow_mirror_modeling': True,
            'from': [-1, -1, -1], 'to': [-1, -1, -1], 'autouv': 0, 'color': 0,
            'origin': [0, 0, 0], 'faces': {}, 'type': 'cube', 'uuid': pivot_uuid,
        })
        project['outliner'].insert(0, {
            'name': 'root', 'origin': [0, 0, 0], 'color': 0, 'uuid': pivot_uuid,
            'export': True, 'mirror_uv': False, 'isOpen': True, 'locked': False,
            'visibility': True, 'autouv': 0, 'selected': False, 'children': [],
        })
    return unplaced


def main():
    src = json.loads(SRC.read_text())
    model = json.loads(MODEL.read_text())
    groups = model_groups(model)

    clips, unplaced_json = build_json(src, groups)
    OUT_JSON.write_text(json.dumps(clips, indent=2))
    print(f'{OUT_JSON.name}: {len(clips["animations"])} clips; '
          f'bones the model does not have: {sorted(unplaced_json) or "none"}')

    if OUT_PROJECT:
        project = json.loads(TEMPLATE.read_text())
        add_service_groups(project, groups)
        own = {a['name']: a for a in project.get('animations', [])}
        unplaced = build_project(src, project, groups)
        kept = []
        for name in OVA_ONLY:
            if name in own and name not in {a['name'] for a in project['animations']}:
                project['animations'].append(own[name])
                kept.append(name)
        OUT_PROJECT.write_text(json.dumps(project, indent=1))
        print(f'{OUT_PROJECT.name}: {len(project["animations"])} clips, '
              f'{len(project["elements"])} elements, kept {kept}; '
              f'bones the model does not have: {sorted(unplaced) or "none"}')

    # what the project the clips are modelled on does, for a like for like check
    if REFERENCE.exists():
        ref = json.loads(REFERENCE.read_text())
        ref_types = {v['type'] for a in ref['animations'] for v in a['animators'].values()}
        print(f'reference project: {len(ref["animations"])} clips, animator types {sorted(ref_types)}')


if __name__ == '__main__':
    main()
