package dev.backrooms.gen;

import static dev.backrooms.gen.G.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** 只有英文頁的三層：236、254、604。 */
final class EnglishOnly {
    /** 謎題盒：望不到邊的室內遊樂場，中間夾著每天換新的謎題房間。 */
    static final class L236 extends Kit4 {
        static final int P = 96, H = 15;
        L236() { super("level_236"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 30, F + 1, fd(z, P) * P + 30); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P), b = fm(z, P), i = fd(x, P), j = fd(z, P); double k = u(seed, x, z, 10220); w.fill(x, 1, F - 1, z, STONE); w.set(x, 0, z, BEDROCK); w.set(x, F, z, m("play_zigzag")); w.set(x, F + H, z, m("playground_teal")); w.set(x, F + H + 1, z, STONE); if (fm(a, 24) == 0 || fm(b, 24) == 0) w.fill(x, F + H - 1, F + H, z, v(Blocks.RED_CONCRETE)); if (fm(a, 24) == 0 && fm(b, 24) == 0) { w.fill(x, F + 1, F + H, z, v(Blocks.RED_CONCRETE)); return; } if (fm(a, 12) > 3 && fm(a, 12) < 9 && fm(b, 12) == 6) w.set(x, F + H, z, LAMP);
            // 等候室的門（每塊一座），和彩虹毯
            if (Math.abs(a - 30) < 4 && Math.abs(b - 30) < 3) { w.set(x, F, z, m("rainbow_blanket")); return; } if (Math.abs(a - 30) < 5 && b > 37 && b < 41) { boolean door = a == 30 && b == 39; w.fill(x, F + 1, F + 6, z, b == 39 ? dye(seed, a, i, 10221, Blocks.YELLOW_CONCRETE, Blocks.LIME_CONCRETE, Blocks.ORANGE_CONCRETE) : AIR); if (door) exit(w, x, F + 1, z, "white"); return; }
            if (a >= 50 && b >= 50 && a <= 90 && b <= 90) { puzzle(w, x, z, a - 50, b - 50, ri(seed, i, j, 10222, 4), k, seed); return; }
            // 大球池＋又高又彎的藍色溜滑梯
            int p = a - 66, q = b - 24; double r = Math.hypot(p, q); if (r < 17) { if (r > 15.6) { w.fill(x, F + 1, F + 2, z, dye(seed, fd(p + 40, 4), fd(q + 40, 4), 10223, Blocks.RED_CONCRETE, Blocks.YELLOW_CONCRETE, Blocks.BLUE_CONCRETE, Blocks.LIME_CONCRETE)); return; } w.fill(x, F - 2, F, z, m("ball_pool")); if (r < 1.5) { w.fill(x, F - 2, F + 11, z, v(Blocks.YELLOW_CONCRETE)); return; }
                double an = Math.atan2(q, p) / 6.2832 + 0.5; for (int t = 0; t < 2; t++) { double hh = 11 - (an + t) * 5.5; if (r > 7 && r < 11 && hh > 0) { int y = F + (int) hh; w.set(x, y, z, v(Blocks.BLUE_CONCRETE)); if (r < 7.8 || r > 10.2) w.set(x, y + 1, z, v(Blocks.LIGHT_BLUE_CONCRETE)); } } if (r < 8 && q == 0 && p > 0) w.set(x, F + 11, z, v(Blocks.YELLOW_CONCRETE)); if (q == 1 && p == 0 || q == 2 && p == 0) w.fill(x, F - 2, F + 11, z, q == 2 ? ladder(S) : v(Blocks.YELLOW_CONCRETE)); return; }
            // 攀爬架：四層、黃色骨架、護網、滑道
            int c = a - 4, d = b - 56; if (c >= 0 && c <= 40 && d >= 0 && d <= 32) { boolean pc = fm(c, 5) == 0, pd = fm(d, 4) == 0; if (pc && pd) w.fill(x, F + 1, F + 13, z, v(Blocks.YELLOW_CONCRETE)); for (int f = 1; f < 4; f++) { int y = F + f * 4; boolean hole = u(seed, fd(c, 5) + f * 9, fd(d, 4) + i * 7 + j, 10224) < 0.28; if (pc && pd) continue; if (!hole || pc || pd) w.set(x, y, z, pc || pd ? dye(seed, f, i + j, 10225, Blocks.BLUE_CONCRETE, Blocks.RED_CONCRETE, Blocks.LIME_CONCRETE) : dye(seed, fd(c, 5), fd(d, 4) + f, 10226, Blocks.RED_WOOL, Blocks.YELLOW_WOOL, Blocks.LIGHT_BLUE_WOOL, Blocks.LIME_WOOL)); if ((c == 0 || c == 40 || d == 0 || d == 32) && !(f == 1 && fm(c + d, 9) < 4)) w.fill(x, y + 1, y + 3, z, m("play_net")); else if (hole && c % 5 == 2 && d % 4 == 2) w.fill(x, y - 3, y, z, m("play_rope")); } if (d == 0 && c > 0 && c % 10 == 3) w.fill(x, F + 1, F + 4, z, ladder(N)); return; }
            // 吃披薩的角落、玩具、投影幕
            if (a > 74 && b < 14) { w.set(x, F, z, fm(a + b, 2) == 0 ? WHITE : v(Blocks.RED_CONCRETE)); if (fm(a, 5) == 2 && fm(b, 4) == 2) { w.set(x, F + 1, z, m("table_white")); w.set(x, F + 2, z, m("fresh_pizza")); } else if (fm(b, 4) == 2 && (fm(a, 5) == 1 || fm(a, 5) == 3)) w.set(x, F + 1, z, seat(fm(b, 8) == 2 ? "seat_red" : "seat_blue", fm(a, 5) == 1 ? EAST : WEST)); return; } if (b == 1 && a > 6 && a < 22) { w.fill(x, F + 1, F + 10, z, a > 8 && a < 20 ? WHITE : v(Blocks.RED_CONCRETE)); return; }
            if (k < 0.004) w.set(x, F + 1, z, m("puzzle_cube")); else if (k < 0.012) w.fill(x, F + 1, F + 1 + (int) (k * 250) % 3, z, dye(seed, x, z, 10227, Blocks.RED_WOOL, Blocks.YELLOW_WOOL, Blocks.BLUE_WOOL, Blocks.LIME_WOOL)); else if (k < 0.0135) w.set(x, F + 1, z, m("teddy_bear")); else if (a == 26 && b == 10 && u(seed, i, j, 10228) < 0.5) w.chest(x, F + 1, z, S, h(seed, x, z, 10229));
        }

