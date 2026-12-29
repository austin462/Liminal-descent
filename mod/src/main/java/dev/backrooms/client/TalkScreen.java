package dev.backrooms.client;

import dev.backrooms.net.TalkPayload;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.network.PacketDistributor;

/** 跟 Blanche 說話：左邊是她，右邊是她說的話，下面是可以回答的句子（點，或按 1–9）。 */
public final class TalkScreen extends Screen {
    private static final int INK = 0xFF3A2A20, GOLD = 0xFFB08A34, PAPER = 0xFFF6EEDC, ROW = 15;
    private TalkPayload d;
    private long since;

    private TalkScreen(TalkPayload d) { super(Component.empty()); set(d); }

    private void set(TalkPayload d) { this.d = d; since = Util.getMillis(); }

    public static void show(TalkPayload d) {
        Minecraft mc = Minecraft.getInstance();
        if (d.options().isEmpty()) { if (mc.screen instanceof TalkScreen) mc.setScreen(null); return; }
        if (mc.screen instanceof TalkScreen s) s.set(d); else mc.setScreen(new TalkScreen(d));
    }

    @Override public boolean isPauseScreen() { return false; }

    private int w() { return Math.min(width - 16, 400); }
    private int x0() { return (width - w()) / 2; }
    private List<FormattedCharSequence> lines() { return font.split(d.line(), w() - 100); }
    private int text() { return Math.max(64, lines().size() * 11 + 26); }
    private int h() { return text() + rows() * ROW + 10; }
    private boolean two() { return d.options().size() > 5; }
    private int rows() { return two() ? (d.options().size() + 1) / 2 : d.options().size(); }
    private int y0() { return Math.max(6, height - h() - 24); }

    private Component label(String o) {
        return o.startsWith("go:") ? Component.translatable("backrooms.level." + o.substring(3)) : Component.translatable("backrooms.blanche.o." + o);
    }

    private int at(double mx, double my) {
        int cw = two() ? (w() - 20) / 2 : w() - 20;
        for (int i = 0; i < d.options().size(); i++) {
            int x = x0() + 10 + (two() ? i % 2 * cw : 0), y = y0() + text() + (two() ? i / 2 : i) * ROW;
            if (mx >= x && mx < x + cw - 4 && my >= y && my < y + ROW - 2) return i;
        }
        return -1;
    }

    @Override public void renderBackground(GuiGraphics g, int mx, int my, float pt) { }      // 不把世界變暗：她就在你面前

    @Override
    public void render(GuiGraphics g, int mx, int my, float pt) {
        int x = x0(), y = y0(), w = w(), h = h();
        g.fill(x - 3, y - 3, x + w + 3, y + h + 3, 0xFF2A1A10);
        g.fill(x - 2, y - 2, x + w + 2, y + h + 2, GOLD);
        g.fill(x, y, x + w, y + h, PAPER);
        g.renderOutline(x + 3, y + 3, w - 6, h - 6, 0x60B08A34);
        LivingEntity who = minecraft.level != null && minecraft.level.getEntity(d.entity()) instanceof LivingEntity e ? e : null;
        g.fill(x + 8, y + 8, x + 72, y + text() - 4, 0xFF33415E);
        if (who != null) {
            InventoryScreen.renderEntityInInventoryFollowsMouse(g, x + 8, y + 8, x + 72, y + text() - 4, 44, 0.42f, x + 46, y + 30, who);
            g.drawString(font, who.getDisplayName().copy().withStyle(ChatFormatting.BOLD), x + 82, y + 9, GOLD, false);
        }
        g.renderOutline(x + 7, y + 7, 66, text() - 10, GOLD);
        int left = (int) ((Util.getMillis() - since) / 18), ly = y + 22;                    // 一個字一個字寫出來
        for (FormattedCharSequence l : lines()) {
            int[] n = {0};
            int room = left;
            FormattedCharSequence cut = sink -> l.accept((i, s, c) -> n[0]++ >= room || sink.accept(i, s, c));
            g.drawString(font, cut, x + 82, ly, INK, false);
            left -= n[0];
            ly += 11;
            if (left <= 0) break;
        }
        int hot = at(mx, my), cw = two() ? (w - 20) / 2 : w - 20;
        g.fill(x, y + text() - 1, x + w, y + h - 6, PAPER);
        g.fill(x + 10, y + text() - 3, x + w - 10, y + text() - 2, 0x80B08A34);
        for (int i = 0; i < d.options().size(); i++) {
            int ox = x + 10 + (two() ? i % 2 * cw : 0), oy = y + text() + (two() ? i / 2 : i) * ROW;
            if (i == hot) g.fill(ox, oy, ox + cw - 4, oy + ROW - 2, 0x3033415E);
            String s = font.plainSubstrByWidth(label(d.options().get(i)).getString(), cw - 24);
            g.drawString(font, (i + 1) + ". " + s, ox + 4, oy + 3, i == hot ? 0xFF1E3E8A : INK, false);
        }
    }

    /** 按 Esc 也算說完了。 */
    @Override
    public void onClose() { PacketDistributor.sendToServer(new TalkPayload.Reply("close")); super.onClose(); }

    private void choose(int i) { if (i >= 0 && i < d.options().size()) PacketDistributor.sendToServer(new TalkPayload.Reply(d.options().get(i))); }

    @Override
    public boolean mouseClicked(double mx, double my, int b) { choose(at(mx, my)); return true; }

    @Override
    public boolean keyPressed(int key, int scan, int mods) {
        if (key >= 49 && key <= 57) { choose(key - 49); return true; }
        if (minecraft.options.keyInventory.matches(key, scan)) { onClose(); return true; }
        return super.keyPressed(key, scan, mods);
    }
}
