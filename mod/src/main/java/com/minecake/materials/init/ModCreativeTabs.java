package com.minecake.materials.init;

import com.minecake.materials.MinecakeMaterials;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MinecakeMaterials.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MINECAKE_TAB =
            CREATIVE_TABS.register("minecake_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.minecake"))
                    .icon(() -> new ItemStack(ModItems.MYTHRITE_INGOT.get()))
                    .displayItems((params, output) -> {
                        output.accept(ModItems.MYTHRITE_INGOT.get());
                        output.accept(ModItems.VOIDCRYSTAL.get());
                        output.accept(ModItems.FROSTEEL_INGOT.get());
                        output.accept(ModItems.SUNFORGED_INGOT.get());
                        output.accept(ModItems.BLOODTHORN.get());
                        output.accept(ModItems.AETHERGLASS_SHARD.get());
                    })
                    .build());
}
