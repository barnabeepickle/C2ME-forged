package com.ishland.c2me.client.uncapvd.common;

import com.ishland.c2me.client.uncapvd.ModuleEntryPoint;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

@Mod("c2me_client_uncapvd")
public class UncapVDInitializer {

    public UncapVDInitializer(IEventBus modEventBus) {
        if (ModuleEntryPoint.enabled) {
            modEventBus.addListener(RegisterPayloadHandlersEvent.class, ClientExtNetworking::registerListeners);
        }
    }

}
