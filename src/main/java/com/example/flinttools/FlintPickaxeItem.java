package com.example.flinttools;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class FlintPickaxeItem extends PickaxeItem {

    // Блоки, которые кремниевая кирка добывает даже на уровне 0.
    // Список задаётся датапаком: data/flinttools/tags/blocks/flint_pickaxe_mines.json
    public static final TagKey<Block> FLINT_MINES =
            TagKey.create(Registries.BLOCK,
                    new ResourceLocation(FlintTools.MODID, "flint_pickaxe_mines"));

    public FlintPickaxeItem(Tier tier, int damage, float speed, Item.Properties properties) {
        super(tier, damage, speed, properties);
    }

    @Override
    public boolean isCorrectToolForDrops(BlockState state) {
        return state.is(FLINT_MINES) || super.isCorrectToolForDrops(state);
    }

    @Override
    public boolean isCorrectToolForDrops(ItemStack stack, BlockState state) {
        return isCorrectToolForDrops(state);
    }
}
