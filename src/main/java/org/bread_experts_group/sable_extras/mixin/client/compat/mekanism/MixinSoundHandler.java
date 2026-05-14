package org.bread_experts_group.sable_extras.mixin.client.compat.mekanism;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import dev.ryanhcode.sable.companion.SableCompanion;
import dev.ryanhcode.sable.sound.MovingSoundInstanceDelegate;
import mekanism.client.sound.SoundHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.sound.PlaySoundEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(SoundHandler.class)
abstract class MixinSoundHandler {

	@ModifyReturnValue(
			method = "isClientPlayerInRange",
			at = @At("TAIL")
	)
	private static boolean sable_extras$projectSubLevelPosition(
			boolean original,
			@Local(argsOnly = true) SoundInstance sound,
			@Local(name = "player") Player player,
			@Local(name = "scaledDistance") float scaledDistance
	) {
		SableCompanion companion = SableCompanion.INSTANCE;
		Level level = Minecraft.getInstance().level;
		Position soundPos = new Vec3(sound.getX(), sound.getY(), sound.getZ());
		Vec3 projectedPos = companion.projectOutOfSubLevel(level, soundPos);
		boolean projectedResult = player.position().distanceToSqr(projectedPos.x(), projectedPos.y(), projectedPos.z()) < scaledDistance * scaledDistance;
		return projectedResult || original;
	}

	@Redirect(
			method = "onTilePlaySound",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/core/BlockPos;containing(DDD)Lnet/minecraft/core/BlockPos;")
	)
	private static BlockPos sable_extras$provideSubLevelPosition(double x, double y, double z, @Local(argsOnly = true) PlaySoundEvent event) {
		if (event.getSound() instanceof MovingSoundInstanceDelegate movingSound) {
			SoundInstance original = movingSound.instance;
			return BlockPos.containing(original.getX() - 0.5, original.getY() - 0.5, original.getZ() - 0.5);
		}
		return BlockPos.containing(x, y, z);
	}
}