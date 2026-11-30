package com.dotbhai.f20;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.network.chat.Component;
import java.util.UUID;

public final class PlayerEquipmentScreen extends Screen {
    private final UUID playerId;
    public PlayerEquipmentScreen(UUID playerId) {
        super(Component.literal("_f20 - Visible equipment"));
        this.playerId = playerId;
    }
    @Override
    protected void init() {
        this.addRenderableWidget(Button.builder(Component.literal("Back"),
            button -> Minecraft.getInstance().setScreen(new PlayerListScreen()))
            .bounds(this.width / 2 - 105, this.height - 34, 100, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("Close"), button -> onClose())
            .bounds(this.width / 2 + 5, this.height - 34, 100, 20).build());
    }
    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        this.renderBackground(graphics, mouseX, mouseY, delta);
        Minecraft minecraft = Minecraft.getInstance();
        Player target = minecraft.level == null ? null : minecraft.level.getPlayerByUUID(playerId);
        String playerName = minecraft.getConnection() == null ? "Player" :
            minecraft.getConnection().getOnlinePlayers().stream()
                .filter(info -> info.getProfile().getId().equals(playerId))
                .map(info -> info.getProfile().getName()).findFirst().orElse("Player");
        graphics.drawCenteredString(this.font, playerName, this.width / 2, 24, 0xFFFFFF);
        graphics.drawCenteredString(this.font, "Only equipment synchronized by the server is visible.",
            this.width / 2, 44, 0xAAAAAA);
        EquipmentSlot[] slots = { EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS,
            EquipmentSlot.FEET, EquipmentSlot.MAINHAND, EquipmentSlot.OFFHAND };
        String[] labels = { "Head", "Chest", "Legs", "Feet", "Main hand", "Off hand" };
        int startX = this.width / 2 - 135;
        for (int i = 0; i < slots.length; i++) {
            int x = startX + (i % 3) * 90;
            int y = 82 + (i / 3) * 90;
            graphics.drawCenteredString(this.font, labels[i], x + 24, y, 0xFFFFFF);
            ItemStack stack = target == null ? ItemStack.EMPTY : target.getItemBySlot(slots[i]);
            if (stack.isEmpty()) graphics.drawCenteredString(this.font, "-", x + 24, y + 28, 0x888888);
            else {
                graphics.renderItem(stack, x + 12, y + 20);
                graphics.renderItemDecorations(this.font, stack, x + 12, y + 20);
            }
        }
        graphics.drawCenteredString(this.font,
            "A client mod cannot read another player's private inventory on a server.",
            this.width / 2, this.height - 62, 0xFFCC66);
        super.render(graphics, mouseX, mouseY, delta);
    }
    @Override public boolean isPauseScreen() { return false; }
}
