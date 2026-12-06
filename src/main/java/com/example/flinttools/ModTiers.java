package com.example.flinttools;

import java.util.List;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.SimpleTier;
import net.minecraftforge.common.TierSortingRegistry;

public final class ModTiers {
    // уровень добычи 1 (как камень: руды железа и выше), прочность 180,
    // скорость 4.5 (у дерева 2.0, у камня 4.0), бонус урона 1.0, зачаровываемость 10
    public static final Tier FLINT = TierSortingRegistry.registerTier(
            new SimpleTier(1, 180, 4.5F, 1.0F, 10, () -> Ingredient.of(Items.FLINT)),
            new ResourceLocation(FlintTools.MODID, "flint"),
            List.of(() -> Tiers.WOOD),   // слабее кремния
            List.of(() -> Tiers.STONE)); // кремний слабее камня? нет: он между ними, но прочнее обоих

    private ModTiers() {}

    public static void init() {}
}
