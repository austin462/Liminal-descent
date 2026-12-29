package dev.backrooms.gen;

import static dev.backrooms.gen.G.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** Level 415–444。 */
final class FourHundreds2 {
    /** 夜的步道：藍白色的路燈一盞接一盞。長椅全在同一個高度，所以下坡時懸空、上坡時被埋起來。 */
    static final class L415 extends Kit4 {
        static final int PX = 420, BENCH = F + 14;
        L415() { super("level_415"); }
        static double mid(long s, int z, int lane) { return Math.sin(z / 71.0 + lane) * 34 + Math.sin(z / 173.0 + lane * 2) * 52; }
        static int ground(long s, int x, int z) { return F + 6 + (int) (nn(s, x, z, 110, 6301) * 16); }
        /** 離最近的主步道多遠；正 = 東側。 */
        static double off(long s, int x, int z) { int l = fd(x, PX); return fm(x, PX) - PX / 2.0 - mid(s, z, l); }
        static boolean lake(long s, int x, int z) { double o = off(s, x, z); return n(s, fd(x, PX) * 900, z, 130, 6302) > 0.66 && o > 9 && o < 74 + 14 * Math.sin(z / 23.0); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = (int) (fd(x, PX) * PX + PX / 2.0 + mid(seed, z, fd(x, PX))); return at(sx, road(seed, sx, z) + 1, z); }
        static int road(long s, int x, int z) { int c = (int) (fd(x, PX) * PX + PX / 2.0 + mid(s, z, fd(x, PX))); return ground(s, c, z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            double o = off(seed, x, z), d = Math.abs(o); int rg = road(seed, x, z), g0 = ground(seed, x, z); double t = Math.min(1, Math.max(0, d - 9) / 16); int g = (int) Math.round(rg + (g0 - rg) * t); double half = 2.6 + n(seed, 0, z, 60, 6303) * 2.2;
            if (lake(seed, x, z)) {                                                      // 湖：湖裡冒出來的路燈，湖面上懸空的長椅
                int W = rg - 1; w.set(x, 0, z, BEDROCK); w.fill(x, 1, W - 7, z, STONE); w.set(x, W - 7, z, MUD); w.fill(x, W - 6, W, z, WATER); if (fm(x, 23) == 5 && fm(z, 31) == 9 && u(seed, x, z, 6304) < 0.6) { w.fill(x, W - 6, W + 6, z, v(Blocks.POLISHED_BLACKSTONE_WALL)); w.set(x, W + 7, z, m("blue_street_lamp")); } if (fm(x, 29) < 3 && fm(z, 37) == 4) w.set(x, W + 5, z, step(Blocks.DARK_OAK_STAIRS, N, false)); if (fm(x, 19) == 3 && fm(z, 27) == 14) { w.fill(x, W - 6, W + 9, z, v(Blocks.DARK_OAK_LOG)); } return;
            }
            // 岔路：每 340 格往東分出一條，走到底是別人的腳印
            int fz = fm(z, 340) - 60, fork = fd(z, 340); boolean side = Math.abs(fz + (int) (Math.sin(x / 19.0) * 6)) < 2 && o > 0 && o < 150 && u(seed, fork, fd(x, PX), 6305) < 0.7; boolean path = d < half || side; if (side && !(d < half)) g = g0; terr(w, x, z, g, path ? o > 142 ? m("safe_fork") : u(seed, x, z, 6306) < 0.06 ? v(Blocks.GRAY_CONCRETE) : m("asphalt") : d < half + 1 ? v(Blocks.PODZOL) : nn(seed, x, z, 9, 6307) > 0.6 ? v(Blocks.PODZOL) : nn(seed, x, z, 9, 6307) > 0.42 ? v(Blocks.COARSE_DIRT) : GRASS, DIRT);
            if (side && fm(x, 21) == 4 && fz == 0) w.set(x, g, z, m("asphalt")); if (path) return; int e = (int) Math.round(o - Math.signum(o) * (half + 2)); boolean east = o > 0;
            if (e == 0 && fm(z, 26) == (east ? 0 : 13)) { w.fill(x, g + 1, g + 7, z, v(Blocks.POLISHED_BLACKSTONE_WALL)); w.set(x, g + 8, z, m("blue_street_lamp")); return; }
            if (e == 0 && fm(z, 52) == (east ? 20 : 45) && u(seed, z, east ? 1 : 0, 6308) < 0.3) { if (u(seed, z, 7, 6309) < 0.5) w.fill(x, g + 1, g + 2, z, m("vending_machine_old")); else w.chest(x, g + 1, z, east ? WEST : EAST, h(seed, x, z, 6310)); return; }
            if (e == 0 && fm(z, 20) >= 8 && fm(z, 20) <= 10) { if (BENCH > g) { w.set(x, BENCH, z, step(Blocks.DARK_OAK_STAIRS, east ? EAST : WEST, false)); if (fm(z, 20) == 11) w.set(x, g + 1, z, m("left_luggage")); } else w.set(x, BENCH, z, v(Blocks.DARK_OAK_PLANKS)); } if (e == 0 && fm(z, 20) == 12 && u(seed, z, east ? 3 : 2, 6311) < 0.35) w.set(x, g + 1, z, m("left_luggage"));
            if (d < 9) return; Outdoor2.Ground gg = (s, q) -> { double k = Math.abs(off(seed, s, q)); if (k < 9 || lake(seed, s, q) || Math.abs(fm(q, 340) - 60) < 11 && off(seed, s, q) > 0 && off(seed, s, q) < 156) return -60; int r2 = road(seed, s, q), g2 = ground(seed, s, q); return (int) Math.round(r2 + (g2 - r2) * Math.min(1, (k - 9) / 16)); };
            if (Outdoor2.tree(w, x, z, g, 6, 19, 0.85, Blocks.DARK_OAK_LOG, AIR, seed, 6312, gg)) return; int bx = fd(x, 6), bz = fd(z, 6); if (u(seed, bx, bz, 6312) < 0.85) { int tx = bx * 6 + 1 + ri(seed, bx, bz, 6313, 4), tz = bz * 6 + 1 + ri(seed, bx, bz, 6314, 4), dx = x - tx, dz = z - tz, y = gg.y(tx, tz); if (y > 0 && (Math.abs(dx) == Math.abs(dz) || dx == 0 || dz == 0) && Math.max(Math.abs(dx), Math.abs(dz)) < 4) w.set(x, y + 9 + ri(seed, dx + bx * 7, dz + bz * 7, 6315, 6) + Math.max(Math.abs(dx), Math.abs(dz)), z, v(Blocks.DARK_OAK_FENCE)); }          // 沒有葉子的枝椏
        }
    }

