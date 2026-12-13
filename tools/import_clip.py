#!/usr/bin/env python3
"""Moves a clip from a saved Blockbench project into the OVA project.

The source project is the one animated by hand over the regular The World model; the
target is the OVA project of this mod. Only the bones both models share are carried
over, and the animators are re-bound to the target group uuids.

Usage: import_clip.py <saved project.bbmodel> <target.bbmodel> <clip name> [--replace]
"""
import json
import sys
import uuid
from pathlib import Path

SAVED = Path(sys.argv[1])
TARGET = Path(sys.argv[2])
CLIP = sys.argv[3] if len(sys.argv) > 3 else None
REPLACE = '--replace' in sys.argv


def matrix_ids(data):
    """Newer projects list groups separately and use uuids only; older ones nest names."""
    groups = {g['uuid']: g.get('name') for g in data.get('groups', [])}
    if groups:
        return groups

    def walk(node, out):
        if isinstance(node, str):
            return
        out[node['uuid']] = node.get('name')
        for child in node.get('children', []):
            walk(child, out)

    out = {}
    for node in data.get('outliner', []):
        walk(node, out)
    return out


def animators_of(animation):
    """Handles both layouts: a dict of animators or a list of the same objects."""
    entries = animation.get('animators', {})
    if isinstance(entries, dict):
        for key, animator in entries.items():
            yield key, animator
    else:
        for animator in entries:
            yield animator.get('uuid'), animator


def main():
    saved = json.loads(SAVED.read_text())
    target = json.loads(TARGET.read_text())
    saved_names = matrix_ids(saved)
    target_names = matrix_ids(target)

    by_name = {name: uid for uid, name in target_names.items()}
    by_lower = {name.lower(): uid for uid, name in target_names.items()}

    clips = [a for a in saved.get('animations', []) if CLIP in (None, a.get('name'))]
    if not clips:
        raise SystemExit(f'no clip {CLIP!r} in {SAVED.name}')

    existing = {a.get('name'): a for a in target.get('animations', [])}
    for clip in clips:
        name = clip.get('name')
        if name in existing and not REPLACE:
            print(f'{name}: already in the project, skipped (pass --replace to overwrite)')
            continue

        animators = {}
        moved = []
        dropped = []
        for key, animator in animators_of(clip):
            bone = animator.get('name') or saved_names.get(key)
            if not bone:
                continue
            if animator.get('type') != 'bone':
                animators.setdefault(str(uuid.uuid4()), animator)
                continue
            target_uid = by_name.get(bone) or by_lower.get(bone.lower())
            if not target_uid:
                dropped.append(bone)
                continue
            fixed = dict(animator)
            fixed['name'] = target_names[target_uid]
            animators[target_uid] = fixed
            moved.append(fixed['name'])

        new_clip = dict(clip)
        new_clip['uuid'] = str(uuid.uuid4())
        new_clip['path'] = str(TARGET)
        new_clip['animators'] = animators

        if name in existing:
            target['animations'] = [new_clip if a.get('name') == name else a
                                    for a in target['animations']]
        else:
            target.setdefault('animations', []).append(new_clip)

        print(f'{name}: {len(moved)} bones carried over, {len(set(dropped))} skipped')
        if dropped:
            print('   skipped bones (not in the target model):', sorted(set(dropped)))

    TARGET.write_text(json.dumps(target, indent=1))
    print(f'{TARGET.name}: {len(target["animations"])} clips')


if __name__ == '__main__':
    main()
