package ru.piskacheat.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class PiskaCheatScreen extends Screen {
    private static final List<String> TABS = List.of("Combat", "Visual", "Render", "Hacks");
    private static final Map<String, List<String>> FEATURES = Map.of(
            "Combat", List.of("KillAura"),
            "Visual", List.of("ESP", "Damage Visuals"),
            "Render", List.of("Disable Camera Shake", "Upgrade FPS"),
            "Hacks", List.of("Fly", "Speed")
    );

    private final Map<String, Boolean> enabled = new LinkedHashMap<>();
    private String activeTab = "Combat";

    public PiskaCheatScreen() {
        super(Component.literal("PiskaCheat"));
        FEATURES.values().forEach(items -> items.forEach(item ->
                enabled.put(item, switch (item) {
                    case "ESP" -> FeatureState.isEspEnabled();
                    case "Upgrade FPS" -> FeatureState.isFpsEnabled();
                    default -> false;
                })
        ));
    }

    @Override
    protected void init() {
        int tabWidth = 86;
        int startX = (width - (tabWidth * 4 + 9 * 3)) / 2;
        for (int i = 0; i < TABS.size(); i++) {
            String tab = TABS.get(i);
            addRenderableWidget(Button.builder(Component.literal(tab), button -> {
                activeTab = tab;
                rebuildWidgets();
            }).bounds(startX + i * (tabWidth + 9), 70, tabWidth, 22).build());
        }

        int y = 115;
        for (String feature : FEATURES.get(activeTab)) {
            boolean state = enabled.getOrDefault(feature, false);
            String label = feature + "  [" + (state ? "ON" : "OFF") + "]";
            addRenderableWidget(Button.builder(Component.literal(label), button -> {
                boolean nextState = !enabled.getOrDefault(feature, false);
                enabled.put(feature, nextState);

                switch (feature) {
                    case "ESP" -> FeatureState.setEspEnabled(nextState);
                    case "Upgrade FPS" -> FeatureState.setFpsEnabled(nextState);
                    default -> {
                        // Other feature handlers will be added in later updates.
                    }
                }

                rebuildWidgets();
            }).bounds(width / 2 - 115, y, 230, 24).build());
            y += 32;
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        graphics.fill(0, 0, width, height, 0xE8101420);
        graphics.drawCenteredString(font, "PiskaCheat", width / 2, 28, 0xFFFFFFFF);
        graphics.drawCenteredString(font, "Local demo menu", width / 2, 47, 0xFF9CA9C5);
        super.render(graphics, mouseX, mouseY, partialTick);
        graphics.drawCenteredString(font, "Right Shift  •  Close", width / 2, height - 24, 0xFF9CA9C5);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
