package dev.backrooms.gen;

import static dev.backrooms.gen.G.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** Level 801–813。 */
final class EightHundreds1 {
    /** 傘松：很高的樹幹，頂上一片扁平的樹冠。回傳 true = 樹幹。 */
    static boolean umbrella(Writer w, int x, int z, int y, int cell, int h, double p, Block log, BlockState leaves, long seed, int salt, Outdoor2.Ground g) {
        for (int i = -1; i <= 1; i++) for (int j = -1; j <= 1; j++) {
            int cx = fd(x, cell) + i, cz = fd(z, cell) + j; if (u(seed, cx, cz, salt) > p) continue;
            int tx = cx * cell + ri(seed, cx, cz, salt + 1, cell), tz = cz * cell + ri(seed, cx, cz, salt + 2, cell), base = g.y(tx, tz); if (base < 0) continue;
            double d = Math.hypot(x - tx, z - tz), R = 4.5 + u(seed, cx, cz, salt + 3) * 2.5; int top = base + h + ri(seed, tx, tz, salt, h / 2);
            if (d < 0.5) { w.fill(x, y + 1, top, z, log.defaultBlockState()); w.set(x, top + 1, z, leaves); return true; }
            if (d < R) { int k = (int) (Math.sqrt(1 - d * d / R / R) * 2.6); w.fill(x, top - (d < 2 ? 2 : 0), top + k, z, leaves); }
        }
        return false;
    }

