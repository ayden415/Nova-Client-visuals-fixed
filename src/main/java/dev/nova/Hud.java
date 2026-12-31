package dev.nova;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public final class Hud {
    static final int PANEL = 0xB0101018, ACCENT = 0xFF8B7CFF, WHITE = 0xFFFFFFFF;

    static void render(GuiGraphics g, DeltaTracker delta) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.options.hideGui) return;
        int y = 6;

        if (Module.WATERMARK.enabled) {
            g.fill(6, y, 80, y + 16, PANEL);
            g.fill(6, y, 8, y + 16, ACCENT);
            g.drawString(mc.font, "Nova Client", 13, y + 4, WHITE);
            y += 20;
        }
        if (Module.INFO.enabled) {
            String text = String.format("%d FPS  |  %d %d %d", mc.getFps(),
                    mc.player.getBlockX(), mc.player.getBlockY(), mc.player.getBlockZ());
            g.fill(6, y, 16 + mc.font.width(text), y + 16, PANEL);
            g.drawString(mc.font, text, 11, y + 4, WHITE);
        }
        if (Module.KEYSTROKES.enabled) {
            int x = 6, top = g.guiHeight() - 70;
            key(g, x + 22, top, 20, "W", mc.options.keyUp.isDown());
            key(g, x, top + 22, 20, "A", mc.options.keyLeft.isDown());
            key(g, x + 22, top + 22, 20, "S", mc.options.keyDown.isDown());
            key(g, x + 44, top + 22, 20, "D", mc.options.keyRight.isDown());
            key(g, x, top + 44, 64, "SPACE", mc.options.keyJump.isDown());
        }
    }

    private static void key(GuiGraphics g, int x, int y, int w, String label, boolean down) {
        g.fill(x, y, x + w, y + 20, down ? ACCENT : PANEL);
        g.drawCenteredString(Minecraft.getInstance().font, label, x + w / 2, y + 6, WHITE);
    }
}
