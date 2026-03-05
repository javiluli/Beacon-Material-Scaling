package com.javiluli.beaconmaterialscaling.client;

import com.javiluli.beaconmaterialscaling.logic.BeaconProcessor;
import com.javiluli.beaconmaterialscaling.mixin.IBeaconBlockEntityAccessor;
import com.javiluli.beaconmaterialscaling.util.IBeaconMaterialData;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BeaconBlockEntity;
import net.minecraft.world.phys.AABB;

/**
 * Record que actúa como contenedor de datos para el renderizado. Centraliza los
 * cálculos de radio y geometría para mantener el RangeRenderer limpio.
 */
public record BeaconData(BlockPos pos, double radius) {

	/**
	 * Construye un objeto BeaconData extrayendo la información necesaria de la
	 * entidad. Realiza los cálculos de radio sumando la lógica original de
	 * Minecraft más los extras del mod.
	 * 
	 * @param beacon La entidad del Beacon que se encuentra en el mundo.
	 * @return Un registro inmutable con la posición y el radio total calculado.
	 */
	public static BeaconData from(BeaconBlockEntity beacon) {
		// Accedemos a los niveles de la pirámide (1 a 4) mediante el Mixin Accessor.
		int levels = ((IBeaconBlockEntityAccessor) beacon).getLevels();

		// Comprobamos si el Beacon tiene nuestra interfaz personalizada (Mixin) para radios extra.
		// Si la tiene, obtenemos el bono de materiales (ej: +5 bloques por usar Oro).
		int bonus = (beacon instanceof IBeaconMaterialData extra) ? extra.bms$getExtraRadius() : 0;

		// Calculamos el radio total siguiendo la lógica oficial de Minecraft:
		// (niveles * 10) + 10. Ejemplo: Nivel 4 -> (4 * 10) + 10 = 50 bloques de radio.
		return new BeaconData(beacon.getBlockPos(), BeaconProcessor.getRadius(levels, bonus));
	}

	/**
	 * Genera la caja de renderizado (AABB) centrada en el Beacon. Se expande
	 * horizontalmente según el radio calculado y verticalmente cubriendo todo el
	 * rango de altura del mundo (Y -64 a 319).
	 * 
	 * @return Un AABB ajustado con offsets para evitar parpadeos visuales (Z-fighting).
	 */
	public AABB getRenderingBox() {
		// El offset de 0.005f evita que las caras del área coincidan exactamente
		// con los bordes de los bloques, eliminando el parpadeo de texturas.
		float off = 0.005f;

		return new AABB(-radius - off, 	// minX: Límite izquierdo
				-pos.getY() - 64, 		// minY: Extender hacia abajo hasta la Bedrock (-64)
				-radius - off, 			// minZ: Límite frontal
				radius + 1 + off, 		// maxX: Límite derecho (+1 para cubrir el bloque completo)
				319 - pos.getY(), 		// maxY: Extender hacia arriba hasta el límite del cielo (319)
				radius + 1 + off 		// maxZ: Límite trasero (+1 para cubrir el bloque completo)
		);
	}
}