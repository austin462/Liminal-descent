package dev.backrooms.gen;

import static dev.backrooms.gen.G.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** Level 445–471。 */
final class FourHundreds3 {
    /** 重複的森林：一片漆黑、完全平坦，直走二十分鐘會看到同一個地標。中間有一座叫「紅樹林」的小鎮。 */
    static final class L445 extends Kit4 {
        static final int P = 1536;                                   // 走一圈就回到同樣的地方
        L445() { super("level_445"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 500 + ri(seed, x, z, 6601, 500), F + 1, fd(z, P) * P + 200 + ri(seed, x, z, 6602, 300)); }
        static boolean town(int a, int b) { return Math.abs(a) < 92 && b > -34 && b < 100; }

        @Override public void column(Writer w, int x0, int z0, long seed) {
            int x = fm(x0, P), z = fm(z0, P), a = x - 1000, b = z - 900; w.set(x0, 0, z0, BEDROCK); w.fill(x0, 1, F - 1, z0, DIRT); w.set(x0, F, z0, nn(seed, x, z, 12, 6603) > 0.6 ? v(Blocks.PODZOL) : GRASS);
            if (town(a, b)) {                                                            // 紅樹林：T 字路、圓環、磚砌人行道、十間組合屋
                double ring = Math.hypot(a, b); boolean road = Math.abs(b) < 4 || Math.abs(a) < 4 && b > 0 || ring < 15 && ring > 7, walk = !road && (Math.abs(b) < 7 || Math.abs(a) < 7 && b > 0 || ring < 18 && ring >= 15);
                if (ring <= 7) { w.set(x0, F, z0, ring > 6 ? v(Blocks.BRICKS) : GRASS); if (ring < 1) { w.fill(x0, F + 1, F + 6, z0, v(Blocks.OAK_LOG)); } else if (ring < 5) w.fill(x0, F + 5, F + 11 - (int) ring, z0, leaf(Blocks.OAK_LEAVES)); return; }
                if (road) { w.set(x0, F, z0, m("asphalt")); return; } if (walk) { w.set(x0, F, z0, v(Blocks.BRICKS)); if (fm(a + b, 17) == 0 && (Math.abs(b) == 6 || Math.abs(a) == 6)) { w.fill(x0, F + 1, F + 4, z0, v(Blocks.IRON_BARS)); w.set(x0, F + 5, z0, v(Blocks.LANTERN).setValue(net.minecraft.world.level.block.LanternBlock.HANGING, false)); } else if (fm(a + b, 17) == 8 && (Math.abs(b) == 6 || Math.abs(a) == 6)) w.set(x0, F + 1, z0, half(Blocks.SPRUCE_SLAB, false)); return; }
                for (int k = 0; k < 10; k++) {
                    boolean side = k > 5; int hx = side ? (k % 2 == 0 ? -25 : 11) : (k < 3 ? -1 : 1) * (28 + k % 3 * 22) - 7, hz = side ? 30 + (k - 6) / 2 * 28 : k % 2 == 0 ? -21 : 9; int p = a - hx, q = b - hz; if (p < -1 || q < -1 || p > 15 || q > 11) continue;
                    if (cottage(w, x0, z0, p, q, 15, 11, F, 4, v(new Block[]{Blocks.OAK_PLANKS, Blocks.BIRCH_PLANKS, Blocks.STRIPPED_SPRUCE_WOOD}[k % 3]), v(Blocks.SMOOTH_STONE), v(Blocks.SPRUCE_PLANKS), v(Blocks.YELLOW_STAINED_GLASS))) {
                        if (p == 9 && q != 6) w.fill(x0, F + 1, F + 4, z0, v(Blocks.OAK_PLANKS)); if (p == 4 && q == 5 || p == 12 && q == 4) w.set(x0, F + 4, z0, HUNG); if (q == 1 && p < 6) w.set(x0, F + 1, z0, p == 2 ? v(Blocks.FURNACE).setValue(net.minecraft.world.level.block.FurnaceBlock.FACING, S) : p == 4 ? v(Blocks.CAULDRON) : v(Blocks.BARREL)); if (p == 11 && q == 2) w.set(x0, F + 1, z0, bed(Blocks.GREEN_BED, N, false)); if (p == 11 && q == 1) w.set(x0, F + 1, z0, bed(Blocks.GREEN_BED, N, true)); if (p == 4 && q == 7) w.set(x0, F + 1, z0, m("table_wood")); if (p == 13 && q == 8 && k < 2) w.chest(x0, F + 1, z0, WEST, h(seed, x, z, 6604)); } return;
                } if (u(seed, x, z, 6605) < 0.2) w.set(x0, F + 1, z0, v(Blocks.SHORT_GRASS)); return;
            }
            if (fm(x, 384) == 190 && fm(z, 384) > 180 && fm(z, 384) < 186 || fm(z, 384) == 183 && fm(x, 384) > 187 && fm(x, 384) < 193) { w.fill(x0, F - 2, F - 1, z0, m("odd_pool")); w.set(x0, F, z0, m("odd_pool")); return; }      // 奇異的小水池
            int tx = fm(x, 256) - 128, tz = fm(z, 256) - 40; double sp = Math.hypot(tx, tz); if (sp < 9) { boolean shine = fm(fd(x, 256) + fd(z, 256), 2) == 0; if (sp < 1.6) w.fill(x0, F + 1, F + 14, z0, shine ? m("shining_tree") : m("jet_black_tree")); else if (sp < 6 - Math.abs(tx * tz % 3)) w.fill(x0, F + 9 + (int) sp / 2, F + 17 - (int) sp, z0, shine ? leaf(Blocks.AZALEA_LEAVES) : v(Blocks.BLACK_WOOL)); return; }
            Outdoor2.Ground gg = (s, t) -> town(s - 1000, t - 900) || Math.hypot(fm(s, 256) - 128, fm(t, 256) - 40) < 10 || s < 5 || t < 5 || s > P - 6 || t > P - 6 ? -60 : F;
            int c = fd(x, 11), d = fd(z, 11), cx = c * 11 + 5, cz = d * 11 + 5; if (u(seed, c, d, 6606) < 0.55 && gg.y(cx, cz) > 0) { double q = Math.hypot(x - cx, z - cz); int H = 14 + ri(seed, c, d, 6607, 10); if (q < 0.8) w.fill(x0, F + 1, F + H, z0, v(Blocks.SPRUCE_LOG)); else if (q < 5.2) { int top = F + H + 2 - (int) (q * 3.6); for (int y = F + 3; y <= top; y++) if (q < 5.2 - (y - F) * 4.4 / H + (fm(y, 3) == 0 ? 0.7 : -0.4)) w.set(x0, y, z0, leaf(Blocks.SPRUCE_LEAVES)); } if (q < 5.2 && q >= 0.8) return; if (q < 0.8) return; }
            if (Outdoor2.tree(w, x0, z0, F, 16, 11, 0.6, Blocks.OAK_LOG, leaf(Blocks.OAK_LEAVES), seed, 6610, (s, t) -> gg.y(fm(s, P), fm(t, P)))) return; double k = u(seed, x, z, 6616); if (k < 0.05) w.set(x0, F + 1, z0, leaf(Blocks.AZALEA_LEAVES)); else if (k < 0.3) w.set(x0, F + 1, z0, v(k < 0.2 ? Blocks.FERN : Blocks.SHORT_GRASS));
        }
    }

