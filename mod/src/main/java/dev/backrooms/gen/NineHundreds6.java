package dev.backrooms.gen;

import static dev.backrooms.gen.G.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import static dev.backrooms.gen.NineHundreds2.who;

/** Level 967–989。 */
final class NineHundreds6 {
    /** 系統後門：晴朗的大公園，底下的程式碼一直出錯。 */
    static final class L967 extends Kit4 {
        static final int P = 640, G0 = F + 10;
        L967() { super("level_967"); }
        static double path(long seed, int x, int z) { double a = Math.abs(fm(x + (int) (Math.sin(z * 0.03) * 9), 92) - 46), b = Math.abs(fm(z + (int) (Math.sin(x * 0.026) * 11), 104) - 52); return Math.min(a, b); }
        static boolean flat(int x, int z) { int a = fm(x, P), b = fm(z, P); return a > 388 && b > 368 || a > 60 && a < 300 && b < 210; }
        static int g(long seed, int x, int z) { return flat(x, z) ? G0 : G0 + (int) (nn(seed, x, z, 60, 9940) * 9) - 3; }
        @Override public BlockPos spawn(int x, int z, long seed) { int X = fd(x, P) * P + 230, Z = fd(z, P) * P + 420; return at(X, g(seed, X, Z) + 1, Z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P), b = fm(z, P), g = g(seed, x, z); double k = u(seed, x, z, 9941), d = path(seed, x, z); terr(w, x, z, g, GRASS, v(Blocks.DIRT));
            if (a > 60 && a < 300 && b < 210) { mall(w, x, z, a - 60, b, k, seed); return; }
            if (a > 388 && b > 368) { campus(w, x, z, a - 390, b - 370, k, seed); return; }
            // 被封住的單行道，兩邊架著路障
            int rd = b - 226; if (rd >= 0 && rd < 16) { w.fill(x, g, G0 + 9, z, AIR); w.fill(x, Math.min(g, G0), G0, z, m("asphalt")); if (rd < 2 || rd > 13) w.set(x, G0, z, m("sidewalk")); else if (rd == 8 && fm(a, 9) < 4) w.set(x, G0, z, WHITE); if ((rd == 1 || rd == 14) && fm(a, 14) < 5) { w.set(x, G0 + 1, z, fm(a, 2) == 0 ? v(Blocks.ORANGE_CONCRETE) : WHITE); } int s = fm(a, 40) - 8; if (u(seed, fd(x, 40), fd(z, P), 9942) < 0.4 && rd > 3 && rd < 7 && s >= 0 && s < 6) { w.set(x, G0 + 1, z, rd != 5 && (s == 1 || s == 4) ? m("tire") : BLACK); if (s > 0 && s < 5) w.set(x, G0 + 2, z, BLACK); } return; }
            if (d < 2.4) { w.set(x, g, z, k < 0.6 ? GRAVEL : v(Blocks.DIRT_PATH)); return; } if (d < 3.6 && fm(x + z, 37) == 0) { w.set(x, g + 1, z, seat("seat_wood", S)); return; }
            // 錯誤的地形：方方正正的缺口和飄起來的草皮
            int ci = fd(x, 24), cj = fd(z, 24); if (u(seed, ci, cj, 9943) < 0.035 && fm(x, 24) > 7 && fm(z, 24) > 9 && fm(x, 24) < 17) { int up = u(seed, ci, cj, 9944) < 0.5 ? 9 : 0; if (up > 0) { w.fill(x, g + up, g + up + 1, z, m("glitch_turf")); } else { w.fill(x, g - 5, g, z, AIR); w.set(x, g - 6, z, m("glitch_turf")); } return; }
            int t = Math.max(Math.abs(a - 350), Math.abs(b - 300)); double r = Math.hypot(a - 350, b - 300); if (r < 9) { w.fill(x, G0 - 3, G0, z, v(Blocks.GRAVEL)); w.fill(x, G0 + 1, G0 + 26, z, r > 7.6 ? m("steel_tank") : AIR); w.set(x, G0 + 26, z, m("steel_tank")); if (r < 7.6) w.fill(x, G0 + 1, G0 + 18, z, WATER); return; } if (t < 13) return;
            if (Outdoor2.tree(w, x, z, g, 19, 9, 0.5, Blocks.OAK_LOG, leaf(Blocks.OAK_LEAVES), seed, 9945, (s, u0) -> path(seed, s, u0) < 5 || flat(s, u0) || Math.abs(fm(u0, P) - 234) < 13 || Math.hypot(fm(s, P) - 350, fm(u0, P) - 300) < 15 || u(seed, fd(s, 24), fd(u0, 24), 9943) < 0.035 ? -60 : g(seed, s, u0))) return; if (k > 0.985) w.set(x, g + 1, z, v(Blocks.DANDELION)); else if (k > 0.86) w.set(x, g + 1, z, v(Blocks.SHORT_GRASS));
        }

        private void mall(Writer w, int x, int z, int p, int q, double k, long seed) {
            int y = G0; if (q > 118) { w.set(x, y, z, m("asphalt")); if (fm(p, 6) == 0 && fm(q, 18) < 12) w.set(x, y, z, WHITE); if (fm(p, 48) == 24 && fm(q, 36) == 14) { w.fill(x, y + 1, y + 9, z, IRON); w.set(x, y + 10, z, SEA); } if (nn(seed, x, z, 9, 9946) > 0.8) w.set(x, y, z, m("glitch_turf")); else if (u(seed, fd(x, 6), fd(z, 18), 9947) < 0.3 && fm(q, 18) < 12) car(w, x, y + 1, z, fm(p, 6) - 2, fm(q, 18) - 3, dye(seed, fd(x, 6), fd(z, 18), 9948, Blocks.RED_CONCRETE, Blocks.WHITE_CONCRETE, Blocks.BLUE_CONCRETE, Blocks.GRAY_CONCRETE), false, false, seed); return; }
            if (p < 8 || p > 231 || q < 8) return; boolean e = p == 8 || p == 231 || q == 8 || q == 118; boolean hall = Math.abs(q - 63) < 12; int H = 24; w.set(x, y, z, fm(fd(p, 3) + fd(q, 3), 2) == 0 ? v(Blocks.POLISHED_DIORITE) : v(Blocks.SMOOTH_SANDSTONE)); w.set(x, y + H, z, hall && fm(p, 6) > 1 ? GLASS : WHITE); if (e) { w.fill(x, y + 1, y + H + 1, z, v(Blocks.SMOOTH_SANDSTONE)); if (q == 118 && Math.abs(p - 120) < 8) w.fill(x, y + 1, y + 8, z, fm(p, 4) == 0 ? GLASS : AIR); return; }
            if (hall) { double r = Math.hypot(fm(p, 56) - 28, q - 63); if (r < 5) { w.set(x, y + 1, z, r > 4 ? QUARTZ : WATER); if (r < 1) w.fill(x, y + 1, y + 5, z, QUARTZ); } if (Math.abs(q - 63) == 11) w.set(x, y + 12, z, GLASS); return; } int s = fm(p, 22), t = q < 63 ? 51 - q : q - 75; boolean wl = s == 0 || t == 0; w.set(x, y + 11, z, WHITE); for (int f = 0; f < 2; f++) { int yy = y + f * 11; if (wl) { w.fill(x, yy + 1, yy + 10, z, WHITE); if (t == 0 && s > 3 && s < 19) { w.fill(x, yy + 1, yy + 6, z, Math.abs(s - 11) < 3 ? AIR : GLASS); w.fill(x, yy + 7, yy + 9, z, dye(seed, fd(p, 22) + f * 40, q < 63 ? 0 : 1, 9949, Blocks.RED_CONCRETE, Blocks.CYAN_CONCRETE, Blocks.YELLOW_CONCRETE, Blocks.MAGENTA_CONCRETE)); } } else { if (fm(s, 7) == 3 && fm(t, 8) == 4) w.set(x, yy + 10 + (f == 1 ? 2 : 0), z, LAMP); if (fm(s, 5) == 2 && t > 6 && t < 34) w.fill(x, yy + 1, yy + 2, z, k < 0.5 ? m("goods_1") : m("empty_shelf")); else if (s == 20 && t == 38 && f == 0) w.chest(x, yy + 1, z, WEST, h(seed, x, z, 9950)); } }
        }

