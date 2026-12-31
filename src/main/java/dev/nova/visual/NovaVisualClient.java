package dev.nova.visual;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class NovaVisualClient implements ClientModInitializer {
    private static KeyBinding zoomKey;
    private static KeyBinding hudKey;
    private static boolean hudEnabled = true;
    private static boolean zooming;
    private static int previousFov = 70;
    private static final int ZOOM_FOV = 25;

    @Override
    public void onInitializeClient() {
        zoomKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.nova_visual.zoom", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_C,
                "category.nova_visual"));
        hudKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.nova_visual.hud", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_H,
                "category.nova_visual"));

        ClientTickEvents.END_CLIENT_TICK.register(client -> tick(client));
        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (!hudEnabled || client.player == null || client.options.hudHidden) return;
            String line = "FREAK  |  " + client.getCurrentFps() + " FPS";
            drawContext.drawTextWithShadow(client.textRenderer, Text.literal(line), 8, 8, 0xFF8BE9FD);
        });
    }

    private static void tick(MinecraftClient client) {
        while (hudKey.wasPressed()) {
            hudEnabled = !hudEnabled;
            if (client.player != null) {
                client.player.sendMessage(Text.literal("FREAK HUD: " + (hudEnabled ? "ON" : "OFF")), true);
            }
        }

        boolean wantsZoom = zoomKey.isPressed() && client.player != null;
        if (wantsZoom && !zooming) {
            previousFov = client.options.getFov().getValue();
            client.options.getFov().setValue(ZOOM_FOV);
            zooming = true;
        } else if (!wantsZoom && zooming) {
            client.options.getFov().setValue(previousFov);
            zooming = false;
        }
    }
}
