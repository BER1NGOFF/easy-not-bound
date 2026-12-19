package com.easynotbound;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class Config {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("easy_not_bound.json");

	/** Whether the mod is turned on. Can be changed from Mod Menu. */
	public static boolean enabled = true;

	private Config() {
	}

	public static void load() {
		if (!Files.exists(FILE)) {
			save();
			return;
		}
		try {
			String text = Files.readString(FILE, StandardCharsets.UTF_8);
			JsonObject json = JsonParser.parseString(text).getAsJsonObject();
			if (json.has("enabled")) {
				enabled = json.get("enabled").getAsBoolean();
			}
		} catch (Exception e) {
			System.err.println("[Easy Not Bound] Could not read config, using defaults: " + e);
		}
	}

	public static void save() {
		JsonObject json = new JsonObject();
		json.addProperty("enabled", enabled);
		try {
			Files.writeString(FILE, GSON.toJson(json), StandardCharsets.UTF_8);
		} catch (IOException e) {
			System.err.println("[Easy Not Bound] Could not save config: " + e);
		}
	}
}
