package dev.backrooms.gen;

import static dev.backrooms.gen.G.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** Level 817–834。 */
final class EightHundreds2 {
    /** 817：沙丘、垃圾場、鹽鹼地、裂開的高速公路，和龍骷峰。 */
    static final class L817 extends Kit4 {
        static final int P = 1300, Y = F + 24;
        L817() { super("level_817"); }
        static int g(long s, int x, int z) {
            int a = fm(x, P), b = fm(z, P); double d = nn(s, x + z / 2, z, 90, 8920), g = Y + d * d * 44, r = Math.hypot(a - 300, b - 400); if (r < 150) g += (Y + 6 - g) * Math.min(1, (150 - r) / 40);
            double rd = Math.abs(b - 650); if (rd < 40) g += (Y + 8 - g) * Math.min(1, (40 - rd) / 28); double salt = Math.min(a - 760, b - 800); if (salt > 0) g += (Y + 2 - g) * Math.min(1, salt / 60);
            double m = Math.hypot(a - 950, b - 330) + (nn(s, x, z, 40, 8922) - 0.5) * 50; if (m < 200) g += Math.pow(1 - m / 200, 1.2) * 150; return (int) g;
        }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 300, sz = fd(z, P) * P + 500; return at(sx, g(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int X = fd(x, P) * P, Z = fd(z, P) * P, a = x - X, b = z - Z, g = g(seed, x, z); double k = u(seed, x, z, 8923), mt = Math.hypot(a - 950, b - 330) + (nn(seed, x, z, 40, 8922) - 0.5) * 50; boolean salt = a > 790 && b > 830;
            terr(w, x, z, g, salt ? m("salt_flat") : mt < 170 ? v(k < 0.3 ? Blocks.TERRACOTTA : Blocks.BROWN_TERRACOTTA) : v(Blocks.SAND), v(Blocks.SANDSTONE));
            // 高速公路
            int rd = Math.abs(b - 650); if (rd < 7) { boolean crack = nn(seed, x, z, 6, 8924) > 0.74; w.set(x, g, z, crack ? GRAVEL : rd == 0 && fm(x, 9) < 5 ? v(Blocks.YELLOW_CONCRETE) : m("asphalt")); if (crack && k < 0.3) w.set(x, g, z, AIR); if (fm(x, 90) == 40 && rd == 6) { w.fill(x, g + 1, g + 2, z, m("tire")); } return; }
            // 高速公路旁的混凝土地堡（通往 831 的入口，門是歪的）
            int p = a - 560, q = b - 664; if (p >= 0 && p < 9 && q >= 0 && q < 12) { int y = Y + 8; boolean e = p == 0 || p == 8 || q == 11; w.fill(x, y + 1, y + 5, z, e || q > 8 ? m("ruin_concrete") : AIR); w.set(x, y, z, m("ruin_concrete")); w.set(x, y + 5, z, m("ruin_concrete")); if (p == 2 && q == 0) w.fill(x, y + 1, y + 3, z, v(Blocks.IRON_BLOCK)); return; }
            // 龍骷峰：山頂的頭骨、山腹裡的洞穴
            p = a - 950; q = b - 330; double r = Math.hypot(p, q); int cy = Y + 18;
            if (q > -20 && q < 200 && Math.abs(p + (int) ((nn(seed, 0, z, 40, 8925) - 0.5) * 30)) < 8 && g > cy + 3) { int c = 6 + (int) (nn(seed, x, z, 9, 8926) * 6); w.fill(x, cy, Math.min(g - 2, cy + c), z, AIR); w.set(x, cy - 1, z, v(Blocks.COARSE_DIRT)); if (q > 60 && fm(q, 22) == 5 && fm(p, 5) == 0) w.set(x, Math.min(g - 3, cy + c - 1), z, m("fire_salt_ore")); }
            if (r < 74 && g > cy + 24) { double dome = Math.sqrt(1 - r * r / 74 / 74) * 34, n = nn(seed, x, z, 14, 8927); int top = Math.min(g - 6, cy + (int) (dome + n * 6)); w.fill(x, cy, top, z, AIR); w.set(x, cy - 1, z, k < 0.05 ? m("fire_salt_ore") : v(Blocks.PACKED_MUD)); if (Math.abs(p + q / 3 + 20) < 4) { w.fill(x, cy - 3, cy - 1, z, WATER); w.set(x, cy - 4, z, GRAVEL); } else if (p > 10 && p < 46 && q > -30 && q < 0) { w.set(x, cy - 1, z, fm(p, 5) == 0 ? WATER : v(Blocks.FARMLAND)); if (fm(p, 5) != 0) w.set(x, cy, z, v(Blocks.WHEAT).setValue(net.minecraft.world.level.block.CropBlock.AGE, 7)); if (fm(p, 9) == 4 && fm(q, 9) == 4) w.set(x, cy + 7, z, m("fire_salt_ore")); } else if (n > 0.78) w.fill(x, cy, cy + (int) ((n - 0.78) * 60), z, v(Blocks.BROWN_TERRACOTTA)); if (k > 0.985) w.set(x, top, z, m("fire_salt_ore")); if (p == 0 && q == -50) w.chest(x, cy, z, S, h(seed, x, z, 8928)); }
            int sy = g(seed, X + 950, Z + 330); if (Math.abs(p) < 26 && Math.abs(q) < 46) { for (int t = -6; t < 34; t++) { double sk = Math.sqrt(p * p / 380.0 + (q + 14) * (q + 14) / 420.0 + (t - 12) * (t - 12) / 260.0), jaw = Math.max(Math.abs(p) / (13.0 - Math.max(0, q) * 0.13), Math.max(Math.abs(q - 18) / 26.0, Math.abs(t - 8) / (9.0 - Math.max(0, q) * 0.09))); boolean in = sk < 1 || jaw < 1, core = sk < 0.82 || jaw < 0.74, eye = q > -4 && q < 8 && Math.abs(Math.abs(p) - 14) < 5 && Math.abs(t - 14) < 5, nose = q > 34 && Math.abs(Math.abs(p) - 4) < 2 && t > 10, gap = t > 4 && t < 8 && q > 4; if (in && !eye && !nose && !core && !(gap && fm(q, 4) != 0)) w.set(x, sy + t, z, v(Blocks.BONE_BLOCK)); } if (q < -14 && q > -44 && Math.abs(Math.abs(p) - 14 - (-14 - q) / 5) < 3) { int t = sy + 24 + (-14 - q) / 2; w.fill(x, t, t + 4, z, v(Blocks.BONE_BLOCK)); } }
            // 垃圾場
            p = a - 300; q = b - 400; r = Math.hypot(p, q); if (r < 130) { yard(w, x, z, p, q, r, g, k, seed); return; }
            if (salt) { if (k < 0.0015) w.set(x, g + 1, z, v(Blocks.BONE_BLOCK)); return; }
            if (k < 0.0012) w.set(x, g + 1, z, v(Blocks.DEAD_BUSH));
        }

        private void yard(Writer w, int x, int z, int p, int q, double r, int g, double k, long seed) {
            if (r > 124 && !(Math.abs(p) < 6 && q > 0)) { w.fill(x, g + 1, g + 5 + ri(seed, fd(x, 5), fd(z, 5), 8930, 3), z, m("scrap_wall")); return; } if (r > 124) return;
            w.set(x, g, z, k < 0.4 ? v(Blocks.COARSE_DIRT) : k < 0.5 ? m("scrap_heap_0") : v(Blocks.SAND));
            // 銹蝕朋克的閣樓遊戲廳
            int hp = p + 16, hq = q + 34; if (hp >= -3 && hp < 34 && hq >= -3 && hq < 26) { int y = Y + 6; if (hp < 0 || hq < 0 || hp > 30 || hq > 22) return; boolean e = hp == 0 || hq == 0 || hp == 30 || hq == 22; w.fill(x, Math.min(g, y), y, z, m("ruin_concrete")); w.fill(x, y + 1, y + 13, z, e ? m("scrap_wall") : AIR); w.set(x, y + 14, z, m("corrugated_white")); if (e) { if (hq == 22 && hp > 12 && hp < 18) w.fill(x, y + 1, y + 5, z, AIR); return; } boolean loft = hq < 11; if (loft) { w.set(x, y + 6, z, v(Blocks.SPRUCE_PLANKS)); if (hq == 2 && fm(hp, 3) == 1) w.set(x, y + 7, z, m("neon_cabinet")); if (hq == 10 && hp < 27) w.set(x, y + 7, z, IRON); } if (hp == 28 && hq > 10 && hq < 17) w.set(x, y + 1 + (16 - hq), z, stairs(Blocks.SPRUCE_STAIRS, N)); if (hp == 28 && hq > 10 && hq < 16) w.fill(x, y + 1, y + 16 - hq, z, v(Blocks.SPRUCE_PLANKS)); if (hp == 2 && hq > 12 && hq < 20) w.set(x, y + 1, z, hq == 14 ? m("jet_fridge") : hq == 17 ? m("old_machine") : m("tech_junk")); if (hp == 15 && hq == 6) w.set(x, y + 1, z, v(Blocks.SMITHING_TABLE)); if (hp == 8 && hq == 3) w.set(x, y + 1, z, bed(Blocks.RED_BED, EAST, false)); if (hp == 9 && hq == 3) w.set(x, y + 1, z, bed(Blocks.RED_BED, EAST, true)); if (hp == 5 && hq == 3) w.chest(x, y + 1, z, S, h(seed, x, z, 8931)); if (fm(hp, 8) == 4 && (hq == 5 || hq == 16)) hang(w, x, z, y + 13, 3, m("sodium_lamp")); return; }
            // 風力發電機和旗子
            int wi = fd(p, 58), wj = fd(q, 58), wp = fm(p, 58) - 29, wq = fm(q, 58) - 29; if (wp == 0 && wq == 0) { w.fill(x, g + 1, g + 34, z, v(Blocks.LIGHT_GRAY_CONCRETE)); return; } if (wq == 1 && Math.abs(wp) < 13) { int gy = g(seed, x - wp, z - 1) + 33; for (int t = -12; t < 13; t++) { double an = Math.atan2(t, wp), rr = Math.hypot(t, wp); if (rr < 12 && Math.abs(Math.sin(an * 1.5 + wi + wj)) < 0.16 + 0.3 / Math.max(1, rr)) w.set(x, gy + t, z, WHITE); } }
            if (fm(p, 37) == 9 && fm(q, 31) == 9) { w.fill(x, g + 1, g + 6, z, v(Blocks.SPRUCE_FENCE)); return; } if (fm(q, 31) == 9 && fm(p, 37) > 9 && fm(p, 37) < 13) { int gy = g(seed, x - fm(p, 37) + 9, z); w.fill(x, gy + 5, gy + 6, z, m("pride_flag")); }
            // 一座座廢鐵山
            double n = nn(seed, x, z, 30, 8932), lane = Math.min(Math.abs(p), Math.abs(q - 60)); if (n > 0.42 && lane > 6) { int H = (int) (Math.min(1, (lane - 6) / 14.0) * (n - 0.42) * 74 + nn(seed, x, z, 4, 8933) * 4); w.fill(x, g + 1, g + H, z, m("scrap_heap_0")); for (int y = g + 1; y <= g + H; y++) { double c = u(seed, x + y * 7, z - y, 8934); if (c < 0.42) w.set(x, y, z, m("scrap_heap_1")); else if (c < 0.46) w.set(x, y, z, v(Blocks.IRON_BLOCK)); else if (c < 0.49) w.set(x, y, z, m("tire")); else if (c < 0.51) w.set(x, y, z, v(Blocks.RED_CONCRETE)); } if (H > 1 && k < 0.004) w.set(x, g + H + 1, z, v(Blocks.LIGHTNING_ROD)); return; }
            car(w, x, g + 1, z, fm(p, 17) - 4, fm(q, 13) - 3, dye(seed, fd(p, 17), fd(q, 13), 8935, Blocks.BROWN_TERRACOTTA, Blocks.CYAN_TERRACOTTA, Blocks.WHITE_TERRACOTTA), false, true, seed); if (k < 0.003) w.chest(x, g + 1, z, S, h(seed, x, z, 8936));
        }
    }

