package dev.backrooms.gen;

import static dev.backrooms.gen.G.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** Level 650–677。 */
final class SixHundreds3 {
    /** 泊維塔：找不到城市，只有森林。太陽一下山，黑暗是實心的。 */
    static final class L650 extends Kit4 {
        static final int P = 760;
        L650() { super("level_650"); }
        static int g(long s, int x, int z) { int a = fm(x, P) - 380, b = fm(z, P) - 380; double r = Math.hypot(a, b); return F + 18 + (int) (Math.min(1, r / 70) * (nn(s, x, z, 90, 7900) * 30 + nn(s, x, z, 28, 7901) * 7) + Math.min(1, Math.max(0, (r - 290) / 90)) * nn(s, x, z, 120, 7902) * 100); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 380, sz = fd(z, P) * P + 396; return at(sx, g(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 380, b = fm(z, P) - 380, g = g(seed, x, z); double k = u(seed, x, z, 7903), r = Math.hypot(a, b); boolean hi = g > F + 105; terr(w, x, z, g, hi ? k < 0.6 ? STONE : v(Blocks.ANDESITE) : k < 0.3 ? v(Blocks.PODZOL) : GRASS, hi ? STONE : DIRT);
            int y = F + 18, p = a + 8, q = b + 5; if (p >= -1 && q >= -1 && p <= 15 && q <= 11) {      // 四個人趕著天黑前搭起來的木屋
                w.fill(x, y, g, z, AIR); w.set(x, y, z, DIRT); w.fill(x, y + 1, y + 14, z, AIR); if (cottage(w, x, z, p, q, 15, 11, y, 4, v(Blocks.SPRUCE_LOG), COARSE, v(Blocks.SPRUCE_PLANKS), null)) { if (q == 1 && fm(p, 3) == 1) w.set(x, y + 1, z, v(Blocks.GRAY_WOOL)); if (p == 7 && q == 5) w.set(x, y + 1, z, v(Blocks.CAMPFIRE)); if (p == 12 && q == 8) w.chest(x, y + 1, z, WEST, h(seed, x, z, 7904)); if (p == 11 && q == 2) w.set(x, y + 1, z, m("table_wood")); if (p == 11 && q == 2) w.set(x, y + 2, z, m("scattered_paper")); } return; }
            if (r < 26 && k < 0.02) w.set(x, g + 1, z, v(Blocks.SPRUCE_LOG)); int cx = fd(x, 190), cz = fd(z, 190), dx = fm(x, 190) - 95, dz = fm(z, 190) - 95; if (r > 90 && u(seed, cx, cz, 7905) < 0.3 && Math.abs(dx) < 3 && Math.abs(dz) < 3) { if (Math.abs(dx) == 2 && Math.abs(dz) == 2) w.fill(x, g + 1, g + 4, z, v(Blocks.SPRUCE_LOG)); w.set(x, g + 5, z, leaf(Blocks.SPRUCE_LEAVES)); if (dx == 0 && dz == 0) w.chest(x, g + 1, z, S, h(seed, x, z, 7906)); }
            boolean birch = nn(seed, x, z, 130, 7907) > 0.6; Outdoor2.Ground gg = (s, t) -> { int c = fm(s, P) - 380, d = fm(t, P) - 380; int y1 = g(seed, s, t); return Math.hypot(c, d) < 24 || y1 > F + 100 ? -60 : y1; }; if (Outdoor2.tree(w, x, z, g, 7, 18, 0.9, birch ? Blocks.BIRCH_LOG : Blocks.SPRUCE_LOG, leaf(birch ? Blocks.BIRCH_LEAVES : Blocks.SPRUCE_LEAVES), seed, 7908, gg)) return; if (!hi && k < 0.3) w.set(x, g + 1, z, k < 0.16 ? v(Blocks.SHORT_GRASS) : v(Blocks.FERN));
        }
    }

    /** 帶有管道的層級：彎彎曲曲的貨運隧道，藍灰相間的嵌板。拆下來，後面全是管子。 */
    static final class L654 extends Kit4 {
        static final int P = 170;
        L654() { super("level_654"); }
        static double bend(int t) { return Math.sin(t / 41.0) * 26 + Math.sin(t / 17.0) * 5; }
        @Override public BlockPos spawn(int x, int z, long seed) { int sz = fd(z, P) * P + 85, sx = x; return at(sx, F + 1, sz + (int) Math.round(bend(sx))); }

        @Override public void column(Writer w, int x, int z, long seed) {
            w.fill(x, 1, F + 26, z, STONE); int lane = fd(z, P); double d = 999; boolean cross = false; double b0 = bend(x); int dz = fm(z, P) - 85; d = dz - b0; double sl = Math.sqrt(1 + Math.pow(Math.cos(x / 41.0) * 26 / 41 + Math.cos(x / 17.0) * 5 / 17, 2)); double dd = d / sl; int t = x;
            double cx = fm(x, 340) - 170 - bend(z) * 0.7; double sl2 = Math.sqrt(1 + Math.pow(Math.cos(z / 41.0) * 26 / 41 * 0.7 + Math.cos(z / 17.0) * 5 / 17 * 0.7, 2)), d2 = cx / sl2; if (Math.abs(d2) < Math.abs(dd)) { dd = d2; t = z; cross = true; }
            double k = u(seed, x, z, 7910); double hub = Math.hypot(cx, d); if (Math.abs(cx) < 30 && Math.abs(d) < 26 && hub < 22) {      // 中央：一根撐住天花板的大梁，和前哨站「央」
                int H = 9 + (int) (Math.sqrt(Math.max(0, 484 - hub * hub)) * 0.5); w.set(x, F, z, hub > 19 ? v(Blocks.YELLOW_CONCRETE) : m("concrete_floor")); w.fill(x, F + 1, F + H, z, AIR); w.set(x, F + H + 1, z, m("freight_panel_grey")); if (hub < 3.2) { w.fill(x, F + 1, F + H, z, m("oily_steel")); return; } if (hub > 20 && Math.abs(dd) > 6) { w.fill(x, F + 1, F + H, z, m("freight_panel_blue")); return; } if (hub > 9 && hub < 10 && fm((int) (Math.atan2(d, cx) * 6), 4) == 0) { w.set(x, F + 1, z, m("table_white")); return; } if (hub > 5.6 && hub < 6.4 && k < 0.2) w.set(x, F + 1, z, m("pallet_boxes")); if (hub > 6.6 && hub < 7.4 && k < 0.02) w.chest(x, F + 1, z, S, h(seed, x, z, 7911)); if (Math.abs(hub - 14) < 0.7 && k < 0.16) w.set(x, F + H, z, LAMP); if (hub < 4.4 && Math.abs(cx) < 1) w.set(x, F + 3, z, m("missing_poster")); return; }
            double ad = Math.abs(dd); if (ad > 9) return; int rib = fm(t, 6); if (ad > 6) { boolean open = u(seed, fd(t, 6), cross ? 1 : 0, 7912) < 0.14; int top = 8 - (int) ((ad - 6)); if (ad < 7.2) w.fill(x, F + 1, F + top, z, open && rib > 0 ? AIR : rib == 0 ? m("steel_letter") : fm(fd(t, 6), 2) == 0 ? m("freight_panel_blue") : m("freight_panel_grey")); else w.fill(x, F + 1, F + top, z, ad < 8 ? AIR : k < 0.7 ? m("rusty_pipes") : m("core_pipe")); if (ad >= 7.2 && fm(t, 3) == 0) w.set(x, F + 4, z, m("rusty_pipes")); return; }
            int H = 6 + (int) (Math.sqrt(Math.max(0, 49 - ad * ad)) * 0.55); w.set(x, F, z, ad > 4.2 && ad < 5.3 ? v(Blocks.YELLOW_CONCRETE) : m("concrete_floor")); w.fill(x, F + 1, F + H, z, AIR); w.set(x, F + H + 1, z, rib == 0 ? m("steel_letter") : fm(fd(t, 6), 2) == 0 ? m("freight_panel_blue") : m("freight_panel_grey")); double cr = nn(seed, x, z, 5, 7913); if (nn(seed, x, z, 40, 7914) > 0.66 && Math.abs(cr - 0.5) < 0.035) w.set(x, F, z, m("cave_mouth"));
            if (ad < 0.8 && fm(t, 12) == 6) w.set(x, F + H + 1, z, u(seed, fd(t, 12), cross ? 3 : 2, 7915) < 0.35 ? m("flickering_light") : SEA); if (!cross && ad < 0.6 && fm(t, 340) == 40) { }
            if (ad > 5 && ad < 6 && fm(t, 170) == 60 && !cross && dd < 0) { exit(w, x, F + 1, z, "metal"); }
        }
    }

    /** 小島上只生活著一輛購物車。 */
    static final class L657 extends Kit4 {
        static final int P = 400, Y = F + 30;
        L657() { super("level_657"); }
        static int g(long s, int a, int b, int x, int z) { double r = Math.hypot(a, b) + (nn(s, x, z, 10, 7920) - 0.5) * 5; return r < 19 ? Y + 1 + (int) ((19 - r) * 0.45) : Y - (int) Math.min(26, (r - 19) * 0.6); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 200, sz = fd(z, P) * P + 206; return at(sx, g(seed, 0, 6, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 200, b = fm(z, P) - 200, g = g(seed, a, b, x, z); double k = u(seed, x, z, 7921); terr(w, x, z, g, g > Y ? GRASS : v(Blocks.SAND), g > Y ? DIRT : v(Blocks.SAND)); if (g < Y) { w.fill(x, g + 1, Y, z, WATER); return; } if (a == 0 && b == 0) { w.set(x, g + 1, z, m("shopping_cart")); return; } if (g > Y && k < 0.45 && Math.hypot(a, b) > 2) w.set(x, g + 1, z, k < 0.4 ? v(Blocks.SHORT_GRASS) : k < 0.42 ? v(Blocks.OXEYE_DAISY) : v(Blocks.AZURE_BLUET));
        }
    }

    /** 瑞典小鎮：永遠不化的雪、暖黃的窗。不要離開馬路。 */
    static final class L665 extends Kit4 {
        static final int Y = F + 22, P = 420;
        L665() { super("level_665"); }
        static double bend(int x) { return Math.sin(x / 130.0) * 34 + Math.sin(x / 53.0) * 6; }
        static int melt(int x) { return fm(x, 3000) - 2400; }      // 走得夠遠，雪會開始不見
        static double dz(int x, int z) { return fm(z + P / 2, P) - P / 2 - bend(x); }
        static int g(long s, int x, int z) { double d = Math.abs(dz(x, z)); return Y + (int) (Math.min(1, Math.max(0, (d - 46) / 60)) * nn(s, x, z, 70, 7930) * 26); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(x, Y + 1, (int) Math.round(fd(z + P / 2, P) * (double) P + bend(x))); }

        @Override public void column(Writer w, int x, int z, long seed) {
            double d0 = dz(x, z), d = Math.abs(d0), k = u(seed, x, z, 7931); int g = g(seed, x, z), ml = melt(x); boolean snow = ml < 0 || k > ml / 260.0; boolean city = fm(x, 1200) < 520; terr(w, x, z, g, snow ? v(Blocks.SNOW_BLOCK) : GRASS, DIRT); BlockState sn = v(Blocks.SNOW).setValue(net.minecraft.world.level.block.SnowLayerBlock.LAYERS, 1 + ri(seed, x, z, 7932, 3));
            if (d < 6) { boolean track = city && (Math.abs(d - 2) < 0.6); w.set(x, Y, z, !snow ? m("wet_asphalt") : track ? v(Blocks.IRON_BLOCK) : Math.abs(d - 3.5) < 0.8 ? m("asphalt") : m("ash_snow")); if (snow && k < 0.1 && !track) w.set(x, Y + 1, z, v(Blocks.SNOW)); if (k > 0.9997) w.chest(x, Y + 1, z, S, h(seed, x, z, 7933)); return; }
            if (d < 9) { w.set(x, Y, z, m("sidewalk")); if (snow) w.set(x, Y + 1, z, sn); if (d < 7 && fm(x, 34) == 5) { w.fill(x, Y + 1, Y + 7, z, IRON); w.set(x, Y + 8, z, m("sodium_lamp")); } return; }
            int s = d0 > 0 ? 1 : 0, q = (int) d - 9; int lot = city ? 30 : 38, i = fd(x, lot), p = fm(x, lot), mid = (int) bend(i * lot + lot / 2); int zz = fm(z + P / 2, P) - P / 2 - mid, qq = Math.abs(zz) - (city ? 13 : 22); double t = u(seed, i, s, 7934);
            if (city && qq >= 0 && qq < 22 && p > 1 && p < 28 && (zz > 0) == (s == 1)) {      // 公寓樓
                int fl = 4 + ri(seed, i, s, 7935, 4); BlockState wl = t < 0.4 ? m("nordic_yellow") : t < 0.7 ? v(Blocks.WHITE_TERRACOTTA) : v(Blocks.BRICKS); boolean e = p == 2 || p == 27 || qq == 0 || qq == 21; for (int f = 0; f <= fl; f++) w.set(x, Y + f * 5, z, f == fl ? v(Blocks.SNOW_BLOCK) : PLANK); w.fill(x, g, Y, z, m("concrete_floor")); for (int f = 0; f < fl; f++) { int y = Y + f * 5; w.fill(x, y + 1, y + 4, z, e ? wl : AIR); int o = p == 2 || p == 27 ? qq : p; if (e && fm(o, 4) > 1) w.fill(x, y + 2, y + 3, z, u(seed, x / 4 + f * 77, z / 4, 7936) < 0.55 ? m("warm_window") : PANE); } if (qq == 0 && (p == 14 || p == 15)) w.fill(x, Y + 1, Y + 3, z, AIR); return; }
            if (!city && t < 0.8) { int hp = p - 11, hq = zz > 0 ? qq : qq, sq = 14 - hq; int cy = Y; if (hp >= -1 && hp <= 17 && hq >= 0 && hq <= 15) { w.fill(x, Y + 1, Y + 16, z, AIR); w.fill(x, Math.min(g, Y), Y, z, DIRT); if (cottage(w, x, z, hp, zz > 0 ? sq : sq, 17, 14, cy, 6, t < 0.45 ? m("falu_red") : t < 0.65 ? m("nordic_yellow") : v(Blocks.WHITE_TERRACOTTA), PLANK, v(Blocks.SNOW_BLOCK), m("warm_window"))) { if (hp == 8 && sq == 6) w.set(x, Y + 6, z, HUNG); if (hp > 5 && hp < 10 && sq == 8) w.set(x, Y + 1, z, m("table_wood")); if (hp == 2 && sq == 2) w.fill(x, Y + 1, Y + 3, z, v(Blocks.BOOKSHELF)); if (hp == 14 && sq == 5) w.set(x, Y + 1, z, m("yard_figure")); } return; } if (hq == -5 && hp > 12 && hp < 16 && t < 0.4) { } if (p == 4 && qq > -8 && qq < -3) { } }
            if (d < 22 && !city && p > 1 && p < 7 && q < 8) { if (t < 0.5) car(w, x, Y, z, p - 2, q - 1, dye(seed, i, s, 7937, PAINT), false, false, seed); return; } if (t > 0.86 && p == 20 && qq == -6 && !city) { w.set(x, g + 1, z, m("yard_figure")); return; }
            if (snow) w.set(x, g + 1, z, sn); Outdoor2.Ground gg = (c, e) -> { double dd = Math.abs(dz(c, e)); return dd < (fm(c, 1200) < 520 ? 44 : dd < 52 && fm(c, lot) > 7 && fm(c, lot) < 32 ? 52 : 13) ? -60 : g(seed, c, e); }; Outdoor2.tree(w, x, z, g, 9, 13, 0.6, Blocks.SPRUCE_LOG, leaf(Blocks.SPRUCE_LEAVES), seed, 7938, gg);
        }
    }

    /** 歡迎來到地獄：橘色的天，一間一直重複的紀念品店。 */
    static final class L666 extends Kit4 {
        static final int P = 210, Y = F + 16;
        L666() { super("level_666"); }
        static int g(long s, int x, int z) { int a = fm(x, P) - 105, b = fm(z, P) - 105; return Y + (int) (Math.min(1, Math.max(0, (Math.max(Math.abs(a) - 38, Math.abs(b) - 34)) / 30.0)) * nn(s, x, z, 50, 7940) * 22); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 105, Y + 1, fd(z, P) * P + 105 + 30); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 105, b = fm(z, P) - 105, g = g(seed, x, z); double k = u(seed, x, z, 7941), cr = Math.abs(nn(seed, x, z, 34, 7942) - 0.5); boolean out = Math.abs(a) > 40 || Math.abs(b) > 36; terr(w, x, z, g, k < 0.3 ? m("scorched_grit") : m("red_soil"), v(Blocks.NETHERRACK)); if (out && cr < 0.012) { w.fill(x, g - 3, g, z, AIR); w.set(x, g - 3, z, v(Blocks.LAVA)); w.set(x, g - 4, z, v(Blocks.MAGMA_BLOCK)); return; }
            int p = a + 32, q = b + 14; if (p >= 0 && q >= 0 && p <= 64 && q <= 28) {
                boolean porch = q > 20; int roof = porch ? Y + 12 - (q - 20) : Y + 12 + Math.min(q, 20) * 11 / 20; w.set(x, Y, z, m("hell_plank")); w.fill(x, Y + 1, roof - 1, z, AIR); if (q >= 6) w.set(x, roof, z, m("hell_board")); else w.set(x, roof = Y + 15, z, m("hell_plank"));
                if (!porch && (p == 0 || p == 64 || q == 0 || q == 20)) { w.fill(x, Y + 1, roof - 1, z, m("hell_plank")); if (q == 20) { if (fm(p, 11) > 3 && fm(p, 11) < 9 && Math.abs(a) > 4) w.fill(x, Y + 2, Y + 5, z, v(Blocks.ORANGE_STAINED_GLASS)); if (Math.abs(a) < 2) w.fill(x, Y + 1, Y + 4, z, AIR); } } if (porch && q == 28 && fm(p, 16) == 0) w.fill(x, Y + 1, roof - 1, z, v(Blocks.STRIPPED_ACACIA_LOG)); if (q == 21 && Math.abs(a) < 2) w.set(x, Y + 1, z, m("hell_mat"));
                if (!porch && p > 0 && p < 64 && q > 0 && q < 20) { if (fm(p, 8) == 4 && q > 3 && q < 16) w.fill(x, Y + 1, Y + 2, z, m("goods_" + ri(seed, fd(p, 8), fd(q, 4), 7943, 5))); if (fm(p, 16) == 8 && q == 10) w.set(x, Y + 12, z, m("red_bulb")); if (q == 1 && fm(p, 9) == 3) w.set(x, Y + 3, z, m("exhibit_mask")); if (p == 60 && q == 3) w.chest(x, Y + 1, z, S, h(seed, x, z, 7944)); if (p > 50 && q == 15) w.set(x, Y + 1, z, m("cb_counter")); }
            }
            if (b == 15) for (int l = 0; l < 2; l++) for (int r = 0; r < 5; r++) if (text(l == 0 ? "WELCOME" : "TO HELL", a + 14, r)) w.fill(x, Y + 30 - l * 7 - r, Y + 30 - l * 7 - r, z, m("red_bulb")); if (b == 14 && Math.abs(a) < 18) { w.fill(x, Y + 18, Y + 31, z, m("hell_board")); if (Math.abs(a) == 15) w.fill(x, Y + 13, Y + 17, z, v(Blocks.STRIPPED_ACACIA_LOG)); }      // 屋頂上的大字
            if (out && k > 0.997) w.fill(x, g + 1, g + 1 + (int) ((k - 0.997) * 1600), z, v(Blocks.CRIMSON_FENCE)); if (out && fm(a, 70) == 35 && fm(b, 70) == 30) { w.fill(x, g + 1, g + 6, z, m("charred_wood")); w.set(x, g + 7, z, m("hell_board")); }
        }
    }

    /** C-667：重水海上漂著巨大的有機玻璃球，每一顆裡面都是一座城。 */
    static final class L667 extends Kit4 {
        static final int P = 260, Y = 92, SEA_Y = 64, R = 92;
        L667() { super("level_667"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P * 2) * P * 2 + 130, SEA_Y + 9, fd(z, P * 2) * P * 2 + 130 + 6); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, P), j = fd(z, P), a = fm(x, P) - 130, b = fm(z, P) - 130; double k = u(seed, x, z, 7950), r = Math.hypot(a, b); w.fill(x, 1, 20, z, m("teal_plaster")); w.fill(x, 21, SEA_Y, z, WATER);
            boolean bx = Math.abs(b) < 4, bz = Math.abs(a) < 4; int D = SEA_Y + 8; if (r >= R - 2 && (bx || bz)) { int o = bx ? b : a; w.set(x, D, z, m("eco_violet")); if (Math.abs(o) == 3) { w.fill(x, D + 1, D + 5, z, GLASS); } else w.fill(x, D + 1, D + 5, z, AIR); w.set(x, D + 6, z, o == 0 && fm(a + b, 8) == 0 ? m("eco_light") : GLASS); if (r < R + 3 && Math.abs(o) < 3) w.fill(x, D + 1, D + 5, z, AIR); return; }      // 球與球之間的玻璃通道
            if (r >= R) { if (k < 0.00006) w.set(x, SEA_Y + 1, z, v(Blocks.DARK_OAK_PLANKS)); return; }
            int hh = (int) Math.sqrt(R * R - r * r), in = r < R - 2 ? (int) Math.sqrt((R - 2) * (R - 2) - r * r) : 0; w.fill(x, Y - hh, Y - in, z, m("acrylic_shell")); w.fill(x, Y + in, Y + hh, z, fm(a, 16) == 0 || fm(b, 16) == 0 ? m("steel_letter") : GLASS); if (r >= R - 2) return; w.fill(x, Y - in + 1, Y + in - 1, z, AIR); int fl = Math.max(D, Y - in); w.fill(x, Y - in, D - 1, z, STONE); w.set(x, D, z, GRASS); if (fl > D) return; double t = fm(i, 2) == 0 && fm(j, 2) == 0 ? 0 : u(seed, i, j, 7951); int top = Y + in - 2; double an = Math.atan2(b, a);
            if (r < 5 || Math.abs(a) < 3 || Math.abs(b) < 3) w.set(x, D, z, m("eco_violet"));
            if (t < 0.45) {      // 立體生態城：一圈一圈往外退的紫色露臺，中間是蘑菇一樣的樹臺
                double wv = r + Math.sin(an * 5) * 3; for (int f = 0; f < 16; f++) { int y = D + 6 + f * 6; if (y > top) break; double ri = 44 + Math.abs(f - 7) * 2.2; if (wv > ri) { w.set(x, y, z, m("eco_violet")); if (wv < ri + 1.2) { w.set(x, y + 1, z, v(Blocks.PURPLE_STAINED_GLASS)); w.set(x, y - 1, z, m("eco_light")); } else if (wv < ri + 3 && k < 0.6) w.set(x, y + 1, z, leaf(Blocks.AZALEA_LEAVES)); if (wv > ri + 9 && wv < ri + 10.2) w.fill(x, y + 1, y + 5, z, fm((int) (an * 40), 4) == 0 ? m("eco_violet") : v(Blocks.MAGENTA_STAINED_GLASS)); } } int[][] ts = {{-20, -12, 40, 13}, {18, 14, 58, 15}, {10, -26, 28, 11}, {-16, 24, 48, 12}}; for (int[] c : ts) { double d = Math.hypot(a - c[0], b - c[1]); int y = D + c[2]; if (d < 1.6 + Math.pow(1, 2)) w.fill(x, D, y, z, v(Blocks.LIGHT_GRAY_CONCRETE)); if (d < c[3]) { int un = (int) (d * d / c[3] * 0.55); if (d > 2) w.fill(x, y - 5 + un / 2, y - 1, z, m("eco_violet")); w.set(x, y, z, GRASS); if (d < c[3] - 2 && k < 0.75) w.fill(x, y + 1, y + 2 + (int) (Math.sqrt(1 - d * d / c[3] / c[3]) * 6), z, leaf(k < 0.4 ? Blocks.FLOWERING_AZALEA_LEAVES : Blocks.AZALEA_LEAVES)); } } if (fm(a, 11) == 0 && fm(b, 13) == 0 && r < 42) w.fill(x, top - 20 - (int) (k * 24), top, z, m("eco_light"));
                int mp = a - 24, mq = b + 8; if (mp >= 0 && mq >= 0 && mp < 18 && mq < 12) { boolean e = mp == 0 || mq == 0 || mp == 17 || mq == 11; w.set(x, D, z, m("linoleum")); w.fill(x, D + 1, D + 5, z, e ? v(Blocks.BRICKS) : AIR); w.set(x, D + 5, z, m("eco_violet")); if (e) { if (mp == 0 && mq == 4) w.fill(x, D + 1, D + 2, z, AIR); if (mp == 17) w.fill(x, D + 1, D + 4, z, m("viscera")); return; } if (mp == 11 && Math.abs(mq - 6) > 1) w.fill(x, D + 1, D + 4, z, WHITE); if (mp < 10 && fm(mp, 4) == 2 && fm(mq, 4) == 2) w.set(x, D + 1, z, m("table_wood")); if (mp == 6 && mq == 6) w.set(x, D + 5, z, SEA); return; }      // 牛排店與後廚
            } else if (t < 0.65) {      // 聚變電站
                double d = Math.hypot(a, b); if (d < 26 && d > 23) w.fill(x, D + 1, D + 26, z, fm((int) (an * 14), 5) == 0 ? AIR : m("steel_letter")); int cy = D + 28; double tr = d - 20; if (Math.abs(tr) < 6) { int v = (int) Math.sqrt(36 - tr * tr); w.fill(x, cy - v, cy + v, z, fm((int) (an * 20), 4) == 0 ? IRON : v(Blocks.CYAN_TERRACOTTA)); } if (d < 7) ball(w, x, z, d, 7, cy, m("fusion_core")); if (d < 1.4) w.fill(x, D + 1, cy - 7, z, m("steel_letter")); if (Math.abs(Math.hypot(a, b) - 48) < 7 && fm((int) (an * 5), 2) == 0) w.fill(x, D + 1, D + 20 + (int) (nn(seed, a, b, 6, 7952) * 8), z, WHITE); if (r > 60 && fm(a, 9) < 2 && fm(b, 9) < 2) w.fill(x, D + 1, D + 14, z, m("core_pipe"));
                int d2 = Math.max(Math.abs(a - 60), Math.abs(b)); } 
            else if (t < 0.85) {      // 大得不正常的樂園
                double u1 = a, vv = 0; for (int y = 0; y < 74; y++) { double d = Math.hypot(a, y - 38); if (Math.abs(b) < 2 && (Math.abs(d - 34) < 1 || d < 34 && Math.abs(Math.sin(Math.atan2(y - 38, a) * 6)) < 1.4 / Math.max(4, d))) w.set(x, D + y, z, d > 32 ? v(Blocks.YELLOW_CONCRETE) : v(Blocks.WHITE_CONCRETE)); if (Math.abs(b) < 4 && Math.abs(d - 37) < 2 && fm((int) (Math.atan2(y - 38, a) * 12), 3) == 0) w.set(x, D + y, z, v(new Block[]{Blocks.RED_CONCRETE, Blocks.LIGHT_BLUE_CONCRETE, Blocks.LIME_CONCRETE}[fm((int) (Math.atan2(y - 38, a) * 4), 3)])); } if (Math.abs(Math.abs(b) - 5) < 1 && Math.abs(Math.abs(a) - 6) < 2) w.fill(x, D + 1, D + 38, z, m("gantry_red")); double rc = Math.hypot(a, b) - 62; int hy = D + 16 + (int) (Math.sin(an * 5) * 13); if (Math.abs(rc) < 2) { w.set(x, hy, z, v(Blocks.RED_CONCRETE)); if (fm((int) (an * 60), 9) == 0 && Math.abs(rc) < 1) w.fill(x, D + 1, hy - 1, z, m("gantry_red")); } if (r > 20 && r < 50 && fm(a, 14) < 5 && fm(b, 14) < 5) { int o = Math.max(Math.abs(fm(a, 14) - 2), Math.abs(fm(b, 14) - 2)); if (o == 2 && fm(a, 14) + fm(b, 14) != 4) w.fill(x, D + 1, D + 3, z, k < 0.3 ? AIR : m("oak_panel")); w.set(x, D + 6 - o, z, v(fm(a, 2) == 0 ? Blocks.RED_WOOL : Blocks.WHITE_WOOL)); } }
            else {      // 荒廢的球：防腐層底下是紫花沙
                double n = nn(seed, x, z, 18, 7953); if (n > 0.55 && r < 80) { int p = fm(a, 17), q = fm(b, 17); boolean e = p == 2 || q == 2 || p == 14 || q == 14; if (p > 1 && q > 1 && p < 15 && q < 15) { int H2 = 8 + (int) (u(seed, fd(x, 17), fd(z, 17), 7954) * 30); for (int y = 1; y < H2; y++) if (e && u(seed, x + y * 7, z, 7955) < 0.8 - y / 90.0 || fm(y, 5) == 0 && k < 0.8) w.set(x, D + y, z, m("ruin_concrete")); } } else if (n < 0.3) { w.set(x, D, z, m("periwinkle_sand")); if (n < 0.12) w.set(x, D + 1, z, v(Blocks.LIGHT_BLUE_CARPET)); } else if (k < 0.3) w.set(x, D + 1, z, v(Blocks.FERN)); }
            if (fm(i, 2) == 1 && fm(j, 2) == 0) {      // 四聯尖塔：某一間員工休息室的門牌是 277
                for (int c = 0; c < 4; c++) { int ox = (c & 1) == 0 ? -58 : -42, oz = (c & 2) == 0 ? 40 : 56, p = a - ox, q = b - oz; double d = Math.max(Math.abs(p), Math.abs(q)); int H3 = 56; if (d < 6) { for (int y = 0; y < H3; y++) { double wd = 5 - Math.max(0, y - 34) * 0.24; if (d <= wd) w.set(x, D + y, z, d > wd - 1.1 ? fm(y, 6) > 3 ? v(Blocks.PURPLE_STAINED_GLASS) : WHITE : y % 12 == 0 ? m("eco_violet") : AIR); } if (q == 5 && p == 0) w.fill(x, D + 1, D + 3, z, AIR); if (c == 0 && q == -4 && p == 0) exit(w, x, D + 1, z, "white"); } } }
            if (a == 3 && b == 9 && t < 0.45) w.set(x, D + 1, z, m("yellow_cup")); if (k > 0.99993) w.chest(x, D + 1, z, S, h(seed, x, z, 7956));
        }
    }

