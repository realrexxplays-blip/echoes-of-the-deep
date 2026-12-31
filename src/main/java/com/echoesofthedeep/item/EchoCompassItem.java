package com.echoesofthedeep.item;

import com.echoesofthedeep.world.ResonanceLocator;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.PlayerEntity;

import java.util.Optional;

/**
 * A relic that detects the nearest Resonant Crystal within a 24-block cube.
 */
public final class EchoCompassItem extends Item {
    private static final int SEARCH_RADIUS = 24;

    public EchoCompassItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient) {
            BlockPos origin = user.getBlockPos();
            Optional<BlockPos> target = ResonanceLocator.findNearest(world, origin, SEARCH_RADIUS);

            if (target.isPresent()) {
                BlockPos found = target.get();
                int dx = found.getX() - origin.getX();
                int dy = found.getY() - origin.getY();
                int dz = found.getZ() - origin.getZ();
                int distance = (int) Math.round(Math.sqrt((double) dx * dx + (double) dy * dy + (double) dz * dz));
                user.sendMessage(Text.translatable(
                        "item.echoesofthedeep.echo_compass.found", distance, dx, dy, dz), true);
                world.playSound(null, origin, SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME,
                        SoundCategory.PLAYERS, 0.9F, 1.05F);
            } else {
                user.sendMessage(Text.translatable("item.echoesofthedeep.echo_compass.no_signal"), true);
                world.playSound(null, origin, SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME,
                        SoundCategory.PLAYERS, 0.55F, 0.65F);
            }
        }
        return TypedActionResult.success(stack, world.isClient());
    }
}
