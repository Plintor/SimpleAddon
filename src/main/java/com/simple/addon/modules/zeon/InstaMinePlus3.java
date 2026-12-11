package com.simple.addon.modules.zeon;

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.entity.player.StartBreakingBlockEvent;
import meteordevelopment.meteorclient.events.packets.PacketEvent;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.settings.*;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.Rotations;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.Items;
import net.minecraft.item.PotionItem;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

import java.util.Arrays;

public class InstaMinePlus3 extends Module {

	private final SettingGroup sgBreak = settings.createGroup("Break");
	private final SettingGroup sgPause = settings.createGroup("Pause");
	private final SettingGroup sgMisc = settings.createGroup("Misc");

	private final Setting<Integer> delay = sgBreak.add(new IntSetting.Builder()
			.name("break-delay")
			.description("Break delay in ticks.")
			.defaultValue(0)
			.min(0)
			.sliderMax(100)
			.build()
			);

	private final Setting<Integer> delay2 = sgBreak.add(new IntSetting.Builder()
			.name("bypass-delay")
			.description("Twice delay to break the block.")
			.defaultValue(0)
			.min(0)
			.sliderMax(100)
			.build()
			);

	private final Setting<Integer> delay3 = sgBreak.add(new IntSetting.Builder()
			.name("packet-speed")
			.description("Twice delay to break the block.")
			.defaultValue(0)
			.min(0)
			.sliderMax(16)
			.build()
			);

    private final Setting<Boolean> pauseOnEat = sgPause.add(new BoolSetting.Builder()
            .name("pause-on-eat")
            .description("Pauses while eating.")
            .defaultValue(true)
            .build()
    );

    private final Setting<Boolean> pauseOnDrink = sgPause.add(new BoolSetting.Builder()
            .name("pause-on-drink")
            .description("Pauses while drinking potions.")
            .defaultValue(true)
            .build()
    );

	private final Setting<Boolean> autocity = sgMisc.add(new BoolSetting.Builder()
			.name("auto-city-break")
			.defaultValue(true)
			.build()
			);

	private final Setting<Boolean> smash = sgMisc.add(new BoolSetting.Builder()
			.name("smash")
			.description("Destroy the block instantly.")
			.defaultValue(true)
			.build());

	private final Setting<Boolean> obbyonly = sgMisc.add(new BoolSetting.Builder()
			.name("only-obsidian")
			.description("Break obsidian only.")
			.defaultValue(false)
			.build()
			);

	private final Setting<Boolean> rotate = sgMisc.add(new BoolSetting.Builder()
			.name("rotate")
			.defaultValue(false)
			.build()
			);



	private final SettingGroup sgRender = settings.createGroup("Render");
	private final Setting<Boolean> render = sgRender.add(new BoolSetting.Builder()
			.name("render")
			.description("Renders a block overlay where the obsidian will be placed.")
			.defaultValue(true)
			.build());

	private final Setting<ShapeMode> shapeMode = sgRender.add(new EnumSetting.Builder<ShapeMode>()
			.name("shape-mode")
			.description("How the shapes are rendered.")
			.defaultValue(ShapeMode.Both)
			.build());

	private final Setting<SettingColor> sideColor = sgRender.add(new ColorSetting.Builder()
			.name("side-color")
			.description("The color of the sides of the blocks being rendered.")
			.defaultValue(new SettingColor(152, 251, 152, 10))
			.build());

	private final Setting<SettingColor> lineColor = sgRender.add(new ColorSetting.Builder()
			.name("line-color")
			.description("The color of the lines of the blocks being rendered.")
			.defaultValue(new SettingColor(152, 251, 152, 255))
			.build());

	public InstaMinePlus3() {
		super(Simple.cat, "InstaMinePlus3", "Hacks the servers with where insta-mine were fixed!");
	}

	BlockPos pos;
	private int g;
	private int ticks;
	boolean offhand;
	boolean isBreak = false;

	@Override
	public void onActivate() {
		pos = null;
		g = -1;
	}

	@EventHandler
	private void AUTO_CITY(PacketEvent.Send e) {
		if (e.packet instanceof PlayerActionC2SPacket && autocity.get()) {
			PlayerActionC2SPacket p = (PlayerActionC2SPacket) e.packet;
			if(p.getAction().toString()=="START_DESTROY_BLOCK") pos = p.getPos();
		}
	}

