package com.minecake.materials;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

/**
 * Minecake Materials - Custom Silent Gear material integration.
 *
 * Currently only provides datapack materials for Aether and Eternal Starlight.
 * Custom items (mythrite, voidcrystal, etc.) and their event handlers are
 * disabled until item textures are ready. See the event/ and init/ packages.
 */
@Mod(MinecakeMaterials.MODID)
public class MinecakeMaterials {
    public static final String MODID = "minecake";

    public MinecakeMaterials(IEventBus modEventBus) {
        // TODO: Re-enable when custom item textures are ready
        // ModItems.ITEMS.register(modEventBus);
        // ModCreativeTabs.CREATIVE_TABS.register(modEventBus);
    }
}
