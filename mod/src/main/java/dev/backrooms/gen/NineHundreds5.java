package dev.backrooms.gen;

import static dev.backrooms.gen.G.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import static dev.backrooms.gen.NineHundreds2.who;

/** Level 945–966。 */
final class NineHundreds5 {
    /** 沒有盡頭的熱帶海，和一座中間藏著霧湖的島。 */
    static final class L945 extends Kit4 {
        static final int P = 900, WL = F + 30;
        L945() { super("level_945"); }
        static double isle(long seed, int x, int z) { int a = fm(x, P) - 450, b = fm(z, P) - 450; return Math.hypot(a, b) + (nn(seed, x, z, 40, 9801) - 0.5) * 50; }
        static int g(long seed, int x, int z) { double r = isle(seed, x, z), n = nn(seed, x, z, 26, 9800); if (r < 34) return WL - 1 + (int) (Math.min(1, Math.max(0, (r - 18) / 14)) * 4) - (r < 22 ? 5 : 0); if (r < 118) return WL + 3 + (int) (Math.sin((r - 34) / 84 * Math.PI) * (8 + n * 26)); if (r < 140) return WL + 3 - (int) ((r - 118) * 0.22); return Math.max(8, WL - 2 - (int) ((r - 140) * 0.35) + (int) (n * 6)); }
        @Override public BlockPos spawn(int x, int z, long seed) { int X = fd(x, P) * P + 450, Z = fd(z, P) * P + 560; for (int i = 0; i < 60 && g(seed, X, Z) < WL + 1; i++) Z--; return at(X, g(seed, X, Z) + 1, Z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            double r = isle(seed, x, z), k = u(seed, x, z, 9802); int g = g(seed, x, z); boolean beach = g <= WL + 3; terr(w, x, z, g, r < 26 ? v(Blocks.CLAY) : beach ? v(Blocks.SAND) : GRASS, beach ? v(Blocks.SAND) : v(Blocks.DIRT)); if (g < WL) { w.fill(x, g + 1, WL, z, WATER); if (r > 140 && r < 230 && k < 0.05) w.set(x, g + 1, z, k < 0.02 ? v(Blocks.TUBE_CORAL_BLOCK) : k < 0.035 ? v(Blocks.FIRE_CORAL_BLOCK) : v(Blocks.BRAIN_CORAL_BLOCK)); }
            if (r < 40) { if (k < 0.6 || r < 24) w.fill(x, Math.max(g, WL) + 1, WL + 4 + (int) (nn(seed, x, z, 7, 9803) * 5), z, m("fog_wall")); if (r > 30 && fm(x, 5) == 0 && fm(z, 5) == 0 && k < 0.6) w.fill(x, g + 1, g + 9, z, v(Blocks.BAMBOO_BLOCK)); return; }
            if (r < 116) { int a = fm(x, P) - 450, b = fm(z, P) - 450; if (a > 44 && a < 60 && b > 40 && b < 54) { int X = x - a + 52, Z = z - b + 47, gg = g(seed, X, Z); int p = a - 45, q = b - 41; w.fill(x, gg + 1, gg + 14, z, AIR); if (cottage(w, x, z, p, q, 14, 12, gg, 4, v(Blocks.BAMBOO_PLANKS), v(Blocks.BAMBOO_MOSAIC), v(Blocks.HAY_BLOCK), null)) { if (p == 2 && q == 2) w.chest(x, gg + 1, z, S, h(seed, x, z, 9804)); if (q == 1 && p == 7) w.set(x, gg + 3, z, m("bluebird_drawing")); if (p == 11 && (q == 2 || q == 3)) w.set(x, gg + 1, z, bed(Blocks.WHITE_BED, N, q == 2)); if (p == 5 && q == 6) w.set(x, gg + 4, z, HUNG); } return; }
                if (palm(w, x, z, 11, 0.55, seed, 9805, (s, t) -> { double q = isle(seed, s, t); int c = fm(s, P) - 450, d = fm(t, P) - 450; return q < 42 || q > 128 || c > 38 && c < 66 && d > 34 && d < 60 ? -60 : g(seed, s, t); })) return; double bam = nn(seed, x, z, 20, 9806); if (bam > 0.62 && k < 0.24) w.fill(x, g + 1, g + 7 + (int) (k * 40), z, v(Blocks.BAMBOO_BLOCK)); else if (!beach && k > 0.7) w.set(x, g + 1, z, k > 0.96 ? v(Blocks.BLUE_ORCHID) : v(Blocks.FERN)); }
            if (r > 124 && r < 130 && Math.abs(fm(x, P) - 480) < 3 && fm(z, P) > 450) w.set(x, Math.max(g, WL) + 1, z, v(Blocks.SPRUCE_PLANKS));
        }
    }