    /** 通向地獄之途：雨夜的公路。走進森林會繞回來，樹在呼吸。 */
    static final class L822 extends Kit4 {
        static final int P = 260, Y = F + 20;
        L822() { super("level_822"); }
        static int cx(long s, int z, int n) { return n * P + 130 + (int) ((nn(s, n * 733, z, 160, 8940) - 0.5) * 90); }
        static int g(long s, int x, int z) { int n = fd(x, P), d = Math.abs(x - cx(s, z, n)); return Y + (int) (Math.min(1, Math.max(0, d - 8) / 30.0) * nn(s, x, z, 40, 8942) * 14); }
        @Override public BlockPos spawn(int x, int z, long seed) { int n = fd(x, P); return at(cx(seed, z, n) + 2, Y + 1, z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int n = fd(x, P), o = x - cx(seed, z, n), d = Math.abs(o), g = g(seed, x, z); double k = u(seed, x, z, 8943); terr(w, x, z, g, d < 9 ? GRAVEL : k < 0.4 ? v(Blocks.PODZOL) : GRASS, DIRT);
            if (d < 7) { w.set(x, g, z, d == 6 ? WHITE : d == 1 ? v(Blocks.YELLOW_CONCRETE) : nn(seed, x, z, 7, 8944) > 0.8 ? m("void_mirror") : m("wet_asphalt"));
                int s = fd(z, 230), q = fm(z, 230) - 90;
                // 開著車頭燈的藍色轎車，後車門半開著
                if (u(seed, n, s, 8945) < 0.55 && q >= 0 && q < 6 && o >= 3 && o < 6) { car(w, x, g + 1, z, o - 3, q, v(Blocks.BLUE_CONCRETE), true, false, seed); if (o != 4 && q == 3) w.set(x, g + 1, z, m("civic_scrawl")); if (o == 3 && q == 3) w.set(x, g + 1, z, AIR); } if (u(seed, n, s, 8945) < 0.55 && q < 0 && q > -9 && o >= 3 && o < 6) w.set(x, g + 1, z, glow(Math.max(1, 13 + q))); return; }
            if (d == 8 && fm(z, 5) == 0) { w.set(x, g + 1, z, v(Blocks.IRON_BLOCK)); return; }
            // 路邊一棟被橙色燈光照著的屋子
            int bj = fd(z, 380), p = o - 16, q = fm(z, 380) - 200; if (u(seed, n, bj, 8946) < 0.6 && p >= -3 && p < 17 && q >= -3 && q < 25) { int y = Y + 1; w.set(x, y, z, m("sidewalk")); w.fill(x, y + 1, y + 24, z, AIR); if (p < 0 || q < 0 || p > 13 || q > 21) { if (p == -2 && fm(q, 8) == 2) { w.fill(x, y + 1, y + 7, z, v(Blocks.IRON_BARS)); w.set(x, y + 8, z, m("sodium_lamp")); } return; } boolean e = p == 0 || q == 0 || p == 13 || q == 21; if (e) { w.fill(x, y + 1, y + 15, z, m("clay_red_brick")); int t = p == 0 || p == 13 ? q : p; if (fm(t, 5) > 1 && fm(t, 5) < 4) for (int f = 2; f < 14; f += 5) w.fill(x, y + f, y + f + 1, z, u(seed, x + f, fd(z, 5), 8947) < 0.4 ? m("warm_window") : v(Blocks.BLACK_STAINED_GLASS)); if (p == 0 && (q == 10 || q == 11)) w.fill(x, y + 1, y + 3, z, AIR); } else { w.set(x, y, z, v(Blocks.DARK_OAK_PLANKS)); if (p == 7 && fm(q, 7) == 3) w.set(x, y + 14, z, m("sodium_lamp")); if (p == 11 && q == 3) w.chest(x, y + 1, z, WEST, h(seed, x, z, 8948)); if (p == 2 && q == 18) w.set(x, y + 1, z, m("faded_photo")); } w.set(x, y + 15, z, v(Blocks.DARK_OAK_PLANKS)); return; }
            if (Outdoor2.tree(w, x, z, g, 6, 20, 0.6, m("breathing_bark").getBlock(), leaf(Blocks.SPRUCE_LEAVES), seed, 8949, (s, t) -> { int nn2 = fd(s, P); int dd = Math.abs(s - cx(seed, t, nn2)); return dd < 13 || s - cx(seed, t, nn2) < 36 && s > cx(seed, t, nn2) && u(seed, nn2, fd(t, 380), 8946) < 0.6 && fm(t, 380) > 192 && fm(t, 380) < 230 ? -60 : g(seed, s, t); })) return;
            if (k > 0.6) w.set(x, g + 1, z, k > 0.9 ? v(Blocks.FERN) : v(Blocks.SHORT_GRASS));
        }
    }

