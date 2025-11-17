package com.ishland.c2me.base.mixin.network;

import com.ishland.c2me.base.common.network.ClientChannelRegisterPayloadEvent;
import net.minecraft.client.network.ClientCommonNetworkHandler;
import net.minecraft.network.packet.s2c.common.CustomPayloadS2CPacket;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.network.payload.MinecraftRegisterPayload;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientCommonNetworkHandler.class)
public class MixinClientCommonNetworkHandler {

    @Inject(method = "onCustomPayload(Lnet/minecraft/network/packet/s2c/common/CustomPayloadS2CPacket;)V", at = @At(value = "INVOKE", target = "Lnet/neoforged/neoforge/network/registration/NetworkRegistry;onMinecraftRegister(Lnet/minecraft/network/ClientConnection;Ljava/util/Set;)V", shift = At.Shift.AFTER))
    private void onCustomPayloadMinecraftRegister(CustomPayloadS2CPacket packet, CallbackInfo ci) {
        if (packet.payload() instanceof MinecraftRegisterPayload minecraftRegisterPayload) {
            NeoForge.EVENT_BUS.post(new ClientChannelRegisterPayloadEvent(minecraftRegisterPayload.newChannels()));
        }
    }

}
