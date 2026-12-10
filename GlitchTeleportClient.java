package com.glitchteleport.client;

import com.glitchteleport.common.GlitchPackets;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

/** Client entrypoint: the keybind, the request to the server and the distortion overlay. */
public class GlitchTeleportClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		GlitchKeys.init();
		ClientPlayNetworking.registerGlobalReceiver(GlitchPackets.Distort.TYPE,
			(payload, ctx) -> Distortion.start(payload.ticks()));
		HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT,
			Identifier.fromNamespaceAndPath("glitchteleport", "distortion"), Distortion::render);
		ClientTickEvents.END_CLIENT_TICK.register(GlitchTeleportClient::tick);
	}

	private static void tick(Minecraft mc) {
		Distortion.tick();
		while (GlitchKeys.TELEPORT.consumeClick()) {
			if (mc.player == null || mc.screen != null) {
				continue;
			}
			if (!ClientPlayNetworking.canSend(GlitchPackets.Request.TYPE)) {
				mc.player.displayClientMessage(Component.translatable("glitchteleport.msg.no_server"), true);
				continue;
			}
			ClientPlayNetworking.send(new GlitchPackets.Request());
		}
	}
}
