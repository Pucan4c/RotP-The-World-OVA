#!/usr/bin/env python3
"""Builds blockbench/the_world_ova.animation.json - a starter animation file for the OVA
stand, in the exact gecko format RotP reads (assets/<any>/animations/<model_id>.animation.json).

RotP picks the file up by the model name, so the file is called "otw.animation.json" in
the mod and the animations inside it are named after the StandPose ids:
idle, block, barrage, kick, heavyPunch, finisherPunch, timeStop, timeBreaker, summon..."""
import json
from pathlib import Path

# The idle clip of the base mod's The World, copied keyframe for keyframe.
IDLE = {
    "loop": True,
    "animation_length": 8,
    "bones": {
        "body": {"rotation": {"0.0": {"vector": [-10.34527, 14.76689, -2.66399], "easing": "linear"},
                              "4.0": {"vector": [-10.34527, 14.76689, -2.66399], "easing": "linear"},
                              "8.0": {"vector": [-10.34527, 14.76689, -2.66399], "easing": "linear"}}},
        "head": {"rotation": {"vector": ["query.head_x_rotation", "query.head_y_rotation", 0]}},
        "upperPart": {"rotation": {"vector": [0, 0, 0]}},
        "leftArm": {"rotation": {"0.0": {"vector": [12.26163, 9.8242, -25.06122], "easing": "linear"},
                                 "2.0": {"vector": [18.86844, 10.84862, -30.036], "easing": "easeInOutSine"},
                                 "4.0": {"vector": [12.26163, 9.8242, -25.06122], "easing": "linear"},
                                 "6.0": {"vector": [18.86844, 10.84862, -30.036], "easing": "easeInOutSine"},
                                 "8.0": {"vector": [12.26163, 9.8242, -25.06122], "easing": "linear"}}},
        "leftForeArm": {"rotation": {"0.0": {"vector": [-12.08836, 2.80018, 18.57154], "easing": "linear"},
                                     "2.0": {"vector": [-19.30458, 3.8358, 23.4714], "easing": "easeInOutSine"},
                                     "4.0": {"vector": [-12.08836, 2.80018, 18.57154], "easing": "linear"},
                                     "6.0": {"vector": [-19.30458, 3.8358, 23.4714], "easing": "easeInOutSine"},
                                     "8.0": {"vector": [-12.08836, 2.80018, 18.57154], "easing": "linear"}}},
        "rightArm": {"rotation": {"0.0": {"vector": [3.06669, -8.12721, 29.62946], "easing": "linear"},
                                  "2.0": {"vector": [8.06669, -8.12721, 29.62946], "easing": "easeInOutSine"},
                                  "4.0": {"vector": [3.06669, -8.12721, 29.62946], "easing": "linear"},
                                  "6.0": {"vector": [8.06669, -8.12721, 29.62946], "easing": "easeInOutSine"},
                                  "8.0": {"vector": [3.06669, -8.12721, 29.62946], "easing": "linear"}}},
        "rightForeArm": {"rotation": {"0.0": {"vector": [-34.60001, -4.57955, -21.70887], "easing": "linear"},
                                      "2.0": {"vector": [-44.48694, -2.79761, -23.46606], "easing": "easeInOutSine"},
                                      "4.0": {"vector": [-34.60001, -4.57955, -21.70887], "easing": "linear"},
                                      "6.0": {"vector": [-44.48694, -2.79761, -23.46606], "easing": "easeInOutSine"},
                                      "8.0": {"vector": [-34.60001, -4.57955, -21.70887], "easing": "linear"}}},
        "leftLeg": {"rotation": {"0.0": {"vector": [20.21513, -12.15456, -12.22291], "easing": "linear"},
                                 "2.0": {"vector": [22.71513, -12.15456, -12.22291], "easing": "easeInOutSine"},
                                 "4.0": {"vector": [20.21513, -12.15456, -12.22291], "easing": "linear"},
                                 "6.0": {"vector": [22.71513, -12.15456, -12.22291], "easing": "easeInOutSine"},
                                 "8.0": {"vector": [20.21513, -12.15456, -12.22291], "easing": "linear"}}},
        "leftLowerLeg": {"rotation": {"0.0": {"vector": [7.5, 0, 0], "easing": "linear"},
                                      "2.0": {"vector": [12.5, 0, 0], "easing": "easeInOutSine"},
                                      "4.0": {"vector": [7.5, 0, 0], "easing": "linear"},
                                      "6.0": {"vector": [12.5, 0, 0], "easing": "easeInOutSine"},
                                      "8.0": {"vector": [7.5, 0, 0], "easing": "linear"}}},
        "rightLeg": {"rotation": {"0.0": {"vector": [6.8105, -11.29238, 10.64142], "easing": "linear"},
                                  "2.0": {"vector": [9.25814, -8.80988, 10.94133], "easing": "easeInOutSine"},
                                  "4.0": {"vector": [6.8105, -11.29238, 10.64142], "easing": "linear"},
                                  "6.0": {"vector": [9.25814, -8.80988, 10.94133], "easing": "easeInOutSine"},
                                  "8.0": {"vector": [6.8105, -11.29238, 10.64142], "easing": "linear"}}},
        "rightLowerLeg": {"rotation": {"0.0": {"vector": [20, 0, 0], "easing": "linear"},
                                       "2.0": {"vector": [25, 0, 0], "easing": "easeInOutSine"},
                                       "4.0": {"vector": [20, 0, 0], "easing": "linear"},
                                       "6.0": {"vector": [25, 0, 0], "easing": "easeInOutSine"},
                                       "8.0": {"vector": [20, 0, 0], "easing": "linear"}}},
        "root": {"position": {"0.0": {"vector": [0, 0, 0]},
                              "2.0": {"vector": [0, 0.75, 0], "easing": "easeOutSine"},
                              "6.0": {"vector": [0, -0.75, 0], "easing": "easeInOutSine"},
                              "8.0": {"vector": [0, 0, 0], "easing": "easeInSine"}}},
    },
}

