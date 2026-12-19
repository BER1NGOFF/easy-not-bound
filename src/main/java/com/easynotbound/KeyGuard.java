package com.easynotbound;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;

/** The actual logic: other key binds are not allowed to take the reserved key. */
public final class KeyGuard {
	private KeyGuard() {
	}

	/** True only while the player is changing key binds in a screen (not while options load at startup). */
	private static boolean shouldEnforce() {
		if (!Config.enabled || EasyNotBoundClient.RESERVED_KEY == null) {
			return false;
		}
		Minecraft mc = Minecraft.getInstance();
		return mc != null && mc.screen != null;
	}

	/** Called before any key bind gets a new key. Returns the key that should really be set. */
	public static InputConstants.Key filter(KeyMapping self, InputConstants.Key newKey) {
		if (!shouldEnforce() || self == EasyNotBoundClient.RESERVED_KEY || newKey == InputConstants.UNKNOWN) {
			return newKey;
		}
		KeyMapping reserved = EasyNotBoundClient.RESERVED_KEY;
		if (reserved.isUnbound()) {
			return newKey;
		}
		// Same key as the reserved one -> make this bind "Not Bound"
		return newKey.getName().equals(reserved.saveString()) ? InputConstants.UNKNOWN : newKey;
	}

	/** Called after a key bind got a new key. If it was the reserved key itself, free it from all other binds. */
	public static void afterSet(KeyMapping self) {
		if (self == EasyNotBoundClient.RESERVED_KEY && shouldEnforce()) {
			sweep();
		}
	}

	/** Sets every other bind that uses the reserved key to "Not Bound". */
	public static void sweep() {
		KeyMapping reserved = EasyNotBoundClient.RESERVED_KEY;
		Minecraft mc = Minecraft.getInstance();
		if (reserved == null || mc == null || mc.options == null || reserved.isUnbound()) {
			return;
		}
		String reservedName = reserved.saveString();
		for (KeyMapping other : mc.options.keyMappings) {
			if (other != reserved && other.saveString().equals(reservedName)) {
				other.setKey(InputConstants.UNKNOWN);
			}
		}
	}
}
