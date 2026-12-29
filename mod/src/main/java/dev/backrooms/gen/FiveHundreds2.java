package dev.backrooms.gen;

import static dev.backrooms.gen.G.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** Level 532–563。 */
final class FiveHundreds2 {
    /** 絕望的深淵：小小的方形庭院，牆一直往上看不到頭；十一個骨灰巨罐，七個門口。 */
    static final class L532 extends Kit4 {
        static final int P = 96, R = 19, TOP = 210, DEEP = F - 22; static final String[] SY = {"star", "book", "brain", "cross", "spark"};
        L532() { super("level_532"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 48, F + 1, fd(z, P) * P + 48); }

        /** 門口：面 0 北、1 東、2 南、3 西；回傳 0–6，沒有就 -1。 */
        private static int gate(int side, int o) { return switch (side) { case 0 -> Math.abs(o + 9) < 2 ? 0 : Math.abs(o) < 2 ? 6 : Math.abs(o - 9) < 2 ? 1 : -1; case 1 -> Math.abs(o) < 2 ? 2 : -1; case 2 -> Math.abs(o + 8) < 2 ? 3 : Math.abs(o - 8) < 2 ? 4 : -1; default -> Math.abs(o) < 2 ? 5 : -1; }; }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 48, b = fm(z, P) - 48, d = Math.max(Math.abs(a), Math.abs(b)); BlockState wall = m("abyss_plaster");
            if (d > R + 5 && !(Math.abs(a) < 12 && b < 0)) { w.fill(x, 1, TOP, z, STONE); return; }
            if (d <= R) {
                w.fill(x, 1, F - 1, z, STONE); w.set(x, F, z, u(seed, x, z, 7311) < 0.3 ? v(Blocks.ANDESITE) : u(seed, x, z, 7311) < 0.4 ? GRAVEL : v(Blocks.STONE)); double an = 0; boolean jar = false;
                for (int i = 0; i < 11; i++) { int jx = i < 6 ? -10 + i * 4 : -8 + (i - 6) * 4, jz = i < 6 ? 2 : 6; double r = Math.hypot(a - jx, b - jz); if (r < 1.9) { jar = true; w.fill(x, F + 1, F + 4, z, r > 0.9 ? m("ash_jar") : i % 3 == 0 ? v(Blocks.BONE_BLOCK) : m("soot")); if (r > 0.9 && r < 1.6) w.set(x, F + 5, z, half(Blocks.MUD_BRICK_SLAB, false)); } }
                if (!jar && d == R && u(seed, x, z, 7312) < 0.1) w.set(x, F + 1, z, half(Blocks.STONE_SLAB, false)); return;
            }
            w.fill(x, 1, TOP, z, d > R + 1 ? STONE : wall); if (d == R + 1 && u(seed, x, z, 7313) < 0.3) { int y = F + 2 + ri(seed, x, z, 7314, 150); w.fill(x, y, y + 6, z, v(Blocks.STONE_BRICKS)); }
            int side = b < -R ? 0 : a > R ? 1 : b > R ? 2 : a < -R ? 3 : 0, o = side == 0 || side == 2 ? a : b, dep = d - R; int g = d == Math.abs(a) && d == Math.abs(b) ? -1 : gate(side, o), c = g < 0 ? 0 : o - (side == 0 ? g == 0 ? -9 : g == 6 ? 0 : 9 : side == 2 ? g == 3 ? -8 : 8 : 0);
            if (d <= R + 5) for (int off = -2; off <= 2; off += 4) if (gate(side, o + off) >= 0 && g < 0 && d == R + 1) w.fill(x, F + 1, F + 5, z, v(Blocks.STONE_BRICKS));
            if (g >= 0 && dep < 5) { if (dep < 4) w.fill(x, F + 1, F + (c == 0 ? 4 : 3), z, AIR); if (dep == 1) { w.set(x, F + (c == 0 ? 5 : 4), z, v(Blocks.STONE_BRICKS)); if (c == 0) w.set(x, F + 6, z, m(g == 6 ? "abyss_skull" : g == 5 ? "stone_window" : "abyss_" + SY[g])); if (c == 0 && g == 5) w.set(x, F + 6, z, v(Blocks.CHISELED_STONE_BRICKS)); } if (dep == 4 && g != 6 && c == 0) exit(w, x, F + 1, z, new String[]{"metal", "dark_wood", "white", "rusty", "blue", "wooden"}[g]); }
            if (g == 6 && dep == 1) { w.fill(x, F + 1, F + 3, z, c == 1 ? AIR : v(Blocks.IRON_BLOCK)); if (c == 0) w.fill(x, F + 1, F + 2, z, AIR); }
            // Room 532.1：長長的石階，底下是籠子
            int s = -b - (R + 1); if (b < -R - 1 && Math.abs(a) < 2 && s >= 2 && s < 24) { int y = F - (s - 2); w.fill(x, y + 1, y + 4, z, AIR); w.set(x, y, z, stairs(Blocks.STONE_BRICK_STAIRS, S)); }
            int cb = -b - 44; if (Math.abs(a) < 10 && b < -40 || Math.abs(a) < 2 && s >= 24 && b >= -47) { w.fill(x, DEEP + 1, DEEP + 9, z, AIR); w.set(x, DEEP, z, BRICK); if (b == -48) { } }
            if (Math.abs(a) < 10 && b >= -48 && b < -40) { boolean bar = b == -41 && Math.abs(a) > 0; if (bar) w.fill(x, DEEP + 1, DEEP + 9, z, v(Blocks.IRON_BARS)); int bb = b + 45; if (Math.abs(a) < 3 && Math.abs(bb) < 2) { w.fill(x, DEEP + 1, DEEP + 5, z, v(Blocks.RED_TERRACOTTA)); if (Math.abs(a) < 2) w.fill(x, DEEP + 6, DEEP + 8, z, v(Blocks.GRAY_TERRACOTTA)); if (a == 0 && bb == 1) w.set(x, DEEP + 7, z, m("lake_eye")); if (Math.abs(a) == 2 && bb == 1) w.fill(x, DEEP + 2, DEEP + 5, z, CHAIN); } if (Math.abs(a) == 8 && bb == 0) w.set(x, DEEP + 7, z, SOUL); }
        }
    }

    /** 狂野情結：巨大的室內動物園。廣場、昆蟲屋、林地展區、飼餵池、禮品店。 */
    static final class L540 extends Kit4 {
        static final int X = 220, Z = 260;
        L540() { super("level_540"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, X) * X + 50, F + 1, fd(z, Z) * Z + 60); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, X), b = fm(z, Z); w.fill(x, F - 14, F + 46, z, m("painted_cmu")); int p, q; double k = u(seed, x, z, 7321);
            // 園區廣場 a 6..76, b 10..110：玻璃拱頂溫室
            p = a - 6; q = b - 10; if (p >= 0 && q >= 0 && p <= 70 && q <= 100) {
                int top = F + 14 + round(p - 35, 36, 0) / 3 * 2; boolean e = p == 0 || q == 0 || p == 70 || q == 100; w.fill(x, F + 1, top, z, AIR); w.set(x, top + 1, z, fm(q, 8) == 0 || fm(p, 10) == 5 ? v(Blocks.WHITE_CONCRETE) : v(Blocks.WHITE_STAINED_GLASS)); w.fill(x, top + 2, top + 2, z, SEA); if (fm(p, 14) == 7 && fm(q, 14) == 7) w.set(x, F + 9, z, glow(14));
                if (e) { w.fill(x, F + 1, top, z, fm(p + q, 9) < 2 ? v(Blocks.OAK_LOG) : v(Blocks.OAK_PLANKS)); w.set(x, F + 1, z, m("zoo_rock")); if (p == 70 && Math.abs(q - 20) < 3) w.fill(x, F + 1, F + 4, z, AIR); if (q == 100 && Math.abs(p - 35) < 3) w.fill(x, F + 1, F + 5, z, Math.abs(p - 35) == 2 ? leaf(Blocks.JUNGLE_LEAVES) : p == 34 ? v(Blocks.COBWEB) : AIR); return; }
                double path = Math.min(Math.min(Math.abs(p - 35 + 9 * Math.sin(q / 11.0)), Math.abs(q - 20 + 4 * Math.sin(p / 8.0))), Math.abs(q - 74 - 6 * Math.cos(p / 9.0))); if (path < 3.2) { w.set(x, F, z, m("zoo_sand")); return; } if (path < 4.3) { w.set(x, F, z, DIRT); w.set(x, F + 1, z, fm(x + z, 9) == 0 ? m("exhibit_label") : fm(x, 3) == 0 || fm(z, 3) == 0 ? m("concrete_floor") : v(Blocks.JUNGLE_FENCE)); return; }
                if (nn(seed, x, z, 15, 7322) < 0.36 && path > 6) { w.set(x, F, z, WATER); w.set(x, F - 1, z, WATER); w.set(x, F - 2, z, MUD); if (k < 0.12) w.set(x, F + 1, z, v(Blocks.LILY_PAD)); return; } w.set(x, F, z, v(Blocks.ROOTED_DIRT)); jungle(w, x, z, F, k, seed, 0.5); return;
            }
            // 往昆蟲屋的下坡沙礫路
            if (a > 76 && a <= 92 && Math.abs(b - 30) < 3) { int y = F - (a - 76) / 2; w.fill(x, y + 1, y + 5, z, AIR); w.set(x, y, z, m("zoo_sand")); if (a == 84 && b == 30) w.set(x, y + 6, z, m("dim_bulb")); return; }
            p = a - 93; q = b - 8; int by = F - 8; if (p >= 0 && q >= 0 && p <= 100 && q <= 92) {      // 昆蟲屋
                boolean e = p == 0 || q == 0 || p == 100 || q == 92; if (e) { if (p == 0 && Math.abs(b - 30) < 3) w.fill(x, by + 1, by + 5, z, AIR); if (q == 92 && Math.abs(p - 50) < 3) w.fill(x, by + 1, by + 5, z, AIR); return; } w.fill(x, by + 1, by + 7, z, AIR); w.set(x, by, z, m("damp_concrete")); int c = fm(p, 12), d = fm(q, 11), i = fd(p, 12), j = fd(q, 11); double r = u(seed, i + a - p, j + b - q + fd(x, X) * 9, 7323); boolean cell = c >= 5 && d >= 4 && i < 8 && j < 8; if (!cell) { if (c == 2 && d == 7) w.set(x, by + 8, z, r < 0.7 ? m("uv_lamp") : m("dead_light")); if (c == 4 && d == 7) { w.set(x, by + 1, z, m("exhibit_label")); } if (k < 0.01) w.set(x, by + 1, z, m("glass_gravel")); return; }
                boolean wl = c == 5 || c == 11 || d == 4 || d == 10; w.set(x, by + 6, z, m("oak_panel")); w.set(x, by + 1, z, wl ? m("oak_panel") : v(Blocks.ROOTED_DIRT)); if (wl) { w.fill(x, by + 2, by + 5, z, r < 0.65 && k < 0.6 ? AIR : r < 0.65 ? v(Blocks.GLASS_PANE) : v(Blocks.GLASS)); } else { if (k < 0.3) w.set(x, by + 2, z, v(Blocks.FERN)); else if (k < 0.45) w.set(x, by + 2, z, v(Blocks.COBWEB)); else if (k < 0.55) w.fill(x, by + 2, by + 4, z, v(Blocks.JUNGLE_LOG)); if (c == 8 && d == 7) w.set(x, by + 5, z, r > 0.4 ? m("uv_lamp") : AIR); } return;
            }
            // 樹形結構體的樹洞 → 往上到林地展區
            if (Math.abs(a - 143) < 4 && b > 100 && b < 122) { int y = by + Math.min(8, (b - 101) / 2); boolean in = Math.abs(a - 143) < 2; w.fill(x, y, y + 5, z, m("fake_stump")); if (in) { w.fill(x, y + 1, y + 3, z, AIR); w.set(x, y, z, m("zoo_sand")); } return; }
            p = a - 6; q = b - 122; if (p >= 0 && q >= 0 && p <= 160 && q <= 130) {      // 林地展區
                boolean e = p == 0 || q == 0 || p == 160 || q == 130; int H = 30 + (int) (nn(seed, x, z, 40, 7324) * 10); w.fill(x, F + 1, F + H, z, AIR); w.set(x, F + H + 1, z, nn(seed, x, z, 16, 7325) > 0.7 ? v(Blocks.WHITE_STAINED_GLASS) : m("zoo_rock")); if (nn(seed, x, z, 16, 7325) > 0.7) w.set(x, F + H + 2, z, SEA); if (fm(p, 22) == 11 && fm(q, 22) == 11) { w.set(x, F + 12, z, glow(12)); w.set(x, F + 5, z, glow(9)); }
                if (e) { w.fill(x, F + 1, F + H, z, m("zoo_rock")); if (q == 0 && (Math.abs(p - 137) < 2 || Math.abs(p - 35) < 3)) w.fill(x, F + 1, F + 4, z, AIR); if (p == 160 && Math.abs(q - 66) < 2) w.fill(x, F + 1, F + 4, z, AIR); return; } w.set(x, F, z, nn(seed, x, z, 9, 7326) > 0.55 ? v(Blocks.COARSE_DIRT) : v(Blocks.PODZOL));
                int c = 26, i = fd(p, c), j = fd(q, c), tx = i * c + 8 + ri(seed, i + fd(x, X) * 7, j, 7327, 9), tz = j * c + 8 + ri(seed, i, j + fd(z, Z) * 7, 7328, 9); double r = Math.hypot(p - tx, q - tz), an = Math.atan2(q - tz, p - tx), bark = 3.2 + 1.5 * Math.sin(an * 5 + i); if (i < 6 && j < 5) { if (r < bark) { if (r < 1.8 && i == 5 && j == 0) { w.fill(x, F + 1, F + H, z, AIR); } else w.fill(x, F + 1, F + H, z, m("vein_bark")); return; } for (int l = 9; l < 24; l += 7) { double da = Math.abs(Math.IEEEremainder(an - (l * 1.7 + i + j * 2), 2 * Math.PI)); if (r < 14 && da * r < 1.4) w.set(x, F + l + (int) (Math.sin(r / 4) * 2), z, m("vein_bark")); } if (r < 6 && k < 0.2) w.fill(x, F + 1, F + 2, z, m("vein_bark")); }
                if (u(seed, fd(p, 40), fd(q, 40), 7329) < 0.6) { int g = fm(p, 40) - 18, h = fm(q, 40) - 20; if (h == 0 && (g == 0 || g == 6)) w.fill(x, F + 1, F + 6, z, v(Blocks.OAK_LOG)); if (h == 0 && g > 0 && g < 6) { w.set(x, F + 6, z, v(Blocks.OAK_LOG)); if (g == 2 || g == 4) { w.fill(x, F + 2, F + 5, z, CHAIN); w.set(x, F + 1, z, half(Blocks.OAK_SLAB, true)); } } } if (k < 0.03) w.set(x, F + 1, z, v(Blocks.FERN)); if (k > 0.985) w.fill(x, F + H - 9, F + H, z, CHAIN); return;
            }
            // 飼餵池
            if (a > 166 && a < 178 && Math.abs(b - 188) < 2) { w.fill(x, F + 1, F + 4, z, AIR); w.set(x, F, z, m("zoo_sand")); return; } p = a - 178; q = b - 172; if (p >= 0 && q >= 0 && p <= 32 && q <= 32) {
                boolean e = p == 0 || q == 0 || p == 32 || q == 32; w.fill(x, F + 1, F + 12, z, e ? v(Blocks.WHITE_STAINED_GLASS) : AIR); if (e) w.fill(x, F + 13, F + 13, z, WHITE); else { w.set(x, F + 13, z, v(Blocks.WHITE_STAINED_GLASS)); w.set(x, F + 14, z, SEA); } if (p == 0 && Math.abs(q - 16) < 2) w.fill(x, F + 1, F + 4, z, AIR); if (q == 0 && Math.abs(p - 16) < 2) w.fill(x, F + 1, F + 4, z, AIR); if (e) return; double r = Math.hypot(p - 16, q - 16); w.set(x, F, z, v(Blocks.ROOTED_DIRT));
                if (r < 6) { w.set(x, F, z, r < 5 ? WATER : BRICK); if (r < 5) w.set(x, F - 1, z, m("pool_tile")); else w.set(x, F + 1, z, half(Blocks.STONE_BRICK_SLAB, false)); if (r < 1) w.fill(x, F - 1, F + 4, z, v(Blocks.WAXED_OXIDIZED_COPPER)); else if (r < 2) w.set(x, F + 3, z, v(Blocks.WAXED_OXIDIZED_CUT_COPPER)); return; } if (r < 9 || Math.abs(p - 16) < 2 && q < 16 || Math.abs(q - 16) < 2 && p < 16) { w.set(x, F, z, m("zoo_sand")); return; } jungle(w, x, z, F, k, seed, 0.75); return;
            }
            // 往上的樓梯 → 禮品店
            if (Math.abs(a - 194) < 2 && b > 150 && b < 172) { int s = 171 - b, y = F + Math.min(s, 14); w.fill(x, y + 1, y + 5, z, AIR); w.set(x, y, z, s < 14 ? stairs(Blocks.OAK_STAIRS, N) : v(Blocks.OAK_PLANKS)); return; }
            p = a - 178; q = b - 112; int gy = F + 14; if (p >= 0 && q >= 0 && p <= 34 && q <= 38) { boolean e = p == 0 || q == 0 || p == 34 || q == 38; w.fill(x, gy + 1, gy + 6, z, AIR); w.set(x, gy, z, v(Blocks.OAK_PLANKS)); w.set(x, gy + 7, z, fm(p, 8) == 4 && fm(q, 8) == 4 ? LAMP : m("oak_panel")); if (e) { w.fill(x, gy + 1, gy + 6, z, m("oak_panel")); if (q == 38 && Math.abs(a - 194) < 2) w.fill(x, gy + 1, gy + 5, z, AIR); if (p == 0 && q > 5 && q < 33) { w.fill(x, gy + 2, gy + 5, z, m("tree_window")); } if (q == 0 && p == 17) { exit(w, x, gy + 1, z, "metal"); w.set(x, gy + 3, z, SIGN); } if (q == 0 && Math.abs(p - 17) == 1) w.fill(x, gy + 1, gy + 3, z, v(Blocks.GREEN_CONCRETE)); return; }
                if (fm(p, 7) == 3 && fm(q, 7) > 1 && fm(q, 7) < 6 && q > 4 && q < 33 && Math.abs(p - 17) > 2) { w.set(x, gy + 1, z, m("table_wood")); w.set(x, gy + 2, z, k < 0.4 ? m("gift_shirt") : k < 0.7 ? m("teddy_bear") : m("yellow_cup")); } if (p == 33 && fm(q, 3) == 1) w.fill(x, gy + 1, gy + 3, z, m("goods_2")); if (p == 28 && q == 3) w.chest(x, gy + 1, z, S, h(seed, x, z, 7330)); }
        }

        private static void jungle(Writer w, int x, int z, int y, double k, long seed, double d) {
            if (Kit4.palm(w, x, z, 11, d, seed, 7331, (s, t) -> y)) return; if (k < 0.16) w.set(x, y + 1, z, leaf(Blocks.JUNGLE_LEAVES)); else if (k < 0.3) w.fill(x, y + 1, y + 2 + (int) (k * 10), z, v(Blocks.BAMBOO)); else if (k < 0.6) w.set(x, y + 1, z, v(Blocks.FERN)); else if (k < 0.63) w.set(x, y + 1, z, v(Blocks.PINK_TULIP));
        }
    }

    /** 輝光奪目：天空被巨大的發光體占滿，底下是走不完的濕地；到處是別的層級掉下來的殘骸。 */
    static final class L544 extends Kit4 {
        static final int C = 190, SKY = F + 150;
        L544() { super("level_544"); }
        static int g(long s, int x, int z) { return F + 14 + (int) (nn(s, x, z, 58, 7341) * 9) - (nn(s, x, z, 26, 7342) < 0.38 ? 3 : 0); }
        static final int SEA_Y = F + 18;
        @Override public BlockPos spawn(int x, int z, long seed) { for (int i = 0; i < 60; i++) if (g(seed, x + i * 5, z) > SEA_Y + 1 && fm(x + i * 5, C) < 40) return at(x + i * 5, g(seed, x + i * 5, z) + 1, z); return at(x, Math.max(g(seed, x, z), SEA_Y) + 1, z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            // 發光體
            for (int i = -1; i <= 1; i++) for (int j = -1; j <= 1; j++) { int cx = fd(x, 150) + i, cz = fd(z, 150) + j; double R = 22 + u(seed, cx, cz, 7343) * 46; double d = Math.hypot(x - cx * 150 - 75 - ri(seed, cx, cz, 7344, 60) + 30, z - cz * 150 - 75 - ri(seed, cx, cz, 7345, 60) + 30); if (d < R) { int t = (int) (Math.sqrt(R * R - d * d) * 0.35); w.fill(x, SKY + 24 - t, SKY + 26 - t, z, m("luminary")); } }
            int g = g(seed, x, z), i = fd(x, C), j = fd(z, C), a = fm(x, C) - 95, b = fm(z, C) - 95; double k = u(seed, x, z, 7346), wreck = u(seed, i, j, 7347); double r = Math.hypot(a, b); boolean near = r < 34; if (near) g = (int) Math.round(SEA_Y + 1 + (g - SEA_Y - 1) * Math.max(0, (r - 18) / 16.0));
            terr(w, x, z, g, g <= SEA_Y ? MUD : k < 0.25 ? v(Blocks.MOSS_BLOCK) : GRASS, DIRT); if (g < SEA_Y) w.fill(x, g + 1, SEA_Y, z, WATER);
            if (r < 32 && wreck(w, x, z, a, b, r, SEA_Y + 1, (int) (wreck * 9), seed)) return;
            if (g < SEA_Y) { if (k < 0.1) w.set(x, SEA_Y + 1, z, v(Blocks.LILY_PAD)); else if (g == SEA_Y - 1 && k < 0.5) w.fill(x, g + 1, SEA_Y + 2, z, m("cattail")); return; }
            Outdoor2.Ground gg = (s, t) -> { int y = g(seed, s, t); return y <= SEA_Y + 1 || Math.hypot(fm(s, C) - 95, fm(t, C) - 95) < 34 ? -60 : y; }; if (nn(seed, x, z, 80, 7348) > 0.5) { if (palm(w, x, z, 13, 0.7, seed, 7349, gg)) return; } else if (Outdoor2.tree(w, x, z, g, 9, 15, 0.75, Blocks.MANGROVE_LOG, leaf(Blocks.MANGROVE_LEAVES), seed, 7350, gg)) return;
            if (g <= SEA_Y + 1 && k < 0.14) w.set(x, g + 1, z, m(k < 0.05 ? "cattail" : "reed")); else if (k < 0.45) w.set(x, g + 1, z, v(k < 0.2 ? Blocks.FERN : Blocks.SHORT_GRASS)); else if (k < 0.47) w.set(x, g + 1, z, leaf(Blocks.JUNGLE_LEAVES)); else if (k > 0.997) w.fill(x, g + 1, g + 4, z, v(Blocks.COBWEB));
        }

        /** 掉下來的殘骸：石拱門、水泥峭壁、箱涵、樓梯骨架、蛋白石巨岩、紅沙小木屋、白大理石拱門、圖騰、鐘樓。 */
        private boolean wreck(Writer w, int x, int z, int a, int b, double r, int y, int n, long seed) {
            double k = u(seed, x, z, 7351);
            switch (n) {
                case 0 -> { int o = fm(b + 28, 8), p = Math.abs(a); if (Math.abs(b) > 27 || p > 6) return false; int sink = Math.max(0, (b + 6) / 3); boolean out = p > 4 || o < 2; w.fill(x, y - 14, y - 1, z, STONE); int f = y - sink; w.fill(x, f, y + 12, z, AIR); w.set(x, f - 1, z, BRICK); int ar = round(a, 5.5, 5); if (out && o < 2 && p < 7) { w.fill(x, f, f + 12, z, m("wet_stone")); if (p < 5) w.fill(x, f, f + ar - 1, z, AIR); } else if (p >= 5) { if (sink > 0) w.fill(x, f, y, z, BRICK); } else if (k < 0.7) w.set(x, f + 11, z, PLANK); if (b == 26 && a == 0) exit(w, x, f, z, "wooden"); if (b == 27) w.fill(x, f, f + 9, z, BRICK); return true; }
                case 1 -> { double e = Math.abs(a) / 15.0 + Math.abs(b + a * 0.3) / 9.0; if (e > 1) return false; int H = (int) ((1.15 - e) * 24) + (int) (n(seed, x, z, 5, 7352) * 4); w.fill(x, y - 3, y + H, z, m("concrete_floor")); if (a > -4 && a < 2 && b > 1) { w.fill(x, y, y + 5, z, AIR); w.set(x, y - 1, z, m("concrete_floor")); if (a == -1 && b == 2) w.set(x, y - 1, z, m("rust_hatch")); } return true; }
                case 2 -> { if (Math.abs(a) > 5 || Math.abs(b) > 24) return false; boolean out = Math.abs(a) == 5; int f = y - 2; if (k < 0.12) return true; w.fill(x, f, f + 7, z, out ? m("wet_concrete") : AIR); w.set(x, f + 7, z, m("wet_concrete")); w.set(x, f - 1, z, m("wet_concrete")); if (!out) { w.fill(x, f, f + 1, z, WATER); if (b == 24 && a == 0) exit(w, x, f + 2, z, "metal"); if (b == 23) w.set(x, f + 1, z, m("wet_concrete")); if (b == 24 && a != 0) w.fill(x, f, f + 6, z, m("wet_concrete")); } return true; }
                case 3 -> { int s = a + 28; if (Math.abs(b) < 3 && s >= 0 && s < 56) { int h = Math.abs(fm(s, 28) - 14) * 2; w.set(x, y + h, z, m("metal_grating")); if (Math.abs(b) == 2) w.set(x, y + h + 1, z, IRON); if (fm(s, 28) == 0 && b == 0) exit(w, x, y + h + 1, z, "rusty"); } if (fm(a, 9) == 0 && fm(b, 9) == 0) w.fill(x, y, y + 20 + (int) (k * 26), z, m("rusty_pipes")); if (Math.abs(b) < 14 && fm(a + b, 13) == 0 && k < 0.6) w.set(x, y + 11, z, m("rusty_pipes")); return Math.abs(b) < 3; }
                case 4 -> { if (r > 26) return false; if (r > 20) { return true; } int R = 15; if (r < 20) w.fill(x, y - 1, y + 3, z, AIR); w.set(x, y - 2, z, v(Blocks.PACKED_MUD)); if (r < R) { int t = (int) Math.sqrt(R * R - r * r); w.fill(x, Math.max(y - 1, y + 11 - t), y + 11 + t, z, m("opal_rock")); if (Math.hypot(a - 5, 0) < 2.4 || Math.hypot(b + 3, 0) < 1.6) { w.fill(x, y - 1, y + 3, z, AIR); w.set(x, y - 2, z, m("opal_rock")); } if (Math.hypot(a, b) < 4) w.fill(x, y + 9, y + 15, z, AIR); } return true; }
                case 5 -> { double du = Math.max(0, 1 - r / 24); if (du == 0) return false; int H = (int) (du * du * 14); w.fill(x, y - 1, y + H, z, v(Blocks.RED_SANDSTONE)); w.set(x, y + H, z, v(Blocks.RED_SANDSTONE)); int p = a + 4, q = b - 2, tilt = p / 2; if (p >= 0 && p < 9 && q >= 0 && q < 9) { boolean e = p == 0 || p == 8 || q == 0 || q == 8; w.fill(x, y + 4 + tilt, y + 10 + tilt, z, e && k < 0.86 ? m("rotten_planks") : AIR); w.set(x, y + 3 + tilt, z, m("rotten_planks")); w.set(x, y + 10 + tilt, z, k < 0.8 ? m("rotten_planks") : AIR); if (q == 8 && p == 4) w.fill(x, y + 4 + tilt, y + 5 + tilt, z, AIR); } return true; }
                case 6 -> { int p = a, h = Math.abs(p); if (Math.abs(b - p / 4) < 2 && h < 9) { int ar = round(p, 6.5, 6); w.fill(x, y - 2, y + 15 - h / 2 - 4, z, v(Blocks.QUARTZ_BRICKS)); if (h < 6) w.fill(x, y - 1, y + ar - 4, z, AIR); return true; } return r < 10; }
                case 7 -> { if (Math.abs(b) < 3 && a > -16 && a < 16) { w.fill(x, y - 1, y + 3 + (fm(a, 8) < 4 ? 1 : 0), z, fm(a, 4) == 0 && b == 2 ? m("totem_wood") : fm(a, 8) < 4 ? m("totem_wood") : v(Blocks.DARK_OAK_LOG)); return true; } return false; }
                default -> { int p = a + 7, q = b + 7; if (p < 0 || q < 0 || p > 13 || q > 13) return k < 0.03 && r < 20; boolean e = p == 0 || q == 0 || p == 13 || q == 13; int H = 78 - (int) (n(seed, x, z, 4, 7353) * 8); w.fill(x, y - 2, y + H, z, e ? (fm(p + q, 4) == 0 ? BRICK : v(Blocks.POLISHED_GRANITE)) : AIR); w.set(x, y - 1, z, BRICK); if (e) { int o = p == 0 || p == 13 ? q : p; if (q == 13 && (p == 6 || p == 7)) w.fill(x, y, y + 3, z, AIR); for (int yy = 60; yy < 73; yy++) { double c = Math.hypot(o - 6.5, yy - 66); if (c < 5.6) w.set(x, y + yy, z, c > 4.6 ? BLACK : c < 1 ? BLACK : Math.abs(o - 6.5) < 1 && yy > 66 ? BLACK : m("clock_dial")); } if (k < 0.12) w.fill(x, y + 4, y + 50, z, leaf(Blocks.JUNGLE_LEAVES)); } if (p == 1 && q == 6) w.fill(x, y, y + 56, z, ladder(EAST)); if (!e && fm(p, 13) > 1 && y > 0) w.set(x, y + 56, z, m("rotten_planks")); return true; }
            }
        }
    }

    /** 真正的失傳媒體：一部灰色影片裡的城市。所有人都從你身體裡穿過去。 */
    static final class L550 extends Kit4 {
        static final int C = 74, W = 18;
        L550() { super("level_550"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, C) * C + 3, F + 2, fd(z, C) * C + 40); }

        @Override public void column(Writer w, int x, int z, long seed) {
            BlockState D = m("film_dark"), M = m("film_mid"), L = m("film_light"), G = m("film_window"); w.fill(x, 1, F, z, D); int a = fm(x, C), b = fm(z, C), i = fd(x, C), j = fd(z, C); double k = u(seed, x, z, 7361), t = u(seed, i, j, 7362);
            if (a < W || b < W) { boolean ra = a >= 4 && a < W - 4, rb = b >= 4 && b < W - 4, road = ra || rb; w.set(x, F, z, D); if (!road) { w.set(x, F + 1, z, L); if ((a == 3 || a == W - 4) && fm(z, 19) == 9 && !rb) { w.fill(x, F + 2, F + 7, z, D); w.set(x, F + 8, z, SEA); } if (k < 0.004) w.set(x, F + 2, z, m("film_person")); } else { if (ra && !rb && a == 9 && fm(z, 6) < 3 || rb && !ra && b == 9 && fm(x, 6) < 3) w.set(x, F, z, L); if (a < W && b < W && (fm(a, 3) == 0 && (b == 3 || b == 14))) w.set(x, F, z, L); if (a == 6 && b == 44 && t < 0.4) { w.fill(x, F - 6, F, z, AIR); w.set(x, F - 3, z, m("film_manhole")); w.set(x, F - 4, z, m("film_manhole")); } if (ra && !rb) { int ca = a - 5, cb = fm(z, 40) - 12; if (ca >= 0 && ca < 3 && cb >= 0 && cb < 6 && u(seed, i, fd(z, 40), 7363) < 0.45) { w.set(x, F + 1, z, (cb == 1 || cb == 4) && ca != 1 ? D : L); w.set(x, F + 2, z, cb > 0 && cb < 5 ? G : AIR); w.set(x, F + 3, z, cb > 0 && cb < 5 ? half(Blocks.SMOOTH_STONE_SLAB, false) : AIR); } } if (k < 0.0015) w.set(x, F + 1, z, m("film_person")); } return; }
            int p = a - W, q = b - W, S0 = C - W; w.set(x, F + 1, z, L);
            if (t < 0.22) { w.set(x, F + 1, z, M); if (Math.abs(p - q) < 2 || Math.abs(p + q - 55) < 2) { w.set(x, F + 1, z, L); if (k < 0.02) w.set(x, F + 2, z, m("film_person")); return; } Outdoor2.tree(w, x, z, F + 1, 10, 9, 0.7, Blocks.DEAD_BRAIN_CORAL_BLOCK, m("film_tree"), seed, 7364, (s, u) -> fm(s, C) > W + 3 && fm(u, C) > W + 3 && Math.abs(fm(s, C) - fm(u, C)) > 5 ? F + 1 : -60); if (k < 0.004) w.set(x, F + 2, z, seat("seat_black", S)); return; }
            if (t < 0.34) { int d = Math.max(Math.abs(p - 28), Math.abs(q - 28)); if (d > 24) return; int H = d > 17 ? 24 : d > 13 ? 78 : d > 9 ? 92 : 92 + (10 - d) * 2; boolean e = d == 24 || d == 17 || d == 13; if (d <= 9) { w.fill(x, F + 1, F + 92, z, M); w.fill(x, F + 93, F + H, z, d == 9 ? L : M); return; } w.fill(x, F + 1, F + H, z, M); if (e) for (int y = F + 3; y < F + H - 2; y++) if (fm(y - F, 5) < 3 && fm(p + q, 3) != 0) w.set(x, y, z, H == 78 && y > F + 62 ? (fm(p + q, 6) < 4 ? D : L) : G); w.set(x, F + H, z, L); if (d == 24 && q == 52 && Math.abs(p - 28) < 3) w.fill(x, F + 2, F + 6, z, D); return; }      // 照片裡那棟尖頂大樓
            int bx = p < 28 ? 0 : 1, bz = q < 28 ? 0 : 1; int c = fm(p, 28), d = fm(q, 28); double r = u(seed, i * 2 + bx, j * 2 + bz, 7365); if (c > 25 || d > 25) return; int H = 12 + (int) (r * r * 52); boolean e = c == 0 || d == 0 || c == 25 || d == 25; BlockState wall = r < 0.33 ? L : r < 0.7 ? M : D; if (!e) { w.fill(x, F + 2, F + H, z, H < 26 ? AIR : D); w.set(x, F + H, z, D); if (H < 26) { for (int y = F + 7; y < F + H - 2; y += 6) w.set(x, y, z, M); if (k < 0.02) w.set(x, F + 2, z, m("film_person")); if (c == 12 && d == 1) w.fill(x, F + 2, F + 4, z, m("media_missing")); if (c == 3 && d == 3 && r > 0.4) w.chest(x, F + 2, z, S, h(seed, x, z, 7366)); if (fm(c, 9) == 4 && fm(d, 9) == 4) w.set(x, F + 6, z, glow(8)); } return; }
            w.fill(x, F + 2, F + H + 1, z, wall); int o = c == 0 || c == 25 ? d : c; for (int y = F + 8; y < F + H - 1; y++) if (fm(y - F, 6) < 4 && fm(y - F, 6) > 0 && fm(o, 4) != 0) w.set(x, y, z, G); if (d == 25 && Math.abs(c - 12) < 2 || d == 0 && Math.abs(c - 12) < 2) w.fill(x, F + 2, F + 4, z, AIR); else if (fm(o, 7) > 1) w.fill(x, F + 3, F + 5, z, D);
        }
    }

    /** 鐘鑀金械：有意識的死亡陷阱工廠。流血的那一刻，它就醒了。 */
    static final class L554 extends Kit4 {
        static final int X = 34, Z = 42;
        L554() { super("level_554"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, X) * X + 3, F + 1, fd(z, Z) * Z + 3); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, X), j = fd(z, Z), a = fm(x, X), b = fm(z, Z); double k = u(seed, i, j, 7371), n = u(seed, x, z, 7372); BlockState st = m("oily_steel"), bl = m("blood_steel"); w.fill(x, 1, F + 44, z, st);
            boolean ha = a < 7, hb = b < 7; if (ha || hb) {
                int t = ha ? a : b, o = ha ? b : a; boolean side = ha && hb ? false : t == 0 || t == 6; w.set(x, F, z, n < 0.2 ? bl : m("metal_grating")); if (side) { w.fill(x, F + 1, F + 9, z, n < 0.15 ? bl : fm(o, 6) == 3 ? m("gear_plate") : m("industrial_panel")); if (fm(o, 10) == 8) w.set(x, F + 4, z, m("red_bulb")); if (ha && t == 6 && Math.abs(b - 24) < 3) w.fill(x, F + 1, F + 5, z, AIR); if (hb && t == 6 && Math.abs(a - 20) < 3) w.fill(x, F + 1, F + 5, z, AIR); return; } w.fill(x, F + 1, F + 9, z, AIR); if (fm(o, 9) == 4 && (t == 1 || t == 5)) w.fill(x, F + 8, F + 9, z, m("rusty_pipes"));
                if (t == 3 && fm(o, 14) == 7) w.set(x, F + 9, z, k < 0.25 ? m("dead_light") : k < 0.6 ? BULB : m("red_bulb")); if (fm(o, 14) == 10 && t > 1 && t < 5 && k < 0.5) { w.set(x, F, z, m("sewer_grate")); w.set(x, F + 1, z, m("spike_floor")); if (t == 4) w.set(x, F + 1, z, AIR); } if (fm(o, 17) == 12 && (t == 1 || t == 5) && k > 0.4) w.fill(x, F + 1, F + 3, z, m("saw_blade")); return;
            }
            int p = a - 7, q = b - 7, sx = X - 7, sz = Z - 7; boolean e = p == 0 || q == 0 || p == sx - 1 || q == sz - 1; int H = k < 0.4 ? 38 : 16, D = k < 0.4 ? 22 : 0; if (e) { w.fill(x, F - D, F + H, z, n < 0.2 ? bl : m("industrial_panel")); if (p == 0 && Math.abs(b - 24) < 3 || q == 0 && Math.abs(a - 20) < 3) w.fill(x, F + 1, F + 5, z, AIR); if (p == sx - 1 && q == 17 && k > 0.93) exit(w, x, F + 1, z, "metal"); return; }
            w.fill(x, F - D + 1, F + H, z, AIR); w.set(x, F - D, z, n < 0.3 ? bl : m("metal_grating"));
            if (k < 0.4) {      // 大豎井：齒輪、鎖鏈、橋
                w.set(x, F - D + 1, z, n < 0.8 ? m("spike_floor") : AIR); if (Math.abs(p - 13) < 2 || Math.abs(q - 17) < 2) { w.set(x, F, z, m("metal_grating")); if (n < 0.04) w.set(x, F, z, bl); } if (p == 1 && q == 1) w.fill(x, F - D + 1, F + 1, z, ladder(EAST)); if (p == 1 && q < 16) w.set(x, F, z, m("metal_grating")); if (p == 1 && q == 1) w.set(x, F, z, ladder(EAST));
                if (p == 5 || p == 21) for (int y = -20; y < 36; y++) { int sg = p == 5 ? 1 : 3; if (gear(q - 17, y - 8 - sg * 3, 15 - sg * 2, 12 + sg) && !(y > -1 && y < 6 && Math.abs(q - 17) < 2)) w.set(x, F + y, z, m("gear_plate")); } if (fm(p, 9) == 4 && fm(q, 11) == 5 && Math.abs(q - 17) > 2) { w.fill(x, F + 12, F + H, z, CHAIN); w.set(x, F + 11, z, n < 0.5 ? v(Blocks.IRON_BLOCK) : m("saw_blade")); } if (p == 13 && fm(q, 10) == 7) { w.set(x, F + H, z, m("red_bulb")); w.fill(x, F + 13, F + H - 1, z, CHAIN); w.set(x, F + 12, z, m("red_bulb")); }
            } else if (k < 0.7) {      // 活塞壓床
                int c = fm(p, 8), d = fm(q, 9); if (c > 1 && c < 6 && d > 1 && d < 7) { boolean core = c > 2 && c < 5 && d > 2 && d < 6; w.fill(x, F + 9, F + H, z, core ? m("rusty_pipes") : m("oily_steel")); w.fill(x, F + 7, F + 8, z, v(Blocks.IRON_BLOCK)); w.set(x, F, z, m("hazard_stripe")); w.set(x, F + 1, z, core && n < 0.7 ? half(Blocks.NETHER_BRICK_SLAB, false) : AIR); } else if (c == 0 && d == 0) w.fill(x, F + 1, F + H, z, m("rusty_pipes")); if (c == 7 && d == 8) w.set(x, F + 6, z, k < 0.55 ? m("dim_bulb") : AIR); if (p == 2 && q == 2 && k > 0.66) w.chest(x, F + 1, z, S, h(seed, x, z, 7373));
            } else { int c = fm(p, 6); if (c == 2 && q > 4 && q < 31 && fm(q, 8) != 0) { w.set(x, F + 1, z, m("deck_plate")); if (n < 0.12) w.set(x, F + 2, z, m("saw_blade")); } if (c == 2 && fm(q, 8) == 0) { w.fill(x, F + 1, F + 5, z, m("oily_steel")); } if (c == 5 && fm(q, 12) == 6) w.fill(x, F + 7, F + H, z, CHAIN); if (n > 0.985) w.set(x, F + 1, z, m("scattered_paper")); if (fm(p, 12) == 1 && fm(q, 12) == 5) { w.set(x, F + 8, z, k > 0.85 ? m("red_bulb") : BULB); w.fill(x, F + 9, F + H, z, CHAIN); } }
        }
    }

    /** 失落之城：星星全死掉以後的大地。偶爾有一顆掉下來。 */
    static final class L555 extends Kit4 {
        static final int C = 130;
        L555() { super("level_555"); }
        static int g(long s, int x, int z) { double y = F + 26 + nn(s, x, z, 120, 7381) * 26; int i = fd(x, C), j = fd(z, C); double d = Math.hypot(fm(x, C) - 65, fm(z, C) - 65); if (u(s, i, j, 7382) < 0.45) { double R = 16 + u(s, i, j, 7383) * 20; if (d < R) y -= Math.cos(d / R * 1.57) * R * 0.5; else if (d < R + 7) y += (R + 7 - d) * 0.5; } return (int) y; }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, C) * C, g(seed, fd(x, C) * C, z) + 1, z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int g = g(seed, x, z), i = fd(x, C), j = fd(z, C), a = fm(x, C) - 65, b = fm(z, C) - 65; double k = u(seed, x, z, 7384), d = Math.hypot(a, b), t = u(seed, i, j, 7382); terr(w, x, z, g, m("dead_earth"), v(Blocks.DEEPSLATE));
            if (t < 0.45) { double R = 16 + u(seed, i, j, 7383) * 20; if (d < 3.2) { int u = (int) Math.sqrt(10.5 - d * d); w.fill(x, g - 1, g + 2 + u, z, m("dead_star")); return; } if (d < R) { if (k < 0.05) w.set(x, g + 1, z, m("dead_star_dust")); if (k > 0.95) w.set(x, g, z, v(Blocks.MAGMA_BLOCK)); } return; }
            if (t > 0.86) {      // Ixtal：盤在黑暗裡的大蛇
                double an = Math.atan2(b, a), len = (an + Math.PI) / (2 * Math.PI); for (int l = 0; l < 3; l++) { double R = 30 - l * 8 - len * 8, dd = Math.abs(d - R); double th = 3.6 - l * 0.3; if (dd < th) { int u = (int) Math.sqrt(th * th - dd * dd); w.fill(x, g - 1, g + 1 + u + l, z, m("snake_scale")); return; } } if (Math.abs(a) < 4 && b > -6 && b < 7) { int H = b > 3 ? 4 : 7; w.fill(x, g + 1, g + H, z, m("snake_scale")); if (Math.abs(a) == 3 && b == 4) w.set(x, g + 4, z, m("lake_eye")); return; }
            }
            Outdoor2.Ground gg = (s, u) -> u(seed, fd(s, C), fd(u, C), 7382) < 0.45 && Math.hypot(fm(s, C) - 65, fm(u, C) - 65) < 48 ? -60 : u(seed, fd(s, C), fd(u, C), 7382) > 0.86 && Math.hypot(fm(s, C) - 65, fm(u, C) - 65) < 40 ? -60 : g(seed, s, u); if (Outdoor2.tree(w, x, z, g, 15, 18, 0.55, Blocks.DARK_OAK_LOG, leaf(Blocks.DARK_OAK_LEAVES), seed, 7385, gg)) return;
            double c = nn(seed, x, z, 60, 7386); if (c > 0.66) { int p = fm(x, 26), q = fm(z, 22); double r = u(seed, fd(x, 26), fd(z, 22), 7387); if (r < 0.6 && p < 14 && q < 12) { boolean e = p == 0 || q == 0 || p == 13 || q == 11; int H = 3 + (int) (r * 14) + (int) (n(seed, x, z, 4, 7388) * 5); if (e) w.fill(x, g + 1, F + 40 + H, z, k < 0.12 ? AIR : k < 0.5 ? v(Blocks.CRACKED_DEEPSLATE_BRICKS) : v(Blocks.DEEPSLATE_BRICKS)); else if (k < 0.2) w.set(x, g + 1, z, v(Blocks.DEEPSLATE_BRICK_SLAB)); if (e && k > 0.8) w.set(x, F + 41 + H, z, leaf(Blocks.DARK_OAK_LEAVES)); return; } }      // 被忘掉的城
            if (k < 0.1) w.set(x, g + 1, z, m("black_vine")); else if (k < 0.13) w.set(x, g + 1, z, leaf(Blocks.DARK_OAK_LEAVES)); else if (k > 0.9996) w.set(x, g + 1, z, m("lost_corpse"));
        }
    }

    /** 雪景球：五百公尺寬、完全平坦的雪地，霧裡只看得到十幾格。邊緣是反光的玻璃。 */
    static final class L557 extends Kit4 {
        static final int P = 560, R = 250, Y = F + 4;
        L557() { super("level_557"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 280, Y + 2, fd(z, P) * P + 296); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 280, b = fm(z, P) - 280; double r = Math.hypot(a, b), k = u(seed, x, z, 7391); BlockState gl = m("globe_glass"); if (r > R + 2) { w.fill(x, 1, Y, z, STONE); return; } w.fill(x, 1, Y - 1, z, DIRT); w.set(x, Y, z, v(Blocks.SNOW_BLOCK));
            double dome = Math.sqrt(Math.max(0, (R + 2.0) * (R + 2) - r * r)) * 0.62; int top = (int) Math.min(200, dome); if (r > R - 1) { w.fill(x, Y + 1, Y + 60, z, gl); return; } if (r > R - 22) w.fill(x, Y + Math.max(6, top - 3), Y + Math.max(8, top), z, gl); w.set(x, Y + 1, z, v(Blocks.SNOW).setValue(net.minecraft.world.level.block.SnowLayerBlock.LAYERS, 1 + (int) (nn(seed, x, z, 34, 7392) * 3.9)));
            // 田界石牆
            int fx = fm(a + (int) (Math.sin(b / 40.0) * 6), 62), fz = fm(b + (int) (Math.sin(a / 33.0) * 5), 54); if ((fx == 0 || fz == 0) && k < 0.93) { int o = fx == 0 ? fm(b, 54) : fm(a, 62); if (o < 24 || o > 29) { w.fill(x, Y + 1, Y + 2, z, k < 0.4 ? v(Blocks.MOSSY_COBBLESTONE) : COBBLE); w.set(x, Y + 3, z, v(Blocks.SNOW)); return; } }
            int i = fd(a + (int) (Math.sin(b / 40.0) * 6), 62), j = fd(b + (int) (Math.sin(a / 33.0) * 5), 54); double t = u(seed, i, j, 7393); int p = fx - 31, q = fz - 27;
            if (t < 0.12) { if (Math.abs(p) < 8 && Math.abs(q) < 6) { boolean e = Math.abs(p) == 7 || Math.abs(q) == 5; w.fill(x, Y + 1, Y + 5, z, e ? m("concrete_floor") : AIR); w.set(x, Y + 6, z, m("concrete_floor")); w.set(x, Y + 7, z, v(Blocks.SNOW)); w.set(x, Y, z, m("concrete_floor")); if (e && Math.abs(q) == 5 && Math.abs(Math.abs(p) - 4) < 2) w.set(x, Y + 3, z, AIR); if (p == 7 && Math.abs(q) < 1) w.fill(x, Y + 1, Y + 2, z, AIR); if (!e && p == -5 && q == -3) w.chest(x, Y + 1, z, S, h(seed, x, z, 7394)); if (!e && p == 0 && q == 0) w.set(x, Y + 5, z, m("dim_bulb")); return; } }      // 碉堡
            else if (t < 0.24) { if (cottage(w, x, z, p + 7, q + 6, 14, 12, Y, 4, COBBLE, PLANK, v(Blocks.SNOW_BLOCK), PANE)) { if (p == 0 && q == 0) w.set(x, Y + 1, z, m("table_wood")); if (p == -5 && q == -4) w.set(x, Y + 1, z, v(Blocks.CAMPFIRE).setValue(net.minecraft.world.level.block.CampfireBlock.LIT, false)); if (p == 4 && q == -4) w.set(x, Y + 1, z, bed(Blocks.WHITE_BED, N, true)); if (p == 4 && q == -3) w.set(x, Y + 1, z, bed(Blocks.WHITE_BED, N, false)); if (p == 1 && q == 0) w.set(x, Y + 1, z, seat("seat_wood", WEST)); return; } if (Math.abs(p) < 9 && Math.abs(q) < 8) return; }      // 小屋
            else if (t < 0.32) { double d = Math.hypot(p, q); if (d < 3) { w.fill(x, Y + 1, Y + 2, z, d > 1.6 ? COBBLE : AIR); if (d < 1.6) w.fill(x, Y - 6, Y - 1, z, AIR); if (d < 1.6) w.set(x, Y, z, AIR); if (d < 1.6) w.set(x, Y - 7, z, v(Blocks.ICE)); return; } }      // 水井
            double orch = t > 0.55 ? 1 : 0; int ox = fm(a, 7), oz = fm(b, 7); if (orch > 0 && Math.abs(p) < 26 && Math.abs(q) < 22) { Outdoor2.tree(w, x, z, Y, 8, 6, 0.85, Blocks.SPRUCE_LOG, AIR, seed, 7395, (s, u) -> Y); int cx = fd(x, 8), cz = fd(z, 8), tx = cx * 8 + 1 + ri(seed, cx, cz, 7396, 6), tz = cz * 8 + 1 + ri(seed, cx, cz, 7397, 6); int d = Math.abs(x - tx) + Math.abs(z - tz); if (u(seed, cx, cz, 7395) <= 0.85 && d > 0 && d < 4 && (x == tx || z == tz || k < 0.35)) { w.set(x, Y + 4 + d, z, v(Blocks.SPRUCE_FENCE)); if (d == 2) w.set(x, Y + 5, z, v(Blocks.SPRUCE_FENCE)); if (d < 3) w.set(x, Y + 7, z, v(Blocks.SPRUCE_FENCE)); } }
        }
    }

    /** 愚者之天堂：岩石頂上是療養中心的水池；從邊緣跳下去，底下是永遠在下雨的藍色村莊。 */
    static final class L559 extends Kit4 {
        static final int P = 640, R = 88, Y = F + 6, UP = Y + 108;
        L559() { super("level_559"); }
        static double rr(long s, int a, int b, int i, int j) { double an = Math.atan2(b, a); return Math.hypot(a, b) + Math.sin(an * 5 + i) * 6 + Math.sin(an * 11 + j) * 3; }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 320, UP + 1, fd(z, P) * P + 320 + 50); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 320, b = fm(z, P) - 320, i = fd(x, P), j = fd(z, P); double r = rr(seed, a, b, i, j), k = u(seed, x, z, 7401);
            if (r > 96 && r < 200 && nn(seed, x, z, 34, 7402) > 0.66) w.set(x, Y + 72, z, m("fog_wall"));      // 第二層雲
            if (r < R) { int in = (int) (nn(seed, x, z, 9, 7403) * 5); w.fill(x, 1, UP - 1, z, v(Blocks.BLACKSTONE)); if (r > R - 5) for (int y = Y; y < UP - 2; y += 6) if (nn(seed, x + y, z - y, 7, 7404) > 0.55) w.fill(x, y, y + 3, z, r > R - 2 ? AIR : v(Blocks.DEEPSLATE)); w.set(x, UP, z, m("ash_grass")); top(w, x, z, a, b, r, k, seed); if (r > R - 1.5 && fm((int) (Math.atan2(b, a) * 30), 12) == 0) for (int y = Y + 10; y < Y + 14; y++) w.set(x, y, z, m("rusty_pipes")); return; }
            // 村莊
            boolean far = r > 250; int g = Y; w.fill(x, 1, g - 1, z, v(Blocks.DEEPSLATE)); w.set(x, g, z, k < 0.3 ? v(Blocks.CYAN_TERRACOTTA) : m("ash_grass")); double an = Math.atan2(b, a) / (2 * Math.PI) + 0.5; int ring = (int) ((r - 104) / 34); double inR = r - 104 - ring * 34; if (far) { if (r > 262) { w.fill(x, g + 1, g + 3 + (int) Math.min(70, (r - 262) * 1.4), z, v(Blocks.DEEPSLATE)); } return; }
            if (r < 104) { if (r < 92 && k < 0.5) { w.set(x, g + 1, z, m("hate_puddle")); } else if (k < 0.04) w.set(x, g + 1, z, m("grey_blades")); return; }
            boolean spoke = Math.min(Math.abs(a), Math.abs(b)) < 4; if (inR < 9 || spoke) { w.set(x, g, z, k < 0.4 ? v(Blocks.COBBLED_DEEPSLATE) : v(Blocks.POLISHED_DEEPSLATE)); if (k < 0.05) w.set(x, g + 1, z, m("hate_puddle")); if (!spoke && inR < 1 && fm((int) (an * 2 * Math.PI * r), 26) == 0) { w.fill(x, g + 1, g + 4, z, v(Blocks.DARK_OAK_FENCE)); w.set(x, g + 5, z, v(Blocks.SOUL_LANTERN)); } return; }
            // 屋子：照格子擺，窄長、階梯山牆
            int hx = fm(x, 13), hz = fm(z, 19), cx = fd(x, 13), cz = fd(z, 19); int ha = cx * 13 + 6 - (i * P + 320), hb = cz * 19 + 9 - (j * P + 320); double hr = rr(seed, ha, hb, i, j); int hring = (int) ((hr - 104) / 34); double hin = hr - 104 - hring * 34; double t = u(seed, cx, cz, 7405); boolean ok = hr > 112 && hr < 240 && hin > 15 && hin < 29 && Math.min(Math.abs(ha), Math.abs(hb)) > 13 && t < 0.9;
            if (ok && hx < 11 && hz < 15) { int H = 8 + (int) (t * 7), pk = H + 6 - Math.abs(hx - 5); boolean e = hx == 0 || hx == 10 || hz == 0 || hz == 14, face = hz == 0 || hz == 14; BlockState wl = t < 0.3 ? m("dutch_brick") : t < 0.6 ? v(Blocks.CYAN_TERRACOTTA) : v(Blocks.LIGHT_BLUE_TERRACOTTA); w.set(x, g, z, m("stone_wood")); if (face) { w.fill(x, g + 1, g + pk + (fm(hx, 2) == 0 ? 1 : 0), z, wl); if (hx == 5) { w.fill(x, g + 1, g + 2, z, m("stone_wood")); } else if (fm(hx, 3) == 2 && hx > 1 && hx < 9) for (int y = g + 2; y < g + H; y += 4) w.fill(x, y, y + 1, z, m("prisoner_window")); } else { w.fill(x, g + 1, g + H, z, e ? wl : AIR); w.set(x, g + pk, z, v(Blocks.DEEPSLATE_TILES)); if (e && fm(hz, 4) == 2) w.fill(x, g + 3, g + 4, z, m("prisoner_window")); if (!e) { w.set(x, g + H, z, m("stone_wood")); if (hx == 5 && hz == 7) w.set(x, g + H - 1, z, v(Blocks.SOUL_LANTERN).setValue(net.minecraft.world.level.block.LanternBlock.HANGING, true)); if (k < 0.02) w.set(x, g + 1, z, m("mourner")); } } return; }
            int cc = cx * 7 + cz; if (Math.abs(a - 150) < 7 && Math.abs(b - 26) < 7) { int H = 30; boolean e = Math.abs(a - 150) == 6 || Math.abs(b - 26) == 6; int d = Math.max(Math.abs(a - 150), Math.abs(b - 26)); w.fill(x, g + 1, g + H, z, e ? m("dutch_brick") : AIR); w.fill(x, g + H + 1, g + H + 1 + (6 - d) * 3, z, v(Blocks.DEEPSLATE_TILES)); if (e && fm(a + b, 4) == 2) w.fill(x, g + 22, g + 26, z, m("prisoner_window")); return; }      // 教堂鐘樓
            Outdoor2.tree(w, x, z, g, 11, 8, 0.5, Blocks.DEEPSLATE, AIR, seed, 7406, (s, u) -> { double q = rr(seed, fm(s, P) - 320, fm(u, P) - 320, i, j) - 104; return q > 0 && q < 140 && fm((int) q, 34) > 11 && !(fm(s, 13) < 12 && fm(u, 19) < 16) ? Y : -60; }); if (k < 0.12) w.set(x, g + 1, z, m("grey_blades")); else if (k < 0.15) w.set(x, g + 1, z, m("hate_puddle"));
        }

        /** 岩石頂：穹頂大浴場和一座小溫室池。 */
        private void top(Writer w, int x, int z, int a, int b, double r, double k, long seed) {
            BlockState tile = m("spa_tile"), white = v(Blocks.LIGHT_BLUE_CONCRETE); int p = Math.abs(a), q = Math.abs(b + 6); if (p <= 30 && q <= 44) {
                int H = 22, top = UP + H + round(a, 30, 0) / 2; boolean e = p == 30 || q == 44; w.fill(x, UP + 1, top, z, AIR); w.set(x, top + 1, z, fm(b, 9) < 2 ? white : v(Blocks.LIGHT_BLUE_STAINED_GLASS)); w.set(x, UP, z, tile); if (e) { w.fill(x, UP + 1, top, z, white); int o = p == 30 ? b : a; if (fm(o, 9) > 2 && fm(o, 9) < 7) w.fill(x, UP + 6, UP + 15, z, v(Blocks.LIGHT_BLUE_STAINED_GLASS)); if (b > 0 && p < 3) w.fill(x, UP + 1, UP + 6, z, AIR); return; }
                if (p == 21 && fm(b, 9) == 0) { w.fill(x, UP + 1, UP + 13, z, white); } if (p >= 20 && p <= 22) w.set(x, UP + 14, z, white); if (p > 22) w.set(x, UP + 15, z, white); if (p == 21 && fm(b, 9) != 0) w.set(x, UP + 15, z, IRON); if (p == 25 && fm(b, 9) == 4) w.set(x, UP + 14, z, SEA); if (p < 15 && q < 36) { int dep = p < 13 && q < 34 ? 4 : 1; w.fill(x, UP - dep, UP - 1, z, WATER); w.set(x, UP - dep - 1, z, fm(a, 6) == 0 && fm(b, 9) == 0 ? SEA : tile); w.set(x, UP, z, AIR); } else if (p == 17 && fm(b, 6) == 0) w.set(x, UP + 1, z, seat("deck_chair", a > 0 ? WEST : EAST)); if (fm(a, 12) == 0 && fm(b, 12) == 0) w.set(x, UP + 10, z, glow(12)); return;
            }
            if (b > 46) { if (k < 0.1 && p > 2) w.set(x, UP + 1, z, m("grey_blades")); if (p < 3) w.set(x, UP, z, tile); if (p == 5 && fm(b, 9) == 0) { w.fill(x, UP + 1, UP + 3, z, v(Blocks.DARK_OAK_FENCE)); w.set(x, UP + 4, z, v(Blocks.SOUL_LANTERN)); } } else if (k < 0.15) w.set(x, UP + 1, z, m("grey_blades")); if (r > R - 3 && r < R - 2 && p > 5) w.set(x, UP + 1, z, IRON);
        }
    }

    private FiveHundreds2() {}
}
