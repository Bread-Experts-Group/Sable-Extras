package org.bread_experts_group.sable_extras.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.bread_experts_group.sable_extras.SableExtras;
import org.bread_experts_group.sable_extras.registry.block.RocketEngineBlockEntity;

import java.util.function.Supplier;

public class ModBlockEntities {
	public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_REGISTRY = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, SableExtras.ID);

	public static final Supplier<BlockEntityType<RocketEngineBlockEntity>> ROCKET_TYPE = BLOCK_ENTITY_REGISTRY.register("rocket_entity", (id) ->
			BlockEntityType.Builder.of(RocketEngineBlockEntity::new, ModBlocks.ROCKET_BLOCK.get().getBlock()).build(null)
	);
}
