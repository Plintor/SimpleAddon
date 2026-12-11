package com.simple.addon;

import com.mojang.logging.LogUtils;
import com.simple.addon.commands.*;
import com.simple.addon.commands.crash.CrashItemCommand;
import com.simple.addon.commands.eze.DesyncCommand;
import com.simple.addon.commands.eze.*;
import com.simple.addon.commands.notware.ExploitTeleportCommand;
import com.simple.addon.commands.numbyhack.*;
import com.simple.addon.commands.trouser_streak.BaseFinderCommands;
import com.simple.addon.commands.trouser_streak.NewChunkCounter;
import com.simple.addon.commands.zewo2.*;
import com.simple.addon.hud.HudTPAura;
import com.simple.addon.hud.NotificationsHud;
import com.simple.addon.hud.SimpleHud;
import com.simple.addon.hud.bananaplus.ItemCounter;
import com.simple.addon.hud.bananaplus.TextPresets;
import com.simple.addon.hud.cunny.CoordsPlus;
import com.simple.addon.hud.dinnertools.TargetHud;
import com.simple.addon.hud.hentai.Logo;
import com.simple.addon.hud.hentai.SimpleModuleList;
import com.simple.addon.hud.hentai.WelcomeHud;
import com.simple.addon.hud.meteorextension.DistanceHud;
import com.simple.addon.hud.meteorextension.RadarHud;
import com.simple.addon.hud.tanuki.ProfileHud;
import com.simple.addon.modules.*;
import com.simple.addon.modules.antistaff.AntiStaff;
import com.simple.addon.modules.auto_item_rename.AnvilDupe;
import com.simple.addon.modules.auto_item_rename.AnvilDupeUpdate;
import com.simple.addon.modules.bananahack.*;
import com.simple.addon.modules.bananaplus.*;
import com.simple.addon.modules.bbcware.*;
import com.simple.addon.modules.bebrahack.*;
import com.simple.addon.modules.beddestroyer.BedDestroyer;
import com.simple.addon.modules.bedrockminer.BedrockPoop;
import com.simple.addon.modules.bedtrap.*;
import com.simple.addon.modules.bidoof.ScanB;
import com.simple.addon.modules.blackout.*;
import com.simple.addon.modules.bruh.AutoEZB;
import com.simple.addon.modules.chillin_tools.BlockAim;
import com.simple.addon.modules.crash.*;
import com.simple.addon.modules.cunny.GlobalC;
import com.simple.addon.modules.cunny.PlaceHolderC;
import com.simple.addon.modules.cunny.SpamC;
import com.simple.addon.modules.dinnerools.*;
import com.simple.addon.modules.elytrabot.ElytraBot;
import com.simple.addon.modules.eze.*;
import com.simple.addon.modules.fartenware.ItemFrameInserterFW;
import com.simple.addon.modules.fartenware.ItemFramePlacerFW;
import com.simple.addon.modules.forclient.*;
import com.simple.addon.modules.genesis.*;
import com.simple.addon.modules.genesis.AutoCrystal.AutoCrystalG;
import com.simple.addon.modules.genesis.AutoCrystalRewrite.AutoCrystal2G;
import com.simple.addon.modules.genesis.ChatEncrypt.ChatEncryptG;
import com.simple.addon.modules.genesis.VenomCrystal.AutoCrystalV;
import com.simple.addon.modules.gqrl.AutoMountBPDupe;
import com.simple.addon.modules.gqrl.ItemFrameDupe;
import com.simple.addon.modules.gurkens_gadgetry.*;
import com.simple.addon.modules.gurkens_gadgetry.BedrockESP.BedrockESPGG;
import com.simple.addon.modules.heedi.SprintPlusH;
import com.simple.addon.modules.hentai.*;
import com.simple.addon.modules.higtools.*;
import com.simple.addon.modules.instakill.InstaKillModule;
import com.simple.addon.modules.ion.*;
import com.simple.addon.modules.item_frame_dupe_addon_new.FrameDupeModule;
import com.simple.addon.modules.jpe.ItemFrameDupeJ;
import com.simple.addon.modules.jpe.ShulkerDupeJ;
import com.simple.addon.modules.linuxlint.*;
import com.simple.addon.modules.lmaobox.*;
import com.simple.addon.modules.netherbane.*;
import com.simple.addon.modules.notware.chat.*;
import com.simple.addon.modules.notware.main.*;
import com.simple.addon.modules.numbyhack.*;
import com.simple.addon.modules.obsidianfarm.ObsidianFarm;
import com.simple.addon.modules.orion.ChatTweaksO;
import com.simple.addon.modules.orion.RPCO;
import com.simple.addon.modules.realistic.AutoEXPRE;
import com.simple.addon.modules.reaper.*;
import com.simple.addon.modules.reject.*;
import com.simple.addon.modules.tanuki.*;
import com.simple.addon.modules.torodupe.AutoMountTD;
import com.simple.addon.modules.torodupe.ToroDupeTD;
import com.simple.addon.modules.tpaura.TPAura;
import com.simple.addon.modules.trouser_streak.*;
import com.simple.addon.modules.vaddon.*;
import com.simple.addon.modules.vector.*;
import com.simple.addon.modules.zeon.*;
import com.simple.addon.modules.zewo2.*;
import com.simple.addon.utils.bananaplus.StatsUtils;
import com.simple.addon.utils.blackout.RangeSettings;
import com.simple.addon.utils.numbyhack.PlayerParticle;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.commands.Commands;
import meteordevelopment.meteorclient.systems.hud.Hud;
import meteordevelopment.meteorclient.systems.hud.HudGroup;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;
import meteordevelopment.meteorclient.utils.misc.MeteorStarscript;
import meteordevelopment.starscript.value.ValueMap;
import org.slf4j.Logger;

