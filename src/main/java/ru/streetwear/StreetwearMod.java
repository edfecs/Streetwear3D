package ru.streetwear;

import net.fabricmc.api.ModInitializer;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class StreetwearMod implements ModInitializer {
    public static final String MOD_ID = "streetwear3d";

    public static final Item SUPREME_HOODIE = register("supreme_hoodie",
            new ArmorItem(StreetwearArmorMaterials.STREETWEAR, ArmorItem.Type.CHESTPLATE, new Item.Settings().maxCount(1)));
    public static final Item GUCCI_TROUSERS = register("gucci_trousers",
            new ArmorItem(StreetwearArmorMaterials.STREETWEAR, ArmorItem.Type.LEGGINGS, new Item.Settings().maxCount(1)));
    public static final Item CHROME_HEARTS_GLASSES = register("chrome_hearts_glasses",
            new ArmorItem(StreetwearArmorMaterials.STREETWEAR, ArmorItem.Type.HELMET, new Item.Settings().maxCount(1)));
    public static final Item STREETWEAR_SNEAKERS = register("streetwear_sneakers",
            new ArmorItem(StreetwearArmorMaterials.STREETWEAR, ArmorItem.Type.BOOTS, new Item.Settings().maxCount(1)));

    private static Item register(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(MOD_ID, name), item);
    }

    @Override
    public void onInitialize() {
    }
}
