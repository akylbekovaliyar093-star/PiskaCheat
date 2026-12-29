package ru.piskacheat.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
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
            "key.piskacheat.open",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_RIGHT_SHIFT,
            CATEGORY
    );

    private PiskaCheatClient() {
    }

    public static void register() {
        RegisterKeyMappingsEvent.BUS.addListener(PiskaCheatClient::registerKeyMappings);
        TickEvent.ClientTickEvent.Post.BUS.addListener(PiskaCheatClient::onClientTick);
        AddGuiOverlayLayersEvent.BUS.addListener(PiskaCheatClient::onAddGuiOverlayLayers);
    }

    private static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(OPEN_MENU);
    }

    private static void onClientTick(TickEvent.ClientTickEvent.Post event) {
        if (OPEN_MENU.consumeClick()) {
            Minecraft.getInstance().setScreen(new PiskaCheatScreen());
        }
    }

    private static void onAddGuiOverlayLayers(AddGuiOverlayLayersEvent event) {
        event.getLayeredDraw().add(
                Identifier.fromNamespaceAndPath(PiskaCheat.MOD_ID, "esp_overlay"),
                (graphics, deltaTracker) -> {
                    if (!FeatureState.isEspEnabled()) {
                        return;
                    }

                    Minecraft minecraft = Minecraft.getInstance();
                    int width = minecraft.getWindow().getGuiScaledWidth();
                    int height = minecraft.getWindow().getGuiScaledHeight();
                    graphics.fill(0, 0, width, height, 0xFFFFFFFF);
                }
        );
    }
}
