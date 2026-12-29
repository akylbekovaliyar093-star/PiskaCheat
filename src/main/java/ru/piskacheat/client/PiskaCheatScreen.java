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
            "Combat", List.of("KillAura Demo"),
            "Visual", List.of("ESP", "Damage Visuals"),
            "Render", List.of("Disable Camera Shake", "10 FPS Limit"),
            "Hacks", List.of("Fly Disconnect", "Speed Demo")
    );

    private final Map<String, Boolean> enabled = new LinkedHashMap<>();
    private String activeTab = "Combat";

    public PiskaCheatScreen() {
        super(Component.literal("PiskaCheat"));
        FEATURES.values().forEach(items -> items.forEach(item -> enabled.put(item, readState(item))));
    }

    private static boolean readState(String feature) {
        return switch (feature) {
            case "ESP" -> FeatureState.isEspEnabled();
            case "Damage Visuals" -> FeatureState.isDamageVisualsEnabled();
            case "Disable Camera Shake" -> FeatureState.isCameraShakeDisabled();
            case "10 FPS Limit" -> FeatureState.isFpsEnabled();
            case "KillAura Demo" -> FeatureState.isKillAuraDemoEnabled();
            case "Fly Disconnect" -> FeatureState.isFlyDemoEnabled();
            case "Speed Demo" -> FeatureState.isSpeedDemoEnabled();
            default -> false;
        };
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
                boolean next = !enabled.getOrDefault(feature, false);
                enabled.put(feature, next);
                switch (feature) {
                    case "ESP" -> FeatureState.setEspEnabled(next);
                    case "Damage Visuals" -> FeatureState.setDamageVisualsEnabled(next);
                    case "Disable Camera Shake" -> FeatureState.setCameraShakeDisabled(next);
                    case "10 FPS Limit" -> FeatureState.setFpsEnabled(next);
                    case "KillAura Demo" -> FeatureState.setKillAuraDemoEnabled(next);
                    case "Fly Disconnect" -> FeatureState.setFlyDemoEnabled(next);
                    case "Speed Demo" -> FeatureState.setSpeedDemoEnabled(next);
                }
                rebuildWidgets();
            }).bounds(width / 2 - 125, y, 250, 24).build());
            y += 32;
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        graphics.fill(0, 0, width, height, 0xE8101420);
        graphics.drawCenteredString(font, "PiskaCheat", width / 2, 28, 0xFFFFFFFF);
        graphics.drawCenteredString(font, "Self-only prank build", width / 2, 47, 0xFF9CA9C5);
        super.render(graphics, mouseX, mouseY, partialTick);
        String hint = switch (activeTab) {
            case "Combat" -> "Training overlay only; no attacks on other players";
            case "Visual" -> "Effects are rendered only on this client";
            case "Render" -> "Changes this player's local video settings";
            case "Hacks" -> "Fly Disconnect disconnects only this client";
            default -> "";
        };
        graphics.drawCenteredString(font, hint, width / 2, height - 42, 0xFF9CA9C5);
        graphics.drawCenteredString(font, "Right Shift  •  Close", width / 2, height - 24, 0xFF9CA9C5);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
