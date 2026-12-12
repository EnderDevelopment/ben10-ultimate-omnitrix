package com.enderdevelopment.omnicore;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public final class ModItems {
    public static final Item OMNITRIX_CORE = register("omnitrix_core");
    public static final Item HEATBLAST = register("heatblast");
    public static final Item WILDMUTT = register("wildmutt");
    public static final Item DIAMONDHEAD = register("diamondhead");
    public static final Item XLR8 = register("xlr8");
    public static final Item FOUR_ARMS = register("four_arms");
    public static final Item GREY_MATTER = register("grey_matter");
    public static final Item STINKFLY = register("stinkfly");
    public static final Item RIPJAWS = register("ripjaws");
    public static final Item GHOSTFREAK = register("ghostfreak");
    public static final Item CANNONBOLT = register("cannonbolt");

    private ModItems() {
    }

    private static Item register(String name) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM,
                Identifier.fromNamespaceAndPath(OmnicoreMod.MOD_ID, name));
        return Registry.register(BuiltInRegistries.ITEM, key, new Item(new Item.Properties().setId(key)));
    }

    public static void init() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.accept(OMNITRIX_CORE);
            output.accept(HEATBLAST);
            output.accept(WILDMUTT);
            output.accept(DIAMONDHEAD);
            output.accept(XLR8);
            output.accept(FOUR_ARMS);
            output.accept(GREY_MATTER);
            output.accept(STINKFLY);
            output.accept(RIPJAWS);
            output.accept(GHOSTFREAK);
            output.accept(CANNONBOLT);
        });
    }
}
