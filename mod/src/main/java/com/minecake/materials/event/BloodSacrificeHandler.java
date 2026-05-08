package com.minecake.materials.event;

import com.minecake.materials.MinecakeMaterials;
import com.minecake.materials.init.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import org.joml.Vector3f;

/**
 * Bloodthorn: When a hostile mob dies within 3 blocks of a Wither Rose,
 * the rose absorbs the life force and transforms into a Bloodthorn item.
 */
@EventBusSubscriber(modid = MinecakeMaterials.MODID)
public class BloodSacrificeHandler {

    private static final DustParticleOptions BLOOD_PARTICLES =
            new DustParticleOptions(new Vector3f(0.6F, 0.0F, 0.0F), 1.2F);

    @SubscribeEvent
    public static void onMobDeath(LivingDeathEvent event) {
        Entity entity = event.getEntity();
        Level level = entity.level();
        if (level.isClientSide()) return;
        if (!(entity instanceof Monster)) return;

        ServerLevel serverLevel = (ServerLevel) level;
        BlockPos mobPos = entity.blockPosition();

        // Search for Wither Rose within 3 blocks
        for (BlockPos pos : BlockPos.betweenClosed(mobPos.offset(-3, -2, -3), mobPos.offset(3, 2, 3))) {
            if (!level.getBlockState(pos).is(Blocks.WITHER_ROSE)) continue;

            // Remove the wither rose
            level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);

            // Spawn Bloodthorn item
            ItemEntity bloodthorn = new ItemEntity(level,
                    pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5,
                    new ItemStack(ModItems.BLOODTHORN.get(), 1));
            bloodthorn.setDeltaMovement(0, 0.2, 0);
            level.addFreshEntity(bloodthorn);

            // Dark red particles rising from the rose
            serverLevel.sendParticles(BLOOD_PARTICLES,
                    pos.getX() + 0.5, pos.getY() + 0.3, pos.getZ() + 0.5,
                    25, 0.2, 0.5, 0.2, 0.02);
            serverLevel.sendParticles(BLOOD_PARTICLES,
                    entity.getX(), entity.getY() + 0.5, entity.getZ(),
                    15, 0.3, 0.3, 0.3, 0.01);

            // Eerie sound
            serverLevel.playSound(null, pos,
                    SoundEvents.WITHER_SPAWN, SoundSource.BLOCKS, 0.3F, 2.0F);
            serverLevel.playSound(null, pos,
                    SoundEvents.WITHER_ROSE_STEP, SoundSource.BLOCKS, 1.0F, 0.5F);

            // Only consume one rose per death
            break;
        }
    }
}
