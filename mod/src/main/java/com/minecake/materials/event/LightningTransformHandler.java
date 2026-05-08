package com.minecake.materials.event;

import com.minecake.materials.MinecakeMaterials;
import com.minecake.materials.init.ModItems;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;

import java.util.List;

/**
 * Mythrite: When lightning strikes within 2 blocks of a dropped Aethersent Ingot,
 * the ingot transforms into a Mythrite Ingot.
 */
@EventBusSubscriber(modid = MinecakeMaterials.MODID)
public class LightningTransformHandler {

    private static final ResourceLocation AETHERSENT_INGOT_ID =
            ResourceLocation.fromNamespaceAndPath("eternal_starlight", "aethersent_ingot");

    @SubscribeEvent
    public static void onLightningStrike(EntityJoinLevelEvent event) {
        if (event.getEntity().getType() != EntityType.LIGHTNING_BOLT) return;
        Level level = event.getLevel();
        if (level.isClientSide()) return;

        ServerLevel serverLevel = (ServerLevel) level;
        var lightningPos = event.getEntity().position();

        List<ItemEntity> nearbyItems = level.getEntitiesOfClass(
                ItemEntity.class,
                new AABB(lightningPos.x - 2, lightningPos.y - 2, lightningPos.z - 2,
                         lightningPos.x + 2, lightningPos.y + 2, lightningPos.z + 2)
        );

        var aethersentItem = BuiltInRegistries.ITEM.get(AETHERSENT_INGOT_ID);

        for (ItemEntity itemEntity : nearbyItems) {
            ItemStack stack = itemEntity.getItem();
            if (!stack.is(aethersentItem)) continue;

            int count = stack.getCount();
            ItemStack mythrite = new ItemStack(ModItems.MYTHRITE_INGOT.get(), count);

            itemEntity.setItem(mythrite);

            serverLevel.sendParticles(ParticleTypes.END_ROD,
                    itemEntity.getX(), itemEntity.getY() + 0.5, itemEntity.getZ(),
                    20, 0.3, 0.5, 0.3, 0.05);

            serverLevel.playSound(null, itemEntity.blockPosition(),
                    SoundEvents.ANVIL_USE, SoundSource.BLOCKS, 1.0F, 1.5F);
        }
    }
}
