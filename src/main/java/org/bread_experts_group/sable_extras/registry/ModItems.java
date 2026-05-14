package org.bread_experts_group.sable_extras.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.bread_experts_group.sable_extras.SableExtras;
import org.bread_experts_group.sable_extras.registry.item.SubLevelTogglerItem;

import java.util.function.Supplier;

public class ModItems {
	public static final DeferredRegister<Item> ITEM_REGISTRY = DeferredRegister.create(Registries.ITEM, SableExtras.ID);

	public static <T extends Item> DeferredItem<T> registerItem(String id, Supplier<Item> item) {
		DeferredHolder<Item, Item> holder = ITEM_REGISTRY.register(id, item);
		return DeferredItem.createItem(holder.getId());
	}

	public static DeferredItem<Item> SUBLEVEL_TOGGLER = registerItem("sublevel_toggler", SubLevelTogglerItem::new);
}