    /** 被褥世界：山、峽谷和樹幹都是一針一針縫起來的。 */
    static final class L948 extends Kit4 {
        static final int U = 13;
        L948() { super("level_948"); }
        static int g(long seed, int x, int z) { double n = nn(seed, x, z, 120, 9820), m = nn(seed, x, z, 34, 9821), c = Math.abs(nn(seed, x, z, 150, 9822) - 0.5); double g = F + 8 + n * n * n * 150 + m * 14; if (c < 0.045) g -= (0.045 - c) / 0.045 * 26; return Math.max(6, (int) g); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(x, g(seed, x, z) + 1, z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int g = g(seed, x, z), wx = x + (int) (nn(seed, x, z, 30, 9823) * 12), wz = z + (int) (nn(seed, x, z, 30, 9824) * 12), i = fd(wx, U), j = fd(wz, U), p = fm(wx, U), q = fm(wz, U); double k = u(seed, x, z, 9825); BlockState c = m("quilt_" + ri(seed, i, j, 9826, 6)); w.set(x, 0, z, BEDROCK); w.fill(x, 1, g - 1, z, m("quilt_" + ri(seed, fd(x, 40), fd(z, 40), 9827, 6))); w.set(x, g, z, p == 0 || q == 0 ? v(Blocks.WHITE_WOOL) : c);
            if ((p == 0) != (q == 0) && fm(p + q, 3) == 0) w.set(x, g + 1, z, v(Blocks.WHITE_CARPET));
            // 還沒縫完的地方：布突然沒了，只剩一截線
            if (u(seed, fd(i, 3), fd(j, 3), 9828) < 0.05 && nn(seed, x, z, 9, 9829) > 0.5) { w.fill(x, Math.max(1, g - 9), g, z, AIR); if (k < 0.04) w.fill(x, Math.max(1, g - 9), g + 1, z, CHAIN); return; }
            // 沒有葉子的被褥樹幹
            for (int a = -1; a <= 1; a++) for (int b = -1; b <= 1; b++) { int ci = fd(x, 30) + a, cj = fd(z, 30) + b; if (u(seed, ci, cj, 9830) > 0.6) continue; int tx = ci * 30 + ri(seed, ci, cj, 9831, 30), tz = cj * 30 + ri(seed, ci, cj, 9832, 30), dx = x - tx, dz = z - tz; double d = Math.hypot(dx, dz); if (d > 9) continue; int G1 = g(seed, tx, tz), H = 15 + ri(seed, ci, cj, 9833, 17), t = ri(seed, ci, cj, 9834, 6); double R = 1.2 + u(seed, ci, cj, 9835) * 1.6; for (int y = Math.max(1, G1 - 6); y < G1 + H; y++) { if (d < R + Math.max(0, (G1 + 3 - y) * 0.5)) w.set(x, y, z, fm(y, 5) == 0 ? v(Blocks.WHITE_WOOL) : m("quilt_" + fm(t + fd(y, 5), 6))); } for (int e = 0; e < 4; e++) { double A = u(seed, ci * 5 + e, cj, 9836) * 6.28, L = 4 + u(seed, ci * 5 + e, cj, 9837) * 4; double al = dx * Math.cos(A) + dz * Math.sin(A), off = Math.abs(-dx * Math.sin(A) + dz * Math.cos(A)); if (al > 0 && al < L && off < 0.8) w.set(x, G1 + H * 2 / 3 + e * 2 + (int) (al * 0.8), z, m("quilt_" + t)); } }
            // 遠處的書房：一塊鋪著木地板的布，桌上有外婆留下的信
            int a = fm(x, 420) - 200, b = fm(z, 420) - 200; if (Math.abs(a) < 8 && Math.abs(b) < 7) { int y = g(seed, x - a, z - b); w.fill(x, y + 1, y + 16, z, AIR); w.fill(x, Math.min(g, y) - 1, y - 1, z, m("quilt_5")); w.set(x, y, z, v(Blocks.OAK_PLANKS)); if (b == -6) w.fill(x, y + 1, y + 4, z, v(Blocks.BOOKSHELF)); if (a == 0 && b == -3) w.lectern(x, y + 1, z, S, "backrooms.book.948.title", java.util.List.of("backrooms.book.948.0", "backrooms.book.948.1")); if (a == -4 && b == -2) { w.set(x, y + 1, z, v(Blocks.OAK_FENCE)); w.set(x, y + 2, z, LANTERN); } if (a == 3 && b == 1) w.set(x, y + 1, z, seat("seat_wood", N)); if (a == 5 && b == -4) w.chest(x, y + 1, z, S, h(seed, x, z, 9838)); }
        }
    }

