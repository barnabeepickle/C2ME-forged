package com.ishland.c2me.rewrites.chunksystem.common.fapi;

import net.minecraft.server.world.ChunkLevelType;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.chunk.WorldChunk;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.level.ChunkEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LifecycleEventInvoker {

    private static final Logger LOGGER = LoggerFactory.getLogger(LifecycleEventInvoker.class);

    public static void invokeChunkLoaded(ServerWorld world, WorldChunk chunk, boolean newChunk) {
        try {
            NeoForge.EVENT_BUS.post(new ChunkEvent.Load(chunk, newChunk));
        } catch (Throwable t) {
            LOGGER.error("Failed to invoke chunk load event (world={}, pos={}, newChunk={})", world, chunk.getPos(), newChunk, t);
        }
    }

    public static void invokeChunkUnload(ServerWorld world, WorldChunk chunk) {
        try {
            NeoForge.EVENT_BUS.post(new ChunkEvent.Unload(chunk));
        } catch (Throwable t) {
            LOGGER.error("Failed to invoke chunk unload event (world={}, pos={})", world, chunk.getPos(), t);
        }
    }

    private static boolean cachedNeedsInvokeChunkLevelTypeChange = false;

    public static boolean needsInvokeChunkLevelTypeChange() {
        return false; // noop
    }

    public static void invokeChunkLevelTypeChange(ServerWorld world, WorldChunk chunk, ChunkLevelType oldLevelType, ChunkLevelType newLevelType) {
        // noop
    }

}
