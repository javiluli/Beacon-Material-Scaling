package com.javiluli.beaconmaterialscaling.client;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import java.awt.Color;

public class RangeRenderUtils {

	/**
	 * Define el tipo de renderizado para las caras del cubo (translucidez y sin
	 * colisión de texturas). TIPO DE RENDERIZADO OPTIMIZADO: - COLOR_WRITE: Permite
	 * ver otras áreas a través de las transparencias. - NO_CULL: Permite ver las
	 * paredes desde el interior del área. - LEQUAL_DEPTH_TEST: Se oculta detrás de
	 * bloques sólidos, pero no tras otras áreas.
	 */
	public static final RenderType QUADS_TYPE = RenderType.create("beacon_prime_area",
			DefaultVertexFormat.POSITION_COLOR, VertexFormat.Mode.QUADS, 256, false, true,
			RenderType.CompositeState.builder()
					.setShaderState(RenderStateShard.POSITION_COLOR_SHADER)
					.setTransparencyState(RenderStateShard.TRANSLUCENT_TRANSPARENCY)
					.setWriteMaskState(RenderStateShard.COLOR_WRITE)
					.setDepthTestState(RenderStateShard.LEQUAL_DEPTH_TEST)
					.setCullState(RenderStateShard.NO_CULL)
					.createCompositeState(false));

	/**
	 * Genera un color único basado en las coordenadas del Beacon. Al usar un Hash
	 * de la posición, el color es persistente.
	 */
	public static Color getUniqueColor(BlockPos pos) {
		// Multiplicamos por 31 para que coordenadas cercanas den colores más distantes
		long hash = pos.asLong() * 31L;

		// Usamos HSB para obtener colores vibrantes y evitar colores demasiado oscuros
		// o grises
		float hue = Math.abs((hash % 360) / 360f);
		return Color.getHSBColor(hue, 0.75f, 0.85f);
	}

    /**
     * Cálculo del pulso de transparencia.
     */
    public static float calculatePulseAlpha(float baseAlpha) {
        float time = (float) (System.currentTimeMillis() % 2000L) / 2000L;
        float pulse = (float) Math.sin(time * 2 * Math.PI) * 0.03f;
        return Math.max(0.05f, baseAlpha + pulse);
    }
}