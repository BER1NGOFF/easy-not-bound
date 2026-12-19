package com.easynotbound;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public class EasyNotBoundClient implements ClientModInitializer {
	public static final String MOD_ID = "easy_not_bound";

	/** The key this mod reserves. Shown in Options > Controls > Key Binds. */
	public static KeyMapping RESERVED_KEY;

	@Override
	public void onInitializeClient() {
		Config.load();

		KeyMapping.Category category = KeyMapping.Category.register(Identifier.fromNamespaceAndPath(MOD_ID, "main"));

		// Default: the Enter key on the numpad (the "right" Enter). Change it in Key Binds.
		RESERVED_KEY = KeyBindingHelper.registerKeyBinding(new KeyMapping(
				"key.easy_not_bound.reserved",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_KP_ENTER,
				category
		));
	}
}
