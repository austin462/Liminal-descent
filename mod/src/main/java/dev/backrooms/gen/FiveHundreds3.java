package dev.backrooms.gen;

import static dev.backrooms.gen.G.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** Level 563–600。 */
final class FiveHundreds3 {
    /** 無盡之夢：一條永遠是白天的路。先是摩天大樓，再來是廢工廠，然後地面變濕，最後只剩霧。 */
    static final class L563 extends Kit4 {
        static final int P = 2400;
        L563() { super("level_563"); }
        static int bend(int x) { return (int) (Math.sin(x / 90.0) * 10 + Math.sin(x / 37.0) * 3); }
        static int g(long s, int x, int z) { double d = Math.abs(fm(z + 1200, 2400) - 1200 - bend(x)); return F + 18 + (int) (Math.min(1, Math.max(0, (d - 9) / 50)) * nn(s, x, z, 70, 7411) * 26); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 60, sz = Math.round(z / 2400f) * 2400 + bend(sx); return at(sx, g(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int along = fm(x, P), d0 = fm(z + 1200, 2400) - 1200 - bend(x), d = Math.abs(d0), g = g(seed, x, z); double k = u(seed, x, z, 7412); boolean wet = along > 1500; terr(w, x, z, g, wet && nn(seed, x, z, 12, 7413) > 0.6 ? MUD : GRASS, DIRT);
            if (d < 5) { w.set(x, g, z, m("asphalt")); if (d == 0 && fm(x, 9) < 5) w.set(x, g, z, v(Blocks.YELLOW_CONCRETE)); if (d == 4) w.set(x, g, z, WHITE); if (wet && k < 0.03) w.set(x, g + 1, z, m("green_puddle")); if (along > 2050 && fm(x, 3) == 0) w.fill(x, g + 1, g + 9, z, m("fog_wall")); if (k < 0.0007) w.chest(x, g + 1, z, S, h(seed, x, z, 7414)); return; } if (d < 8) { w.set(x, g, z, k < 0.6 ? GRAVEL : COARSE); return; }
            if (along > 2050 && nn(seed, x, z, 24, 7415) > 0.4) w.fill(x, g + 1, g + 14, z, m("fog_wall"));
            int ax = along - 560; if (d0 > 60 && d0 < 210 && ax >= 0 && ax < 260) {      // 路左邊的摩天大樓
                int cx = fd(ax, 52), cz = fd(d0 - 60, 50), p = fm(ax, 52) - 8, q = fm(d0 - 60, 50) - 8; double r = u(seed, cx + fd(x, P) * 9, cz, 7416); int base = F + 18; w.fill(x, base, 200, z, AIR); w.fill(x, base - 8, base, z, GRAY); if (p >= 0 && q >= 0 && p < 34 && q < 34) { int fl = 12 + (int) (r * 20); tower(w, x, z, p, q, 34, 34, base, fl, 5, r < 0.4 ? v(Blocks.LIGHT_GRAY_CONCRETE) : r < 0.7 ? v(Blocks.CYAN_TERRACOTTA) : WHITE, GRAY, v(Blocks.LIGHT_BLUE_STAINED_GLASS)); if (q == 0 && Math.abs(p - 17) < 3) { w.fill(x, base + 1, base + 4, z, AIR); if (p == 17) exit(w, x, base + 1, z, "glass"); else w.fill(x, base + 1, base + 4, z, GLASS); } } return; }
            if (along >= 1100 && along < 1180 && d0 < -20 && d0 > -90) { int p = along - 1100, q = -d0 - 21, y = F + 20; w.fill(x, y, y + 40, z, AIR); w.fill(x, y - 14, y, z, GRAY); boolean e = p == 0 || q == 0 || p == 79 || q == 68; int top = y + 16 + Math.abs(fm(p, 16) - 8) / 2; w.set(x, top, z, k < 0.2 ? AIR : m("corrugated_rust")); if (e) { w.fill(x, y + 1, top, z, k < 0.3 ? m("corrugated_rust") : m("grimy_brick")); if (fm(p + q, 7) > 2 && fm(p + q, 7) < 6) w.fill(x, y + 6, y + 10, z, k < 0.5 ? AIR : PANE); if (q == 0 && Math.abs(p - 40) < 4) w.fill(x, y + 1, y + 6, z, AIR); return; } if (fm(p, 20) == 10 && fm(q, 17) == 8) w.fill(x, y + 1, top, z, m("rusty_pipes")); if (fm(p, 20) > 3 && fm(p, 20) < 8 && fm(q, 17) > 3 && fm(q, 17) < 13 && k < 0.8) w.fill(x, y + 1, y + 2 + fm(p + q, 3), z, m("old_machine")); if (p == 4 && q == 60) w.chest(x, y + 1, z, N, h(seed, x, z, 7417)); return; }
            int hx = fm(x, 700), hq = d0 - 26; if (hx > 300 && hx < 312 && hq >= -1 && hq <= 9 && u(seed, fd(x, 700), 0, 7418) < 0.7) { int y = F + 19; w.fill(x, y - 10, y, z, DIRT); w.fill(x, y + 1, y + 14, z, AIR); if (cottage(w, x, z, hx - 301, 8 - hq, 10, 8, y, 3, v(Blocks.PACKED_MUD), COARSE, v(Blocks.HAY_BLOCK), null)) { if (hx == 306 && 8 - hq == 2) w.fill(x, y + 1, y + 2, z, m("hut_oven")); } if (hx - 301 == 5 && 8 - hq == 5) exit(w, x, y + 1, z, "wooden"); return; }      // 茅屋
            Outdoor2.Ground gg = (s, t) -> { int dd = Math.abs(fm(t + 1200, 2400) - 1200 - bend(s)); return dd < 11 || fm(s, P) > 540 && fm(s, P) < 830 && dd < 215 || fm(s, P) > 1090 && fm(s, P) < 1190 && dd < 95 ? -60 : g(seed, s, t); }; if (Outdoor2.tree(w, x, z, g, 9, 13, 0.75, nn(seed, x, z, 90, 7419) > 0.5 ? Blocks.OAK_LOG : Blocks.BIRCH_LOG, leaf(nn(seed, x, z, 90, 7419) > 0.5 ? Blocks.OAK_LEAVES : Blocks.BIRCH_LEAVES), seed, 7420, gg)) return;
            int cx = fd(x, 17), cz = fd(z, 17); double r = Math.hypot(fm(x, 17) - 8, fm(z, 17) - 8); if (u(seed, cx, cz, 7421) < 0.4 && r < 1 + u(seed, cx, cz, 7422) * 3.4) w.fill(x, g, g + 1 + (int) (3 - r), z, k < 0.3 ? v(Blocks.MOSSY_COBBLESTONE) : STONE); else if (k < 0.3) w.set(x, g + 1, z, v(Blocks.SHORT_GRASS));
        }
    }

    /** 工廠：大牧場正中央一座磚造廠房、兩根大煙囪。裡面比外面大得多。 */
    static final class L566 extends Kit4 {
        static final int P = 900, Y = F + 60, IN = F;
        L566() { super("level_566"); }
        static int g(long s, int a, int b, int x, int z) { double r = Math.max(Math.abs(a) - 70, Math.abs(b) - 60); return Y + (int) (Math.min(1, Math.max(0, r / 120)) * (nn(s, x, z, 130, 7431) - 0.4) * 22); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 450, Y + 1, fd(z, P) * P + 450 + 90); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 450, b = fm(z, P) - 450, g = g(seed, a, b, x, z); double k = u(seed, x, z, 7432); terr(w, x, z, g, k < 0.3 ? COARSE : GRASS, DIRT); inner(w, x, z, a, b, k, seed);
            int p = a + 52, q = b + 24; if (p >= 0 && q >= 0 && p <= 104 && q <= 48) {      // 外面看到的廠房
                boolean e = p == 0 || q == 0 || p == 104 || q == 48; int H = p < 70 ? 22 : 34, top = Y + H + (p < 70 ? 4 - Math.abs(fm(p, 10) - 5) : 0); w.set(x, Y, z, m("concrete_floor")); w.fill(x, Y + 1, top, z, AIR); w.set(x, top, z, m("corrugated_rust")); if (e || p == 70) { w.fill(x, Y + 1, top, z, k < 0.12 ? m("sooty_brick") : v(Blocks.BRICKS)); int o = p == 0 || p == 104 || p == 70 ? q : p; if (fm(o, 6) > 1 && fm(o, 6) < 5) for (int y = Y + 5; y < Y + H - 3; y += 9) w.fill(x, y, y + 5, z, k < 0.3 ? AIR : v(Blocks.IRON_BARS)); if (q == 48 && Math.abs(a) < 4) w.fill(x, Y + 1, Y + 7, z, AIR); if (p == 70 && Math.abs(q - 24) < 4) w.fill(x, Y + 1, Y + 7, z, AIR); return; }
                if (Math.abs(a) < 6 && Math.abs(b) < 14) { int s = b + 14; if (s < 28) { } }      // 中央的下行大樓梯
                if (Math.abs(a + 30) < 5 && q > 4 && q < 44) { int s = q - 5; w.fill(x, Y - s, Y + 6, z, AIR); w.set(x, Y - s, z, stairs(Blocks.DEEPSLATE_BRICK_STAIRS, N)); if (Math.abs(a + 30) == 4) w.fill(x, Y - s - 1, Y + 1, z, m("industrial_panel")); w.set(x, Y - s - 1, z, m("industrial_panel")); return; } if (fm(p, 14) == 7 && fm(q, 16) == 8) w.set(x, top - 1, z, m("work_lamp")); if (p > 76 && fm(q, 12) > 2 && fm(q, 12) < 9 && fm(p, 9) > 2 && fm(p, 9) < 8) w.fill(x, Y + 1, Y + 6 + (int) (k * 3), z, m("old_machine")); return;
            }
            for (int c = 0; c < 2; c++) { double r = Math.hypot(a - 40 - c * 26, b + 46); int H = 118; double R = 6.5; if (r < R + 3 && r >= R && b > -46) { } if (r < R) { if (r > R - 1.6) for (int y = Y + 1; y < Y + H; y++) w.set(x, y, z, y - Y > 60 && fm(fd(y - Y, 9), 2) == 0 ? v(Blocks.WHITE_TERRACOTTA) : y - Y > 60 ? v(Blocks.RED_TERRACOTTA) : v(Blocks.BRICKS)); else w.fill(x, Y + 1, Y + H, z, m("soot")); if (r < R - 1.6) w.fill(x, Y + 100, Y + H, z, AIR); return; } }
            // 遠處走不到的房子，煙囪冒著煙
            int hx = a - 260, hz = b + 190; if (hx >= -1 && hx <= 12 && hz >= -1 && hz <= 10) { if (cottage(w, x, z, hx, hz, 12, 10, g(seed, 266, -185, x - hx + 6, z - hz + 5), 6, m("vinyl_siding"), PLANK, v(Blocks.DEEPSLATE_TILES), PANE)) { if (hx == 9 && hz == 3) w.fill(x, g + 1, g + 18, z, v(Blocks.BRICKS)); } return; }
            if (k < 0.5) w.set(x, g + 1, z, k < 0.46 ? v(Blocks.SHORT_GRASS) : v(Blocks.DEAD_BUSH)); if (fm(a, 180) == 90 && Math.abs(b) > 80) { w.set(x, g + 1, z, v(Blocks.OAK_FENCE)); }
        }

        /** 工廠內部：在地底下，比外面大得多。 */
        private void inner(Writer w, int x, int z, int a, int b, double k, long seed) {
            if (Math.abs(a) > 420 || Math.abs(b) > 420) return; int H = 40; int cx = fd(x, 58), cz = fd(z, 58), p = fm(x, 58), q = fm(z, 58); double t = u(seed, cx, cz, 7433); w.fill(x, IN - 2, IN - 1, z, m("industrial_panel")); w.set(x, IN, z, m("metal_grating")); w.fill(x, IN + 1, IN + H, z, AIR); w.set(x, IN + H + 1, z, m("corrugated_rust"));
            boolean st = Math.abs(a + 30) < 5 && b + 24 > 4 && b + 24 < 44; boolean e = p == 0 || q == 0; if (e && !st) { int o = p == 0 ? q : p; if (Math.abs(o - 29) > 9) w.fill(x, IN + 1, IN + H, z, fm(o, 8) == 0 ? m("rusty_pipes") : m("industrial_panel")); else w.fill(x, IN + 14, IN + H, z, m("industrial_panel")); if (o == 12 && t < 0.4) { w.set(x, IN + 3, z, SIGN); exit(w, x, IN + 1, z, new String[]{"metal", "rusty", "white", "blue"}[ri(seed, cx, cz, 7434, 4)]); } return; }
            if (fm(p, 19) == 10 && fm(q, 19) == 10) { w.set(x, IN + H, z, m("work_lamp")); w.set(x, IN + 9, z, glow(8)); } if (st) return; boolean ais = Math.abs(p - 29) < 4 || Math.abs(q - 29) < 4; if (fm(p, 29) == 14 && k < 0.95) w.set(x, IN + 24, z, m("rusty_pipes")); if (ais) { if (Math.abs(p - 29) == 3 && fm(q, 12) == 0) w.set(x, IN, z, m("hazard_stripe")); return; }
            int c = fm(p - (p > 29 ? 33 : 1), 12), d = fm(q - (q > 29 ? 33 : 1), 12);
            if (t < 0.3) { double r = Math.hypot(c - 5.5, d - 5.5); if (r < 3.4) { w.fill(x, IN + 1, IN + 2, z, m("oily_steel")); w.fill(x, IN + 3, IN + 12, z, r > 2.2 ? m("organ_vat") : m("glow_waste")); w.set(x, IN + 13, z, m("oily_steel")); if (r < 1) w.fill(x, IN + 14, IN + H, z, m("rusty_pipes")); } }      // 培養槽
            else if (t < 0.65) { if (c > 1 && c < 11 && d > 1 && d < 11) { int hh = 4 + (int) (u(seed, fd(x, 4), fd(z, 4), 7435) * 16); w.fill(x, IN + 1, IN + hh, z, k < 0.1 ? m("gauge_panel") : m("old_machine")); if (k > 0.98) w.fill(x, IN + hh + 1, IN + H, z, CHAIN); } }
            else if (t < 0.85) { if (d == 5 || d == 6) { w.set(x, IN + 1, z, m("oily_steel")); w.set(x, IN + 2, z, m("deck_plate")); if (c == 4 && k < 0.5) w.set(x, IN + 3, z, k < 0.25 ? m("orchid_flesh") : m("flesh")); if (c == 8) { w.fill(x, IN + 9, IN + H, z, m("rusty_pipes")); w.fill(x, IN + 7, IN + 8, z, m("engine_yellow")); } } }      // 輸送帶
            else { if (d < 2 && c > 1 && c < 10) w.fill(x, IN + 1, IN + 5, z, m("server_rack_off")); if (c == 5 && d == 6) w.set(x, IN + 1, z, m("table_wood")); if (c == 5 && d == 7) w.set(x, IN + 1, z, m("scattered_paper")); if (c == 9 && d == 9 && k < 0.2) w.chest(x, IN + 1, z, N, h(seed, x, z, 7436)); }
        }
    }