        /** 四種謎題房間：玻璃房、沙丘、迷宮、上下顛倒。 */
        private static void puzzle(Writer w, int x, int z, int p, int q, int kind, double k, long seed) {
            boolean e = p == 0 || q == 0 || p == 40 || q == 40; w.fill(x, F + 1, F + H, z, e ? v(p == 0 ? Blocks.RED_CONCRETE : p == 40 ? Blocks.GREEN_CONCRETE : Blocks.WHITE_CONCRETE) : AIR); if (e) { if (q == 0 && Math.abs(p - 20) < 2) w.fill(x, F + 1, F + 4, z, AIR); if (q == 0 && p == 23) w.set(x, F + 2, z, m("puzzle_cube")); return; } w.set(x, F + H, z, Math.abs(p - 20) < 4 && Math.abs(q - 20) < 4 ? LAMP : WHITE);
            if (kind == 0) { w.set(x, F, z, fm(fd(p, 4) + fd(q, 4), 2) == 0 ? BLACK : WHITE); double r = Math.hypot(p - 12, q - 22); shell(w, x, z, r, 6, F + 8, v(Blocks.RED_STAINED_GLASS)); if (r < 1) w.fill(x, F + 1, F + 2, z, QUARTZ); shell(w, x, z, Math.hypot(p - 28, q - 18), 5, F + 6, v(Blocks.LIME_STAINED_GLASS)); shell(w, x, z, Math.hypot(p - 33, q - 32), 3, F + 4, GLASS); }
            else if (kind == 1) { int g = 1 + (int) (p * 0.22 + nn(seed, x, z, 11, 10230) * 3); w.fill(x, F, F + g, z, v(Blocks.SAND)); if (Math.abs(q - 20) < 6 && Math.abs(p - 22) < 2) w.fill(x, F + g + 1, F + g + 9, z, QUARTZ); if (p == 19 && q == 20) { w.set(x, F + g + 1, z, QUARTZ); w.set(x, F + g + 2, z, m("marble_bust")); } if (p == 30 && Math.abs(q - 30) < 2) w.fill(x, F + g + 1, F + g + 6 - Math.abs(q - 30) * 2, z, v(Blocks.ORANGE_TERRACOTTA)); if (Math.hypot(p - 30, q - 10) < 3) w.set(x, F + 12, z, v(Blocks.WHITE_WOOL)); w.fill(x, F + H - 1, F + H, z, Math.abs(p - 20) < 3 ? LAMP : v(Blocks.LIGHT_BLUE_CONCRETE)); }
            else if (kind == 2) { w.set(x, F, z, m("rainbow_blanket")); boolean mp = fm(p, 4) == 0, mq = fm(q, 4) == 0, left = u(seed, fd(p, 4) + x - p, fd(q, 4) + z - q, 10231) < 0.5; if (q > 3 && (mp && mq || mp && left || mq && !left)) w.fill(x, F + 1, F + 4, z, dye(seed, fd(p, 4), fd(q, 4), 10232, Blocks.PINK_CONCRETE, Blocks.LIGHT_BLUE_CONCRETE, Blocks.YELLOW_CONCRETE)); if (p == 38 && q == 38) w.chest(x, F + 1, z, N, h(seed, x, z, 10233)); }
            else { w.set(x, F, z, WHITE); w.set(x, F + H, z, Math.abs(p - 20) < 3 && Math.abs(q - 20) < 3 ? LAMP : m("play_zigzag")); if (fm(p, 8) == 4 && fm(q, 8) == 4) { w.set(x, F + H - 1, z, m("puzzle_cube")); w.fill(x, F + 1, F + 1 + ri(seed, x, z, 10234, 6), z, dye(seed, p, q, 10235, Blocks.MAGENTA_CONCRETE, Blocks.CYAN_CONCRETE, Blocks.ORANGE_CONCRETE)); } }
        }
        private static void shell(Writer w, int x, int z, double d, double r, int cy, BlockState s) { if (d > r) return; int o = (int) Math.round(Math.sqrt(r * r - d * d)), i = d < r - 1 ? (int) Math.round(Math.sqrt((r - 1) * (r - 1) - d * d)) : -1; for (int y = -o; y <= o; y++) if (Math.abs(y) > i) w.set(x, cy + y, z, s); }
    }

    /** 繁星之夜：有空氣的宇宙。踩著小行星，在星雲中間慢慢飄。 */
    static final class L254 extends Kit4 {
        static final int P = 420;
        L254() { super("level_254"); }
        @Override public boolean floats() { return true; }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 210, 101, fd(z, P) * P + 210); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 210, b = fm(z, P) - 210; double r = Math.hypot(a, b), k = u(seed, x, z, 10240);
            // 祖母的院子：一塊飄著的草地、門廊和兩張椅子
            if (r < 15 + nn(seed, x, z, 9, 10241) * 5) { int dep = (int) ((20 - r) * 0.8); w.fill(x, 100 - dep, 99, z, k < 0.5 ? v(Blocks.DIRT) : STONE); w.set(x, 100, z, GRASS); int p = a + 5, q = b + 14; if (p >= 0 && p <= 10 && q >= 0 && q <= 7) { boolean e = p == 0 || p == 10 || q == 0 || q == 5; w.set(x, 100, z, v(Blocks.OAK_PLANKS)); if (q < 6) { w.fill(x, 101, 104, z, e ? v(Blocks.OAK_PLANKS) : AIR); if (q == 5 && p == 5) w.fill(x, 101, 102, z, AIR); if (e && (p == 2 || p == 8)) w.set(x, 102, z, GLASS); } else if ((p == 2 || p == 8) && q == 7) w.fill(x, 101, 104, z, v(Blocks.OAK_FENCE)); w.set(x, 105, z, v(Blocks.DARK_OAK_PLANKS)); if (q == 6 && (p == 3 || p == 7)) w.set(x, 101, z, seat("seat_wood", S)); if (q == 6 && p == 5) w.set(x, 104, z, HUNG); return; } if (k > 0.82) w.set(x, 101, z, v(Blocks.SHORT_GRASS)); return; }
            // 小行星：近的可以跳過去
            for (int i = -1; i <= 1; i++) for (int j = -1; j <= 1; j++) { int ci = fd(x, 26) + i, cj = fd(z, 26) + j, cx = ci * 26 + ri(seed, ci, cj, 10242, 26), cz = cj * 26 + ri(seed, ci, cj, 10243, 26); double R = 2.5 + u(seed, ci, cj, 10244) * u(seed, ci, cj, 10245) * 9, d = Math.hypot(x - cx, z - cz); if (d > R || Math.hypot(fm(cx, P) - 210, fm(cz, P) - 210) < 26) continue; int cy = 84 + ri(seed, ci, cj, 10246, 34); double kind = u(seed, ci, cj, 10247); if (kind > 0.93) { ball(w, x, z, d, Math.min(R, 3), cy + 30, m(kind > 0.97 ? "star_gold" : kind > 0.95 ? "star_blue" : "star_red")); continue; } int hh = (int) (Math.sqrt(R * R - d * d) * (0.7 + nn(seed, x, z, 4, 10248) * 0.5)); w.fill(x, cy - hh, cy + hh, z, k < 0.4 ? v(Blocks.DEEPSLATE) : k < 0.8 ? v(Blocks.TUFF) : v(Blocks.CALCITE)); if (R > 6 && d < 1 && kind < 0.2) w.chest(x, cy + hh + 1, z, N, h(seed, x, z, 10249)); }
            // 星雲：遠處一大片一大片發亮的雲柱
            double f = nn(seed, x, z, 90, 10250), g = nn(seed, x, z, 26, 10251); if (r > 70 && f > 0.52) { int top = 130 + (int) (f * 80 * g), bot = 60 + (int) (g * 40); double th = (f - 0.52) * 60 * (0.4 + g); if (nn(seed, x, z, 7, 10252) > 0.45) { w.fill(x, top, Math.min(250, top + (int) th), z, m(nn(seed, x, z, 60, 10253) > 0.5 ? "nebula_ember" : "nebula_teal")); if (g > 0.55) w.fill(x, Math.max(4, bot - 50 - (int) (th * 0.6)), bot - 50, z, m(g > 0.62 ? "nebula_teal" : "nebula_ember")); } } if (k > 0.9985) w.set(x, 8 + (int) ((k - 0.9985) * 150000) % 236, z, v(Blocks.PEARLESCENT_FROGLIGHT)); else if (k > 0.997) w.set(x, 130 + (int) ((k - 0.997) * 80000) % 110, z, SEA);
            // 那顆彗星
            double t = (a + b) * 0.7071, s = (a - b) * 0.7071 - 60; if (t > -90 && t < 90) { double cr = t > 78 ? Math.sqrt(Math.max(0, 144 - (t - 78) * (t - 78))) * 0.7 : 8.4 * (t + 90) / 168; if (Math.abs(s) < cr && (t > 40 || nn(seed, x, z, 4, 10254) > 0.75 - (t + 90) / 260)) { int o = (int) Math.sqrt(cr * cr - s * s), cy = 176 - (int) (t * 0.25); w.fill(x, cy - o, cy + o, z, t > 60 ? m("comet_ice") : k < 0.5 ? v(Blocks.LIGHT_BLUE_STAINED_GLASS) : v(Blocks.WHITE_STAINED_GLASS)); } }
        }
    }

    /** 沼澤的本質：垂柳、溫暖的池塘和白百合。水裡有紅色的眼睛。 */
    static final class L604 extends Kit4 {
        static final int P = 180, WL = F + 5;
        L604() { super("level_604"); }
        static int g(long seed, int x, int z) { double n = nn(seed, x, z, 22, 10260) * 0.7 + nn(seed, x, z, 8, 10261) * 0.3; int a = fm(x, P) - 90, b = fm(z, P) - 90; double g = n < 0.5 ? WL + 1 - (0.5 - n) * 26 : WL + 1 + (n - 0.5) * 9, d = Math.max(Math.abs(a), Math.abs(b)); if (d < 14) g = g + (WL + 2 - g) * Math.min(1, (14 - d) / 4); return Math.max(WL - 9, (int) g); }
        @Override public BlockPos spawn(int x, int z, long seed) { int X = fd(x, P) * P + 20, Z = fd(z, P) * P + 20; for (int i = 0; i < 60 && g(seed, X, Z) <= WL; i++) X++; return at(X, Math.max(WL, g(seed, X, Z)) + 1, Z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int g = g(seed, x, z), a = fm(x, P) - 90, b = fm(z, P) - 90; double k = u(seed, x, z, 10262); terr(w, x, z, g, g < WL ? MUD : k < 0.12 ? MUD : k < 0.2 ? v(Blocks.PODZOL) : GRASS, v(Blocks.DIRT)); if (g < WL) w.fill(x, g + 1, WL, z, WATER);
            // 半倒的房子
            int p = a + 6, q = b + 5; if (p >= 0 && p <= 12 && q >= 0 && q <= 10) { boolean e = p == 0 || p == 12 || q == 0 || q == 10; int y = WL + 2; double rot = nn(seed, x, z, 4, 10263); w.fill(x, WL, y, z, k < 0.3 ? v(Blocks.MOSS_BLOCK) : m("soaked_plank")); if (e) { if (q == 10 && p == 6) exit(w, x, y + 1, z, "wooden"); else { int hh = p < 6 ? 4 : 1 + (int) (rot * 5); w.fill(x, y + 1, y + (Math.abs(p - 6) < 2 && q == 10 ? 4 : hh), z, k < 0.2 ? v(Blocks.MOSSY_COBBLESTONE) : m("soaked_plank")); if (p == 0 && q == 5) w.set(x, y + 2, z, GLASS); } } if (p < 7 && rot > 0.35) w.set(x, y + 5 + Math.min(q, 10 - q) / 2, z, m("soaked_plank")); if (!e && k > 0.75) w.set(x, y + 1, z, m("anodyne_lily")); return; }
            // 垂柳
            for (int i = -1; i <= 1; i++) for (int j = -1; j <= 1; j++) { int ci = fd(x, 17) + i, cj = fd(z, 17) + j, tx = ci * 17 + ri(seed, ci, cj, 10264, 17), tz = cj * 17 + ri(seed, ci, cj, 10265, 17), tg = g(seed, tx, tz); if (u(seed, ci, cj, 10266) > 0.72 || tg < WL - 1 || Math.max(Math.abs(fm(tx, P) - 90), Math.abs(fm(tz, P) - 90)) < 15) continue; double d = Math.hypot(x - tx, z - tz); int H = 10 + ri(seed, tx, tz, 10267, 7), y = tg; if (d < 1.6) { w.fill(x, Math.min(g, y), y + H, z, v(Blocks.MANGROVE_WOOD)); } else if (d < 2.6 && k < 0.6) w.fill(x, g, y + 1, z, v(Blocks.MANGROVE_WOOD)); double R = 7.5 + u(seed, tx, tz, 10268) * 2; if (d < R) { int cap = y + H + 2 - (int) (d * d / R * 0.5); if (d >= 1.6) w.fill(x, cap - 1, cap + (d < 4 ? 1 : 0), z, leaf(Blocks.MANGROVE_LEAVES)); if (d > 3.5 && u(seed, x, z, 10269) < 0.62) { int len = 3 + (int) (u(seed, x, z, 10270) * (H - 1)); w.fill(x, Math.max(Math.max(g, WL) + 1, cap - 1 - len), cap - 2, z, m("willow_veil")); } if (d < 1.6) return; } }
            if (g < WL) { if (k > 0.94) w.set(x, WL + 1, z, v(Blocks.LILY_PAD)); else if (k < 0.0025 && g < WL - 1) w.set(x, WL + 1, z, m("red_eyes")); else if (k < 0.05 && g < WL - 2) w.set(x, g + 1, z, v(Blocks.SEAGRASS)); } else if (k > 0.955 && k < 0.985) w.set(x, g + 1, z, m("anodyne_lily")); else if (k > 0.7) w.set(x, g + 1, z, k > 0.94 ? v(Blocks.FERN) : v(Blocks.SHORT_GRASS)); else if (k < 0.0008) w.chest(x, g + 1, z, S, h(seed, x, z, 10271));
        }
    }

    private EnglishOnly() {}
}
