package com.javiluli.beaconmaterialscaling.client;

import com.javiluli.beaconmaterialscaling.BeaconMaterialScaling;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.BeaconScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.event.level.BlockEvent;

/**
 * Manejador de eventos del lado del cliente. Conecta los eventos del motor
 * (NeoForge) con las funcionalidades del mod.
 */
@EventBusSubscriber(modid = BeaconMaterialScaling.MODID, value = Dist.CLIENT)
public class ClientEvents {

	/**
	 * Se encarga de llamar al renderizado de las áreas 3D en el mundo. Ahora
	 * RangeRenderer.onRenderLevel verificará internamente si cada beacon específico
	 * debe mostrar su rango.
	 */
	@SubscribeEvent
	public static void onRenderLevel(RenderLevelStageEvent event) {
		RangeRenderer.onRenderLevel(event);
	}

	/**
     * Inyecta el botón de control de rango en la interfaz del Beacon.
     * Usa Raycasting (hitResult) para identificar el bloque físico abierto, 
     * evitando lidiar con la visibilidad de campos privados en BeaconMenu.
     */
    @SuppressWarnings("resource")
    @SubscribeEvent
    public static void onScreenInit(ScreenEvent.Init.Post event) {
        if (!(event.getScreen() instanceof BeaconScreen beaconScreen)) return;

        BlockPos pos = BlockPos.ZERO;
        
        // Obtenemos la posición del bloque al que mira el jugador
        if (Minecraft.getInstance().hitResult instanceof BlockHitResult blockHit) {
            BlockPos hitPos = blockHit.getBlockPos();
            
            // Validación: Solo si el bloque objetivo es un Beacon
            if (Minecraft.getInstance().level != null && 
            	Minecraft.getInstance().level.getBlockState(hitPos).is(Blocks.BEACON)) {
                pos = hitPos;
            }
        }

        if (pos.equals(BlockPos.ZERO)) return;
    }

	/**
	 * Detecta cambios en los bloques del nivel. 
	 * Si un Beacon desaparece (se rompe, explota, etc.), lo eliminamos del render.
	 */
	@SubscribeEvent
	public static void onBlockChange(BlockEvent.EntityPlaceEvent event) {
	    // Verificamos si la posición donde ocurrió el evento ya no tiene un Beacon
	    if (event.getLevel().getBlockState(event.getPos()).isAir()) {
	        RangeRenderer.removePosition(event.getPos());
	    }
	}
}