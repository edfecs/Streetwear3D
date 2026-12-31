package ru.streetwear;

import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.ArmorItem;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.recipe.Ingredient;
import net.minecraft.util.Util;
import java.util.EnumMap;
import java.util.Map;

public enum StreetwearArmorMaterials implements ArmorMaterial {
    STREETWEAR;

    private static final Map<ArmorItem.Type, Integer> PROTECTION = Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
        map.put(ArmorItem.Type.BOOTS, 1);
        map.put(ArmorItem.Type.LEGGINGS, 2);
        map.put(ArmorItem.Type.CHESTPLATE, 3);
        map.put(ArmorItem.Type.HELMET, 1);
    });

    @Override public int getDurability(ArmorItem.Type type) { return 100; }
    @Override public int getProtection(ArmorItem.Type type) { return PROTECTION.get(type); }
    @Override public int getEnchantability() { return 10; }
    @Override public SoundEvent getEquipSound() { return SoundEvents.ITEM_ARMOR_EQUIP_LEATHER; }
    @Override public Ingredient getRepairIngredient() { return Ingredient.ofItems(net.minecraft.item.Items.LEATHER); }
    @Override public String getName() { return "streetwear3d:streetwear"; }
    @Override public float getToughness() { return 0.0F; }
    @Override public float getKnockbackResistance() { return 0.0F; }
}
