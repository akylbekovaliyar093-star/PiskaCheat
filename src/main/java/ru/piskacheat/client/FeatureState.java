package ru.piskacheat.client;

import net.minecraft.client.Minecraft;

public final class FeatureState {
    private static boolean espEnabled;
    private static boolean damageVisualsEnabled;
    private static boolean cameraShakeDisabled;
    private static boolean fpsEnabled;
    private static boolean killAuraDemoEnabled;
    private static boolean flyDisconnectPending;
    private static boolean speedDemoEnabled;
    private static Integer previousFpsLimit;
    private static Boolean previousBobView;

    private FeatureState() {}

    public static boolean isEspEnabled() { return espEnabled; }
    public static boolean isDamageVisualsEnabled() { return damageVisualsEnabled; }
    public static boolean isCameraShakeDisabled() { return cameraShakeDisabled; }
    public static boolean isFpsEnabled() { return fpsEnabled; }
    public static boolean isKillAuraDemoEnabled() { return killAuraDemoEnabled; }
    public static boolean isFlyDemoEnabled() { return flyDisconnectPending; }
    public static boolean isSpeedDemoEnabled() { return speedDemoEnabled; }

    public static void setEspEnabled(boolean value) { espEnabled = value; }
    public static void setDamageVisualsEnabled(boolean value) { damageVisualsEnabled = value; }
    public static void setKillAuraDemoEnabled(boolean value) { killAuraDemoEnabled = value; }
    public static void setFlyDemoEnabled(boolean value) { flyDisconnectPending = value; }
    public static void setSpeedDemoEnabled(boolean value) { speedDemoEnabled = value; }

    public static boolean consumeFlyDisconnect() {
        if (!flyDisconnectPending) return false;
        flyDisconnectPending = false;
        return true;
    }

    public static void setCameraShakeDisabled(boolean value) {
        Minecraft mc = Minecraft.getInstance();
        if (value && !cameraShakeDisabled) {
            previousBobView = mc.options.bobView().get();
            mc.options.bobView().set(false);
        } else if (!value && cameraShakeDisabled && previousBobView != null) {
            mc.options.bobView().set(previousBobView);
            previousBobView = null;
        }
        cameraShakeDisabled = value;
    }

    public static void setFpsEnabled(boolean value) {
        Minecraft mc = Minecraft.getInstance();
        if (value && !fpsEnabled) {
            previousFpsLimit = mc.options.framerateLimit().get();
            mc.options.framerateLimit().set(10);
        } else if (!value && fpsEnabled && previousFpsLimit != null) {
            mc.options.framerateLimit().set(previousFpsLimit);
            previousFpsLimit = null;
        }
        fpsEnabled = value;
    }
}
