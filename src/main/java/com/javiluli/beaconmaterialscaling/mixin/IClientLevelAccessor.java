package com.javiluli.beaconmaterialscaling.mixin;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.List;

@Mixin(ClientLevel.class)
public interface IClientLevelAccessor {
	@Accessor("blockEntityList")
	List<BlockEntity> getBlockEntityList();
}