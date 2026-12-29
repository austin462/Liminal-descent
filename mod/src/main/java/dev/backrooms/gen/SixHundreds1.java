package dev.backrooms.gen;

import static dev.backrooms.gen.G.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** Level 601–611。 */
final class SixHundreds1 {
    /** 火車頭：s = 沿車身第幾格（0 = 車頭）、t = 離中線幾格。回傳 true = 這一柱是車。 */
    static boolean loco(Writer w, int x, int z, int s, int t, int y, int kind, boolean alongX) {
        t = Math.abs(t); if (s < 0 || s > 21 || t > 2) return false;
        BlockState body = Kit4.m(new String[]{"loco_green", "loco_black", "loco_gold"}[kind % 3]), blk = Kit4.m("loco_black");
        if (t == 2) { if (s > 1 && s < 20) w.fill(x, y + 1, y + 2, z, fm(s, 4) < 3 && s > 3 && s < 18 ? Kit4.m("loco_wheel") : blk); if (kind >= 3 && s < 20) { w.set(x, y + 3, z, body); w.set(x, y + 4, z, fm(s, 5) == 2 ? Kit4.BLACK : body); } else if (s > 13 && s < 19) w.fill(x, y + 3, y + 5, z, s == 16 ? Kit4.AIR : body); return true; }
        if (kind >= 3) { w.fill(x, y + 1, y + 2, z, blk); w.fill(x, y + 3, y + 5, z, s == 0 || s == 21 ? Kit4.m("loco_nose") : body); w.set(x, y + 6, z, Kit4.WHITE); return true; }      // 柴油機車
        w.set(x, y + 2, z, blk); if (s < 2) { w.set(x, y + 1, z, Kit4.v(Blocks.RED_CONCRETE)); if (s == 1 && t < 2) w.fill(x, y + 3, y + 5, z, blk); return true; }
        if (s < 14) { w.fill(x, y + 3, y + (t == 0 ? 6 : 5), z, fm(s, 5) == 4 ? Kit4.v(Blocks.GOLD_BLOCK) : body); if (t == 0 && s == 3) w.fill(x, y + 7, y + 8, z, blk); if (t == 0 && s == 8) w.set(x, y + 7, z, Kit4.v(Blocks.GOLD_BLOCK)); return true; }
        if (s < 19) { w.set(x, y + 3, z, body); w.fill(x, y + 4, y + 5, z, s == 14 ? body : Kit4.AIR); w.set(x, y + 6, z, blk); return true; } w.fill(x, y + 3, y + 4, z, s == 21 ? body : Kit4.v(Blocks.COAL_BLOCK)); return true;
    }

