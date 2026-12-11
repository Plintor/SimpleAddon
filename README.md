# SimpleAddon

**SimpleAddon** - аддон в котором присуствуют PVP+PVE функции

SP Некоторые функции могут вызвать краш игры.

---

## Совместимость

| Компонент | Версия |
|---|---|
| Minecraft | **1.20.1** |
| Fabric Loader | 0.14.21 |
| Meteor Client | **0.5.4** |
| Java | 17 |
| Baritone | 1.20.1 (для модулей, которым нужен Baritone) |

---

## Что внутри

- **≈476 модулей** в категории `Simple`
- **42 команды**
- **14 элементов HUD**
- Combat: KillAura, CrystalAura, AnchorAura, BedAura, Surround, HoleFill, AutoTrap, CevBreaker и др.
- Movement: PacketFly, ElytraFly, EntityFly, Step, Strafe, TickShift, LongJump и др.
- Render: ESP, Nametags, HoleESP, SkeletonESP, Trajectories, ViewModel, PopRender и др.
- Player: AutoTotem, AutoPot, AutoLog, AutoRespawn, FastUse, NoFall, AntiVanish и др.
- World: Scaffold, AutoTunnel, AutoHighway, AutoWither, Nuker, AutoFarm и др.
- Exploits / Dupes: AnvilDupe, ItemFrameDupe, ShulkerDupe, ToroDupe, PacketMine и др.
- Crash-модули: BookCrash, ContainerCrash, CraftingCrash, EntityCrash, MovementCrash и др.

---

## Источники функций

Ниже перечислено, из каких клиентов, аддонов и сборок пришли соответствующие функции. Названия пакетов и суффиксы модулей сохранены как отсылки к источникам.

| Пакет                       | Аддон                          | Суффикс     | Примеры функций                                                                |
| --------------------------- | ------------------------------ | ----------- | ------------------------------------------------------------------------------ |
| `bananahack`                | BananaHack                     | `BH`        | BedAuraPlus, CrystalAuraPlus, HornAura, SpyglassAimbot, WideScaffold           |
| `bananaplus`                | Banana+                        | `BP`        | AnchorPlus, KillAuraPlus, MonkeFlight, SmartHoleFill, StepPlus, WebNoSlow      |
| `bbcware`                   | BBCWare                        | `BBC`       | DeathCrystal, AutoCity, BedCrafter, ElytraFly, PacketFly, Surround             |
| `bebrahack`                 | BebraHack                      | `BE`        | FanSurround, CevBreaker, PacketHoleFill, PingSpoofer, SilentItem               |
| `bedtrap`                   | BedTrap                        | `BT`        | AutoCrystal, CityBreaker, Burrow, HeadProtect, Phase, SilentCity               |
| `blackout`                  | Blackout                       | `BO`        | AutoCrystalPlus, BedBomb, HoleFill, HoleSnap, PacketFly, ScaffoldPlus          |
| `dinnerools`                | Dinnerools                     | `DT`        | AnchorAuraPlus, CrystalAuraPlus, TntAura, InstaMinePlus, SurroundPlus          |
| `eze`                       | EZE                            | `EZE`       | CrystalAura, KillAura, AutoCity, PacketFly, XrayBruteforce, ServerSpoof        |
| `genesis`                   | Genesis                        | `G`         | AutoSponge, AutoTunnel, HoleESP, NotifierPlus, ViewModel, EyeFinder            |
| `gqrl`                      | GQRL                           | —           | AutoMountDupe, ItemFrameDupe                                                   |
| `gurkens_gadgetry`          | Gurken's Gadgetry              | `GG`        | AutoItemMove, Gurkfly, Gurkwalk, PacketLogger, NoChestRender                   |
| `hentai`                    | Hentai                         | `HE`        | AutoCrystal, AutoCity, HoleFill, HoleSnap, BetaCA, PenisESP                    |
| `higtools`                  | HigTools                       | `HT`        | HighwayBuilderPlus, HandManager, AxisViewer, AfkLogout, HIGPrefix              |
| `ion`                       | Ion                            | `I`         | AnchorAura, AnvilAura, AutoCityPlus, NametagsPlus, PistonAura, SurroundPlus    |
| `linuxlint`                 | LinuxLint                      | `L`         | AutoHighway, AutoWither, FastBreak, FastUse, Scaffold, SurroundPlus            |
| `lmaobox`                   | LmaoBox                        | `L`         | BedAuraPlus, ImprovedAnchorAura, NewSurround, NewSelfTrap, SpeedPlus           |
| `netherbane`                | NetherBane                     | `NB`        | BedBoomer, AutoTunnel, CevBreaker, HoleESP, DamageRender, AutoSponge           |
| `notware`                   | NotWare                        | `NW`        | AntiVanish, AutoRespawn, SurroundPlus, SelfTrapPlus, ChorusPredict             |
| `numbyhack`                 | NumbyHack                      | `NU` / `HU` | AutoLogPlus, BetterPlace, Beyblade, GodBridge, SafetyNet, NoStrip              |
| `reaper`                    | Reaper                         | `R`         | AntiSurround, PacketFly, QuickMend, SelfTrapPlus, Surround, TargetStrafe       |
| `reject`                    | Reject                         | `R`         | AntiVanish, AntiCrash, AutoBedTrap, AutoWither, SpawnProofer, ChatBot          |
| `tanuki`                    | Tanuki                         | `T`         | AntiCrystal, BedrockWalk, PacketFly, FuckedDetector, AutoGriffer               |
| `trouser_streak`            | Trouser Streak                 | `TS`        | AirstrikePlus, BaseFinder, Scaffold, Teleport, VoiderPlus, ShulkerDupe         |
| `vector`                    | Vector                         | `V`         | AntiLagBack, EntityFly, SkeletonESP, StepPlus, TickShift, BowBomb              |
| `venomhack`                 | VenomHack                      | `VH`        | AutoBamboo, NoServerPack, PopCrash, XCarry                                     |
| `zeon`                      | Zeon                           | `3`         | BedAuraPlus, CevBreaker, Custom3CrystalAura, InstantSurround, SmartBedAura     |
| `zewo2`                     | Zewo2                          | `Z2`        | AntiBorder, AutoHorn, EntityFly, GhostBlockFly, GMnotifier, Magnet             |
| `jpe`                       | JPE                            | `J`         | ItemFrameDupe, ShulkerDupe                                                     |
| `vaddon`                    | V-Addon                        | `VA`        | ForceOP, Freeze, NoGravity, PacketLogger, StayLocked                           |
| `orion`                     | Orion                          | `O`         | ChatTweaks, RPC                                                                |
| `fartenware`                | Fartenware                     | `FW`        | ItemFrameInserter, ItemFramePlacer                                             |
| `cunny`                     | Cunny                          | `C`         | GlobalC, PlaceHolderC, SpamC                                                   |
| `bidoof`                    | Bidoof                         | `B`         | Scan                                                                           |
| `chillin_tools`             | Chillin' Tools                 | —           | BlockAim                                                                       |
| `heedi`                     | Heedi                          | `H`         | SprintPlus                                                                     |
| `realistic`                 | Realistic                      | `RE`        | AutoEXPR                                                                       |
| `torodupe`                  | ToroDupe                       | `TD`        | AutoMount, ToroDupe                                                            |
| `obsidianfarm`              | ObsidianFarm                   | —           | ObsidianFarm                                                                   |
| `bedrockminer`              | BedrockMiner                   | —           | BedrockPoop                                                                    |
| `beddestroyer`              | BedDestroyer                   | —           | BedDestroyer                                                                   |
| `antistaff`                 | AntiStaff                      | —           | AntiStaff                                                                      |
| `auto_item_rename`          | AutoItemRename                 | —           | AnvilDupe, AnvilDupeUpdate                                                     |
| `instakill`                 | InstaKill                      | —           | InstaKillModule                                                                |
| `bruh`                      | Bruh                           | `B`         | AutoEZ                                                                         |
| `elytrabot`                 | ElytraBot                      | —           | ElytraBot                                                                      |
| `tpaura`                    | TP-Aura                        | —           | TPAura                                                                         |
| `item_frame_dupe_addon_new` | ItemFrameDupe Addon            | —           | FrameDupeModule                                                                |
| `crash`                     | Собственные краш-модули сборки | —           | AACCrash, BookCrash, ContainerCrash, CraftingCrash, EntityCrash, MovementCrash |

