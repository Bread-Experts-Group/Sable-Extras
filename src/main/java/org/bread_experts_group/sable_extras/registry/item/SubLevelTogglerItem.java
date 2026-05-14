package org.bread_experts_group.sable_extras.registry.item;

import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.SubLevelAssemblyHelper;
import dev.ryanhcode.sable.companion.SableCompanion;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.util.SimAssemblyHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

public class SubLevelTogglerItem extends Item {
	public SubLevelTogglerItem() {
		super(new Properties());
	}

	@Override
	public @NonNull InteractionResult useOn(@NotNull UseOnContext context) {
		BlockPos clickedPos = context.getClickedPos();
		SableCompanion companion = SableCompanion.INSTANCE;

		if (context.getLevel().isClientSide) return super.useOn(context);
		ServerLevel serverLevel = (ServerLevel) context.getLevel();
		ServerPlayer serverPlayer = (ServerPlayer) context.getPlayer();
		if (serverPlayer == null) return super.useOn(context);
		if (companion.isInPlotGrid(serverLevel, clickedPos)) {
			SubLevel subLevel = Sable.HELPER.getContaining(serverLevel, clickedPos);
			this.disassemble(context.getClickLocation(), serverLevel, serverPlayer, subLevel, companion);
		} else this.assemble(clickedPos, serverLevel, serverPlayer);
		return super.useOn(context);
	}

	private void assemble(BlockPos clickedPos, ServerLevel serverLevel, ServerPlayer serverPlayer) {
		SubLevelAssemblyHelper.GatherResult result = SubLevelAssemblyHelper.gatherConnectedBlocks(
				clickedPos,
				serverLevel,
				100_000,
				(originPos, originState, pos, state, directionFrom) -> !state.is(Blocks.BEDROCK)
		);
		if (result.blocks() != null && result.boundingBox() != null) {
			int size = result.blocks().size();
			serverPlayer.displayClientMessage(Component.translatable("item.sable_extras.sublevel_toggler.assemble_success", size), false);
			SubLevelAssemblyHelper.assembleBlocks(serverLevel, clickedPos, result.blocks(), result.boundingBox());
		} else serverPlayer.displayClientMessage(Component.translatable("item.sable_extras.sublevel_toggler.assemble_fail"), false);
	}

	private void disassemble(Vec3 clickedPos, ServerLevel serverLevel, ServerPlayer serverPlayer, SubLevel subLevel, SableCompanion companion) {
		Vec3 projected = companion.projectOutOfSubLevel(serverLevel, (Position) clickedPos);
		serverPlayer.displayClientMessage(Component.translatable("item.sable_extras.sublevel_toggler.disassemble_success"), false);
		SimAssemblyHelper.disassembleSubLevel(serverLevel, subLevel, BlockPos.containing(projected), serverPlayer.blockPosition(), Rotation.NONE, true);
	}
}