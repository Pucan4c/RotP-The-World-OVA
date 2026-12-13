#!/usr/bin/env python3
"""Makes animation files usable in Blockbench projects from the regular The World clips.

Two files come out:
  * the_world_for_bbmodel.animation.json - the clips for the regular The World project,
    the limb bones renamed to the ones that project uses;
  * otw_twclips.animation.json           - the same clips for the OVA project, with the
    clip names the mod asks for and the OVA finisher kept.

The service bones that only exist in the game (leftArmXRot and friends) are not part of
either Blockbench model. Their tracks are all zero apart from one head pitch coupling in
the barrage, so the tracks are dropped and the limbs keep their own keys.

Usage: make_tw_animation_json.py <the_world.animation.json> [the_world.bbmodel]
"""
import json
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = Path(sys.argv[1])
TW_MODEL = Path(sys.argv[2]) if len(sys.argv) > 2 else None
OVA_MODEL = ROOT / 'blockbench/the_world_ova.bbmodel'
OVA_ANIMS = ROOT / 'blockbench/otw.animation.json'
OUT_DIR = ROOT / 'blockbench'

# bones as the animation files name them -> bones as the regular The World project has them
TW_BONES = {
    'leftArm': 'leftArmBone', 'rightArm': 'rightArmBone',
    'leftLeg': 'leftLegBone', 'rightLeg': 'rightLegBone',
}
SERVICE_BONES = {'leftArmXRot', 'rightArmXRot', 'leftLegXRot', 'rightLegXRot'}
# what Blockbench shows in its keyframe menu; everything else falls back to linear
EASINGS = {
    'linear', 'step', 'catmullrom',
    'easeInSine', 'easeOutSine', 'easeInOutSine',
    'easeInQuad', 'easeOutQuad', 'easeInOutQuad',
    'easeInCubic', 'easeOutCubic', 'easeInOutCubic',
    'easeInQuart', 'easeOutQuart', 'easeInOutQuart',
    'easeInQuint', 'easeOutQuint', 'easeInOutQuint',
}
# Blockbench mirrors X for positions and X/Y for rotations when it reads the file
MIRROR = {'rotation': (0, 1), 'position': (0,)}
# clip name in the traffic file -> pose the OVA mod asks for (digits are merged by the game)
OVA_CLIPS = {'kick': 'kickBarrage'}


def model_bones(path):
    data = json.loads(Path(path).read_text())
    names = set()

    def walk(node):
        if isinstance(node, str):
            return
        names.add(node['name'])
        for child in node.get('children', []):
            walk(child)

    for node in data.get('outliner', []):
        walk(node)
    return names, data


def keyframes(channel, block):
    """Animation file values -> Blockbench data points.

    The file stores either a single {"vector": [...]} or a map of time -> {"vector": [...]};
    Blockbench only reads a plain [x, y, z], so the values have to be unwrapped and the
    axes it mirrors have to be flipped back.
    """
    points = []
    if isinstance(block, dict) and 'vector' in block:
        entries = [(0.0, block)]
    elif isinstance(block, dict):
        entries = sorted((float(t), v) for t, v in block.items())
    else:
        entries = [(0.0, block)]
    for time, value in entries:
        vec = value.get('vector') if isinstance(value, dict) else value
        if not isinstance(vec, list) or len(vec) < 3:
            continue
        vec = list(vec)
        for axis in MIRROR.get(channel, ()):
            value_num = vec[axis]
            if isinstance(value_num, (int, float)):
                vec[axis] = -value_num
        easing = value.get('easing', 'linear') if isinstance(value, dict) else 'linear'
        points.append({'time': time, 'vec': vec, 'easing': easing})
    return points


def convert(src, bone_map, clip_map, bones, label):
    out = {'format_version': src.get('format_version', '1.8.0'), 'animations': {}}
    missing = set()
    for clip_name, clip in src['animations'].items():
        new_clip = {k: v for k, v in clip.items() if k != 'bones'}
        tracks = {}
        for bone_name, track in clip.get('bones', {}).items():
            if bone_name in SERVICE_BONES:
                continue
            target = bone_map.get(bone_name, bone_name)
            if bones and target not in bones:
                missing.add(target)
            converted = {}
            for channel, block in track.items():
                points = keyframes(channel, block)
                if not points:
                    continue
                converted[channel] = {
                    str(point['time']): {
                        'vector': point['vec'],
                        'easing': point['easing'] if point['easing'] in EASINGS else 'linear',
                    }
                    for point in points
                }
            if converted:
                tracks[target] = converted
        new_clip['bones'] = tracks
        out['animations'][clip_map.get(clip_name, clip_name)] = new_clip
    print(f'{label}: {len(out["animations"])} clips, '
          f'bones missing in the model: {sorted(missing) if missing else "none"}')
    return out


def main():
    src = json.loads(SRC.read_text())

    tw_bones = None
    if TW_MODEL:
        tw_bones, _ = model_bones(TW_MODEL)
    tw = convert(src, TW_BONES, {}, tw_bones, 'regular The World')
    (OUT_DIR / 'the_world_for_bbmodel.animation.json').write_text(json.dumps(tw, indent=2))

    ova_bones, _ = model_bones(OVA_MODEL)
    ova = convert(src, {}, OVA_CLIPS, ova_bones, 'OVA')
    # the somersault finisher only exists in the OVA mod, keep it next to the imported clips
    own = json.loads(OVA_ANIMS.read_text())['animations']
    for clip_name in ('finisherPunch',):
        if clip_name in own:
            ova['animations'][clip_name] = own[clip_name]
    (OUT_DIR / 'otw_twclips.animation.json').write_text(json.dumps(ova, indent=2))


if __name__ == '__main__':
    main()
