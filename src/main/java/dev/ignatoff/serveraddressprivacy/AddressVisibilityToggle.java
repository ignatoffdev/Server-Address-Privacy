package dev.ignatoff.serveraddressprivacy;

import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.components.ImageWidget;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.InputWithModifiers;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class AddressVisibilityToggle extends AbstractButton {
	private static final Identifier EYE_OPEN = Identifier.fromNamespaceAndPath("server-address-privacy", "icon/eye_open");
	private static final Identifier EYE_CLOSED = Identifier.fromNamespaceAndPath("server-address-privacy", "icon/eye_closed");
	private static final Component SHOW = Component.translatable("server-address-privacy.address.show");
	private static final Component HIDE = Component.translatable("server-address-privacy.address.hide");
	private static final int SIZE = 20;
	private static final int ICON_SIZE = 16;

	// RenderPipeline moved packages between 26.2 and 26.3, so a direct blitSprite call here would only link on one of
	// them. ImageWidget does the blit on the game's side and is identical in both.
	private final ImageWidget icon = ImageWidget.sprite(ICON_SIZE, ICON_SIZE, EYE_CLOSED);
	private final BooleanConsumer onToggle;
	private boolean revealed;

	public AddressVisibilityToggle(int x, int y, BooleanConsumer onToggle) {
		super(x, y, SIZE, SIZE, SHOW);
		this.onToggle = onToggle;
		this.icon.setX(x + (SIZE - ICON_SIZE) / 2);
		this.icon.setY(y + (SIZE - ICON_SIZE) / 2);
		this.setTooltip(Tooltip.create(SHOW));
	}

	@Override
	public void onPress(InputWithModifiers input) {
		this.revealed = !this.revealed;
		Component message = this.revealed ? HIDE : SHOW;
		this.setMessage(message);
		this.setTooltip(Tooltip.create(message));
		this.icon.updateResource(this.revealed ? EYE_OPEN : EYE_CLOSED);
		this.onToggle.accept(this.revealed);
	}

	@Override
	protected void extractContents(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
		this.extractDefaultSprite(graphics);
		this.icon.extractRenderState(graphics, mouseX, mouseY, a);
	}

	@Override
	protected void updateWidgetNarration(NarrationElementOutput output) {
		this.defaultButtonNarrationText(output);
	}
}
