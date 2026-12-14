package com.enderdev.wwebelt;

import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.ItemAttributeModifiers;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;

public class ChampionshipBeltItem extends Item {
    private static final Identifier DAMAGE_ID =
            Identifier.fromNamespaceAndPath(WweChampionshipBelt.MOD_ID, "belt_damage");
    private static final Identifier SPEED_ID =
            Identifier.fromNamespaceAndPath(WweChampionshipBelt.MOD_ID, "belt_speed");
    private static final Identifier KNOCKBACK_ID =
            Identifier.fromNamespaceAndPath(WweChampionshipBelt.MOD_ID, "belt_knockback");

    public ChampionshipBeltItem(Properties properties) {
        super(properties);
    }

    /**
     * High melee damage (+11 for roughly 13 total attack damage),
     * slow swing and heavy bonus knockback, only while held in the main hand.
     */
    public static ItemAttributeModifiers createAttributes() {
        return ItemAttributeModifiers.builder()
                .add(Attributes.ATTACK_DAMAGE,
                        new AttributeModifier(DAMAGE_ID, 11.0, AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND)
                .add(Attributes.ATTACK_SPEED,
                        new AttributeModifier(SPEED_ID, -2.4, AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND)
                .add(Attributes.ATTACK_KNOCKBACK,
                        new AttributeModifier(KNOCKBACK_ID, 1.5, AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND)
                .build();
    }

    @Override
    public boolean isFoil(net.minecraft.world.item.ItemStack stack) {
        return true;
    }
}