        private void campus(Writer w, int x, int z, int p, int q, double k, long seed) {
            int y = G0; boolean hosp = p > 125; int s = hosp ? p - 130 : p - 6, t = q - 20; if (s < 0 || t < 0 || s > 110 || t > 200) { if (t > 200 || q < 12) w.set(x, y, z, m("asphalt")); return; } int fl = hosp ? 6 : 3, fh = 7; boolean e = s == 0 || s == 110 || t == 0 || t == 200, yard = Math.abs(s - 55) < 20 && t > 70 && t < 130; if (yard && !(Math.abs(s - 55) == 19 || t == 71 || t == 129)) return; boolean e2 = yard;
            BlockState wl = hosp ? WHITE : v(Blocks.BRICKS); for (int f = 0; f <= fl; f++) w.set(x, y + f * fh, z, f == fl ? GRAY : hosp ? v(Blocks.WHITE_TERRACOTTA) : v(Blocks.POLISHED_ANDESITE)); int o = s == 0 || s == 110 ? t : s, ca = fm(s, 37), cb = fm(t, 40); boolean cor = ca < 5 || cb < 5, rw = ca == 5 || ca == 36 || cb == 5 || cb == 39;
            for (int f = 0; f < fl; f++) { int yy = y + f * fh; if (e || e2) { w.fill(x, yy + 1, yy + fh - 1, z, wl); if (fm(o, 5) > 1) w.fill(x, yy + 2, yy + 4, z, v(Blocks.LIGHT_BLUE_STAINED_GLASS)); if (t == 0 && s > 74 && s < 79 && f == 0) w.fill(x, yy + 1, yy + 4, z, AIR); continue; } if (ca == 2 && cb == 2) { w.fill(x, yy + 1, yy + fh - (f == fl - 1 ? 1 : 0), z, ladder(S)); continue; } if (ca == 2 && cb == 1) { w.fill(x, yy + 1, yy + fh - 1, z, wl); continue; }
                if (cor) { if (fm(ca + cb, 9) == 2) w.set(x, yy + fh - 1, z, u(seed, x + f, z, 9951) < 0.8 ? LAMP : wl); } else if (rw) { w.fill(x, yy + 1, yy + fh - 1, z, hosp ? v(Blocks.CYAN_TERRACOTTA) : v(Blocks.YELLOW_TERRACOTTA)); if (ca == 5 && cb == 20 || cb == 5 && ca == 20) { if (u(seed, x + f * 7, z, 9952) < 0.24) exit(w, x, yy + 1, z, "white"); else w.fill(x, yy + 1, yy + 3, z, AIR); } } else { int c = ca - 6, d = cb - 6; if (fm(c, 9) == 4 && fm(d, 9) == 4) w.set(x, yy + fh - 1, z, LAMP); if (hosp) { if (fm(c, 7) == 2 && (fm(d, 8) == 3 || fm(d, 8) == 4)) w.set(x, yy + 1, z, bed(Blocks.WHITE_BED, N, fm(d, 8) == 3)); else if (fm(c, 7) == 5 && fm(d, 8) < 6) w.fill(x, yy + 1, yy + 3, z, v(Blocks.WHITE_WOOL)); } else { if (fm(c, 5) == 2 && fm(d, 5) == 2 && d > 6) w.set(x, yy + 1, z, m("table_wood")); else if (fm(c, 5) == 2 && fm(d, 5) == 3 && d > 6) w.set(x, yy + 1, z, seat("seat_wood", N)); } if (c == 28 && d == 30 && f == 1) w.chest(x, yy + 1, z, N, h(seed, x, z, 9953)); } }
        }
    }

    /** Kitty 之家：一間沒有出去的門的粉紅色小房子，窗戶是畫出來的。 */
    static final class L974 extends Kit4 {
        static final int P = 56;
        L974() { super("level_974"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 20 + 7, F + 1, fd(z, P) * P + 20 + 9); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 20, b = fm(z, P) - 20; double k = u(seed, x, z, 9960); BlockState wl = m("kitty_wall"), pk = v(Blocks.PINK_CONCRETE); w.set(x, 0, z, BEDROCK); w.fill(x, 1, F + 26, z, STONE); if (a < 0 || b < 0 || a > 17 || b > 14) { if (a > -4 && b > -4 && a < 22 && b < 19) w.fill(x, F - 3, F + 9, z, pk); return; }
            // 客廳(0-9,0-8) 電腦角落、廚房(10-17,0-6)、餐桌包廂、臥室(0-7,9-14)、空的主臥(9-17,8-14)
            boolean e = a == 0 || b == 0 || a == 17 || b == 14, in = a == 10 && b < 8 || b == 8 || a == 8 && b > 8; w.fill(x, F - 3, F - 1, z, pk); w.set(x, F, z, a > 10 && b < 8 ? fm(a + b, 2) == 0 ? WHITE : v(Blocks.PINK_CONCRETE) : m("kitty_carpet")); w.fill(x, F + 5, F + 9, z, pk); w.set(x, F + 5, z, WHITE);
            if (e || in) { w.fill(x, F + 1, F + 4, z, wl); if (a == 10 && (b == 4 || b == 5) || b == 8 && (a == 4 || a == 12 || a == 13)) w.fill(x, F + 1, F + 3, z, AIR); else if (e && fm(a + b, 5) == 2 && !(a == 0 && b == 0)) w.fill(x, F + 2, F + 3, z, m("painted_window")); else if (k < 0.12) w.set(x, F + 3, z, m("kitty_poster")); return; } w.fill(x, F + 1, F + 4, z, AIR);
            if (a == 5 && b == 4 || a == 14 && b == 4 || a == 4 && b == 11 || a == 13 && b == 11) w.set(x, F + 5, z, v(Blocks.PEARLESCENT_FROGLIGHT)); if (a < 10 && b < 8) { if (a == 1 && b == 1) { w.set(x, F + 1, z, m("table_white")); w.set(x, F + 2, z, m("old_computer")); } else if (a == 1 && b == 2) w.set(x, F + 1, z, seat("seat_wood", N)); else if (b == 1 && a > 3 && a < 7) w.set(x, F + 1, z, v(Blocks.PINK_WOOL)); else if (b == 6 && a > 3 && a < 7) w.set(x, F + 1, z, a == 5 ? m("static_tv") : v(Blocks.WHITE_TERRACOTTA)); else if (a == 9 && b == 7) w.set(x, F + 1, z, m("teddy_bear")); return; }
            if (a > 10 && b < 8) { if (b == 1 && a < 15) { w.set(x, F + 1, z, a == 12 ? v(Blocks.SMOKER) : v(Blocks.PINK_GLAZED_TERRACOTTA)); w.set(x, F + 3, z, v(Blocks.PINK_TERRACOTTA)); } else if (a == 16 && b == 1) w.fill(x, F + 1, F + 2, z, m("magnet_fridge")); else if (a == 16 && b > 3 && b < 7 || a == 14 && b > 3 && b < 7) w.set(x, F + 1, z, v(Blocks.PINK_WOOL)); else if (a == 15 && b == 5) w.set(x, F + 1, z, m("table_white")); return; }
            if (a < 8) { if (a > 0 && a < 4 && b == 13) w.set(x, F + 1, z, m("teddy_bear")); else if (a == 6 && (b == 13 || b == 12)) w.set(x, F + 1, z, bed(Blocks.PINK_BED, S, b == 13)); else if (a == 7 && b > 10) w.fill(x, F + 1, F + 4, z, b == 11 ? v(Blocks.PINK_WOOL) : AIR); else if (a == 5 && b == 13) w.fill(x, F + 1, F + 2, z, m("toy_box")); else if (a == 1 && b == 9) w.chest(x, F + 1, z, EAST, h(seed, x, z, 9961)); return; }
            if (Math.hypot(a - 14, b - 12) < 1.5) w.set(x, F + 1, z, a == 14 && b == 12 ? v(Blocks.PINK_CARPET) : half(Blocks.CHERRY_SLAB, false)); if (a == 10 && b == 12) who(w, x, F + 1, z, "kitty_shadow");
        }
    }

