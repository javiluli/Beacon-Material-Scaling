package com.javiluli.beaconmaterialscaling.client;

import java.awt.Color;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.WeakHashMap;

import org.joml.Matrix4f;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BeaconBlockEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;

/**
 * MOTOR DE RENDERIZADO DE RANGOS
 * Esta clase gestiona el dibujo de las áreas de efecto de los Beacons.
 * Utiliza un sistema de coordenadas relativas para posicionar el volumen de renderizado
 * de forma precisa entre los límites verticales del mundo (-64 a 319).
 */
public class RangeRenderer {
	public static final float AREA_ALPHA_FACE = 0.15f;
	public static final float AREA_ALPHA_LINE = 1.0f;

	
	/**
	 * BEACONS: Almacén de entidades cargadas. WeakHashMap evita fugas de memoria
	 * permitiendo que el GC limpie las entidades cuando el chunk se descarga.
	 */
	private static final Set<BeaconBlockEntity> BEACONS = Collections.newSetFromMap(new WeakHashMap<>());

	/**
	 * VISIBLE_BEACONS: Registro de posiciones con el renderizado activo.
	 * Persiste aunque la entidad sea descargada temporalmente por distancia.
	 */
	private static final Set<BlockPos> VISIBLE_BEACONS = new HashSet<>();

	// --- MÉTODOS DE CONTROL DE ESTADO ---

	/**
	 * Verifica si el área de un Beacon en una posición dada debe dibujarse.
	 */
	public static boolean isPositionVisible(BlockPos pos) {
		return VISIBLE_BEACONS.contains(pos);
	}

	/**
	 * Activa o desactiva la visibilidad del área. Invocado principalmente por el
	 * botón en la GUI del Beacon.
	 */
	public static void togglePosition(BlockPos pos) {
		if (!VISIBLE_BEACONS.remove(pos)) {
			VISIBLE_BEACONS.add(pos);
		}
	}

	/**
	 * Limpia el registro de visibilidad. Fundamental para evitar que se sigan
	 * viendo áreas cuando se pica el bloque.
	 */
	public static void removePosition(BlockPos pos) {
		VISIBLE_BEACONS.remove(pos);
	}

	/**
	 * Registra un BeaconBlockEntity en el motor de renderizado. Invocado usualmente
	 * en el constructor o al cargar la entidad.
	 */
	public static void register(BeaconBlockEntity beacon) {
		BEACONS.add(beacon);
	}

	// --- LÓGICA DE RENDERIZADO ---

	/**
	 * Punto de entrada del renderizado. Se ejecuta en cada frame del juego durante
	 * el renderizado del nivel.
	 */
	public static void onRenderLevel(RenderLevelStageEvent event) {
		// Solo dibujamos después de los bloques translúcidos
		// (Stage.AFTER_TRANSLUCENT_BLOCKS)
		// para asegurar que el blending de colores sea correcto y no tape el agua o
		// nubes.
		if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_TRANSLUCENT_BLOCKS)
			return;

		Minecraft mc = Minecraft.getInstance();
		if (mc.level == null)
			return;

		PoseStack poseStack = event.getPoseStack();
		Vec3 cameraPos = mc.gameRenderer.getMainCamera().getPosition();

