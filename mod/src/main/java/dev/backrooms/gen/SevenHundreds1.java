package dev.backrooms.gen;

import static dev.backrooms.gen.G.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** Level 701–713。 */
final class SevenHundreds1 {
    /** 狄烏斯之野：起霧的田野，陽光照得到卻不暖。老爺鐘的時間都不對。 */
    static final class L701 extends Kit4 {
        static final int P = 900, Y = F + 22;
        L701() { super("level_701"); }
        static int g(long s, int x, int z) { return Y + (int) (nn(s, x, z, 90, 8200) * 16 + nn(s, x, z, 26, 8201) * 4); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 450, sz = fd(z, P) * P + 450 + 74; return at(sx, g(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int cx = fd(x, P) * P + 450, cz = fd(z, P) * P + 450, a = x - cx, b = z - cz, g = g(seed, x, z); double k = u(seed, x, z, 8202), r = Math.hypot(a, b); terr(w, x, z, g, GRASS, DIRT);
            // 刻著字的巨樹
            int ty = g(seed, cx, cz); if (r < 5.5 + (nn(seed, x, z, 4, 8203) - 0.5) * 3) { w.fill(x, ty - 6, ty + 34, z, v(Blocks.OAK_WOOD)); if (r > 3.5 && b > 3 && a == 0) w.set(x, ty + 3, z, SIGN); return; } double cr = Math.hypot(a, b) / (34 + nn(seed, x, z, 14, 8204) * 14); if (cr < 1) { int t = (int) (Math.sqrt(1 - cr * cr) * 18); for (int y = ty + 34 - t / 3; y < ty + 34 + t; y++) if (u(seed, x + y * 13, z, 8205) < 0.8) w.set(x, y, z, leaf(Blocks.OAK_LEAVES)); }
            // 用鐘堆起來的篝火，和旁邊那個不大的凹陷
            int fx = a - 170, fz = b + 150; double fr = Math.hypot(fx, fz); if (fr < 16) { int fy = g(seed, cx + 170, cz - 150); w.fill(x, fy + 1, fy + 14, z, AIR); w.set(x, fy, z, COARSE); if (fr < 5) { w.fill(x, fy + 1, fy + 1 + (int) ((5 - fr) * 1.2 * (0.5 + k)), z, k < 0.3 ? m("clock_face") : m("clock_wood")); if (fr < 3) w.set(x, fy + 2 + (int) ((5 - fr) * 1.2 * (0.5 + k)), z, v(Blocks.FIRE)); if (fr < 1) w.set(x, fy, z, v(Blocks.NETHERRACK)); } if (Math.abs(fx) < 4 && (fz == 8 || fz == -8)) w.set(x, fy + 1, z, m("clock_wood")); return; }
            int hx = a - 186, hz = b + 138; if (Math.hypot(hx, hz) < 3.2) { int hy = g(seed, cx + 186, cz - 138); w.fill(x, hy - 1, hy + 6, z, AIR); w.fill(x, hy - 8, hy - 2, z, v(Blocks.BONE_BLOCK)); w.set(x, hy - 2, z, k < 0.3 ? m("viscera") : v(Blocks.BONE_BLOCK)); return; }
            // 零散的老爺鐘
            int i = fd(x, 19), j = fd(z, 19), p = fm(x, 19) - 3 - ri(seed, i, j, 8206, 12), q = fm(z, 19) - 3 - ri(seed, i, j, 8207, 12); double t = u(seed, i, j, 8208); if (t < 0.42 && r > 12) { int by = g(seed, x - p, z - q); if (t < 0.34) { if (p == 0 && q == 0) { w.fill(x, by + 1, by + 2, z, m("clock_wood")); w.set(x, by + 2, z, m("clock_case")); w.set(x, by + 3, z, m("clock_face")); w.set(x, by + 4, z, v(Blocks.DARK_OAK_SLAB)); return; } } else if (q == 0 && p >= 0 && p < 3) { w.set(x, by + 1, z, p == 2 ? m("clock_face") : p == 1 ? m("clock_case") : m("clock_wood")); return; } }
            if (Outdoor2.tree(w, x, z, g, 62, 13, 0.3, Blocks.OAK_LOG, leaf(Blocks.OAK_LEAVES), seed, 8209, (s, u) -> Math.hypot(s - cx, u - cz) < 60 || Math.hypot(s - cx - 170, u - cz + 150) < 40 ? -60 : g(seed, s, u))) return;
            if (k < 0.62) w.set(x, g + 1, z, nn(seed, x, z, 24, 8210) > 0.62 && k < 0.3 ? v(Blocks.ALLIUM) : k < 0.5 ? v(Blocks.SHORT_GRASS) : v(Blocks.DEAD_BUSH));
        }
    }

    /** 萬象混剪：應該是一間有桌子和椅子的辦公室。應該。 */
    static final class L703 extends Kit4 {
        static final int C = 13;
        L703() { super("level_703"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, C) * C + 6, F + 1, fd(z, C) * C + 8); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, C), j = fd(z, C), a = fm(x, C), b = fm(z, C), t = ri(seed, i, j, 8220, 9); double k = u(seed, x, z, 8221), n = nn(seed, x, z, 7, 8222); BlockState[] wl = {m("beige_wall"), m("yellower_wallpaper"), m("sage_plaster"), m("club_wall"), m("purple_wallpaper"), m("bath_tile"), m("damp_concrete"), m("glitch_wall"), m("whiteout_quartz")}, fl = {m("grey_loop_carpet"), m("yellower_carpet"), m("office_checker"), PLANK, m("purple_carpet"), m("bath_tile"), m("ruin_concrete"), m("glitch_noise"), m("whiteout_quartz")};
            int hi = 4 + ri(seed, i, j, 8223, 9) * (t % 3 == 0 ? 3 : 1); w.fill(x, 1, F + 40, z, wl[t]); w.set(x, F, z, n > 0.78 ? m("glitch_violet") : fl[t]); boolean e = a == 0 || b == 0; if (e) { boolean open = a == 0 ? b > 4 && b < 8 : a > 4 && a < 8; if (a == 0 && b == 0) open = false; if (open) w.fill(x, F + 1, F + 3, z, AIR); else if (n > 0.7) w.fill(x, F + 1, F + 4, z, wl[(t + 1 + (int) (k * 8)) % 9]); return; }
            w.fill(x, F + 1, F + hi, z, AIR); if (fm(a, 4) == 2 && fm(b, 4) == 2) w.set(x, F + hi + 1, z, t == 7 ? m("glitch_green") : LAMP); if (n > 0.8) w.set(x, F + 1 + ri(seed, x, z, 8224, hi), z, m("glitch_noise"));
            boolean up = t == 3 || t == 8; int y = up ? F + hi : F + 1; if (b == 5 && a > 4 && a < 9) w.set(x, y, z, a == 5 || a == 8 ? v(Blocks.SPRUCE_FENCE) : m("table_wood")); if (b == 5 && a == 6) w.set(x, up ? y - 1 : y + 1, z, m("old_computer")); if (b == 7 && a == 6 && !up) w.set(x, F + 1, z, seat("seat_wood", N)); if (a == 11 && b == 11 && t < 3) w.chest(x, F + 1, z, N, h(seed, x, z, 8225)); if (t == 7 && a == 2 && b == 2) w.fill(x, F + 1, F + hi, z, m("media_missing")); if (t == 5 && a > 8 && b > 8) w.set(x, F, z, WATER);
        }
    }