# A keyframe helper: vector per bone, one frame.
def pose(**bones):
    return {bone: {"rotation": {"vector": v}} for bone, v in bones.items()}

# Starter clips: the poses that already exist in the addon, as editable keyframes.
FINISHER = {
    "loop": "hold_on_last_frame",
    "animation_length": 1.5,
    "timeline": {"0.0": "phase = WINDUP;", "1.05": "phase = PERFORM;", "1.2": "phase = RECOVERY;"},
    "bones": {
        # The head is carried around with the body through the flip (the OVA head is a root
        # bone of its own, the addon pins it to the neck while the finisher plays).
        "head": {"rotation": {"0.0": {"vector": ["query.head_x_rotation", "query.head_y_rotation", 0]},
                              "0.3": {"vector": [30, 0, 0]},
                              "0.75": {"vector": [190, 0, 0]},
                              "1.05": {"vector": [360, 0, 0]},
                              "1.5": {"vector": ["query.head_x_rotation", "query.head_y_rotation", 0]}}},
        "body": {"rotation": {"0.0": {"vector": [-10.34527, 14.76689, -2.66399], "easing": "linear"},
                              "0.3": {"vector": [30, 0, 0], "easing": "easeInOutQuad"},
                              "0.75": {"vector": [170, 0, 0], "easing": "linear"},
                              "1.05": {"vector": [360, 0, 0], "easing": "easeOutCubic"},
                              "1.2": {"vector": [360, 0, 0]},
                              "1.5": {"vector": [-10.34527, 14.76689, -2.66399], "easing": "easeInOutSine"}}},
        "upperPart": {"rotation": {"0.0": {"vector": [0, 0, 0]},
                                   "0.3": {"vector": [15, 0, 0]},
                                   "0.75": {"vector": [20, 0, 0]},
                                   "1.05": {"vector": [0, 0, 0]},
                                   "1.5": {"vector": [0, 0, 0]}}},
        "leftLeg": {"rotation": {"0.0": {"vector": [20.21513, -12.15456, -12.22291]},
                                 "0.3": {"vector": [-60, 0, 0]},
                                 "0.75": {"vector": [-70, 0, 0]},
                                 "0.9": {"vector": [10, 0, 0]},
                                 "1.05": {"vector": [8, 0, -6]},
                                 "1.5": {"vector": [20.21513, -12.15456, -12.22291]}}},
        "leftLowerLeg": {"rotation": {"0.0": {"vector": [7.5, 0, 0]},
                                      "0.3": {"vector": [80, 0, 0]},
                                      "0.75": {"vector": [100, 0, 0]},
                                      "0.9": {"vector": [25, 0, 0]},
                                      "1.05": {"vector": [30, 0, 0]},
                                      "1.5": {"vector": [7.5, 0, 0]}}},
        # The kicking leg: tucked in through the flip, then snapped out straight so the heel
        # comes down on the target from above.
        "rightLeg": {"rotation": {"0.0": {"vector": [6.8105, -11.29238, 10.64142]},
                                  "0.3": {"vector": [-55, 0, 0]},
                                  "0.75": {"vector": [-70, 0, 0]},
                                  "0.9": {"vector": [-50, 0, 0]},
                                  "1.05": {"vector": [-55, 0, 0]},
                                  "1.5": {"vector": [6.8105, -11.29238, 10.64142]}}},
        "rightLowerLeg": {"rotation": {"0.0": {"vector": [20, 0, 0]},
                                       "0.3": {"vector": [85, 0, 0]},
                                       "0.75": {"vector": [100, 0, 0]},
                                       "0.9": {"vector": [35, 0, 0]},
                                       "1.05": {"vector": [0, 0, 0]},
                                       "1.5": {"vector": [20, 0, 0]}}},
        "leftArm": {"rotation": {"0.0": {"vector": [12.26163, 9.8242, -25.06122]},
                                 "0.3": {"vector": [-50, 0, -25]},
                                 "0.75": {"vector": [-85, 0, -20]},
                                 "1.05": {"vector": [-20, 0, -45]},
                                 "1.5": {"vector": [12.26163, 9.8242, -25.06122]}}},
        "leftForeArm": {"rotation": {"0.0": {"vector": [-12.08836, 2.80018, 18.57154]},
                                     "0.3": {"vector": [-60, 0, 10]},
                                     "0.9": {"vector": [-55, 0, 15]},
                                     "1.05": {"vector": [-40, 0, 20]},
                                     "1.5": {"vector": [-12.08836, 2.80018, 18.57154]}}},
        "rightArm": {"rotation": {"0.0": {"vector": [3.06669, -8.12721, 29.62946]},
                                  "0.3": {"vector": [-50, 0, 25]},
                                  "0.75": {"vector": [-85, 0, 20]},
                                  "1.05": {"vector": [-20, 0, 45]},
                                  "1.5": {"vector": [3.06669, -8.12721, 29.62946]}}},
        "rightForeArm": {"rotation": {"0.0": {"vector": [-34.60001, -4.57955, -21.70887]},
                                      "0.3": {"vector": [-60, 0, -10]},
                                      "0.9": {"vector": [-55, 0, -15]},
                                      "1.05": {"vector": [-40, 0, -20]},
                                      "1.5": {"vector": [-34.60001, -4.57955, -21.70887]}}},
        "root": {"rotation": {"0.0": {"vector": [0, 0, 0]},
                              "1.5": {"vector": [0, 0, 0]}}},
    },
}

