package com.echoesofthedeep.world;

import com.echoesofthedeep.registry.ModBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;

/**
 * Bounded procedural ruins for the first Echoes civilization districts.
 * Each placement chooses a distinct room archetype so underground discoveries
 * are not all identical. These are intentionally compact modular ruins, not
 * the final full-scale capital structure set.
 */
public final class AncientRuinFeature extends Feature<DefaultFeatureConfig> {
    private static final int HALF_HEIGHT = 6;

    public AncientRuinFeature() {
        super(DefaultFeatureConfig.CODEC);
    }

    @Override
    public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
        StructureWorldAccess world = context.getWorld();
        BlockPos origin = context.getOrigin();
        Random random = context.getRandom();
        int radius = 10 + random.nextInt(4);

        // Validate the entire footprint, including the entrance apron. Checking
        // every block prevents carving into caves, fluids, portals, or valuable
        // non-stone blocks and avoids partial ruins at chunk/world boundaries.
        int footprint = radius + 5;
        for (int x = -footprint; x <= footprint; x++) {
            for (int z = -footprint; z <= footprint; z++) {
                for (int y = -HALF_HEIGHT; y <= HALF_HEIGHT; y++) {
                    BlockState state = world.getBlockState(origin.add(x, y, z));
                    if (!state.isIn(BlockTags.BASE_STONE_OVERWORLD)
                            || state.getFluidState().isStill() == false
                            || state.isOf(Blocks.BEDROCK)
                            || state.isOf(Blocks.END_PORTAL)
                            || state.isOf(Blocks.NETHER_PORTAL)) {
                        return false;
                    }
                }
            }
        }

