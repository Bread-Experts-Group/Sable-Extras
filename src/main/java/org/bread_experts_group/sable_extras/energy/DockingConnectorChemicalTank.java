package org.bread_experts_group.sable_extras.energy;

import dev.simulated_team.simulated.content.blocks.docking_connector.DockingConnectorBlockEntity;
import mekanism.api.Action;
import mekanism.api.AutomationType;
import mekanism.api.chemical.BasicChemicalTank;
import mekanism.api.chemical.ChemicalStack;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import org.bread_experts_group.sable_extras.mixin.common.compat.simulated.DockingConnectorBlockEntityAccessor;
import org.jspecify.annotations.NonNull;

public class DockingConnectorChemicalTank extends BasicChemicalTank {
	private final DockingConnectorBlockEntity blockEntity;
	private BlockPos connectedPos;
	private DockingConnectorChemicalTank connectedTank;

	public DockingConnectorChemicalTank(DockingConnectorBlockEntity blockEntity) {
		super(
				1000,
				(stack, type) -> true,
				(stack, type) -> true,
				(stack) -> true,
				null,
				null,
				null
		);
		this.blockEntity = blockEntity;
	}

	public void connect(final BlockPos pos, final DockingConnectorChemicalTank other) {
		this.connectedPos = pos;
		this.connectedTank = other;
	}

	public void disconnect() {
		this.connectedPos = null;
		this.connectedTank = null;
	}

	private boolean canInteract() {
		final Level level = this.blockEntity.getLevel();
		if (level == null) return false;

		if (this.connectedPos == null || !((level.getBlockEntity(this.connectedPos)) instanceof DockingConnectorBlockEntity other)) {
			return false;
		}

		return this.connectedTank == ((DockingConnectorBlockEntityAccessor) other).getSable_extras$ChemicalTank();
	}

	@Override
	public @NonNull ChemicalStack insert(@NonNull ChemicalStack stack, @NonNull Action action, @NonNull AutomationType automationType) {
		if (!this.canInteract()) return ChemicalStack.EMPTY;
		DockingConnectorChemicalTank connected = this.connectedTank;
		boolean sameType = false;
		if (stack.isEmpty() || !(connected.isEmpty() || (sameType = connected.isTypeEqual(stack)))) return stack;
		long needed = Math.min(getInsertRate(automationType), connected.getNeeded());
		if (needed <= 0) return stack;
		if (!connected.isValid(stack) || !connected.canInsertModern.test(stack, automationType)) return stack;
		long toAdd = Math.min(stack.getAmount(), needed);
		if (action.execute()) {
			if (sameType) {
				connected.stored.grow(toAdd);
				connected.onContentsChanged();
				onContentsChanged();
			} else connected.setStackUnchecked(stack.copyWithAmount(toAdd));
		}
		return stack.copyWithAmount(stack.getAmount() - toAdd);
	}

	@Override
	public @NonNull ChemicalStack extract(long amount, @NonNull Action action, @NonNull AutomationType automationType) {
		return super.extract(amount, action, automationType);
	}
}