    /** 冰湖：山圍起來的一百平方公里。只有木屋裡活得下去。 */
    static final class L420 extends Kit4 {
        static final int P = 1000;
        L420() { super("level_420"); }
        static double r(long s, int x, int z) { return Math.hypot(fm(x, P) - 500, fm(z, P) - 500) + (nn(s, x, z, 90, 6321) - 0.5) * 70; }
        static int ground(long s, int x, int z) { double d = r(s, x, z); if (d < 210) return F + 4; double hill = F + 4 + Math.min(1, (d - 210) / 40) * (3 + nn(s, x, z, 44, 6322) * 10); if (d > 330) hill += Math.pow(Math.min(1, (d - 330) / 120), 1.3) * (60 + 64 * Math.pow(1 - Math.abs(nn(s, x, z, 74, 6323) - 0.5) * 2, 2)); return (int) Math.min(238, hill); }
        static int[] cabin(long s, int cx, int cz) { int x = cx * 74 + 37, z = cz * 74 + 37; double d = r(s, x, z); return d > 236 && d < 330 ? new int[]{x, z} : null; }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 500, sz = fd(z, P) * P + 500 + 232; return at(sx, ground(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            double d = r(seed, x, z); int g = ground(seed, x, z);
            if (d < 210) { int dep = (int) Math.min(24, (210 - d) * 0.35) + 2; w.set(x, 0, z, BEDROCK); w.fill(x, 1, g - dep, z, STONE); w.fill(x, g - dep + 1, g - 2, z, WATER); double k = nn(seed, x, z, 9, 6324); w.set(x, g - 1, z, v(Blocks.PACKED_ICE)); w.set(x, g, z, k > 0.6 ? v(Blocks.SNOW_BLOCK) : k < 0.36 ? v(Blocks.BLUE_ICE) : v(Blocks.PACKED_ICE)); if (d > 196 && u(seed, x, z, 6325) < 0.2) w.fill(x, g + 1, g + 1 + ri(seed, x, z, 6326, 2), z, v(Blocks.PACKED_ICE)); if (nn(seed, x, z, 70, 6327) > 0.76) w.set(x, g, z, m("vast_shadow")); return; }
            boolean peak = d > 330; double cr = Math.abs(nn(seed, x, z, 36, 6328) - 0.5); terr(w, x, z, g, peak && nn(seed, x, z, 12, 6329) < 0.4 ? STONE : v(Blocks.SNOW_BLOCK), peak ? STONE : v(Blocks.SNOW_BLOCK));
            if (peak && cr < 0.014) { w.fill(x, Math.max(F, g - 34), g, z, AIR); w.set(x, Math.max(F, g - 34), z, u(seed, x, z, 6330) < 0.3 ? v(Blocks.POINTED_DRIPSTONE) : v(Blocks.BLUE_ICE)); return; }       // 冰隙
            if (d > 330 && d < 420) { int cy = F + 14 + (int) (n(seed, x, z, 50, 6331) * 12); double tun = Math.abs(nn(seed, x, z, 30, 6332) - 0.5); if (tun < 0.035) { int hh = (int) (6 - tun * 100); w.fill(x, cy, cy + hh, z, AIR); w.set(x, cy - 1, z, v(Blocks.PACKED_ICE)); if (d > 392 && u(seed, fd(x, 30), fd(z, 30), 6333) < 0.3) { w.set(x, cy - 1, z, m("gallium")); if (tun < 0.012) w.fill(x, cy, cy + 1, z, m("gallium_cave")); } else if (u(seed, x, z, 6334) < 0.02) w.set(x, cy + hh, z, glow(5)); } }
            if (!peak) {
                int[] c = cabin(seed, fd(x, 74), fd(z, 74)); if (c != null) { int p = x - c[0] + 6, q = z - c[1] + 5; if (p > -4 && q > -4 && p < 17 && q < 15) { int y = ground(seed, c[0], c[1]); boolean red = u(seed, c[0], c[1], 6335) < 0.34; w.fill(x, y + 1, y + 12, z, AIR); w.fill(x, y - 4, y - 1, z, v(Blocks.SNOW_BLOCK)); w.set(x, y, z, v(Blocks.SNOW_BLOCK)); boolean in = cottage(w, x, z, p, q, 13, 11, y, 4, red ? v(Blocks.MANGROVE_PLANKS) : v(Blocks.SPRUCE_LOG), v(Blocks.SPRUCE_PLANKS), v(Blocks.SNOW_BLOCK), PANE);
                    if (red && p == 6 && q == 10) exit(w, x, y + 1, z, "dark_wood"); if (in) { if (p == 3 && q == 3) w.set(x, y + 1, z, m("table_wood")); if (p == 3 && q == 4) w.set(x, y + 1, z, seat("seat_wood", N)); if (p == 10 && q == 3) w.set(x, y + 1, z, bed(Blocks.GRAY_BED, N, false)); if (p == 10 && q == 2) w.set(x, y + 1, z, bed(Blocks.GRAY_BED, N, true)); if (p == 6 && q == 5) w.set(x, y + 4, z, HUNG); if (p == 1 && q == 7) w.chest(x, y + 1, z, EAST, h(seed, x, z, 6336)); if (p == 10 && q == 7) w.set(x, y + 1, z, v(Blocks.CAMPFIRE)); } return; } }
                if (fm(x, 37) == 0 && fm(z, 5) == 2 && n(seed, x, z, 40, 6337) > 0.5) { w.fill(x, g + 1, g + 2, z, v(Blocks.SPRUCE_FENCE)); return; }
                Outdoor2.Ground gg = (s, t) -> { double k = r(seed, s, t); if (k < 222 || k > 336) return -60; int[] c2 = cabin(seed, fd(s, 74), fd(t, 74)); return c2 != null && Math.abs(s - c2[0]) < 13 && Math.abs(t - c2[1]) < 13 ? -60 : ground(seed, s, t); }; if (Outdoor2.tree(w, x, z, g, 13, 10, 0.5, Blocks.SPRUCE_LOG, AIR, seed, 6338, gg)) return; if (Outdoor2.tree(w, x, z, g, 31, 7, 0.5, Blocks.OAK_LOG, leaf(Blocks.OAK_LEAVES), seed, 6344, gg)) return;
            }
            if (u(seed, x, z, 6350) < 0.5 && !(peak && nn(seed, x, z, 12, 6329) < 0.4)) w.set(x, g + 1, z, v(Blocks.SNOW).setValue(net.minecraft.world.level.block.SnowLayerBlock.LAYERS, 1 + ri(seed, x, z, 6351, 3)));
        }
    }

    /** 無盡球池：上下左右都是塑膠球。沒有光，沒有底。 */
    static final class L421 extends Kit4 {
        L421() { super("level_421"); }
        @Override public boolean floats() { return true; }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(x, 130, z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            w.fill(x, 0, 250, z, m("ball_sea"));
            double q = nn(seed, x, z, 13, 6360); for (int k = 0; k < 9; k++) {           // 球與球之間塌出來的空腔：看得到四面都是球，但還是踩不到底
                int y = 18 + k * 26 + (int) (nn(seed, x + k * 511, z, 40, 6368) * 16); double c = nn(seed, x + k * 777, z - k * 333, 15, 6369) + (q - 0.5) * 0.3; if (c > 0.55) { int up = (int) ((c - 0.55) * 34), dn = (int) ((c - 0.55) * 16); w.fill(x, y - dn, y + up, z, AIR); if (c > 0.78 && u(seed, x, z, 6370) < 0.01) w.set(x, y + up, z, glow(6)); } }
            int cx = fd(x, 88), cz = fd(z, 88); if (u(seed, cx, cz, 6361) < 0.4) { int tx = cx * 88 + 20 + ri(seed, cx, cz, 6362, 48), tz = cz * 88 + 20 + ri(seed, cx, cz, 6363, 48), ty = 96 + ri(seed, cx, cz, 6364, 60); double d = Math.hypot(x - tx, z - tz); ball(w, x, z, d, 7, ty, m("mono_balls")); }          // 單一顏色的一團
            if (u(seed, fd(x, 9), fd(z, 9), 6365) < 0.16 && fm(x, 9) == 4 && fm(z, 9) == 4) { int y = 30 + ri(seed, x, z, 6366, 160); w.fill(x, y, y + 6 + ri(seed, x, z, 6367, 20), z, m("smooth_cilia")); }      // 擦過小腿的東西
        }
    }