        buildShell(world, origin, radius);
        buildPillars(world, origin, radius);
        switch (random.nextInt(9)) {
            case 0 -> buildArchive(world, origin, radius);
            case 1 -> buildLaboratory(world, origin, radius);
            case 2 -> buildRailStation(world, origin, radius);
            case 3 -> buildVault(world, origin, radius);
            case 4 -> buildPalaceHall(world, origin, radius);
            case 5 -> buildCastleKeep(world, origin, radius);
            case 6 -> buildCathedral(world, origin, radius);
            case 7 -> buildCapitalForum(world, origin, radius);
            default -> buildResonanceHall(world, origin, radius);
        }
        buildEntrance(world, origin, radius);
        return true;
    }

    private static void buildShell(StructureWorldAccess world, BlockPos origin, int radius) {
        BlockPos.Mutable pos = new BlockPos.Mutable();
        for (int x = -radius; x <= radius; x++) {
            for (int z = -radius; z <= radius; z++) {
                double distance = Math.sqrt(x * x + z * z);
                if (distance > radius + 0.25) continue;
                for (int y = -HALF_HEIGHT; y <= HALF_HEIGHT; y++) {
                    pos.set(origin.getX() + x, origin.getY() + y, origin.getZ() + z);
                    if (y == -HALF_HEIGHT) {
                        world.setBlockState(pos, floorState(x, z), Block.NOTIFY_LISTENERS);
                    } else if (y == HALF_HEIGHT && distance >= radius - 1.5) {
                        world.setBlockState(pos, ModBlocks.ANCIENT_STONE_BRICKS.getDefaultState(), Block.NOTIFY_LISTENERS);
                    } else if (y == HALF_HEIGHT || distance >= radius - 1.2) {
                        world.setBlockState(pos, Blocks.AIR.getDefaultState(), Block.NOTIFY_LISTENERS);
                    } else {
                        world.setBlockState(pos, Blocks.AIR.getDefaultState(), Block.NOTIFY_LISTENERS);
                    }
                }
            }
        }
    }

    private static void buildPillars(StructureWorldAccess world, BlockPos origin, int radius) {
        int inset = Math.max(5, radius - 4);
        for (int x : new int[]{-inset, inset}) {
            for (int z : new int[]{-inset, inset}) {
                for (int y = -HALF_HEIGHT + 1; y < HALF_HEIGHT; y++) {
                    set(world, origin.add(x, y, z), ModBlocks.CARVED_ANCIENT_STONE.getDefaultState());
                }
                set(world, origin.add(x, HALF_HEIGHT - 1, z), ModBlocks.RESONANT_LAMP.getDefaultState());
            }
        }
    }

    private static void buildResonanceHall(StructureWorldAccess world, BlockPos o, int r) {
        for (int x = -3; x <= 3; x++) for (int z = -3; z <= 3; z++) {
            if (x * x + z * z <= 10) set(world, o.add(x, -5, z), ModBlocks.CARVED_ANCIENT_STONE.getDefaultState());
        }
        set(world, o.add(0, -4, 0), ModBlocks.RESONANT_CRYSTAL.getDefaultState());
        set(world, o.add(0, -3, 0), ModBlocks.RESONANT_LAMP.getDefaultState());
        for (int[] d : new int[][]{{0,-8},{0,8},{-8,0},{8,0}}) set(world,o.add(d[0],-5,d[1]),ModBlocks.RESONANT_LAMP.getDefaultState());
    }

    private static void buildArchive(StructureWorldAccess world, BlockPos o, int r) {
        // Four book galleries with central reading dais and upper balcony ledges.
        for (int side : new int[]{-1, 1}) {
            for (int y : new int[]{-4, -1, 2}) {
                for (int i = -6; i <= 6; i++) {
                    set(world, o.add(side * 7, y, i), Blocks.BOOKSHELF.getDefaultState());
                    set(world, o.add(i, y, side * 7), Blocks.BOOKSHELF.getDefaultState());
                }
            }
        }
        for (int x = -4; x <= 4; x++) for (int z = -4; z <= 4; z++) {
            if (Math.abs(x) == 4 || Math.abs(z) == 4) set(world,o.add(x,0,z),ModBlocks.MEMORY_GLASS.getDefaultState());
        }
        set(world,o.add(0,-5,0),ModBlocks.ANCIENT_METAL_BLOCK.getDefaultState());
        set(world,o.add(0,-4,0),Blocks.LECTERN.getDefaultState());
        for (int x : new int[]{-5,5}) for (int z : new int[]{-5,5}) set(world,o.add(x,3,z),ModBlocks.RESONANT_LAMP.getDefaultState());
    }

    private static void buildLaboratory(StructureWorldAccess world, BlockPos o, int r) {
        for (int x = -5; x <= 5; x++) for (int z = -5; z <= 5; z++) {
            if (Math.abs(x) == 5 || Math.abs(z) == 5) set(world,o.add(x,-4,z),ModBlocks.ANCIENT_METAL_BLOCK.getDefaultState());
        }
        for (int x : new int[]{-6,6}) for (int z : new int[]{-6,6}) {
            set(world,o.add(x,-5,z),Blocks.IRON_BLOCK.getDefaultState());
            set(world,o.add(x,-4,z),Blocks.IRON_BARS.getDefaultState());
            set(world,o.add(x,-3,z),ModBlocks.RESONANT_LAMP.getDefaultState());
        }
        for (int x = -2; x <= 2; x++) for (int z = -2; z <= 2; z++) {
            set(world,o.add(x,-5,z),ModBlocks.MEMORY_GLASS.getDefaultState());
        }
        set(world,o.add(0,-4,0),ModBlocks.RESONANT_CRYSTAL.getDefaultState());
        for (int x : new int[]{-8,8}) for (int z = -2; z <= 2; z++) set(world,o.add(x,-5,z),Blocks.IRON_BLOCK.getDefaultState());
        set(world,o.add(-8,-4,0),Blocks.LEVER.getDefaultState());
        set(world,o.add(8,-4,0),Blocks.REDSTONE_LAMP.getDefaultState());
    }

    private static void buildRailStation(StructureWorldAccess world, BlockPos o, int r) {
        for (int x = -r + 2; x <= r - 2; x++) {
            set(world,o.add(x,-5,0),Blocks.POLISHED_DEEPSLATE.getDefaultState());
            set(world,o.add(x,-4,0),Blocks.RAIL.getDefaultState());
            if (Math.abs(x) % 4 == 0) {
                set(world,o.add(x,-3,-3),ModBlocks.RESONANT_LAMP.getDefaultState());
                set(world,o.add(x,-3,3),ModBlocks.RESONANT_LAMP.getDefaultState());
            }
        }
        for (int z : new int[]{-5,5}) for (int x = -5; x <= 5; x++) {
            set(world,o.add(x,-5,z),ModBlocks.ANCIENT_STONE_BRICKS.getDefaultState());
        }
        set(world,o.add(-r+3,-4,0),Blocks.STONE_BUTTON.getDefaultState());
        set(world,o.add(r-3,-4,0),Blocks.STONE_BUTTON.getDefaultState());
        for (int x : new int[]{-7,7}) for (int y=-4;y<=2;y++) {
            set(world,o.add(x,y,-5),ModBlocks.CARVED_ANCIENT_STONE.getDefaultState());
            set(world,o.add(x,y,5),ModBlocks.CARVED_ANCIENT_STONE.getDefaultState());
        }
    }

    private static void buildVault(StructureWorldAccess world, BlockPos o, int r) {
        for (int ring = 3; ring <= 7; ring += 2) {
            for (int x = -ring; x <= ring; x++) for (int z = -ring; z <= ring; z++) {
                if (Math.abs(x) == ring || Math.abs(z) == ring) {
                    set(world,o.add(x,-4,z),ModBlocks.ANCIENT_METAL_BLOCK.getDefaultState());
                }
            }
        }
        for (int x = -2; x <= 2; x++) for (int z = -2; z <= 2; z++) {
            set(world,o.add(x,-5,z),ModBlocks.CARVED_ANCIENT_STONE.getDefaultState());
        }
        set(world,o.add(0,-4,0),ModBlocks.RESONANT_CRYSTAL.getDefaultState());
        for (int[] d : new int[][]{{-8,0},{8,0},{0,-8},{0,8}}) {
            set(world,o.add(d[0],-4,d[1]),Blocks.IRON_BARS.getDefaultState());
            set(world,o.add(d[0],-3,d[1]),ModBlocks.RESONANT_LAMP.getDefaultState());
        }
    }


    private static void buildPalaceHall(StructureWorldAccess world, BlockPos o, int r) {
        // Symmetric throne hall with a raised dais, flanking galleries, and royal columns.
        for (int x=-7;x<=7;x++) for (int z=-5;z<=5;z++) {
            if (Math.abs(x)==7 || Math.abs(z)==5) set(world,o.add(x,-4,z),ModBlocks.CARVED_ANCIENT_STONE.getDefaultState());
        }
        for (int x : new int[]{-6,-3,3,6}) {
            for (int y=-4;y<=3;y++) set(world,o.add(x,y,-4),ModBlocks.ANCIENT_STONE_BRICKS.getDefaultState());
            set(world,o.add(x,3,-4),ModBlocks.RESONANT_LAMP.getDefaultState());
        }
        for (int x=-3;x<=3;x++) for (int z=1;z<=4;z++) set(world,o.add(x,-5,z),ModBlocks.ANCIENT_METAL_BLOCK.getDefaultState());
        set(world,o.add(0,-4,4),ModBlocks.RESONANT_CRYSTAL.getDefaultState());
        for (int x=-8;x<=8;x++) set(world,o.add(x,3,-8),ModBlocks.MEMORY_GLASS.getDefaultState());
    }

    private static void buildCastleKeep(StructureWorldAccess world, BlockPos o, int r) {
        // Compact keep, battlements, four corner towers, and an inner courtyard.
        for (int x=-8;x<=8;x++) for (int z=-8;z<=8;z++) {
            if (Math.abs(x)==8 || Math.abs(z)==8) {
                for (int y=-5;y<=3;y++) set(world,o.add(x,y,z),ModBlocks.ANCIENT_STONE_BRICKS.getDefaultState());
                if ((x+z)%2==0) set(world,o.add(x,4,z),ModBlocks.CARVED_ANCIENT_STONE.getDefaultState());
            }
        }
        for (int x : new int[]{-7,7}) for (int z : new int[]{-7,7}) {
            for (int y=-5;y<=5;y++) set(world,o.add(x,y,z),ModBlocks.CARVED_ANCIENT_STONE.getDefaultState());
            set(world,o.add(x,5,z),ModBlocks.RESONANT_LAMP.getDefaultState());
        }
        for (int x=-3;x<=3;x++) for (int z=-3;z<=3;z++) {
            if (Math.abs(x)==3 || Math.abs(z)==3) set(world,o.add(x,-5,z),ModBlocks.ANCIENT_METAL_BLOCK.getDefaultState());
        }
    }

    private static void buildCathedral(StructureWorldAccess world, BlockPos o, int r) {
        // Long nave, transepts, side-aisle columns, and a luminous apse.
        for (int z=-9;z<=9;z++) for (int x=-4;x<=4;x++) {
            if (Math.abs(x)==4) {
                set(world,o.add(x,-5,z),ModBlocks.ANCIENT_STONE_BRICKS.getDefaultState());
                for (int y=-4;y<=3;y+=3) set(world,o.add(x,y,z),ModBlocks.CARVED_ANCIENT_STONE.getDefaultState());
            }
        }
        for (int x=-9;x<=9;x++) {
            set(world,o.add(x,-5,0),ModBlocks.CARVED_ANCIENT_STONE.getDefaultState());
            set(world,o.add(x,-5,1),ModBlocks.CARVED_ANCIENT_STONE.getDefaultState());
        }
        for (int z : new int[]{-7,-3,3,7}) for (int x : new int[]{-3,3}) {
            for (int y=-4;y<=3;y++) set(world,o.add(x,y,z),ModBlocks.CARVED_ANCIENT_STONE.getDefaultState());
            set(world,o.add(x,3,z),ModBlocks.RESONANT_LAMP.getDefaultState());
        }
        for (int x=-2;x<=2;x++) set(world,o.add(x,-4,9),ModBlocks.MEMORY_GLASS.getDefaultState());
        set(world,o.add(0,-4,-8),ModBlocks.RESONANT_CRYSTAL.getDefaultState());
    }

    private static void buildCapitalForum(StructureWorldAccess world, BlockPos o, int r) {
        // Public forum with four radial avenues, fountain-like crystal monument, and civic lamps.
        for (int arm=-r+2;arm<=r-2;arm++) {
            for (int width=-2;width<=2;width++) {
                set(world,o.add(width,-5,arm),ModBlocks.ANCIENT_STONE_BRICKS.getDefaultState());
                set(world,o.add(arm,-5,width),ModBlocks.ANCIENT_STONE_BRICKS.getDefaultState());
            }
        }
        for (int x=-5;x<=5;x++) for (int z=-5;z<=5;z++) {
            if (Math.abs(x)==5 || Math.abs(z)==5) set(world,o.add(x,-5,z),ModBlocks.CARVED_ANCIENT_STONE.getDefaultState());
        }
        set(world,o.add(0,-4,0),ModBlocks.RESONANT_CRYSTAL.getDefaultState());
        set(world,o.add(0,-3,0),ModBlocks.RESONANT_LAMP.getDefaultState());
        for (int[] d : new int[][]{{-9,-9},{9,-9},{-9,9},{9,9}}) {
            set(world,o.add(d[0],-5,d[1]),ModBlocks.ANCIENT_METAL_BLOCK.getDefaultState());
            set(world,o.add(d[0],-4,d[1]),ModBlocks.RESONANT_LAMP.getDefaultState());
        }
    }

    private static void buildEntrance(StructureWorldAccess world, BlockPos o, int r) {
        for (int y = -2; y <= 2; y++) set(world,o.add(0,y,-r),ModBlocks.CARVED_ANCIENT_STONE.getDefaultState());
        for (int step = 1; step <= 4; step++) for (int width = -2; width <= 2; width++) {
            set(world,o.add(width,-HALF_HEIGHT+step/2,-r-step),ModBlocks.ANCIENT_STONE_BRICKS.getDefaultState());
        }
    }

    private static BlockState floorState(int x, int z) {
        return (Math.abs(x) % 5 == 0 || Math.abs(z) % 5 == 0)
                ? ModBlocks.CARVED_ANCIENT_STONE.getDefaultState()
                : ModBlocks.ANCIENT_STONE_BRICKS.getDefaultState();
    }

    private static void set(StructureWorldAccess world, BlockPos pos, BlockState state) {
        world.setBlockState(pos, state, Block.NOTIFY_LISTENERS);
    }
}
