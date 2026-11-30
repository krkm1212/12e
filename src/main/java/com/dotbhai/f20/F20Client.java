package com.dotbhai.f20;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import com.mojang.blaze3d.platform.InputConstants;
import org.lwjgl.glfw.GLFW;

public final class F20Client implements ClientModInitializer {
    private static KeyMapping openMenu;
    @Override
    public void onInitializeClient() {
        openMenu = KeyBindingHelper.registerKeyBinding(new KeyMapping(
            "key._f20.open", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_H, "category._f20.main"));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenu.consumeClick()) {
                Minecraft minecraft = Minecraft.getInstance();
                Screen current = minecraft.screen;
                if (current == null) minecraft.setScreen(new PlayerListScreen());
            }
        });
    }
}
