package com.easynotbound;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

/** The screen opened from Mod Menu (the "configure" button). */
public class ConfigScreen extends Screen {
	private final Screen parent;

	public ConfigScreen(Screen parent) {
		super(Component.translatable("easy_not_bound.config.title"));
		this.parent = parent;
	}

	private static Component toggleText() {
		return Component.translatable(
				"easy_not_bound.config.enabled",
				Component.translatable(Config.enabled ? "options.on" : "options.off")
		);
	}

	@Override
	protected void init() {
		int centerX = this.width / 2;
		int y = this.height / 2 - 10;

		this.addRenderableWidget(Button.builder(toggleText(), button -> {
			Config.enabled = !Config.enabled;
			Config.save();
			if (Config.enabled) {
				// Turned on: free the reserved key from any other bind right away
				KeyGuard.sweep();
				Minecraft.getInstance().options.save();
			}
			button.setMessage(toggleText());
		}).pos(centerX - 100, y).size(200, 20).build());

		this.addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> this.onClose())
				.pos(centerX - 100, y + 28).size(200, 20).build());
	}

	@Override
	public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
		super.render(graphics, mouseX, mouseY, delta);
		int centerX = this.width / 2;
		int top = this.height / 2 - 70;
		graphics.drawCenteredString(this.font, this.title, centerX, top, 0xFFFFFFFF);
		if (EasyNotBoundClient.RESERVED_KEY != null) {
			graphics.drawCenteredString(this.font, Component.translatable(
					"easy_not_bound.config.key",
					Component.translatable(EasyNotBoundClient.RESERVED_KEY.saveString())
			), centerX, top + 22, 0xFFAAAAAA);
		}
		graphics.drawCenteredString(this.font, Component.translatable("easy_not_bound.config.hint"), centerX, top + 34, 0xFFAAAAAA);
	}

	@Override
	public void onClose() {
		this.minecraft.setScreen(this.parent);
	}
}
