package dev.backrooms.gen;

import static dev.backrooms.gen.G.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** Level 841–854。 */
final class EightHundreds3 {
    /** Planum 841：大理石的家。嗡嗡的交談聲不是燈發出來的。 */
    static final class L841 extends Kit4 {
        static final int C = 46, H = 30;
        L841() { super("level_841"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, C) * C + 23, F + 1, fd(z, C) * C + 38); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, C), j = fd(z, C), a = fm(x, C), b = fm(z, C), p = a - 23, q = b - 23, m = Math.max(Math.abs(p), Math.abs(q)); double k = u(seed, x, z, 9100), r = Math.hypot(p, q); BlockState mb = m("planum_marble");
            w.fill(x, 1, F, z, mb); w.fill(x, F + H, F + H + 6, z, mb); w.set(x, F, z, fm(x, 4) == 0 || fm(z, 4) == 0 ? v(Blocks.POLISHED_GRANITE) : mb);
            boolean wx = a < 3 || a > C - 4, wz = b < 3 || b > C - 4; if (wx || wz) { int c = wx ? q : p; int op = wx && wz ? -1 : round(c, 7.5, 13); w.fill(x, F + 1, F + H - 1, z, mb); if (op > 0 && u(seed, wx ? (a < 3 ? i : i + 1) : i, wz ? (b < 3 ? j : j + 1) : j, wx ? 9101 : 9102) < 0.8) w.fill(x, F + 1, F + op, z, AIR); else if (!(wx && wz) && (a == 2 || b == 2 || a == C - 4 || b == C - 4) && Math.abs(c) == 12) { w.fill(x, F + 2, F + 3, z, AIR); w.set(x, F + 2, z, m("marble_bust")); } return; }
            int coff = Math.max(0, m - 14); w.fill(x, F + H - 1 - coff, F + H - 1, z, fm(p, 5) == 0 || fm(q, 5) == 0 ? mb : AIR);
            // 每一間正中央的大雕像：披著長袍、低著頭的巨人
            boolean weeper = u(seed, i, j, 9103) < 0.09; int kind = ri(seed, i, j, 9104, 4);
            if (r < 7) { if (m < 6) w.fill(x, F + 1, F + 3, z, m == 5 ? v(Blocks.SMOOTH_SANDSTONE) : mb); if (kind != 3 || weeper) { for (int t = 4; t < 24; t++) { double fold = 0.35 * Math.sin(Math.atan2(q, p) * 9), R = t < 15 ? 4.6 - t * 0.07 + fold : t < 19 ? 4.2 - Math.abs(t - 16) * 0.5 : t < 20 ? 1.4 : 0; boolean on = Math.hypot(p, q * 1.25) < R; if (t >= 19) on |= Math.sqrt(p * p + (q - 0.8) * (q - 0.8) + (t - 21) * (t - 21) * 0.8) < 2.4; if (t > 10 && t < 17 && kind == 1 && Math.abs(p - 4) < 2 && Math.abs(q - (t - 10) * 0.5) < 2) on = true; if (weeper && t > 16 && t < 22 && Math.abs(Math.abs(p) - 2) < 1.5 && Math.abs(q - 3) < 1.5) on = true; if (on) w.set(x, F + t, z, fold > 0.2 && t < 15 ? v(Blocks.SMOOTH_SANDSTONE) : weeper && q > 2 && t < 21 && Math.abs(p) == 1 ? BLACK : mb); } } if (r < 6.5) return; }
            // 牆邊的小雕像與它們頭上的燈
            for (int s = 0; s < 4; s++) { int sx = s % 2 == 0 ? -14 : 14, sz = s < 2 ? -14 : 14, dp = Math.abs(p - sx), dq = Math.abs(q - sz); if (dp < 2 && dq < 2) { w.fill(x, F + 1, F + 2, z, mb); if (dp + dq == 0) { double t = u(seed, i * 4 + s, j, 9105); if (t < 0.3) w.set(x, F + 3, z, m("marble_bust")); else { boolean wp = t > 0.94; w.set(x, F + 3, z, m(wp ? "marble_weeper_lo" : "marble_elder_lo")); w.set(x, F + 4, z, m(wp ? "marble_weeper" : "marble_elder")); } } return; } if (dp + dq == 2 && dp == 2 && p * sx < 196) { w.fill(x, F + 10, F + H - 1, z, CHAIN); w.set(x, F + 9, z, m("sodium_lamp")); } }
            if (p == 0 && (q == 10 || q == -10)) { w.fill(x, F + 13, F + H - 1, z, CHAIN); w.set(x, F + 12, z, m("sodium_lamp")); } if (u(seed, i, j, 9106) < 0.14 && a == 5 && b == 5) { w.set(x, F + 1, z, mb); w.set(x, F + 2, z, m("marble_switch")); return; }
            if (k < 0.006) w.set(x, F + 1, z, half(Blocks.SMOOTH_SANDSTONE_SLAB, false)); if (a == 40 && b == 40 && u(seed, i, j, 9107) < 0.2) w.chest(x, F + 1, z, WEST, h(seed, x, z, 9108));
        }
    }

    /** 海闊天空：一間連著一間的劇院。有的燒過，有一間被修成了電影院。 */
    static final class L848 extends Kit4 {
        static final int A = 96, B = 132, H = 44;
        L848() { super("level_848"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, A) * A + 48, F + 19, fd(z, B) * B + 112); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, A), j = fd(z, B), a = fm(x, A), b = fm(z, B), p = a - 48, q = b; double k = u(seed, x, z, 9120), t = u(seed, i, j, 9121); boolean burnt = t < 0.16, movie = t > 0.84; int o = Math.abs(p);
            BlockState wl = burnt ? m("scorched_wall") : movie ? BLACK : m("deco_plaster"), fl = burnt ? m("soot_debris") : m("theatre_carpet"); w.fill(x, 1, F + H + 8, z, burnt ? v(Blocks.DEEPSLATE_BRICKS) : m("deco_plaster"));
            // 後台走廊（z 0..9）：道具、立體模型、玻璃門和粉紅樓梯
            if (b < 10) { w.set(x, F, z, v(Blocks.SPRUCE_PLANKS)); if (b == 0 || b == 9) { boolean dr = b == 9 ? o == 30 || o == 31 : false; if (b == 9) w.fill(x, F, F + 5, z, v(Blocks.WHITE_TERRACOTTA)); if (dr || b == 0 && o == 44) w.fill(x, F + 1, F + 3, z, AIR); if (b == 0 && fm(a, 17) == 9) w.set(x, F + 3, z, k < 0.6 ? m("frown_drawing") : m("sky_poster")); return; } w.fill(x, F + 1, F + 5, z, AIR); w.set(x, F + 6, z, fm(a, 11) == 5 && b == 5 && (!burnt || k < 0.3) ? LAMP : v(Blocks.WHITE_TERRACOTTA)); boolean room = fm(a, 24) == 0 && b < 7; if (room) { w.fill(x, F + 1, F + 5, z, v(Blocks.WHITE_TERRACOTTA)); return; }
                int s = fm(a, 24), kind = ri(seed, i * 4 + a / 24, j, 9122, 7); if (kind == 0 && u(seed, i, j, 9123) < 0.35 && s == 12 && b == 1) exit(w, x, F + 1, z, "glass"); else if (kind == 1 && s > 8 && s < 13 && b < 5) { w.fill(x, F - 5, F, z, AIR); w.set(x, F - b, z, m("pink_step")); w.fill(x, F - 6, F - b - 1, z, m("pink_step")); if (b == 4) w.fill(x, F - 4, F, z, AIR); if (b == 4) w.set(x, F - 4, z, m("pink_step")); } else if (kind < 4 && b < 4) { if (s == 5 || s == 18) w.set(x, F + 1, z, m("paper_polyhedron")); if (s == 8 && b == 2) w.set(x, F + 1, z, m("child_drawing")); if (s == 14 && b < 3) w.fill(x, F + 1, F + 3, z, m("stage_curtain")); if (s == 11 && b == 1) w.set(x, F + 1, z, m("pale_prop")); } else if (s == 4 && b == 2) w.chest(x, F + 1, z, S, h(seed, x, z, 9124)); else if (k < 0.02) w.set(x, F + 1, z, m("cardboard")); return; }
            // 大廳外側的走道（|p| > 42）往前後左右都能走
            if (o > 41) { if (b == 131 && o == 44) { w.fill(x, F + 1, F + 19, z, ladder(p > 0 ? WEST : EAST)); w.fill(x, F + 20, F + 22, z, AIR); return; } boolean aisle = o < 47 && o > 42; int y = F + (b > 116 ? 18 : b < 36 ? 0 : Math.min(18, (b - 36) * 18 / 78)); if (aisle && b > 9 && b < 131) { w.fill(x, y + 1, y + 6, z, AIR); w.set(x, y, z, fl); if (fm(b, 13) == 6) w.set(x, y + 6, z, burnt ? m("dim_bulb") : m("deco_light")); } if (o >= 47 && b > 119 && b < 125) { w.fill(x, F + 19, F + 23, z, AIR); w.set(x, F + 18, z, fl); } if (o == 42 && (b > 117 && b < 124 || b > 31 && b < 36)) { w.fill(x, y + 1, y + 4, z, AIR); w.set(x, y, z, fl); } return; }
            if (b > 129) return;
            // 舞台
            if (b < 34) { boolean st = o < 26; if (!st || b == 10) { w.fill(x, F + 1, F + 36, z, b == 10 && st ? m("grey_boards") : wl); if (!st && o > 28 && o < 33) { w.fill(x, F + 1, F + 4, z, AIR); w.set(x, F, z, v(Blocks.SPRUCE_PLANKS)); } if (!st && b == 33 && o > 26 && o < 38 && !burnt) { int c = fm(o - 26, 3); if (c == 0) w.fill(x, F + 4, F + 34, z, m("deco_light")); } if (b == 33 && o > 28 && o < 33) w.fill(x, F + 1, F + 4, z, AIR); return; }
                w.fill(x, F, F + 3, z, v(Blocks.DARK_OAK_PLANKS)); w.fill(x, F + 4, F + 30, z, AIR); if (o == 25 && b > 11 && b < 32) w.fill(x, F + 1, F + 6, z, b < 20 ? AIR : v(Blocks.DARK_OAK_PLANKS)); if (movie && b == 28 && o < 23) w.fill(x, F + 7, F + 27, z, m("blank_screen")); else if (!movie && !burnt && b == 14) w.fill(x, F + 4, F + 30, z, m("stage_curtain")); if (!movie && b == 32) { int dr = (int) (o < 10 ? 2 : 2 + (o - 10) * (o - 10) / 9.0); if (!burnt) w.fill(x, F + 30 - Math.min(26, dr), F + 30, z, m("stage_curtain")); } if (!movie && b > 15 && b < 30 && o < 20) { if (fm(x, 9) == 3 && fm(z, 7) == 2 && k < 0.5) w.fill(x, F + 4, F + 4 + ri(seed, x, z, 9125, 4), z, m(burnt ? "scorched_wall" : k < 0.25 ? "paper_polyhedron" : "pale_prop")); if (fm(x, 13) == 6 && b == 20) w.set(x, F + 4, z, m("frown_drawing")); } if (!burnt && b == 24 && fm(p, 8) == 0) w.set(x, F + 29, z, m("deco_light")); if (o > 21 && b > 11 && b < 19) { w.fill(x, F + 1, F + 3, z, AIR); w.fill(x, F + 1, F + 25 - o, z, v(Blocks.DARK_OAK_PLANKS)); } return; }
            // 觀眾席：一排一排往上
            int row = (b - 36) / 3, y = b < 36 ? F : Math.min(F + 18, F + 1 + row * 18 / 26), cur = (int) (o * o / 260.0); w.set(x, y, z, fl); int ceil = F + H - (int) (o * o / 120.0) - (fm(b, 22) < 2 ? 2 : 0); w.fill(x, y + 1, ceil, z, AIR); if (fm(b, 22) < 2 && !burnt && !movie) w.set(x, ceil, z, m("deco_light")); if (!burnt && fm(p, 9) == 4 && fm(b, 9) == 4) w.set(x, ceil, z, movie ? m("dim_bulb") : m("deco_light")); if (burnt && fm(p, 18) == 4 && fm(b, 18) == 4) w.set(x, ceil, z, m("dim_bulb"));
            if (o == 41) { w.fill(x, y + 1, ceil, z, wl); if (b > 117 && b < 124 || b > 33 && b < 36) w.fill(x, y + 1, y + 4, z, AIR); if (burnt && fm(b, 19) == 5) w.set(x, y + 3, z, m("partygoer_scrawl")); else if (!burnt && fm(b, 12) == 0) w.set(x, y + 9, z, m("deco_light")); return; }
            if (b >= 36 && b < 114 && fm(b - 36 + cur, 3) == 1 && o != 12 && o != 13 && o < 39 && !(burnt && k < 0.45)) w.set(x, y + 1, z, burnt ? half(Blocks.POLISHED_BLACKSTONE_SLAB, false) : seat("seat_red", N)); if (b >= 36 && (o == 12 || o == 13) && fm(b, 9) == 0 && !burnt) w.set(x, y, z, m("deco_light"));
            // 樓座
            if (b > 88) { int by = F + 26 + (b - 88) / 4; if (by < ceil - 5) { w.fill(x, F + 24, by, z, wl); w.set(x, by, z, fl); if (b == 89) w.fill(x, F + 24, by + 1, z, m(burnt ? "scorched_wall" : movie ? "beige_wall" : "deco_light")); else if (fm(b, 4) == 2) w.set(x, by + 1, z, burnt ? AIR : seat("seat_red", N)); if (fm(a, 12) == 6 && fm(b, 14) == 4) w.set(x, F + 24, z, burnt ? m("dim_bulb") : m("deco_light")); } }
            if (!burnt && !movie && p == 0 && b == 70) { w.fill(x, ceil - 8, ceil, z, CHAIN); } if (!burnt && !movie && Math.hypot(p, b - 70) < 5) { w.set(x, ceil - 9, z, m("deco_light")); if (Math.hypot(p, b - 70) < 3) w.set(x, ceil - 11, z, m("deco_light")); } if (burnt && k < 0.02) w.set(x, y + 1, z, m("ruin_concrete"));
        }
    }

    /** 相接操場：森林裡一座又一座一模一樣的遊樂場，靠一公里長的小徑相連。 */
    static final class L850 extends Kit4 {
        static final int P = 340;
        L850() { super("level_850"); }
        static double path(long s, int x, int z) { int a = fm(x, P) - 170, b = fm(z, P) - 170; double wob = (nn(s, x, z, 70, 9140) - 0.5) * 46; double r = Math.hypot(a, b); double f = Math.min(1, Math.max(0, (r - 30) / 50)); return Math.min(Math.abs(a + wob * f), Math.abs(b + wob * f)); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 158, F + 1, fd(z, P) * P + 182); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, P), j = fd(z, P), a = fm(x, P) - 170, b = fm(z, P) - 170, m = Math.max(Math.abs(a), Math.abs(b)); double k = u(seed, x, z, 9142), r = Math.hypot(a, b), d = path(seed, x, z); w.fill(x, 1, F - 1, z, DIRT); w.set(x, 0, z, BEDROCK); w.set(x, F, z, GRASS);
            if (r < 46) { play(w, x, z, a, b, k, seed); return; }
            // 死胡同：從小徑岔出去、突然就沒了
            int da = a - 90, db = b; boolean spur = Math.abs(da) < 2 && b > 0 && b < 62, spur2 = Math.abs(b + 100) < 2 && a > 0 && a < 74; if (spur || spur2) { w.set(x, F, z, k < 0.7 ? GRAVEL : v(Blocks.COARSE_DIRT)); return; }
            if (da > 1 && da < 12 && Math.abs(b - 60) < 2) { w.set(x, F, z, v(Blocks.PODZOL)); return; } if (Math.abs(a - 72) < 2 && b > -112 && b < -101) { w.set(x, F, z, v(Blocks.PODZOL)); return; }
            // 流氓小屋和指回操場的紅箭頭
            int hp = a + 118, hq = b + 96; if (u(seed, i, j, 9143) < 0.6 && hp > -9 && hq > -9 && hp < 17 && hq < 20) { if (cottage(w, x, z, hp, hq, 9, 10, F, 3, m("rogue_cabin"), v(Blocks.DARK_OAK_PLANKS), v(Blocks.DARK_OAK_PLANKS), v(Blocks.BLACK_STAINED_GLASS))) { if (hp == 2 && hq == 2) w.chest(x, F + 1, z, S, h(seed, x, z, 9144)); if (hp == 5 && hq == 3) w.set(x, F + 1, z, m("cipher_envelope")); } if (hp == 4 && hq == 14) w.set(x, F + 1, z, m("red_arrow")); return; }
            if (d < 2) { w.set(x, F, z, k < 0.75 ? GRAVEL : v(Blocks.COARSE_DIRT)); return; }
            if (d < 3 && fm(x + z, 74) == 0) { w.fill(x, F + 1, F + 5, z, v(Blocks.IRON_BARS)); w.set(x, F + 6, z, m("pale_lamp")); return; }
            if (Outdoor2.tree(w, x, z, F, 6, 22, 0.75, Blocks.SPRUCE_LOG, leaf(Blocks.SPRUCE_LEAVES), seed, 9145, (s, t) -> { int c = fm(s, P) - 170, e = fm(t, P) - 170; return Math.hypot(c, e) < 50 || path(seed, s, t) < 4 || Math.abs(c - 90) < 5 && e > -3 && e < 66 || c > 88 && c < 106 && Math.abs(e - 60) < 5 || Math.abs(e + 100) < 6 && c > -3 && c < 78 || Math.abs(c - 72) < 5 && e < -96 && e > -116 || c > -130 && c < -98 && e > -108 && e < -74 ? -60 : F; })) return;
            if (k > 0.55) w.set(x, F + 1, z, k > 0.9 ? v(Blocks.FERN) : v(Blocks.SHORT_GRASS)); else if (k < 0.01) w.set(x, F + 1, z, v(Blocks.DEAD_BUSH));
        }

        private void play(Writer w, int x, int z, int a, int b, double k, long seed) {
            boolean pit = Math.abs(a - 8) < 19 && Math.abs(b + 4) < 15; BlockState t = m("playground_teal"); if (pit) { boolean e = Math.abs(a - 8) == 18 || Math.abs(b + 4) == 14; w.set(x, F, z, e ? v(Blocks.OAK_PLANKS) : m("playground_mulch")); } else if (Math.abs(a) < 2 || Math.abs(b) < 2) w.set(x, F, z, GRAVEL); else if (k > 0.8) w.set(x, F + 1, z, v(Blocks.SHORT_GRASS));
            int p = a, q = b + 8; if (p >= 0 && p < 5 && q >= 0 && q < 5) { boolean c = (p == 0 || p == 4) && (q == 0 || q == 4), e = p == 0 || p == 4 || q == 0 || q == 4; w.set(x, F + 4, z, m("metal_grating")); if (c) w.fill(x, F + 1, F + 8, z, t); else if (e && !(p == 4 && q == 2) && !(q == 0 && p == 2)) w.set(x, F + 5, z, IRON); w.set(x, F + 9, z, c || e ? t : v(Blocks.GREEN_CONCRETE)); if (q == 0 && p == 2) w.fill(x, F + 1, F + 4, z, ladder(N)); }      // 塔
            if (q == 2 && p >= 5 && p < 13) { int y = F + 4 - (p - 5) / 2; w.set(x, Math.max(F + 1, y), z, half(Blocks.SMOOTH_STONE_SLAB, fm(p, 2) == 1)); } if ((q == 1 || q == 3) && p >= 5 && p < 11) w.set(x, F + 5 - (p - 5) / 2, z, t);      // 溜滑梯
            if (p > 14 && p < 25 && q == 8) { if (p == 15 || p == 24) w.fill(x, F + 1, F + 5, z, t); w.set(x, F + 6, z, t); if (p == 18 || p == 21) w.fill(x, F + 2, F + 5, z, CHAIN); if (p == 18 || p == 21) w.set(x, F + 1, z, half(Blocks.POLISHED_BLACKSTONE_SLAB, true)); }     // 鞦韆
            if (Math.hypot(p + 5, q - 9) < 2.5) w.set(x, F + 1, z, half(Blocks.RED_SANDSTONE_SLAB, false)); if (p == -5 && q == 9) w.fill(x, F + 1, F + 3, z, t); if (Math.hypot(p - 20, q) < 3.5 && Math.hypot(p - 20, q) > 2.4) w.fill(x, F + 1, F + 1 + (Math.abs(p - 20) < 2 ? 3 : 2), z, IRON);      // 旋轉盤、攀爬架
            if (a == -22 && b == 4) { w.fill(x, F + 1, F + 9, z, v(Blocks.GRAY_CONCRETE)); w.set(x, F + 10, z, m("pale_lamp")); } if ((a == -21 || a == -20) && b == 4) w.set(x, F + 10, z, m("pale_lamp")); if (b == 20 && (a == -14 || a == -13 || a == 14 || a == 15)) w.set(x, F + 1, z, seat("seat_wood", N)); if (a == 4 && b == 5) w.set(x, F + 1, z, m("cipher_envelope")); if (a == 24 && b == -20) w.chest(x, F + 1, z, WEST, h(seed, x, z, 9146));
        }
    }

    /** 零售療法：百貨公司疊著百貨公司，只有手扶梯連著。離起點越遠越不對勁。 */
    static final class L852 extends Kit4 {
        static final int P = 128, SZ = 108, FH = 10, N0 = 22, MID = 11;
        L852() { super("level_852"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 30, 6 + MID * FH + 1, fd(z, P) * P + 60); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, P), j = fd(z, P), a = fm(x, P), b = fm(z, P); double k = u(seed, x, z, 9160); w.fill(x, 1, 240, z, m("dept_wall"));
            if (a >= SZ || b >= SZ) {      // 牆的外面：暗層
                boolean mx = a >= SZ, mz = b >= SZ; int c = mx ? a - SZ : b - SZ; boolean cor = c > 7 && c < 13; for (int f = 0; f < N0; f++) { int y = 6 + f * FH; if (cor || mx && mz) { w.set(x, y, z, m("splinter_wall")); w.fill(x, y + 1, y + 7, z, c == 8 && !mz && fm(b, 9) == 4 || c == 8 && !mx && fm(a, 9) == 4 ? m("amber_strip") : AIR); w.set(x, y + 8, z, m("splinter_wall")); if (c == 12 && u(seed, x + f, z, 9161) < 0.01) w.chest(x, y + 1, z, WEST, h(seed, x, z, 9162 + f)); } else if (c == 7 || c == 13) w.fill(x, y, y + 8, z, m("splinter_wall")); if (mx && b > 86 && b < 89 && c < 8 && fm(f, 3) == 1) { w.set(x, y, z, m("splinter_wall")); w.fill(x, y + 1, y + 3, z, AIR); } } return;
            }
            boolean e = a == 0 || b == 0 || a == SZ - 1 || b == SZ - 1;
            for (int f = 0; f < N0; f++) { int y = 6 + f * FH, far = Math.abs(f - MID); double wrong = u(seed, i * 31 + f, j, 9171) * far / 9.0; boolean promo = far > 3 && u(seed, i * 31 + f, j, 9172) < 0.16; BlockState wl = wrong > 0.45 ? dye(seed, i * 31 + f, j, 9173, Blocks.LIME_TERRACOTTA, Blocks.PINK_CONCRETE, Blocks.CYAN_TERRACOTTA, Blocks.ORANGE_CONCRETE, Blocks.PURPLE_TERRACOTTA) : m("dept_wall");
                if (e) { w.fill(x, y, y + FH - 1, z, wl); if (a == SZ - 1 && b > 86 && b < 89 && fm(f, 3) == 1) w.fill(x, y + 1, y + 3, z, AIR); continue; }
                boolean tile = a > 40 && a < 70 || b > 44 && b < 64; w.set(x, y, z, tile ? (wrong > 0.6 && fm(a + b, 4) < 2 ? wl : v(Blocks.SMOOTH_QUARTZ)) : wrong > 0.7 ? m("purple_carpet") : m("dept_carpet")); w.fill(x, y + 1, y + 7, z, AIR); w.set(x, y + 8, z, fm(a, 7) < 2 && fm(b, 12) > 3 && !(wrong > 0.5 && u(seed, a / 7 + f * 9, b / 12, 9174) < 0.5) ? LAMP : WHITE); w.set(x, y + 9, z, WHITE);
                // 中庭的手扶梯：上行在西、下行在東，隔層反向
                int p = a - 46, q = f % 2 == 0 ? b - 46 : 63 - b; boolean pit = p >= 0 && p < 18 && q >= 0 && q < 18; if (pit) { int lane = p >= 3 && p < 6 ? 0 : -1;
                    if (lane == 0 && q > 2 && q < 14) { int h2 = Math.min(FH, q - 2); if (f < N0 - 1) { w.fill(x, y + 1, y + h2 - 1, z, m("escalator_chrome")); w.set(x, y + h2, z, q > 12 ? m("escalator_chrome") : stairs(Blocks.POLISHED_ANDESITE_STAIRS, f % 2 == 0 ? S : N)); w.fill(x, y + h2 + 1, y + FH + 4, z, AIR); } }
                    if (f > 0) { int bq = 17 - q; if (p >= 3 && p < 6 && bq > 2 && bq < 13) { w.set(x, y + bq - 12, z, stairs(Blocks.POLISHED_ANDESITE_STAIRS, f % 2 == 0 ? N : S)); w.fill(x, y + bq - 11, y + 4, z, AIR); } if (p >= 2 && p < 7 && bq > 1 && bq < 14 && !(p >= 3 && p < 6)) w.set(x, y + 1, z, v(Blocks.BLACK_STAINED_GLASS_PANE)); if (p >= 3 && p < 6 && bq == 1) w.set(x, y + 1, z, v(Blocks.BLACK_STAINED_GLASS_PANE)); } if (p >= 2 && p < 7 && (f > 0 || q > 0)) continue; }
                if (!pit && fm(a, 18) == 9 && fm(b, 18) == 9) { w.fill(x, y + 1, y + 7, z, fm(a / 18 + b / 18, 3) == 0 ? v(Blocks.RED_CONCRETE) : wl); if (k < 0.7) w.set(x, y + 3, z, m("final_sale_sign")); continue; }
                // 空貨架、收銀台、電腦區、電梯
                if (a > SZ - 12 && b < 12) { int s = a - (SZ - 12), t = b; if (s == 0 && t < 11 || t == 11) { w.fill(x, y + 1, y + 8, z, wl); if (t == 11 && (s == 5 || s == 6)) { w.fill(x, y + 1, y + 3, z, AIR); } if (t == 11 && (s == 4 || s == 7)) w.fill(x, y + 1, y + 3, z, m("teal_lift_door")); } else if (s > 0 && t < 11) { w.set(x, y, z, m("carved_oak")); if (s == 1 && t > 3 && t < 8) w.set(x, y + 2, z, m("station_console")); if (s == 5 && t == 5) w.set(x, y + 8, z, k < 0.6 ? LAMP : m("dim_bulb")); if (s == 10 && t == 10) w.set(x, y + 1, z, m("teal_lift_door")); } continue; }
                if (tile) { if (b == 45 && fm(a, 26) < 5 && a < 40) w.set(x, y + 1, z, fm(a, 26) == 2 ? v(Blocks.SMOOTH_STONE) : m("oak_panel")); continue; }
                if (promo && a > 74 && a < 98 && b > 70 && b < 96) { if (fm(b, 6) == 2 && fm(a, 8) > 1) { w.fill(x, y + 1, y + 2, z, m("promo_rack")); } continue; }
                if (b > 66 && a < 38) { if (fm(b, 7) == 3 && fm(a, 5) == 2) { w.set(x, y + 1, z, m("table_wood")); w.set(x, y + 2, z, m("old_computer")); } continue; }
                if (fm(b, 6) == 3 && fm(a, 20) > 3 && b < 98 && a < 100 && a > 5) { w.fill(x, y + 1, y + (wrong > 0.55 && k < 0.2 ? 6 : 2), z, u(seed, x + f * 7, z, 9175) < 0.03 ? m("goods_1") : wrong > 0.55 && k < 0.1 ? m("glitch_noise") : m("empty_shelf")); continue; }
                double n = u(seed, x + f * 131, z - f * 17, 9176); if (n < 0.002) w.set(x, y + 1, z, m("shopping_cart")); else if (n < 0.003) w.set(x, y + 1, z, m("cardboard")); else if (wrong > 0.5 && n < 0.006) w.set(x, y + 1 + ri(seed, x, z, f, 6), z, m(n < 0.0045 ? "pale_prop" : "paper_polyhedron")); if (b == SZ - 4 && a == 30 && far > 2) w.chest(x, y + 1, z, Direction.NORTH, h(seed, x, z, 9190 + f));
            }
        }
    }

    /** 曲折死域：腐爛的綠地毯、褪色的黃牆。標誌指向的都是死路。 */
    static final class L853 extends Kit4 {
        static final int C = 7;
        L853() { super("level_853"); }
        static boolean solid(long s, int x, int z) {
            int i = fd(x, C), j = fd(z, C), a = fm(x, C), b = fm(z, C); if (a < 3 && b < 3) return true; if (a >= 3 && b >= 3) return false;
            return a < 3 ? u(s, i, j, 9200) < 0.46 : u(s, i, j, 9201) < 0.46;
        }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, C) * C + 5, F + 1, fd(z, C) * C + 5); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, C), j = fd(z, C), a = fm(x, C), b = fm(z, C); double k = u(seed, x, z, 9202); boolean s = solid(seed, x, z); w.fill(x, 1, F + 12, z, m("faded_wall")); int H = nn(seed, x, z, 40, 9203) > 0.72 ? 7 : 4;
            if (!s) { w.set(x, F, z, m("rot_carpet")); w.fill(x, F + 1, F + H, z, AIR); if (a == 5 && b == 5 && u(seed, i, j, 9204) < 0.7) w.set(x, F + H + 1, z, u(seed, i, j, 9205) < 0.75 ? LAMP : m("dim_bulb")); double t = u(seed, i, j, 9206); if (t < 0.1 && a > 2 && a < 6 && b > 2 && b < 6 && k < 0.8) w.set(x, F + 1, z, m("detergent_pool")); if (t > 0.9 && a == 4 && b == 4) w.set(x, F + H, z, m("green_exit")); if (t > 0.88 && t < 0.9 && a == 3 && b == 3) w.chest(x, F + 1, z, S, h(seed, x, z, 9207)); return; }
            // 牆上的門：大部分後面是笑魘，極少數刻著 351
            if (a >= 3 && b == 2 && a == 5 && !solid(seed, x, z + 1)) { double t = u(seed, i, j, 9208); if (t < 0.035) { exit(w, x, F + 1, z, "wooden"); w.set(x, F + 3, z, m("panel_351")); } else if (t < 0.2) w.fill(x, F + 1, F + 2, z, k < 0.5 ? m("smiler_door") : v(Blocks.SPRUCE_PLANKS)); }
        }
    }

    /** 家，甜蜜的家：燒掉的三層房子。白色的房間是牠猜出來的。 */
    static final class L854 extends Kit4 {
        static final int P = 170, W0 = 66, D0 = 52, FH = 9;
        L854() { super("level_854"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 85, F + 1 + 2 * FH, fd(z, P) * P + 92); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 85 + W0 / 2, b = fm(z, P) - 85 + D0 / 2; double k = u(seed, x, z, 9220); w.fill(x, 1, F - 1, z, m("soot_debris")); w.set(x, F, z, k < 0.1 ? m("ember_floor") : m("soot_debris"));
            if (a < 0 || b < 0 || a > W0 || b > D0) { double n = nn(seed, x, z, 12, 9221); int dd = Math.max(Math.max(-a, a - W0), Math.max(-b, b - D0)); w.fill(x, F + 1, F + (int) Math.max(0, (dd - 8) * 0.5 * n + (dd > 40 ? (dd - 40) * 3 : 0)), z, k < 0.2 ? m("scorched_wall") : m("soot_debris")); if (k < 0.004 && dd < 30) w.fill(x, F + 1, F + 3 + (int) (k * 1500), z, m("scorched_wall")); return; }
            boolean ext = a == 0 || b == 0 || a == W0 || b == D0;
            for (int f = 0; f < 3; f++) { int y = F + f * FH; double n = nn(seed, x + f * 400, z, 9, 9222 + f); boolean white = f == 2 && a > 22 && a < 45 && b > 14 && b < 40; BlockState wl = f == 2 ? (n > 0.5 ? m("scorched_yellow") : m("scorched_wall")) : m("scorched_wall");
                int gx = fm(a, 22), gz = fm(b, 13); boolean in = !ext && (gx == 0 || gz == 0 && a != 0); boolean gap = gx == 0 ? gz > 4 && gz < 8 : gx > 9 && gx < 13;
                if (f > 0) w.set(x, y, z, white ? v(Blocks.STRIPPED_BIRCH_WOOD) : n > 0.83 && !ext ? AIR : n > 0.6 ? m("soot_debris") : v(Blocks.DARK_OAK_PLANKS)); else w.set(x, y, z, n > 0.55 ? m("ember_floor") : m("soot_debris"));
                w.fill(x, y + 1, y + FH - 1, z, AIR);
                if (ext) { int c = a == 0 || a == W0 ? b : a; w.fill(x, y + 1, y + FH - 1, z, wl); if (fm(c, 11) > 3 && fm(c, 11) < 8) w.fill(x, y + 3, y + 5, z, v(Blocks.ORANGE_STAINED_GLASS)); if (f == 0 && b == D0 && a > 30 && a < 36) { w.fill(x, y + 1, y + 6, z, wl); if (a == 33) exit(w, x, y + 1, z, "dark_wood"); } continue; }
                // 樓梯
                int s0 = 46 + f * 5, s1 = s0 - 5; if (a > s0 && a < s0 + 4 && b > 14 && b < 26 && f < 2) { int t = b - 15; if (t < 9) { w.fill(x, y + 1, y + t + 1, z, v(Blocks.DARK_OAK_PLANKS)); w.set(x, y + t + 1, z, stairs(Blocks.DARK_OAK_STAIRS, S)); } } if (f > 0 && a > s1 && a < s1 + 4 && b > 14 && b < 24) { w.set(x, y, z, b == 23 ? stairs(Blocks.DARK_OAK_STAIRS, S) : AIR); if (b == 22) w.set(x, y - 1, z, stairs(Blocks.DARK_OAK_STAIRS, S)); if (b < 23) continue; }
                if (white) { boolean e = a == 23 || a == 44 || b == 15 || b == 39; if (e) { w.fill(x, y + 1, y + FH - 1, z, m("clean_plaster")); if (b == 15 && a > 31 && a < 36) w.fill(x, y + 1, y + 5, z, GLASS); if (b == 39 && (a == 33 || a == 34)) w.fill(x, y + 1, y + 3, z, AIR); if ((a == 23 || a == 44) && fm(b, 5) == 0) w.set(x, y + 3, z, WHITE); } w.set(x, y + FH - 1, z, fm(a, 7) == 5 && fm(b, 7) == 6 ? LAMP : m("clean_plaster")); continue; }
                if (in && !gap && n < 0.72 && !(a > 45 && a < 56 && b > 11 && b < 28)) { w.fill(x, y + 1, y + FH - 1 - (int) (n * 6), z, wl); continue; }
                // 壁爐
                if (f == 0 && Math.abs(a - 14) < 5 && b > 0 && b < 4) { boolean mouth = Math.abs(a - 14) < 3; if (mouth) { w.set(x, y, z, b == 1 ? v(Blocks.NETHERRACK) : m("clay_red_brick")); if (b == 1) w.set(x, y + 1, z, v(Blocks.FIRE)); w.fill(x, y + 4, y + FH - 1, z, b < 3 ? m("clay_red_brick") : AIR); } else w.fill(x, y + 1, y + FH - 1, z, b < 3 ? m("clay_red_brick") : AIR); continue; }
                if (f == 0) { double fire = nn(seed, x, z, 6, 9226); if (fire > 0.72 && b > 6 && !(Math.abs(a - 33) < 4)) { w.set(x, y, z, v(Blocks.NETHERRACK)); w.set(x, y + 1, z, v(Blocks.FIRE)); continue; } }
                if (f == 1 && a == 10 && b == 44) { w.set(x, y, z, m("soot_debris")); w.set(x, y + 1, z, m("the_woman_lo")); w.set(x, y + 2, z, m("the_woman")); continue; }
                if (f == 1 && a > 26 && a < 34 && b > 4 && b < 9) { if (k < 0.7) w.set(x, y + 1, z, a == 27 || a == 33 || b == 5 || b == 8 ? m("scorched_wall") : v(Blocks.GREEN_TERRACOTTA)); continue; }
                if (n > 0.8 && k < 0.6) w.fill(x, y + 1, y + 1 + (int) (k * 3), z, k < 0.3 ? m("soot_debris") : m("scorched_wall")); else if (k < 0.012) w.fill(x, y + 1, y + FH - 1, z, v(Blocks.DARK_OAK_LOG)); else if (f == 2 && k > 0.996) w.set(x, y + 1, z, m("teddy_bear")); if (f == 2 && a == 60 && b == 46) w.chest(x, y + 1, z, WEST, h(seed, x, z, 9227)); if (f < 2 && gx == 11 && gz == 6) w.set(x, y + FH - 1, z, f == 0 ? m("ember_floor") : m("dim_bulb"));
            }
            int top = F + 3 * FH, rk = Math.min(b, D0 - b) / 2; if (nn(seed, x, z, 10, 9228) < 0.62) w.fill(x, top + rk, top + rk + 1, z, ext && k < 0.5 ? AIR : m("scorched_wall")); if (!ext && fm(a, 9) == 0) w.set(x, top, z, v(Blocks.DARK_OAK_LOG));
        }
    }

    private EightHundreds3() {}
}