    /** 雙島記：十公里長的霧中大橋。東邊有人在重建，西邊沒有人想去。 */
    static final class L705 extends Kit4 {
        static final int P = 3000, Z = 620, Y = F + 58, SL = F + 14;
        L705() { super("level_705"); }
        static int land(long s, int a, int b, int x, int z) { double c = a < -900 ? -1200 : 1050, R = a < -900 ? 260 : 420; double r = Math.hypot((a - c) / (a < -900 ? 1.0 : 1.3), b * 1.5) + (nn(s, x, z, 60, 8230) - 0.5) * 70; return (int) Math.max(-40, Math.min(60, (R - r) * 0.5)); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 1500 - 200 + ri(seed, x, z, 8231, 200), Y + 1, fd(z, Z) * Z + 310); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 1500, b = fm(z, Z) - 310, l = land(seed, a, b, x, z); double k = u(seed, x, z, 8232); int o = Math.abs(b); boolean west = a < -900, br = a > -980 && a < 680; int dev = a > 620 && l > 6 ? 1 : 0;
            if (dev == 1) city(w, x, z, a, b, k, seed); else if (l > 0) {      // 未開發區：叢林和斷崖
                int g = west ? Math.min(Y, SL + l) + (int) ((l > 40 ? 1 : 0) * nn(seed, x, z, 50, 8233) * 26) : SL + l * 7; g = Math.min(west ? 200 : Y, g); if (west && Math.abs(b) < 7 && a > -1000) g = Y; terr(w, x, z, g, west ? GRASS : STONE, DIRT); int fg = g; if (west && l > 12) { int i = fd(x, 46), j = fd(z, 46), p = fm(x, 46) - 20, q = fm(z, 46) - 20; if (u(seed, i, j, 8234) < 0.12 && Math.abs(p) < 5 && Math.abs(q) < 12) { int v2 = 6 - Math.abs(p); w.fill(x, fg + 1, fg + v2, z, Math.abs(p) == 4 || v2 == 0 ? m("tunnel_vine") : AIR); w.set(x, fg + 1 + v2, z, m("tunnel_vine")); if (p == 0 && q == 0) w.fill(x, fg + 1, fg + 3, z, m("glow_vine_hole")); return; } if (Outdoor2.tree(w, x, z, g, 11, 19, 0.7, Blocks.JUNGLE_LOG, leaf(Blocks.JUNGLE_LEAVES), seed, 8235, (s, t) -> { int c = fm(s, P) - 1500, d = fm(t, Z) - 310, e = land(seed, c, d, s, t); return e < 13 || Math.abs(d) < 12 && c > -1010 || u(seed, fd(s, 46), fd(t, 46), 8234) < 0.12 ? -60 : Math.min(200, Math.min(Y, SL + e) + (int) ((e > 40 ? 1 : 0) * nn(seed, s, t, 50, 8233) * 26)); })) return; if (k < 0.5) w.set(x, g + 1, z, k < 0.4 ? v(Blocks.FERN) : v(Blocks.SHORT_GRASS)); } }
            else { w.fill(x, 1, Math.max(1, SL + l), z, STONE); w.fill(x, Math.max(2, SL + l + 1), SL, z, WATER); }
            if (br && o <= 9) bridge(w, x, z, a, o, k, seed);
        }

        private void bridge(Writer w, int x, int z, int a, int o, double k, long seed) {
            w.set(x, Y, z, o < 7 ? m("asphalt") : m("metal_grating")); w.set(x, Y - 1, z, m("bridge_steel")); w.fill(x, Y + 1, Y + 5, z, AIR); if (o == 0 && fm(a, 9) < 5) w.set(x, Y, z, WHITE); if (o == 9) { w.set(x, Y + 1, z, v(Blocks.IRON_BARS)); int t = fm(a, 12), dg = t < 6 ? t : 12 - t; w.set(x, Y - 7, z, m("bridge_steel")); w.set(x, Y - 7 + dg, z, m("bridge_steel")); if (t == 0) w.fill(x, Y - 7, Y, z, m("bridge_steel")); } if (fm(a, 12) == 0) w.set(x, Y - 7, z, m("bridge_steel"));
            int s = fm(a, 300) - 150, cab = Math.abs(s) ; if (Math.abs(cab - 150) < 4 && o > 5) { if (o > 6) w.fill(x, 1, Y + 74, z, m("bridge_steel")); } if (Math.abs(cab - 150) < 3 && o <= 9) for (int y : new int[]{Y + 30, Y + 52, Y + 73}) w.fill(x, y, y + 2, z, m("bridge_steel")); if (o == 8) { int cy = Y + 4 + (int) (cab * cab / 325.0); w.fill(x, cy, cy + 1, z, m("oily_steel")); if (fm(a, 6) == 0) w.fill(x, Y + 1, cy - 1, z, CHAIN); } if (o == 6 && fm(a, 42) == 20) { w.fill(x, Y + 1, Y + 5, z, m("oily_steel")); w.set(x, Y + 6, z, m("sodium_lamp")); } if (o < 6 && u(seed, fd(a, 60), z, 8236) < 0.004) w.set(x, Y + 1, z, m("work_lamp"));
        }

