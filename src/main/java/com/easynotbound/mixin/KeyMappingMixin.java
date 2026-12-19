package com.easynotbound.mixin;

import com.easynotbound.KeyGuard;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyMapping.class)
public abstract class KeyMappingMixin {

	@ModifyVariable(method = "setKey", at = @At("HEAD"), argsOnly = true)
	private InputConstants.Key easynotbound$guardKey(InputConstants.Key newKey) {
		return KeyGuard.filter((KeyMapping) (Object) this, newKey);
	}

	@Inject(method = "setKey", at = @At("TAIL"))
	private void easynotbound$afterSetKey(InputConstants.Key newKey, CallbackInfo ci) {
		KeyGuard.afterSet((KeyMapping) (Object) this);
	}
}