    /** 偽構虛空：漂在黑暗裡的靈魂之光，和一座自己寫著書的紛爭神殿。 */
    static final class L950 extends Kit4 {
        static final int P = 288, Y = 90;
        L950() { super("level_950"); }
        @Override public boolean floats() { return true; }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 144, Y + 1, fd(z, P) * P + 144 + 78); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 144, b = fm(z, P) - 144, ad = Math.abs(a), bd = Math.abs(b); double r = Math.hypot(a, b), n = nn(seed, x, z, 18, 9841), k = u(seed, x, z, 9840); BlockState st = m("void_mirror");
            // 四面八方的浮光
            if (k < 0.0045) for (int s = 0; s < 3; s++) { int y = 20 + ri(seed, x, z + s, 9842, 210); if (r > 60 || y > Y + 60 || y < Y - 25) w.set(x, y, z, m("lost_wisp")); }
            boolean path = (ad < 4 || bd < 4) && r > 50; double isl = 62 + n * 16 - r; if (path) { w.fill(x, Y - 2 - (int) (n * 3), Y, z, BLACK); if (ad == 3 || bd == 3) if (fm(a + b, 12) == 0) { w.set(x, Y + 1, z, v(Blocks.POLISHED_BLACKSTONE_WALL)); w.set(x, Y + 2, z, SOUL.setValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.HANGING, false)); } }
            int cx = fm(x, 48), cz = fm(z, 48); double rr = Math.hypot(cx - 24, cz - 24); int ci = fd(x, 48), cj = fd(z, 48); if (r > 84 && rr < 6 + u(seed, ci, cj, 9843) * 10 && u(seed, ci, cj, 9844) < 0.6 && !path) { int y = Y - 12 + ri(seed, ci, cj, 9845, 26); w.fill(x, y - (int) ((16 - rr) * 0.5 * n * 2), y, z, k < 0.5 ? BLACK : v(Blocks.BLACKSTONE)); if (cx == 24 && cz == 24) { w.set(x, y + 1, z, v(Blocks.BOOKSHELF)); w.set(x, y + 2, z, m("lost_wisp")); } }
            if (isl <= 0) return; w.fill(x, Y - (int) Math.min(34, isl * 0.7 + n * 8), Y, z, k < 0.6 ? v(Blocks.BLACKSTONE) : BLACK);
            // 神殿：八柱式，裡面書牆高到天花板
            if (ad > 31 || bd > 44) return; int step = Math.min(3, Math.min(31 - ad, 44 - bd)); w.fill(x, Y + 1, Y + step, z, v(Blocks.POLISHED_BLACKSTONE)); if (step < 3) return; int y = Y + 3, H = 34; w.fill(x, y + H, y + H + 2, z, v(Blocks.POLISHED_BLACKSTONE)); if (28 - ad > 0) w.fill(x, y + H + 3, y + H + 3 + (28 - ad) / 2, z, bd > 38 ? m("strife_glyph") : v(Blocks.DEEPSLATE_TILES));
            int px = fm(a + 28, 8) , pz = fm(b + 40, 8); boolean ring = ad >= 25 && ad <= 27 || bd >= 38 && bd <= 40; if (ring && (ad >= 25 ? (pz < 3) : px < 3) && (bd < 38 || px < 3)) { int hx = ad >= 25 ? 26 - ad : px - 1, hz = bd >= 38 ? 39 - bd : pz - 1; if (Math.abs(hx) + Math.abs(hz) < 3) w.fill(x, y + 1, y + H - 1, z, Math.abs(hx) + Math.abs(hz) == 2 ? v(Blocks.POLISHED_BLACKSTONE_BRICKS) : m("strife_stone")); return; }
            if (ad <= 20 && bd <= 32) { boolean e = ad == 20 || bd == 32; if (e) { w.fill(x, y + 1, y + H - 1, z, m("strife_stone")); if (ad == 20) w.fill(x, y + 4, y + 8, z, m("strife_glyph")); if (b == 32 && ad < 5) w.fill(x, y + 1, y + gothic(a, 4.5, 11), z, AIR); return; } if (ad == 19) { w.fill(x, y + 1, y + 26, z, fm(b, 7) == 0 ? v(Blocks.DARK_OAK_LOG) : v(Blocks.BOOKSHELF)); return; } if (ad == 13 && bd < 26) { w.fill(x, y + 1, y + (fm(b, 7) == 0 ? 15 : 13), z, fm(b, 7) == 3 ? AIR : v(Blocks.CHISELED_BOOKSHELF)); return; }
                if (a == 0 && fm(b, 12) == 0 && b > -25 && b < 26) w.lectern(x, y + 1, z, S, "backrooms.book.950.title", java.util.List.of("backrooms.book.950.0", "backrooms.book.950.1")); else if (ad == 6 && fm(b, 12) == 6) { w.set(x, y + 1, z, v(Blocks.POLISHED_BLACKSTONE_WALL)); w.set(x, y + 2, z, m("lost_wisp")); } else if (b == -30 && ad < 9) w.fill(x, y + 1, y + 13, z, m("strife_glyph")); else if (ad == 16 && b == -29) w.chest(x, y + 1, z, S, h(seed, x, z, 9846)); if (k < 0.012) w.set(x, y + 8 + (int) (k * 1500), z, m("lost_wisp")); w.set(x, y, z, fm(a + b, 2) == 0 ? BLACK : st); }
        }
    }

    /** McGallagher 的歡樂之屋：大廳 → 神祕迷宮 → 障礙 → Glaknar 的帳篷 → 獵人小屋 → Marble 王國。 */
    static final class L956 extends Kit4 {
        static final int P = 88, L = 430, H = 40;
        L956() { super("level_956"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 44, F + 1, fd(z, L) * L + 12); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 44, ad = Math.abs(a), b = fm(z, L), i = fd(x, P), j = fd(z, L); double k = u(seed, x, z, 9850); w.fill(x, 1, F - 1, z, STONE); w.set(x, 0, z, BEDROCK); w.set(x, F, z, BLACK); int lim = b < 70 ? 34 : b < 150 ? 38 : b < 220 ? 24 : b < 262 ? 26 : b < 320 ? 32 : 40;
            int[] walls = {70, 150, 220, 262, 320, L - 1}; int wi = -1; for (int t = 0; t < 6; t++) if (Math.abs(b - walls[t]) < 1 || b == 0 && t == 5) wi = t; int hh = b < 70 ? 24 : b < 150 ? 9 : b < 220 ? 32 : b < 262 ? 22 : b < 320 ? 36 : 62; BlockState wl = b < 70 ? m("fun_dots") : b < 150 ? BLACK : b < 220 ? m("fun_stripes") : b < 262 ? v(Blocks.PURPLE_WOOL) : b < 320 ? v(Blocks.SPRUCE_LOG) : m("marble_blue");
            if (ad >= lim || wi >= 0) { w.fill(x, F, F + 66, z, wl); if (wi >= 0 && wi < 5 && ad < 3) w.fill(x, F + 1, F + 5, z, AIR); if (wi == 5 && a == 0 && b != 0) exit(w, x, F + 1, z, "dark_wood"); return; } w.fill(x, F + hh, F + hh + 3, z, wl);
            if (b < 70) {                                            // 大廳：黑光、圓點、McGallagher 先生的講台
                w.set(x, F, z, fm(fd(a + 40, 4) + fd(b, 4), 2) == 0 ? BLACK : m("fun_dots")); if (fm(a, 11) == 0 && fm(b, 11) == 5) w.set(x, F + hh - 1, z, v(Blocks.PEARLESCENT_FROGLIGHT)); if (fm(a + 44, 17) == 5 && fm(b, 17) == 9 && ad > 8) { w.fill(x, F + 1, F + hh - 1, z, m("fun_stripes")); return; } double d = Math.hypot(a, b - 38); if (d < 8) { w.set(x, F + 1, z, v(Blocks.RED_CONCRETE)); if (d < 5) w.set(x, F + 2, z, v(Blocks.YELLOW_CONCRETE)); if (a == 0 && b == 38) who(w, x, F + 3, z, "mcgallagher"); } else if (ad > 24 && fm(b, 9) == 4 && ad < 30) w.fill(x, F + 1, F + 2, z, m("neon_cabinet")); else if (ad == 33 && fm(b, 8) == 2) w.fill(x, F + 1, F + 3, z, m("carnival_mirror")); if (ad == 32 && b == 66) w.chest(x, F + 1, z, N, h(seed, x, z, 9851)); return; }
            if (b < 150) {                                           // 神祕迷宮
                w.set(x, F, z, v(Blocks.POLISHED_BLACKSTONE)); int p = fm(a + 40, 7), q = fm(b - 71, 7), ci = fd(a + 40, 7), cj = fd(b - 71, 7); boolean mid = ad < 3 && (b < 77 || b > 143); if (!mid && (p == 0 || q == 0)) { boolean open = p == 0 && q != 0 && u(seed, i * 20 + ci, j * 20 + cj, 9852) < 0.55 && q > 1 && q < 6 || q == 0 && p != 0 && u(seed, i * 20 + ci, j * 20 + cj, 9853) < 0.62 && p > 1 && p < 6; if (!open) { w.fill(x, F + 1, F + hh - 1, z, u(seed, ci + i * 20, cj + j * 20, 9854) < 0.05 && p != q ? m("rippling_mirror") : m("fun_mirror")); return; } } if (p == 3 && q == 3) w.set(x, F + hh, z, fm(ci + cj, 3) == 0 ? v(Blocks.PEARLESCENT_FROGLIGHT) : fm(ci, 2) == 0 ? v(Blocks.VERDANT_FROGLIGHT) : m("neon_edge")); return; }
            if (b < 220) {                                           // 障礙：高台、柱子、底下是海綿球池
                int c = b - 150; if (c > 5 && c < 65) { w.fill(x, F - 8, F, z, AIR); w.set(x, F - 9, z, v(Blocks.WHITE_WOOL)); int s = fm(c - 6, 10), lane = fd(a + 24, 8), al = fm(a + 24, 8); int step = F + ri(seed, lane + i * 9, fd(c, 10) + j * 9, 9855, 3) - 1; if (al > 1 && al < 6 && s > 2 && s < 8) w.fill(x, F - 8, step, z, fm(lane, 2) == 0 ? m("fun_stripes") : m("fun_dots")); else if (ad == 23 && fm(c, 12) == 0) w.fill(x, F - 8, F, z, ladder(a > 0 ? WEST : EAST)); if (s == 0 && fm(a, 5) == 0) w.fill(x, F + 10, F + hh - 1, z, CHAIN); } if (fm(a, 9) == 0 && fm(b, 9) == 0) w.set(x, F + hh - 1, z, v(Blocks.PEARLESCENT_FROGLIGHT)); return; }
            if (b < 262) {                                           // Glaknar 的圓帳篷
                int c = b - 241; double d = Math.hypot(a, c); w.set(x, F, z, m("purple_carpet")); if (d < 13) { int t = (int) ((13 - d) * 1.1); w.set(x, F + 8 + t, z, fm((int) (Math.atan2(c, a) * 5 + 30), 2) == 0 ? v(Blocks.PURPLE_WOOL) : v(Blocks.YELLOW_WOOL)); if (d > 11.6 && !(Math.abs(a) < 3)) w.fill(x, F + 1, F + 8, z, fm((int) (Math.atan2(c, a) * 5 + 30), 2) == 0 ? v(Blocks.PURPLE_WOOL) : v(Blocks.YELLOW_WOOL)); if (Math.abs(a) < 2 && c == 0) w.fill(x, F + 1, F + 3, z, a == 0 ? m("glaknar") : GLASS); if (ad == 6 && Math.abs(c) == 5) w.set(x, F + 1, z, m("fair_bulb")); } else if (k < 0.02) w.set(x, F + 1 + (int) (k * 900), z, m("fair_bulb")); return; }
            if (b < 320) {                                           // 獵人小屋：上下左右都有人走過的樓梯
                w.set(x, F, z, v(Blocks.SPRUCE_PLANKS)); int c = b - 262; if (ad == 31 && fm(c, 7) == 3) w.set(x, F + 6, z, m("lodge_trophy")); if (ad == 31 && fm(c, 7) == 6) w.set(x, F + 14, z, m("lodge_trophy")); for (int s = 0; s < 6; s++) { int px = ri(seed, i, j * 7 + s, 9856, 40) - 20, pz = 8 + ri(seed, i, j * 7 + s, 9857, 32), dir = fm(s, 2), y0 = F + 1 + s * 5; int al = dir == 0 ? a - px : c - pz, off = Math.abs(dir == 0 ? c - pz : a - px); if (off < 3 && al >= 0 && al < 14) { w.set(x, y0 + al, z, dir == 0 ? stairs(Blocks.SPRUCE_STAIRS, EAST) : stairs(Blocks.SPRUCE_STAIRS, S)); if (s > 2) w.set(x, y0 + al - 1, z, step(Blocks.DARK_OAK_STAIRS, dir == 0 ? WEST : N, true)); if (off == 2 && s > 2) w.set(x, y0 + al + 1, z, v(Blocks.SPRUCE_FENCE)); } } if (Math.hypot(a, c - 29) < 6 ) w.set(x, F, z, v(Blocks.BROWN_WOOL)); if (fm(a, 12) == 6 && fm(c, 12) == 6) hang(w, x, z, F + hh - 1, 14, HUNG); if (ad == 30 && c == 55) w.chest(x, F + 1, z, N, h(seed, x, z, 9858)); return; }
            // Marble 王國：白樹籬、藍紫色城堡、大風琴，和盡頭那扇離開的門
            int c = b - 320; w.set(x, F, z, c < 34 ? v(Blocks.SMOOTH_QUARTZ) : fm(a + c, 2) == 0 ? m("marble_blue") : QUARTZ); if (fm(a, 10) == 0 && fm(c, 10) == 5) w.set(x, F + hh - 1, z, SEA); if (c < 34) { if (ad > 4 && fm(a + c, 14) > 2 && (fm(a, 8) == 0 || fm(c, 8) == 0)) w.fill(x, F + 1, F + 4, z, v(Blocks.WHITE_WOOL)); return; } if (c < 38) { if (ad > 4) w.fill(x, F + 1, F + 40 + (fm(a, 4) < 2 ? 2 : 0), z, m("marble_blue")); else if (c == 35) w.fill(x, F + 1 + gothic(a, 4.5, 9), F + 40, z, m("marble_blue")); if (Math.abs(ad - 20) < 4) { w.fill(x, F + 41, F + 54 - Math.abs(ad - 20) * 3, z, v(Blocks.PURPLE_CONCRETE)); if (ad == 20) w.fill(x, F + 12, F + 22, z, v(Blocks.MAGENTA_STAINED_GLASS)); } return; }
            if (pillar(w, x, z, ad - 18, fm(c, 16) > 8 ? fm(c, 16) - 16 : fm(c, 16), 2, F + 1, F + hh - 1, QUARTZ, Blocks.DIORITE_WALL, m("marble_blue"))) return; if (c > 98 && ad < 12 && ad > 3) { w.fill(x, F + 1, F + 8 + (12 - ad) * 3, z, m("great_organ")); return; } if (ad < 3) w.set(x, F, z, v(Blocks.PURPLE_WOOL)); if (ad == 8 && fm(c, 12) == 6 && c < 92) who(w, x, F + 1, z, "marble_knight"); if (a == 11 && c == 94) w.chest(x, F + 1, z, N, h(seed, x, z, 9859));
        }
    }

    /** 無果鎮：憎恨每一個人的小鎮。只有寬馬路、倉庫和像海一樣的停車場。 */
    static final class L957 extends Kit4 {
        static final int P = 330, B = 110, R = 24;
        L957() { super("level_957"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, B) * B + 60, F + 1, fd(z, B) * B + R + 2); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, B), j = fd(z, B), a = fm(x, B), b = fm(z, B); double k = u(seed, x, z, 9870); w.fill(x, 1, F - 1, z, STONE); w.set(x, 0, z, BEDROCK); w.set(x, F, z, m("asphalt"));
            // 鐵路：每三個街區一條，平交道旁邊有遊民的帳篷
            int rail = fm(z, P) - 300; if (Math.abs(rail) < 5 && b >= R) { w.set(x, F, z, m("track_ballast")); boolean cr = a < R; if (cr) w.set(x, F, z, m("asphalt")); if (Math.abs(rail) == 1 || Math.abs(rail) == 3) { if (!cr && fm(x, 3) == 0) w.set(x, F, z, v(Blocks.SPRUCE_PLANKS)); w.set(x, F + 1, z, Blocks.RAIL.defaultBlockState().setValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.RAIL_SHAPE, net.minecraft.world.level.block.state.properties.RailShape.EAST_WEST)); } if (rail == 4 && (a == R || a == B - 1)) { w.fill(x, F + 1, F + 4, z, IRON); w.set(x, F + 5, z, m("crossing_light")); } return; }
            if (Math.abs(rail) < 22 && b >= R && a >= R) { w.set(x, F, z, k < 0.5 ? GRAVEL : v(Blocks.COARSE_DIRT)); int p = fm(x, 12) - 6, q = Math.abs(rail) - 13; if (u(seed, fd(x, 12), fd(z, P) * 2 + (rail > 0 ? 1 : 0), 9871) < 0.5 && Math.abs(q) < 4 && Math.abs(p) < 4) { int r = 4 - Math.abs(p); w.set(x, F + r, z, dye(seed, fd(x, 12), fd(z, P), 9872, Blocks.BLUE_WOOL, Blocks.GREEN_WOOL, Blocks.GRAY_WOOL)); if (p == 0 && Math.abs(q) < 2) w.set(x, F + 1, z, m("old_mattress")); } else if (k < 0.01) w.set(x, F + 1, z, m("shopping_cart")); else if (k > 0.997) w.set(x, F + 1, z, v(Blocks.CAMPFIRE)); return; }
            if (a < R || b < R) { boolean cross = a < R && b < R; int l = b < R ? b : a, o = b < R ? a : b; if (!cross) { if (l < 2 || l > R - 3) { w.set(x, F, z, m("sidewalk")); if (l == R - 2 && o == 60 && b < R) w.set(x, F + 1, z, m("bus_stop")); if (l == R - 2 && fm(o, 40) == 30) { w.fill(x, F + 1, F + 11, z, IRON); w.set(x, F + 12, z, u(seed, x, z, 9873) < 0.6 ? m("sodium_lamp") : GRAY); } } else { if (l == 12) w.set(x, F, z, v(Blocks.YELLOW_CONCRETE)); else if ((l == 7 || l == 17) && fm(o, 9) < 4) w.set(x, F, z, WHITE); if (b < R && u(seed, fd(x, 22), j * 2 + (b > 12 ? 1 : 0), 9874) < 0.12) { int lane = l > 12 ? l - 14 : l - 8; if (lane >= 0 && lane < 3) { int s = fm(x, 22) - 4; if (s >= 0 && s < 6) { w.set(x, F + 1, z, lane != 1 && (s == 1 || s == 4) ? m("tire") : s == 0 ? v(Blocks.OCHRE_FROGLIGHT) : BLACK); if (s > 0 && s < 5) w.set(x, F + 2, z, v(Blocks.BLACK_STAINED_GLASS)); } } } } } return; }
            int p = a - R, q = b - R, kind = ri(seed, i, j, 9875, 4);    // 86×86 的街區
            if (kind == 0) { if (fm(p, 6) == 0 && fm(q, 20) < 14) w.set(x, F, z, WHITE); if (fm(p, 30) == 15 && fm(q, 40) == 17) { w.fill(x, F + 1, F + 14, z, IRON); w.set(x, F + 15, z, m("sodium_lamp")); } if (u(seed, fd(x, 6), fd(z, 20), 9876) < 0.13) car(w, x, F + 1, z, fm(p, 6) - 2, fm(q, 20) - 4, dye(seed, fd(x, 6), fd(z, 20), 9877, Blocks.GRAY_CONCRETE, Blocks.BLACK_CONCRETE, Blocks.LIGHT_GRAY_CONCRETE), false, false, seed); return; }
            if (kind == 1 || kind == 2) { boolean in = p > 3 && q > 3 && p < 82 && q < 70; if (!in) { if (q > 72 && fm(p, 8) == 0) w.set(x, F, z, WHITE); return; } int hh = 16 + ri(seed, i, j, 9878, 8); boolean e = p == 4 || p == 81 || q == 4 || q == 69; w.set(x, F, z, v(Blocks.LIGHT_GRAY_CONCRETE)); w.set(x, F + hh, z, GRAY); if (e) { w.fill(x, F + 1, F + hh + 1, z, m("warehouse_siding")); if (q == 69 && fm(p, 12) > 3 && fm(p, 12) < 9) w.fill(x, F + 1, F + 6, z, fm(p, 12) == 4 || fm(p, 12) == 8 ? BLACK : u(seed, i * 9 + fd(p, 12), j, 9879) < 0.2 ? AIR : v(Blocks.LIGHT_GRAY_CONCRETE)); if (q == 69 && fm(p, 24) == 12) w.set(x, F + 8, z, m("sodium_lamp")); return; }
                if (fm(p, 10) < 3 && q > 12 && q < 60 && fm(q, 24) > 3) { for (int y = 0; y < hh - 4; y += 4) { w.set(x, F + 1 + y, z, m("uec_steel")); if (u(seed, fd(x, 3), z / 2 + y * 50, 9880) < 0.55) w.fill(x, F + 2 + y, F + 3 + y, z, m("cardboard")); } } else if (fm(p, 20) == 16 && fm(q, 20) == 10) w.set(x, F + hh - 1, z, k < 0.5 ? m("work_lamp") : GRAY); else if (p == 6 && q == 6 && k < 0.7) w.chest(x, F + 1, z, S, h(seed, x, z, 9881)); return; }
            // 商業園區：玻璃盒子，全都鎖著
            int s = fm(p, 43), t = fm(q, 43); w.set(x, F, z, s < 5 || t < 5 ? GRASS : v(Blocks.SMOOTH_STONE)); if (s > 6 && t > 6 && s < 38 && t < 38) tower(w, x, z, s - 7, t - 7, 31, 31, F, 3 + ri(seed, i * 2 + fd(p, 43), j * 2 + fd(q, 43), 9882, 5), 5, v(Blocks.GRAY_CONCRETE), v(Blocks.LIGHT_GRAY_CONCRETE), v(Blocks.BLACK_STAINED_GLASS)); if (s == 3 && fm(t, 14) == 7) w.fill(x, F + 1, F + 6, z, v(Blocks.OAK_LOG)); if (Math.hypot(s - 3, fm(t, 14) - 7) < 2.6) w.fill(x, F + 6, F + 8, z, leaf(Blocks.OAK_LEAVES));
        }
    }

    /** 回聲間：黑色的走廊，天花板的燈板一片一片退到看不見的地方。 */
    static final class L964 extends Kit4 {
        static final int P = 46, U = 16;
        L964() { super("level_964"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 23, F + 1, z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 23, ad = Math.abs(a), b = fm(z, U), i = fd(x, P), link = fm(z, 230); w.set(x, 0, z, BEDROCK); boolean cross = link < 7; if (ad > 9 && !(cross && link > 0 && link < 6)) { w.fill(x, 1, F + 24, z, BLACK); return; }
            w.fill(x, 1, F, z, BLACK); int top = ad > 9 ? F + 6 : F + 17 - fm(fd(z, U) * 5 + i, 3) * 2; w.fill(x, top, F + 24, z, BLACK); if (ad == 9 && !(cross && link > 0 && link < 6)) { w.fill(x, F + 1, top, z, BLACK); if (b < 2) w.fill(x, F + 1, top, z, v(Blocks.GRAY_CONCRETE)); return; } if (ad > 9) return;
            if (b == 0 || b == 1) { w.set(x, F, z, v(Blocks.GRAY_CONCRETE)); if (ad > 7) w.fill(x, F + 1, top, z, v(Blocks.GRAY_CONCRETE)); w.set(x, top - 1, z, v(Blocks.GRAY_CONCRETE)); } if (ad < 5 && b > 5 && b < 12) w.set(x, top, z, u(seed, i, fd(z, U), 9890) < 0.15 ? v(Blocks.LIGHT_GRAY_CONCRETE) : LAMP); if (ad < 7) w.set(x, F, z, b == 0 || b == 1 ? v(Blocks.GRAY_CONCRETE) : v(Blocks.POLISHED_BLACKSTONE));
        }
    }

    /** 無彩繽紛：黑白的平原、廢棄的風力發電機和防洪障，極西有一道彩虹。 */
    static final class L965 extends Kit4 {
        static final int P = 2000, U = 118;
        L965() { super("level_965"); }
        static int g(long seed, int x, int z) { return F + 10 + (int) (nn(seed, x, z, 90, 9900) * 9 + nn(seed, x, z, 22, 9901) * 2); }
        @Override public BlockPos spawn(int x, int z, long seed) { int X = fd(x, P) * P + 760; return at(X, g(seed, X, z) + 1, z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int X = fm(x, P), g = g(seed, x, z); double k = u(seed, x, z, 9902); terr(w, x, z, g, k < 0.7 ? m("gray_turf") : m("gray_soil"), m("gray_soil")); if (X < 3) { w.fill(x, g + 1, 250, z, m("rainbow_barrier")); if (X == 1) w.fill(x, g + 1, 250, z, v(Blocks.PINK_STAINED_GLASS)); return; }
            // 防洪障：一道沒有人記得用途的水泥牆
            int f = fm(z + (int) (Math.sin(x / 130.0) * 26), 700) - 350, ax = fm(x, 27); if (Math.abs(f) < 5) { int top = F + 48 - Math.abs(f); boolean gate = ax > 8 && ax < 20; if (gate && Math.abs(f) > 1) { w.fill(x, F + 40, top, z, m("floodgate")); } else w.fill(x, g + 1, gate ? F + 38 : top, z, gate ? v(Blocks.GRAY_CONCRETE) : m("floodgate")); if (gate && u(seed, fd(x, 27), fd(z, 700), 9903) < 0.4) w.fill(x, g + 1, g + 14, z, AIR); if (ax == 4 && f == 4) w.fill(x, g + 1, top, z, ladder(S)); return; }
            // 風力發電機
            int i = fd(x, U), j = fd(z, U), cx = i * U + 30 + ri(seed, i, j, 9904, 58), cz = j * U + 30 + ri(seed, i, j, 9905, 58), dx = x - cx, dz = z - cz; if (u(seed, i, j, 9906) < 0.62 && Math.abs(fm(cz + (int) (Math.sin(cx / 130.0) * 26), 700) - 350) > 12) { int b0 = g(seed, cx, cz), H = 62; double r = Math.hypot(dx, dz); boolean broken = u(seed, i, j, 9907) < 0.25; if (broken) H = 30; if (r < 2.7) w.fill(x, b0 - 2, b0 + H, z, WHITE); if (!broken) { if (Math.abs(dx) < 2 && dz > -3 && dz < 6) w.fill(x, b0 + H + 1, b0 + H + 3, z, v(Blocks.LIGHT_GRAY_CONCRETE)); if (dz == 6) { double A0 = u(seed, i, j, 9908) * 2.1; for (int t = 0; t < 3; t++) { double A = A0 + t * 2.0944; for (int y = -34; y <= 34; y++) { double al = dx * Math.cos(A) + y * Math.sin(A), off = Math.abs(-dx * Math.sin(A) + y * Math.cos(A)); if (al > 0 && al < 33 && off < 1.7 - al * 0.035) w.set(x, b0 + H + 2 + y, z, WHITE); } } } } else if (Math.abs(dz) < 2 && dx > 2 && dx < 34) w.fill(x, g + 1, g + 2, z, WHITE); if (r < 4 && r > 2.7 && k < 0.4) w.set(x, b0 + 1, z, m("gray_weed")); }
            if (k > 0.86) w.set(x, g + 1, z, m("gray_weed"));
            int h0 = fm(x, 640) - 300, h1 = fm(z, 700) - 60; if (h0 >= -1 && h0 < 14 && h1 >= -1 && h1 < 12) { int y = g(seed, x - h0 + 6, z - h1 + 5); w.fill(x, y + 1, y + 12, z, AIR); if (cottage(w, x, z, h0, h1, 13, 11, y, 4, v(Blocks.LIGHT_GRAY_CONCRETE), GRAY, v(Blocks.GRAY_CONCRETE), GLASS)) { if (h0 == 2 && h1 == 2) w.chest(x, y + 1, z, S, h(seed, x, z, 9909)); if (h0 == 8 && h1 == 2) w.set(x, y + 1, z, m("station_console")); } }
        }
    }

    /** 煉獄：燃燒的大地、通天的金色聖焰、西邊最後一片黑森林裡的堡壘。 */
    static final class L966 extends Kit4 {
        static final int P = 760, G0 = F + 14;
        L966() { super("level_966"); }
        static int g(long seed, int x, int z) { int a = fm(x, P); double n = nn(seed, x, z, 70, 9920), t = a < 240 ? 0.35 : Math.min(1, 0.35 + (a - 240) / 90.0); double r = Math.hypot(a - 520, fm(z, P) - 380), f = Math.min(1, Math.max(0, (r - 30) / 60)); if (Math.max(Math.abs(a - 110), Math.abs(fm(z, P) - 380)) < 44) return G0 + 6; return G0 + (int) ((n * n * 46 * t + nn(seed, x, z, 17, 9921) * 5) * f); }
        static boolean lava(long seed, int x, int z) { return fm(x, P) > 262 && Math.abs(nn(seed, x, z, 60, 9922) - 0.5) < 0.03 && Math.hypot(fm(x, P) - 520, fm(z, P) - 380) > 34; }
        @Override public BlockPos spawn(int x, int z, long seed) { int X = fd(x, P) * P + 330, Z = fd(z, P) * P + 380; for (int i = 0; i < 40 && lava(seed, X, Z); i++) Z++; return at(X, g(seed, X, Z) + 1, Z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int X = fm(x, P), Z = fm(z, P), g = g(seed, x, z); double k = u(seed, x, z, 9923), r = Math.hypot(X - 520, Z - 380); boolean dark = X < 250; terr(w, x, z, g, dark ? k < 0.6 ? v(Blocks.PODZOL) : v(Blocks.COARSE_DIRT) : k < 0.55 ? m("purgatory_soil") : k < 0.8 ? v(Blocks.BASALT) : v(Blocks.BLACKSTONE), dark ? v(Blocks.DIRT) : v(Blocks.BLACKSTONE)); if (lava(seed, x, z)) { w.set(x, g, z, AIR); w.set(x, g - 1, z, v(Blocks.LAVA)); w.set(x, g - 2, z, v(Blocks.BLACKSTONE)); return; }
            if (r < 30) { w.set(x, g, z, r < 12 ? v(Blocks.GOLD_BLOCK) : v(Blocks.POLISHED_BLACKSTONE)); double wob = 7 + nn(seed, x, z, 5, 9924) * 3; if (r < wob) { w.fill(x, g + 1, 250, z, m("golden_flame")); return; } if (r < 11) w.fill(x, g + 1, g + (int) (nn(seed, x, z, 4, 9925) * 30), z, m("golden_flame")); if (r > 20 && r < 24 && fm((int) (Math.atan2(Z - 380, X - 520) * 8), 6) == 0) { w.fill(x, g + 1, g + 16, z, v(Blocks.POLISHED_BLACKSTONE_BRICKS)); w.set(x, g + 17, z, v(Blocks.SHROOMLIGHT)); } return; }
            int a = X - 110, b = Z - 380; if (Math.max(Math.abs(a), Math.abs(b)) < 40) { fort(w, x, z, a, b, G0 + 6, k, seed); return; }
            if (Outdoor2.tree(w, x, z, g, dark ? 7 : 17, dark ? 24 : 13, dark ? 0.72 : 0.6, dark ? m("dark_wood_bark").getBlock() : m("ember_log").getBlock(), dark ? leaf(Blocks.SPRUCE_LEAVES) : AIR, seed, dark ? 9926 : 9929, (s, t) -> { int c = fm(s, P), d = fm(t, P); return (c < 250) != dark || lava(seed, s, t) || Math.hypot(c - 520, d - 380) < 36 || Math.max(Math.abs(c - 110), Math.abs(d - 380)) < 47 ? -60 : g(seed, s, t); })) return;
            if (!dark && k > 0.975) { w.set(x, g, z, v(Blocks.NETHERRACK)); w.set(x, g + 1, z, v(Blocks.FIRE)); } else if (dark && k > 0.8) w.set(x, g + 1, z, v(Blocks.FERN));
        }

        private static void fort(Writer w, int x, int z, int a, int b, int y, double k, long seed) {
            int ad = Math.abs(a), bd = Math.abs(b), m = Math.max(ad, bd); BlockState st = k < 0.3 ? v(Blocks.MOSSY_STONE_BRICKS) : BRICK; w.set(x, y, z, k < 0.3 ? COBBLE : v(Blocks.PACKED_MUD)); double c = Math.hypot(ad - 34, bd - 34); if (c < 7) { w.fill(x, y + 1, y + 24, z, c > 5 ? st : AIR); w.set(x, y + 24, z, st); if (c > 5.4 && fm(a + b, 2) == 0) w.set(x, y + 25, z, st); return; }
            if (m > 32 && m < 36) { boolean gate = a > 0 && ad == m && bd < 4; w.fill(x, y + 1, y + 13, z, st); if (gate) w.fill(x, y + 1, y + 6, z, AIR); if (m == 35 && fm(a + b, 3) != 0) w.set(x, y + 14, z, st); return; } if (m > 32) return;
            double d = Math.hypot(a, b); if (d < 11) { if (d < 5) w.fill(x, y + 1, y + 3, z, v(Blocks.POLISHED_DEEPSLATE)); if (Math.abs(a) < 3 && bd < 5) w.fill(x, y + 4, y + 13 - Math.abs(a) * 2, z, m("tarragon_stone")); if (Math.abs(a) < 2 && Math.abs(bd - 5) < 2) w.fill(x, y + 13, y + 18, z, m("tarragon_stone")); if (Math.abs(b) < 2 && ad > 2 && ad < 10) w.fill(x, y + 9 + ad / 2, y + 11 + ad / 2, z, m("tarragon_stone")); return; }
            int p = fm(a + 32, 21), q = fm(b + 32, 21); if (d > 16 && p > 2 && q > 2 && p < 16 && q < 14 && cottage(w, x, z, p - 3, q - 3, 12, 10, y, 4, v(Blocks.SPRUCE_PLANKS), v(Blocks.SPRUCE_PLANKS), v(Blocks.DARK_OAK_PLANKS), PANE)) { if (p == 5 && q == 5) w.set(x, y + 1, z, bed(Blocks.BROWN_BED, N, true)); if (p == 5 && q == 6) w.set(x, y + 1, z, bed(Blocks.BROWN_BED, N, false)); if (p == 12 && q == 5) w.chest(x, y + 1, z, S, h(seed, x, z, 9932)); if (p == 9 && q == 8) w.set(x, y + 4, z, HUNG); } if (p == 0 && q == 10) w.set(x, y + 1, z, v(Blocks.CAMPFIRE));
        }
    }

    private NineHundreds5() {}
}
