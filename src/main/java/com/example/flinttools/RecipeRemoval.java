package com.example.flinttools;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimplePreparableReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraftforge.event.AddReloadListenerEvent;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = FlintTools.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class RecipeRemoval {

    private static final Set<String> BLOCKED = Set.of(
            "wooden_sword", "wooden_pickaxe", "wooden_axe", "wooden_shovel", "wooden_hoe");

    private static void removeWoodenRecipes(RecipeManager manager) {
        List<Recipe<?>> kept = manager.getRecipes().stream()
                .filter(r -> !(r.getId().getNamespace().equals("minecraft")
                        && BLOCKED.contains(r.getId().getPath())))
                .collect(Collectors.toList());
        manager.replaceRecipes(kept);
    }

    // срабатывает при каждом запуске мира и каждой перезагрузке датапаков (/reload)
    @SubscribeEvent
    public static void onAddReloadListeners(AddReloadListenerEvent event) {
        event.addListener(new SimplePreparableReloadListener<Void>() {
            @Override
            protected Void prepare(ResourceManager rm, ProfilerFiller profiler) {
                return null;
            }

            @Override
            protected void apply(Void value, ResourceManager rm, ProfilerFiller profiler) {
                removeWoodenRecipes(event.getServerResources().getRecipeManager());
            }
        });
    }

    // страховка на случай, если рецепты перезагрузились уже после старта
    @SubscribeEvent
    public static void onServerStarted(ServerStartedEvent event) {
        removeWoodenRecipes(event.getServer().getRecipeManager());
    }
}
