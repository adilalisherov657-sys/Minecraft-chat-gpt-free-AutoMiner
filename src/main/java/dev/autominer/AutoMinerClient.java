package dev.autominer;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class AutoMinerScreen extends Screen {
    private String tab = "Miner";

    public AutoMinerScreen() {
        super(Text.literal("AutoMiner"));
    }

    @Override
    protected void init() {
        int left = this.width / 2 - 105;
        int top = this.height / 2 - 70;

        addDrawableChild(ButtonWidget.builder(Text.literal("Miner"), b -> {
            tab = "Miner";
            clearAndInit();
        }).dimensions(left, top, 100, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Hunt"), b -> {
            tab = "Hunt";
            clearAndInit();
        }).dimensions(left + 110, top, 100, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Settings"), b -> {
            tab = "Settings";
            clearAndInit();
        }).dimensions(left, top + 30, 210, 20).build());

        if (tab.equals("Miner")) {
            addDrawableChild(ButtonWidget.builder(Text.literal("Set corner 1"), b -> setCorner(1))
                    .dimensions(left, top + 60, 100, 20).build());
            addDrawableChild(ButtonWidget.builder(Text.literal("Set corner 2"), b -> setCorner(2))
                    .dimensions(left + 110, top + 60, 100, 20).build());
            addDrawableChild(ButtonWidget.builder(Text.literal("Block list (coming next)"), b -> {})
                    .dimensions(left, top + 90, 210, 20).build());
        } else if (tab.equals("Hunt")) {
            addDrawableChild(ButtonWidget.builder(Text.literal("Mob selection (coming next)"), b -> {})
                    .dimensions(left, top + 60, 210, 20).build());
        } else {
            addDrawableChild(ButtonWidget.builder(Text.literal("Settings are saved locally"), b -> {})
                    .dimensions(left, top + 60, 210, 20).build());
        }
    }

    private void setCorner(int corner) {
        if (this.client == null || this.client.player == null) return;
        String pos = this.client.player.getBlockPos().toShortString();
        if (corner == 1) AutoMinerState.corner1 = pos;
        else AutoMinerState.corner2 = pos;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);
        int x = this.width / 2 - 105;
        int y = this.height / 2 - 95;
        context.drawCenteredTextWithShadow(this.textRenderer, "AutoMiner | " + tab,
                this.width / 2, y, 0xFFFFFF);
        context.drawTextWithShadow(this.textRenderer,
                "Corner 1: " + AutoMinerState.corner1, x, y + 125, 0xAAAAAA);
        context.drawTextWithShadow(this.textRenderer,
                "Corner 2: " + AutoMinerState.corner2, x, y + 140, 0xAAAAAA);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
