#!/usr/bin/env python3
"""Builds blockbench/the_world_ova.bbmodel from OTWModel.java.

Groups = ModelRenderer bones, elements = addBox / MeshModelBox geometry in absolute
coordinates, the Minecraft model space is converted to the Blockbench one.
"""
import base64
import json
import math
import re
import sys
import uuid
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = Path(sys.argv[1]) if len(sys.argv) > 1 else ROOT / 'src/main/java/com/pucan4c/rotp_otw/client/render/OTWModel.java'
OUT = Path(sys.argv[2]) if len(sys.argv) > 2 else ROOT / 'blockbench/the_world_ova.bbmodel'
TEXTURE = sys.argv[3] if len(sys.argv) > 3 else 'the_world_ova.png'
ANIMATIONS = sys.argv[4] if len(sys.argv) > 4 else str(ROOT / 'blockbench/otw.animation.json')
PNG = ROOT / 'src/main/resources/assets/rotp_otw/textures/entity/stand/the_world_ova.png'

java = SRC.read_text().replace('\t', '    ')
# feet of a living entity sit at y = 24 in the model space
GROUND = 24.0


def fnum(text):
    return float(text.rstrip('Ff'))


def uid():
    return str(uuid.uuid4())


def rnd(values):
    return [round(v, 5) for v in values]


PART_RE = re.compile(r'^\s{8}(\w+) = (?:convertLimb\()?new (?:XRotation)?ModelRenderer\(this\)\)?;$')
POS_RE = re.compile(r'^\s{8}(\w+)\.setPos\(([-\d.F]+), ([-\d.F]+), ([-\d.F]+)\);$')
ROT_RE = re.compile(r'^\s{8}setRotationAngle\((\w+), ([-\d.F]+), ([-\d.F]+), ([-\d.F]+)\);$')
CHILD_RE = re.compile(r'^\s{8}(\w+)\.addChild\((\w+)\);$')
BOX_RE = re.compile(
    r'^\s{8}(\w+)\.texOffs\(\s*([-\d.]+),\s*([-\d.]+)\)\s*\.addBox\(\s*([-\d.F]+),\s*([-\d.F]+),\s*([-\d.F]+),\s*'
    r'([-\d.F]+),\s*([-\d.F]+),\s*([-\d.F]+),\s*([-\d.F]+),\s*(true|false)\);$')
VERTEX_RE = re.compile(r'\.withVertex\(([^)]*)\)')
ADDCUBE_RE = re.compile(r'^\s{8}\.buildCube\(\)\.addCube\((\w+)\);$')

# ------------------------------------------------------------------ 1. bones
parts = {}
order = []
current = None
for raw in java.splitlines():
    m = PART_RE.match(raw)
    if m:
        current = m.group(1)
        parts[current] = {'name': current, 'pivot': [0.0, 0.0, 0.0], 'rot': [0.0, 0.0, 0.0],
                          'children': [], 'boxes': [], 'meshes': []}
        order.append(current)
        continue
    m = POS_RE.match(raw)
    if m and m.group(1) in parts:
        parts[m.group(1)]['pivot'] = [fnum(m.group(i)) for i in (2, 3, 4)]
        continue
    m = ROT_RE.match(raw)
    if m and m.group(1) in parts:
        parts[m.group(1)]['rot'] = [math.degrees(fnum(m.group(i))) for i in (2, 3, 4)]
        continue
    m = CHILD_RE.match(raw)
    if m and m.group(1) in parts:
        parts[m.group(1)]['children'].append(m.group(2))

# ------------------------------------------------------------------ 2. boxes
for raw in java.splitlines():
    m = BOX_RE.match(raw)
    if not m:
        continue
    name = m.group(1) if m.group(1) in parts else current
    if name not in parts:
        continue
    parts[name]['boxes'].append({
        'uv': (fnum(m.group(2)), fnum(m.group(3))),
        'x': fnum(m.group(4)), 'y': fnum(m.group(5)), 'z': fnum(m.group(6)),
        'size': (fnum(m.group(7)), fnum(m.group(8)), fnum(m.group(9))),
        'inflate': fnum(m.group(10)), 'mirror': m.group(11) == 'true',
    })

