package org.bread_experts_group.sable_extras;

import net.minecraft.data.DataGenerator;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.bread_experts_group.sable_extras.datagen.ModBlockStateProvider;
import org.bread_experts_group.sable_extras.datagen.ModItemModelProvider;
import org.bread_experts_group.sable_extras.datagen.ModLangProvider;
import org.bread_experts_group.sable_extras.registry.Registry;

@Mod(SableExtras.ID)
public class SableExtras {
	public static final String ID = "sable_extras";

	public SableExtras(IEventBus modEventBus, ModContainer modContainer) {
		Registry.registerAll(modEventBus);

		modEventBus.addListener(GatherDataEvent.class, (event) -> {
			DataGenerator generator = event.getGenerator();
			event.addProvider(new ModBlockStateProvider(generator.getPackOutput(), event.getExistingFileHelper()));
			event.addProvider(new ModItemModelProvider(generator.getPackOutput(), event.getExistingFileHelper()));
			event.addProvider(new ModLangProvider(generator.getPackOutput()));
		});
	}
}