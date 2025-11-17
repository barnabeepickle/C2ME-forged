package com.ishland.c2me.rewrites.chunksystem.common.compat.lithium;

import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.ChunkPos;
import net.neoforged.fml.loading.FMLLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;

public class LithiumChunkStatusTrackerInvoker {

    private static final Logger LOGGER = LoggerFactory.getLogger(LithiumChunkStatusTrackerInvoker.class);
    private static final MethodHandle MH_onChunkInaccessible;

    static {
        MethodHandle mh_onChunkInaccessible = null;

        Class<?> clazzChunkStatusTracker;
        try {
            clazzChunkStatusTracker = Class.forName("net.caffeinemc.mods.lithium.common.world.chunk.ChunkStatusTracker");
        } catch (ClassNotFoundException e) {
            if (lithiumExists()) {
                LOGGER.warn("Couldn't find net.caffeinemc.mods.lithium.common.world.chunk.ChunkStatusTracker, yet FML claims lithium is there. Curious");
            }
            clazzChunkStatusTracker = null;
        }
        if (clazzChunkStatusTracker != null) {
            Method methodOnChunkInaccessible;
            try {
                methodOnChunkInaccessible = clazzChunkStatusTracker.getMethod("onChunkInaccessible", ServerWorld.class, ChunkPos.class);
            } catch (NoSuchMethodException e) {
                LOGGER.warn("Couldn't find net.caffeinemc.mods.lithium.common.world.chunk.ChunkStatusTracker#onChunkInaccessible(ServerWorld, ChunkPos), yet FML claims lithium is there. Curious");
                methodOnChunkInaccessible = null;
            }
            if (methodOnChunkInaccessible != null) {
                try {
                    mh_onChunkInaccessible = MethodHandles.lookup().unreflect(methodOnChunkInaccessible);
                } catch (IllegalAccessException e) {
                    LOGGER.warn("Couldn't access net.caffeinemc.mods.lithium.common.world.chunk.ChunkStatusTracker#onChunkInaccessible(ServerWorld, ChunkPos), yet FML claims lithium is there. Curious", e);
                }
            }
        }
        MH_onChunkInaccessible = mh_onChunkInaccessible;
    }

    private static boolean lithiumExists() {
        return FMLLoader.getLoadingModList().getMods().stream().anyMatch(modInfo1 -> modInfo1.getModId().equals("lithium"));
    }

    public static void invokeOnChunkInaccessible(ServerWorld world, ChunkPos pos) {
        if (MH_onChunkInaccessible != null) {
            try {
                MH_onChunkInaccessible.invokeExact(world, pos);
            } catch (Throwable e) {
                LOGGER.error("net.caffeinemc.mods.lithium.common.world.chunk.ChunkStatusTracker#onChunkInaccessible(ServerWorld, ChunkPos) failed", e);
            }
        }
    }

}
