package com.ishland.c2me.rewrites.chunk_serializer;

import com.ibm.asyncutil.util.Either;
import com.ishland.c2me.base.common.registry.SerializerAccess;
import com.ishland.c2me.rewrites.chunk_serializer.common.ChunkDataSerializer;
import com.ishland.c2me.rewrites.chunk_serializer.common.NbtWriter;
import net.minecraft.nbt.NbtElement;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod("c2me_rewrites_chunk_serializer")
public class TheMod {

    public TheMod(IEventBus eventBus) {
        if (ModuleEntryPoint.enabled) {
            SerializerAccess.registerSerializer((serializable, preferNbtCompound) -> {
                if (!preferNbtCompound) {
                NbtWriter nbtWriter = new NbtWriter();
                nbtWriter.start(NbtElement.COMPOUND_TYPE);
                ChunkDataSerializer.write(serializable, nbtWriter);
                nbtWriter.finishCompound();
                final byte[] data = nbtWriter.toByteArray();
                nbtWriter.release();
                return Either.right(data);
                } else {
                    return SerializerAccess.VANILLA.serialize(serializable, true);
                }
            });
        }
    }

}