    /** 慌不擇陸：一片海，四種水域。那座島會看你。 */
    static final class L422 extends Kit4 {
        L422() { super("level_422"); }
        /** 0 淺水 1 中等 2 深水 3 洶湧 */
        static double zone(long s, int x, int z) { return nn(s, x, z, 420, 6371); }
        static int bed(long s, int x, int z) {
            double k = zone(s, x, z), rip = nn(s, x, z, 34, 6372); int shallow = (int) (3 + rip * 10), mid = 24 + (int) (rip * 14), deep = 44 + (int) (rip * 20), rough = 8 + (int) (Math.pow(rip, 2) * 18) - (u(s, x, z, 6373) < 0.12 ? 7 : 0);
            double d = k < 0.40 ? shallow : k < 0.46 ? shallow + (mid - shallow) * (k - 0.40) / 0.06 : k < 0.52 ? mid : k < 0.57 ? mid + (deep - mid) * (k - 0.52) / 0.05 : k < 0.68 ? deep : k < 0.71 ? deep + (rough - deep) * (k - 0.68) / 0.03 : rough; return SEAL - (int) d; }
        static final int SEAL = 92;
        @Override public BlockPos spawn(int x, int z, long seed) { for (int k = 0; k < 400; k++) { int sx = x + (int) (Math.cos(k * 2.4) * k * 3), sz = z + (int) (Math.sin(k * 2.4) * k * 3); int cx = fd(sx, 300) * 300 + 150, cz = fd(sz, 300) * 300 + 150; if (raft(seed, cx, cz)) return at(cx, SEAL + 2, cz); } return at(x, SEAL + 2, z); }
        static boolean raft(long s, int cx, int cz) { double k = zone(s, cx, cz); return k > 0.33 && k < 0.54; }

        @Override public void column(Writer w, int x, int z, long seed) {
            double k = zone(seed, x, z); int g = bed(seed, x, z); BlockState top = k > 0.7 ? STONE : k > 0.52 ? GRAVEL : v(Blocks.SAND); terr(w, x, z, g, top, top); if (g < SEAL) w.fill(x, g + 1, SEAL, z, WATER); if (k < 0.5 && g < SEAL - 3 && u(seed, x, z, 6374) < 0.05) w.set(x, g + 1, z, v(Blocks.SEAGRASS)); if (k > 0.7 && u(seed, x, z, 6375) < 0.02) w.fill(x, g, Math.min(SEAL + 3, g + 18), z, STONE);
            int cx = fd(x, 300) * 300 + 150, cz = fd(z, 300) * 300 + 150, a = x - cx, b = z - cz; if (raft(seed, cx, cz) && Math.abs(a) < 34 && Math.abs(b) < 34) {      // Hale Kapu：流浪者綁在一起的木筏
                int i = fd(a + 33, 11), j = fd(b + 33, 11), p = fm(a + 33, 11), q = fm(b + 33, 11); boolean hut = u(seed, cx + i, cz + j, 6376) < 0.72 || i == 3 && j == 3; boolean walk = (p == 10 && q == 5 || q == 10 && p == 5); if (hut && p < 10 && q < 10 || walk) { w.set(x, SEAL, z, v(Blocks.OAK_LOG)); w.set(x, SEAL + 1, z, half(Blocks.OAK_SLAB, false)); if (!walk && !(i == 3 && j == 3)) { boolean post = (p == 1 || p == 8) && (q == 1 || q == 8); if (post) w.fill(x, SEAL + 1, SEAL + 4, z, v(Blocks.OAK_FENCE)); if (p > 0 && p < 9 && q > 0 && q < 9) w.set(x, SEAL + 5 + (4 - Math.abs(p * 2 - 9) / 2) / 2, z, v(Blocks.HAY_BLOCK)); if (p == 3 && q == 3) w.set(x, SEAL + 1, z, v(Blocks.BARREL)); if (p == 6 && q == 3 && u(seed, x, z, 6377) < 0.4) w.chest(x, SEAL + 1, z, S, h(seed, x, z, 6378)); if (p == 5 && q == 5) w.set(x, SEAL + 4, z, HUNG); if (p == 6 && q == 7) w.set(x, SEAL + 1, z, m("old_mattress")); } else if (i == 3 && j == 3 && p == 5 && q == 2) w.fill(x, SEAL + 1, SEAL + 9, z, v(Blocks.OAK_LOG)); } }
            int sx = fd(x, 460), sz = fd(z, 460); if (u(seed, sx, sz, 6379) < 0.55) {     // 島嶼跟蹤者：一邊是草坡、一邊是斷崖；水面下有眼睛
                int c = x - sx * 460 - 120 - ri(seed, sx, sz, 6380, 200), d = z - sz * 460 - 120 - ri(seed, sx, sz, 6381, 200); double r = Math.hypot(c * 0.62, d) + (nn(seed, x, z, 12, 6382) - 0.5) * 9; if (r < 30 && !(raft(seed, cx, cz) && Math.abs(a) < 46 && Math.abs(b) < 46)) { int up = SEAL + (int) ((c + 48) * 0.36 * Math.min(1, (30 - r) / 6)) + (int) (nn(seed, x, z, 9, 6383) * 4), under = SEAL - 4 - (int) ((30 - r) * 0.55); w.fill(x, under, up - 1, z, v(Blocks.ANDESITE)); w.set(x, up, z, r > 27 ? v(Blocks.ANDESITE) : GRASS); if (r > 25.5 && c > 0 && Math.abs(Math.abs(d) - 9) < 3) { w.fill(x, SEAL - 7, SEAL - 3, z, m("lake_eye")); } if (r < 22 && Outdoor2.tree(w, x, z, up, 9, 6, 0.4, Blocks.JUNGLE_LOG, leaf(Blocks.JUNGLE_LEAVES), seed, 6384, (s, t) -> s == x && t == z ? up : -60)) return; if (r < 25 && u(seed, x, z, 6390) < 0.3) w.set(x, up + 1, z, v(Blocks.SHORT_GRASS)); }
            }
            int cc = fd(x, 520), dd = fd(z, 520), e = fm(x, 520) - 260, f = fm(z, 520) - 260; if (k > 0.42 && k < 0.7 && Math.abs(e) < 60 && Math.abs(f) < 60 && u(seed, cc, dd, 6391) < 0.7) {       // 沉在海底的沙洲城
                int p = fm(e, 15), q = fm(f, 15), h = 5 + ri(seed, fd(e, 15) + cc * 9, fd(f, 15) + dd * 9, 6392, 13); if (p < 10 && q < 10 && g + h < SEAL - 4) { boolean ed = p == 0 || q == 0 || p == 9 || q == 9; w.fill(x, g, g + h, z, ed ? v(Blocks.SANDSTONE) : WATER); w.set(x, g + h, z, ed && fm(p + q, 2) == 0 ? v(Blocks.CHISELED_SANDSTONE) : v(Blocks.SMOOTH_SANDSTONE)); if (ed && (p == 4 || p == 5) && q == 9) w.fill(x, g + 1, g + 3, z, fd(e, 15) == 0 && fd(f, 15) == 0 ? m("cave_mouth") : WATER); } }
        }
    }

