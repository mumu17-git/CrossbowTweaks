package com.mumu17.crossbow_tweaks.fabric.client;

import com.mumu17.crossbow_tweaks.CrossbowTweaks;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public final class CrossbowTweaksFabricClient implements ClientModInitializer {

    CrossbowTweaks crossbowTweaks = new CrossbowTweaks();

    @Override
    public void onInitializeClient() {
        ClientTickEvents.START_CLIENT_TICK.register(crossbowTweaks::clientTickEvent);
    }
}