    /** 撰者之殤：六層樓的急救中心，底下是淹水的無盡地下室，水上漂著小島和小屋。 */
    static final class L571 extends Kit4 {
        static final int P = 210, W = 150, D = 110, FH = 8, G = F + 36;
        L571() { super("level_571"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 75, G + 1, fd(z, P) * P + 100); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P), b = fm(z, P); double k = u(seed, x, z, 7441); w.fill(x, G - 6, 250, z, v(Blocks.DEEPSLATE)); cellar(w, x, z, a, b, k, seed); if (a >= W || b >= D) return;
            for (int f = 0; f < 6; f++) {
                int y = G + f * FH; boolean e = a == 0 || b == 0 || a == W - 1 || b == D - 1; BlockState white = v(Blocks.WHITE_CONCRETE); w.set(x, y, z, f == 1 ? m("grimy_tile") : f == 4 ? BLACK : m("hospital_floor")); if (e) { w.fill(x, y + 1, y + FH - 1, z, white); if (fm(a + b, 8) > 2 && fm(a + b, 8) < 7) w.fill(x, y + 2, y + 4, z, v(Blocks.BLACK_STAINED_GLASS)); continue; }
                w.fill(x, y + 1, y + FH - 2, z, AIR); w.set(x, y + FH - 1, z, m("ceiling_tile")); int cx = fd(a, 25), cz = fd(b, 22), p = fm(a, 25), q = fm(b, 22); long s = seed + f * 977L; double t = u(s, cx + fd(x, P) * 6, cz + fd(z, P) * 5, 7442); boolean dark = f == 4;
                if (a > 70 && a < 80 && b > 40 && b < 62) { int in = b - 44; if ((a == 71 || a == 79 || b == 41 || b == 61) && !(b == 61 && Math.abs(a - 75) < 3)) w.fill(x, y + 1, y + FH - 1, z, white); if (a == 73 && b == 43) w.fill(x, y + 1, y + FH, z, f < 5 ? ladder(EAST) : AIR); if (a == 73 && b == 43 && f == 0) w.fill(x, F + 5, y, z, ladder(EAST)); if (a == 72 && b == 43) w.fill(x, f == 0 ? F + 5 : y, y + FH, z, m("ward_red")); if (a == 73 && b == 43 && f > 0) w.set(x, y, z, ladder(EAST)); if (a == 73 && b == 43 && f == 5) w.set(x, y + 1, z, AIR); if (a == 76 && b == 52) w.set(x, y + FH - 1, z, LAMP); continue; }
                boolean hall = p < 5 || q < 5; if (hall) { boolean lp = (p == 2 && fm(b, 9) == 4 || q == 2 && fm(a, 9) == 4); if (lp) w.set(x, y + FH - 1, z, dark ? BULB : f == 1 && t < 0.5 ? m("flickering_light") : LAMP); if (f == 0 && p == 0 && q == 12) w.set(x, y + 1, z, m("water_cooler")); if (dark && k < 0.35 && nn(s, x, z, 12, 7443) > 0.42) w.fill(x, y + 1, y + 4, z, m("dark_nap")); if (k < 0.004) w.set(x, y + 1, z, m("gurney")); if (f == 4 && k > 0.9985) w.set(x, y + 1, z, m("scattered_paper")); continue; }
                boolean wl = p == 5 || q == 5 || p == 24 || q == 21; if (wl) { w.fill(x, y + 1, y + FH - 2, z, white); w.set(x, y + 2, z, m("ward_" + new String[]{"blue", "green", "red", "red", "yellow", "blue"}[f])); if (p == 5 && Math.abs(q - 12) < 2 || q == 5 && Math.abs(p - 15) < 2) { w.fill(x, y + 1, y + 3, z, AIR); if (f == 4 && p == 5 && q == 12 && t < 0.3) exit(w, x, y + 1, z, "metal"); if (f == 0 && cx == 2 && cz == 1) w.fill(x, y + 1, y + 3, z, v(Blocks.IRON_BLOCK)); } continue; }
                if (p == 15 && q == 13) w.set(x, y + FH - 1, z, dark ? AIR : LAMP); if (f == 1 && a < 50 && nn(s, x, z, 10, 7444) > 0.4) w.fill(x, y + 1, y + 4, z, m("mold_cloud"));
                switch (f) { case 0 -> { if (q == 20 && fm(p, 5) == 0) w.set(x, y + 1, z, bed(Blocks.WHITE_BED, S, true)); if (q == 19 && fm(p, 5) == 0) w.set(x, y + 1, z, bed(Blocks.WHITE_BED, S, false)); if (q == 20 && fm(p, 5) == 1) w.set(x, y + 1, z, QUARTZ); if (p == 23 && q == 8) w.set(x, y + 1, z, m("water_cooler")); } case 1, 2 -> { if (Math.abs(p - 15) < 1 && Math.abs(q - 13) < 2) w.set(x, y + 1, z, m("op_table")); if (p == 18 && q == 12) { w.set(x, y + 1, z, v(Blocks.IRON_BLOCK)); w.set(x, y + 2, z, m("med_monitor")); } if (f == 1 && k < 0.06) w.set(x, y, z, m("rot_flesh")); if (p == 7 && fm(q, 3) == 1) w.fill(x, y + 1, y + 2, z, m("goods_1")); } case 3 -> { if (fm(p, 6) == 2 && q == 18) { w.set(x, y + 1, z, m("gurney")); } if (fm(p, 6) == 3 && q == 18) { w.set(x, y + 1, z, v(Blocks.IRON_BLOCK)); w.set(x, y + 2, z, m("med_monitor")); } if (fm(p, 6) == 5 && q > 13) w.fill(x, y + 1, y + 3, z, v(Blocks.LIGHT_BLUE_STAINED_GLASS_PANE)); } case 4 -> { if (k < 0.3 && nn(s, x, z, 12, 7443) > 0.4) w.fill(x, y + 1, y + 4, z, m("dark_nap")); if (fm(p, 4) == 2 && fm(q, 4) == 2) w.set(x, y + 1, z, seat("seat_blue", N)); } default -> { if (fm(p, 6) == 2 && fm(q, 6) == 3) w.set(x, y + 1, z, m("table_white")); if (fm(p, 6) == 2 && fm(q, 6) == 4) w.set(x, y + 1, z, seat("seat_black", N)); if (p == 23) w.fill(x, y + 1, y + 2, z, v(Blocks.LIGHT_GRAY_TERRACOTTA)); } }
                if (p == 8 && q == 8 && t > 0.88) w.chest(x, y + 1, z, S, h(s, x, z, 7445));
            }
        }

