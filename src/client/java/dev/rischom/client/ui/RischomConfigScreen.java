package dev.rischom.client.ui;

import dev.rischom.core.FeatureDomain;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** In-game settings hub; deliberately avoids chat commands and chat output. */
public final class RischomConfigScreen extends Screen {
    private static final FeatureDomain[] DOMAINS = FeatureDomain.values();
    private final Screen parent;
    private FeatureDomain selected = FeatureDomain.OVERVIEW;

    public RischomConfigScreen(Screen parent) {
        super(Component.literal("RISCHOM Control Center"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        clearWidgets();
        int sidebarX = Math.max(12, width / 2 - 205);
        int contentX = sidebarX + 150;
        int top = 48;

        for (int i = 0; i < DOMAINS.length; i++) {
            FeatureDomain domain = DOMAINS[i];
            int y = top + i * 25;
            if (y + 22 > height - 42) break;
            addRenderableWidget(Button.builder(label(domain), button -> {
                selected = domain;
                rebuildWidgets();
            }).bounds(sidebarX, y, 138, 20).build());
        }

        addRenderableWidget(Button.builder(toggleLabel(), button -> {
            if (selected != FeatureDomain.OVERVIEW) {
                RischomConfig.setEnabled(selected, !RischomConfig.isEnabled(selected));
                rebuildWidgets();
            }
        }).bounds(contentX, top + 48, 220, 24).build());

        addRenderableWidget(Button.builder(Component.literal("Back"), button -> onClose())
                .bounds(width / 2 - 100, height - 32, 200, 20).build());
    }

    private Component label(FeatureDomain domain) {
        String name = domain.name().replace('_', ' ');
        String marker = domain == selected ? "» " : "  ";
        return Component.literal(marker + name);
    }

    private Component toggleLabel() {
        if (selected == FeatureDomain.OVERVIEW) {
            return Component.literal("Select a category on the left");
        }
        return Component.literal((RischomConfig.isEnabled(selected) ? "Disable " : "Enable ")
                + selected.name().replace('_', ' '));
    }

    private void rebuildWidgets() {
        clearWidgets();
        init();
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        renderBackground(graphics, mouseX, mouseY, delta);
        super.render(graphics, mouseX, mouseY, delta);
        graphics.drawCenteredString(font, title, width / 2, 18, 0xFFFFFF);
        graphics.drawString(font, "RISCHOM feature domains", Math.max(12, width / 2 - 55), 34, 0xA0A0A0);
        if (selected != FeatureDomain.OVERVIEW) {
            graphics.drawString(font, "Category: " + selected.name().replace('_', ' '),
                    width / 2 - 45, 115, 0xFFFFFF);
            graphics.drawString(font, "Settings are saved to config/rischom.properties",
                    width / 2 - 85, 142, 0x909090);
        } else {
            graphics.drawString(font, "Choose a category to manage its master switch.",
                    width / 2 - 85, 115, 0xFFFFFF);
            graphics.drawString(font, "More detailed controls will be added with each module.",
                    width / 2 - 85, 142, 0x909090);
        }
    }

    @Override
    public void onClose() {
        if (minecraft != null) minecraft.setScreen(parent);
    }
}
