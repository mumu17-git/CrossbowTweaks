package com.mumu17.crossbow_tweaks.forge;

import com.mumu17.crossbow_tweaks.CrossbowTweaks;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLLoadCompleteEvent;

@Mod(value = CrossbowTweaks.MOD_ID)
@Mod.EventBusSubscriber(value = Dist.CLIENT, modid = CrossbowTweaks.MOD_ID)
public final class CrossbowTweaksForge {

    private static final CrossbowTweaks crossbowTweaks = new CrossbowTweaks();

    public CrossbowTweaksForge() {
        IEventBus bus = MinecraftForge.EVENT_BUS;
        bus.addListener(this::onClientTick);
    }

    public void onClientTick(TickEvent.ClientTickEvent event){
        crossbowTweaks.clientTickEvent(Minecraft.getInstance());
    }
}
