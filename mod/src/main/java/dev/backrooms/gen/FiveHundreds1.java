package dev.backrooms.gen;

import static dev.backrooms.gen.G.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** Level 502–522。 */
final class FiveHundreds1 {
    /** 靈魂伺服器：過熱的機房迷宮，中間插著一根從天花板穿到地底的黑色方尖碑。 */
    static final class L502 extends Kit4 {
        static final int P = 208, H = 14;
        L502() { super("level_502"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, 8) * 8 + 5, F + 1, fd(z, 8) * 8 + 5); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 104, b = fm(z, P) - 104, d = Math.max(Math.abs(a), Math.abs(b));
            w.fill(x, 1, F - 1, z, STONE); w.set(x, F, z, m("metal_grating")); w.set(x, F - 1, z, m("cable_mass")); w.fill(x, F + H + 1, F + H + 6, z, STONE); w.fill(x, F + 1, F + H, z, AIR);
            w.set(x, F + H, z, nn(seed, x, z, 9, 7201) > 0.5 ? m("cable_mass") : v(Blocks.IRON_BARS));
            if (d < 26) {      // 方尖碑大廳
                if (d < 5) { w.fill(x, 2, F + H + 6, z, m("obelisk_black")); return; }
                if (d < 9) { w.fill(x, 8, F, z, AIR); w.fill(x, F + H, F + H + 6, z, AIR); w.set(x, 7, z, SEA); if (d == 8) { w.fill(x, F - 6, F - 1, z, m("cable_mass")); w.set(x, F, z, m("hazard_stripe")); w.fill(x, F + H + 1, F + H + 6, z, SEA); } return; }
                w.set(x, F, z, fm(a, 4) == 0 || fm(b, 4) == 0 ? m("deck_plate") : m("metal_grating"));
                if (d == 14 && Math.abs(a) == Math.abs(b)) w.set(x, F + 6, z, SOUL);
                if (a == 12 && b == 0) { w.set(x, F + 1, z, m("intel_lo")); w.set(x, F + 2, z, m("intel_hi")); }
                int p = a + 24, q = b + 24; if (p < 8 && q < 8) { if (p == 0 || p == 7 || q == 0) w.fill(x, F + 1, F + 3, z, m("tent_cloth")); else if (q < 7) w.set(x, F + 4, z, m("tent_cloth")); if (p == 2 && q == 2) w.chest(x, F + 1, z, S, h(seed, x, z, 7202)); if (p == 5 && q == 2) w.set(x, F + 1, z, m("old_mattress")); if (p == 5 && q == 5) w.set(x, F + 1, z, LANTERN); }
                return;
            }
            int c = fm(x, 8), e = fm(z, 8); boolean rack = wall(x, z, 8, 3, 3, 0.62, seed, 7203);
            if (rack && d > 27) {
                double k = u(seed, fd(x, 8), fd(z, 8), 7204); int top = F + 5 + ri(seed, fd(x, 8), fd(z, 8), 7205, 3); boolean core = c == 1 || e == 1;
                w.fill(x, F + 1, top, z, core && c != 0 && e != 0 ? m("server_rack") : k < 0.3 ? m("hot_server") : k < 0.45 ? m("server_rack_off") : m("server_rack")); w.set(x, top + 1, z, m("cable_mass")); if (u(seed, x, z, 7206) < 0.1) w.fill(x, top + 2, F + H - 1, z, CHAIN); return;
            }
            double k = u(seed, x, z, 7207); if (k < 0.004) w.set(x, F + 1, z, m("scattered_paper")); if (c == 5 && e == 5) { double q = u(seed, fd(x, 8), fd(z, 8), 7208); if (q < 0.035) { w.fill(x, F + 4, F + H - 1, z, CHAIN); w.set(x, F + 3, z, m("wired_victim")); } else if (q < 0.10) w.set(x, F + 1, z, m("terminal")); else if (q < 0.42) { w.fill(x, F + 8, F + H - 1, z, CHAIN); w.set(x, F + 7, z, q < 0.2 ? SOUL : HUNG); } else if (q > 0.99) w.chest(x, F + 1, z, S, h(seed, x, z, 7209)); }
        }
    }

    /** 憎惡機器：密閉的維修通道和引擎室，越往中心輻射越強。它在想，它在恨。 */
    static final class L505 extends Kit4 {
        static final int P = 832, R = 58, X = 26, Z = 32;
        L505() { super("level_505"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, X) * X + 2, F + 1, fd(z, P) * P + 1 * Z + 14); }

        static BlockState skin(long s, int x, int y, int z) { double k = u(s, x * 3 + y, z * 5 - y, 7211); return k < 0.05 ? m("lens_panel") : k < 0.13 ? m("valve_panel") : k < 0.2 ? m("gauge_panel") : k < 0.38 ? m("rusty_pipes") : m("oily_steel"); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 416, b = fm(z, P) - 416; double r = Math.hypot(a, b); w.fill(x, 1, F + 40, z, v(Blocks.DEEPSLATE));
            if (r < R + 3) {      // 核心
                int top = F + 34 + (int) Math.sqrt(Math.max(0, R * R - r * r) * 0.6); w.fill(x, F - 12, top + 3, z, m("core_pipe")); if (r >= R) { if (Math.min(Math.abs(a), Math.abs(b)) < 3) w.fill(x, F + 1, F + 5, z, AIR); return; }
                w.fill(x, F - 8, top - 1, z, AIR); double an = Math.atan2(b, a) * 180 / Math.PI + 180; boolean rib = fm((int) an, 20) < 2;
                if (rib) w.fill(x, top - 4, top - 1, z, m("engine_yellow")); w.set(x, F - 8, z, m("deck_plate")); if (fm(x, 5) == 0 && r > 16) w.set(x, F - 7, z, m("core_pipe"));
                if (r > 42 && r < 50 || (Math.min(Math.abs(a), Math.abs(b)) < 3 && r >= 9)) { boolean arm = r <= 42 || r >= 50; int slope = arm && r < 42 ? (int) Math.min(7, (42 - r) / 4) : 0; w.set(x, F - slope, z, m("metal_grating")); if (arm && r < 42 && slope > 0 && (int) Math.min(7, (42 - r - 1) / 4) == slope - 0 && (int) Math.min(7, (43 - r) / 4) > slope - 1) w.set(x, F - slope, z, m("metal_grating")); if (!arm && (r < 43 || r > 49) && Math.min(Math.abs(a), Math.abs(b)) > 3) w.set(x, F + 1, z, IRON); }
                if (r < 30 && r > 20 && fm((int) an, 24) < 7) w.fill(x, top - 26, top - 1, z, m("engine_yellow"));
                int lean = (int) (Math.max(Math.abs(a), Math.abs(b)) * 0.6); if (r > 5 && r < 18 && fm((int) an, 45) < 16) { w.fill(x, F + 10 + lean, F + 19 + lean, z, m("rad_canister")); w.fill(x, F + 20 + lean, top - 1, z, CHAIN); }      // 一圈排成鈍角的容器
                if (Math.abs(a) < 4 && Math.abs(b) < 4) { w.fill(x, F + 8, F + 14, z, m("hate_core")); if (a == 0 && b == 0) w.fill(x, F + 15, top - 1, z, CHAIN); }
                if (r > 30 && r < 33 && fm((int) an, 30) < 3) w.set(x, F + 12, z, m("work_lamp")); if (r > 52 && fm((int) an, 20) == 10) w.set(x, F + 6, z, m("work_lamp")); if (r < 6) { w.set(x, F - 8, z, m("machine_ramp")); if (r < 4) { w.set(x, F - 8, z, AIR); w.set(x, F - 9, z, m("machine_ramp")); } }
                return;
            }
            int i = fd(x, X), j = fd(z, Z), c = fm(x, X), e = fm(z, Z); double k = u(seed, i, j, 7212); boolean ha = c < 5, hb = e < 5;
            boolean cut = (ha && u(seed, i, j, 7213) < 0.22 && e > 12 && e < 17) || (hb && !ha && u(seed, i, j, 7214) < 0.22 && c > 12 && c < 17);
            if (ha || hb) {
                boolean side = ha && !hb ? c == 0 || c == 4 : hb && !ha ? e == 0 || e == 4 : (c == 0 || c == 4) && (e == 0 || e == 4); for (int y = F; y <= F + 7; y++) w.set(x, y, z, skin(seed, x, y, z));
                w.set(x, F, z, u(seed, x, z, 7215) < 0.15 ? m("metal_grating") : m("deck_plate")); if (!side && !cut) w.fill(x, F + 1, F + 5, z, AIR); if (!side && cut) w.fill(x, F + 1, F + 2, z, AIR); if (side && !(ha && hb)) { int o = ha ? e : c; if (o == 18) w.fill(x, F + 1, F + 3, z, AIR); }
                if (!side && !cut && (c == 1 || e == 3)) w.set(x, F + 5, z, m("rusty_pipes")); if (ha && c == 2 && fm(e, 11) == 6) w.set(x, F + 6, z, k < 0.3 ? m("red_bulb") : k < 0.6 ? m("dim_bulb") : m("flickering_light")); return;
            }
            int p = c - 5, q = e - 5, sx = X - 5, sz = Z - 5, H = k < 0.5 ? 14 : 8; w.fill(x, F, F + H + 2, z, m("oily_steel")); w.set(x, F, z, m("metal_grating")); w.fill(x, F - 2, F - 1, z, m("core_pipe")); w.fill(x, F + 1, F + H, z, AIR); boolean eg = p == 0 || q == 0 || p == sx - 1 || q == sz - 1;
            if (k < 0.3) {      // 黃色引擎室
                int g = Math.abs(p - sx / 2); if (g > 2 && g < 8 && fm(q, 9) > 1 && fm(q, 9) < 8) { int t = 9 - (g > 5 ? 0 : 3) - (fm(q, 9) == 2 || fm(q, 9) == 7 ? 2 : 0); w.fill(x, F + 1, F + t, z, fm(q, 9) == 5 && g == 3 ? m("lens_panel") : m("engine_yellow")); if (g == 6) w.fill(x, F + t + 1, F + H, z, m("rusty_pipes")); } if (g == 0 && fm(q, 9) == 4) w.set(x, F + H + 1, z, SEA); if (g == 2 && fm(q, 9) == 0) w.set(x, F + 1, z, m("gauge_panel"));
            } else if (k < 0.6) { if (eg) w.fill(x, F + 1, F + H, z, u(seed, x, z, 7216) < 0.6 ? m("valve_panel") : m("gauge_panel")); if (!eg && fm(p, 7) == 3 && fm(q, 7) == 3) { w.fill(x, F + 1, F + H, z, m("core_pipe")); } if (fm(p, 7) == 6 && fm(q, 7) == 6) w.set(x, F + H + 1, z, BULB); if (!eg && u(seed, x, z, 7217) < 0.03) w.set(x, F + 1, z, m("cable_mass"));
            } else { if (!eg && (fm(p, 5) == 2 || fm(q, 6) == 2) && u(seed, x, z, 7218) < 0.75) w.fill(x, F + 1, F + 1 + ri(seed, x, z, 7219, H), z, skin(seed, x, F, z)); if (p == 10 && q == 13) w.fill(x, F + 1, F + H, z, AIR); if (p == 10 && q == 13) w.set(x, F + H + 1, z, m("red_bulb")); if (p == 1 && q == 1 && k > 0.93) w.chest(x, F + 1, z, S, h(seed, x, z, 7220)); }
            if (eg) { boolean in = (p == 0 && e == 18) || (q == 0 && c == 18); if (in) w.fill(x, F + 1, F + 3, z, AIR); }
        }
    }

    /** 玉米迷宮：你大概是孤身一人。 */
    static final class L508 extends Kit4 {
        L508() { super("level_508"); }
        static int g(long s, int x, int z) { return F + 18 + (int) (nn(s, x, z, 110, 7231) * 12); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, 11) * 11 + 8, sz = fd(z, 11) * 11 + 8; return at(sx, g(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int g = g(seed, x, z), i = fd(x, 11), j = fd(z, 11), c = fm(x, 11), e = fm(z, 11); terr(w, x, z, g, m("corn_ground"), DIRT); double k = u(seed, x, z, 7232);
            boolean open = nn(seed, x, z, 46, 7233) > 0.76, corn = wall(x, z, 11, 7, 4, 0.6, seed, 7234) && !open;
            if (corn) { if (k < 0.93) { int H = 5 + ri(seed, x, z, 7235, 2); w.set(x, g, z, v(Blocks.COARSE_DIRT)); w.set(x, g + 1, z, m("corn_lo")); w.fill(x, g + 2, g + H - 1, z, m("corn_mid")); w.set(x, g + H, z, m("corn_top")); } return; }
            if (k < 0.05) w.set(x, g, z, v(Blocks.COARSE_DIRT)); else if (k < 0.09) w.set(x, g + 1, z, m("corn_lo")); else if (k < 0.10) w.set(x, g + 1, z, v(Blocks.DEAD_BUSH));
            if (c == 9 && e == 9) { double q = u(seed, i, j, 7236); if (q < 0.014) { w.fill(x, g + 1, g + 2, z, v(Blocks.OAK_FENCE)); w.set(x, g + 3, z, m("scarecrow_shirt")); w.set(x, g + 4, z, m("scarecrow_face")); } else if (q < 0.02) w.chest(x, g + 1, z, S, h(seed, x, z, 7237)); else if (q < 0.03) w.set(x, g + 1, z, v(Blocks.HAY_BLOCK)); }
        }
    }

    /** ... --- ...：兩公尺寬、兩公尺高的灰色走廊，往兩個方向一直走下去。 */
    static final class L510 extends Kit4 {
        static final int X = 14, Z = 22;
        L510() { super("level_510"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, X) * X, F + 1, z); }
        static boolean lit(long s, int i, int j) { return u(s, i, j, 7241) < 0.012; }

        @Override public void column(Writer w, int x, int z, long seed) {
            BlockState wall = m("tunnel_grey"); w.fill(x, F - 4, F + 10, z, wall); int i = fd(x, X), c = fm(x, X), off = ri(seed, i, 0, 7242, Z), j = fd(z + off, Z), e = fm(z + off, Z); boolean main = c < 2, cross = e < 2 && u(seed, i, j, 7243) < 0.8, dead = !cross && e == 10 && c > 1 && c < 7 && u(seed, i, j, 7244) < 0.5; boolean exit = lit(seed, i, j) && (e == 14 || e == 15) && c > 1 && c < 10;
            if (main && u(seed, x, z, 7245) < 0.004 || u(seed, x, z, 7246) < 0.01) w.fill(x, F + 1, F + 2, z, m("morse_wall"));
            if (!main && !cross && !dead && !exit) { if (u(seed, x, z, 7247) < 0.006) w.fill(x, F + 1, F + 2, z, m("morse_wall")); return; }
            w.fill(x, F + 1, F + 2, z, AIR); w.set(x, F, z, u(seed, x, z, 7248) < 0.08 ? m("damp_concrete") : wall); double k = u(seed, x, z, 7249);
            if (exit) { if (c == 9 && e == 14) exit(w, x, F + 1, z, "metal"); w.set(x, F + 3, z, c > 6 ? SEA : wall); return; }
            if (main && c == 0 && fm(z, 17) == 4) w.set(x, F + 3, z, u(seed, x, z, 7250) < 0.6 ? BULB : m("dead_light")); if (cross && !main && e == 0 && c == 8) w.set(x, F + 3, z, m("dim_bulb"));
            if (k < 0.004) w.set(x, F + 1, z, m("grey_sparrow")); else if (k < 0.006) w.set(x, F + 1, z, m("scattered_paper"));
        }
    }

    /** 疫病之源：每一條走廊的寬、高、色帶都不一樣，像是互相切進對方。 */
    static final class L511 extends Kit4 {
        static final int X = 46, Z = 40; static final String[] C = {"red", "blue", "yellow", "red", "green", "blue"};
        L511() { super("level_511"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, X) * X + 1, F + 1, fd(z, Z) * Z + 20); }
        static BlockState band(long s, int i, int j) { return m("ward_" + C[ri(s, i, j, 7251, 6)]); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, X), j = fd(z, Z), a = fm(x, X), b = fm(z, Z), wa = 4 + ri(seed, i, 0, 7252, 4), wb = 4 + ri(seed, 0, j, 7253, 4), ha = 4 + ri(seed, i, 1, 7254, 5), hb = 4 + ri(seed, 1, j, 7255, 5); BlockState white = v(Blocks.WHITE_CONCRETE), pale = v(Blocks.WHITE_CONCRETE), floor = m("hospital_floor"); w.fill(x, F - 5, F + 28, z, STONE);
            if (a < wa || b < wb) {
                boolean A = a < wa; int H = A && b < wb ? Math.max(ha, hb) : A ? ha : hb, o = A ? b : a, t = A ? a : b, W = A ? wa : wb; w.set(x, F, z, u(seed, A ? i : j, 3, 7256) < 0.3 ? m("linoleum") : floor); w.fill(x, F + 1, F + H, z, AIR); w.set(x, F + H + 1, z, fm(o, 7) == 3 && t > 0 && t < W - 1 ? LAMP : m("ceiling_tile")); double k = u(seed, x, z, 7257);
                if (t == 0 && fm(o, 9) == 6 && k < 0.4 && !(A && b < wb)) w.set(x, F + 1, z, k < 0.2 ? m("gurney") : seat("seat_blue", A ? EAST : S)); if (k > 0.999) w.set(x, F + 1, z, m("floor_puddle")); if (A && b == 20 && t == W - 1 && u(seed, i, j, 7258) < 0.3) w.set(x, F + H, z, m("cross_sign")); return;
            }
            double k = u(seed, i, j, 7259); int p = a - wa, q = b - wb, sx = X - wa, sz = Z - wb; BlockState band = band(seed, i, j);
            if (k < 0.16) {      // 挑高大廳：玻璃樓梯
                int H = 18; w.set(x, F, z, p % 6 == 0 || q % 6 == 0 ? floor : m("terrazzo")); w.fill(x, F + 1, F + H, z, AIR); w.set(x, F + H + 1, z, fm(p, 8) == 4 && fm(q, 8) > 1 && fm(q, 8) < 7 ? LAMP : pale); boolean e = p == 0 || q == 0 || p == sx - 1 || q == sz - 1; if (e) { boolean dr = (p == 0 && Math.abs(q - sz / 2) < 3) || (q == 0 && Math.abs(p - sx / 2) < 3); w.fill(x, F + 1, F + H, z, p == sx - 1 ? v(Blocks.LIGHT_BLUE_STAINED_GLASS) : fm(p + q, 7) < 5 ? pale : v(Blocks.STRIPPED_OAK_WOOD)); if (dr) w.fill(x, F + 1, F + 3, z, AIR); if (p == sx - 1 && q == sz / 2) exit(w, x, F + 1, z, "glass"); return; }
                int st = p - 6; if (q >= sz - 7 && q < sz - 3) { if (st >= 0 && st < 9) { w.set(x, F + 1 + st, z, stairs(Blocks.QUARTZ_STAIRS, EAST)); w.fill(x, F + 1, F + st, z, st < 3 ? QUARTZ : AIR); if (st >= 3) w.set(x, F + st, z, QUARTZ); } else if (st >= 9) w.set(x, F + 9, z, QUARTZ); } if (q == sz - 8 && st >= 0) w.fill(x, F + 2 + Math.min(st, 9), F + 2 + Math.min(st, 9), z, v(Blocks.LIGHT_BLUE_STAINED_GLASS_PANE)); if (q >= sz - 3 && q < sz - 1 && st >= 9) w.set(x, F + 9, z, QUARTZ);
                if (p > sx - 7 && q <= sz - 8) { w.set(x, F + 9, z, QUARTZ); if (p == sx - 6) w.set(x, F + 10, z, v(Blocks.LIGHT_BLUE_STAINED_GLASS_PANE)); } if (fm(p, 6) == 2 && q > 5 && q < sz - 12 && fm(q, 3) != 0) w.set(x, F + 1, z, seat("seat_black", fm(p, 12) == 2 ? EAST : WEST)); return;
            }
            if (k < 0.24) {      // 像 Level 44 那樣空的房間
                w.set(x, F, z, floor); w.fill(x, F + 1, F + 22, z, AIR); boolean e = p == 0 || q == 0 || p == sx - 1 || q == sz - 1; if (e) w.fill(x, F + 1, F + 22, z, pale); if (p == 0 && Math.abs(q - 9) < 2) w.fill(x, F + 1, F + 3, z, AIR); w.set(x, F + 23, z, p == sx / 2 && q == sz / 2 ? LAMP : pale); if (p == sx / 2 && q == sz / 2) w.set(x, F + 7, z, glow(12)); return;
            }
            // 一般病房
            int R = 12, c = fm(p, R), d = fm(q, R), n = fd(p, R), o = fd(q, R); double rk = u(seed, i * 5 + n, j * 5 + o, 7260); int H = 4 + (int) (rk * 3); w.set(x, F, z, rk < 0.4 ? v(Blocks.GREEN_TERRACOTTA) : floor); if (rk < 0.4) w.set(x, F, z, m("green_tile")); w.fill(x, F + 1, F + H, z, AIR); w.set(x, F + H + 1, z, (c == 4 || c == 8) && (d == 4 || d == 8) && rk > 0.12 ? LAMP : m("ceiling_tile"));
            boolean e = c == 0 || d == 0 || p == sx - 1 || q == sz - 1; if (e) { w.fill(x, F + 1, F + H, z, white); w.set(x, F + 2, z, band); boolean dr = c == 0 && d == 6 && p < sx - 1 || d == 0 && c == 6 && q < sz - 1; if (dr) { if (rk < 0.05) exit(w, x, F + 1, z, "white"); else w.fill(x, F + 1, F + 3, z, AIR); } return; }
            if (rk < 0.4) { if (c == 6 && d == 6) w.set(x, F + 1, z, m("op_table")); if (c == 6 && d == 7) w.set(x, F + 1, z, m("op_table")); if (c == 6 && d == 6) w.set(x, F + H, z, BULB); if (c == 9 && (d == 4 || d == 8)) { w.set(x, F + 1, z, v(Blocks.IRON_BLOCK)); w.set(x, F + 2, z, m("med_monitor")); } if (d == 11 && c > 5) { w.set(x, F + 1, z, QUARTZ); if (c == 8) w.set(x, F + 2, z, m("med_monitor")); } if (c == 3 && d == 10) w.set(x, F + 1, z, seat("seat_black", N)); }
            else if (rk < 0.75) { if (c == 3 || c == 8) { if (d == 11) w.set(x, F + 1, z, bed(Blocks.WHITE_BED, S, true)); if (d == 10) w.set(x, F + 1, z, bed(Blocks.WHITE_BED, S, false)); } if ((c == 4 || c == 9) && d == 11) { w.set(x, F + 1, z, QUARTZ); w.set(x, F + 2, z, m("med_monitor")); } if ((c == 6 || c == 11) && d > 8) w.fill(x, F + 1, F + 3, z, v(Blocks.LIGHT_BLUE_STAINED_GLASS_PANE)); }
            else if (rk < 0.9) { if (fm(d, 3) == 1 && c > 2 && c < 10) w.set(x, F + 1, z, seat("seat_blue", N)); if (c == 11 && d == 11) w.set(x, F + 1, z, m("water_cooler")); } else { if (c == 11 || d == 11) w.fill(x, F + 1, F + 2, z, fm(c + d, 3) == 0 ? v(Blocks.BARREL) : m("goods_1")); if (c == 2 && d == 11) w.chest(x, F + 1, z, N, h(seed, x, z, 7261)); }
        }
    }

    /** 512：系統自動生成的一棟房子、一條公路、一片田。標籤還沒撕掉。 */
    static final class L512 extends Kit4 {
        static final int P = 300, Y = F + 20;
        L512() { super("level_512"); }
        static final Kit2.House H = new Kit2.House(20, 16, 2, 4, v(Blocks.WHITE_CONCRETE), v(Blocks.OAK_PLANKS), v(Blocks.DARK_OAK_PLANKS), PANE, LAMP, "living", "kitchen", "bath", "bed", "bed", "bath");
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 150, Y + 1, fd(z, P) * P + 176); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 140, b = fm(z, P) - 150; terr(w, x, z, Y, GRASS, DIRT); double gl = nn(seed, x, z, 30, 7271);
            if (b > 34 && b < 44) { w.set(x, Y, z, m("asphalt")); if (b == 39 && fm(x, 8) < 4) w.set(x, Y, z, v(Blocks.YELLOW_CONCRETE)); if (b == 35 || b == 43) w.set(x, Y, z, WHITE); if (b == 35 && a == 26) { w.fill(x, Y + 1, Y + 2, z, v(Blocks.IRON_BARS)); w.set(x, Y + 3, z, m("type_label_1")); } if (b == 41 && u(seed, fd(x, 60), 0, 7272) < 0.35 && fm(x, 60) == 30) { w.set(x, Y + 1, z, m("paper_person")); w.set(x, Y + 2, z, m("type_label_2")); } return; }
            if (a >= -8 && a < 28 && b >= -7 && b < 34) {
                if (a >= 0 && a < 20 && b >= 0 && b < 16) {      // 房子；地下室是唯一沒寫完的部分
                    house(w, x, z, a, b, Y, H, door("wooden"), seed); int p = a, q = b; w.fill(x, Y - 8, Y - 1, z, m("mill_panel_dark")); boolean e = p == 0 || q == 0 || p == 19 || q == 15; if (!e) w.fill(x, Y - 6, Y - 1, z, AIR); w.set(x, Y - 7, z, gl > 0.5 ? m("no_texture") : m("basement_black"));
                    if (p == 18 && q > 2 && q < 9) { int s = q - 3; w.fill(x, Y - s, Y + 3, z, AIR); w.set(x, Y - s, z, step(Blocks.OAK_STAIRS, N, false)); w.set(x, Y - s - 1, z, PLANK); if (s == 5) w.fill(x, Y - 6, Y - s - 1, z, PLANK); } if (p == 10 && q == 8) w.set(x, Y - 1, z, m("dim_bulb")); if (p == 4 && q == 4) w.set(x, Y - 6, z, m("terminal")); return;
                }
                if (a == 9 && b >= 16) { w.set(x, Y, z, v(Blocks.STONE)); if (b == 17) { } return; } if (a == 13 && b == 17) { w.set(x, Y + 1, z, v(Blocks.OAK_FENCE)); w.set(x, Y + 2, z, m("type_label_0")); return; }
                if (b > 19) { if (fm(a, 3) != 0) { double k = u(seed, x, z, 7273); w.set(x, Y + 1, z, v(k < 0.2 ? Blocks.POPPY : k < 0.4 ? Blocks.CORNFLOWER : k < 0.6 ? Blocks.OXEYE_DAISY : k < 0.8 ? Blocks.ORANGE_TULIP : Blocks.ALLIUM)); } else w.set(x, Y, z, GRAVEL); } return;
            }
            if (b > 44 && b < 60 && a > 40 && a < 70) { int p = fm(a - 41, 10), q = b - 46; if (p < 7 && q >= 0 && q < 7) { int k = Math.min(p, 6 - p); if (q > 0) { w.set(x, Y + 1 + k, z, m("tent_cloth")); if (k == 3) w.set(x, Y + 4, z, m("tent_cloth")); } if (p == 3 && q == 4) w.set(x, Y + 1, z, LANTERN); } if (p == 8 && q == 9) { w.set(x, Y + 1, z, m("paper_person")); w.set(x, Y + 2, z, m("type_label_2")); } return; }      // 前哨_實例_1
            if (b < -10 && b > -120) { boolean path = fm(a, 24) < 2; if (path) { w.set(x, Y, z, DIRT); return; } w.set(x, Y, z, v(Blocks.FARMLAND)); BlockState crop = v(Blocks.WHEAT).setValue(net.minecraft.world.level.block.CropBlock.AGE, 7); if (gl > 0.72) { w.set(x, Y, z, m("no_texture")); return; } if (fm(b, 9) == 0) w.set(x, Y, z, WATER); else w.set(x, Y + 1, z, crop); return; }
            if (gl > 0.8) { w.set(x, Y, z, m("no_texture")); if (gl > 0.86) w.fill(x, Y + 1, Y + 1 + (int) ((gl - 0.86) * 120), z, m("glitch_noise")); return; } if (u(seed, x, z, 7274) < 0.12) w.set(x, Y + 1, z, v(Blocks.SHORT_GRASS)); if (b > 70 || b < -124) Outdoor2.tree(w, x, z, Y, 16, 8, 0.4, Blocks.OAK_LOG, leaf(Blocks.OAK_LEAVES), seed, 7275, (s, t) -> { int bb = fm(t, P) - 150; return bb > 76 || bb < -128 ? Y : -60; });
        }
    }

    /** 土星五號：發射塔台 39B，四條一百公尺寬的水泥路往外延伸到看不見。火箭裡有燃料艙、住處和控制室。 */
    static final class L515 extends Kit4 {
        static final int P = 1600, Y = F + 12, PAD = Y + 9;
        L515() { super("level_515"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 800, Y + 1, fd(z, P) * P + 800 + 150); }
        static int radius(int h) { return h < 0 ? 0 : h < 52 ? 9 : h < 56 ? 8 : h < 88 ? 7 : h < 92 ? 6 : h < 112 ? 5 : h < 124 ? Math.max(3, 5 - (h - 112) / 5) : h < 138 ? 1 : 0; }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 800, b = fm(z, P) - 800, ax = Math.abs(a), az = Math.abs(b); double r = Math.hypot(a, b); terr(w, x, z, Y, GRASS, DIRT); boolean road = Math.min(ax, az) < 50;
            if (road) { w.set(x, Y, z, m("concrete_floor")); int t = ax < 50 && az >= 50 ? a : b, o = ax < 50 && az >= 50 ? b : a; if (Math.max(ax, az) > 50) { if (Math.abs(t) == 49) w.set(x, Y, z, WHITE); if (Math.abs(t) > 10 && Math.abs(t) < 26 && fm(t, 2) == 0) w.set(x, Y, z, GRAVEL); if (Math.abs(t) == 46 && fm(o, 40) == 0) { w.fill(x, Y + 1, Y + 9, z, v(Blocks.IRON_BARS)); w.set(x, Y + 10, z, SEA); } } else if (fm(a, 10) == 0 || fm(b, 10) == 0) w.set(x, Y, z, GRAY); }
            else { double k = u(seed, x, z, 7281); if (nn(seed, x, z, 60, 7282) < 0.28) { w.fill(x, Y - 1, Y, z, WATER); w.set(x, Y - 2, z, MUD); if (k < 0.1) w.set(x, Y + 1, z, v(Blocks.LILY_PAD)); return; } if (k < 0.3) w.set(x, Y + 1, z, v(Blocks.SHORT_GRASS)); return; }
            // 組裝大樓：遠遠立在路的盡頭
            int va = a, vb = b + 420; if (Math.abs(va) < 48 && Math.abs(vb) < 40) { vab(w, x, z, va, vb, seed); return; }
            if (ax > 26 || az > 32 || Math.abs(b) > 26 && ax > 26) return;
            // 發射台：履帶、平台
            boolean plat = ax <= 25 && az <= 25; if (plat) { boolean leg = ax > 14 && az > 14; if (leg) w.fill(x, Y + 1, PAD - 3, z, fm(a, 3) == 0 ? GRAY : m("oily_steel")); w.fill(x, PAD - 2, PAD, z, ax == 25 || az == 25 ? m("hazard_stripe") : GRAY); w.set(x, PAD, z, ax == 25 || az == 25 ? m("hazard_stripe") : m("deck_plate")); if (r < 8.5 && r > 0) { w.fill(x, PAD - 2, PAD, z, AIR); if (r < 7) w.set(x, Y, z, v(Blocks.MAGMA_BLOCK)); } if ((ax == 25 || az == 25) && !(Math.abs(a) < 2)) w.set(x, PAD + 1, z, IRON); }
            if (Math.abs(b) == 26 && Math.abs(a) < 1) { w.fill(x, Y + 1, PAD + 1, z, ladder(b > 0 ? S : N)); return; } if (!plat) return;
            // 紅色塔架（西側）：樓層＋梯子＋擺臂
            int ta = a + 18; if (ta >= -5 && ta <= 5 && Math.abs(b) <= 5) { int H = 132; boolean leg = Math.abs(ta) == 5 && Math.abs(b) == 5, edge = Math.abs(ta) == 5 || Math.abs(b) == 5; for (int y = PAD + 1; y <= PAD + H; y++) { int l = fm(y - PAD, 11); if (l == 0) w.set(x, y, z, edge ? m("gantry_red") : m("metal_grating")); else if (leg) w.set(x, y, z, m("gantry_red")); else if (edge && (l == Math.abs(ta == 5 || ta == -5 ? b : ta) + 5 || l == 5 - Math.abs(ta == 5 || ta == -5 ? b : ta) + 5)) w.set(x, y, z, m("gantry_red")); else if (edge && l == 1 && !(ta == 5 && Math.abs(b) < 2)) w.set(x, y, z, IRON); }
                if (ta == -4 && b == 0) w.fill(x, PAD + 1, PAD + H, z, m("gantry_red")); if (ta == -3 && b == 0) w.fill(x, PAD + 1, PAD + H + 1, z, ladder(EAST)); if (ta == 0 && b == 3) for (int y = PAD + 10; y < PAD + H; y += 11) w.set(x, y, z, m("work_lamp")); if (ta == 0 && b == 0) w.fill(x, PAD + H, PAD + H + 14, z, v(Blocks.RED_CONCRETE)); return; }
            if (a > -13 && a < 0 && Math.abs(b) <= 2 && r > 4) for (int l : new int[]{11, 55, 77, 110}) if (r > radius(l)) { w.set(x, PAD + l, z, m("metal_grating")); if (Math.abs(b) == 2) w.fill(x, PAD + l + 1, PAD + l + 1, z, IRON); w.fill(x, PAD + l - 1, PAD + l - 1, z, m("gantry_red")); }
            // 火箭本體
            for (int hgt = -5; hgt < 0; hgt++) if (Math.hypot(ax - 5, az - 5) < 2.6 + -hgt * 0.35 || r < 2.6 - hgt * 0.35) w.set(x, PAD + 2 + hgt + 2, z, v(Blocks.POLISHED_BLACKSTONE)); if (r < 10 && r > 8.4 && (ax < 2 || az < 2)) { }
            for (int h = 3; h < 140; h++) { int R = radius(h - 3); if (R == 0 && r > 0.5) break; double e = R + 0.5; if (r >= e) { if ((ax == 0 || az == 0) && h < 16 && r < 14 - h / 3.0 && r >= e && h > 3) w.set(x, PAD + h, z, WHITE); continue; } boolean shell = r >= e - 1.1; int k = h - 3; BlockState skin = k < 4 || k > 47 && k < 56 || k > 85 && k < 91 ? BLACK : (k > 12 && k < 30 || k > 60 && k < 70) && (a > 0) == (b > 0) ? BLACK : m("rocket_white"); w.set(x, PAD + h, z, shell ? skin : AIR); }
            if (r < 8 && r >= 0) inside(w, x, z, a, b, r, seed);
        }

        private void inside(Writer w, int x, int z, int a, int b, double r, long seed) {
            int[] fl = {11, 22, 33, 44, 55, 66, 77, 110}; for (int l : fl) { if (r < radius(l - 3) - 0.6) w.set(x, PAD + l, z, m("deck_plate")); }
            if (b == 0 && a < 0 && r > 4) for (int l : new int[]{11, 55, 77, 110}) if (r >= radius(l - 2) - 1.2) w.fill(x, PAD + l + 1, PAD + l + 3, z, AIR);
            // 燃料艙：油箱和電線
            if (Math.hypot(Math.abs(a) - 3.5, Math.abs(b) - 3.5) < 2.2) w.fill(x, PAD + 12, PAD + 20, z, m("engine_yellow")); if (r < 2) { w.fill(x, PAD + 4, PAD + 10, z, m("cable_mass")); } if (r > 6 && r < 7.6 && fm(a * 3 + b, 5) == 0) w.fill(x, PAD + 12, PAD + 14, z, m("gauge_panel")); if (a == 6 && b == 0) w.chest(x, PAD + 12, z, WEST, h(seed, x, z, 7283));
            // 住處：床靠牆、中央一座爐子
            for (int l : new int[]{22, 33, 44, 55, 66}) { double e = radius(l - 1); if (r > e - 2.4 && r < e - 1 && fm(a * 2 + b * 3, 5) < 2 && !(b == 0 && a < 0)) w.set(x, PAD + l + 1, z, m("old_mattress")); if (l == 55 && r < 2) w.fill(x, PAD + l + 1, PAD + l + 2, z, a == 0 && b == 1 ? v(Blocks.FURNACE).setValue(net.minecraft.world.level.block.FurnaceBlock.LIT, true).setValue(net.minecraft.world.level.block.FurnaceBlock.FACING, S) : v(Blocks.BRICKS)); if (a == 2 && b == 3) w.set(x, PAD + l + 5, z, HUNG); if (a == 2 && b == 3) w.fill(x, PAD + l + 6, PAD + l + 6, z, CHAIN); }
            if (a == 0 && b == -3) w.fill(x, PAD + 12, PAD + 77, z, m("rusty_pipes")); if (a == 0 && b == -2) w.fill(x, PAD + 12, PAD + 78, z, ladder(S));
            // 控制室
            if (r < 5 && r > 2.6) { w.fill(x, PAD + 111, PAD + 112, z, b == 0 && a < 0 ? AIR : fm(a + b, 2) == 0 ? m("radar_screen") : m("gauge_panel")); } if (a == 0 && b == 0) { w.set(x, PAD + 111, z, seat("launch_seat", EAST)); w.set(x, PAD + 115, z, m("red_bulb")); } if (r < 6 && r > 4 && a > 0 && fm(b, 2) == 0) w.set(x, PAD + 78, z, m("server_rack"));
        }

        private void vab(Writer w, int x, int z, int a, int b, long seed) {
            int H = 150, top = Y + H; int p = a + 47, q = b + 39; boolean e = p == 0 || q == 0 || p == 94 || q == 78, door = q == 78 && Math.abs(a) < 13, back = q == 0 && Math.abs(a) < 13; w.set(x, top, z, v(Blocks.LIGHT_GRAY_CONCRETE)); if (e) { w.fill(x, Y + 1, top, z, fm(a, 24) < 2 ? GRAY : m("vab_panel")); if (door || back) w.fill(x, Y + 1, Y + 120, z, AIR); if ((door || back) && fm(a, 13) == 0) w.fill(x, Y + 105, Y + 120, z, GRAY); return; }
            boolean bay = Math.abs(a) < 24; w.set(x, Y, z, bay ? m("concrete_floor") : m("warehouse_concrete")); if (bay) { if (fm(b, 13) == 0 && Math.abs(a) == 12) w.set(x, Y + H - 1, z, SEA); if (fm(b, 13) == 0 && Math.abs(a) == 12) w.set(x, Y + 12, z, glow(13)); return; }
            for (int f = 0; f < 15; f++) { int y = Y + f * 10; boolean in = Math.abs(a) == 24; w.set(x, y, z, m("metal_grating")); if (in) { w.set(x, y + 1, z, IRON); continue; } int c = fm(a, 24), k = Math.abs(a) - 24; double u = u(seed, f, fd(b, 13) * 2 + (a > 0 ? 1 : 0), 7284); if (k == 9 && fm(b, 13) == 6) w.set(x, y + 9, z, LAMP); if (fm(b, 13) == 0 && k > 4) w.fill(x, y + 1, y + 9, z, m("vab_panel")); if (k == 20 && fm(b, 13) > 2 && fm(b, 13) < 10 && u < 0.6) w.fill(x, y + 1, y + 3, z, u < 0.2 ? m("goods_0") : u < 0.4 ? v(Blocks.BARREL) : m("old_machine")); if (k == 14 && fm(b, 13) == 6 && u > 0.6) w.set(x, y + 1, z, m("old_mattress")); if (k == 16 && fm(b, 13) == 3 && u > 0.92) w.chest(x, y + 1, z, S, h(seed, x, z + f, 7285)); }
            if (Math.abs(a) == 28 && b == 0) w.fill(x, Y + 1, Y + 141, z, ladder(a > 0 ? WEST : EAST)); if (Math.abs(a) == 29 && b == 0) w.fill(x, Y + 1, Y + 141, z, m("vab_panel"));
            if (Math.abs(a) >= 33 && Math.abs(a) <= 41 && Math.abs(b) == 36) { w.fill(x, Y + 1, Y + 9, z, m("vab_panel")); if (fm(Math.abs(a), 4) == 1) exit(w, x, Y + 1, z, "elevator"); }
        }
    }

    /** 倉庫：一條叫「管道」的主廊道，連著三十扇捲門的裝卸區、貨櫃堆成的船塢，還有沒人走完過的倉庫。 */
    static final class L520 extends Kit4 {
        static final int X = 620, Z = 260; static final String[] C = {"blue", "green", "yellow", "red"};
        L520() { super("level_520"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, X) * X + 30, F + 1, fd(z, Z) * Z + 4); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, X), b = fm(z, Z); w.fill(x, F - 6, F + 48, z, m("warehouse_concrete")); w.set(x, F, z, m("concrete_floor"));
            if (b < 12) {      // 管道
                w.fill(x, F + 1, F + 9, z, AIR); if ((b == 0 || b == 11) && fm(a, 10) < 2) w.fill(x, F + 1, F + 9, z, m("cream_wall")); w.set(x, F + 10, z, fm(a, 8) < 3 && (b == 3 || b == 8) ? LAMP : m("ceiling_vent")); if (b == 1 || b == 10) w.set(x, F, z, v(Blocks.YELLOW_CONCRETE)); if (b == 2 && fm(a, 10) < 4 && u(seed, fd(x, 10), 0, 7291) < 0.35) w.fill(x, F + 1, F + 1 + ri(seed, x, z, 7292, 2), z, m("pallet_boxes")); if (b == 11 && fm(a, 50) == 24) { w.set(x, F + 4, z, m("bay_sign")); } return;
            }
            if (a < 170 && b < 130) { yard(w, x, z, a, b - 12, seed); return; } if (a >= 176 && a < 300 && b < 74) { dock(w, x, z, a - 176, b - 12, seed); return; }
            // 倉庫：高得看不到頂的貨架
            int aa = a, bb = b < 130 && a < 176 ? -1 : b - 12; if (bb < 0) return; int cx = fd(aa, 62), cz = fd(bb, 62), p = fm(aa, 62), q = fm(bb, 62); if (a >= 170 && a < 300 && b < 74) return; double k = u(seed, fd(x, X) * 10 + cx, fd(z, Z) * 4 + cz, 7293); int H = k < 0.4 ? 40 : k < 0.75 ? 20 : 9; boolean e = p == 0 || q == 0 || p == 61 || q == 61;
            if (e) { boolean dr = Math.abs((p == 0 || p == 61 ? q : p) - 31) < 3; if (dr) { w.fill(x, F + 1, F + 5, z, AIR); w.set(x, F + 6, z, m("hazard_stripe")); } else if (Math.abs((p == 0 || p == 61 ? q : p) - 31) == 4) w.set(x, F + 3, z, m("bay_sign")); return; }
            w.fill(x, F + 1, F + H, z, AIR); boolean dark = k > 0.86 || k < 0.06; if (fm(p, 12) == 6 && fm(q, 10) == 5 && !dark) { w.set(x, F + H, z, LAMP); if (H > 12) w.set(x, F + 10, z, glow(11)); }
            if (k < 0.75) { int s = fm(p, 12); boolean ail = fm(q, 20) < 3; if (s < 3 && !ail && q > 3 && q < 58 && p > 3) { int lv = (H - 4) / 5; for (int l = 0; l < lv; l++) { int y = F + 1 + l * 5; boolean post = fm(q, 5) == 0; if (post) { w.fill(x, y, y + 4, z, v(s == 1 ? Blocks.AIR : Blocks.ORANGE_CONCRETE)); if (s == 1) w.set(x, y + 4, z, v(Blocks.ORANGE_CONCRETE)); } else { w.set(x, y + 4, z, m("metal_grating")); double g = u(seed, fd(x, 3) * 7 + l, fd(z, 5), 7294); int n = g < 0.25 ? 0 : 1 + (int) (g * 3); if (n > 0) w.fill(x, y, y + Math.min(3, n) - 1, z, g < 0.6 ? m("pallet_boxes") : m("goods_" + (int) (g * 5))); } } if (s == 1 && q == 21 && k < 0.3) w.chest(x, F + 1, z, S, h(seed, x, z, 7295)); } }
            else { double g = u(seed, fd(x, 4), fd(z, 4), 7296); if (fm(p, 4) != 0 && fm(q, 4) != 0 && g < 0.4 && Math.abs(p - 31) > 3 && Math.abs(q - 31) > 3) w.fill(x, F + 1, F + 1 + (int) (g * 8), z, m("pallet_boxes")); }
        }

        /** 船塢：三層貨櫃住宅、棧橋、盆栽。 */
        private void yard(Writer w, int x, int z, int a, int b, long seed) {
            int H = 34; boolean e = a == 0 || a == 169 || b == 0 || b == 117; if (e) { if (b == 0 && Math.abs(a - 84) < 7) w.fill(x, F + 1, F + 8, z, AIR); return; } w.fill(x, F + 1, F + H, z, AIR); w.set(x, F + H + 1, z, fm(a, 9) == 4 && fm(b, 3) != 0 ? SEA : m("ceiling_vent")); if (fm(a, 14) == 0) w.set(x, F + H, z, WHITE); if (fm(a, 18) == 9 && fm(b, 18) == 9) w.set(x, F + 14, z, glow(13));
            int U = 34, V = 24, i = fd(a, U), j = fd(b, V), p = fm(a, U), q = fm(b, V); w.set(x, F, z, m("concrete_floor")); if (Math.abs(a - 84) < 8 || i > 4 || j > 4 || a > 168) { if (fm(b, 14) == 7 && Math.abs(a - 84) == 6) { w.set(x, F + 1, z, v(Blocks.TERRACOTTA)); w.fill(x, F + 2, F + 4, z, v(Blocks.OAK_LOG)); w.fill(x, F + 5, F + 7, z, leaf(Blocks.OAK_LEAVES)); } if (Math.abs(a - 84) < 2 && b == 56) w.set(x, F + 1, z, seat("seat_green", N)); return; }
            if (p < 6 || q < 6) return; int c = p - 6, d = q - 6, bx = c < 14 ? 0 : 1, cc = fm(c, 14), row = d < 9 ? 0 : 1, dd = fm(d, 9);
            for (int l = 0; l < 3; l++) { int y = F + 1 + l * 5; double k = u(seed, i * 9 + bx + fd(x, 620) * 31, j * 9 + row * 3 + l, 7297); if (k < 0.12 + l * 0.16) { if (l > 0 && dd < 7) { } continue; } BlockState s = m("container_" + C[(int) (k * 997) % 4]); boolean ew = cc == 0 || cc == 13 || dd == 0 || dd == 6; if (dd > 6) { if (l > 0) { w.set(x, y - 1, z, m("metal_grating")); if (dd == 8) w.set(x, y, z, IRON); } continue; }
                w.set(x, y, z, ew ? s : m("wood_slat")); w.set(x, y + 4, z, s); if (ew) { w.fill(x, y, y + 4, z, s); if (dd == 6 && (cc == 3 || cc == 4)) w.fill(x, y + 1, y + 2, z, AIR); if (dd == 6 && cc > 6 && cc < 11) w.fill(x, y + 2, y + 3, z, PANE); if (dd == 6 && cc == 5 && k > 0.8) w.set(x, y + 3, z, m("shop_sign")); continue; } w.fill(x, y + 1, y + 3, z, AIR);
                if (cc == 7 && dd == 3) w.set(x, y + 4, z, LAMP); if (cc == 12 && dd == 1) w.set(x, y + 1, z, bed(Blocks.BROWN_BED, N, true)); if (cc == 12 && dd == 2) w.set(x, y + 1, z, bed(Blocks.BROWN_BED, N, false)); if (cc == 1 && dd < 4) w.fill(x, y + 1, y + 2, z, v(Blocks.BOOKSHELF)); if (cc == 8 && dd == 1) w.set(x, y + 1, z, m("table_wood")); if (cc == 7 && dd == 1) w.set(x, y + 1, z, seat("seat_wood", EAST)); if (cc == 2 && dd == 5 && k > 0.93) w.chest(x, y + 1, z, N, h(seed, x, z + l, 7298)); }
            if (row == 0 && dd == 7 && c >= 8 && c < 13) { int s = c - 8; w.set(x, F + 1 + s, z, step(Blocks.STONE_STAIRS, EAST, false)); w.fill(x, F + 2 + s, F + 6, z, AIR); if (s > 0) w.set(x, F + s, z, m("oily_steel")); }
        }

        /** 裝卸區：北牆三十扇捲門。 */
        private void dock(Writer w, int x, int z, int a, int b, long seed) {
            boolean e = a == 0 || a == 123 || b == 0 || b == 61; if (e && b != 61) { if (b == 0 && Math.abs(a - 62) < 8) w.fill(x, F + 1, F + 7, z, AIR); return; } if (b == 61) { int c = fm(a, 8); if (c > 1 && c < 7 && a > 2 && a < 122) { w.fill(x, F + 1, F + 6, z, m("roller_door")); if (c == 4) exit(w, x, F + 1, z, "metal"); } else { w.fill(x, F + 1, F + 7, z, WHITE); w.set(x, F + 5, z, v(Blocks.YELLOW_CONCRETE)); } return; }
            w.fill(x, F + 1, F + 13, z, AIR); w.set(x, F + 14, z, fm(a, 12) == 6 && fm(b, 6) < 4 ? LAMP : m("ceiling_vent")); if (fm(a, 12) == 6 && fm(b, 12) == 6) w.set(x, F + 8, z, glow(12)); if (b > 40) { if (fm(a, 8) == 1 && b > 57) w.fill(x, F + 1, F + 2, z, v(Blocks.YELLOW_CONCRETE)); int c = fm(a, 24), d = b - 44; if (c > 8 && c < 13 && d >= 0 && d < 5 && a < 100) { if (d < 3) { w.set(x, F + 1, z, c == 9 || c == 12 ? m("tire") : v(Blocks.YELLOW_CONCRETE)); if (d == 2 && (c == 9 || c == 12)) w.fill(x, F + 2, F + 4, z, IRON); } else if (c == 9 || c == 12) w.set(x, F + 1, z, half(Blocks.SMOOTH_STONE_SLAB, false)); } return; }
            double g = u(seed, fd(x, 5), fd(z, 5), 7299); if (fm(a, 5) > 0 && fm(b, 5) > 0 && fm(fd(b, 5), 3) != 1 && Math.abs(a - 62) > 5 && g < 0.6) w.fill(x, F + 1, F + 1 + (int) (g * 7), z, m("pallet_boxes")); if (a == 3 && b == 3) w.chest(x, F + 1, z, S, h(seed, x, z, 7300));
        }
    }

    /** 後室機器人科技總部：沒有頂也沒有底的鋼鐵大樓，每一層都塞滿科技垃圾，窗外是虛空。 */
    static final class L522 extends Kit4 {
        static final int P = 260, W = 214, FH = 9;
        L522() { super("level_522"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 107, 6 + 4 * FH + 1, fd(z, P) * P + 7); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P), b = fm(z, P); if (a >= W || b >= W) return; boolean edge = a == 0 || b == 0 || a == W - 1 || b == W - 1; int k0 = (int) u(seed, 0, 0, 1);
            for (int f = 0; f < 26; f++) {
                int y = 6 + f * FH, top = Math.min(y + FH - 1, 254); if (y > 250) break; w.set(x, y, z, m("metal_grating")); w.set(x, y - 1, z, u(seed, x + f * 77, z, 7301) < 0.4 ? m("cable_mass") : m("oily_steel")); if (edge) { int o = a == 0 || a == W - 1 ? b : a; w.fill(x, y + 1, top, z, m("industrial_panel")); if (fm(o, 12) > 3 && fm(o, 12) < 8 && fm(f * 5 + fd(o, 12), 3) == 0) w.fill(x, y + 2, y + 4, z, v(Blocks.TINTED_GLASS)); continue; }
                int cw = 13 + fm(f * 5, 9), cz = 15 + fm(f * 7, 8), i = fd(a, cw), j = fd(b, cz), p = fm(a, cw), q = fm(b, cz); long s = seed + f * 131L; double k = u(s, i + fd(x, P) * 40, j + fd(z, P) * 40, 7302); boolean mn = Math.abs(b - 7) < 3 || Math.abs(a - 107) < 3;
                if (Math.abs(a - 107) < 3 && Math.abs(b - 107) < 4) { if (a == 105 && b == 107) w.fill(x, y - 1, top, z, m("industrial_panel")); else if (a == 106 && b == 107) w.fill(x, y - 1, top, z, ladder(EAST)); continue; }
                if (mn) { if (a == 107 && b == W - 2 && fm(f, 3) == 0) { w.set(x, y + 4, z, SIGN); exit(w, x, y + 1, z, "elevator"); } if (fm(a + b, 9) == 4 && (Math.abs(b - 7) < 1 || Math.abs(a - 107) < 1) && k < 0.8) w.set(x, y + FH - 2, z, BULB); if ((b == 5 || a == 105) && u(s, x, z, 7303) < 0.35) w.fill(x, y + 1, y + 1 + ri(s, x, z, 7304, 3), z, m("tech_junk")); if (fm(a, 9) == 0 && b == 10 || fm(b, 9) == 0 && a == 110) w.fill(x, y + 5, y + 7, z, m("rusty_pipes")); continue; }
                boolean e = p == 0 || q == 0; if (e) { int o = p == 0 ? q : p; boolean dr = Math.abs(o - 7) < 2; w.fill(x, y + 1, top, z, u(s, x + z, i * 3 + j, 7305) < 0.3 ? m("tech_junk") : m("industrial_panel")); if (dr) { w.fill(x, y + 1, y + 3, z, AIR); if (k < 0.022 && o == 7 && p == 0) { w.set(x, y + 4, z, SIGN); exit(w, x, y + 1, z, "metal"); } } continue; }
                double n = nn(s, x, z, 5, 7306); int t = Math.abs(p - 7) < 2 || Math.abs(q - 7) < 2 ? 0 : n > 0.52 ? 1 + (int) ((n - 0.52) * 18) : 0; if (t > 0) w.fill(x, y + 1, y + Math.min(6, t), z, u(s, x, z, 7307) < 0.7 ? m("tech_junk") : m("cable_mass")); if (u(s, x, z, 7308) < 0.05) w.fill(x, y + 5, y + 7, z, CHAIN); if (p == 7 && q == 7) w.set(x, y + FH - 2, z, k < 0.25 ? m("red_bulb") : k < 0.6 ? BULB : m("work_lamp"));
                if (k > 0.8 && p == 3) { double g = Math.hypot(q - 7, 0); for (int yy = 1; yy < 8; yy++) if (gear(q - 7, yy - 4, 4.4, 9)) w.set(x, y + yy, z, m("gear_plate")); if (q == 7) w.set(x, y + 4, z, m("clock_dial")); } if (k > 0.6 && k < 0.66 && p == 2 && q == 2) w.chest(x, y + 1, z, S, h(s, x, z, 7309)); if (k < 0.2 && p == cw - 1 && q > 2 && q < 9) w.fill(x, y + 1, y + 3, z, m("server_rack"));
            }
        }
    }

    private FiveHundreds1() {}
}
