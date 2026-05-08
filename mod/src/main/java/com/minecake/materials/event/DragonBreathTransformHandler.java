package com.minecake.materials.event;

import com.minecake.materials.MinecakeMaterials;
import com.minecake.materials.init.ModItems;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

import java.util.List;

/**
 * Voidcrystal: When an Amethyst Cluster item entity enters a Dragon's Breath
 * area effect cloud, it transforms into a Voidcrystal.
 */
@EventBusSubscriber(modid = MinecakeMaterials.MODID)
public class DragonBreathTransformHandler {

    private static int tickCounter = 0;

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        // Check every 5 ticks to reduce overhead
        tickCounter++;
        if (tickCounter % 5 != 0) return;

        for (ServerLevel level : event.getServer().getAllLevels()) {
            List<AreaEffectCloud> clouds = level.getEntitiesOfClass(
                    AreaEffectCloud.class,
                    level.getWorldBorder().asBB(),
                    cloud -> cloud.getParticle() == ParticleTypes.DRAGON_BREATH
            );

            for (AreaEffectCloud cloud : clouds) {
                float radius = cloud.getRadius();
                AABB searchArea = new AABB(
                        cloud.getX() - radius, cloud.getY() - 0.5, cloud.getZ() - radius,
                        cloud.getX() + radius, cloud.getY() + 1.5, cloud.getZ() + radius
                );

                List<ItemEntity> nearbyItems = level.getEntitiesOfClass(
                        ItemEntity.class, searchArea
                );

                for (ItemEntity itemEntity : nearbyItems) {
                    ItemStack stack = itemEntity.getItem();
                    if (!stack.is(Items.AMETHYST_CLUSTER)) continue;

                    int count = stack.getCount();
                    ItemStack voidcrystal = new ItemStack(ModItems.VOIDCRYSTAL.get(), count);

                    itemEntity.setItem(voidcrystal);

                    level.sendParticles(ParticleTypes.REVERSE_PORTAL,
                            itemEntity.getX(), itemEntity.getY() + 0.5, itemEntity.getZ(),
                            30, 0.4, 0.5, 0.4, 0.02);

                    level.sendParticles(ParticleTypes.DRAGON_BREATH,
                            itemEntity.getX(), itemEntity.getY() + 0.3, itemEntity.getZ(),
                            15, 0.2, 0.3, 0.2, 0.01);

                    level.playSound(null, itemEntity.blockPosition(),
                            SoundEvents.ENDER_DRAGON_GROWL, SoundSource.BLOCKS, 0.5F, 2.0F);
                }
            }
        }
    }
}
