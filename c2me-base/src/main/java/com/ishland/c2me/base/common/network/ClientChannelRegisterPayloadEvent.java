package com.ishland.c2me.base.common.network;

import net.minecraft.util.Identifier;
import net.neoforged.bus.api.Event;

import java.util.Set;

public class ClientChannelRegisterPayloadEvent extends Event {

    private final Set<Identifier> channels;

    public ClientChannelRegisterPayloadEvent(Set<Identifier> channels) {
        this.channels = channels;
    }

    public Set<Identifier> getChannels() {
        return this.channels;
    }
}
