package com.ishland.c2me.notickvd.common;

import com.ishland.c2me.notickvd.ModuleEntryPoint;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

@Mod("c2me_notickvd")
public class NoTickVDInitializer {

    public NoTickVDInitializer(IEventBus modEventBus) {
        if (ModuleEntryPoint.enabled && Config.enableExtRenderDistanceProtocol) {
            modEventBus.addListener(RegisterPayloadHandlersEvent.class, ServerExtNetworking::registerListeners);
        }
    }

}
