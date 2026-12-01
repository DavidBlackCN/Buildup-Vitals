# Buildup Vitals

Buildup Vitals 是 Minecraft 26.3 的 Fabric 生存模组。受伤时，一块熟牛排能提供半颗心的基础恢复，一碗蘑菇煲能提供一颗半心，还会让你进入「调养」状态，加快食物回血。把鼠标放到食物上，就能看到该带哪一种出门。

## 安装

1. 准备 Minecraft Java 版 **26.3**、Java **25** 和 Fabric Loader **0.19.5 或更高版本**。本项目使用的 Fabric API 版本为 `0.161.0+26.3`。
2. 当前版本为 `0.1.0-alpha.1`。登录 GitHub，打开最近一次成功的 [构建记录](https://github.com/DavidBlackCN/Buildup-Vitals/actions/workflows/build.yml)，下载并解压 `Buildup-Vitals-Artifacts`。把其中的 `buildup_vitals-0.1.0-alpha.1.jar` 和对应的 [Fabric API](https://modrinth.com/mod/fabric-api) 放入游戏实例的 `mods` 文件夹。
3. 用 Fabric 启动游戏。联机时，服务端和玩家客户端都安装同一版。农夫乐事、森罗物语和口渴模组可按整合包需要另行安装，内置食物数据会自动启用。

## 吃什么，什么时候吃

- **受伤后吃熟食。** 提示中的恢复量会进入储备，再逐步变成生命值。两点生命值（HP）等于一颗心。
- **远行时换着吃。** 最近十次进食都会计入饮食记录。一路只吃面包仍能获得面包的基础收益，带上水果和其他料理还能获得多样性奖励。
- **吃撑了就停一会儿。** 饥饿条满了也能继续吃，超出空位的食物点数会累积。进入「积食」后，吃东西会变慢，食物回血也会暂停。

[玩家指南](docs/GAMEPLAY.md) 说明自然回血、料理增益和积食怎样生效。[兼容模组与版本](docs/COMPATIBILITY.md) 列出各模组的推荐搭配，以及哪些版本支持串食补水、酒类或摆盘料理。

服主可以用数据包调整食物数值，重载后用 `/buildupvitals food profile minecraft:mushroom_stew` 查看最终生效的档案。示例见[自定义食物数据](docs/FOOD_PROFILES.md)。

[更新记录](UPDATE_NOTES.md) · [MIT 许可证](LICENSE)