    /** 一段你曾擁有的記憶：跟你家附近一模一樣，只是全部是塑膠，房子裡面是空的。 */
    static final class L801 extends Kit4 {
        static final int P = 72;
        L801() { super("level_801"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 4, F + 1, fd(z, P) * P + 30); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, P), j = fd(z, P), a = fm(x, P), b = fm(z, P); double k = u(seed, x, z, 8800); w.fill(x, 1, F - 1, z, m("hollow_shell"));
            double fog = nn(seed, x, z, 60, 8801), band = Math.abs(nn(seed, x, z, 500, 8803) - 0.5); boolean lost = fog > 0.79 || band < 0.006;      // 想不起來的地方
            boolean road = a < 9 || b < 9, walk = !road && (a < 12 || b < 12 || a > P - 4 || b > P - 4);
            w.set(x, F, z, lost ? m("forgotten_patch") : road ? (a < 9 && b >= 9 && b < 13 && fm(a, 2) == 0) || (b < 9 && a >= 9 && a < 13 && fm(b, 2) == 0) ? WHITE : m("plastic_road") : walk ? v(Blocks.SMOOTH_STONE) : m("plastic_lawn"));
            if (lost && k < 0.02 && !road) { w.fill(x, F + 1, F + 2 + (int) (k * 200), z, m("forgotten_patch")); return; }
            if (road) { int cj = fd(b - 14, 9), cb = fm(b - 14, 9); if (a >= 6 && b > 13 && b < 68 && u(seed, i * 9 + cj, j, 8804) < 0.45) car(w, x, F + 1, z, a - 6, cb, dye(seed, i * 9 + cj, j, 8805, Blocks.RED_CONCRETE, Blocks.WHITE_CONCRETE, Blocks.BLUE_CONCRETE, Blocks.LIGHT_GRAY_CONCRETE), false, false, seed); return; }
            if (walk) { if (a == 11 && fm(b, 18) == 5) { w.fill(x, F + 1, F + 6, z, v(Blocks.LIGHT_GRAY_CONCRETE)); w.set(x, F + 7, z, WHITE); } if (a == 10 && fm(b, 23) == 11 || b == 10 && fm(a, 26) == 17) w.set(x, F + 1, z, m("plastic_bin")); return; }
            int t = ri(seed, i, j, 8806, 5), p = a - 16, q = b - 14;
            if (t == 0) {      // 小公園：在路邊用垃圾桶和紙箱搭的棚子
                if (p > 14 && p < 21 && q > 16 && q < 22) { boolean e = p == 15 || p == 20 || q == 17; if (e) w.fill(x, F + 1, F + 2, z, k < 0.5 ? m("plastic_bin") : m("cardboard")); w.set(x, F + 3, z, m("cardboard")); return; }
                if (umbrella(w, x, z, F, 13, 11, 0.6, Blocks.STRIPPED_SPRUCE_LOG, leaf(Blocks.OAK_LEAVES), seed, 8807, (s, u) -> { int c = fm(s, P), d = fm(u, P); return c < 20 || d < 20 || c > P - 9 || d > P - 9 || Math.hypot(c - 33, d - 33) < 9 ? -9 : F; })) return;
                if (fm(p, 12) == 3 && q == 30) w.set(x, F + 1, z, seat("seat_wood", N)); return;
            }
            if (t < 3) {       // 一排公寓：只有外殼，裡面從地面空到屋頂
                if (p < 0 || q < 0 || p > 36 || q > 46) return; int H = 20 + ri(seed, i, j, 8808, 5) * 5; boolean e = p == 0 || q == 0 || p == 36 || q == 46, e2 = p == 1 || q == 1 || p == 35 || q == 45; int o = p == 0 || p == 36 ? q : p;
                w.set(x, F, z, m("hollow_shell")); if (e) { w.fill(x, F + 1, F + H + 1, z, t == 1 ? m("plastic_facade") : v(Blocks.WHITE_TERRACOTTA)); for (int f = 3; f < H - 2; f += 5) if (fm(o, 5) > 1 && fm(o, 5) < 4) w.fill(x, F + f, F + f + 1, z, v(Blocks.LIGHT_BLUE_CONCRETE)); if (q == 0 && (p == 18 || p == 19)) w.fill(x, F + 1, F + 3, z, AIR); return; }
                if (e2) { w.fill(x, F + 1, F + H, z, m("hollow_shell")); if (q == 1 && (p == 18 || p == 19)) w.fill(x, F + 1, F + 3, z, AIR); } w.set(x, F + H, z, m("hollow_shell")); w.set(x, F + H + 1, z, v(Blocks.LIGHT_GRAY_CONCRETE)); if (!e2) soft(w, x, z, 9, F + H - 1, 13); return;
            }
            for (int n = 0; n < 6; n++) { int hp = p - (n % 3) * 17, hq = n < 3 ? q : 47 - q; boolean in = cottage(w, x, z, hp, hq, 11, 13, F, 5, n % 2 == 0 ? m("plastic_facade") : v(Blocks.YELLOW_TERRACOTTA), m("hollow_shell"), v(Blocks.BROWN_CONCRETE), v(Blocks.LIGHT_BLUE_CONCRETE)); if (in) { if ((hp == 1 || hp == 9 || hq == 1 || hq == 11) && !(hq == 11 && hp == 5)) w.fill(x, F + 1, F + 5, z, m("hollow_shell")); if (hp == 5 && hq == 5) w.set(x, F + 5, z, glow(12)); return; } if (hp >= 0 && hq >= 0 && hp < 11 && hq < 13) return; }
            if (k < 0.01) w.set(x, F + 1, z, m("plastic_bin"));
        }
    }

    /** 污浸廢壤：不到兩百平方公里的松林。樹底下全是礦。 */
    static final class L807 extends Kit4 {
        static final int P = 620, Y = F + 34;
        L807() { super("level_807"); }
        static int g(long s, int x, int z) { return Y + (int) (nn(s, x, z, 90, 8820) * 5); }
        static boolean open(int a, int b) { return Math.hypot(a - 310, b - 310) < 70; }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 310, sz = fd(z, P) * P + 395; return at(sx, g(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int X = fd(x, P) * P, Z = fd(z, P) * P, a = x - X, b = z - Z, g = g(seed, x, z); double k = u(seed, x, z, 8821); terr(w, x, z, g, GRASS, DIRT);
            for (int y = 3; y < g - 4; y++) { double o = nn(seed, x + y, z - y, 7, 8822 + y / 5 % 3); if (o > 0.74) w.set(x, y, z, v(new Block[]{Blocks.IRON_ORE, Blocks.COPPER_ORE, Blocks.GOLD_ORE, Blocks.RAW_IRON_BLOCK}[fm(y / 5, 4)])); }
            // 礦井 B07：方形的豎井，貼著牆的木棧道一圈圈往下
            int p = a - 340, q = b - 310, m = Math.max(Math.abs(p), Math.abs(q)); int mg = g(seed, X + 340, Z + 310);
            if (m < 12) { w.fill(x, 5, g + 14, z, AIR); w.set(x, 4, z, GRAVEL); if (m > 8) { int t = m == Math.abs(q) && q < 0 ? p + 12 : m == Math.abs(p) && p > 0 ? 24 + q + 12 : m == Math.abs(q) ? 48 + 12 - p : 72 + 12 - q; t = Math.max(0, Math.min(95, t)); for (int y = mg - (int) (t / 8.0); y > 5; y -= 12) { w.set(x, y, z, t % 8 == 0 ? half(Blocks.SPRUCE_SLAB, true) : v(Blocks.SPRUCE_PLANKS)); if (m == 9 && t % 6 == 0) { w.fill(x, y + 1, y + 2, z, v(Blocks.SPRUCE_FENCE)); if (t % 12 == 0) w.set(x, y + 3, z, LANTERN); } } } else if (k < 0.05) w.set(x, 5, z, v(Blocks.RAW_COPPER_BLOCK)); if (p == 0 && Math.abs(q) < 12) { w.set(x, mg + 12, z, v(Blocks.SPRUCE_LOG)); if (q == 0) w.fill(x, 9, mg + 11, z, CHAIN); } return; }
            if (m == 12) { w.fill(x, 5, g, z, k < 0.2 ? v(Blocks.IRON_ORE) : k < 0.3 ? v(Blocks.COPPER_ORE) : STONE); if (p != 0 || q > 0) w.set(x, g + 1, z, v(Blocks.SPRUCE_FENCE)); if (p == 0) w.fill(x, g + 1, mg + 12, z, v(Blocks.SPRUCE_LOG)); if (p < -9 && Math.abs(q + 10) < 2) w.set(x, g + 1, z, AIR); return; }
            // M.E.G. Cedar 基地：乾砌石屋、馬鈴薯田、泉眼
            for (int n = 0; n < 4; n++) { int hp = a - 270 - n % 2 * 22, hq = n < 2 ? b - 282 : 340 - b; if (hp < -1 || hq < -1 || hp > 13 || hq > 11) continue; int y = g(seed, X + 276 + n % 2 * 22, Z + (n < 2 ? 287 : 335)); if (hp >= 0 && hq >= 0 && hp < 13 && hq < 11) w.fill(x, Math.min(y, g), y, z, COBBLE); w.fill(x, y + 1, y + 9, z, AIR); if (cottage(w, x, z, hp, hq, 13, 11, y, 3, m("fieldstone"), v(Blocks.SPRUCE_PLANKS), m("corrugated_white"), PANE)) { if (hq == 2 && hp > 2 && hp < 5) w.set(x, y + 1, z, bed(Blocks.GREEN_BED, EAST, hp == 4)); if (hp == 9 && hq == 2) w.chest(x, y + 1, z, S, h(seed, x, z, 8823)); if (hp == 6 && hq == 5) w.set(x, y + 1, z, v(Blocks.CAMPFIRE)); if (hp == 2 && hq == 7) w.set(x, y + 1, z, v(Blocks.CRAFTING_TABLE)); } return; }
            if (a > 262 && a < 300 && b > 350 && b < 374) { w.set(x, g, z, fm(a, 6) == 0 ? WATER : v(Blocks.FARMLAND).setValue(net.minecraft.world.level.block.FarmBlock.MOISTURE, 7)); if (fm(a, 6) != 0) w.set(x, g + 1, z, v(Blocks.POTATOES).setValue(net.minecraft.world.level.block.CropBlock.AGE, 3 + (int) (k * 5))); return; }
            double sp = nn(seed, x, z, 34, 8824); if (sp > 0.83 && !open(a, b)) { w.set(x, g, z, WATER); w.set(x, g - 1, z, sp > 0.86 ? WATER : v(Blocks.CLAY)); return; }
            // 猴麵包樹
            double r = Math.hypot(a - 120, b - 460); if (r < 6.5 + nn(seed, x, z, 5, 8825) * 2) { int bg = g(seed, X + 120, Z + 460); w.fill(x, bg - 4, bg + 22 - (int) (r * 0.7), z, m("baobab_bark")); return; } if (r < 17 && nn(seed, x, z, 6, 8826) > 0.4) { int bg = g(seed, X + 120, Z + 460) + 24 - (int) (r / 5); w.fill(x, bg, bg + 1, z, leaf(Blocks.ACACIA_LEAVES)); if (nn(seed, x, z, 4, 8827) > 0.62) w.set(x, bg - 1, z, m("baobab_bark")); }
            if (umbrella(w, x, z, g, 9, 17, 0.62, Blocks.SPRUCE_LOG, leaf(Blocks.SPRUCE_LEAVES), seed, 8828, (s, u) -> { int c = fm(s, P), d = fm(u, P); return open(c, d) || Math.hypot(c - 120, d - 460) < 14 ? -9 : g(seed, s, u); })) { if (k < 0.12) w.set(x, g + 9, z, v(Blocks.BEE_NEST)); return; }
            if (k < 0.004) w.fill(x, g + 1, g + 1 + (int) (k * 500), z, m("ant_mound")); else if (k > 0.72) w.set(x, g + 1, z, k > 0.95 ? m("milkweed") : k > 0.88 ? v(Blocks.FERN) : v(Blocks.SHORT_GRASS));
        }
    }

    /** Level C-70（808）：雷射網格的大陸。太陽一直在落下。 */
    static final class L808 extends Kit4 {
        static final int P = 1000, Q = 900, Y = F;
        L808() { super("level_808"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 400, Y + 1, fd(z, Q) * Q + 452); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P), b = fm(z, Q), c = b - 450, i = fd(x, P), j = fd(z, Q); double k = u(seed, x, z, 8840); boolean green = nn(seed, x, z, 260, 8841) > 0.62; w.fill(x, 1, Y - 1, z, BLACK);
            boolean line = fm(a, 8) == 0 || fm(c, 8) == 0; BlockState ln = green ? m("led_green") : m("led_pink");
            // 落日：一整面直立的圓盤，下半被一條一條切開
            if (a == 12 && Math.abs(c) < 92) { int hy = (int) Math.sqrt(92 * 92 - c * c); for (int y = Math.max(-20, -hy); y <= hy; y++) { if (y < 25 && fm(y, 11) < 2 + (25 - y) / 11) continue; w.set(x, Y + 58 + y, z, y > 8 ? m("synth_sun") : m("synth_sun_low")); } }
            // 電子沙灘和海
            if (a > 560 && a < 960 && c > 60) { double s = 700 + nn(seed, x, z, 70, 8842) * 50; if (a > s) { int d = (int) Math.min(22, (a - s) * 0.4); d = Math.min(d, (960 - a) / 2); w.fill(x, Y - d, Y, z, WATER); w.set(x, Y - d - 1, z, d > 18 && k < 0.05 ? m("pale_lamp") : m("led_blue")); return; } w.set(x, Y, z, m("synth_sand")); for (int e = -1; e <= 1; e++) for (int f = -1; f <= 1; f++) { int cx = fd(x, 22) + e, cz = fd(z, 22) + f; if (u(seed, cx, cz, 8843) > 0.5) continue; int tx = cx * 22 + ri(seed, cx, cz, 8844, 22), tz = cz * 22 + ri(seed, cx, cz, 8845, 22); if (fm(tx, P) > 690 || fm(tx, P) < 575 || fm(tz, Q) < 520) continue; int dx = Math.abs(x - tx), dz = Math.abs(z - tz), d = Math.max(dx, dz), top = Y + 9 + ri(seed, cx, cz, 8846, 7); if (d == 0) { w.fill(x, Y + 1, top, z, m("synth_palm")); return; } if (d < 6 && (dx == 0 || dz == 0 || dx == dz && d < 5)) w.set(x, top + 1 - d * d / 9, z, m("led_green")); } return; }
            w.set(x, Y, z, line ? ln : BLACK);
            // 藝術殿堂：帕德嫩神廟
            int p = a - 470, q = b - 90; if (p >= 0 && q >= 0 && p < 84 && q < 48) { int st = Math.min(3, Math.min(Math.min(p, 83 - p), Math.min(q, 47 - q))); w.fill(x, Y, Y + st, z, m("whiteout_quartz")); if (st < 3) return; int u = p - 3, t = q - 3; boolean edge = u < 3 || t < 3 || u > 74 || t > 38; if (edge && (fm(u, 7) < 2 && (t < 2 || t > 39) || fm(t, 7) < 2 && (u < 2 || u > 75))) w.fill(x, Y + 4, Y + 21, z, v(Blocks.QUARTZ_PILLAR)); w.fill(x, Y + 22, Y + 24, z, m("whiteout_quartz")); int gable = Math.min(t, 41 - t) / 2; w.fill(x, Y + 25, Y + 25 + gable, z, edge || t > 15 && t < 26 ? m("whiteout_quartz") : AIR); if (!edge && fm(u, 9) == 4 && fm(t, 9) == 4) { w.fill(x, Y + 4, Y + 5, z, QUARTZ); w.set(x, Y + 6, z, m("plaster_bust")); } if (!edge && fm(u, 9) == 0 && fm(t, 9) == 0) w.set(x, Y + 22, z, m("led_white")); return; }
            // 日落城市
            if (a > 90 && a < 330 && Math.abs(c) < 170) { city(w, x, z, a - 90, c + 170, i, j, k, seed); return; }
            // 信息原野：憑空出現的視窗
            if (a > 120 && a < 540 && c > 190) { int cx = fd(x, 14), cz = fd(z, 14), dp = fm(x, 14) - 3, dq = fm(z, 14) - 7; if (u(seed, cx, cz, 8847) < 0.4 && dq == 0 && dp >= 0 && dp < 7) { int y0 = Y + 2 + ri(seed, cx, cz, 8848, 14); boolean bad = u(seed, cx, cz, 8849) < 0.4; w.fill(x, y0, y0 + 3, z, dp == 0 || bad ? m("info_garbage") : m("info_window")); } return; }
            // 多邊形的山
            int cx = fd(x, 110), cz = fd(z, 110), mx = cx * 110 + 55, mz = cz * 110 + 55; if (u(seed, cx, cz, 8850) < 0.6 && fm(mx, P) > 330 && Math.abs(fm(mz, Q) - 450) > 70 && !(fm(mx, P) < 620 && fm(mz, Q) < 220) && !(fm(mx, P) < 600 && fm(mz, Q) > 580)) { int R = 34 + ri(seed, cx, cz, 8851, 20), dx = Math.abs(x - mx), dz = Math.abs(z - mz); double d = Math.max(dx + dz * 0.4, dz + dx * 0.4), hgt = (R - d) * (1 + u(seed, cx, cz, 8852)); if (hgt > 0) { w.fill(x, Y, Y + (int) hgt, z, green ? m("laser_grid_night") : m("laser_grid")); } }
        }

        private void city(Writer w, int x, int z, int p, int q, int i, int j, double k, long seed) {
            int B = 40, ci = fd(p, B), cj = fd(q, B), a = fm(p, B), b = fm(q, B); boolean road = a < 9 || b < 9; w.set(x, Y, z, road ? (a == 4 && fm(b, 6) < 3 || b == 4 && fm(a, 6) < 3 ? m("led_pink") : m("wet_asphalt")) : m("sidewalk"));
            if (road) { if (a == 8 && b == 20) { w.fill(x, Y + 1, Y + 7, z, BLACK); w.set(x, Y + 8, z, m("led_blue")); } return; }
            int s = a - 11, t = b - 11; if (s < 0 || t < 0 || s > 27 || t > 27) return; boolean e = s == 0 || t == 0 || s == 27 || t == 27;
            if (ci == 3 && cj == 4) {      // 地鐵站「中轉處」
                w.set(x, Y, z, v(Blocks.POLISHED_ANDESITE)); if (e) { w.fill(x, Y + 1, Y + 8, z, t == 0 || t == 27 ? GLASS : m("neon_edge")); if (s > 11 && s < 16) w.fill(x, Y + 1, Y + 4, z, AIR); if (s > 9 && s < 18 && t == 0) w.set(x, Y + 6, z, m("neon_shop")); return; } w.set(x, Y + 8, z, fm(s, 6) == 3 ? m("led_white") : BLACK); if (s == 24 && t > 4 && t < 23) { w.fill(x, Y + 1, Y + 6, z, m("neon_edge")); if (t == 13) exit(w, x, Y + 1, z, "elevator"); } if (s == 6 && fm(t, 5) == 2) w.set(x, Y + 1, z, seat("seat_blue", EAST)); if (s == 18 && t == 3) w.set(x, Y + 1, z, m("recruit_poster")); return;
            }
            int fl = 4 + ri(seed, i * 9 + ci, j * 9 + cj, 8855, 13); BlockState neon = new BlockState[]{m("led_pink"), m("led_blue"), m("neon_edge"), m("led_green")}[ri(seed, i * 9 + ci, j * 9 + cj, 8856, 4)];
            if (!e) { w.fill(x, Y + 1, Y + 5, z, AIR); w.set(x, Y, z, m("laser_grid")); w.set(x, Y + 6, z, fm(s, 7) == 3 && fm(t, 7) == 3 ? neon : BLACK); w.set(x, Y + fl * 6, z, BLACK); if (fm(s, 6) == 2 && t == 20) w.set(x, Y + 1, z, m("neon_cabinet")); if (s == 25 && t == 25) w.chest(x, Y + 1, z, WEST, h(seed, x, z, 8857)); return; }
            for (int f = 0; f < fl; f++) { int y = Y + f * 6; w.fill(x, y + 1, y + 6, z, v(Blocks.BLACK_CONCRETE)); int o = s == 0 || s == 27 ? t : s; if (f > 0 && fm(o, 4) != 0) w.fill(x, y + 2, y + 4, z, u(seed, ci * 40 + fd(o, 4), y + cj, 8858) < 0.5 ? m("warm_window") : v(Blocks.PURPLE_STAINED_GLASS)); if (o == 0 || o == 27) w.fill(x, y + 1, y + 6, z, neon); w.set(x, y + 6, z, neon); }
            if (t == 0 && s > 10 && s < 17) { w.fill(x, Y + 1, Y + 4, z, AIR); } if (t == 0 && s > 8 && s < 19) w.set(x, Y + 5, z, m("neon_shop")); if (t == 0 && (s == 5 || s == 22)) w.fill(x, Y + 2, Y + 3, z, m("recruit_poster"));
        }
    }

    /** 泰坦墓：草原上散著巨人的劍、頭盔、盾、手臂和軀幹。 */
    static final class L811 extends Kit4 {
        static final int P = 1500, Y = F + 26;
        L811() { super("level_811"); }
        static final int[][] AT = {{750, 750}, {980, 660}, {1130, 960}, {420, 760}, {760, 300}, {330, 330}, {520, 1130}, {1180, 380}};      // 劍 頭盔 盾 手臂 長矛 軀幹 扛石頭的巨人 山洞
        static int raw(long s, int x, int z) { return Y + (int) (nn(s, x, z, 120, 8860) * 26 + nn(s, x, z, 30, 8861) * 5); }
        static int g(long s, int x, int z) {
            int a = fm(x, P), b = fm(z, P); double g = raw(s, x, z), r;
            r = Math.hypot(a - 750, b - 750); if (r < 90) g += (Y + 13 - g) * Math.min(1, (90 - r) / 40);
            r = Math.hypot(a - 980, b - 660); if (r < 70) g += 22 * (1 - r / 70) * (1 - r / 70) * 1.6;
            r = Math.hypot(a - 1130, b - 960); if (r < 90) g += 40 * (1 - r / 90);
            r = Math.hypot(a - 760, b - 300); if (r < 95) { double c = r < 60 ? Y - 6 + r * r / 300 : Y + 6 + (95 - Math.abs(r - 72)) * 0.12; g += (c - g) * Math.min(1, (95 - r) / 20); }
            r = Math.hypot(a - 330, b - 330); if (r < 170) g += 120 * Math.pow(1 - r / 170, 1.3);
            r = Math.hypot(a - 1180, b - 380); if (r < 120) g += 60 * (1 - r / 120);
            r = Math.hypot(a - 420, b - 760); if (r < 60) g += (Y + 13 - g) * Math.min(1, (60 - r) / 25); r = Math.hypot(a - 520, b - 1130); if (r < 60) g += (Y + 14 - g) * Math.min(1, (60 - r) / 25);
            return (int) g;
        }
        static BlockState metal(long s, int x, int y, int z) { double n = nn(s, x + y * 3, z - y * 2, 9, 8862); return n > 0.68 ? m("titan_moss") : fm(y, 7) == 0 && n > 0.3 || u(s, x + y, z * 3 + y, 8863) < 0.05 ? m("titan_circuit") : m("titan_metal"); }
        void bar(Writer w, int x, int z, int y0, int y1, long s) { for (int y = y0; y <= y1; y++) w.set(x, y, z, metal(s, x, y, z)); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 750, sz = fd(z, P) * P + 822; return at(sx, g(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int X = fd(x, P) * P, Z = fd(z, P) * P, a = x - X, b = z - Z, g = g(seed, x, z); double k = u(seed, x, z, 8864); terr(w, x, z, g, g > Y + 92 ? STONE : GRASS, DIRT);
            // 王者之劍：劍身插在地裡，也是日晷
            int p = a - 750, q = b - 750, y = Y + 13; if (Math.abs(p) < 26 && Math.abs(q) < 5) { int hp = Math.abs(p), hq = Math.abs(q); if (hp < 9 && hq < (hp > 6 ? 1 : 3) && !(p > 4 && k < 0.3)) for (int t = y - 8; t < y + 74; t++) if (!(p > 3 && fm(t, 23) < 5 && p > 8 - fm(t, 23)) && !(hp < 2 && hq == 2)) w.set(x, t, z, hp < 2 && fm(t, 4) == 0 ? m("titan_circuit") : metal(seed, x, t, z)); if (hq < 4) bar(w, x, z, y + 74 + hp / 6, y + 79 + hp / 6, seed); if (hp < 3 && hq < 3) for (int t = y + 80; t < y + 106; t++) w.set(x, t, z, fm(t + p, 3) == 0 ? v(Blocks.BROWN_TERRACOTTA) : m("titan_metal")); if (hp + hq < 6) bar(w, x, z, y + 106, y + 111 - (hp + hq) / 2, seed); }
            // 澤胡蒂：朱鷺頭的頭盔
            p = a - 980; q = b - 660; double r = Math.hypot(p, q); int hy = g(seed, X + 980, Z + 660); if (r < 60) { if (r < 19) for (int t = -4; t < 20; t++) { double d = Math.sqrt(r * r + t * t); if (d < 19 && d > 15.5 && !(q > 8 && t > 2 && t < 7 && Math.abs(Math.abs(p) - 7) < 3)) w.set(x, hy + t + 1, z, metal(seed, x, t, z)); else if (d <= 15.5 && t >= 0) w.set(x, hy + t + 1, z, AIR); } if (Math.abs(p) < 4 && q > 14 && q < 48) { int by = hy + 12 - (q - 14) * (q - 14) / 60; bar(w, x, z, by - 3 + Math.abs(p), by + 3 - Math.abs(p), seed); } if (Math.abs(p) < 2 && q > -16 && q < 14) bar(w, x, z, hy + 18, hy + 27 - Math.abs(q) / 2, seed); if (r > 22 && k < 0.02) { bar(w, x, z, g + 1, g + 1 + (int) (k * 150), seed); return; } }
            // 安喀勒神盾：刻在山坡上的圓盾
            p = a - 1130; q = b - 960; r = Math.hypot(p, q); if (r < 38 && !(r > 20 && Math.atan2(q, p) > 0.6 && Math.atan2(q, p) < 1.1)) { w.fill(x, g - 1, g + (r < 7 ? 5 : r > 34 || Math.abs(r - 20) < 1.5 ? 2 : 1), z, Math.abs(r - 27) < 1 || fm((int) (Math.atan2(q, p) * 8), 6) == 0 && r > 8 ? m("titan_circuit") : metal(seed, x, g, z)); return; }
            // 伊卡洛斯：從花田伸向天空的手
            p = a - 420; q = b - 760; r = Math.hypot(p, q); if (r < 60) { y = Y + 13; for (int t = -3; t < 56; t++) { double cx = Math.max(0, t - 18) * 0.28, rr = t < 6 ? 9 : t < 18 ? 7.5 : t < 38 ? 6.2 : 0; if (rr > 0 && Math.hypot(p - cx, q) < rr) w.set(x, y + t, z, fm(t, 9) == 0 ? m("titan_circuit") : metal(seed, x, t, z)); if (t >= 38) { double hx = p - cx; if (t < 45 ? Math.abs(hx) < 3 && Math.abs(q) < 7 : Math.abs(hx + 1) < 2 && Math.abs(q) < 7 && fm(q + 7, 4) != 0 && t < 53 - Math.abs(q)) w.set(x, y + t, z, metal(seed, x, t, z)); if (Math.abs(q - 9) < 2 && t < 47 && Math.abs(hx) < 2) w.set(x, y + t, z, metal(seed, x, t, z)); } } if (r > 9 && k < 0.7) w.set(x, g + 1, z, v(new Block[]{Blocks.POPPY, Blocks.CORNFLOWER, Blocks.OXEYE_DAISY, Blocks.DANDELION, Blocks.ALLIUM}[(int) (k * 7.1)])); int hp = fm(a, 40) - 20, hq = fm(b, 40) - 20; if (r > 25 && r < 55 && Math.hypot(hp, hq) < 3) { w.fill(x, 1, g + 1, z, AIR); } return; }
            // 岡尼爾：浮在隕石坑上的長矛，坑底是一圈河
            p = a - 760; q = b - 300; r = Math.hypot(p, q); if (r < 60) { if (r > 34 && r < 54) { w.fill(x, Y - 7, Y - 1, z, WATER); w.fill(x, Y - 10, Y - 8, z, GRAVEL); } if (r < 4) for (int t = 0; t < 64; t++) { double rr = t < 12 ? t * 0.32 : t < 15 ? 4 : t < 58 ? 1.4 : 2.4; if (r < rr) w.set(x, Y + 12 + t, z, t < 12 ? metal(seed, x, t, z) : fm(t, 6) == 0 ? m("titan_circuit") : v(Blocks.CUT_COPPER)); } if (Math.abs(p) == 5 && q == 0 || p == 0 && Math.abs(q) == 5) { w.fill(x, Y + 58, Y + 66, z, v(Blocks.RED_WOOL)); } if (r < 34 && k < 0.1) w.set(x, g + 1, z, v(Blocks.SHORT_GRASS)); if (r < 60) return; }
            // 埃癸斯神盾：卡在山上的軀幹，胸口裡有駕駛艙
            p = a - 330; q = b - 330; if (Math.abs(p) < 44 && q > 20 && q < 92) { int by = g(seed, X + 330, Z + 330 + 60) - 8; for (int t = 0; t < 66; t++) { double hw = t < 22 ? 20 + t * 0.4 : t < 50 ? 29 + (t - 22) * 0.45 : 41 - (t - 50) * 1.4, dq = Math.abs(q - 56) / (t < 22 ? 18.0 : 26.0); double d = Math.abs(p) / hw; double f = d * d + dq * dq; if (f > 1) continue; boolean hole = Math.hypot(p + 16, t - 40) < 7 && q > 56, room = Math.abs(p) < 8 && t > 28 && t < 37 && q > 48 && q < 80, vent = Math.abs(p) > 14 && Math.abs(p) < 24 && t > 20 && t < 28 && q > 56 && fm(t, 2) == 0; if (room || hole || f < 0.62 && t > 4) { if (room && t == 29) w.set(x, by + t, z, m("deck_plate")); else if (room && t == 30 && p == 0 && q == 54) w.set(x, by + t, z, m("launch_seat")); else if (room && t < 33 && q == 49) w.set(x, by + t, z, m("station_console")); else w.set(x, by + t, z, room || hole || fm(p, 9) != 0 || fm(t, 9) != 0 && fm(q, 9) != 0 ? AIR : m("titan_metal")); } else if (!vent) w.set(x, by + t, z, Math.abs(p) < 2 || fm(t, 13) == 0 && d > 0.3 ? m("titan_circuit") : metal(seed, x, t, z)); if (hole && f > 0.8 && k < 0.2) w.set(x, by + t, z, IRON); } }
            // 阿特拉斯：扛著巨石的巨人
            p = a - 520; q = b - 1130; r = Math.hypot(p, q); if (r < 24) { y = Y + 14; for (int t = 0; t < 46; t++) { boolean leg = t < 18 && Math.abs(Math.abs(p) - 6) < 4 && Math.abs(q - (t < 9 ? 4 : 0)) < 4, body = t >= 17 && t < 34 && Math.abs(p) < 8 + (t - 17) / 3 && Math.abs(q) < 5, arm = t >= 27 && t < 40 && Math.abs(Math.abs(p) - 12 - (t < 34 ? 1 : 0)) < 3 && Math.abs(q) < 3, head = t >= 33 && t < 39 && Math.hypot(p, q - 4) < 3; if (leg || body || arm || head) w.set(x, y + t, z, metal(seed, x, t, z)); } if (r < 20) { int c = (int) (Math.sqrt(400 - r * r) * 0.7 + nn(seed, x, z, 6, 8865) * 4); w.fill(x, y + 52 - c / 2, y + 52 + c, z, k < 0.15 ? COBBLE : STONE); } }
            // 住得了人的山洞：鏽人指著前方
            p = a - 1180; q = b - 380; int cy = Y + 16; if (Math.abs(p) < 9 && q > -30 && q < 126) { int c = (int) (7 + nn(seed, x, z, 9, 8866) * 5 - Math.abs(p) * 0.7); if (g > cy + 2) { w.fill(x, cy, cy + Math.min(c, g - cy), z, AIR); w.set(x, cy - 1, z, v(Blocks.COARSE_DIRT)); if (fm(q, 17) == 8 && Math.abs(p) == 3 && c > 3) { w.set(x, cy, z, m("rust_figure_lo")); w.set(x, cy + 1, z, m("rust_figure")); } if (p == 0 && fm(q, 24) == 3) w.set(x, cy, z, v(Blocks.CAMPFIRE)); if (q == -28 && p == 0) w.chest(x, cy, z, S, h(seed, x, z, 8867)); } if (g > cy + 2) return; }
            double lake = nn(seed, x, z, 80, 8868); if (lake > 0.8 && g < Y + 30 && Math.hypot(a - 750, b - 750) > 110) { w.fill(x, g - 1 - (int) ((lake - 0.8) * 30), g - 1, z, WATER); w.set(x, g, z, AIR); return; }
            int ri = fd(x, 160), rj = fd(z, 160), rp = fm(x, 160) - 60, rq = fm(z, 160) - 60; if (u(seed, ri, rj, 8869) < 0.35 && rp >= 0 && rq >= 0 && rp < 15 && rq < 15 && (rp == 0 || rq == 0 || rp == 14 || rq == 14)) { w.fill(x, g + 1, g + (int) (nn(seed, x, z, 5, 8870) * 8), z, k < 0.4 ? v(Blocks.MOSSY_COBBLESTONE) : m("fieldstone")); return; }
            if (g < Y + 60 && Outdoor2.tree(w, x, z, g, 26, 9, 0.35, Blocks.OAK_LOG, leaf(Blocks.OAK_LEAVES), seed, 8871, (s, t) -> { int c = fm(s, P), d = fm(t, P); for (int[] o : AT) if (Math.hypot(c - o[0], d - o[1]) < 96) return -60; return g(seed, s, t); })) return;
            if (g < Y + 92 && k < 0.45) w.set(x, g + 1, z, k < 0.03 ? v(Blocks.AZURE_BLUET) : v(Blocks.SHORT_GRASS));
        }
    }

    /** 812 廢墟之路：沒有盡頭的公路在虛無的沙上互相跨過。車都只剩殼。 */
    static final class L812 extends Kit4 {
        static final int P = 2200, E = 2000, Y = F + 40;
        L812() { super("level_812"); }
        static int cz(long s, int x, int n) { return n * 130 + 65 + (int) ((nn(s, x, n * 977, 140, 8880) - 0.5) * 90); }
        static int cx(long s, int z, int n) { return n * 170 + 85 + (int) ((nn(s, n * 977, z, 140, 8882) - 0.5) * 110); }
        static int g(long s, int x, int z) { return Y + (int) (nn(s, x, z, 70, 8884) * 9 - 4); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 1000, n = fd(z, 130); return at(sx, Y + 1, cz(seed, sx, n)); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P), b = fm(z, P); double cliff = Math.min(Math.min(a, b), Math.min(E - a, E - b)) - nn(seed, x, z, 20, 8885) * 14; if (cliff < 0) return;      // 層級的邊緣
            double k = u(seed, x, z, 8886); int g = g(seed, x, z), n = fd(z, 130), o = z - cz(seed, x, n); int ab = Math.abs(o); if (ab < 12) { g += (Y - g) * Math.min(1, (12 - ab) / 6.0); if (ab < 6) g = Y; } int lo = Math.max(2, g - (int) (cliff * 3)); w.fill(x, lo, g - 1, z, lo + 6 < g ? v(Blocks.SANDSTONE) : m("void_sand")); w.set(x, g, z, m("void_sand"));
            if (ab < 6) { w.set(x, g, z, ab == 0 && fm(x, 8) < 4 ? v(Blocks.YELLOW_CONCRETE) : ab == 5 ? v(Blocks.LIGHT_GRAY_CONCRETE) : k < 0.12 ? v(Blocks.GRAVEL) : m("asphalt")); }
            // 高架：另一批路從上面跨過去，偶爾往下接進谷底
            int m2 = fd(x, 170), o2 = Math.abs(x - cx(seed, z, m2)); double hh = 11 + (nn(seed, m2 * 531, z, 200, 8887) - 0.5) * 34; int top = Y + (int) Math.max(0, hh); if (o2 < 7) { if (top <= Y + 1) { if (o2 < 6) { w.set(x, g, z, m("asphalt")); } } else { w.fill(x, top - 1, top, z, m("ruin_concrete")); if (o2 < 6) w.set(x, top, z, o2 == 0 && fm(z, 8) < 4 ? v(Blocks.YELLOW_CONCRETE) : m("asphalt")); else if (k > 0.1) w.fill(x, top + 1, top + 2, z, m("ruin_concrete")); if (fm(z, 26) < 3 && o2 < 4 && ab > 7) w.fill(x, g, top - 2, z, m("ruin_concrete")); wreck(w, x, z, x - cx(seed, z, m2) - 1, fm(z, 23) - 4, top + 1, m2, fd(z, 23), seed); } if (top > Y + 1 && top < Y + 6 && o2 < 7) return; }
            if (ab < 7) { wreck(w, x, z, fm(x, 19) - 3, o + 4, g + 1, fd(x, 19), n, seed); }
            // 路邊的殘骸：油罐車、坦克
            int ci = fd(x, 34), cj = fd(z, 34), p = fm(x, 34) - 8, q = fm(z, 34) - 10; double t = u(seed, ci, cj, 8888); if (ab > 14 && t < 0.35 && (o2 > 12 || top > Y + 5)) { if (t < 0.12) { if (p >= 0 && p < 15 && q >= 0 && q < 5) { { int r2 = Math.abs(q - 2); if (k > 0.15) w.fill(x, g + 1 + (r2 == 2 ? 1 : 0), g + 4 - (r2 == 2 ? 1 : 0), z, p < 4 ? m("titan_metal") : k < 0.5 ? v(Blocks.BROWN_TERRACOTTA) : m("oily_steel")); if (p < 3 && q > 0 && q < 4) w.fill(x, g + 2, g + 3, z, AIR); } } } else if (t < 0.2) { if (p >= 0 && p < 9 && q >= 0 && q < 5) { w.set(x, g + 1, z, q == 0 || q == 4 ? m("tire") : v(Blocks.GREEN_TERRACOTTA)); w.set(x, g + 2, z, v(Blocks.GREEN_TERRACOTTA)); if (p > 2 && p < 7 && q > 0 && q < 4) w.set(x, g + 3, z, v(Blocks.GREEN_TERRACOTTA)); } if (q == 2 && p >= 7 && p < 13) w.set(x, g + 3, z, v(Blocks.IRON_BLOCK)); } else car(w, x, g + 1, z, q, p, dye(seed, ci, cj, 8889, Blocks.BROWN_TERRACOTTA, Blocks.GRAY_CONCRETE, Blocks.WHITE_TERRACOTTA), false, true, seed); if (t > 0.2 && p == 7 && q == 1) w.chest(x, g + 1, z, S, h(seed, x, z, 8890)); }
            else if (ab > 7 && k < 0.006) w.set(x, g + 1, z, k < 0.003 ? m("scrap_heap_0") : v(Blocks.DEAD_BUSH));
        }
        private static void wreck(Writer w, int x, int z, int p, int q, int y, int i, int j, long seed) { if (u(seed, i, j, 8891) < 0.5) car(w, x, y, z, q, p, dye(seed, i, j, 8892, Blocks.BROWN_TERRACOTTA, Blocks.LIGHT_GRAY_CONCRETE, Blocks.GRAY_CONCRETE, Blocks.RED_TERRACOTTA), false, true, seed); }
    }

    /** 凜冽島：海濱、密林、中央的雪山，和山頂上那座到不了的塔。 */
    static final class L813 extends Kit4 {
        static final int P = 2600, SL = F + 24;
        L813() { super("level_813"); }
        static double r(long s, int a, int b, int x, int z) { return Math.hypot(a, b) + (nn(s, x, z, 150, 8900) - 0.5) * 160; }
        static int g(long s, int x, int z) {
            int a = fm(x, P) - 1300, b = fm(z, P) - 1300; double r = r(s, a, b, x, z), hill = nn(s, x, z, 60, 8902), rid = 1 - Math.abs(nn(s, x, z, 130, 8904) * 2 - 1);
            if (r > 1130) return SL - (int) Math.min(18, (r - 1130) * 0.3); double g = SL + 1 + Math.min(1, (1130 - r) / 40) * (hill * 16);
            if (r < 800) g += Math.min(1, (800 - r) / 200) * rid * 34; if (r < 430) g += Math.pow(Math.min(1, (430 - r) / 330), 1.2) * (40 + rid * 70); double c = Math.hypot(a, b); if (c < 60) g += (SL + 105 - g) * Math.min(1, (60 - c) / 34);
            return (int) Math.min(216, g);
        }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 1300, sz = fd(z, P) * P + 1300; for (int d = 1180; d > 700; d -= 6) if (g(seed, sx, sz + d) > SL + 3) return at(sx, g(seed, sx, sz + d) + 1, sz + d); return at(sx, 210, sz + 900); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int X = fd(x, P) * P + 1300, Z = fd(z, P) * P + 1300, a = x - X, b = z - Z, g = g(seed, x, z); double k = u(seed, x, z, 8906), r = r(seed, a, b, x, z), c = Math.hypot(a, b); boolean snow = r < 830, peak = r < 440;
            if (g <= SL) { terr(w, x, z, g, GRAVEL, STONE); w.fill(x, g + 1, SL, z, WATER); return; }
            int st = Math.abs(g(seed, x + 1, z) - g) + Math.abs(g(seed, x, z + 1) - g); terr(w, x, z, g, r > 1095 ? v(Blocks.SAND) : st > 3 ? STONE : snow ? v(Blocks.SNOW_BLOCK) : m("ash_grass"), snow ? DIRT : STONE);
            // 中央的古塔：窗戶晚上會亮，沒有門
            if (c < 15) { int y = SL + 100; for (int t = 0; t < 88; t++) { double R = t < 6 ? 14 : t < 74 ? 11 - t * 0.03 : 13 - (t - 74) * 0.9; if (c < R) w.set(x, y + t, z, c > R - 2 ? fm(t, 14) > 8 && fm(t, 14) < 12 && t < 72 && (Math.abs(a) < 1 || Math.abs(b) < 1) ? m("lit_window") : k < 0.12 ? v(Blocks.PACKED_ICE) : m("rime_brick") : t < 74 && t > 1 ? AIR : m("rime_brick")); } return; }
            // 大理石拱門
            for (int n = 0; n < 3; n++) { int ax = new int[]{46, -300, 520}[n], az = new int[]{940, 700, -520}[n], p = a - ax, q = b - az; if (Math.abs(p) < 9 && Math.abs(q) < 5) { int y = g(seed, X + ax, Z + az); w.fill(x, y + 1, y + 20, z, AIR); w.fill(x, y - 8, y, z, m("arch_marble")); if (Math.abs(p) < 5 && Math.abs(q) < 3) w.set(x, y, z, m("arch_ember")); if (Math.abs(q) < 2) { int in = round(p, 5.5, 8); int ot = round(p, 8.4, 9); if (Math.abs(p) >= 6) w.fill(x, y + 1, y + ot, z, m("arch_marble")); else w.fill(x, y + in + 1, y + ot + 1, z, m("arch_marble")); } return; } }
            // Omiron 基地：海岸上的小屋和格拉普麥田
            for (int n = 0; n < 5; n++) { int hx = 80 + n * 24, hp = a - hx, hq = 930 + n % 2 * 8 - b; if (hp < -1 || hq < -1 || hp > 13 || hq > 11) continue; int y = g(seed, X + hx + 6, Z + 925 + n % 2 * 8); if (hp >= 0 && hq >= 0 && hp < 13 && hq < 11) w.fill(x, Math.min(g, y), y, z, m("fieldstone")); w.fill(x, y + 1, y + 11, z, AIR); if (cottage(w, x, z, hp, hq, 13, 11, y, 4, n % 2 == 0 ? m("fieldstone") : v(Blocks.SPRUCE_PLANKS), v(Blocks.SPRUCE_PLANKS), v(Blocks.DARK_OAK_PLANKS), PANE)) { if (hp == 6 && hq == 1) w.set(x, y + 1, z, v(Blocks.CAMPFIRE)); if (hq == 3 && hp > 1 && hp < 4) w.set(x, y + 1, z, bed(Blocks.GRAY_BED, EAST, hp == 3)); if (hp == 10 && hq == 1) w.chest(x, y + 1, z, S, h(seed, x, z, 8907)); if (hp == 10 && hq == 5) w.set(x, y + 1, z, v(Blocks.HAY_BLOCK)); } return; }
            if (a > 80 && a < 200 && b > 946 && b < 984 && g > SL + 1) { w.set(x, g, z, v(Blocks.COARSE_DIRT)); if (k < 0.85) w.set(x, g + 1, z, m("grap_wheat")); return; }
            // 巨石陣
            int mi = fd(x, 210), mj = fd(z, 210), mx = mi * 210 + 105, mz = mj * 210 + 105; double mr = Math.hypot(x - mx, z - mz); if (snow && !peak && u(seed, mi, mj, 8908) < 0.55 && mr < 24) { double an = Math.atan2(z - mz, x - mx) / Math.PI * 6; if (mr > 17 && mr < 21 && Math.abs(an - Math.round(an)) < 0.24) { int y = g(seed, mx, mz); w.fill(x, Math.min(g, y) - 2, y + 13 + ri(seed, (int) Math.round(an), mi + mj, 8909, 6), z, k < 0.3 ? m("megalith_glyph") : v(Blocks.COBBLED_DEEPSLATE)); return; } }
            double river = Math.abs(nn(seed, x, z, 170, 8910) - 0.5); if (!peak && river < 0.012 && st < 3) { w.fill(x, g - 1, g, z, snow ? v(Blocks.PACKED_ICE) : WATER); return; }
            if (snow && !peak) { if (Outdoor2.tree(w, x, z, g, 7, 19, 0.62, Blocks.SPRUCE_LOG, leaf(Blocks.SPRUCE_LEAVES), seed, 8912, (s, t) -> Math.hypot(fm(s, P) - 1000, fm(t, P) - 2000) < 14 ? -60 : g(seed, s, t))) return; }
            if (snow) { if (st < 4) w.set(x, g + 1, z, v(Blocks.SNOW).setValue(net.minecraft.world.level.block.SnowLayerBlock.LAYERS, 1 + (int) (k * 4))); if (peak && nn(seed, x, z, 9, 8913) > 0.8) w.set(x, g, z, v(k < 0.5 ? Blocks.IRON_ORE : Blocks.PACKED_ICE)); return; }
            if (r < 1090) { if (k < 0.5) w.set(x, g + 1, z, k < 0.03 ? leaf(Blocks.SPRUCE_LEAVES) : v(k < 0.4 ? Blocks.SHORT_GRASS : Blocks.DEAD_BUSH)); } else if (nn(seed, x, z, 12, 8914) > 0.74) w.fill(x, g + 1, g + 1 + (int) (k * 3), z, v(Blocks.ANDESITE));
        }
    }

    private EightHundreds1() {}
}
