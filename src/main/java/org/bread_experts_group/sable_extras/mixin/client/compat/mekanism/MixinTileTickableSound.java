package org.bread_experts_group.sable_extras.mixin.client.compat.mekanism;

import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "mekanism.client.sound.SoundHandler$TileTickableSound")
abstract class MixinTileTickableSound extends AbstractTickableSoundInstance {
	protected MixinTileTickableSound(SoundEvent p_235076_, SoundSource p_235077_, RandomSource p_235078_) {
		super(p_235076_, p_235077_, p_235078_);
	}

	// For some reason the mekanism devs decided to use floats when adjusting the sound's position,
	// and because sable stores the blocks at crazy distances... the float precision is completely gone.
	@Inject(
			method = "<init>",
			at = @At("TAIL")
	)
	private void sable_extras$fixInitPositions(SoundEvent soundEvent, SoundSource category, RandomSource random, BlockPos pos, float volume, boolean looping, CallbackInfo ci) {
		this.x = pos.getX() + 0.5;
		this.y = pos.getY() + 0.5;
		this.z = pos.getZ() + 0.5;
	}
}
