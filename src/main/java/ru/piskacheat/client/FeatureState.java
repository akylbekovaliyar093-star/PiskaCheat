package ru.piskacheat.client;

import net.minecraft.client.Minecraft;

public final class FeatureState {
    private static boolean espEnabled;
    private static boolean fpsEnabled;
    private static Integer previousFpsLimit;

    private FeatureState() {
    }

    public static boolean isEspEnabled() {
        return espEnabled;
    }

    public static boolean isFpsEnabled() {
        return fpsEnabled;
    }

    public static void setEspEnabled(boolean enabled) {
        espEnabled = enabled;
    }

    public static void setFpsEnabled(boolean enabled) {
        Minecraft minecraft = Minecraft.getInstance();

        if (enabled && !fpsEnabled) {
            previousFpsLimit = minecraft.options.framerateLimit().get();
            minecraft.options.framerateLimit().set(10);
        } else if (!enabled && fpsEnabled && previousFpsLimit != null) {
            minecraft.options.framerateLimit().set(previousFpsLimit);
            previousFpsLimit = null;
        }

        fpsEnabled = enabled;
    }
}