TIME_BREAKER = {
    "loop": "hold_on_last_frame",
    "animation_length": 1,
    "timeline": {"0.0": "phase = WINDUP;", "0.25": "phase = PERFORM;", "0.3": "phase = RECOVERY;"},
    "bones": {
        "head": {"rotation": {"0.0": {"vector": [0, 0, 0], "easing": "linear"},
                              "0.25": {"vector": [0, 22.5, 0], "easing": "easeOutQuad"},
                              "0.3": {"vector": [0, 0, 0], "easing": "easeInCubic"},
                              "0.65": {"vector": [0, 0, 0], "easing": "easeInCubic"},
                              "1.0": {"vector": ["query.head_x_rotation", "query.head_y_rotation", 0]}}},
        "body": {"rotation": {"0.0": {"vector": [40, 45, 0], "easing": "linear"},
                              "0.25": {"vector": [40, 60, 0], "easing": "easeOutQuad"},
                              "0.3": {"vector": [30, -30, 0], "easing": "easeInCubic"},
                              "0.65": {"vector": [30, -30, 0], "easing": "easeInCubic"},
                              "1.0": {"vector": [-10.34527, 14.76689, -2.66399], "easing": "linear"}}},
        "leftArm": {"rotation": {"0.0": {"vector": [-25, -35, -65], "easing": "linear"},
                                 "0.25": {"vector": [-10, -35, -65], "easing": "easeOutQuad"},
                                 "0.3": {"vector": [5, -25, -45], "easing": "easeInCubic"},
                                 "0.65": {"vector": [5, -25, -45], "easing": "easeInCubic"},
                                 "1.0": {"vector": [12.26163, 9.8242, -25.06122], "easing": "linear"}}},
        "leftForeArm": {"rotation": {"0.0": {"vector": [-50, 0, -17.5]},
                                     "0.25": {"vector": [-40, -5, -17.5], "easing": "easeOutQuad"},
                                     "0.3": {"vector": [-60, 20, 30], "easing": "easeInCubic"},
                                     "0.65": {"vector": [-60, 20, 30], "easing": "easeInCubic"},
                                     "1.0": {"vector": [-12.08836, 2.80018, 18.57154], "easing": "linear"}}},
        "rightArm": {"rotation": {"0.0": {"vector": [0, 85, 90]},
                                  "0.25": {"vector": [105, 67.5, 180], "easing": "easeOutQuad"},
                                  "0.3": {"vector": [-49.30797, 34.88292, 81.83304], "easing": "easeInCubic"},
                                  "0.65": {"vector": [-49.30797, 34.88292, 81.83304], "easing": "easeInCubic"},
                                  "1.0": {"vector": [3.06669, -8.12721, 29.62946], "easing": "linear"}}},
        "rightForeArm": {"rotation": {"0.0": {"vector": [-33.08962, -17.25678, -105.93979]},
                                      "0.25": {"vector": [-50.46893, -48.36432, -73.67927], "easing": "easeOutQuad"},
                                      "0.3": {"vector": [-37.8852, -9.03372, -12.73232], "easing": "easeInCubic"},
                                      "0.65": {"vector": [-37.8852, -9.03372, -12.73232], "easing": "easeInCubic"},
                                      "1.0": {"vector": [-34.60001, -4.57955, -21.70887], "easing": "linear"}}},
        "leftLeg": {"rotation": {"0.0": {"vector": [-90, 0, -10]},
                                 "0.25": {"vector": [-90, 0, -10], "easing": "easeOutQuad"},
                                 "0.3": {"vector": [-120, 0, -10], "easing": "easeInCubic"},
                                 "0.65": {"vector": [-120, 0, -10], "easing": "easeInCubic"},
                                 "1.0": {"vector": [20.21513, -12.15456, -12.22291], "easing": "linear"}}},
        "leftLowerLeg": {"rotation": {"0.0": {"vector": [80, 0, 0]},
                                      "0.25": {"vector": [80, 0, 0], "easing": "easeOutQuad"},
                                      "0.3": {"vector": [120, 0, 0], "easing": "easeInCubic"},
                                      "0.65": {"vector": [120, 0, 0], "easing": "easeInCubic"},
                                      "1.0": {"vector": [7.5, 0, 0], "easing": "linear"}}},
        "rightLeg": {"rotation": {"0.0": {"vector": [0, 0, 10]},
                                  "0.25": {"vector": [10, 0, 10], "easing": "easeOutQuad"},
                                  "0.3": {"vector": [0, 0, 10], "easing": "easeInCubic"},
                                  "0.65": {"vector": [0, 0, 10], "easing": "easeInCubic"},
                                  "1.0": {"vector": [6.8105, -11.29238, 10.64142], "easing": "linear"}}},
        "rightLowerLeg": {"rotation": {"0.0": {"vector": [0, 0, 0]},
                                       "0.25": {"vector": [0, 0, 0], "easing": "easeOutQuad"},
                                       "0.3": {"vector": [45, 0, 0], "easing": "easeInCubic"},
                                       "0.65": {"vector": [45, 0, 0], "easing": "easeInCubic"},
                                       "1.0": {"vector": [20, 0, 0], "easing": "linear"}}},
    },
}

