"""Export the 130-cube tanker by default. Use --simple or --detailed for the previous versions."""
import argparse
import base64
import json
import math
import re
import struct
from pathlib import Path

HERE = Path(__file__).resolve().parent
MAIN = HERE.parent / "src/main"
JAVA = MAIN / "java/com/pucan4c/rotp_otw/client/render/RoadRollerModel.java"
TEXTURE = MAIN / "resources/assets/rotp_otw/textures/entity/fuel_truck.png"


def number(value):
    value = round(value, 6)
    return (str(float(value)) if value else "0.0") + "F"


def vector(values):
    return ", ".join(map(number, values))


def export(project, filename, scale):
    elements = {e["uuid"]: e for e in project["elements"]}
    groups = {g["uuid"]: g for g in project.get("groups", [])}
    width, height = (project["resolution"][k] for k in ("width", "height"))
    texture, = project["textures"]
    png = base64.b64decode(texture["source"].split(",", 1)[1])
    if png[:8] != b"\x89PNG\r\n\x1a\n" or struct.unpack(">II", png[16:24]) != (width, height):
        raise ValueError("Embed one PNG at the project's UV resolution.")
    lines = []
    names = set()

    def emit(node, parent=None):
        group = {**groups.get(node["uuid"], {}), **node}
        name = group["name"]
        if not re.fullmatch(r"[a-zA-Z_]\w*", name) or name in names:
            raise ValueError("Use unique Java identifiers for bones: " + name)
        names.add(name)
        x, y, z = group["origin"]
        rx, ry, rz = group.get("rotation", [0, 0, 0])
        if parent is None:
            if name != "truck" or x or z or rx or ry or rz:
                raise ValueError("Keep the top-level truck bone centered and unrotated.")
        else:
            px, py, pz = parent["origin"]
            pos = vector([px - x, py - y, z - pz])
            lines.append("")
            lines.append(f"        ModelRenderer {name} = part({parent['name']}, {pos});")
            for axis, angle in zip("xyz", (-rx, -ry, rz)):
                if angle:
                    lines.append(f"        {name}.{axis}Rot = {number(math.radians(angle))};")
        for child in node["children"]:
            if isinstance(child, dict):
                if child.get("export", True):
                    emit(child, group)
                continue
            cube = elements[child]
            if not cube.get("export", True):
                continue
            if (cube.get("type", "cube") != "cube" or any(cube.get("rotation", []))
                    or not cube.get("box_uv", True)):
                raise ValueError("Use Box UV cubes and rotate their bones: " + cube["name"])
            a, b = cube["from"], cube["to"]
            size = [j - i for i, j in zip(a, b)]
            u, v = cube.get("uv_offset", [0, 0])
            w, h, d = size
            if (min(size) <= 0 or min(u, v) < 0 or u + 2 * (w + d) > width
                    or v + d + h > height or u != int(u) or v != int(v)):
                raise ValueError("Check cube dimensions and UV bounds: " + cube["name"])
            params = vector([x - b[0], y - b[1], a[2] - z, *size, cube.get("inflate", 0)])
            mirror = str(bool(cube.get("mirror_uv", False))).lower()
            lines.append(f"        {name}.texOffs({int(u)}, {int(v)}).addBox({params}, {mirror});")

    root, = project["outliner"]
    emit(root)
    origin = groups.get(root["uuid"], root)["origin"]
    body = "\n".join(lines)
    return f"""package com.pucan4c.rotp_otw.client.render;

import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.vertex.IVertexBuilder;
import com.pucan4c.rotp_otw.entity.FuelTruckEntity;
import com.pucan4c.rotp_otw.entity.FuelTruckGeometry;
import net.minecraft.client.renderer.entity.model.EntityModel;
import net.minecraft.client.renderer.model.ModelRenderer;

// Generated from models/{filename} with models/export_truck.py.
// Keep the original class name for the addon's entity and item renderers.
public class RoadRollerModel extends EntityModel<FuelTruckEntity> {{
    private static final float SCALE = {('FuelTruckGeometry.MODEL_SCALE' if filename == 'Peterbilt379Classic.bbmodel' else number(scale))};
    private final ModelRenderer truck;

    public RoadRollerModel() {{
        this({number(-origin[1])});
    }}

    protected RoadRollerModel(float pivotY) {{
        texWidth = {width};
        texHeight = {height};
        truck = new ModelRenderer(this);
        truck.setPos(0.0F, pivotY, 0.0F);
{body}
    }}

    private ModelRenderer part(ModelRenderer parent, float x, float y, float z) {{
        ModelRenderer child = new ModelRenderer(this);
        child.setPos(x, y, z);
        parent.addChild(child);
        return child;
    }}

    @Override
    public void setupAnim(FuelTruckEntity entity, float limbSwing, float limbSwingAmount,
            float ticks, float yaw, float pitch) {{
        truck.yRot = (float) Math.toRadians(yaw);
        truck.xRot = (float) Math.toRadians(pitch);
    }}

    @Override
    public void renderToBuffer(MatrixStack stack, IVertexBuilder buffer, int light, int overlay,
            float red, float green, float blue, float alpha) {{
        stack.pushPose();
        stack.scale(SCALE, SCALE, SCALE);
        truck.render(stack, buffer, light, overlay, red, green, blue, alpha);
        stack.popPose();
    }}
}}
""", png


if __name__ == "__main__":
    parser = argparse.ArgumentParser(description=__doc__)
    variants = parser.add_mutually_exclusive_group()
    variants.add_argument("--simple", action="store_true", help="Export the simplified 53-cube truck.")
    variants.add_argument("--detailed", action="store_true", help="Export the original 326-cube truck.")
    args = parser.parse_args()
    if args.detailed:
        filename, scale = "Peterbilt379.bbmodel", 0.7
    elif args.simple:
        filename, scale = "Peterbilt379Simple.bbmodel", 0.9
    else:
        filename, scale = "Peterbilt379Classic.bbmodel", 0.9
    project = json.loads((HERE / filename).read_text(encoding="utf-8"))
    source, pixels = export(project, filename, scale)
    JAVA.write_bytes(source.encode("utf-8"))
    TEXTURE.write_bytes(pixels)