# ------------------------------------------------------------------ 3. meshes
lines = java.splitlines()
i = 0
while i < len(lines):
    if lines[i].strip() == 'new MeshModelBox.Builder(true, this)':
        faces = []
        j = i + 1
        while j < len(lines) and not ADDCUBE_RE.match(lines[j]):
            if '.startFace' in lines[j]:
                faces.append([])
            for chunk in VERTEX_RE.findall(lines[j]):
                values = [fnum(part) for part in chunk.split(',') if part.strip()]
                if faces and len(values) >= 3:
                    faces[-1].append(tuple(values))
            j += 1
        if j < len(lines):
            target = ADDCUBE_RE.match(lines[j]).group(1)
            if target in parts and faces:
                parts[target]['meshes'].append(faces)
            i = j
    i += 1

# ------------------------------------------------------------------ 4. world positions
children_of = {n: [] for n in parts}
for name, part in parts.items():
    for child in part['children']:
        if child in parts:
            children_of[name].append(child)
child_set = {c for cs in children_of.values() for c in cs}
roots = [n for n in order if n not in child_set]

abs_pivot = {}


def walk(name, parent_mc):
    px, py, pz = parts[name]['pivot']
    mc = [parent_mc[0] + px, parent_mc[1] + py, parent_mc[2] + pz]
    abs_pivot[name] = mc
    for child in children_of[name]:
        walk(child, mc)


for name in roots:
    walk(name, [0.0, 0.0, 0.0])


def to_bb(point):
    """Model space (y down, feet at 24) -> Blockbench (y up, feet at 0)."""
    return [-point[0], GROUND - point[1], point[2]]


def pivot_bb(name):
    return to_bb(abs_pivot[name])


# ------------------------------------------------------------------ 5. texture size
tex_w, tex_h = 128, 128
m = re.search(r'texWidth = (\d+);', java)
if m:
    tex_w = int(m.group(1))
m = re.search(r'texHeight = (\d+);', java)
if m:
    tex_h = int(m.group(1))

# ------------------------------------------------------------------ 6. elements
elements = []
owner = {}


def box_faces(size, uv_offset, mirror):
    """The Minecraft box UV layout in whole pixels, stretched onto each face."""
    dx, dy, dz = size
    u, v = uv_offset
    ix, iy, iz = math.ceil(dx - 1e-4), math.ceil(dy - 1e-4), math.ceil(dz - 1e-4)
    boxes = {
        'east': ((0, iz), (iz, iy)),
        'west': ((iz + ix, iz), (iz, iy)),
        'up': ((iz + ix, iz), (-ix, -iz)),
        'down': ((iz + 2 * ix, 0), (-ix, iz)),
        'south': ((2 * iz + ix, iz), (ix, iy)),
        'north': ((iz, iz), (ix, iy)),
    }
    if mirror:
        boxes = {key: ((start[0] + span[0], start[1]), (-span[0], span[1]))
                 for key, (start, span) in boxes.items()}
        boxes['east'], boxes['west'] = boxes['west'], boxes['east']
    edges = {}
    for key, (start, span) in boxes.items():
        wide = dx if key in ('north', 'south', 'up', 'down') else dz
        tall = dz if key in ('up', 'down') else dy
        edges[key] = (abs(span[0]) / wide if wide else 0.0,
                      abs(span[1]) / tall if tall else 0.0)
    faces = {}
    for key, (start, span) in boxes.items():
        scale_u, scale_v = edges[key]
        faces[key] = {
            'uv': rnd([u + start[0], v + start[1],
                       u + start[0] + span[0] * scale_u, v + start[1] + span[1] * scale_v]),
            'texture': 0,
        }
    return faces


