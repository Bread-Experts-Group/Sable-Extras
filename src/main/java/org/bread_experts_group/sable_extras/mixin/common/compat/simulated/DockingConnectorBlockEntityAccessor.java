package org.bread_experts_group.sable_extras.mixin.common.compat.simulated;

import dev.simulated_team.simulated.content.blocks.docking_connector.DockingConnectorBlockEntity;
import org.bread_experts_group.sable_extras.energy.DockingConnectorBattery;
import org.bread_experts_group.sable_extras.energy.DockingConnectorChemicalTank;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(DockingConnectorBlockEntity.class)
public interface DockingConnectorBlockEntityAccessor {
	@Accessor(value = "sable_extras$Battery", remap = false)
	DockingConnectorBattery getSable_extras$Battery();

	@Accessor(value = "sable_extras$ChemicalTank", remap = false)
	DockingConnectorChemicalTank getSable_extras$ChemicalTank();
}