    /** 我終將歸於天國：麥田、草原、有光的樹林、瀑布，和一棵枯樹。沒有任何一棟房子。 */
    static final class L825 extends Kit4 {
        static final int P = 1400, Y = F + 30;
        L825() { super("level_825"); }
        static int riv(long s, int x) { return 700 + (int) ((nn(s, x, 0, 180, 8960) - 0.5) * 200); }
        static double hi(long s, int x, int z) { int a = fm(x, P); return Math.min(1, Math.max(0, (60 - Math.abs(a - 1000) + (nn(s, x, z, 50, 8961) - 0.5) * 40) / 6 + 0.5) + Math.max(0, Math.min(1, (a - 1000) / 40.0)) * (a < 1300 ? 1 : 1 - (a - 1300) / 100.0)); }
        static int g(long s, int x, int z) { int b = fm(z, P); double g = Y + nn(s, x, z, 110, 8962) * 16 + hi(s, x, z) * 46; double d = Math.abs(b - riv(s, x)); if (d < 26) g -= (1 - d / 26) * (g - Y - hi(s, x, z) * 46 + 5); return (int) g; }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 500, sz = fd(z, P) * P + 500; return at(sx, g(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int X = fd(x, P) * P, Z = fd(z, P) * P, a = x - X, b = z - Z, g = g(seed, x, z); double k = u(seed, x, z, 8963); int d = Math.abs(b - riv(seed, x)); double H = hi(seed, x, z); int st = Math.abs(g(seed, x + 1, z) - g);
            terr(w, x, z, g, st > 3 ? STONE : GRASS, st > 3 ? STONE : DIRT); int wl = Y - 1 + (int) (H * 46);
            if (d < 22 && g < wl) { w.fill(x, g + 1, wl, z, WATER); w.set(x, g, z, GRAVEL); }
            if (d < 9 && a > 900 && a < 980 && H < 0.98 && hi(seed, x + 4, z) > H + 0.02) w.fill(x, Math.min(g, wl) + 1, Y + 45, z, WATER);
            if (d < 24 && g < wl + 1) return;
            // 荒野上唯一一棵枯樹
            double r = Math.hypot(a - 460, b - 330); if (r < 24) { int y = g(seed, X + 460, Z + 330); if (r < 2.4) { w.fill(x, y - 2, y + 14, z, v(Blocks.DARK_OAK_WOOD)); return; } double an = Math.atan2(b - 330, a - 460), br = Math.abs(Math.sin(an * 3.5 + r * 0.1)); if (br < 0.9 / r * 1.4 + 0.05 && r < 17) { int t = y + 11 + (int) (r * 0.9 + 3 * Math.sin(an * 5)); w.fill(x, t, t + (r < 8 ? 1 : 0), z, v(Blocks.DARK_OAK_WOOD)); if (r > 6) w.fill(x, t + 1, t + 1 + (int) (k * 5), z, v(Blocks.DARK_OAK_FENCE)); } }
            double zone = nn(seed, x, z, 190, 8964); boolean grove = zone > 0.6, wheat = zone < 0.4;
            if (Outdoor2.tree(w, x, z, g, grove ? 8 : 58, grove ? 20 : 16, grove ? 0.6 : 0.4, Blocks.SPRUCE_LOG, leaf(Blocks.SPRUCE_LEAVES), seed, grove ? 8965 : 8968, (s, t) -> { boolean gr = nn(seed, s, t, 190, 8964) > 0.6; return gr != grove || Math.abs(fm(t, P) - riv(seed, s)) < 30 || Math.hypot(fm(s, P) - 460, fm(t, P) - 330) < 40 ? -60 : g(seed, s, t); })) return;
            if (!grove && Outdoor2.tree(w, x, z, g, 70, 8, 0.3, Blocks.BIRCH_LOG, leaf(Blocks.OAK_LEAVES), seed, 8971, (s, t) -> Math.abs(fm(t, P) - riv(seed, s)) < 30 || Math.hypot(fm(s, P) - 460, fm(t, P) - 330) < 40 ? -60 : g(seed, s, t))) return;
            if (st > 3) return; if (wheat) { if (k < 0.9) w.set(x, g + 1, z, m("grap_wheat")); } else if (k < 0.7) { double f = nn(seed, x, z, 17, 8974); w.set(x, g + 1, z, f > 0.7 && k < 0.35 ? v(new Block[]{Blocks.CORNFLOWER, Blocks.POPPY, Blocks.OXEYE_DAISY, Blocks.PINK_TULIP, Blocks.LILY_OF_THE_VALLEY}[(int) (nn(seed, x, z, 40, 8975) * 4.99)]) : v(Blocks.SHORT_GRASS)); }
        }
    }

