package org.bread_experts_group.sable_extras.mixin.common.compat.simulated;

import dev.simulated_team.simulated.index.SimBlockEntityTypes;
import dev.simulated_team.simulated.neoforge.events.SimNeoForgeCommonEvents;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SimNeoForgeCommonEvents.ModBusEvents.class)
@Debug(export = true)
abstract class MixinModBusEvents {
	@Inject(
			method = "registerCapabilities",
			at = @At("TAIL")
	)
	private static void sable_extras$registerExtraCaps(RegisterCapabilitiesEvent event, CallbackInfo ci) {
		event.registerBlockEntity(
				Capabilities.EnergyStorage.BLOCK,
				SimBlockEntityTypes.DOCKING_CONNECTOR.get(),
				(entity, direction) -> ((DockingConnectorBlockEntityAccessor) entity).getSable_extras$Battery()
		);
		event.registerBlockEntity(
				mekanism.common.capabilities.Capabilities.CHEMICAL.block(),
				SimBlockEntityTypes.DOCKING_CONNECTOR.get(),
				(entity, direction) -> ((DockingConnectorBlockEntityAccessor) entity).getSable_extras$ChemicalTank()
		);
	}
}