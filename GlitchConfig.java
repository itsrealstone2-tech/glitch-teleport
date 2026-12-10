package com.glitchteleport.common;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Settings in config/glitchteleport.json. The server reads them. The keybind is set in the vanilla Controls menu. */
public final class GlitchConfig {
	private static final Logger LOGGER = LoggerFactory.getLogger("glitchteleport");
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("glitchteleport.json");
	private static GlitchConfig instance = new GlitchConfig();

	/** Longest distance, in blocks, that the glitch can reach. */
	public double rangeBlocks = 24.0;
	/** Cooldown after a glitch, in ticks (20 ticks = 1 second). */
	public int cooldownTicks = 40;

	public static GlitchConfig get() {
		return instance;
	}

	public static void load() {
		try {
			if (Files.exists(FILE)) {
				GlitchConfig read = GSON.fromJson(Files.readString(FILE), GlitchConfig.class);
				instance = read != null ? read : new GlitchConfig();
			}
		} catch (IOException | RuntimeException e) {
			LOGGER.warn("Could not read {}, using default settings", FILE, e);
			instance = new GlitchConfig();
		}
		instance.rangeBlocks = Math.max(4.0, Math.min(64.0, instance.rangeBlocks));
		instance.cooldownTicks = Math.max(0, Math.min(1200, instance.cooldownTicks));
		save();
	}

	private static void save() {
		try {
			Files.createDirectories(FILE.getParent());
			Files.writeString(FILE, GSON.toJson(instance));
		} catch (IOException e) {
			LOGGER.warn("Could not write {}", FILE, e);
		}
	}
}