    /** 骸骨之海：骨頭鋪到地平線。中間一個無底的坑，坑裡伸出一隻石頭的手。 */
    static final class L826 extends Kit4 {
        static final int P = 720, Y = F + 60;
        L826() { super("level_826"); }
        static int g(long s, int x, int z) { return Y + (int) (nn(s, x, z, 60, 8980) * 7 + nn(s, x, z, 9, 8981) * 3); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 360, sz = fd(z, P) * P + 360 + 150; return at(sx, g(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 360, b = fm(z, P) - 360, g = g(seed, x, z); double k = u(seed, x, z, 8982), r = Math.hypot(a, b), R = 74 + (nn(seed, x, z, 14, 8983) - 0.5) * 12;
            if (r < 60) hand(w, x, z, a, b, k, seed); if (r < R) return;
            w.fill(x, r < R + 14 ? 1 : g - 10, g, z, m("bone_sea")); if (k < 0.3) w.set(x, g, z, m("bone_sea_skull")); if (r >= R + 14) w.set(x, 0, z, BEDROCK);
            for (int y = r < R + 3 ? 10 : g; y < g; y += 3) if (u(seed, x, z + y, 8984) < 0.3) w.set(x, y, z, m("bone_sea_skull"));
            int i = fd(x, 31), j = fd(z, 31), p = fm(x, 31) - 15, q = fm(z, 31) - 15; double t = u(seed, i, j, 8985);
            if (t < 0.16 && r > R + 26) {      // 認不出來的東西的肋骨
                boolean turn = t < 0.08; int s = turn ? q : p, c = turn ? p : q; if (Math.abs(c) < 11 && s >= -14 && s < 15) { if (fm(s, 4) == 0) { int top = round(c, 10.5, 2); w.fill(x, Math.abs(c) > 8 ? g + 1 : g + top - 1, g + top + 1, z, v(Blocks.BONE_BLOCK)); } else if (c == 0) w.fill(x, g + 11, g + 12, z, v(Blocks.BONE_BLOCK)); } return; }
            if (t < 0.2 && Math.hypot(p, q) < 8) { double d = Math.hypot(p, q); int H = (int) Math.sqrt(64 - d * d); boolean eye = q > 3 && Math.abs(Math.abs(p) - 3) < 2; w.fill(x, g + 1, g + H + 2, z, eye ? AIR : v(Blocks.BONE_BLOCK)); if (eye) w.fill(x, g + 5, g + H + 2, z, v(Blocks.BONE_BLOCK)); return; }
            if (k > 0.985) w.fill(x, g + 1, g + 1 + (int) ((k - 0.985) * 260), z, v(Blocks.BONE_BLOCK)); else if (k > 0.97) w.set(x, g + 1, z, m("bone_sea_skull")); else if (k > 0.969) w.set(x, g + 1, z, v(Blocks.SKELETON_SKULL));
        }
        /** 手腕從黑暗裡上來，手掌朝北，拇指分開。 */
        private void hand(Writer w, int x, int z, int a, int b, double k, long seed) {
            for (int y = 1; y < Y + 120; y++) { int t = y - Y; boolean on; double cy = b + Math.max(0, t - 60) * Math.max(0, t - 60) * 0.006;
                if (t < 8) on = (a * a) / 150.0 + (b * b) / 90.0 < 1; else if (t < 60) { double hw = 13 + Math.min(12, (t - 8) * 0.4); on = (a * a) / (hw * hw) + (b * b) / 90.0 < 1; }
                else { int f = fd(a + 24, 12), c = fm(a + 24, 12) - 6; int len = f == 0 ? 92 : f == 1 ? 106 : f == 2 ? 112 : 103; on = f >= 0 && f < 4 && t < len && Math.hypot(c, cy) < 5.4 - Math.max(0, t - len + 6) * 0.6; }
                if (!on && t > 24 && t < 74) { double tx = 24 + (t - 24) * 0.42; on = Math.hypot(a - tx, b + 2) < 6.2 - Math.max(0, t - 66) * 0.6; }
                if (on) w.set(x, y, z, fm(y + (int) (nn(seed, x, z, 12, 8986) * 5), 17) == 0 ? v(Blocks.BROWN_TERRACOTTA) : m("hand_stone")); }
        }
    }

    /** 片刻喘息：三十公尺寬的沙灘，中央一張接一張的鐵床。 */
    static final class L827 extends Kit4 {
        static final int P = 420, SL = F + 18; static final String[] C = {"white", "white", "blue", "orange", "yellow", "white", "black", "red", "purple", "green", "blue", "orange"};
        L827() { super("level_827"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(x, SL + 2, fd(z, P) * P + 200); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int b = fm(z, P) - 210, o = Math.abs(b); double e = 15 + nn(seed, x, fd(z, P) * 97 + (b > 0 ? 50 : 0), 30, 8990) * 4; w.set(x, 0, z, BEDROCK);
            if (o > e) { int d = (int) Math.min(30, (o - e) * 0.35 + nn(seed, x, z, 30, 8991) * 3); w.fill(x, 1, SL - d, z, d > 14 ? GRAVEL : v(Blocks.SAND)); w.fill(x, SL - d + 1, SL, z, WATER); return; }
            w.fill(x, 1, SL + 1, z, v(Blocks.SAND)); if (o > 11 && u(seed, x, z, 8992) < 0.004) w.set(x, SL + 2, z, m("shell_rubble"));
            int i = fd(x, 4), p = fm(x, 4), q = b + 2; if (p > 1 || q < -1 || q > 2) return; String c = C[ri(seed, i, fd(z, P), 8993, C.length)];
            if (q == -1) w.set(x, SL + 2, z, IRON); else if (q == 0) w.set(x, SL + 2, z, m("beach_pillow")); else w.set(x, SL + 2, z, m("beach_sheet_" + c));
        }
    }

    /** 枕頭堡：全部是枕頭。光是從塞著手電筒的枕頭裡透出來的。 */
    static final class L828 extends Kit4 {
        static final int C = 11, FH = 14;
        L828() { super("level_828"); }
        static int hh(long s, int i, int j) { double t = u(s, i, j, 9000); return t < 0.16 ? 10 : t < 0.5 ? 5 : 3; }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, C) * C + 6, F + 1, fd(z, C) * C + 6); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, C), j = fd(z, C), a = fm(x, C), b = fm(z, C), H = hh(seed, i, j), th = ri(seed, i, j, 9001, 4); double k = u(seed, x, z, 9002), lump = nn(seed, x, z, 4, 9003);
            for (int y = F - 4; y < F + 18; y++) w.set(x, y, z, m("pillow_wall_" + (u(seed, x + y * 5, z - y * 3, 9004) < 0.62 ? th : ri(seed, x, z + y, 9005, 4)))); w.fill(x, 1, F - 5, z, m("pillow_wall_0"));
            boolean e = a == 0 || b == 0; if (e) { int c = a == 0 ? b : a; if (a == 0 && b == 0) return; boolean open = u(seed, i, j, a == 0 ? 9006 : 9007) < 0.72; if (open && c > 3 && c < 7) w.fill(x, F + 1, F + (u(seed, i, j, 9008) < 0.4 ? 1 : 2), z, AIR); return; }
            int fl = lump > 0.78 && a > 1 && b > 1 && !(a > 3 && a < 7) && !(b > 3 && b < 7) ? 1 : 0; w.fill(x, F + 1 + fl, F + H - (lump < 0.25 && H > 3 ? 1 : 0), z, AIR);
            if (fm(a, 5) == 0 && fm(b, 5) == 0 || k > 0.995) w.set(x, F + H + 1, z, m("pillow_lamp")); if (H == 10 && (a == 2 || a == 9) && (b == 2 || b == 9)) w.set(x, F + 6, z, m("pillow_lamp"));
            int y = F + 1 + fl; if (k < 0.02) w.set(x, y, z, m("plush_turtle")); else if (k < 0.028) w.set(x, y, z, m("milk_teeth")); else if (k < 0.05) w.set(x, y, z, m("brown_blanket")); else if (k < 0.054) w.set(x, y, z, m("child_drawing")); else if (k < 0.056) w.set(x, y, z, m("teddy_bear"));
            double t = u(seed, i, j, 9009); if (t < 0.05 && a == 5 && b == 9) { w.fill(x, F + 1, F + 2, z, m("pine_wardrobe")); } else if (t > 0.93 && a == 2 && b == 9) w.chest(x, F + 1, z, N, h(seed, x, z, 9010));
        }
    }

