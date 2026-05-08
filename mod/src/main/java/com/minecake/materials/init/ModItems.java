package com.minecake.materials.init;

import com.minecake.materials.MinecakeMaterials;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.world.item.Item;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MinecakeMaterials.MODID);

    public static final DeferredItem<Item> MYTHRITE_INGOT = ITEMS.registerSimpleItem("mythrite_ingot");
    public static final DeferredItem<Item> VOIDCRYSTAL = ITEMS.registerSimpleItem("voidcrystal");
    public static final DeferredItem<Item> FROSTEEL_INGOT = ITEMS.registerSimpleItem("frosteel_ingot");
    public static final DeferredItem<Item> SUNFORGED_INGOT = ITEMS.registerSimpleItem("sunforged_ingot");
    public static final DeferredItem<Item> BLOODTHORN = ITEMS.registerSimpleItem("bloodthorn");
    public static final DeferredItem<Item> AETHERGLASS_SHARD = ITEMS.registerSimpleItem("aetherglass_shard");
}
