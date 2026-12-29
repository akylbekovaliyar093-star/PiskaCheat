package ru.piskacheat.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraftforge.client.event.AddGuiOverlayLayersEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.event.TickEvent;
import org.lwjgl.glfw.GLFW;
import ru.piskacheat.PiskaCheat;

public final class PiskaCheatClient {
    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath(PiskaCheat.MOD_ID, "main")
    );
    private static final KeyMapping OPEN_MENU = new KeyMapping(
            "key.piskacheat.open", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, CATEGORY
    );

    private PiskaCheatClient() {}

    public static void register() {
        RegisterKeyMappingsEvent.BUS.addListener(PiskaCheatClient::registerKeyMappings);
        TickEvent.ClientTickEvent.Post.BUS.addListener(PiskaCheatClient::onClientTick);
        AddGuiOverlayLayersEvent.BUS.addListener(PiskaCheatClient::onAddGuiOverlayLayers);
    }

    private static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(OPEN_MENU);
    }

    private static void onClientTick(TickEvent.ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (OPEN_MENU.consumeClick()) mc.setScreen(new PiskaCheatScreen());

        // This prank disconnects only the local client that enabled it.
        if (FeatureState.consumeFlyDisconnect() && mc.getConnection() != null) {
            mc.getConnection().disconnect(Component.literal("PiskaCheat: Fly prank activated."));
        }
    }

    private static void onAddGuiOverlayLayers(AddGuiOverlayLayersEvent event) {
        event.getLayeredDraw().add(
                Identifier.fromNamespaceAndPath(PiskaCheat.MOD_ID, "demo_overlay"),
                (graphics, deltaTracker) -> {
                    Minecraft mc = Minecraft.getInstance();
                    int width = mc.getWindow().getGuiScaledWidth();
                    int height = mc.getWindow().getGuiScaledHeight();

                    if (FeatureState.isEspEnabled()) {
                        graphics.fill(0, 0, width, 3, 0xFFFFFFFF);
                        graphics.fill(0, height - 3, width, height, 0xFFFFFFFF);
                        graphics.fill(0, 0, 3, height, 0xFFFFFFFF);
                        graphics.fill(width - 3, 0, width, height, 0xFFFFFFFF);
                    }

                    if (FeatureState.isDamageVisualsEnabled() && mc.player != null && mc.player.hurtTime > 0) {
                        graphics.fill(0, 0, width, height, 0x55FF2020);
                    }

                    int y = 8;
                    if (FeatureState.isKillAuraDemoEnabled()) {
                        graphics.drawCenteredString(mc.font, "TARGET PRACTICE  •  DEMO", width / 2, height / 2 - 22, 0xFFFFFF55);
                    }
                    if (FeatureState.isSpeedDemoEnabled()) {
                        graphics.drawString(mc.font, "SPEED DEMO: ON (visual only)", 8, y, 0xFF80FF9A);
                    }
                }
        );
    }
}
