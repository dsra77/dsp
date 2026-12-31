package com.dengsra.f5twostate;

import net.fabricmc.api.ClientModInitializer;

public final class F5TwoStateClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        F5Config.load();
    }
}
