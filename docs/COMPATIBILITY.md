# 模组兼容（Fabric 26.4）

Buildup Vitals 只需要 Fabric Loader 和 Fabric API。单独游玩时，40 种原版食物都有默认档案。

## 农夫乐事重织版

推荐安装 [Farmer’s Delight Refabricated 26.4-3.6.31](https://modrinth.com/mod/farmers-delight-refabricated/version/FFcgfh80)，也支持 [26.4-3.6.30](https://modrinth.com/mod/farmers-delight-refabricated/version/jze52q20)。启动游戏后，80 种食物和饮品的档案会自动启用，无需另装数据包。

- 喝下鸡汤后，「滋养」会替换「调养」或「振奋」，持续时间沿用农夫乐事的设定。
- 吃原版蘑菇煲时，只会获得「调养」。积食期间继续吃料理，无法积累恢复储备或刷新主餐增益。
- 服主可以用 `/buildupvitals food profile farmersdelight:chicken_soup` 检查鸡汤档案。默认应显示 `fallback=false` 和 `recovery.health=3.0`。

## 从 26.3 升级

截至 2026 年 12 月 13 日，森罗物语重织版（厨房、酒馆、下界、末地）、More Delight、Delight Lib 和 Thirst Was Taken 2 还没有适用于 Fabric 26.4 的公开版本。此分支保留了已有食物档案，暂未验证这些模组的特殊吃法、料理效果和补水功能。

如果旧世界依赖这些模组，建议继续用原来的 26.3 实例游玩。等对应版本发布后，再用存档副本测试升级。请勿直接把 26.3 的模组文件放进 26.4 实例。
