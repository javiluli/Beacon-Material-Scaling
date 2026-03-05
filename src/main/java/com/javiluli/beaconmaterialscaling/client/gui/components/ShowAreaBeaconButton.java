package com.javiluli.beaconmaterialscaling.client.gui.components;

import com.javiluli.beaconmaterialscaling.BeaconMaterialScaling;
import com.javiluli.beaconmaterialscaling.client.RangeRenderer;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.components.WidgetSprites;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class ShowAreaBeaconButton extends ImageButton {
	private static final String URL_SPRITE_BUTTON = "container/beacon/button";
	private static final String URL_SPRITE_BUTTON_DISABLED = "container/beacon/button_disabled";
	private static final String URL_SPRITE_BUTTON_HIGHLIGTED = "container/beacon/button_highlighted";
	private static final String URL_SPRITE_BUTTON_SELECTED = "container/beacon/button_selected";
	private static final String URL_SPRITE_BUTTON_ICON = "textures/gui/sprites/container/beacon/area_icon.png";

	// Estos son los sprites que definiste tú al principio
	private static final WidgetSprites SPRITES = new WidgetSprites(
			ResourceLocation.fromNamespaceAndPath(BeaconMaterialScaling.MODID, URL_SPRITE_BUTTON),
			ResourceLocation.fromNamespaceAndPath(BeaconMaterialScaling.MODID, URL_SPRITE_BUTTON_DISABLED),
			ResourceLocation.fromNamespaceAndPath(BeaconMaterialScaling.MODID, URL_SPRITE_BUTTON_HIGHLIGTED),
			ResourceLocation.fromNamespaceAndPath(BeaconMaterialScaling.MODID, URL_SPRITE_BUTTON_SELECTED));

	private static final ResourceLocation ICON_SHOW_AREA = ResourceLocation.fromNamespaceAndPath(BeaconMaterialScaling.MODID,
			URL_SPRITE_BUTTON_ICON);

	private final BlockPos beaconPos;

	public ShowAreaBeaconButton(int x, int y, BlockPos pos) {
		// Al pulsar (onPress), llamamos a RangeRenderer (tu otra clase)
		super(x, y, 10, 10, SPRITES, (button) -> {
			RangeRenderer.togglePosition(pos);
			((ShowAreaBeaconButton) button).updateTooltip();
		});
		this.beaconPos = pos;
		this.updateTooltip();
	}

	public void updateTooltip() {
		boolean isVisible = RangeRenderer.isPositionVisible(this.beaconPos);
		String key = isVisible ? "tooltip.beaconmaterialscaling.hide_area" : "tooltip.beaconmaterialscaling.show_area";
		this.setTooltip(Tooltip.create(Component.translatable(key)));
	}

	@Override
	public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
		ResourceLocation spriteToRender;

		boolean isVisible = RangeRenderer.isPositionVisible(this.beaconPos);

		if (!this.active) {
			spriteToRender = SPRITES.get(false, false); // button_disabled
		} else if (isVisible) {
			// Si está seleccionado, manda button_selected
			spriteToRender = ResourceLocation.fromNamespaceAndPath(BeaconMaterialScaling.MODID, URL_SPRITE_BUTTON_SELECTED);
		} else if (this.isHovered()) {
			// Usamos solo isHovered() para que el "foco" del click no lo deje trabado
			spriteToRender = ResourceLocation.fromNamespaceAndPath(BeaconMaterialScaling.MODID, URL_SPRITE_BUTTON_HIGHLIGTED);
		} else {
			// Si no está seleccionado y el ratón NO está encima, vuelve a button normal
			spriteToRender = SPRITES.get(true, false); // button
		}

		// Dibujamos el fondo
		guiGraphics.blitSprite(spriteToRender, this.getX(), this.getY(), this.width, this.height);
		// Dibujamos el icono
		guiGraphics.blit(ICON_SHOW_AREA, this.getX(), this.getY(), 0, 0, 10, 10, 10, 10);
	}
}
