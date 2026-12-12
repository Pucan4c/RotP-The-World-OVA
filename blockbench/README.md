# The World OVA — проект для Blockbench

Здесь лежит модель стенда The World OVA, выгруженная прямо из `OTWModel.java`
(скрипт `tools/export_otw_bbmodel.py`, запускать после любых правок геометрии):

| Файл | Что это |
|---|---|
| `the_world_ova.bbmodel` | модель стенда для Blockbench (формат **Modded Entity**), 55 костей, 71 куб |
| `the_world_ova.png` | текстура стенда (128×128), та же, что в моде |
| `otw.animation.json` | стартовый набор анимаций в формате gecko/Blockbench (`tools/make_animations_json.py`) |

## Как открыть

Blockbench 4.x → **File → Open Model** → `the_world_ova.bbmodel`.
Формат уже выставлен в Modded Entity, текстура подхватится сама. Анимации:
вкладка **Animate** → **File → Import Animation** → `otw.animation.json`.

Кости названы точно как части модели и как их ждёт RotP: `root`, `head`, `body`,
`upperPart`, `torso`, `leftArm`, `leftForeArm`, `rightArm`, `rightForeArm`,
`leftLeg`, `leftLowerLeg`, `rightLeg`, `rightLowerLeg` (+ декоративные мелочи
вроде `heartCube1`, `beltLeft`).

## Как это попадает в мод

1. Делаешь клип в Blockbench, экспортируешь **File → Export Animations → Export
   as .animation.json** (gecko-формат, тот же, что у `otw.animation.json`).
2. Кладёшь его в мод как
   `src/main/resources/assets/rotp_otw/animations/otw.animation.json`.
3. RotP сам подхватывает такой файл по имени модели (`otw`) и **полностью
   заменяет** им «легаси»-анимации из `OTWModel.java` — перекомпилировать позы
   руками не нужно.

Имена клипов = id поз RotP:

| Клип | Когда играет |
|---|---|
| `idle` | стойка (loop) |
| `block` | блок |
| `kick` | удар ногой (`The World Kick`) |
| `barrage` | обычный барраж руками |
| `kickBarrage` | барраж ногами (поза `OTWKickBarrage.KICK_BARRAGE`) |
| `heavyPunch` | тяжёлый удар |
| `finisherPunch` | финишер smash (кувырок + удар сверху прямой ногой) |
| `timeStop` | тайм-стоп |
| `timeBreaker` | DIE! (поза `OTWUltraPunch.ULTRA_PUNCH`) |
| `summon1`, `summon2`, … | появление стенда |

Если в файле нет какого-то клипа — для этой позы остаётся анимация из кода
(сейчас в `otw.animation.json` уже есть `idle` (1:1 как у обычного The World),
`block`, `timeStop`, `timeBreaker`, `finisherPunch`, `kickBarrage`).

## Соглашения модели

- 1 куб = 1 пиксель, `+y` — вверх, `-z` — вперёд (Minecraft Box UV, `box_uv: false`).
- Ось `body` = таз, `upperPart` — торс относительно таза, `head` в этой модели
  отдельная корневая кость (как и в коде), поэтому при сильных наклонах торса
  голову надо анимировать вместе с ним.
- `root` — кость над всем стендом; в оригинальном `idle` The World она покачивается
  на ±0.75 px, это и есть «дыхание» стойки.
- В финишере `head` крутится вместе с `body` (в моде голова — отдельная корневая часть,
  код переносит её по формуле шеи; в Blockbench просто повторяй поворот корпуса).
