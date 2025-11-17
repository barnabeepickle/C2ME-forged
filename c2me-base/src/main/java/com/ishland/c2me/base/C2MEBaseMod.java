package com.ishland.c2me.base;

import com.ishland.c2me.base.common.config.ConfigSystem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod("c2me_base")
public class C2MEBaseMod {

    public C2MEBaseMod(IEventBus modEventBus) {
        modEventBus.addListener(this::commonSetup);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        ConfigSystem.flushConfig();
    }

}