    /** 木製迷宮：每個房間都跟上一間一樣。牆後面有滴答聲——木格通風口後面，是一整座往下轉的齒輪。 */
    static final class L427 extends Kit4 {
        static final int C = 10, Y = 150;
        L427() { super("level_427"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, C) * C + 5, Y + 1, fd(z, C) * C + 5); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int cx = fd(x, C), cz = fd(z, C), p = fm(x, C), q = fm(z, C); w.fill(x, Y - 6, Y, z, v(Blocks.SPRUCE_PLANKS)); w.set(x, Y, z, nn(seed, x, z, 60, 6401) > 0.5 ? v(Blocks.LIGHT_GRAY_WOOL) : v(Blocks.SPRUCE_PLANKS)); w.fill(x, Y + 5, Y + 9, z, v(Blocks.SPRUCE_PLANKS)); w.set(x, Y + 5, z, p == 5 && q == 5 && u(seed, cx, cz, 6402) < 0.7 ? BULB : p == 3 && q == 7 && u(seed, cx, cz, 6403) < 0.12 ? BULB : v(Blocks.STRIPPED_SPRUCE_WOOD));
            BlockState wall = nn(seed, x, z, 46, 6404) > 0.52 ? m("mill_panel_dark") : nn(seed, x, z, 30, 6405) > 0.55 ? v(Blocks.STRIPPED_SPRUCE_WOOD) : m("mill_panel"); boolean W1 = wall(x, z, C, 2, 2, 0.62, seed, 6406); w.fill(x, Y + 1, Y + 4, z, W1 ? wall : AIR); if (W1) w.set(x, Y + 1, z, m("mill_panel_dark"));
            boolean vent = u(seed, cx, cz, 6407) < 0.11; if (vent && q < 2 && p == 3) { w.set(x, Y + 1, z, q == 1 ? m("wicker_vent") : AIR); if (q == 0) { w.fill(x, Y - 6, Y, z, AIR); w.set(x, Y + 2, z, m("damp_leather")); } }      // 擠進去就是夾層
            if (!W1 && p == 3 && q == 8 && u(seed, cx, cz, 6408) < 0.24) w.set(x, Y + 1, z, u(seed, cx, cz, 6409) < 0.5 ? m("table_wood") : v(Blocks.BARREL)); if (!W1 && p == 8 && q == 3 && u(seed, cx, cz, 6410) < 0.04) w.chest(x, Y + 1, z, S, h(seed, x, z, 6411)); if (u(seed, cx, cz, 6412) < 0.022 && q == 1 && p == 6) exit(w, x, Y + 1, z, "wooden"); if (u(seed, cx, cz, 6412) < 0.022 && q == 2 && (p == 5 || p == 7)) w.fill(x, Y + 1, Y + 2, z, v(Blocks.SPRUCE_PLANKS));
            // 後面：支撐樑、皮革絕緣層、松垮的電線、不斷往下的木齒輪
            w.set(x, 0, z, BEDROCK); w.fill(x, 1, F - 20, z, v(Blocks.DARK_OAK_PLANKS)); w.set(x, Y - 7, z, m("damp_leather")); int bx = fm(x, 28), bz = fm(z, 28); if (bx < 3 && bz < 3) { w.fill(x, F - 19, Y - 7, z, bx == 1 && bz == 1 ? v(Blocks.DARK_OAK_LOG) : v(Blocks.STRIPPED_DARK_OAK_WOOD)); return; }
            for (int f = Y - 14; f > F - 10; f -= 22) { if (bx == 1 || bz == 1) w.set(x, f, z, v(Blocks.DARK_OAK_PLANKS)); if (bx == 1 && fm(z, 9) == 0 || bz == 1 && fm(x, 9) == 0) w.set(x, f + 1, z, u(seed, x, z + f, 6413) < 0.2 ? m("work_lamp") : v(Blocks.DARK_OAK_FENCE)); }
            for (int L = 0; L < 5; L++) { int cy = Y - 28 - L * 22; if (cy < F) break; int gx = fd(x + L * 13, 44), gz = fd(z + L * 7, 44), dx = fm(x + L * 13, 44) - 22, dz = fm(z + L * 7, 44) - 22; int kind = ri(seed, gx + L * 31, gz, 6414, 4); double rad = 11 + ri(seed, gx + L * 31, gz, 6415, 10); if (kind < 2) { if (gear(dx, dz, rad, 14)) w.fill(x, cy, cy + 1, z, m("wooden_gear")); if (Math.hypot(dx, dz) < 1.5) w.fill(x, cy - 12, cy + 12, z, v(Blocks.STRIPPED_DARK_OAK_WOOD)); } else { int along = kind == 2 ? dx : dz, acr = kind == 2 ? dz : dx; if (Math.abs(acr) < 2 && Math.abs(along) <= rad) for (int y = (int) (cy - rad); y <= cy + rad; y++) if (y > F - 19 && y < Y - 8 && gear(along, y - cy, rad, 14)) w.set(x, y, z, m("wooden_gear")); } }
            if (u(seed, x, z, 6416) < 0.006) w.fill(x, Y - 10 - ri(seed, x, z, 6417, 26), Y - 8, z, CHAIN); if (u(seed, x, z, 6418) < 0.004) w.set(x, F - 19, z, m("creeping_flesh"));
        }
    }

    /** 隆重介紹：一個雪人。 */
    static final class L429 extends Kit4 {
        static final int C = 26;
        L429() { super("level_429"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, C) * C + 2, F + 1, fd(z, C) * C + 10); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int p = fm(x, C), q = fm(z, C), cx = fd(x, C), cz = fd(z, C); w.fill(x, F - 4, F + 22, z, m("mauve_plaster")); boolean here = u(seed, cx, cz, 6421) < 0.72;       // 有時它選擇退場
            if (p < 4 || q < 4) { boolean e = p < 4 && q < 4 ? false : p < 4 ? p == 0 || p == 3 : q == 0 || q == 3; boolean dr = p == 3 && Math.abs(q - 11) < 2; w.set(x, F, z, v(Blocks.GREEN_TERRACOTTA)); w.fill(x, F + 1, F + 4, z, e && !dr ? m("mauve_plaster") : AIR); if (e && !dr) w.set(x, F + 1, z, WHITE); if (p == 1 && q == 1) w.set(x, F + 5, z, LAMP); if (p == 1 && fm(q, 13) == 10) w.set(x, F + 5, z, BULB); return; }
            if (p < 16 && q > 5 && q < 20) {                                             // 樓梯底下的角落
                boolean e = p == 4 || p == 15 || q == 6 || q == 19; if (p == 4 && Math.abs(q - 11) < 2) e = false; w.set(x, F, z, v(Blocks.GREEN_TERRACOTTA)); w.fill(x, F + 1, F + 16, z, e ? m("mauve_plaster") : AIR); if (e) { w.set(x, F + 1, z, WHITE); return; } if (q > 15) { int k = p - 5; w.fill(x, F + 1, F + k, z, WHITE); w.set(x, F + 1 + k, z, step(Blocks.DARK_PRISMARINE_STAIRS, EAST, false)); } if (p == 6 && q == 7) { w.fill(x, F + 12, F + 16, z, CHAIN); w.set(x, F + 11, z, glow(15)); } if (p == 5 && q == 14) w.set(x, F + 16, z, glow(14));
                double d = Math.hypot(p - 11, q - 10); if (here) { ball(w, x, z, d, 2.6, F + 3, v(Blocks.SNOW_BLOCK)); ball(w, x, z, d, 1.9, F + 6, v(Blocks.SNOW_BLOCK)); if (Math.abs(p - 11) < 2 && Math.abs(q - 10) < 2) w.fill(x, F + 8, F + 9, z, v(Blocks.SNOW_BLOCK)); if (p == 10 && q == 10) w.set(x, F + 9, z, m("snowman_face")); if (d >= 2.6 && d < 3.6 && u(seed, x, z, 6422) < 0.4 && p != 7) w.set(x, F + 1, z, v(Blocks.SNOW)); } else if (d < 2.4) w.set(x, F + 1, z, m("floor_puddle"));
                if (p == 6 && q == 8 && here) w.set(x, F + 1, z, v(Blocks.LIGHT_BLUE_SHULKER_BOX)); if (p == 6 && q == 14 && u(seed, cx, cz, 6423) < 0.15) w.chest(x, F + 1, z, EAST, h(seed, x, z, 6424)); }
        }
    }

