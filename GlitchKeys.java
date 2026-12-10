package com.glitchteleport.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

/** The keybind of Glitch Teleport. Change it in the vanilla Controls menu, category "Glitch Teleport". */
public final class GlitchKeys {
	public static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
		Identifier.fromNamespaceAndPath("glitchteleport", "main"));

	/** Default key is G (GLFW code 71). */
	public static final KeyMapping TELEPORT = KeyBindingHelper.registerKeyBinding(
		new KeyMapping("key.glitchteleport.teleport", InputConstants.Type.KEYSYM, 71, CATEGORY));

	private GlitchKeys() {
	}

	/** Forces class initialisation, which registers the key. */
	public static void init() {
	}
}
