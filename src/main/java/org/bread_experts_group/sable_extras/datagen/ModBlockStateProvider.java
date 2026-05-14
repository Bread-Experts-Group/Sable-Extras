package org.bread_experts_group.sable_extras.datagen;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.client.model.generators.ModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.bread_experts_group.sable_extras.SableExtras;
import org.bread_experts_group.sable_extras.registry.ModBlocks;

public class ModBlockStateProvider extends BlockStateProvider {
	private final ExistingFileHelper fileHelper;

	public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
		super(output, SableExtras.ID, exFileHelper);
		this.fileHelper = exFileHelper;
	}

	@Override
	protected void registerStatesAndModels() {
		this.directionalBlock(
				ModBlocks.ROCKET_BLOCK.get().getBlock(),
				new ModelFile.ExistingModelFile(this.modLoc(ModelProvider.BLOCK_FOLDER + "/" + "rocket_engine"), this.fileHelper)
		);
	}
}