        private void cellar(Writer w, int x, int z, int a, int b, double k, long seed) {
            int cx = fd(x, 74), cz = fd(z, 74), ox = 24 + ri(seed, cx, cz, 7446, 26), oz = 24 + ri(seed, cx, cz, 7447, 26); double r = Math.hypot(fm(x, 74) - ox, fm(z, 74) - oz) + (nn(seed, x, z, 9, 7448) - 0.5) * 8, d = Math.hypot(a - 73, b - 43); if (d < 9) r = Math.min(r, d); int bed = 6 + (int) (nn(seed, x, z, 40, 7449) * 14), g = r < 15 ? Math.max(bed, F + 6 - (int) (Math.max(0, r - 5) * 0.7)) : bed; w.fill(x, 1, g - 1, z, STONE); w.set(x, g, z, r < 15 ? k < 0.4 ? MUD : v(Blocks.PACKED_MUD) : MUD); w.fill(x, g + 1, G - 7, z, AIR); if (g < F + 2) w.fill(x, g + 1, F + 2, z, WATER); w.set(x, G - 7, z, k < 0.2 ? m("rusty_pipes") : m("damp_concrete"));
            if (fm(x, 30) == 0 && fm(z, 30) == 0) w.fill(x, g + 1, G - 7, z, m("damp_concrete")); int p = fm(x, 74) - ox + 5, q = fm(z, 74) - oz + 4; if (u(seed, cx, cz, 7450) < 0.55 && d > 14) { if (p >= 0 && q >= 0 && p < 9 && q < 8) { if (cottage(w, x, z, p, q, 9, 8, F + 6, 3, m("rotten_planks"), PLANK, m("grey_boards"), null)) { if (p == 4 && q == 2) w.set(x, F + 7, z, SOUL.setValue(net.minecraft.world.level.block.LanternBlock.HANGING, false)); if (p == 2 && q == 2 && k < 0.5) w.chest(x, F + 7, z, S, h(seed, x, z, 7451)); } } }
        }
    }

    /** 一個沒有機械神的世界：琉璃一樣平的海、一小塊草地、三頭又肥又笨的羊。它們在看你。 */
    static final class L580 extends Kit4 {
        static final int P = 420, Y = F + 24;
        L580() { super("level_580"); }
        static double r(long s, int a, int b, int x, int z) { return Math.hypot(a * 0.8, b) + (nn(s, x, z, 22, 7461) - 0.5) * 22; }
        static int g(long s, int a, int b, int x, int z) { double r = r(s, a, b, x, z); return r < 58 ? Y + 1 + (int) ((58 - r) * 0.2 + nn(s, x, z, 12, 7462) * 3) : Y - (int) Math.min(36, (r - 58) * 0.7); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 210, sz = fd(z, P) * P + 226; return at(sx, g(seed, 0, 16, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 210, b = fm(z, P) - 210, g = g(seed, a, b, x, z); double k = u(seed, x, z, 7463); boolean rock = nn(seed, x, z, 14, 7464) > 0.64 && Math.hypot(a + 20, b + 6) > 10 && Math.hypot(a - 14, b + 18) > 10 && Math.hypot(a - 2, b - 40) > 10 && Math.hypot(a, b - 16) > 5; terr(w, x, z, g, g <= Y ? GRAVEL : rock ? STONE : m("mist_grass"), g <= Y ? STONE : DIRT); if (g < Y) { w.fill(x, g + 1, Y, z, WATER); if (k < 0.0015 && g > Y - 34) w.set(x, g + 1, z, m("dead_camera")); return; }
            if (rock) { int H = (int) ((nn(seed, x, z, 14, 7464) - 0.64) * 34); if (H > 0) w.fill(x, g + 1, g + H, z, k < 0.3 ? COBBLE : STONE); return; } for (int i = 0; i < 3; i++) { int sx = i == 0 ? -20 : i == 1 ? 14 : 2, sz = i == 0 ? -6 : i == 1 ? -18 : 40; if (ram(w, x, z, a - sx, b - sz, g(seed, sx, sz, x - a + sx, z - b + sz), i)) return; }
            if (k < 0.3) w.set(x, g + 1, z, v(Blocks.SHORT_GRASS)); else if (k < 0.32) w.set(x, g + 1, z, v(Blocks.FERN)); else if (k > 0.997) w.set(x, g + 1, z, k > 0.9985 ? m("old_computer") : m("dead_camera"));
        }

        /** 比人高兩倍的肥羊，臉朝南。 */
        private static boolean ram(Writer w, int x, int z, int a, int b, int g, int i) {
            double e = Math.hypot(a / 3.6, b / 5.2); boolean leg = Math.abs(a) == 2 && Math.abs(b) == 3; if (leg) w.fill(x, g + 1, g + 2, z, v(Blocks.WHITE_TERRACOTTA)); if (e < 1) { int t = (int) (Math.sqrt(1 - e * e) * 3.6); w.fill(x, g + 6 - Math.min(3, t), g + 6 + t, z, v(Blocks.WHITE_WOOL)); return true; } if (Math.abs(a) < 2 && b >= 5 && b < 8) { w.fill(x, g + 6, g + 8, z, b == 7 && a == 0 ? v(Blocks.WHITE_TERRACOTTA) : v(Blocks.WHITE_WOOL)); if (b == 7) w.set(x, g + 7, z, m("ram_face")); return true; } if (Math.abs(a) == 2 && b == 6) { w.set(x, g + 7, z, v(Blocks.BROWN_TERRACOTTA)); w.set(x, g + 6, z, v(Blocks.BROWN_TERRACOTTA)); return true; } return leg;
        }
    }

    /** 迷失數據：黑色虛空裡漂著有實體的 1 和 0、損毀的照片、一頁一頁的 PDF。 */
    static final class L586 extends Kit4 {
        static final int Y = 90;
        L586() { super("level_586"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, 48) * 48 + 24, Y + 1, fd(z, 48) * 48 + 24); }
        static double line(long s, int t, int o, int salt) { return Math.abs(fm(t, 48) - 24 + (int) (Math.sin(o / 17.0) * 0)); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, 48) - 24, b = fm(z, 48) - 24, i = fd(x, 48), j = fd(z, 48); double k = u(seed, x, z, 7471); int m = Math.max(Math.abs(a), Math.abs(b));
            boolean pathX = Math.abs(b) < 2, pathZ = Math.abs(a) < 2; if (m < 6) w.set(x, Y, z, m("data_bit")); else if (pathX || pathZ) { if (u(seed, fd(x, 3), fd(z, 3), 7472) < 0.9) w.set(x, Y, z, k < 0.1 ? m("glitch_noise") : m("led_dark")); }
            double t = u(seed, i, j, 7473); if (m < 6 && t > 0.93 && a == 3 && b == 3) w.chest(x, Y + 1, z, S, h(seed, x, z, 7474)); if (t < 0.12 && a == 0 && b == -4) w.set(x, Y + 1, z, m("terminal"));
            for (int n = 0; n < 5; n++) {
                int cx = fd(x + n * 13, 40), cz = fd(z + n * 7, 40), p = fm(x + n * 13, 40), q = fm(z + n * 7, 40); double r = u(seed, cx * 5 + n, cz, 7475); int y = 14 + n * 44 + ri(seed, cx, cz * 5 + n, 7476, 24); if (y > Y - 4 && y < Y + 8) y += 16; if (r < 0.22) {      // 巨大的 0 和 1
                    if (q > 18 && q < 22 && p >= 4 && p < 25) { int u = (p - 4) / 7, col = fm(p - 4, 28); boolean one = r < 0.11; for (int yy = 0; yy < 35; yy++) if (text(one ? "1" : "0", col / 7, 4 - yy / 7)) w.set(x, y + yy, z, m("data_bit")); }
                } else if (r < 0.5) { if (p == 20 && q >= 2 && q < 2 + 10 + (int) (r * 40)) { for (int yy = 0; yy < 18; yy++) { double g = u(seed, fd(q, 4) + cx * 9, fd(yy, 2) + cz * 9 + n * 3, 7477); if (g < 0.8) w.set(x, y + yy, z, m(g < 0.35 ? "lost_photo" : g < 0.5 ? "glitch_noise" : g < 0.6 ? "glitch_green" : g < 0.7 ? "led_blue" : "led_pink")); } }
                } else if (r < 0.72) { if (q == 12 && p > 5 && p < 19) w.fill(x, y, y + 18, z, m("pdf_page")); } else if (r < 0.8) { if (p > 5 && p < 30 && q > 5 && q < 25 && k < 0.8) w.set(x, y, z, m("lost_photo")); }
            }
        }
    }

