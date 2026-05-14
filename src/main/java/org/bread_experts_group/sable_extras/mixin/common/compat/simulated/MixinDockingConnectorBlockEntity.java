package org.bread_experts_group.sable_extras.mixin.common.compat.simulated;

import dev.simulated_team.simulated.content.blocks.docking_connector.DockingConnectorBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import org.bread_experts_group.sable_extras.energy.DockingConnectorBattery;
import org.bread_experts_group.sable_extras.energy.DockingConnectorChemicalTank;
import org.joml.Quaterniondc;
import org.joml.Vector3dc;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DockingConnectorBlockEntity.class)
@Debug(export = true)
public abstract class MixinDockingConnectorBlockEntity implements DockingConnectorBlockEntityAccessor {
	@Shadow
	public BlockPos otherConnectorPosition;
	@Unique
	private DockingConnectorChemicalTank sable_extras$ChemicalTank;
	@Unique
	private DockingConnectorBattery sable_extras$Battery;

	@Inject(
			method = "<init>",
			at = @At(value = "TAIL")
	)
	private void sable_extras$init(CallbackInfo ci) {
		this.sable_extras$Battery = new DockingConnectorBattery((DockingConnectorBlockEntity) (Object) this);
		this.sable_extras$ChemicalTank = new DockingConnectorChemicalTank((DockingConnectorBlockEntity) (Object) this);
	}

	@Inject(
			method = "setDock",
			at = @At(value = "INVOKE", target = "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorTank;connect(Lnet/minecraft/core/BlockPos;Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorTank;)V")
	)
	private void sable_extras$connect(DockingConnectorBlockEntity otherConnector, boolean isLocked, Quaterniondc targetOrientation, Vector3dc relativePos, Quaterniondc relativeOrientation, CallbackInfo ci) {
		this.sable_extras$Battery.connect(this.otherConnectorPosition, ((DockingConnectorBlockEntityAccessor) otherConnector).getSable_extras$Battery());
		this.sable_extras$ChemicalTank.connect(this.otherConnectorPosition, ((DockingConnectorBlockEntityAccessor) otherConnector).getSable_extras$ChemicalTank());
	}

	@Inject(
			method = "unDock",
			at = @At(value = "INVOKE", target = "Ldev/simulated_team/simulated/content/blocks/docking_connector/DockingConnectorTank;disconnect()V")
	)
	private void sable_extras$disconnect(CallbackInfo ci) {
		this.sable_extras$Battery.disconnect();
		this.sable_extras$ChemicalTank.disconnect();
	}

	@Inject(
			method = "write",
			at = @At(value = "TAIL")
	)
	private void sable_extras$write(CompoundTag tag, HolderLookup.Provider registries, boolean clientPacket, CallbackInfo ci) {
		tag.put("Battery", this.sable_extras$Battery.serializeNBT(registries));
		tag.put("ChemicalTank", this.sable_extras$ChemicalTank.serializeNBT(registries));
	}

	@Inject(
			method = "read",
			at = @At(value = "TAIL")
	)
	private void sable_extras$read(CompoundTag tag, HolderLookup.Provider registries, boolean clientPacket, CallbackInfo ci) {
		Tag batteryTag = tag.get("Battery");
		if (batteryTag != null) this.sable_extras$Battery.deserializeNBT(registries, batteryTag);
		this.sable_extras$ChemicalTank.deserializeNBT(registries, tag.getCompound("ChemicalTank"));
	}
}