# The World OVA — проект для Blockbench

Здесь лежит модель стенда The World OVA, выгруженная прямо из `OTWModel.java`
(скрипт `tools/export_otw_bbmodel.py`, запускать после любых правок геометрии):

| Файл | Что это |
|---|---|
| `the_world_ova.bbmodel` | проект модели: 55 групп-костей, 71 элемент, текстура внутри файла, клипы в вкладке Animate |
| `the_world_ova.png` | текстура стенда (128×128), та же, что в моде |
| `otw.animation.json` | те же клипы в gecko-формате (`tools/make_animations_json.py`) |
| `bones.json` | id костей (uuid) — по ним клипы привязаны к группам |
| `reference_the_world_anims.bbmodel` | эталон из папки OVA pics: проект с уже импортированными клипами TW |
| `the_world_ova_anims.bbmodel` | готовый проект: модель OVA + клипы TW + родные `finisherPunch`, `timeStop` |
| `the_world_for_bbmodel.animation.json` | 12 клипов TW файлом, кости подогнаны под обычную модель |
| `otw_twclips.animation.json` | те же клипы файлом для OVA-модели |
| `kick_barrage_source.bbmodel` | исходник клипа `kickBarrage`, анимированный вручную в проекте обычного TW |
| `tools/import_clip.py` | перенос клипа из сохранённого проекта в проект OVA (кости привязываются заново по uuid групп) |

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

`tools/make_tw_clips.py` переносит клипы The World в проект так же, как это сделано в
`reference_the_world_anims.bbmodel` (проект «the world gecko anims» из папки OVA pics):
аниматоры привязаны к uuid групп, значения лежат в `data_points` строками, у части
клипов есть `timeline`-скрипты, у головы — `query.head_x_rotation`/`y`.

Что скрипт делает по образцу эталона:

- кости сопоставляет с проектом: `leftArm` ↔ `leftArmBone` (в обычной модели конечности
  называются так), поэтому один и тот же файл клипов годится для обеих моделей;
- кости `*XRot` оставляет как есть — в игре через них поворачиваются конечности.
  В эталоне они нулевые, кроме `barrage`, где руки повторяют наклон головы;
- в OVA-проект добавляет недостающие группы `leftArmXRot`/`rightArmXRot`/
  `leftLegXRot`/`rightLegXRot` (прослойка над конечностью, как кость в игре);
- объявляет `query.head_x_rotation` и `query.head_y_rotation` как переменные проекта.

Результат:

- `the_world_ova_anims.bbmodel` — готовый проект: модель OVA, 71 куб, 14 клипов
  (12 из обычного TW + `finisherPunch` и `timeStop`).
- `the_world_for_bbmodel.animation.json` — те же 12 клипов файлом, для импорта;
- `otw_twclips.animation.json` — то же для OVA-модели без групп `*XRot`.

Сверка с эталоном: у всех 12 клипов набор анимируемых костей совпадает, значения
ключей численно совпадают, инверсия осей не нужна (эталон хранит значения как в файле).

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
