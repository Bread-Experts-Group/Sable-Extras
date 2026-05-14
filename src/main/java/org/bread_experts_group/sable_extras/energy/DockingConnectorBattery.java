package org.bread_experts_group.sable_extras.energy;

import dev.simulated_team.simulated.content.blocks.docking_connector.DockingConnectorBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.energy.EnergyStorage;
import org.bread_experts_group.sable_extras.mixin.common.compat.simulated.DockingConnectorBlockEntityAccessor;

public class DockingConnectorBattery extends EnergyStorage {
	public final DockingConnectorBlockEntity blockEntity;
	private BlockPos connectedPos;
	private DockingConnectorBattery connectedBattery;
	private boolean inserting = false;

	public DockingConnectorBattery(final DockingConnectorBlockEntity blockEntity) {
		super(1000);
		this.blockEntity = blockEntity;
	}

	public void connect(final BlockPos pos, final DockingConnectorBattery other) {
		this.connectedPos = pos;
		this.connectedBattery = other;
	}

	public void disconnect() {
		this.connectedPos = null;
		this.connectedBattery = null;
	}

	private boolean canInteract() {
		final Level level = this.blockEntity.getLevel();
		if (level == null) return false;

		if (this.connectedPos == null || !(level.getBlockEntity(this.connectedPos) instanceof DockingConnectorBlockEntity other)) {
			return false;
		}

		return this.connectedBattery == ((DockingConnectorBlockEntityAccessor) other).getSable_extras$Battery();
	}

	@Override
	public int receiveEnergy(int toReceive, boolean simulate) {
		if (!this.canInteract()) return 0;
		this.inserting = true;
		int energyReceived = Math.min(toReceive, this.connectedBattery.capacity - this.connectedBattery.energy);
		if (!simulate) this.connectedBattery.energy += energyReceived;
		return energyReceived;
	}

	@Override
	public int extractEnergy(int toExtract, boolean simulate) {
		this.inserting = false;
		return super.extractEnergy(toExtract, simulate);
	}
}
