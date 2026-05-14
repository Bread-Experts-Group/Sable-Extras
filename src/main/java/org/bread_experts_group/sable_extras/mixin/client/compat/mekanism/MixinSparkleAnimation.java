package org.bread_experts_group.sable_extras.mixin.client.compat.mekanism;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import dev.ryanhcode.sable.companion.SableCompanion;
import mekanism.client.SparkleAnimation;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SparkleAnimation.class)
abstract class MixinSparkleAnimation {
	@Shadow
	@Final
	private BlockPos corner1;

	@Shadow
	@Final
	private BlockEntity tile;

	@Shadow
	@Final
	private BlockPos corner2;

	@ModifyExpressionValue(
			method = "run",
			at = @At(value = "NEW", target = "(DDD)Lnet/minecraft/world/phys/Vec3;", ordinal = 0)
	)
	private Vec3 sable_extras$modifyOriginPos(Vec3 original, @Local(name = "world") Level world) {
		SableCompanion companion = SableCompanion.INSTANCE;
		if (companion.isInPlotGrid(world, original)) {
			Vec3 corner1 = companion.projectOutOfSubLevel(world, (Position) Vec3.atLowerCornerOf(this.corner1));
			Vec3 corner2 = companion.projectOutOfSubLevel(world, (Position) Vec3.atLowerCornerOf(this.corner2));
			double xSize = corner2.x - corner1.x + 1.0, ySize = corner2.y - corner1.y + 1.0, zSize = corner2.z - corner1.z + 1.0;
			return new Vec3(xSize / 2.0, ySize / 2.0, zSize / 2.0);
		}
		return original;
	}
}
