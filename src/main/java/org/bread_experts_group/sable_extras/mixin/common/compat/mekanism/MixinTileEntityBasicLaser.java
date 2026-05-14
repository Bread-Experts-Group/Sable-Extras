package org.bread_experts_group.sable_extras.mixin.common.compat.mekanism;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.ryanhcode.sable.companion.SableCompanion;
import dev.ryanhcode.sable.util.SubLevelInclusiveLevelEntityGetter;
import mekanism.common.tile.base.TileEntityMekanism;
import mekanism.common.tile.laser.TileEntityBasicLaser;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Position;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// todo The laser's from position is correctly projected to the right position
//  but it's aligned with the world grid and can still cause an abnormally large AABB, making sable lock up the game
@Mixin(TileEntityBasicLaser.class)
@Debug(export = true)
abstract class MixinTileEntityBasicLaser extends TileEntityMekanism {
	public MixinTileEntityBasicLaser(Holder<Block> blockProvider, BlockPos pos, BlockState state) {
		super(blockProvider, pos, state);
	}

	@ModifyReturnValue(
			method = "getLaserBox",
			at = @At("RETURN")
	)
	private AABB sable_extras$modifyAABB(AABB original) {
		if (original.getSize() > SubLevelInclusiveLevelEntityGetter.MAX_GET_SIDE_LENGTH) {
			SableCompanion companion = SableCompanion.INSTANCE;
			Vec3 adjustedMin = companion.projectOutOfSubLevel(this.getWorldNN(), (Position) original.getMinPosition());
			Vec3 adjustedMax = companion.projectOutOfSubLevel(this.getWorldNN(), (Position) original.getMaxPosition());
			return new AABB(adjustedMin, adjustedMax);
		}
		return original;
	}
}
