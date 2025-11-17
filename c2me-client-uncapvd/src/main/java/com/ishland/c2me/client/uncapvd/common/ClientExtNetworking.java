package com.ishland.c2me.client.uncapvd.common;

import com.ishland.c2me.base.common.network.ClientChannelRegisterPayloadEvent;
import com.ishland.c2me.base.common.network.ExtRenderDistance;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.NetworkPhase;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.NetworkRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.BooleanSupplier;

public class ClientExtNetworking {

    public static final Logger LOGGER = LoggerFactory.getLogger("C2ME ClientExtNetworking");

    public static void sendViewDistance(int viewDistance, MinecraftClient client) {
        if (!client.isOnThread()) {
            new IllegalStateException("Tried to send packet not on client thread!").printStackTrace();
            return;
        }
        ClientPlayNetworkHandler handler = client.getNetworkHandler();
        if (handler == null) return;
        if (handler.getPhase() == NetworkPhase.PLAY && NetworkRegistry.hasChannel(handler, ExtRenderDistance.ID.id())) {
            LOGGER.info("Changing view distance to {} (play stage)", viewDistance);
            PacketDistributor.sendToServer(new ExtRenderDistance(viewDistance));
            return;
        }
        if (handler.getPhase() == NetworkPhase.CONFIGURATION && NetworkRegistry.hasChannel(handler, ExtRenderDistance.ID.id())) {
            LOGGER.info("Changing view distance to {} (config stage)", viewDistance);
            PacketDistributor.sendToServer(new ExtRenderDistance(viewDistance));
            return;
        }
    }

    private static boolean catchExceptions(BooleanSupplier supplier) {
        try {
            return supplier.getAsBoolean();
        } catch (IllegalStateException e) {
            return false; // not connected
        }
    }

    public static void registerListeners(final RegisterPayloadHandlersEvent event) {
        ExtRenderDistance.register(event);
        NeoForge.EVENT_BUS.addListener(ClientChannelRegisterPayloadEvent.class, event1 -> {
            if (event1.getChannels().contains(ExtRenderDistance.ID.id())) {
                if (Config.enableExtRenderDistanceProtocol) {
                    LOGGER.info("Joined server with {} support", ExtRenderDistance.ID.id());
                    MinecraftClient.getInstance().execute(() -> MinecraftClient.getInstance().options.sendClientSettings());
                } else {
                    LOGGER.info("Server supports {} but it is disabled in config", ExtRenderDistance.ID.id());
                }
            }
        });
    }

}
