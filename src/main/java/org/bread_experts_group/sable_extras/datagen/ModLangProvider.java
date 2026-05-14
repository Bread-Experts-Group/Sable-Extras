package org.bread_experts_group.sable_extras.datagen;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;
import org.bread_experts_group.sable_extras.SableExtras;
import org.bread_experts_group.sable_extras.registry.ModBlocks;
import org.bread_experts_group.sable_extras.registry.ModItems;

public class ModLangProvider extends LanguageProvider {
	public ModLangProvider(PackOutput output) {
		super(output, SableExtras.ID, "en_us");
	}

	@Override
	protected void addTranslations() {
		this.add(ModBlocks.ROCKET_BLOCK.get().getBlock(), "Rocket Engine");
		this.add(ModItems.SUBLEVEL_TOGGLER.get(), "Sublevel Toggler");
		this.add("itemGroup.sable_extras", "Sable: Extras");
		this.add("item.sable_extras.sublevel_toggler.assemble_success", "Assembled %s blocks into Sub-Level");
		this.add("item.sable_extras.sublevel_toggler.assemble_fail", "Failed to assemble Sub-Level, structure is too large.");
		this.add("item.sable_extras.sublevel_toggler.disassemble_success", "Disassembled Sub-Level.");
	}
}