    /** 被摧毀的實驗室：十字走廊的三頭都塌了，只剩實驗室和一扇有出口標誌的門。 */
    static final class L831 extends Kit4 {
        static final int P = 150;
        L831() { super("level_831"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 75, F + 1, fd(z, P) * P + 108); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 75, b = fm(z, P) - 75; double k = u(seed, x, z, 9020), n = nn(seed, x, z, 9, 9021); w.fill(x, 1, F + 30, z, m("damp_concrete")); BlockState bt = m("burnt_tile");
            boolean ns = Math.abs(a) < 4 && b > -30 && b < 46, ew = Math.abs(b) < 4 && Math.abs(a) < 46, lab = Math.abs(a) < 30 && b <= -30 && b > -74;
            if (ns || ew) { int ex = Math.abs(a) - 26; w.set(x, F, z, k < 0.2 ? GRAVEL : bt); w.fill(x, F + 1, F + 5, z, AIR); w.set(x, F + 6, z, n > 0.7 ? AIR : bt); if (n > 0.7) w.fill(x, F + 6, F + 8, z, AIR);
                if (ew && !ns && ex > 0) { int H = Math.min(6, (int) (ex * 0.5 + n * 4)); w.fill(x, F + 1, F + H, z, k < 0.4 ? m("ruin_concrete") : k < 0.6 ? m("soot_debris") : GRAVEL); if (k < 0.06) w.fill(x, F + 1, F + 5, z, IRON); }
                if (b == 45 && ns) { w.fill(x, F + 1, F + 5, z, bt); if (a == 0) exit(w, x, F + 1, z, "metal"); if (a == 1) w.set(x, F + 3, z, m("green_exit")); return; } if (ns && b > 30 && Math.abs(a) > 1) w.fill(x, F + 1, F + 1 + (int) (n * 3), z, k < 0.5 ? GRAVEL : m("ruin_concrete"));
                if (a == 0 && fm(b, 14) == 5) w.set(x, F + 5, z, u(seed, x, z, 9022) < 0.6 ? m("dim_bulb") : IRON); if (b == 0 && fm(a, 16) == 8) w.set(x, F + 5, z, m("dim_bulb")); if (k > 0.97 && ns) w.set(x, F + 1, z, m("floor_puddle")); return; }
            if (!lab) return; int H = 11; w.set(x, F, z, n > 0.62 ? m("soot_debris") : bt); w.fill(x, F + 1, F + H, z, AIR); w.set(x, F + H + 1, z, n > 0.66 ? AIR : bt); if (n > 0.66) w.fill(x, F + H + 1, F + H + 7, z, AIR);
            if (Math.abs(a) == 29 || b == -73) { w.fill(x, F + 1, F + H, z, bt); if (b == -73 && fm(a, 12) == 4) w.set(x, F + 3, z, m("genome_poster")); return; } if (b == -30 && Math.abs(a) > 1) { w.fill(x, F + 1, F + H, z, bt); return; } if (b == -30) { w.fill(x, F + 4, F + H, z, bt); return; }
            // 五個裝得下人的玻璃缸
            for (int t = 0; t < 5; t++) { int p = a - (t * 11 - 22), q = b + 60; double r = Math.hypot(p, q); if (r < 3.4) { w.set(x, F + 1, z, m("riveted_hull")); if (r > 2.3) { boolean broke = t == 3 ? q > 0 : u(seed, x, z, 9023) < 0.45; if (!broke) w.fill(x, F + 2, F + 6 + (int) (k * 3), z, v(Blocks.LIGHT_BLUE_STAINED_GLASS)); else if (k < 0.5) w.set(x, F + 2, z, v(Blocks.LIGHT_BLUE_STAINED_GLASS)); } else if (t != 3 && k < 0.3) w.set(x, F + 2, z, v(Blocks.BONE_BLOCK)); w.set(x, F + H, z, m("riveted_hull")); if (r < 1) w.fill(x, F + H - 2, F + H - 1, z, CHAIN); return; } if (t == 3 && r < 7 && q > 0 && k < 0.4) w.set(x, F + 1, z, v(Blocks.LIGHT_BLUE_CARPET)); }
            if (b == -44 && Math.abs(a) < 24 && fm(a, 6) < 4) { w.set(x, F + 1, z, QUARTZ); if (k < 0.35) w.set(x, F + 2, z, k < 0.2 ? m("glassware_shelf") : v(Blocks.BREWING_STAND)); return; }
            if (a == -27 && fm(b, 5) == 2) { w.fill(x, F + 1, F + 3, z, m("glassware_shelf")); return; } if (a == 26 && (b == -40 || b == -52)) { w.set(x, F + 1, z, m("genecorp_terminal")); return; } if (a > 21 && a < 26 && b < -66 && b > -71) { w.fill(x, F + 1, F + 2, z, m("uec_steel")); if (a == 22 && b == -67) w.fill(x, F + 1, F + 2, z, m("uec_sign")); return; } if (a == 20 && b == -68) { w.chest(x, F + 1, z, S, h(seed, x, z, 9024)); return; }
            if (a == -10 && b == -38) { w.lectern(x, F + 1, z, S, "backrooms.book.831.title", java.util.List.of("backrooms.book.831.0", "backrooms.book.831.1")); return; }
            if (n > 0.76) w.fill(x, F + 1, F + 1 + (int) ((n - 0.76) * 26), z, k < 0.5 ? m("soot_debris") : m("ruin_concrete")); if (fm(a, 14) == 0 && fm(b, 13) == 5) hang(w, x, z, F + H, 1 + ri(seed, x, z, 9025, 3), u(seed, x, z, 9026) < 0.65 ? m("dim_bulb") : IRON);
        }
    }

