package dev.nova;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public final class MenuScreen extends Screen {
    private static final int W = 180, ROW = 22;

    public MenuScreen() {
        super(Component.literal("Nova Client"));
    }

    private int left() { return (width - W) / 2; }
    private int top() { return (height - (Module.values().length * ROW + 30)) / 2; }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partial) {
        super.render(g, mouseX, mouseY, partial);
        int x = left(), y = top();
        g.fill(x, y, x + W, y + Module.values().length * ROW + 30, 0xE0101018);
        g.fill(x, y, x + W, y + 2, Hud.ACCENT);
        g.drawCenteredString(font, title, width / 2, y + 10, Hud.WHITE);
        y += 28;
        for (Module m : Module.values()) {
            boolean hover = mouseX >= x && mouseX < x + W && mouseY >= y && mouseY < y + ROW;
            if (hover) g.fill(x, y, x + W, y + ROW, 0x30FFFFFF);
            g.drawString(font, m.title, x + 10, y + 7, Hud.WHITE);
            g.fill(x + W - 30, y + 6, x + W - 10, y + 16, m.enabled ? Hud.ACCENT : 0xFF404050);
            int knob = m.enabled ? x + W - 19 : x + W - 29;
            g.fill(knob, y + 7, knob + 8, y + 15, Hud.WHITE);
            y += ROW;
        }
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        int x = left(), y = top() + 28;
        for (Module m : Module.values()) {
            if (event.button() == 0 && event.x() >= x && event.x() < x + W && event.y() >= y && event.y() < y + ROW) {
                m.enabled = !m.enabled;
                Config.save();
                return true;
            }
            y += ROW;
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