for name in order:
    part = parts[name]
    pivot = abs_pivot[name]
    for box in part['boxes']:
        # The box itself keeps the size written in the code, the inflate is a separate
        # field: Blockbench grows the cube on screen exactly like the game does.
        size = box['size']
        lo = to_bb([pivot[0] + box['x'], pivot[1] + box['y'], pivot[2] + box['z']])
        hi = to_bb([pivot[0] + box['x'] + size[0],
                    pivot[1] + box['y'] + size[1],
                    pivot[2] + box['z'] + size[2]])
        element = {
            'name': name,
            'box_uv': True,
            'rescale': False,
            'locked': False,
            'light_emission': 0,
            'render_order': 'default',
            'allow_mirror_modeling': False,
            'from': rnd([min(lo[k], hi[k]) for k in range(3)]),
            'to': rnd([max(lo[k], hi[k]) for k in range(3)]),
            'autouv': 0,
            'color': 0,
            'origin': [0, 0, 0],
            'faces': box_faces(size, box['uv'], box['mirror']),
            # Blockbench rebuilds the box UV from this pair, without it the whole skin
            # would be squeezed into a single pixel and the model shows untextured
            'uv_offset': rnd(list(box['uv'])),
            'type': 'cube',
            'uuid': uid(),
            'inflate': box['inflate'],
            'mirror_uv': box['mirror'],
        }
        owner[element['uuid']] = name
        elements.append(element)

for name in order:
    part = parts[name]
    origin = pivot_bb(name)
    for mesh in part['meshes']:
        vertices = {}
        keys = {}

        def vertex_key(point):
            # kept as written in the code, relative to the bone pivot
            key = tuple(round(c, 4) for c in point)
            if key not in keys:
                label = 'v%03d' % len(keys)
                keys[key] = label
                vertices[label] = rnd(point[:3])
            return keys[key]

        faces = {}
        for face in mesh:
            if len(face) < 3:
                continue
            faces['f%02d' % len(faces)] = {
                'uv': {vertex_key(point[:3]): rnd([point[3], point[4]]) for point in face},
                'vertices': [vertex_key(point[:3]) for point in face],
                'texture': 0,
            }
        if not faces:
            continue
        element = {
            'name': name,
            'type': 'mesh',
            'origin': rnd(origin),
            'uuid': uid(),
            'vertices': vertices,
            'faces': faces,
            'autouv': 0,
            'color': 0,
            'locked': False,
            'visibility': True,
            'export': True,
        }
        owner[element['uuid']] = name
        elements.append(element)

# ------------------------------------------------------------------ 7. outliner
UUID_BY_NAME = {name: uid() for name in parts}


def group_node(name):
    part = parts[name]
    node = {
        'name': name,
        'origin': rnd(pivot_bb(name)),
        'color': 0,
        'uuid': UUID_BY_NAME[name],
        'export': True,
        'mirror_uv': False,
        'isOpen': True,
        'locked': False,
        'visibility': True,
        'autouv': 0,
        'selected': False,
        'children': [element['uuid'] for element in elements if owner.get(element['uuid']) == name],
    }
    rotation = [-part['rot'][0], -part['rot'][1], part['rot'][2]]
    if any(abs(v) > 1e-6 for v in rotation):
        node['rotation'] = rnd(rotation)
    node['children'] += [group_node(child) for child in children_of[name]]
    return node


root = {
    'name': 'root',
    'origin': [0, 0, 0],
    'color': 0,
    'uuid': uid(),
    'export': True,
    'mirror_uv': False,
    'isOpen': True,
    'locked': False,
    'visibility': True,
    'autouv': 0,
    'selected': False,
    'children': [group_node(name) for name in roots],
}

