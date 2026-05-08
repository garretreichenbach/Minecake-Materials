package com.minecake.materials.event;

import com.minecake.materials.MinecakeMaterials;
import com.minecake.materials.init.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

/**
 * Sunforged: Strike a Gold Block with a trident during clear daytime weather
 * under open sky. The block transforms into 9 Sunforged Ingots.
 */
@EventBusSubscriber(modid = MinecakeMaterials.MODID)
public class SunforgedRitualHandler {

    @SubscribeEvent
    public static void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
        Level level = event.getLevel();
        if (level.isClientSide()) return;

        ItemStack heldItem = event.getItemStack();
        if (!heldItem.is(Items.TRIDENT)) return;

        BlockPos pos = event.getPos();
        if (!level.getBlockState(pos).is(Blocks.GOLD_BLOCK)) return;

        // Must be daytime
        long dayTime = level.getDayTime() % 24000;
        if (dayTime > 13000) return;

        // Must be clear weather
        if (level.isRaining() || level.isThundering()) return;

        // Must have sky access
        if (!level.canSeeSky(pos.above())) return;

        ServerLevel serverLevel = (ServerLevel) level;

        // Remove the gold block
        level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);

        // Spawn 9 Sunforged Ingots
        for (int i = 0; i < 9; i++) {
            ItemEntity ingot = new ItemEntity(level,
                    pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5,
                    new ItemStack(ModItems.SUNFORGED_INGOT.get(), 1));
            ingot.setDeltaMovement(
                    (level.random.nextDouble() - 0.5) * 0.2,
                    0.3 + level.random.nextDouble() * 0.2,
                    (level.random.nextDouble() - 0.5) * 0.2);
            level.addFreshEntity(ingot);
        }

        // Golden burst particles
        serverLevel.sendParticles(ParticleTypes.FLAME,
                pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5,
                40, 0.5, 0.5, 0.5, 0.05);
        serverLevel.sendParticles(ParticleTypes.END_ROD,
                pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5,
                25, 0.3, 1.0, 0.3, 0.08);

        // Sound effects
        serverLevel.playSound(null, pos,
                SoundEvents.ANVIL_USE, SoundSource.BLOCKS, 1.0F, 1.2F);
        serverLevel.playSound(null, pos,
                SoundEvents.FIRECHARGE_USE, SoundSource.BLOCKS, 1.0F, 0.8F);
    }
}