    /** 螺旋螺旋螺旋螺旋：深淵上的金屬階梯，被暴風吹得東倒西歪。 */
    static final class L834 extends Kit4 {
        static final int L = 26, S1 = 92;
        L834() { super("level_834"); }
        @Override public boolean floats() { return true; }
        static int y(long s, int n, int z) { int t = z + ri(s, n, 0, 9030, S1), k = fm(t, S1); int tri = k < 36 ? k : k < 46 ? 36 : k < 82 ? 82 - k : 0; return 74 + ri(s, n, 1, 9032, 70) + tri; }
        static int cx(long s, int n, int z) { return n * L + 13 + (int) ((nn(s, n * 311, z, 60, 9033) - 0.5) * 16); }
        static boolean broken(long s, int n, int z) { return u(s, n, fd(z, 37), 9034) < 0.22 && fm(z, 37) > 17 && fm(z, 37) < 20; }
        @Override public BlockPos spawn(int x, int z, long seed) { int n = fd(x, L); int q = z; for (int i = 0; i < 92; i++) { int t = fm(q + ri(seed, n, 0, 9030, S1), S1); if (t > 38 && t < 44) break; q++; } return at(cx(seed, n, q), y(seed, n, q) + 1, q); }

        @Override public void column(Writer w, int x, int z, long seed) {
            for (int n = fd(x, L) - 1; n <= fd(x, L) + 1; n++) {
                int o = x - cx(seed, n, z), y = y(seed, n, z), d = Math.abs(o), t = fm(z + ri(seed, n, 0, 9030, S1), S1), y2 = y(seed, n, z + 1); boolean flat = t >= 36 && t < 46 || t >= 82, rust = u(seed, n, 7, 9035) < 0.6; double k = u(seed, x + n * 1000, z, 9036); BlockState s = rust ? m("storm_rust") : m("storm_steel");
                if (d > (flat ? 4 : 2) || broken(seed, n, z) && !flat) continue; if (!flat && d == 2 && k < 0.12) continue;
                if (flat) { w.set(x, y, z, m("metal_grating")); w.set(x, y - 1, z, s); if (d == 4) w.set(x, y + 1, z, IRON); if (d == 0 && fm(t, 9) == 5) w.fill(x, 1, y - 2, z, u(seed, n, fd(z, 92), 9037) < 0.4 ? s : AIR); if (d == 3 && o > 0 && (t == 41 || t == 87)) { double e = u(seed, n, fd(z, S1), 9038); if (e < 0.3) exit(w, x, y + 1, z, "metal"); else if (e > 0.75) w.chest(x, y + 1, z, WEST, h(seed, x, z, 9039)); else if (e > 0.5) w.set(x, y + 1, z, m("sodium_lamp")); } if (d == 4 && t == 41 && o < 0) { w.fill(x, y + 1, y + 3, z, IRON); w.set(x, y + 4, z, m("work_lamp")); } if (d == 4 && o > 0 && (t == 41 || t == 87) && u(seed, n, fd(z, S1), 9038) < 0.3) w.fill(x, y + 1, y + 3, z, s); }
                else if (d == 2) { w.set(x, y, z, s); w.set(x, y + 1, z, IRON); } else { w.set(x, y, z, k < 0.03 && rust ? AIR : y2 == y ? s : m("metal_grating")); if (d == 0) w.set(x, y - 1, z, s); }
            }
            // 被吹到路上來的另一截階梯
            int i = fd(x, 120), j = fd(z, 150), p = fm(x, 120), q = fm(z, 150) - 60 - ri(seed, i, j, 9040, 40); if (u(seed, i, j, 9041) < 0.5 && q >= 0 && q < 4) { int y = 60 + ri(seed, i, j, 9042, 80) + p / 2 + (q == 0 || q == 3 ? 1 : 0); w.set(x, y, z, q == 0 || q == 3 ? IRON : m("storm_rust")); }
        }
    }

    private EightHundreds2() {}
}
