package com.javiluli.beaconmaterialscaling;

import com.javiluli.beaconmaterialscaling.client.gui.CustomBeaconScreen;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.BeaconScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.common.NeoForge;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(BeaconMaterialScaling.MODID)
public class BeaconMaterialScaling {
	// Define mod id in a common place for everything to reference
	public static final String MODID = "beaconmaterialscaling";

	/**
	 * Constructor del mod.
	 * 
	 * @param modEventBus Bus de eventos específico del mod (registros, setup).
	 * @param dist        Indica si estamos en cliente o servidor fisico.
	 */
	public BeaconMaterialScaling(IEventBus modEventBus, Dist dist) {
		// Solo registramos eventos de UI si estamos en el cliente fisico
		if (dist.isClient()) {
			NeoForge.EVENT_BUS.register(new ClientHandler());
		}
	}

	/**
	 * Clase estatica para aislar eventos que dependen de bibliotecas graficas
	 * (Client-Only).
	 */
	private static class ClientHandler {
		@SubscribeEvent
		public void onScreenOpening(ScreenEvent.Opening event) {
			// Interceptamos la pantalla original del Beacon
			if (event.getScreen() instanceof BeaconScreen original && !(original instanceof CustomBeaconScreen)) {

				@SuppressWarnings("resource")
				CustomBeaconScreen customScreen = new CustomBeaconScreen(original.getMenu(),
						Minecraft.getInstance().player.getInventory(), original.getTitle());

				event.setNewScreen(customScreen);
			}
		}
	}
}
