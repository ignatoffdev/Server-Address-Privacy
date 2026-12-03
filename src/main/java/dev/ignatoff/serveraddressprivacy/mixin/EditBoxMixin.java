package dev.ignatoff.serveraddressprivacy.mixin;

import dev.ignatoff.serveraddressprivacy.MaskableEditBox;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(EditBox.class)
abstract class EditBoxMixin implements MaskableEditBox {
	@Shadow
	private int cursorPos;

	@Unique
	private boolean masked;

	@Shadow
	protected abstract void scrollTo(int pos);

	@Override
	public void serveraddressprivacy$setMasked(boolean masked) {
		this.masked = masked;
		// displayPos was last computed against the other string's glyph widths
		this.scrollTo(this.cursorPos);
	}

	/*
	 * A TextFormatter would only swap glyphs at draw time, while cursor, selection, clicks and scrolling keep measuring
	 * the real value. All of those go through Font#plainSubstrByWidth, so handing it a same-length run of '*' keeps every
	 * index valid and makes the asterisks the only thing that ever gets measured or drawn.
	 */
	@ModifyArg(
		method = {"extractWidgetRenderState", "findClickedPositionInText", "scrollTo"},
		at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Font;plainSubstrByWidth(Ljava/lang/String;I)Ljava/lang/String;"),
		index = 0
	)
	private String maskMeasuredText(String text) {
		return this.masked ? "*".repeat(text.length()) : text;
	}

	@ModifyArg(
		method = "scrollTo",
		at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Font;plainSubstrByWidth(Ljava/lang/String;IZ)Ljava/lang/String;"),
		index = 0
	)
	private String maskMeasuredTextReverse(String text) {
		return this.masked ? "*".repeat(text.length()) : text;
	}

	// createNarrationMessage is the only place the narrator reads the value ("gui.narrate.editBox", label, value);
	// swapping just the value argument keeps the vanilla "<label> edit box: ..." phrasing.
	@ModifyArg(
		method = "createNarrationMessage",
		at = @At(value = "INVOKE", target = "Lnet/minecraft/network/chat/Component;translatable(Ljava/lang/String;[Ljava/lang/Object;)Lnet/minecraft/network/chat/MutableComponent;"),
		index = 1
	)
	private Object[] maskNarratedValue(Object[] args) {
		if (this.masked) {
			args[1] = Component.translatable("server-address-privacy.narration.address_hidden");
		}
		return args;
	}
}
