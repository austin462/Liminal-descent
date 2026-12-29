package dev.backrooms.gen;

import static dev.backrooms.gen.G.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

/** Level 901–999。 */
public final class NineHundreds1 {
    /**
     * 天鵝座檔案館。無限的書庫：十七格寬的中殿縱橫交錯，中間是一座座多層書庫，天花板遠到搆不著。
     * 整層只有一間 Blanche 的辦公室（格子 0,0），旁邊是茶室和客房；簽名帶來的人都在那裡醒來。
     */
    public static final class L906 extends Kit4 {
        static final int P = 64, B = 47, T = 8, C = F + 118;
        /** 辦公室裡站的地方、茶桌旁、客房床邊、導覽會停的地方（世界座標）。 */
        public static final BlockPos OFFICE = new BlockPos(14, F + 1, 9), DESK = new BlockPos(14, F + 1, 13), TEA = new BlockPos(36, F + 1, 8), GUEST = new BlockPos(20, F + 1, 28), HALL = new BlockPos(55, F + 1, 40), STACKS = new BlockPos(24, F + 1, 83);
        static final BlockState OAK = v(Blocks.DARK_OAK_PLANKS), CARVED = m("carved_oak"), PANEL = m("oak_panel"), FLUTE = m("oak_column"), RAIL = v(Blocks.DARK_OAK_FENCE), VELVET = m("velvet_blue"), GOLD = m("velvet_gold"), CEIL = m("swan_glass");
        static final BlockState CANDLES = Blocks.CANDLE.defaultBlockState().setValue(BlockStateProperties.CANDLES, 4).setValue(BlockStateProperties.LIT, true);

