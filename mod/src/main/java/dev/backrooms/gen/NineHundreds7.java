package dev.backrooms.gen;

import static dev.backrooms.gen.G.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import static dev.backrooms.gen.NineHundreds2.who;

/** Level 990–999。 */
final class NineHundreds7 {
    /** 芊蔚之都：被植物吃掉的巨大城市，霧裡看不到樓頂；路面底下是下水道。 */
    static final class L990 extends Kit4 {
        static final int B = 72, R = 18, G0 = F + 22;
        L990() { super("level_990"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, B) * B + 44, G0 + 1, fd(z, B) * B + 9); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, B), j = fd(z, B), a = fm(x, B), b = fm(z, B); double k = u(seed, x, z, 10060), n = nn(seed, x, z, 24, 10061); w.set(x, 0, z, BEDROCK); w.fill(x, 1, G0 - 1, z, STONE); boolean road = a < R || b < R; w.set(x, G0, z, !road ? v(Blocks.SMOOTH_STONE) : n > 0.6 ? GRASS : k < 0.3 ? v(Blocks.MOSS_BLOCK) : m("wet_asphalt"));
            // 下水道：跟著馬路走，6 格寬，中間是水；每個街口有人孔
            int l = Math.abs((b < R ? b : a) - 9), Y = F; boolean sx = Math.abs(b - 9) < 5, sz = Math.abs(a - 9) < 5; if (sx || sz) { int d = Math.min(sx ? Math.abs(b - 9) : 9, sz ? Math.abs(a - 9) : 9); w.fill(x, Y - 3, Y + 9, z, d == 4 ? m("sewer_slime") : BRICK); if (d < 4) { w.fill(x, Y + 1, Y + round(d, 4, 3), z, AIR); if (d < 2) { w.set(x, Y, z, WATER); w.set(x, Y - 1, z, WATER); w.set(x, Y - 2, z, m("sewer_slime")); } else w.set(x, Y, z, k < 0.8 ? m("sewer_slime") : v(Blocks.MOSSY_STONE_BRICKS)); if (d == 3 && fm(sx ? a : b, 9) == 4) w.set(x, Y + 3, z, m("dim_bulb")); if (d == 2 && k < 0.1) w.set(x, Y + 1, z, k < 0.05 ? v(Blocks.BROWN_MUSHROOM) : v(Blocks.FERN)); } if (Math.abs(a - 44) < 2 && b > 10 && b < 14) { w.fill(x, Y + 1, G0, z, AIR); if (a == 44 && b == 12) w.fill(x, Y + 1, G0, z, ladder(N)); if (b == 13) w.fill(x, Y + 1, G0 - 1, z, BRICK); if (a != 44 || b == 11) { if (b == 11 && a == 44) { w.set(x, Y, z, m("sewer_slime")); } else w.fill(x, Y + 5, G0, z, b == 13 ? m("wet_asphalt") : BRICK); } if (b == 13) w.set(x, G0, z, m("wet_asphalt")); } }
            if (road) { boolean cross = a < R && b < R; int o = b < R ? a : b; if (l > 6 && !cross) { if (n <= 0.6) w.set(x, G0, z, m("sidewalk")); if (l == 7 && fm(o, 24) == 20) { w.fill(x, G0 + 1, G0 + 9, z, v(Blocks.OXIDIZED_CUT_COPPER)); w.fill(x, G0 + 4, G0 + 8, z, v(Blocks.OXIDIZED_CUT_COPPER)); } if (l == 8 && fm(o, 24) == 22) w.fill(x, G0 + 1, G0 + 2, z, m("neon_cabinet")); } else if (!cross && u(seed, fd(o, 12), i * 3 + j * 7 + (b < R ? 1 : 0), 10062) < 0.3 && a < R) car(w, x, G0 + 1, z, a - 4, fm(b, 12) - 3, dye(seed, fd(o, 12), i * 3 + j, 10063, Blocks.MOSS_BLOCK, Blocks.CYAN_TERRACOTTA, Blocks.GREEN_TERRACOTTA), false, true, seed); if (k > 0.75 && n > 0.45 && !(a == 44 && b > 9 && b < 14)) w.set(x, G0 + 1, z, k > 0.95 ? v(Blocks.AZALEA) : v(Blocks.FERN)); vines(w, x, z, k, seed); return; }
            int p = a - R, q = b - R, S0 = B - R; boolean clean = u(seed, i, j, 10064) < 0.09; int hh = clean ? 30 : 34 + ri(seed, i, j, 10065, 120), fh = 6; boolean set = hh > 80; boolean e = p == 0 || q == 0 || p == S0 - 1 || q == S0 - 1; int o = p == 0 || p == S0 - 1 ? q : p, floors = Math.min(33, hh / fh); double rot = nn(seed, x, z, 14, 10066);
            for (int f = 0; f < floors; f++) { int y = G0 + f * fh; int ins = set && f > floors * 2 / 3 ? 9 : set && f > floors / 3 ? 4 : 0; int m2 = Math.min(Math.min(p, q), Math.min(S0 - 1 - p, S0 - 1 - q)); if (m2 < ins) { if (m2 >= (f > floors * 2 / 3 ? 4 : 0) && (f == floors * 2 / 3 + 1 || f == floors / 3 + 1)) { w.set(x, y, z, v(Blocks.MOSS_BLOCK)); if (k > 0.7) w.set(x, y + 1, z, v(Blocks.FERN)); } continue; } boolean ed = m2 == ins; w.set(x, y, z, clean ? QUARTZ : f > 0 && rot > 0.86 && !ed ? AIR : v(Blocks.SMOOTH_STONE)); if (f == floors - 1) { w.set(x, y + fh, z, clean ? QUARTZ : k < 0.6 ? v(Blocks.MOSS_BLOCK) : v(Blocks.SMOOTH_STONE)); if (!clean && k > 0.8) w.set(x, y + fh + 1, z, v(Blocks.FERN)); }
                if (ed) { int ot = m2 == p || m2 == S0 - 1 - p ? q : p; boolean col = fm(ot, 6) == 0; w.fill(x, y + 1, y + fh - 1, z, clean ? QUARTZ : rot > 0.55 ? m("verdant_concrete") : v(Blocks.LIGHT_GRAY_CONCRETE)); if (!col && f > 0) w.fill(x, y + 2, y + 4, z, clean ? v(Blocks.WHITE_STAINED_GLASS) : u(seed, x + f, z, 10067) < 0.3 ? AIR : v(Blocks.GREEN_STAINED_GLASS)); if (f == 0) { if (ot == S0 / 2 + 1 && clean && q == 0) exit(w, x, y + 1, z, "white"); else if (!clean && fm(ot, 12) > 4 && fm(ot, 12) < 9) w.fill(x, y + 1, y + 4, z, AIR); else if (!clean && fm(ot, 12) == 10) w.set(x, y + 3, z, m("unknown_script")); } }
                else if (fm(p, 12) == 6 && fm(q, 12) == 6) w.fill(x, y + 1, y + fh - 1, z, clean ? QUARTZ : m("verdant_concrete")); else if (p == 27 && q == 28) w.fill(x, y + (f == 0 ? 1 : 0), y + fh - 1, z, ladder(S)); else if (p == 27 && q == 27) w.fill(x, y + 1, y + fh - 1, z, m("verdant_concrete")); else if (clean && fm(p, 8) == 2 && fm(q, 8) == 2) w.set(x, y + fh - 1, z, LAMP); else if (!clean && u(seed, x + f, z, 10068) < 0.02) w.set(x, y + 1, z, u(seed, x, z + f, 10069) < 0.1 ? m("neon_cabinet") : v(Blocks.FERN)); if (f == 1 && p == 40 && q == 40 && u(seed, i, j, 10070) < 0.4) w.chest(x, y + 1, z, N, h(seed, x, z, 10071)); }
        }
        private static void vines(Writer w, int x, int z, double k, long seed) { double n = nn(seed, x, z, 40, 10072); if (Math.abs(n - 0.5) < 0.012) { int y = G0 + 26 + (int) (nn(seed, x, z, 30, 10073) * 14); w.fill(x, y, y + 1, z, leaf(Blocks.OAK_LEAVES)); if (k < 0.3) w.fill(x, y - 2 - (int) (k * 20), y - 1, z, leaf(Blocks.OAK_LEAVES)); } }
    }

    /** 天使之證聖殿：秋天的樹林、一座沒有中心的長廊，和躲在樹後面看你的灰色石像。 */
    static final class L991 extends Kit4 {
        static final int P = 520, Q = 24;
        L991() { super("level_991"); }
        static boolean temple(int x, int z) { return fm(x, P) > 250; }
        static int g(long seed, int x, int z) { int a = fm(x, P); double f = a > 250 ? 0 : Math.min(1, Math.min(250 - a, a + 10) / 30.0); return F + (int) ((nn(seed, x, z, 40, 10080) * 13 + nn(seed, x, z, 14, 10081) * 3) * f); }
        @Override public BlockPos spawn(int x, int z, long seed) { int X = fd(x, P) * P + 110, Z = fd(z, 40) * 40 + 20; return at(X, g(seed, X, Z) + 1, Z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P), g = g(seed, x, z); double k = u(seed, x, z, 10082); if (temple(x, z)) { halls(w, x, z, a - 250, k, seed); return; }
            terr(w, x, z, g, k < 0.4 ? v(Blocks.PODZOL) : k < 0.7 ? v(Blocks.COARSE_DIRT) : GRASS, v(Blocks.DIRT));
            // 樹林裡的那條隧道
            int ta = a - 60, tz = fm(z, 260) - 130; if (ta > 0 && ta < 40 && Math.abs(tz) < 9) { double hill = 13 * Math.sin(ta / 40.0 * Math.PI) * Math.sqrt(1 - tz * tz / 81.0) + 1; int y = g(seed, x - ta + 20, z - tz); w.fill(x, y + 1, y + 24, z, AIR); w.fill(x, Math.min(g, y), y + (int) hill, z, k < 0.5 ? v(Blocks.PODZOL) : v(Blocks.MOSS_BLOCK)); int r = round(tz, 3.4, 2); if (r > 0) { w.fill(x, y + 1, y + r, z, AIR); w.set(x, y, z, GRAVEL); if (hill > r + 1) w.set(x, y + r + 1, z, v(Blocks.MOSSY_STONE_BRICKS)); } else if (Math.abs(tz) < 6 && hill > 3) w.fill(x, y + 1, y + 3, z, v(Blocks.MOSSY_STONE_BRICKS)); return; }
            if (a < 5 && fm(z, 90) == 45 && a == 3) { exit(w, x, g + 1, z, "wooden"); return; } if (a == 3 && (fm(z, 90) == 44 || fm(z, 90) == 46)) { w.fill(x, g + 1, g + 3, z, v(Blocks.OAK_LOG)); return; }
            if (Outdoor2.tree(w, x, z, g, 9, 17, 0.68, Blocks.OAK_LOG, m("maple_leaves"), seed, 10083, (s, t) -> temple(s, t) || fm(s, P) < 8 || fm(s, P) > 244 || fm(s, P) > 54 && fm(s, P) < 106 && Math.abs(fm(t, 260) - 130) < 14 ? -60 : g(seed, s, t))) return;
            if (k > 0.62) w.set(x, g + 1, z, m("red_bracken")); else if (k > 0.52) w.set(x, g + 1, z, m("leaf_litter")); else if (k < 0.0022) who(w, x, g + 1, z, "lerelon");
        }

        /** 聖殿：高又窄的長廊，樑上垂著絲；越往裡面，石像越多。 */
        private static void halls(Writer w, int x, int z, int p, double k, long seed) {
            int b = fm(z, 40), c = fm(p, 30), H = 26; w.fill(x, 1, F - 1, z, STONE); w.set(x, 0, z, BEDROCK); boolean ew = Math.abs(b - 20) < 5, ns = Math.abs(c - 15) < 4 && p > 6 && p < 262; w.set(x, F, z, fm(p + z, 2) == 0 ? v(Blocks.STRIPPED_SPRUCE_WOOD) : v(Blocks.SPRUCE_PLANKS)); if (!ew && !ns) { w.fill(x, F + 1, F + H + 4, z, Math.abs(b - 20) == 5 || Math.abs(c - 15) == 4 ? fm(p + z, 9) < 2 ? v(Blocks.STRIPPED_DARK_OAK_WOOD) : v(Blocks.CALCITE) : v(Blocks.CALCITE)); return; } int top = F + (ew ? 12 + gothic(b - 20, 4.9, 6) : 12 + gothic(c - 15, 3.9, 5)); if (ew && ns) top = F + H; w.fill(x, top, F + H + 4, z, k < 0.3 ? m("amnion_silk") : v(Blocks.STRIPPED_DARK_OAK_WOOD));
            if (k < 0.05) w.fill(x, top - 1 - (int) (k * 140), top - 1, z, k < 0.02 ? m("amnion_silk") : v(Blocks.COBWEB)); if (ew && ns && b == 20 && c == 15) { hang(w, x, z, top - 1, 16, HUNG); } double den = 0.002 + p / 270.0 * 0.014; int j = fd(z, 40), i = fd(p, 30); if (p > 236 && p < 244 && fm(j, 5) == 2 && Math.abs(b - 20) < 4) { if (Math.hypot(p - 240, b - 20) < 3.6) w.fill(x, F + 9, top - 1, z, m("amnion_silk")); if (p == 240 && b == 20) { w.fill(x, F + 5, F + 8, z, m("amnion")); } return; }
            if (k > 1 - den) who(w, x, F + 1, z, "lerelon"); else if (ew && (b == 16 || b == 24) && fm(p, 15) == 8) { w.set(x, F + 1, z, v(Blocks.POLISHED_DEEPSLATE)); w.set(x, F + 2, z, LANTERN); } else if (c == 12 && b == 20 && u(seed, i, j, 10084) < 0.12) w.chest(x, F + 1, z, N, h(seed, x, z, 10085));
        }
    }

    /** 冬悅：洞穴、雪林、高原和村莊；再往北是荊棘之地。 */
    static final class L993 extends Kit4 {
        static final int P = 1200;
        L993() { super("level_993"); }
        static double path(int x, int z) { return Math.abs(fm(x, 400) - 200 - Math.sin(z * 0.013) * 26); }
        static int g(long seed, int x, int z) { int b = fm(z, P); double d = path(x, z), n = nn(seed, x, z, 44, 10100), base = b > 980 ? 0 : b > 760 ? (980 - b) / 220.0 * 40 : 40; if (b < 60) base = 40.0 * Math.max(0, b - 20) / 40; double g = F + 10 + base + n * 12 * Math.min(1, d / 30); int va = fm(x, 400) - 200, vb = b - 560; if (Math.abs(va) < 80 && Math.abs(vb) < 74) { double f = Math.min(1, Math.max(0, (Math.max(Math.abs(va), Math.abs(vb)) - 60) / 14.0)); g = F + 50 + (g - F - 50) * f; } return (int) g; }
        @Override public BlockPos spawn(int x, int z, long seed) { int X = fd(x, 400) * 400 + 200, Z = fd(z, P) * P + 1020; return at(X, g(seed, X, Z) + 1, Z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, 400) - 200, b = fm(z, P), g = g(seed, x, z); double k = u(seed, x, z, 10101), d = path(x, z); boolean ice = b < 330;
            // 南端的山壁和洞穴入口
            if (b > 1060) { int hh = (int) (Math.min(1, (b - 1060) / 26.0) * Math.min(1, (P - b) / 30.0) * (66 + nn(seed, x, z, 26, 10102) * 34)); terr(w, x, z, Math.max(g, F + hh), k < 0.7 ? v(Blocks.SNOW_BLOCK) : m("cave_frost"), m("cave_frost")); double c = Math.abs(a - Math.sin(b * 0.07) * 5) + nn(seed, x, z, 8, 10103) * 4; if (c < 10 && b < 1160) { int y = F + 10; w.fill(x, Math.min(y, g) , y, z, m("cave_frost")); w.fill(x, y + 1, y + round(c, 10, 5), z, AIR); if (k < 0.03) w.set(x, y + 1, z, v(Blocks.PACKED_ICE)); if (b > 1150) { if (b == 1158 && a == (int) Math.round(Math.sin(b * 0.07) * 5)) exit(w, x, y + 1, z, "metal"); else if (b >= 1158) w.fill(x, y + 1, y + 16, z, m("cave_frost")); } } return; }
            terr(w, x, z, g, ice && k < 0.25 ? v(Blocks.PACKED_ICE) : d < 3 ? k < 0.6 ? v(Blocks.SNOW_BLOCK) : v(Blocks.COARSE_DIRT) : v(Blocks.SNOW_BLOCK), v(Blocks.DIRT));
            int va = a, vb = b - 560; if (Math.abs(va) < 62 && Math.abs(vb) < 58) { village(w, x, z, va, vb, F + 50, k, seed); return; }
            if (ice) {                                               // 荊棘之地：從雪裡斜插出來的巨刺
                if (b == 326 && a == (int) Math.round(Math.sin(z * 0.013) * 26) + 5) { w.fill(x, g + 1, g + 2, z, IRON); w.set(x, g + 3, z, m("radiation_plate")); return; } if (b == 250 && Math.abs(a - Math.round(Math.sin(z * 0.013) * 26)) < 3) { w.fill(x, g + 1, g + 4, z, m("no_honor_plaque")); return; }
                for (int s = -1; s <= 1; s++) for (int t = -1; t <= 1; t++) { int ci = fd(x, 26) + s, cj = fd(z, 26) + t, tx = ci * 26 + ri(seed, ci, cj, 10104, 26), tz = cj * 26 + ri(seed, ci, cj, 10105, 26); if (u(seed, ci, cj, 10106) > 0.8 || fm(tz, P) > 316 || fm(tz, P) < 24 || path(tx, tz) < 8) continue; int G1 = g(seed, tx, tz), H = 24 + ri(seed, ci, cj, 10107, 62); double lx = (u(seed, ci, cj, 10108) - 0.5) * 0.5, lz = (u(seed, ci, cj, 10109) - 0.5) * 0.5, R0 = 2 + H * 0.035; if (Math.abs(x - tx) > 26 || Math.abs(z - tz) > 26) continue; for (int y = -3; y < H; y++) { double r = Math.hypot(x - tx - lx * y, z - tz - lz * y); if (r < R0 * (1 - y / (double) H) + 0.35) w.set(x, G1 + y, z, m("thorn_wood")); } } return; }
            // 大石頭
            int ci = fd(x, 60), cj = fd(z, 60), cx = ci * 60 + 12 + ri(seed, ci, cj, 10110, 36), cz = cj * 60 + 12 + ri(seed, ci, cj, 10111, 36); double r = Math.hypot(x - cx, z - cz), R = 3 + u(seed, ci, cj, 10112) * 5; if (u(seed, ci, cj, 10113) < 0.4 && r < R && path(cx, cz) > 14 && !(Math.abs(fm(cx, 400) - 200) < 76 && Math.abs(fm(cz, P) - 560) < 72)) { ball(w, x, z, r, R, g(seed, cx, cz) + 1, m("cave_frost")); return; }
            double thick = b > 760 ? 0.75 : 0.2; if (d > 5 && Outdoor2.tree(w, x, z, g, 9, 18, thick, Blocks.SPRUCE_LOG, leaf(Blocks.SPRUCE_LEAVES), seed, 10114, (s, t) -> { int c = fm(s, 400) - 200, e = fm(t, P); return path(s, t) < 7 || e < 340 || e > 1052 || Math.abs(c) < 68 && Math.abs(e - 560) < 64 ? -60 : g(seed, s, t); })) return; if (k > 0.5) w.set(x, g + 1, z, v(Blocks.SNOW));
        }

        private static void village(Writer w, int x, int z, int a, int b, int y, double k, long seed) {
            int p = fm(a + 62, 25), q = fm(b + 58, 23), i = fd(a + 62, 25), j = fd(b + 58, 23); w.set(x, y, z, k < 0.8 ? v(Blocks.SNOW_BLOCK) : v(Blocks.COARSE_DIRT)); if (i == 2 && j == 2) { double r = Math.hypot(p - 12, q - 11); if (r < 3) { w.set(x, y, z, COBBLE); if (r < 1.5) w.set(x, y + 1, z, v(Blocks.CAMPFIRE)); else if (r < 2.4 && fm(p + q, 3) == 0) w.set(x, y + 1, z, v(Blocks.SPRUCE_LOG)); } else if (r > 5 && r < 6 && fm(p + q, 3) == 0) w.set(x, y + 1, z, seat("seat_wood", p > 12 ? WEST : EAST)); return; }
            if (u(seed, i + 5, j, 10115) < 0.86 && p > 2 && q > 3 && p < 20 && q < 18) { if (cottage(w, x, z, p - 4, q - 5, 14, 11, y, 4, v(Blocks.STRIPPED_SPRUCE_LOG), v(Blocks.SPRUCE_PLANKS), v(Blocks.SNOW_BLOCK), v(Blocks.ORANGE_STAINED_GLASS))) { if (p == 6 && q == 7) w.set(x, y + 1, z, v(Blocks.CAMPFIRE)); if (p == 15 && q == 7) w.set(x, y + 1, z, bed(Blocks.RED_BED, N, true)); if (p == 15 && q == 8) w.set(x, y + 1, z, bed(Blocks.RED_BED, N, false)); if (p == 9 && q == 7) w.chest(x, y + 1, z, S, h(seed, x, z, 10116)); if (p == 11 && q == 10) w.set(x, y + 4, z, HUNG); if (p == 11 && q == 9) w.set(x, y + 1, z, m("table_wood")); } return; } if (p == 0 && fm(q, 11) == 5) { w.fill(x, y + 1, y + 3, z, v(Blocks.SPRUCE_FENCE)); w.set(x, y + 4, z, LANTERN); }
        }
    }

    /** 三面是山、一面朝東的海灘。潮水的時間不固定，漲起來就回不去了。 */
    static final class L994 extends Kit4 {
        static final int P = 420, WL = F + 8;
        L994() { super("level_994"); }
        static int g(long seed, int x, int z) { int a = fm(x, P), b = fm(z, P) - 210; double n = nn(seed, x, z, 30, 10130), side = Math.max(0, Math.abs(b) - 90) / 70.0, back = Math.max(0, 80 - a) / 60.0; double shore = WL + 9 - Math.max(0, a - 90) * 0.17; double m = Math.max(side * (a < 300 ? 1 : Math.max(0, (380 - a) / 80.0)), back); return Math.max(8, (int) (shore + n * 1.4 + m * m * (60 + n * 50))); }
        @Override public BlockPos spawn(int x, int z, long seed) { int X = fd(x, P) * P + 96, Z = fd(z, P) * P + 210; return at(X, g(seed, X, Z) + 1, Z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P), b = fm(z, P) - 210, g = g(seed, x, z); double k = u(seed, x, z, 10131); boolean rock = g > WL + 13; terr(w, x, z, g, rock ? k < 0.55 ? STONE : k < 0.8 ? v(Blocks.ANDESITE) : GRASS : g < WL + 2 ? v(Blocks.SAND) : k < 0.985 ? v(Blocks.SAND) : v(Blocks.SANDSTONE), rock ? STONE : v(Blocks.SAND)); if (g < WL) w.fill(x, g + 1, WL, z, WATER);
            // 來的路：岩壁上的一道裂縫
            if (a < 66 && a > 40 && Math.abs(b) < 4) { int y = g(seed, x - a + 84, z - b); int r = round(b, 3.6, 4); if (r > 0) { w.fill(x, y + 1, y + r, z, AIR); w.set(x, y, z, v(Blocks.SAND)); if (a == 41 && b == 0) exit(w, x, y + 1, z, "rusty"); else if (a == 41) w.fill(x, y + 1, y + r, z, STONE); } return; } if (a >= 66 && a < 84 && Math.abs(b) < 4) { int y = g(seed, x - a + 84, z - b); w.fill(x, y + 1, y + 30, z, AIR); w.set(x, y, z, v(Blocks.SAND)); return; }
            if (a > 104 && a < 118 && Math.abs(b - 26) < 8) { if (Math.abs(a - 110) < 2 && b == 26) w.set(x, g + 1, z, m("beach_sheet_white")); if (a == 112 && b == 29) w.set(x, g + 1, z, m("picnic_basket")); if (a == 107 && b == 24) w.set(x, g + 1, z, v(Blocks.CAMPFIRE)); } if (!rock && g > WL + 5 && k > 0.985) w.set(x, g + 1, z, v(Blocks.DEAD_BUSH)); if (a > 118 && a < 140 && k < 0.002) w.chest(x, g + 1, z, WEST, h(seed, x, z, 10132)); if (g > WL && g < WL + 3 && k > 0.99) w.set(x, g + 1, z, m("soaked_plank"));
        }
    }

    /** 現實一致居所：一條直路、一模一樣的白房子和老車。離開馬路就會繞回來。 */
    static final class L995 extends Kit4 {
        static final int P = 88, U = 34;
        L995() { super("level_995"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 44, F + 1, z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 44, ad = Math.abs(a), j = fd(z, U), b = fm(z, U), i = fd(x, P) * 2 + (a > 0 ? 1 : 0); double k = u(seed, x, z, 10140), n = nn(seed, x, z, 12, 10141); w.fill(x, 1, F - 1, z, STONE); w.set(x, 0, z, BEDROCK); w.set(x, F, z, GRASS); if (ad < 7) { w.set(x, F, z, a == 0 && fm(z, 9) < 5 ? v(Blocks.YELLOW_CONCRETE) : m("asphalt")); return; } if (ad < 10) { w.set(x, F, z, m("sidewalk")); if (ad == 7 && b == 2) w.fill(x, F + 1, F + 8, z, v(Blocks.STRIPPED_OAK_LOG)); if ((ad == 8 || ad == 6) && b == 2) w.set(x, F + 7, z, v(Blocks.OAK_PLANKS)); return; }
            double w0 = u(seed, i, j, 10142); boolean blue = w0 < 0.05, odd = w0 > 0.72; int p = b - 9, q = 34 - ad;       // q：0 = 屋後，15 = 臨街面
            int skew = odd ? (int) (Math.sin(p * 0.7 + w0 * 40) * 2.4) : 0; int s = p, t = q; int sx = 17, sz = 17; if (s >= -1 && s <= sx && t >= -1 && t <= sz) { int Y = F + skew; BlockState wl = blue ? m("blue_siding") : m("cottage_siding"); boolean out = s < 0 || t < 0 || s >= sx || t >= sz, e = s == 0 || t == 0 || s == sx - 1 || t == sz - 1; int kk = Math.min(t + 1, sz - t); w.fill(x, F, Y + 5 + kk, z, out ? AIR : e ? wl : AIR); w.set(x, Y + 5 + kk, z, blue ? v(Blocks.BLUE_TERRACOTTA) : v(Blocks.GRAY_TERRACOTTA)); w.set(x, F, z, out ? GRASS : v(Blocks.OAK_PLANKS)); if (!out && skew > 0) w.fill(x, F, Y, z, v(Blocks.OAK_PLANKS)); if (out) return;
                if (e) { if (t == sz - 1 && s == 8) { if (blue) exit(w, x, F + 1, z, "blue"); else { w.fill(x, F + 1, Y + 2, z, AIR); w.fill(x, F + 1, F + 2, z, AIR); } } else if (fm(s + t, 5) == 3) w.fill(x, Y + 2, Y + 3, z, GLASS); if (s == 3 && t == 5) w.fill(x, Y + 5 + kk, Y + 9 + kk, z, v(Blocks.BRICKS)); return; } if (!blue) { w.set(x, Y + 5, z, WHITE); if (s == 8 && t == 8) w.set(x, Y + 4, z, u(seed, i, j, 10143) < 0.6 ? LAMP : WHITE); if (s != 8 && t < 14 && n > 0.42) w.fill(x, Y + 1, Y + Math.min(4, 1 + (int) ((n - 0.42) * 10)), z, k < 0.45 ? m("fused_junk") : k < 0.65 ? m("scrap_heap_1") : k < 0.8 ? v(Blocks.OAK_PLANKS) : m("toy_box")); else if (s == 2 && t == 14) w.chest(x, Y + 1, z, N, h(seed, x, z, 10144)); } return; }
            if (b < 7 && b > 2 && ad < 30) { w.set(x, F, z, v(Blocks.LIGHT_GRAY_CONCRETE)); if (b < 6 && ad > 14 && ad < 21) { int c = b - 3, d = ad - 15; w.set(x, F + 1, z, c != 1 && (d == 1 || d == 4) ? m("tire") : dye(seed, i, j, 10145, Blocks.BLACK_CONCRETE, Blocks.GREEN_TERRACOTTA, Blocks.RED_TERRACOTTA, Blocks.LIGHT_BLUE_TERRACOTTA)); if (d > 0 && d < 5) { w.set(x, F + 2, z, v(Blocks.BLACK_STAINED_GLASS)); w.set(x, F + 3, z, half(Blocks.POLISHED_BLACKSTONE_SLAB, false)); } } return; } if (ad > 9 && ad < 18 && b == 17) w.set(x, F, z, m("sidewalk")); if (ad > 36 && (b == 0 || ad == 43)) { w.fill(x, F + 1, F + 2, z, v(Blocks.WHITE_CONCRETE)); return; } if (Math.hypot(ad - 40, b - 14) < 1) { w.fill(x, F + 1, F + 7, z, v(Blocks.OAK_LOG)); } if (Math.hypot(ad - 40, b - 14) < 3.7) w.fill(x, F + 7, F + 11, z, leaf(Blocks.OAK_LEAVES)); if (k > 0.9) w.set(x, F + 1, z, v(Blocks.SHORT_GRASS));
        }
    }

    /** 地平線上行：傾斜超過七十度的城寨。只能一直往上爬。 */
    static final class L996 extends Kit4 {
        static final int ZP = 104, ST = 9, RISE = 20, N0 = 10, B0 = 14;
        L996() { super("level_996"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, 24) * 24 + 11, B0 + 1, fd(z, ZP) * ZP + 96); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int b = fm(z, ZP), i = fd(x, 24), a = fm(x, 24), j = fd(z, ZP); double k = u(seed, x, z, 10150); w.set(x, 0, z, BEDROCK); int s = b >= 90 ? -1 : (89 - b) / ST, t = (89 - b) - s * ST;      // s：第幾階；t：0 = 崖面
            if (s < 0) { w.fill(x, 1, B0, z, k < 0.5 ? m("damp_concrete") : m("asphalt")); if (b == ZP - 1) { w.fill(x, 1, 250, z, m("kowloon_wall_0")); if (a == 11) exit(w, x, B0 + 1, z, "rusty"); if (fm(a, 6) == 2) w.set(x, B0 + 9, z, m("kowloon_sign")); } return; }
            int y0 = B0 + s * RISE, y1 = Math.min(250, y0 + RISE), id = i * 31 + s + j * 400; BlockState wl = m(u(seed, id, 1, 10151) < 0.5 ? "kowloon_wall_0" : "kowloon_wall_1"), co = m("damp_concrete"); w.fill(x, 1, y0, z, co); w.set(x, y1, z, k < 0.7 ? co : m("sidewalk")); 
            // 一階 20 格高、9 格深的大樓：四層樓，走廊開在崖面，梯子往上
            int fh = 5; for (int f = 0; f < 4; f++) { int y = y0 + f * fh; boolean room = a > 1 && a < 22, face = t == 0, back = t == 8; w.set(x, y, z, co); w.fill(x, y + 1, y + fh - 1, z, face || back || a == 0 || a == 23 || t == 3 && room ? wl : AIR); if (face) { if (a > 2 && a < 21) w.fill(x, y + 2, y + 3, z, fm(a, 5) == 2 && u(seed, x, y, 10152) < 0.5 ? v(Blocks.IRON_BARS) : AIR); if (f == 0 && a == 11) w.fill(x, y + 1, y + 3, z, AIR); } if ((a == 0 || a == 23) && t > 0 && t < 3) w.fill(x, y + 1, y + 3, z, AIR); if (t == 3 && room && fm(a, 7) == 4) { if (u(seed, x + f, z, 10153) < 0.7) w.fill(x, y + 1, y + 2, z, AIR); else w.fill(x, y + 1, y + 2, z, v(Blocks.IRON_BARS)); } if (room && t > 3 && t < 8 && fm(a, 7) == 0) w.fill(x, y + 1, y + fh - 1, z, wl); if (t == 2 && a == 12 && f % 2 == 0 || t == 5 && fm(a, 7) == 4 && u(seed, x, y, 10154) < 0.4) w.set(x, y + fh - 1, z, m("odd_bulb")); }
            if (a == 18 && t == 1) { w.fill(x, y0 + 1, y1, z, ladder(S)); if (s == 9) w.set(x, y1, z, co); } if (a == 18 && t == 2) w.fill(x, y0 + 1, y1 - 1, z, wl); 
            if (y1 < 250) { int up = (89 - b) - (s + 1) * ST; if (up < 0 && t < 8 && t > 2) { if (a > 5 && a < 10 && t < 7 && u(seed, id, 2, 10155) < 0.4) { w.fill(x, y1 + 1, y1 + 3, z, a == 6 || a == 9 || t == 3 || t == 6 ? m("corrugated_white") : AIR); w.set(x, y1 + 4, z, m("corrugated_white")); if (a == 7 && t == 3) w.fill(x, y1 + 1, y1 + 2, z, AIR); } } }
            if (t == 0 && a == 3 && u(seed, id, 3, 10156) < 0.6) w.fill(x, y0 + 7, y0 + 15, z, m("kowloon_sign")); if (s == 9) { w.set(x, y1, z, co); if (b == 0) w.fill(x, y1, 250, z, wl); } if (t == 5 && a == 16 && s % 3 == 2 && u(seed, i, j, 10157) < 0.5) w.chest(x, y0 + 1, z, S, h(seed, x, z, 10158));
        }
    }

    /** 紫色虛空裡的太空站：血跡斑斑的第一區、莫名其妙的第二區、安靜的第三區，最後是四個氣閘室。 */
    static final class L997 extends Kit4 {
        static final int P = 120, L = 1100, Y = 90;
        L997() { super("level_997"); }
        @Override public boolean floats() { return true; }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 60, Y + 1, fd(z, L) * L + 12); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 60, ad = Math.abs(a), b = fm(z, L); double k = u(seed, x, z, 10170); int zone = b < 380 ? 0 : b < 720 ? 1 : b < 980 ? 2 : 3; boolean ruin = zone == 0; BlockState wl = m(ruin && nn(seed, x, z, 14, 10171) > 0.35 ? "station_ruin" : "station_panel"), fl = ruin ? k < 0.3 ? m("station_ruin") : m("deck_plate") : m("deck_plate"); if (b > 1040) return;
            // 外殼的環和太陽能板
            int bb = fm(b, 130); if (Math.abs(bb - 65) < 2) { for (int y = -44; y <= 44; y++) { double r = Math.hypot(a, y); if (r > 38 && r < 42 || r <= 38 && r > 8 && (Math.abs(a) < 2 || Math.abs(y) < 2)) w.set(x, Y + 3 + y, z, r > 38 ? m("uec_steel") : m("station_panel")); } } if (bb > 6 && bb < 34 && ad > 14 && ad < 50 && !(zone == 3)) { w.set(x, Y + 3, z, fm(a, 7) == 0 || fm(bb, 7) == 0 ? m("uec_steel") : v(Blocks.BLUE_CONCRETE)); }
            if (zone == 3) { airlocks(w, x, z, a, b - 980, k, seed); return; }
            // 主廊：每 34 格一個艙；艙有寬有窄
            int c = fd(b, 34), q = fm(b, 34); int kind = zone == 1 ? 1 + ri(seed, fd(x, P) + 5, c + fd(z, L) * 40, 10172, 4) : 0; int hw = q < 8 ? 3 : zone == 1 ? 13 : 5 + fm(c, 2) * 5, H = q < 8 ? 6 : zone == 1 ? 18 : 8; if (ad > hw + 1) return; boolean e = ad == hw + 1 || q == 8 && ad > 3 || q == 33 && ad > 3; w.set(x, Y - 1, z, m("uec_steel")); w.set(x, Y, z, fl); w.set(x, Y + H, z, wl); w.set(x, Y + H + 1, z, m("uec_steel"));
            if (e) { w.fill(x, Y, Y + H + 1, z, wl); if (ad == hw + 1 && (q == 3 || q == 4 || q > 12 && q < 30 && fm(q, 6) < 4 && zone != 1)) w.fill(x, Y + 2, Y + 4, z, m("violet_void")); return; } if (fm(q, 8) == 4 && ad < 2 && !(ruin && u(seed, x, z / 8, 10173) < 0.6)) w.set(x, Y + H, z, ruin && k < 0.5 ? m("rail_lamp_red") : LAMP); if (q < 8) { if (ruin && k < 0.12) w.set(x, Y + 1, z, m("blood_trail")); return; }
            if (kind == 0) { if (ruin) { if (k < 0.07) w.set(x, Y + 1, z, m("blood_trail")); else if (k < 0.1 && ad > 1) w.set(x, Y + 1, z, m("tech_junk")); else if (k > 0.99) w.set(x, Y + 1, z, m("bone_sea_skull")); } if (ad == hw && fm(q, 5) == 2) w.set(x, Y + 1, z, m("station_console")); else if (ad == hw && fm(q, 5) == 3 && !ruin) w.fill(x, Y + 1, Y + 3, z, m("glassware_shelf")); else if (zone == 2 && hw > 6 && ad == 5 && fm(q, 6) == 2) w.fill(x, Y + 1, Y + 5, z, GLASS); else if (ad == hw && q == 10 && k < 0.6) w.chest(x, Y + 1, z, a > 0 ? WEST : EAST, h(seed, x, z, 10174)); return; }
            if (kind == 1) { w.set(x, Y, z, fm(a + q, 2) == 0 ? BLACK : v(Blocks.POLISHED_DEEPSLATE)); w.fill(x, Y + 9 + gothic(a, 14, 0) * 8 / 13, Y + H, z, v(Blocks.DEEPSLATE_BRICKS)); if (ad == 9 && fm(q, 8) == 4) w.fill(x, Y + 1, Y + 12, z, v(Blocks.POLISHED_BLACKSTONE_BRICKS)); if (ad == 13) w.fill(x, Y + 3, Y + 8, z, fm(q, 5) < 3 ? v(Blocks.PURPLE_STAINED_GLASS) : v(Blocks.DEEPSLATE_BRICKS)); if (a == 5 && fm(q, 8) == 4) w.set(x, Y + 1, z, SOUL.setValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.HANGING, false)); }
            else if (kind == 2) { w.set(x, Y, z, m("casino_carpet")); if (fm(a, 4) == 0 && fm(q, 6) == 3) w.fill(x, Y + 1, Y + 2, z, m("neon_cabinet")); if (ad == 13) w.fill(x, Y + 5, Y + 6, z, m("neon_edge")); }
            else if (kind == 3) { w.set(x, Y, z, BLACK); if (ad == 13) w.fill(x, Y + 1, Y + 10, z, m("pixel_graffiti_" + ri(seed, fd(z, 3), x, 10175, 3))); if (fm(a, 7) == 0 && fm(q, 7) == 4) w.set(x, Y + H, z, v(Blocks.PEARLESCENT_FROGLIGHT)); }
            else { w.set(x, Y, z, GRASS); if (k > 0.8) w.set(x, Y + 1, z, v(Blocks.FERN)); if (ad == 8 && q == 20) w.fill(x, Y + 1, Y + 8, z, v(Blocks.OAK_LOG)); if (Math.hypot(ad - 8, q - 20) < 4.6) w.fill(x, Y + 8, Y + 12, z, leaf(Blocks.OAK_LEAVES)); if (fm(a, 6) == 0 && fm(q, 6) == 4) w.set(x, Y + H, z, SEA); }
        }

        private static void airlocks(Writer w, int x, int z, int a, int c, double k, long seed) {
            int ad = Math.abs(a); if (ad > 44 || c > 56) return; int lane = fd(a + 44, 22), p = fm(a + 44, 22) - 11, pd = Math.abs(p); boolean flesh = lane == 3; BlockState wl = flesh && k < 0.7 ? m("creeping_flesh") : m("station_panel"); if (c < 16) { boolean e = ad == 44 || c == 15 || c == 0; w.set(x, Y - 1, z, m("uec_steel")); w.set(x, Y, z, flesh && k < 0.5 ? m("creeping_flesh") : m("deck_plate")); w.set(x, Y + 9, z, fm(a, 6) == 0 && fm(c, 6) == 3 ? LAMP : wl); if (e) { w.fill(x, Y + 1, Y + 9, z, wl); if (c == 15 && pd < 2 || c == 0 && ad < 4) w.fill(x, Y + 1, Y + 4, z, AIR); } return; }
            if (pd > 7) return; boolean e = pd == 7 || c == 55 || c == 40; w.set(x, Y - 1, z, m("uec_steel")); w.set(x, Y, z, c > 40 ? m("metal_grating") : flesh && k < 0.6 ? m("creeping_flesh") : m("deck_plate")); w.set(x, Y + 10, z, fm(c, 8) == 4 && p == 0 ? flesh ? m("rail_lamp_red") : LAMP : wl); if (e) { w.fill(x, Y + 1, Y + 10, z, wl); if (c == 40 && pd < 3) w.fill(x, Y + 1, Y + 4, z, AIR); if (c == 40 && pd == 4) w.set(x, Y + 2, z, m("airlock_button")); if (c == 55 && pd < 5) w.fill(x, Y + 1, Y + 7, z, m("violet_void")); if (c == 55 && p == 0) exitDoor(w, x, z, lane); } else if (c < 38 && k < 0.02) w.set(x, Y + 1, z, flesh ? m("bone_sea_skull") : m("tech_junk"));
        }
        /** 四個氣閘室：跳進虛空、217、78、守護者的巢穴。 */
        private static void exitDoor(Writer w, int x, int z, int lane) { w.fill(x, Y + 1, Y + 2, z, lane == 0 ? AIR : lane == 1 ? m("fog_wall") : lane == 2 ? m("aurora_violet") : m("creeping_flesh")); }
    }

    /** 此路向死，或向遠方：印著雲的平面。越往外走，雲就越黑。 */
    static final class L998 extends Kit4 {
        static final int P = 5200;
        L998() { super("level_998"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 2600, F + 1, fd(z, P) * P + 2600); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 2600, b = fm(z, P) - 2600; double r = Math.hypot(a, b) + (nn(seed, x, z, 60, 10190) - 0.5) * 60, k = u(seed, x, z, 10191); w.set(x, 0, z, BEDROCK); w.fill(x, 1, F - 1, z, WHITE); BlockState c = r < 520 + k * 40 ? m("cloud_print") : r < 1000 + k * 40 ? m("cloud_print_gray") : m("cloud_print_black"); w.set(x, F, z, c); if (r > 520 && nn(seed, x, z, 34, 10192) > 0.72) w.fill(x, F + 1, F + 3 + (int) (k * 3), z, r > 1000 ? m("smoke_plume") : m("fog_wall"));
            // 辦公大樓的樓梯間：八段樓梯下來的小房間，角落堆著彩繪鵝卵石
            int p = a + 9, q = b + 26; if (p >= 0 && p <= 18 && q >= 0 && q <= 14) { boolean e = p == 0 || p == 18 || q == 0 || q == 14; w.fill(x, F + 1, F + 52, z, e ? v(Blocks.LIGHT_GRAY_CONCRETE) : AIR); w.set(x, F, z, m("office_checker")); w.set(x, F + 52, z, GRAY); if (q == 14 && Math.abs(p - 9) < 2) w.fill(x, F + 1, F + 3, z, AIR); if (e) { if (fm(p + q, 6) == 3) for (int y = 8; y < 50; y += 6) w.fill(x, F + y, F + y + 1, z, GLASS); return; } if (q > 8) { w.set(x, F + 5, z, p == 9 && q == 11 ? LAMP : WHITE); if (q == 9 && Math.abs(p - 4) > 1) w.fill(x, F + 1, F + 5, z, WHITE); if (p > 14 && q > 10) w.set(x, F + 1, z, m("painted_pebbles")); return; }
                for (int f = 0; f < 8; f++) { int s = fm(f, 2) == 0 ? p - 3 : 15 - p; boolean lane = fm(f, 2) == 0 ? q > 4 && q < 8 : q > 0 && q < 4; int y = F + f * 6; if (s >= 0 && s < 12 && lane) { w.set(x, y + s / 2 + (fm(s, 2) == 1 ? 1 : 0), z, fm(s, 2) == 1 ? half(Blocks.SMOOTH_STONE_SLAB, false) : v(Blocks.SMOOTH_STONE)); } if ((fm(f, 2) == 0 ? p > 14 : p < 3) && q < 9) { w.set(x, y + 6, z, v(Blocks.SMOOTH_STONE)); if (q == 4 && fm(p, 15) == 1) w.set(x, y + 9, z, LAMP); } } return; }
        }
    }

    /** 終極的永恆：漂在星空裡、沒有顏色的熱帶島。 */
    static final class L999 extends Kit4 {
        static final int P = 720, Y = 84;
        L999() { super("level_999"); }
        @Override public boolean floats() { return true; }
        static double rim(long seed, int x, int z) { int a = fm(x, P) - 360, b = fm(z, P) - 360; return Math.hypot(a, b * 1.15) + (nn(seed, x, z, 50, 10200) - 0.5) * 60; }
        static int g(long seed, int x, int z) { double r = rim(seed, x, z); int a = fm(x, P) - 360, b = fm(z, P) - 360; if (Math.max(Math.abs(a), Math.abs(b)) < 24) return Y + 12; return r > 190 ? -1 : Y + (int) (Math.min(1, (190 - r) / 90) * (9 + nn(seed, x, z, 30, 10201) * 8)); }
        @Override public BlockPos spawn(int x, int z, long seed) { int X = fd(x, P) * P + 360, Z = fd(z, P) * P + 360 + 146; for (int i = 0; i < 80 && g(seed, X, Z) < 0; i++) Z--; return at(X, g(seed, X, Z) + 1, Z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 360, b = fm(z, P) - 360, g = g(seed, x, z); double r = rim(seed, x, z), k = u(seed, x, z, 10202); if (g < 0) return; boolean beach = r > 128; int depth = (int) (Math.pow(Math.min(1, (190 - r) / 190), 0.6) * 58 + nn(seed, x, z, 9, 10203) * 9); w.fill(x, Math.max(6, g - depth), g - 1, z, k < 0.6 ? STONE : v(Blocks.ANDESITE)); w.fill(x, g - 2, g - 1, z, beach ? m("still_sand") : m("gray_soil")); w.set(x, g, z, beach ? m("still_sand") : k < 0.85 ? m("gray_soil") : m("gray_turf"));
            // 島底下的迴響囚廊：數不清的方形囚室
            if (r < 120 && Math.max(Math.abs(a), Math.abs(b)) < 100) { int p = fm(a, 9), q = fm(b, 24), y = Y - 12; w.fill(x, y - 1, y + 5, z, v(Blocks.POLISHED_ANDESITE)); boolean cor = q < 5; if (cor) { w.fill(x, y + 1, y + 4, z, AIR); if (q == 2 && p == 4 && fm(a, 27) == 4) w.set(x, y + 5, z, m("dim_bulb")); } else if (q == 5 || q == 23) { if (p > 1 && p < 8) w.fill(x, y + 1, y + 3, z, p == 5 ? AIR : v(Blocks.IRON_BARS)); } else if (p > 0 && q != 14) { w.fill(x, y + 1, y + 3, z, AIR); if (p == 2 && (q == 11 || q == 12)) w.set(x, y + 1, z, m("old_mattress")); } if (Math.abs(a) > 97 || Math.abs(b) > 97) w.fill(x, y + 1, y + 5, z, v(Blocks.POLISHED_ANDESITE)); if (a == 90 && fm(b, 24) == 2) w.set(x, y + 1, z, m("last_hatch")); }
            if (Math.max(Math.abs(a), Math.abs(b)) < 14) { granary(w, x, z, a, b, g, k, seed); return; }
            // 散在林子裡的空屋，沒有任何路連著它們
            int ci = fd(a, 62), cj = fd(b, 62), p = fm(a, 62) - 24, q = fm(b, 62) - 24; if (!(ci == 0 && cj == 0 || ci == -1 && cj == -1 || ci == 0 && cj == -1 || ci == -1 && cj == 0) && u(seed, ci + fd(x, P) * 30, cj + fd(z, P) * 30, 10204) < 0.6 && p > -2 && q > -2 && p < 14 && q < 13) { int X = x - p + 6, Z = z - q + 6, y = g(seed, X, Z); if (y > 0 && rim(seed, X, Z) < 150) { w.fill(x, y + 1, y + 14, z, AIR); w.fill(x, Math.min(g, y), y, z, m("gray_soil")); if (cottage(w, x, z, p, q, 13, 12, y, 4, v(Blocks.LIGHT_GRAY_CONCRETE_POWDER), m("rot_granary"), v(Blocks.GRAY_CONCRETE), v(Blocks.GRAY_STAINED_GLASS))) { if (p == 2 && q == 2) w.set(x, y + 1, z, bed(Blocks.GRAY_BED, N, true)); if (p == 2 && q == 3) w.set(x, y + 1, z, bed(Blocks.GRAY_BED, N, false)); if (p == 9 && q == 3) w.set(x, y + 1, z, v(Blocks.POLISHED_ANDESITE)); if (p == 10 && q == 9) w.chest(x, y + 1, z, WEST, h(seed, x, z, 10205)); } return; } }
            if (beach) { for (int i = -1; i <= 1; i++) for (int j = -1; j <= 1; j++) { int gx = fd(x, 14) + i, gz = fd(z, 14) + j, tx = gx * 14 + ri(seed, gx, gz, 10206, 14), tz = gz * 14 + ri(seed, gx, gz, 10207, 14); if (u(seed, gx, gz, 10208) > 0.42) continue; int dx = Math.abs(x - tx), dz = Math.abs(z - tz), d = Math.max(dx, dz); double tr = rim(seed, tx, tz); if (d > 5 || tr > 182 || tr < 124) continue; int y = g(seed, tx, tz), top = y + 9 + ri(seed, tx, tz, 10209, 7); if (d == 0) { w.fill(x, y + 1, top + 1, z, m("gray_log")); return; } if (dx == 0 || dz == 0 || dx == dz && d < 5) w.set(x, top + 1 - d * d / 9, z, m("gray_leaves")); } return; }
            Outdoor2.tree(w, x, z, g, 8, 21, 0.8, m("gray_log").getBlock(), m("gray_leaves"), seed, 10210, (s, t) -> { double q2 = rim(seed, s, t); int c = fm(s, P) - 360, d = fm(t, P) - 360; int hx = fm(c, 62) - 24, hz = fm(d, 62) - 24; return q2 > 126 || Math.max(Math.abs(c), Math.abs(d)) < 19 || hx > -4 && hx < 17 && hz > -4 && hz < 16 ? -60 : g(seed, s, t); });
        }

        /** 腐敗倉廩：桌椅底下藏著地門。 */
        private static void granary(Writer w, int x, int z, int a, int b, int y, double k, long seed) {
            int ad = Math.abs(a), bd = Math.abs(b); boolean e = ad == 11 || bd == 13; if (ad > 11) return; int rf = y + 12 + (11 - ad); w.set(x, y, z, m("rot_granary")); w.fill(x, rf, rf + 1, z, k < 0.12 ? AIR : v(Blocks.GRAY_CONCRETE)); if (e) { w.fill(x, y + 1, rf - 1, z, k < 0.04 ? AIR : m("rot_granary")); if (b == 13 && ad < 3) w.fill(x, y + 1, y + 5, z, AIR); return; } if (ad == 6 && fm(b, 6) == 0) { w.fill(x, y + 1, rf - 1, z, m("gray_log")); return; } if (a == 0 && b == -7) { w.set(x, y, z, m("last_hatch")); return; } if (Math.abs(a) < 4 && b < -3 && b > -11 && !(a == 0 && b > -8)) { if (k < 0.5) w.set(x, y + 1, z, k < 0.25 ? v(Blocks.POLISHED_ANDESITE) : seat("seat_wood", N)); return; } if (a == 9 && b == -11) w.chest(x, y + 1, z, S, h(seed, x, z, 10211)); if (a == -9 && b == 8) w.fill(x, Y - 11, y, z, ladder(S)); if (a == -9 && b == 7) w.fill(x, Y - 11, y - 1, z, STONE); if (ad > 6 && k < 0.2 && b < 4) w.fill(x, y + 1, y + 1 + (int) (k * 12), z, m("rot_granary"));
        }
    }

    private NineHundreds7() {}
}