    /** 錯誤的鏡子：畫廊、醫院、驗光機。機器裡是一片沒有顏色的麥田，和一顆有顏色的熱氣球。 */
    static final class L668 extends Kit4 {
        static final int P = 640, Y = F + 10;
        L668() { super("level_668"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 320, Y + 1, fd(z, P) * P + 590); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 320, b = fm(z, P); double k = u(seed, x, z, 7960); terr(w, x, z, Y, m("mono_soil"), m("mono_soil"));
            if (Math.abs(a) <= 24 && b >= 470 && b <= 620) {
                boolean hosp = b < 540; int H = hosp ? 7 : 14; boolean e = Math.abs(a) == 24 || b == 620 || b == 540; w.set(x, Y, z, hosp ? m("hospital_floor") : m("gallery_floor")); w.fill(x, Y + 1, Y + H, z, AIR); w.fill(x, Y + H + 1, Y + 16, z, v(Blocks.LIGHT_GRAY_CONCRETE)); w.set(x, Y + H + 1, z, fm(a, 8) == 4 && fm(b, 10) == 4 ? LAMP : hosp ? m("ceiling_tile") : WHITE);
                if (hosp) { int o = Math.abs(a); if (b == 470 && o > 3 || o == 24) { w.fill(x, Y + 1, Y + 16, z, m("ward_blue")); return; } if (o == 5 && fm(b, 18) != 9 && fm(b, 18) != 10) { w.fill(x, Y + 1, Y + H, z, WHITE); w.set(x, Y + 2, z, m("ward_blue")); return; } if (o > 5 && fm(b, 18) == 0) { w.fill(x, Y + 1, Y + H, z, WHITE); return; } if (o == 14 && fm(b, 18) == 8) w.set(x, Y + 1, z, m("op_table")); if (o == 15 && fm(b, 18) == 8) { w.set(x, Y + 1, z, IRON); w.set(x, Y + 2, z, m("med_monitor")); } if (b < 484 && b > 471 && o < 4) { if (o == 3) w.fill(x, Y + 1, Y + H, z, m("steel_letter")); w.set(x, Y + H, z, m("steel_letter")); w.set(x, Y, z, m("moire_field")); } return; }      // 走廊的盡頭是驗光機的視孔
                if (e) { if (b == 540 && Math.abs(a) < 6) { w.fill(x, Y + 1, Y + 16, z, m("eye_canvas")); if (Math.abs(a) < 2) w.fill(x, Y + 1, Y + 3, z, AIR); return; } w.fill(x, Y + 1, Y + 16, z, WHITE); int o = Math.abs(a) == 24 ? b : a; if (fm(o, 14) > 4 && fm(o, 14) < 10) w.fill(x, Y + 3, Y + 7, z, fm(fd(o, 14), 3) == 0 ? m("moire_field") : fm(fd(o, 14), 3) == 1 ? BLACK : v(Blocks.LIGHT_GRAY_CONCRETE)); return; } if (a == 0 && fm(b, 20) == 0) w.set(x, Y + 1, z, seat("seat_black", N)); if (a == 20 && b == 616) w.chest(x, Y + 1, z, N, h(seed, x, z, 7961)); return;
            }
            // 麥田、小徑、熱氣球
            double pw = Math.abs(a - Math.sin(b / 60.0) * 10 * Math.min(1, Math.max(0, (470 - b) / 80.0))); int bx = a - (int) (Math.sin(90 / 60.0) * 10), bz = b - 90; double d = Math.hypot(bx, bz); if (d < 21) { for (int y = 14; y < 62; y++) { double yy = (y - 40) / 21.0, rr = y < 26 ? 5 + (y - 14) * 0.95 : 21 * Math.sqrt(Math.max(0, 1 - yy * yy)); if (d < rr && d > rr - 1.6) w.set(x, Y + y, z, v(new Block[]{Blocks.RED_WOOL, Blocks.ORANGE_WOOL, Blocks.YELLOW_WOOL, Blocks.LIME_WOOL, Blocks.LIGHT_BLUE_WOOL, Blocks.PURPLE_WOOL}[fm((int) Math.floor((Math.atan2(bz, bx) + Math.PI) / 1.0472 * 2), 6)])); } int m2 = Math.max(Math.abs(bx), Math.abs(bz)); if (m2 < 3) { w.set(x, Y + 1, z, v(Blocks.BAMBOO_MOSAIC)); if (m2 == 2) { w.set(x, Y + 2, z, bz == 2 && bx == 0 ? AIR : v(Blocks.BAMBOO_MOSAIC)); if (Math.abs(bx) == 2 && Math.abs(bz) == 2) w.fill(x, Y + 3, Y + 14, z, CHAIN); } } return; }
            if (pw < 3) w.set(x, Y, z, k < 0.5 ? WHITE : v(Blocks.LIGHT_GRAY_CONCRETE)); else if (k < 0.85) w.set(x, Y + 1, z, m("mono_wheat")); if (Math.abs(a) > 180 && Math.abs(a) < 182 || b < 2) w.fill(x, Y + 1, Y + 120, z, m("moire_field"));      // 視孔的邊：摩爾紋
        }
    }