        public L906() { super("level_906"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return OFFICE; }

        static BlockState shelf(long seed, int x, int y, int z) { return m("archive_shelf_" + ri(seed, x * 31L + y, z, 9060, 3)); }
        static int tiers(long seed, int cx, int cz) { return 2 + ri(seed, cx, cz, 9061, 5); }

        /** 燭台吊燈：半徑 r 的木輪，插滿蠟燭，鏈子一路接到天花板。 */
        static void wheel(Writer w, int x, int z, int dx, int dz, int r, int y) {
            double d = Math.hypot(dx, dz); if (dx == 0 && dz == 0) { w.fill(x, y + 1, C - 1, z, CHAIN); w.fill(x, y - 1, y, z, CARVED); w.set(x, y - 2, z, HUNG); return; }
            if (d > r - 0.5 && d < r + 0.5) { w.set(x, y, z, CARVED); w.set(x, y + 1, z, CANDLES); } else if (d < r && (dx == 0 || dz == 0)) w.set(x, y, z, RAIL.setValue(dx == 0 ? BlockStateProperties.NORTH : BlockStateProperties.EAST, true));
            if (r > 4 && d > r / 2.0 - 0.5 && d < r / 2.0 + 0.5) { w.set(x, y + 3, z, CARVED); w.set(x, y + 4, z, CANDLES); }
        }

        /** 天花板的一格：中殿上方是天鵝玻璃，書庫上方是一幅幅風景畫。 */
        static BlockState ceiling(long seed, int x, int z, boolean nave) {
            int a = fm(x, 16), b = fm(z, 16); if (a == 0 || b == 0) return CARVED; if (a == 1 || b == 1 || a == 15 || b == 15) return v(Blocks.GOLD_BLOCK);
            if (nave) return CEIL; int k = ri(seed, fd(x, 16), fd(z, 16), 9062, 4), h = 6 + (int) (Math.sin(a * 0.5 + k) * 2), h2 = 3 + (int) (Math.sin(a * 0.9 + k * 2) * 1.4);
            if (k == 3 && Math.hypot(a - 11, b - 11) < 2) return v(Blocks.OCHRE_FROGLIGHT);
            return v(b < h2 ? new Block[]{Blocks.GREEN_TERRACOTTA, Blocks.WARPED_WART_BLOCK, Blocks.MOSS_BLOCK, Blocks.BROWN_TERRACOTTA}[k] : b < h ? new Block[]{Blocks.LIME_TERRACOTTA, Blocks.PRISMARINE, Blocks.GRAY_GLAZED_TERRACOTTA, Blocks.ORANGE_TERRACOTTA}[k]
                    : b > 11 && fm(a + k * 3, 7) < 3 ? Blocks.WHITE_CONCRETE : new Block[]{Blocks.LIGHT_BLUE_CONCRETE_POWDER, Blocks.LIGHT_BLUE_TERRACOTTA, Blocks.CYAN_CONCRETE_POWDER, Blocks.YELLOW_TERRACOTTA}[k]);
        }

        @Override public void column(Writer w, int x, int z, long seed) {
            int cx = fd(x, P), cz = fd(z, P), p = fm(x, P), q = fm(z, P), i = p - 55, j = q - 55; boolean np = p >= B, nq = q >= B, nave = np || nq, home = cx == 0 && cz == 0;
            w.set(x, 0, z, BEDROCK); w.fill(x, F - 6, F - 1, z, STONE); w.fill(x, C + 1, C + 3, z, STONE); w.set(x, C, z, ceiling(seed, x, z, nave));
            if (!nave) { if (home) centre(w, x, z, p, q, seed); else stacks(w, x, z, p, q, tiers(seed, cx, cz), seed); }
            else {
                boolean velvet = np && Math.abs(i) < 4 || nq && Math.abs(j) < 4, gold = np && Math.abs(i) == 4 || nq && Math.abs(j) == 4; w.set(x, F, z, velvet ? np && nq && Math.hypot(i, j) < 3 ? GOLD : VELVET : gold ? GOLD : fm(x + z, 2) == 0 ? OAK : v(Blocks.SPRUCE_PLANKS));
                if (np && i == 0 && fm(q, 8) == 3 || nq && j == 0 && fm(p, 8) == 3) { w.set(x, F + 5, z, glow(13)); w.set(x, F + 20, z, glow(12)); for (int k = 40; k < 110; k += 18) w.set(x, F + k, z, glow(13)); }
                // 中殿兩側：讀書椅、斜面書桌、盆栽
                int s = np && !nq ? i : nq && !np ? j : 0, t = np ? q : p; if (Math.abs(s) == 6) { int k = fm(t, 12); if (k == 3) w.set(x, F + 1, z, facing(Blocks.LECTERN, np ? s < 0 ? Direction.EAST : Direction.WEST : s < 0 ? Direction.SOUTH : Direction.NORTH)); if (k == 6) w.set(x, F + 1, z, seat("seat_blue", np ? s < 0 ? Direction.EAST : Direction.WEST : s < 0 ? Direction.SOUTH : Direction.NORTH)); if (k == 7) { w.set(x, F + 1, z, m("table_wood")); w.set(x, F + 2, z, CANDLES); } if (k == 10) w.set(x, F + 1, z, v(Blocks.POTTED_AZALEA)); }
                // 橫跨中殿的廊橋（二樓）
                int e = fd(x, P), g = fd(z, P); boolean nearHome = np && !nq && cz == 0 && (cx == 0 || cx == -1) || nq && !np && cx == 0 && (cz == 0 || cz == -1); int o = np ? q - 33 : p - 23;
                if (np != nq && !nearHome && Math.abs(o) <= 3 - (np ? 1 : 0)) { boolean edge = Math.abs(o) == 3 - (np ? 1 : 0); w.set(x, F + T, z, edge ? CARVED : OAK); if (edge) { w.set(x, F + T + 1, z, RAIL); if (fm(np ? p : q, 4) == 3) w.set(x, F + T + 2, z, v(Blocks.LANTERN)); w.set(x, F + T - 1, z, step(Blocks.DARK_OAK_STAIRS, np ? o < 0 ? Direction.SOUTH : Direction.NORTH : o < 0 ? Direction.EAST : Direction.WEST, true)); } }
                // 橫過中殿的尖拱肋
                int along = np ? q : p; if (np != nq && (along == 23 || along == 34 || along == 0 || along == 46)) { int h = gothic(np ? i : j, 9, C - 34); if (h > 0) { w.fill(x, h, h + 2, z, CARVED); if (fm(np ? p : q, 3) == 0) w.fill(x, h + 3, C - 1, z, RAIL); } }
                if (np && nq && Math.abs(i) == Math.abs(j)) { int h = gothic(i, 9, C - 30); if (h > 0) w.fill(x, h, h + 1, z, CARVED); }
                if (np && nq) wheel(w, x, z, i, j, 7, F + 30); else if (np) wheel(w, x, z, i, q - 23, 5, F + 27); else wheel(w, x, z, p - 34, j, 5, F + 27);
            }
            // 束柱：中殿轉角與中點，一路到頂
            int dx = Math.abs(p - 47) <= 2 ? p - 47 : fm(p - 63 + 32, P) - 32, dz = Math.abs(q - 47) <= 2 ? q - 47 : fm(q - 63 + 32, P) - 32;
            boolean cX = Math.abs(dx) <= 2, cZ = Math.abs(dz) <= 2; int my = q - 23, mx = p - 34; if (cX && !cZ && Math.abs(my) <= 2) { dz = my; cZ = true; } else if (cZ && !cX && Math.abs(mx) <= 2) { dx = mx; cX = true; }
            if (cX && cZ && nave) pillar(w, x, z, dx, dz, 1, F + 1, C - 1, FLUTE, Blocks.DARK_OAK_FENCE, CARVED);
            // 漂浮的書架：吊在半空，下面垂著一截木梯
            int sx = fd(x, 16), sz = fd(z, 16), fx = fm(x, 16) - 8, fz = fm(z, 16) - 8; if (u(seed, sx, sz, 9063) < 0.34 && Math.abs(fx) <= 3 && fz >= -1 && fz <= 1 && !(np && nq) && !(fm(x - fx, P) == 24 && fm(z - fz, P) == 24)) {
                boolean fn = fm(x - fx, P) >= B || fm(z - fz, P) >= B; int bx = fd(x - fx, P), bz = fd(z - fz, P), top = fn ? F : bx == 0 && bz == 0 ? F + 15 : F + T * tiers(seed, bx, bz), y = top + (fn ? 34 : 9) + ri(seed, sx, sz, 9064, fn ? 44 : 40);
                if (y + 7 < C - 24) { if (fz >= 0) { w.set(x, y, z, CARVED); w.fill(x, y + 1, y + 5, z, Math.abs(fx) == 3 ? CARVED : shelf(seed, x, y, z)); if (Math.abs(fx) < 3) for (int k = 1; k < 6; k++) w.set(x, y + k, z, shelf(seed, x, y + k, z)); w.set(x, y + 6, z, half(Blocks.DARK_OAK_SLAB, false)); } int low = !fn && y - top < 16 ? top + 1 : y - 7; if (fx == 1 && fz == 0) w.fill(x, low, y - 1, z, v(Blocks.STRIPPED_DARK_OAK_LOG)); if (fx == 1 && fz == -1) w.fill(x, low, y + 5, z, ladder(Direction.NORTH)); }
            }
        }

        /** 一座書庫：2–6 層，一排排書架，正中央是天井。 */
        void stacks(Writer w, int x, int z, int p, int q, int N, long seed) {
            boolean atr = p >= 16 && p <= 30 && q >= 17 && q <= 29, edge = p == 0 || p == 46 || q == 0 || q == 46, row = fm(q, 5) < 2, cross = p >= 21 && p <= 25, ring = !atr && p >= 15 && p <= 31 && q >= 16 && q <= 30;
            for (int k = 0; k <= N; k++) {
                int y = F + k * T; int ql = k % 2 == 1 ? 12 : 32, s = p - 17; boolean hole = k > 0 && (q == ql || q == ql + 1) && s >= 3 && s <= 7;       // 從下一層上來的樓梯口
                if (k == 0) w.set(x, F, z, atr ? p == 16 || p == 30 || q == 17 || q == 29 ? GOLD : VELVET : OAK); else if (!atr && !hole) w.set(x, y, z, edge || ring && (p == 15 || p == 31 || q == 16 || q == 30) ? CARVED : OAK);
                if (k > 0 && atr) { if (p == 16 || p == 30 || q == 17 || q == 29) w.set(x, y, z, step(Blocks.DARK_OAK_STAIRS, p == 16 ? Direction.WEST : p == 30 ? Direction.EAST : q == 17 ? Direction.NORTH : Direction.SOUTH, true)); }
                boolean rail = k > 0 && !atr && !hole && (ring && (p == 15 || p == 31 || q == 16 || q == 30) || edge && !(p == 0 || p == 46 ? q >= 32 && q <= 34 && k == 1 : cross && k == 1));
                if (k == N) { if (rail) w.set(x, y + 1, z, RAIL); if (rail && fm(p + q, 9) == 0) w.set(x, y + 2, z, v(Blocks.LANTERN)); break; }
                int sq = k % 2 == 0 ? 12 : 32; if ((q == sq || q == sq + 1) && s >= 0 && s <= 7) { w.set(x, y + 1 + s, z, stairs(Blocks.DARK_OAK_STAIRS, Direction.EAST)); if (s > 0) w.set(x, y + s, z, PANEL); continue; }
                boolean sh = row && !cross && !atr && p > 0 && p < 46;
                if (sh) { boolean cap = p == 1 || p == 45 || p == 20 || p == 26 || (p == 15 || p == 31) && q > 16 && q < 30; for (int d = 1; d <= 6; d++) w.set(x, y + d, z, cap ? d == 1 || d == 4 ? CARVED : PANEL : shelf(seed, x, y + d, z)); w.set(x, y + 7, z, cap ? CARVED : PANEL); }
                else { if (rail) w.set(x, y + 1, z, RAIL);
                    if (!atr && fm(q, 5) == 3 && fm(p, 9) == 4) w.set(x, y + 7, z, HUNG); if (cross && fm(q, 5) == 0 && p == 23 && !atr) w.set(x, y + 7, z, HUNG);
                    if (!atr && fm(q, 5) == 2 && !cross && p > 1 && p < 45 && u(seed, x, z * 7L + k, 9065) < 0.06 && !(ring && (p == 15 || p == 31))) w.fill(x, y + 1, y + 6, z, ladder(Direction.SOUTH));
                    if (!atr && fm(q, 5) == 4 && !cross && p > 1 && p < 45 && u(seed, x, z * 7L + k, 9066) < 0.05) w.set(x, y + 1, z, m("book_pile")); }
            }
            if (atr) {                                                                    // 天井：閱覽桌和一路垂下來的吊燈
                int a = p - 23, b = q - 23; if (b == 0 && Math.abs(a) <= 3) { w.set(x, F + 1, z, m("table_wood")); if (Math.abs(a) == 2) w.set(x, F + 2, z, CANDLES); else if (a == 0) w.set(x, F + 2, z, m("book_pile")); } if (Math.abs(b) == 1 && fm(a, 2) == 0 && Math.abs(a) <= 3) w.set(x, F + 1, z, seat("seat_wood", b < 0 ? Direction.SOUTH : Direction.NORTH));
                if (Math.abs(a) == 5 && Math.abs(b) == 4) for (int k = 0; k <= N; k++) w.set(x, F + 4 + k * T, z, glow(12)); wheel(w, x, z, a, b, 4, F + N * T + 5);
            }
        }

        /** 整層唯一的一間：辦公室、茶室、客房。 */
        void centre(Writer w, int x, int z, int p, int q, long seed) {
            int H = 11; boolean edge = p == 0 || p == 46 || q == 0 || q == 46, off = p > 0 && p < 27 && q > 0 && q < 22, tea = p > 27 && p < 46 && q > 0 && q < 22, cor = q >= 32 && q <= 36, pass = p >= 13 && p <= 15 && q >= 22 && q < 32;
            w.set(x, F, z, OAK); w.fill(x, F + H + 1, F + 15, z, PANEL); if (edge) w.set(x, F + 15, z, CARVED); if (edge) { w.set(x, F + 16, z, RAIL); if (fm(p + q, 6) == 0) w.set(x, F + 17, z, v(Blocks.LANTERN)); }
            // 屋頂：露臺，兩排矮書架
            if (!edge && fm(q, 9) == 4 && fm(p, 12) > 2 && p < 44) { w.fill(x, F + 16, F + 19, z, shelf(seed, x, 3, z)); w.set(x, F + 20, z, half(Blocks.DARK_OAK_SLAB, false)); } if (fm(q, 9) == 0 && fm(p, 12) == 6 && !edge) { w.set(x, F + 16, z, CARVED); w.set(x, F + 17, z, CANDLES); }
            boolean door = q == 0 && (Math.abs(p - 14) <= 1 || Math.abs(p - 37) <= 1) || (p == 0 || p == 46) && q >= 33 && q <= 35, arch = p == 27 && q >= 9 && q <= 12;
            if (edge) { int o = p == 0 || p == 46 ? q : p; boolean post = fm(o, 6) == 0, win = fm(o, 6) == 3 && !cor; w.fill(x, F + 1, F + H, z, door ? AIR : post ? FLUTE : PANEL); w.set(x, F + 9, z, CARVED); if (door) { w.fill(x, F + 5, F + H, z, PANEL); w.set(x, F + 5, z, CARVED); w.set(x, F, z, GOLD); } else if (win) { w.fill(x, F + 3, F + 7, z, v(Blocks.LIGHT_BLUE_STAINED_GLASS)); w.set(x, F + 8, z, m("swan_glass")); } else if (post) { w.set(x, F + 1, z, CARVED); w.set(x, F + H, z, CARVED); } return; }
            if (off) { office(w, x, z, p, q, seed); return; } if (tea) { tea(w, x, z, p - 28, q - 1, seed); return; }
            if (cor || pass) { boolean mid = cor ? q >= 33 && q <= 35 : p == 14; w.set(x, F, z, mid ? VELVET : GOLD); if (cor && (q == 32 || q == 36) && fm(p, 9) == 6) w.fill(x, F + 1, F + 4, z, shelf(seed, x, 5, z)); if (cor && q == 34 && fm(p, 9) == 7) w.set(x, F + 5, z, glow(11)); if (cor && q == 34 && fm(p, 9) == 5 || pass && p == 14 && q == 27) hang(w, x, z, F + H, 3, HUNG); if (cor && (q == 32 || q == 36) && fm(p, 9) == 1) w.set(x, F + 1, z, v(Blocks.POTTED_BLUE_ORCHID)); return; }
            if (arch || q == 22 && p >= 13 && p <= 15) { w.fill(x, F + 5, F + H, z, PANEL); w.set(x, F + 5, z, CARVED); w.set(x, F, z, GOLD); return; }
            // 客房
            boolean north = q < 32; int[] cut = north ? new int[]{0, 12, 16, 27, 37, 46} : new int[]{0, 9, 18, 27, 37, 46}; int r = 0; while (r < 4 && p >= cut[r + 1]) r++; int a = p - cut[r], rw = cut[r + 1] - cut[r], b = north ? 31 - q : q - 37; int wallq = north ? 31 : 37;
            if (p == 27 && q < 22 || q == 22 || a == 0 || q == wallq) { w.fill(x, F + 1, F + H, z, a == 0 ? FLUTE : PANEL); w.set(x, F + 1, z, CARVED); w.set(x, F + 5, z, CARVED); if (q == wallq && a == rw / 2 && !(north && r == 1)) { w.set(x, F, z, GOLD); BlockState d = facing(Blocks.DARK_OAK_DOOR, north ? Direction.SOUTH : Direction.NORTH); w.set(x, F + 1, z, d); w.set(x, F + 2, z, d.setValue(BlockStateProperties.DOUBLE_BLOCK_HALF, net.minecraft.world.level.block.state.properties.DoubleBlockHalf.UPPER)); } return; }
            guest(w, x, z, a - 1, b - 1, rw - 1, 8, north ? r : r + 5, north, seed);
        }

        void office(Writer w, int x, int z, int p, int q, long seed) {
            int a = p - 14, y = F + 1; boolean rug = p > 3 && p < 24 && q > 3 && q < 19; w.set(x, F, z, !rug ? OAK : p == 4 || p == 23 || q == 4 || q == 18 ? GOLD : VELVET); w.set(x, F + 11, z, fm(p, 4) == 0 || fm(q, 4) == 0 ? CARVED : m("ceiling_art_" + ri(seed, fd(p, 4), fd(q, 4), 9067, 3)));
            // 一圈書架，門口和拱門留空；「閱讀清單」在桌子左邊
            boolean gap = q == 1 && Math.abs(a) <= 3 || p == 26 && q >= 7 && q <= 14 || q == 21 && Math.abs(a) <= 4, ringP = p == 1 || p == 26 || q == 1 || q == 21, win = p == 1 && fm(q, 6) == 3;
            if (ringP && !gap && !win) { for (int d = 0; d < 6; d++) w.set(x, y + d, z, q == 21 && p >= 5 && p <= 8 && d >= 1 && d <= 3 ? m("reading_shelf") : shelf(seed, x, y + d, z)); w.set(x, y + 6, z, step(Blocks.DARK_OAK_STAIRS, p == 1 ? Direction.WEST : p == 26 ? Direction.EAST : q == 1 ? Direction.NORTH : Direction.SOUTH, true)); }
            if (q == 21 && (a == 0 || a == 1)) { w.fill(x, y, y + 5, z, CARVED); for (int d = 0; d < 4; d++) w.set(x, y + 2 + d, z, m("portrait_" + (d * 2 + 1 - a))); } else if (q == 21 && Math.abs(a) <= 4) { w.fill(x, y, y + 6, z, a == -1 || a == 2 ? FLUTE : PANEL); w.set(x, y + 6, z, CARVED); }
            // 書桌：肖像底下，椅背靠牆；桌上是寫到一半的食譜、墨水、燭台
            if (q == 17 && a >= -3 && a <= 4) { w.set(x, y, z, a == -3 || a == 4 ? CARVED : step(Blocks.DARK_OAK_STAIRS, Direction.SOUTH, true)); if (a == -2) w.set(x, y + 1, z, CANDLES); if (a == 2) w.set(x, y + 1, z, m("book_pile")); if (a == 3) w.set(x, y + 1, z, m("columbina_mask")); if (a == -3 || a == 4) w.set(x, y + 1, z, v(Blocks.LANTERN)); }
            if (q == 19 && a == 0) w.set(x, y, z, seat("seat_blue", Direction.NORTH));
            // 三座讀書架：食譜、月之書、Azkhari 卷軸
            if (q == 6 && p == 5) w.lectern(x, y, z, Direction.EAST, "backrooms.book.906.meal.title", java.util.List.of("backrooms.book.906.meal.0", "backrooms.book.906.meal.1", "backrooms.book.906.meal.2"));
            if (q == 11 && p == 5) w.lectern(x, y, z, Direction.EAST, "backrooms.book.906.moon.title", java.util.List.of("backrooms.book.906.moon.0", "backrooms.book.906.moon.1"));
            if (q == 16 && p == 5) w.lectern(x, y, z, Direction.EAST, "backrooms.book.906.azkhari.title", java.util.List.of("backrooms.book.906.azkhari.0", "backrooms.book.906.azkhari.1"));
            // 大鍵琴和一夾樂譜；等身大的隊長玩偶；植物學的角落
            if (p >= 21 && p <= 23 && q == 17) w.set(x, y, z, m("piano_wood")); if (p >= 21 && p <= 23 && q == 16) { w.set(x, y, z, m("piano_keys")); if (p == 22) w.set(x, y + 1, z, m("sheet_folder")); } if (p == 22 && q == 14) w.set(x, y, z, seat("seat_wood", Direction.SOUTH));
            if (p == 24 && q == 4) { w.set(x, y, z, m("captain_plush_lo")); w.set(x, y + 1, z, m("captain_plush_hi")); }
            if (p == 3 && (q == 3 || q == 19) || p == 24 && q == 19) w.set(x, y, z, v(q == 3 ? Blocks.FLOWERING_AZALEA : Blocks.POTTED_FERN)); if (p == 4 && q == 3) w.set(x, y, z, v(Blocks.POTTED_WITHER_ROSE)); if (p == 3 && q == 4) w.set(x, y, z, v(Blocks.POTTED_LILY_OF_THE_VALLEY));
            // 中間：一張小圓桌、兩張椅子
            if (p == 20 && q == 7) { w.set(x, y, z, m("table_wood")); w.set(x, y + 1, z, m("tea_set")); } if (q == 7 && (p == 18 || p == 22)) w.set(x, y, z, seat("seat_blue", p == 18 ? Direction.EAST : Direction.WEST));
            int dx = p - 14, dz = q - 10; double d = Math.hypot(dx, dz); if (dx == 0 && dz == 0) { w.fill(x, F + 8, F + 10, z, CHAIN); w.set(x, F + 7, z, CARVED); } else if (d > 2.5 && d < 3.5) { w.set(x, F + 7, z, CARVED); w.set(x, F + 8, z, CANDLES); } else if (d < 3 && (dx == 0 || dz == 0)) w.set(x, F + 7, z, RAIL);
            if (fm(p, 7) == 5 && fm(q, 7) == 4) w.set(x, F + 5, z, glow(14));
        }

        /** 茶室：棕色護牆板、圓桌、壁爐和大鏡子、鋼琴、掛鐘、粉紅玻璃燈、白窗簾；東側是小廚房。 */
        void tea(Writer w, int x, int z, int a, int b, long seed) {
            int y = F + 1, W = 17, D = 20; w.set(x, F, z, fm(a + b, 2) == 0 ? OAK : v(Blocks.SPRUCE_PLANKS)); w.set(x, F + 11, z, fm(a, 6) == 0 || fm(b, 6) == 0 ? CARVED : v(Blocks.CALCITE)); int ca = a - 8, cb = b - 12; double d = Math.hypot(ca, cb);
            if (d < 6.4) w.set(x, F, z, d > 5.4 ? GOLD : VELVET); if (d < 1.6) { w.set(x, y, z, m("table_wood")); if (ca == 0 && cb == 0) w.set(x, y + 1, z, m("tea_set")); else if (ca == 0 || cb == 0) w.set(x, y + 1, z, ca == 1 ? v(Blocks.CAKE) : ca == -1 ? CANDLES : v(Blocks.FLOWER_POT)); }
            if (ca == 0 && Math.abs(cb) == 3 || cb == 0 && Math.abs(ca) == 3) w.set(x, y, z, seat("seat_blue", cb == -3 ? Direction.SOUTH : cb == 3 ? Direction.NORTH : ca < 0 ? Direction.EAST : Direction.WEST));
            boolean wall = a == 0 || a == W || b == 0 || b == D - 1 || b == D; if (b == D) { w.fill(x, y, F + 10, z, PANEL); } boolean gap = a == 0 && b >= 6 && b <= 13 || b == 0 && Math.abs(a - 9) <= 3;
            if (b == D - 1 && Math.abs(ca) <= 3) {                                          // 壁爐：石框、火、上面一面大鏡子
                w.fill(x, y, y + 6, z, Math.abs(ca) == 3 ? v(Blocks.QUARTZ_PILLAR) : v(Blocks.BRICKS)); if (Math.abs(ca) <= 1) { w.set(x, y, z, v(Blocks.CAMPFIRE)); w.set(x, y + 1, z, AIR); } if (Math.abs(ca) < 3) { w.set(x, y + 2, z, v(Blocks.SMOOTH_QUARTZ)); w.fill(x, y + 3, y + 6, z, Math.abs(ca) == 2 ? v(Blocks.GOLD_BLOCK) : m("washroom_mirror")); } }
            else if (b == D - 1 && Math.abs(ca) == 5) { w.set(x, y, z, m("table_wood")); w.set(x, y + 1, z, v(Blocks.PINK_STAINED_GLASS)); w.set(x, y + 2, z, half(Blocks.CUT_COPPER_SLAB, false)); w.set(x, y + 1, z, v(Blocks.PEARLESCENT_FROGLIGHT)); }
            if (a == W && b >= 2 && b <= 9) { int k = b - 2; w.set(x, y, z, k == 1 ? facing(Blocks.FURNACE, Direction.WEST) : k == 2 ? facing(Blocks.SMOKER, Direction.WEST) : k == 4 ? v(Blocks.WATER_CAULDRON).setValue(BlockStateProperties.LEVEL_CAULDRON, 3) : v(Blocks.BARREL)); if (k != 1 && k != 2) w.set(x, y + 2, z, k < 4 ? m("archive_shelf_1") : facing(Blocks.CHISELED_BOOKSHELF, Direction.WEST)); w.set(x, y + 3, z, half(Blocks.DARK_OAK_SLAB, false)); if (k == 0 || k == 6) w.set(x, y + 1, z, v(Blocks.FLOWER_POT)); if (k == 7) w.set(x, y + 1, z, m("tea_set")); }
            if (a == W - 1 && b >= 2 && b <= 9) w.set(x, F, z, v(Blocks.POLISHED_DIORITE));
            if (a == 1 && b >= 15 && b <= 17) { w.set(x, y, z, m("piano_keys")); if (b == 16) w.set(x, y + 1, z, m("sheet_folder")); } if (a == 0 && b >= 15 && b <= 17) w.fill(x, y, y + 1, z, m("piano_black")); if (a == 3 && b == 16) w.set(x, y, z, seat("seat_wood", Direction.WEST));
            if (a == 0 && b == 3) { w.fill(x, y, y + 2, z, CARVED); w.set(x, y + 3, z, m("clock_dial")); w.set(x, y + 4, z, CARVED); }
            if (a == W && b >= 12 && b < D - 1) { boolean cur = fm(b, 3) != 1; w.fill(x, y, y + 6, z, cur ? v(Blocks.WHITE_WOOL) : m("piano_wood")); if (!cur) w.fill(x, y + 1, y + 4, z, v(Blocks.OCHRE_FROGLIGHT)); }
            if (wall && !gap && b < D - 1 && a != W && !(a == 0 && (b == 3 || b >= 15))) { w.fill(x, y, y + 1, z, trapWall(a, b)); }
            if (ca == 0 && cb == 0) hang(w, x, z, F + 10, 3, HUNG); if (Math.abs(ca) == 5 && Math.abs(cb) == 5 || ca == 0 && b == 3) w.set(x, F + 6, z, glow(12));
        }
        private static BlockState trapWall(int a, int b) { return a == 0 ? trap(Blocks.DARK_OAK_TRAPDOOR, Direction.EAST) : trap(Blocks.DARK_OAK_TRAPDOOR, Direction.SOUTH); }

        /** 客房：每一間的顏色不一樣；最後一間是 Tom 的。 */
        void guest(Writer w, int x, int z, int a, int b, int rw, int rd, int n, boolean north, long seed) {
            int y = F + 1; Block[] wool = {Blocks.BLUE_WOOL, Blocks.PURPLE_WOOL, Blocks.GREEN_WOOL, Blocks.RED_WOOL, Blocks.CYAN_WOOL, Blocks.BROWN_WOOL, Blocks.PINK_WOOL, Blocks.LIGHT_BLUE_WOOL, Blocks.YELLOW_WOOL, Blocks.BLACK_WOOL}, beds = {Blocks.BLUE_BED, Blocks.PURPLE_BED, Blocks.GREEN_BED, Blocks.RED_BED, Blocks.CYAN_BED, Blocks.BROWN_BED, Blocks.PINK_BED, Blocks.LIGHT_BLUE_BED, Blocks.YELLOW_BED, Blocks.BLACK_BED};
            boolean tom = n == 9; Direction head = north ? Direction.NORTH : Direction.SOUTH, face = head.getOpposite(); int m = rw / 2, far = rd - 1; if (a > 0 && a < rw - 1 && b > 0 && b < far) w.set(x, F, z, v(wool[n]));
            if ((a == m - 1 || a == m) && b >= far - 1 && b <= far) w.set(x, y, z, bed(beds[n], head, b == far)); if (b == far && (a == m - 2 || a == m + 1)) { w.set(x, y, z, m("table_wood")); w.set(x, y + 1, z, a == m + 1 ? CANDLES : v(Blocks.POTTED_BLUE_ORCHID)); }
            if (a == 0 && b >= 2 && b <= 5) for (int d = 0; d < 4; d++) w.set(x, y + d, z, shelf(seed, x, y + d, z)); if (a == rw - 1 && b == 3) w.set(x, y, z, seat("seat_blue", Direction.WEST)); if (a == rw - 1 && b >= far - 1) w.fill(x, y, y + 2, z, v(Blocks.STRIPPED_DARK_OAK_WOOD));
            if (tom && a == 1 && b == 1) w.lectern(x, y, z, face, "backrooms.book.906.tom.title", java.util.List.of("backrooms.book.906.tom.0", "backrooms.book.906.tom.1")); if (a == m && b == rd / 2) hang(w, x, z, F + 11, 5, HUNG);
        }
    }
}
