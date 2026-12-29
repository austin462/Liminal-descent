package dev.backrooms.gen;

import static dev.backrooms.gen.G.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** Level 901–912。 */
final class NineHundreds2 {
    static BlockState gray(String s) { return Kit.m("gray_" + s); }
    /** 兩格高的人像。 */
    static void who(Writer w, int x, int y, int z, String id) { w.set(x, y, z, Kit.m(id + "_lo")); w.set(x, y + 1, z, Kit.m(id)); }

    /** 沒有顏色的世界：森林正中央有一座山洞，外圍是山丘、河流和煤煙工廠。 */
    static final class L901 extends Kit4 {
        static final int P = 720, C = 360, G0 = F + 16;
        L901() { super("level_901"); }
        static int g(long seed, int x, int z) {
            double r = Math.hypot(fm(x, P) - C, fm(z, P) - C), n = nn(seed, x, z, 90, 9501), far = Math.min(1, Math.max(0, (r - 130) / 90)); int riv = Math.abs(fm(z, P) - 40 - (int) (Math.sin(x * 6.2832 / P) * 24)); double g = G0 + (n - 0.5) * 8 + far * (n * n * 46 - 8);
            int fx = fm(x + 180, P / 2) - C / 2, fz = fm(z, P) - 170; if (Math.abs(fx) < 60 && fz > -70 && fz < 60) return G0; if (riv < 26) g = Math.min(g, F + 3 + riv * 0.8); return (int) g; }
        @Override public BlockPos spawn(int x, int z, long seed) { int X = fd(x, P) * P + C, Z = fd(z, P) * P + C + 78; return at(X, g(seed, X, Z) + 1, Z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - C, b = fm(z, P) - C, g = g(seed, x, z); double r = Math.hypot(a, b), k = u(seed, x, z, 9502);
            // 森林中央的岩丘：寬闊的山洞一路往下
            if (r < 34) { int top = G0 + (int) (26 * Math.sqrt(Math.max(0, 1 - r * r / 1156)) + nn(seed, x, z, 7, 9503) * 4); terr(w, x, z, top, k < 0.4 ? gray("turf") : v(Blocks.STONE), v(Blocks.STONE)); int y = b < 0 ? G0 - 33 : G0 - 33 + b, hw = 8; double d = Math.abs(a) + nn(seed, x, z, 9, 9504) * 3; if (b > -12 && d < hw) { w.fill(x, y + 1, y + round(d, hw, 4), z, AIR); w.set(x, y, z, k < 0.5 ? gray("soil") : v(Blocks.COBBLESTONE)); if (k < 0.03) w.set(x, y + 1, z, v(Blocks.COBBLESTONE)); } return; }
            if (g < F + 6) { terr(w, x, z, g, gray("soil"), gray("soil")); w.fill(x, g + 1, F + 6, z, WATER); return; }
            int fx = fm(x + 180, P / 2) - C / 2, fz = fm(z, P) - 170;
            if (Math.abs(fx) < 58 && fz > -68 && fz < 58) { terr(w, x, z, G0, k < 0.3 ? gray("soil") : k < 0.36 ? GRAVEL : gray("turf"), gray("soil")); factory(w, x, z, fx, fz, seed, k); return; }
            // 村莊和教堂
            int vx = fm(x, P) - 560, vz = fm(z, P) - 520;
            terr(w, x, z, g, k < 0.12 ? gray("soil") : gray("turf"), k < 0.05 ? gray("seam") : gray("soil"));
            if (Math.abs(vx) < 70 && Math.abs(vz) < 60) { int cx = fd(vx, 22), cz = fd(vz, 24), p = fm(vx, 22) - 4, q = fm(vz, 24) - 5; int X = x - p, Z = z - q, gg = g(seed, X + 5, Z + 5); if (cx == 0 && cz == 0) { church(w, x, z, p + 1, q + 3, gg); return; } if (u(seed, cx, cz, 9505) < 0.7 && p > -2 && q > -2 && p < 13 && q < 12) { w.fill(x, gg + 1, gg + 14, z, AIR); if (cottage(w, x, z, p, q, 12, 11, gg, 4, v(Blocks.LIGHT_GRAY_CONCRETE_POWDER), v(Blocks.POLISHED_ANDESITE), v(Blocks.GRAY_CONCRETE), v(Blocks.GRAY_STAINED_GLASS))) { if (p == 2 && q == 2) w.chest(x, gg + 1, z, S, h(seed, x, z, 9506)); if (p == 8 && q == 3) w.set(x, gg + 1, z, v(Blocks.POLISHED_ANDESITE)); } return; } }
            boolean forest = r < 190;
            if (Outdoor2.tree(w, x, z, g, forest ? 8 : 34, forest ? 19 : 11, forest ? 0.8 : 0.5, gray("log").getBlock(), r < 110 ? gray("leaves") : AIR, seed, forest ? 9507 : 9510, (s, t) -> { double q = Math.hypot(fm(s, P) - C, fm(t, P) - C); int gg = g(seed, s, t); return q < 40 || (q < 190) != forest || gg < F + 7 || Math.abs(fm(s, P) - 560) < 72 && Math.abs(fm(t, P) - 520) < 62 || Math.abs(fm(s + 180, P / 2) - C / 2) < 64 && Math.abs(fm(t, P) - 170) < 72 ? -60 : gg; })) return;
            if (k > 0.8) w.set(x, g + 1, z, gray("weed"));
        }

        private static void church(Writer w, int x, int z, int p, int q, int y) {
            if (p >= 0 && p < 14 && q >= 0 && q < 18) { w.fill(x, y + 1, y + 26, z, AIR); int rh = Math.min(p, 13 - p); boolean e = p == 0 || p == 13 || q == 0 || q == 17; w.set(x, y, z, v(Blocks.POLISHED_ANDESITE)); w.set(x, y + 9 + rh, z, v(Blocks.GRAY_CONCRETE)); if (e) { w.fill(x, y + 1, y + 8 + rh, z, WHITE); if (q == 17 && Math.abs(p - 6) < 2) w.fill(x, y + 1, y + 4, z, AIR); else if (fm(q, 4) == 2 || q == 0 && Math.abs(p - 6) < 2) w.fill(x, y + 3, y + 6, z, v(Blocks.BLACK_STAINED_GLASS)); } else if (q > 4 && fm(q, 3) == 0 && p != 6 && p != 7) w.set(x, y + 1, z, seat("seat_wood", N)); }
            int d = Math.max(Math.abs(p - 6), Math.abs(q - 20)); if (d < 4) { w.fill(x, y + 1, y + 20, z, d == 3 ? WHITE : AIR); if (d == 3 && (p == 6 || q == 20)) w.fill(x, y + 15, y + 17, z, v(Blocks.IRON_BARS)); if (d == 3 && Math.abs(p - 6) < 2) w.fill(x, y + 1, y + 4, z, AIR); w.fill(x, y + 21, y + 21 + (3 - d) * 5, z, v(Blocks.GRAY_CONCRETE)); }
        }

        /** 煤煙工廠：鋸齒屋頂的長廠房、三根高煙囪、貨運終端。 */
        private static void factory(Writer w, int x, int z, int a, int b, long seed, double k) {
            BlockState br = m("factory_brick"); int y = G0;
            for (int i = 0; i < 3; i++) { double r = Math.hypot(a + 40 - i * 22, b + 44); if (r < 6) { int H = 74 - i * 8; w.fill(x, y + 1, y + H, z, r > 6 - 1.6 - i * 0.2 || r > 4.2 ? br : AIR); if (r > 4.2) w.fill(x, y + H - 3, y + H, z, v(Blocks.BLACK_CONCRETE)); } double t = Math.hypot(a + 40 - i * 22 - 14, b + 44); if (t < 15) { int s = (int) ((1 - t / 15) * 9 * nn(seed, x, z, 5, 9511)); int cy = y + 84 - i * 8 + (a + 40 - i * 22) / 2; w.fill(x, cy - s, cy + s, z, m("smoke_plume")); } }
            if (a > -50 && a < 51 && b > -30 && b < 31) { boolean e = Math.abs(a) == 50 || a == -49 || Math.abs(b) == 30 || b == -29; int rf = y + 14 + fm(b + 30, 12) / 2; w.set(x, y, z, fm(a, 10) < 6 && Math.abs(b) < 5 ? m("cargo_pad") : v(Blocks.POLISHED_ANDESITE)); w.set(x, rf, z, fm(b + 30, 12) == 11 ? v(Blocks.LIGHT_GRAY_STAINED_GLASS) : v(Blocks.GRAY_CONCRETE)); if (fm(b + 30, 12) == 11) w.fill(x, y + 14, rf, z, v(Blocks.LIGHT_GRAY_STAINED_GLASS)); if (e) { w.fill(x, y + 1, rf - 1, z, br); if (b == 30 && Math.abs(a) < 4) w.fill(x, y + 1, y + 6, z, AIR); else if (fm(a + b, 6) > 2) w.fill(x, y + 6, y + 10, z, v(Blocks.LIGHT_GRAY_STAINED_GLASS)); return; }
                w.fill(x, y + 1, rf - 1, z, AIR); if (fm(a, 20) == 0 && fm(b, 15) == 0) { w.fill(x, y + 1, rf - 1, z, v(Blocks.POLISHED_BASALT)); return; } if (fm(a, 20) == 10 && fm(b, 15) == 7) w.set(x, y + 12, z, LAMP); int p = fm(a, 20), q = fm(b, 15); if (Math.abs(b) > 7 && p > 4 && p < 14 && q > 3 && q < 11) { boolean boil = Math.hypot(p - 9, q - 7) < 3.4; if (boil) w.fill(x, y + 1, y + 7, z, fm(q, 3) == 0 ? v(Blocks.BLAST_FURNACE) : m("oily_steel")); else if (p == 5 && q == 7) w.fill(x, y + 1, y + 11, z, v(Blocks.POLISHED_BASALT)); } if (Math.abs(b) < 3 && fm(a, 10) > 5 && k < 0.6) w.fill(x, y + 1, y + 1 + (k < 0.2 ? 1 : 0), z, m("supply_crate")); if (a == 40 && b == 12) w.chest(x, y + 1, z, WEST, h(seed, x, z, 9512)); return; }
            if (Math.abs(b - 44) < 3) w.set(x, y, z, fm(a, 3) == 0 ? v(Blocks.DARK_OAK_PLANKS) : GRAVEL); if (Math.abs(b - 44) == 1) w.set(x, y + 1, z, net.minecraft.world.level.block.Blocks.RAIL.defaultBlockState().setValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.RAIL_SHAPE, net.minecraft.world.level.block.state.properties.RailShape.EAST_WEST));
        }
    }

