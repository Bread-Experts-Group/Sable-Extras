package org.bread_experts_group.sable_extras;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

import java.util.Arrays;

public class Util {
	public static void println(Object any) {
		System.out.println(any);
	}

	public static void chatMessage(Object...any) {
		if (Minecraft.getInstance().player != null)
			Minecraft.getInstance().player.displayClientMessage(Component.literal(Arrays.toString(any)), false);
	}

	public static Vec3 blockPosToVec3(BlockPos pos) {
		return new Vec3(pos.getX(), pos.getY(), pos.getZ());
	}

	public static BlockPos vec3ToBlockPos(Vec3 pos) {
		int x = Mth.floor(pos.x), y = Mth.floor(pos.y), z = Mth.floor(pos.z);
		return new BlockPos(x, y, z);
	}
}