    /** 牢中走廊：淺海中的島與石監獄。離島越遠水越少，最後只剩濕泥平原。監獄裡面比外面大得多。 */
    static final class L448 extends Kit4 {
        static final int P = 1300, PX = 260, PZ = 170;
        L448() { super("level_448"); }
        static double r(int x, int z) { return Math.hypot((fm(x, P) - 650) * 0.72, fm(z, P) - 650); }
        static int ground(long s, int x, int z) { double d = r(x, z); return d < 170 ? F + 8 + (int) (nn(s, x, z, 60, 6621) * 3) : d < 214 ? F + 8 - (int) ((d - 170) / 44 * 8) : F + (d > 330 ? (int) (nn(s, x, z, 50, 6622) * 2) - 1 : -3 + (int) (nn(s, x, z, 30, 6623) * 2)); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 650, sz = fd(z, P) * P + 650 + 132; return at(sx, ground(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 650, b = fm(z, P) - 650, g = ground(seed, x, z), y0 = F + 8; double d = r(x, z); boolean mud = d > 205; terr(w, x, z, g, mud ? d > 330 ? MUD : v(Blocks.BROWN_CONCRETE_POWDER) : v(Blocks.COARSE_DIRT), DIRT); if (d > 205 && d < 330 && g < F) w.fill(x, g + 1, F - (int) Math.max(0, (d - 270) / 25), z, WATER);
            if (d > 340) { int p = fm(x, 97) - 40, q = fm(z, 89) - 40; if (u(seed, fd(x, 97), fd(z, 89), 6624) < 0.4) { double k = Math.hypot(p, q * 1.3); if (k < 7) { int up = (int) (6 - k * 0.8); w.fill(x, g, g + Math.max(0, up), z, v(Blocks.PACKED_MUD)); if (Math.abs(p) < 2 && q > 0 && q < 6) { w.fill(x, g + 1, g + 2, z, q < 3 ? m("cave_mouth") : AIR); } } } else if (u(seed, x, z, 6625) < 0.03) w.set(x, g, z, v(Blocks.CLAY)); return; }
            int ax = Math.abs(a), az = Math.abs(b), W = PX / 2, D = PZ / 2; if (ax > W || az > D) { if (d < 200 && u(seed, x, z, 6626) < 0.4) w.set(x, g + 1, z, v(u(seed, x, z, 6627) < 0.8 ? Blocks.DEAD_BUSH : Blocks.SHORT_GRASS)); return; }
            w.fill(x, y0 - 4, y0, z, v(Blocks.STONE_BRICKS)); w.fill(x, y0 + 1, y0 + 34, z, AIR); boolean tw = ax > W - 14 && az > D - 14, edge = ax > W - 4 || az > D - 4; BlockState stone = nn(seed, x, z, 5, 6628) > 0.6 ? v(Blocks.CRACKED_STONE_BRICKS) : v(Blocks.STONE_BRICKS);
            if (edge || tw) { int top = y0 + (tw ? 40 : 28); w.fill(x, y0 + 1, top, z, stone); if (fm(a + b, 4) < 2) w.set(x, top + 1, z, stone); if (ax < 5 && b > 0) { int y = round(ax, 5, 9); w.fill(x, y0 + 1, y0 + Math.max(4, y), z, AIR); if (az == D - 2 && ax < 5) w.fill(x, y0 + 5, y0 + 9, z, v(Blocks.IRON_BARS)); } else if (!tw && fm(ax > W - 4 ? b : a, 9) == 4) w.fill(x, y0 + 14, y0 + 18, z, v(Blocks.IRON_BARS)); return; }
            // 牢房大廳：每 26 格一條，兩側三層牢房、鐵走道、天窗
            int lane = 28, p = fm(b + D, lane), i = fd(b + D, lane); w.set(x, y0 + 28, z, p > 9 && p < 18 && fm(a, 12) > 3 ? v(Blocks.LIGHT_BLUE_STAINED_GLASS) : stone); boolean cross = ax < 5 || Math.abs(ax - 90) < 3;
            if (cross) { if (fm(b, 12) == 6 && ax == 4) w.set(x, y0 + 5, z, v(Blocks.LANTERN)); w.set(x, y0, z, v(Blocks.POLISHED_ANDESITE)); for (int f = 1; f < 3; f++) if (p > 7 && p < 20 && ax > 2) w.set(x, y0 + f * 7, z, m("metal_grating")); return; }
            boolean cell = p < 8 || p > 19; int q = p < 8 ? 7 - p : p - 20, cx = fm(a, 7), c = fd(a, 7);
            if (!cell) { w.set(x, y0, z, u(seed, x, z, 6629) < 0.15 ? v(Blocks.CRACKED_STONE_BRICKS) : v(Blocks.ANDESITE)); for (int f = 1; f < 3; f++) if (p < 10 || p > 17) { w.set(x, y0 + f * 7, z, m("metal_grating")); if (p == 9 || p == 18) w.set(x, y0 + f * 7 + 1, z, v(Blocks.IRON_BARS)); } else if (fm(a, 45) == 20) w.set(x, y0 + f * 7, z, m("metal_grating")); if (fm(a, 45) > 22 && fm(a, 45) < 31 && p == 13) { int k = fm(a, 45) - 23; w.set(x, y0 + k, z, step(Blocks.STONE_BRICK_STAIRS, EAST, false)); } if (fm(a, 14) == 3 && p == 13) { w.fill(x, y0 + 24, y0 + 27, z, CHAIN); w.set(x, y0 + 23, z, u(seed, x, z, 6630) < 0.5 ? v(Blocks.LANTERN).setValue(net.minecraft.world.level.block.LanternBlock.HANGING, true) : v(Blocks.SOUL_LANTERN).setValue(net.minecraft.world.level.block.LanternBlock.HANGING, true)); } return; }
            for (int f = 0; f < 4; f++) { int y = y0 + f * 7; if (f == 3) { w.fill(x, y, y0 + 27, z, stone); break; } w.set(x, y, z, v(Blocks.STONE)); boolean side = cx == 0 || q == 7; w.fill(x, y + 1, y + 6, z, side ? stone : AIR); if (q == 0 && cx != 0) { double k = u(seed, c, i * 8 + f * 2 + (p < 8 ? 0 : 1), 6631); w.fill(x, y + 1, y + 6, z, cx == 3 ? AIR : v(Blocks.IRON_BARS)); w.fill(x, y + 4, y + 6, z, stone); if (cx == 3) { if (k < 0.05) exit(w, x, y + 1, z, "metal"); else if (k < 0.6) w.fill(x, y + 1, y + 3, z, v(Blocks.IRON_BARS)); } } if (q == 6 && cx == 2) w.set(x, y + 1, z, half(Blocks.SPRUCE_SLAB, false)); if (q == 5 && cx == 2) w.set(x, y + 1, z, half(Blocks.SPRUCE_SLAB, false)); if (q == 6 && cx == 5) w.set(x, y + 1, z, v(Blocks.CAULDRON)); if (q == 7 && cx == 4) w.set(x, y + 5, z, v(Blocks.IRON_BARS)); if (q == 6 && cx == 4 && u(seed, x, z + f, 6632) < 0.04) w.chest(x, y + 1, z, p < 8 ? S : N, h(seed, x, z, 6633 + f)); if (q == 7 && cx == 3 && u(seed, c, i + f * 31, 6634) < 0.12) w.fill(x, y + 1, y + 3, z, v(Blocks.RED_NETHER_BRICKS)); }
        }
    }

    /** 石門後的書房：最早的《伊利亞德》。離開以後什麼都不會記得。 */
    static final class L450 extends Kit4 {
        static final int P = 160;
        L450() { super("level_450"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 80, F + 1, fd(z, P) * P + 116); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 80, b = fm(z, P) - 80, c = Math.abs(a); w.fill(x, F - 8, F + 40, z, STONE); if (c > 34 || b < -44 || b > 42) return;
            BlockState wall = nn(seed, x, z, 4, 6641) > 0.55 ? v(Blocks.SMOOTH_SANDSTONE) : v(Blocks.CUT_SANDSTONE); int H = b > 38 ? 7 : 22 - (int) (Math.max(0, c - 14) * 0.6); boolean e = c >= 33 || b <= -43 || b > 38 && c > 6; w.set(x, F, z, u(seed, x, z, 6642) < 0.2 ? v(Blocks.PACKED_MUD) : v(Blocks.SMOOTH_SANDSTONE)); if (e) { w.fill(x, F + 1, F + H, z, wall); return; } w.fill(x, F + 1, F + H, z, AIR); w.set(x, F + H + 1, z, v(Blocks.CHISELED_SANDSTONE));
            if (b == 42) { w.fill(x, F + 1, F + 7, z, wall); if (c == 3 || c == 2) w.fill(x, F + 1, F + 4, z, m("stone_door_twin")); return; }                                            // 兩扇一樣的石門
            if (b > 38) return; if (b == -42 && c < 30) { w.fill(x, F + 1, F + H, z, c < 14 && fm(c, 5) != 0 ? m("greek_tablet") : wall); if (c < 3) w.fill(x, F + 5, F + 14, z, m("greek_tablet")); return; }
            if ((c == 15 || c == 16) && fm(b, 13) < 2) { w.fill(x, F + 1, F + H, z, v(Blocks.SMOOTH_SANDSTONE)); return; } if (c > 17 && fm(b, 6) < 2 && c < 31 && b < 36) { int hh = fm(b, 12) < 6 ? 9 : 6; for (int y = 1; y <= hh; y++) w.set(x, F + y, z, y % 4 == 0 ? v(Blocks.SPRUCE_PLANKS) : u(seed, x, z * 40 + y, 6643) < 0.14 ? AIR : u(seed, x, z * 40 + y, 6644) < 0.4 ? m("greek_tablet") : m("antique_books")); return; }
            if (c == 32 && fm(b, 9) == 4) { w.set(x, F + 4, z, m(fm(b, 2) == 0 ? "art_temple" : "art_ocean")); } if (c < 9 && b > -30 && b < 30 && fm(b, 15) < 4 && c < 5) { w.set(x, F + 1, z, half(Blocks.SMOOTH_SANDSTONE_SLAB, true)); if (u(seed, x, z, 6645) < 0.4) w.set(x, F + 2, z, m(u(seed, x, z, 6646) < 0.5 ? "book_pile" : "scattered_paper")); if (c == 4) w.set(x, F + 1, z, v(Blocks.SMOOTH_SANDSTONE)); }
            if (c == 7 && fm(b, 15) == 2) w.set(x, F + 1, z, v(Blocks.SMOOTH_SANDSTONE)); if (c == 7 && fm(b, 15) == 2) w.set(x, F + 2, z, v(Blocks.LANTERN)); if ((c == 0 || c == 24) && fm(b, 13) == 6) { w.fill(x, F + 10, F + 22, z, c == 0 ? CHAIN : AIR); w.set(x, F + 9, z, glow(14)); if (c == 0) w.set(x, F + 10, z, v(Blocks.LANTERN).setValue(net.minecraft.world.level.block.LanternBlock.HANGING, true)); } if (c == 6 && fm(b, 22) == 11) w.set(x, F + 1, z, m("exhibit_bust")); if (c == 24 && b == 37) w.chest(x, F + 1, z, N, h(seed, x, z, 6647));
        }
    }

    /** 天堂 451：曾經有一千個人住在這片花田裡。現在小鎮空了，田中央多了一個洞。 */
    static final class L451 extends Kit4 {
        static final int P = 900;
        L451() { super("level_451"); }
        static double pit(long s, int x, int z) { return Math.hypot(fm(x, P) - 620, fm(z, P) - 450) + (nn(s, x, z, 16, 6651) - 0.5) * 16; }
        static int flat(long s, int x, int z) { double t = Math.min(1, Math.max(0, Math.max(Math.abs(fm(x, P) - 260), Math.abs(fm(z, P) - 450)) - 104) / 50.0); return F + 46 + (int) (nn(s, x, z, 110, 6652) * 12 * t); }
        static int ground(long s, int x, int z) { double d = pit(s, x, z); int g = flat(s, x, z); return d > 96 ? g : (int) (g - Math.pow((96 - d) / 96, 0.42) * 70); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 60, sz = fd(z, P) * P + 450; return at(sx, ground(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int g = ground(seed, x, z), a = fm(x, P) - 260, b = fm(z, P) - 450; double d = pit(seed, x, z); if (d < 96) { terr(w, x, z, g, d < 12 ? BLACK : d < 40 ? v(Blocks.DEEPSLATE) : STONE, STONE); if (d < 6) w.set(x, g, z, m("dirt_hatch")); else if (d > 60 && u(seed, x, z, 6653) < 0.05) w.set(x, g + 1, z, v(Blocks.COBBLESTONE)); return; }
            boolean town = Math.abs(a) < 100 && Math.abs(b) < 100; double wilt = Math.max(0, 1 - (d - 96) / 170); terr(w, x, z, g, wilt > u(seed, x, z, 6654) ? v(Blocks.COARSE_DIRT) : GRASS, DIRT); if (!town) { double k = u(seed, x, z, 6655), kind = n(seed, x, z, 22, 6656); if (Math.abs(b) < 3 && a < 0) { w.set(x, g, z, v(Blocks.DIRT_PATH)); return; } if (k < 0.5) w.set(x, g + 1, z, wilt > u(seed, x, z, 6657) ? v(Blocks.DEAD_BUSH) : v(kind < 0.35 ? Blocks.POPPY : kind < 0.45 ? Blocks.OXEYE_DAISY : kind < 0.55 ? Blocks.CORNFLOWER : kind < 0.7 ? Blocks.DANDELION : Blocks.PINK_TULIP)); else if (k < 0.503) w.set(x, g + 1, z, v(Blocks.BARREL)); return; }
            int C = 25, p = fm(a, C), q = fm(b, C), i = fd(a, C), j = fd(b, C); if (p < 4 || q < 4) { w.set(x, g, z, u(seed, x, z, 6658) < 0.7 ? v(Blocks.DIRT_PATH) : GRAVEL); if (p == 3 && q == 3) { w.fill(x, g + 1, g + 3, z, v(Blocks.OAK_FENCE)); w.set(x, g + 4, z, v(Blocks.LANTERN)); } return; } double k = u(seed, i, j, 6659); boolean big = k < 0.18; int sx = big ? 19 : 13 + ri(seed, i, j, 6660, 3), sz = big ? 17 : 11, pp = p - 5, qq = q - 5; BlockState wall = big ? v(Blocks.WHITE_TERRACOTTA) : v(new Block[]{Blocks.OAK_PLANKS, Blocks.SPRUCE_PLANKS, Blocks.WHITE_CONCRETE, Blocks.BIRCH_PLANKS}[ri(seed, i, j, 6661, 4)]);
            if (cottage(w, x, z, pp, qq, sx, sz, g, big ? 6 : 4, wall, v(Blocks.SPRUCE_PLANKS), big ? v(Blocks.RED_TERRACOTTA) : v(Blocks.DARK_OAK_PLANKS), PANE)) {
                if (big) { if (fm(pp, 4) == 2 && (qq == 3 || qq == 7 || qq == 11)) w.set(x, g + 1, z, k < 0.06 ? bed(Blocks.WHITE_BED, N, false) : m("table_wood")); if (k < 0.06 && fm(pp, 4) == 2 && (qq == 2 || qq == 6 || qq == 10)) w.set(x, g + 1, z, bed(Blocks.WHITE_BED, N, true)); if (k >= 0.06 && fm(pp, 4) == 2 && (qq == 4 || qq == 8 || qq == 12)) w.set(x, g + 1, z, seat("seat_wood", N)); if (pp == 9 && qq == 8) w.set(x, g + 6, z, HUNG); }
                else { if (pp == 3 && qq == 3) w.set(x, g + 1, z, m("table_wood")); if (pp == 3 && qq == 4) w.set(x, g + 1, z, seat("seat_wood", N)); if (pp == 9 && qq == 3) w.set(x, g + 1, z, bed(Blocks.YELLOW_BED, N, false)); if (pp == 9 && qq == 2) w.set(x, g + 1, z, bed(Blocks.YELLOW_BED, N, true)); if (pp == 1 && qq == 7 && u(seed, i, j, 6662) < 0.4) w.chest(x, g + 1, z, EAST, h(seed, x, z, 6663)); if (pp == 6 && qq == 1) w.set(x, g + 1, z, v(Blocks.FURNACE).setValue(net.minecraft.world.level.block.FurnaceBlock.FACING, S)); } return; }
            if (pp >= -1 && pp <= sx && qq >= -1 && qq <= sz) return; if (u(seed, x, z, 6664) < 0.12) w.set(x, g + 1, z, v(wilt > 0.3 ? Blocks.DEAD_BUSH : Blocks.POPPY));
        }
    }

    /** 冰凍深空：零下 68 度、甲烷湖、亂掉的重力。能待的只有地下的避難所。 */
    static final class L456 extends Kit4 {
        static final int C = 210, U = F - 14;
        L456() { super("level_456"); }
        static int ground(long s, int x, int z) { int bx = fm(x, C) - 105, bz = fm(z, C) - 105; double t = Math.min(1, Math.max(0, Math.max(Math.abs(bx), Math.abs(bz)) - 12) / 24.0), y = F + 12 + nn(s, x, z, 80, 6671) * 20 + Math.pow(1 - Math.abs(nn(s, x, z, 44, 6672) - 0.5) * 2, 5) * 12; int c = F + 12 + (int) (nn(s, x - bx, z - bz, 80, 6671) * 20); return (int) (c + (y - c) * t); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, C) * C + 105, sz = fd(z, C) * C + 105 + 9; return at(sx, ground(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int g = ground(seed, x, z), a = fm(x, C) - 105, b = fm(z, C) - 105, i = fd(x, C), j = fd(z, C); double k = nn(seed, x, z, 12, 6673), lake = nn(seed, x, z, 60, 6674); boolean near = Math.max(Math.abs(a), Math.abs(b)) < 22; terr(w, x, z, g, k > 0.62 ? v(Blocks.SNOW_BLOCK) : m("shallow_ice"), m("base_ice")); if (lake > 0.7 && !near) { int dep = (int) Math.min(7, (lake - 0.7) * 70); w.fill(x, g - dep, g, z, m("methane_lake")); w.set(x, g - dep - 1, z, m("base_ice")); }
            else if (!near) { if (Math.abs(n(seed, x, z, 24, 6675) - 0.5) < 0.006) { w.fill(x, g - 5, g, z, AIR); w.set(x, g - 6, z, m("base_ice")); } int cx = fd(x, 34), cz = fd(z, 34); if (u(seed, cx, cz, 6676) < 0.4) { int hx = cx * 34 + 17, hz = cz * 34 + 17; double d = Math.hypot(x - hx, z - hz); int r = 2 + ri(seed, cx, cz, 6677, 5), y = ground(seed, hx, hz) + 14 + ri(seed, cx, cz, 6678, 40); if (d < r) { int up = (int) Math.sqrt(r * r - d * d); w.fill(x, y - up * 2, y + up, z, u(seed, x, z, 6679) < 0.5 ? v(Blocks.BLUE_ICE) : m("shallow_ice")); } } }          // 往上飄的冰塊
            // 地面上的廢墟
            if (Math.abs(a) < 9 && Math.abs(b) < 7) { boolean e = Math.abs(a) == 8 || Math.abs(b) == 6; int hh = 2 + (int) (nn(seed, x, z, 4, 6680) * 5); w.fill(x, g - 5, g, z, m("frost_concrete")); if (e && !(b == 6 && Math.abs(a) < 2)) w.fill(x, g + 1, g + hh, z, m("frost_concrete")); }
            // 地下避難所：走廊格網 + 房間，彼此連通幾百公里
            int G = 42, p = fm(x, G) - 21, q = fm(z, G) - 21; w.fill(x, U - 3, U + 7, z, m("frost_concrete")); boolean hall = Math.abs(p) < 2 || Math.abs(q) < 2, room = Math.abs(p) < 12 && Math.abs(q) < 10; int ci = fd(x, G), cj = fd(z, G), kind = ri(seed, ci, cj, 6681, 5); if (room && kind > 0) { boolean e = Math.abs(p) == 11 || Math.abs(q) == 9; if (!e || hall) { w.fill(x, U + 1, U + 5, z, AIR); if (e) w.fill(x, U + 4, U + 5, z, m("frost_concrete")); else {
                if (kind == 1) { if (Math.abs(q) == 6 && fm(p, 4) == 2) w.set(x, U + 1, z, bed(Blocks.GRAY_BED, N, false)); if (Math.abs(q + 1) == 6 && fm(p, 4) == 2 && q < 0) w.set(x, U + 1, z, bed(Blocks.GRAY_BED, N, true)); if (q == 5 && fm(p, 4) == 2) w.set(x, U + 1, z, bed(Blocks.GRAY_BED, N, true)); if (p == 9 && q == -7) w.chest(x, U + 1, z, S, h(seed, x, z, 6682)); }
                if (kind == 2) { if (fm(p, 5) == 3 && Math.abs(q) > 3 && Math.abs(q) < 8) w.fill(x, U + 1, U + 3, z, u(seed, x, z, 6683) < 0.4 ? v(Blocks.BARREL) : v(Blocks.SPRUCE_PLANKS)); if (p == -9 && q == 7) w.chest(x, U + 1, z, N, h(seed, x, z, 6684)); }
                if (kind == 3) { if (Math.abs(p) > 4 && Math.abs(p) < 9 && Math.abs(q) > 3 && Math.abs(q) < 8) w.fill(x, U + 1, U + 4, z, m("boiler_plate")); if (Math.abs(q) == 3 && Math.abs(p) > 3) w.set(x, U + 5, z, m("rusty_pipes"));                                                     // 鍋爐房深處的凍傷室
                    if (p >= 6 && q <= -4) { w.fill(x, U + 1, U + 5, z, p == 6 || q == -4 ? v(Blocks.BLUE_ICE) : AIR); if (p == 6 && q == -6) w.fill(x, U + 1, U + 2, z, AIR); if (p == 10 && q == -6) exit(w, x, U + 1, z, "metal"); } }
                if (kind == 4) { double d = Math.hypot(p, q); if (d > 5 && d < 8 && u(seed, x, z, 6685) < 0.7) w.fill(x, U + 1, U + 1 + ri(seed, x, z, 6686, 3), z, v(u(seed, x, z, 6687) < 0.5 ? Blocks.SPRUCE_LOG : Blocks.IRON_BARS)); if (d < 3) w.set(x, U + 1, z, v(Blocks.HAY_BLOCK)); } } if (p == 3 && q == 3) w.set(x, U + 5, z, u(seed, ci, cj, 6688) < 0.5 ? BULB : AIR); } }
            else if (hall) { w.fill(x, U + 1, U + 4, z, AIR); if (fm(p + q, 21) == 10 && (p == 0 || q == 0) && u(seed, x, z, 6689) < 0.6) w.set(x, U + 4, z, BULB); if (Math.abs(p) == 1 && Math.abs(q) > 2 && fm(q, 3) == 0 || Math.abs(q) == 1 && Math.abs(p) > 2 && fm(p, 3) == 0) w.set(x, U + 4, z, m("rusty_pipes")); }
            if (a == 5 && b == 0) { w.fill(x, U + 1, g + 2, z, ladder(WEST)); w.fill(x, U + 6, g - 1, z, ladder(WEST)); } if (a == 6 && b == 0) w.fill(x, U + 1, g, z, m("frost_concrete")); if (a >= 0 && a <= 5 && b == 0) w.fill(x, U + 1, U + 3, z, a == 5 ? ladder(WEST) : AIR); if (Math.abs(b) < 2 && a == 5 || a == 4 && b == 0) { if (b == 0) w.fill(x, g + 1, g + 3, z, a == 5 ? ladder(WEST) : AIR); }
            int tq = b; if (a >= 0 && a <= 5 && Math.abs(tq) < 24 && (a == 4 || a == 3) && fm(x, G) - 21 != 0) w.fill(x, U + 1, U + 3, z, AIR);
        }
    }

    /** 無限披薩店：餐廳、廚房、洗手間、儲藏室。牆在滴油，菜單沒有人看得懂。 */
    static final class L458 extends Kit4 {
        static final int C = 24;
        L458() { super("level_458"); }
        static int kind(long s, int i, int j) { double k = u(s, i, j, 6701); return k < 0.46 ? 0 : k < 0.66 ? 1 : k < 0.80 ? 2 : k < 0.95 ? 3 : 4; }
        @Override public BlockPos spawn(int x, int z, long seed) { int i = fd(x, C), j = fd(z, C); for (int k = 0; k < 60; k++) if (kind(seed, i + k, j) == 0) return at((i + k) * C + 13, F + 1, j * C + 13); return at(i * C + 1, F + 1, j * C + 12); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, C), j = fd(z, C), p = fm(x, C), q = fm(z, C), kind = kind(seed, i, j), H = kind == 0 ? 5 : kind == 1 ? 6 : 4; double rot = nn(seed, x, z, 150, 6702); w.fill(x, F - 5, F + 12, z, STONE); boolean hall = p < 3 || q < 3, deco = u(seed, i, j, 6703) < 0.5;
            BlockState crack = rot > 0.5 && nn(seed, x, z, 4, 6704) > 1.05 - rot * 0.6 ? m("grease_crack") : null; if (hall) { boolean shut = (p < 3 && q >= 3 || q < 3 && p >= 3) && u(seed, p < 3 ? i * 2 : i * 2 + 1, j, 6705) < 0.16 && (p < 3 ? q == 12 : p == 12); w.set(x, F, z, fm(p + q, 2) == 0 ? v(Blocks.RED_TERRACOTTA) : v(Blocks.WHITE_TERRACOTTA)); w.fill(x, F + 1, F + 4, z, shut ? m("cream_wall") : AIR); w.set(x, F + 5, z, p == 1 && fm(q, 9) == 5 || q == 1 && fm(p, 9) == 5 ? BULB : crack != null ? crack : m("clean_ceiling")); if (crack != null && u(seed, x, z, 6706) < 0.4) w.set(x, F, z, v(Blocks.YELLOW_TERRACOTTA));
                if (u(seed, p < 3 ? i : i + 700, j, 6707) < 0.05 && (p < 3 && q > 3 || q < 3 && p > 3)) { w.set(x, F + 5, z, u(seed, x, z, 6708) < 0.6 ? v(Blocks.BLUE_CONCRETE) : m("clean_ceiling")); if (u(seed, x, z, 6709) < 0.2) w.set(x, F, z, v(Blocks.BLUE_CONCRETE_POWDER)); if (p < 3 && q == 20 || q < 3 && p == 20) w.fill(x, F + 1, F + 4, z, (p == 1 || q == 1) ? m("blue_drip_door") : v(Blocks.BLUE_CONCRETE)); } return; }
            boolean e = p == 3 || q == 3 || p == 23 || q == 23, door = p == 3 && Math.abs(q - 13) < 2 || q == 3 && Math.abs(p - 13) < 1 && kind != 2; BlockState wall = kind == 0 ? deco ? v(Blocks.BLACK_TERRACOTTA) : m("maroon_wall") : kind == 1 ? v(Blocks.LIGHT_GRAY_CONCRETE) : kind == 2 ? m("almond_plaster") : v(Blocks.GRAY_CONCRETE); w.fill(x, F + 1, F + H, z, e ? wall : AIR); w.set(x, F + H + 1, z, crack != null ? crack : kind == 0 ? deco ? v(Blocks.STRIPPED_OAK_WOOD) : v(Blocks.DARK_OAK_PLANKS) : m("clean_ceiling")); w.set(x, F, z, kind == 0 ? v(Blocks.DARK_OAK_PLANKS) : kind == 2 ? v(Blocks.ORANGE_TERRACOTTA) : v(Blocks.LIGHT_GRAY_CONCRETE));
            if (e) { if (kind == 2 && p == 3 && q == 13) { double o = u(seed, i, j, 6710); if (o < 0.3) w.fill(x, F + 1, F + 2, z, m("occupied_door")); else w.fill(x, F + 1, F + 3, z, AIR); return; } if (kind == 4 && p == 3 && q == 13) { w.fill(x, F + 1, F + 3, z, AIR); return; } if (door && kind != 2 && kind != 4) { w.fill(x, F + 1, F + 3, z, AIR); return; } if (crack != null) w.fill(x, F + 1, F + H, z, crack); else if (kind == 0 && fm(p + q, 5) == 2) w.set(x, F + 3, z, rot > 0.62 ? v(Blocks.BLACK_CONCRETE) : u(seed, x, z, 6711) < 0.4 ? m("pizza_menu") : m(u(seed, x, z, 6712) < 0.5 ? "diner_photo" : "child_drawing")); return; }
            switch (kind) {
                case 0 -> { int s = fm(p - 5, 6), t = fm(q - 5, 5); if (p > 18) { if (p == 20 && q > 5 && q < 21) { w.set(x, F + 1, z, v(Blocks.POLISHED_BLACKSTONE)); if (fm(q, 3) == 0) w.set(x, F + 2, z, m("fresh_pizza")); if (q == 7) w.set(x, F + 2, z, m("till")); } if (p == 22 && q > 5 && q < 21) w.fill(x, F + 1, F + 3, z, fm(q, 4) == 0 ? v(Blocks.SMOKER) : m("glassware_shelf")); } else { if (s == 2 && t == 2) { w.set(x, F + 1, z, m("table_wood")); if (u(seed, x, z, 6713) < 0.45) w.set(x, F + 2, z, m("fresh_pizza")); } if (s == 1 && t == 2) w.set(x, F + 1, z, seat("seat_red", EAST)); if (s == 3 && t == 2) w.set(x, F + 1, z, seat("seat_red", WEST)); } if (p == 13 && q == 13) { w.set(x, F + 5, z, glow(14)); } if (fm(p, 8) == 5 && fm(q, 8) == 5) w.set(x, F + 5, z, HUNG); if (p == 21 && q == 4 && u(seed, i, j, 6714) < 0.12) w.chest(x, F + 1, z, S, h(seed, x, z, 6715)); }
                case 1 -> { if (p == 13 && q > 6 && q < 20 || p == 22) { w.set(x, F + 1, z, p == 22 ? fm(q, 3) == 0 ? v(Blocks.FURNACE).setValue(net.minecraft.world.level.block.FurnaceBlock.FACING, WEST) : v(Blocks.IRON_BLOCK) : v(Blocks.SMOOTH_STONE)); if (p == 13 && fm(q, 4) == 1) w.set(x, F + 2, z, m("fresh_pizza")); if (p == 22 && fm(q, 4) == 2) w.set(x, F + 3, z, v(Blocks.IRON_BARS)); } if (q == 22 && p < 11) w.fill(x, F + 1, F + 2, z, IRON); if (fm(p, 7) == 6 && fm(q, 7) == 6) w.set(x, F + 7, z, LAMP); if (u(seed, i, j, 6716) < 0.3) { double d = Math.hypot(p - 8, q - 8); if (d < 3.4 && u(seed, x, z, 6717) < 0.7) w.fill(x, F + 1, F + (d < 1.6 ? 2 : 1), z, v(Blocks.HONEYCOMB_BLOCK)); } }
                case 2 -> { if (q == 14 && p > 5) { w.fill(x, F + 1, F + 4, z, wall); return; } if (q > 14) { w.fill(x, F + 1, F + 4, z, wall); if (p < 5) w.fill(x, F + 1, F + 4, z, AIR); return; } if (q == 4 && p > 5 && p < 13) { w.set(x, F + 1, z, QUARTZ); w.set(x, F + 2, z, m("late_mirror")); w.set(x, F + 3, z, m("late_mirror")); } if (p > 14 && fm(p, 4) == 0 && q < 9) w.fill(x, F + 1, F + 3, z, v(Blocks.LIGHT_GRAY_CONCRETE)); if (p > 14 && fm(p, 4) == 2 && q == 5) w.set(x, F + 1, z, m("prank_toilet")); if (p == 20 && q == 12) w.set(x, F + 1, z, m("plastic_bin")); if (fm(p, 8) == 1 && q == 9) w.set(x, F + 5, z, LAMP); }
                case 3 -> { if (fm(p, 5) == 0 && q > 5 && q < 21 && q != 13) { for (int y = 1; y < 4; y++) w.set(x, F + y, z, y == 2 ? half(Blocks.SMOOTH_STONE_SLAB, true) : u(seed, x, z * 9 + y, 6718) < 0.5 ? v(Blocks.BARREL) : m("goods_" + ri(seed, x, z * 9 + y, 6719, 5))); } if (fm(p, 5) == 2 && fm(q, 6) == 1) w.set(x, F + 5, z, BULB); if (p == 22 && q == 5) w.chest(x, F + 1, z, WEST, h(seed, x, z, 6720)); }
                default -> { w.set(x, F, z, BLACK); w.set(x, F + 5, z, BLACK); if (p > 8 && p < 20) w.fill(x, F + 1, F + 4, z, m("lightless_storage")); else if (fm(p, 5) == 0 && Math.abs(q - 13) > 2) w.fill(x, F + 1, F + 3, z, v(Blocks.BLACK_CONCRETE)); }
            }
        }
    }

    /** 砼墟：曬到發白的混凝土荒野。太陽永遠掛在五十度角，重力只有四成。 */
    static final class L463 extends Kit4 {
        static final int P = 1100;
        L463() { super("level_463"); }
        static int ground(long s, int x, int z) { int a = fm(x, P) - 550, b = fm(z, P) - 550; double r = Math.hypot(a, b), mesa = nn(s, x, z, 150, 6731), y = F + 14 + nn(s, x, z, 60, 6732) * 7 + (mesa > 0.63 ? Math.min(1, (mesa - 0.63) / 0.03) * (30 + nn(s, x, z, 30, 6733) * 8) : 0); double t = Math.max(0, 1 - r / 130); y = y * Math.min(1, r / 130) + (F + 18 + 34 * Math.pow(t, 1.3)) * t; int cx = fd(x, 92), cz = fd(z, 92); if (ruin(s, cx, cz)) { int dx = fm(x, 92) - 46, dz = fm(z, 92) - 46; double k = Math.max(Math.abs(dx), Math.abs(dz)); if (k < 26) { int c = F + 18; double q = Math.min(1, Math.max(0, k - 14) / 12); y = c + (y - c) * q; } } return (int) y; }
        static boolean ruin(long s, int cx, int cz) { int x = cx * 92 + 46, z = cz * 92 + 46; return u(s, cx, cz, 6734) < 0.42 && Math.hypot(fm(x, P) - 550, fm(z, P) - 550) > 170 && nn(s, x, z, 150, 6731) < 0.56; }
        @Override public BlockPos spawn(int x, int z, long seed) { int cx = fd(x, 92), cz = fd(z, 92); for (int k = 0; k < 90; k++) if (ruin(seed, cx + k % 10, cz + k / 10)) { int sx = (cx + k % 10) * 92 + 46, sz = (cz + k / 10) * 92 + 46 + 15; return at(sx, ground(seed, sx, sz) + 1, sz); } return at(x, ground(seed, x, z) + 1, z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int g = ground(seed, x, z), a = fm(x, P) - 550, b = fm(z, P) - 550; double c1 = Math.abs(nn(seed, x, z, 14, 6735) - 0.5), c2 = Math.abs(n(seed, x, z, 9, 6736) - 0.5); terr(w, x, z, g, c1 < 0.05 || c2 < 0.035 ? m("bleached_cracks") : m("bleached_concrete"), m("bleached_concrete")); if (c1 < 0.012) { w.set(x, g, z, AIR); w.set(x, g - 1, z, v(Blocks.LIGHT_GRAY_CONCRETE)); }
            int ax = Math.abs(a), az = Math.abs(b); if (ax < 9 && az < 9) {               // 中央山丘上的無線電塔
                int y0 = ground(seed, x - a, z - b); w.fill(x, Math.min(g, y0), y0, z, m("bleached_concrete")); w.fill(x, y0 + 1, y0 + 6, z, AIR); for (int k = 0; k < 96; k++) { int hw = Math.max(1, 6 - k / 16); boolean leg = ax == hw && az == hw, ring = k % 8 == 0 && Math.max(ax, az) == hw, dia = (ax == hw || az == hw) && Math.max(ax, az) == hw && fm((ax == hw ? b : a) + k, 2 * hw + 1) == 0; if (leg || ring || dia) w.set(x, y0 + 1 + k, z, leg ? m("rail_iron") : v(Blocks.IRON_BARS)); if (k > 40 && k % 13 < 4 && Math.max(ax, az) == hw + 1 && ax * az == 0) w.set(x, y0 + 1 + k, z, WHITE); } if (a == 0 && b == 0) { w.fill(x, y0 + 1, y0 + 112, z, m("rail_iron")); w.set(x, y0 + 113, z, m("red_bulb")); } return; }
            if (a > 13 && a < 24 && az < 5) { int y0 = ground(seed, x - a + 18, z - b), p = a - 14, q = b + 4; boolean e = p == 0 || p == 9 || az == 4; w.fill(x, Math.min(g, y0) - 2, y0, z, m("bleached_concrete")); w.fill(x, y0 + 1, y0 + 6, z, e ? m("bleached_concrete") : AIR); w.set(x, y0 + 5, z, m("bleached_concrete")); if (p == 0 && b == 0) w.fill(x, y0 + 1, y0 + 2, z, AIR); if (!e && p == 7) w.set(x, y0 + 1, z, q == 4 ? m("terminal") : m("radio_rack")); if (p == 4 && q == 7) w.chest(x, y0 + 1, z, N, h(seed, x, z, 6737)); return; }
            int cx = fd(x, 92), cz = fd(z, 92); if (ruin(seed, cx, cz)) { int p = fm(x, 92) - 46 + 10, q = fm(z, 92) - 46 + 8, W = 14 + ri(seed, cx, cz, 6738, 7), D = 12 + ri(seed, cx, cz, 6739, 4), fl = 1 + ri(seed, cx, cz, 6740, 3); if (p >= 0 && q >= 0 && p < W && q < D) { int y0 = F + 18; w.fill(x, y0 - 3, y0, z, m("bleached_concrete")); w.fill(x, y0 + 1, y0 + 18, z, AIR); boolean e = p == 0 || q == 0 || p == W - 1 || q == D - 1; for (int f = 0; f < fl; f++) { int y = y0 + f * 5; if (f > 0 && p > W * 0.55) break; double br = nn(seed, x, z + f * 90, 4, 6741); if (e) { w.fill(x, y + 1, y + 5 - (br > 0.6 && f == fl - 1 ? 3 : 0), z, br > 0.5 ? m("bleached_cracks") : m("bleached_concrete")); int o = p == 0 || p == W - 1 ? q : p; if (fm(o, 5) == 3 && f + 1 > 0) w.fill(x, y + 2, y + 3, z, AIR); } else if (br < 0.62) w.set(x, y + 5, z, m("bleached_concrete")); if (f == 0 && q == D - 1 && (p == 5 || p == 6)) w.fill(x, y + 1, y + 3, z, AIR); if (f == 0 && p == W / 2 && !e && Math.abs(q - D / 2) > 1) w.fill(x, y + 1, y + 5, z, m("bleached_concrete")); }
                    if (p == W - 3 && q == 0 && u(seed, cx, cz, 6742) < 0.55) w.fill(x, y0 + 1, y0 + 2, z, m("frame_threshold")); if (p == 2 && q == 2 && u(seed, cx, cz, 6743) < 0.35) w.chest(x, y0 + 1, z, S, h(seed, x, z, 6744)); return; } }
            if (u(seed, x, z, 6745) < 0.0016) w.set(x, g + 1, z, m("bleached_concrete")); if (u(seed, x, z, 6746) < 0.0009) w.set(x, g + 1, z, v(Blocks.DEAD_BUSH));
        }
    }

    /** 永遠的黃昏鄉間：平原、湖、森林。地平線上那棟看起來像你家的房子，走不到。別靠近那些小火光。 */
    static final class L466 extends Kit4 {
        L466() { super("level_466"); }
        static double bio(long s, int x, int z) { return nn(s, x, z, 280, 6751); }
        static boolean wood(long s, int x, int z) { return bio(s, x, z) > 0.6; }
        static double lake(long s, int x, int z) { return bio(s, x, z) > 0.57 ? 0 : nn(s, x, z, 130, 6752); }
        static int ground(long s, int x, int z) { double k = lake(s, x, z); int y = F + 10 + (int) (nn(s, x, z, 90, 6753) * 8); return k > 0.6 ? Math.max(F, (int) (Math.min(y, F + 12) - Math.min(9, (k - 0.6) * 90))) : k > 0.55 ? (int) (y + (Math.min(y, F + 12) - y) * (k - 0.55) / 0.05) : y; }
        @Override public BlockPos spawn(int x, int z, long seed) { for (int k = 0; k < 300; k++) { double q = lake(seed, x + k * 9, z); if (q > 0.585 && q < 0.6) return at(x + k * 9, ground(seed, x + k * 9, z) + 1, z); } return at(x, ground(seed, x, z) + 1, z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int g = ground(seed, x, z), L = F + 11; double k = lake(seed, x, z); boolean beach = k > 0.575; terr(w, x, z, g, beach ? v(Blocks.SAND) : wood(seed, x, z) ? v(Blocks.PODZOL) : GRASS, beach ? v(Blocks.SAND) : DIRT);
            if (k > 0.6 && g < L) { w.fill(x, g + 1, L, z, WATER); if (k > 0.72 && fm(x, 60) < 4 && fm(z, 60) < 4) { w.fill(x, g - 8, g, z, WATER); w.fill(x, g - 9, g - 8, z, m("lake_cave")); } else if (k < 0.64 && u(seed, x, z, 6754) < 0.2) w.fill(x, g + 1, L + 1, z, m("cattail")); return; }
            if (beach && k < 0.6) { int cx = fd(x, 47), cz = fd(z, 47), p = fm(x, 47) - 20, q = fm(z, 47) - 20; double kk = lake(seed, cx * 47 + 23, cz * 47 + 23); if (kk > 0.577 && kk < 0.6 && u(seed, cx, cz, 6755) < 0.8 && p >= 0 && q >= 0 && p < 7 && q < 7) { int y = ground(seed, cx * 47 + 23, cz * 47 + 23) - 2; boolean e = p == 0 || q == 0 || p == 6 || q == 6; w.fill(x, y, y + 7, z, e ? m("damp_concrete") : p > 1 && q > 1 && p < 5 && q < 5 ? m("cube_hollow") : AIR); w.set(x, y + 7, z, m("damp_concrete")); w.set(x, y, z, m("damp_concrete")); if (q == 6 && p > 1 && p < 5) w.fill(x, y + 1, y + 5, z, AIR); return; } if (u(seed, x, z, 6756) < 0.06) w.fill(x, g + 1, g + 2, z, m("cattail")); return; }
            if (wood(seed, x, z)) {
                int c = 74, cx = fd(x, c), cz = fd(z, c), dx = fm(x, c) - 37, dz = fm(z, c) - 37; if (u(seed, cx, cz, 6757) < 0.4 && wood(seed, cx * c + 37, cz * c + 37)) { double d = Math.hypot(dx, dz); int y = ground(seed, cx * c + 37, cz * c + 37); if (d < 3.4 + 3 * Math.pow(Math.max(0, Math.cos(Math.atan2(dz, dx) * 5)), 4)) { w.fill(x, Math.min(g, y), y + (d < 3 ? 30 : 3), z, m("ancient_bark")); if (d < 3) return; } if (d < 13 && nn(seed, x, z, 4, 6758) > 0.3) w.fill(x, y + 24 + (int) (d * 0.4), y + 38 - (int) d, z, leaf(Blocks.DARK_OAK_LEAVES)); if (d < 6) return; }
                Outdoor2.Ground gg = (s, t) -> wood(seed, s, t) && lake(seed, s, t) < 0.56 && !(Math.hypot(fm(s, c) - 37, fm(t, c) - 37) < 9) ? ground(seed, s, t) : -60; if (Outdoor2.tree(w, x, z, g, 7, 20, 0.85, Blocks.SPRUCE_LOG, leaf(Blocks.SPRUCE_LEAVES), seed, 6760, gg)) return; if (u(seed, x, z, 6766) < 0.2) w.set(x, g + 1, z, v(Blocks.FERN)); return; }
            double edge = bio(seed, x, z); if (edge > 0.53 && nn(seed, x, z, 20, 6767) > 0.55 && u(seed, x, z, 6768) < 0.012) { w.set(x, g + 2 + ri(seed, x, z, 6769, 2), z, m("firelight")); return; }       // 火光：在森林邊緣聚成一片
            double road = Math.abs(nn(seed, x, z, 170, 6770) - 0.5); if (road < 0.012) { w.set(x, g, z, v(Blocks.DIRT_PATH)); return; }
            int mx = fd(x, 330), mz = fd(z, 330), p = fm(x, 330) - 160, q = fm(z, 330) - 160; if (u(seed, mx, mz, 6771) < 0.4 && p > -2 && p < 14 && q > -2 && q < 12) { int y = ground(seed, x - p + 6, z - q + 5); if (cottage(w, x, z, p, q, 13, 11, y, 5, v(Blocks.LIGHT_GRAY_STAINED_GLASS), v(Blocks.LIGHT_GRAY_STAINED_GLASS), v(Blocks.LIGHT_BLUE_STAINED_GLASS), m("lit_window"))) return; return; }          // 海市蜃樓：走近才發現是霧的顏色
            if (u(seed, x, z, 6772) < 0.6) w.set(x, g + 1, z, v(u(seed, x, z, 6773) < 0.9 ? Blocks.SHORT_GRASS : Blocks.FERN));
        }
    }

    /** 矢車菊田：一條路把花海切成兩半。走到底還是同一條路。 */
    static final class L469 extends Kit4 {
        static final int P = 900;
        L469() { super("level_469"); }
        static double road(int x, int z) { return fm(x, P) - 450 - Math.sin(z / 97.0) * 22 - Math.sin(z / 41.0) * 5; }
        static int ground(long s, int x, int z) { double o = Math.abs(road(x, z)); int c = F + 8 + (int) (nn(s, x - (int) road(x, z), z, 130, 6781) * 12), y = F + 8 + (int) (nn(s, x, z, 130, 6781) * 12); double t = Math.min(1, Math.max(0, o - 8) / 14); return (int) (c + (y - c) * t); }
        @Override public BlockPos spawn(int x, int zIn, long seed) { int z = fd(zIn, 70) * 70 + 50, sx = (int) (fd(x, P) * P + 450 + Math.sin(z / 97.0) * 22 + Math.sin(z / 41.0) * 5) + 6; return at(sx, ground(seed, sx, z) + 1, z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            double o = road(x, z), d = Math.abs(o); int g = ground(seed, x, z); terr(w, x, z, g, d < 4.5 ? u(seed, x, z, 6782) < 0.05 ? v(Blocks.GRAVEL) : m("asphalt") : d < 7.5 ? GRAVEL : GRASS, DIRT); if (d < 0.6 && fm(z, 9) < 5) w.set(x, g, z, v(Blocks.YELLOW_CONCRETE)); if (d < 4.5) return;
            int cz = fd(z, 70), zz = fm(z, 70) - 30; double k = u(seed, cz, fd(x, P), 6783); if (d < 9 && d > 4 && k < 0.42 && zz >= 0 && zz < 9) {          // 停在路肩、上了鎖的車
                boolean right = k < 0.21; int a = (int) Math.floor(o) - (right ? 5 : -9); if (right == o > 0 && a >= 0 && a < 4) { int y = ground(seed, x, z - zz + 4); BlockState paint = dye(seed, cz, fd(x, P), 6784, Blocks.WHITE_CONCRETE, Blocks.RED_CONCRETE, Blocks.BLUE_CONCRETE, Blocks.GRAY_CONCRETE, Blocks.BROWN_CONCRETE); boolean side = a == 0 || a == 3; if (side && (zz == 1 || zz == 7)) w.set(x, y + 1, z, v(Blocks.COAL_BLOCK)); else w.set(x, y + 1, z, zz == 4 && a == 1 && k < 0.12 ? v(Blocks.BARREL) : paint); if (zz > 0 && zz < 8) w.set(x, y + 2, z, paint); if (zz > 1 && zz < 7) w.set(x, y + 3, z, side || zz == 2 || zz == 6 ? v(Blocks.BLACK_STAINED_GLASS) : AIR); if (zz > 2 && zz < 7) w.set(x, y + 4, z, paint); if (zz == 5 && a == 2 && k > 0.3) w.chest(x, y + 3, z, N, h(seed, x, z, 6785)); return; } }
            if (d < 7.5) return; if (d < 8.6) { if (nn(seed, 0, z, 14, 6786) < 0.72) { if (fm(z, 5) == 0) w.fill(x, g + 1, g + 2, z, v(Blocks.OAK_LOG)); else { w.set(x, g + 1, z, v(Blocks.OAK_FENCE)); if (fm(z, 5) != 2) w.set(x, g + 2, z, v(Blocks.TRIPWIRE)); } } return; }
            if (Outdoor2.tree(w, x, z, g, 60, 10, 0.4, Blocks.OAK_LOG, leaf(Blocks.OAK_LEAVES), seed, 6787, (s, t) -> Math.abs(road(s, t)) < 16 ? -60 : ground(seed, s, t))) return; double f = u(seed, x, z, 6793), m = nn(seed, x, z, 24, 6794); if (f < 0.35 + m * 0.5) w.set(x, g + 1, z, f < 0.012 ? v(Blocks.POPPY) : f < 0.02 ? v(Blocks.PINK_TULIP) : m("bluebonnet")); else if (f < 0.95) w.set(x, g + 1, z, v(Blocks.SHORT_GRASS));
        }
    }

    /** 朋友的房子：草原上一棟你認得的屋子，橘子樹還在。跨過柵欄就會回到屋裡。 */
    static final class L470 extends Kit4 {
        static final int P = 640;
        L470() { super("level_470"); }
        static int ground(long s, int x, int z) { double r = Math.hypot(fm(x, P) - 320, fm(z, P) - 320), t = Math.min(1, Math.max(0, r - 44) / 40); return F + 10 + (int) (((nn(s, x, z, 80, 6801) - 0.4) * 16 + Math.pow(Math.max(0, r - 170) / 100, 2) * 26) * t); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 324, F + 11, fd(z, P) * P + 325); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int g = ground(seed, x, z), a = fm(x, P) - 320, b = fm(z, P) - 320, i = fd(x, P), j = fd(z, P), y = F + 10; terr(w, x, z, g, GRASS, DIRT); int c = Math.max(Math.abs(a), Math.abs(b)); if (c == 38) { w.set(x, g + 1, z, v(Blocks.OAK_FENCE)); if (fm(a + b, 6) == 0) w.set(x, g + 2, z, v(Blocks.OAK_FENCE)); return; }
            if (c > 38) { if (u(seed, x, z, 6802) < 0.45) w.set(x, g + 1, z, v(u(seed, x, z, 6803) < 0.06 ? Blocks.OXEYE_DAISY : Blocks.SHORT_GRASS)); return; }
            int p = a + 14, q = b + 9, W = 29, D = 19; BlockState wall = dye(seed, i, j, 6804, Blocks.WHITE_CONCRETE, Blocks.YELLOW_TERRACOTTA, Blocks.LIGHT_BLUE_TERRACOTTA, Blocks.BRICKS), roof = dye(seed, i, j, 6805, Blocks.DARK_OAK_PLANKS, Blocks.BRICKS, Blocks.DEEPSLATE_TILES);
            if (p >= -1 && q >= -1 && p <= W && q <= D) { boolean in = cottage(w, x, z, p, q, W, D, y, 4, wall, v(Blocks.OAK_PLANKS), roof, PANE); if (!in) return; boolean w1 = p == 10 || p == 19 && q < 11 || q == 10 && p > 10, gap = p == 10 && (q == 5 || q == 14) || q == 10 && (p == 14 || p == 23); if (w1) { w.fill(x, y + 1, y + 4, z, gap ? AIR : m("home_wallpaper")); if (gap) w.fill(x, y + 3, y + 4, z, m("home_wallpaper")); if (!gap && fm(p + q, 4) == 1) w.set(x, y + 2, z, m("memory_frame")); return; }
                if (p < 10 && q < 9) { w.set(x, y, z, fm(p + q, 2) == 0 ? WHITE : v(Blocks.LIGHT_BLUE_CONCRETE)); if (q == 1 && p < 8) w.set(x, y + 1, z, p == 2 ? v(Blocks.CAULDRON) : p == 5 ? v(Blocks.FURNACE).setValue(net.minecraft.world.level.block.FurnaceBlock.FACING, S) : v(Blocks.STRIPPED_BIRCH_WOOD)); if (q == 1 && p == 8) w.fill(x, y + 1, y + 2, z, m("fridge_photos")); if (p == 5 && q == 5) { w.set(x, y + 1, z, m("table_wood")); w.set(x, y + 2, z, v(Blocks.CAKE)); } if (p == 4 && q == 5) w.set(x, y + 1, z, seat("seat_wood", EAST)); if (p == 6 && q == 5) w.set(x, y + 1, z, seat("seat_wood", WEST)); if (p == 1 && q == 7) w.chest(x, y + 1, z, EAST, h(seed, x, z, 6806)); }
                else if (p < 10) { if (p == 1 && q == 14) { w.set(x, y + 1, z, v(Blocks.DARK_OAK_PLANKS)); w.set(x, y + 2, z, m("static_tv")); } if (p == 6 && q > 11 && q < 17) w.set(x, y + 1, z, seat("seat_green", WEST)); if (p > 2 && p < 5 && q > 11 && q < 17) w.set(x, y + 1, z, v(Blocks.ORANGE_CARPET)); if (p == 9 && q == 17) w.fill(x, y + 1, y + 2, z, v(Blocks.BOOKSHELF)); }
                else if (q < 10 && p < 19) { if (p == 12 && q == 3) w.set(x, y + 1, z, bed(Blocks.CYAN_BED, N, false)); if (p == 12 && q == 2) w.set(x, y + 1, z, bed(Blocks.CYAN_BED, N, true)); if (p == 17 && q == 1) w.set(x, y + 1, z, m("table_wood")); if (p == 17 && q == 2) w.set(x, y + 1, z, seat("seat_wood", N)); if (p == 17 && q == 7) w.set(x, y + 1, z, m("toy_box")); if (p > 12 && p < 16 && q > 4 && q < 8) w.set(x, y + 1, z, v(Blocks.LIGHT_BLUE_CARPET)); if (p == 11 && q == 8) w.set(x, y + 1, z, m("clothes_1")); }
                else if (q < 10) { w.set(x, y, z, m("bath_tile")); if (p > 22 && p < 27 && q == 1) w.set(x, y + 1, z, p == 23 || p == 26 ? QUARTZ : WATER); if (p == 21 && q == 1) w.set(x, y + 1, z, m("prank_toilet")); if (p == 27 && q == 7) { w.set(x, y + 1, z, QUARTZ); w.set(x, y + 2, z, m("washroom_mirror")); } }
                else { if (p == 27 && q == 14) { w.fill(x, y + 3, y + 4, z, m("time_to_go")); exit(w, x, y + 1, z, "wooden"); } if (p == 27 && (q == 13 || q == 15)) w.fill(x, y + 1, y + 4, z, m("home_wallpaper")); if (p == 20 && q == 14) w.set(x, y + 1, z, m("table_wood")); if (p == 13 && q == 17) w.set(x, y + 1, z, m("toy_box")); if (p == 24 && q == 17) w.fill(x, y + 1, y + 2, z, v(Blocks.BOOKSHELF)); }
                if ((p == 5 || p == 14 || p == 23) && (q == 4 || q == 14)) w.set(x, y + 4, z, HUNG); return; }
            double t = Math.hypot(a - 24, b - 16); if (t < 4) { if (t < 1) w.fill(x, y + 1, y + 4, z, v(Blocks.JUNGLE_LOG)); else { w.fill(x, y + 4, y + 8 - (int) t, z, leaf(Blocks.JUNGLE_LEAVES)); if (u(seed, x, z, 6807) < 0.3) w.set(x, y + 5, z, v(Blocks.ORANGE_WOOL)); } return; }          // 一起照顧過的橘子樹
            if (a > 14 && a < 34 && b > -20 && b < 6 && (fm(b, 3) == 0)) { w.set(x, y, z, v(Blocks.COARSE_DIRT)); w.set(x, y + 1, z, v(new Block[]{Blocks.POPPY, Blocks.ORANGE_TULIP, Blocks.ALLIUM, Blocks.DANDELION}[fm(fd(b, 3), 4)])); return; } if (a == 0 && b > 9) w.set(x, y, z, v(Blocks.DIRT_PATH)); else if (u(seed, x, z, 6808) < 0.25) w.set(x, y + 1, z, v(Blocks.SHORT_GRASS));
        }
    }

    /** 蛛網公路：橘色的濃霧裡，一層疊一層的高速公路。看得到別的路，永遠上不去。 */
    static final class L471 extends Kit4 {
        static final int N = 6, DY = 26;
        L471() { super("level_471"); }
        static double off(int k, int x, int z) { double an = k * 1.05 + 0.3, u = x * Math.cos(an) + z * Math.sin(an), t = -x * Math.sin(an) + z * Math.cos(an); double c = 320, o = u + Math.sin(t / 150 + k) * 60 + Math.sin(t / 61 + k * 2) * 14; return o - Math.floor(o / c) * c - c / 2; }
        static double along(int k, int x, int z) { double an = k * 1.05 + 0.3; return -x * Math.sin(an) + z * Math.cos(an); }
        static int y(int k, int x, int z) { return 40 + k * DY + (int) (Math.sin(along(k, x, z) / 110 + k) * 7); }
        @Override public BlockPos spawn(int x, int z, long seed) { for (int d = 0; d < 400; d++) if (Math.abs(off(2, x + d, z)) < 3) return at(x + d, y(2, x + d, z) + 1, z); return at(x, y(2, x, z) + 1, z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            for (int k = 0; k < N; k++) { double o = off(k, x, z), d = Math.abs(o); if (d > 10) continue; int y = y(k, x, z), t = (int) Math.floor(along(k, x, z)); w.fill(x, y - (d < 8 ? 2 : 1), y - 1, z, v(Blocks.GRAY_CONCRETE)); w.set(x, y, z, d < 9 ? m("asphalt") : v(Blocks.LIGHT_GRAY_CONCRETE)); if (d < 0.7) w.set(x, y, z, v(Blocks.YELLOW_CONCRETE)); if (Math.abs(d - 4.5) < 0.6 && fm(t, 12) < 5) w.set(x, y, z, WHITE); if (d >= 9) { w.set(x, y + 1, z, v(Blocks.LIGHT_GRAY_CONCRETE)); if (d < 9.6 && fm(t, 3) != 0) w.set(x, y + 2, z, v(Blocks.IRON_BARS)); }
                if (d < 9 && fm(t, 60) < 1 && fm(x + z, 60) >= 0 && d < 3 && Math.abs(o - 2) < 0.8 && u(seed, fd(t, 60), k, 6821) < 0.25) w.set(x, y, z, m("manhole"));
                int T = 34, s = fm(t, T); if (d > 7.6 && d < 9.4 && s == 0 && o > 0) { w.fill(x, y + 1, y + 11, z, v(Blocks.POLISHED_BLACKSTONE_WALL)); w.set(x, y + 11, z, v(Blocks.IRON_BLOCK)); } if (s == 0 && o > 4.5 && o < 9) w.set(x, y + 11, z, o < 6.5 ? m("sodium_lamp") : IRON);
                if (d > 7.4 && d < 8.8 && fm(t, 90) == 41 && o < 0) w.fill(x, y + 1, y + 3, z, v(Blocks.IRON_BARS)); if (o < -5.5 && o > -9 && fm(t, 90) == 41 && u(seed, fd(t, 90), k, 6822) < 0.8) w.fill(x, y + 2, y + 5, z, m("rusted_sign"));
                if (fm(t, 200) > 130 && fm(t, 200) < 134 && o > 2.4 && o < 6.6 && u(seed, fd(t, 200), k, 6823) < 0.35) { w.fill(x, y + 1, y + 2, z, fm(t, 200) == 131 && (o < 3.4 || o > 5.6) ? glow(15) : BLACK); }
                if (fm(t, 48) < 3 && d < 6) w.fill(x, k == 0 ? 1 : Math.max(1, y - 60), y - 3, z, v(Blocks.LIGHT_GRAY_CONCRETE)); if (d > 8 && fm(t, 150) == 77 && u(seed, fd(t, 150), k, 6824) < 0.12 && o < 0 && d < 8.8) w.chest(x, y + 1, z, S, h(seed, x, z, 6825)); }
        }
    }

    private FourHundreds3() {}
}