    /** 我們昔日的歡樂之地：邊境森林深處的樹屋。她們的基地。 */
    static final class L587 extends Kit4 {
        static final int P = 420;
        L587() { super("level_587"); }
        static int g(long s, int x, int z) { return F + 20 + (int) (nn(s, x, z, 90, 7481) * 16); }
        static int flat(long s, int x, int z) { int cx = fd(x, P) * P + 210, cz = fd(z, P) * P + 210; double r = Math.hypot(x - cx, z - cz); int g0 = g(s, cx, cz); return r < 24 ? g0 : r < 60 ? (int) (g0 + (g(s, x, z) - g0) * (r - 24) / 36) : g(s, x, z); }
        static double path(int a, int b) { return b < 14 ? 99 : Math.abs(a - 14 * Math.sin((b - 14) / 26.0)); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 210 + (int) (14 * Math.sin(70 / 26.0)), sz = fd(z, P) * P + 294; return at(sx, flat(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 210, b = fm(z, P) - 210, g = flat(seed, x, z), g0 = g(seed, x - a, z - b); double r = Math.hypot(a, b), k = u(seed, x, z, 7482); terr(w, x, z, g, path(a, b) < 2 ? v(Blocks.DIRT_PATH) : k < 0.2 ? v(Blocks.MOSS_BLOCK) : k < 0.35 ? v(Blocks.PODZOL) : GRASS, DIRT);
            // 大樹與兩層樹屋
            double an = Math.atan2(b, a), tr = 3.4 + Math.sin(an * 6) * 0.5; if (r < tr) { w.fill(x, g0, g0 + 48, z, v(Blocks.OAK_WOOD)); } else if (r < 6 && k < 0.35) w.fill(x, g0 + 1, g0 + 1 + (int) (6 - r), z, v(Blocks.OAK_WOOD)); if (r < 26) { double c = Math.sqrt(Math.max(0, 26 * 26 - r * r)); if (r > tr && nn(seed, x, z, 5, 7483) > 0.3) w.fill(x, g0 + 46 - (int) (c * 0.35), g0 + 46 + (int) (c * 0.6), z, leaf(Blocks.OAK_LEAVES)); }
            hut(w, x, z, a - 1, b - 2, 9, 9, g0 + 15, m("board_sky"), 0, k, seed); hut(w, x, z, a + 5, b + 5, 7, 8, g0 + 25, m("board_butter"), 1, k, seed); hut(w, x, z, a - 7, b + 8, 5, 5, g0 + 20, m("board_lilac"), 2, k, seed);
            if (a == 0 && b == 4) { w.fill(x, g0 + 1, g0 + 16, z, ladder(S)); } if (a == 0 && b == 3) w.fill(x, g0 + 1, g0 + 16, z, v(Blocks.OAK_WOOD)); if (r < 24) { if (k < 0.12 && r > 5 && !(a == 0 && b < 14 && b > 0)) w.set(x, g + 1, z, v(k < 0.05 ? Blocks.FERN : Blocks.SHORT_GRASS)); return; }
            // 老爸的房子（紅門舊木屋）
            int p = a - 96, q = b - 60; if (p >= -1 && q >= -1 && p <= 15 && q <= 11) { int y = flat(seed, x - p + 7, z - q + 5); if (cottage(w, x, z, p, q, 15, 11, y, 4, m("rotten_planks"), PLANK, m("grey_boards"), PANE)) { if (p == 3 && q == 2) w.set(x, y + 1, z, bed(Blocks.GREEN_BED, N, true)); if (p == 3 && q == 3) w.set(x, y + 1, z, bed(Blocks.GREEN_BED, N, false)); if (p == 7 && q == 5) w.set(x, y + 1, z, m("table_wood")); if (p == 8 && q == 5) w.set(x, y + 1, z, seat("seat_wood", WEST)); if (p == 12 && q == 2) w.chest(x, y + 1, z, S, h(seed, x, z, 7484)); if (p == 13 && q == 8) w.fill(x, y + 1, y + 2, z, m("treasure_shelf")); if (p == 7 && q == 3) w.set(x, y + 4, z, HUNG); } if (q == 10 && p == 7) w.fill(x, y + 1, y + 2, z, AIR); if (q == 10 && (p == 6 || p == 8)) w.fill(x, y + 1, y + 3, z, v(Blocks.RED_TERRACOTTA)); return; }
            if (path(a, b) < 3) return; Outdoor2.Ground gg = (s, t) -> { int c = fm(s, P) - 210, d = fm(t, P) - 210; return Math.hypot(c, d) < 27 || path(c, d) < 4 || c > 90 && c < 116 && d > 55 && d < 76 ? -60 : flat(seed, s, t); }; if (Outdoor2.tree(w, x, z, g, 7, 17, 0.85, Blocks.OAK_LOG, leaf(Blocks.OAK_LEAVES), seed, 7485, gg)) return; if (k < 0.18) w.set(x, g + 1, z, leaf(Blocks.OAK_LEAVES)); else if (k < 0.45) w.set(x, g + 1, z, v(k < 0.3 ? Blocks.FERN : Blocks.SHORT_GRASS)); else if (k > 0.997) w.set(x, g + 1, z, v(Blocks.RED_MUSHROOM));
        }

        private void hut(Writer w, int x, int z, int p, int q, int sx, int sz, int y, BlockState wl, int n, double k, long seed) {
            boolean pad = p >= -2 && q >= -2 && p < sx + 2 && q < sz + 2; if (!pad) return; w.set(x, y, z, m("rotten_planks")); boolean in = p >= 0 && q >= 0 && p < sx && q < sz; int roof = y + 5 + Math.min(Math.min(p + 1, sx - p), Math.min(q + 1, sz - q)); if (p >= -1 && q >= -1 && p <= sx && q <= sz) w.set(x, roof, z, n == 2 ? v(Blocks.RED_TERRACOTTA) : n == 1 ? v(Blocks.LIGHT_BLUE_TERRACOTTA) : v(Blocks.ORANGE_TERRACOTTA)); if (!in) { boolean rim = p == -2 || q == -2 || p == sx + 1 || q == sz + 1; if (rim && k < 0.9) w.set(x, y + 1, z, v(Blocks.OAK_FENCE)); return; }
            boolean e = p == 0 || q == 0 || p == sx - 1 || q == sz - 1; w.fill(x, y + 1, roof - 1, z, e ? k < 0.06 ? m("grey_boards") : wl : AIR); if (e && (p == sx / 2 || q == sz / 2) && !(q == sz - 1)) w.fill(x, y + 2, y + 3, z, PANE); if (q == sz - 1 && p == sx / 2) w.fill(x, y + 1, y + 2, z, AIR); if (e) return;
            if (n == 0) { if (q == 1) w.set(x, y + 1, z, m("blanket_fort")); if (q == 2 && p < 4) w.set(x, y + 1, z, m("dream_pillow")); if (p == 1 && q == 3) w.set(x, y + 1, z, m("tiny_lamp")); if (p == sx - 2 && q > 3) w.fill(x, y + 1, y + 2, z, m("treasure_shelf")); if (p == 3 && q == 5) w.set(x, y + 1, z, m("table_wood")); if (p == sx - 3 && q == 1) w.fill(x, y + 1, y + 10, z, ladder(S)); } if (n == 1) { if (p == 1 && q < 4) w.set(x, y + 1, z, m("blanket_fort")); if (p == sx - 2 && q == 1) w.chest(x, y + 1, z, S, h(seed, x, z, 7486)); if (p == 3 && q == 3) w.set(x, y + 5, z, HUNG); } if (n == 2) { if (p == 1 && q == 1) w.set(x, y + 1, z, m("toy_box")); if (p == 2 && q == 1) w.set(x, y + 1, z, m("teddy_bear")); }
        }
    }

    /** 沉迷：永遠停在夕陽的粉色大陸。光滑得沒有一點瑕疵，也沒有別人。 */
    static final class L588 extends Kit4 {
        static final int C = 150;
        L588() { super("level_588"); }
        static double sea(long s, int x, int z) { return nn(s, x, z, 420, 7491); }
        static int g(long s, int x, int z) { double e = sea(s, x, z); int i = fd(x, C), j = fd(z, C); double r = Math.max(Math.abs(fm(x, C) - 75), Math.abs(fm(z, C) - 75)), f = Math.min(1, Math.max(0, (r - 40) / 30)); int y = F + 18 + (int) (nn(s, x, z, 110, 7492) * 18 * f); return e < 0.3 ? Math.min(y, F + 14 - (int) ((0.3 - e) * 80)) : y; }
        @Override public BlockPos spawn(int x, int z, long seed) { for (int n = 0; n < 40; n++) { int sx = fd(x + n * C, C) * C + 75, sz = fd(z, C) * C + 125; if (sea(seed, sx, sz) > 0.36) return at(sx, g(seed, sx, sz) + 1, sz); } return at(x, g(seed, x, z) + 1, z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int g = g(seed, x, z), i = fd(x, C), j = fd(z, C), a = fm(x, C) - 75, b = fm(z, C) - 75; double k = u(seed, x, z, 7493), c = nn(seed, x, z, 70, 7494); BlockState pk = m("dusk_pink"), or = m("dusk_orange"), li = m("dusk_lilac"), pool = m("dusk_mosaic"); terr(w, x, z, g, c < 0.42 ? li : c < 0.6 ? pk : or, pk); if (g < F + 15) { w.fill(x, g + 1, F + 15, z, WATER); return; }
            boolean land = sea(seed, x - a, z - b) > 0.4; double t = u(seed, i, j, 7495); int y = F + 18, d = Math.max(Math.abs(a), Math.abs(b));
            if (land && d < 40) {
                if (t < 0.36) {      // 拱門與泳池
                    double e = Math.hypot(a / 26.0, (b - 8) / 13.0) + Math.sin(Math.atan2(b - 8, a) * 3) * 0.08; if (e < 1) { w.fill(x, y - 2, y - 1, z, WATER); w.set(x, y, z, AIR); w.set(x, y - 3, z, pool); return; } if (e < 1.09) { w.set(x, y, z, pool); w.set(x, y + 1, z, li); return; } for (int n = 0; n < 4; n++) { int o = a + 27 - n * 17, bz = b + 14 + n % 2 * 5, H = 16 + n * 4 - n % 3 * 5; if (Math.abs(bz) < 3 && Math.abs(o) < 8) { int out = round(o, 7.6, H), in = round(o, 4.2, H - 3); if (out > 0) w.fill(x, y + 1, y + out, z, n % 2 == 0 ? pk : or); if (in > 0 && Math.abs(o) < 5) w.fill(x, y + 1, y + in, z, AIR); if (n == 2 && bz == 0 && Math.abs(o) < 5 && in > 0) w.fill(x, y + 1, y + in, z, m("blue_silk")); return; } } if (a > 28 && a < 31 && b == 18 || a < -28 && a > -31 && b == 14) w.set(x, y + 1, z, seat("seat_red", N)); if (a == 33 && b == -4) { w.fill(x, y + 1, y + 13, z, li); return; } double pr = Math.hypot(a - 33, b + 4); if (pr < 6 && (Math.abs(a - 33) == Math.abs(b + 4) || a == 33 || b == -4)) w.set(x, y + 14 - (int) (pr * pr / 9), z, m("dusk_leaves")); return;
                } else if (t < 0.7) {      // 充滿圓洞的結構體
                    int S0 = 24, H = 30; if (Math.abs(a) <= S0 && Math.abs(b) <= S0) { int p = fm(a + 24, 16), q = fm(b + 24, 16); boolean ea = p == 0, eb = q == 0; int fl = 10; w.set(x, y, z, or); for (int f = 0; f < 3; f++) { int by = y + f * fl; boolean hole = Math.hypot(p - 8, q - 8) < 4.2 && u(seed, fd(a + 24, 16) + i * 3, fd(b + 24, 16) * 3 + f + j * 7, 7496) < 0.55; if (f > 0) w.set(x, by, z, hole ? AIR : pk); if (ea || eb) { int o = ea ? q : p; double hr = ea && eb ? 99 : 5.4; for (int yy = 1; yy < fl; yy++) w.set(x, by + yy, z, Math.hypot(o - 8, yy - 4) < hr ? AIR : f == 1 ? or : pk); if (!(ea && eb) && Math.abs(o - 8) < 3 && f == 0) w.fill(x, by + 1, by + 7, z, AIR); } } w.set(x, y + H, z, Math.hypot(a, b) < 6 ? AIR : li); int px = fd(a + 24, 16), pz = fd(b + 24, 16); double rr = u(seed, i * 3 + px, j * 3 + pz, 7497); double pr = Math.hypot(p - 8, q - 8); if (!ea && !eb) { if (rr < 0.35 && pr < 5.5) { w.set(x, y - 1, z, WATER); w.set(x, y, z, AIR); w.set(x, y - 2, z, pool); } else if (rr < 0.55) { if (pr < 0.8) w.fill(x, y + 1, y + 4, z, li); else if (pr < 3.4) { int u = (int) Math.sqrt(12 - pr * pr); w.fill(x, y + 6 - u, y + 5 + u, z, m("dusk_leaves")); } } else if (rr < 0.75) { if (pr < 4.2) w.set(x, y, z, li); if (pr < 1) w.set(x, y + 1, z, m("cloud_pillow")); if (p == 3 && q > 3 && q < 12) w.set(x, y + 1, z, half(Blocks.PURPUR_SLAB, false)); } if (Math.min(p, 16 - p) == 1 && k < 0.02) w.fill(x, y + 1, y + 6, z, m("blue_silk")); } if (px == 2 && pz == 2 && p == 13 && q > 2 && q < 13) { int s = q - 3; w.fill(x, y + 1, y + s, z, pk); w.set(x, y + 1 + s, z, step(Blocks.PURPUR_STAIRS, S, false)); w.fill(x, y + 2 + s, y + 12, z, AIR); } return; }
                } else if (t < 0.88) {      // 金字塔，頂端有一張床
                    int H = 38 - d; if (H > 0) { w.fill(x, y, y + H, z, H > 36 ? pk : d % 2 == 0 ? li : m("cloud_pillow")); w.set(x, y + H, z, li); if (Math.max(Math.abs(a), Math.abs(b)) < 3 && H >= 36) { w.fill(x, y + 36, y + 40, z, AIR); w.set(x, y + 35, z, li); if (a == 0 && Math.abs(b) < 1) w.set(x, y + 36, z, m("cloud_pillow")); if (Math.abs(a) == 1 && b == 0) w.set(x, y + 36, z, m("cloud_pillow")); if (b == -1 && Math.abs(a) < 2) w.fill(x, y + 36, y + 37, z, v(Blocks.PURPUR_BLOCK)); } return; }
                } else { if (Math.abs(a) < 30 && Math.abs(b) < 5) { int s = a + 30; w.fill(x, y + 1, y + 1 + (int) (Math.sin(s / 60.0 * Math.PI) * 24), z, s % 4 < 2 ? pk : or); int in = round(a, 22, -2); if (in > 0) w.fill(x, y + 1, y + in, z, AIR); return; } }
            }
            if (nn(seed, x, z, 24, 7498) > 0.55 && k < 0.45) w.set(x, g + 1, z, m("dusk_plant")); else if (k > 0.9997) { w.fill(x, g + 1, g + 6, z, li); w.fill(x, g + 7, g + 9, z, m("dusk_leaves")); }
        }
    }

    /** 天殺的大壩：西邊是沒有盡頭的湖，中間是裂開的大壩，東邊是塑膠樹的森林，再過去就是藍色通道。 */
    static final class L595 extends Kit4 {
        static final int P = 1500, CR = F + 86, LAKE = CR - 6, LOW = F + 10;
        L595() { super("level_595"); }
        static int wood(long s, int x, int z) { return LOW + (int) (nn(s, x, z, 70, 7501) * 14); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 608, CR + 1, z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P); double k = u(seed, x, z, 7502); BlockState c = m("dam_concrete");
            if (a < 600) {      // 湖
                double is = nn(seed, x, z, 64, 7503); int g = is > 0.7 && a > 40 && a < 560 ? LAKE - 12 + (int) ((is - 0.7) * 170) : 20 + (int) (is * 30); g = Math.min(g, LAKE + 7); if (a < 12) g = 250; w.fill(x, 1, g - 1, z, STONE); w.set(x, g, z, g > LAKE ? GRASS : MUD); if (g < LAKE) w.fill(x, g + 1, LAKE, z, WATER); if (g > LAKE) { if (k < 0.0025) w.set(x, g + 1, z, m("shopping_cart")); else if (k < 0.0045) w.fill(x, g + 1, g + 2, z, m("faint_mirror")); else if (k < 0.02) w.fill(x, g + 1, g + 5, z, v(Blocks.SPRUCE_LOG)); else if (k < 0.2) w.set(x, g + 1, z, v(Blocks.SHORT_GRASS)); } else if (k < 0.0006) w.set(x, LAKE + 1, z, m("super_bag")); return;
            }
            if (a < 640) {      // 大壩
                int e = a - 600, o = fm(z, 34), face = LOW + 4; w.fill(x, 1, CR, z, c); if (e < 17) { w.set(x, CR, z, e > 1 && e < 14 ? m("asphalt") : c); if (e == 0 || e == 16) { w.set(x, CR + 1, z, fm(z, 26) == 13 ? m("electric_box") : v(Blocks.IRON_BARS)); if (e == 16 && fm(z, 13) == 6) { w.set(x, CR + 1, z, IRON); w.fill(x, CR + 2, CR + 5, z, v(Blocks.IRON_BARS)); w.set(x, CR + 6, z, SEA); } } if (e == 8 && fm(z, 9) < 4) w.set(x, CR, z, v(Blocks.YELLOW_CONCRETE)); if (nn(seed, x, z, 9, 7504) > 0.78 && e > 1 && e < 14) w.set(x, CR, z, v(Blocks.GRAVEL)); }
                int slope = CR - Math.max(0, e - 17) * 3; if (e >= 17) w.fill(x, slope + 1, CR, z, AIR); int arch = round(o - 17, 13, 40); if (e >= 17 && arch > 0) { int back = 17 + 5; w.fill(x, face, Math.min(face + arch, CR - 9), z, e > back ? AIR : e == back ? m("dam_glow") : c); w.fill(x, face - 1, face - 1, z, c); if (e == back && Math.abs(o - 17) < 2 && fm(fd(z, 34), 3) == 0) { w.fill(x, face, face + 3, z, c); if (o == 17) exit(w, x, face, z, "metal"); } }
                if (e == 17 && fm(z, 102) == 0) w.fill(x, LOW, CR, z, c); if (e == 18 && fm(z, 102) == 0) w.fill(x, wood(seed, x, z) - 6, CR + 1, z, ladder(EAST)); if (e == 17 && fm(z, 102) == 0) w.set(x, CR + 1, z, AIR); if (e == 16 && fm(z, 102) == 0) w.fill(x, CR + 1, CR + 6, z, AIR); return;
            }
            if (a < 1130) {      // 森林
                int g = a < 700 ? LOW + 3 : wood(seed, x, z); terr(w, x, z, g, k < 0.4 ? v(Blocks.PODZOL) : GRASS, DIRT); if (a < 700) { camp(w, x, z, a - 640, g, k, seed); return; } double p1 = Math.abs(fm(z, 620) - 310 - 24 * Math.sin(a / 40.0)); if (p1 < 2.4) { w.set(x, g, z, v(Blocks.MUD)); return; }
                int px = fm(a - 700, 210) - 100, pz = fm(z, 240) - 120; if (Math.abs(px) < 6 && Math.abs(pz) < 5) { boolean e = Math.abs(px) == 5 || Math.abs(pz) == 4; w.fill(x, g + 1, g + 6, z, e ? m("industrial_panel") : AIR); w.set(x, g + 7, z, m("industrial_panel")); if (pz == 4 && px == 0) exit(w, x, g + 1, z, "rusty"); if (pz == 4 && Math.abs(px) == 1) w.fill(x, g + 1, g + 3, z, v(Blocks.IRON_BLOCK)); if (pz == 4 && px == 0) w.set(x, g + 4, z, m("work_lamp")); return; }
                Outdoor2.Ground gg = (s, t) -> { int q = fm(s, P); return q < 704 || q > 1126 || Math.abs(fm(t, 620) - 310 - 24 * Math.sin(q / 40.0)) < 4 || Math.abs(fm(q - 700, 210) - 100) < 9 && Math.abs(fm(t, 240) - 120) < 8 ? -60 : wood(seed, s, t); }; if (Outdoor2.tree(w, x, z, g, 8, 20, 0.85, Blocks.SPRUCE_LOG, leaf(Blocks.SPRUCE_LEAVES), seed, 7505, gg)) { w.set(x, g + 1, z, m("fake_stump")); return; } if (k < 0.2) w.set(x, g + 1, z, v(Blocks.FERN)); else if (k > 0.999) w.set(x, g + 1, z, m("fake_stump")); return;
            }
            // 藍色通道：一片藍，偶爾有別的層級的碎塊漂過來
            int g = a < 1134 ? LOW + 2 - (a - 1130) * 2 : 0; if (g > 0) { w.fill(x, 1, g, z, STONE); } double n = nn(seed, x, z, 40, 7506); w.set(x, 1, z, v(Blocks.LIGHT_BLUE_CONCRETE)); if (a > 1160 && n > 0.72) { int cy = 40 + ri(seed, fd(x, 90), fd(z, 90), 7507, 60), t = (int) ((n - 0.72) * 70); w.fill(x, cy - t, cy, z, fm(fd(x, 90) + fd(z, 90), 3) == 0 ? m("yellow_wallpaper") : c); } if (a > P - 12) w.fill(x, 1, 250, z, v(Blocks.LIGHT_BLUE_CONCRETE)); else if (a == 1138 || a == 1300) w.fill(x, 2, CR + 30, z, k < 0.97 ? AIR : m("blue_channel"));
        }

        /** 翻修一新：大壩腳下的營地。 */
        private void camp(Writer w, int x, int z, int e, int g, double k, long seed) {
            int b = fm(z, 90), i = fd(z, 90); w.set(x, g, z, k < 0.5 ? COARSE : GRAVEL); if (e == 30 && fm(b, 30) == 15) { w.fill(x, g + 1, g + 5, z, IRON); w.set(x, g + 6, z, SEA); return; } int p = e - 36, q = b - 5; if (p >= 0 && p < 7 && q >= 0 && q < 14) { boolean o = p == 0 || p == 6 || q == 0 || q == 13; w.fill(x, g + 1, g + 5, z, o ? m("container_" + new String[]{"blue", "red", "yellow"}[fm(i, 3)]) : AIR); if (o && p == 0 && (q == 6 || q == 7)) w.fill(x, g + 1, g + 2, z, AIR); if (o && p == 0 && q > 8 && q < 12) w.fill(x, g + 2, g + 3, z, PANE); if (p == 3 && q == 7) w.set(x, g + 4, z, LAMP); if (p == 5 && q == 3) w.set(x, g + 1, z, m("table_wood")); if (p == 4 && q == 3) w.set(x, g + 1, z, seat("seat_black", EAST)); if (!o && p == 5 && q == 11) w.set(x, g + 1, z, m("old_mattress")); return; }
            int tq = fm(b - 26, 11), tp = e - 40; if (b > 26 && b < 60 && tp >= 0 && tp < 8 && tq < 7) { int h = Math.min(tq, 6 - tq); w.set(x, g + 1 + h, z, m("tent_cloth")); if (h == 3) w.set(x, g + 4, z, m("tent_cloth")); if (tq == 3 && tp == 5) w.set(x, g + 1, z, m("old_mattress")); return; } if (b > 64 && e > 34 && e < 54) { double r = u(seed, fd(x, 4), fd(z, 4), 7508); if (r < 0.5 && fm(x, 4) > 0 && fm(z, 4) > 0) w.fill(x, g + 1, g + 1 + (int) (r * 7), z, r < 0.15 ? v(Blocks.STONE_BRICKS) : r < 0.3 ? v(Blocks.LIGHT_GRAY_CONCRETE_POWDER) : m("pallet_boxes")); if (e == 50 && b == 80) w.chest(x, g + 1, z, WEST, h(seed, x, z, 7509)); }
        }
    }

    /** 萬花筒的地獄：全是玻璃的洞穴，光一直在換位置，地板隨時會破。 */
    static final class L598 extends Kit4 {
        static final int TOP = 150; static final Block[] GL = {Blocks.GLASS, Blocks.WHITE_STAINED_GLASS, Blocks.LIGHT_BLUE_STAINED_GLASS, Blocks.PINK_STAINED_GLASS, Blocks.LIME_STAINED_GLASS, Blocks.YELLOW_STAINED_GLASS, Blocks.PURPLE_STAINED_GLASS};
        L598() { super("level_598"); }
        static int g(long s, int x, int z) { return F + 10 + (int) (nn(s, x, z, 64, 7511) * 34); }
        static int roof(long s, int x, int z) { return g(s, x, z) + 9 + (int) (nn(s, x, z, 80, 7512) * 52); }
        static boolean solid(long s, int x, int z) { return cave(s, x, z, 90, 7513) > 1.6; }
        static boolean brittle(long s, int x, int z) { return nn(s, x, z, 11, 7514) > 0.7; }
        @Override public BlockPos spawn(int x, int z, long seed) { for (int i = 0; i < 80; i++) if (!brittle(seed, x + i * 3, z) && nn(seed, x + i * 3, z, 40, 7515) < 0.62 && nn(seed, x + i * 3, z, 30, 7516) > 0.36) return at(x + i * 3, g(seed, x + i * 3, z) + 1, z); return at(x, g(seed, x, z) + 1, z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int g = g(seed, x, z), r = roof(seed, x, z); double k = u(seed, x, z, 7517), wl = nn(seed, x, z, 40, 7515); BlockState cg = m("cave_glass"), tint = v(GL[ri(seed, fd(x, 7), fd(z, 7), 7518, GL.length)]); w.fill(x, 1, TOP, z, cg); w.fill(x, TOP + 1, TOP + 2, z, WHITE); boolean wall = wl > 0.68; if (wall) { w.fill(x, g + 1, r, z, k < 0.5 ? cg : tint); if (wl < 0.70 && k < 0.08) w.fill(x, g + 3, g + 5, z, m("false_light")); return; }
            w.fill(x, g + 1, r, z, AIR); boolean pond = nn(seed, x, z, 30, 7516) < 0.27; if (pond) { w.fill(x, g - 2, g, z, WATER); w.set(x, g - 3, z, SEA); return; }
            if (brittle(seed, x, z)) { w.fill(x, g - 11, g - 1, z, AIR); w.set(x, g, z, v(Blocks.GLASS)); if (k < 0.6) w.set(x, g, z, v(Blocks.LIGHT_BLUE_STAINED_GLASS)); w.set(x, g - 12, z, cg); if (k < 0.7) w.set(x, g - 11, z, m("glass_spike")); return; }      // 薄冰一樣的玻璃，底下是地刺
            w.set(x, g, z, k < 0.3 ? tint : cg); if (k > 0.94) w.set(x, g + 1, z, m("glass_spike"));
            // 斜斜的巨大玻璃柱
            for (int n = 0; n < 2; n++) { int c = 29 + n * 11, i = fd(x, c), j = fd(z, c); for (int di = -1; di <= 1; di++) for (int dj = -1; dj <= 1; dj++) { if (u(seed, i + di, j + dj, 7519 + n) > 0.62) continue; double cx = (i + di) * c + ri(seed, i + di, j + dj, 7521, c), cz = (j + dj) * c + ri(seed, i + di, j + dj, 7522, c), lx = (u(seed, i + di, j + dj, 7523) - 0.5) * 1.5, lz = (u(seed, i + di, j + dj, 7524) - 0.5) * 1.5, R = 1.3 + u(seed, i + di, j + dj, 7525) * 1.9; if (Math.abs(x - cx) > 32 || Math.abs(z - cz) > 32) continue; for (int y = g + 1; y <= r; y++) { double t = y - F - 26; if (Math.max(Math.abs(x - cx - lx * t), Math.abs(z - cz - lz * t)) < R) w.set(x, y, z, u(seed, i + di, j + dj, 7526) < 0.6 ? cg : v(GL[ri(seed, i + di, j + dj, 7527, GL.length)])); } } }
            int ci = fd(x, 53), cj = fd(z, 53), a = fm(x, 53) - 26, b = fm(z, 53) - 26; double t = u(seed, ci, cj, 7528), d = Math.hypot(a, b); if (fm(x, 13) == 6 && fm(z, 13) == 6 && k < 0.5) { int y = g + 5 + (int) (k * 2 * Math.max(1, r - g - 8)); if (y < r) w.set(x, y, z, m("false_light")); }
            if (t < 0.5 && d < 9) {
                int gc = g(seed, x - a, z - b); if (t < 0.07) { if (Math.abs(a) < 5 && Math.abs(b) < 4) { boolean e = Math.abs(a) == 4 || Math.abs(b) == 3; w.fill(x, gc + 1, gc + 5, z, e ? m("red_bulb") : AIR); w.set(x, gc + 6, z, m("red_bulb")); if (b == 3 && a == 0) exit(w, x, gc + 1, z, "rusty"); } }      // 閃著紅光的建築 → 11.3
                else if (t < 0.14) { if (Math.abs(a) < 2 && Math.abs(b) < 7) { w.fill(x, gc + 1, gc + 4, z, Math.abs(b) == 6 ? m("bus_side") : AIR); if (Math.abs(a) == 1 && Math.abs(b) < 6) w.set(x, gc + 2, z, seat("seat_blue", S)); w.set(x, gc + 1, z, m("bus_side")); } else if (Math.abs(a) == 2 && Math.abs(b) < 7) { w.fill(x, gc + 1, gc + 4, z, m("bus_side")); if (b == 0) w.fill(x, gc + 2, gc + 3, z, AIR); } if (Math.abs(a) < 3 && Math.abs(b) < 7) w.set(x, gc + 5, z, m("bus_side")); }
                else if (t < 0.2) { if (Math.abs(a) < 4 && Math.abs(b) < 9) { int hull = Math.abs(a) - 3 + Math.max(0, Math.abs(b) - 4) / 2; w.set(x, gc + Math.max(1, hull + 2), z, m("ship_hull")); if (hull >= 0) w.fill(x, gc + 1, gc + 5, z, k < 0.8 ? m("ship_hull") : AIR); if (a == 0 && b == 0) w.fill(x, gc + 1, gc + 1, z, m("ship_hatch")); } }      // 廢棄船骸
                else if (t < 0.26) { if (d < 5) w.set(x, g, z, m("gallium")); } else if (t < 0.36) { if (d < 6 - fm(a * 3 + b * 5, 4)) w.fill(x, g + 1, g + 2 + fm(a * 7 + b * 11, 6), z, m(t < 0.31 ? "turquoise_crystal" : "amethyst_crystal")); } else if (t < 0.42) { if (d < 4) w.fill(x, g + 1, g + 6 - (int) d, z, v(Blocks.BLUE_STAINED_GLASS)); } else if (t < 0.47) { if (b == 0 && Math.abs(a) < 2) w.fill(x, g + 1, g + 3, z, m("maze_mirror")); } else if (d < 1) w.chest(x, g + 1, z, S, h(seed, x, z, 7529));
            }
        }
    }

    /** 群星：不發熱的星團。小行星一顆一顆慢慢往正中央的藍色超巨星 Nadir 掉。 */
    static final class L599 extends Kit4 {
        static final int P = 700, CY = 120;
        L599() { super("level_599"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 350 + 130, CY + 1, fd(z, P) * P + 350); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 350, b = fm(z, P) - 350; double r = Math.hypot(a, b); ball(w, x, z, r, 74, CY, m("star_blue")); if (r < 90) return;
            if (Math.hypot(a - 130, b) < 13) { double d = Math.hypot(a - 130, b); w.fill(x, CY - (int) ((13 - d) * 1.2) - 1, CY, z, m("asteroid")); if (a == 126 && b == 0) w.set(x, CY + 1, z, seat("launch_seat", WEST)); if (a == 133 && b == 5) w.chest(x, CY + 1, z, WEST, h(seed, x, z, 7531)); }
            for (int di = -1; di <= 1; di++) for (int dj = -1; dj <= 1; dj++) { int i = fd(x, 44) + di, j = fd(z, 44) + dj; double t = u(seed, i, j, 7532); if (t > 0.72) continue; int cx = i * 44 + ri(seed, i, j, 7533, 44), cz = j * 44 + ri(seed, i, j, 7534, 44); double cr = Math.hypot(fm(cx, P) - 350, fm(cz, P) - 350); if (cr < 100) continue; double d = Math.hypot(x - cx, z - cz); boolean star = t < 0.24; int y = star ? 24 + ri(seed, i, j, 7535, 200) : CY - 14 + ri(seed, i, j, 7535, 26); double R = star ? 4 + u(seed, i, j, 7536) * 8 : 5 + u(seed, i, j, 7536) * 8; if (star && Math.abs(y - CY) < 26) y = y < CY ? y - 26 : y + 26; y = Math.max(16, Math.min(238, y)); if (d < R) { if (star) ball(w, x, z, d, R, y, m(t < 0.15 ? "star_red" : t < 0.2 ? "star_gold" : "star_blue")); else { double n = nn(seed, x, z, 5, 7537); w.fill(x, y - (int) ((R - d) * 1.1) - 1, y + (int) (n * 3), z, n > 0.6 ? v(Blocks.TUFF) : m("asteroid")); if (u(seed, x, z, 7538) < 0.004) w.chest(x, y + (int) (n * 3) + 1, z, S, h(seed, x, z, 7539)); } } }
            // 小行星之間的碎石帶，跳得過去
            double an = Math.atan2(b, a), band = Math.abs(r - 130 - 14 * Math.sin(an * 5)), b2 = Math.abs(r - 230 - 18 * Math.sin(an * 4)), sp = Math.abs(Math.IEEEremainder(an - r / 90, 2 * Math.PI)) * r; if ((band < 4 || b2 < 4 || sp < 4 && r > 125 && r < 340) && u(seed, fd(x, 4), fd(z, 4), 7540) < 0.62) { int y = CY - 2 + (int) (nn(seed, x, z, 30, 7541) * 4); if (fm(x, 4) != 3 && fm(z, 4) != 3) w.fill(x, y - 1, y, z, m("asteroid")); }
        }
    }

    /** 場景 -01.1：空無一物的大城市，和繞著山走的公路。車子自己在開。 */
    static final class L600 extends Kit4 {
        static final int P = 1300, T = 520, C = 58, W = 14, Y = F + 14;
        L600() { super("level_600"); }
        static double town(int x, int z) { return Math.max(Math.abs(fm(x, P) - 650), Math.abs(fm(z, P) - 650)) - T / 2.0; }
        static double road(int x, int z) { int b = fm(z, P) - 650, a = fm(x, P) - 650; double p = 60 * Math.sin(a / 70.0) * Math.min(1, Math.max(0, town(x, z) / 60)), q = 60 * Math.sin(b / 80.0) * Math.min(1, Math.max(0, town(x, z) / 60)); return Math.min(Math.abs(b - p), Math.abs(a - q)); }
        static int g(long s, int x, int z) { double t = town(x, z); if (t <= 0) return Y; double f = Math.min(1, t / 110), m = Math.pow(nn(s, x, z, 150, 7551), 1.6) * 118 * f, rd = road(x, z), v = nn(s, x, z, 190, 7552) * 24 * f; double k = Math.min(1, Math.max(0, (rd - 7) / 46)); return Y + (int) (v + (Math.max(m, v) - v) * k); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 650 - T / 2 - 60, sz = fd(z, P) * P + 650; for (int i = 0; i < 90; i++) if (road(sx, sz + i) < 2) return at(sx, g(seed, sx, sz + i) + 1, sz + i); return at(sx, g(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int g = g(seed, x, z); double t = town(x, z), k = u(seed, x, z, 7553), rd = road(x, z);
            if (t > 0) { boolean snow = g > Y + 88; terr(w, x, z, g, snow ? v(Blocks.SNOW_BLOCK) : g > Y + 66 ? STONE : GRASS, g > Y + 66 ? STONE : DIRT); if (rd < 6) { w.set(x, g, z, rd > 5 ? GRAVEL : rd > 4 ? WHITE : rd < 0.6 && fm(x + z, 8) < 4 ? v(Blocks.YELLOW_CONCRETE) : m("asphalt")); if (rd > 4.8 && rd < 5.6 && fm(x + z, 60) == 0) { w.fill(x, g + 1, g + 2, z, IRON); w.set(x, g + 3, z, WHITE); } return; } double riv = Math.abs(nn(seed, x, z, 200, 7554) - 0.5); if (riv < 0.012 && rd > 14 && t > 30) { w.fill(x, g - 2, g, z, AIR); w.set(x, g - 1, z, WATER); w.set(x, g - 2, z, GRAVEL); return; }
                Outdoor2.Ground gg = (s, u) -> { int y = g(seed, s, u); return town(s, u) < 12 || road(s, u) < 9 || y > Y + 62 || Math.abs(nn(seed, s, u, 200, 7554) - 0.5) < 0.02 ? -60 : y; }; if (Outdoor2.tree(w, x, z, g, 8, 17, 0.8, Blocks.SPRUCE_LOG, leaf(Blocks.SPRUCE_LEAVES), seed, 7555, gg)) return; if (k < 0.2 && !snow) w.set(x, g + 1, z, v(Blocks.SHORT_GRASS)); int ca = fm(x, 230), cb = fm(z, 230); if (ca > 100 && ca < 108 && cb > 100 && cb < 107 && u(seed, fd(x, 230), fd(z, 230), 7556) < 0.4 && rd > 12) { int h = Math.min(ca - 101, 107 - ca); w.fill(x, g + 1, g + 5, z, AIR); w.set(x, g + 1 + Math.max(0, h), z, m("tent_cloth")); } return; }
            // 城市
            w.fill(x, 1, Y - 1, z, STONE); int a = fm(fm(x, P) - 650 + W / 2, C), b = fm(fm(z, P) - 650 + W / 2, C), i = fd(fm(x, P) - 650 + W / 2, C), j = fd(fm(z, P) - 650 + W / 2, C); long s = seed + fd(x, P) * 71L + fd(z, P) * 13L; boolean ra = a < W, rb = b < W;
            if (ra || rb) { int o = ra ? a : b; boolean walk = !(ra && rb) && (o < 2 || o > W - 3); w.set(x, Y, z, walk ? m("sidewalk") : !(ra && rb) && o == W / 2 && fm(x + z, 8) < 4 ? v(Blocks.YELLOW_CONCRETE) : m("asphalt")); if (walk && fm(x + z, 24) == 0) { w.fill(x, Y + 1, Y + 5, z, v(Blocks.IRON_BARS)); w.set(x, Y + 6, z, m("star_lamp")); } if (ra && !rb && u(s, i, j, 7557) < 0.8) car(w, x, Y + 1, z, a - 3, b - 20, m("driverless_car"), true, false, seed); if (rb && !ra && u(s, i, j, 7558) < 0.6) car(w, x, Y + 1, z, b - 9, a - 30, v(PAINT[ri(s, i, j, 7559, PAINT.length)]), true, false, seed); return; }
            int p = a - W, q = b - W, S0 = C - W; double r = u(s, i, j, 7560); w.set(x, Y, z, m("sidewalk"));
            if (r < 0.14) { w.set(x, Y, z, GRASS); double d = Math.hypot(p - 22, q - 22); if (d > 8 && d < 12) w.set(x, Y + 1, z, v(k < 0.6 ? Blocks.RED_TULIP : k < 0.8 ? Blocks.WHITE_TULIP : Blocks.POPPY)); if (Math.abs(p - q) < 2) w.set(x, Y, z, GRAVEL); if (d < 3) { w.fill(x, Y + 1, Y + (d < 1 ? 6 : 1), z, QUARTZ); } if (d > 14 && fm(p, 9) == 4 && fm(q, 9) == 4) { w.fill(x, Y + 1, Y + 6, z, v(Blocks.OAK_LOG)); } if (d > 14 && Math.hypot(fm(p, 9) - 4, fm(q, 9) - 4) < 3.2) w.fill(x, Y + 6, Y + 9, z, leaf(Blocks.OAK_LEAVES)); return; }      // 花圃廣場
            int big = r < 0.24 ? 1 : 0; int H = big == 1 ? 26 : 8 + (int) (r * r * 32); BlockState[] pal = {v(Blocks.SMOOTH_SANDSTONE), WHITE, v(Blocks.BRICKS), v(Blocks.LIGHT_GRAY_CONCRETE), v(Blocks.WHITE_TERRACOTTA)}; BlockState wall = pal[ri(s, i, j, 7561, 5)]; int fl = Math.min(38, H); int pp = p - 2, qq = q - 2, w0 = S0 - 4; if (pp < 0 || qq < 0 || pp >= w0 || qq >= w0) return; tower(w, x, z, pp, qq, w0, w0, Y, fl, 5, wall, v(Blocks.SMOOTH_STONE), v(Blocks.GRAY_STAINED_GLASS)); boolean in = pp > 0 && qq > 0 && pp < w0 - 1 && qq < w0 - 1; if (qq == w0 - 1 && Math.abs(pp - w0 / 2) < 2) w.fill(x, Y + 1, Y + 3, z, AIR); if (qq == w0 - 1 && Math.abs(pp - w0 / 2) == 3 && r > 0.8) w.set(x, Y + 3, z, m("noneuclid_sign"));
            if (in && pp == 4 && qq == 4) w.fill(x, Y + 1, Y + fl * 5, z, ladder(EAST)); if (in && pp == 3 && qq == 4) w.fill(x, Y + 1, Y + fl * 5, z, wall); if (in && fm(pp, 12) == 6 && fm(qq, 12) == 6 && fl < 20) for (int f = 0; f < fl; f++) w.set(x, Y + f * 5 + 4, z, fm(f + pp, 3) == 0 ? m("dim_bulb") : AIR); if (big == 1 && qq == w0 - 1 && pp > 4 && pp < w0 - 5) w.fill(x, Y + 5, Y + 6, z, v(Blocks.RED_CONCRETE)); if (pp == w0 / 2 && qq == 1 && u(s, i, j, 7562) < 0.12) exit(w, x, Y + 1, z, "glass"); if (in && pp == 20 && qq == 6 && u(s, i, j, 7563) < 0.05) w.chest(x, Y + 1, z, S, h(seed, x, z, 7564));
        }
    }

    private FiveHundreds3() {}
}
