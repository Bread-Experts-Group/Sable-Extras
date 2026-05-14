package org.bread_experts_group.sable_extras.registry.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class RocketEngineBlock extends Block implements EntityBlock {
	public RocketEngineBlock() {
		super(BlockBehaviour.Properties.of());
	}

	@Override
	public @Nullable BlockEntity newBlockEntity(@NonNull BlockPos pos, @NonNull BlockState state) {
		return new RocketEngineBlockEntity(pos, state);
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(BlockStateProperties.FACING);
	}

	@Override
	public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
		Direction direction = context.getClickedFace().getOpposite();
		Direction facing = context.getNearestLookingDirection();
		Player player = context.getPlayer();
		return player != null ? this.defaultBlockState().setValue(BlockStateProperties.FACING, player.isShiftKeyDown() ? facing : direction) : null;
	}
}