    /** 無限循環的地下室：從前面出去，會從後面回來。窗外通常是黑的。 */
    static final class L432 extends Kit4 {
        static final int CX = 22, CZ = 18;
        L432() { super("level_432"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, CX) * CX + 9, F + 1, fd(z, CZ) * CZ + 9); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int p = fm(x, CX), q = fm(z, CZ), cx = fd(x, CX), cz = fd(z, CZ); w.fill(x, F - 4, F + 12, z, CONC); boolean e = p == 0 || q == 0, dz = q == 0 && Math.abs(p - 9) < 1, dx = p == 0 && q == 8; w.set(x, F, z, nn(seed, p, q, 5, 6431) > 0.6 ? v(Blocks.LIGHT_GRAY_CONCRETE) : m("concrete_floor")); w.fill(x, F + 1, F + 5, z, e ? m("sepia_cinder") : AIR); w.set(x, F + 6, z, m("open_joists"));
            if (dz || dx) w.fill(x, F + 1, F + 2, z, AIR); if (e) { if (q == 0 && (p == 13 || p == 16) && !dz) w.set(x, F + 3, z, u(seed, cx, cz, 6432) < 0.085 ? m("basement_white") : m("basement_black")); if (q == 0 && p == 4) w.set(x, F + 2, z, m("child_drawing")); return; }
            if (p == 20 && q > 3 && q < 13) { int k = q - 4; if (k < 6) { w.set(x, F + 1 + k, z, step(Blocks.MANGROVE_STAIRS, S, false)); if (k > 0) w.set(x, F + k, z, v(Blocks.MANGROVE_PLANKS)); } } if (p == 21 && q > 8 && q < 13) w.set(x, F + 1, z, v(Blocks.BARREL));                  // 樓梯通往天花板
            if (q == 1 && (p == 14 || p == 15)) w.set(x, F + 1, z, p == 14 ? m("washer") : v(Blocks.CAULDRON)); if (q == 1 && p == 17) w.fill(x, F + 1, F + 2, z, v(Blocks.IRON_BLOCK)); if (q == 1 && p == 6) { w.set(x, F + 1, z, m("table_wood")); w.set(x, F + 2, z, m("static_tv")); } if (p == 1 && q > 10 && q < 16) { w.set(x, F + 1, z, v(Blocks.SPRUCE_SLAB)); w.set(x, F + 2, z, v(Blocks.BARREL)); w.set(x, F + 3, z, half(Blocks.SPRUCE_SLAB, false)); if (q == 12) w.set(x, F + 4, z, v(Blocks.FLOWER_POT)); if (q == 14) w.chest(x, F + 2, z, EAST, h(seed, x, z, 6433)); }
            if (p == 11 && q == 8) w.set(x, F + 5, z, BULB); if (p == 6 && fm(q, 2) == 0) w.set(x, F + 5, z, v(Blocks.LIME_TERRACOTTA)); if (p == 3 && q == 4) w.fill(x, F + 4, F + 5, z, v(Blocks.RED_WOOL)); if (p == 4 && q == 5) w.set(x, F + 4, z, v(Blocks.BLUE_WOOL)); if (p == 9 && q == 13) w.set(x, F + 5, z, IRON);
        }
    }

    /** 一間公寓：五個房間，兩雙鞋。沙發上有灰，水已經煮乾了。 */
    static final class L434 extends Kit4 {
        static final int C = 48;
        L434() { super("level_434"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, C) * C + 12, F + 1, fd(z, C) * C + 22); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int p = fm(x, C) - 4, q = fm(z, C) - 4; w.fill(x, F - 6, F + 9, z, STONE); if (p < 0 || q < 0 || p > 30 || q > 22) return; boolean e = p == 0 || q == 0 || p == 30 || q == 22; w.set(x, F, z, v(Blocks.OAK_PLANKS)); w.fill(x, F + 1, F + 4, z, e ? p > 18 && q < 10 ? m("pony_wallpaper") : m("cream_wall") : AIR); w.set(x, F + 5, z, WHITE);
            if (q == 22 && p == 8) { exit(w, x, F + 1, z, "metal"); return; } if (e) { if (q == 22 && p > 9 && p < 14) w.set(x, F + 2, z, m("crayon_leaf")); return; }
            boolean small = p > 18 && q < 10, main = p > 18 && q > 11, bath = p > 18 && q >= 10 && q <= 11; if (p == 18) { boolean d = q == 5 || q == 16; w.fill(x, F + 1, F + 4, z, d ? AIR : m("cream_wall")); if (d) w.fill(x, F + 3, F + 4, z, m("cream_wall")); return; } if (p > 18 && q == 10) { w.fill(x, F + 1, F + 4, z, m("cream_wall")); return; }
            if (small) {                                                                 // 小房間：粉紅色小馬壁紙，門板不在了
                w.set(x, F, z, v(Blocks.PINK_WOOL)); if (p == 28 && q == 3) w.set(x, F + 1, z, bed(Blocks.PINK_BED, N, true)); if (p == 28 && q == 4) w.set(x, F + 1, z, bed(Blocks.PINK_BED, N, false)); if (p == 27 && q == 3) w.set(x, F + 1, z, m("teddy_bear")); if (p == 21 && q == 7) w.set(x, F + 1, z, m("table_wood")); if (p == 21 && q == 6) w.set(x, F + 1, z, seat("seat_wood", S)); if (p == 25 && q == 8) w.fill(x, F + 1, F + 2, z, v(Blocks.BIRCH_PLANKS)); return;
            }
            if (main || bath) { w.set(x, F, z, v(Blocks.GRAY_WOOL)); if ((p == 25 || p == 26) && q == 14) w.set(x, F + 1, z, bed(Blocks.WHITE_BED, N, false)); if ((p == 25 || p == 26) && q == 13) w.set(x, F + 1, z, bed(Blocks.WHITE_BED, N, true)); if ((p == 24 || p == 27) && q == 13) w.set(x, F + 1, z, v(Blocks.BARREL)); if (p == 24 && q == 13) w.set(x, F + 2, z, v(Blocks.FLOWER_POT)); if (p == 20 && q == 20) w.set(x, F + 1, z, m("table_wood")); if (p == 20 && q == 21) w.fill(x, F + 1, F + 2, z, m("dirty_mirror")); if (p == 20 && q == 19) w.set(x, F + 1, z, seat("seat_black", S)); if (q == 21 && p > 24 && p < 28) w.fill(x, F + 1, F + 2, z, v(Blocks.DARK_OAK_PLANKS)); if (p == 27 && q == 15) w.set(x, F + 1, z, v(Blocks.WHITE_CARPET)); return; }
            if (q < 8) {                                                                 // 廚房與浴室
                if (p < 7) { if (p == 6 && q != 4 || q == 7) { w.fill(x, F + 1, F + 4, z, m("cream_wall")); return; } w.set(x, F, z, m("bath_tile")); if (p == 1 && q > 0 && q < 4) w.set(x, F + 1, z, q == 2 ? WATER : QUARTZ); if (p == 3 && q == 1) { w.set(x, F + 1, z, v(Blocks.CAULDRON)); w.set(x, F + 2, z, m("dirty_mirror")); } if (p == 5 && q == 1) w.set(x, F + 1, z, m("prank_toilet")); return; }
                if (p == 6 || p == 7 && q == 7) { w.fill(x, F + 1, F + 4, z, m("cream_wall")); return; } w.set(x, F, z, fm(p + q, 2) == 0 ? WHITE : v(Blocks.LIGHT_GRAY_CONCRETE)); if (q == 1 && p > 8 && p < 17) { w.set(x, F + 1, z, p == 11 ? v(Blocks.FURNACE).setValue(net.minecraft.world.level.block.FurnaceBlock.FACING, S) : v(Blocks.STRIPPED_BIRCH_WOOD)); w.set(x, F + 3, z, v(Blocks.STRIPPED_BIRCH_WOOD)); if (p == 11) w.set(x, F + 2, z, v(Blocks.CAULDRON)); if (p == 16) w.fill(x, F + 1, F + 2, z, m("fridge_photos")); } if (q == 5 && p > 10 && p < 15) { w.set(x, F + 1, z, v(Blocks.POLISHED_DIORITE)); if (p == 12) w.set(x, F + 2, z, m("cracked_bowl")); } if (p == 17 && q == 3) w.set(x, F + 1, z, m("plastic_bin")); if (p == 12 && q == 3) w.set(x, F + 5, z, BULB); return; }
            if (p == 1 && q == 12) { w.fill(x, F + 1, F + 2, z, v(Blocks.DARK_OAK_PLANKS)); w.set(x, F + 2, z, m("static_tv")); } if (p == 7 && q > 10 && q < 15) w.set(x, F + 1, z, seat("seat_black", WEST)); if (p > 2 && p < 6 && q > 10 && q < 15) w.set(x, F + 1, z, v(Blocks.LIGHT_GRAY_CARPET)); if (p == 1 && q == 19) w.fill(x, F + 1, F + 2, z, m("clothes_1")); if (p == 13 && q == 21) w.set(x, F + 1, z, v(Blocks.BOOKSHELF)); if (p == 15 && q == 12) w.set(x, F + 1, z, m("book_pile")); if (p == 8 && q == 18 || p == 16 && q == 15) w.set(x, F + 5, z, LAMP); if (p == 1 && q == 9) w.set(x, F + 1, z, m("diner_photo")); if (p == 13 && q == 12) w.set(x, F + 1, z, m("old_mattress"));
        }
    }

    /** 船長碼頭：無限的海灘，紫色的黃昏。晴朗的夜裡，海上會有看得見、摸不到的船。 */
    static final class L436 extends Kit4 {
        static final int P = 1400, PZ = 330, SEA = F + 24;
        L436() { super("level_436"); }
        static double shore(long s, int x, int z) { return fm(x, P) - 420 - Math.sin(z / 61.0) * 14 - nn(s, 0, z, 90, 6451) * 26; }
        static int ground(long s, int x, int z) { double d = shore(s, x, z), back = 1400 - 420 - d; if (d < 0) return SEA + 1 + (int) Math.min(6 + nn(s, x, z, 40, 6452) * 7, -d * 0.09); return (int) Math.max(SEA - 24 - nn(s, x, z, 50, 6453) * 6, SEA + 1 - Math.min(d, Math.max(0, back)) * 0.12); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 440, sz = fd(z, PZ) * PZ + PZ / 2; return at(sx, SEA + 9, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int g = ground(seed, x, z), a = fm(x, P) - 420, b = fm(z, PZ) - PZ / 2, i = fd(z, PZ); terr(w, x, z, g, u(seed, x, z, 6454) < 0.02 && g > SEA ? GRAVEL : v(Blocks.SAND), v(Blocks.SANDSTONE)); if (g < SEA) { w.fill(x, g + 1, SEA, z, WATER); if (g < SEA - 6 && u(seed, x, z, 6455) < 0.06) { int t = Math.min(SEA - 1, g + 2 + ri(seed, x, z, 6456, 14)); w.fill(x, g + 1, t, z, v(Blocks.KELP_PLANT)); } }
            double sh = shore(seed, x, z); if (sh > -14 && sh < 6 && nn(seed, x, z, 7, 6457) > 0.66) w.fill(x, g + 1, g + 1 + ri(seed, x, z, 6458, 3), z, v(Blocks.COBBLESTONE)); int D = SEA + 8;
            boolean main = fm(i, 3) == 0; int len = main ? 230 : 130 + ri(seed, i, 0, 6459, 60), hw = main ? 12 : 6; if (a > -26 && a < len && Math.abs(b) <= hw) {       // 碼頭：木樁、棧板、兩排商店、尾端兩座尖頂
                int c = Math.abs(b); w.set(x, D, z, v(Blocks.OAK_PLANKS)); if (c == hw || c == hw - 6 && main) if (fm(a, 8) == 0) w.fill(x, g + 1, D - 1, z, v(Blocks.STRIPPED_SPRUCE_LOG)); if (fm(a, 8) == 0) w.set(x, D - 1, z, v(Blocks.SPRUCE_PLANKS)); if (c == hw - 3 && fm(a, 8) > 1 && fm(a, 8) < 6 && a > 20 && fm(fd(a, 8), 2) == 0) w.set(x, D - 4, z, v(Blocks.WHITE_WOOL)); if (c == hw - 3 && a > 20 && (fm(a, 8) == 1 || fm(a, 8) == 6) && fm(fd(a, 8), 2) == 0) w.fill(x, D - 4, D - 1, z, CHAIN);
                if (a < -18) w.fill(x, Math.min(g, D - (-18 - a)), D - (-18 - a), z, v(Blocks.OAK_PLANKS)); if (a < -18) { w.fill(x, D - (-18 - a) + 1, D, z, AIR); return; }
                boolean endp = a > len - 26; if (main && c > 3 && c < 12 && !endp && a > 0) { int s = fm(a, 14), k = fd(a, 14); if (u(seed, i * 40 + k, b > 0 ? 1 : 0, 6460) < 0.78 && s < 12) { int q = b > 0 ? c - 4 : c - 4; boolean e = s == 0 || s == 11 || q == 0 || q == 7; BlockState col = dye(seed, i * 40 + k, b > 0 ? 1 : 0, 6461, Blocks.WHITE_CONCRETE, Blocks.LIGHT_BLUE_CONCRETE, Blocks.YELLOW_CONCRETE, Blocks.PINK_CONCRETE); w.fill(x, D + 1, D + 5, z, e ? col : AIR); w.set(x, D + 6 + Math.min(q, 7 - q), z, v(Blocks.CYAN_TERRACOTTA)); if (e && (s == 0 || s == 11)) w.fill(x, D + 6, D + 5 + Math.min(q, 7 - q), z, col); if (q == 0 && s > 2 && s < 9 && s != 5) w.fill(x, D + 2, D + 3, z, PANE); if (q == 0 && s == 5) { exit(w, x, D + 1, z, "wooden"); w.set(x, D + 4, z, HUNG); } if (!e) { if (q == 5 && s > 2 && s < 9) w.fill(x, D + 1, D + 2, z, m("goods_" + ri(seed, x, z, 6462, 5))); if (s == 9 && q == 2) w.set(x, D + 1, z, v(Blocks.BARREL)); if (s == 6 && q == 3) w.set(x, D + 5, z, BULB); } return; } }
                if (endp && c <= hw) { int s = a - len + 26; double t1 = Math.hypot(s - 12, c - (main ? 7 : 3)); boolean e = (s == 2 || s == 23) && c < hw || c == hw - 1 && s >= 2 && s <= 23; if (s >= 2 && s <= 23 && c < hw) { w.fill(x, D + 1, D + 6, z, e ? fm(s + c, 4) < 2 ? WHITE : PANE : AIR); if ((s == 2 || s == 23) && c < 2) w.fill(x, D + 1, D + 3, z, AIR); w.set(x, D + 7, z, v(Blocks.CYAN_TERRACOTTA)); if (main && t1 < 4.6) { w.fill(x, D + 8, D + 12, z, t1 > 3.4 ? WHITE : AIR); w.fill(x, D + 13, D + 13 + (int) ((4.6 - t1) * 2.2), z, v(Blocks.CYAN_TERRACOTTA)); } if (s == 12 && c == 0) w.set(x, D + 6, z, HUNG); if (s == 18 && c == 2) w.set(x, D + 1, z, v(Blocks.JUKEBOX)); if (s == 6 && c == 3) w.chest(x, D + 1, z, S, h(seed, x, z, 6463)); return; } }
                if (c == hw) { w.set(x, D + 1, z, v(Blocks.OAK_FENCE)); if (fm(a, 16) == 8) { w.fill(x, D + 1, D + 4, z, v(Blocks.OAK_FENCE)); w.set(x, D + 5, z, v(Blocks.LANTERN)); } } return;
            }
            int sx = a - 420, sz = fm(z, 500) - 250, k = fd(z, 500); if (u(seed, fd(x, P), k, 6464) < 0.75) {     // 幽靈船：帆破了，船身是透的
                sx -= ri(seed, k, 3, 6465, 160); int L = 44; if (Math.abs(sz) < L && Math.abs(sx) < 12) { double hb = 10 * Math.sqrt(1 - Math.pow(sz / (double) L, 2)); int c = Math.abs(sx); if (c < hb) { int lo = SEA - 3 + (int) (c * c / 18.0), up = SEA + 8 + (Math.abs(sz) > 30 ? 5 : 0); if (nn(seed, x, z, 5, 6466) < 0.68) { if (c > hb - 1.4) w.fill(x, lo, up, z, m("ghost_hull")); else { w.set(x, lo, z, m("ghost_hull")); w.set(x, SEA + 6, z, m("ghost_hull")); } } } if (c == 0 && (sz == -20 || sz == 2 || sz == 24)) w.fill(x, SEA + 6, SEA + 44 - Math.abs(sz) / 2, z, m("ghost_hull")); if ((sz == -20 || sz == 2 || sz == 24) && c < 11) for (int y = SEA + 14; y < SEA + 36; y++) if (fm(y, 11) > 1 && u(seed, x + sz * 9L, y, 6467) < 0.55) w.set(x, y, z, m("ghost_hull")); } }
        }
    }

    /** 沸騰沙海：太熱的時候沙子會冒泡，踩到會往下沉。幾年前這裡是一片森林。 */
    static final class L440 extends Kit4 {
        L440() { super("level_440"); }
        static int ground(long s, int x, int z) { double t = x * 0.8 + z * 0.6 + nn(s, x, z, 90, 6481) * 90, k = (t / 74.0) - Math.floor(t / 74.0), dune = k < 0.72 ? k / 0.72 : (1 - k) / 0.28; return F + 8 + (int) (dune * (12 + 26 * n(s, x, z, 190, 6482)) + nn(s, x, z, 40, 6483) * 6); }
        static boolean boil(long s, int x, int z) { return nn(s, x, z, 28, 6484) > 0.71; }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(x, ground(seed, x, z) + 1, z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int g = ground(seed, x, z), cx = fd(x, 640), cz = fd(z, 640), a = fm(x, 640) - 320, b = fm(z, 640) - 320; boolean hot = boil(seed, x, z); double puddle = nn(seed, x, z, 21, 6485); terr(w, x, z, g, hot ? m("boiling_sand") : v(Blocks.SAND), v(Blocks.SAND)); w.fill(x, g - 6, g - 4, z, v(Blocks.SANDSTONE)); if (hot) w.fill(x, g - 7, g, z, m("boiling_sand"));
            if (Math.abs(a) < 6 && Math.abs(b) < 6) { int y = ground(seed, x - a, z - b); boolean fr = b == 0 && Math.abs(a) < 3; if (b == 0 && a == 0) { w.fill(x, y - 1, y, z, STONE); exit(w, x, y + 1, z, "metal"); w.fill(x, y + 3, y + 3, z, v(Blocks.IRON_BLOCK)); } else if (fr) w.fill(x, y - 1, y + 3, z, u(seed, x, z, 6486) < 0.3 ? v(Blocks.WEATHERED_COPPER) : v(Blocks.IRON_BLOCK)); else if (b != 0) { w.fill(x, y + 1, Math.max(y + 1, g), z, AIR); w.fill(x, Math.min(g, y), y, z, v(Blocks.SAND)); } return; }       // 沙堆裡一扇損壞的鋼門
            if (puddle > 0.8 && !hot) { w.fill(x, Math.max(2, g - 30), g - 1, z, m("grey_quicksand")); w.set(x, g, z, AIR); return; } if (hot && u(seed, x, z, 6487) < 0.1) { w.set(x, g + 1, z, m("ember_plant")); return; }
            Outdoor2.Ground gg = (s, t) -> boil(seed, s, t) || nn(seed, s, t, 21, 6485) > 0.76 || n(seed, s, t, 130, 6488) < 0.5 ? -60 : ground(seed, s, t); if (Outdoor2.tree(w, x, z, g, 17, 10, 0.6, Blocks.STRIPPED_JUNGLE_LOG, AIR, seed, 6489, gg)) return; if (Outdoor2.tree(w, x, z, g, 23, 8, 0.5, Blocks.STRIPPED_BIRCH_LOG, AIR, seed, 6495, gg)) return; if (u(seed, x, z, 6496) < 0.0012) w.set(x, g + 1, z, m("coconut")); if (fm(x, 64) == 0 && fm(z, 64) == 0 && u(seed, x, z, 6497) < 0.07) w.chest(x, g + 1, z, S, h(seed, x, z, 6498));
        }
    }

    /** 莫忘我：很好走的草原，灰紫色的天。走得越久，越想不起來要去哪裡。 */
    static final class L442 extends Kit4 {
        L442() { super("level_442"); }
        static int ground(long s, int x, int z) { return F + 6 + (int) (nn(s, x, z, 160, 6501) * 9); }
        @Override public BlockPos spawn(int x, int z, long seed) { int cx = fd(x, 420) * 420 + 210, cz = fd(z, 420) * 420 + 216; return at(cx, ground(seed, cx, cz) + 1, cz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int g = ground(seed, x, z); terr(w, x, z, g, GRASS, DIRT); int a = fm(x, 420) - 210, b = fm(z, 420) - 210; if (Math.abs(b) < 2 && Math.abs(a) < 7) { int y = ground(seed, x - a, z - b), o = Math.abs(a) < 5 ? 3 + (int) Math.round(Math.sqrt(20 - a * a)) : 0; w.fill(x, Math.min(g, y), y, z, v(Blocks.MOSSY_COBBLESTONE)); w.fill(x, y + 1, y + 11, z, AIR); if (Math.abs(a) < 7) w.fill(x, y + 1 + o, y + 11 - Math.abs(a) / 3 - (u(seed, a, b, 6502) < 0.4 ? 1 : 0), z, u(seed, x, z, 6503) < 0.5 ? v(Blocks.MOSSY_STONE_BRICKS) : v(Blocks.ANDESITE)); return; }       // 風化的石拱門：進來之後就只是一座拱門
            int px = fm(x, 150) - 75, pz = fm(z, 190) - 95, line = fd(x, 150); if (Math.abs(px) < 12 && fm(line, 2) == 0) {       // 高壓電塔，越遠越淡
                int y = ground(seed, x - px, z - pz), H = 46; for (int k = 0; k < H; k++) { double half = k < 30 ? 6 - k * 0.15 : 1.5; int hp = (int) Math.round(half); if (Math.abs(px) == hp && Math.abs(pz) == hp || k % 7 == 0 && Math.max(Math.abs(px), Math.abs(pz)) == hp) w.set(x, y + k, z, v(Blocks.IRON_BARS)); } if (pz == 0) for (int k = 30; k < 45; k += 7) if (Math.abs(px) < 12 - (k - 30) / 3) w.set(x, y + k, z, v(Blocks.IRON_BARS)); if (Math.abs(px) == 10) w.set(x, y + 28 - (int) (9 * Math.sin(Math.abs(pz) / 95.0 * Math.PI / 2) * 0.6), z, CHAIN); }
            double k = u(seed, x, z, 6504); if (k < 0.34) w.set(x, g + 1, z, v(Blocks.SHORT_GRASS)); else if (k < 0.36) w.set(x, g + 1, z, v(Blocks.AZURE_BLUET)); else if (k < 0.372) w.set(x, g + 1, z, v(Blocks.CORNFLOWER)); else if (k < 0.38) w.set(x, g + 1, z, m("white_flower")); else if (k < 0.386) w.set(x, g + 1, z, v(Blocks.ALLIUM));
        }
    }

    /** 結構變換：每隔一段時間全部重來一次。東邊每 1024 格就是另一次變換後的樣子（Hazards 會在變換時把人移過去）。 */
    static final class L444 extends Kit4 {
        static final int R = 1024;
        L444() { super("level_444"); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, R) * R + 512; for (int k = 0; k < 200; k++) if (open(seed, sx + k, z)) return at(sx + k, F + 1, z); return at(sx, F + 1, z); }
        /** 每隔一次就會回到木條弧形走廊；另外三種輪流。 */
        static int variant(int x) { int i = fm(fd(x, R), 6); return i % 2 == 0 ? 0 : i / 2 + 1; }
        static double field(long s, int x, int z, int k) { double f = nn(s, x, z, 34, 6511 + k); return Math.abs(f - Math.floor(f * 6) / 6 - 1 / 12.0) * 6; }
        static boolean open(long s, int x, int z) { int k = variant(x); return k == 0 ? field(s, x, z, 0) < 0.33 : !wall(x, z, k == 2 ? 14 : 9, 1, 3, 0.72, s, 6520 + k); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int k = variant(x), H = k == 0 ? 8 : k == 1 ? 5 : k == 2 ? 11 : 4; w.fill(x, F - 5, F + 16, z, STONE); if (fm(x, R) < 6) return; boolean o = open(seed, x, z); int c = k == 2 ? 14 : 9, cx = fd(x, c), cz = fd(z, c), p = fm(x, c), q = fm(z, c); double odd = u(seed, cx, cz, 6521);
            BlockState wall = switch (k) { case 0 -> m("wood_slat"); case 1 -> odd < 0.2 ? m("no_texture") : odd < 0.4 ? m("yellower_wallpaper") : m("damp_concrete"); case 2 -> odd < 0.25 ? m("no_texture") : odd < 0.4 ? m("starry_wall") : m("cream_wall"); default -> odd < 0.34 ? m("staring_wall") : odd < 0.5 ? m("green_tile") : v(Blocks.LIGHT_GRAY_CONCRETE); };
            BlockState fl = switch (k) { case 0 -> m("terrazzo"); case 1 -> m("concrete_floor"); case 2 -> fm(fd(x, 2) + fd(z, 2), 2) == 0 ? m("rink_wood") : m("terrazzo"); default -> odd < 0.2 ? m("paper_floor") : v(Blocks.GRAY_CONCRETE); }; w.set(x, F, z, fl); if (!o) { w.fill(x, F + 1, F + H, z, wall); if (u(seed, x, z, 6522) < 0.012) w.set(x, F + 2, z, m("shift_timer")); if (u(seed, x, z, 6523) < 0.012) w.set(x, F + 1, z, v(new net.minecraft.world.level.block.Block[]{Blocks.BOOKSHELF, Blocks.BARREL, Blocks.CRAFTING_TABLE, Blocks.JUKEBOX}[ri(seed, x, z, 6524, 4)])); return; }          // 卡進牆裡的家具
            w.fill(x, F + 1, F + H, z, AIR); w.set(x, F + H + 1, z, fm(x, 7) == 3 && fm(z, 7) == 3 ? k == 3 ? BULB : LAMP : k == 1 ? v(Blocks.GRAY_CONCRETE) : m("clean_ceiling")); double t = u(seed, x, z, 6525); if (t < 0.004) { w.set(x, F + 1 + ri(seed, x, z, 6526, 3), z, v(new net.minecraft.world.level.block.Block[]{Blocks.YELLOW_CONCRETE, Blocks.OAK_PLANKS, Blocks.GLASS, Blocks.BRICKS, Blocks.CHISELED_BOOKSHELF}[ri(seed, x, z, 6527, 5)])); return; }
            if (k > 0 && p == c / 2 && q == c / 2 && odd > 0.55) w.set(x, F + 1, z, odd < 0.62 ? m("table_wood") : odd < 0.68 ? seat("seat_red", S) : odd < 0.73 ? m("faint_mirror") : odd < 0.78 ? m("static_tv") : odd < 0.83 ? m("mannequin_doll") : odd < 0.88 ? v(Blocks.YELLOW_WOOL) : m("neighbour")); if (k == 2 && odd > 0.93 && p > 4 && p < 10 && q > 4 && q < 10) w.set(x, F + 1 + Math.max(0, q - 5), z, v(Blocks.YELLOW_CONCRETE));
            if (k == 3 && u(seed, fd(x, 45), fd(z, 45), 6528) < 0.35 && fm(x, 45) == 4 && fm(z, 45) == 1) exit(w, x, F + 1, z, "wooden");
        }
    }

    private FourHundreds2() {}
}
