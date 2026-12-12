# Buildup Vitals

Buildup Vitals 是 Minecraft 26.4 的 Fabric 生存模组。受伤时，一块熟牛排能提供半颗心的基础恢复，一碗蘑菇煲能提供一颗半心，还会让你进入「调养」状态，加快食物回血。把鼠标放到食物上，就能看到该带哪一种出门。

## 安装

1. 准备 Minecraft Java 版 **26.4**、Java **25**、Fabric Loader **0.20.1 或更高版本**和 [Fabric API 0.169.3+26.4](https://modrinth.com/mod/fabric-api/version/QTMtwM7B)。
2. 登录 GitHub，打开 [26.4 分支的构建记录](https://github.com/DavidBlackCN/Buildup-Vitals/actions/workflows/build.yml?query=branch%3A26.4)，在最近一次成功的构建中下载并解压 `Buildup-Vitals-Artifacts`。把 `buildup_vitals-0.1.0-alpha.1+26.4.jar` 和 Fabric API 放入游戏实例的 `mods` 文件夹。
3. 用 Fabric 启动游戏。联机时，服务端和玩家客户端都安装同一版。可选装[农夫乐事重织版](docs/COMPATIBILITY.md)，它的食物数据会自动启用。

从 26.3 升级前先备份存档。如果存档里有尚未发布 26.4 版的模组，请保留原实例，等这些模组更新后再迁移。

## 吃什么，什么时候吃

- **受伤后吃熟食。** 提示中的恢复量会进入储备，再逐步变成生命值。两点生命值（HP）等于一颗心。
- **远行时换着吃。** 最近十次进食都会计入饮食记录。一路只吃面包仍能获得面包的基础收益，带上水果和其他料理还能获得多样性奖励。
- **吃撑了就停一会儿。** 饥饿条满了也能继续吃，超出空位的食物点数会累积。进入「积食」后，吃东西会变慢，食物回血也会暂停。

[玩家指南](docs/GAMEPLAY.md) 说明自然回血、料理增益和积食怎样生效。[兼容模组与版本](docs/COMPATIBILITY.md) 列出了可选模组的适用版本和升级注意事项。

服主可以用数据包调整食物数值，重载后用 `/buildupvitals food profile minecraft:mushroom_stew` 查看最终生效的档案。示例见[自定义食物数据](docs/FOOD_PROFILES.md)。

[更新记录](UPDATE_NOTES.md) · [MIT 许可证](LICENSE)
