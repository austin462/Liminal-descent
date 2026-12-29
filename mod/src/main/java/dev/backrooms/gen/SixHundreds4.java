package dev.backrooms.gen;

import static dev.backrooms.gen.G.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** Level 678–700。 */
final class SixHundreds4 {
    /** 大墓都：六百英畝的山丘和墳，永遠的日落。只有一座教堂和一扇主門。 */
    static final class L678 extends Kit4 {
        static final int P = 1500, E = 690, Y = F + 20;
        L678() { super("level_678"); }
        static int g(long s, int a, int b, int x, int z) { double d = Math.hypot(a, b - E + 60); return Y + (int) (Math.min(1, Math.max(0, (d - 44) / 70)) * (nn(s, x, z, 130, 8000) * 34 + nn(s, x, z, 40, 8001) * 7)); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 750, sz = fd(z, P) * P + 750 + E - 22; return at(sx, g(seed, 0, E - 22, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 750, b = fm(z, P) - 750, m = Math.max(Math.abs(a), Math.abs(b)); double k = u(seed, x, z, 8002); if (m > E + 2) return; int g = g(seed, a, b, x, z); terr(w, x, z, g, GRASS, DIRT);
            if (m >= E) { if (b > 0 && Math.abs(a) < 4 && m == E) { if (Math.abs(a) == 3) w.fill(x, g + 1, g + 6, z, v(Blocks.STONE_BRICKS)); else if (a == 0) exit(w, x, g + 1, z, "metal"); else w.fill(x, g + 1, g + 5, z, m("mesh_fence")); if (Math.abs(a) < 3) w.set(x, g + 6, z, v(Blocks.IRON_BARS)); if (a == 0) w.fill(x, g + 3, g + 5, z, m("mesh_fence")); } else if (m == E) { w.fill(x, g + 1, g + 3, z, m("mesh_fence")); w.set(x, g + 4, z, m("barbed_wire")); } return; }
            int p = a + 34, q = b - (E - 92); if (p >= -14 && q >= -1 && p <= 14 && q <= 46) {      // 主門旁的教堂
                w.fill(x, Y + 1, Y + 50, z, AIR); w.set(x, Y, z, BRICK); int o = Math.abs(p); if (q >= 36 && o < 6 && q < 46) { boolean e = o == 5 || q == 36 || q == 45; int top = Y + 34; if (e) { w.fill(x, Y + 1, top, z, m("chapel_stone")); if (q == 45 && o < 2 || q == 36 && o < 4) w.fill(x, Y + 1, Y + 6, z, AIR); if (o < 2 && q == 45 || o == 5 && Math.abs(q - 40) < 2) w.fill(x, Y + 26, Y + 31, z, v(Blocks.IRON_BARS)); if (q == 45 && o == 0) exit(w, x, Y + 1, z, "wooden"); } w.fill(x, top + 1, top + 1 + Math.max(0, 12 - 2 * Math.max(o, Math.abs(q - 40))), z, v(Blocks.DEEPSLATE_TILES)); return; }
                if (q >= 0 && q < 37 && o < 13) { int top = Y + 13 + (13 - o); boolean e = o == 12 || q == 0; w.set(x, top, z, k < 0.03 ? AIR : v(Blocks.DEEPSLATE_TILES)); if (e || q == 36) { w.fill(x, Y + 1, top - 1, z, m("chapel_stone")); if (o == 12 && fm(q, 7) > 2 && fm(q, 7) < 6) for (int y = Y + 4; y < Y + 11; y++) w.set(x, y, z, v(new Block[]{Blocks.RED_STAINED_GLASS, Blocks.BLUE_STAINED_GLASS, Blocks.YELLOW_STAINED_GLASS, Blocks.PURPLE_STAINED_GLASS}[ri(seed, x + y * 3, z, 8003, 4)])); if (q == 0 && o < 5) for (int y = Y + 5; y < Y + 16 - o; y++) w.set(x, y, z, v(new Block[]{Blocks.RED_STAINED_GLASS, Blocks.BLUE_STAINED_GLASS, Blocks.LIGHT_BLUE_STAINED_GLASS, Blocks.YELLOW_STAINED_GLASS}[ri(seed, fd(p, 2) + y, fd(y, 2), 8004, 4)])); return; } if (q < 8) { w.set(x, Y + 1, z, m("chapel_stone")); if (q == 4 && o < 3) w.set(x, Y + 2, z, QUARTZ); if (q == 6 && p == 6) w.set(x, Y + 2, z, v(Blocks.LECTERN)); if (q == 2 && p == 9) w.chest(x, Y + 2, z, S, h(seed, x, z, 8005)); } else if (fm(q, 3) == 0 && o > 1 && o < 10) w.set(x, Y + 1, z, stairs(Blocks.SPRUCE_STAIRS, S)); if (o == 11 && k < 0.1) w.set(x, Y + 11, z, v(Blocks.COBWEB)); if (fm(q, 10) == 5 && o == 6) { w.fill(x, Y + 10, top - 1, z, CHAIN); w.set(x, Y + 9, z, m("dead_light")); } return; } if (o < 2 && q == 46) w.set(x, Y, z, GRAVEL); return; }
            boolean path = Math.abs(a - (int) (Math.sin(b / 90.0) * 40)) < 3 && b < E - 60 || Math.abs(b - (int) (Math.sin(a / 110.0) * 50)) < 3 || Math.abs(a) < 3 && b >= E - 60; if (path) { w.set(x, g, z, k < 0.6 ? GRAVEL : COARSE); return; }
            Outdoor2.Ground gg = (s, t) -> { int c = fm(s, P) - 750, d = fm(t, P) - 750; return Math.max(Math.abs(c), Math.abs(d)) > E - 8 || Math.abs(c - (int) (Math.sin(d / 90.0) * 40)) < 5 || d > E - 110 && Math.abs(c) < 60 ? -60 : g(seed, c, d, s, t); }; boolean yew = nn(seed, x, z, 90, 8006) > 0.55; if (Outdoor2.tree(w, x, z, g, 16, 15, 0.6, yew ? Blocks.DARK_OAK_LOG : Blocks.OAK_LOG, leaf(yew ? Blocks.DARK_OAK_LEAVES : Blocks.OAK_LEAVES), seed, 8007, gg)) return;
            // 一排一排的墳；後半段的墓是空的
            int cx = fd(x, 5), cz = fd(z, 7), c = fm(x, 5), d = fm(z, 7); double t = u(seed, cx, cz, 8008), dn = nn(seed, x, z, 60, 8009); int fx = fd(x, 70), fz = fd(z, 70); if (dn > 0.3 && t < 0.72) { if (d == 1 && c > 0 && c < 4) { if (t < 0.12) { if (c == 2) w.fill(x, g + 1, g + 5, z, v(Blocks.STONE_BRICK_WALL)); } else if (t < 0.42) { if (c < 3) w.fill(x, g + 1, g + (t < 0.25 ? 1 : 2), z, m("old_headstone")); } else if (c == 2) w.fill(x, g + 1, g + 1 + (t < 0.55 ? 1 : 0), z, t < 0.5 ? v(Blocks.COBBLESTONE_WALL) : m("blank_epitaph")); return; } if (d > 1 && d < 5 && c > 0 && c < 4) { if (b < -E / 2 && t < 0.3) { w.fill(x, g - 3, g, z, AIR); if (d == 4 && c == 3) w.fill(x, g - 2, g, z, AIR); return; } w.set(x, g, z, t < 0.3 ? COARSE : GRASS); return; } }
            if (u(seed, fx, fz, 8010) < 0.12) { int p2 = fm(x, 70) - 30, q2 = fm(z, 70) - 30; if (Math.abs(p2) < 6 && Math.abs(q2) < 6) { int o = Math.max(Math.abs(p2), Math.abs(q2)); if (o == 5) w.set(x, g + 1, z, v(Blocks.IRON_BARS)); if (o == 0) w.fill(x, g + 1, g + 9, z, v(Blocks.POLISHED_ANDESITE)); return; } } if (k < 0.3) w.set(x, g + 1, z, v(Blocks.SHORT_GRASS));
        }
    }

    /** 積疑成惑：灰樹林裡三座互不信任的前哨站：觀察者、燈塔、回聲。 */
    static final class L682 extends Kit4 {
        static final int P = 900, Y = F + 22;
        L682() { super("level_682"); }
        static final int[][] BASE = {{0, -230}, {-210, 130}, {210, 130}};
        static double base(int a, int b) { double m = 1e9; for (int[] c : BASE) m = Math.min(m, Math.max(Math.abs(a - c[0]), Math.abs(b - c[1]))); return m; }
        static int g(long s, int a, int b, int x, int z) { return Y + (int) (Math.min(1, Math.max(0, (base(a, b) - 34) / 40)) * (nn(s, x, z, 80, 8020) * 20 + nn(s, x, z, 24, 8021) * 5)); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 450, sz = fd(z, P) * P + 450; return at(sx, g(seed, 0, 0, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 450, b = fm(z, P) - 450, g = g(seed, a, b, x, z); double k = u(seed, x, z, 8022), cr = nn(seed, x, z, 30, 8023); terr(w, x, z, g, k < 0.4 ? COARSE : m("ash_grass"), DIRT); int bi = -1; for (int i = 0; i < 3; i++) if (Math.max(Math.abs(a - BASE[i][0]), Math.abs(b - BASE[i][1])) < 34) bi = i;
            if (bi >= 0) { camp(w, x, z, a - BASE[bi][0], b - BASE[bi][1], bi, k, seed); return; }
            // 砲火留下的坑
            int cx = fd(x, 44), cz = fd(z, 44); double t = u(seed, cx, cz, 8024), r = Math.hypot(fm(x, 44) - 22, fm(z, 44) - 22); if (t < 0.16 && r < 7) { int d = (int) ((7 - r) * 0.7); w.fill(x, g - d + 1, g, z, AIR); w.set(x, g - d, z, m("scorched_grit")); return; } if (t > 0.985 && beast(w, x, z, fm(x, 44) - 22, fm(z, 44) - 22, g)) return;
            Outdoor2.Ground gg = (s, u) -> { int c = fm(s, P) - 450, d = fm(u, P) - 450; return base(c, d) < 38 || Math.hypot(c, d) < 5 || u(seed, fd(s, 44), fd(u, 44), 8024) < 0.16 ? -60 : g(seed, c, d, s, u); }; if (Outdoor2.tree(w, x, z, g, 7, 17, 0.8, m("ash_bark").getBlock(), AIR, seed, 8026, gg)) { if (u(seed, x, z, 8027) < 0.035) w.fill(x, g + 1, g + 2, z, m("grey_treehole")); return; } if (cr > 0.6 && k < 0.2) w.set(x, g + 1, z, v(Blocks.DEAD_BUSH));
        }

        /** 停著不動的鋼鐵巨獸。 */
        private static boolean beast(Writer w, int x, int z, int a, int b, int g) { double e = Math.hypot(a / 13.0, b / 6.0); if (Math.abs(b) == 5 && fm(a, 7) == 3 && Math.abs(a) < 12) w.fill(x, g + 1, g + 8, z, m("oily_steel")); if (e >= 1) return false; int t = (int) (Math.sqrt(1 - e * e) * 7); w.fill(x, g + 10 - t / 2, g + 10 + t, z, m("beast_steel")); if (a == -12) w.set(x, g + 10, z, m("red_spotlight")); return true; }

        private void camp(Writer w, int x, int z, int a, int b, int kind, double k, long seed) {
            int m = Math.max(Math.abs(a), Math.abs(b)); w.set(x, Y, z, k < 0.5 ? GRAVEL : COARSE); if (m == 32) { if (Math.abs(a) > 3 || b < 0) w.fill(x, Y + 1, Y + (kind == 2 ? 4 : 3), z, kind == 2 ? m("sandbag") : m("mesh_fence")); return; } if (Math.abs(Math.abs(a) - 28) < 2 && Math.abs(Math.abs(b) - 28) < 2) { boolean c = Math.abs(a) != 28 && Math.abs(b) != 28; if (c) w.fill(x, Y + 1, Y + 11, z, m("oily_steel")); w.set(x, Y + 12, z, m("metal_grating")); if (Math.abs(a) == 28 && Math.abs(b) == 28) w.set(x, Y + 13, z, kind == 1 ? SEA : m("work_lamp")); return; }
            if (kind == 0) { double r = Math.hypot(a, b); if (r < 2) w.fill(x, Y + 1, Y + 38, z, m("oily_steel")); double d = Math.hypot(a, b); if (d < 9) { int dy = (int) (d * d / 12); w.set(x, Y + 39 + dy, z, m("corrugated_white")); } int p = fm(a + 26, 26), q = b + 24; if (q >= 0 && q < 13 && p < 20 && a > -26 && a < 22) hut(w, x, z, p, q, 20, 13, m("corrugated_white"), m("radio_rack"), k, seed); }      // 觀察者：雷達與器材
            else if (kind == 1) { double r = Math.hypot(a, b); if (r < 8) { boolean e = r > 6.4; w.set(x, Y, z, m("concrete_floor")); w.fill(x, Y + 1, Y + 52, z, e ? WHITE : AIR); if (e) for (int y = 0; y < 52; y += 16) w.fill(x, Y + y + 1, Y + y + 8, z, v(Blocks.RED_CONCRETE)); if (e && b > 5 && Math.abs(a) < 2) w.fill(x, Y + 1, Y + 3, z, AIR); if (a == -5 && b == 0) w.fill(x, Y + 1, Y + 53, z, ladder(EAST)); if (a == 0 && b == 0) w.set(x, Y + 5, z, BULB); w.set(x, Y + 53, z, a == -5 && b == 0 ? ladder(EAST) : m("metal_grating")); if (r < 4) w.fill(x, Y + 54, Y + 58, z, r < 2.4 ? SEA : GLASS); if (r > 7) w.set(x, Y + 54, z, v(Blocks.IRON_BARS)); w.set(x, Y + 59, z, r < 5 ? v(Blocks.RED_CONCRETE) : AIR); return; } int p = a + 26, q = b + 24; if (p >= 0 && p < 16 && q >= 0 && q < 11) hut(w, x, z, p, q, 16, 11, m("shed_wall"), m("goods_1"), k, seed); if (a > 12 && a < 26 && b > -26 && b < 0 && fm(a, 5) < 3 && fm(b, 5) < 3) w.fill(x, Y + 1, Y + 2 + ri(seed, fd(a, 5), fd(b, 5), 8028, 3), z, m("pallet_boxes")); }      // 燈塔：商人的探照燈
            else { int p = a + 14, q = b + 20; if (p >= 0 && q >= 0 && p < 28 && q < 20) { hut(w, x, z, p, q, 28, 20, m("damp_concrete"), m("sandbag"), k, seed); return; } if (b > 8 && b < 24 && fm(a + 30, 15) > 4 && fm(a + 30, 15) < 9) { int c = fm(a + 30, 15) - 6; if (b < 14) w.fill(x, Y + 1, Y + 3, z, c == 0 || b > 11 ? m("oily_steel") : m("tire")); if (c == 0 && b >= 12) w.set(x, Y + 3 + (b - 12) / 2, z, m("oily_steel")); } }      // 回聲：砲兵陣地
        }

        private void hut(Writer w, int x, int z, int p, int q, int sx, int sz, BlockState wall, BlockState stuff, double k, long seed) { boolean e = p == 0 || q == 0 || p == sx - 1 || q == sz - 1; w.set(x, Y, z, m("concrete_floor")); w.fill(x, Y + 1, Y + 4, z, e ? wall : AIR); w.set(x, Y + 5, z, m("corrugated_rust")); if (e) { if (q == sz - 1 && Math.abs(p - sx / 2) < 1) w.fill(x, Y + 1, Y + 2, z, AIR); else if (fm(p + q, 5) == 2) w.set(x, Y + 2, z, PANE); return; } if (q == 1 && fm(p, 4) != 0) w.fill(x, Y + 1, Y + 2, z, stuff); if (p == sx / 2 && q == sz / 2) w.set(x, Y + 5, z, m("dim_bulb")); if (p == 3 && q == sz - 3) w.set(x, Y + 1, z, m("table_wood")); if (p == 4 && q == sz - 3) w.set(x, Y + 1, z, m("old_computer")); if (p == sx - 2 && q == 2) w.chest(x, Y + 1, z, WEST, h(seed, x, z, 8029)); }
    }

    /** 纏魂一居室：沒有窗的日式小公寓，伸手不見五指。那扇門會換位置。 */
    static final class L683 extends Kit4 {
        static final int P = 72;
        L683() { super("level_683"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 9, F + 1, fd(z, P) * P + 13); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int cx = fd(x, P), cz = fd(z, P), a = fm(x, P), b = fm(z, P); double k = u(seed, x, z, 8030); w.fill(x, 1, F + 12, z, m("pure_wall")); if (a > 26 || b > 21) return; boolean e = a == 0 || b == 0 || a == 26 || b == 21, v1 = a == 13, h1 = b == 10; BlockState wall = m("pale_plaster"); w.set(x, F + 5, z, v(Blocks.DARK_OAK_PLANKS)); int room = (a < 13 ? 0 : 1) + (b < 10 ? 0 : 2); w.set(x, F, z, room == 0 ? m("tatami") : room == 1 ? m("bath_tile") : room == 2 ? m("tatami") : PLANK);
            int spot = ri(seed, cx, cz, 8031, 3); if (e) { w.fill(x, F + 1, F + 4, z, wall); if ((spot == 0 && a == 3 && b == 0) || (spot == 1 && a == 20 && b == 21) || (spot == 2 && a == 7 && b == 21)) exit(w, x, F + 1, z, "metal"); return; } w.fill(x, F + 1, F + 4, z, AIR);
            if (v1 || h1) { boolean open = v1 ? b == 6 || b == 7 || b == 15 || b == 16 : a == 5 || a == 6 || a == 19 || a == 20; if (!open) w.fill(x, F + 1, F + 4, z, room == 1 || a > 13 ? wall : m("shoji")); else w.fill(x, F + 3, F + 4, z, wall); return; }
            if (room == 0) { if (a > 1 && a < 5 && b > 1 && b < 5) w.set(x, F + 1, z, v(Blocks.WHITE_CARPET)); if (a == 11 && b == 2) w.fill(x, F + 1, F + 3, z, m("sage_cabinet")); if (a == 8 && b == 2) w.set(x, F + 1, z, m("vacuum")); }
            else if (room == 1) { if (a > 20 && b < 5) { boolean rim = a == 21 || b == 4 || a == 25 || b == 1; w.set(x, F + 1, z, rim ? m("bath_tile") : v(Blocks.WATER_CAULDRON).setValue(net.minecraft.world.level.block.LayeredCauldronBlock.LEVEL, 1)); } if (a == 15 && b == 2) w.set(x, F + 1, z, m("spotless_toilet")); if (a == 18 && b == 1) w.set(x, F + 2, z, m("dirty_mirror")); }
            else if (room == 2) { if (a > 4 && a < 9 && b > 14 && b < 18) w.set(x, F + 1, z, v(Blocks.DARK_OAK_SLAB)); if (a == 6 && (b == 14 || b == 18)) w.set(x, F + 1, z, v(Blocks.RED_CARPET)); if (a == 1 && b > 13 && b < 18) w.set(x, F + 1, z, b == 15 ? m("static_tv") : m("oak_panel")); if (a == 12 && b == 20) w.chest(x, F + 1, z, WEST, h(seed, x, z, 8032)); }
            else { if (b == 20 && a > 15 && a < 25 && !(spot == 1 && a > 18 && a < 22)) w.set(x, F + 1, z, a == 24 ? m("fridge_photos") : a == 17 ? v(Blocks.FURNACE) : QUARTZ); if (a > 17 && a < 22 && b == 14) w.set(x, F + 1, z, m("table_wood")); if (a > 17 && a < 22 && (b == 13 || b == 15) && fm(a, 2) == 0) w.set(x, F + 1, z, seat("seat_wood", b == 13 ? S : N)); }
        }
    }

    /** 辦公室：兩百平方公尺的空房間、兩部電梯，和一整面走不出去的窗。 */
    static final class L684 extends Kit4 {
        static final int P = 620, Y = F + 34, G = F + 14;
        L684() { super("level_684"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 310, Y + 1, fd(z, P) * P + 310); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 310, b = fm(z, P) - 310; double k = u(seed, x, z, 8040); terr(w, x, z, G, GRASS, DIRT); int o = Math.max(Math.abs(a), Math.abs(b));
            if (o <= 8) { boolean e = o == 8; w.fill(x, G, G + 60, z, m("lime_wash")); if (e && a < 8) for (int f = 0; f < 11; f++) if (fm(Math.abs(a) == 8 ? b : a, 4) != 0) w.fill(x, G + 2 + f * 5, G + 4 + f * 5, z, v(Blocks.LIGHT_BLUE_STAINED_GLASS)); if (o < 8) w.fill(x, Y - 4, Y - 1, z, m("lime_wash")); w.set(x, Y, z, m("grey_loop_carpet")); w.set(x, Y + 5, z, fm(a, 5) == 2 && fm(b, 4) == 1 ? LAMP : m("ceiling_tile")); if (e) { w.fill(x, Y + 1, Y + 4, z, m("lime_wash")); if (a == 8) { if (b == -2 || b == 2) exit(w, x, Y + 1, z, "elevator"); if (Math.abs(b) < 5 && Math.abs(b) != 2) w.fill(x, Y + 1, Y + 3, z, v(Blocks.IRON_BLOCK)); } else if (fm(Math.abs(a) == 8 ? b : a, 4) != 0) w.fill(x, Y + 1, Y + 4, z, GLASS); return; } w.fill(x, Y + 1, Y + 4, z, AIR); if ((Math.abs(a) == 4) && (Math.abs(b) == 4)) w.fill(x, Y + 1, Y + 4, z, m("steel_letter")); if (a == -7 && b == -7) w.fill(x, Y + 1, Y + 2, z, m("inquiry_cabinet")); if (a == 5 && b == 7) w.set(x, Y + 1, z, m("printer_cooler")); if (a == -6 && b == 6) w.chest(x, Y + 1, z, N, h(seed, x, z, 8041)); return; }
            if (o > 300) { return; } if (o < 14) { w.set(x, G, z, m("sidewalk")); return; }
            if (Math.abs(a) < 80 && b > 20 && b < 120) {      // 停車場
                int row = fm(b - 20, 22), c = fd(a, 6), p = fm(a, 6); w.set(x, G, z, m("asphalt")); boolean lane = row > 15; if (!lane) { if (p == 0) w.set(x, G, z, WHITE); else if (u(seed, c, fd(b - 20, 22), 8042) < 0.6) car(w, x, G, z, p - 1, row - 2, dye(seed, c, fd(b - 20, 22), 8043, PAINT), false, false, seed); } else if (k < 0.012) { w.set(x, G + 1, z, m("commuter_lo")); w.set(x, G + 2, z, m("walking_commuter")); } if (Math.abs(a) < 2 && b < 28) { w.set(x, G, z, m("sidewalk")); } return; }
            if (o > 190) {      // 天際線
                int i = fd(x, 26), j = fd(z, 26), p = fm(x, 26), q = fm(z, 26); double t = u(seed, i, j, 8044); w.set(x, G, z, m("asphalt")); if (p < 21 && q < 21 && t < 0.86) tower(w, x, z, p, q, 21, 21, G, 5 + (int) (t * (o - 170) * 0.17), 5, t < 0.3 ? v(Blocks.LIGHT_GRAY_CONCRETE) : t < 0.6 ? v(Blocks.WHITE_TERRACOTTA) : v(Blocks.CYAN_TERRACOTTA), GRAY, t < 0.5 ? v(Blocks.LIGHT_BLUE_STAINED_GLASS) : v(Blocks.GRAY_STAINED_GLASS)); return; }
            if (o > 178) { w.set(x, G, z, m("asphalt")); return; } Outdoor2.Ground gg = (s, t) -> { int c = fm(s, P) - 310, d = fm(t, P) - 310; return Math.max(Math.abs(c), Math.abs(d)) < 18 || Math.max(Math.abs(c), Math.abs(d)) > 172 || Math.abs(c) < 86 && d > 14 && d < 126 ? -60 : G; }; if (Outdoor2.tree(w, x, z, G, 12, 10, 0.6, Blocks.OAK_LOG, leaf(Blocks.OAK_LEAVES), seed, 8045, gg)) return; if (k < 0.2) w.set(x, G + 1, z, v(Blocks.SHORT_GRASS));
        }
    }

    /** 亂耳平靜：開鑿在石頭裡的隧道，濕、冷、空。上面是海邊，沙灘上放著一張黃色的床。 */
    static final class L688 extends Kit4 {
        static final int C = 38, T = 150;
        L688() { super("level_688"); }
        static final int[] LV = {F, F + 26, F + 52};
        static double off(int t, int lane) { return Math.sin(t / 19.0 + lane * 2.1) * 5 + Math.sin(t / 7.0 + lane) * 1.2; }
        @Override public BlockPos spawn(int x, int z, long seed) { int j = fd(z, C); return at(x, LV[1] + 1, j * C + 19 + (int) Math.round(off(x, j))); }

        @Override public void column(Writer w, int x, int z, long seed) {
            double k = u(seed, x, z, 8050), n = nn(seed, x, z, 5, 8051); w.set(x, 0, z, BEDROCK); surface(w, x, z, k, seed); w.fill(x, 1, LV[2] + 22, z, m("hewn_rock")); if (n > 0.84) w.fill(x, 1, LV[2] + 22, z, m("ore_seep"));
            for (int l = 0; l < 3; l++) { int f = LV[l]; for (int ax = 0; ax < 2; ax++) { int t = ax == 0 ? x : z, o = ax == 0 ? z : x, lane = fd(o, C); double d = fm(o, C) - 19 - off(t, lane + l * 5), dd = Math.abs(d) + (n - 0.5) * 1.4; if (dd < 3 && u(seed, fd(t, C), lane * 2 + ax + l * 99, 8052) < 0.8) { int top = 3 + (int) (Math.sqrt(9 - dd * dd) * 0.9); w.set(x, f, z, m("wet_slab")); w.fill(x, f + 1, f + top, z, AIR); if (n > 0.6 && k < 0.5) w.set(x, f + 1, z, m("floor_puddle")); if (Math.abs(d - 2) < 0.5 && ax == 0) w.set(x, f + 3, z, m("rusty_pipes")); if (Math.abs(d) < 0.6 && fm(t, 17) == 9 && u(seed, fd(t, 17), lane + l, 8053) < 0.95) w.set(x, f + top - 1, z, BULB); } }
                int cx = fd(x, 96), cz = fd(z, 96); double rx = fm(x, 96) - 48, rz = fm(z, 96) - 48, A2 = 12 + u(seed, cx + l * 7, cz, 8054) * 16, B2 = 9 + u(seed, cx, cz + l * 7, 8055) * 10, r = Math.hypot(rx / A2, rz / B2) + (n - 0.5) * 0.18; if (r < 1 && u(seed, cx + l, cz - l, 8056) < 0.8) { int top = 3 + (int) (Math.sqrt(1 - r * r) * 11); w.set(x, f, z, m("wet_slab")); w.fill(x, f + 1, f + top, z, AIR); if (nn(seed, x, z, 9, 8057) > 0.6) w.set(x, f + 1, z, m("floor_puddle")); if (Math.abs(rx) < 1 && Math.abs(rz) < 1 && u(seed, cx, cz + l, 8058) < 0.5) { w.fill(x, f + top - 1, f + top, z, CHAIN); w.set(x, f + top - 2, z, SEA); } if ((int) rx == 6 && (int) rz == 4 && u(seed, cx, cz + l, 8059) < 0.3) w.chest(x, f + 1, z, S, h(seed, x, z, 8060)); if ((int) rz == -(int) (B2 * 0.8) && Math.abs(rx) < A2 - 3 && r > 0.7) w.set(x, f + 3, z, m("rusty_pipes")); } }
            // 樓梯井與梯子
            int p = fm(x, 114) - 40, q = fm(z, 114) - 57, l = fm(fd(x, 114) + fd(z, 114), 2); if (Math.abs(q) < 2 && p >= 0 && p < 28) { int s = p; int y = LV[l] + Math.min(26, s); w.fill(x, y + 1, y + 4, z, AIR); w.set(x, y, z, s < 26 ? stairs(Blocks.COBBLESTONE_STAIRS, EAST) : m("wet_slab")); } if (Math.abs(q) < 2 && (p < 0 && p > -20)) { w.fill(x, LV[l] + 1, LV[l] + 3, z, AIR); w.set(x, LV[l], z, m("wet_slab")); } if (Math.abs(q) < 2 && p >= 28 && p < 48) { w.fill(x, LV[l + 1] + 1, LV[l + 1] + 3, z, AIR); w.set(x, LV[l + 1], z, m("wet_slab")); }
            int u1 = fm(x, 190) - 95, u2 = fm(z, 190) - 57; if (Math.abs(u1) < 2 && Math.abs(u2) < 2) { w.fill(x, LV[2] + 1, T + 1, z, u1 == -1 && u2 == 0 ? ladder(EAST) : AIR); w.set(x, LV[2], z, m("wet_slab")); if (u1 == -1 && u2 == 0) w.fill(x, LV[2] + 1, T, z, ladder(EAST)); } else if (Math.abs(u1) < 3 && Math.abs(u2) < 3) w.fill(x, LV[2] + 8, T, z, m("hewn_rock")); if (Math.abs(u1) < 20 && Math.abs(u2) < 2) { w.fill(x, LV[2] + 1, LV[2] + 3, z, AIR); w.set(x, LV[2], z, m("wet_slab")); }
        }

        /** 地表：礁岩、沙灘、海。 */
        private void surface(Writer w, int x, int z, double k, long seed) {
            int a = fm(x, 190) - 95, b = fm(z, 190) - 57; double c = nn(seed, x, z, 70, 8061), hole = Math.hypot(a, b); int g = hole < 14 ? T : T - 6 + (int) (Math.max(0, c - 0.3) * 22); if (c < 0.45 && hole > 26) g = Math.min(g, T - 4 - (int) ((0.45 - c) * 30)); w.fill(x, LV[2] + 23, g - 3, z, STONE); w.fill(x, g - 2, g, z, g < T - 1 ? v(Blocks.SAND) : k < 0.4 ? v(Blocks.ANDESITE) : STONE); if (g < T - 3) w.fill(x, g + 1, T - 3, z, WATER); if (a == 9 && b == 0) w.set(x, T + 1, z, bed(Blocks.YELLOW_BED, S, true)); if (a == 9 && b == -1) w.set(x, T + 1, z, bed(Blocks.YELLOW_BED, S, false)); if (a == -8 && b == 5) w.set(x, T, z, m("rust_hatch"));
        }
    }

    /** 朦朧支路：無數條平行的馬路，霧裡只看得到三十公尺。車燈是活的。 */
    static final class L695 extends Kit4 {
        static final int P = 34, Y = F + 14;
        L695() { super("level_695"); }
        static double bend(int x) { return Math.sin(x / 160.0) * 22; }
        static int zz(int x, int z) { return z - (int) Math.round(bend(x)); }
        static boolean ramp(long s, int x, int j) { return fm(j, 5) == 2; }
        @Override public BlockPos spawn(int x, int z, long seed) { int j = fd(z, P * 5) * 5; return at(x, Y + 1, j * P + 24 + (int) Math.round(bend(x))); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int q = zz(x, z), j = fd(q, P), c = fm(q, P); double k = u(seed, x, z, 8070); int hum = (int) (nn(seed, x, z, 30, 8071) * 3); boolean road = c < 12; terr(w, x, z, road ? Y : Y + (c > 14 && c < 32 ? hum : 0), road ? m("wet_asphalt") : GRASS, DIRT);
            if (ramp(seed, x, j) && c <= 13) {      // 慢慢往下沉的那一條：盡頭是亮著黃燈的隧道
                int t = fm(x, 520); int dep = t < 80 ? 0 : t < 200 ? (t - 80) / 6 : t < 420 ? 20 : t < 519 ? 20 - (t - 420) / 5 : 0; int fy = Y - Math.max(0, dep); boolean wl = c == 0 || c >= 12; if (dep > 0) { w.fill(x, fy - 1, Y, z, m("graffiti_tile")); if (!wl) { w.fill(x, fy + 1, Y + 2, z, AIR); w.set(x, fy, z, m("asphalt")); if (c == 6 && fm(x, 9) < 5) w.set(x, fy, z, v(Blocks.YELLOW_CONCRETE)); if (dep > 8) { w.set(x, fy + 7, z, m("graffiti_tile")); w.fill(x, fy + 8, Y - 1, z, STONE); w.set(x, Y, z, GRASS); if (Y > fy + 8) w.fill(x, Y + 1, Y + 2, z, AIR); if ((c == 2 || c == 10) && fm(x, 7) == 3) w.set(x, fy + 6, z, m("sodium_lamp")); if (k < 0.02) w.set(x, fy + 1, z, m("floor_puddle")); } } else { if (dep > 8) { w.set(x, Y, z, GRASS); if (c >= 12 && t == 300) w.fill(x, fy + 1, fy + 2, z, AIR); } if (c == 12 && fm(x, 60) == 20 && dep == 20) exit(w, x, fy + 1, z, u(seed, fd(x, 60), j, 8072) < 0.5 ? "metal" : "white"); if (k < 0.12 && dep > 3) w.set(x, fy + 2, z, m("graffiti_wall")); } if (c == 13) { w.fill(x, fy + 1, Y, z, m("graffiti_tile")); w.set(x, Y, z, GRASS); } return; } }
            if (road) { if (c == 6 && fm(x, 9) < 5) w.set(x, Y, z, WHITE); int lot = fd(x, 130), o = fm(x, 130) - ri(seed, lot, j, 8073, 100), cz = c - (fm(j, 2) == 0 ? 3 : 8); if (u(seed, lot, j, 8074) < 0.5 && o >= 0 && o < 9 && Math.abs(cz) < 2) { w.fill(x, Y + 1, Y + 2, z, o == 0 && Math.abs(cz) == 1 ? m("silk_car_light") : m("silk_car_body")); if (o > 2 && o < 8) w.set(x, Y + 3, z, m("silk_car_body")); } return; }      // 絲光體
            if (c == 13 && fm(x, 48) == 9 && u(seed, fd(x, 48), j, 8075) < 0.1) { w.fill(x, Y + 1, Y + 6, z, m("oily_steel")); w.set(x, Y + 7, z, m("dead_light")); return; } int gy = Y + (c > 14 && c < 32 ? hum : 0); Outdoor2.Ground gg = (s, t) -> { int c2 = fm(zz(s, t), P); return c2 < 16 || c2 > 31 || ramp(seed, s, fd(zz(s, t), P)) ? -60 : Y + (int) (nn(seed, s, t, 30, 8071) * 3); }; boolean con = u(seed, fd(x, 60), j, 8076) < 0.5; if (Outdoor2.tree(w, x, z, gy, 13, 11, 0.6, con ? Blocks.SPRUCE_LOG : Blocks.OAK_LOG, leaf(con ? Blocks.SPRUCE_LEAVES : Blocks.OAK_LEAVES), seed, 8077, gg)) return;
            if (j % 7 == 3 && fm(x, 900) > 400 && fm(x, 900) < 412 && c > 18 && c < 30) { if (cottage(w, x, z, fm(x, 900) - 401, c - 19, 10, 10, Y + 1, 3, m("grey_boards"), PLANK, m("corrugated_rust"), PANE)) { if (fm(x, 900) == 405 && c == 23) w.set(x, Y + 4, z, HUNG); if (fm(x, 900) == 403 && c == 21) w.chest(x, Y + 2, z, S, h(seed, x, z, 8078)); } return; } if (k < 0.3) w.set(x, gy + 1, z, v(Blocks.SHORT_GRASS));
        }
    }

    /** 無盡大樓：往陽台外看，看不到天，只看得到一模一樣的樓。樓層是亂的。 */
    static final class L696 extends Kit4 {
        static final int P = 84, W = 60, FH = 6;
        L696() { super("level_696"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 30, 20 * FH + 1, fd(z, P) * P + 26); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int cx = fd(x, P), cz = fd(z, P), a = fm(x, P), b = fm(z, P); double k = u(seed, x, z, 8080), n = nn(seed, x, z, 9, 8081);
            if (a >= W || b >= W) { boolean bal = a >= W && a < W + 3 && b < W && fm(b, 15) > 3 && fm(b, 15) < 12 || b >= W && b < W + 3 && a < W && fm(a, 15) > 3 && fm(a, 15) < 12; boolean edge = a == W + 2 || b == W + 2 || a >= W && (fm(b, 15) == 4 || fm(b, 15) == 11) || b >= W && (fm(a, 15) == 4 || fm(a, 15) == 11); boolean br = (a >= W && Math.abs(b - 30) < 2 && b < W || b >= W && Math.abs(a - 30) < 2 && a < W); for (int f = 0; f < 42; f++) { int y = f * FH; if (br && fm(f + cx + cz, 8) == 4) { w.set(x, y, z, m("ruin_concrete")); if (Math.abs((a >= W ? b : a) - 30) == 1 && k < 0.8) w.set(x, y + 1, z, v(Blocks.IRON_BARS)); } else if (bal) { w.set(x, y, z, m("ruin_concrete")); if (edge && k < 0.93) w.set(x, y + 1, z, v(Blocks.IRON_BARS)); } } return; }
            for (int f = 0; f < 42; f++) {
                int y = f * FH; int ty = ri(seed, f, cx * 7 + cz, 8082, 9); boolean ex = a == 0 || b == 0 || a == W - 1 || b == W - 1; BlockState wall = ty == 1 ? m("damp_concrete") : n > 0.62 ? m("ruin_teal") : m("ruin_concrete"); w.set(x, y, z, ty == 6 ? m("creaky_floor") : m("ruin_concrete")); w.fill(x, y + 1, y + FH - 1, z, AIR);
                if (ex) { int o = a == 0 || a == W - 1 ? b : a; w.fill(x, y + 1, y + FH - 1, z, wall); int c = fm(o, 15); if (c > 4 && c < 11 && !(a == 0 || b == 0) || c > 5 && c < 10) w.fill(x, y + (a == 0 || b == 0 ? 2 : 1), y + 3, z, a == 0 || b == 0 ? k < 0.4 ? AIR : v(Blocks.IRON_BARS) : AIR); continue; }
                // 中央：四部電梯、樓梯
                int p = a - 24, q = b - 24; if (p >= 0 && q >= 0 && p < 12 && q < 12) { boolean e = p == 0 || q == 0 || p == 11 || q == 11; if (p < 4 && q > 0 && q < 11 && p > 0) { int s = q - 2; w.set(x, y, z, s < 0 || s > 7 ? m("ruin_concrete") : AIR); if (s >= 0 && s < FH) { w.set(x, y + s + 1 - 1, z, stairs(Blocks.STONE_BRICK_STAIRS, S)); } else if (s >= FH) w.set(x, y + FH, z, m("ruin_concrete")); continue; } if (e) { w.fill(x, y + 1, y + FH - 1, z, wall); if (p == 0 && (q == 1 || q == 10)) w.fill(x, y + 1, y + 3, z, AIR); if ((q == 0 || q == 11) && (p == 5 || p == 8)) { if (u(seed, f * 5 + p, cx + q, 8083) < 0.03) exit(w, x, y + 1, z, "elevator"); else w.fill(x, y + 1, y + 2, z, v(Blocks.IRON_BLOCK)); w.set(x, y + 3, z, m("floor_label_" + ri(seed, f, cx * 3 + cz + p, 8084, 8))); } } else w.fill(x, y, y + FH - 1, z, wall); continue; }
                int i = fd(a, 15), j = fd(b, 15), c = fm(a, 15), d = fm(b, 15); boolean hall = Math.abs(a - 30) > 6 && Math.abs(a - 30) < 11 || Math.abs(b - 30) > 6 && Math.abs(b - 30) < 11; double t = u(seed + f, cx * 5 + i, cz * 5 + j, 8085); if (hall) { if (fm(a + b, 14) == 5 && k < 0.35) w.set(x, y + FH - 1, z, k < 0.12 ? BULB : m("dim_bulb")); if (k > 0.995) w.set(x, y + 1, z, m("spilled_popcorn")); continue; }
                if (c == 0 || d == 0) { if (Math.abs(c + d - 8) > 1 && !(n > 0.72)) w.fill(x, y + 1, y + FH - 1, z, wall); continue; }
                switch (ty) { case 0 -> { if (c == 3 && fm(d, 4) == 1) w.set(x, y + 1, z, m("empty_shelf")); if (c > 5 && c < 12 && d == 4 && t < 0.4) w.fill(x, y + 1, y + 2, z, m("empty_shelf")); } case 1 -> { if (c == 7 && d == 7) w.fill(x, y + 1, y + FH - 1, z, m("damp_concrete")); if (k < 0.02) w.set(x, y + 1, z, m("pallet_boxes")); } case 2 -> { if (c == 2) w.set(x, y + FH - 1, z, m("rusty_pipes")); if (d == 3) w.set(x, y + FH - 2, z, m("rusty_pipes")); } case 3 -> { if (k < 0.05) w.set(x, y + 1, z, v(Blocks.RED_TERRACOTTA)); } case 4 -> { if (fm(c, 3) == 1 && fm(d, 3) == 1 && t < 0.6) w.set(x, y + 1, z, seat("seat_wood", N)); if (c == 7 && d == 1) w.fill(x, y + 2, y + 3, z, m("chalkboard")); } case 5 -> { if (c == 7 && d > 5 && d < 9) w.set(x, y + FH - 1, z, m("table_wood")); if (c == 8 && d == 6) w.set(x, y + FH - 1, z, v(Blocks.WHITE_WOOL)); if (c == 3 && d == 3) w.set(x, y + 1, z, LAMP); } default -> { if (c == 12 && d == 12 && t < 0.5) w.set(x, y + 1, z, m("old_mattress")); if (c == 2 && d == 12 && t > 0.94) w.chest(x, y + 1, z, N, h(seed, x + f, z, 8086)); if (c == 8 && d == 2 && t < 0.3) w.set(x, y + 1, z, m("fridge_photos")); } } if (n > 0.8 && k < 0.5 && ty != 5) w.set(x, y, z, k < 0.2 ? AIR : m("ruin_concrete"));
            }
        }
    }

    /** 廣袤無垠：腳下是鏡子，上下都是星星。它們不喜歡你在這裡。 */
    static final class L698 extends Kit4 {
        static final int Y = 128;
        L698() { super("level_698"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, 100) * 100 + 50, Y + 1, fd(z, 100) * 100 + 50); }

        @Override public void column(Writer w, int x, int z, long seed) {
            double k = u(seed, x, z, 8090); w.set(x, Y, z, v(Blocks.BLACK_STAINED_GLASS)); if (k < 0.002) w.set(x, Y, z, m("void_mirror")); String[] c = {"pink", "green", "violet", "red", "amber"};
            for (int s = 0; s < 3; s++) { int P = 70 + s * 47; for (int i = -1; i <= 1; i++) for (int j = -1; j <= 1; j++) { int cx = fd(x, P) + i, cz = fd(z, P) + j; if (u(seed, cx, cz, 8091 + s) > 0.5) continue; int tx = cx * P + ri(seed, cx, cz, 8094 + s, P), tz = cz * P + ri(seed, cx, cz, 8097 + s, P); double R = 3 + u(seed, cx, cz, 8100 + s) * (4 + s * 4), d = Math.hypot(x - tx, z - tz) * (0.9 + nn(seed, x, z, 6, 8103) * 0.3); if (d >= R) continue; int h = 34 + ri(seed, cx, cz, 8104 + s, 50); int v = (int) Math.sqrt(R * R - d * d); BlockState b = m("far_star_" + c[ri(seed, cx, cz, 8107 + s, 5)]); w.fill(x, Y + h - v, Y + h + v, z, b); w.fill(x, Y - h - v, Y - h + v, z, b); } }      // 鏡中的倒影
            if (k > 0.9993) { int h = 12 + (int) ((k - 0.9993) * 140000); w.set(x, Math.min(250, Y + h), z, WHITE); w.set(x, Math.max(2, Y - h), z, WHITE); }
            int a = fm(x, 260) - 130, b = fm(z, 260) - 130, ci = fd(x, 260), cj = fd(z, 260); double t = u(seed, ci, cj, 8110);
            if (t < 0.4) { double r = Math.hypot(a, b); if (r < 1.5) w.fill(x, Y + 2, Y + 3, z, m("plastic_saturn")); else if (r < 3.4 && r > 2.2) w.set(x, Y + 2, z, half(Blocks.SMOOTH_SANDSTONE_SLAB, true)); }
            else if (t < 0.62) { if (b == 0 && Math.abs(a) < 7) { w.fill(x, Y + 1, Y + 8, z, m("void_mirror")); if (a == 0) exit(w, x, Y + 1, z, "metal"); } if (b == 0 && Math.abs(a) < 7) w.fill(x, Y - 8, Y - 1, z, m("void_mirror")); }
            else if (t < 0.8) { double r = Math.hypot(b, 0); int o = Math.abs(b); if (Math.abs(a) < 14 && o < 5) { int v = (int) Math.sqrt(25 - o * o); w.fill(x, Y + 5 - v, Y + 4 + v, z, Math.abs(a) == 13 || o == 4 ? m("station_hull") : AIR); w.set(x, Y + 4 + v, z, m("station_hull")); w.set(x, Y, z, m("station_hull")); if (Math.abs(a) < 13 && fm(a, 6) == 0 && o == 0) w.set(x, Y + 8, z, LAMP); if (a == 13 && o < 2) w.fill(x, Y + 1, Y + 3, z, AIR); if (a == -13 && o == 0) exit(w, x, Y + 1, z, "white"); if (a == -10 && o == 3) w.fill(x, Y + 1, Y + 2, z, m("station_console")); if (a == -6 && b == 3) w.chest(x, Y + 1, z, N, h(seed, x, z, 8111)); } if (o > 4 && o < 22 && Math.abs(a) < 4) w.set(x, Y + 5, z, fm(o, 6) == 0 ? v(Blocks.IRON_BLOCK) : m("solar_panel")); }      // 氣閘永遠朝著你的太空站
            else if (t < 0.92) { if (b == 0 && Math.abs(a) < 3) { w.fill(x, Y + 1, Y + 5, z, Math.abs(a) == 2 ? BRICK : v(Blocks.BRICKS)); if (a == 0) exit(w, x, Y + 1, z, "rusty"); if (a == 0) w.set(x, Y + 4, z, SIGN); } }
        }
    }

    /** 凝凍態：同一座蘇聯小城，在雪裡一直重複。 */
    static final class L699 extends Kit4 {
        static final int P = 760, Y = F + 20;
        L699() { super("level_699"); }
        static double edge(int a, int b) { return Math.max(Math.abs(a), Math.abs(b)) - 175; }
        static int g(long s, int a, int b, int x, int z) { return Y + (int) (Math.min(1, Math.max(0, edge(a, b) / 60)) * nn(s, x, z, 100, 8120) * 22) + (int) (nn(s, x, z, 17, 8121) * 2.4); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 380, sz = fd(z, P) * P + 380 + 190; return at(sx, g(seed, 0, 190, sx, sz) + 2, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, P), j = fd(z, P), a = fm(x, P) - 380, b = fm(z, P) - 380, g = g(seed, a, b, x, z); double k = u(seed, x, z, 8122); terr(w, x, z, g, v(Blocks.SNOW_BLOCK), v(Blocks.SNOW_BLOCK)); BlockState sn = v(Blocks.SNOW).setValue(net.minecraft.world.level.block.SnowLayerBlock.LAYERS, 1 + ri(seed, x, z, 8123, 5));
            if (edge(a, b) < 0) {
                int cx = fd(a + 175, 70), cz = fd(b + 175, 50), p = fm(a + 175, 70) - 8, q = fm(b + 175, 50) - 12; double t = u(seed, cx, cz, 8124); boolean marked = cx == 2 && cz == 3; int fl = t < 0.7 || marked ? 9 : 5;      // 每一座城都一樣：不看 i、j
                if (p >= 0 && q >= 0 && p < 54 && q < 16 && (t < 0.88 || marked)) {
                    int top = Y + fl * 5; boolean ex = p == 0 || p == 53 || q == 0 || q == 15; double rot = nn(seed, a, b, 10, 8125); w.fill(x, Y - 3, Y, z, m("ruin_concrete")); for (int f = 0; f < fl; f++) { int y = Y + f * 5; boolean gone = rot > 0.72 && f > 3; if (gone) { w.fill(x, y, y + 4, z, AIR); continue; } w.set(x, y, z, m("ruin_concrete")); w.fill(x, y + 1, y + 4, z, AIR); int o = p == 0 || p == 53 ? q : p; if (ex) { w.fill(x, y + 1, y + 4, z, fm(p, 18) == 0 || fm(p, 18) == 17 ? v(Blocks.BRICKS) : m("soviet_panel")); if (fm(o, 6) > 1 && fm(o, 6) < 5) w.fill(x, y + 2, y + 3, z, k < 0.6 ? AIR : PANE); if (f == 0 && q == 15 && fm(p, 18) == 9) { w.fill(x, y + 1, y + 3, z, AIR); if (marked && p == 27) exit(w, x, y + 1, z, "metal"); } if (marked && f == 0 && q == 15 && (p == 24 || p == 30)) w.fill(x, y + 1, y + 3, z, m("red_bulb")); continue; }
                        if (fm(p, 18) > 6 && fm(p, 18) < 12 && q > 6) { if (fm(p, 18) == 7 || fm(p, 18) == 11 || q == 7) { if (!(q == 11)) w.fill(x, y + 1, y + 4, z, m("ruin_teal")); else w.fill(x, y + 3, y + 4, z, m("ruin_teal")); } else if (fm(p, 18) == 10 && q == 8) { w.fill(x, y, y + 4, z, ladder(S)); } continue; } if (fm(p, 9) == 0 && Math.abs(q - 5) > 1) { w.fill(x, y + 1, y + 4, z, m("ruin_teal")); continue; } if (f < 2 || k < 0.2) w.set(x, y + 1, z, sn); double r2 = u(seed + f, cx * 9 + fd(p, 9), cz, 8126); if (fm(p, 9) == 3 && q == 2 && r2 < 0.4) w.set(x, y + 1, z, m("old_mattress")); if (fm(p, 9) == 6 && q == 1 && r2 > 0.6) w.fill(x, y + 1, y + 3, z, m("sage_cabinet")); if (fm(p, 9) == 5 && q == 4 && r2 > 0.9) w.chest(x, y + 1, z, S, h(seed, x + f, z, 8127)); } if (rot <= 0.72) { w.set(x, top, z, m("ruin_concrete")); w.set(x, top + 1, z, ex ? m("soviet_panel") : v(Blocks.SNOW_BLOCK)); } if (q == 8 && Math.abs(p - 27) < 9 && t < 0.2) { } return; }
                if (q == 22 && fm(p, 24) == 4) { w.fill(x, g + 1, g + 7, z, m("oily_steel")); w.set(x, g + 8, z, m("dead_light")); return; } if (t >= 0.88 && !marked && p > 8 && p < 46 && q > 0 && q < 26) { if (fm(p, 12) == 4 && fm(q, 9) == 4) { w.fill(x, g + 1, g + 4, z, v(Blocks.IRON_BLOCK)); } if (fm(p, 12) > 2 && fm(p, 12) < 9 && fm(q, 9) == 4) w.set(x, g + 4, z, v(Blocks.IRON_BARS)); }
            }
            w.set(x, g + 1, z, sn); Outdoor2.Ground gg = (s, t) -> { int c = fm(s, P) - 380, d = fm(t, P) - 380; if (edge(c, d) > 80) return nn(seed, s, t, 60, 8128) > 0.66 ? g(seed, c, d, s, t) : -60; int p = fm(c + 175, 70) - 8, q = fm(d + 175, 50) - 12; return edge(c, d) < 0 && p > -3 && p < 57 && q > -3 && q < 26 ? -60 : g(seed, c, d, s, t); }; Outdoor2.tree(w, x, z, g, 10, 12, 0.5, Blocks.BIRCH_LOG, AIR, seed, 8129, gg);
        }
    }

    /** 此地風光不亦旖旎：一座峭壁、一座鏽紅色的橋。你可以轉身。 */
    static final class L700 extends Kit4 {
        static final int P = 1200, Y = 118;
        L700() { super("level_700"); }
        static int rim(long s, int x) { return (int) (nn(s, x, 0, 40, 8130) * 14 + Math.sin(x / 60.0) * 6); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, 320) * 320 + 160; return at(sx, Y + 1, fd(z + 600, P) * P - 14 + rim(seed, sx) - 12); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int b = fm(z + 600, P) - 600, r = rim(seed, x); double k = u(seed, x, z, 8131); int d = r - b;      // d > 0：在崖上
            if (b < 0 || d > 0) { if (d <= 0) { bridge(w, x, z, k, seed); return; } boolean land = b > -520; if (!land) { bridge(w, x, z, k, seed); return; } int bk = b + 520; int g = Y + (int) (Math.min(1, Math.max(0, (d - 40) / 80.0)) * nn(seed, x, z, 90, 8132) * 24); int back = (int) (nn(seed, x, z, 30, 8133) * 16); boolean thin = d < 7; w.fill(x, thin ? g - 1 : 1, g - 1, z, k < 0.3 ? v(Blocks.ANDESITE) : STONE); w.set(x, g, z, d < 9 ? m("paper_ledge") : GRASS); if (d == 9 && fm(x, 320) > 150 && fm(x, 320) < 171 && fm(x, 3) == 0) w.set(x, g + 1, z, v(Blocks.OAK_FENCE)); if (d > 9 && Math.abs(fm(x, 320) - 160) < 2) { w.set(x, g, z, COARSE); if (fm(d, 60) == 30 && fm(x, 320) == 161) { w.fill(x, g + 1, g + 5, z, v(Blocks.OAK_FENCE)); w.set(x, g + 6, z, HUNG.setValue(net.minecraft.world.level.block.LanternBlock.HANGING, false)); } if (d == 24 && fm(x, 320) == 158) w.set(x, g + 1, z, m("deck_chair")); return; } if (d == 24 && fm(x, 320) == 157) w.set(x, g + 1, z, seat("seat_wood", S)); bridge(w, x, z, k, seed); if (d > 14 && k < 0.35) w.set(x, g + 1, z, v(Blocks.SHORT_GRASS)); Outdoor2.Ground gg = (s, t) -> { int e = fm(t + 600, P) - 600, dd = rim(seed, s) - e; return dd < 30 || e < -500 || Math.abs(fm(s, 320) - 160) < 8 || Math.abs(fm(s, 320) - 250) < 16 ? -60 : Y + (int) (Math.min(1, Math.max(0, (dd - 40) / 80.0)) * nn(seed, s, t, 90, 8132) * 24); }; Outdoor2.tree(w, x, z, g, 12, 11, 0.5, Blocks.OAK_LOG, leaf(Blocks.OAK_LEAVES), seed, 8134, gg); return; }
            bridge(w, x, z, k, seed);
        }

        /** 從底下看上去的鋼橋：桁架一格一格往外伸，沒有另一頭。 */
        private void bridge(Writer w, int x, int z, double k, long seed) {
            int p = fm(x, 320) - 250, o = Math.abs(p); if (o > 12) return; int t = fm(z, 16), y = Y + 52; w.set(x, y, z, m("deck_plate")); if (o == 12) { w.fill(x, y - 8, y - 8, z, m("bridge_steel")); w.fill(x, y + 1, y + 1, z, m("bridge_steel")); w.fill(x, y + 12, y + 12, z, m("bridge_steel")); int dg = t < 8 ? t : 16 - t; w.set(x, y - 8 + dg, z, m("bridge_steel")); w.set(x, y + 1 + dg + 3, z, m("bridge_steel")); if (t == 0) w.fill(x, y - 8, y + 12, z, m("bridge_steel")); } if (t == 0) { w.set(x, y - 8, z, m("bridge_steel")); w.set(x, y + 12, z, m("bridge_steel")); w.set(x, y - 8 + Math.min(8, (int) (o * 0.66)), z, m("bridge_steel")); } if (Math.abs(o - fm(z, 24)) < 1 || Math.abs(12 - o - fm(z + 12, 24)) < 1) w.set(x, y - 8, z, m("bridge_steel")); if (fm(p, 6) == 0) w.set(x, y - 1, z, m("bridge_steel")); int far = fm(z, 200); if (o > 8 && (far < 4)) w.fill(x, 1, y - 8, z, m("bridge_steel"));
        }
    }

    private SixHundreds4() {}
}
