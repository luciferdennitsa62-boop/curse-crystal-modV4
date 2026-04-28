package com.herobrin.cursecrystal.items.armor;

import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.recipe.Ingredient;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

import java.util.Map;
import java.util.List;

import com.herobrin.cursecrystal.CurseCrystalMod;
import com.herobrin.cursecrystal.items.ModItems;

public class CurseArmorMaterial {
    public static final ArmorMaterial INSTANCE = new ArmorMaterial(
        25,
        Map.of(
            EquipmentType.HELMET,     5,
            EquipmentType.CHESTPLATE, 8,
            EquipmentType.LEGGINGS,   7,
            EquipmentType.BOOTS,      5
        ),
        25,
        SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE,
        0.5f,
        6.0f,
        () -> Ingredient.ofItems(ModItems.CURSE_CRYSTAL_GEM),
        List.of(new ArmorMaterial.Layer(
            Identifier.of(CurseCrystalMod.MOD_ID, "curse_crystal"),
            "", false
        ))
    );
}
