package com.dengsra.f5twostate.modmenu;

import com.dengsra.f5twostate.modmenu.screen.F5ConfigScreen;
import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;

public class F5ModMenu implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return F5ConfigScreen::new;
    }
}
