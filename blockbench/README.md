# The World OVA — проект для Blockbench

Здесь лежит модель стенда The World OVA, выгруженная прямо из `OTWModel.java`
(скрипт `tools/export_otw_bbmodel.py`, запускать после любых правок геометрии):

| Файл | Что это |
|---|---|
| `the_world_ova.bbmodel` | проект модели: 55 групп-костей, 71 элемент, текстура внутри файла, клипы в вкладке Animate |
| `the_world_ova.png` | текстура стенда (128×128), та же, что в моде |
| `otw.animation.json` | те же клипы в gecko-формате (`tools/make_animations_json.py`) |
| `bones.json` | id костей (uuid) — по ним клипы привязаны к группам |
| `the_world_for_bbmodel.animation.json` | все 13 клипов обычного The World, имена костей подогнаны под проект обычного TW |
| `otw_twclips.animation.json` | те же 13 клипов под OVA + родной `finisherPunch` |

## Как открыть

Blockbench 4.x → **File → Open Model** → `the_world_ova.bbmodel`. Текстура уже вшита в
проект, клипы лежат во вкладке **Animate**. Отдельно импортировать `otw.animation.json`
не нужно — он для сборки поз в коде.

Проект собран как обычная модель: части — это группы (`head`, `body`, `upperPart`,
`torso`, …), геометрия — отдельные элементы с координатами от центра модели. Кости с
поворотом (сердечки, кабели, ремни) имеют и группу, и сам элемент с `rotation`, поэтому
в Blockbench они крутятся как в игре.

Кости названы точно как части модели и как их ждёт RotP: `root`, `head`, `body`,
`upperPart`, `torso`, `leftArm`, `leftForeArm`, `rightArm`, `rightForeArm`,
`leftLeg`, `leftLowerLeg`, `rightLeg`, `rightLowerLeg` (+ декоративные мелочи
вроде `heartCube1`, `beltLeft`).

## Анимации обычного The World

`tools/make_tw_animation_json.py` собирает из оригинального `the_world.animation.json`
два файла — оба с уже вычищенными служебными костями `*XRot` (у них нули, в Blockbench
этих костей нет; в `barrage` руки через Molang повторяли наклон головы, в проекте эта
связка свёрнута в ноль, в игре она вернулась бы к нулю к концу клипа):

- `the_world_for_bbmodel.animation.json` — для проекта обычного TW. В нём руки и ноги
  называются `leftArmBone`/`rightArmBone`/`leftLegBone`/`rightLegBone`, поэтому дорожки
  переименованы; без этого импортированный клип двигал бы только корпус и предплечья.
- `otw_twclips.animation.json` — для OVA. Кости уже совпадают (`leftArm`, `leftLeg`, …),
  а имена клипов приведены к позам мода: `kick` → `kickBarrage` (в OVA поза называется
  `kickBarrage`). Цифры в конце RotP склеивает сам: `attack1`/`attack2` → поза `attack`,
  `summon1`/`summon2` → поза `summon`.

Клипы `armsOnly_attack1/2` в OVA не сыграют: у мода нет режима «только руки» для этой позы.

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
