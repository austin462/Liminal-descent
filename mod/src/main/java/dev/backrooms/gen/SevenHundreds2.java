package dev.backrooms.gen;

import static dev.backrooms.gen.G.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** Level 701–713。 */
/** Level 714–730。 */
final class SevenHundreds2 {
    /** 未來放克電台：地鐵站改成的錄音室。沿著長廊一直走，燈不會滅。 */
    static final class L714 extends Kit4 {
        static final int P = 260, Q = 46;
        L714() { super("level_714"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 16, F + 1, fd(z, Q) * Q + 22); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P), b = fm(z, Q), i = fd(x, P), j = fd(z, Q); double k = u(seed, x, z, 8400); w.fill(x, 1, F + 30, z, m("damp_concrete")); if (a < 34) {      // 休息室，拱頂還是以前的車站
                if (b < 4 || b > 40 || a < 2 || a > 32) { if (a > 32 && b > 19 && b < 26) { w.fill(x, F + 1, F + 4, z, AIR); w.set(x, F, z, m("casino_carpet")); } else w.fill(x, F + 1, F + 3, z, m("pixel_graffiti_" + ri(seed, fd(x, 3), fd(z, 3), 8401, 3))); return; }
                int top = F + round(b - 22, 19, 5); w.fill(x, F + 1, top, z, AIR); w.set(x, top + 1, z, m("kitchen_tile")); w.set(x, F, z, b < 12 ? m("damp_concrete") : a > 6 && a < 28 && b > 14 && b < 32 ? m("casino_carpet") : m("terrazzo")); if (b < 11) { w.fill(x, F - 1, F, z, AIR); w.set(x, F - 2, z, GRAVEL); if (b == 6 || b == 9) w.set(x, F - 1, z, v(Blocks.IRON_BLOCK)); if (b > 5 && b < 10 && a > 6 && a < 30) w.fill(x, F, F + 4, z, b == 6 || b == 9 || a == 7 || a == 29 ? m("pixel_graffiti_" + (a / 5 + b) % 3) : AIR); return; }
                if (a % 8 == 4 && b == 22) { hang(w, x, z, top, 5, a % 16 == 4 ? m("dance_floor_1") : m("dance_floor_2")); } if (b == 30 && a > 8 && a < 18) w.set(x, F + 1, z, seat("seat_red", N)); if (b == 26 && a > 10 && a < 16) w.set(x, F + 1, z, m("table_wood")); if (a == 26 && b > 27 && b < 37) { w.set(x, F + 1, z, m("carved_oak")); if (b == 32) w.set(x, F + 2, z, m("tea_set")); } if (a == 29 && b > 27 && b < 37) w.fill(x, F + 1, F + 3, z, m("bar_bottles")); if (a == 4 && b == 38) w.chest(x, F + 1, z, N, h(seed, x, z, 8402)); if (a == 3 && b > 16 && b < 20) w.set(x, F + 1, z, m("speaker_stack")); if (b == 39 && a % 6 == 3) w.fill(x, F + 1, F + 2, z, m("goods_1")); return; }
            if (a > 236) return; int d = b - 22; if (Math.abs(d) < 4 && a < 234) {      // 走廊
                w.set(x, F, z, Math.abs(d) < 2 ? m("casino_carpet") : m("terrazzo")); w.fill(x, F + 1, F + 5, z, AIR); if (Math.abs(d) == 3 && fm(a, 6) < 4) w.set(x, F + 5, z, m(a % 12 < 6 ? "dance_floor_1" : "dance_floor_2")); if (d == 0 && fm(a, 10) == 5) w.set(x, F + 6, z, LAMP); if (a == 233 && d == 0) { exit(w, x, F + 1, z, "metal"); w.fill(x, F + 3, F + 5, z, m("on_air_sign")); } else if (a == 233) w.fill(x, F + 1, F + 5, z, m("pixel_graffiti_1")); return; }
            int s = d > 0 ? d - 4 : -d - 4, r = fm(a - 34, 20), n = fd(a - 34, 20), kind = ri(seed, i * 31 + n, j * 2 + (d > 0 ? 1 : 0), 8403, 4); if (s > 14) return; if (s == 0) { w.fill(x, F + 1, F + 5, z, m("pixel_graffiti_" + ri(seed, a / 2, j, 8404, 3))); if (r > 6 && r < 15 && s == 0) w.fill(x, F + 2, F + 3, z, GLASS); if (r == 3) w.fill(x, F + 1, F + 2, z, AIR); if (r == 3) w.set(x, F + 3, z, m("on_air_sign")); return; } if (r == 0 || s == 14) { w.fill(x, F + 1, F + 5, z, m("acoustic_foam")); return; }
            w.set(x, F, z, kind == 1 ? PLANK : v(Blocks.PURPLE_WOOL)); w.fill(x, F + 1, F + 5, z, AIR); if (r % 6 == 4 && s % 5 == 3) w.set(x, F + 6, z, kind == 2 ? m("dance_floor_0") : LAMP);
            if (kind == 0) { if (s == 6 && r > 4 && r < 16) w.fill(x, F + 1, F + 5, z, r == 5 ? AIR : r > 6 ? s == 6 ? GLASS : AIR : m("acoustic_foam")); if (s == 4 && r > 7 && r < 14) w.set(x, F + 1, z, m("mixing_desk")); if (s == 3 && r == 10) w.set(x, F + 1, z, seat("seat_wood", d > 0 ? S : N)); if (s == 10 && r == 10) w.set(x, F + 1, z, m("studio_mic")); if (s == 12 && (r == 7 || r == 13)) w.fill(x, F + 1, F + 2, z, m("studio_monitor")); } else if (kind == 1) { if (s == 9 && r > 4 && r < 9) w.set(x, F + 1, z, m("piano_black")); if (s == 8 && r > 4 && r < 9) w.set(x, F + 1, z, m("piano_keys")); if (r == 13 && s == 9) w.set(x, F + 1, z, m("studio_mic")); if (s == 13 && r % 3 == 1) w.fill(x, F + 1, F + 2, z, m("speaker_stack")); } else if (kind == 2) { if (s == 12 && r > 2 && r < 18) w.fill(x, F + 1, F + 2, z, m("mixing_desk")); if (s == 13 && r > 2) w.fill(x, F + 1, F + 4, z, m("static_tv")); if (s == 10 && r % 5 == 2) w.set(x, F + 1, z, seat("seat_red", d > 0 ? S : N)); } else { if (s > 3 && s < 13 && r % 4 == 2) w.fill(x, F + 1, F + 3, z, m("sheet_folder")); if (r == 18 && s == 12 && k < 0.6) w.chest(x, F + 1, z, d > 0 ? N : S, h(seed, x, z, 8405)); }
        }
    }

    /** 癒傷：蠟筆畫出來的小鎮，畫的是你以前住過的地方。 */
    static final class L715 extends Kit4 {
        static final int P = 260, Y = F + 14;
        L715() { super("level_715"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 40, Y + 1, fd(z, P) * P + 38); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P), b = fm(z, P), i = fd(x, P), j = fd(z, P); double k = u(seed, x, z, 8410); terr(w, x, z, Y, GRASS, DIRT);
            if (a >= 30 && a < 52 && b >= 30 && b < 48) { bedroom(w, x, z, a - 30, b - 30, seed); return; }
            boolean road = Math.abs(a - 130) < 5 || Math.abs(b - 130) < 5 || Math.abs(a - 20) < 3 || Math.abs(b - 70) < 2; if (road) { w.set(x, Y, z, Math.abs(a - 130) < 5 || Math.abs(b - 130) < 5 ? v(Blocks.LIGHT_GRAY_CONCRETE_POWDER) : v(Blocks.DIRT_PATH)); if ((a == 130 && fm(b, 8) < 4 || b == 130 && fm(a, 8) < 4)) w.set(x, Y, z, v(Blocks.YELLOW_CONCRETE_POWDER)); return; }
            if (a > 140 && a < 250 && b > 140 && b < 250) {      // 公園
                int p = a - 195, q = b - 195; double r = Math.hypot(p, q); if (r < 17) { w.set(x, Y, z, v(Blocks.LIGHT_BLUE_STAINED_GLASS)); w.fill(x, Y - 2, Y, z, WATER); return; } if (r < 20) { w.set(x, Y, z, v(Blocks.SAND)); return; } if (Math.abs(p + 36) < 7 && Math.abs(q) < 2) { boolean post = Math.abs(p + 36) == 6; if (q == 0) { if (post) w.fill(x, Y + 1, Y + 6, z, v(Blocks.RED_CONCRETE)); w.set(x, Y + 6, z, v(Blocks.RED_CONCRETE)); if (!post && fm(p, 4) == 2) { w.fill(x, Y + 2, Y + 5, z, CHAIN); w.set(x, Y + 1, z, half(Blocks.OAK_SLAB, true)); } } return; } if (p > 30 && p < 34 && q > -8 && q < 6) { int s = q + 8; w.set(x, Y + 1 + (s < 10 ? s / 2 : 4), z, s < 10 ? v(Blocks.YELLOW_CONCRETE) : m("wood_slat")); if (s > 9 && p != 32) w.fill(x, Y + 1, Y + 4, z, v(Blocks.SPRUCE_FENCE)); if (s == 13 && p == 32) w.fill(x, Y + 1, Y + 5, z, ladder(S)); return; } if (Math.abs(p) == 24 && Math.abs(q) < 2) { w.set(x, Y + 1, z, seat("seat_wood", p < 0 ? EAST : WEST)); if (q == 1 && p < 0) { w.set(x, Y + 1, z, m("kind_shadow_lo")); w.set(x, Y + 2, z, m("kind_shadow")); } return; } if (r > 24 && k < 0.12) w.set(x, Y + 1, z, dye(seed, x, z, 8411, Blocks.POPPY, Blocks.DANDELION, Blocks.CORNFLOWER, Blocks.OXEYE_DAISY)); if (r > 40) Outdoor2.tree(w, x, z, Y, 15, 9, 0.5, Blocks.OAK_LOG, leaf(Blocks.OAK_LEAVES), seed, 8412, (s, t) -> { int c = fm(s, P), d = fm(t, P); return c > 142 && c < 248 && d > 142 && d < 248 && Math.hypot(c - 195, d - 195) > 42 ? Y : -60; }); return; }
            int ca = fd(a, 32), cb = fd(b, 28), p = fm(a, 32) - 9, q = fm(b, 28) - 8; if (a < 124 && b > 74 && b < 124 || a > 138 && b < 124 || a < 124 && b > 138 || a > 60 && a < 124 && b < 66) { BlockState wall = dye(seed, ca + i * 9, cb + j * 9, 8413, Blocks.YELLOW_WOOL, Blocks.PINK_WOOL, Blocks.LIGHT_BLUE_WOOL, Blocks.WHITE_WOOL, Blocks.LIME_WOOL, Blocks.ORANGE_WOOL), roof = dye(seed, cb + i * 7, ca + j * 5, 8414, Blocks.RED_WOOL, Blocks.BROWN_WOOL, Blocks.BLUE_WOOL); int x0 = ca * 32 + 9, z0 = cb * 28 + 8; boolean fits = (x0 > 138 ? z0 + 13 < 124 : x0 + 16 < 124 && (z0 > 138 || z0 > 74 && z0 + 13 < 124 || x0 > 60 && z0 + 13 < 66)) && x0 + 16 < P && z0 + 13 < P; if (fits && cottage(w, x, z, p, q, 16, 13, Y, 5, wall, PLANK, roof, GLASS)) { if (p == 4 && q == 4) w.set(x, Y + 1, z, m("teddy_bear")); if (p == 12 && q == 9) w.set(x, Y + 1, z, m("child_drawing")); if (p == 8 && q == 6) w.set(x, Y + 5, z, LANTERN); return; } }
            if (k < 0.05) w.set(x, Y + 1, z, v(Blocks.DANDELION)); else if (k < 0.2) w.set(x, Y + 1, z, v(Blocks.SHORT_GRASS));
        }

        private void bedroom(Writer w, int x, int z, int p, int q, long seed) { boolean ex = p == 0 || q == 0 || p == 21 || q == 17; w.set(x, Y, z, PLANK); w.fill(x, Y + 1, Y + 6, z, ex ? v(Blocks.LIGHT_BLUE_WOOL) : AIR); int e = Math.min(p, 21 - p); w.set(x, Y + 7 + Math.min(6, e / 2), z, v(Blocks.RED_WOOL)); if (e / 2 > 0) w.set(x, Y + 7, z, v(Blocks.WHITE_WOOL)); if (q == 0 && p > 7 && p < 14) w.fill(x, Y + 2, Y + 4, z, GLASS); if (q == 17 && p > 8 && p < 12) w.fill(x, Y + 1, Y + 3, z, AIR); if (ex) return; if (p > 1 && p < 4 && q > 1 && q < 5) w.set(x, Y + 1, z, q == 2 ? v(Blocks.WHITE_WOOL) : v(Blocks.YELLOW_WOOL)); if (p == 5 && q == 1) { w.set(x, Y + 1, z, m("wordless_books")); w.set(x, Y + 2, z, LANTERN); } if (q == 1 && p > 13 && p < 19) w.fill(x, Y + 1, Y + 2, z, p < 16 ? m("toy_box") : m("wordless_books")); if (p == 20 && q > 5 && q < 12 && q % 2 == 0) w.set(x, Y + 3, z, m("child_drawing")); if (p == 12 && q == 8) w.set(x, Y + 1, z, m("teddy_bear")); if (p > 7 && p < 14 && q > 6 && q < 11 && !(p == 12 && q == 8)) w.set(x, Y, z, m("persian_rug")); if (p == 2 && q == 14) w.chest(x, Y + 1, z, EAST, h(seed, x, z, 8415)); if (p == 10 && q == 5) w.set(x, Y + 6, z, LAMP); }
    }

    /** 澄澈藍天：地上是一層很淺的水，所以天空也在腳下。 */
    static final class L718 extends Kit4 {
        static final int P = 900, Y = F + 10;
        L718() { super("level_718"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 450 + 90, Y + 1, fd(z, P) * P + 450 + 60); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 450, b = fm(z, P) - 450; double r = Math.hypot(a, b), k = u(seed, x, z, 8420), n = nn(seed, x, z, 44, 8421); w.fill(x, 1, Y - 1, z, v(Blocks.LIGHT_BLUE_CONCRETE)); w.set(x, Y, z, n > 0.66 && nn(seed, x, z, 12, 8422) > 0.4 ? v(Blocks.WHITE_CONCRETE) : m("sky_mirror"));
            // 發著光的歷史學家（Entity 440）盤坐著，修道士圍在旁邊
            int oa = Math.abs(a); if (r < 40) { double body = Math.hypot(a / 13.0, b / 9.0); if (body < 1) { int t = (int) (Math.sqrt(1 - body * body) * 9); w.fill(x, Y + 1, Y + 5 + t / 2, z, m("historian_light")); } double tr = Math.hypot(a / 7.0, b / 5.0); if (tr < 1) w.fill(x, Y + 5, Y + 28 + (int) (Math.sqrt(1 - tr * tr) * 5), z, m("historian_light")); ball(w, x, z, Math.hypot(a, b + 1), 6.3, Y + 40, m("historian_light")); if (oa > 6 && oa < 12 && Math.abs(b - 3) < 3) w.fill(x, Y + 29 - (oa - 6) * 3, Y + 32 - (oa - 6) * 3, z, m("historian_light")); if (oa < 9 && b > 5 && b < 11) { w.set(x, Y + 13, z, b == 8 ? v(Blocks.QUARTZ_BRICKS) : WHITE); } double hr = Math.hypot(a, 0); if (b == 5 && hr < 14) { int dy = (int) Math.sqrt(Math.max(0, 196 - hr * hr)); w.set(x, Y + 40 + dy, z, m("ring_inlay")); w.set(x, Y + 40 - dy, z, hr > 8 ? m("ring_inlay") : AIR); } if (r > 22 && r < 38 && fm(a, 7) == 0 && fm(b, 7) == 0) { w.set(x, Y + 1, z, m("silent_monk_lo")); w.set(x, Y + 2, z, m("silent_monk")); } return; }
            // 修道院：白色的列柱
            int p = a + 260, q = b + 40; if (p >= 0 && p < 76 && q >= 0 && q < 54) { boolean edge = p < 8 || q < 8 || p > 67 || q > 45; w.set(x, Y, z, QUARTZ); if (edge) { w.fill(x, Y + 13, Y + 14, z, QUARTZ); if ((p == 0 || q == 0 || p == 75 || q == 53) && (fm(p + q, 6) == 0)) w.fill(x, Y + 1, Y + 13, z, v(Blocks.QUARTZ_PILLAR)); if ((p == 7 || q == 7 || p == 68 || q == 46) && !(Math.abs(p - 37) < 3 || Math.abs(q - 26) < 3)) w.fill(x, Y + 1, Y + 12, z, v(Blocks.CALCITE)); if (p == 7 && q > 7 && q < 46) w.fill(x, Y + 1, Y + 12, z, Math.abs(q - 26) < 3 ? AIR : v(Blocks.CALCITE)); } else { double c = Math.hypot(p - 37, q - 26); if (c < 11) { if (c > 9.5) w.fill(x, Y + 1, Y + 24, z, fm((int) (Math.atan2(q - 26, p - 37) * 6), 3) == 0 ? AIR : v(Blocks.CALCITE)); ballShell(w, x, z, c, Y + 24); if (c < 2) w.fill(x, Y + 1, Y + 2, z, m("historian_light")); } else if (k < 0.05) { w.set(x, Y + 1, z, m("silent_monk_lo")); w.set(x, Y + 2, z, m("silent_monk")); } if (p == 60 && q == 40) w.chest(x, Y + 1, z, N, h(seed, x, z, 8423)); if (fm(p, 9) == 4 && fm(q, 9) == 4 && c > 13) w.set(x, Y + 1, z, m("reading_shelf")); } return; }
            // 白霧
            double f = Math.hypot(a - 270, b - 200); if (f < 26 && k < 0.55) w.fill(x, Y + 1, Y + 1 + (int) ((26 - f) * 0.35 + k * 6), z, m("fog_wall"));
        }

        private void ballShell(Writer w, int x, int z, double c, int y) { int d = (int) Math.sqrt(Math.max(0, 121 - c * c)); w.fill(x, y + Math.max(0, d - 2), y + d, z, v(Blocks.CALCITE)); }
    }

    /** 小事：深藍色的孩子房間，沒有窗戶。門只通往另一間一樣的房間。 */
    static final class L721 extends Kit4 {
        static final int C = 17;
        L721() { super("level_721"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, C) * C + 9, F + 1, fd(z, C) * C + 10); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, C), b = fm(z, C), i = fd(x, C), j = fd(z, C); double k = u(seed, i, j, 8430); w.fill(x, 1, F + 20, z, m("navy_paint")); w.set(x, F, z, PLANK); if (a == 0 || b == 0) { if (a == 0 && b == 8 || b == 0 && a == 8) { if (u(seed, i * 2 + (a == 0 ? 1 : 0), j, 8431) < 0.3) exit(w, x, F + 1, z, "wooden"); else w.fill(x, F + 1, F + 2, z, AIR); } return; }
            w.fill(x, F + 1, F + 5, z, AIR); if (a == 1 || b == 1 || a == 16 || b == 16) w.set(x, F + 5, z, v(Blocks.WHITE_CONCRETE)); if (a == 8 && b == 8) w.set(x, F + 5, z, HUNG); if (a > 5 && a < 12 && b > 6 && b < 12) w.set(x, F, z, m("persian_rug"));
            if (a > 1 && a < 4 && b > 1 && b < 5) w.set(x, F + 1, z, b == 2 ? v(Blocks.WHITE_WOOL) : v(Blocks.BLUE_WOOL)); if (a == 4 && b == 2) { w.set(x, F + 1, z, PLANK); w.set(x, F + 2, z, m("alley_lantern")); } if (b == 1 && a > 11 && a < 15) w.fill(x, F + 1, F + 3, z, m("wordless_books")); if (a == 16 && b > 9 && b < 13) w.fill(x, F + 1, F + 3, z, b == 10 ? v(Blocks.SPRUCE_PLANKS) : v(Blocks.STRIPPED_SPRUCE_LOG)); if (b == 15 && a > 2 && a < 6) w.set(x, F + 1, z, m("toy_box")); if (a == 14 && b == 14) w.set(x, F + 1, z, m("teddy_bear")); if (a == 1 && b == 12) w.set(x, F + 3, z, m("child_drawing")); if (a == 11 && b == 5 && k < 0.12) w.chest(x, F + 1, z, S, h(seed, x, z, 8432));
        }
    }

    /** 人心淵惡：沒有顏色的巨宅，每一間特別的房間都是一種罪。 */
    static final class L722 extends Kit4 {
        static final int C = 28;
        L722() { super("level_722"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, C) * C + 2, F + 1, fd(z, C) * C + 14); }

        @Override public void column(Writer w, int x, int z, long seed) {
            for (int f = 0; f < 5; f++) floor(w, x, z, F + f * 12, f, seed);
        }

        private void floor(Writer w, int x, int z, int y, int f, long seed) {
            int a = fm(x, C), b = fm(z, C), i = fd(x, C), j = fd(z, C); double k = u(seed, x, z + f * 999, 8440); BlockState wall = v(Blocks.WHITE_CONCRETE), trim = v(Blocks.LIGHT_GRAY_CONCRETE), dark = v(Blocks.GRAY_CONCRETE); boolean hall = a < 5 || b < 5; w.set(x, y, z, hall ? (a + b) % 2 == 0 ? trim : v(Blocks.WHITE_CONCRETE) : v(Blocks.LIGHT_GRAY_WOOL));
            if (hall) { w.fill(x, y + 1, y + 10, z, AIR); w.set(x, y + 11, z, trim); if (a == 2 && b % 9 == 6 || b == 2 && a % 9 == 6) hang(w, x, z, y + 10, 3, LAMP); if ((a == 0 || a == 4) && (b == 0 || b == 4)) { w.fill(x, y + 1, y + 10, z, v(Blocks.QUARTZ_PILLAR)); } return; }
            int p = a - 5, q = b - 5; boolean e = p == 0 || q == 0; int t = ri(seed, i * 5 + f, j * 3 + f, 8442, 11); if (e) { w.fill(x, y + 1, y + 11, z, wall); int o = p == 0 ? q : p; if (o == 11 && (q == 0 || t % 2 == 0)) { if (q == 0 && u(seed, i, j * 5 + f, 8443) < 0.14) exit(w, x, y + 1, z, "white"); else w.fill(x, y + 1, y + 3, z, AIR); w.set(x, y + 4, z, trim); } else if (o == 10 || o == 12) w.fill(x, y + 1, y + 4, z, trim); if (o % 7 == 4 && o != 11) w.fill(x, y + 2, y + 3, z, t == 9 ? m("painter_painting") : dark); if (o != 11 || q != 0 && t % 2 != 0) w.set(x, y + 1, z, trim); return; }
            w.fill(x, y + 1, y + 10, z, AIR); w.set(x, y + 11, z, wall); boolean edge = p == 1 || q == 1 || p == 22 || q == 22; if (p % 7 == 4 && q % 7 == 4 && t != 1) w.set(x, y + 11, z, LAMP);
            switch (t) {
                case 0 -> { }      // 空白的房間
                case 1 -> { w.set(x, y, z, m("viscera")); if (nn(seed, x, z, 5, 8444) > 0.6) w.fill(x, y + 1, y + 1 + (int) (k * 4), z, m("viscera")); if (edge) w.fill(x, y + 1, y + 6, z, k < 0.7 ? m("viscera") : AIR); if (p == 12 && q == 12) w.set(x, y + 11, z, m("red_bulb")); }
                case 2 -> { if (edge && (p + q) % 3 == 0) w.fill(x, y + 1, y + 3, z, m("goods_1")); if (p == 11 && q == 11 && k < 0.5) w.chest(x, y + 1, z, N, h(seed, x + f, z, 8445)); if (p == 14 && q == 11) w.set(x, y + 1, z, m("locked_crate")); }
                case 3 -> { if (p > 7 && p < 16 && q > 7 && q < 16) { w.set(x, y, z, m("spike_floor")); if ((p + q) % 3 == 0) w.fill(x, y + 7, y + 10, z, CHAIN); } if (edge && k < 0.2) w.fill(x, y + 2, y + 4, z, m("saw_blade")); }
                case 4 -> { if (edge) w.fill(x, y + 1, y + 7, z, m("voyeur_photos")); if (p == 11 && q == 11) w.set(x, y + 1, z, m("dead_camera")); }
                case 5 -> { if (q % 5 == 3 && p > 3 && p < 19) w.fill(x, y + 1, y + 4, z, m("trophy_shelf")); }
                case 6 -> { if (edge) w.fill(x, y + 1, y + 6, z, m("propaganda_wall")); if (p == 11 && q > 6 && q < 16 && q % 2 == 0) w.set(x, y + 1, z, seat("seat_wood", WEST)); if (p == 3 && q == 11) w.fill(x, y + 1, y + 2, z, m("propaganda_wall")); }
                case 7 -> { if (p % 6 > 2 && q % 6 > 2) w.fill(x, y + 1, y + 2 + ri(seed, p / 6 + i, q / 6 + j, 8446, 5), z, m("slave_machine")); if (p == 11 && q % 6 == 2) w.set(x, y + 1, z, v(Blocks.COBBLED_DEEPSLATE_WALL)); }
                case 8 -> { if (edge && (p + q) % 4 < 2) w.fill(x, y + 2, y + 5, z, m("isle_painting")); if (p == 11 && q == 11) w.fill(x, y + 1, y + 3, z, v(Blocks.CHISELED_QUARTZ_BLOCK)); if (p % 6 == 2 && q % 6 == 2) w.fill(x, y + 1, y + 2, z, trim); }
                case 9 -> { if (q == 1 && p > 5 && p < 18) w.fill(x, y + 2, y + 7, z, p % 4 == 1 ? trim : m("painter_painting")); if (p == 12 && q == 8) w.set(x, y + 1, z, seat("seat_red", N)); }
                default -> { if (p % 7 > 2 && p % 7 < 5 && q > 1 && q < 6) w.set(x, y + 1, z, q == 2 ? v(Blocks.WHITE_WOOL) : v(Blocks.GRAY_WOOL)); if (q == 20 && p % 5 == 2) w.fill(x, y + 1, y + 3, z, dark); if (p == 18 && q == 18) w.set(x, y + 1, z, m("floor_puddle")); }
            }
            if (t != 1 && p > 17 && q > 4 && q < 18 && f < 4) { int s = q - 5; if (p < 21) { w.fill(x, y + 1, y + 11, z, AIR); if (s < 12) { w.set(x, y + 1 + s, z, stairs(Blocks.QUARTZ_STAIRS, S)); if (s > 0) w.fill(x, y + 1, y + s, z, wall); } } }
            if (f > 0 && p > 17 && p < 21 && q > 4 && q < 17 && ri(seed, i * 5 + f - 1, j * 3 + f - 1, 8442, 11) != 1) w.set(x, y, z, AIR);
        }
    }

    /** 光明與黑暗：六面都是鏡子的房間，和幾乎沒有光的走廊。 */
    static final class L725 extends Kit4 {
        static final int C = 24;
        L725() { super("level_725"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, C) * C + 14, F + 1, fd(z, C) * C + 14); }

        @Override public void column(Writer w, int x, int z, long seed) {
            for (int f = 0; f < 6; f++) { int y = F - 16 + f * 16; int a = fm(x, C), b = fm(z, C), i = fd(x, C), j = fd(z, C), p = a - 6, q = b - 6; double k = u(seed, x, z + f * 77, 8450), bad = u(seed, i + f * 13, j, 8451); if (f == 1) bad *= 0.6;
                w.fill(x, y, y + 15, z, m("club_wall")); if (a > 1 && a < 5 || b > 1 && b < 5) { w.fill(x, y + 1, y + 4, z, AIR); if (fm(a + b * 3, 41) == 7 && k < 0.6) w.set(x, y + 5, z, m("flicker_lamp")); if (k < 0.004) w.set(x, y + 1, z, m("work_lamp")); continue; }
                if (p < 0 || q < 0 || p > 16 || q > 16) { if ((q == 8 || q == 9) && p == -1 || (p == 8 || p == 9) && q == -1) w.fill(x, y + 1, y + 3, z, AIR); continue; }
                BlockState mir = bad > 0.85 ? k < 0.5 ? m("mirror_bloody") : m("mirror_cracked") : bad > 0.55 ? k < 0.35 ? m("mirror_cracked") : m("mirror_cube") : m("mirror_cube"); boolean e = p == 0 || q == 0 || p == 16 || q == 16; w.set(x, y, z, mir); w.set(x, y + 14, z, mir); if (e) { w.fill(x, y + 1, y + 13, z, mir); boolean dr = p == 0 && (q == 8 || q == 9) || q == 0 && (p == 8 || p == 9); if (dr) w.fill(x, y + 1, y + 3, z, AIR); if (p == 16 && q > 6 && q < 11 && bad > 0.3) w.fill(x, y + 1, y + 4, z, m("rippling_mirror")); if (bad > 0.9 && q == 16 && p > 5 && p < 10) w.fill(x, y + 1, y + 3, z, BRICK); continue; }
                w.fill(x, y + 1, y + 13, z, AIR); if (bad > 0.8 && k < 0.06) w.set(x, y + 1, z, m("floor_puddle")); if (p == 13 && q == 3 && bad < 0.1) w.chest(x, y + 1, z, S, h(seed, x + f, z, 8452)); if (bad > 0.97 && p == 8 && q == 8) w.set(x, y, z, AIR); }
        }
    }

    /** 只是一間普通的客廳：壁爐、兩扇窗、窗外是有四季的森林。 */
    static final class L726 extends Kit4 {
        static final int P = 180, Y = F + 16;
        L726() { super("level_726"); }
        static int g(long s, int x, int z) { double r = Math.max(Math.abs(fm(x, P) - 90), Math.abs(fm(z, P) - 90)); return Y + (int) (Math.max(0, Math.min(1, (r - 22) / 30)) * nn(s, x, z, 40, 8460) * 12); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 90, Y + 1, fd(z, P) * P + 93); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int p = fm(x, P) - 74, q = fm(z, P) - 78, g = g(seed, x, z), s = ri(seed, fd(x, P), fd(z, P), 8461, 4); double k = u(seed, x, z, 8462); terr(w, x, z, g, s == 3 ? v(Blocks.SNOW_BLOCK) : GRASS, DIRT);
            if (p < -2 || q < -2 || p > 34 || q > 26) { BlockState lf = s == 0 ? leaf(Blocks.CHERRY_LEAVES) : s == 1 ? leaf(Blocks.OAK_LEAVES) : s == 2 ? m("maple_leaves") : leaf(Blocks.SPRUCE_LEAVES); if (Outdoor2.tree(w, x, z, g, 9, 13, 0.6, Blocks.OAK_LOG, lf, seed, 8463, (c, d) -> { int e = fm(c, P) - 74, f = fm(d, P) - 78; return e > -7 && f > -7 && e < 39 && f < 31 ? -60 : g(seed, c, d); })) return; if (k < 0.5) w.set(x, g + 1, z, s == 3 ? v(Blocks.SNOW) : s == 2 ? m("maple_litter") : k < 0.1 ? v(Blocks.POPPY) : v(Blocks.SHORT_GRASS)); return; }
            if (p < 0 || q < 0 || p > 32 || q > 24) return; boolean e = p == 0 || q == 0 || p == 32 || q == 24; w.set(x, Y, z, PLANK); int r = Math.min(q, 24 - q); w.fill(x, Y + 1, Y + 8, z, e ? v(Blocks.SPRUCE_LOG) : AIR); w.fill(x, Y + 9 + r / 2, Y + 10 + r / 2, z, v(Blocks.DARK_OAK_PLANKS)); if (e) { w.fill(x, Y + 9, Y + 9 + r / 2, z, v(Blocks.SPRUCE_PLANKS)); if (q == 0 && (p > 4 && p < 11 || p > 21 && p < 28)) w.fill(x, Y + 2, Y + 6, z, GLASS); if (q == 24 && p == 16) exit(w, x, Y + 1, z, "wooden"); if (p == 32 && Math.abs(q - 12) < 2) w.fill(x, Y + 1, Y + 3, z, v(Blocks.BRICKS)); return; }
            if (r < 4 || fm(p, 8) == 0) w.set(x, Y + 9, z, fm(p, 8) == 0 ? v(Blocks.STRIPPED_DARK_OAK_LOG) : AIR); if (q == 1 && (p == 4 || p == 11 || p == 21 || p == 28)) w.fill(x, Y + 1, Y + 7, z, v(Blocks.RED_WOOL)); if (q == 1 && (p > 3 && p < 12 || p > 20 && p < 29)) w.set(x, Y + 7, z, v(Blocks.RED_WOOL));
            if (p > 28 && Math.abs(q - 12) < 4) { boolean mouth = Math.abs(q - 12) < 2; w.fill(x, Y + 1, Y + 9 + r / 2, z, v(Blocks.BRICKS)); if (mouth && p < 31) { w.fill(x, Y + 1, Y + 3, z, AIR); if (p == 30) { w.set(x, Y, z, v(Blocks.NETHERRACK)); w.set(x, Y + 1, z, m("firelight")); } } return; }
            if (p > 12 && p < 26 && q > 6 && q < 18) w.set(x, Y, z, m("persian_rug")); if (q == 5 && p % 5 == 3 && p > 14 && p < 26) w.set(x, Y + 1, z, seat("seat_red", S)); if (q == 19 && p % 5 == 3 && p > 14 && p < 26) w.set(x, Y + 1, z, seat("seat_red", N)); if (p > 17 && p < 22 && q > 10 && q < 14) { w.set(x, Y + 1, z, m("table_wood")); if (p == 19 && q == 12) w.set(x, Y + 2, z, m("tea_set")); if (p == 20 && q == 11) w.set(x, Y + 2, z, m("plain_diary")); } if (p == 26 && (q == 7 || q == 6)) w.set(x, Y + 1, z, m("dog_bowl")); if (q == 23 && p > 1 && p < 9) w.fill(x, Y + 1, Y + 5, z, m("reading_shelf")); if (p == 2 && q == 4) w.chest(x, Y + 1, z, EAST, h(seed, x, z, 8464)); if (p == 1 && q > 8 && q < 14) w.set(x, Y + 1, z, q == 11 ? m("book_pile") : m("table_wood")); if ((p == 8 || p == 16 || p == 24) && (q == 6 || q == 12 || q == 18)) hang(w, x, z, Y + 8 + r / 2, p == 16 && q == 12 ? 5 : 3, HUNG);
        }
    }

    /** 星期一：無限的方形房間，每間一張桌子、四面單色的牆。牆壁有耳。 */
    static final class L729 extends Kit4 {
        static final int C = 15;
        L729() { super("level_729"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, C) * C + 7, F + 1, fd(z, C) * C + 11); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, C), b = fm(z, C), i = fd(x, C), j = fd(z, C); double t = u(seed, i, j, 8470); BlockState wall = dye(seed, i, j, 8471, Blocks.YELLOW_CONCRETE, Blocks.PINK_CONCRETE, Blocks.LIGHT_BLUE_CONCRETE, Blocks.LIME_CONCRETE, Blocks.ORANGE_CONCRETE, Blocks.PURPLE_CONCRETE, Blocks.CYAN_CONCRETE), fl = dye(seed, i, j, 8472, Blocks.WHITE_CONCRETE, Blocks.LIGHT_GRAY_CONCRETE, Blocks.BROWN_CONCRETE); w.fill(x, 1, F + 24, z, wall); w.set(x, F, z, fl);
            boolean big = t < 0.1; int hi = big ? 12 : 6; if (a == 0 || b == 0) { int o = a == 0 ? b : a; if (o == 11 && a + b > 0) { if (u(seed, i * 2 + (a == 0 ? 1 : 0), j, 8473) < 0.06) exit(w, x, F + 1, z, "white"); else w.fill(x, F + 1, F + 3, z, AIR); } else if (o > 4 && o < 8 && u(seed, i * 2 + (a == 0 ? 1 : 0), j, 8474) < 0.25) w.fill(x, F + 2, F + 4, z, v(Blocks.LIGHT_BLUE_STAINED_GLASS)); if (o == 3 && t > 0.9) w.set(x, F + 2, z, m("ears_note")); return; }
            w.fill(x, F + 1, F + hi, z, AIR); if (a == 7 && b == 7) w.set(x, F + hi + 1, z, SEA); if (b == 5 && a > 3 && a < 11) { w.set(x, F + 1, z, a == 4 || a == 10 ? wall.is(Blocks.PURPLE_CONCRETE) ? v(Blocks.PINK_CONCRETE) : v(Blocks.PURPLE_CONCRETE) : half(Blocks.OAK_SLAB, true)); if (t < 0.22 && a == 6) w.set(x, F + 2, z, m("lazy_cat")); if (a == 9 && t > 0.4 && t < 0.6) w.set(x, F + 2, z, m("tea_set")); if (a == 8 && t > 0.6 && t < 0.66) w.set(x, F + 2, z, m("static_tv")); }
            if (t < 0.12 && a == 8 && b == 3) { w.set(x, F + 1, z, m("sweater_man_lo")); w.set(x, F + 2, z, m("sweater_man")); } if (t > 0.94 && a == 12 && b == 12) w.chest(x, F + 1, z, N, h(seed, x, z, 8475));
        }
    }

    /** 紅杉森林裡的小徑：天永遠快要亮了。中央那棵樹是空心的。 */
    static final class L730 extends Kit4 {
        static final int P = 620, Y = F + 26;
        L730() { super("level_730"); }
        static int g(long s, int x, int z) { return Y + (int) (nn(s, x, z, 100, 8480) * 22 + nn(s, x, z, 30, 8481) * 4); }
        static double path(int a, int b) { double r = Math.hypot(a, b), th = Math.atan2(b, a); return Math.abs(r - 190 - Math.sin(th * 5) * 26); }
        static double creek(int a, int b) { return Math.abs(a - 90 - Math.sin(b / 46.0) * 30); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 310, sz = fd(z, P) * P + 310 + 164; return at(sx, g(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 310, b = fm(z, P) - 310, g = g(seed, x, z); double k = u(seed, x, z, 8482), r = Math.hypot(a, b), pd = path(a, b), c = creek(a, b); boolean spur = Math.abs(a) < 2 && b > 12 && b < 172; if (spur) pd = 0; int by = g(seed, fd(x, P) * P + 310, fd(z, P) * P + 310);
            if (r < 13) {      // 空心的巨樹
                double q = r + (nn(seed, x, z, 5, 8483) - 0.5) * 3; if (q < 11) { w.fill(x, 1, by, z, DIRT); w.fill(x, by + 1, 226, z, q < 6.5 ? AIR : m("redwood_bark")); if (q < 6.5) { w.set(x, by, z, v(Blocks.PODZOL)); w.fill(x, by + 60, 226, z, m("redwood_bark")); if (k < 0.05) w.fill(x, by + 14 + (int) (k * 600), by + 16 + (int) (k * 600), z, LANTERN); } else if (b > 0 && Math.abs(a) < 2) w.fill(x, by + 1, by + 7 - Math.abs(a) * 2, z, AIR); return; } }
            if (r < 40) { int t = (int) ((1 - r / 40) * 22); w.fill(x, 206 - t / 2, Math.min(250, 212 + t), z, k < 0.8 ? leaf(Blocks.SPRUCE_LEAVES) : AIR); }
            double sk = Math.hypot(a + 230, b + 60); if (sk < 24) {      // 天坑
                double e = sk + (nn(seed, x, z, 9, 8484) - 0.5) * 6; int fl = Y - 24; if (e < 20) { w.fill(x, fl + 1, 200, z, AIR); w.fill(x, 1, fl, z, STONE); w.set(x, fl, z, v(Blocks.MOSS_BLOCK)); if (e < 6) w.set(x, fl, z, WATER); else if (k < 0.5) w.set(x, fl + 1, z, v(Blocks.FERN)); return; } }
            int st = a + 230; if (st >= 14 && st < 66 && Math.abs(b + 60) < 3) { int sy = Y - 24 + (st - 14); if (sy < g) { terr(w, x, z, g, GRASS, DIRT); w.fill(x, sy + 1, Math.max(sy + 5, st < 34 ? sy + 6 : g + 1), z, AIR); w.set(x, sy, z, half(Blocks.MOSSY_COBBLESTONE_SLAB, false)); w.set(x, sy - 1, z, STONE); if (b == -58 && fm(st, 8) == 4) w.set(x, sy + 2, z, m("work_lamp")); return; } }
            terr(w, x, z, g, pd < 2.2 ? COARSE : k < 0.4 ? v(Blocks.PODZOL) : GRASS, DIRT); if (c < 4 && pd > 2.4) { w.fill(x, g - 2, g, z, AIR); w.set(x, g - 2, z, GRAVEL); w.set(x, g - 1, z, WATER); if (k < 0.08) w.fill(x, g - 1, g, z, v(Blocks.MOSSY_COBBLESTONE)); return; } if (c < 5 && pd < 2.4) { w.set(x, g, z, v(Blocks.SPRUCE_PLANKS)); return; }
            if (pd > 2.6 && pd < 3.6) { if (fm(x + z, 9) < 6) w.set(x, g + 1, z, v(Blocks.SPRUCE_FENCE)); return; } if (pd < 3.6) { if (k < 0.0015) w.set(x, g + 1, z, LANTERN); return; }
            int i = fd(x, 60), j = fd(z, 60), p = fm(x, 60) - 30, q = fm(z, 60) - 30; if (u(seed, i, j, 8485) < 0.22 && Math.hypot(p, q) < 4 && r > 60) { int ty = g(seed, x - p, z - q); w.fill(x, g, ty + 2, z, Math.hypot(p, q) > 3 ? m("redwood_bark") : v(Blocks.STRIPPED_ACACIA_WOOD)); return; }
            Outdoor2.Ground gr = (s, t) -> { int e = fm(s, P) - 310, f = fm(t, P) - 310; return path(e, f) < 6 || creek(e, f) < 7 || Math.hypot(e, f) < 24 || Math.hypot(e + 230, f + 60) < 32 || Math.abs(e) < 6 && f > 0 && f < 180 || e > -218 && e < -160 && Math.abs(f + 60) < 6 || Math.hypot(fm(s, 60) - 30, fm(t, 60) - 30) < 7 ? -60 : g(seed, s, t); };
            if (big(w, x, z, seed, gr)) return; if (Outdoor2.tree(w, x, z, g, 13, 30, 0.42, Blocks.MANGROVE_LOG, leaf(Blocks.SPRUCE_LEAVES), seed, 8486, gr)) return; if (k < 0.42) w.set(x, g + 1, z, k < 0.3 ? v(Blocks.FERN) : k < 0.33 ? v(Blocks.BROWN_MUSHROOM) : v(Blocks.SHORT_GRASS));
        }

        /** 粗到要好幾個人才抱得住的紅杉。 */
        private boolean big(Writer w, int x, int z, long seed, Outdoor2.Ground gr) { boolean in = false; for (int i = -1; i <= 1; i++) for (int j = -1; j <= 1; j++) { int cx = fd(x, 26) + i, cz = fd(z, 26) + j; if (u(seed, cx, cz, 8487) > 0.55) continue; int tx = cx * 26 + 4 + ri(seed, cx, cz, 8488, 18), tz = cz * 26 + 4 + ri(seed, cx, cz, 8489, 18), y = gr.y(tx, tz); if (y < 0) continue; double d = Math.hypot(x - tx, z - tz); int top = y + 62 + ri(seed, cx, cz, 8490, 36); if (d < 2.6) { w.fill(x, y - 3, top, z, m("redwood_bark")); in = true; } else if (d < 3.4) w.fill(x, y - 3, y + 2, z, m("redwood_bark")); if (d < 9 && d >= 2.6) for (int yy = y + 34; yy < top + 6; yy++) { double rr = (1 - (yy - y - 34.0) / (top + 6 - y - 34)) * 8 * (fm(yy, 5) < 3 ? 1 : 0.45); if (d < rr && u(seed, x + yy * 31, z, 8491) < 0.85) w.set(x, yy, z, leaf(Blocks.SPRUCE_LEAVES)); } } return in; }
    }

    private SevenHundreds2() {}
}
