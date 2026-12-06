package com.example.flinttools;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeTier;

public final class ModTiers {
    // Кремний: уровень добычи 1 (как камень, берёт железную руду),
    // прочность 180 (у дерева 59, у камня 131), скорость 4.5 (у дерева 2.0, у камня 4.0),
    // бонус урона от материала 1.0, зачаровываемость 10.
    // Тир не регистрируется в TierSortingRegistry: Forge сам применит ванильную
    // логику добычи по уровню 1, то есть кремний копает ровно то же, что и камень.
    public static final Tier FLINT = new ForgeTier(
            1,                                  // уровень добычи: как у камня
            180,                                // прочность
            4.5F,                               // скорость копания
            1.0F,                               // бонус урона
            10,                                 // зачаровываемость
            BlockTags.NEEDS_STONE_TOOL,         // тег уровня: как у каменных инструментов
            () -> Ingredient.of(Items.FLINT));  // чинится кремнем

    private ModTiers() {}

    public static void init() {}
}