    /** 非汝之礦道：幾千英里的坑道。越往下，石頭越不像石頭。沒有出口。 */
    static final class L669 extends Kit4 {
        static final int C = 46;
        L669() { super("level_669"); }
        @Override public BlockPos spawn(int x, int z, long seed) { int j = fd(z, C); return at(x, 162, j * C + 23 + (int) Math.round(off(seed, x, j, 0))); }
        static double off(long s, int t, int lane, int lv) { return Math.sin(t / 23.0 + lane * 1.7 + lv) * 8 + Math.sin(t / 9.0 + lane) * 2; }
        static final int[] LV = {161, 118, 74, 30};

        @Override public void column(Writer w, int x, int z, long seed) {
            double k = u(seed, x, z, 7970); for (int y = 1; y < 200; y++) w.set(x, y, z, y > 108 ? (k < 0.25 ? STONE : m("orange_strata")) : y > 62 ? (nn(seed, x + y, z - y, 13, 7971) > 0.5 ? m("orange_strata") : v(Blocks.DEEPSLATE)) : m("slate_bedrock"));
            for (int l = 0; l < 4; l++) {
                int f = LV[l]; for (int ax = 0; ax < 2; ax++) { int t = ax == 0 ? x : z, o = ax == 0 ? z : x, lane = fd(o, C); double d = fm(o, C) - 23 - off(seed + l * 77, t, lane, l); int fy = f + (int) Math.round(Math.sin(t / 37.0 + lane * 2) * 2) * (ax == 0 ? 0 : 0); if (Math.abs(d) < 2.6 && u(seed, fd(t, C * 2), lane * 2 + ax + l * 50, 7972) < 0.86) { w.fill(x, fy + 1, fy + 4, z, AIR); if (l < 3) { w.set(x, fy, z, k < 0.3 ? GRAVEL : k < 0.36 ? m("pale_prop") : COARSE); if (Math.abs(d) < 0.6 && ax == 0) w.set(x, fy + 1, z, v(Blocks.RAIL).setValue(net.minecraft.world.level.block.RailBlock.SHAPE, net.minecraft.world.level.block.state.properties.RailShape.EAST_WEST)); if (fm(t, 9) == 0) { w.set(x, fy + 4, z, m("pale_prop")); if (Math.abs(d) > 1.6) w.fill(x, fy + 1, fy + 3, z, m("pale_prop")); } if (fm(t, 27) == 5 && Math.abs(d) < 0.6 && ax == 1) w.set(x, fy + 4, z, l == 2 && k < 0.7 ? AIR : k < 0.6 ? HUNG : m("dim_bulb")); if (fm(t, 27) == 14 && Math.abs(d - 2) < 0.6) w.set(x, fy + 3, z, k < 0.6 ? HUNG.setValue(net.minecraft.world.level.block.LanternBlock.HANGING, false) : AIR); if (k > 0.997 && Math.abs(d) > 1) w.set(x, fy + 1, z, v(Blocks.CAULDRON)); if (k < 0.0006) w.chest(x, fy + 1, z, S, h(seed, x, z, 7973)); } } }
                // 洞窟
                int cx = fd(x, 150), cz = fd(z, 150); double cr = Math.hypot(fm(x, 150) - 75, fm(z, 150) - 75) + (nn(seed + l, x, z, 14, 7974) - 0.5) * 18, R = 16 + u(seed, cx + l * 9, cz, 7975) * 30; if (cr < R && u(seed, cx, cz + l * 9, 7976) < 0.6) { int up = (int) (Math.sqrt(1 - cr * cr / R / R) * (12 + R * 0.4)), dn = (int) (Math.pow(1 - cr / R, 0.6) * (l == 3 ? 12 : 26)); w.fill(x, f - dn + 1, f + up, z, AIR); if (nn(seed, x, z, 4, 7977) > 0.82) w.fill(x, f - dn + 1, f - dn + 5, z, m(l > 1 ? "slate_bedrock" : "orange_strata")); int bz = fm(z, 150) - 75; if (Math.abs(bz) < 2 && l < 3) { w.set(x, f, z, PLANK); if (fm(x, 12) == 0 && Math.abs(bz) == 1) w.fill(x, f - dn + 1, f - 1, z, m("pale_prop")); } } }
            // 豎井：木梯通到下一層
            int sx = fm(x, 184) - 60, sz = fm(z, 138) - 60; if (Math.abs(sx) < 3 && Math.abs(sz) < 3) { int m = Math.max(Math.abs(sx), Math.abs(sz)); int l = fm(fd(x, 184) + fd(z, 138), 3); int hi = LV[l] + 5, lo = LV[l + 1]; if (m == 2) { for (int y = lo; y <= hi; y++) if ((y > lo + 5) && y < LV[l] || Math.abs(sx) == 2 && Math.abs(sz) == 2) w.set(x, y, z, m("pale_prop")); else w.set(x, y, z, y == lo || y == LV[l] ? PLANK : AIR); } else { w.fill(x, lo + 1, hi, z, AIR); w.set(x, lo, z, PLANK); if (sx == -1 && sz == 0) w.fill(x, lo + 1, LV[l] + 1, z, ladder(EAST)); if (sx == 1 && sz == 1) w.set(x, lo + 12, z, HUNG); } } if (Math.abs(sz) < 2 && sx > 1 && sx < 24 || Math.abs(sx) < 2 && sz > 1 && sz < 24) { int l = fm(fd(x, 184) + fd(z, 138), 3); w.fill(x, LV[l] + 1, LV[l] + 3, z, AIR); w.fill(x, LV[l + 1] + 1, LV[l + 1] + 3, z, AIR); }
        }
    }

