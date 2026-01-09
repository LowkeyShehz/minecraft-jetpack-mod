package com.shehz.item;

import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;

public class JetpackItem extends ArmorItem {
    private static final ArmorMaterial JETPACK_MATERIAL = new ArmorMaterial() {
        @Override
        public int getDurability(EquipmentSlot slot) {
            return 0; // No durability
        }

        @Override
        public int getProtectionAmount(EquipmentSlot slot) {
            return 0; // No armor protection
        }

        @Override
        public int getEnchantability() {
            return 0;
        }

        @Override
        public SoundEvent getEquipSound() {
            return SoundEvents.ITEM_ARMOR_EQUIP_ELYTRA;
        }

        @Override
        public Ingredient getRepairIngredient() {
            return Ingredient.EMPTY;
        }

        @Override
        public String getName() {
            return "jetpack";
        }

        @Override
        public float getToughness() {
            return 0;
        }

        @Override
        public float getKnockbackResistance() {
            return 0;
        }
    };

    public JetpackItem(Settings settings) {
        super(JETPACK_MATERIAL, EquipmentSlot.CHEST, settings);
    }

    public String getArmorTexture(net.minecraft.item.ItemStack stack, net.minecraft.entity.LivingEntity entity, EquipmentSlot slot, String type) {
        // Point directly to our armor texture in this mod's namespace
        return "shehz-jetpack:textures/models/armor/jetpack_layer_1.png";
    }
}
