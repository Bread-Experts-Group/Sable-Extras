package org.bread_experts_group.sable_extras.mixin.common.compat.mekanism;

import com.llamalad7.mixinextras.sugar.Local;
import dev.ryanhcode.sable.ActiveSableCompanion;
import dev.ryanhcode.sable.companion.SableCompanion;
import mekanism.common.lib.radiation.RadiationManager;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.world.level.Level;
import org.bread_experts_group.sable_extras.Util;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(RadiationManager.class)
public class MixinRadiationManager {
	@ModifyArg(
			method = "radiate(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;D)V",
			at = @At(value = "INVOKE", target = "Lmekanism/common/lib/radiation/RadiationLevelData;radiate(Lnet/minecraft/core/BlockPos;D)V")
	)
	private BlockPos sable_extras$offsetRadiateToLocalPos(BlockPos pos, @Local(argsOnly = true) Level level) {
		ActiveSableCompanion companion = (ActiveSableCompanion) SableCompanion.INSTANCE;
		if (companion.isInPlotGrid(level, pos)) {
			return Util.vec3ToBlockPos(companion.projectOutOfSubLevel(level, (Position) Util.blockPosToVec3(pos)));
		}
		return pos;
	}
}