		for (BeaconBlockEntity beacon : BEACONS) {
			// Verificamos que la entidad exista y no esté marcada para eliminarse
			if (beacon != null && !beacon.isRemoved()) {
				BlockPos pos = beacon.getBlockPos();

				// Solo renderizamos si el usuario activó la visibilidad para esta posición
				if (isPositionVisible(pos)) {
					// Doble comprobación: si el bloque ya no es un Beacon, limpiamos el estado
					if (mc.level.getBlockState(pos).is(Blocks.BEACON)) {
						renderBeaconArea(poseStack, cameraPos, beacon);
					} else {
						removePosition(pos);
					}
				}
			}
		}
	}

	/**
	 * Realiza el dibujo técnico del cubo (caras y bordes).
	 */
	private static void renderBeaconArea(PoseStack poseStack, Vec3 cameraPos, BeaconBlockEntity beacon) {
		// Centralizamos el cálculo de radio y dimensiones en BeaconData (limpieza de
		// lógica)
		BeaconData data = BeaconData.from(beacon);

		// Si el Beacon no tiene niveles (pirámide), no dibujamos nada
		if (data.radius() <= 0) {
			return;
		}
			
		// Obtenemos el color único (basado en la posición) y el alpha dinamico (efecto
		// de pulso)
		Color color = RangeRenderUtils.getUniqueColor(data.pos());
	    float r = color.getRed() / 255f, g = color.getGreen() / 255f, b = color.getBlue() / 255f;
	    float alpha = RangeRenderUtils.calculatePulseAlpha(AREA_ALPHA_FACE);
	    
		poseStack.pushPose();

		// Trasladamos a la posición RELATIVA del bloque respecto a la camara
		poseStack.translate(data.pos().getX() - cameraPos.x, 
			                data.pos().getY() - cameraPos.y, 
			                data.pos().getZ() - cameraPos.z);

		// Obtenemos el AABB (Caja de colisión/render) con offset anti-Z-fighting
		AABB box = data.getRenderingBox();
		Matrix4f mat = poseStack.last().pose();

		// Dibujar las caras solidas (pero translúcidas) Se usa QUADS_TYPE (definido en
		// Utils) que permite ver otras transparencias a traves.
		VertexConsumer faceBuf = mcBuffer(RangeRenderUtils.QUADS_TYPE);
		renderBoxFaces(mat, faceBuf, box, r, g, b, alpha);

		// Dibujar los bordes (líneas) Usamos el render de lineas nativo de Minecraft
		// para mayor claridad visual
		VertexConsumer lineBuf = mcBuffer(RenderType.lines());
		LevelRenderer.renderLineBox(poseStack, lineBuf, box, r, g, b, AREA_ALPHA_LINE);

		poseStack.popPose();
	}

	/**
	 * Atajo para obtener el buffer de vertices actual.
	 */
	private static VertexConsumer mcBuffer(RenderType type) {
		return Minecraft.getInstance().renderBuffers().bufferSource().getBuffer(type);
	}

	/**
	 * Genera manualmente los 24 vértices necesarios para las 6 caras del cubo.
	 */
	private static void renderBoxFaces(Matrix4f mat, VertexConsumer v, AABB b, float r, float g, float b1, float a) {
		float x1 = (float) b.minX, y1 = (float) b.minY, z1 = (float) b.minZ;
		float x2 = (float) b.maxX, y2 = (float) b.maxY, z2 = (float) b.maxZ;

		// Cara Inferior
		v.addVertex(mat, x1, y1, z1).setColor(r, g, b1, a);
		v.addVertex(mat, x2, y1, z1).setColor(r, g, b1, a);
		v.addVertex(mat, x2, y1, z2).setColor(r, g, b1, a);
		v.addVertex(mat, x1, y1, z2).setColor(r, g, b1, a);

		// Cara Superior
		v.addVertex(mat, x1, y2, z1).setColor(r, g, b1, a);
		v.addVertex(mat, x1, y2, z2).setColor(r, g, b1, a);
		v.addVertex(mat, x2, y2, z2).setColor(r, g, b1, a);
		v.addVertex(mat, x2, y2, z1).setColor(r, g, b1, a);

		// Cara Norte
		v.addVertex(mat, x1, y1, z1).setColor(r, g, b1, a);
		v.addVertex(mat, x1, y2, z1).setColor(r, g, b1, a);
		v.addVertex(mat, x2, y2, z1).setColor(r, g, b1, a);
		v.addVertex(mat, x2, y1, z1).setColor(r, g, b1, a);

		// Cara Sur
		v.addVertex(mat, x1, y1, z2).setColor(r, g, b1, a);
		v.addVertex(mat, x2, y1, z2).setColor(r, g, b1, a);
		v.addVertex(mat, x2, y2, z2).setColor(r, g, b1, a);
		v.addVertex(mat, x1, y2, z2).setColor(r, g, b1, a);

		// Cara Oeste
		v.addVertex(mat, x1, y1, z1).setColor(r, g, b1, a);
		v.addVertex(mat, x1, y1, z2).setColor(r, g, b1, a);
		v.addVertex(mat, x1, y2, z2).setColor(r, g, b1, a);
		v.addVertex(mat, x1, y2, z1).setColor(r, g, b1, a);

		// Cara Este
		v.addVertex(mat, x2, y1, z1).setColor(r, g, b1, a);
		v.addVertex(mat, x2, y2, z1).setColor(r, g, b1, a);
		v.addVertex(mat, x2, y2, z2).setColor(r, g, b1, a);
		v.addVertex(mat, x2, y1, z2).setColor(r, g, b1, a);
	}
}