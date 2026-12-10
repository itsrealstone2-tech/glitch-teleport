package com.glitchteleport.common;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

/** Payloads of Glitch Teleport. Both directions are registered on the client and the server. */
public final class GlitchPackets {
	private GlitchPackets() {
	}

	private static <T extends CustomPacketPayload> CustomPacketPayload.Type<T> typeOf(String path) {
		return new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath("glitchteleport", path));
	}

	/** Client to server: "glitch me to the block I am looking at". The server decides everything else. */
	public record Request() implements CustomPacketPayload {
		public static final Type<Request> TYPE = typeOf("request");
		public static final StreamCodec<RegistryFriendlyByteBuf, Request> CODEC =
			StreamCodec.of((buf, payload) -> { }, buf -> new Request());

		@Override
		public Type<? extends CustomPacketPayload> type() {
			return TYPE;
		}
	}

	/** Server to the glitching player's client: start the screen distortion for this many ticks. */
	public record Distort(int ticks) implements CustomPacketPayload {
		public static final Type<Distort> TYPE = typeOf("distort");
		public static final StreamCodec<RegistryFriendlyByteBuf, Distort> CODEC =
			StreamCodec.of((buf, payload) -> buf.writeVarInt(payload.ticks()), buf -> new Distort(buf.readVarInt()));

		@Override
		public Type<? extends CustomPacketPayload> type() {
			return TYPE;
		}
	}

	public static void register() {
		PayloadTypeRegistry.playC2S().register(Request.TYPE, Request.CODEC);
		PayloadTypeRegistry.playS2C().register(Distort.TYPE, Distort.CODEC);
	}
}
