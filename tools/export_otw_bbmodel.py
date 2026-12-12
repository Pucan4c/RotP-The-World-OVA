#!/usr/bin/env python3
"""Exports the OVA The World stand model (client/render/OTWModel.java) into a
Blockbench "Modded Entity" project (.bbmodel) so that the animations can be authored
by hand in Blockbench 4.x and pasted back as legacy poses.

The geometry is copied verbatim from the Java source: every ModelRenderer, its pivot,
its rotation, every texOffs/addBox cube (including the flared cubes and the mirrored
ones) and every MeshModelBox face with its raw UV coordinates.
"""
import base64, json, re, sys, uuid
from pathlib import Path

SRC = Path(sys.argv[1])
OUT = Path(sys.argv[2])
TEXTURE = sys.argv[3]
java = SRC.read_text()

# ---------------------------------------------------------------- light Java helpers
def fnum(text):
    return float(text.rstrip('Ff'))

def indent(line):
    return len(line) - len(line.lstrip(' \t'))

def norm_indent(text):
    # tabs in the original source are 4 spaces worth
    return text.replace('\t', '    ')

# ---------------------------------------------------------------- 1. parts and pivots
part_re = re.compile(r'^\s{8}(\w+) = (?:convertLimb\()?new (?:XRotation)?ModelRenderer\(this\)\)?;$')
setpos_re = re.compile(r'^\s{8}(\w+)\.setPos\(([-\d.F]+), ([-\d.F]+), ([-\d.F]+)\);$')
addchild_re = re.compile(r'^\s{8}(\w+)\.addChild\((\w+)\);$')
rot_re = re.compile(r'^\s{8}setRotationAngle\((\w+), ([-\d.F]+), ([-\d.F]+), ([-\d.F]+)\);$')

parts = {}          # name -> dict(size, rotation, children, ...)
order = []
current_part = None
for raw in norm_indent(java).splitlines():
    line = raw.strip()
    m = part_re.match(raw)
    if m:
        name = m.group(1)
        parts[name] = {'name': name, 'origin': None, 'rotation': [0, 0, 0],
                       'cubes': [], 'children': []}
        order.append(name)
        current_part = name
        continue
    m = setpos_re.match(raw)
    if m:
        name, x, y, z = m.group(1), fnum(m.group(2)), fnum(m.group(3)), fnum(m.group(4))
        if name in parts:
            parts[name]['origin'] = [x, y, z]
        continue
    m = addchild_re.match(raw)
    if m:
        parent, child = m.group(1), m.group(2)
        if parent in parts:
            parts[parent]['children'].append(child)
        continue
    m = rot_re.match(raw)
    if m:
        name = m.group(1)
        if name in parts:
            parts[name]['rotation'] = [-fnum(m.group(2)), -fnum(m.group(3)), fnum(m.group(4))]

# ---------------------------------------------------------------- 2. addBox cubes
# texOffs(u, v).addBox(x, y, z, dx, dy, dz, inflate, mirror)
box_re = re.compile(
    r'^\s{8}(\w+)\.texOffs\(\s*([-\d.]+),\s*([-\d.]+)\)\s*\.addBox\(\s*([-\d.F]+),\s*([-\d.F]+),\s*([-\d.F]+),\s*'
    r'([-\d.F]+),\s*([-\d.F]+),\s*([-\d.F]+),\s*([-\d.F]+),\s*(true|false)\);$')
for raw in norm_indent(java).splitlines():
    m = box_re.match(raw)
    if not m:
        continue
    name = m.group(1)
    if name not in parts:
        # boxes of the stand's block pose are written without the part name
        name = current_part
    if name not in parts:
        continue
    u, v = fnum(m.group(2)), fnum(m.group(3))
    x, y, z, dx, dy, dz, inflate = (fnum(m.group(i)) for i in range(4, 11))
    mirror = m.group(11) == 'true'
    # Minecraft box space -> Blockbench (same orientation, +y up, -z forward)
    # Blockbench 4.x: the cube is stored as an axis aligned box (from/to) plus an UV offset.
    # The inflate of the Minecraft box is already baked into the bounds, so the cube keeps
    # its real size instead of being scaled by an extra offset.
    parts[name]['cubes'].append({
        'type': 'cube',
        'name': 'c',
        'from': [round(x - inflate, 5), round(y - inflate, 5), round(z - inflate, 5)],
        'to': [round(x + dx + inflate, 5), round(y + dy + inflate, 5), round(z + dz + inflate, 5)],
        'uv_offset': [round(u, 5), round(v, 5)],
        'rotation': [0, 0, 0],
        'origin': [round(x - inflate, 5), round(y - inflate, 5), round(z - inflate, 5)],
        'box_uv': True,
        'mirror_uv': mirror,
        'inflate': 0,
        'color': 0,
        'uuid': None,
    })

# ---------------------------------------------------------------- 3. mesh cubes (MeshModelBox)
# Each builder block is: new MeshModelBox.Builder(true, this) ... .buildCube().addCube(part);
mesh_start_re = re.compile(r'^\s{8}new MeshModelBox\.Builder\(true, this\)$')
vertex_re = re.compile(r'\.withVertex\(\s*([-\d.]+),\s*([-\d.]+),\s*([-\d.]+),\s*([-\d.]+),\s*([-\d.]+)\)')
addcube_re = re.compile(r'^\s{8}\.buildCube\(\)\.addCube\((\w+)\);$')

