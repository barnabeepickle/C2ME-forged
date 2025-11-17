package com.ishland.c2me.notickvd.common;

import com.ishland.c2me.base.common.network.ExtRenderDistance;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

public class ServerExtNetworking {

    public static void registerListeners(RegisterPayloadHandlersEvent event) {
        ExtRenderDistance.register(event);
        ExtRenderDistance.registerServerHandler((payload, iPayloadContext) -> {
            if (iPayloadContext.listener() instanceof IRenderDistanceOverride iRenderDistanceOverride) {
                iRenderDistanceOverride.c2me_notickvd$setRenderDistance(payload.renderDistance());
            }
        });
    }

}
