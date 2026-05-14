package org.bread_experts_group.sable_extras.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.bread_experts_group.sable_extras.SableExtras;
import org.bread_experts_group.sable_extras.registry.block.RocketEngineBlock;

import java.util.function.Supplier;

public class ModBlocks {
	public static final DeferredRegister<Block> BLOCK_REGISTRY = DeferredRegister.create(Registries.BLOCK, SableExtras.ID);

	public static <T extends Block> DeferredBlock<T> registerBlock(String id, Supplier<Block> block) {
		DeferredHolder<Block, Block> holder = BLOCK_REGISTRY.register(id, block);
		return DeferredBlock.createBlock(holder.getId());
	}

	public static DeferredItem<BlockItem> registerBlockItem(
			String id,
			Supplier<Block> block,
			Item.Properties properties
	) {
		DeferredBlock<?> deferredBlock = registerBlock(id, block);
		return ModItems.registerItem(id, () -> new BlockItem(deferredBlock.get(), properties));
	}

	public static final DeferredItem<BlockItem> ROCKET_BLOCK = registerBlockItem("rocket_engine", RocketEngineBlock::new, new Item.Properties());
}