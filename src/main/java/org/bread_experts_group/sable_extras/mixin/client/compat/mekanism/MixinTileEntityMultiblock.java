package org.bread_experts_group.sable_extras.mixin.client.compat.mekanism;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import dev.ryanhcode.sable.companion.SableCompanion;
import mekanism.common.tile.base.TileEntityMekanism;
import mekanism.common.tile.prefab.TileEntityMultiblock;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Position;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(TileEntityMultiblock.class)
abstract class MixinTileEntityMultiblock extends TileEntityMekanism {
	public MixinTileEntityMultiblock(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
		super(blockProvider, pos, state);
	}

	@ModifyExpressionValue(
			method = "doMultiblockSparkle",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/core/BlockPos;distSqr(Lnet/minecraft/core/Vec3i;)D")
	)
	private double sable_extras$projectToLocalPos(double original, @Local(name = "player") LocalPlayer player) {
		SableCompanion companion = SableCompanion.INSTANCE;
		if (companion.isInPlotGrid(this.getLevel(), this.worldPosition)) {
			Vec3 projected = companion.projectOutOfSubLevel(this.getLevel(), (Position) Vec3.atLowerCornerOf(this.worldPosition));
			BlockPos localPos = BlockPos.containing(projected);
			return localPos.distSqr(player.blockPosition());
		}
		return original;
	}
}