    /** 釋縛：從外面上鎖的門、十八級臺階、一根縫衣針。 */
    static final class L676 extends Kit4 {
        static final int P = 90, B = F - 18;
        L676() { super("level_676"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 45, F + 1, fd(z, P) * P + 72); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 45, b = fm(z, P); double k = u(seed, x, z, 7980); w.fill(x, 1, F + 12, z, m("pure_wall")); if (Math.abs(a) < 5 && b > 66 && b < 78) { w.set(x, F, z, m("concrete_floor")); w.fill(x, F + 1, F + 4, z, AIR); if (a == 0 && b == 72) w.set(x, F + 5, z, m("dim_bulb")); if (a == 3 && b == 70) w.set(x, F + 1, z, m("needle_cushion")); if (b == 77 && a == 0) exit(w, x, F + 1, z, "metal"); if (a == -4 && b == 70) w.set(x, F + 2, z, m("instruction_sheet")); if (a == 4 && b == 76) w.set(x, F + 1, z, v(Blocks.GRAY_CARPET)); return; }
            if (Math.abs(a) < 3 && b > 48 && b <= 66) { int s = 66 - b; w.fill(x, F - s, F + 4 - s, z, AIR); w.set(x, F - s, z, stairs(Blocks.DEEPSLATE_TILE_STAIRS, S)); w.set(x, F - s - 1, z, m("concrete_floor")); if (Math.abs(a) == 2) w.set(x, F - s + 1, z, v(Blocks.IRON_BARS)); return; }
            if (Math.abs(a) < 30 && b > 4 && b <= 48) { double r = Math.hypot(a, b - 14); w.set(x, B - 1, z, k < 0.2 ? m("filth_floor") : m("concrete_floor")); w.fill(x, B, B + 13, z, AIR); if (fm(a, 14) == 7 && fm(b, 14) == 4) w.fill(x, B, B + 13, z, m("damp_concrete")); if (b < 9 && Math.abs(a) < 24) { w.fill(x, B, B + 13, z, m("inner_wall")); if (Math.abs(a) < 20) { int c = B + 6 + (int) (Math.sin(a / 5.0) * 2); w.fill(x, c - 1, c + 1, z, m("stitched_flesh")); } } if (r > 9 && r < 24 && nn(seed, x, z, 6, 7981) > 0.7) w.set(x, B - 1, z, m("viscera")); if (a == 26 && b == 44) w.chest(x, B, z, N, h(seed, x, z, 7982)); }
        }
    }