	@EventHandler
	private void onRender(Render3DEvent e) {
		if (!render.get() || pos == null) return;
		e.renderer.box( pos, sideColor.get(), lineColor.get(), shapeMode.get(), 0);
	}

	@EventHandler
	public void StartBreakingBlockEvent(StartBreakingBlockEvent e) {

		pos = e.blockPos;

		Block b = mc.world.getBlockState(pos).getBlock();

		if(obbyonly.get() && b != Blocks.OBSIDIAN) {
			pos = null;
			return;
		}

		if(
				b==Blocks.BEDROCK
				|| b==Blocks.NETHER_PORTAL
				|| b==Blocks.END_GATEWAY
				|| b==Blocks.END_PORTAL
				|| b==Blocks.END_PORTAL_FRAME
				|| b==Blocks.BARRIER
				) {
			pos = null;
			return;
		};

		Block[] block_pickaxe = {
				Blocks.STONE,
				Blocks.COBBLESTONE,
				Blocks.NETHERRACK,
				Blocks.TERRACOTTA,
				Blocks.BASALT,
				Blocks.FURNACE,
				Blocks.IRON_BLOCK,
				Blocks.GOLD_BLOCK,
				Blocks.BONE_BLOCK
		};

		String[] block_axe = {
				"acacia_", "oak_", "crimson_", "birch_", "warped_", "jungle_", "spruce_", "crafting_table"
		};

		String[] block_pickaxe2 = {
				"stone_",
				"andesite",
				"diorite",
				"granite",
				"cobblestone_",
				"mossy_",
				"_terracotta",
				"basalt",
				"blackstone",
				"end_",
				"purpur_",
				"shulker_box"
		};


		boolean insta = false;

		if (smash.get() && mc.player.isOnGround()){

			if(mc.player.getMainHandStack().getItem() == Items.NETHERITE_PICKAXE){

				if(Arrays.asList(block_pickaxe).contains(b)) insta = true;

				for(int x=0; x < block_pickaxe2.length; x++){
					if(b.asItem().toString().contains(block_pickaxe2[x])){
						insta = true;
						break;
					}
				}
			}

			if(mc.player.getMainHandStack().getItem() == Items.NETHERITE_AXE){
				for(int x=0; x < block_axe.length; x++){
					if(b.asItem().toString().contains(block_axe[x])){
						insta = true;
						break;
					}
				}
			}

			if(b.asItem().toString().contains("_leaves")) insta = false;
			if(b.asItem().toString().contains("_wart")) insta = false;

			if(insta) mc.world.setBlockState(pos, Blocks.AIR.getDefaultState());
		}


	}

	private int getDelay()
	{

		if(g == -1)
		{
			g = 0;
			return delay.get();
		}
		else if(g == 0)
		{
			g = 1;
			return delay2.get();
		}
		else if(g == 1)
		{
			g = 2;
			return delay3.get() + 15;
		}
		else if(g == 2)
		{
			g = -1;
			return 50;
		}

		return 100;
	}


	@EventHandler
	private void onTick(TickEvent.Pre event)
	{
		if ((mc.player.isUsingItem() && (mc.player.getMainHandStack().getItem().isFood() || mc.player.getOffHandStack().getItem().isFood()) && pauseOnEat.get())
                || (mc.player.isUsingItem() && (mc.player.getMainHandStack().getItem() instanceof PotionItem || mc.player.getOffHandStack().getItem() instanceof PotionItem) && pauseOnDrink.get())) {
            return;
        }
		if(pos == null) return;


			if (ticks >= getDelay()) {
	            ticks = 0;


	                if (rotate.get()) {
	                    Rotations.rotate(Rotations.getYaw(pos), Rotations.getPitch(pos), () -> mc.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.STOP_DESTROY_BLOCK, pos, Direction.UP)));
	                } else {
	                    mc.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.STOP_DESTROY_BLOCK, pos, Direction.UP));
	                }

	                mc.getNetworkHandler().sendPacket(new HandSwingC2SPacket(Hand.MAIN_HAND));


	        } else {
	            ticks++;
	        }


	}

}
