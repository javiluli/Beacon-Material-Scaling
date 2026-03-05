package com.javiluli.beaconmaterialscaling.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

import net.minecraft.world.level.block.entity.BeaconBlockEntity;

@Mixin(BeaconBlockEntity.class)
public interface IBeaconBlockEntityAccessor {
	@Accessor("levels")
	int getLevels();

	@Invoker("BMS$getExtraRadius")
	int getExtraRadius();
}