# The kick barrage: body static, only the right leg kicks (left leg planted).
BARRAGE = {
    "loop": "hold_on_last_frame",
    "animation_length": 0.4,
    "timeline": {"0.0": "phase = WINDUP;", "0.2": "phase = PERFORM;"},
    "bones": {
        "head": {"rotation": {"vector": ["query.head_x_rotation", "query.head_y_rotation", 0]}},
        "leftLeg": {"rotation": {"vector": [4, -4, -6]}},
        "leftLowerLeg": {"rotation": {"vector": [0, 0, 0]}},
        "rightLeg": {"rotation": {"0.0": {"vector": [-55, 6, -4], "easing": "linear"},
                                  "0.2": {"vector": [-98, 6, -4], "easing": "linear"},
                                  "0.4": {"vector": [-55, 6, -4], "easing": "linear"}}},
        "rightLowerLeg": {"rotation": {"0.0": {"vector": [65, 0, 0], "easing": "linear"},
                                       "0.2": {"vector": [2, 0, 0], "easing": "linear"},
                                       "0.4": {"vector": [65, 0, 0], "easing": "linear"}}},
    },
}

# The block: unchanged base mod pose, kept here so it can be tweaked in Blockbench.
BLOCK = {
    "loop": "hold_on_last_frame",
    "bones": {
        "root": {"rotation": {"vector": [0, 0, 0]}},
        "head": {"rotation": {"vector": ["query.head_x_rotation", "query.head_y_rotation", 0]}},
        "body": {"rotation": {"vector": [0, 0, 0]}},
        "upperPart": {"rotation": {"vector": [0, 0, 0]}},
        "leftArm": {"rotation": {"vector": [-90, 0, 45]}},
        "leftForeArm": {"rotation": {"vector": [0, 0, 60]}},
        "rightArm": {"rotation": {"vector": [-90, 0, -45]}},
        "rightForeArm": {"rotation": {"vector": [0, 0, -60]}},
        "leftLeg": {"rotation": {"vector": [20.21513, -12.15456, -12.22291]}},
        "leftLowerLeg": {"rotation": {"vector": [7.5, 0, 0]}},
        "rightLeg": {"rotation": {"vector": [6.8105, -11.29238, 10.64142]}},
        "rightLowerLeg": {"rotation": {"vector": [20, 0, 0]}},
    },
}

