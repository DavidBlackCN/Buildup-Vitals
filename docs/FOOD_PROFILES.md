# 用数据包调整食物

下面这个例子把蘑菇煲的基础恢复量从 3 HP 调到 4 HP（两颗心），保留原有的调养、补水和饮食分类。玩家吃完后，恢复量进入储备，再逐步回血。多人游戏只需把数据包装在服务端。

## 创建数据包

在世界存档的 `datapacks` 下新建 `my_foods` 文件夹，放入这两个文件。打成 ZIP 时，`pack.mcmeta` 应在压缩包根目录。

```text
my_foods/
├── pack.mcmeta
└── data/buildup_vitals/buildup_vitals/food_profiles/mushroom_stew.json
```

**pack.mcmeta** 适用于 Minecraft 26.3 的数据包格式 121.0。

```json
{
  "pack": {
    "description": "自定义食物恢复量",
    "min_format": [121, 0],
    "max_format": [121, 0]
  }
}
```

**mushroom_stew.json** 与内置蘑菇煲档案同路径，会整份替换它。以后只调恢复量，改 `health` 即可。

```json
{
  "schema_version": 1,
  "selector": { "item": "minecraft:mushroom_stew" },
  "quality": "meal",
  "recovery": { "health": 4 },
  "hydration": { "thirst": 6, "quenched": 4 },
  "diet": { "categories": ["vegetable"], "variety_group": "minecraft:mushroom_stew" },
  "traits": ["soup", "warm"],
  "meal_benefit": "buildup_vitals:restorative"
}
```

## 在游戏里验证

用管理员权限执行 `/reload`，再用 `/datapack list enabled` 确认 `file/my_foods` 已启用。如果包只出现在可用列表中，执行 `/datapack enable "file/my_foods" last`。

执行 `/buildupvitals food profile minecraft:mushroom_stew`。看到 `pack=file/my_foods`、`fallback=false` 和 `recovery.health=4.0` 就说明新档案已生效。下次进食时会使用新值。想恢复默认值，删除自定义档案并再次 `/reload`。

## 字段怎么填

只有 `schema_version`（填整数 `1`）和 `selector` 必填。物品、标签、增益和分组的 ID 都要带命名空间，如 `minecraft:apple`。完整字段、类型和取值范围见 [JSON Schema](food-profile.schema.json)。

| 字段 | 用途 |
|---|---|
| `selector.item` / `selector.tag` | 二选一。要批量匹配标签，写 `"selector": { "tag": "my_foods:fruit" }`，省去 `#`。标签文件放在 `data/my_foods/tags/item/fruit.json`。 |
| `quality`、`meal_benefit` | 品质可填 `basic`、`prepared`、`meal`、`feast`，对应原生主增益的基础时长为 30、60、120、180 秒。增益可填调养 `buildup_vitals:restorative` 或振奋 `buildup_vitals:invigorated`。省略 `meal_benefit` 时，档案不授予主增益。 |
| `recovery.health` | 加入恢复储备的基础 HP，默认 0，可填非负小数。内置食物常用 1–6 HP。 |
| `consumption.speed` | `normal`、`quick`、`fast` 分别是 32、21、16 tick。省略时沿用物品原本的进食时间。 |
| `hydration.thirst`、`hydration.quenched` | 补水和水分储备，填非负整数，默认均为 0。实际生效方式取决于口渴模组版本，见下文。 |
| `diet.categories`、`diet.variety_group` | 分类可从 `protein`、`grain`、`vegetable`、`fruit`、`dairy`、`sweet` 中选多项。给几种相近的食物填同一个分组 ID，饮食记忆就会把它们计入同一组。默认按物品 ID 分组。 |
| `traits` | 可查询的描述标签，如 `soup`、`warm`。标签本身没有玩法效果。 |
| `overrides.hunger`、`overrides.saturation` | 两个预留字段。当前版本会保存、显示所填的值，进食时仍按物品自身的饥饿值和饱和度结算。 |
| `priority` | 默认 0。同一数据包里的多份同类规则命中时，数值较大的优先。 |

## 哪份档案生效

同路径文件由优先级较高的数据包整份替换，省略的字段取默认值。自建档案也可放在 `data/my_foods/buildup_vitals/food_profiles/<名称>.json`。查询时，它的档案 ID 会显示为 `my_foods:<名称>`。

不同路径的档案同时命中时，先选具体物品，再选标签。同类规则先比数据包顺序，再比 `priority`，最后取完整档案 ID 按字典序较小的一份。若查询来源不对，先看结果里的 `pack` 和 `selector`。若显示 `fallback=true`，到服务端 `logs/latest.log` 查文件名、物品 ID 和 JSON 报错。

## 调整补水

- **Thirst Was Taken 2 1.6.2+26.3** 会先检查黑名单，再按 Buildup 档案里的 `hydration` 结算。匹配到档案时，`0/0` 也会覆盖 TWT2 的配置。要调整示例蘑菇煲的补水，改 `mushroom_stew.json` 即可。
- **TWT2 1.12.0+26.3** 用自己的 `drinks` 数据读取森罗厨房 1.7 的十种串食。要改串食的实际补水，打开 Buildup Vitals 的 JAR，在 `resourcepacks/kaleidoscope_cookery_skewers/` 下找到 `data/buildup_vitals/thirstwastaken2/drinks/cookery_skewers.json`。把文件按 `data/` 开始的路径复制到自己的包里，保留完整的 `values` 列表，再改对应物品的 `thirst` 和 `quenched`。例如苹果串默认是 `4/2`。同时修改对应食物档案的 `hydration`，可让 Buildup 的查询值与实际补水一致。
