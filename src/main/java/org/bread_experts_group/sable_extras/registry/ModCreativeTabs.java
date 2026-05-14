package org.bread_experts_group.sable_extras.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.bread_experts_group.sable_extras.SableExtras;

import java.util.function.Supplier;

public class ModCreativeTabs {
	public static final DeferredRegister<CreativeModeTab> CREATIVE_TAB_REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SableExtras.ID);

	public static final Supplier<CreativeModeTab> SABLE_EXTRAS_TAB = CREATIVE_TAB_REGISTRY.register("sable_extras", () -> CreativeModeTab.builder()
			.title(Component.translatable("itemGroup.sable_extras"))
			.icon(ModBlocks.ROCKET_BLOCK::toStack)
			.displayItems((parameters, output) -> {
				ModItems.ITEM_REGISTRY.getEntries().forEach((deferredItem) -> output.accept(deferredItem.get()));
			})
			.build()
	);
}