# ------------------------------------------------------------------ 8. animations
def convert_animation(source):
    """Gecko style clips -> Blockbench keyframes, the bone name is resolved to its uuid."""
    animations = []
    for clip_name, clip in source.get('animations', {}).items():
        animators = {}
        for bone_name, bone in clip.get('bones', {}).items():
            if bone_name not in UUID_BY_NAME:
                continue
            keyframes = []
            for channel, block in (('rotation', bone.get('rotation')), ('position', bone.get('position'))):
                if not block:
                    continue
                points = []
                if isinstance(block, dict) and 'vector' in block:
                    points.append((0.0, block['vector']))
                elif isinstance(block, dict):
                    for time, value in block.items():
                        vec = value.get('vector', value) if isinstance(value, dict) else value
                        points.append((float(time), vec))
                for time, vec in points:
                    if channel == 'position':
                        vec = [-vec[0] / 1.0, -vec[1] / 1.0, vec[2] / 1.0]
                    keyframes.append({
                        'channel': channel,
                        'data_points': [{'x': str(vec[0]), 'y': str(vec[1]), 'z': str(vec[2])}],
                        'uuid': uid(),
                        'time': time,
                        'color': -1,
                        'interpolation': 'linear',
                    })
            if keyframes:
                animators[UUID_BY_NAME[bone_name]] = {
                    'name': bone_name, 'type': 'bone', 'keyframes': keyframes}
        if not animators:
            continue
        loop = clip.get('loop')
        animations.append({
            'uuid': uid(),
            'name': clip_name,
            'loop': 'loop' if loop is True else 'once',
            'override': False,
            'length': clip.get('animation_length', 0) or 0,
            'snapping': 20,
            'selected': False,
            'anim_time_update': '',
            'blend_weight': '',
            'start_delay': '',
            'loop_delay': '',
            'animators': animators,
        })
    return animations


animations = []
if ANIMATIONS and Path(ANIMATIONS).exists():
    animations = convert_animation(json.loads(Path(ANIMATIONS).read_text()))

# ------------------------------------------------------------------ 9. project
texture_source = ''
if PNG.exists():
    texture_source = 'data:image/png;base64,' + base64.b64encode(PNG.read_bytes()).decode('ascii')

model = {
    'meta': {'format_version': '4.10', 'model_format': 'free', 'box_uv': True},
    'name': 'otw',
    'model_identifier': 'otw',
    'visible_box': [1, 1, 0],
    'variable_placeholders': '',
    'variable_placeholder_buttons': [],
    'timeline_setups': [],
    'unhandled_root_fields': {},
    'resolution': {'width': tex_w, 'height': tex_h},
    'elements': elements,
    'outliner': [root],
    'textures': [{
        'path': '',
        'name': Path(TEXTURE).name,
        'folder': '',
        'namespace': 'rotp_otw',
        'id': '0',
        'group': '',
        'width': tex_w,
        'height': tex_h,
        'uv_width': tex_w,
        'uv_height': tex_h,
        'particle': False,
        'use_as_default': False,
        'layers_enabled': False,
        'sync_to_project': '',
        'render_mode': 'default',
        'render_sides': 'auto',
        'pbr_channel': 'color',
        'frame_time': 1,
        'frame_order_type': 'loop',
        'frame_order': '',
        'frame_interpolate': False,
        'visible': True,
        'internal': True,
        'saved': True,
        'uuid': uid(),
        'relative_path': TEXTURE,
        'source': texture_source,
    }],
    'animations': animations,
}

OUT.parent.mkdir(parents=True, exist_ok=True)
OUT.write_text(json.dumps(model, indent=2))


# bone ids for the animation clips
bones = {name: UUID_BY_NAME[name] for name in parts}
(OUT.parent / 'bones.json').write_text(json.dumps(bones, indent=2, sort_keys=True))

print('wrote %s: %d groups, %d elements, %d animations'
      % (OUT, len(parts) + 1, len(elements), len(animations)))