    /** 上帝之手的血城：紅磚的哥德城市、血河，和掛著「心臟」玻璃窗的大教堂。 */
    static final class L977 extends Kit4 {
        static final int P = 440, B = 40;
        L977() { super("level_977"); }
        static int riv(int x) { return 330 + (int) (Math.sin(x * 6.2832 / P) * 22); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 160, F + 1, fd(z, P) * P + 283); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P), b = fm(z, P); double k = u(seed, x, z, 9970); w.fill(x, 1, F - 1, z, STONE); w.set(x, 0, z, BEDROCK); w.set(x, F, z, k < 0.75 ? m("stained_cobble") : COBBLE); int r = Math.abs(b - riv(x)); if (r < 13) { if (r > 10) { w.set(x, F + 1, z, m("ruby_brick")); return; } boolean br = fm(a, 110) < 9; w.fill(x, F - 5, F, z, AIR); w.fill(x, F - 6, F - 3, z, r > 9 ? m("ruby_brick") : v(Blocks.RED_CONCRETE)); if (r <= 9) w.fill(x, F - 5, F - 3, z, WATER); if (r <= 9) w.set(x, F - 2, z, v(Blocks.RED_STAINED_GLASS)); if (br) { w.set(x, F, z, m("ruby_brick")); if (fm(a, 110) == 0 || fm(a, 110) == 8) w.set(x, F + 1, z, v(Blocks.NETHER_BRICK_WALL)); if (r > 7) w.fill(x, F - 2, F, z, m("ruby_brick")); } return; }
            int p = a - 160, q = b - 160; if (Math.abs(p) < 74 && q > -110 && q < 118) { cathedral(w, x, z, p, q, k, seed); return; }
            int ca = fm(a, B), cb = fm(b, B); if (ca < 7 || cb < 7) { if (k > 0.993) w.set(x, F + 1, z, m("bone_sea_skull")); if (ca == 6 && cb == 6) { w.fill(x, F + 1, F + 5, z, v(Blocks.POLISHED_BLACKSTONE_WALL)); w.set(x, F + 6, z, LANTERN); } return; }
            // 擠在一起的高窄房子，陡屋頂、老虎窗、尖塔
            int i = fd(x, B), j = fd(z, B), s = fm(ca - 7, 11), t = cb - 7, c = fd(ca - 7, 11), t2 = fm(t, 17), row = t / 17; if (t2 == 16 || t > 32) { return; } int hh = 14 + ri(seed, i * 3 + c, j * 2 + row, 9971, 20), rf = 11 - Math.abs(s - 5) * 2; if (row > 1) return; boolean e = s == 0 || s == 10 || t2 == 0 || t2 == 15, wreck = u(seed, i * 3 + c, j * 2 + row, 9972) < 0.2; int top = wreck ? F + 5 + (int) (nn(seed, x, z, 6, 9973) * 12) : F + hh; BlockState wl = u(seed, i * 3 + c, j * 2 + row, 9974) < 0.65 ? m("ruby_brick") : v(Blocks.NETHER_BRICKS); w.set(x, F, z, PLANK);
            if (e) { w.fill(x, F + 1, top + (wreck ? 0 : (s == 0 || s == 10) ? 1 : rf), z, wl); boolean fr = t2 == 0 || t2 == 15; if (fr && fm(s, 5) > 1 && s != 5) for (int y = F + 7; y < top - 2; y += 6) { w.fill(x, y, y + 2, z, u(seed, x, y * 31 + z, 9975) < 0.3 ? v(Blocks.ORANGE_STAINED_GLASS) : BLACK); } if (fr && s == 5) { w.fill(x, F + 1, F + 3, z, AIR); if (!wreck) w.fill(x, top + 3, top + 5, z, v(Blocks.RED_STAINED_GLASS)); } if (fr && (s == 0 || s == 10) && !wreck) w.fill(x, top + 1, top + 6, z, v(Blocks.NETHER_BRICK_WALL)); } else { for (int y = F + 6; y < top; y += 6) if (!(s == 1 && t2 == 1)) w.set(x, y, z, PLANK); if (s == 1 && t2 == 1) w.fill(x, F + 1, top - 2, z, ladder(EAST)); else if (k < 0.03) w.set(x, F + 1, z, v(Blocks.BARREL)); if (s == 5 && t2 == 8) w.set(x, F + 5, z, HUNG); if (s == 9 && t2 == 8 && u(seed, i, j, 9976) < 0.3) w.chest(x, F + 1, z, WEST, h(seed, x, z, 9977)); } if (!wreck) { int R = Math.max(0, rf); w.fill(x, top + Math.max(0, R - 1), top + R, z, v(Blocks.DEEPSLATE_TILES)); }
        }

        private static void cathedral(Writer w, int x, int z, int p, int q, double k, long seed) {
            int ap = Math.abs(p); w.set(x, F, z, k < 0.4 ? m("stained_cobble") : v(Blocks.POLISHED_BLACKSTONE)); boolean tr = Math.abs(q + 40) < 15 && ap < 60, body = ap < 38 && q > -92 && q < 84 || tr; int sx = ap - 27, sq = q - 90; double t = Math.max(Math.abs(sx), Math.abs(sq)); if (t < 11) { int H = 96; if (t > 7 || t > 6 && fm(p + q, 4) == 0) { w.fill(x, F + 1, F + H, z, m("ruby_brick")); int o = Math.abs(sx) > Math.abs(sq) ? sq : sx; if (Math.abs(o) < 3 && t > 7) for (int y = 24; y < H - 12; y += 24) w.fill(x, F + y, F + y + gothic(o, 2.5, 13), z, v(Blocks.RED_STAINED_GLASS)); } w.set(x, F + H, z, v(Blocks.NETHER_BRICKS)); w.fill(x, F + H + 1, F + H + (int) ((11 - t) * 5.4), z, v(Blocks.DEEPSLATE_TILES)); if (Math.abs(sx) > 8 && Math.abs(sq) > 8) w.fill(x, F + H, F + H + 18, z, v(Blocks.NETHER_BRICK_WALL)); return; }
            if (!body) { int fb = fm(q, 15); if (ap >= 38 && ap < 56 && fb < 3 && q > -90 && q < 78 && !(Math.abs(q + 40) < 18)) { int hh = 46 - (ap - 38) * 2; w.fill(x, F + hh - 8, F + hh, z, v(Blocks.NETHER_BRICKS)); if (ap > 50) w.fill(x, F + 1, F + hh + 8, z, m("ruby_brick")); } return; }
            boolean nave = ap < 17 || tr && Math.abs(q + 40) < 14; int H = nave ? 66 : 32; boolean e = tr && ap >= 38 ? ap > 57 || Math.abs(q + 40) > 12 : ap > 35 && !(tr && Math.abs(q + 40) < 13) || q < -89 || q > 81; w.set(x, F, z, fm(fd(p, 2) + fd(q, 2), 2) == 0 ? v(Blocks.RED_NETHER_BRICKS) : BLACK); int d = tr && ap >= 17 ? Math.abs(q + 40) : ap, roof = nave ? F + H + 2 + Math.max(0, 17 - d) : F + H + Math.max(0, 38 - ap) / 2; w.fill(x, roof, roof + 1, z, v(Blocks.DEEPSLATE_TILES));
            if (e) { w.fill(x, F + 1, roof - 1, z, m("ruby_brick")); if (q > 81 && ap < 6) w.fill(x, F + 1, F + gothic(p, 5.5, 10), z, AIR); if (q > 81 && ap < 17) for (int y = 26; y < 57; y++) { double rr = Math.hypot(p, y - 41); if (rr < 14) w.set(x, F + y, z, rr < 12.6 ? m("heart_glass") : v(Blocks.NETHER_BRICKS)); } else if (q > -89 && fm(q, 15) > 5 && fm(q, 15) < 12) w.fill(x, F + 7, F + 7 + gothic(fm(q, 15) - 8, 3.4, 15), z, v(Blocks.RED_STAINED_GLASS)); return; }
            if (nave && !tr || ap < 17) { int v0 = F + 46 + gothic(ap, 17, 0); w.fill(x, v0, v0 + 1, z, v(Blocks.NETHER_BRICKS)); } else if (!nave) { int v0 = F + 22 + gothic(Math.abs(ap - 26), 9.5, 0); w.fill(x, Math.min(v0, F + 31), Math.min(v0, F + 31) + 1, z, v(Blocks.NETHER_BRICKS)); }
            if (ap > 14 && ap < 21 && !tr) { int c = fm(q, 15); if (ap == 17) w.fill(x, F + 24, F + H, z, c > 4 && c < 11 ? v(Blocks.RED_STAINED_GLASS) : m("ruby_brick")); if (pillar(w, x, z, ap - 17, c > 7 ? c - 15 : c, 2, F + 1, F + 26, v(Blocks.RED_NETHER_BRICKS), Blocks.RED_NETHER_BRICK_WALL, v(Blocks.POLISHED_BLACKSTONE))) return; }
            if (Math.abs(p) < 2 && Math.abs(q + 40) < 2) { w.set(x, F, z, m("drop_hatch")); return; } if (ap == 8 && fm(q, 15) == 8) hang(w, x, z, F + 50, 26, SOUL); if (q < -70 && ap < 14) { int s = Math.min(5, -70 - q); w.fill(x, F + 1, F + s, z, v(Blocks.POLISHED_BLACKSTONE)); if (Math.abs(p) < 4 && q == -80) w.set(x, F + s + 1, z, v(Blocks.RED_WOOL)); if (q < -85) w.fill(x, F + 10, F + 40, z, m("heart_glass")); } else if (ap > 3 && ap < 13 && q > -10 && q < 60 && fm(q, 4) == 0) w.set(x, F + 1, z, seat("seat_wood", N)); else if (ap < 3 && q < 70) w.set(x, F, z, v(Blocks.RED_WOOL)); if (ap == 30 && q == -60) w.chest(x, F + 1, z, S, h(seed, x, z, 9978));
        }
    }

    /** 奧克斯旅店：一間沒有盡頭的七〇年代大旅館。 */
    static final class L979 extends Kit4 {
        static final int P = 260, FH = 7, N0 = 9;
        L979() { super("level_979"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 130, F + 1, fd(z, P) * P + 162); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 130, b = fm(z, P) - 130, ad = Math.abs(a), bd = Math.abs(b), i = fd(x, P), j = fd(z, P); double k = u(seed, x, z, 9980); w.fill(x, 1, F - 1, z, STONE); w.set(x, 0, z, BEDROCK); BlockState wl = m("ox_wallpaper"), ct = m("ox_carpet"); w.set(x, F, z, ct); w.fill(x, F + N0 * FH + 8, F + N0 * FH + 10, z, v(Blocks.BROWN_TERRACOTTA));
            // 大廳：62×84、挑高到頂，環著一圈圈的走廊，中央是大吊燈和樓梯
            if (ad <= 32 && bd <= 42) { int H = N0 * FH + 8; boolean e = ad == 32 || bd == 42; w.set(x, F, z, ad < 5 && b > -20 ? ct : m("ox_marble")); w.set(x, F + H - 1, z, fm(a, 4) == 0 || fm(b, 4) == 0 ? v(Blocks.STRIPPED_DARK_OAK_WOOD) : m("ox_gold")); if (e) { w.fill(x, F + 1, F + H, z, wl); int o = ad == 32 ? b : a; if (fm(o, 14) == 0) w.fill(x, F + 1, F + H, z, v(Blocks.STRIPPED_DARK_OAK_WOOD)); if (b == 42 && a == 0) { exit(w, x, F + 1, z, "metal"); } else if (ad == 32 && Math.abs(b) < 6 || b == -42 && ad < 5) w.fill(x, F + 1, F + 5, z, AIR); for (int f = 1; f < N0; f++) if (Math.abs(fm(o, 14) - 7) < 3) w.fill(x, F + f * FH + 1, F + f * FH + 3, z, AIR); return; }
                for (int f = 1; f < N0; f++) if (ad > 27 || bd > 37) { w.set(x, F + f * FH, z, ct); if (ad == 28 && bd < 38 || bd == 38 && ad < 28) w.set(x, F + f * FH + 1, z, v(Blocks.DARK_OAK_FENCE)); if (fm(a + b, 12) == 0 && (ad == 30 || bd == 40)) w.set(x, F + f * FH - 1, z, v(Blocks.OCHRE_FROGLIGHT)); } if (ad == 28 && fm(b, 18) == 0 || bd == 38 && ad == 14) w.fill(x, F + 1, F + H - 2, z, v(Blocks.STRIPPED_DARK_OAK_WOOD));
                double r = Math.hypot(a, b - 6); for (int t = 0; t < 4; t++) if (Math.abs(r - (13 - t * 3)) < 0.8) { w.set(x, F + 30 + t * 4, z, v(Blocks.GOLD_BLOCK)); w.set(x, F + 31 + t * 4, z, v(Blocks.OCHRE_FROGLIGHT)); w.set(x, F + 29 + t * 4, z, v(Blocks.YELLOW_STAINED_GLASS)); } if (r < 0.8) w.fill(x, F + 30, F + H - 2, z, CHAIN); if (b < -20 && b > -38 && ad < 8) { int s = Math.min(FH, -20 - b); w.fill(x, F + 1, F + s, z, v(Blocks.STRIPPED_DARK_OAK_WOOD)); if (s < FH) w.set(x, F + s, z, stairs(Blocks.DARK_OAK_STAIRS, N)); else w.set(x, F + s, z, ct); w.fill(x, F + s + 1, F + s + 4, z, AIR); if (ad == 7) w.set(x, F + s + 1, z, v(Blocks.DARK_OAK_FENCE)); return; } if (a > 15 && a < 25 && b == 30) w.set(x, F + 1, z, m("oak_panel")); if (a == 20 && b == 32) who(w, x, F + 1, z, "service_fly"); if (ad > 14 && ad < 22 && bd < 14 && fm(b, 9) == 4) w.set(x, F + 1, z, fm(a, 3) == 0 ? m("table_wood") : seat("seat_red", S)); if (ad == 26 && fm(b, 12) == 6) w.set(x, F + 1, z, v(Blocks.POTTED_FERN)); return; }
            // 一樓的四個大廳：餐廳（西）、泳池健身房（東）、電影院（北）、小賭場（南）
            boolean west = a < -36 && a > -100 && bd < 40, east = a > 36 && a < 100 && bd < 40, north = b < -48 && ad < 40 && b > -110, south = b > 48 && ad < 40 && b < 110;
            if (west || east || north || south) { int p = west ? a + 99 : east ? a - 37 : a + 39, q = west || east ? b + 39 : north ? b + 109 : b - 49, W1 = west || east ? 62 : 78, D1 = west || east ? 78 : 60, H = 2 * FH - 1; boolean e = p == 0 || q == 0 || p == W1 || q == D1; w.fill(x, F + H, F + H + 1, z, v(Blocks.STRIPPED_DARK_OAK_WOOD)); if (e) { w.fill(x, F + 1, F + H, z, wl); int o = west || east ? b : a; if ((west && p == W1 || east && p == 0 || north && q == D1 || south && q == 0) && Math.abs(o) < 6) w.fill(x, F + 1, F + 5, z, AIR); return; }
                if (west) { w.set(x, F + H, z, m("ox_gold")); int c = fm(p, 9), d = fm(q, 9); if (c == 4 && d == 4) w.set(x, F + 1, z, m("table_wood")); else if (Math.abs(c - 4) + Math.abs(d - 4) == 1) w.set(x, F + 1, z, seat("seat_red", c > 4 ? WEST : c < 4 ? EAST : d > 4 ? N : S)); else if (c == 0 && d == 0 && k < 0.5) who(w, x, F + 1, z, "service_fly"); }
                else if (east) { if (fm(p, 12) == 6 && fm(q, 12) == 6) w.set(x, F + H, z, LAMP); if (p > 12 && p < 50 && q > 12 && q < 50) { w.set(x, F, z, WATER); w.fill(x, F - 3, F - 1, z, WATER); w.set(x, F - 4, z, v(Blocks.LIGHT_BLUE_CONCRETE)); if (p == 13 || q == 13 || p == 49 || q == 49) w.fill(x, F - 4, F, z, WHITE); } else { w.set(x, F, z, v(Blocks.WHITE_TERRACOTTA)); if (q > 56 && fm(p, 7) == 3 && fm(q, 6) == 2) w.fill(x, F + 1, F + 2, z, IRON); } }
                else if (north) { w.set(x, F + H, z, BLACK); if (q == 3 && p > 12 && p < 66) w.fill(x, F + 3, F + H - 2, z, m("blank_screen")); else if (q > 12 && q < 52 && fm(q, 3) == 0 && Math.abs(p - 39) > 2 && p > 8 && p < 70) w.set(x, F + 1, z, seat("seat_red", N)); }
                else { if (fm(p, 13) == 6 && fm(q, 13) == 6) w.set(x, F + H, z, m("ox_gold")); int c = fm(p, 13), d = fm(q, 13); if (q > 32 && c > 3 && c < 9 && d > 4 && d < 8) w.set(x, F + 1, z, m("ox_pool_table")); else if (q > 32 && c == 6 && d == 6) w.set(x, F + 6, z, HUNG); else if (q < 30 && fm(p, 3) == 1 && fm(q, 8) == 3) w.fill(x, F + 1, F + 2, z, m("slot_machine")); else if (q < 30 && fm(p, 3) == 1 && fm(q, 8) == 4) w.set(x, F + 1, z, seat("seat_red", N)); else if (p == 70 && q == 4) w.chest(x, F + 1, z, S, h(seed, x, z, 9981)); }
                for (int f = 2; f < N0; f++) rooms(w, x, z, a, b, f, i, j, k, wl, ct, seed); return; }
            for (int f = 0; f < N0; f++) rooms(w, x, z, a, b, f, i, j, k, wl, ct, seed);
        }

        private void rooms(Writer w, int x, int z, int a, int b, int f, int i, int j, double k, BlockState wl, BlockState ct, long seed) {
            int y = F + f * FH, ca = fm(x, 26), cb = fm(z, 13); boolean rot = nn(seed, x + f * 300, z, 60, 9982) > 0.74; w.set(x, y, z, ct); if (f == N0 - 1) w.set(x, y + FH, z, v(Blocks.BROWN_TERRACOTTA)); if (rot) wl = m("scorched_wall"); boolean cross = fm(z, 52) < 4;
            if (ca < 4 || cross) { w.set(x, y + FH - 1, z, v(Blocks.STRIPPED_DARK_OAK_WOOD)); if ((ca == 1 && cb == 6 || cross && fm(z, 52) == 1 && fm(x, 13) == 6) && !(rot && k < 0.8)) w.set(x, y + FH - 1, z, v(Blocks.OCHRE_FROGLIGHT)); if (rot && k < 0.05) w.set(x, y + 1, z, m("despair_ooze")); if (ca == 2 && fm(z, 52) == 2) { w.fill(x, y + 1, y + (f == N0 - 1 ? 1 : FH), z, ladder(S)); } if (ca == 2 && fm(z, 52) == 1) w.fill(x, y + 1, y + FH - 1, z, v(Blocks.STRIPPED_DARK_OAK_WOOD)); return; }
            int p = ca < 15 ? ca - 4 : 25 - ca, q = cb; if (p == 0 || q == 0 || ca == 15 || fm(z, 52) == 4) { w.fill(x, y + 1, y + FH - 1, z, wl); if (p == 0 && q == 6 && fm(z, 52) != 4) { if (u(seed, x + f * 9, z, 9983) < 0.6) w.fill(x, y + 1, y + 2, z, AIR); else putDoor(w, x, y + 1, z, v(Blocks.DARK_OAK_DOOR).setValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.HORIZONTAL_FACING, ca < 15 ? EAST : WEST)); } return; }
            if (p == 6 && q == 6) w.set(x, y + FH - 1, z, rot ? BLACK : v(Blocks.OCHRE_FROGLIGHT)); Direction hd = ca < 15 ? EAST : WEST; if ((q == 3 || q == 4) && (p == 8 || p == 9)) w.set(x, y + 1, z, bed(Blocks.ORANGE_BED, hd, p == 9)); else if (q == 11 && p > 6) w.set(x, y + 1, z, p == 8 ? m("static_tv") : m("oak_panel")); else if (p == 2 && q == 11 && u(seed, x + f, z, 9984) < 0.08) w.chest(x, y + 1, z, N, h(seed, x + f, z, 9985)); else if (rot && k < 0.1) w.set(x, y + 1, z, m("despair_ooze"));
        }
    }

    /** 記憶閣樓：斜屋頂底下，堆滿被忘記的人的東西。 */
    static final class L980 extends Kit4 {
        static final int P = 38, L = 64;
        L980() { super("level_980"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 19, F + 10, fd(z, L) * L + 30); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, P), a = fm(x, P) - 19, ad = Math.abs(a), b = fm(z, L), j = fd(z, L), Y = F + 9; double k = u(seed, x, z, 9990), n = nn(seed, x, z, 8, 9991); BlockState wd = m("attic_board"), pl = m("popcorn_plaster"); w.set(x, 0, z, BEDROCK); w.fill(x, 1, F - 1, z, STONE); int rf = Y + 2 + (19 - ad); w.fill(x, rf, F + 36, z, wd);
            // 樓下的走廊：米色爆米花牆，掛歪的畫
            w.set(x, F, z, v(Blocks.DARK_OAK_PLANKS)); w.fill(x, F + 1, Y - 1, z, pl); boolean hall = ad < 3 || b > 28 && b < 33; if (hall) { w.fill(x, F + 1, F + 5, z, AIR); if (ad < 3 && fm(b, 16) == 8 && a == 0 || ad > 2 && b == 30 && fm(a, 9) == 0) w.set(x, F + 6, z, m("dim_bulb")); } else if ((ad == 3 && !(b > 27 && b < 34) || (b == 28 || b == 33) && ad > 3) && k < 0.3) w.set(x, F + 2 + (int) (k * 7), z, k < 0.05 ? m("faint_mirror") : m("crooked_frame")); if (ad == 3 && b == 12 && u(seed, i, j, 9992) < 0.35) exit(w, x, F + 1, z, "wooden");
            // 閣樓
            w.set(x, Y, z, wd); w.fill(x, Y + 1, rf - 1, z, AIR); boolean hatch = a == 2 && b == 30; if (fm(b, 8) == 0) { if (rf - 1 > Y) w.set(x, rf - 1, z, v(Blocks.STRIPPED_SPRUCE_LOG)); if (ad < 11) w.set(x, Y + 10, z, v(Blocks.STRIPPED_SPRUCE_LOG)); } if (hatch) { w.fill(x, F + 1, Y, z, ladder(WEST)); w.fill(x, Y + 1, Y + 2, z, AIR); return; } if (a == 3 && b == 30) w.fill(x, F + 1, Y - 1, z, pl); if (a == 0 && fm(b, 16) == 0) { w.fill(x, Y + 13, rf - 1, z, CHAIN); w.set(x, Y + 12, z, m("dim_bulb")); } if (ad > 17) { w.fill(x, Y + 1, rf, z, wd); return; }
            if (Math.hypot(a - 2, b - 30) < 3) return; boolean lane = Math.abs(a + (int) (Math.sin(z * 0.17) * 5)) < 2 || fm(b, 21) < 2; if (!lane && n > 0.4) { int hh = Math.min(rf - Y - 2, 1 + (int) ((n - 0.4) * 11 + k * 1.6)); for (int y = 0; y < hh; y++) w.set(x, Y + 1 + y, z, u(seed, x, z * 40 + y, 9993) < 0.62 ? m("memory_box") : u(seed, x, z * 40 + y, 9994) < 0.6 ? m("cardboard") : wd); if (k > 0.86 && hh < rf - Y - 2) w.set(x, Y + 1 + hh, z, k > 0.96 ? m("disc_trophy") : k > 0.92 ? m("teddy_bear") : m("child_drawing")); return; } if (lane) { if (k < 0.012) w.set(x, Y + 1, z, m("scattered_paper")); return; } if (k < 0.012) w.set(x, Y + 1, z, v(Blocks.COBWEB)); else if (k > 0.996) w.chest(x, Y + 1, z, N, h(seed, x, z, 9995)); else if (k > 0.99) w.set(x, Y + 1, z, m("old_mattress"));
        }
    }

    /** 怠惰者的噩夢：淡紫霧氣裡的陶土小路。遠山上睡著一隻巨大的樹懶玩偶。 */
    static final class L986 extends Kit4 {
        static final int P = 620;
        L986() { super("level_986"); }
        static double road(int x, int z) { return Math.abs(fm(x, P) - 310 - Math.sin(z * 6.2832 / P) * 44 - Math.sin(z * 6.2832 * 3 / P) * 15); }
        static int g(long seed, int x, int z) { double d = road(x, z), m = Math.max(0, d - 90) / 90; return F + 6 + (int) (nn(seed, x, z, 26, 10001) * Math.min(5, d * 0.4) + m * m * (22 + nn(seed, x, z, 60, 10002) * 46)); }
        @Override public BlockPos spawn(int x, int z, long seed) { int Z = fd(z, P) * P + 40, X = fd(x, P) * P + 310 + (int) (Math.sin(Z * 6.2832 / P) * 44 + Math.sin(Z * 6.2832 * 3 / P) * 15); return at(X, g(seed, X, Z) + 1, Z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int g = g(seed, x, z); double d = road(x, z), k = u(seed, x, z, 10000); terr(w, x, z, g, d < 3.4 ? k < 0.12 ? MUD : m("clay_path") : k < 0.5 ? GRASS : k < 0.94 ? v(Blocks.PODZOL) : m("clay_path"), v(Blocks.DIRT));
            // 樹懶：趴在兩座山中間，臉朝著路
            int a = fm(x, P) - 505, b = fm(z, P) - 330; if (Math.abs(a) < 62 && Math.abs(b) < 62) { int y0 = g(seed, x - a - 20, z - b) + 6; double body = Math.hypot(a - 14, b / 1.15); ball(w, x, z, body, 38, y0 + 14, m("sloth_fur")); double head = Math.hypot(a + 26, b); if (head < 23) { ball(w, x, z, head, 23, y0 + 24, m("sloth_fur")); int uu = (int) Math.sqrt(529 - head * head); for (int y = y0 + 24 - uu; y <= y0 + 24 + uu; y++) { double fy = y - y0 - 24; double f2 = Math.hypot(b, fy); boolean skin = a + 26 < -Math.sqrt(Math.max(0, 420 - f2 * f2)); if (skin && f2 < 17) { boolean eye = Math.abs(fy - 3) < 1 && Math.abs(Math.abs(b) - 8) < 4, patch = Math.hypot(Math.abs(b) - 9, (fy - 2) * 1.3) < 6, nose = Math.hypot(b, (fy + 4) * 1.4) < 3.4; w.set(x, y, z, eye || nose ? BLACK : patch ? v(Blocks.BROWN_WOOL) : m("sloth_cream")); } } } for (int s = -1; s < 2; s += 2) { double arm = Math.hypot((a + 22) / 1.8, b - s * 30); ball(w, x, z, arm, 10, y0 + 4, a < -34 ? m("sloth_cream") : m("sloth_fur")); } if (body < 38 || head < 23) return; }
            if (Outdoor2.tree(w, x, z, g, 10, 21, 0.7, Blocks.CHERRY_LOG, leaf(Blocks.CHERRY_LEAVES), seed, 10004, (s, t) -> road(s, t) < 6 || Math.abs(fm(s, P) - 505) < 66 && Math.abs(fm(t, P) - 330) < 64 ? -60 : g(seed, s, t))) return;
            // 樹枝上掛的布，和空中的泡泡
            if (k < 0.006 && d > 5) { int y = g + 6 + (int) (k * 1500); w.fill(x, y, y + 3, z, dye(seed, x, z, 10007, Blocks.MAGENTA_WOOL, Blocks.PURPLE_WOOL, Blocks.PINK_WOOL, Blocks.WHITE_WOOL)); } else if (k > 0.9975) w.set(x, g + 4 + ri(seed, x, z, 10008, 12), z, v(Blocks.PINK_STAINED_GLASS)); else if (k > 0.9) w.set(x, g + 1, z, k > 0.98 ? v(Blocks.PINK_TULIP) : v(Blocks.SHORT_GRASS));
            // 那棵看起來怪怪的樹
            int ox = fm(x, 155) - 80, oz = fm(z, 155) - 75; double or = Math.hypot(ox, oz); if (or < 11 && d > 8 && Math.abs(a) > 75) { int y = g(seed, x - ox, z - oz); if (or < 2.4) w.fill(x, y - 2, y + 17, z, m("cloth_bark")); if (or > 1.6 && or < 9 && (Math.abs(ox) < 1 || Math.abs(oz) < 1)) w.fill(x, y + 11 + (int) (or / 2), y + 12 + (int) (or / 2), z, m("cloth_bark")); if (or > 5 && or < 9 && (Math.abs(ox) < 1 || Math.abs(oz) < 1) && fm(ox + oz, 2) == 0) w.fill(x, y + 9, y + 11, z, v(Blocks.PURPLE_WOOL)); }
        }
    }

    /** 靜止之火：同一間木屋廚房的一張張快照，季節和天氣都不一樣，人卻永遠不動。 */
    static final class L988 extends Kit4 {
        static final int P = 74;
        L988() { super("level_988"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 37, F + 7, fd(z, P) * P + 41); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, P), j = fd(z, P), a = fm(x, P) - 37, b = fm(z, P) - 37, season = ri(seed, i, j, 10020, 4), snap = ri(seed, i, j, 10021, 9); double k = u(seed, x, z, 10022); int m = Math.max(Math.abs(a), Math.abs(b)), G0 = F + 6; w.set(x, 0, z, BEDROCK); if (m >= 36) { w.fill(x, 1, 170, z, m("home_sky")); if (Math.abs(a) < 2 || Math.abs(b) < 2) w.fill(x, G0 + 1, G0 + 3, z, AIR); return; }
            int g = G0 + (int) (Math.max(0, m - 14) * 0.12 * nn(seed, x, z, 20, 10023) * 4); if (Math.abs(a) < 3 || Math.abs(b) < 3) g = G0; BlockState top = season == 0 ? GRASS : season == 1 ? k < 0.3 ? v(Blocks.YELLOW_TERRACOTTA) : GRASS : season == 2 ? k < 0.4 ? v(Blocks.COARSE_DIRT) : v(Blocks.PODZOL) : v(Blocks.SNOW_BLOCK); terr(w, x, z, g, top, v(Blocks.DIRT));
            if (Math.abs(a) < 7 && Math.abs(b) < 6) { kitchen(w, x, z, a, b, G0, season, snap, k, seed); return; }
            if (snap == 1 && a > 14 && a < 18 && b > 12 && b < 19) { int p = a - 15, q = b - 13; if (p >= 0 && p < 3) { w.set(x, G0 + 1, z, p != 1 && (q == 1 || q == 4) ? m("tire") : m("green_pickup")); if (q > 0 && q < 3) w.set(x, G0 + 2, z, v(Blocks.LIGHT_GRAY_STAINED_GLASS)); } w.fill(x, Math.min(g, G0), G0, z, top); return; }
            if (season == 3 && a > -24 && a < -12 && b > 10 && b < 22) { int p = a + 23, q = b - 11; w.fill(x, Math.min(g, G0), G0, z, v(Blocks.SNOW_BLOCK)); w.fill(x, G0 + 1, g, z, AIR); if (Math.hypot(p - 8, q - 8) < 1.7) { w.fill(x, 8, G0, z, AIR); w.fill(x, 8, 11, z, WATER); return; } if (Math.hypot(p - 8, q - 8) < 3) w.set(x, G0, z, v(Blocks.SAND)); if (p < 6 && q < 6) { boolean e = p == 0 || p == 5 || q == 0; w.set(x, G0 + 4, z, v(Blocks.SPRUCE_PLANKS)); if (e) w.fill(x, G0 + 1, G0 + 3, z, v(Blocks.SPRUCE_LOG)); else if (p == 2 && q == 2) w.chest(x, G0 + 1, z, S, h(seed, x, z, 10024)); } return; }
            if (Math.abs(a) < 4 || Math.abs(b) < 4) { if (b > 5 && Math.abs(a) < 2) w.set(x, g, z, GRAVEL); return; } if (Outdoor2.tree(w, x, z, g, 14, 9, 0.6, Blocks.SPRUCE_LOG, season == 3 ? AIR : season == 2 ? m("maple_leaves") : leaf(Blocks.OAK_LEAVES), seed, 10025, (s, t) -> { int c = fm(s, P) - 37, d = fm(t, P) - 37; return Math.max(Math.abs(c), Math.abs(d)) > 30 || Math.abs(c) < 11 && Math.abs(d) < 10 || Math.abs(c) < 5 || Math.abs(d) < 5 || c > 10 && c < 22 && d > 8 && d < 24 || c < -8 && c > -28 && d > 6 && d < 26 ? -60 : G0 + (int) (Math.max(0, Math.max(Math.abs(c), Math.abs(d)) - 14) * 0.12 * nn(seed, s, t, 20, 10023) * 4); })) return; if (season < 2 && k > 0.85) w.set(x, g + 1, z, k > 0.98 ? v(Blocks.POPPY) : v(Blocks.SHORT_GRASS));
        }

        private void kitchen(Writer w, int x, int z, int a, int b, int y, int season, int snap, double k, long seed) {
            boolean e = Math.abs(a) == 6 || Math.abs(b) == 5; w.set(x, y, z, fm(a + b, 2) == 0 ? v(Blocks.WHITE_TERRACOTTA) : m("cabin_board")); w.set(x, y + 5, z, m("cabin_board")); w.set(x, y + 6 + (5 - Math.abs(b)) / 2, z, v(Blocks.DARK_OAK_PLANKS)); if (Math.abs(a) == 6) w.fill(x, y + 6, y + 6 + (5 - Math.abs(b)) / 2, z, v(Blocks.SPRUCE_LOG)); if (e) { w.fill(x, y + 1, y + 4, z, m("cabin_board")); if (b == 5 && a == 0) w.fill(x, y + 1, y + 2, z, AIR); else if (b == -5 && Math.abs(a) < 4 && a != 0 || Math.abs(a) == 6 && Math.abs(b) < 2) w.fill(x, y + 2, y + 3, z, PANE); if (b == -5 && a == 0) w.set(x, y + 4, z, m("clock_face")); return; }
            if (b == -4) { if (a == -5) w.fill(x, y + 1, y + 2, z, m("fridge_photos")); else if (a < 3) { w.set(x, y + 1, z, a == -2 ? v(Blocks.SMOKER) : a == 0 ? v(Blocks.WATER_CAULDRON).setValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.LEVEL_CAULDRON, 3) : v(Blocks.WHITE_TERRACOTTA)); if (snap == 2 && a == 2) w.set(x, y + 2, z, m("still_burger")); } } else if (a == 5 && b < 2) w.fill(x, y + 1, y + 2, z, m("china_cabinet")); else if (Math.abs(a) < 2 && b > -1 && b < 2) { w.set(x, y + 1, z, m("table_wood")); } else if (Math.abs(a) == 2 && (b == 0 || b == 1)) w.set(x, y + 1, z, seat("seat_wood", a > 0 ? WEST : EAST)); if (a == -2 && b == -2 && snap < 7) who(w, x, y + 1, z, "jane_smith"); if (a == 3 && b == 3 && snap > 1) who(w, x, y + 1, z, "john_smith"); if (a == -4 && b == 3 && season == 3) w.set(x, y + 1, z, v(Blocks.CAMPFIRE)); if (a == 0 && b == 0) w.set(x, y + 4, z, HUNG);
        }
    }

    /** 哦，天穹大人：像桌布一樣的綠草坡，頭上那片天恨著你。 */
    static final class L989 extends Kit4 {
        static final int P = 900;
        L989() { super("level_989"); }
        static int g(long seed, int x, int z) { double n = nn(seed, x, z, 150, 10040), m = nn(seed, x, z, 60, 10041); double g = F + 8 + n * n * 62 + m * 9; int a = fm(x, P) - 450, b = fm(z, P) - 330; double d = Math.max(Math.abs(a), Math.abs(b)), f = Math.min(1, Math.max(0, (d - 34) / 30)); return (int) (F + 24 + (g - F - 24) * f); }
        @Override public BlockPos spawn(int x, int z, long seed) { int X = fd(x, P) * P + 450, Z = fd(z, P) * P + 460; return at(X, g(seed, X, Z) + 1, Z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int g = g(seed, x, z); double k = u(seed, x, z, 10042); terr(w, x, z, g, GRASS, v(Blocks.DIRT)); 
            // 雷打過的焦坑、火龍捲燒出來的長疤
            int ci = fd(x, 70), cj = fd(z, 70), cx = ci * 70 + 15 + ri(seed, ci, cj, 10043, 40), cz = cj * 70 + 15 + ri(seed, ci, cj, 10044, 40); double r = Math.hypot(x - cx, z - cz), R = 3 + u(seed, ci, cj, 10045) * 7; if (u(seed, ci, cj, 10046) < 0.5 && r < R) { int dp = (int) ((R - r) * 0.7); w.fill(x, g - dp, g, z, AIR); w.set(x, g - dp - 1, z, k < 0.5 ? v(Blocks.BLACKSTONE) : k < 0.8 ? v(Blocks.COARSE_DIRT) : v(Blocks.MAGMA_BLOCK)); return; } if (u(seed, ci, cj, 10046) < 0.5 && r < R + 2) w.set(x, g, z, v(Blocks.COARSE_DIRT));
            if (Math.abs(nn(seed, x, z, 170, 10047) - 0.5) < 0.012) { w.set(x, g, z, k < 0.6 ? v(Blocks.BLACK_CONCRETE_POWDER) : v(Blocks.COARSE_DIRT)); return; }
            // 被掀掉的基地：最後幾間屋子、菜園、一排排墓碑
            int a = fm(x, P) - 450, b = fm(z, P) - 330; if (Math.max(Math.abs(a), Math.abs(b)) < 34) { int p = fm(a + 34, 23), q = fm(b + 34, 23), i = fd(a + 34, 23), j = fd(b + 34, 23); if (i == 1 && j == 2) { if (fm(p, 3) == 1 && fm(q, 4) == 1) w.set(x, g + 1, z, v(Blocks.COBBLESTONE_WALL)); return; } if (i == 1 && j == 1) { if (q > 3 && q < 18 && p > 3 && p < 18) { w.set(x, g, z, fm(q, 4) == 0 ? WATER : v(Blocks.FARMLAND)); if (fm(q, 4) != 0 && k < 0.35) w.set(x, g + 1, z, v(Blocks.WHEAT)); } return; } if (p > 1 && q > 1 && p < 17 && q < 15) { boolean e = p == 2 || p == 16 || q == 2 || q == 14; double nn0 = nn(seed, x, z, 5, 10048); w.set(x, g, z, k < 0.7 ? v(Blocks.SPRUCE_PLANKS) : v(Blocks.COARSE_DIRT)); if (e) { int hh = (int) (nn0 * 8 - 1); if (hh > 0 && !(q == 14 && p == 9)) w.fill(x, g + 1, g + hh, z, k < 0.8 ? v(Blocks.SPRUCE_LOG) : v(Blocks.COAL_BLOCK)); } else if (p == 4 && q == 4) w.chest(x, g + 1, z, S, h(seed, x, z, 10049)); else if (k < 0.05) w.set(x, g + 1, z, v(Blocks.COBBLESTONE)); else if (p == 12 && q == 5) w.set(x, g + 1, z, m("old_mattress")); } return; }
            if (k > 0.985) w.set(x, g + 1, z, k > 0.995 ? v(Blocks.DANDELION) : v(Blocks.OXEYE_DAISY)); else if (k > 0.72) w.set(x, g + 1, z, v(Blocks.SHORT_GRASS));
        }
    }

    private NineHundreds6() {}
}