    /** 終點：無盡的現代圖書館。燈亮得過頭，架子全是空的，櫃檯後面掛著 THE END IS NEAR。 */
    static final class L601 extends Kit4 {
        static final int P = 80, H = 18;
        L601() { super("level_601"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 40, F + 1, fd(z, P) * P + 26); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P), b = fm(z, P), cx = fd(x, P), cz = fd(z, P); double k = u(seed, x, z, 7600), t = u(seed, cx, cz, 7601); BlockState shelf = m("empty_shelf"), oak = m("oak_panel");
            w.fill(x, 1, F - 1, z, STONE); w.set(x, F, z, m("office_carpet")); w.fill(x, F + 1, F + H - 1, z, AIR); w.set(x, F + H, z, fm(x, 6) < 3 && fm(z, 5) == 2 ? LAMP : m("ceiling_tile")); w.fill(x, F + H + 1, F + H + 3, z, GRAY);
            if (b == 0 && a > 7 && a < 73) { w.fill(x, F + 1, F + H - 1, z, WHITE); w.fill(x, F + 1, F + 3, z, oak); return; }
            if (b == 1 && a > 7 && a < 73) { for (int y = 0; y < 5; y++) if (text("THE END IS NEAR", a - 10, y)) w.set(x, F + 13 - y, z, m("steel_letter")); if (Math.abs(a - 40) > 20) w.fill(x, F + 1, F + 5, z, shelf); return; }
            if (a == 0 && (b < 16 || b > 66)) { w.fill(x, F + 1, F + H - 1, z, WHITE); return; } if (a == 0 && fm(b, 10) == 6 || b == 0) { w.fill(x, F + 1, F + H - 1, z, oak); return; }
            // 夾層：一圈空書架，底下有柱子
            if (b > 58) { boolean st = a > 62 && a < 68; int s = 79 - b; if (st && b > 60 && s < 9) { w.set(x, F + 9 - s, z, stairs(Blocks.OAK_STAIRS, S)); w.fill(x, F + 1, F + 8 - s, z, oak); return; }
                if (!(st && b > 62)) { w.set(x, F + 9, z, oak); if (b == 59 && !st) w.set(x, F + 10, z, v(Blocks.OAK_FENCE)); if (fm(a, 12) == 6 && b == 60) w.fill(x, F + 1, F + 8, z, oak); if (fm(a, 7) == 3 && b > 63 && b < 76 && !(a > 58 && a < 72)) w.fill(x, F + 10, F + 13, z, shelf); if (fm(x, 8) == 4 && fm(z, 8) == 4) w.set(x, F + 9, z, LAMP); }
            }
            double cr = Math.hypot((a - 40) / 1.9, b - 8); if (b < 22 && cr < 9 && cr > 6.4 && b > 6) { w.set(x, F + 1, z, m("library_counter")); w.set(x, F + 2, z, half(Blocks.OAK_SLAB, false)); if (a == 34 && b > 10 || a == 46 && b > 10) w.set(x, F + 2, z, m("old_computer")); return; } if (b < 20 && cr < 6 && b == 10 && fm(a, 5) == 2) { w.set(x, F + 1, z, seat("seat_wood", S)); return; }
            if (b > 24 && b < 56) {
                if (t < 0.5) { if (fm(b, 5) == 0 && fm(a, 26) > 4 && a > 6 && a < 74) w.fill(x, F + 1, F + 4, z, k < 0.004 ? v(Blocks.BOOKSHELF) : shelf); }
                else if (t < 0.72) { int p = a - 28, q = b - 30; if (p >= 0 && q >= 0 && p < 24 && q < 18) {      // 偽現實：架子中間長出一間你認得的房間
                    boolean e = p == 0 || q == 0 || p == 23 || q == 17; w.set(x, F, z, m("creaky_floor")); w.set(x, F + 6, z, v(Blocks.WHITE_TERRACOTTA)); if (e) { w.fill(x, F + 1, F + 5, z, m("home_wallpaper")); if (q == 17 && p == 12) w.fill(x, F + 1, F + 2, z, AIR); if (q == 0 && p == 5) exit(w, x, F + 1, z, "wooden"); if (q == 0 && p > 10 && p < 16) w.fill(x, F + 2, F + 3, z, m("fake_night_window")); return; }
                    if (p == 21 && q == 3) w.set(x, F + 1, z, bed(Blocks.RED_BED, N, true)); if (p == 21 && q == 4) w.set(x, F + 1, z, bed(Blocks.RED_BED, N, false)); if (p == 12 && q == 8) w.set(x, F + 5, z, HUNG); if (p > 9 && p < 14 && q == 10) w.set(x, F + 1, z, m("table_wood")); if (p > 9 && p < 14 && q == 11) w.set(x, F + 1, z, seat("seat_wood", N)); if (p == 1 && q > 6 && q < 12) w.fill(x, F + 1, F + 3, z, v(Blocks.BOOKSHELF)); if (p == 2 && q == 14) w.chest(x, F + 1, z, EAST, h(seed, x, z, 7602)); } }
                else { double r = Math.hypot(a - 40, b - 40); if (r < 15 && r > 13.4 && Math.abs(a - 40) > 3 && Math.abs(b - 40) > 3) w.fill(x, F + 1, F + 6, z, shelf); if (r < 9 && r > 7.6 && Math.abs(a - 40) > 2) w.fill(x, F + 1, F + 3, z, shelf); if (r < 1) w.set(x, F + 1, z, m("library_counter")); }
            }
        }
    }

    /** 夷原：看不到邊的鹽灘。遠處有城鎮和山，走過去就沒了。 */
    static final class L602 extends Kit4 {
        static final int Y = F + 24, P = 640;
        L602() { super("level_602"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 320, Y + 1, fd(z, P) * P + 332); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 320, b = fm(z, P) - 320, cx = fd(x, P), cz = fd(z, P); double k = u(seed, x, z, 7605); terr(w, x, z, Y, m("salt_flat"), v(Blocks.CALCITE)); double r = Math.hypot(a, b) + (nn(seed, x, z, 7, 7606) - 0.5) * 5;
            if (r < 9) { int g = (int) (Math.sqrt(81 - r * r) * 0.45); if (Math.abs(a) < 2 && Math.abs(b) < 2) g = 4; w.fill(x, Y, Y + g, z, k < 0.4 ? v(Blocks.ANDESITE) : STONE); if (a == 0 && b == 0) w.set(x, Y + 4, z, m("rust_hatch")); if (b > 1 && b < 8 && Math.abs(a) < 2) { int s = Math.max(0, 5 - b + 1); w.fill(x, Y + Math.min(4, s) + 1, Y + 8, z, AIR); w.fill(x, Y, Y + Math.min(4, s), z, STONE); } return; }
            // 海市蜃樓：半透明的城鎮輪廓，浮在地面上
            double ang = u(seed, cx, cz, 7607) * 6.28; int mx = (int) (Math.cos(ang) * 210), mz = (int) (Math.sin(ang) * 210), p = a - mx + 60, q = b - mz + 24; if (p >= 0 && q >= 0 && p < 120 && q < 48) { int bx = fd(p, 15), bz = fd(q, 16), H = 6 + (int) (u(seed, cx * 9 + bx, cz * 9 + bz, 7608) * 26); int o = fm(p, 15), d = fm(q, 16); if (o < 11 && d < 11 && (o == 0 || d == 0 || o == 10 || d == 10)) w.fill(x, Y + 3, Y + 3 + H, z, fm(o + d, 4) == 0 ? v(Blocks.WHITE_STAINED_GLASS) : v(Blocks.LIGHT_BLUE_STAINED_GLASS)); return; }
            int mx2 = -mx, mz2 = -mz; double hr = Math.hypot((a - mx2) / 1.8, b - mz2); if (hr < 46) { int hh = (int) (Math.cos(hr / 46 * 1.57) * 40 + nn(seed, x, z, 18, 7609) * 8); w.fill(x, Y + 3 + hh, Y + 4 + hh, z, v(Blocks.LIGHT_BLUE_STAINED_GLASS)); return; }
            if (k < 0.00012) w.chest(x, Y + 1, z, S, h(seed, x, z, 7610)); else if (k > 0.99985) w.set(x, Y + 1, z, m("skeleton_low"));
        }
    }

    /** 鮟鱇魚：牧場、小鎮、塵土路。每一條路旁邊都有電塔，電線全部通往同一個地方。 */
    static final class L603 extends Kit4 {
        static final int P = 1800, Y = F + 26;
        L603() { super("level_603"); }
        static int g(long s, int a, int b, int x, int z) { double r = Math.hypot(a, b), road = Math.min(Math.abs(a), Math.abs(b)); return Y + (int) (Math.min(1, Math.max(0, (road - 24) / 70)) * Math.min(1, Math.max(0, (r - 190) / 260)) * nn(s, x, z, 120, 7615) * (r > 640 ? 34 : 16)); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 900 + 6, Y + 1, fd(z, P) * P + 900 + 760); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 900, b = fm(z, P) - 900, g = g(seed, a, b, x, z), aa = Math.abs(a), bb = Math.abs(b); double r = Math.hypot(a, b), k = u(seed, x, z, 7616), rr = r + (nn(seed, x, z, 40, 7617) - 0.5) * 90;
            BlockState top = rr > 560 ? GRASS : rr > 420 ? (k < 0.5 ? COARSE : GRASS) : rr > 260 ? (k < 0.3 ? COARSE : v(Blocks.SAND)) : k < 0.3 ? m("ash_grass") : COARSE; terr(w, x, z, g, top, DIRT); if (r < 168) { plant(w, x, z, a, b, k, seed); return; }
            boolean onA = aa <= bb; int road = onA ? a : b, along = onA ? bb : aa, ar = Math.abs(road);
            // 電塔與電線：離路 14 格，每 60 格一座，越靠近中心越密
            if (r < 895) { int o = ar - 14, gap = along < 420 ? 36 : 60, s = fm(along, gap) - gap / 2; int H = 44; if (Math.abs(o) < 5 && Math.abs(s) < 5) { int m = Math.max(Math.abs(o), Math.abs(s)); boolean diag = Math.abs(o) == Math.abs(s); for (int y = 0; y <= H; y++) { int half = Math.max(1, 4 - y / 9); if (m == half && (diag || fm(y, 9) == 8) || m < half && fm(y, 9) == 8 && (o == 0 || s == 0)) w.set(x, g + 1 + y, z, fm(y, 9) == 8 ? v(Blocks.IRON_BARS) : m("oily_steel")); } } if (Math.abs(s) < 1 && Math.abs(o) < 13) { w.set(x, g + H - 8, z, m("oily_steel")); w.set(x, g + H + 1, z, m("oily_steel")); } if (Math.abs(o) == 12 || Math.abs(o) == 7) { int sag = (int) (Math.pow(1 - Math.abs(s) / (gap / 2.0), 2) * 0 + 5 * (1 - Math.pow(Math.abs(s) / (gap / 2.0) - 1, 2) )); BlockState c = CHAIN.setValue(net.minecraft.world.level.block.ChainBlock.AXIS, onA ? Direction.Axis.Z : Direction.Axis.X); w.set(x, Y + 1 + H - 10 - 5 + Math.abs(sag - 5), z, c); w.set(x, Y + 1 + H - 1 - 5 + Math.abs(sag - 5), z, c); } }
            if (ar < 6) { w.set(x, g, z, rr > 560 ? ar == 0 && fm(along, 8) < 4 ? v(Blocks.YELLOW_CONCRETE) : m("asphalt") : k < 0.6 ? v(Blocks.SAND) : GRAVEL); return; }
            if (along > 700 && along < 840 && ar < 60) {      // 小鎮：同一棟房子一直重複
                int s = fm(along - 700, 28), q = ar - 9; if (ar < 9) { w.set(x, g, z, m("sidewalk")); return; } boolean shop = along < 756; if (shop) { int d = q; if (d >= 0 && d < 16) { boolean e = d == 0 || d == 15 || fm(along, 14) == 0; int hh = 7 + ri(seed, fd(along, 14) + (road < 0 ? 40 : 0), onA ? 1 : 2, 7618, 4); w.set(x, Y, z, PLANK); w.set(x, Y + hh, z, m("asphalt")); w.fill(x, Y + 1, Y + hh - 1, z, e ? pick(seed, fd(along, 14), road < 0 ? 1 : 2, 7619, Blocks.TERRACOTTA, Blocks.YELLOW_TERRACOTTA, Blocks.BRICKS, Blocks.BROWN_TERRACOTTA) : AIR); if (d == 0) { int o = fm(along, 14); if (o > 1 && o < 6 || o > 8 && o < 13) w.fill(x, Y + 1, Y + 3, z, GLASS); if (o == 7) w.fill(x, Y + 1, Y + 2, z, AIR); w.set(x, Y + hh, z, v(Blocks.TERRACOTTA)); } } if (d == -1) w.set(x, Y + 4, z, v(fm(along, 4) < 2 ? Blocks.RED_WOOL : Blocks.WHITE_WOOL)); return; }
                if (q >= 6 && q < 20 && s >= 6 && s < 22) { if (cottage(w, x, z, s - 6, 13 - (q - 6), 16, 14, Y, 5, m("vinyl_siding"), PLANK, v(Blocks.DEEPSLATE_TILES), PANE)) { if (s == 12 && q == 10) w.set(x, Y + 5, z, BULB); if (s == 18 && q == 16) w.chest(x, Y + 1, z, N, h(seed, x, z, 7620)); } } return; }
            if (rr > 560) { Outdoor2.Ground gg = (s, t) -> { int c = fm(s, P) - 900, d = fm(t, P) - 900; return Math.hypot(c, d) < 600 || Math.min(Math.abs(c), Math.abs(d)) < 70 || nn(seed, s, t, 90, 7621) < 0.52 ? -60 : g(seed, c, d, s, t); }; if (Outdoor2.tree(w, x, z, g, 10, 12, 0.8, Blocks.OAK_LOG, leaf(Blocks.OAK_LEAVES), seed, 7622, gg)) return; if ((fm(x, 110) == 0 || fm(z, 110) == 0) && ar > 30) { w.set(x, g + 1, z, v(Blocks.OAK_FENCE)); return; } if (nn(seed, fd(x, 110), fd(z, 110), 1, 7623) > 0.6 && ar > 40) { if (fm(x, 3) == 0) w.set(x, g, z, COARSE); else w.set(x, g + 1, z, v(Blocks.SHORT_GRASS)); } else if (k < 0.25) w.set(x, g + 1, z, v(Blocks.SHORT_GRASS)); }
            else if (k < 0.01) w.set(x, g + 1, z, v(Blocks.DEAD_BUSH));
        }

        /** 電纜的盡頭：一圈緊挨著的電塔，圍著一座煉油廠。 */
        private void plant(Writer w, int x, int z, int a, int b, double k, long seed) {
            double r = Math.hypot(a, b); w.set(x, Y, z, r < 150 ? k < 0.3 ? m("oily_steel") : m("concrete_floor") : COARSE); boolean gate = Math.abs(a) < 7 || Math.abs(b) < 7; if (r > 150 && r < 151.5 && !gate) { w.fill(x, Y + 1, Y + 6, z, m("mesh_fence")); w.set(x, Y + 7, z, m("barbed_wire")); return; } if (gate && r > 26) { if (r > 28 && fm((int) Math.max(Math.abs(a), Math.abs(b)), 14) == 7 && (Math.abs(a) == 6 || Math.abs(b) == 6)) { w.fill(x, Y + 1, Y + 7, z, m("oily_steel")); w.set(x, Y + 8, z, m("work_lamp")); } if (Math.abs(Math.max(Math.abs(a), Math.abs(b)) - 60) < 2 || fm(Math.max(Math.abs(a), Math.abs(b)), 22) == 0) w.set(x, Y + 16, z, m("rusty_pipes")); return; } if (r > 150) return;
            if (r < 26) { int y = Y; boolean e = r > 24.6; w.fill(x, y + 1, y + 50, z, e ? k < 0.2 ? m("gauge_panel") : m("industrial_panel") : AIR); w.set(x, y + 51, z, m("corrugated_rust")); if (e && gate) { w.fill(x, y + 1, y + 6, z, AIR); return; } if (e) { if (fm((int) (Math.atan2(b, a) * 8), 3) == 0) w.fill(x, y + 1, y + 58, z, m("rusty_pipes")); return; } if (r < 7) { w.fill(x, y + 30 - (int) r, y + 30 + (int) r, z, r > 5 ? m("steel_letter") : SEA); if (r < 1) w.fill(x, y + 31, y + 50, z, CHAIN); if (r < 3) w.set(x, Y, z, m("vent_grate")); return; } for (int f = 0; f < 5; f++) if (r > 19 && fm((int) (Math.toDegrees(Math.atan2(b, a)) + 180 + f * 70), 360) > 30) { w.set(x, y + 9 * f + 9, z, m("metal_grating")); if (r < 20.2) w.set(x, y + 9 * f + 10, z, v(Blocks.IRON_BARS)); } if (r > 10 && r < 17 && k < 0.5 && fm(fd(a, 5) + fd(b, 5), 2) == 0) w.fill(x, y + 1, y + 2 + (int) (k * 10), z, m("old_machine")); return; }      // 光懸在正中間
            int cx = fd(a, 26), cz = fd(b, 26), p = fm(a, 26) - 13, q = fm(b, 26) - 13; double t = u(seed, cx, cz, 7625), d = Math.hypot(p, q); int H = 24 + (int) (u(seed, cx, cz, 7626) * 60);
            if (Math.abs(p) > 11 || Math.abs(q) > 11) { if (fm(p + 13, 26) == 1 && k < 0.95) w.set(x, Y + 9 + (int) (t * 8), z, m("rusty_pipes")); if (fm(q + 13, 26) == 1) w.set(x, Y + 12 + (int) (t * 8), z, m("core_pipe")); return; }
            if (t < 0.3) { if (d < 4) { w.fill(x, Y + 1, Y + H, z, d > 2.8 ? m("corrugated_white") : AIR); for (int y = 8; y < H; y += 9) if (d > 2.8) w.set(x, Y + y, z, IRON); } else if (d < 6) { for (int y = 8; y < H; y += 9) { w.set(x, Y + y, z, m("metal_grating")); if (d > 5) w.set(x, Y + y + 1, z, v(Blocks.IRON_BARS)); } } }
            else if (t < 0.5) { if (d < 3) for (int y = 1; y < H + 24; y++) w.set(x, Y + y, z, d < 1.6 ? AIR : y > H && fm(fd(y, 6), 2) == 0 ? WHITE : y > H ? v(Blocks.RED_CONCRETE) : v(Blocks.LIGHT_GRAY_CONCRETE)); }
            else if (t < 0.75) { boolean col = fm(p, 7) == 0 && fm(q, 7) == 0; for (int y = 0; y < H / 2; y++) { if (col) w.set(x, Y + 1 + y, z, m("oily_steel")); else if (fm(y, 8) == 7) w.set(x, Y + 1 + y, z, m("metal_grating")); else if (u(seed, x + y * 31, fd(z, 3) + fd(y, 3), 7627) < 0.2) w.set(x, Y + 1 + y, z, m("rusty_pipes")); } }
            else { ball(w, x, z, d, 9, Y + 11, m("steel_letter")); if (Math.abs(p) == 6 && Math.abs(q) == 6) w.fill(x, Y + 1, Y + 8, z, IRON); }
        }
    }

    /** 休歇站：黑沙漠裡唯一亮著的加油站，後面停著幾十排卡車。 */
    static final class L605 extends Kit4 {
        static final int P = 900, Y = F + 20;
        L605() { super("level_605"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 450, Y + 1, fd(z, P) * P + 446); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 450, b = fm(z, P) - 400; double k = u(seed, x, z, 7630); boolean lot = Math.abs(a) < 190 && b > -170 && b < 78 || Math.abs(a) < 60 && b >= 78 && b < 90;
            int g = Y + (int) (Math.min(1, Math.max(0, (Math.max(Math.abs(a) - 190, Math.max(-170 - b, b - 120))) / 60.0)) * nn(seed, x, z, 60, 7631) * 12); terr(w, x, z, g, lot ? m("wet_asphalt") : m("black_sand"), m("black_sand"));
            int hw = b - 90; if (hw >= 0 && hw < 26) { w.fill(x, Y + 1, g, z, AIR); w.set(x, Y, z, hw == 12 || hw == 13 ? v(Blocks.YELLOW_CONCRETE) : (hw == 6 || hw == 19) && fm(x, 10) < 5 ? WHITE : m("asphalt")); if (fm(x, 90) == 45 && hw == 0) { w.fill(x, Y + 1, Y + 9, z, m("oily_steel")); w.set(x, Y + 10, z, m("sodium_lamp")); } return; }
            if (!lot) { if (k > 0.9995) w.set(x, g + 1, z, v(Blocks.DEAD_BUSH)); int cx = fd(x, 150), cz = fd(z, 150), p = fm(x, 150) - 70, q = fm(z, 150) - 60; if (u(seed, cx, cz, 7632) < 0.25) car(w, x, g, z, p, q, v(Blocks.TERRACOTTA), false, true, seed); return; }
            // 招牌
            if (Math.abs(a + 70) < 2 && b == 74) w.fill(x, Y + 1, Y + 20, z, IRON); if (Math.abs(a + 70) < 5 && (b == 73 || b == 75)) { w.fill(x, Y + 15, Y + 22, z, m("truckstop_sign")); if (Math.abs(a + 70) < 4) { w.fill(x, Y + 11, Y + 13, z, v(Blocks.YELLOW_CONCRETE)); w.fill(x, Y + 8, Y + 9, z, m("diner_neon")); } }
            // 小車的加油區
            if (Math.abs(a) < 34 && b > 34 && b < 56) { w.fill(x, Y + 9, Y + 10, z, b == 35 || b == 55 || Math.abs(a) == 33 ? v(Blocks.RED_CONCRETE) : WHITE); if (fm(a, 8) == 4 && fm(b, 6) == 3) w.set(x, Y + 9, z, SEA); if (fm(a, 22) == 11 && (b == 40 || b == 50)) w.fill(x, Y + 1, Y + 8, z, IRON); if (fm(a, 22) == 11 && (b == 43 || b == 47)) w.fill(x, Y + 1, Y + 2, z, m("gas_pump")); if (a > 14 && a < 24) car(w, x, Y, z, a - 16, b - 42, WHITE, false, false, seed); return; }
            if (a > 60 && a < 180 && b > 20 && b < 66) { int c = fd(a - 60, 6), p = fm(a - 60, 6), q = fm(b - 20, 16); if (p == 0) w.set(x, Y, z, WHITE); else if (u(seed, c, fd(b, 16), 7633) < 0.5) car(w, x, Y, z, p - 1, q - 2, dye(seed, c, fd(b, 16), 7634, PAINT), false, false, seed); if (fm(a, 40) == 20 && b == 43) { w.fill(x, Y + 1, Y + 10, z, IRON); w.set(x, Y + 11, z, SEA); } return; }
            if (Math.abs(a) <= 40 && b >= -20 && b <= 20) { shop(w, x, z, a + 40, b + 20, k, seed); return; }
            // 卡車加油區與卡車迷陣
            if (b < -28 && b > -52 && Math.abs(a) < 120) { w.set(x, Y + 12, z, Math.abs(b + 40) > 9 ? v(Blocks.RED_CONCRETE) : WHITE); if (fm(a, 8) == 4 && fm(b, 6) == 3) w.set(x, Y + 12, z, SEA); if (fm(a, 20) == 0 && fm(b, 9) == 0) w.fill(x, Y + 1, Y + 11, z, IRON); if (fm(a, 20) == 0 && fm(b, 9) == 4) w.fill(x, Y + 1, Y + 2, z, m("gas_pump")); return; }
            if (b < -58) { int c = fd(a, 7), row = fd(b, 32), p = fm(a, 7), q = fm(b, 32) - ri(seed, c, row, 7635, 5); if (u(seed, c, row, 7636) < 0.82 && p > 0 && p < 6 && q >= 0 && q < 26) { BlockState cab = dye(seed, c, row, 7637, PAINT), box = u(seed, c, row, 7638) < 0.6 ? m("corrugated_white") : m("container_" + new String[]{"blue", "green", "red", "yellow"}[ri(seed, c, row, 7639, 4)]); if (q < 6) { w.fill(x, Y + 1, Y + (q < 2 ? 3 : 5), z, (p == 1 || p == 5) && fm(q, 5) < 2 ? m("tire") : q == 2 ? v(Blocks.BLACK_STAINED_GLASS) : cab); if (q == 2) w.fill(x, Y + 1, Y + 3, z, cab); if (q == 0) w.set(x, Y + 1, z, IRON); } else if (q > 6) { if ((p == 1 || p == 5) && (q > 20 && q < 25 || q < 10)) w.set(x, Y + 1, z, m("tire")); w.fill(x, Y + 2, Y + 7, z, box); } else w.set(x, Y + 2, z, IRON); return; } if (fm(a, 63) == 0 && fm(b, 64) == 30) { w.fill(x, Y + 1, Y + 14, z, IRON); w.set(x, Y + 15, z, u(seed, fd(a, 63), fd(b, 64), 7640) < 0.5 ? m("sodium_lamp") : AIR); } if (k > 0.9997) w.chest(x, Y + 1, z, S, h(seed, x, z, 7641)); }
        }

        private void shop(Writer w, int x, int z, int p, int q, double k, long seed) {
            boolean e = p == 0 || q == 0 || p == 80 || q == 40; w.set(x, Y, z, m("clean_ceiling")); w.fill(x, Y + 1, Y + 6, z, AIR); w.set(x, Y + 7, z, fm(p, 6) == 3 && fm(q, 4) == 2 ? LAMP : m("ceiling_tile")); w.fill(x, Y + 8, Y + 9, z, e ? v(Blocks.RED_CONCRETE) : m("asphalt")); if (fm(p, 16) > 5 && fm(p, 16) < 11 && q > 16 && q < 22) w.set(x, Y, z, m("linoleum"));
            if (e) { w.fill(x, Y + 1, Y + 6, z, v(Blocks.LIGHT_GRAY_CONCRETE)); if (q == 40 && fm(p, 8) > 1) w.fill(x, Y + 1, Y + 5, z, GLASS); if (q == 40 && Math.abs(p - 40) < 3) w.fill(x, Y + 1, Y + 4, z, AIR); if (q == 0 && Math.abs(p - 20) < 2) w.fill(x, Y + 1, Y + 3, z, AIR); return; }
            if (p > 60) { if (p == 61 && q > 5 && q < 36 && fm(q, 11) != 0) w.fill(x, Y + 1, Y + 1, z, m("cb_counter")); if (p == 79) w.fill(x, Y + 1, Y + 5, z, m("goods_" + fm(q / 3, 5))); if (p == 66 && fm(q, 8) == 4) w.fill(x, Y + 1, Y + 2, z, m("radio_rack")); return; }      // C.B. 用品
            if (q > 28 && q < 36 && fm(p, 9) == 4 && p > 8 && p < 56) { w.set(x, Y + 1, z, m("library_counter")); return; }      // 結帳櫃檯
            if (q > 4 && q < 26 && fm(p, 6) == 2) { w.fill(x, Y + 1, Y + 2, z, m("goods_" + ri(seed, fd(p, 6), fd(q, 4), 7642, 5))); return; } if (q == 1) w.fill(x, Y + 1, Y + 3, z, fm(p, 7) < 5 && Math.abs(p - 20) > 3 ? m("fried_snacks") : AIR); if (p == 1 && fm(q, 9) == 4) w.fill(x, Y + 1, Y + 2, z, m("vending_machine_old")); if (p == 40 && q == 27) w.chest(x, Y + 1, z, S, h(seed, x, z, 7643));
        }
    }

    /** 沒有名字的一頁：只有黑。 */
    static final class L606 extends Kit4 {
        L606() { super("level_606"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(x, F + 1, z); }
        @Override public void column(Writer w, int x, int z, long seed) { w.fill(x, 1, F, z, m("pure_wall")); w.set(x, F, z, BLACK); if (fm(x, 260) == 130 && fm(z, 260) == 130) w.set(x, F + 1, z, m("pdf_page")); if (u(seed, x, z, 7645) < 0.00002) w.fill(x, F + 1, F + 200, z, BLACK); }
    }

    /** 限制通行：高原上的邊境。圍籬裡面只有一座碉堡、一條纜車軌道和一間鐵皮屋；圍籬外面有人在瞄準。 */
    static final class L607 extends Kit4 {
        static final int P = 700, Y = F + 60;
        L607() { super("level_607"); }
        static double pent(int a, int b) { double m = -99; for (int i = 0; i < 5; i++) { double t = i * 1.2566 + 0.3; m = Math.max(m, a * Math.cos(t) + b * Math.sin(t)); } return m; }
        static int g(long s, int a, int b, int x, int z) { double d = pent(a, b); int f = Y + (int) (nn(s, x, z, 40, 7650) * 4); double out = Math.max(0, d - 116); double ridge = Math.min(1, Math.max(0, (-b - 74) / 22.0)); return (int) Math.max(6, Math.min(210, f + ridge * (54 + nn(s, x, z, 30, 7651) * 30) - Math.min(70, out * (b > 0 ? 0.55 : 0.1)) + (d > 220 ? Math.min(90, (d - 220) * 0.6) * nn(s, x, z, 110, 7652) : 0))); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 350, sz = fd(z, P) * P + 350 + 10; return at(sx, g(seed, 0, 10, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 350, b = fm(z, P) - 350, g = g(seed, a, b, x, z); double k = u(seed, x, z, 7653), d = pent(a, b); boolean steep = b < -70 && g > Y + 6; terr(w, x, z, g, steep || g > 150 ? m("bunker_rock") : k < 0.25 ? COARSE : GRASS, steep ? m("bunker_rock") : DIRT); if (steep) w.fill(x, Math.max(1, g - 60), g, z, m("bunker_rock"));
            // 碉堡入口：山壁上的圓拱，裡面是一條隧道
            int da = Math.abs(a + 30); if (b < -76 && b > -150 && da < 9) { double r = Math.hypot(da, 0); int top = Y + 3 + round(da, 7, 6); if (da < 7) { w.set(x, Y, z, m("concrete_floor")); w.fill(x, Y + 1, top, z, AIR); w.set(x, top + 1, z, m("damp_concrete")); if (b < -120 && b > -123) w.fill(x, Y + 1, top, z, m("blast_door")); if (b < -123) { if (b == -149) w.fill(x, Y + 1, top, z, m("damp_concrete")); if (fm(-b, 9) == 4 && da == 0) w.set(x, top, z, m("dim_bulb")); if (da == 6 && k < 0.3) w.fill(x, Y + 1, Y + 2, z, m("pallet_boxes")); if (a == -30 && b == -140) w.chest(x, Y + 1, z, S, h(seed, x, z, 7654)); } if (Math.abs(b + 121) < 2 && a == -26) w.fill(x, Y + 1, Y + 2, z, AIR); } else w.fill(x, Y, top + 6, z, m("damp_concrete")); return; }
            // 纜車：陡坡上兩條軌道
            int dc = a - 40; if (Math.abs(dc) < 6 && b < -40 && b > -130) { int ty = Y + Math.max(0, (-b - 60)); if (ty < 205) { w.fill(x, ty + 1, 210, z, AIR); w.fill(x, Math.max(1, Math.min(g, ty) - 1), ty, z, m("damp_concrete")); if (Math.abs(dc) == 2 || Math.abs(dc) == 4) w.set(x, ty + 1, z, v(Blocks.IRON_BARS)); if (dc >= 2 && dc <= 4 && b > -58 && b < -48) { w.fill(x, ty + 2, ty + 5, z, dc == 3 && b > -57 && b < -49 ? AIR : v(Blocks.RED_CONCRETE)); if (dc != 3) w.set(x, ty + 4, z, GLASS); } } return; }
            // 鐵皮屋
            int p = a - 34, q = b - 30; if (p >= 0 && q >= 0 && p < 16 && q < 9) { boolean e = p == 0 || q == 0 || p == 15 || q == 8; w.fill(x, Y - 6, Y + 5, z, m("concrete_floor")); w.fill(x, Y + 6, Y + 9, z, e ? m("corrugated_white") : AIR); w.set(x, Y + 5, z, PLANK); w.set(x, Y + 10, z, m("corrugated_rust")); w.fill(x, Y + 11, Y + 16, z, AIR); if (e) { if (q == 8 && p == 7) w.fill(x, Y + 6, Y + 7, z, AIR); if (q == 8 && (p == 3 || p == 11)) w.set(x, Y + 7, z, PANE); return; } if (p == 7 && q == 4) w.set(x, Y + 9, z, BULB); if (p == 13) w.fill(x, Y + 6, Y + 7, z, m("radio_rack")); if (p == 2 && q == 2) w.set(x, Y + 6, z, bed(Blocks.GRAY_BED, N, true)); if (p == 2 && q == 3) w.set(x, Y + 6, z, bed(Blocks.GRAY_BED, N, false)); if (p == 10 && q == 2) w.chest(x, Y + 6, z, S, h(seed, x, z, 7655)); return; } if (p == 7 && q >= 9 && q < 14) { w.fill(x, g, Y + 5 - (q - 9), z, m("concrete_floor")); return; }
            // 生鏽的拱門
            if (b == 62 && Math.abs(a + 40) < 5) { int o = Math.abs(a + 40); w.fill(x, g + 1, g + 8, z, o > 2 ? m("corrugated_rust") : AIR); w.set(x, g + 8, z, m("corrugated_rust")); if (o <= 2) w.fill(x, g + 1, g + 7, z, m("corrugated_rust")); if (o == 0) exit(w, x, g + 1, z, "rusty"); }
            if (d >= 116 && d < 117.2) { w.fill(x, g + 1, g + 5, z, m("mesh_fence")); w.fill(x, g + 6, g + 7, z, m("barbed_wire")); return; }
            // 乾河上的橋、對面的崗哨
            if (Math.abs(a) < 4 && b > 90 && b < 230) { w.set(x, Y, z, PLANK); w.fill(x, Y + 1, Y + 6, z, AIR); if (Math.abs(a) == 3) w.fill(x, Y + 1, Y + 4, z, m("mesh_fence")); if (fm(b, 24) == 0 && Math.abs(a) == 3) w.fill(x, g, Y, z, m("oily_steel")); if (Math.abs(b - 110) < 2) w.fill(x, Y + 1, Y + 5, z, m("mesh_fence")); return; }
            if (d > 200 && d < 260) { int cx = fd(x, 70), cz = fd(z, 70), o = Math.max(Math.abs(fm(x, 70) - 35), Math.abs(fm(z, 70) - 35)); if (o < 4) { int cy = g(seed, fd(x, 70) * 70 + 35 - (x - a), fd(z, 70) * 70 + 35 - (z - b), cx * 70 + 35, cz * 70 + 35); if (o == 3 && Math.abs(fm(x, 70) - 35) == 3 && Math.abs(fm(z, 70) - 35) == 3) w.fill(x, g, cy + 14, z, m("oily_steel")); w.set(x, cy + 14, z, PLANK); w.set(x, cy + 19, z, m("corrugated_rust")); if (o == 3) w.set(x, cy + 15, z, PLANK); if (o == 0) w.set(x, cy + 16, z, m("sniper_glint")); } }
            if (d < 114 && !steep && k < 0.2) w.set(x, g + 1, z, v(Blocks.SHORT_GRASS)); Outdoor2.Ground gg = (s, t) -> { int c = fm(s, P) - 350, e = fm(t, P) - 350; return pent(c, e) < 130 || Math.abs(c) < 12 ? -60 : g(seed, c, e, s, t); }; if (d > 124) Outdoor2.tree(w, x, z, g, 9, 13, 0.6, Blocks.SPRUCE_LOG, leaf(Blocks.SPRUCE_LEAVES), seed, 7656, gg);
        }
    }

    /** 他者趣尚之珍庫：沒有盡頭的室內鐵路博物館。圓形車庫、轉車盤、一整排誰都推不動的火車頭。 */
    static final class L608 extends Kit4 {
        static final int P = 128, H = 26;
        L608() { super("level_608"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 4, F + 1, fd(z, P) * P + 64); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P), b = fm(z, P), cx = fd(x, P), cz = fd(z, P); double k = u(seed, x, z, 7660), t = u(seed, cx, cz, 7661); boolean ring = fm(cx + cz, 2) == 0; w.fill(x, 1, F - 1, z, STONE); w.set(x, F, z, m("concrete_floor")); w.fill(x, F + 1, F + H - 1, z, AIR); w.fill(x, F + H, F + H + 2, z, m("corrugated_white"));
            boolean cor = a < 9 || b < 9; if (cor) {      // 連接走廊：廁所、餐飲、模型店
                boolean wall = a == 8 && b >= 8 || b == 8 && a >= 8 || (a == 0 && b >= 9 || b == 0 && a >= 9); w.fill(x, F + 6, F + H, z, m("mustard_brick")); w.set(x, F, z, m("lobby_marble")); w.set(x, F + 6, z, fm(x + z, 8) == 0 && (a == 4 || b == 4) ? LAMP : m("ceiling_tile")); if (wall) { int o = a == 8 || a == 0 ? b : a; w.fill(x, F + 1, F + 5, z, m("mustard_brick")); if (Math.abs(o - 64) < 5 && (a == 8 || b == 8)) w.fill(x, F + 1, F + 5, z, AIR); if (fm(o, 32) == 20 && (a == 8 || b == 8)) w.set(x, F + 2, z, m("museum_plate")); if ((a == 0 || b == 0) && Math.abs(fm(o, 32) - 12) < 5) w.fill(x, F + 1, F + 4, z, GLASS); if (o == 30 && (a == 0 || b == 0)) exit(w, x, F + 1, z, u(seed, cx, cz, 7662) < 0.5 ? "blue" : "wooden"); if (o == 30 && (a == 0 || b == 0)) w.set(x, F + 3, z, m("qr_code")); } else if (a == 7 && fm(b, 32) == 24 && b > 9) w.fill(x, F + 1, F + 2, z, m("vending_machine_old")); else if (b == 7 && fm(a, 32) == 26 && a > 9) w.set(x, F + 1, z, m("toy_engine")); return; }
            int p = a - 9, q = b - 9, S0 = 119; boolean e = p == 0 || q == 0 || p == S0 - 1 || q == S0 - 1; int roof = ring ? F + H - 1 : F + 14 + Math.abs(fm(q, 24) - 12) / 2 * 1 + 3; roof = Math.min(roof, F + H - 1); w.fill(x, roof, F + H, z, !ring && Math.abs(fm(q, 24) - 12) > 9 ? v(Blocks.LIGHT_GRAY_STAINED_GLASS) : m("corrugated_white")); if (e) { w.fill(x, F + 1, roof, z, fm(p + q, 12) == 0 ? m("oily_steel") : m("glazed_brick")); w.fill(x, F + 9, roof, z, m("corrugated_rust")); int o = p == 0 || p == S0 - 1 ? q : p; if (Math.abs(o - 55) < 5) w.fill(x, F + 1, F + 5, z, AIR); return; }
            if (ring) {      // 圓形車庫：轉車盤居中，車頭朝內排一圈
                double dx = p - 59, dz = q - 59, r = Math.hypot(dx, dz), an = Math.atan2(dz, dx); int sec = (int) Math.floor((an + Math.PI) / (Math.PI / 6)); double mid = -Math.PI + (sec + 0.5) * Math.PI / 6; int s = (int) Math.round(dx * Math.cos(mid) + dz * Math.sin(mid)), v = (int) Math.round(-dx * Math.sin(mid) + dz * Math.cos(mid));
                if (r < 16) { w.fill(x, F - 2, F, z, AIR); w.set(x, F - 3, z, m("damp_concrete")); double ta = t * 6.28, ts = dx * Math.cos(ta) + dz * Math.sin(ta), tv = -dx * Math.sin(ta) + dz * Math.cos(ta); if (Math.abs(tv) < 3.5) { w.set(x, F, z, m("deck_plate")); if (Math.abs(Math.abs(tv) - 3) < 0.6) w.set(x, F + 1, z, v(Blocks.IRON_BARS)); if (Math.abs(ts) < 11) loco(w, x, z, (int) (ts + 11), (int) Math.round(tv), F, (int) (t * 97) % 5, true); } else if (r > 14.8) w.set(x, F, z, BRICK); return; }
                if (r > 26 && r < 56) { if (Math.abs(v) == 1) w.set(x, F, z, m("oily_steel")); if (u(seed, cx * 13 + sec, cz, 7663) < 0.8) loco(w, x, z, s - 30, v, F, ri(seed, cx * 13 + sec, cz, 7664, 5), true); else if (r > 52 && Math.abs(v) < 4) { w.fill(x, F + 1, F + 7, z, m("lit_window")); if (v == 0 && r < 53.4) exit(w, x, F + 1, z, "white"); } } else if (Math.abs(v) == 1) w.set(x, F, z, m("oily_steel"));
                if (Math.abs(r - 24) < 0.6 && fm(sec, 2) == 0 && Math.abs(v) < 1) w.set(x, F + 1, z, m("museum_plate")); if (Math.abs(r - 40) < 1.1 && Math.abs(Math.abs(s * Math.tan(Math.PI / 12)) - Math.abs(v)) < 1) w.fill(x, F + 1, roof - 1, z, m("oily_steel")); if (Math.abs(r - 34) < 0.5 && Math.abs(v) == 7 || Math.abs(r - 50) < 0.5 && Math.abs(v) == 9) w.set(x, roof - 1, z, SEA);
            } else {      // 長車庫：五條軌道並排
                int tr = fm(q, 24) - 12, row = fd(q, 24), sg = fm(p, 38) - 8, col = fd(p, 38); if (Math.abs(tr) == 1) w.set(x, F, z, m("oily_steel")); if (Math.abs(tr) == 6 || Math.abs(tr) == 7) w.set(x, F, z, m("hazard_stripe")); if (row < 5 && loco(w, x, z, sg, tr, F, ri(seed, cx * 7 + col, cz * 7 + row, 7665, 5), true)) return; if (tr == 9 && fm(p, 19) == 9) w.set(x, F + 1, z, m("museum_plate")); if (tr == 11 && fm(p, 24) == 12) w.fill(x, F + 1, roof - 1, z, m("oily_steel")); if (tr == 0 && fm(p, 9) == 4) w.set(x, roof - 1, z, SEA); if (tr == -11 && k < 0.05) w.set(x, F + 1, z, m("toy_wagon")); if (tr == 10 && p == 6 && t < 0.3) w.chest(x, F + 1, z, S, h(seed, x, z, 7666)); if (sg == 24 && Math.abs(tr) < 3) { w.set(x, F + 1, z, IRON); if (tr == 0) w.set(x, F + 2, z, m("red_bulb")); }
            }
        }
    }

    /** 衰變帶：十九世紀末的豪宅，走三層樓又回到第一層。牆上有洞，窗外是一片田。 */
    static final class L609 extends Kit4 {
        static final int P = 22, FH = 10, N3 = 5, W = 154;
        L609() { super("level_609"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, 220) * 220 + 33, F + 1, fd(z, 220) * 220 + 33); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, 220), b = fm(z, 220); double k = u(seed, x, z, 7670); if (a >= W || b >= W) { int g = F - 1 + (int) (nn(seed, x, z, 40, 7671) * 3); terr(w, x, z, g, GRASS, DIRT); if (k < 0.4) w.set(x, g + 1, z, v(Blocks.SHORT_GRASS)); else if (k < 0.55) w.set(x, g + 1, z, v(Blocks.FERN)); int d = Math.min(a - W, 219 - a), e2 = Math.min(b - W, 219 - b); if (a >= W && b >= W && Math.hypot(a - 187, b - 187) < 12) { int r = (int) Math.hypot(a - 187, b - 187); w.fill(x, g + 1, g + 14 - r, z, k < 0.5 ? COBBLE : STONE); if (a == 187 && b == 187) w.fill(x, g + 12, g + 30, z, v(Blocks.BRICKS)); } return; }
            w.fill(x, 1, F - 1, z, STONE); int cx = fd(a, P), cz = fd(b, P), p = fm(a, P), q = fm(b, P); boolean ex = a == 0 || b == 0 || a == W - 1 || b == W - 1;
            for (int f = 0; f < N3; f++) {      // 同樣的三層一直重複
                int y = F + f * FH; long s = seed + (f % 3) * 911L; double t = u(s, cx + fd(x, 220) * 9, cz + fd(z, 220) * 9, 7672), rot = nn(s, x, z, 13, 7673); boolean hole = f % 3 == 1 && rot > 0.78 && !ex; w.set(x, y, z, hole ? AIR : k < 0.02 ? m("rotten_planks") : m("creaky_floor")); w.fill(x, y + 1, y + FH - 2, z, AIR); w.set(x, y + FH - 1, z, f % 3 == 0 && hole ? AIR : p == 0 || q == 0 || fm(p, 7) == 0 ? m("mansion_panel") : rot > 0.7 ? m("sagging_plaster") : m("rotten_plaster"));
                if (hole && rot > 0.84) w.set(x, y, z, m("blue_channel"));
                if (ex) { int o = a == 0 || a == W - 1 ? q : p; w.fill(x, y + 1, y + FH - 1, z, m("mansion_panel")); if (fm(o, 11) > 3 && fm(o, 11) < 8) w.fill(x, y + 2, y + 6, z, k < 0.3 ? AIR : PANE); if (f == 0 && o == 11 && k < 0.7) exit(w, x, y + 1, z, "white"); continue; }
                boolean stair = cx % 3 == 1 && cz % 3 == 1; if (stair) {      // 大樓梯：繞著中庭往上
                    if (p > 2 && p < 19 && q > 2 && q < 19) { w.set(x, y, z, f == 0 ? m("creaky_floor") : AIR); w.set(x, y + FH - 1, z, AIR); if (p < 6 && q > 4 && q < 15) { int st = q - 4; w.set(x, y + st, z, stairs(Blocks.DARK_OAK_STAIRS, S)); w.fill(x, Math.max(y + 1, y + st - 1), y + st - 1, z, m("mansion_panel")); if (p == 5) w.set(x, y + st + 1, z, v(Blocks.DARK_OAK_FENCE)); } else if (p < 6 && q >= 15) w.set(x, y + FH, z, m("creaky_floor")); } else if (f > 0 && (p == 2 || q == 2 || p == 19 || q == 19) && !(p > 2 && p < 6 && q == 19)) w.set(x, y + 1, z, v(Blocks.DARK_OAK_FENCE)); if (p == 11 && q == 11) { w.set(x, y + 6, z, HUNG); w.fill(x, y + 7, y + FH - 1, z, CHAIN); } continue; }
                if (p == 0 || q == 0) { int o = p == 0 ? q : p; boolean gap = Math.abs(o - 11) < (u(s, cx * 2 + (p == 0 ? 1 : 0), cz, 7674) < 0.35 ? 7 : 2); if (gap || nn(s, x + z, y, 6, 7675) > 0.8) { if (gap) w.fill(x, y + 1, y + 5, z, AIR); w.fill(x, y + 6, y + FH - 2, z, m("mansion_panel")); } else { w.fill(x, y + 1, y + 4, z, m("mansion_panel")); w.fill(x, y + 5, y + FH - 2, z, m("sagging_plaster")); } continue; }
                if (hole) continue; if (p == 11 && q == 11 && t > 0.35) { w.set(x, y + 6, z, t > 0.75 ? HUNG : AIR); w.fill(x, y + 7, y + FH - 2, z, CHAIN); }
                if (f % 3 == 0 && t < 0.3) { if (Math.abs(p - 11) < 3 && q > 4 && q < 18) w.set(x, y + 1, z, m("table_wood")); if (Math.abs(p - 11) == 4 && q > 4 && q < 18 && fm(q, 3) == 0) w.set(x, y + 1, z, seat("seat_wood", p < 11 ? EAST : WEST)); if (q == 1 && Math.abs(p - 5) < 2) { w.fill(x, y + 1, y + 7, z, v(Blocks.BRICKS)); if (p == 5) w.fill(x, y + 1, y + 2, z, m("cold_fire")); } if (q == 1 && p == 17) exit(w, x, y + 1, z, "dark_wood"); }
                else if (t < 0.5) { if (p == 2 && q == 2) w.set(x, y + 1, z, m("antique_clocks")); if (p == 18 && q > 14 && q < 18) w.fill(x, y + 1, y + 3, z, m("antique_books")); if (p == 14 && q == 6) w.set(x, y + 1, z, seat("seat_red", N)); if (p == 3 && q == 17 && t < 0.38) w.chest(x, y + 1, z, N, h(s, x, z, 7676)); }
                else if (t < 0.62) { if (p > 4 && p < 7 && q > 2 && q < 6) w.set(x, y + 1, z, m("old_mattress")); if (p == 1 && fm(q, 6) == 3) w.set(x, y + 4, z, m("portrait_" + ri(s, cx, cz, 7677, 8))); }
                if (k > 0.997) w.set(x, y + 1, z, m("scattered_paper")); if (k < 0.004) w.fill(x, y + FH - 2, y + FH - 2, z, v(Blocks.COBWEB));
            }
            int top = F + N3 * FH; w.set(x, top, z, m("creaky_floor")); int e = Math.min(Math.min(a, W - 1 - a), Math.min(b, W - 1 - b)); w.fill(x, top + 1, top + 1 + Math.min(24, e), z, e < 1 ? m("mansion_panel") : v(Blocks.DEEPSLATE_TILES)); if (e > 2) w.fill(x, top + 1, top - 1 + Math.min(24, e), z, AIR);
        }
    }

    /** 不到四十平方公尺的房間，牆上全是開關。關燈之後，它們還在看你。 */
    static final class L610 extends Kit4 {
        static final int P = 48;
        L610() { super("level_610"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 3, F + 1, fd(z, P) * P + 3); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P), b = fm(z, P), cx = fd(x, P), cz = fd(z, P); w.fill(x, 1, F + 60, z, m("pure_wall")); if (a > 7 || b > 7) return; boolean e = a == 0 || b == 0 || a == 7 || b == 7; w.set(x, F, z, m("drywall")); if (!e) { w.fill(x, F + 1, F + 4, z, AIR); w.set(x, F + 5, z, a > 2 && a < 5 && b > 2 && b < 5 ? m("dead_light") : m("drywall")); if (u(seed, x, z, 7680) < 0.35 && (a == 1 || b == 1 || a == 6 || b == 6)) w.fill(x, F + 1, F + 2 + ri(seed, x, z, 7681, 3), z, m("watching_eyes")); return; }
            int o = a == 0 ? b : b == 7 ? 7 + a : a == 7 ? 21 - b : 28 - a, rx = ri(seed, cx, cz, 7682, 28), ry = 1 + ri(seed, cx, cz, 7683, 4); if (fm(rx, 7) == 0) rx++; for (int y = 1; y < 5; y++) w.set(x, F + y, z, o == rx && y == ry ? m("right_switch") : m("grey_switch")); if (a == 3 && b == 0) w.set(x, F + 2, z, m("light_switch"));
        }
    }

    /** 迷宮、生物、怪物：檢修室、下水道、療養院隨便接在一起，每一寸都糊著髒東西。 */
    static final class L611 extends Kit4 {
        static final int P = 26, H = 30;
        L611() { super("level_611"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 13, F + 1, fd(z, P) * P + 13); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int cx = fd(x, P), cz = fd(z, P), p = fm(x, P), q = fm(z, P); double k = u(seed, x, z, 7690), t = u(seed, cx, cz, 7691), n = nn(seed, x, z, 7, 7692); BlockState wall = m(t < 0.4 ? "filth_wall" : t < 0.55 ? "sewer_brick" : t < 0.7 ? "grimy_tile" : t < 0.85 ? "industrial_panel" : "ward_yellow"); w.fill(x, 1, F + H + 2, z, wall);
            int dx = Math.abs(p - 13), dz = Math.abs(q - 13), wx = 2 + ri(seed, cz, 1, 7693, 3), wz = 2 + ri(seed, cx, 2, 7694, 3); int hx = 5 + ri(seed, cz, fd(cx, 3), 7695, 4), hz = 5 + ri(seed, cx, fd(cz, 3), 7696, 4), R = 4 + ri(seed, cx, cz, 7697, 7), rh = t > 0.9 ? 26 : 6 + ri(seed, cx, cz, 7698, 10); boolean opE = u(seed, cx + (p > 13 ? 1 : 0), cz, 7699) < 0.72, opS = u(seed, cx, cz + (q > 13 ? 1 : 0), 7700) < 0.72, room = dx <= R && dz <= R, cxr = dz <= wx && opE, czr = dx <= wz && opS; int top = Math.max(room ? rh : 0, Math.max(cxr ? hx : 0, czr ? hz : 0)); if (top == 0) return;
            BlockState fl = n > 0.7 ? m("viscera") : n > 0.45 || t < 0.4 ? m("filth_floor") : t < 0.7 ? m("moldy_tile") : m("concrete_floor"); boolean pit = room && t > 0.84 && dx < 3 && dz < 3 && R > 5; if (pit) { w.fill(x, F - 14, F, z, AIR); w.set(x, F - 15, z, m("viscera")); w.set(x, F - 14, z, m("filth_floor")); if (dx == 2 && dz == 2 && p < 13 && q < 13) w.fill(x, F - 13, F, z, ladder(EAST)); if (p == 10) return; } else w.set(x, F, z, fl);
            w.fill(x, F + 1, F + top, z, AIR); if (n > 0.8) w.set(x, F + top + 1, z, m("viscera")); if (fm(p + q * 3, 23) == 4 && k < 0.6) { int len = 1 + (int) (k * 6); w.fill(x, F + top - len, F + top, z, k < 0.3 ? CHAIN : v(Blocks.IRON_BARS)); } if (k > 0.985) w.set(x, F + 1, z, k > 0.993 ? m("floor_puddle") : m("rot_vein"));
            if (dx == 0 && dz == 0) w.set(x, F + top + 1, z, t < 0.5 ? m("flickering_light") : BULB); if (dx == 1 && dz == 0 && k < 0.8) w.set(x, F + top + 1, z, m("dim_bulb")); if (!room || pit) return;
            if (R > 5 && dx == R - 1 && dz == 2) w.set(x, F + 1, z, t < 0.4 ? m("gurney") : t < 0.7 ? m("op_table") : m("old_machine")); if (dx == R && dz < 2 && k < 0.6 && !opE) w.fill(x, F + 1, F + 4, z, m("rusty_pipes")); if (t > 0.3 && t < 0.4 && dx < 2 && dz < 2) w.fill(x, F + 1, F + 2, z, m("exit_halo")); if (p == 13 - R && q == 13 - R && t < 0.12) w.chest(x, F + 1, z, S, h(seed, x, z, 7701));
        }
    }

    private SixHundreds1() {}
}
