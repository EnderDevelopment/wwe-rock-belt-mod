package com.enderdev.wwebelt;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WweChampionshipBelt implements ModInitializer {
    public static final String MOD_ID = "wwe_championship_belt";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final Item CHAMPIONSHIP_BELT = new ChampionshipBeltItem(
            new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM,
                            Identifier.fromNamespaceAndPath(MOD_ID, "championship_belt")))
                    .durability(1024)
                    .rarity(Rarity.EPIC)
                    .attributes(ChampionshipBeltItem.createAttributes())
    );

    @Override
    public void onInitialize() {
        Registry.register(BuiltInRegistries.ITEM,
                Identifier.fromNamespaceAndPath(MOD_ID, "championship_belt"), CHAMPIONSHIP_BELT);

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register(entries -> entries.accept(CHAMPIONSHIP_BELT));

        BeltCombatHandler.register();

        LOGGER.info("WWE Championship Belt loaded. And your champion is...");
    }
}