        /** 開發區：越往東，重建得越少。 */
        private void city(Writer w, int x, int z, int a, int b, double k, long seed) {
            int zone = a < 860 ? 1 : a < 1040 ? 2 : a < 1200 ? 3 : 4; terr(w, x, z, Y, m("sidewalk"), STONE); int i = fd(a, 38), j = fd(b + 19, 38), p = fm(a, 38), q = fm(b + 19, 38); boolean road = p < 10 || q > 13 && q < 24 && Math.abs(b) < 6 || q < 10; if (Math.abs(b) < 6) road = true; double t = u(seed, i, j, 8240);
            if (zone == 2 && Math.hypot(a - 950, b - 110) < 46) { double r = Math.hypot(a - 950, b - 110); w.set(x, Y, z, r > 43 ? m("sidewalk") : v(Blocks.SMOOTH_QUARTZ)); if (r < 43) { w.fill(x, Y - 3, Y, z, WATER); } if (r < 3) w.fill(x, Y, Y + 14, z, m("brt_panel")); if (r < 6 && r > 5) w.set(x, Y + 14, z, m("brt_light")); return; }      // 杏仁水湖
            if (road) { w.set(x, Y, z, m("asphalt")); if (p == 5 && fm(b, 8) < 4 || q == 5 && fm(a, 8) < 4) w.set(x, Y, z, WHITE); if (zone > 2 && k < 0.02 * zone) w.fill(x, Y + 1, Y + 1 + (int) (k * 20), z, k < 0.03 ? COBBLE : GRAVEL); if (zone == 4 && p == 5 && q == 5 && t < 0.25) w.set(x, Y, z, m("rust_hatch")); return; }
            int c = p - 11, d = q - 11; if (c < 0 || d < 0 || c > 25 || d > 25) return; int fl = 3 + (int) (t * (zone == 1 ? 9 : 6)); double rot = nn(seed, x, z, 9, 8241); BlockState wall = zone == 1 && t < 0.5 ? m("brt_panel") : dye(seed, i, j, 8242, Blocks.RED_TERRACOTTA, Blocks.WHITE_TERRACOTTA, Blocks.LIGHT_GRAY_TERRACOTTA, Blocks.YELLOW_TERRACOTTA, Blocks.BROWN_TERRACOTTA), slab = zone < 3 ? QUARTZ : m("ruin_concrete");
            int top = zone > 2 ? (int) (fl * 5 * Math.min(1, 1.5 - rot * (zone == 4 ? 1.4 : 0.9))) : fl * 5; boolean ex = c == 0 || d == 0 || c == 25 || d == 25; for (int f = 0; f < fl; f++) { int y = Y + f * 5; if (y - Y > top) break; w.set(x, y, z, slab); if (ex) { int e = c == 0 || c == 25 ? d : c; w.fill(x, y + 1, y + 4, z, wall); if (fm(e, 5) > 1 && fm(e, 5) < 4) w.fill(x, y + 2, y + 3, z, zone > 2 && k < 0.6 ? AIR : GLASS); if (f == 0 && Math.abs(e - 12) < 2) w.fill(x, y + 1, y + 3, z, AIR); } else { if (c > 1 && c < 5 && d > 2 && d < 10) { int s = d - 3; w.fill(x, y + 1, y + 4, z, AIR); if (s < 5) w.set(x, y + 1 + s, z, stairs(Blocks.STONE_BRICK_STAIRS, S)); if (f > 0) w.set(x, y, z, AIR); if (s >= 5) w.set(x, y + 5, z, slab); continue; } if (fm(c, 7) == 3 && fm(d, 7) == 3 && zone < 3) w.set(x, y + 4, z, zone == 1 ? m("brt_light") : LAMP); if (zone == 1 && fm(c, 6) == 1 && d > 14 && fm(d, 4) == 0) w.fill(x, y + 1, y + 2, z, m("med_monitor")); if (zone == 2 && fm(c, 8) > 3 && fm(d, 9) > 4) w.set(x, y + 1, z, m("oily_steel")); if (zone > 2 && k < 0.05) w.set(x, y + 1, z, COBBLE); if (c == 20 && d == 3 && u(seed, i * 9 + f, j, 8243) < 0.25) w.chest(x, y + 1, z, S, h(seed, x + f, z, 8244)); } }
            if (zone < 3) { w.set(x, Y + fl * 5, z, slab); if (ex) w.set(x, Y + fl * 5 + 1, z, wall); if (zone == 1 && c == 12 && d == 12) w.fill(x, Y + fl * 5 + 1, Y + fl * 5 + 8, z, m("brt_light")); if (zone == 2 && Math.hypot(c - 5, d - 5) < 2.5) w.fill(x, Y + fl * 5, Y + fl * 5 + 22, z, v(Blocks.BRICKS)); }
        }
    }

    /** 雨一直下：有人看到草原，有人看到巷口。音樂停的時候，雨還在下。 */
    static final class L707 extends Kit4 {
        static final int P = 420, Y = F + 18;
        L707() { super("level_707"); }
        static int g(long s, int x, int z) { int c = Math.max(Math.abs(fm(x, P) - 210), Math.abs(fm(z, P) - 210)); return Y + (int) (Math.min(1, Math.max(0, (c - 74) / 40.0)) * nn(s, x, z, 80, 8250) * 18); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 210, sz = fd(z, P) * P + (u(seed, x, z, 8251) < 0.5 ? 210 : 6); return at(sx, g(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 210, b = fm(z, P) - 210, g = g(seed, x, z), m = Math.max(Math.abs(a), Math.abs(b)); double k = u(seed, x, z, 8252); terr(w, x, z, g, GRASS, DIRT); if (m > 70) { if (k < 0.55) w.set(x, g + 1, z, v(Blocks.SHORT_GRASS)); return; }
            w.set(x, Y, z, m("wet_asphalt")); int c = fm(a, 22), d = fm(b, 30); int bend = (int) (Math.sin(b / 14.0) * 1.5); int e = c + bend; boolean alley = e < 7 && e >= 0 || d < 5; if (alley) { if (k < 0.14) w.set(x, Y + 1, z, m("floor_puddle")); if (d == 14 && e >= 0 && e < 7) { w.set(x, Y + 7 - (e == 3 ? 1 : 0), z, e % 2 == 1 ? m("alley_lantern") : CHAIN); } if (d == 24 && e == 6 || d == 9 && e == 0) { w.set(x, Y + 1, z, v(Blocks.BARREL)); w.set(x, Y + 2, z, v(Blocks.FERN)); } return; }
            int f = 2 + ri(seed, fd(a, 22), fd(b, 30), 8253, 3), top = f * 5; boolean ex = e == 7 || e >= 21 || e < 0 || d == 5 || d == 29; BlockState wall = dye(seed, fd(a, 22), fd(b, 30), 8254, Blocks.DARK_OAK_PLANKS, Blocks.BRICKS, Blocks.BROWN_TERRACOTTA, Blocks.STRIPPED_SPRUCE_LOG); int o = e == 7 || e >= 21 || e < 0 ? d : e; for (int i = 0; i < f; i++) { int y = Y + i * 5; w.set(x, y, z, PLANK); if (ex) { w.fill(x, y + 1, y + 4, z, wall); if (fm(o, 5) > 1 && fm(o, 5) < 5) w.fill(x, y + 2, y + 3, z, u(seed, fd(a, 22) * 7 + i, fd(b, 30) * 5 + fd(o, 5), 8255) < 0.6 ? m("warm_window") : PANE); if (i == 0 && fm(o, 11) == 8) w.fill(x, y + 1, y + 2, z, AIR); } else if (i == 0 && fm(e, 6) == 1 && fm(d, 6) == 2) w.set(x, y + 1, z, m("reading_shelf")); } w.set(x, Y + top, z, v(Blocks.DEEPSLATE_TILES)); if (ex) w.set(x, Y + top + 1, z, v(Blocks.DEEPSLATE_TILE_SLAB));
        }
    }

    /** 永無白日：高得過分的旅館房間，和路燈跟大樓一樣高的停車場。 */
    static final class L708 extends Kit4 {
        static final int P = 520, G = 14, H = 170;
        L708() { super("level_708"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 68, G + H - 17, fd(z, P) * P + 90); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P), b = fm(z, P); double k = u(seed, x, z, 8260); w.fill(x, 0, G - 1, z, STONE); w.set(x, G, z, m("asphalt")); int p = a - 60, q = b - 60;
            if (p >= 0 && q >= 0 && p < 45 && q < 61) {      // 旅館：每一層都是同一種房間
                boolean ex = p == 0 || q == 0 || p == 44 || q == 60; for (int f = 0; f * 6 < H; f++) { int y = G + f * 6; w.set(x, y, z, v(Blocks.BROWN_TERRACOTTA)); w.fill(x, y + 1, y + 5, z, AIR); if (ex) { w.fill(x, y + 1, y + 5, z, v(Blocks.WHITE_CONCRETE)); int o = p == 0 || p == 44 ? q : p; if (fm(o, 15) > 2 && fm(o, 15) < 13) w.fill(x, y + 1, y + 4, z, GLASS); continue; } boolean hall = p > 19 && p < 25; if (hall) { w.set(x, y, z, v(Blocks.RED_TERRACOTTA)); if (p == 22 && fm(q, 12) == 6) w.set(x, y + 5, z, LAMP); if (q > 26 && q < 34 && p == 24) { w.fill(x, y + 1, y + 4, z, v(Blocks.IRON_BLOCK)); } if (q == 1 && p == 22) w.fill(x, y + 1, y + 4, z, ladder(S)); continue; } int c = p < 20 ? p : 44 - p, d = fm(q, 15); if (c == 19 || d == 0) { w.fill(x, y + 1, y + 5, z, m("beige_wall")); if (c == 19 && d == 7) w.fill(x, y + 1, y + 2, z, AIR); continue; } if (c > 8 && c < 13 && d > 0 && d < 3) w.set(x, y + 1, z, d == 1 ? v(Blocks.WHITE_WOOL) : v(Blocks.LIGHT_BLUE_WOOL)); if (c == 8 && d == 1) { w.set(x, y + 1, z, PLANK); w.set(x, y + 2, z, m("alley_lantern")); } if (c == 3 && d == 10) w.set(x, y + 1, z, seat("seat_red", p < 20 ? EAST : WEST)); if (c == 16 && d > 10) w.set(x, y + 1, z, m("table_wood")); if (c == 16 && d == 12) w.set(x, y + 2, z, m("static_tv")); if (c == 17 && d == 2 && u(seed, f, fd(q, 15) * 3 + (p < 20 ? 0 : 1), 8261) < 0.08) w.chest(x, y + 1, z, S, h(seed, x + f, z, 8262)); if (c == 10 && d == 8) w.set(x, y + 5, z, m("alley_lantern")); } w.set(x, G + H + 4, z, WHITE); if (ex) w.fill(x, G + H + 5, G + H + 6, z, WHITE); return; }
            if (a > 160 && a < 440 && b > 30 && b < 430) {      // 沒有車的停車場
                int c = fm(a - 160, 20), d = fm(b, 40); if (c < 14 && d > 6 && d < 34 && fm(b, 4) == 0) w.set(x, G, z, WHITE); int lx = fm(a - 160, 70) - 35, lz = fm(b, 80) - 40; if (Math.abs(lx) < 2 && Math.abs(lz) < 2) w.fill(x, G + 1, G + 120, z, WHITE); if (Math.abs(lz) < 2 && Math.abs(lx) < 14) w.fill(x, G + 120, G + 121, z, Math.abs(lx) > 7 ? m("pale_lamp") : WHITE); return; }
            int fx = a - 480, r = Math.abs(fx); int by = 215 + (int) (b * 0.03), cz = b - 250; if (r < 5 && Math.abs(cz) < 26 || Math.abs(cz) < 5 && r < 27 || Math.abs(cz + 22) < 3 && r < 10) { boolean body = r < 4 && Math.abs(cz) < 26; int v2 = body ? (int) Math.sqrt(16 - r * r) : 0; w.fill(x, by - v2, by + v2, z, WHITE); if (r == 0 && Math.abs(cz + 22) < 4) w.fill(x, by, by + 11, z, v(Blocks.LIGHT_BLUE_CONCRETE)); if (r == 26) w.set(x, by, z, r == fx ? m("red_bulb") : m("pale_lamp")); }      // 起飛的飛機
            int i = fd(x, 40), j = fd(z, 40), s = fm(x, 40), t = fm(z, 40); if ((a < 40 || b > 450 || a > 460) && s < 30 && t < 30 && u(seed, i, j, 8263) < 0.55) tower(w, x, z, s, t, 30, 30, G, 8 + ri(seed, i, j, 8264, 26), 5, v(Blocks.GRAY_CONCRETE), GRAY, u(seed, i, j, 8265) < 0.4 ? v(Blocks.YELLOW_STAINED_GLASS) : v(Blocks.BLUE_STAINED_GLASS)); else if (s == 34 && t == 10) { w.fill(x, G + 1, G + 8, z, WHITE); w.set(x, G + 9, z, m("pale_lamp")); }
        }
    }

    /** 環戒：浮在廢墟上空的銀色圓環。它在看你選什麼。 */
    static final class L710 extends Kit4 {
        static final int P = 520, G = F + 8, Y = 168, R = 61;
        L710() { super("level_710"); }
        static int g(long s, int a, int b, int x, int z) { return G + (int) (nn(s, x, z, 70, 8270) * 20 * Math.min(1, Math.hypot(a, b) / 160)); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 260 + R, Y + 1, fd(z, P) * P + 260 + 5); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 260, b = fm(z, P) - 260, g = g(seed, a, b, x, z); double k = u(seed, x, z, 8271), r = Math.hypot(a, b), th = Math.atan2(b, a); terr(w, x, z, g, k < 0.5 ? GRASS : COARSE, DIRT);
            double d = r - R; if (Math.abs(d) < 7.5) {      // 內圈是走廊，每一段長得像不同的層級
                int v2 = (int) Math.sqrt(56 - d * d); w.fill(x, Y + 2 - v2, Y + 3 + v2, z, Math.abs(Math.abs(d) - 7) < 0.6 ? m("ring_inlay") : m("ring_silver")); if (Math.abs(d) < 5) { int seg = fm((int) Math.floor((th + Math.PI) / (Math.PI / 6)), 12); BlockState[] fl = {m("yellower_carpet"), GRASS, m("bath_tile"), v(Blocks.SNOW_BLOCK), m("damp_concrete"), v(Blocks.SAND), m("ring_silver"), v(Blocks.RED_WOOL), PLANK, m("asphalt"), m("sky_grass"), m("ring_silver")}; w.set(x, Y, z, fl[seg]); w.fill(x, Y + 1, Y + 6, z, AIR); w.set(x, Y + 7, z, fm(a + b, 7) == 0 ? LAMP : m("ring_silver")); if (seg == 1 && k < 0.3) w.set(x, Y + 1, z, v(Blocks.SHORT_GRASS)); if (seg == 3 && k < 0.6) w.set(x, Y + 1, z, v(Blocks.SNOW)); if (seg == 5 && k < 0.04) w.set(x, Y + 1, z, v(Blocks.DEAD_BUSH)); if (seg == 0 && d > 3.5) w.fill(x, Y + 1, Y + 6, z, m("yellower_wallpaper")); if (seg == 9 && Math.abs(d) < 0.7 && fm(b, 5) < 3) w.set(x, Y, z, WHITE); }
                boolean card = Math.abs(a) < 4 || Math.abs(b) < 4; if (card && d < -5 && d > -8) w.fill(x, Y + 2, Y + 5, z, GLASS); int o = Math.abs(a) < 6 ? a : b; if (card && d > 2.6 && d < 4.4) { if (b < -40 && a > -4) w.set(x, Y + 1, z, a == 0 ? v(Blocks.LECTERN) : m("table_wood")); if (a > 40 && b > 1) w.set(x, Y + 1, z, b == 3 ? m("fridge_photos") : v(Blocks.BARREL)); if (b > 40) w.set(x, Y + 1, z, a == 2 ? m("spotless_toilet") : v(Blocks.WHITE_WOOL)); if (a < -40 && b == 0) w.set(x, Y + 1, z, m("offering_box")); if (a < -40 && b == 3) w.chest(x, Y + 1, z, EAST, h(seed, x, z, 8272)); } }
            // 廢墟：朝聖者之路
            boolean path = Math.abs(a) < 4 && Math.abs(b) < 230; if (path) w.set(x, g, z, k < 0.6 ? v(Blocks.CRACKED_STONE_BRICKS) : COBBLE); int q = fm(b, 38); if (Math.abs(b) < 230 && Math.abs(a) < 9 && q < 3) { int o = Math.abs(a), top = round(a, 8.5, 9); boolean broken = u(seed, fd(b, 38), 0, 8273) < 0.45; if (o > 5) w.fill(x, g + 1, g + (broken && a > 0 ? 4 : top), z, v(Blocks.MOSSY_STONE_BRICKS)); else if (!broken) w.fill(x, g + round(a, 5.5, 8) + 1, g + top, z, v(Blocks.STONE_BRICKS)); if (o == 6 && q == 1) w.set(x, g + 2, z, m("pilgrim_carving")); return; }
            int i = fd(x, 15), j = fd(z, 15), p = fm(x, 15), s = fm(z, 15); double t = u(seed, i, j, 8274); if (r < 190 && !path && t < 0.4) { if (t < 0.22) { if (Math.hypot(p - 7, s - 7) < 1.6) w.fill(x, g + 1, g + 2 + (int) (t * 60), z, v(Blocks.CHISELED_STONE_BRICKS)); } else if (s == 4 && p < 11 || p == 11 && s > 3) w.fill(x, g + 1, g + 1 + (int) (nn(seed, x, z, 5, 8275) * 7), z, k < 0.5 ? v(Blocks.MOSSY_COBBLESTONE) : v(Blocks.STONE_BRICKS)); } else if (k < 0.25) w.set(x, g + 1, z, v(Blocks.SHORT_GRASS));
        }
    }

    /** 墮棄列島：一萬五千座島，每一座都有船或飛機爛在上面。 */
    static final class L711 extends Kit4 {
        static final int P = 260, Y = F + 34;
        L711() { super("level_711"); }
        static double[] isle(long s, int i, int j) { boolean big = fm(i, 6) == 3 && fm(j, 6) == 3; return new double[]{i * P + (big ? 130 : 70 + ri(s, i, j, 8280, 120)), j * P + (big ? 130 : 70 + ri(s, i, j, 8281, 120)), big ? 230 : 26 + u(s, i, j, 8282) * 52, big ? 74 : 6 + u(s, i, j, 8283) * 9}; }
        static int g(long s, int x, int z) { double best = -15 + nn(s, x, z, 40, 8284) * 6; for (int i = fd(x, P) - 1; i <= fd(x, P) + 1; i++) for (int j = fd(z, P) - 1; j <= fd(z, P) + 1; j++) { double[] c = isle(s, i, j); double r = Math.hypot(x - c[0], z - c[1]) + (nn(s, x, z, 34, 8285) - 0.5) * 34; double v = r < c[2] ? 1 + Math.min(c[3], (c[2] - r) * (c[3] > 50 ? 0.45 + nn(s, x, z, 26, 8286) * 0.5 : 0.2)) : -(r - c[2]) * 0.32; best = Math.max(best, v); } return Y + (int) Math.floor(best); }
        @Override public BlockPos spawn(int x, int z, long seed) { int i = fd(x, P * 6) * 6 + 2, j = fd(z, P * 6) * 6 + 2; double[] c = isle(seed, i, j); int sx = (int) c[0], sz = (int) c[1]; return at(sx, g(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int g = g(seed, x, z); double k = u(seed, x, z, 8287); boolean high = g > Y + 12; terr(w, x, z, g, g <= Y + 3 ? v(Blocks.SAND) : high ? k < 0.5 ? GRASS : v(Blocks.SANDSTONE) : k < 0.35 ? GRASS : v(Blocks.SAND), v(Blocks.SANDSTONE)); if (g < Y) { w.fill(x, g + 1, Y, z, WATER); if (k < 0.03 && g < Y - 8) w.fill(x, g + 1, Math.min(Y - 1, g + 3 + (int) (k * 260)), z, v(Blocks.KELP_PLANT)); }
            if (high) { for (int l = 0; l < 3; l++) { double c = Math.abs(nn(seed, x, z + l * 77, 30, 8288 + l) - 0.5); int f = Y + 1 + l * 13; if (c < 0.05 && f + 6 < g + 1) { w.fill(x, f + 1, f + 4 + (int) (k * 2), z, AIR); if (l == 0 && c < 0.02 && u(seed, fd(x, 40), fd(z, 40), 8292) < 0.2 && fm(x, 40) == 20) w.fill(x, f + 1, f + 3, z, m("cave_mouth")); if (k < 0.012) w.set(x, f + 1, z, m("work_lamp")); } } }
            int i = fd(x, P), j = fd(z, P); double[] c = isle(seed, i, j); int kind = ri(seed, i, j, 8293, 3); double ox = x - c[0] - c[2] * 0.75, oz = z - c[1] - 8;
            if (c[3] < 50) { int by = Math.max(Y - 3, Math.min(Y + 6, g(seed, (int) (c[0] + c[2] * 0.75), (int) c[1] + 8))); if (kind == 0) { if (ship(w, x, z, ox, oz, by, k, seed)) return; } else if (kind == 1) { if (plane(w, x, z, (int) ox, (int) oz, by + 1, k, seed)) return; } else if (steamer(w, x, z, ox, oz, by, k, seed)) return; }
            if (g > Y + 1 && palm(w, x, z, 11, high ? 0.5 : 0.35, seed, 8294, (s, t) -> { int q = g(seed, s, t); return q > Y + 1 ? q : -60; })) { return; } if (g > Y + 1 && k > 0.994) w.set(x, g + 1, z, m("amber_fruit")); else if (g > Y + 3 && k < 0.2) w.set(x, g + 1, z, v(Blocks.SHORT_GRASS));
        }

        /** 十五世紀的木帆船，側躺著。 */
        private boolean ship(Writer w, int x, int z, double a, double b, int y, double k, long seed) { if (Math.abs(a) > 25 || Math.abs(b) > 9) return false; double hw = 7.5 * Math.sqrt(Math.max(0, 1 - Math.pow(a / 24, 2))); if (Math.abs(b) >= hw) return Math.abs(b) < 1 && Math.abs(a) < 25; double t = Math.abs(b) / hw; int lo = y + (int) (t * t * t * 7); boolean gone = nn(seed, x, z, 6, 8295) > 0.72; BlockState p = k < 0.5 ? m("soaked_plank") : v(Blocks.SPRUCE_PLANKS); w.fill(x, lo + 1, y + 16, z, AIR); w.fill(x, lo, lo + 1, z, p); if (t > 0.78 && !gone) w.fill(x, lo, y + 9, z, p); if (!gone && t < 0.8) w.set(x, y + 7, z, v(Blocks.SPRUCE_PLANKS)); if (Math.abs(b) < 1 && fm((int) a + 25, 15) == 8) w.fill(x, y + 2, y + 24, z, v(Blocks.SPRUCE_LOG)); if ((int) a == -10 && (int) b == 2) w.chest(x, y + 2, z, S, h(seed, x, z, 8296)); if ((int) a == 6 && (int) b == -3) w.set(x, y + 2, z, v(Blocks.BARREL)); return true; }

        private boolean plane(Writer w, int x, int z, int a, int b, int y, double k, long seed) { int o = Math.abs(b), l = Math.abs(a); if (l < 13 && o < 3) { boolean e = o == 2 || a == -12 || a == 12; w.set(x, y, z, m("riveted_hull")); w.fill(x, y + 1, y + 3, z, e ? k < 0.15 ? AIR : m("riveted_hull") : AIR); w.set(x, y + 4, z, k < 0.2 ? AIR : m("riveted_hull")); if (o == 2 && fm(a, 4) == 1) w.set(x, y + 2, z, PANE); if (a == 10 && o == 0) w.set(x, y + 1, z, m("launch_seat")); if (a == 11 && o < 2) w.set(x, y + 1, z, m("station_console")); if (a == 12 && o < 2) w.set(x, y + 2, z, GLASS); if (a == -8 && b == 0) w.chest(x, y + 1, z, EAST, h(seed, x, z, 8297)); if (a == 13 && o == 0) w.set(x, y + 2, z, v(Blocks.IRON_BLOCK)); return true; } if (a > 0 && a < 6 && o < 17 && !(b > 6 && k < 0.5)) { w.set(x, y + 1, z, m("riveted_hull")); return true; } if (a < -9 && a > -13 && o < 7) { w.set(x, y + 3, z, m("riveted_hull")); return true; } return false; }

        private boolean steamer(Writer w, int x, int z, double a, double b, int y, double k, long seed) { if (Math.abs(a) > 38 || Math.abs(b) > 8) return false; double hw = 7.4 * Math.sqrt(Math.max(0, 1 - Math.pow(Math.max(0, Math.abs(a) - 18) / 20, 2))); if (Math.abs(b) >= hw) return false; double t = Math.abs(b) / hw; int lo = y - 2 + (int) (t * t * 5); if (a > 2 && a < 7) return false; boolean e = t > 0.82; w.fill(x, lo, y + 11, z, e ? k < 0.08 ? AIR : m("riveted_hull") : AIR); w.fill(x, lo, lo + 1, z, m("riveted_hull")); if (!e) { w.set(x, y + 4, z, m("metal_grating")); if (k < 0.9) w.set(x, y + 10, z, m("ferry_deck")); if (Math.abs(b) < 4 && a < -8 && a > -20) { w.fill(x, y + 11, y + 15, z, Math.abs(b) > 2.6 || a < -18.5 || a > -9.5 ? v(Blocks.WHITE_CONCRETE) : AIR); w.set(x, y + 16, z, WHITE); } if (Math.hypot(a - 15, b) < 2.4) w.fill(x, y + 11, y + 21, z, v(Blocks.RED_CONCRETE)); if ((int) a == 20 && (int) b == 1) w.chest(x, y + 5, z, S, h(seed, x, z, 8298)); } return true; }
    }

    /** C-712：走不出去的山丘。離山頂越遠，就會從另一邊走回來。 */
    static final class L712 extends Kit4 {
        static final int P = 460, Y = F + 14;
        L712() { super("level_712"); }
        static int g(long s, int x, int z) { double r = Math.hypot(fm(x, P) - 230, fm(z, P) - 230); return Y + (int) (Math.max(0, 1 - r / 235) * 84 * (0.86 + nn(s, x, z, 50, 8300) * 0.28)) + (int) (nn(s, x, z, 28, 8301) * 4); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 230 + (int) (Math.cos(x) * 170), sz = fd(z, P) * P + 230 + (int) (Math.sin(x) * 170); return at(sx, g(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 230, b = fm(z, P) - 230, g = g(seed, x, z); double k = u(seed, x, z, 8302), r = Math.hypot(a, b); terr(w, x, z, g, GRASS, DIRT); if (r < 5) { int ty = g(seed, x - a, z - b); w.fill(x, ty + 1, ty + 9, z, AIR); w.fill(x, ty - 4, ty, z, GRASS); if (b == 0 && Math.abs(a) < 2) { if (a == 0) exit(w, x, ty + 1, z, "wooden"); else w.fill(x, ty + 1, ty + 3, z, v(Blocks.OAK_LOG)); if (a == 0) w.set(x, ty + 3, z, v(Blocks.OAK_LOG)); } return; }
            if (r < 34 && k < 0.42) { w.set(x, g + 1, z, v(Blocks.SUNFLOWER)); w.set(x, g + 2, z, v(Blocks.SUNFLOWER).setValue(net.minecraft.world.level.block.DoublePlantBlock.HALF, net.minecraft.world.level.block.state.properties.DoubleBlockHalf.UPPER)); return; }
            boolean wooded = a > 60; if (Outdoor2.tree(w, x, z, g, wooded ? 17 : 52, 9, wooded ? 0.6 : 0.5, Blocks.OAK_LOG, AIR, seed, wooded ? 8303 : 8304, (s, t) -> { int c = fm(s, P) - 230, d = fm(t, P) - 230; return Math.hypot(c, d) < 44 || (c > 60) != wooded ? -60 : g(seed, s, t); })) { w.set(x, g + 9, z, v(Blocks.OAK_LOG)); return; } if (k < 0.4) w.set(x, g + 1, z, v(Blocks.SHORT_GRASS));
        }
    }

    /** 事出他處：所有的路都廢棄了，樹從柏油裡長出來。 */
    static final class L713 extends Kit4 {
        static final int P = 640, Y = F + 20;
        L713() { super("level_713"); }
        static double bx(int z) { return Math.sin(z / 90.0) * 26; }
        /** 0 = 荒野，1 = 馬路，2 = 鐵路，3 = 運河，4 = 村子。 */
        static int kind(int x, int z) { int a = fm(x, P), b = fm(z, P); double r = a - 160 - bx(z), t = b - 420 - Math.sin(x / 80.0) * 20, c = a - 480 - Math.sin(z / 70.0) * 18; return Math.abs(r) < 6 ? 1 : Math.abs(t) < 5 ? 2 : Math.abs(c) < 9 ? 3 : a > 185 && a < 300 && b > 100 && b < 330 ? 4 : 0; }
        static int g(long s, int x, int z) { int a = fm(x, P), b = fm(z, P); double d = Math.min(Math.abs(a - 160 - bx(z)), Math.min(Math.abs(b - 420 - Math.sin(x / 80.0) * 20), Math.abs(a - 480 - Math.sin(z / 70.0) * 18))); if (a > 160 && a < 310 && b > 90 && b < 340) d = 0; return Y + (int) (Math.min(1, Math.max(0, (d - 12) / 40)) * nn(s, x, z, 60, 8310) * 20); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sz = fd(z, P) * P + 200; return at(fd(x, P) * P + 160 + (int) bx(sz), Y + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P), b = fm(z, P), g = g(seed, x, z), t = kind(x, z); double k = u(seed, x, z, 8311), n = nn(seed, x, z, 9, 8312); terr(w, x, z, g, GRASS, DIRT);
            if (t == 1) { if (n < 0.52) w.set(x, Y, z, m("asphalt")); else if (n < 0.6) w.set(x, Y, z, COARSE); if (n >= 0.52 && k < 0.5) w.set(x, Y + 1, z, k < 0.3 ? v(Blocks.SHORT_GRASS) : v(Blocks.FERN)); int cz = fm(z, 210) - 100, cx = (int) (a - 160 - bx(z)); if (cz >= 0 && cz < 9 && cx > -5 && cx < 1) car(w, x, Y, z, cx + 4, cz, dye(seed, fd(z, 210), 1, 8313, PAINT), false, true, seed); }
            else if (t == 2) { double o = b - 420 - Math.sin(x / 80.0) * 20; if (Math.abs(Math.abs(o) - 2) < 0.6) w.set(x, Y + 1, z, v(Blocks.IRON_BLOCK)); else if (fm(x, 3) == 0 && Math.abs(o) < 4) w.set(x, Y, z, v(Blocks.SPRUCE_PLANKS)); else w.set(x, Y, z, GRAVEL); int s = fm(x, 640) - 300; if (s >= 0 && s < 72 && Math.abs(o) < 3) { w.fill(x, Y + 1, Y + 2, z, fm(s, 18) > 1 ? m("loco_wheel") : AIR); if (fm(s, 18) > 1) w.fill(x, Y + 3, Y + (s < 18 ? 7 : 5), z, s < 18 ? m("riveted_hull") : v(Blocks.BROWN_TERRACOTTA)); } if (k < 0.25 && !(s >= 0 && s < 72)) w.set(x, Y + 1 + (Math.abs(Math.abs(o) - 2) < 0.6 ? 1 : 0), z, v(Blocks.SHORT_GRASS)); }
            else if (t == 3) { double o = Math.abs(a - 480 - Math.sin(z / 70.0) * 18); if (o > 7.5) w.set(x, Y, z, v(Blocks.MOSSY_STONE_BRICKS)); else { w.fill(x, Y - 3, Y, z, AIR); w.set(x, Y - 4, z, k < 0.5 ? v(Blocks.MOSS_BLOCK) : GRASS); if (n > 0.6) w.set(x, Y - 3, z, WATER); else if (k < 0.7) w.set(x, Y - 3, z, v(Blocks.FERN)); int s = fm(z, 150) - 60; if (s == 0 || s == 30) w.fill(x, Y - 3, Y + 1, z, o < 1 ? AIR : v(Blocks.DARK_OAK_PLANKS)); if (s > 40 && s < 58 && o < 3) w.fill(x, Y - 3, Y - 2, z, m("soaked_plank")); } }
            else if (t == 4) { village(w, x, z, a - 186, b - 100, k, n, seed); return; }
            int ch = u(seed, fd(x, 170), fd(z, 170), 8314) < 0.35 ? 1 : 0; double cr = Math.hypot(fm(x, 170) - 85, fm(z, 170) - 85); if (ch == 1 && t == 0 && cr < 9) { int cy = g(seed, fd(x, 170) * 170 + 85, fd(z, 170) * 170 + 85); if (cr < 1.3) w.fill(x, cy - 3, cy + 8, z, v(Blocks.CHERRY_LOG)); int h = (int) (Math.sqrt(81 - cr * cr) * 0.6); w.fill(x, cy + 9 - h / 3, cy + 8 + h, z, leaf(Blocks.CHERRY_LEAVES)); if (cr >= 1.3 && k < 0.5) w.set(x, g + 1, z, v(Blocks.PINK_PETALS)); return; }
            if (Outdoor2.tree(w, x, z, g, 9, 15, 0.62, Blocks.OAK_LOG, leaf(Blocks.OAK_LEAVES), seed, 8315, (s, u) -> kind(s, u) != 0 || u(seed, fd(s, 170), fd(u, 170), 8314) < 0.35 && Math.hypot(fm(s, 170) - 85, fm(u, 170) - 85) < 13 ? -60 : g(seed, s, u))) return; if (t == 0 && k < 0.5) w.set(x, g + 1, z, k < 0.25 ? v(Blocks.FERN) : v(Blocks.SHORT_GRASS));
        }

        /** 沒有人的村子：灰色的樓、釘死的屋、一棟像城裡的房子。 */
        private void village(Writer w, int x, int z, int a, int b, double k, double n, long seed) {
            int i = fd(a, 38), j = fd(b, 32), p = fm(a, 38) - 6, q = fm(b, 32) - 6, id = ri(seed, i + fd(x, P) * 5, j + fd(z, P) * 7, 8316, 5); if (p < 0 || q < 0 || p >= 24 || q >= 18) { if (k < 0.5) w.set(x, Y + 1, z, v(Blocks.SHORT_GRASS)); return; } int fl = id == 0 ? 3 : id == 1 ? 4 : 1; BlockState wall = id == 0 ? v(Blocks.LIGHT_GRAY_CONCRETE) : id == 1 ? BRICK : id == 2 ? m("grey_boards") : id == 3 ? v(Blocks.WHITE_TERRACOTTA) : v(Blocks.MOSSY_COBBLESTONE); boolean ex = p == 0 || q == 0 || p == 23 || q == 17; double rot = nn(seed, x, z, 7, 8317);
            for (int f = 0; f < fl; f++) { int y = Y + f * 5; w.set(x, y, z, rot > 0.8 ? AIR : PLANK); w.fill(x, y + 1, y + 4, z, AIR); if (f == 0) w.set(x, y, z, rot > 0.7 ? COARSE : PLANK); if (ex) { if (rot > 0.75 && f == fl - 1) continue; w.fill(x, y + 1, y + 4, z, rot > 0.6 && k < 0.4 ? v(Blocks.MOSSY_COBBLESTONE) : wall); int o = p == 0 || p == 23 ? q : p; if (fm(o, 6) > 2 && fm(o, 6) < 5) w.fill(x, y + 2, y + 3, z, id == 2 ? v(Blocks.SPRUCE_PLANKS) : k < 0.5 ? AIR : PANE); if (f == 0 && q == 17 && p == 12) { if (id == 0) exit(w, x, y + 1, z, "metal"); else if (id == 1) exit(w, x, y + 1, z, "white"); else if (id == 2) { exit(w, x, y + 1, z, "wooden"); w.set(x, y + 3, z, v(Blocks.SPRUCE_PLANKS)); } else w.fill(x, y + 1, y + 2, z, AIR); } } else { if (p == 12 && q > 3 && q < 13) w.fill(x, y + 1, y + 4, z, wall); if (p == 3 && q == 3) w.set(x, y + 1, z, m("reading_shelf")); if (p == 18 && q > 2 && q < 5) w.set(x, y + 1, z, m("old_mattress")); if (p == 20 && q == 14 && f == 0) w.chest(x, y + 1, z, N, h(seed, x, z, 8318)); if (p == 6 && q == 9) w.set(x, y + 1, z, m("table_wood")); if (k < 0.08) w.set(x, y + 1, z, v(Blocks.FERN)); } } if (rot < 0.7) w.set(x, Y + fl * 5, z, v(Blocks.DEEPSLATE_TILES)); if (ex && k < 0.35) w.set(x, Y + fl * 5 + 1, z, leaf(Blocks.OAK_LEAVES));
        }
    }

    private SevenHundreds1() {}
}
