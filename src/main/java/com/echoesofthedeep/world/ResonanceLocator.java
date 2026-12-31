package com.echoesofthedeep.world;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.Optional;

/**
 * Searches a bounded area for the closest exposed or buried Resonant Crystal.
 * The compass calls this only on the logical server when a player activates it.
 */
public final class ResonanceLocator {
    private ResonanceLocator() {}

    public static Optional<BlockPos> findNearest(World world, BlockPos origin, int radius) {
        if (radius < 1) {
            return Optional.empty();
        }

        BlockPos nearest = null;
        long nearestDistanceSquared = (long) radius * radius * 3L + 1L;

        for (BlockPos candidate : BlockPos.iterate(
                origin.getX() - radius, origin.getY() - radius, origin.getZ() - radius,
                origin.getX() + radius, origin.getY() + radius, origin.getZ() + radius)) {
            BlockState state = world.getBlockState(candidate);
            if (!state.isOf(com.echoesofthedeep.registry.ModBlocks.RESONANT_CRYSTAL)) {
                continue;
            }

            long dx = (long) candidate.getX() - origin.getX();
            long dy = (long) candidate.getY() - origin.getY();
            long dz = (long) candidate.getZ() - origin.getZ();
            long distanceSquared = dx * dx + dy * dy + dz * dz;
            if (distanceSquared < nearestDistanceSquared) {
                nearestDistanceSquared = distanceSquared;
                nearest = candidate.toImmutable();
            }
        }

        return Optional.ofNullable(nearest);
    }
}