    /** 重負：它不是你進去的地方，是進到你裡面的地方。一口井、一塊巨石、一顆星。 */
    static final class L677 extends Kit4 {
        static final int P = 180, Y = 96;
        L677() { super("level_677"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 90, floor(seed, 0, 26, fd(x, P) * P + 90, fd(z, P) * P + 116) + 1, fd(z, P) * P + 116); }
        static int floor(long s, int a, int b, int x, int z) { double r = Math.hypot(a, b) / 74; return Y - (int) (Math.sqrt(Math.max(0, 1 - r * r)) * 34) + (int) (nn(s, x, z, 11, 7990) * 4); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, P), j = fd(z, P), a = fm(x, P) - 90, b = fm(z, P) - 90; double r = Math.hypot(a, b), k = u(seed, x, z, 7991); w.fill(x, 1, Y + 70, z, m("inner_wall")); boolean tunnel = Math.abs(a) < 4 || Math.abs(b) < 4; if (r >= 73) { if (tunnel) { double d = Math.min(Math.abs(a), Math.abs(b)); int fy = Y - 2 + (int) (d * d * 0.2); w.fill(x, fy, Y + 5 - (int) (d * d * 0.2), z, AIR); if (d < 1 && fm(a + b, 12) == 0) w.set(x, fy, z, glow(6)); } return; }
            int fl = floor(seed, a, b, x, z), top = Y + (int) (Math.sqrt(1 - r * r / 5476) * 52) - (int) (nn(seed, x, z, 9, 7992) * 6); w.fill(x, fl + 1, Math.max(fl + 1, top), z, AIR); w.set(x, fl, z, nn(seed, x, z, 7, 7993) > 0.66 ? m("rot_flesh") : m("inner_wall")); if (tunnel && r > 40) w.fill(x, Math.min(fl + 1, Y - 2), Y + 5, z, AIR); if (fm(a, 17) == 8 && fm(b, 17) == 8) w.set(x, fl + 3, z, glow(9)); if (nn(seed, x, z, 5, 7994) > 0.86) w.fill(x, top - 8, top, z, m("rot_vein"));
            double t = u(seed, i, j, 7995); if (t < 0.36) { if (r < 11) { w.fill(x, r < 8 ? 3 : 1, fl + (r < 8 ? 0 : 3), z, r < 8 ? AIR : m("bone_well")); if (r < 8) { w.fill(x, fl, fl + 12, z, AIR); w.set(x, 2, z, m("pure_wall")); } } }
            else if (t < 0.7) { double rr = r + (nn(seed, x, z, 8, 7996) - 0.5) * 6; if (rr < 20) ball(w, x, z, rr, 20, fl + 14, m("slate_bedrock")); }
            else { double sp = 0; for (int y = -30; y <= 30; y++) { double d = Math.sqrt(a * a + b * b + y * y); if (d > 30 || d < 0.1) { if (d < 0.1) w.set(x, Y + y, z, m("burden_star")); continue; } double best = 0; double[][] ax = {{0, 1, 1.618}, {0, 1, -1.618}, {1, 1.618, 0}, {1, -1.618, 0}, {1.618, 0, 1}, {1.618, 0, -1}}; for (double[] v : ax) best = Math.max(best, Math.abs(a * v[0] + y * v[1] + b * v[2]) / 1.902 / d); if (d < 7 || best > 0.93 + d * 0.0022) w.set(x, Y + y, z, m("burden_star")); } }
        }
    }

    private SixHundreds3() {}
}
