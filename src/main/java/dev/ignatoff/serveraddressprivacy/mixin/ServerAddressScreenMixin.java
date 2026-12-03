package dev.ignatoff.serveraddressprivacy.mixin;

import dev.ignatoff.serveraddressprivacy.AddressVisibilityToggle;
import dev.ignatoff.serveraddressprivacy.MaskableEditBox;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.DirectJoinServerScreen;
import net.minecraft.client.gui.screens.ManageServerScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Both screens keep the address in a private EditBox ipEdit that is rebuilt in init(), so one mixin covers them.
@Mixin({ManageServerScreen.class, DirectJoinServerScreen.class})
abstract class ServerAddressScreenMixin extends Screen {
	@Shadow
	private EditBox ipEdit;

	private ServerAddressScreenMixin(Component title) {
		super(title);
	}

	// init() also runs on every resize and rebuilds ipEdit from scratch, so the mask and the toggle are attached here
	// rather than in the constructor; TAIL is the first point where the new field exists with its value and position.
	@Inject(method = "init", at = @At("TAIL"))
	private void addAddressToggle(CallbackInfo ci) {
		MaskableEditBox address = (MaskableEditBox) this.ipEdit;
		address.serveraddressprivacy$setMasked(true);
		this.addRenderableWidget(new AddressVisibilityToggle(
			this.ipEdit.getRight() + 4,
			this.ipEdit.getY(),
			revealed -> address.serveraddressprivacy$setMasked(!revealed)
		));
	}
}
