package com.javiluli.beaconmaterialscaling.mixin;

import com.javiluli.beaconmaterialscaling.logic.BeaconProcessor;
import com.javiluli.beaconmaterialscaling.util.IBeaconMaterialData;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BeaconBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BeaconBlockEntity.class)
public abstract class BeaconBlockCounterMixin extends BlockEntity implements IBeaconMaterialData {

	@Unique
	private int bms$extraRadius = 0;

	public BeaconBlockCounterMixin(BlockEntityType<?> type, BlockPos pos, BlockState state) {
		super(type, pos, state);
	}

	@Override
	public int bms$getExtraRadius() {
		return this.bms$extraRadius;
	}

	@Override
	public void bms$setExtraRadius(int r) {
		this.bms$extraRadius = r;
	}

	// Sincronización de Red: Envía los datos al cliente para el RangeRenderer
	@Override
	public CompoundTag getUpdateTag(HolderLookup.Provider p) {
		CompoundTag tag = super.getUpdateTag(p);
		tag.putInt("BMS$ExtraRadius", this.bms$extraRadius);
		return tag;
	}

	@Override
	public Packet<ClientGamePacketListener> getUpdatePacket() {
		return ClientboundBlockEntityDataPacket.create(this);
	}

	// Escaneo de la pirámide y notificación de cambios
	@Inject(method = "updateBase", at = @At("RETURN"))
	private static void onUpdateBase(Level level, int x, int y, int z, CallbackInfoReturnable<Integer> cir) {
		BlockPos pos = new BlockPos(x, y, z);
		if (level.getBlockEntity(pos) instanceof IBeaconMaterialData beacon) {
			int bonus = BeaconProcessor.scanPyramidBonus(level, pos, cir.getReturnValue());
			beacon.bms$setExtraRadius(bonus);

			// Notificamos al cliente que el bloque cambió para actualizar el renderizado
			if (!level.isClientSide) {
				level.sendBlockUpdated(pos, level.getBlockState(pos), level.getBlockState(pos), 3);
			}
		}
	}

	// Aplicación de efectos: En el TAIL para que Minecraft ya haya procesado el
	// cambio de poder
	@Inject(method = "applyEffects", at = @At("TAIL"))
	private static void onApplyEffects(Level level, BlockPos pos, int levels, Holder<MobEffect> prim,
			Holder<MobEffect> sec, CallbackInfo ci) {
		if (level.getBlockEntity(pos) instanceof IBeaconMaterialData beacon) {
			double radius = BeaconProcessor.getRadius(levels, beacon.bms$getExtraRadius());
			BeaconProcessor.applyEffects(level, pos, radius, levels, prim, sec);
		}
	}

	@Inject(method = "saveAdditional", at = @At("TAIL"))
	private void onSave(CompoundTag tag, HolderLookup.Provider p, CallbackInfo ci) {
		tag.putInt("BMS$ExtraRadius", this.bms$extraRadius);
	}

	@Inject(method = "loadAdditional", at = @At("TAIL"))
	private void onLoad(CompoundTag tag, HolderLookup.Provider p, CallbackInfo ci) {
		this.bms$extraRadius = tag.getInt("BMS$ExtraRadius");
	}
}
