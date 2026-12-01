# 模组兼容（Fabric 26.3）

Buildup Vitals 可以单独游玩。安装 Java 25、Fabric Loader 0.19.5 或更高版本，以及适用于 Minecraft 26.3 的 [Fabric API](https://modrinth.com/mod/fabric-api)。下列模组都可按需选装，对应的食物数据包会自动启用。

## 农夫乐事

- **农夫乐事重织版（Farmer's Delight Refabricated）** 支持 `26.3-3.6.27` 和 `26.3-3.6.30`。80 项食物和饮品有默认档案。料理带来的「滋养」占用一个主餐增益位置，吃蘑菇煲时也只会获得一种主餐增益。[下载农夫乐事](https://modrinth.com/mod/farmers-delight-refabricated)
- **More Delight** 的 31 种食物沿用这套规则。安装上面任一版农夫乐事，再安装 More Delight 和 Delight Lib，两者都选择 `26.09.16-26.3-fabric`。[More Delight](https://modrinth.com/mod/more-delight) · [Delight Lib](https://modrinth.com/mod/delight-lib)

## 森罗物语

各模块请选择带 `fabric+mc26.3` 的重织版。右栏版本会额外调整特殊吃法和料理效果。中栏版本会加载食物档案，普通食物按档案记录饮食和恢复量，特殊效果按森罗自身的规则运行。

| 模块 | 已核对食物档案的新版 | 同时适配特殊吃法和效果的版本 |
| --- | --- | --- |
| [森罗厨房](https://modrinth.com/mod/kaleidoscope-cookery-refabricated) | 1.7.0.3（130 项） | 1.6.0.3，多口料理按口结算，「活力」占用主餐增益位置 |
| [酒馆](https://modrinth.com/mod/kaleidoscope-tavern-refabricated) | 1.2.0.15（50 项） | 1.2.0.11，饮酒只结算一次，治疗酒和鸡尾酒提供的治疗计入恢复储备 |
| [下界](https://modrinth.com/mod/kaleidoscope-nether-refabricated) | 1.1.15（85 项） | 1.1.13，分口结算摆盘料理，并调整「星之祝福」和「绯红」 |
| [末地](https://modrinth.com/mod/kaleidoscope-end-refabricated) | 1.1.0.2（44 项） | 1.0.16，分口结算摆盘料理，并调整龙料理和「虚空侵蚀」 |

厨房 1.7.0.3 的苹果、甜浆果、发光浆果、紫颂果和猪儿虫都有普通串与裹糖串，吃完返还木棍。下界和末地还需要森罗厨房及 [Forge Config API Port 的 Fabric 26.3.1 版](https://modrinth.com/mod/forge-config-api-port/version/JpKvrr9J)。要让摆盘料理按口结算，请使用右栏对应的扩展版本，搭配厨房 1.6.0.3。

## 口渴与食物提示

**Thirst Was Taken 2（TWT2）** 提供口渴条。按你使用的厨房版本选择组合。[下载 TWT2](https://modrinth.com/mod/thirst-was-taken-2)

- **厨房 1.7.0.3 搭配 TWT2 1.12.0+26.3** 时，十种串使用 TWT2 的原生补水规则。例如普通苹果串恢复 4 点口渴值、2 点水分储备，普通猪儿虫串两项均为 0。你在 TWT2 配置里给这些物品设置的数值优先。**厨房 1.7.0.3 与 TWT2 1.6.2+26.3 同装会导致游戏启动失败。**
- **TWT2 1.6.2+26.3** 支持 Buildup 的完整补水适配，可以单独搭配 Buildup，也可以和右栏的森罗版本一起用。TWT2 黑名单优先，其次取 Buildup 食物档案的补水量。满水且还有水分储备时，自然回血有 15% 的速度加成，最快每半秒回一次血。

想在进食前查看饥饿值和饱和度，可以安装 [AppleSkin](https://modrinth.com/mod/appleskin)。搭配 TWT2 1.6.2 时，水滴提示沿用 TWT2 的显示设置。AppleSkin 的爱心预览按原版回血计算，Buildup 的食物恢复量请看物品提示。
