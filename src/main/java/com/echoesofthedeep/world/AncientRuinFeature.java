package com.echoesofthedeep.world;

import com.echoesofthedeep.registry.ModBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;

/**
 * Builds a compact, supported ancient hall directly into suitable deep stone.
 * The room is deliberately bounded so it cannot carve through large cave systems.
 */
public final class AncientRuinFeature extends Feature<DefaultFeatureConfig> {
    private static final int RADIUS = 11;
    private static final int HALF_HEIGHT = 6;

    public AncientRuinFeature() {
        super(DefaultFeatureConfig.CODEC);
    }

    @Override
    public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
        StructureWorldAccess world = context.getWorld();
        BlockPos origin = context.getOrigin();
        Random random = context.getRandom();
        int radius = RADIUS + random.nextInt(3);

        // Reject wet, lava-filled, or open-cave sites before carving.
        for (int x = -radius - 1; x <= radius + 1; x += 2) {
            for (int z = -radius - 1; z <= radius + 1; z += 2) {
                for (int y = -HALF_HEIGHT; y <= HALF_HEIGHT; y += 2) {
                    BlockState state = world.getBlockState(origin.add(x, y, z));
                    if (state.isOf(Blocks.WATER) || state.isOf(Blocks.LAVA)
                            || state.isOf(Blocks.BEDROCK) || state.isOf(Blocks.END_PORTAL)
                            || state.isOf(Blocks.NETHER_PORTAL)) {
                        return false;
                    }
                }
            }
        }

        BlockPos.Mutable pos = new BlockPos.Mutable();
        for (int x = -radius; x <= radius; x++) {
            for (int z = -radius; z <= radius; z++) {
                double distance = Math.sqrt(x * x + z * z);
                for (int y = -HALF_HEIGHT; y <= HALF_HEIGHT; y++) {
                    pos.set(origin.getX() + x, origin.getY() + y, origin.getZ() + z);
                    if (distance > radius + 0.25) continue;

                    if (y == -HALF_HEIGHT) {
                        world.setBlockState(pos, floorState(x, z), Block.NOTIFY_LISTENERS);
                    } else if (y == HALF_HEIGHT) {
                        if (distance >= radius - 1.5) {
                            world.setBlockState(pos, ModBlocks.ANCIENT_STONE_BRICKS.getDefaultState(), Block.NOTIFY_LISTENERS);
                        } else {
                            world.setBlockState(pos, Blocks.AIR.getDefaultState(), Block.NOTIFY_LISTENERS);
                        }
                    } else if (distance >= radius - 1.2) {
                        world.setBlockState(pos, ModBlocks.ANCIENT_STONE_BRICKS.getDefaultState(), Block.NOTIFY_LISTENERS);
                    } else {
                        world.setBlockState(pos, Blocks.AIR.getDefaultState(), Block.NOTIFY_LISTENERS);
                    }
                }
            }
        }

        // Four structural pillars and their resonant caps.
        for (int x : new int[]{-7, 7}) {
            for (int z : new int[]{-7, 7}) {
                for (int y = -HALF_HEIGHT + 1; y < HALF_HEIGHT; y++) {
                    world.setBlockState(origin.add(x, y, z),
                            ModBlocks.CARVED_ANCIENT_STONE.getDefaultState(), Block.NOTIFY_LISTENERS);
                }
                world.setBlockState(origin.add(x, HALF_HEIGHT - 1, z),
                        ModBlocks.RESONANT_LAMP.getDefaultState(), Block.NOTIFY_LISTENERS);
            }
        }

        // Raised central dais, crystal centerpiece, and four cardinal aisle markers.
        for (int x = -3; x <= 3; x++) {
            for (int z = -3; z <= 3; z++) {
                if (x * x + z * z <= 10) {
                    world.setBlockState(origin.add(x, -HALF_HEIGHT + 1, z),
                            ModBlocks.CARVED_ANCIENT_STONE.getDefaultState(), Block.NOTIFY_LISTENERS);
                }
            }
        }
        world.setBlockState(origin.up(-HALF_HEIGHT + 2), ModBlocks.RESONANT_CRYSTAL.getDefaultState(), Block.NOTIFY_LISTENERS);
        world.setBlockState(origin.add(0, -HALF_HEIGHT + 3, 0), ModBlocks.RESONANT_LAMP.getDefaultState(), Block.NOTIFY_LISTENERS);
        for (int[] direction : new int[][]{{0, -9}, {0, 9}, {-9, 0}, {9, 0}}) {
            world.setBlockState(origin.add(direction[0], -HALF_HEIGHT + 1, direction[1]),
                    ModBlocks.RESONANT_LAMP.getDefaultState(), Block.NOTIFY_LISTENERS);
        }

        // Entry arch and a short stair approach.
        for (int y = -2; y <= 2; y++) {
            world.setBlockState(origin.add(0, y, -radius),
                    ModBlocks.CARVED_ANCIENT_STONE.getDefaultState(), Block.NOTIFY_LISTENERS);
        }
        for (int step = 1; step <= 4; step++) {
            for (int width = -2; width <= 2; width++) {
                world.setBlockState(origin.add(width, -HALF_HEIGHT + step / 2, -radius - step),
                        ModBlocks.ANCIENT_STONE_BRICKS.getDefaultState(), Block.NOTIFY_LISTENERS);
            }
        }
        return true;
    }

    private static BlockState floorState(int x, int z) {
        return (Math.abs(x) % 5 == 0 || Math.abs(z) % 5 == 0)
                ? ModBlocks.CARVED_ANCIENT_STONE.getDefaultState()
                : ModBlocks.ANCIENT_STONE_BRICKS.getDefaultState();
    }
}
