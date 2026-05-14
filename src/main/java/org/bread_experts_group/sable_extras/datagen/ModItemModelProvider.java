package org.bread_experts_group.sable_extras.datagen;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.bread_experts_group.sable_extras.SableExtras;
import org.bread_experts_group.sable_extras.registry.ModBlocks;
import org.bread_experts_group.sable_extras.registry.ModItems;

public class ModItemModelProvider extends ItemModelProvider {
	public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
		super(output, SableExtras.ID, existingFileHelper);
	}

	@Override
	protected void registerModels() {
		this.simpleBlockItem(ModBlocks.ROCKET_BLOCK.get().getBlock());
		this.handheldItem(ModItems.SUBLEVEL_TOGGLER.get());
	}
}
