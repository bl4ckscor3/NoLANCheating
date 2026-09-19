package bl4ckscor3.mod.nolancheating.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import bl4ckscor3.mod.nolancheating.Config;
import net.minecraft.client.gui.layouts.GridLayout;
import net.minecraft.client.gui.layouts.LayoutElement;

@Mixin(targets = "io.github.satxm.mcwifipnp.client.WorldOptionsScreenNew")
public class WorldOptionsScreenNewMixin {
	@WrapOperation(method = "generalOptions", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/layouts/GridLayout$RowHelper;addChild(Lnet/minecraft/client/gui/layouts/LayoutElement;)Lnet/minecraft/client/gui/layouts/LayoutElement;", ordinal = 0))
	private LayoutElement nolancheating$maybeRemoveAllowHostCommandsButton(GridLayout.RowHelper instance, LayoutElement widget, Operation<LayoutElement> original) {
		if (Config.CONFIG.removeButtonInWorldOptionsScreen.get())
			return null;
		else
			return original.call(instance, widget);
	}

	@WrapOperation(method = "multiplayerOptions", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/layouts/GridLayout$RowHelper;addChild(Lnet/minecraft/client/gui/layouts/LayoutElement;)Lnet/minecraft/client/gui/layouts/LayoutElement;", ordinal = 1))
	private LayoutElement nolancheating$maybeRemoveGuestCommandAccessButton(GridLayout.RowHelper instance, LayoutElement widget, Operation<LayoutElement> original) {
		if (Config.CONFIG.removeButtonInWorldOptionsScreen.get())
			return null;
		else
			return original.call(instance, widget);
	}
}
