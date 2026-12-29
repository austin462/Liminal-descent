package dev.backrooms.gen;

import static dev.backrooms.gen.G.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** Level 612–648。 */
final class SixHundreds2 {
    /** 記憶的記憶的記憶：永遠的黃昏、黑色的沙。一棟小屋，和半埋在沙裡的門。 */
    static final class L612 extends Kit4 {
        static final int P = 900;
        L612() { super("level_612"); }
        static int g(long s, int x, int z) { int a = fm(x, P) - 450, b = fm(z, P) - 450; double f = Math.min(1, Math.max(0, (Math.hypot(a, b) - 26) / 60)); return F + 14 + (int) (f * (nn(s, x, z, 110, 7710) * 30 + nn(s, x + z / 3, z, 26, 7711) * 7)); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 450, sz = fd(z, P) * P + 470; return at(sx, g(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 450, b = fm(z, P) - 450, g = g(seed, x, z); double k = u(seed, x, z, 7712); terr(w, x, z, g, m("black_sand"), m("black_sand"));
            int p = a + 11, q = b + 8, y = F + 14; if (p >= -1 && q >= -1 && p <= 22 && q <= 14) {      // 他的家
                if (cottage(w, x, z, p, q, 22, 14, y, 6, m("adobe"), m("creaky_floor"), m("rotten_planks"), m("window_box"))) { boolean wl = p == 13; if (wl && q != 7) { w.fill(x, y + 1, y + 6, z, m("pale_plaster")); return; } if (p == 3 && q == 2) w.set(x, y + 1, z, bed(Blocks.BLUE_BED, N, true)); if (p == 3 && q == 3) w.set(x, y + 1, z, bed(Blocks.BLUE_BED, N, false)); if (p > 5 && p < 11 && q == 1) w.fill(x, y + 1, y + 3, z, v(Blocks.BOOKSHELF)); if (p == 7 && q == 7) w.set(x, y + 6, z, HUNG); if (p > 15 && p < 19 && q == 5) w.set(x, y + 1, z, m("table_wood")); if (p > 15 && p < 19 && (q == 4 || q == 6)) w.set(x, y + 1, z, seat("seat_wood", q == 4 ? S : N)); if (p == 17 && q == 9) w.set(x, y + 6, z, HUNG); if (p == 20 && q > 7 && q < 11) w.set(x, y + 1, z, q == 9 ? m("hut_oven") : m("oak_panel")); if (p == 9 && q == 11) w.chest(x, y + 1, z, N, h(seed, x, z, 7713)); } return; }
            int cx = fd(x, 74), cz = fd(z, 74), dx = fm(x, 74) - 37, dz = fm(z, 74) - 37; if (Math.hypot(a, b) > 90 && u(seed, cx, cz, 7714) < 0.5 && Math.abs(dx) < 4 && Math.abs(dz) < 3) {      // 半埋在沙裡的門
                int gy = g(seed, cx * 74 + 37, cz * 74 + 37); BlockState fr = v(ri(seed, cx, cz, 7715, 2) == 0 ? Blocks.DARK_OAK_PLANKS : Blocks.MANGROVE_PLANKS); w.fill(x, gy + 1, g + 6, z, AIR); w.fill(x, g - 2, gy, z, m("black_sand")); if (dz == 0 && Math.abs(dx) < 3) { int H = 6 - Math.abs(dx); w.fill(x, gy + 1, gy + H, z, fr); if (dx == 0) exit(w, x, gy + 1, z, new String[]{"dark_wood", "wooden", "white", "blue"}[ri(seed, cx, cz, 7716, 4)]); } else if (dz < 0 && k < 0.7) w.set(x, gy + 1 + (dz == -1 ? 1 : 0), z, m("black_sand")); return; }
            if (k > 0.9994) w.set(x, g + 1, z, v(Blocks.DEAD_BUSH));
        }
    }

    /** 無間地獄：沒有邊的紅樹林，水到小腿。蟬聲沒有來源，熱氣一直往你身上壓。 */
    static final class L613 extends Kit4 {
        static final int Y = F + 14;
        L613() { super("level_613"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, 13) * 13 + 1, Y + 1, z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            double c = nn(seed, x, z, 60, 7720), ch = Math.abs(nn(seed, x, z, 90, 7721) - 0.5), k = u(seed, x, z, 7722); boolean river = ch < 0.03; int bed = river ? Y - 2 - (int) ((0.03 - ch) * 130) : Y - 1; if (c > 0.68 && !river) bed = Y; w.fill(x, 1, bed - 4, z, STONE); w.fill(x, bed - 3, bed, z, MUD); if (bed < Y) w.fill(x, bed + 1, Y, z, WATER); if (bed == Y) w.set(x, Y, z, k < 0.5 ? v(Blocks.MUDDY_MANGROVE_ROOTS) : MUD); w.set(x, 0, z, BEDROCK);
            for (int i = -1; i <= 1; i++) for (int j = -1; j <= 1; j++) {
                int cx = fd(x, 13) + i, cz = fd(z, 13) + j; if (u(seed, cx, cz, 7723) > 0.86) continue; int tx = cx * 13 + 3 + ri(seed, cx, cz, 7724, 8), tz = cz * 13 + 3 + ri(seed, cx, cz, 7725, 8); if (Math.abs(nn(seed, tx, tz, 90, 7721) - 0.5) < 0.045) continue; double dx = x - tx, dz = z - tz, r = Math.hypot(dx, dz); int H = 12 + ri(seed, cx, cz, 7726, 14); if (r > 8.5) continue;
                if (r < (H > 20 ? 1.5 : 0.6)) { w.fill(x, Y + 5, Y + H, z, v(Blocks.MANGROVE_LOG)); }
                double an = Math.atan2(dz, dx) * 3.5 + u(seed, cx, cz, 7727) * 6; if (r < 6.4 && Math.cos(an) > 0.55 - 1.2 / (r + 0.6)) { int ry = Y + 6 - (int) (r * r * 0.16); w.fill(x, r > 4.6 ? Math.min(bed + 1, ry - 1) : ry - 1, ry, z, v(Blocks.MANGROVE_ROOTS)); }      // 拱起來的支柱根
                double cr = r + (nn(seed, x, z, 4, 7728) - 0.5) * 3; if (cr < 7.4) { int t = (int) (Math.sqrt(1 - cr * cr / 55) * 4); w.fill(x, Y + H - 1, Y + H + t, z, leaf(Blocks.MANGROVE_LEAVES)); if (cr > 4 && k < 0.12) w.fill(x, Y + H - 2 - (int) (k * 50), Y + H - 2, z, k < 0.06 ? v(Blocks.MANGROVE_ROOTS) : v(Blocks.HANGING_ROOTS)); }
            }
            if (k > 0.99993) w.chest(x, Y + 1, z, S, h(seed, x, z, 7729));
        }
    }

    /** 間歇泉之地：山谷、湖、瀑布、小木屋。正中央的山丘上有一塊讓人不敢靠近的石碑。 */
    static final class L614 extends Kit4 {
        static final int P = 1400, Y = F + 28;
        L614() { super("level_614"); }
        static double lake(int a, int b) { return Math.min(Math.hypot((a - 300) / 1.6, b - 60) - 70, Math.hypot(a + 340, (b + 220) / 1.4) - 60); }
        static int g(long s, int a, int b, int x, int z) {
            double r = Math.hypot(a, b), hill = Math.max(0, 1 - r / 90), l = lake(a, b), base = nn(s, x, z, 150, 7730) * 26 + nn(s, x, z, 40, 7731) * 6, mt = Math.min(1, Math.max(0, (r - 430) / 180)); double y = Y + base * Math.min(1, Math.max(0.15, (r - 70) / 140)) + Math.pow(hill, 1.4) * 46 + mt * nn(s, x, z, 100, 7732) * 90; if (l < 26) y = l < 0 ? Y - 2 - Math.min(14, -l * 0.3) : Math.min(y, Y + 1 + l * 0.7); if (field(a, b) < 0) y = Y + 2; return (int) y;
        }
        static double field(int a, int b) { return Math.hypot(a + 60, b - 260) - 80; }      // 間歇泉區
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 700, sz = fd(z, P) * P + 700 + 150; return at(sx, g(seed, 0, 150, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 700, b = fm(z, P) - 700, g = g(seed, a, b, x, z); double k = u(seed, x, z, 7733), r = Math.hypot(a, b), l = lake(a, b), fl = field(a, b); boolean forest = nn(seed, x, z, 170, 7734) > 0.5 && r > 170 || r > 430;
            terr(w, x, z, g, l < 3 ? GRAVEL : fl < 0 ? m("hot_spring_crust") : forest && k < 0.25 ? v(Blocks.PODZOL) : GRASS, fl < 0 ? v(Blocks.CALCITE) : DIRT); if (g < Y - 1) w.fill(x, g + 1, Y - 1, z, WATER);
            if (Math.abs(a) < 5 && Math.abs(b) < 4) { int ty = g(seed, 0, 0, x - a, z - b); w.fill(x, g + 1, ty, z, STONE); w.set(x, ty, z, BRICK); w.fill(x, ty + 1, ty + 12, z, AIR); if (Math.abs(b) < 1 && Math.abs(a) < 3) w.fill(x, ty + 1, ty + 7 - (Math.abs(a) == 2 ? 1 : 0), z, m("dread_tablet")); return; }
            if (fl < 0) {      // 間歇泉：有的正在噴，最高五十格
                int cx = fd(a, 24), cz = fd(b, 24), dx = fm(a, 24) - 12, dz = fm(b, 24) - 12; double d = Math.hypot(dx, dz), t = u(seed, cx, cz, 7735), R = 2 + t * 3; if (fl < -12 && d < R) { w.fill(x, g - 6, g, z, v(Blocks.LIGHT_BLUE_TERRACOTTA)); w.fill(x, g - 5, g, z, WATER); if (t > 0.45 && d < 1.6) { w.fill(x, g - 5, g + 10 + (int) (t * 40), z, m("geyser_steam")); } else if (t > 0.45 && d < 3.2) w.fill(x, g + 4 + (int) (t * 30), g + 8 + (int) (t * 42), z, k < 0.6 ? m("geyser_steam") : AIR); } else if (d < R + 1.5) w.set(x, g, z, v(Blocks.WHITE_TERRACOTTA)); else if (k > 0.985) w.set(x, g + 1, z, v(Blocks.DEAD_BUSH)); return; }
            // 瀑布：湖邊的懸崖
            int fa = a + 340, fb = b + 312; if (Math.abs(fa) < 34 && fb > -30 && fb < 8) { int top = Y + 40 - (int) (Math.pow(Math.abs(fa) / 34.0, 2) * 34); if (fb < 0) { w.fill(x, g, top, z, k < 0.4 ? v(Blocks.MOSSY_COBBLESTONE) : STONE); w.set(x, top, z, Math.abs(fa) < 4 ? WATER : GRASS); if (Math.abs(fa) >= 4 && k < 0.5) w.set(x, top + 1, z, v(Blocks.FERN)); } else if (fb < 2 && Math.abs(fa) < 5) w.fill(x, g + 1, top, z, WATER); return; }
            // 小木屋與涼亭
            int cx = fd(x, 175), cz = fd(z, 175), p = fm(x, 175) - 80, q = fm(z, 175) - 80; double t = u(seed, cx, cz, 7736); int ca = a - p + 6, cb = b - q + 5; if (r > 110 && lake(ca, cb) > 16 && field(ca, cb) > 24 && Math.hypot(ca, cb) < 600 && p >= -1 && q >= -1 && p < 15 && q < 13) { int y = g(seed, ca, cb, x - p + 6, z - q + 5); if (t < 0.55) { w.fill(x, y + 1, y + 14, z, AIR); if (cottage(w, x, z, p, q, 14, 11, y, 5, m("falu_red"), PLANK, v(Blocks.DARK_OAK_PLANKS), PANE)) { if (p == 2 && q == 2) w.set(x, y + 1, z, bed(Blocks.GREEN_BED, N, true)); if (p == 2 && q == 3) w.set(x, y + 1, z, bed(Blocks.GREEN_BED, N, false)); if (p == 11 && q == 2) w.set(x, y + 1, z, m("table_wood")); if (p == 11 && q == 2) w.set(x, y + 2, z, m("old_computer")); if (p == 11 && q == 3) w.set(x, y + 1, z, seat("seat_wood", N)); if (p == 7 && q == 5) w.set(x, y + 5, z, HUNG); if (p == 12 && q == 8) w.chest(x, y + 1, z, WEST, h(seed, x, z, 7737)); } return; } else if (t < 0.75) { int dx = p - 6, dz = q - 6; double d = Math.hypot(dx, dz); if (d < 6) { w.fill(x, y + 1, y + 12, z, AIR); w.fill(x, y - 4, y - 1, z, BRICK); w.set(x, y, z, BRICK); int rf = y + 9 - (int) (d * 0.8) + 1; w.set(x, rf, z, v(Blocks.DARK_OAK_PLANKS)); if (d > 4 && Math.abs(Math.abs(dx) - Math.abs(dz)) < 1) w.fill(x, y + 1, rf - 1, z, v(Blocks.STRIPPED_DARK_OAK_LOG)); if (d < 1) w.set(x, y + 1, z, m("table_wood")); } return; } }
            Outdoor2.Ground gg = (s, u) -> { int c = fm(s, P) - 700, e = fm(u, P) - 700; if (lake(c, e) < 10 || field(c, e) < 14 || Math.hypot(c, e) < 175 || Math.abs(fm(s, 175) - 86) < 12 && Math.abs(fm(u, 175) - 86) < 12 || Math.abs(c + 340) < 40 && e < -300 && e > -350) return -60; return nn(seed, s, u, 170, 7734) > 0.5 || Math.hypot(c, e) > 430 ? g(seed, c, e, s, u) : -60; }; boolean con = nn(seed, x, z, 240, 7738) > 0.5; if (r > 160 && Outdoor2.tree(w, x, z, g, 9, 16, 0.85, con ? Blocks.SPRUCE_LOG : Blocks.OAK_LOG, leaf(con ? Blocks.SPRUCE_LEAVES : Blocks.OAK_LEAVES), seed, 7739, gg)) return; if (g >= Y && l > 3 && k < 0.35) w.set(x, g + 1, z, k < 0.3 ? v(Blocks.SHORT_GRASS) : k < 0.32 ? v(Blocks.DANDELION) : v(Blocks.FERN));
        }
    }

    /** 未命名：往上盤的方形走廊。每一扇門都是噴上去的，越靠近中心越不像地方。 */
    static final class L621 extends Kit4 {
        static final int P = 440, PT = 14, R0 = 196;
        L621() { super("level_621"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 220 - 5, F + 1, fd(z, P) * P + 220 - R0 + 3); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 220, b = fm(z, P) - 220, mx = Math.max(Math.abs(a), Math.abs(b)), d = R0 - mx, n = fd(d, PT), v = fm(d, PT); double k = u(seed, x, z, 7740), bad = Math.max(0, n / 13.0); int y = F + Math.min(n, 13) * 4; w.fill(x, 1, F + 90, z, m("sage_plaster")); if (d < 0) return; boolean top = b < 0 && -b >= Math.abs(a);
            if (mx < 14) {      // 中心：門、開關、天花板全部攪在一起
                w.fill(x, F, F + 88, z, AIR); w.fill(x, F, F + 2, z, m("glitch_noise")); int py = F + 52; for (int i = 0; i < 9; i++) if (u(seed, fd(a, 4) + i * 31, fd(b, 4), 7741) < 0.22) w.fill(x, py - 40 + i * 9, py - 40 + i * 9 + (int) (k * 4), z, i % 3 == 0 ? m("office_checker") : i % 3 == 1 ? m("painted_door_lo") : m("hollow_man")); return; }
            boolean corr = v < 7; int fy = y; boolean open = corr;
            if (top && Math.abs(a) < 9) {      // 接縫：這一圈到底之後，往裡面轉一格
                if (corr && a == 0) open = false; if (v == 7) open = a >= 2 && a <= 6; else if (v >= 8 && v <= 12) { open = Math.abs(a) <= 7; fy = y + Math.min(4, Math.max(0, 3 - a)); } else if (v == 13) { open = a <= -2 && a >= -6; fy = y + 4; }
            }
            if (!open) { if (corr || v == 7 || v == 13) wallArt(w, x, z, a, b, v == 13 ? y + 4 : y, k, bad, seed); return; }
            boolean gone = k < (bad - 0.55) * 0.7 && !(top && Math.abs(a) < 9); w.set(x, fy, z, gone ? AIR : bad > 0.7 && k > 0.9 ? m("glitch_noise") : m("office_checker")); if (gone) w.fill(x, F + 1, fy, z, AIR); w.fill(x, fy + 1, fy + 5 + (bad > 0.5 ? (int) (nn(seed, x, z, 9, 7742) * 5 * bad) : 0), z, AIR); int cy = fy + 6 + (bad > 0.5 ? (int) (nn(seed, x, z, 9, 7742) * 5 * bad) : 0); int o = Math.abs(a) > Math.abs(b) ? b : a; w.set(x, cy, z, v == 3 && fm(o, 8) == 4 && k > bad * 0.6 ? LAMP : m("ceiling_tile")); if (top && a == 1 && v == 3) { }
            if (n == 0 && top && a == -1 && v == 3) exit(w, x, fy + 1, z, "wooden"); if (n > 9 && k > 0.985) w.set(x, fy + 1, z, m("paint_bucket")); if (n == 6 && a == R0 - n * PT - 3 && b == 3) w.chest(x, fy + 1, z, N, h(seed, x, z, 7743));
        }

        private void wallArt(Writer w, int x, int z, int a, int b, int y, double k, double bad, long seed) {
            int o = Math.abs(a) > Math.abs(b) ? b : a, c = fm(o, 15); if (c == 7) { w.set(x, y + 1, z, m("painted_door_lo")); w.set(x, y + 2, z, m("painted_door_hi")); if (bad > 0.4 && u(seed, fd(o, 15), y, 7744) < bad) w.set(x, y + 3, z, m("painted_door_hi")); } else if (c == 11 && u(seed, fd(o, 15), a - o + b, 7745) < 0.1 + bad * 0.6) w.set(x, y + 2, z, m("hollow_man")); else if (c == 12 && u(seed, fd(o, 15), y, 7746) < 0.2) w.set(x, y + 2, z, v(Blocks.LIGHT_GRAY_CONCRETE)); w.set(x, y, z, m("teal_plaster"));
        }
    }

    /** 父親之眼：五十格高的牆圍著雪原，中央一座塔，塔頂的機械眼一直在轉。 */
    static final class L626 extends Kit4 {
        static final int P = 1000, Y = F + 14, R = 230;
        L626() { super("level_626"); }
        static int g(long s, int x, int z, double r) { return r > R + 16 ? Y - 2 - (int) Math.min(34, (r - R - 16) * 0.5) : Y + (int) (nn(s, x, z, 44, 7750) * 7 * Math.min(1, Math.max(0, (r - 30) / 40))); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 500 + 60, sz = fd(z, P) * P + 500 + 120; return at(sx, g(seed, sx, sz, 134) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 500, b = fm(z, P) - 500; double r = Math.hypot(a, b), k = u(seed, x, z, 7751), an = Math.atan2(b, a); int g = g(seed, x, z, r); terr(w, x, z, g, g < Y - 1 ? m("black_sand") : v(Blocks.SNOW_BLOCK), g < Y - 1 ? m("black_sand") : DIRT);
            if (r > R && r < R + 10) {      // 圍牆，東南邊有一個圓洞
                double s = (an - 0.785) * r; w.fill(x, g - 6, Y + 50, z, m("wall_of_father")); if (r < R + 1 || r > R + 9) w.set(x, Y + 51, z, m("wall_of_father")); double hh = 6.5 * 6.5 - s * s; if (hh > 0) { int o = (int) Math.sqrt(hh); w.fill(x, Y + 7 - o, Y + 7 + o, z, AIR); if (Y + 7 - o > g) w.fill(x, g, Y + 6 - o, z, m("wall_of_father")); } return; }
            if (g < Y - 1) { w.fill(x, g + 1, Y - 1, z, WATER); return; }
            double hex = Math.max(Math.abs(a), Math.max(Math.abs(a * 0.5 + b * 0.866), Math.abs(a * 0.5 - b * 0.866)));
            if (hex < 17) {      // 六角塔：外牆刻出一條往上繞的樓梯
                int top = Y + 70; double t = (an + Math.PI) / (2 * Math.PI) * 36; if (hex < 12) { w.fill(x, Y, top, z, m("wall_of_father")); if (hex > 10.8 && fm((int) (t * 2), 12) == 0) w.fill(x, Y + 1, top - 2, z, m("father_ring")); } else { w.fill(x, g + 1, top + 2, z, AIR); for (int turn = 0; turn < 3; turn++) { int sy = Y + (int) t + turn * 36; if (sy < top) { w.fill(x, sy - 1, sy, z, m("wall_of_father")); if (hex > 16) w.set(x, sy + 1, z, v(Blocks.IRON_BARS)); } else if (sy - top < 2) w.set(x, top, z, m("wall_of_father")); } if (hex < 16.9) w.set(x, top, z, (an + Math.PI) / (2 * Math.PI) * 36 + 36 > 66 && (an + Math.PI) / (2 * Math.PI) * 36 + 36 < 70 ? AIR : m("wall_of_father")); if (hex > 16) w.set(x, top + 1, z, v(Blocks.IRON_BARS)); }
                if (Math.abs(a) < 2 && b == 8) { w.set(x, top + 1, z, m("name_machine")); w.set(x, top + 2, z, a == 0 ? m("name_machine") : AIR); } if (r < 9 && b < 7) { int c = top + 16, u = (int) Math.sqrt(81 - r * r); w.fill(x, c - u, c + u, z, r < 1.5 ? m("father_iris") : m("steel_letter")); } if (a == 0 && Math.abs(b) < 3) { }
            }
            // 四道黑環圍著眼睛
            int c = Y + 86; for (int i = 0; i < 4; i++) { double ti = i * 0.785, nx = Math.cos(ti), nz = Math.sin(ti), dd = a * nx + b * nz, e = -a * nz + b * nx; if (Math.abs(dd) < 0.8 && Math.abs(e) < 20) { double rr = 17 - (i & 1) * 3; if (Math.abs(e) <= rr) { int v = (int) Math.round(Math.sqrt(rr * rr - e * e)); int th = 1 + (int) Math.min(6, Math.abs(e) / Math.max(1, v)); w.fill(x, c + v - th, c + v, z, m("father_ring")); w.fill(x, c - v, c - v + th, z, m("father_ring")); } } }
            double s = a * Math.cos(-2.2) + b * Math.sin(-2.2), t = -a * Math.sin(-2.2) + b * Math.cos(-2.2); if (s > 8 && s < R && Math.abs(t) < 2.2) { int by = c - (int) ((s - 8) / (R - 8) * (c - Y)); w.fill(x, Math.max(g + 1, by - 2), by + 2, z, m("grey_ray")); if (by - 2 <= g + 2) w.set(x, g, z, m("soot")); }      // 灰色光束
            if (r > 24 && k < 0.004) w.set(x, g + 1, z, k < 0.002 ? v(Blocks.DEAD_BUSH) : m("frost_shrub")); if (r > 24 && k > 0.99995) w.chest(x, g + 1, z, S, h(seed, x, z, 7752));
        }
    }

    /** 島嶼：長春花色的沙、巨大的月亮。最小的那座島上只有一棵棕櫚樹。 */
    static final class L628 extends Kit4 {
        static final int P = 720, Y = F + 26;
        L628() { super("level_628"); }
        static double land(long s, int a, int b, int x, int z) { return Math.max(Math.abs(a), Math.abs(b)) - 215 + (nn(s, x, z, 60, 7760) - 0.5) * 90; }
        static int g(long s, int a, int b, int x, int z) { double r = Math.hypot(a, b * 1.2), l = land(s, a, b, x, z); if (r < 40) return r < 11 ? Y + 1 + (int) ((11 - r) * 0.35) : Y - (int) Math.min(16, (r - 11) * 0.55); if (l > -30) return Y - 15 + (int) Math.min(16, (l + 30) * 0.5) + (l > 4 ? (int) (Math.min(1, (l - 4) / 40) * nn(s, x, z, 60, 7761) * 26) : 0); return Y - 16 - (int) (nn(s, x, z, 50, 7762) * 14); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 360, sz = fd(z, P) * P + 364; return at(sx, g(seed, 0, 4, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 360, b = fm(z, P) - 360, g = g(seed, a, b, x, z); double k = u(seed, x, z, 7763), l = land(seed, a, b, x, z), n = nn(seed, x, z, 14, 7764); terr(w, x, z, g, k < 0.03 ? m("violet_sand") : m("periwinkle_sand"), m("periwinkle_sand"));
            int px = a + 2, pz = b + 1; if (Math.abs(px) < 6 && Math.abs(pz) < 6) { int y = Y + 4, d = Math.max(Math.abs(px), Math.abs(pz)); if (d == 0) { w.fill(x, g + 1, y + 9, z, v(Blocks.JUNGLE_LOG)); w.set(x, y + 10, z, leaf(Blocks.JUNGLE_LEAVES)); } else if (px == 0 || pz == 0 || Math.abs(px) == Math.abs(pz)) w.fill(x, y + 9 - d * d / 7, y + 10 - d * d / 7, z, leaf(Blocks.JUNGLE_LEAVES)); if (d == 1 && px == 1 && pz == 0) w.set(x, y + 8, z, m("coconut")); }
            if (g < Y) {      // 冷色的珊瑚
                w.fill(x, g + 1, Y, z, WATER); if (g < Y - 5 && n > 0.62) { Block c = new Block[]{Blocks.TUBE_CORAL_BLOCK, Blocks.BUBBLE_CORAL_BLOCK, Blocks.BRAIN_CORAL_BLOCK}[ri(seed, fd(x, 9), fd(z, 9), 7765, 3)]; w.fill(x, g + 1, Math.min(Y - 3, g + 1 + (int) ((n - 0.62) * 34)), z, k < 0.15 ? v(Blocks.PRISMARINE) : v(c)); } else if (k < 0.004) w.set(x, g + 1, z, SEA);
                int sx = a - 60, sz = b - 24; if (Math.abs(sz) < 5 && Math.abs(sx) < 13) { int hw = Math.abs(sx) > 8 ? 4 - (Math.abs(sx) - 8) : 4; if (Math.abs(sz) <= hw) { boolean e = Math.abs(sz) == hw || Math.abs(sx) == 12; w.fill(x, Y - 1, Y + 1, z, PLANK); w.fill(x, Y + 1, Y + 30, z, AIR); w.set(x, Y + 1, z, m("ferry_deck")); if (e) w.set(x, Y + 2, z, v(Blocks.DARK_OAK_PLANKS)); if (sz == 0 && (sx == -3 || sx == 6)) w.fill(x, Y + 2, Y + 24, z, v(Blocks.STRIPPED_SPRUCE_LOG)); if (sx == -8 && sz == 1) w.chest(x, Y + 2, z, EAST, h(seed, x, z, 7766)); } } if ((sx == -3 || sx == 6) && Math.abs(sz) < 8) w.fill(x, Y + 9, Y + 21, z, sz == 0 ? v(Blocks.STRIPPED_SPRUCE_LOG) : v(Blocks.WHITE_WOOL)); return; }
            if (l > 14) { int cx = fd(x, 21), cz = fd(z, 21), tx = 5 + ri(seed, cx, cz, 7767, 11), tz = 5 + ri(seed, cx, cz, 7768, 11), dx = fm(x, 21) - tx, dz = fm(z, 21) - tz; if (u(seed, cx, cz, 7769) < 0.4) { int H = 5 + ri(seed, cx, cz, 7770, 7), gy = g(seed, a - dx, b - dz, x - dx, z - dz); if (dx == 0 && dz == 0) w.fill(x, g + 1, gy + H, z, v(Blocks.CACTUS)); else if (dz == 0 && Math.abs(dx) < 3) { if (Math.abs(dx) == 2) w.fill(x, gy + 3, gy + H - 1, z, v(Blocks.GREEN_TERRACOTTA)); else w.set(x, gy + 3, z, v(Blocks.GREEN_TERRACOTTA)); } if (dx == 0 && dz == 0) w.fill(x, g + 1, gy + H, z, v(Blocks.GREEN_TERRACOTTA)); } double c = Math.abs(nn(seed, x, z, 80, 7771) - 0.5); if (c < 0.02 && g > Y + 8) w.fill(x, Y + 2, Y + 7, z, AIR); }      // 樹狀仙人掌、洞
        }
    }

    /** 黑光群島：藍得發黑的天空裡漂著三十六座島。石英苑、墓碑、藍寶石塔。 */
    static final class L635 extends Kit4 {
        static final int C = 104, Y = 118;
        L635() { super("level_635"); }
        static int type(long s, int i, int j) { double t = u(s, i, j, 7780); return fm(i, 6) == 3 && fm(j, 6) == 3 ? 0 : t < 0.34 ? 1 : t < 0.62 ? 2 : t < 0.9 ? 3 : 4; }
        @Override public BlockPos spawn(int x, int z, long seed) { int i = fd(x, C * 6) * 6 + 3, j = fd(z, C * 6) * 6 + 3; return at(i * C + 52, y(seed, i, j) + 1, j * C + 52 + 24); }
        static int y(long s, int i, int j) { return fm(i, 6) == 3 && fm(j, 6) == 3 ? Y : Y + ri(s, i, j, 7781, 21) - 10; }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, C), j = fd(z, C), a = fm(x, C) - 52, b = fm(z, C) - 52, ty = type(seed, i, j); double k = u(seed, x, z, 7782);
            bridge(w, x, z, i, j, a, b, seed, k); if (ty == 4) return; int y = y(seed, i, j); double R = 28 + u(seed, i, j, 7783) * 12, r = Math.hypot(a, b) + (nn(seed, x, z, 15, 7784) - 0.5) * 16;
            if (r < R) {
                double e = R - r; int bot = y - 3 - (int) (Math.pow(e / R, 0.7) * 40 + nn(seed, x, z, 7, 7785) * 8), g = y + (Math.hypot(a, b) < 16 ? 0 : (int) (nn(seed, x, z, 20, 7786) * 4 * Math.min(1, e / 8))); w.fill(x, bot, g - 3, z, k < 0.1 ? m("noct_quartz") : v(Blocks.DEEPSLATE)); w.fill(x, g - 2, g - 1, z, DIRT); w.set(x, g, z, m("noct_soil"));
                if (ty == 0) sapphire(w, x, z, a, b, y, k, seed);
                else if (ty == 1) {      // 石英苑：柱子、雕像
                    if (Math.max(Math.abs(a), Math.abs(b)) < 15) { w.set(x, y, z, fm(a + b, 2) == 0 ? QUARTZ : m("noct_quartz")); int p = fm(a, 7), q = fm(b, 7); boolean edge = Math.max(Math.abs(a), Math.abs(b)) > 12; if (p == 0 && q == 0 && edge) { w.fill(x, y + 1, y + 11, z, v(Blocks.QUARTZ_PILLAR)); } if (edge && Math.max(Math.abs(a), Math.abs(b)) == 14 && k < 0.75) w.fill(x, y + 12, y + 13, z, m("noct_quartz")); int cx = fd(a + 3, 7), cz = fd(b + 3, 7); if (p == 0 && q == 0 && !edge && u(seed, i * 9 + cx, j * 9 + cz, 7787) < 0.8) { w.set(x, y + 1, z, v(Blocks.CHISELED_QUARTZ_BLOCK)); int h = 2 + ri(seed, i * 9 + cx, j * 9 + cz, 7788, 3); w.fill(x, y + 2, y + 1 + h, z, m("noct_quartz")); w.set(x, y + 2 + h, z, v(Blocks.QUARTZ_SLAB)); } if (a == 4 && b == -4 && u(seed, i, j, 7789) < 0.5) w.chest(x, y + 1, z, S, h(seed, x, z, 7790)); if (a == -5 && b == 9 && u(seed, i, j, 7791) < 0.4) w.set(x, y + 1, z, m("dead_camera")); } }
                else if (ty == 2) {      // 悲曜：沒有字的墓碑、會噴白光的間歇泉
                    if (fm(a, 6) == 2 && fm(b, 8) == 3 && k < 0.8) { w.fill(x, g + 1, g + 1 + (int) (k * 2), z, k < 0.4 ? v(Blocks.STONE_BRICK_WALL) : m("blank_epitaph")); } double d = Math.hypot(a - 6, b + 9); if (d < 2.4) { w.set(x, g, z, m("grief_vent")); if (d < 1.3) w.fill(x, g + 1, g + 16 + (int) (k * 12), z, m("light_beam")); } }
                else { Outdoor2.Ground gg = (s, t) -> { int c = fm(s, C) - 52, d = fm(t, C) - 52; return fd(s, C) != i || fd(t, C) != j || Math.hypot(c, d) > 20 ? -60 : y; }; Outdoor2.tree(w, x, z, g, 11, 9, 0.6, Blocks.WARPED_STEM, v(Blocks.WARPED_WART_BLOCK), seed, 7792, gg); if (k > 0.97) w.set(x, g + 1, z, m("dream_bloom")); }
            }
            // 島邊漂著油畫
            for (int n = 0; n < 2; n++) if (u(seed, i * 3 + n, j, 7793) < 0.7) { int pa = (int) (Math.cos(n * 3 + i) * (R + 5)), pb = (int) (Math.sin(n * 3 + i) * (R + 5)); if (b == pb && Math.abs(a - pa) < 3) w.fill(x, y + 1, y + 4, z, Math.abs(a - pa) == 2 ? v(Blocks.GOLD_BLOCK) : m("isle_painting")); if (b == pb && Math.abs(a - pa) < 3) { w.set(x, y, z, v(Blocks.GOLD_BLOCK)); w.set(x, y + 5, z, v(Blocks.GOLD_BLOCK)); } if (Math.abs(a - pa) < 2 && b < pb + 9 && b > pb) w.set(x, y, z, m("noct_quartz")); }
        }

        /** 大理石柱倒下來變成的橋。 */
        private void bridge(Writer w, int x, int z, int i, int j, int a, int b, long seed, double k) {
            for (int ax = 0; ax < 2; ax++) { int t = ax == 0 ? a : b, o = ax == 0 ? b : a; if (Math.abs(o) > 2) continue; int ni = i + (ax == 0 ? t < 0 ? -1 : 0 : 0), nj = j + (ax == 1 ? t < 0 ? -1 : 0 : 0); int y0 = y(seed, ni, nj), y1 = y(seed, ni + (ax == 0 ? 1 : 0), nj + ax); int pos = t < 0 ? t + 104 : t; if (pos < 20 || pos > 84) { w.set(x, pos < 52 ? y0 : y1, z, v(Blocks.QUARTZ_BRICKS)); continue; } double f = (pos - 20) / 64.0; int yy = (int) Math.round(y0 + (y1 - y0) * f); if (u(seed, x, z, 7794) < 0.06) continue; w.set(x, yy, z, v(Blocks.QUARTZ_BRICKS)); if (Math.abs(o) == 2 && fm(pos, 8) == 0) w.fill(x, yy + 1, yy + 3, z, v(Blocks.QUARTZ_PILLAR)); if (Math.abs(o) < 2) w.set(x, yy - 1, z, m("noct_quartz")); }
        }

        private void sapphire(Writer w, int x, int z, int a, int b, int y, double k, long seed) {
            double r = Math.hypot(a, b); int H = 88; if (r > 11) return; double R = 10 - 0; boolean door = b > 8 && Math.abs(a) < 2; for (int f = 0; f < 8; f++) { int fy = y + f * 11; double rr = R - f * 0.7; if (r < rr) { double an = (Math.atan2(b, a) + Math.PI) / (2 * Math.PI) * 11; boolean st = r > rr - 4 && r < rr - 1.2; if (r > rr - 1.2) w.fill(x, fy + 1, fy + 11, z, fm((int) (Math.atan2(b, a) * 6), 3) == 0 ? v(Blocks.BLUE_STAINED_GLASS) : m("sapphire_block")); else { w.set(x, fy, z, f > 0 && st && an > 6.5 ? AIR : m("noct_quartz")); w.fill(x, fy + 1, fy + 10, z, AIR); if (f < 7 && st) { w.set(x, fy + 1 + (int) an, z, m("sapphire_block")); } if (r < 1 && f == 7) w.chest(x, fy + 1, z, S, h(seed, x, z, 7795)); } } } if (door) w.fill(x, y + 1, y + 4, z, AIR); if (r < 5) w.fill(x, y + H + 1, y + H + 1 + (int) ((5 - r) * 5), z, m("sapphire_block"));
        }
    }

    /** 療方：霧上面的屋頂、冷雨、掛著衣服的灰磚浴室。往屋裡走，走到的還是外面。 */
    static final class L638 extends Kit4 {
        static final int P = 74, Y = 104;
        L638() { super("level_638"); }
        static int y(long s, int i, int j) { return Y + ri(s, i, j, 7800, 5) * 3; }
        @Override public BlockPos spawn(int x, int z, long seed) { int i = fd(x, P), j = fd(z, P); return at(i * P + 26, y(seed, i, j) + 1, j * P + 40); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, P), j = fd(z, P), a = fm(x, P), b = fm(z, P), y = y(seed, i, j); double k = u(seed, x, z, 7801); int W = 52;
            if (a < W && b < W) {
                boolean e = a == 0 || b == 0 || a == W - 1 || b == W - 1; w.fill(x, 1, y - 1, z, e ? fm(a + b, 9) == 4 ? m("dead_light") : m("wet_tile") : m("damp_concrete")); if (e) for (int f = 6; f < y - 4; f += 7) if (fm(a + b, 6) > 2) w.fill(x, f, f + 2, z, v(Blocks.GRAY_STAINED_GLASS)); w.set(x, y, z, k < 0.08 ? m("wet_concrete") : m("damp_concrete")); if (e) { if (!(a == W - 1 && Math.abs(b - 26) < 3) && !(b == W - 1 && Math.abs(a - 26) < 3) && !(a == 0 && Math.abs(b - 26) < 3) && !(b == 0 && Math.abs(a - 26) < 3)) w.set(x, y + 1, z, m("wet_tile")); return; }
                int p = a - 6, q = b - 6; if (p >= 0 && q >= 0 && p < 13 && q < 11) { wash(w, x, z, p, q, y, k, seed); return; }
                int c = a - 32, d = b - 8; if (c >= 0 && d >= 0 && c < 12 && d < 9) { boolean ee = c == 0 || d == 0 || c == 11 || d == 8; w.fill(x, y + 1, y + 6, z, ee ? m("corrugated_rust") : AIR); w.set(x, y + 7, z, m("corrugated_rust")); if (ee && fm(c + d, 3) == 0) w.fill(x, y + 2, y + 4, z, v(Blocks.IRON_BARS)); return; }      // 空調機房
                if (Math.hypot(a - 40, b - 40) < 5) { double r = Math.hypot(a - 40, b - 40); if (r > 3.6) w.fill(x, y + 4, y + 10, z, v(Blocks.SPRUCE_PLANKS)); else w.fill(x, y + 4, y + 4, z, PLANK); if (Math.abs(a - 40) == 3 && Math.abs(b - 40) == 3) w.fill(x, y + 1, y + 3, z, m("oily_steel")); w.set(x, y + 10, z, PLANK); return; }      // 水塔
                if (b == 30 && a > 8 && a < 24) { if (a == 9 || a == 23) w.fill(x, y + 1, y + 4, z, IRON); else { w.set(x, y + 4, z, CHAIN.setValue(net.minecraft.world.level.block.ChainBlock.AXIS, Direction.Axis.X)); if (k < 0.55) w.set(x, y + 3, z, m("clothes_" + ri(seed, x, z, 7802, 4))); } } if (k > 0.996) w.set(x, y + 1, z, m("vent_grate")); if (a == 46 && b == 6 && u(seed, i, j, 7803) < 0.4) w.chest(x, y + 1, z, S, h(seed, x, z, 7804)); return;
            }
            // 橫在霧上的橋
            boolean bx = a >= W && Math.abs(b - 26) < 3, bz = b >= W && Math.abs(a - 26) < 3; if (!bx && !bz) { w.set(x, 1, z, m("damp_concrete")); return; } int o = bx ? a - W : b - W, y2 = y(seed, i + (bx ? 1 : 0), j + (bz ? 1 : 0)), yy = y + (y2 - y) * o / 21, side = Math.abs(bx ? b - 26 : a - 26); w.set(x, yy, z, side == 2 ? m("oily_steel") : m("metal_grating")); if (side == 2) { w.set(x, yy + 1, z, v(Blocks.IRON_BARS)); if (fm(o, 5) == 2) w.fill(x, yy - 3, yy - 1, z, m("oily_steel")); } if (side < 2 && k < 0.04) w.set(x, yy - 1, z, m("pallet_boxes"));
        }

        private void wash(Writer w, int x, int z, int p, int q, int y, double k, long seed) {
            boolean e = p == 0 || q == 0 || p == 12 || q == 10; w.set(x, y, z, m("wet_tile")); w.fill(x, y + 1, y + 5, z, e ? m("wet_tile") : AIR); w.set(x, y + 6, z, m("damp_concrete")); if (e) { if (q == 10 && (p == 6 || p == 7)) w.fill(x, y + 1, y + 3, z, AIR); if (q == 0 && p == 5) w.set(x, y + 3, z, m("beach_photo")); return; } if (q == 3 && p < 9) { w.set(x, y + 5, z, CHAIN.setValue(net.minecraft.world.level.block.ChainBlock.AXIS, Direction.Axis.X)); if (k < 0.8) w.set(x, y + 4, z, m("clothes_" + ri(seed, x, z, 7805, 4))); if (k < 0.3) w.set(x, y + 3, z, m("clothes_" + ri(seed, x, z, 7806, 4))); } if (p == 11 && q == 2) w.set(x, y + 1, z, v(Blocks.WATER_CAULDRON).setValue(net.minecraft.world.level.block.LayeredCauldronBlock.LEVEL, 3)); if (p == 11 && q == 5) w.set(x, y + 1, z, v(Blocks.CAULDRON)); if (p == 6 && q == 6) w.set(x, y + 5, z, m("dim_bulb")); if (p == 1 && q > 6) w.set(x, y + 1, z, v(Blocks.CYAN_WOOL));
        }
    }

    /** 試圖觸及到你：一塊橢圓形的地，正中央一座建築。沒有人在這裡放過花。 */
    static final class L644 extends Kit4 {
        static final int P = 520, Y = F + 40;
        L644() { super("level_644"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 260, Y + 1, fd(z, P) * P + 260 + 62); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 260, b = fm(z, P) - 260; double r = Math.hypot(a / 1.55, b) + (nn(seed, x, z, 18, 7810) - 0.5) * 9, k = u(seed, x, z, 7811); if (r > 78) return; int g = Y + (Math.hypot(a, b) < 34 || Math.abs(a) < 5 ? 0 : (int) ((nn(seed, x, z, 26, 7812) - 0.35) * 14)); int bot = Y - 4 - (int) (Math.sqrt(78 - r) * 5); w.fill(x, bot, g - 1, z, k < 0.4 ? DIRT : STONE); w.set(x, g, z, r > 72 || nn(seed, x, z, 9, 7813) > 0.62 ? COARSE : GRASS);
            int p = Math.abs(a), q = Math.abs(b); if (p < 19 && q < 15) {      // 沒有窗的建築，裡面只有一格土
                w.set(x, Y, z, m("limestone")); boolean e = p == 18 || q == 14; int top = Y + 16 + Math.max(0, (int) (6 - p * 0.33)); w.fill(x, Y + 1, top, z, AIR); w.set(x, top, z, m("bleached_concrete")); if (e) { w.fill(x, Y + 1, top, z, m("bleached_concrete")); if (b == 14 && p < 2) w.fill(x, Y + 1, Y + 6, z, AIR); return; } if (p == 12 && fm(b, 6) == 0) w.fill(x, Y + 1, top - 1, z, v(Blocks.QUARTZ_PILLAR)); if (p < 2 && b > -4 && b < 1) { w.set(x, Y, z, COARSE); w.set(x, Y + 1, z, half(Blocks.MUD_BRICK_SLAB, false)); } if (a == 0 && b == -5) w.fill(x, Y + 1, Y + 2, z, m("blank_epitaph")); if (a == 3 && b == -5) w.set(x, Y + 1, z, v(Blocks.FLOWER_POT)); if (a == 0 && b == -2) w.set(x, top - 1, z, glow(9)); return; }
            if (p < 3 && b > 14) { w.set(x, g, z, GRAVEL); return; } if (k < 0.25) w.set(x, g + 1, z, v(Blocks.SHORT_GRASS)); if (Math.hypot(a + 60, b - 20) < 1) w.fill(x, g + 1, g + 9, z, v(Blocks.DARK_OAK_LOG)); if (a > -64 && a < -56 && b == 20 && a != -60) w.set(x, Y + 6 + Math.abs(a + 60) / 2, z, v(Blocks.DARK_OAK_FENCE));
        }
    }

    /** 面具之城傳說：陰天的沙漠裡剪下來一小塊郊區。每隔幾天，天上會掉一個戴面具的人。 */
    static final class L648 extends Kit4 {
        static final int P = 820, Y = F + 22;
        L648() { super("level_648"); }
        static int g(long s, int a, int b, int x, int z) { double f = Math.min(1, Math.max(0, (Math.max(Math.abs(a), Math.abs(b)) - 92) / 60.0)); return Y + (int) (f * (nn(s, x, z, 90, 7820) * 16)); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 410, sz = fd(z, P) * P + 410 + 130; return at(sx, g(seed, 0, 130, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 410, b = fm(z, P) - 410, g = g(seed, a, b, x, z); double k = u(seed, x, z, 7821); boolean town = Math.abs(a) < 84 && Math.abs(b) < 70; terr(w, x, z, g, town ? GRASS : v(Blocks.SAND), town ? DIRT : v(Blocks.SANDSTONE));
            if (town) {
                int p = fm(a + 84, 28), q = fm(b + 70, 35); if (Math.abs(a) < 4 || Math.abs(b) < 4 || fm(b + 70, 70) > 65) { boolean mid = Math.abs(b) < 4 ? b == 0 : a == 0; w.set(x, Y, z, mid && fm(a + b, 7) < 4 ? v(Blocks.YELLOW_CONCRETE) : m("asphalt")); if (k < 0.0006) w.set(x, Y + 1, z, m("fallen_worker")); return; } if (Math.abs(a) < 6 || Math.abs(b) < 6) { w.set(x, Y, z, m("sidewalk")); if (fm(a + b, 40) == 11) { w.fill(x, Y + 1, Y + 6, z, IRON); w.set(x, Y + 7, z, SEA); } return; }
                int i = fd(a + 84, 28), j = fd(b + 70, 35), hx = p - 7, hz = b < 0 ? q - 10 : 27 - q; if (hx >= -1 && hz >= -1 && hx <= 15 && hz <= 13) { if (cottage(w, x, z, hx, hz, 15, 13, Y, 5, dye(seed, i, j, 7822, Blocks.WHITE_TERRACOTTA, Blocks.YELLOW_TERRACOTTA, Blocks.LIGHT_BLUE_TERRACOTTA, Blocks.LIGHT_GRAY_CONCRETE), v(Blocks.OAK_PLANKS), v(Blocks.DEEPSLATE_TILES), PANE)) { if (hx == 7 && hz == 6) w.set(x, Y + 5, z, BULB); if (hx == 2 && hz == 2) w.set(x, Y + 1, z, bed(Blocks.WHITE_BED, N, true)); if (hx == 2 && hz == 3) w.set(x, Y + 1, z, bed(Blocks.WHITE_BED, N, false)); if (hx == 12 && hz == 2) w.fill(x, Y + 1, Y + 2, z, m("fridge_photos")); if (hx == 11 && hz == 2) w.chest(x, Y + 1, z, S, h(seed, x, z, 7823)); if (hx == 11 && hz == 8) w.set(x, Y + 1, z, m("table_wood")); if (hx == 11 && hz == 9) w.set(x, Y + 1, z, seat("seat_wood", N)); if (hx == 5 && hz == 1 && u(seed, i, j, 7824) < 0.3) w.set(x, Y + 3, z, m("mask_wall")); } return; } if (hx == 7 && hz > 12) w.set(x, Y, z, GRAVEL); else if (k < 0.1) w.set(x, Y + 1, z, v(Blocks.SHORT_GRASS)); return;
            }
            int cx = fd(x, 60), cz = fd(z, 60), dx = fm(x, 60) - 30, dz = fm(z, 60) - 30; double t = u(seed, cx, cz, 7825); int gy = g(seed, a - dx, b - dz, x - dx, z - dz); if (Math.max(Math.abs(a - dx), Math.abs(b - dz)) > 110) {
                if (t < 0.3) { double r = Math.hypot(dx, dz); if (r < 0.5) w.fill(x, g + 1, gy + 9, z, v(Blocks.DARK_OAK_LOG)); else if (r < 6 && (Math.abs(dx) == Math.abs(dz) || dx == 0 || dz == 0) && k < 0.8) { w.set(x, gy + 7 + (int) (r * 0.6), z, v(Blocks.DARK_OAK_FENCE)); if (k < 0.3) w.set(x, gy + 8 + (int) (r * 0.6), z, leaf(Blocks.OAK_LEAVES)); } }      // 孤零零的樹
                else if (t < 0.42) { double r = Math.hypot(dx, dz); if (r < 1.2) { w.fill(x, g - 7, g, z, m("person_hole")); w.set(x, g - 8, z, m("pure_wall")); } else if (r < 2.4) w.set(x, g, z, v(Blocks.RED_SAND)); }
                else if (t < 0.6 && dx == 0 && dz == 0) w.set(x, g + 1, z, m("fallen_worker")); else if (t > 0.9 && Math.abs(dx) < 12 && Math.abs(dz) < 9 && fm(dx, 5) == 0 && fm(dz, 5) == 0) w.fill(x, g, g + 1, z, k < 0.5 ? v(Blocks.OAK_FENCE) : COARSE); }      // 居民挖的墳
        }
    }

    private SixHundreds2() {}
}