# The time stop of the base mod, full clip, unchanged speed (1.0 s cast + 1.2 s settle).
TIME_STOP = {
    "loop": "hold_on_last_frame",
    "animation_length": 2.2,
    "timeline": {"0.0": "phase = WINDUP;", "1.0": "phase = PERFORM;", "2.2": "phase = RECOVERY;"},
    "bones": {
        "head": {"rotation": {"0.0": {"vector": [27.5, 0, 0]},
                              "0.8333": {"vector": [27.5, 0, 0]},
                              "0.9": {"vector": [24.4991, 0, 0]},
                              "1.0": {"vector": [20, 0, 0]},
                              "1.15": {"vector": ["query.head_x_rotation-15", "query.head_y_rotation", 0]},
                              "2.2": {"vector": ["query.head_x_rotation", "query.head_y_rotation", 0]}}},
    },
}

animations = {
    "idle": IDLE,
    "block": BLOCK,
    "timeStop": TIME_STOP,
    "timeBreaker": TIME_BREAKER,
    "finisherPunch": FINISHER,
    "kickBarrage": BARRAGE,
}

out = Path(__file__).resolve().parent.parent / 'blockbench' / 'otw.animation.json'
out.write_text(json.dumps({"format_version": "1.8.0", "animations": animations}, indent=2))
print(f'wrote {out}: {", ".join(animations)}')
