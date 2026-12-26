package dev.fixvisuals;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class FixVisualsScreen extends Screen {
    private static final int PANEL = 0xF20B0B0B;
    private static final int SIDEBAR = 0xF2070707;
    private static final int CARD = 0xFF151515;
    private static final int TEXT = 0xFFF2F2F2;
    private static final int MUTED = 0xFF929292;
    private static final int LINE = 0xFF303030;

    private String selected = "Visuals";
    private String theme = "Black";

    public FixVisualsScreen() {
        super(Component.literal("FIX VISUALS"));
    }

    @Override
    protected void init() {
        // The screen is intentionally drawn with responsive coordinates in render().
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        this.renderBackground(g, mouseX, mouseY, delta);

        int w = this.width;
        int h = this.height;
        int panelW = Math.min(900, w - 40);
        int panelH = Math.min(560, h - 40);
        int left = (w - panelW) / 2;
        int top = (h - panelH) / 2;
        int sideW = 174;

        // Dim the world behind a dark, blurred-look glass panel.
        g.fill(0, 0, w, h, 0x99000000);
        g.fill(left, top, left + panelW, top + panelH, PANEL);
        g.fill(left, top, left + sideW, top + panelH, SIDEBAR);
        g.fill(left + sideW, top + 52, left + sideW + 1, top + panelH - 1, LINE);
        g.fill(left, top + 51, left + panelW, top + 52, LINE);

        g.drawString(this.font, "FIX VISUALS", left + 18, top + 19, TEXT, false);
        g.drawString(this.font, "1.21.11 FABRIC", left + panelW - 112, top + 20, MUTED, false);

        String[] nav = {"Visuals", "Movement", "Player", "—", "Cosmetics", "Settings"};
        int y = top + 82;
        for (String item : nav) {
            if (item.equals("—")) {
                g.fill(left + 14, y - 8, left + sideW - 14, y - 7, LINE);
                y += 14;
                continue;
            }
            boolean active = selected.equals(item);
            if (active) g.fill(left + 10, y - 7, left + sideW - 10, y + 15, 0xFF292929);
            g.drawString(this.font, item, left + 22, y, active ? TEXT : MUTED, false);
            y += 38;
        }

        // Profile footer: live player name, then the client name.
        String player = Minecraft.getInstance().getUser() != null
                ? Minecraft.getInstance().getUser().getName() : "Player";
        int footerY = top + panelH - 64;
        g.fill(left + 12, footerY - 12, left + sideW - 12, footerY - 11, LINE);
        g.drawString(this.font, player, left + 20, footerY, TEXT, false);
        g.drawString(this.font, "FIX VISUALS", left + 20, footerY + 15, MUTED, false);

        int contentX = left + sideW + 24;
        int contentW = panelW - sideW - 48;
        g.drawString(this.font, selected, contentX, top + 78, TEXT, false);
        g.drawString(this.font, "Clean visual tools. No combat automation.", contentX, top + 96, MUTED, false);

        if (selected.equals("Settings")) {
            drawCard(g, contentX, top + 132, contentW, 90, "Appearance", "Choose the client interface theme.");
            drawPill(g, contentX + 16, top + 180, 90, 24, "BLACK", theme.equals("Black"));
            drawPill(g, contentX + 116, top + 180, 90, 24, "WHITE", theme.equals("White"));
        } else if (selected.equals("Visuals")) {
            String[] names = {"ViewModel", "Swing Animation", "Block Overlay", "Full Bright",
                    "Atmosphere", "HUD / Watermark", "Particles", "China Hat"};
            String[] desc = {"Hand and item position", "Eight local animation styles",
                    "Block selection outline styles", "Adjustable world brightness",
                    "Winter, Autumn, Summer, Spring", "Watermark with live FPS and ping",
                    "Decorative client-side particles", "Cosmetic hat above the player"};
            int gap = 12;
            int cardW = (contentW - gap) / 2;
            for (int i = 0; i < names.length; i++) {
                int col = i % 2;
                int row = i / 2;
                drawCard(g, contentX + col * (cardW + gap), top + 132 + row * 78,
                        cardW, 66, names[i], desc[i]);
            }
        } else {
            drawCard(g, contentX, top + 132, contentW, 86,
                    selected, "This section is reserved for its client-side visual settings.");
        }

        super.render(g, mouseX, mouseY, delta);
    }

    private void drawCard(GuiGraphics g, int x, int y, int width, int height, String title, String subtitle) {
        g.fill(x, y, x + width, y + height, CARD);
        g.fill(x, y, x + 2, y + height, 0xFF555555);
        g.drawString(this.font, title, x + 13, y + 13, TEXT, false);
        g.drawString(this.font, subtitle, x + 13, y + 33, MUTED, false);
        g.drawString(this.font, "›", x + width - 18, y + 13, MUTED, false);
    }

    private void drawPill(GuiGraphics g, int x, int y, int width, int height, String label, boolean active) {
        g.fill(x, y, x + width, y + height, active ? 0xFF3A3A3A : 0xFF202020);
        g.drawCenteredString(this.font, label, x + width / 2, y + 8, TEXT);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int panelW = Math.min(900, this.width - 40);
        int panelH = Math.min(560, this.height - 40);
        int left = (this.width - panelW) / 2;
        int top = (this.height - panelH) / 2;
        int sideW = 174;

        if (mouseX >= left && mouseX <= left + sideW) {
            int relY = (int) mouseY - (top + 82);
            if (relY >= 0 && relY < 3 * 38) {
                String[] items = {"Visuals", "Movement", "Player"};
                selected = items[Math.min(2, relY / 38)];
                return true;
            }
            if (relY >= 3 * 38 + 14 && relY < 3 * 38 + 14 + 2 * 38) {
                selected = relY < 3 * 38 + 14 + 38 ? "Cosmetics" : "Settings";
                return true;
            }
        }

        if (selected.equals("Settings")) {
            int contentX = left + sideW + 24;
            int y = top + 180;
            if (mouseY >= y && mouseY <= y + 24) {
                if (mouseX >= contentX + 16 && mouseX <= contentX + 106) theme = "Black";
                if (mouseX >= contentX + 116 && mouseX <= contentX + 206) theme = "White";
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
