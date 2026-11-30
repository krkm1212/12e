package com.dotbhai.f20;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import java.util.Comparator;

public final class PlayerListScreen extends Screen {
    public PlayerListScreen() { super(Component.literal("_f20 - Players")); }
    @Override
    protected void init() {
        int left = this.width / 2 - 150;
        var connection = Minecraft.getInstance().getConnection();
        if (connection != null) {
            var players = connection.getOnlinePlayers().stream()
                .sorted(Comparator.comparing(p -> p.getProfile().getName(), String.CASE_INSENSITIVE_ORDER))
                .toList();
            int shown = Math.min(players.size(), 10);
            for (int i = 0; i < shown; i++) {
                PlayerInfo info = players.get(i);
                this.addRenderableWidget(Button.builder(Component.literal(info.getProfile().getName()),
                    button -> Minecraft.getInstance().setScreen(new PlayerEquipmentScreen(info.getProfile().getId())))
                    .bounds(left, 48 + i * 24, 300, 20).build());
            }
        }
        this.addRenderableWidget(Button.builder(Component.literal("Close"), button -> onClose())
            .bounds(this.width / 2 - 50, this.height - 32, 100, 20).build());
    }
    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        this.renderBackground(graphics, mouseX, mouseY, delta);
        graphics.drawCenteredString(this.font, this.title, this.width / 2, 20, 0xFFFFFF);
        super.render(graphics, mouseX, mouseY, delta);
    }
    @Override public boolean isPauseScreen() { return false; }
}
