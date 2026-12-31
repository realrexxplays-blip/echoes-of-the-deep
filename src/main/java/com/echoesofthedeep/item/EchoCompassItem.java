package com.echoesofthedeep.item;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;
import net.minecraft.entity.player.PlayerEntity;

/**
 * A first-stage relic interaction. The compass currently emits a resonance ping;
 * later milestones can connect this interaction to nearby ancient structures.
 */
public final class EchoCompassItem extends Item {
    public EchoCompassItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient) {
            user.sendMessage(Text.translatable("item.echoesofthedeep.echo_compass.ping"), true);
            world.playSound(
                    null,
                    user.getBlockPos(),
                    SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME,
                    SoundCategory.PLAYERS,
                    0.8F,
                    0.75F + world.random.nextFloat() * 0.2F
            );
        }
        return TypedActionResult.success(stack, world.isClient());
    }
}