public class Simple extends MeteorAddon {
    public static final Logger LOG = LogUtils.getLogger();
    public static final Category cat = new Category("Simple");
    public static final HudGroup HUD_GROUP = new HudGroup("SimpleAddon");
    public static final String VERSION = "v0.2.1.2";
//    public static Simple INSTANCE;
    @Override
    public void onInitialize() {
        LOG.info("Initializing SimpleAddon");
        MeteorStarscript.ss.set("simple", new ValueMap()
            .set("kills", StatsUtils::getKills)
            .set("deaths", StatsUtils::getDeaths)
            .set("kdr", StatsUtils::getKDR)
            .set("killstreak", StatsUtils::getKillstreak)
            .set("highscore", StatsUtils::getHighscore)
            .set("crystalsps", StatsUtils::getCrystalsPs)
        );

//        MeteorStarscript.ss.set("meteor", new ValueMap()
//            .set("modules", () -> Value.number(Modules.get().getAll().size()))
//            .set("active_modules", () -> Value.number(Modules.get().getActive().size()))
//            .set("prefix", "123")
//        );


        Commands.get().add(new PingCommand());
        Commands.get().add(new ItemFramePeekCommand());
        Commands.get().add(new StatsCommand());
        Commands.get().add(new UUIDCommand());
        Commands.get().add(new TPSCommand());
        Commands.get().add(new FlyCommand());
        Commands.get().add(new MoneyCommand());
        Commands.get().add(new SkinSaverCommand());
        // Modules

        //AntiStaff
        Modules.get().add(new AntiStaff());
        //Auto Item Rename

        Modules.get().add(new AnvilDupe());
        Modules.get().add(new AnvilDupeUpdate());
        //Bed destroyer

        Modules.get().add(new BedDestroyer());
        //Bidoof
        Modules.get().add(new ScanB());

        //BananaHack
        Modules.get().add(new BananaRPCBH());
        Modules.get().add(new BedAuraPlusBH());
        Modules.get().add(new CrystalAuraPlusBH());
        Modules.get().add(new HornAuraBH());
        Modules.get().add(new IgnoreDeathsBH());
        Modules.get().add(new NoSlowPlusBH());
        Modules.get().add(new SexDupeBH());
        Modules.get().add(new SprintPlusBH());
        Modules.get().add(new SpyglassAimbotBH());
        Modules.get().add(new TargetStrafeBH());
        Modules.get().add(new WideScaffoldBH());
        Modules.get().add(new WobblyAnchorBH());

        //Notifications
        Commands.get().add(new NotificationsCommand());
        Hud.get().register(NotificationsHud.INFO);

        //ElytraBot
        Modules.get().add(new ElytraBot());
        //chillin_tools
        Modules.get().add(new BlockAim());
        //AutoEz
        Modules.get().add(new AutoEZB());

        Modules.get().add(new FrameDupeModule());

        //Realistic
        Modules.get().add(new AutoEXPRE());

        //Banana+
        Modules.get().add(new ArmorMessagesBP());
        Modules.get().add(new XPThrowerBP());
        Modules.get().add(new AnchorPlusBP());
        Modules.get().add(new AntiTrapBP());
        Modules.get().add(new CevBreakerBP());
        Modules.get().add(new MonkeBurrowBP());
        Modules.get().add(new MonkhandBP());
        Modules.get().add(new MonkeTotemBP());
        Modules.get().add(new KillAuraPlusBP());
        Modules.get().add(new QuiverPlusBP());
        Modules.get().add(new ArmorMessagesBP());
        Modules.get().add(new ArmorMessagesBP());
        Modules.get().add(new StepPlusBP());
        Modules.get().add(new StrafePlusBP());
        Modules.get().add(new ReverseStepTimerBP());
        Modules.get().add(new TickShiftBP());
        Modules.get().add(new AutoBuildBP());
        Modules.get().add(new AfkLogBP());
        Modules.get().add(new AntiGlitchBlockBP());
        Modules.get().add(new StrafePlusBP());
        Modules.get().add(new AutoSexBP());
        Modules.get().add(new BindClickExtraBP());
        Modules.get().add(new KillEffectsBP());
        Modules.get().add(new MonkeFlightBP());
        Modules.get().add(new OneClickEatBP());
        Modules.get().add(new BananaRPC());
        Modules.get().add(new SkinBlinkerBP());
        Modules.get().add(new TimeAnimatorBP());
        Modules.get().add(new TwerkBP());
        Modules.get().add(new WebNoSlowBP());
        Hud.get().register(ItemCounter.INFO);
        Hud.get().register(WelcomeHud.INFO);
        Hud.get().register(TextPresets.INFO);


        //BBCWare
        Modules.get().add(new AntiBedBBC());
        Modules.get().add(new AutoCityBBC());
        Modules.get().add(new AutoEzBBC());
        Modules.get().add(new AutoLogBBC());
        //Modules.get().add(new BedCrafterBBC());
        Modules.get().add(new BogeyMan());
        Modules.get().add(new CevBreakerBBC());
        Modules.get().add(new ChatConfigBBC());
        Modules.get().add(new DeathAnchorBBC());
        Modules.get().add(new DeathCrystalBBC());
        Modules.get().add(new ElytraFlyBBC());
        Modules.get().add(new PacketFlyBBC());
        Modules.get().add(new PacketMineBBC());
        Modules.get().add(new PenisESPBBC());
        Modules.get().add(new QuickMendBBC());
        Modules.get().add(new RPCBBC());
        Modules.get().add(new SpeedBBC());
        Modules.get().add(new SurroundBBC());

        //Cunny
        Modules.get().add(new PlaceHolderC());
        Modules.get().add(new SpamC());
        Modules.get().add(new GlobalC());
        Hud.get().register(CoordsPlus.INFO);
        //Modules.get().add(new SurroundC());

        //TPAura addon
        Modules.get().add(new TPAura());
        Hud.get().register(HudTPAura.INFO);

        //06EDs tools (dinnerools)
        Modules.get().add(new AnchorAuraPlusDT());
        Modules.get().add(new ArmorNotifierDT());
        Modules.get().add(new CevBreakerDT());
        Modules.get().add(new CrystalAuraPlusDT());
        Modules.get().add(new DiscordRPCDT());
        Modules.get().add(new FastThrowXPDT());
        Modules.get().add(new InstaMinePlusDT());
        Modules.get().add(new RadiusAutoWalkDT());
        Modules.get().add(new SurroundPlusDT());
        Modules.get().add(new TntAuraDT());
        Hud.get().register(TargetHud.INFO);

        //gqrl
        Modules.get().add(new ItemFrameDupe());
        Modules.get().add(new AutoMountBPDupe());
        //Ion
        Modules.get().add(new AutoXPI());
        Modules.get().add(new SilentPickaxeI());
        Modules.get().add(new SurroundPlusI());
        Modules.get().add(new AnchorAuraI());
        Modules.get().add(new AutoCityPlusI());
        Modules.get().add(new AnvilAuraI());
        Modules.get().add(new AutoBedCraftI());
        Modules.get().add(new BedAuraRewriteI());
        Modules.get().add(new BedDisablerI());
        Modules.get().add(new BurrowPlusI());
        Modules.get().add(new CevBreakerI());
        Modules.get().add(new PistonAuraI());
        Modules.get().add(new SelfTrapPlusI());
        Modules.get().add(new SmartHoleFillI());
        Modules.get().add(new StrafeI());
        Modules.get().add(new SurroundBusterI());
        Modules.get().add(new TacticalLogI());
        Modules.get().add(new BurrowAlertI());
        Modules.get().add(new ArmorAlertI());
        Modules.get().add(new PingSpoofI());
        Modules.get().add(new NoLagBackI());
        Modules.get().add(new NametagsPlusI());
        Modules.get().add(new FunnyCrossbowI());
        Modules.get().add(new EcmeDuperI());
        Modules.get().add(new AntiDesyncI());

        //VAddon
        Modules.get().add(new FidgetSpinnerVA());
        Modules.get().add(new ForceOPVA());
        Modules.get().add(new FreezeVA());
        Modules.get().add(new MultiSpinnerVA());
        Modules.get().add(new NoGravityVA());
        Modules.get().add(new PacketLoggerVA());
        Modules.get().add(new StayLockedVA());

        //NumbyHack
        PlayerParticle.init();
        Modules.get().add(new AutoLogPlusNU());
        Modules.get().add(new BetterPlaceNU());
        Modules.get().add(new BeybladeNU());
        Modules.get().add(new ChatEncryptionNU());
        Modules.get().add(new ChorusExploitNU());
        Modules.get().add(new ConditionToggleNU());
        Modules.get().add(new ConfettiNU());
        Modules.get().add(new FloRidaNU());
        Modules.get().add(new GameSettingsNU());
        Modules.get().add(new GodBridgeNU());
        Modules.get().add(new IgnoreDeathsNU());
        Modules.get().add(new JumpCircleHU());
        Modules.get().add(new NewChunksHU());
        Modules.get().add(new NoStripHU());
        Modules.get().add(new SafeFireHU());
        Modules.get().add(new SafetyNetHU());
        Modules.get().add(new TanukiEgapFinderHU());
        Modules.get().add(new TunnelESPHU());
        Modules.get().add(new WurstGlideHU());
        Commands.get().add(new Trash());
        Commands.get().add(new HeadItem());
        Commands.get().add(new ClearChat());

        //Vector
        Modules.get().add(new TickShiftV());
        Modules.get().add(new StepPlusV());
        Modules.get().add(new RubberbandFlyV());
        Modules.get().add(new ReverseStepBypassV());
        Modules.get().add(new NoFluidV());
        Modules.get().add(new DeathAnimationsV());
        Modules.get().add(new BowBombV());
        Modules.get().add(new AntiPistonPushV());
        Modules.get().add(new EntityFlyV());
        Modules.get().add(new AntiLagBackV());
        Modules.get().add(new SkeletonESPV());
        Modules.get().add(new PopRendererV());
        Modules.get().add(new NoTexturesV());

        //eze
        Modules.get().add(new AACCrashEZE());
        Modules.get().add(new AnchorEZE());
        Modules.get().add(new AntiScreenEZE());
        Modules.get().add(new AntiSurroundEZE());
        Modules.get().add(new AutoCraftEZE());
        Modules.get().add(new AutoSpectreEZE());
        Modules.get().add(new BedrockWalkEZE());
        Modules.get().add(new BoatExecuteEZE());
        Modules.get().add(new BowBombEZE());
        Modules.get().add(new CevBreakerEZE());
        Modules.get().add(new ChatEncryptionEZE());
        Modules.get().add(new ChunkCrashEZE());
        Modules.get().add(new ConfigEZE());
        Modules.get().add(new ConsoleFloodEZE());
        Modules.get().add(new CrystalAuraEZE());
        Modules.get().add(new CustomPacketsEZE());
        Modules.get().add(new EntityFlyEZE());
        Modules.get().add(new EntityPhaseEZE());
        Modules.get().add(new EntityFlyEZE());
        Modules.get().add(new FlightEZE());
        Modules.get().add(new GroupChatEZE());
        Modules.get().add(new InstaMineEZE());
        Modules.get().add(new KillAuraEZE());
        Modules.get().add(new NewChunksEZE());
        Modules.get().add(new NoCollisionEZE());
        Modules.get().add(new NoFallEZE());
        //OreSim не получилось установить библиотеку
        Modules.get().add(new PacketDigitsEZE());
        Modules.get().add(new PacketFlyEZE());
        Modules.get().add(new PacketPlaceEZE());
        Modules.get().add(new PlaceholdersEZE());
        Modules.get().add(new PortalGodModeEZE());
        Modules.get().add(new RubberbandFlyEZE());
        Modules.get().add(new ServerSpoofEZE());
        Modules.get().add(new SmartHoleFillEZE());
        Modules.get().add(new SurroundEZE());
        Modules.get().add(new TPSSyncEZE());
        Modules.get().add(new WorldGuardBypassEZE());
        Modules.get().add(new XrayBruteforceEZE());
        Commands.get().add(new AutoVClipCommand());
        Commands.get().add(new BloatCommand());
        Commands.get().add(new CenterCommand());
        Commands.get().add(new ClearChatCommand());
        Commands.get().add(new DelayCommand());
        Commands.get().add(new DesyncCommand());
        Commands.get().add(new DisconnectCommand());
        Commands.get().add(new ExportCommand());
        Commands.get().add(new GhostCommand());
        Commands.get().add(new HideCommand());
        Commands.get().add(new ReloadBlocksCommand());
        Commands.get().add(new RenameCommand());
        Commands.get().add(new SleepCommand());
        Commands.get().add(new SoftLeaveCommand());

        //HIGTools
        Modules.get().add(new AfkLogoutHT());
        Modules.get().add(new AxisViewerHT());
        Modules.get().add(new HandManagerHT());
        Modules.get().add(new HighwayBuilderPlusHT());
        Modules.get().add(new HIGPrefix());
        Modules.get().add(new RPCHT());

        //3eon
        Modules.get().add(new CityExploit3());
        Modules.get().add(new BedCrafter3());
        Modules.get().add(new AutoLogin3());
        Modules.get().add(new SmartBedAura3());
        Modules.get().add(new CevBreakerTest3());
        Modules.get().add(new Custom3AutoTotem());
        Modules.get().add(new Custom3CrystalAuraV1());
        Modules.get().add(new Custom3CrystalAuraV2());
        Modules.get().add(new ExplosionProtector3());
        Modules.get().add(new ExtraNuker3());
        Modules.get().add(new ExtraSurround3());
        Modules.get().add(new FastBreak3());
        Modules.get().add(new InstaMinePlus3());
        Modules.get().add(new InstaAutoCity3());
        Modules.get().add(new InstantSurround3());
        Modules.get().add(new ItemShrader3());
        Modules.get().add(new LiquidFillerPlus3());
        Modules.get().add(new PacketEXP3());
        Modules.get().add(new PerlTracker3());
        Modules.get().add(new Phase3());
        Modules.get().add(new PopRender3());
        Modules.get().add(new PortalGodMode3());
        Modules.get().add(new SelfTrapPlus3());
        Modules.get().add(new SmartHoleFiller3());
        Modules.get().add(new Strafe3());
        Modules.get().add(new TntTrap3());
        Modules.get().add(new MultiTask3());
        Modules.get().add(new WelcomeChat3());
        //BedTrap
        Modules.get().add(new AntiRespawnLoseBT());
        Modules.get().add(new AutoBuildBT());
        Modules.get().add(new CityBreakerBT());
        Modules.get().add(new CevBreakerBT());
        Modules.get().add(new SilentCityBT());
        Modules.get().add(new HeadProtectBT());
        //Modules.get().add(new AutoCrystalBT());
        Modules.get().add(new StrafeBT());
        Modules.get().add(new OffHandoBT());
        Modules.get().add(new PhaseBT());
        Modules.get().add(new BurrowBT());

        //Trouser Streak
        Modules.get().add(new NewerNewChunksTS());
        Modules.get().add(new BaseFinderTS());
        Modules.get().add(new ShulkerDupeTS());
        Modules.get().add(new LecternCrash());
        Modules.get().add(new TeleportTS());
        Modules.get().add(new AirstrikePlusTS());
        Modules.get().add(new VoiderPlusTS());
        Modules.get().add(new ScaffoldTS());
        Modules.get().add(new AutoDropTS());
        Modules.get().add(new AutoStaircaseTS());
        Modules.get().add(new RedstoneNukerTS());
        Modules.get().add(new AnHeroTS());
        Modules.get().add(new FlightAntikickTS());
        Commands.get().add(new NewChunkCounter());
        Commands.get().add(new BaseFinderCommands());

        //Orion
        Modules.get().add(new ChatTweaksO());
        Modules.get().add(new RPCO());

        //NotWare
        Modules.get().add(new ArmorAlertNW());
        Modules.get().add(new BurrowAlertNW());
        Modules.get().add(new PopCounterNW());
        Modules.get().add(new AnchorAuraNW());
        Modules.get().add(new AnchorAuraRewriteNW());
        Modules.get().add(new AntiVanishNW());
        Modules.get().add(new AutoBedCraftNW());
        Modules.get().add(new AutoBypassNW());
        Modules.get().add(new AutoCityPlusNW());
        Modules.get().add(new AutoCrystalHeadNW());
        Modules.get().add(new AutoCrystalNW());
        Modules.get().add(new AutoFrameDupeNW());
        Modules.get().add(new AutoLoginNW());
        Modules.get().add(new AutoRespawnNW());
        Modules.get().add(new AutoSalDupeNW());
        Modules.get().add(new AutoTNTNW());
        Modules.get().add(new AutoTotemNW());
        Modules.get().add(new AutoWitherNW());
        Modules.get().add(new AutoXPNW());
        Modules.get().add(new BedAuraNW());
        Modules.get().add(new BedDisablerNW());
        Modules.get().add(new BurrowBreakerNW());
        Modules.get().add(new ChorusPredictNW());
        Modules.get().add(new InstaMineBypassNW());
        Modules.get().add(new NametagsPlusNW());
        Modules.get().add(new PacketUseNW());
        Modules.get().add(new PearlPredictNW());
        Modules.get().add(new PingSpoofNW());
        Modules.get().add(new SelfTrapPlusNW());
        Modules.get().add(new SmartHoleFillerNW());
        Modules.get().add(new SoundLocatorNW());
        Modules.get().add(new SurroundPlusNW());
        Commands.get().add(new ExploitTeleportCommand());

        //Tanuki
        Hud.get().register(ProfileHud.PROFILE.info);
        Modules.get().add(new AntiCrystalPhaseT());
        Modules.get().add(new AntiCrystalT());
        Modules.get().add(new AutoGrifferT());
        Modules.get().add(new BedrockWalkT());
        Modules.get().add(new ConfettiT());
        Modules.get().add(new FuckedDetectorT());
        Modules.get().add(new PauseOnUnloadedT());

        //Gurkens Gadgetry
        Modules.get().add(new NoChestRenderGG());
        Modules.get().add(new DubCounterGG());
        Modules.get().add(new AutoItemMoveGG());
        Modules.get().add(new BedrockESPGG());
        Modules.get().add(new GurkwalkGG());
        Modules.get().add(new GurkflyGG());
        Modules.get().add(new PacketLoggerGG());
        Modules.get().add(new FakeCreativeBypassGG());


        //LmaoBox
        Modules.get().add(new AntiBedAuraL());
        Modules.get().add(new Auto32KL());
        //Modules.get().add(new AutoBuildPortalL()); Крашит
        Modules.get().add(new BedAuraPlusL());
        Modules.get().add(new BedAutoCrafterL());
        Modules.get().add(new ImprovedAnchorAuraL());
        Modules.get().add(new FuckedDetectorL());
        Modules.get().add(new ImprovedAnchorL());
        Modules.get().add(new TNTAuraL());
        Modules.get().add(new ImprovedAutoCityL());
        Modules.get().add(new NewSurroundL());
        Modules.get().add(new ImprovedHoleFillerL());
        Modules.get().add(new AutoPotionsL());
        Modules.get().add(new HolePushL());
        Modules.get().add(new ImprovedBedAuraL());
        Modules.get().add(new NewSelfTrapL());
        Modules.get().add(new SoundLocatorLmao());
        Modules.get().add(new SpeedPlusL());
        //Reaper
        Modules.get().add(new TargetStrafeR());
        Modules.get().add(new AntiSurroundR());
        Modules.get().add(new LongJumpR());
        Modules.get().add(new QuickMendR());
        Modules.get().add(new SurroundR());
        Modules.get().add(new SelfTrapPlusR());
        Modules.get().add(new SmartHoleFillR());
        Modules.get().add(new PacketFlyR());
        //Reject
        Modules.get().add(new AntiSpawnpointR());
        Modules.get().add(new AntiCrashR());
        Modules.get().add(new ChatBotR());
        Modules.get().add(new AntiVanishR());
        Modules.get().add(new AutoBedTrapR());
        Modules.get().add(new AutoExtinguishR());
        Modules.get().add(new AutoHighwayR());
        Modules.get().add(new AutoPotR());
        Modules.get().add(new AutoTNTR());
        Modules.get().add(new AutoWitherR());
        Modules.get().add(new CoordLoggerR());
        Modules.get().add(new LavacastR());
        Modules.get().add(new ObsidianFarmR());
        Modules.get().add(new SoundLocatorR());
        Modules.get().add(new SpawnProoferR());
        //Modules.get().add(new AutoBuildRewriteBT()); Крашит
        Modules.get().add(new RenderingR());
        Modules.get().add(new AutoBedTrapR());
        //NetherBane
        Modules.get().add(new AutoTunnelNB());
        Modules.get().add(new HoleESPNB());
        Modules.get().add(new InstaMineBypassNB());
        Modules.get().add(new SilentPickaxeNB());
        Modules.get().add(new TotemParticleNB());
        Modules.get().add(new CustomCrosshairNB());
        Modules.get().add(new DamageRenderNB());
        Modules.get().add(new AutoSpongeNB());
        Modules.get().add(new CevBreakerNB());
        Modules.get().add(new BedBoomerNB());
        Modules.get().add(new LogOutSpotsPlusNB());

        //ForClient
        Modules.get().add(new MassTpaF());
        Modules.get().add(new MassSpamF());
        Modules.get().add(new TunnelESPF());
        Modules.get().add(new CevBreakerF());
        Modules.get().add(new CevBreakerTwoF());
        //InstaKill meteor addon
        Modules.get().add(new InstaKillModule());
        //JpE
        Modules.get().add(new ItemFrameDupeJ());
        Modules.get().add(new ShulkerDupeJ());
        //Linux Lint
        Modules.get().add(new AntiSetHomeL());
        Modules.get().add(new AntiSpamL());
        Modules.get().add(new AutoHighwayL());
        Modules.get().add(new AutoLeaveL());
        Modules.get().add(new AutoLoginL());
        Modules.get().add(new AutoPortalBuilderL());
        Modules.get().add(new AutoTNTL());
        Modules.get().add(new AutoTotemPLUSL());
        Modules.get().add(new AutoWitherL());
        Modules.get().add(new FishL());
        Modules.get().add(new KamiElytraFlyL());
        Modules.get().add(new FastBreakL());
        Modules.get().add(new FastUseL());
        Modules.get().add(new NukerL());
        Modules.get().add(new ScaffoldPL());
        Modules.get().add(new SurroundPL());
        Modules.get().add(new PhaseL());
        Modules.get().add(new SoundLocatorL());
        //BebraHack addon
        Modules.get().add(new FanSurroundBE());
        Modules.get().add(new PingSpooferBE());
        Modules.get().add(new CevBreakerBE());
        Modules.get().add(new NotificationsBE());
        Modules.get().add(new FanSurroundBE());
        Modules.get().add(new PacketHoleFillBE());
        Modules.get().add(new VillagerRollerBE());
        Modules.get().add(new sphereBE());
        Modules.get().add(new SilentItemBE());
        //BlackOut
        Modules.get().add(new AntiAimBO());
        Modules.get().add(new AutoCraftingTableBO());
        Modules.get().add(new AutoCrystalPlusBO());
        Modules.get().add(new AutoCrystalRewriteBO());
        Modules.get().add(new RangeSettings());
        Modules.get().add(new AutoEzBO());
        Modules.get().add(new CrystalBaitBO());
        Modules.get().add(new BedBombBO());
        Modules.get().add(new PacketFlyBO());
        Modules.get().add(new ScaffoldPlusBO());
        Modules.get().add(new SurroundPlusBO());
        Modules.get().add(new HoleFillBO());
        Modules.get().add(new HoleSnapBO());
        Modules.get().add(new SelfTrapPBO());
        Modules.get().add(new StrafeBO());
        //BedrockMiner
        Modules.get().add(new BedrockPoop());

        //Genesis
        Modules.get().add(new AutoCrystalG());
        Modules.get().add(new AutoCrystal2G());
        Modules.get().add(new AutoCrystalV());
        Modules.get().add(new ArmorMessagesG());
        Modules.get().add(new BlockSelectionV3G());
        Modules.get().add(new BogeyMan());
        Modules.get().add(new PacketMineBBC());
        Modules.get().add(new QuickMendBBC());
        Modules.get().add(new ChatEncryptG());
        Modules.get().add(new RPCG());
        Modules.get().add(new NotifierPlusG());
        Modules.get().add(new AutoSpongeG());
        Modules.get().add(new AutoXPG());
        Modules.get().add(new AutoTunnelG());
        Modules.get().add(new EyeFinderG());
        Modules.get().add(new LogOutG());
        Modules.get().add(new OneClickEatG());
        Modules.get().add(new ViewModelG());
        Modules.get().add(new TotemParticleG());
        Modules.get().add(new CircleESPG());
        Modules.get().add(new CoolRenderPlusG());
        Modules.get().add(new HoleESPG());
        Modules.get().add(new LogOutSpotsPlusG());

        //Heedi
        Modules.get().add(new SprintPlusH());

        //HentaiAddon
        Modules.get().add(new AutoCityHE());
        Modules.get().add(new AutoCrystalHE());
        Modules.get().add(new BetaCAHE());
        Modules.get().add(new CevBreakerHE());
        Modules.get().add(new CustomFOVHE());
        Modules.get().add(new HoleFillHE());
        Modules.get().add(new HoleRenderHE());
        Modules.get().add(new HoleSnapHE());
        Modules.get().add(new PenisESPHE());
        Hud.get().register(Logo.INFO);
        Hud.get().register(SimpleModuleList.INFO);
        Hud.get().register(WelcomeHud.INFO);
        Commands.get().add(new CenterCommand());

        //MeteorExtension
        Hud.get().register(DistanceHud.INFO);
        Hud.get().register(RadarHud.INFO);


        //FartenWare
        Modules.get().add(new ItemFrameInserterFW());
        Modules.get().add(new ItemFramePlacerFW());

        //Meteor Crash addon
        Modules.get().add(new AACCrash());
        Modules.get().add(new BookCrash());
        Modules.get().add(new ContainerCrash());
        Modules.get().add(new CraftingCrash());
        Modules.get().add(new CreativeCrash());
        Modules.get().add(new EntityCrash());
        Modules.get().add(new ErrorCrash());
        Modules.get().add(new InteractCrash());
        Modules.get().add(new LecternCrash());
        Modules.get().add(new MessageLagger());
        Modules.get().add(new MovementCrash());
        Modules.get().add(new PacketSpammer());
        Modules.get().add(new SequenceCrash());
        Commands.get().add(new CrashItemCommand());
        //ObsidianFarmAddon
        Modules.get().add(new ObsidianFarm());
        //ToroDupe
        Modules.get().add(new AutoMountTD());
        Modules.get().add(new ToroDupeTD());

        //3ewo2
        Modules.get().add(new AntiBorderZ2());
        Modules.get().add(new AntiScreenZ2());
        Modules.get().add(new AntiSpawnpointZ2());
        Modules.get().add(new AutoHornZ2());
        Modules.get().add(new chatfilterbypassZ2());
        Modules.get().add(new EntityFlyZ2());
        Modules.get().add(new FakeAttackZ2());
        Modules.get().add(new GhostBlockFlyZ2());
        Modules.get().add(new GhostModeZ2());
        Modules.get().add(new GMnotifierZ2());
        Modules.get().add(new MagnetZ2());
        Modules.get().add(new NoChatFormattingZ2());
        Modules.get().add(new NoClearChatZ2());
        Modules.get().add(new NoSwingZ2());
        Modules.get().add(new RainbowArmorZ2());
        Modules.get().add(new SleepDetectorZ2());
        Modules.get().add(new SoundCoordLoggerZ2());
        Modules.get().add(new WorldGuardBypassZ2());
        Commands.get().add(new CheckCMD());
        Commands.get().add(new ClearInventoryCommand());
        Commands.get().add(new CrashItemCommand());
        Commands.get().add(new CreativeBanCommand());
        Commands.get().add(new CreativeKickAllCommand());
        Commands.get().add(new DesyncCommand());
        Commands.get().add(new DisableVehicleGrav());
        Commands.get().add(new HologramCommand());
        Commands.get().add(new ImageBookCommand());
        Commands.get().add(new ImageLoreCommand());
        Commands.get().add(new TrashCommand());

        //
        Modules.get().add(new ItemFrameDupe2());
        Modules.get().add(new ItemFrameDupe3());
        Modules.get().add(new PenisESP());
        Modules.get().add(new ItemFrameDupet());
        Modules.get().add(new SetBoatYaw());
        // HUD
        Hud.get().register(SimpleHud.INFO);
    }

    @Override
    public void onRegisterCategories() {
        Modules.registerCategory(cat);
    }

    @Override
    public String getPackage() {
        return "com.simple.addon";
    }
}
