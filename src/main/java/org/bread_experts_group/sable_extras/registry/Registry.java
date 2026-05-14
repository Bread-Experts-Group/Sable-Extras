package org.bread_experts_group.sable_extras.registry;

import net.neoforged.bus.api.IEventBus;

public class Registry {
	public static void registerAll(IEventBus eventBus) {
		ModBlocks.BLOCK_REGISTRY.register(eventBus);
		ModItems.ITEM_REGISTRY.register(eventBus);
		ModBlockEntities.BLOCK_ENTITY_REGISTRY.register(eventBus);
		ModCreativeTabs.CREATIVE_TAB_REGISTRY.register(eventBus);
	}
}