lines = norm_indent(java).splitlines()
i = 0
mesh_index = 0
while i < len(lines):
    if mesh_start_re.match(lines[i]):
        block = []
        j = i
        while j < len(lines) and not addcube_re.match(lines[j]):
            block.append(lines[j])
            j += 1
        if j < len(lines):
            target = addcube_re.match(lines[j]).group(1)
            verts = vertex_re.findall('\n'.join(block))
            if target in parts and verts:
                mesh_index += 1
                # the source stores coordinates already negated for living entities:
                # livingEntityRenderHacks flips x and y, so undo that for Blockbench
                pts = [[-fnum(x), -fnum(y), fnum(z)] for x, y, z, _, _ in verts]
                uvs = [[fnum(u), fnum(v)] for _, _, _, u, v in verts]
                xs = [pt[0] for pt in pts]
                ys = [pt[1] for pt in pts]
                zs = [pt[2] for pt in pts]
                parts[target]['cubes'].append({
                    'type': 'mesh',
                    'name': 'c' if mesh_index else 'c',
                    'from': [min(xs), min(ys), min(zs)],
                    'to': [max(xs), max(ys), max(zs)],
                    'origin': [0, 0, 0],
                    'rotation': [0, 0, 0],
                    'vertices': {str(k): pts[k] for k in range(len(pts))},
                    'faces': {},
                    '_raw_uvs': uvs,
                })
            i = j
    i += 1

# ---------------------------------------------------------------- 4. texture size
tex_w = 128
tex_h = 128
m = re.search(r'texWidth = (\d+);', java)
if m: tex_w = int(m.group(1))
m = re.search(r'texHeight = (\d+);', java)
if m: tex_h = int(m.group(1))

# ---------------------------------------------------------------- 5. build the bbmodel tree
def uid():
    return str(uuid.uuid4())


def texture_data_url():
    # The texture lives next to the project, the project embeds it (a data URL) so that
    # Blockbench shows the skin right away instead of untextured white cubes.
    png = (Path.cwd() / 'src' / 'main' / 'resources' / 'assets' / 'rotp_otw'
           / 'textures' / 'entity' / 'stand' / 'the_world_ova.png')
    if not png.exists():
        return ''
    data = base64.b64encode(png.read_bytes()).decode('ascii')
    return 'data:image/png;base64,' + data

# The engine builds a "root" part on top of every stand model (StandEntityModel.afterInit)
# and the gecko clips move it (the idle bob), so it has to exist in the Blockbench project.
parts['root'] = {'name': 'root', 'origin': [0, 0, 0], 'rotation': [0, 0, 0],
                 'cubes': [], 'children': ['head', 'body']}
order.append('root')
top_level = ['root']
elements = []
for name in order:
    p = parts[name]
    origin = p['origin'] or [0, 0, 0]
    el = {
        'name': name,
        'uuid': uid(),
        'type': 'bone',
        'export': True,
        'mirror_uv': False,
        'locked': False,
        'visibility': True,
        'origin': origin,
        'rotation': p['rotation'],
        'children': [parts[c]['uuid'] if False else c for c in p['children']],
    }
    elements.append(el)

by_name = {el['name']: el for el in elements}
for name in order:
    el = by_name[name]
    el['children'] = [by_name[c]['uuid'] for c in parts[name]['children'] if c in by_name]

outline = []
for el in elements:
    outline.append({'uuid': el['uuid'], 'name': el['name'], 'isOpen': False, 'children': []})

model = {
    'meta': {'format_version': '4.5', 'model_format': 'modded_entity', 'box_uv': False},
    'name': 'otw',
    'model_identifier': 'otw',
    'visible_box': [1, 1, 0],
    'variable_placeholders': '',
    'variable_placeholder_buttons': [],
    'timeline_setups': [],
    'unhandled_root_fields': {},
    'resolution': {'width': tex_w, 'height': tex_h},
    'elements': elements,
    'outliner': [by_name['root']['uuid']],
    'textures': [{
        'path': '',
        'name': Path(TEXTURE).name,
        'folder': 'entity/stand',
        'namespace': '',
        'id': '0',
        'width': tex_w,
        'height': tex_h,
        'uv_width': tex_w,
        'uv_height': tex_h,
        'particle': False,
        'render_mode': 'default',
        'visible': True,
        'mode': 'bitmap',
        'saved': False,
        'uuid': uid(),
        'relative_path': TEXTURE,
        # Blockbench keeps the bitmap inside the project, so the model is not opened white
        'source': texture_data_url(),
    }],
}

# the cubes have to sit on their bones
for name in order:
    el = by_name[name]
    cubes = []
    for cube in parts[name]['cubes']:
        c = dict(cube)
        c['uuid'] = uid()
        if c['type'] == 'mesh':
            # build quad faces out of the raw vertex list, 4 vertices per face in order
            n = len(c['vertices'])
            uvs = c.pop('_raw_uvs', [])
            faces = {}
            for f in range(n // 4):
                idx = [f * 4 + k for k in range(4)]
                quv = uvs[f * 4:f * 4 + 4] if len(uvs) >= f * 4 + 4 else [[0, 0]] * 4
                faces[f'face{f}'] = {
                    'vertices': idx,
                    # Blockbench stores UVs normalised relative to the texture size
                    'uv': [round(quv[0][0] / tex_w, 6), round(quv[0][1] / tex_h, 6),
                           round(quv[2][0] / tex_w, 6), round(quv[2][1] / tex_h, 6)],
                }
            c['faces'] = faces
        cubes.append(c)
    el['cubes'] = cubes

OUT.write_text(json.dumps(model, indent=2))
print(f'wrote {OUT}: {len(elements)} bones, '
      f'{sum(len(e["cubes"]) for e in elements)} cubes')