    /** 看不見盡頭的方形金屬管道，傳送帶載著打不開的板條箱。管道外面什麼都沒有。 */
    static final class L902 extends Kit4 {
        static final int P = 30, FH = 9, N0 = 9, B0 = 70;
        L902() { super("level_902"); }
        @Override public boolean floats() { return true; }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 2, B0 + 4 * FH + 1, fd(z, P) * P + 15); }
        static boolean on(long seed, int f, int i, int j, int d) { return d == 1 || u(seed, i * 3 + d, j * 7 + f, 9520) < 0.62; }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, P), j = fd(z, P), a = fm(x, P), b = fm(z, P); BlockState c = m("copper_duct");
            for (int f = 0; f < N0; f++) {
                int y = B0 + f * FH; boolean ns = a < 5, ew = b < 5, nsOn = on(seed, f, i, j, 1), ewOn = on(seed, f, i, j, 0), ewW = on(seed, f, i - 1, j, 0); boolean node = ns && ew; if (!ns && !ew) continue; if (ew && !ns && !ewOn) { if (a > 5 && (a < P - 9 || !u2(seed, i, j, f))) continue; if (a == 5) { w.fill(x, y, y + 4, z, c); continue; } }
                boolean drop = u(seed, i, j * 5 + f, 9521) < 0.3 && f > 0, up = f < N0 - 1 && u(seed, i, j * 5 + f + 1, 9521) < 0.3; int s = ns ? a : b; boolean side = node ? (a == 0 && !ewW || a == 4 && !ewOn) && !(b == 0) && b != 4 || (a == 0 || a == 4) && (b == 0 || b == 4) : ns ? a == 0 || a == 4 : b == 0 || b == 4;
                if (side) { w.fill(x, y, y + 4, z, c); continue; } w.set(x, y + 4, z, c); boolean belt = s == 2 || s == 1;
                w.set(x, y, z, node ? c : belt ? m(ns ? "belt_z" : "belt_x") : c); if (node && a == 2 && b == 2) w.set(x, y, z, m("metal_grating"));
                if (node && a > 0 && a < 4 && b > 0 && b < 4) { if (drop) w.set(x, y, z, a == 3 ? c : AIR); if (up && a < 3) w.set(x, y + 4, z, AIR); if (drop && a == 1 && b == 1) w.fill(x, y - FH + 1, y, z, ladder(EAST)); if (up && a == 1 && b == 1) w.fill(x, y + 1, y + 4, z, ladder(EAST)); if (up || drop) if (a == 0 || a == 4) continue; }
                if (up && a < 5 && b < 5) { if (a == 0 || b == 0 || b == 4 || a == 3) w.fill(x, y + 5, y + FH - 1, z, c); }
                if (!node && belt && s == 2 && fm(ns ? b : a, 10) == 7 && u(seed, x, z * 3 + f, 9522) < 0.6) w.set(x, y + 1, z, m("supply_crate"));
                if (!node && s == 3 && u(seed, x, z * 3 + f, 9523) < 0.006) w.chest(x, y + 1, z, ns ? WEST : N, h(seed, x, z + f, 9524)); if (!node && s == 2 && fm(ns ? b : a, 15) == 12 && u(seed, i, j + f * 3, 9525) < 0.3) w.set(x, y + 3, z, m("tiny_lamp"));
            }
        }
        private static boolean u2(long seed, int i, int j, int f) { return u(seed, i, j * 9 + f, 9526) < 0.5; }   // 管線的終結：通到半空中就斷掉
    }

    /** 後室地鐵：永遠在開的車廂，窗外的隧道飛快往後退。 */
    static final class L903 extends Kit4 {
        static final int P = 40, U = 26, Y = F + 4;
        L903() { super("level_903"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 20, Y + 1, fd(z, U) * U + 13); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, P), a = fm(x, P) - 20, ad = Math.abs(a), j = fd(z, U), b = fm(z, U); boolean yellow = fm(i, 2) == 1, cab = fm(j, 9) == 0; double k = u(seed, x, z, 9530); BlockState wl = yellow ? v(Blocks.YELLOW_CONCRETE) : m("metro_panel"), out = m("tunnel_streak"); w.set(x, 0, z, BEDROCK); w.fill(x, 1, Y + 14, z, BLACK);
            if (ad > 5) return; w.fill(x, Y, Y + 6, z, ad == 5 ? out : AIR); if (ad == 5) return; boolean gap = b < 2;
            if (ad == 4) { w.fill(x, Y, Y + 5, z, wl); int t = fm(b, 6), wi = fd(b, 6); if (!gap && b < U - 1 && (t == 4 || t == 5 || t == 0)) w.fill(x, Y + 2, Y + 3, z, u(seed, x * 7 + wi, j, 9531) < 0.05 ? m("metro_ad") : GLASS); if (b == 8 || b == 20) { w.fill(x, Y + 1, Y + 3, z, m("metro_door")); if (u(seed, x * 5 + b, j, 9532) < 0.34) exit(w, x, Y + 1, z, "metal"); } if (gap) w.fill(x, Y + 1, Y + 4, z, BLACK); return; }
            w.set(x, Y, z, gap ? m("metal_grating") : m("metro_floor")); w.set(x, Y + 5, z, ad < 2 && fm(b, 5) == 3 && u(seed, j, i, 9533) > 0.12 ? LAMP : wl);
            if (b == 0 || b == 1) { if (ad > 1) w.fill(x, Y + 1, Y + 5, z, BLACK); return; } if (b == 2 || b == U - 1) { w.fill(x, Y + 1, Y + 4, z, a == 0 ? AIR : wl); if (a == 0) w.set(x, Y + 4, z, wl); return; }
            if (cab && b < 8) { if (b == 7) { w.fill(x, Y + 1, Y + 4, z, a == 1 ? AIR : wl); return; } if (b == 3 && a != 0) { w.set(x, Y + 1, z, m("station_console")); return; } if (b == 5 && a == 0) { w.set(x, Y + 1, z, seat("seat_black", N)); return; } return; }
            boolean door = Math.abs(b - 8) < 2 || Math.abs(b - 20) < 2; if (ad == 3 && !door) { if (k < 0.02) w.chest(x, Y + 1, z, a > 0 ? WEST : EAST, h(seed, x, z, 9534)); else w.set(x, Y + 1, z, seat(yellow ? "seat_red" : "seat_blue", a > 0 ? WEST : EAST)); return; }
            if (ad == 2 && fm(b, 6) == 5) w.fill(x, Y + 1, Y + 4, z, m("metro_pole")); else if (k < 0.03) w.set(x, Y + 1, z, m("scattered_paper"));
        }
    }

    /** 黑暗地鐵：永遠是晚上的舊工業郊區，鐵軌上的紅燈和門邊的紅蠟燭是僅有的光。 */
    static final class L904 extends Kit4 {
        static final int P = 320, B = 40;
        L904() { super("level_904"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 100, F + 6, fd(z, P) * P + 20); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P), b = fm(z, P); double k = u(seed, x, z, 9540); w.fill(x, 1, F - 1, z, STONE); w.set(x, 0, z, BEDROCK); w.set(x, F, z, v(Blocks.COARSE_DIRT));
            // 鐵路堤：隧道在 a 200–290
            if (Math.abs(b - 20) < 26) { int d = Math.abs(b - 20); double hill = a > 196 && a < 294 ? 30 * Math.sin((a - 196) / 98.0 * Math.PI) * Math.sqrt(Math.max(0, 1 - d * d / 676.0)) + nn(seed, x, z, 9, 9541) * 4 : 0; int top = F + (d < 8 ? 5 : Math.max(0, 5 - (d - 7) / 2)); w.fill(x, F, top, z, v(Blocks.COARSE_DIRT)); if (hill > 1) w.fill(x, F, Math.max(top, F + (int) hill), z, k < 0.5 ? v(Blocks.COARSE_DIRT) : STONE);
                if (d < 8) { boolean in = a > 206 && a < 284; w.set(x, F + 5, z, in ? m("track_ballast") : GRAVEL); if (in) { if (d < 6) w.fill(x, F + 6, F + 6 + round(d, 6, 4), z, AIR); if (d == 6 || d == 7) w.fill(x, F + 6, F + 17, z, m("factory_brick")); if (d < 7) w.fill(x, F + 7 + round(Math.min(d, 6), 6, 4), F + 17, z, m("factory_brick")); } int t = Math.abs(b - 20); if (t == 2 || t == 4) { if (fm(a, 3) == 0) w.set(x, F + 5, z, v(Blocks.DARK_OAK_PLANKS)); w.set(x, F + 6, z, Blocks.RAIL.defaultBlockState().setValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.RAIL_SHAPE, net.minecraft.world.level.block.state.properties.RailShape.EAST_WEST)); } if (!in && d == 7 && fm(a, 32) == 16) { w.fill(x, F + 6, F + 12, z, v(Blocks.POLISHED_BLACKSTONE_WALL)); w.set(x, F + 13, z, m("rail_lamp_red")); } }
                else if (hill <= 1 && k < 0.2) w.set(x, top + 1, z, v(Blocks.DEAD_BUSH)); return; }
            if (b < 46) return;
            // 中央廣場：停車場、商店、有兩口紅鐘的主建築
            int pa = a - 160, pb = b - 190;
            if (Math.abs(pa) < 60 && Math.abs(pb) < 56) { w.set(x, F, z, k < 0.1 ? GRAVEL : m("asphalt")); if (pb < -18) { main(w, x, z, pa, pb + 38, seed); return; } if (Math.abs(pa) > 42) { int p = Math.abs(pa) - 43, q = fm(pb + 18, 14); boolean e = p == 0 || p == 16 || q == 0; w.set(x, F + 7, z, v(Blocks.DEEPSLATE_TILES)); w.set(x, F, z, PLANK); if (e) { w.fill(x, F + 1, F + 6, z, m("dark_siding")); if (p == 0 && q > 3 && q < 6) w.fill(x, F + 1, F + 3, z, AIR); else if (p == 0 && q > 7 && q < 13) w.fill(x, F + 2, F + 4, z, v(Blocks.BLACK_STAINED_GLASS)); } else if (p > 2 && fm(q, 4) == 2 && p < 14) w.fill(x, F + 1, F + 2, z, k < 0.4 ? m("goods_1") : m("empty_shelf")); else if (p == 15 && q == 3) w.chest(x, F + 1, z, a > 160 ? WEST : EAST, h(seed, x, z, 9542)); if (p == -1 && q == 3) w.set(x, F + 1, z, m("red_candle")); return; }
                int l = fm(pa + 40, 6), q = fm(pb, 12); if (l == 0 && q < 8) w.set(x, F, z, v(Blocks.LIGHT_GRAY_CONCRETE)); if (u(seed, fd(pa + 40, 6), fd(pb, 12), 9543) < 0.4) car(w, x, F + 1, z, l - 2, q - 1, dye(seed, fd(x, 6), fd(z, 12), 9544, Blocks.BLACK_CONCRETE, Blocks.BROWN_TERRACOTTA, Blocks.GRAY_TERRACOTTA), false, true, seed); return; }
            // 房屋街區
            int ca = fm(a, B), cb = fm(b - 46, B), ia = fd(x, B), ib = fd(z, P) * 9 + fd(b - 46, B); if (ca < 9 || cb < 9) { boolean walk = ca == 0 || ca == 8 || cb == 0 || cb == 8; w.set(x, F, z, k < 0.08 ? AIR : k < 0.2 ? GRAVEL : walk && !(ca < 8 && ca > 0 && cb > 8) ? COBBLE : m("asphalt")); return; }
            int s = ri(seed, ia, ib, 9545, 3), p = ca - 11, q = cb - 11, sx = 11 + s, fl = 1 + ri(seed, ia, ib, 9546, 3); int p2 = p - sx - 3; boolean second = p > sx + 1; int pp = second ? p2 : p, wd = second ? 28 - sx - 4 : sx; if (pp < -1 || pp > wd || q < -1 || q > 22) { return; }
            int rf = F + fl * 5 + 1; int e2 = Math.min(pp, wd - 1 - pp); w.set(x, rf + Math.max(0, e2 + 1), z, v(Blocks.DEEPSLATE_TILES)); if (pp < 0 || pp >= wd || q < 0 || q > 21) { if (q == 22 && pp == wd / 2 + 1) w.set(x, F + 1, z, m("red_candle")); w.set(x, rf + Math.max(0, e2 + 1), z, AIR); return; }
            boolean e = pp == 0 || pp == wd - 1 || q == 0 || q == 21; w.fill(x, F + 1, rf + e2, z, e ? m("dark_siding") : AIR); for (int f = 0; f <= fl; f++) w.set(x, F + f * 5, z, PLANK); if (e) { for (int f = 0; f < fl; f++) if (fm(pp + q, 4) == 2) w.fill(x, F + f * 5 + 2, F + f * 5 + 3, z, v(Blocks.BLACK_STAINED_GLASS)); if (q == 21 && pp == wd / 2) w.fill(x, F + 1, F + 2, z, AIR); return; }
            if (fl > 1 && pp == 1 && q == 10) w.fill(x, F + 1, F + fl * 5 - 4, z, ladder(EAST)); else if (q < 20 && k < 0.05) w.set(x, F + 1, z, k < 0.02 ? m("table_wood") : k < 0.03 ? v(Blocks.BARREL) : v(Blocks.CAULDRON)); else if (pp == wd - 2 && q == 2 && u(seed, ia, ib, 9547) < 0.4) w.chest(x, F + 1, z, WEST, h(seed, x, z, 9548));
        }

        private static void main(Writer w, int x, int z, int p, int q, long seed) {
            int ap = Math.abs(p), aq = Math.abs(q); if (ap > 34 || aq > 14) return; boolean e = ap == 34 || aq == 14; w.set(x, F, z, v(Blocks.POLISHED_BLACKSTONE)); w.fill(x, F + 1, F + 22, z, e ? m("factory_brick") : AIR); w.set(x, F + 23, z, v(Blocks.DEEPSLATE_TILES)); if (e && fm(p + q, 6) < 3 && !(aq == 14 && ap == 34)) w.fill(x, F + 5, F + 17, z, v(Blocks.BLACK_STAINED_GLASS)); if (q == 14 && ap < 4) { w.fill(x, F + 1, F + 7, z, AIR); }
            if (!e && fm(p, 11) == 0 && aq == 8) w.fill(x, F + 1, F + 22, z, v(Blocks.POLISHED_BLACKSTONE_BRICKS)); if (!e && q == -11 && ap < 3) { who(w, x, F + 1, z, "dark_priest"); } if (!e && aq < 8 && q > -8 && fm(q, 3) == 0 && ap > 3 && ap < 20) w.set(x, F + 1, z, seat("seat_wood", N)); if (!e && fm(p, 11) == 5 && aq == 12) w.set(x, F + 1, z, m("red_candle"));
            int t = ap - 22; double d = Math.hypot(t, q - 2); int m2 = Math.max(Math.abs(t), Math.abs(q - 2)); if (m2 <= 7) { boolean c = m2 == 7 && (Math.abs(t) > 5 && Math.abs(q - 2) > 5); w.set(x, F + 23, z, v(Blocks.POLISHED_BLACKSTONE)); if (m2 == 7) w.fill(x, F + 24, F + 28, z, m("factory_brick")); if (c) w.fill(x, F + 24, F + 48, z, m("factory_brick")); w.fill(x, F + 49, F + 49 + (7 - m2) * 2, z, v(Blocks.DEEPSLATE_TILES)); for (int h = 0; h < 14; h++) { double r = h < 3 ? 6 - h * 0.4 : 4.6 - Math.max(0, h - 9) * 0.7; if (d < r && (d > r - 1.3 || h > 11)) w.set(x, F + 31 + h, z, m("red_bell")); } if (d < 0.6) { w.fill(x, F + 45, F + 48, z, CHAIN); w.fill(x, F + 32, F + 34, z, m("rail_lamp_red")); } }
        }
    }

    /** 感官剝奪：一段很短的、會呼吸的東西。 */
    static final class L909 extends Kit4 {
        static final int P = 26;
        L909() { super("level_909"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 13, F + 1, fd(z, P) * P + 13); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 13, b = fm(z, P) - 13, i = fd(x, P), j = fd(z, P); double n = nn(seed, x, z, 6, 9551) * 3, k = u(seed, x, z, 9550), hall = Math.hypot(a, b), d = Math.min(Math.abs(a), Math.abs(b)); BlockState fl = m("senseless_flesh"); w.set(x, 0, z, BEDROCK); w.fill(x, 1, F + 26, z, fl); double open = Math.max(4.2 - d, hall < 9 ? 10.5 - hall : 0) - n * 0.6; if (open <= 0.4) { if (open > -0.8) w.fill(x, F + 1, F + 4, z, k < 0.4 ? m("tooth_growth") : fl); return; }
            int H = (int) (2 + open * (hall < 9 ? 1.7 : 1)); w.fill(x, F + 1, F + Math.max(3, H), z, AIR); if (k < 0.05) w.set(x, F, z, m("tooth_growth")); if (a == 0 && b == -2 && u(seed, i, j, 9552) < 0.4) w.fill(x, F + 1, F + 2, z, m("data_missing")); if (hall < 6 && k > 0.96) w.fill(x, F + 5, F + H, z, m("tooth_growth")); if (a == 3 && b == 3 && u(seed, i, j, 9553) < 0.15) w.chest(x, F + 1, z, N, h(seed, x, z, 9554));
        }
    }

    /** 一九九九年十二月三十一日：太陽停在正午，城市只剩骨架，陸地在世界的盡頭斷裂。 */
    static final class L910 extends Kit4 {
        static final int P = 1536, B = 56, G0 = F + 12;
        L910() { super("level_910"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 560, G0 + 1, fd(z, B) * B + 6); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int X = fm(x, P); double k = u(seed, x, z, 9560), n = nn(seed, x, z, 26, 9561); int end = 1180 + (int) (n * 60);
            if (X > end) { if (X > end + 30 && X < P - 40 + n * 30) { double c = nn(seed, x, z, 12, 9562); if (c > 0.72 && X < end + 150) w.fill(x, G0 - 14 - (X - end) / 6, G0 - 10 - (X - end) / 8 + (int) (c * 6), z, k < 0.4 ? v(Blocks.COARSE_DIRT) : STONE); return; } if (X < P / 2 + 700 && n < 0.45) return; }
            // 山區（公路）在 X < 330
            if (X < 330 || X > P - 60) { int o = X > P / 2 ? X - P : X; double hh = Math.sin(Math.min(1, Math.max(0, (330 - o) / 390.0)) * Math.PI); int road = Math.abs(o - 200 - (int) (Math.sin(z / 60.0) * 40)); int g = G0 + (int) (hh * (20 + nn(seed, x, z, 70, 9563) * 90) * Math.min(1, Math.max(0, road - 6) / 40.0)); terr(w, x, z, g, road < 6 ? m("asphalt") : k < 0.5 ? v(Blocks.COARSE_DIRT) : k < 0.7 ? GRAVEL : v(Blocks.DEAD_BUBBLE_CORAL_BLOCK), v(Blocks.COARSE_DIRT)); if (road == 0 && fm(z, 8) < 4) w.set(x, g, z, v(Blocks.YELLOW_CONCRETE)); if (road == 7 && k < 0.5) w.set(x, g + 1, z, v(Blocks.ANDESITE_WALL)); if (road > 10) Outdoor2.tree(w, x, z, g, 13, 10, 0.4, Blocks.STRIPPED_SPRUCE_LOG, AIR, seed, 9564, (s, t) -> { int o2 = fm(s, P) > P / 2 ? fm(s, P) - P : fm(s, P); int r2 = Math.abs(o2 - 200 - (int) (Math.sin(t / 60.0) * 40)); return r2 < 10 || o2 > 326 ? -60 : G0 + (int) (Math.sin(Math.min(1, Math.max(0, (330 - o2) / 390.0)) * Math.PI) * (20 + nn(seed, s, t, 70, 9563) * 90) * Math.min(1, (r2 - 6) / 40.0)); }); return; }
            int i = fd(X, B), j = fd(z, B), a = fm(X, B), b = fm(z, B); terr(w, x, z, G0, k < 0.4 ? v(Blocks.COARSE_DIRT) : k < 0.7 ? GRAVEL : v(Blocks.TUFF), STONE);
            if (a < 13 || b < 13) { if (k < 0.72) w.set(x, G0, z, m("asphalt")); boolean mid = a == 6 && b > 13 || b == 6 && a > 13; if (mid && fm(a + b, 8) < 4 && k < 0.6) w.set(x, G0, z, v(Blocks.YELLOW_CONCRETE)); if (a >= 13 || b >= 13) { int l = b >= 13 ? a : b, q = b >= 13 ? b : a, s = fd(q, 9); boolean zc = b >= 13; if (zc && u(seed, i * 9 + s, j, 9565) < 0.5) car(w, x, G0 + 1, z, l - (u(seed, i * 9 + s, j, 9566) < 0.5 ? 2 : 8), fm(q, 9) - 1, dye(seed, i * 9 + s, j, 9567, Blocks.BROWN_TERRACOTTA, Blocks.GRAY_CONCRETE, Blocks.RED_TERRACOTTA, Blocks.CYAN_TERRACOTTA), false, true, seed); } if (k > 0.985) w.set(x, G0 + 1, z, m("ruin_concrete")); return; }
            int kind = ri(seed, i, j, 9568, 9), p = a - 15, q = b - 15, W0 = 39; if (p < 0 || q < 0 || p > 38 || q > 38) { if (k < 0.1) w.set(x, G0 + 1, z, m("ruin_concrete")); return; } BlockState wl = dye(seed, i, j, 9569, Blocks.LIGHT_GRAY_CONCRETE, Blocks.BRICKS, Blocks.TERRACOTTA, Blocks.STONE_BRICKS);
            if (kind == 0) { market(w, x, z, p, q, i, j, k, seed); return; } if (kind == 1) { outpost(w, x, z, p, q, k, seed); return; } if (kind == 2) { int pile = (int) (nn(seed, x, z, 9, 9570) * 9 - 2); if (pile > 0) w.fill(x, G0 + 1, G0 + pile, z, k < 0.6 ? m("ruin_concrete") : k < 0.9 ? wl : v(Blocks.IRON_BLOCK)); return; }
            // 被炸過的大樓：上半截缺了一角，露出樓板
            int fl = 3 + ri(seed, i, j, 9571, 13), fh = 5; double tilt = (u(seed, i, j, 9572) - 0.5) * p / 12 + (u(seed, i, j, 9573) - 0.5) * q / 12; int top = G0 + (int) (fl * fh * (0.62 + 0.38 * nn(seed, x, z, 17, 9574)) + tilt * 6); boolean e = p == 0 || q == 0 || p == 38 || q == 38; w.set(x, G0, z, v(Blocks.SMOOTH_STONE)); int o = p == 0 || p == 38 ? q : p; boolean core = Math.abs(p - 19) < 4 && Math.abs(q - 19) < 4;
            for (int f = 0; f <= fl; f++) { int y = G0 + f * fh; if (y > top) break; if (f > 0 && (nn(seed, x + f * 31, z, 11, 9575) > 0.24 || e) && !(core && p == 17 && q == 17)) w.set(x, y, z, v(Blocks.SMOOTH_STONE)); if (y + fh > top) { if (e && k < 0.4) w.set(x, y + 1, z, wl); break; } if (e) { w.fill(x, y + 1, y + fh - 1, z, wl); if (fm(o, 5) != 0 && u(seed, x, z + f, 9576) < 0.8) w.fill(x, y + 2, y + fh - 2, z, u(seed, x + f, z, 9577) < 0.12 ? PANE : AIR); if (f == 0 && (o > 16 && o < 23)) w.fill(x, y + 1, y + 3, z, AIR); } else if (fm(p, 12) == 7 && fm(q, 12) == 7) w.fill(x, y + 1, y + fh - 1, z, m("ruin_concrete")); else if (p == 17 && q == 17) w.fill(x, y + (f == 0 ? 1 : 0), y + fh - 1, z, ladder(S)); else if (p == 17 && q == 16) w.fill(x, y + 1, y + fh - 1, z, m("ruin_concrete")); else if (u(seed, x + f * 5, z, 9578) < 0.02) w.set(x, y + 1, z, k < 0.5 ? m("old_machine") : m("ruin_concrete")); }
            if (e && k < 0.1) w.set(x, G0 + 2, z, m(k < 0.05 ? "street_tag_0" : "street_tag_1"));
        }

        private void market(Writer w, int x, int z, int p, int q, int i, int j, double k, long seed) {
            boolean e = p == 0 || q == 0 || p == 38 || q == 38; int y = G0; w.set(x, y, z, v(Blocks.WHITE_TERRACOTTA)); w.set(x, y + 8, z, k < 0.08 ? AIR : GRAY); if (e) { w.fill(x, y + 1, y + 9, z, v(Blocks.LIGHT_GRAY_CONCRETE)); if (q == 38 || q == 0) { if (Math.abs(p - 19) < 3) w.fill(x, y + 1, y + 4, z, AIR); else if (fm(p, 5) != 0 && k < 0.6) w.fill(x, y + 2, y + 4, z, GLASS); if (p > 8 && p < 30) w.fill(x, y + 6, y + 8, z, v(Blocks.RED_CONCRETE)); } return; }
            if (fm(p, 9) == 4 && fm(q, 9) == 4) w.set(x, y + 7, z, k < 0.4 ? LAMP : v(Blocks.GRAY_CONCRETE)); if (p > 4 && p < 35 && fm(p, 6) == 3 && q > 6 && q < 30 && fm(q, 12) != 0) w.fill(x, y + 1, y + 3, z, k < 0.12 ? m("goods_1") : m("empty_shelf")); else if (q == 34 && fm(p, 6) < 3 && p > 5) w.set(x, y + 1, z, m("station_console")); else if (p == 36 && q == 3) w.chest(x, y + 1, z, WEST, h(seed, x, z, 9579)); else if (p == 2 && q == 20) w.set(x, y + 2, z, m("calendar_1999")); else if (k < 0.01) w.set(x, y + 1, z, m("shopping_cart"));
            if (p == 1 && q == 20) w.set(x, y + 2, z, m("calendar_1999"));
        }

        private void outpost(Writer w, int x, int z, int p, int q, double k, long seed) {
            boolean e = p == 0 || q == 0 || p == 38 || q == 38; int y = G0; if (e) { if (!(q == 38 && Math.abs(p - 19) < 4)) { w.fill(x, y + 1, y + 3, z, v(Blocks.GRAY_CONCRETE)); w.set(x, y + 4, z, IRON); } return; } if (Math.max(Math.abs(p - 5), Math.abs(q - 5)) < 3) { boolean c = Math.abs(p - 5) == 2 && Math.abs(q - 5) == 2; w.set(x, y + 10, z, PLANK); if (c) w.fill(x, y + 1, y + 14, z, v(Blocks.SPRUCE_LOG)); if (p == 5 && q == 5) { w.fill(x, y + 1, y + 10, z, ladder(N)); } if (p == 5 && q == 6) w.fill(x, y + 1, y + 9, z, v(Blocks.SPRUCE_LOG)); w.set(x, y + 15, z, v(Blocks.GREEN_TERRACOTTA)); return; }
            int t = fm(p, 13) - 6, s = fm(q - 12, 13) - 6; if (q > 12 && Math.abs(s) < 6 && Math.abs(t) < 5) { int r = 5 - Math.abs(t); w.set(x, y + r, z, v(Blocks.GREEN_WOOL)); if (Math.abs(s) == 5 && t != 0) w.fill(x, y + 1, y + r, z, v(Blocks.GREEN_WOOL)); else if (t == 2 && Math.abs(s) < 3) w.set(x, y + 1, z, m("old_mattress")); else if (t == -2 && s == 2) w.chest(x, y + 1, z, EAST, h(seed, x, z, 9580)); }
            if (q < 10 && p > 20 && p < 32 && q > 4) { int h2 = 1 + (int) (k * 2); w.fill(x, y + 1, y + h2, z, m("uec_steel")); }
        }
    }

    /** 似臨域：每個區域有一座積澱體，和自己顏色的顫絲。 */
    static final class L911 extends Kit4 {
        static final int P = 180, T = F + 62;
        L911() { super("level_911"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 90, F + 1, fd(z, P) * P + 158); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, P), j = fd(z, P), a = fm(x, P) - 90, b = fm(z, P) - 90, zone = fm(i, 2) + 2 * fm(j, 2); double r = Math.hypot(a, b), k = u(seed, x, z, 9590), n = nn(seed, x, z, 11, 9591); BlockState fl = m("flimmer_" + zone); w.fill(x, 1, F - 1, z, STONE); w.set(x, 0, z, BEDROCK); w.set(x, F, z, m("slynk_tile"));
            double dome = Math.max(Math.abs(a), Math.abs(b)) / 90.0; int top = T - (int) (dome * dome * dome * 26 + n * 3); w.fill(x, top, T + 6, z, m("dreppo")); 
            // 積澱體
            double q = 46 + nn(seed, x, z, 22, 9592) * 22 - r; if (q > 0) { int h2 = (int) Math.min(34, q * 0.8 + n * 4 * Math.min(1, q / 6)); if (h2 > 0) { int st = h2 / 4 * 4; w.fill(x, F + 1, F + Math.max(1, st == 0 ? h2 : st), z, m("dreppo")); if (st > 4 && k < 0.02) w.set(x, F + st + 1, z, fl); if (st > 20 && Math.abs(a) < 2 && b > 0) w.set(x, F + st, z, m("rumo_box")); } return; }
            // 顫絲：從天花板一直垂到地上的光；有幾根暫時關著
            int ca = fm(x, 20), cb = fm(z, 20), ia = fd(x, 20), ib = fd(z, 20); if (Math.abs(ca - 10) < 1 && Math.abs(cb - 10) < 1 && u(seed, ia, ib, 9593) < 0.7 && r > 58) { boolean off = u(seed, ia, ib, 9594) < 0.16; for (int y = F + 1; y < top; y++) if (off || fm(y + ia * 3, 11) != 5) w.set(x, y, z, off ? m("flimmer_off") : fl); return; }
            // 旋滑子：斜插在地上的圓盤
            int da = fm(x, 60) - 30, db = fm(z, 60) - 30; int di = fd(x, 60), dj = fd(z, 60); if (u(seed, di, dj, 9595) < 0.5 && r > 62) { double A = u(seed, di, dj, 9596) * 3.14, along = da * Math.cos(A) + db * Math.sin(A), off = -da * Math.sin(A) + db * Math.cos(A); if (Math.abs(off) < 0.9 && Math.abs(along) < 11) { for (int y = 0; y < 21; y++) if (gear(along, y - 10, 11, 12)) w.set(x, F + 1 + y, z, fm(y + (int) along, 5) == 0 ? fl : WHITE); } }
            // 寫了字的磚牆
            if (Math.abs(b - 74) < 1 && Math.abs(a - 30) < 12) { w.fill(x, F + 1, F + 9, z, v(Blocks.BRICKS)); if (fm(a, 3) == 0) w.set(x, F + 2, z, m("dreppo_scrawl")); return; }
            if (a > -40 && a < -22 && b > 66 && b < 80) { int p = a + 40, s = b - 67; boolean e = p == 1 || p == 17 || s == 0 || s == 12; w.set(x, F + 5, z, v(Blocks.SPRUCE_PLANKS)); if (e) { w.fill(x, F + 1, F + 4, z, m("beige_wall")); if (s == 12 && p == 9) w.fill(x, F + 1, F + 2, z, AIR); } else if (s == 2 && fm(p, 4) == 2) w.set(x, F + 1, z, m("table_wood")); else if (s == 10 && p == 15) w.chest(x, F + 1, z, N, h(seed, x, z, 9597)); else if (s == 6 && p == 9) w.set(x, F + 4, z, LAMP); }
            else if (k < 0.004) w.set(x, F + 1, z, m("rumo_box")); else if (k > 0.997) w.set(x, F + 1, z, m("scattered_paper"));
        }
    }

    /** 沒有窗戶的白房間：壁紙底下有東西在爬。 */
    static final class L912 extends Kit4 {
        static final int P = 48;
        L912() { super("level_912"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 22, F + 1, fd(z, P) * P + 24); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 20, b = fm(z, P) - 20, i = fd(x, P), j = fd(z, P); double k = u(seed, x, z, 9600); w.set(x, 0, z, BEDROCK); w.fill(x, 1, F + 30, z, STONE); if (a < -1 || b < -1 || a > 6 || b > 7) { if (Math.abs(a - 3) < 8 && Math.abs(b - 3) < 8) w.fill(x, F - 2, F + 7, z, v(Blocks.DARK_OAK_PLANKS)); if (a == -2 || b == -2 || a == 7 || b == 8) if (Math.abs(a - 3) < 6 && Math.abs(b - 3) < 6) w.fill(x, F, F + 4, z, k < 0.4 ? v(Blocks.COBWEB) : AIR); return; }
            BlockState wp = m("blank_wallpaper"); w.fill(x, F - 1, F + 5, z, wp); if (a == -1 || b == -1 || a == 6 || b == 7) { double q = u(seed, x, z, 9601); if (q < 0.16) w.set(x, F + 1 + ri(seed, x, z, 9602, 3), z, m("bulging_wallpaper")); else if (q > 0.95) w.set(x, F + 2, z, m("torn_wallpaper")); if (b == -1 && a == 4) { putDoor(w, x, F + 1, z, v(Blocks.IRON_DOOR).setValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.HORIZONTAL_FACING, S)); } return; }
            w.fill(x, F + 1, F + 3, z, AIR); w.set(x, F, z, v(Blocks.WHITE_TERRACOTTA)); w.set(x, F + 4, z, a == 2 && b == 3 ? LAMP : WHITE); if (a == 0 && (b == 5 || b == 6)) w.set(x, F + 1, z, bed(Blocks.WHITE_BED, S, b == 6)); if (a == 5 && b == 6) w.set(x, F + 1, z, m("table_white")); if (a == 5 && b == 5) w.set(x, F + 1, z, seat("seat_wood", S)); if (a == 5 && b == 1) w.fill(x, F + 1, F + 2, z, QUARTZ); if (a == 0 && b == 0) w.chest(x, F + 1, z, EAST, h(seed, x, z, 9603));
        }
    }

    private NineHundreds2() {}
}
