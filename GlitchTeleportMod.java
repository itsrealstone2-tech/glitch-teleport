package com.glitchteleport;

import com.glitchteleport.common.GlitchConfig;
import com.glitchteleport.common.GlitchPackets;
import com.glitchteleport.server.GlitchServer;
import net.fabricmc.api.ModInitializer;

/** Common entrypoint: settings, network payloads and the server-side logic. Runs on the client and the server. */
public class GlitchTeleportMod implements ModInitializer {
	public static final String MOD_ID = "glitchteleport";

	@Override
	public void onInitialize() {
		GlitchConfig.load();
		GlitchPackets.register();
		GlitchServer.init();
	}
}
