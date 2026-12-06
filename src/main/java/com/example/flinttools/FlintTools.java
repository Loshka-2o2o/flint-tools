package com.example.flinttools;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(FlintTools.MODID)
public class FlintTools {
    public static final String MODID = "flinttools";

    public FlintTools() {
        ModTiers.init(); // тир надо зарегистрировать до предметов
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(modBus);
    }
}
