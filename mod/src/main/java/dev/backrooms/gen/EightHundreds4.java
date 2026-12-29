package dev.backrooms.gen;

import static dev.backrooms.gen.G.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** Level 859–900。 */
final class EightHundreds4 {
    /** 獵犬湯姆：每層樓是一間漢堡店，窗外是另一個國家。只有一部電梯把它們串起來。 */
    static final class L859 extends Kit4 {
        static final int P = 150, FH = 46, N0 = 5, B0 = 8;
        L859() { super("level_859"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 75, B0 + 2 * FH + 1, fd(z, P) * P + 79); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, P), j = fd(z, P), a = fm(x, P) - 75, b = fm(z, P) - 75, m = Math.max(Math.abs(a), Math.abs(b)), l1 = Math.abs(a) + Math.abs(b); double k = u(seed, x, z, 9300); w.set(x, 0, z, BEDROCK);
            for (int f = 0; f < N0; f++) {
                int y = B0 + f * FH, s = i * 7 + f; boolean oct = u(seed, s, j, 9301) < 0.5, in = m < 16 && (!oct || l1 < 23), edge = in && (m == 15 || oct && l1 >= 21), shaft = Math.abs(a - 9) < 3 && Math.abs(b + 9) < 3;
                BlockState wl = dye(seed, s, j, 9302, Blocks.ORANGE_TERRACOTTA, Blocks.RED_TERRACOTTA, Blocks.CYAN_TERRACOTTA, Blocks.YELLOW_TERRACOTTA, Blocks.WHITE_TERRACOTTA), fl = u(seed, s, j, 9303) < 0.5 ? m("diner_check") : dye(seed, s, j, 9304, Blocks.GRAY_CONCRETE, Blocks.BROWN_TERRACOTTA, Blocks.LIGHT_GRAY_CONCRETE);
                int season = ri(seed, s, j, 9305, 4); w.fill(x, y - 5, y - 1, z, STONE); w.set(x, y - 6, z, m("home_sky")); if (f == N0 - 1) w.set(x, y + FH - 6, z, m("home_sky"));
                w.set(x, y, z, season == 3 ? v(Blocks.SNOW_BLOCK) : Math.abs(a) < 24 && Math.abs(b) < 24 ? m("sidewalk") : m("asphalt")); w.fill(x, y + 1, y + FH - 7, z, AIR); soft(w, x, z, 11, y + FH - 7, 15);
                // 電梯井
                if (shaft) { boolean c = Math.abs(a - 9) == 2 || Math.abs(b + 9) == 2; if (c) { w.fill(x, y - 5, y + 7, z, m("deck_plate")); w.fill(x, y + 7, y + FH - 6, z, m("deck_plate")); if (a == 9 && b == -7) { w.fill(x, y + 1, y + 2, z, AIR); w.set(x, y + 3, z, LAMP); } } else { w.fill(x, y - 5, y + FH - 6, z, AIR); if (a == 9 && b == -10) w.fill(x, f == 0 ? y : y - 5, y + (f == N0 - 1 ? 3 : FH - 6), z, ladder(S)); else w.set(x, y, z, m("metal_grating")); if (f == N0 - 1) w.fill(x, y + 5, y + FH - 6, z, m("deck_plate")); } continue; }
                if (in) { w.set(x, y, z, fl); w.set(x, y + 7, z, v(Blocks.WHITE_TERRACOTTA)); w.set(x, y + 8, z, wl); if (edge) { w.fill(x, y + 1, y + 7, z, wl); int c = Math.abs(a) > Math.abs(b) ? b : a; boolean glow = u(seed, s * 5 + (a > 0 ? 1 : 0), j * 3 + (b > 0 ? 1 : 0), 9306) < 0.1; if (Math.abs(c) < 11 && fm(c, 6) != 0) w.fill(x, y + 2, y + 5, z, glow && Math.abs(c - 3) < 3 ? m("yellow_glow") : GLASS); if (b == 15 && a == -8 && u(seed, s, j, 9307) < 0.45) { w.fill(x, y + 1, y + 3, z, wl); exit(w, x, y + 1, z, "white"); } continue; }
                    // 地板上的大洞（最底層）
                    if (f == 0 && Math.hypot(a + 9, b - 9) < 3.6 + k) { w.fill(x, 0, y, z, AIR); continue; }
                    w.set(x, y + 7, z, fm(a, 6) == 3 && fm(b, 6) == 3 ? LAMP : v(Blocks.WHITE_TERRACOTTA)); if (b == -14 && a > -12 && a < 5) { w.fill(x, y + 1, y + 6, z, wl); if (fm(a, 4) == 0) w.set(x, y + 3, z, m("tom_poster")); else if (fm(a, 4) == 2) w.set(x, y + 4, z, ri(seed, x, z, 9308 + f, 2) == 0 ? m("wrong_flag_0") : m("wrong_flag_1")); continue; } if (b == -13 && a > -12 && a < 5) { w.set(x, y + 1, z, fm(a, 3) == 0 ? m("burger_grill") : v(Blocks.SMOOTH_STONE)); continue; }
                    if (b == -8 && a > -12 && a < 4 || a == 4 && b < -8 && b > -13) { w.set(x, y + 1, z, m("oak_panel")); if (fm(a, 6) == 1) w.set(x, y + 2, z, m("old_computer")); continue; } if (a == -11 && b == -11) { w.chest(x, y + 1, z, EAST, h(seed, x, z, 9310 + f)); continue; }
                    int t = fm(a, 7), q = fm(b, 6); if (b > -4 && Math.abs(a) < 13 && b < 13 && !(f == 0 && Math.hypot(a + 9, b - 9) < 7)) { if (t == 1 && q < 2) w.set(x, y + 1, z, seat("seat_red", EAST)); else if (t == 3 && q < 2) w.set(x, y + 1, z, m("table_wood")); else if (t == 5 && q < 2) w.set(x, y + 1, z, seat("seat_red", WEST)); else if (t == 1 && q == 3 || t == 5 && q == 3) w.set(x, y + 1, z, v(Blocks.POTTED_FERN)); }
                    continue; }
                // 窗外：不同國家的地標和一排排矮房子
                int H = FH - 9, mark = ri(seed, s, j, 9309, 5), p = a - 44, q = b + 40; double r = Math.hypot(p, q);
                if (r < 13) { if (mark == 0) { if (Math.abs(p) < 5 && Math.abs(q) < 5) { boolean clock = Math.max(Math.abs(p), Math.abs(q)) == 4; w.fill(x, y + 1, y + 30, z, m("carved_oak")); if (clock && (Math.abs(p) < 2 || Math.abs(q) < 2)) w.fill(x, y + 24, y + 26, z, m("clock_face")); int tp = Math.max(Math.abs(p), Math.abs(q)); w.fill(x, y + 31, y + 30 + (4 - tp) * 2, z, v(Blocks.DEEPSLATE_TILES)); } } else if (mark == 1) { double rr = r; w.fill(x, y + 1, y + (rr < 2 ? H : 0), z, WHITE); if (rr < 6) w.fill(x, y + 24, y + 27, z, rr > 5 ? GLASS : v(Blocks.GRAY_CONCRETE)); } else if (mark == 2) { for (int t = 1; t < H - 2; t++) { double hw = 11.0 * Math.pow(1 - t / (double) H, 1.7) + 0.6; double ap = Math.max(Math.abs(p), Math.abs(q)), an = Math.min(Math.abs(p), Math.abs(q)); if (Math.abs(ap - hw) < 1 && (hw < 4 || hw - an < 2.4 || fm(t, 9) == 0)) w.set(x, y + t, z, v(Blocks.BROWN_TERRACOTTA)); } } else if (mark == 3) { if (Math.abs(q) < 6 && Math.abs(p) < 12) { int sail = (int) (22 - Math.abs(fm(p + 12, 8) - 2) * 4 - Math.abs(q)); w.fill(x, y + 1, y + 4 + Math.max(0, sail), z, WHITE); } } else { if (r < 7) w.fill(x, y + 1, y + 6, z, QUARTZ); if (r < 3) { w.fill(x, y + 7, y + 26, z, v(Blocks.OXIDIZED_COPPER)); } if (Math.abs(p - 4) < 1 && Math.abs(q) < 1) w.fill(x, y + 22, y + 32, z, v(Blocks.OXIDIZED_COPPER)); if (p == 4 && q == 0) w.set(x, y + 33, z, v(Blocks.SHROOMLIGHT)); } continue; }
                int cp = fm(a + 75, 25), cq = fm(b + 75, 25), ci = fd(a + 75, 25), cj = fd(b + 75, 25); if (m > 26 && cp > 5 && cq > 5) { int hh = 5 + ri(seed, i * 91 + ci + f * 17, j * 91 + cj, 9311, 18); boolean e = cp == 6 || cq == 6 || cp == 24 || cq == 24; if (hh < H - 4) { w.fill(x, y + 1, y + hh, z, dye(seed, i * 91 + ci + f * 17, j * 91 + cj, 9312, Blocks.WHITE_TERRACOTTA, Blocks.BRICKS, Blocks.LIGHT_GRAY_CONCRETE, Blocks.BROWN_TERRACOTTA)); if (e) for (int t = 2; t < hh - 1; t += 4) if (fm(cp + cq, 4) < 2) w.fill(x, y + t, y + t + 1, z, u(seed, x + t, z, 9313) < 0.3 ? m("warm_window") : v(Blocks.LIGHT_BLUE_TERRACOTTA)); if (season == 3) w.set(x, y + hh + 1, z, v(Blocks.SNOW)); } }
                else if (m > 17 && m < 26 && fm(a, 9) == 4 && fm(b, 9) == 4) { w.fill(x, y + 1, y + 5, z, v(Blocks.OAK_LOG)); } else if (m > 17 && m < 27 && season != 3 && Math.hypot(fm(a, 9) - 4, fm(b, 9) - 4) < 2.6) w.fill(x, y + 4, y + 7, z, season == 2 ? m("maple_leaves") : leaf(season == 0 ? Blocks.CHERRY_LEAVES : Blocks.OAK_LEAVES));
            }
        }
    }

    /** 路途上的家園：四線道上無限多輛房車。跳到路邊，就不在這裡了。 */
    static final class L864 extends Kit4 {
        static final int P = 400, U = 24, Y = F + 20, Z0 = 900;
        L864() { super("level_864"); }
        static int land(int z) { return fm(fd(z, Z0), 5); }      // 0 沙漠 1 66 號公路 2 濃霧的黑 3 雪山 4 峽谷和廢車
        @Override public BlockPos spawn(int x, int z, long seed) { int j = fd(z, U); for (int n = 0; n < 40; n++) for (int l = 0; l < 4; l++) if (u(seed, l, j + n, 9320) < 0.62) return at(fd(x, P) * P + 200 - 16 + l * 8 + 4, Y + 3, (j + n) * U + ri(seed, l, j + n, 9321, 6) + 9); return at(fd(x, P) * P + 200, Y + 1, z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int X = fd(x, P) * P, o = x - X - 200, d = Math.abs(o), t = land(z); double k = u(seed, x, z, 9322), n = nn(seed, x, z, 80, 9323); w.fill(x, 1, Y - 4, z, STONE); w.set(x, 0, z, BEDROCK);
            if (d <= 17) { w.fill(x, Y - 3, Y, z, m("asphalt")); w.set(x, Y, z, d == 17 ? WHITE : d == 0 ? v(Blocks.YELLOW_CONCRETE) : d == 8 && fm(z, 10) < 5 ? WHITE : m("asphalt")); if (d > 16) return; int l = fd(o + 16, 8), p = fm(o + 16, 8) - 1, j = fd(z, U), q = fm(z, U) - ri(seed, l, j, 9321, 6); if (o < 16 && u(seed, l, j, 9320) < 0.62) rv(w, x, z, p, q, l, j, k, seed); return; }
            if (d < 19) { w.fill(x, Y - 3, Y, z, v(Blocks.COARSE_DIRT)); if (d == 18 && fm(z, 6) == 0) w.set(x, Y + 1, z, v(Blocks.ANDESITE_WALL)); return; }
            int far = d - 19, g = Y; BlockState top; switch (t) {
                case 0 -> { top = v(Blocks.SAND); g += (int) (Math.min(1, far / 30.0) * n * n * 30); }
                case 1 -> { top = v(Blocks.RED_SAND); g += (int) (Math.min(1, far / 60.0) * Math.max(0, n - 0.55) * 140); }
                case 2 -> { top = v(Blocks.BLACK_CONCRETE_POWDER); }
                case 3 -> { top = far > 60 && n * far > 60 ? v(Blocks.SNOW_BLOCK) : v(Blocks.TERRACOTTA); g += (int) (Math.min(1, far / 170.0) * n * 190); }
                default -> { top = m("void_sand"); g -= (int) (Math.min(1, Math.max(0, far - 8) / 14.0) * (n > 0.5 ? 16 : 0)); } }
            w.fill(x, Y - 24, g - 1, z, t == 1 ? v(Blocks.RED_SANDSTONE) : t == 0 ? v(Blocks.SANDSTONE) : STONE); w.fill(x, g + 1, Y, z, AIR); w.set(x, g, z, top); if (far < 1) return;
            if (t == 1 && fm(z, 300) == 150 && far >= 2 && far < 9) { if (far == 5) w.fill(x, g + 1, g + 4, z, v(Blocks.IRON_BARS)); w.fill(x, g + 5, g + 9, z, text("66", far - 2, g + 9 - g - 5) ? WHITE : v(Blocks.LIGHT_GRAY_CONCRETE)); return; }
            if (t == 2) { if (far > 6 && k < 0.02) w.fill(x, g + 1, g + 4 + (int) (n * 6), z, m("fog_wall")); return; }
            if (t == 4) { car(w, x, g + 1, z, fm(x, 27) - 6, fm(z, 21) - 4, dye(seed, fd(x, 27), fd(z, 21), 9324, Blocks.BROWN_TERRACOTTA, Blocks.GRAY_CONCRETE), false, true, seed); return; } if (t < 2 && k < 0.003) w.fill(x, g + 1, g + 1 + (int) (k * 900), z, m("tunnel_vine")); else if (k > 0.99) w.set(x, g + 1, z, v(Blocks.DEAD_BUSH));
        }

        /** 房車：寬 6（p 0..5）、長 13~18。左右和車尾都有門，門外常常就是另一輛車。 */
        private void rv(Writer w, int x, int z, int p, int q, int l, int j, double k, long seed) {
            double cls = u(seed, l, j, 9325); int L = cls < 0.38 ? 11 : cls < 0.95 ? 15 : 18; if (p < 0 || p > 5 || q < 0 || q >= L) return; int y = Y + 2; boolean e = p == 0 || p == 5 || q == 0 || q == L - 1, door = (p == 0 || p == 5) && q == 5 || q == L - 1 && (p == 2 || p == 3); boolean lux = cls >= 0.95, old = cls < 0.38;
            if ((p == 0 || p == 5) && (q == 2 || q == L - 3)) w.set(x, Y + 1, z, m("tire")); else if (!e) w.set(x, Y + 1, z, v(Blocks.POLISHED_BLACKSTONE_SLAB)); w.set(x, y, z, e ? m("caravan_shell") : old ? m("office_checker") : lux ? v(Blocks.POLISHED_GRANITE) : v(Blocks.SPRUCE_PLANKS)); w.set(x, y + 4, z, WHITE); if (e) { w.fill(x, y + 1, y + 3, z, m("caravan_shell")); if (door) w.fill(x, y + 1, y + 2, z, AIR); else if (q == 0) { w.set(x, y + 2, z, GLASS); if (p == 1 || p == 4) w.set(x, y, z, glow(15)); } else if ((p == 0 || p == 5) && (q == 3 || q == 8 || q == 9)) w.set(x, y + 2, z, q == 3 ? GLASS : k < 0.5 ? m("caravan_curtain") : GLASS); return; }
            w.fill(x, y + 1, y + 3, z, AIR); if (p == 2 && fm(q, 5) == 3) w.set(x, y + 3, z, old && u(seed, l, j, 9326) < 0.5 ? m("dim_bulb") : glow(13));
            if (q == 1) { if (p == 1) w.set(x, y + 1, z, seat("seat_blue", N)); else if (p == 4) w.set(x, y + 1, z, seat("seat_wood", N)); return; } if (q == 5 || p == 2 && q < L - 1 || p == 3) return;
            if (p == 1) { if (q == 7) w.set(x, y + 1, z, v(Blocks.SMOKER)); else if (q == 8) w.set(x, y + 1, z, v(Blocks.WATER_CAULDRON).setValue(net.minecraft.world.level.block.LayeredCauldronBlock.LEVEL, 3)); else if (q == 9) { w.set(x, y + 1, z, m("caravan_wood")); w.set(x, y + 3, z, m("caravan_wood")); } else if (q == 3) w.chest(x, y + 1, z, EAST, h(seed, x, z, 9327)); else if (q == 10 && !old) w.fill(x, y + 1, y + 2, z, m("fridge_photos")); }
            if (p == 4) { if (q == 7 || q == 9) w.set(x, y + 1, z, old ? seat("seat_red", q == 7 ? S : N) : m("caravan_cream")); else if (q == 8) w.set(x, y + 1, z, m("table_wood")); else if (q == L - 3) w.set(x, y + 1, z, bed(old ? Blocks.RED_BED : Blocks.BROWN_BED, S, false)); else if (q == L - 2) w.set(x, y + 1, z, bed(old ? Blocks.RED_BED : Blocks.BROWN_BED, S, true)); else if (q == 3 && lux) w.set(x, y + 2, z, m("static_tv")); }
        }
    }

    /** 水淹公園：永遠是中午。柏油小徑繞來繞去，長椅站在積水裡。 */
    static final class L876 extends Kit4 {
        static final int Y = F + 14;
        L876() { super("level_876"); }
        static double path(long s, int x, int z) { double a = Math.abs(nn(s, x, z, 88, 9340) - 0.5), b = Math.abs(nn(s, x, z, 120, 9342) - 0.47); return Math.min(a * 88, b * 120); }
        static int g(long s, int x, int z) { return Y + (int) (nn(s, x, z, 70, 9344) * 9 - 4); }
        @Override public BlockPos spawn(int x, int z, long seed) { for (int r = 0; r < 160; r++) if (path(seed, x + r, z) < 1.2 && g(seed, x + r, z) > Y - 2) return at(x + r, g(seed, x + r, z) + 1, z); return at(x, Y + 8, z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int g = g(seed, x, z), wl = Y - 2; double k = u(seed, x, z, 9345), d = path(seed, x, z); terr(w, x, z, g, d < 2.2 ? (nn(seed, x, z, 5, 9346) > 0.8 ? GRASS : k < 0.08 ? GRAVEL : m("asphalt")) : GRASS, DIRT);
            int i = fd(x, 26), j = fd(z, 26), p = fm(x, 26) - 8, q = fm(z, 26) - 13; double t = u(seed, i, j, 9347), dm = path(seed, i * 26 + 9, j * 26 + 13);
            boolean site = t < 0.6 && dm > 2.6 && dm < 9; int sy = Math.max(0, g + 1); if (site && q == 0 && p >= 0 && p < 4) { w.set(x, sy, z, seat("seat_wood", t < 0.3 ? N : S)); if (g < wl) w.set(x, sy, z, seat("seat_wood", t < 0.3 ? N : S)); if (g < wl - 1) w.fill(x, g + 1, wl, z, WATER); if (g < wl) w.set(x, wl + 1, z, seat("seat_wood", t < 0.3 ? N : S)); return; }
            if (t > 0.9 && dm > 2.6 && dm < 11 && Math.abs(q) < 3 && p >= 0 && p < 7) { if ((p == 0 || p == 6) && Math.abs(q) == 2) w.fill(x, g + 1, g + 4, z, m("oily_steel")); if (Math.abs(q) == 2 && p > 0 && p < 6) w.set(x, g + 4, z, IRON); if (q == 0 && p == 3) w.fill(x, g + 1, g + 2, z, m("tire")); return; }
            if (g < wl) { w.fill(x, g + 1, wl, z, WATER); if (k < 0.02) w.set(x, wl + 1, z, v(Blocks.LILY_PAD)); }
            if (Outdoor2.tree(w, x, z, g, 13, 12, 0.6, Blocks.OAK_LOG, leaf(Blocks.OAK_LEAVES), seed, 9350, (s, u) -> path(seed, s, u) < 4 || nn(seed, s, u, 60, 9353) < 0.45 || g(seed, s, u) < wl ? -60 : g(seed, s, u))) return;
            if (g < wl || d < 2.2) return; if (k < 0.75) { if (nn(seed, x, z, 22, 9355) > 0.6) { w.set(x, g + 1, z, v(Blocks.TALL_GRASS)); w.set(x, g + 2, z, v(Blocks.TALL_GRASS).setValue(net.minecraft.world.level.block.DoublePlantBlock.HALF, net.minecraft.world.level.block.state.properties.DoubleBlockHalf.UPPER)); } else if (k < 0.5) w.set(x, g + 1, z, v(Blocks.SHORT_GRASS)); }
        }
    }

    /** 溫暖長存：不列顛的低地草原和河流。風很大，天上有一條老龍。 */
    static final class L878 extends Kit4 {
        static final int P = 1100, Y = F + 30;
        L878() { super("level_878"); }
        static double riv(long s, int x, int z) { return Math.abs(nn(s, x, z, 230, 9360) - 0.5) * 230; }
        static int g(long s, int x, int z) { double r = riv(s, x, z), h = nn(s, x, z, 160, 9362) * 40 + nn(s, x, z, 34, 9364) * 6; double q = Math.min(1, Math.max(0, r - 5) / 40); return Y - 4 + (int) (h * q); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 550, sz = fd(z, P) * P + 640; return at(sx, Math.max(Y, g(seed, sx, sz)) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int X = fd(x, P) * P, Z = fd(z, P) * P, a = x - X - 550, b = z - Z - 550, g = g(seed, x, z), wl = Y - 2; double k = u(seed, x, z, 9366), r = Math.hypot(a, b), n = nn(seed, x, z, 40, 9367);
            // 空心的土丘：老龍的窩
            if (r < 34) { int by = Math.max(Y, g(seed, X + 550, Z + 550)), top = by + (int) (Math.sqrt(34 * 34 - r * r) * 0.66); terr(w, x, z, Math.max(g, top), GRASS, DIRT); boolean mouth = b > 0 && Math.abs(a) < 9; int ih = (int) (Math.sqrt(Math.max(0, 28 * 28 - r * r)) * 0.55); if (r < 28 || mouth) { int hi2 = mouth ? Math.max(ih, 12 - a * a / 9) : ih; w.fill(x, by + 1, by + Math.min(hi2, mouth && r > 28 ? 40 : 99), z, AIR); if (mouth && r > 26) w.fill(x, by + 1, Math.max(by + 1, by + 12 - a * a / 9), z, AIR); w.set(x, by, z, k < 0.4 ? v(Blocks.HAY_BLOCK) : v(Blocks.MOSS_BLOCK)); if (r < 9) w.set(x, by + 1, z, r > 6 ? v(Blocks.HAY_BLOCK) : AIR); if (a == 14 && b == 0) w.chest(x, by + 1, z, WEST, h(seed, x, z, 9368)); } if (k < 0.8 && Math.max(g, top) == top && !(mouth && r > 26)) w.set(x, top + 1, z, v(new Block[]{Blocks.PINK_TULIP, Blocks.ALLIUM, Blocks.LILY_OF_THE_VALLEY, Blocks.CORNFLOWER, Blocks.SHORT_GRASS}[(int) (k * 6.2)])); return; }
            int st = Math.abs(g(seed, x + 1, z) - g); BlockState top = g <= wl ? GRAVEL : n > 0.66 && g < Y + 14 ? v(k < 0.5 ? Blocks.MOSS_BLOCK : Blocks.PODZOL) : GRASS; terr(w, x, z, g, top, DIRT); w.fill(x, Math.max(1, g - 28), g - 8, z, v(Blocks.SANDSTONE)); if (g < wl) { w.fill(x, g + 1, wl, z, WATER); return; } if (st > 2) return;
            // 苦奴莫樹：長條的果子垂在樹冠底下
            int i = fd(x, 44), j = fd(z, 44), tx = i * 44 + 8 + ri(seed, i, j, 9369, 28), tz = j * 44 + 8 + ri(seed, i, j, 9370, 28); double td = Math.hypot(x - tx, z - tz); if (u(seed, i, j, 9371) < 0.3 && td < 7 && riv(seed, tx, tz) > 12 && Math.hypot(tx - X - 550, tz - Z - 550) > 46) { int by = g(seed, tx, tz), tp = by + 11 + ri(seed, i, j, 9372, 4); if (td < 1.5) { w.fill(x, by - 2, tp, z, v(Blocks.MANGROVE_WOOD)); return; } if (td < 6.6) { int c = (int) (Math.sqrt(44 - td * td) * 0.6); w.fill(x, tp - 1, tp + c, z, leaf(Blocks.AZALEA_LEAVES)); if (k < 0.3) w.set(x, tp - 2, z, m("kunomo_fruit")); } }
            boolean wood = nn(seed, x, z, 90, 9373) > 0.58 && riv(seed, x, z) < 46; if (wood && Outdoor2.tree(w, x, z, g, 9, 10, 0.6, Blocks.BIRCH_LOG, leaf(Blocks.BIRCH_LEAVES), seed, 9375, (s, t) -> riv(seed, s, t) < 9 || riv(seed, s, t) > 44 ? -60 : g(seed, s, t))) return;
            if (n > 0.66 && k < 0.5 || k < 0.16) w.set(x, g + 1, z, m("moor_tussock")); else if (k < 0.7) w.set(x, g + 1, z, nn(seed, x, z, 26, 9378) > 0.7 && k < 0.4 ? v(new Block[]{Blocks.ALLIUM, Blocks.OXEYE_DAISY, Blocks.AZURE_BLUET}[(int) (k * 7.4)]) : v(Blocks.SHORT_GRASS));
        }
    }

    /** 無邪：看起來像雪，其實是有毒的矽藻土。樹全都死了。 */
    static final class L888 extends Kit4 {
        static final int P = 520, Y = F + 20;
        L888() { super("level_888"); }
        static int g(long s, int x, int z) { return Y + (int) (nn(s, x, z, 70, 9390) * 12); }
        static int trail(long s, int z) { return 260 + (int) ((nn(s, 7, z, 90, 9391) - 0.5) * 90); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + trail(seed, z); return at(sx, g(seed, sx, z) + 1, z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int X = fd(x, P) * P, Z = fd(z, P) * P, a = x - X, b = z - Z, g = g(seed, x, z), d = Math.abs(a - trail(seed, z)); double k = u(seed, x, z, 9392), drift = nn(seed, x, z, 11, 9393); int up = d < 4 ? 0 : (int) (Math.min(1, (d - 3) / 4.0) * (1 + drift * 3)); terr(w, x, z, g + up, m("diatomite"), m("diatomite")); g += up;
            // 林間的光之螺旋
            double hx = a - trail(seed, Z + 200), hz = b - 200, hr = Math.hypot(hx, hz); if (hr < 7) { int by = g(seed, X + trail(seed, Z + 200), Z + 200) + 6; for (int t = 0; t < 26; t++) { double an = t * 0.55, R = 5.5 - t * 0.12; if (Math.hypot(hx - Math.cos(an) * R, hz - Math.sin(an) * R) < 0.9) w.set(x, by + t / 2, z, m("light_helix")); } if (d < 4) return; }
            // 織工的窩：一個坐著的蒼白巨人
            double px = a - 90, pz = b - 380, pr = Math.hypot(px, pz); if (pr < 9) { int by = g(seed, X + 90, Z + 380) + 1; for (int t = 0; t < 14; t++) { double R = t < 3 ? 6.5 - t * 0.4 : t < 9 ? 4.6 - (t - 3) * 0.25 : t < 14 ? 2.6 : 0; if (Math.hypot(px, pz * 1.1) < R + (nn(seed, x + t, z, 3, 9394) - 0.5)) w.set(x, by + t, z, pz > 1.5 && t > 4 && t < 13 && Math.abs(px) < 2.2 ? m("ash_bark") : t > 3 && t < 8 && pz < -1 && k < 0.3 ? AIR : m("hand_stone")); } if (pr < 4) return; }
            int i = fd(x, 5), j = fd(z, 5), p = fm(x, 5), q = fm(z, 5), tx = ri(seed, i, j, 9395, 5), tz = ri(seed, i, j, 9396, 5); double t = u(seed, i, j, 9397); if (t < 0.42 && d > 5 && hr > 8 && pr > 12) { int H = 9 + ri(seed, i, j, 9398, 15); if (p == tx && q == tz) { w.fill(x, g + 1, g + H, z, v(t < 0.3 ? Blocks.DARK_OAK_LOG : Blocks.SPRUCE_LOG)); return; } if ((p == tx || q == tz) && k < 0.7 && Math.abs(p - tx) + Math.abs(q - tz) < 3) { int y = g + H / 2 + ri(seed, x, z, 9399, Math.max(1, H / 2)); w.set(x, y, z, v(Blocks.DARK_OAK_FENCE)); w.set(x, y + 1, z, v(Blocks.DARK_OAK_FENCE)); } }
            int fi = fd(x, 37), fj = fd(z, 37), fp = fm(x, 37) - 8, fq = fm(z, 37) - 12; if (u(seed, fi, fj, 9400) < 0.4 && fq == 0 && fp >= 0 && fp < 9) { w.set(x, g + 1, z, v(Blocks.DARK_OAK_LOG).setValue(net.minecraft.world.level.block.RotatedPillarBlock.AXIS, Direction.Axis.X)); return; }
            if (k < 0.03) w.set(x, g + 1, z, v(Blocks.DEAD_BUSH)); else if (k > 0.9992) w.chest(x, g + 1, z, S, h(seed, x, z, 9401));
        }
    }

    /** 溺護：樂世界。遊樂設施都是好的，只是沒有人。 */
    static final class L890 extends Kit4 {
        static final int B = 84, N0 = 9;
        L890() { super("level_890"); }
        static int kind(long s, int i, int j) { return fm(i, N0) == 0 && fm(j, N0) == 0 ? 0 : 1 + ri(s, i, j, 9410, 11); }      // 0 大門 1 摩天輪 2 雲霄飛車 3 旋轉木馬 4 美食街 5 花園 6 暗居 7 停車場 8 河 9 紀念品店 10 海盜船 11 商場的牆
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, B * N0) * B * N0 + 45, F + 1, fd(z, B * N0) * B * N0 + 76); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, B), j = fd(z, B), a = fm(x, B), b = fm(z, B), t = kind(seed, i, j), p = a - 46, q = b - 46; double k = u(seed, x, z, 9411), r = Math.hypot(p, q); w.fill(x, 1, F - 1, z, DIRT); w.set(x, 0, z, BEDROCK); boolean path = a < 9 || b < 9; BlockState c1 = m("lewo_pink"), c2 = m("lewo_mint"), st = m("lewo_stripe"), bulb = m("fair_bulb");
            w.set(x, F, z, path ? (fm(a + b, 6) < 1 ? v(Blocks.PINK_CONCRETE) : v(Blocks.WHITE_TERRACOTTA)) : t == 7 ? m("asphalt") : t == 5 || t == 8 ? GRASS : (fm(x, 4) < 2) == (fm(z, 4) < 2) ? v(Blocks.WHITE_TERRACOTTA) : WHITE);
            if (path) { if (a == 4 && fm(b, 21) == 14 || b == 4 && fm(a, 21) == 14) { w.fill(x, F + 1, F + 6, z, c2); w.set(x, F + 7, z, bulb); } else if (a == 8 && b > 8 && fm(b, 14) == 3) w.set(x, F + 1, z, seat("seat_wood", WEST)); else if (a == 1 && fm(b, 27) == 20) w.set(x, F + 1, z, v(Blocks.FLOWERING_AZALEA)); if (a < 9 && b > 8 && fm(b, 4) == 0 && fm(j, 2) == 0) w.set(x, F + 11, z, fm(a, 2) == 0 ? c1 : v(Blocks.YELLOW_WOOL)); return; }
            switch (t) {
                case 0 -> { if (q == 20 && Math.abs(p) < 30) { int ar = round(p, 9, 8); w.fill(x, F + 1, F + 20 + (Math.abs(p) < 14 ? 8 - Math.abs(p) / 2 : fm(p, 6) < 3 ? 2 : 0), z, fm(p, 8) < 4 ? c1 : c2); if (ar > 0) w.fill(x, F + 1, F + ar, z, AIR); if (Math.abs(p) == 10) w.fill(x, F + 1, F + 18, z, bulb); if (Math.abs(p) < 4 && Math.abs(p) > 0) w.set(x, F + 20, z, m("ticket_sign")); } if (Math.abs(Math.abs(p) - 20) < 3 && Math.abs(q - 26) < 3) { boolean e = Math.abs(Math.abs(p) - 20) == 2 || Math.abs(q - 26) == 2; w.fill(x, F + 1, F + 4, z, e ? st : AIR); if (q == 28 && Math.abs(p) == 20) w.fill(x, F + 2, F + 3, z, AIR); w.set(x, F + 5, z, m("ticket_sign")); } else if (r < 9) { w.set(x, F + 1, z, r > 8 ? v(Blocks.SMOOTH_QUARTZ) : WATER); if (r < 1) w.fill(x, F + 1, F + 8, z, c1); } }
                case 1 -> { int hub = F + 38; if (Math.abs(q) < 4 || Math.abs(q) < 9 && Math.abs(p) < 8) { for (int y = F + 1; y < F + 74; y++) { double u = Math.hypot(p, y - hub), an = Math.atan2(y - hub, p); boolean rim = Math.abs(u - 32) < 0.9 || Math.abs(u - 27) < 0.6, sp = Math.abs(Math.sin(an * 6)) * u < 0.8 && u < 32; if (Math.abs(q) == 2 && (rim || sp)) w.set(x, y, z, rim && fm((int) (an * 14), 3) == 0 ? bulb : fm((int) Math.round(an * 6 / Math.PI + 12), 2) == 0 ? c1 : WHITE); if (Math.abs(q) < 2 && u < 2) w.set(x, y, z, c2); } for (int n = 0; n < 12; n++) { int gx = (int) Math.round(Math.cos(n * Math.PI / 6) * 32), gy = hub - 4 + (int) Math.round(Math.sin(n * Math.PI / 6) * 32); if (Math.abs(p - gx) < 2 && Math.abs(q) < 2) { boolean e = Math.abs(p - gx) == 1 && Math.abs(q) == 1; w.set(x, gy, z, dye(seed, n, 3, 9412, Blocks.RED_CONCRETE, Blocks.YELLOW_CONCRETE, Blocks.LIGHT_BLUE_CONCRETE)); if (e) w.fill(x, gy + 1, gy + 2, z, IRON); w.set(x, gy + 3, z, WHITE); } } } if (Math.abs(Math.abs(q) - 4) < 1) for (int y = F + 1; y < hub; y++) if (Math.abs(Math.abs(p) - (hub - y) * 0.45) < 1) w.set(x, y, z, c2); }
                case 2 -> coaster(w, x, z, p, q, k, c1);
                case 3 -> { if (r < 19) { w.set(x, F + 1, z, r > 17.6 ? c1 : v(Blocks.CHERRY_PLANKS)); int roof = F + 11 + (int) ((19 - r) * 0.5); w.set(x, roof, z, fm((int) (Math.atan2(q, p) * 5.1 + 32), 2) == 0 ? c1 : WHITE); if (r > 17.6) w.set(x, F + 10, z, bulb); if (r < 4) w.fill(x, F + 2, roof, z, fm(x + z, 3) == 0 ? bulb : c2); double an = Math.atan2(q, p) / Math.PI * 7; for (int ring = 9; ring < 16; ring += 5) if (Math.abs(r - ring) < 0.7 && Math.abs(an - Math.round(an)) < 0.18) { int up = fm((int) Math.round(an), 2); w.fill(x, F + 2, F + 10, z, v(Blocks.LIGHTNING_ROD)); w.set(x, F + 3 + up, z, fm((int) Math.round(an), 3) == 0 ? v(Blocks.WHITE_WOOL) : fm((int) Math.round(an), 3) == 1 ? c1 : c2); } } }
                case 4 -> { for (int n = 0; n < 6; n++) { int tp = a - 14 - n % 3 * 23, tq = b - 18 - n / 3 * 34; if (tp < 0 || tq < 0 || tp > 11 || tq > 6) continue; boolean e = tp == 0 || tp == 11 || tq == 0 || tq == 6; BlockState f = n % 2 == 0 ? m("food_truck") : c2; if (tq > 4 && tp > 1 && tp < 10) { w.set(x, F + 4, z, st); if (tq == 5) w.set(x, F + 1, z, f); if (tq == 5 && tp == 5) w.set(x, F + 2, z, v(Blocks.CAKE)); return; } if (e) { w.fill(x, F + 1, F + 5, z, f); if ((tq == 0 || tq == 4) && (tp == 2 || tp == 9)) w.set(x, F + 1, z, m("tire")); } else { w.fill(x, F + 1, F + 4, z, AIR); w.set(x, F + 5, z, f); if (tq == 1 && tp == 4) w.set(x, F + 1, z, v(Blocks.SMOKER)); if (tq == 1 && tp == 8) w.chest(x, F + 1, z, S, h(seed, x, z, 9413)); if (tp == 6 && tq == 2) w.set(x, F + 4, z, bulb); } return; } if (fm(a, 9) == 4 && b > 34 && b < 48 && fm(b, 6) == 3) w.set(x, F + 1, z, m("table_wood")); else if ((fm(a, 9) == 3 || fm(a, 9) == 5) && b > 34 && b < 48 && fm(b, 6) == 3) w.set(x, F + 1, z, seat("seat_red", fm(a, 9) == 3 ? EAST : WEST)); }
                case 5 -> { double n = nn(seed, x, z, 9, 9414); if (Math.abs(p) < 2 || Math.abs(q) < 2 || Math.abs(r - 22) < 1.4) { w.set(x, F, z, v(Blocks.SMOOTH_SANDSTONE)); if (r > 20 && fm(a + b, 11) == 0 && Math.min(Math.abs(p), Math.abs(q)) > 3) w.set(x, F + 1, z, seat("seat_wood", N)); } else if (Math.max(Math.abs(p), Math.abs(q)) == 35) { w.fill(x, F + 1, F + 2, z, leaf(Blocks.FLOWERING_AZALEA_LEAVES)); } else if (fm(p, 13) == 6 && fm(q, 13) == 6 && r < 34) { w.set(x, F + 1, z, m("animatronic_lo")); w.set(x, F + 2, z, m("animatronic")); } else if (k < 0.75) w.set(x, F + 1, z, v(n < 0.3 ? Blocks.RED_TULIP : n < 0.42 ? Blocks.POPPY : n < 0.54 ? Blocks.PINK_TULIP : n < 0.66 ? Blocks.ORANGE_TULIP : Blocks.CORNFLOWER)); if (r < 4) w.fill(x, F + 1, F + 1, z, r < 3 ? WATER : v(Blocks.SMOOTH_QUARTZ)); }
                case 6 -> { double R = 13; if (r < R) { int H = (int) (4 + (R - r) * 0.8); boolean sh = r > R - 1.4; w.fill(x, F + 1, F + H, z, sh ? m("dark_tent") : AIR); w.set(x, F + H + 1, z, m("dark_tent")); w.set(x, F, z, m("dark_tent")); if (sh && q > 0 && Math.abs(p) < 2) w.fill(x, F + 1, F + 3, z, AIR); if (!sh) { if (p == -6 && q == -3) w.set(x, F + 1, z, bed(Blocks.BLACK_BED, N, false)); if (p == -6 && q == -4) w.set(x, F + 1, z, bed(Blocks.BLACK_BED, N, true)); if (p == 5 && Math.abs(q) < 2) w.set(x, F + 1, z, v(Blocks.BLACK_WOOL)); if (p == 0 && q == -7) w.set(x, F + 1, z, v(Blocks.POLISHED_BLACKSTONE)); if (p == 1 && q == -7) w.chest(x, F + 1, z, S, h(seed, x, z, 9415)); } } else if (k < 0.01) w.set(x, F + 1, z, m("dark_tent")); }
                case 7 -> { int cp = fm(a, 6), cq = fm(b, 18); if (Math.abs(p) < 4 && Math.abs(q) < 4) { boolean e = Math.abs(p) == 3 || Math.abs(q) == 3; w.fill(x, F + 1, F + 5, z, e ? st : AIR); if (q == 3 && p == 0) w.fill(x, F + 1, F + 3, z, AIR); w.set(x, F + 6, z, m("ticket_sign")); } else if (r > 7) { if (cq < 9 && cp == 0) w.set(x, F, z, WHITE); if (cq < 8 && u(seed, i * 20 + a / 6, j * 9 + b / 18, 9416) < 0.62) car(w, x, F + 1, z, cp - 2, cq - 1, dye(seed, i * 20 + a / 6, j * 9 + b / 18, 9417, Blocks.BROWN_TERRACOTTA, Blocks.CYAN_TERRACOTTA, Blocks.WHITE_TERRACOTTA, Blocks.RED_TERRACOTTA), k < 0.5, false, seed); if (fm(a, 24) == 23 && fm(b, 36) == 14) { w.set(x, F + 1, z, QUARTZ); w.set(x, F + 2, z, m("animatronic_lo")); w.set(x, F + 3, z, m("animatronic")); } } }
                case 8 -> { double cz = Math.sin(a * 0.12) * 9, d = Math.abs(q - cz); if (d < 6) { w.fill(x, F - 2, F, z, WATER); w.set(x, F - 3, z, GRAVEL); } else if (d < 8) w.set(x, F, z, v(Blocks.SAND)); else { if (Outdoor2.tree(w, x, z, F, 9, 9, 0.55, Blocks.CHERRY_LOG, leaf(Blocks.CHERRY_LEAVES), seed, 9418, (s, u) -> { int c = fm(s, B), e = fm(u, B); return c < 13 || e < 13 || c > 80 || e > 80 || Math.abs(e - 46 - Math.sin(c * 0.12) * 9) < 9 ? -60 : F; })) return; if (k < 0.6) w.set(x, F + 1, z, k < 0.2 ? v(Blocks.PINK_PETALS) : v(Blocks.SHORT_GRASS)); } }
                case 9 -> { int s = a - 18, u = b - 20; if (s < -1 || u < 0 || s > 47 || u > 41) return; boolean e = s <= 0 || u == 0 || s >= 46 || u == 40; if (u == 41 || s == -1 || s == 47) { if (u == 41) w.set(x, F + 6, z, st); return; } w.set(x, F, z, m("office_checker")); w.fill(x, F + 1, F + 8, z, e ? (fm(s + u, 8) < 4 ? c1 : c2) : AIR); w.set(x, F + 9, z, WHITE); if (e) { if (u == 40) { if (Math.abs(s - 23) < 3) w.fill(x, F + 1, F + 4, z, AIR); else if (fm(s, 7) > 1) w.fill(x, F + 2, F + 5, z, GLASS); } if (u == 0 && s == 23) { exit(w, x, F + 1, z, "metal"); w.set(x, F + 3, z, m("green_exit")); } return; } if (fm(s, 8) == 4 && fm(u, 8) == 4) w.set(x, F + 9, z, bulb); if (fm(u, 6) == 3 && fm(s, 12) > 2 && u < 34) { w.fill(x, F + 1, F + 2, z, k < 0.2 ? m("teddy_bear") : k < 0.4 ? m("toy_box") : k < 0.5 ? m("plush_turtle") : m("goods_1")); } if (s == 40 && u == 36) w.chest(x, F + 1, z, WEST, h(seed, x, z, 9419)); }
                case 10 -> { if (Math.abs(q) < 5 && Math.abs(p) < 22) { int hull = F + 5 + p * p / 34; w.fill(x, hull - (Math.abs(q) < 3 ? 2 : 0), hull + (Math.abs(q) == 4 ? 2 : 0), z, fm(p, 4) < 2 ? v(Blocks.DARK_OAK_PLANKS) : c1); if (Math.abs(q) < 4 && fm(p, 5) == 2) w.set(x, hull + 1, z, seat("seat_red", p > 0 ? WEST : EAST)); } if (Math.abs(Math.abs(q) - 7) < 1) for (int y = F + 1; y < F + 32; y++) if (Math.abs(Math.abs(p) - (F + 32 - y) * 0.5) < 1) w.set(x, y, z, c2); if (Math.abs(p) < 2 && Math.abs(q) < 8) { w.set(x, F + 32, z, bulb); if (Math.abs(q) == 4) w.fill(x, F + 7, F + 31, z, CHAIN); } }
                default -> { if (Math.abs(q) < 2 && Math.abs(p) < 34) { w.fill(x, F + 1, F + 11, z, dye(seed, fd(p, 6), i + j, 9420, Blocks.LIGHT_BLUE_CONCRETE, Blocks.YELLOW_CONCRETE, Blocks.PINK_CONCRETE, Blocks.LIME_CONCRETE)); if (Math.abs(p) < 6) w.fill(x, F + 2, F + 8, z, m("mall_mural")); } else if (Math.abs(q) < 9 && fm(p, 17) == 8 && Math.abs(p) < 34) { w.fill(x, F + 1, F + 1, z, v(Blocks.FLOWERING_AZALEA)); } else if (fm(p, 22) == 0 && Math.abs(q) > 20) { w.fill(x, F + 1, F + 4, z, q % 2 == 0 ? st : AIR); w.set(x, F + 5, z, st); } }
            }
        }

        private static void coaster(Writer w, int x, int z, int p, int q, double k, BlockState c) {
            double r = Math.hypot(p, q * 1.15), an = Math.atan2(q, p); if (Math.abs(r - 28) < 2.6) { int y = F + 22 + (int) (Math.sin(an * 2 + 1) * 15 + Math.sin(an * 5) * 4); w.set(x, y, z, Math.abs(r - 28) > 1.6 ? c : m("deck_plate")); if (Math.abs(r - 28) < 1.2 && fm((int) (an * 10 + 40), 6) == 0) w.fill(x, F + 1, y - 1, z, WHITE); if (Math.abs(an) < 0.3 && Math.abs(r - 28) < 1.6) w.set(x, y + 1, z, seat("seat_red", S)); }
            double r2 = Math.hypot(p, q); if (r2 < 13) { int y = F + 14; for (int t = -10; t < 11; t++) if (Math.abs(Math.hypot(p, t) - 10) < 0.9 && Math.abs(q - t * 0.3) < 1.6) w.set(x, y + t, z, v(Blocks.YELLOW_CONCRETE)); }
            if (Math.abs(p + 18) < 6 && Math.abs(q - 34) < 3) { w.set(x, F + 1, z, half(Blocks.SMOOTH_STONE_SLAB, false)); w.set(x, F + 6, z, m("lewo_stripe")); if (Math.abs(p + 18) == 5 && Math.abs(q - 34) == 2) w.fill(x, F + 1, F + 5, z, WHITE); }
        }
    }

    /** 邈遠之終：極光底下的浮島。留下來的人，從此不用再為任何事操心。 */
    static final class L899 extends Kit4 {
        static final int P = 700, Y = F + 80;
        L899() { super("level_899"); }
        @Override public boolean floats() { return true; }
        static double edge(long s, int x, int z) { int a = fm(x, P) - 350, b = fm(z, P) - 350; return 104 + (nn(s, x, z, 40, 9440) - 0.5) * 60 - Math.hypot(a, b); }
        static int g(long s, int x, int z) { return Y + (int) (nn(s, x, z, 60, 9441) * 9 - 3); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 350, sz = fd(z, P) * P + 410; return at(sx, Math.max(g(seed, sx, sz), Y) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int X = fd(x, P) * P + 350, Z = fd(z, P) * P + 350, a = x - X, b = z - Z; double e = edge(seed, x, z), k = u(seed, x, z, 9442);
            // 虛空裡的極光：兩道很高的光幕
            for (int n = 0; n < 3; n++) { double c = -210 + n * 170 + 46 * Math.sin((x + n * 90) * 0.023) + 18 * Math.sin(x * 0.071 + n); if (Math.abs(b - c) < 0.7 && (e < -30 || n == 1)) { int y0 = 176 + (int) (10 * Math.sin(x * 0.05 + n * 2)), H = 26 + (int) (nn(seed, x, n * 50, 18, 9443) * 40); for (int y = y0; y < Math.min(250, y0 + H); y++) if (y < y0 + H / 2 || u(seed, x, y, 9444) < 0.6) w.set(x, y, z, y < y0 + H * 0.45 ? m("aurora_green") : m("aurora_violet")); } }
            if (e < 0) { double v2 = nn(seed, x, z, 30, 9445); if (v2 > 0.86 && e > -120) w.fill(x, Y + 10 + (int) (v2 * 20), Y + 10 + (int) (v2 * 20) + (int) ((v2 - 0.86) * 40), z, k < 0.3 ? m("remote_stone") : v(Blocks.CALCITE)); return; }
            int g = Math.max(Y - (e < 8 ? 1 : 0), g(seed, x, z)), low = Y - 4 - (int) (Math.pow(e / 104, 0.8) * 62 + nn(seed, x, z, 9, 9446) * 12); w.fill(x, low, g - 4, z, k < 0.1 ? v(Blocks.CALCITE) : v(Blocks.TUFF)); w.fill(x, g - 3, g - 1, z, DIRT); w.set(x, g, z, GRASS);
            // 泉水流進的湖
            double lr = Math.hypot(a + 30, (b + 34) * 1.4) + (nn(seed, x, z, 14, 9447) - 0.5) * 10; if (lr < 30) { int dp = 1 + (int) ((30 - lr) * 0.3); w.fill(x, Y - dp, Y, z, WATER); w.fill(x, Y + 1, g + 4, z, AIR); w.set(x, Y - dp - 1, z, k < 0.08 ? v(Blocks.SEA_LANTERN) : v(Blocks.CLAY)); if (a == -30 && b == -34) { w.fill(x, Y - dp, Y + 5, z, m("remote_stone")); w.set(x, Y + 6, z, WATER); } return; }
            // 石屋：住著決定留下來的人
            for (int n = 0; n < 7; n++) { double an = n * 0.75 - 0.9; int hx = (int) (Math.cos(an) * 56) - 6, hz = (int) (Math.sin(an) * 50) - 5, p = a - hx, q = b - hz; if (p < -1 || q < -1 || p > 13 || q > 11) continue; if (p >= 0 && q >= 0 && p < 13 && q < 11) w.fill(x, Y - 3, Y, z, DIRT); w.fill(x, Y + 1, Y + 14, z, AIR); if (cottage(w, x, z, p, q, 13, 11, Y, 4, m("remote_stone"), v(Blocks.BIRCH_PLANKS), v(Blocks.DARK_PRISMARINE), PANE)) { if (q == 2 && p > 1 && p < 4) w.set(x, Y + 1, z, bed(Blocks.WHITE_BED, EAST, p == 3)); if (p == 9 && q == 2) w.set(x, Y + 1, z, m("table_wood")); if (p == 9 && q == 2) w.set(x, Y + 2, z, m("tea_set")); if (p == 9 && q == 4) w.set(x, Y + 1, z, seat("seat_wood", N)); if (p == 11 && q == 8) w.chest(x, Y + 1, z, WEST, h(seed, x, z, 9448)); if (p == 6 && q == 5) w.set(x, Y + 4, z, HUNG); } return; }
            // 卡爾在島的南端等你決定
            if (a == 6 && b == 70) { w.set(x, g, z, m("remote_stone")); w.set(x, g + 1, z, m("keeper_karl_lo")); w.set(x, g + 2, z, m("keeper_karl")); return; } if (a > -4 && a < 4 && b > 20 && b < 90) { w.set(x, g, z, k < 0.7 ? m("remote_stone") : GRASS); if (fm(b, 14) == 6 && Math.abs(a) == 3) { w.set(x, g + 1, z, m("remote_stone")); w.set(x, g + 2, z, LANTERN); } return; }
            if (b == 62 && a > 12 && a < 26 && fm(a, 3) == 0) { w.set(x, g + 1, z, seat("seat_wood", N)); return; }
            // 永遠吃不完的蘑菇
            int i = fd(x, 17), j = fd(z, 17), mx = i * 17 + 5 + ri(seed, i, j, 9449, 7), mz = j * 17 + 5 + ri(seed, i, j, 9450, 7); double md = Math.hypot(x - mx, z - mz); if (u(seed, i, j, 9451) < 0.4 && edge(seed, mx, mz) > 10 && Math.hypot(mx - X + 30, (mz - Z + 34) * 1.4) > 40 && Math.abs(mx - X) > 9 && Math.hypot(mx - X, mz - Z) < 40 + 200 * u(seed, i, j, 9452)) { boolean out = true; for (int n = 0; n < 7; n++) { double an = n * 0.75 - 0.9; if (Math.hypot(mx - X - Math.cos(an) * 56, mz - Z - Math.sin(an) * 50) < 15) out = false; } if (out) { int by = Math.max(Y, g(seed, mx, mz)), H = 5 + ri(seed, i, j, 9453, 6); double R = 3.6; if (md < 0.6) { w.fill(x, by + 1, by + H, z, v(Blocks.MUSHROOM_STEM)); } if (md < R) w.set(x, by + H + 1 - (md > 2.6 ? 1 : 0), z, u(seed, i, j, 9454) < 0.5 ? v(Blocks.BROWN_MUSHROOM_BLOCK) : v(Blocks.WARPED_WART_BLOCK)); if (md < 0.6) return; } }
            if (k < 0.5) w.set(x, g + 1, z, k < 0.02 ? v(Blocks.BROWN_MUSHROOM) : k < 0.035 ? v(Blocks.RED_MUSHROOM) : k < 0.05 ? v(Blocks.LILY_OF_THE_VALLEY) : v(Blocks.SHORT_GRASS));
        }
    }

    /** 900：八百公里長的床墊店。醒來永遠在正中央。 */
    static final class L900 extends Kit4 {
        static final int PX = 70, WD = 46, PZ = 3400, HALF = 1500;
        L900() { super("level_900"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, PX) * PX + 23, F + 1, fd(z, PZ) * PZ + PZ / 2); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, PX), a = fm(x, PX), b = fm(z, PZ) - PZ / 2, d = Math.abs(b); double k = u(seed, x, z, 9470), poor = d / (double) HALF; w.fill(x, 1, F - 1, z, STONE); w.set(x, 0, z, BEDROCK); int H = 6;
            if (a >= WD || d > HALF + 44) { w.fill(x, F, F + 14, z, b > HALF ? BRICK : m("lavender_wall")); return; }
            if (d > HALF) {      // 店外：南邊是安靜的巷子，北邊是封起來的街道
                int o = d - HALF; w.set(x, F, z, o < 12 ? m("sidewalk") : m("wet_asphalt")); if (o == 1) { w.fill(x, F + 1, F + 13, z, v(Blocks.BRICKS)); if (Math.abs(a - 23) < 16 && a != 23) w.fill(x, F + 1, F + 4, z, a == 22 || a == 24 ? AIR : GLASS); if (Math.abs(a - 23) < 18) w.fill(x, F + 5, F + 6, z, fm(a, 4) == 0 ? m("sale_sign") : v(Blocks.BLUE_CONCRETE)); return; }
                if (a == 0 || a == WD - 1 || o == 44) { w.fill(x, F + 1, F + 14, z, v(Blocks.BRICKS)); if (fm(a + o, 7) < 2 && o < 44) for (int f = 3; f < 13; f += 5) w.fill(x, F + f, F + f + 1, z, k < 0.4 ? m("warm_window") : v(Blocks.BLACK_STAINED_GLASS)); return; } if (o == 9 && fm(a, 14) == 7) { w.fill(x, F + 1, F + 6, z, IRON); w.set(x, F + 7, z, m("sodium_lamp")); return; }
                if (b > 0) { if (o == 30) w.fill(x, F + 1, F + 4, z, a > 18 && a < 26 ? AIR : IRON); int p = a - 30, q = o - 34; if (p >= 0 && p < 2 && q >= 0 && q < 3) w.set(x, F + 1, z, m("old_mattress")); else if (p == 3 && q == 1) w.set(x, F + 1, z, m("dim_bulb")); else if (p == 2 && q == 0) w.set(x, F + 1, z, m("beach_pillow")); else if (p == -1 && q == 2) w.set(x, F + 1, z, m("beach_pillow")); else if (p == 0 && q == 4) w.set(x, F + 1, z, m("brown_blanket")); else if (k < 0.02) w.set(x, F + 1, z, m("cardboard")); } else { if (o == 30) w.fill(x, F + 1, F + 8, z, v(Blocks.BRICKS)); else if (o > 14 && o < 22) car(w, x, F + 1, z, fm(o - 15, 9), fm(a, 9) - 1, dye(seed, a / 9, 0, 9471, Blocks.WHITE_CONCRETE, Blocks.BLACK_CONCRETE, Blocks.RED_CONCRETE), false, false, seed); } return; }
            w.set(x, F, z, fm(a, WD) > 19 && a < 27 ? v(Blocks.BROWN_TERRACOTTA) : m("grey_loop_carpet")); w.fill(x, F + 1, F + H, z, AIR); w.set(x, F + H + 1, z, fm(z, 9) < 2 && fm(a, 11) > 3 && fm(a, 11) < 8 && u(seed, a / 11 + i, fd(z, 9), 9472) > poor * 0.5 ? LAMP : WHITE); w.fill(x, F + H + 2, F + H + 4, z, WHITE);
            if (a == 0 || a == WD - 1) { w.fill(x, F + 1, F + H, z, m("lavender_wall")); if (fm(z, 5) == 2 && u(seed, a, fd(z, 5), 9473) > poor) w.set(x, F + 3 + ri(seed, a, z, 9474, 2), z, m("dream_catcher")); return; }
            // 一排排床墊；離中央越遠，枕頭和毯子越少
            int side = a < 20 ? a - 2 : a > 26 ? 43 - a : -1; if (side < 0) return; int row = fd(z, 6), q = fm(z, 6), col = side / 9, p = side % 9; if (col > 1 || p > 6 || q > 3) { if (p == 7 && q == 0 && col < 2 && u(seed, row * 9 + col, i * 2 + (a > 23 ? 1 : 0), 9475) > poor + 0.3) { w.set(x, F + 1, z, v(Blocks.SPRUCE_PLANKS)); w.set(x, F + 2, z, k < 0.6 ? m("sleep_lamp") : m("plush_turtle")); } return; }
            double t = u(seed, row * 9 + col, i * 2 + (a > 23 ? 1 : 0), 9476); if (t < 0.06) { if (q < 2 && p > 1 && p < 5) w.fill(x, F + 1, F + 3, z, m("empty_shelf")); return; } boolean dressed = t > 0.15 + poor * 1.1; if (poor > 0.7 && t < 0.4) { w.set(x, F + 1, z, m("old_mattress")); return; }
            BlockState sheet = dressed && p > 1 ? m("beach_sheet_" + new String[]{"blue", "white", "purple", "red", "green"}[(int) (t * 997) % 5]) : m("show_mattress"); w.set(x, F + 1, z, dressed && p == 0 && (q == 0 || q == 1 || q == 2 || q == 3) ? m("beach_pillow") : sheet); if (row % 40 == 0 && col == 0 && p == 3 && q == 1 && side < 9 && a < 10) w.chest(x, F + 1, z, EAST, h(seed, x, z, 9477));
        }
    }

    private EightHundreds4() {}
}
