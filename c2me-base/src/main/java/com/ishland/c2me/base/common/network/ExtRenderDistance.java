package com.ishland.c2me.base.common.network;

import com.ishland.c2me.base.common.C2MEConstants;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.DirectionalPayloadHandler;
import net.neoforged.neoforge.network.handling.IPayloadHandler;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

public record ExtRenderDistance(int renderDistance) implements CustomPayload {

    private static final AtomicBoolean registered = new AtomicBoolean(false);
    private static final CopyOnWriteArrayList<IPayloadHandler<ExtRenderDistance>> serverHandlers = new CopyOnWriteArrayList<>();

    public static final PacketCodec<PacketByteBuf, ExtRenderDistance> CODEC = PacketCodec.of(ExtRenderDistance::write, ExtRenderDistance::new);
    public static final Id<ExtRenderDistance> ID = new Id<>(Identifier.of(C2MEConstants.MODID, C2MEConstants.EXT_RENDER_DISTANCE_ID));

    public static void register(final RegisterPayloadHandlersEvent event) {
        if (registered.compareAndSet(false, true)) {
            event.registrar("1").optional().playToServer(
                    ID,
                    CODEC,
                    (arg, iPayloadContext) -> {
                        for (IPayloadHandler<ExtRenderDistance> handler : serverHandlers) {
                            handler.handle(arg, iPayloadContext);
                        }
                    }
            );
        }
    }

    public static void registerServerHandler(final IPayloadHandler<ExtRenderDistance> handler) {
        serverHandlers.add(handler);
    }

    public ExtRenderDistance(PacketByteBuf buf) {
        this(buf.readVarInt());
    }

    public void write(PacketByteBuf buf) {
        buf.writeVarInt(renderDistance);
    }

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
