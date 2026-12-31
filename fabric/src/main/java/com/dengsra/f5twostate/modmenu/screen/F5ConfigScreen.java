package com.dengsra.f5twostate.modmenu.screen;

import com.dengsra.f5twostate.F5Config;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class F5ConfigScreen extends Screen {
    private static final int BUTTON_WIDTH = 200;

    private final Screen parent;

    public F5ConfigScreen(Screen parent) {
        super(Component.translatable("f5twostate.config.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int x = this.width / 2 - BUTTON_WIDTH / 2;
        int y = this.height / 2 - 12;
        this.addRenderableWidget(Button.builder(currentLabel(), button -> {
            F5Config.toggle();
            button.setMessage(currentLabel());
        }).bounds(x, y, BUTTON_WIDTH, 20).build());
        this.addRenderableWidget(Button.builder(Component.translatable("gui.done"), button -> this.onClose())
                .bounds(x, y + 28, BUTTON_WIDTH, 20).build());
    }

    private static Component currentLabel() {
        return Component.translatable(F5Config.isEnabled()
                ? "f5twostate.config.enabled.on"
                : "f5twostate.config.enabled.off");
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor extractor) {
        super.extractRenderState(extractor);
        extractor.centeredText(this.font, this.title, this.width / 2, 20, 0xFFFFFF);
    }

    @Override
    public void onClose() {
        if (this.minecraft != null) {
            this.minecraft.gui.setScreen(this.parent);
        }
    }
}