---

## Команды

| Пакет                     | Аддон                    |
| ------------------------- | ------------------------ |
| `commands.eze`            | EZE                      |
| `commands.zewo2`          | Zewo2                    |
| `commands.numbyhack`      | NumbyHack                |
| `commands.notware`        | NotWare                  |
| `commands.trouser_streak` | Trouser Streak           |
| `commands.hentai`         | Hentai                   |
| `commands.alliance`       | Alliance                 |
| `commands.crash`          | Собственные краш-команды |

---

## HUD

| Пакет                 | Аддон            | Примеры                                |
| --------------------- | ---------------- | -------------------------------------- |
| `hud.bananaplus`      | Banana+          | элементы интерфейса Banana+            |
| `hud.hentai`          | Hentai           | элементы интерфейса Hentai             |
| `hud.cunny`           | Cunny            | элемент Cunny                          |
| `hud.dinnertools`     | Dinnerools       | TargetHud                              |
| `hud.meteorextension` | Meteor Extension | дополнительные элементы                |
| `hud.tanuki`          | Tanuki           | элементы Tanuki                        |
| `hud` (корень)        | SimpleAddon      | SimpleHud, NotificationsHud, HudTPAura |

---

## Установка

1. Установите **Fabric Loader 0.14.21** для **Minecraft 1.20.1**.
2. Установите **Meteor Client 0.5.4**.
3. Поместите `SimpleAddon-*.jar` в папку `mods`.
4. Запустите игру и откройте меню Meteor Client — модули будут в категории **Simple**.

---

## Сборка из исходников

Требуется **JDK 17**.

```bash
# Windows
gradlew.bat build

# Linux / macOS
./gradlew build
```

Готовый файл появится в `build/libs/`.

---

## Примечание

SimpleAddon не является официальным проектом Meteor Client. Все права на исходные идеи и реализации принадлежат авторам соответствующих клиентов и аддонов. Сборка представляет собой объединённую и адаптированную версию их функций для Minecraft 1.20.1.
