package dev.backrooms.gen;

import static dev.backrooms.gen.G.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** Level 474–500。 */
final class FourHundreds4 {
    /** 474 號國家公園：無限的雪林圍著一塊空地，空地下面是大理石一樣的洞。往下的人沒有回來。 */
    static final class L474 extends Kit4 {
        static final int P = 720;
        L474() { super("level_474"); }
        static double r(long s, int x, int z) { return Math.hypot(fm(x, P) - 360, fm(z, P) - 360) + (nn(s, x, z, 40, 6901) - 0.5) * 24; }
        static int ground(long s, int x, int z) { double t = Math.min(1, Math.max(0, (r(s, x, z) - 96) / 70)); return F + 78 + (int) ((nn(s, x, z, 90, 6902) - 0.4) * 16 * t); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 360, sz = fd(z, P) * P + 360 + 40; return at(sx, ground(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int g = ground(seed, x, z), a = fm(x, P) - 360, b = fm(z, P) - 360, y = F + 78; double r = r(seed, x, z); terr(w, x, z, g, v(Blocks.SNOW_BLOCK), DIRT); for (int k = 1; k < g - 5; k++) w.set(x, k, z, k > g - 9 ? STONE : m("marble_cave"));
            // 洞穴：三層大廳，越深越大
            double n0 = nn(seed, x, z, 52, 6903), n1 = nn(seed, x, z, 74, 6904); if (n0 > 0.44) { int h = (int) ((n0 - 0.44) * 90); w.fill(x, F + 34 - h / 3, F + 36 + Math.min(20, h), z, AIR); if (u(seed, x, z, 6905) < 0.02) { w.fill(x, F + 35 - h / 3, F + 36 + ri(seed, x, z, 6906, 5) - h / 3, z, m("marble_cave")); } } if (n1 > 0.42) { int h = (int) ((n1 - 0.42) * 100); w.fill(x, F - 14 - h / 4, F - 10 + Math.min(26, h), z, AIR); if (h > 24) w.fill(x, F - 15 - h / 4, F - 14, z, WATER); }
            double sp = Math.hypot(a, b); if (sp < 40) { double an = Math.atan2(b, a), turn = (an / (2 * Math.PI) + 1) % 1; for (int k = 0; k < 6; k++) { int yy = y - (int) ((turn + k) * 16); if (sp > 6 && sp < 14 && yy > F - 14 && yy < y - 2) { w.fill(x, yy + 1, yy + 6, z, AIR); w.set(x, yy, z, m("marble_cave")); } } }
            if (sp < 24 && b < 10) { double e = Math.hypot(a / 13.0, (b + 6) / 11.0); if (e < 1) { int dep = (int) ((1 - e) * 26) + 1; w.fill(x, y - dep, y + 1, z, AIR); w.set(x, y - dep - 1, z, m("marble_cave")); if (e > 0.86 && u(seed, x, z, 6907) < 0.4) w.set(x, y - dep, z, STONE); if (a == 3 && b == -5) w.set(x, y - dep, z, v(Blocks.LANTERN)); return; } if (e < 1.22) { w.fill(x, y, y + (b < -8 ? 3 : 1) + ri(seed, x, z, 6908, 2), z, m("marble_cave")); return; } }
            if (a > -20 && a < -13 && b == 22) { w.fill(x, y + 1, y + 2, z, a == -19 || a == -14 ? v(Blocks.SPRUCE_LOG) : AIR); w.fill(x, y + 3, y + 5, z, a == -19 || a == -14 ? v(Blocks.SPRUCE_LOG) : m("park_board")); w.set(x, y + 6, z, half(Blocks.SPRUCE_SLAB, false)); return; }
            int p = a + 7, q = b + 88; if (p >= -1 && q >= -1 && p < 15 && q < 11) { if (cottage(w, x, z, p, q, 14, 10, y, 4, v(Blocks.SPRUCE_LOG), v(Blocks.SPRUCE_PLANKS), v(Blocks.SPRUCE_PLANKS), PANE)) { if (p == 2 && q == 2) w.set(x, y + 1, z, v(Blocks.CAMPFIRE)); if ((p == 10 || p == 12) && q == 3) w.set(x, y + 1, z, bed(Blocks.BROWN_BED, N, false)); if ((p == 10 || p == 12) && q == 2) w.set(x, y + 1, z, bed(Blocks.BROWN_BED, N, true)); if (p == 6 && q == 2) w.set(x, y + 1, z, m("radio_rack")); if (p == 2 && q == 7) w.chest(x, y + 1, z, EAST, h(seed, x, z, 6909)); if (p == 6 && q == 5) w.set(x, y + 4, z, HUNG); } return; }
            if (a > 10 && a < 24 && b > -92 && b < -78) { boolean e = a == 11 || a == 23 || b == -91 || b == -79; if (e) w.set(x, y + 1, z, v(Blocks.SPRUCE_TRAPDOOR).setValue(net.minecraft.world.level.block.TrapDoorBlock.OPEN, true)); else { w.set(x, y, z, v(Blocks.FARMLAND)); w.set(x, y + 1, z, b % 2 == 0 ? v(Blocks.SWEET_BERRY_BUSH).setValue(net.minecraft.world.level.block.SweetBerryBushBlock.AGE, 3) : v(Blocks.POTATOES).setValue(net.minecraft.world.level.block.CropBlock.AGE, 7)); if (b % 2 == 0) w.set(x, y, z, DIRT); } return; }
            Outdoor2.Ground gg = (s, t) -> r(seed, s, t) < 96 || nn(seed, s, t, 60, 6910) < 0.25 ? -60 : ground(seed, s, t); if (Outdoor2.tree(w, x, z, g, 9, 24, 0.8, Blocks.SPRUCE_LOG, leaf(Blocks.SPRUCE_LEAVES), seed, 6911, gg)) { return; } double k = u(seed, x, z, 6917); if (k < 0.02) w.set(x, g + 1, z, v(Blocks.SWEET_BERRY_BUSH).setValue(net.minecraft.world.level.block.SweetBerryBushBlock.AGE, 3)); else if (k < 0.05) w.set(x, g + 1, z, v(Blocks.DEAD_BUSH)); else if (k < 0.12) w.set(x, g, z, v(Blocks.MOSS_BLOCK)); else if (k < 0.128) w.fill(x, g + 1, g + 1, z, STONE);
        }
    }

    /** 479：又髒又濕、像醫院又像監獄的地方。記得它的人，都不太說得出話了。 */
    static final class L479 extends Kit4 {
        L479() { super("level_479"); }
        static boolean hall(int x, int z) { return fm(x, 46) < 4 || fm(z + (fm(fd(x, 46), 2) == 0 ? 0 : 17), 34) < 4; }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, 46) * 46 + 1, F + 1, z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            w.fill(x, F - 5, F + 24, z, STONE); double wet = nn(seed, x, z, 11, 6921), rot = nn(seed, x, z, 5, 6922); int H = nn(seed, x, z, 120, 6923) > 0.6 ? 13 : 5; BlockState wall = rot > 0.6 ? m("moldy_wall") : m("ward_wall"); w.fill(x, F + 1, F + H, z, AIR); w.set(x, F, z, wet > 0.7 ? m("floor_puddle") : rot > 0.5 ? m("grimy_tile") : m("damp_concrete")); if (wet > 0.7) w.set(x, F - 1, z, m("damp_concrete")); w.set(x, F + H + 1, z, m("damp_concrete")); if (rot > 0.8) w.fill(x, F + H - 1, F + H, z, v(Blocks.CHAIN));
            int a = fm(x, 46), sh = fm(fd(x, 46), 2) == 0 ? 0 : 17, b = fm(z + sh, 34), i = fd(x, 46), j = fd(z + sh, 34); if (a < 4 || b < 4) { if (u(seed, x, z, 6924) < 0.012) w.set(x, F + 1, z, m("scattered_paper")); if (H > 6 && fm(z, 9) == 0 && a == 0) w.fill(x, F + 1, F + H, z, m("damp_concrete")); if (u(seed, i, j, 6925) < 0.08 && (a == 2 && b == 12 || b == 2 && a == 20)) w.set(x, F + H + 1, z, m("dim_bulb")); if (a == 1 && b == 20 && u(seed, i, j, 6926) < 0.3) w.set(x, F + 1, z, m("gurney")); return; }
            int c = fm(a - 4, 7), d = fd(a - 4, 7), side = b < 19 ? 0 : 1, q = side == 0 ? b - 4 : 33 - b; boolean e = c == 0 || q == 0 || b == 18 || b == 19; double k = u(seed, i * 7 + d, j * 2 + side, 6927); if (e) { boolean door = q == 0 && (c == 3 || c == 4), hole = c == 0 && k < 0.14 && q > 5 && q < 9; w.fill(x, F + 1, F + H, z, hole ? AIR : wall); if (hole) w.fill(x, F + 4, F + H, z, wall); if (door) { w.fill(x, F + 1, F + 3, z, k < 0.3 && c == 3 ? v(Blocks.IRON_BARS) : AIR); } else if (q == 0 && k > 0.6) w.fill(x, F + 1, F + 4, z, v(Blocks.IRON_BARS)); return; }
            if (H > 6) w.fill(x, F + 5, F + H, z, wall); if (q == 12 && c == 2) w.set(x, F + 1, z, k < 0.4 ? m("old_mattress") : m("gurney")); if (q == 11 && c == 2 && k < 0.4) w.set(x, F + 1, z, m("old_mattress")); if (q == 12 && c == 5 && k > 0.5) w.set(x, F + 1, z, m("prank_toilet")); if (q == 6 && c == 3 && k > 0.86) w.set(x, F + 1, z, v(Blocks.RED_NETHER_BRICKS)); if (q == 10 && c == 5 && u(seed, x, z, 6928) < 0.05) w.chest(x, F + 1, z, WEST, h(seed, x, z, 6929)); if (q == 5 && c == 5 && k > 0.4 && k < 0.6) w.fill(x, F + 1, F + 2, z, m("school_locker"));
        }
    }

    /** 易形複製者的商店：從加油站小店到飛機庫一樣大的賣場。架上每一件東西都可能是陷阱。 */
    static final class L480 extends Kit4 {
        static final int X = 116, Z = 148;
        L480() { super("level_480"); }
        static int height(double k) { return k < 0.45 ? 26 : k < 0.8 ? 12 : 7; }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, X) * X + 3, F + 1, fd(z, Z) * Z + 60); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, X), b = fm(z, Z), i = fd(x, X), j = fd(z, Z); w.fill(x, F - 5, F + 36, z, STONE); if (a < 7 || b < 7) {              // 骯髒的門廊
                w.set(x, F, z, u(seed, x, z, 6931) < 0.06 ? m("grimy_tile") : m("linoleum")); w.fill(x, F + 1, F + 5, z, AIR); w.set(x, F + 6, z, (a == 3 && fm(b, 11) == 5 || b == 3 && fm(a, 11) == 5) ? u(seed, x, z, 6932) < 0.25 ? m("flickering_light") : LAMP : m("ceiling_tile")); if ((a == 0 && fm(b, 37) == 20 || b == 0 && fm(a, 37) == 20)) { exit(w, x, F + 1, z, "glass"); } if (a == 0 && b > 6 && fm(b, 37) != 20 && fm(b, 37) != 19 && fm(b, 37) != 21 && fm(b, 9) == 2) w.set(x, F + 1, z, m("plastic_bin")); return; }
            double k = u(seed, i, j, 6933), bad = u(seed, i, j, 6934); boolean wreck = bad < 0.3; int H = height(k); boolean e = a == 7 || b == 7 || a == X - 1 || b == Z - 1; if (e) { boolean front = a == 7 || b == 7; int o = a == 7 ? b : a; if (front && o > 10) { int s = fm(o, 28); w.fill(x, F + 1, F + 5, z, s > 11 && s < 16 ? AIR : GLASS); w.fill(x, F + 4, F + 5, z, s > 9 && s < 18 ? dye(seed, i, j, 6935, Blocks.BLUE_CONCRETE, Blocks.RED_CONCRETE, Blocks.GREEN_CONCRETE, Blocks.ORANGE_CONCRETE) : m("mall_shutter")); if (fm(s, 14) == 4) w.fill(x, F + 1, F + 5, z, m("market_iron")); } return; }
            w.fill(x, F + 1, F + H, z, AIR); boolean spill = wreck && u(seed, x, z, 6936) < 0.09; w.set(x, F, z, wreck && u(seed, x, z, 6937) < 0.3 ? m("grimy_tile") : v(Blocks.LIGHT_GRAY_CONCRETE)); w.set(x, F + H + 1, z, m("corrugated_white")); if (H > 20 && (fm(b, 12) == 0)) w.set(x, F + H, z, v(Blocks.IRON_BARS)); if (fm(a, 9) < 2 && fm(b, 8) < 6) w.set(x, F + H, z, wreck && u(seed, fd(a, 9), fd(b, 8), 6938) < 0.85 ? m("led_dark") : m("led_white")); if (fm(a, 30) == 15 && fm(b, 30) == 14 && H > 10) w.fill(x, F + H - 2, F + H - 1, z, m("vent_grate"));
            if (b < 24) { if (b == 16 && fm(a, 7) < 5 && a > 14 && a < X - 10) { w.set(x, F + 1, z, fm(a, 7) == 4 ? IRON : v(Blocks.GRAY_CONCRETE)); if (fm(a, 7) == 4) w.set(x, F + 2, z, m("till")); } if (spill) w.set(x, F + 1, z, m("scattered_paper")); return; }
            if (a > X - 12) { if (a == X - 3) w.fill(x, F + 1, F + 3, z, wreck ? m("gold_freezer") : fm(b, 3) == 0 ? IRON : v(Blocks.LIGHT_BLUE_STAINED_GLASS)); if (a == X - 2) w.fill(x, F + 1, F + 3, z, m("goods_" + ri(seed, x, z, 6939, 5))); return; }
            boolean pallet = H > 20 && b > 60 && b < 84; if (pallet) { int p = fm(a, 9), q = fm(b, 8); if (p > 2 && p < 7 && q > 2 && q < 7) { int hh = 1 + ri(seed, fd(a, 9) + i * 40, fd(b, 8) + j * 40, 6940, 4); w.set(x, F + 1, z, half(Blocks.SPRUCE_SLAB, true)); w.fill(x, F + 2, F + 1 + hh, z, m("goods_" + ri(seed, fd(a, 9) + i * 40, fd(b, 8), 6941, 5))); } return; }
            int p = fm(a - 9, 8); if (p > 1 || fm(b, 44) < 5) { if (spill) w.set(x, F + 1, z, u(seed, x, z, 6942) < 0.3 ? m("goods_" + ri(seed, x, z, 6943, 5)) : m("scattered_paper")); return; } int top = H > 20 ? 15 : H > 10 ? 5 : 3, st = H > 20 ? 4 : 2; if (H > 20 && fm(b, 9) == 0) { w.fill(x, F + 1, F + top, z, v(Blocks.BLUE_CONCRETE)); return; } for (int y = 1; y <= top; y++) { boolean shelf = fm(y, st) == 0; if (shelf) w.set(x, F + y, z, H > 20 ? v(Blocks.ORANGE_CONCRETE) : v(Blocks.WHITE_CONCRETE)); else if (u(seed, x, z * 31 + y, 6944) < (wreck ? 0.3 : 0.86)) w.set(x, F + y, z, m("goods_" + ri(seed, fd(b, 3), y / st + fd(a, 8) * 13 + i * 7, 6945, 5))); } if (p == 0 && fm(b, 44) == 20 && u(seed, x, z, 6946) < 0.06) w.chest(x, F + 1, z, WEST, h(seed, x, z, 6947));
        }
    }

    /** 密碼：互相穿過的房間、漂在半空的牆、會閃的窗。 */
    static final class L481 extends Kit4 {
        L481() { super("level_481"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, 22) * 22 + 2, F + 1, fd(z, 22) * 22 + 2); }

        @Override public void column(Writer w, int x, int z, long seed) {
            w.fill(x, F - 5, F + 40, z, m("cipher_wall")); double st = nn(seed, x, z, 18, 6951); BlockState floor = st > 0.6 ? m("cipher_static") : st > 0.4 ? m("grimy_tile") : m("cipher_wall"); w.set(x, F, z, floor); int H = 5 + (int) (nn(seed, x, z, 90, 6952) * 16); w.fill(x, F + 1, F + H, z, AIR); w.set(x, F + H + 1, z, m("cipher_static"));
            // 三組不同角度的房間疊在一起，牆會互相穿過去
            for (int k = 0; k < 3; k++) { double an = k * 0.62, uu = x * Math.cos(an) + z * Math.sin(an), vv = -x * Math.sin(an) + z * Math.cos(an); int C = 22 + k * 9, p = fm((int) Math.floor(uu), C), q = fm((int) Math.floor(vv), C), i = fd((int) Math.floor(uu), C), j = fd((int) Math.floor(vv), C); double r = u(seed, i, j, 6953 + k); if (r > 0.62) continue; if (fm(x, 22) < 5 && fm(z, 22) < 5) continue; boolean e = p == 6 || q == 6 || p == C - 2 && q >= 6 || q == C - 2 && p >= 6; if (!e || p < 6 || q < 6 || p > C - 2 || q > C - 2) continue; int lift = r < 0.12 ? 2 + ri(seed, i, j, 6956, 3) : 0, hh = Math.min(H, 4 + ri(seed, i, j, 6957 + k, 6)); boolean door = Math.abs(p - C / 2 - 2) < 2 || Math.abs(q - C / 2 - 2) < 2; BlockState wall = k == 0 ? m("cipher_wall") : k == 1 ? (fm(x + z, 7) == 0 ? m("glitch_green") : m("cipher_static")) : m("office_blue"); w.fill(x, F + 1 + lift, F + hh, z, wall); if (door) w.fill(x, F + 1, F + 3 + lift, z, AIR); else if (fm(p + q, 6) == 2 && hh > 3 && lift == 0) w.fill(x, F + 2, F + 3, z, m(new String[]{"led_blue", "led_pink", "led_green", "led_white"}[ri(seed, i + p, j + q, 6960, 4)])); }
            int C = 66, p = fm(x, C), q = fm(z, C), i = fd(x, C), j = fd(z, C); if (u(seed, i, j, 6961) < 0.3 && p > 8 && q > 8 && p < 40 && q < 32) {          // 像警局的一角
                boolean e = p == 9 || q == 9 || p == 39 || q == 31; w.set(x, F, z, m("linoleum")); w.fill(x, F + 1, F + H, z, e && p != 24 && q != 20 ? m("office_blue") : AIR); if (!e && q == 24 && p > 14 && p < 34 && p != 24) w.set(x, F + 1, z, v(Blocks.DARK_OAK_PLANKS)); if (!e && q < 17 && p > 26) { if (fm(p, 4) == 3 || q == 16) w.fill(x, F + 1, F + 4, z, v(Blocks.IRON_BARS)); if (q == 16 && fm(p, 4) == 1) w.fill(x, F + 1, F + 2, z, AIR); } if (q == 13 && p == 14) w.set(x, F + 1, z, m("terminal")); if (q == 14 && p == 14) w.set(x, F + 1, z, seat("seat_blue", N)); if (q == 11 && p == 20) w.chest(x, F + 1, z, S, h(seed, x, z, 6962)); if (fm(p, 7) == 3 && fm(q, 7) == 3) w.set(x, F + H + 1, z, u(seed, x, z, 6963) < 0.5 ? m("flickering_light") : LAMP); return; }
            if (u(seed, x, z, 6964) < 0.002) w.fill(x, F + 1 + ri(seed, x, z, 6965, 6), F + 2 + ri(seed, x, z, 6966, 6), z, m(u(seed, x, z, 6967) < 0.5 ? "cipher_static" : "no_texture")); if (fm(x, 13) == 6 && fm(z, 13) == 6 && u(seed, x, z, 6968) < 0.5) w.set(x, F + H + 1, z, m("flickering_light"));
        }
    }

    /** 低語：什麼都是藍色的森林保護區。有人鋪過的路，沒有人的瞭望塔。 */
    static final class L482 extends Kit4 {
        L482() { super("level_482"); }
        static int ground(long s, int x, int z) { return F + 12 + (int) (nn(s, x, z, 110, 6971) * 26 + nn(s, x, z, 24, 6972) * 4); }
        static double path(long s, int x, int z) { return Math.min(Math.abs(nn(s, x, z, 120, 6973) - 0.5) * 55, Math.abs(nn(s, x, z, 150, 6974) - 0.45) * 70); }
        @Override public BlockPos spawn(int x, int z, long seed) { for (int k = 0; k < 200; k++) if (path(seed, x + k, z) < 0.8) return at(x + k, ground(seed, x + k, z) + 1, z); return at(x, ground(seed, x, z) + 1, z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int g = ground(seed, x, z); double road = path(seed, x, z); terr(w, x, z, g, road < 1.1 ? v(Blocks.CYAN_TERRACOTTA) : m("blue_ground"), DIRT); if (road < 1.1) { if (road > 0.95 && fm(x + z, 14) == 0) { w.set(x, g + 1, z, v(Blocks.WARPED_FENCE)); w.set(x, g + 2, z, v(Blocks.SOUL_LANTERN)); } return; }
            int C = 210, cx = fd(x, C), cz = fd(z, C), a = fm(x, C) - 105, b = fm(z, C) - 105; boolean tower = u(seed, cx, cz, 6975) < 0.6; if (tower && Math.abs(a) < 7 && Math.abs(b) < 7) {        // 瞭望塔
                int y = ground(seed, x - a, z - b), T = y + 34, ax = Math.abs(a), az = Math.abs(b); if (ax == 4 && az == 4) w.fill(x, Math.min(g, y), T + 5, z, v(Blocks.DARK_OAK_LOG)); if ((ax == 4 && az < 4 || az == 4 && ax < 4)) for (int k = 1; k < 34; k++) if (fm(k, 8) == 0 || fm(k + (ax == 4 ? b : a), 8) == 4) w.set(x, y + k, z, v(Blocks.DARK_OAK_FENCE)); if (ax < 6 && az < 6) { w.set(x, T, z, v(Blocks.DARK_OAK_PLANKS)); if (ax == 5 || az == 5) w.set(x, T + 1, z, v(Blocks.DARK_OAK_FENCE)); } w.set(x, T + 6, z, v(Blocks.DARK_OAK_PLANKS)); if (Math.max(ax, az) < 5) w.set(x, T + 7, z, v(Blocks.DARK_OAK_PLANKS)); if (a == 0 && b == 1) w.fill(x, Math.min(g, y) + 1, T + 1, z, v(Blocks.DARK_OAK_LOG)); if (a == 0 && b == 2) w.fill(x, Math.min(g, y) + 1, T, z, ladder(S)); if (a == 2 && b == -2) w.chest(x, T + 1, z, S, h(seed, x, z, 6976)); if (a == 0 && b == 0) w.set(x, T + 5, z, v(Blocks.SOUL_LANTERN).setValue(net.minecraft.world.level.block.LanternBlock.HANGING, true)); return; }
            Outdoor2.Ground gg = (s, t) -> path(seed, s, t) < 1.8 || Math.max(Math.abs(fm(s, C) - 105), Math.abs(fm(t, C) - 105)) < 9 ? -60 : ground(seed, s, t); int c = 9, i = fd(x, c), j = fd(z, c), tx = i * c + 2 + ri(seed, i, j, 6977, 5), tz = j * c + 2 + ri(seed, i, j, 6978, 5); if (u(seed, i, j, 6979) < 0.8 && gg.y(tx, tz) > 0) { double d = Math.hypot(x - tx, z - tz); int ty = ground(seed, tx, tz), H = 20 + ri(seed, i, j, 6980, 16); if (d < 1.1) { w.fill(x, Math.min(g, ty), ty + H, z, m("blue_bark")); } if (d < 4.6) { for (int y = ty + 8; y < ty + H + 4; y++) if (d < 4.6 - (y - ty - 8) * 4.4 / (H - 4) + (fm(y, 4) < 2 ? 0.6 : -0.7)) if (d >= 1.1 || y > ty + H) w.set(x, y, z, m("blue_leaves")); } if (d < 1.1) return; }
            double k = u(seed, x, z, 6981); if (k < 0.16) w.set(x, g + 1, z, v(k < 0.09 ? Blocks.WARPED_ROOTS : Blocks.NETHER_SPROUTS)); else if (k < 0.166) w.set(x, g + 1, z, m("blue_leaves"));
        }
    }

    /** 飄墜之灰：像鉛筆畫出來的白色森林。灰一直往下掉。你為什麼會在這裡？ */
    static final class L483 extends Kit4 {
        static final int P = 420;
        L483() { super("level_483"); }
        static int ground(long s, int x, int z) { double r = Math.hypot(fm(x, P) - 210, fm(z, P) - 210), t = Math.min(1, Math.max(0, r - 50) / 40); return F + 14 + (int) ((nn(s, x, z, 90, 6991) - 0.4) * 22 * t); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 210 + 30, sz = fd(z, P) * P + 210 + 26; return at(sx, ground(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int g = ground(seed, x, z), a = fm(x, P) - 210, b = fm(z, P) - 210, y0 = F + 14; double r = Math.hypot(a, b), an = Math.atan2(b, a); terr(w, x, z, g, m("ash_snow"), m("ash_snow"));
            if (r < 52) {        // 老樹：樹幹上那些凸起，看久了會動
                double trunk = 6 + 2.2 * Math.cos(an * 5) + (nn(seed, x, z, 3, 6992) - 0.5) * 2; for (int k = 0; k < 58; k++) { double t = trunk * (1 - k / 95.0) + Math.max(0, 6 - k) * (0.5 + 0.5 * Math.cos(an * 7)); if (r < t) w.set(x, y0 + k, z, fm(k * 3 + a * 5 + b * 7, 41) == 0 ? m("burl_eye") : m("sketch_bark")); }
                for (int s = 0; s < 9; s++) { double ba = s * 0.7 + 0.2, uu = a * Math.cos(ba) + b * Math.sin(ba), vv = -a * Math.sin(ba) + b * Math.cos(ba) + Math.sin(uu / 6 + s) * 3; if (uu > 4 && uu < 44) { int yy = y0 + 26 + s * 3 + (int) (uu * 0.5 + Math.sin(uu / 5 + s) * 3); double th = 2.4 * (1 - uu / 50); if (Math.abs(vv) < th) w.fill(x, yy - (int) th, yy + (int) th, z, m("sketch_bark")); double cl = Math.hypot(vv, (fm((int) uu, 14) - 7) * 0.9); if (uu > 16 && cl < 6) w.fill(x, yy + 1 + (int) cl / 2, yy + 5 - (int) (cl * 0.6), z, m("sketch_leaves")); } } if (r < 24 && r > 8 && u(seed, x, z, 6993) < 0.03) w.set(x, y0 + 1, z, half(Blocks.BIRCH_SLAB, false)); return; }
            if (Math.abs(nn(seed, x, z, 90, 6994) - 0.5) < 0.012) { w.set(x, g, z, v(Blocks.SMOOTH_SANDSTONE)); return; }
            int c = 10, i = fd(x, c), j = fd(z, c), tx = i * c + 2 + ri(seed, i, j, 6995, 6), tz = j * c + 2 + ri(seed, i, j, 6996, 6); double d = Math.hypot(x - tx, z - tz); if (u(seed, i, j, 6997) < 0.75 && Math.hypot(fm(tx, P) - 210, fm(tz, P) - 210) > 56) { int ty = ground(seed, tx, tz), H = 16 + ri(seed, i, j, 6998, 14); if (d < 1.2) { w.fill(x, Math.min(g, ty), ty + H, z, m("sketch_bark")); return; } double br = nn(seed, x, z, 3, 6999); if (d < 5.5 && br > 0.42) { int yy = ty + H - 6 + (int) (d * 1.3) + (int) (br * 4); w.fill(x, yy, yy + (br > 0.6 ? 2 : 0), z, d < 3 ? m("sketch_bark") : m("sketch_leaves")); } }
            double k = u(seed, x, z, 7000); if (k < 0.06) w.set(x, g + 1, z, v(Blocks.SNOW).setValue(net.minecraft.world.level.block.SnowLayerBlock.LAYERS, 1 + (int) (k * 50))); else if (k < 0.066) w.set(x, g + 1, z, v(Blocks.DEAD_BUSH));
        }
    }

    /** 茫白景象：裝修到一半的白色大宅。梯子、鋸子、白油漆都在，工人走了。 */
    static final class L484 extends Kit4 {
        static final int C = 30, FH = 10, FL = 5;
        L484() { super("level_484"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, C) * C + 2, F + 1, fd(z, C) * C + 2); }

        @Override public void column(Writer w, int x, int z, long seed) {
            BlockState W = m("whiteout_quartz"), T = v(Blocks.QUARTZ_BRICKS); w.fill(x, F - 5, F + FL * FH + 6, z, W); int a = fm(x, C), b = fm(z, C), i = fd(x, C), j = fd(z, C); boolean atrium = u(seed, fd(i, 2), fd(j, 2), 7010) < 0.3;
            for (int f = 0; f < FL; f++) {
                int y = F + f * FH; double k = u(seed, i, j * 9 + f, 7011); boolean hall = a < 5 || b < 5; if (hall) { w.fill(x, y + 1, y + FH - 2, z, AIR); w.set(x, y, z, fm(a + b, 6) == 0 ? T : W); if ((a == 0 && b == 17 || b == 0 && a == 17) && k > 0.5) w.fill(x, y + 2, y + 4, z, m("faded_photo")); if (a == 2 && b == 15 && k < 0.4) { w.fill(x, y + 1, y + 5, z, v(Blocks.LADDER)); } if (a == 3 && b == 15 && k < 0.4) w.fill(x, y + 1, y + 1, z, m("paint_bucket")); if (u(seed, x, z + f * 77, 7012) < 0.006) w.set(x, y + 1, z, m("paint_bucket"));
                    if (a == 2 && b == 22 && k > 0.3 && k < 0.55) { w.set(x, y + FH - 2, z, half(Blocks.SMOOTH_QUARTZ_SLAB, true)); } if ((a == 2) && (b == 21 || b == 23) && k > 0.3 && k < 0.55) w.set(x, y + FH - 2, z, step(Blocks.QUARTZ_STAIRS, b == 21 ? N : S, true)); if (f > 0 && atrium && a > 0 && a < 4 && b > 8 && b < 20 && k < 0.3) w.fill(x, y - 1, y, z, AIR);
                    int s = b - 6; if (f < FL - 1 && fm(i + j + f, 2) == 0 && a < 4 && a > 0 && s >= 0 && s < FH) { w.fill(x, y + 1 + s, y + FH + 3, z, AIR); w.set(x, y + 1 + s, z, step(Blocks.QUARTZ_STAIRS, S, false)); if (s > 0) w.fill(x, y + 1, y + s, z, W); } continue; }
                boolean e = a == 5 || b == 5 || a == C - 1 || b == C - 1; if (e) { boolean door = a == 5 && Math.abs(b - 17) < 2 || b == 5 && Math.abs(a - 17) < 2, hole = u(seed, fd(x, 3), fd(z, 3) + f * 50, 7013) < 0.07; if (door) { w.fill(x, y + 1, y + 4, z, AIR); if (k < 0.05 && a == 5 && b == 17) { w.fill(x, y + 1, y + 4, z, W); exit(w, x, y + 1, z, "white"); } } else if (hole) { w.fill(x, y + 2, y + 5, z, u(seed, x, z, 7014) < 0.5 ? AIR : m("drywall")); } continue; }
                w.fill(x, y + 1, y + FH - 2, z, AIR); if (k < 0.12 && a > 9 && a < 24 && b > 9 && b < 24) w.set(x, y + FH - 1, z, AIR); double d = Math.hypot(a - 17, b - 17);
                if (k < 0.25) { if (d < 3.2) w.fill(x, y + 1, y + 1, z, T); if (d < 1.6) { w.fill(x, y + 2, y + 6, z, v(Blocks.QUARTZ_PILLAR)); w.set(x, y + 7, z, m("exhibit_bust")); if (d >= 0.5) w.set(x, y + 7, z, AIR); } if (a == 27 && b > 11 && b < 23 && fm(b, 4) != 0) w.fill(x, y + 2, y + 4, z, m("faded_photo")); }
                else if (k < 0.5) { if (fm(a, 7) == 1 && fm(b, 8) == 1) w.fill(x, y + 1, y + 6, z, v(Blocks.LADDER)); if (u(seed, x, z + f * 31, 7015) < 0.05) w.set(x, y + 1, z, m(u(seed, x, z, 7016) < 0.6 ? "paint_bucket" : "scattered_paper")); if (a > 20 && b == 24) w.set(x, y + 1, z, v(Blocks.STRIPPED_BIRCH_WOOD)); if (a == 24 && b == 23) w.set(x, y + 1, z, v(Blocks.STONECUTTER)); if (a == 8 && b == 26) w.chest(x, y + 1, z, N, h(seed, x, z + f, 7017)); }
                else if (k < 0.75) { int t = y + FH - 2; if (a > 12 && a < 22 && Math.abs(b - 17) < 2) w.set(x, t, z, half(Blocks.SMOOTH_QUARTZ_SLAB, true)); if (a > 12 && a < 22 && Math.abs(b - 17) == 2 && fm(a, 2) == 0) w.set(x, t, z, step(Blocks.QUARTZ_STAIRS, b < 17 ? N : S, true)); if (a == 26 && b > 10 && b < 24) w.fill(x, t - 2, t, z, v(Blocks.CHISELED_QUARTZ_BLOCK)); }
                else { int s = a - 8; if (b > 14 && b < 19 && s >= 0 && s < 7) { w.fill(x, y + 1, y + s, z, W); w.set(x, y + 1 + s, z, step(Blocks.QUARTZ_STAIRS, EAST, false)); } if (b > 14 && b < 19 && s >= 7) w.fill(x, y + 1, y + 7, z, W); if (a == 15 && b == 17) w.set(x, y + 8, z, m("exhibit_bust")); }
            }
        }
    }

    /** 蒙黑天空：同一種大宅，燒過、發霉、結滿蛛網。窗外永遠是假的午夜。 */
    static final class L485 extends Kit4 {
        static final int C = 30, FH = 9, FL = 4;
        L485() { super("level_485"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, C) * C + 2, F + 1, fd(z, C) * C + 14); }

        @Override public void column(Writer w, int x, int z, long seed) {
            w.fill(x, F - 6, F + FL * FH + 5, z, BLACK); int a = fm(x, C), b = fm(z, C), i = fd(x, C), j = fd(z, C); double burnt = nn(seed, x, z, 46, 7021), mold = nn(seed, x, z, 7, 7022); BlockState rug = m("deep_red_wall");
            for (int f = 0; f < FL; f++) {
                int y = F + f * FH; double k = u(seed, i, j * 9 + f, 7023); BlockState wall = burnt > 0.6 ? m("charred_wood") : mold > 0.72 ? m("moldy_wall") : a < 5 || b < 5 ? m("deep_red_wall") : v(Blocks.DARK_OAK_PLANKS); boolean hole = f > 0 && nn(seed, x, z + f * 300, 9, 7024) > 0.8; w.set(x, y, z, hole ? AIR : burnt > 0.6 ? m("charred_floor") : m("rotten_planks")); if (hole) w.set(x, y - 1, z, AIR);
                boolean hall = a < 5 || b < 5; if (hall) { w.fill(x, y + 1, y + FH - 2, z, AIR); if (a > 0 && a < 4 && b > 4 || b > 0 && b < 4 && a > 4) if (!hole) w.set(x, y, z, v(Blocks.RED_WOOL)); if ((a == 0 && fm(b, 8) == 2 || b == 0 && fm(a, 8) == 2) && k > 0.3) w.fill(x, y + 2, y + 4, z, m("fake_night_window")); if (a == 2 && fm(b, 10) == 7) w.set(x, y + FH - 2, z, u(seed, x, z + f, 7025) < 0.6 ? m("dim_bulb") : v(Blocks.CHAIN)); if (u(seed, x, z + f * 41, 7026) < 0.02) w.set(x, y + FH - 2 - ri(seed, x, z, 7027, 2), z, v(Blocks.COBWEB));
                    int s = b - 6; if (f < FL - 1 && fm(i + j + f, 2) == 0 && a < 4 && a > 0 && s >= 0 && s < FH) { w.fill(x, y + 1 + s, y + FH + 3, z, AIR); w.set(x, y + 1 + s, z, u(seed, x, z, 7028) < 0.08 ? AIR : step(Blocks.DARK_OAK_STAIRS, S, false)); if (s > 0) w.fill(x, y + 1, y + s, z, m("rotten_planks")); } continue; }
                boolean e = a == 5 || b == 5 || a == C - 1 || b == C - 1; if (e) { boolean door = a == 5 && Math.abs(b - 17) < 2 || b == 5 && Math.abs(a - 17) < 2; w.fill(x, y + 1, y + FH - 1, z, wall); if (door) w.fill(x, y + 1, y + 4, z, AIR); else if ((a == C - 1 && fm(b, 7) < 2 || b == C - 1 && fm(a, 7) < 2)) w.fill(x, y + 2, y + 4, z, m("fake_night_window")); else if (k < 0.12 && a == 5 && b == 12) w.set(x, y + 3, z, m("bride_photo")); continue; }
                w.fill(x, y + 1, y + FH - 2, z, AIR); w.set(x, y + FH - 1, z, wall); if (u(seed, x, z + f * 7, 7029) < 0.012) w.set(x, y + FH - 2, z, v(Blocks.COBWEB)); if (hole) continue; if (burnt > 0.6) { if (u(seed, x, z, 7030) < 0.08) w.set(x, y + 1, z, m("soot")); continue; }
                if (k < 0.35) { if (a > 12 && a < 22 && Math.abs(b - 17) < 2) w.set(x, y + 1, z, half(Blocks.DARK_OAK_SLAB, true)); if (a > 12 && a < 22 && Math.abs(b - 17) == 2 && fm(a, 2) == 0) w.set(x, y + 1, z, step(Blocks.DARK_OAK_STAIRS, b < 17 ? N : S, false)); if (a == 17 && b == 17) w.set(x, y + 2, z, v(Blocks.CANDLE)); } else if (k < 0.6) { if (b == 27 && a > 8 && a < 26) w.fill(x, y + 1, y + 5, z, u(seed, x, z, 7031) < 0.5 ? m("antique_books") : v(Blocks.BOOKSHELF)); if (a == 17 && b == 14) w.set(x, y + 1, z, seat("seat_red", S)); if (a == 26 && b == 9) w.chest(x, y + 1, z, WEST, h(seed, x, z + f, 7032)); } else if (k < 0.8) { if (a == 15 && b == 25) w.set(x, y + 1, z, bed(Blocks.BLACK_BED, S, false)); if (a == 15 && b == 26) w.set(x, y + 1, z, bed(Blocks.BLACK_BED, S, true)); if (a == 24 && b > 22) w.fill(x, y + 1, y + 3, z, m("clothes_2")); }
                if (k > 0.8 && a == 26 && b == 17) w.fill(x, y + 1, y + 3, z, m("dirty_mirror"));
            }
        }
    }

    /** Ground 486：1961 年以後就沒有再動過的俄羅斯小鎮。反應爐裡的光還亮著。「這也是我的家。」 */
    static final class L486 extends Kit4 {
        static final int P = 860;
        L486() { super("level_486"); }
        static double creek(long s, int x, int z) { return Math.abs(fm(x, P) - 90 - Math.sin(z / 47.0) * 16 - Math.sin(z / 19.0) * 4); }
        static int ground(long s, int x, int z) { double t = Math.min(1, Math.max(0, Math.max(Math.abs(fm(x, P) - 430), Math.abs(fm(z, P) - 430)) - 200) / 60.0), c = creek(s, x, z); int g = F + 12 + (int) (nn(s, x, z, 80, 7041) * 10 * t); return c < 12 ? Math.min(g, F + 9 + (int) (c * 0.45)) : g; }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 130, sz = fd(z, P) * P + 430; return at(sx, ground(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int g = ground(seed, x, z), a = fm(x, P) - 430, b = fm(z, P) - 430, y = F + 12; double c = creek(seed, x, z); terr(w, x, z, g, c < 7 ? u(seed, x, z, 7042) < 0.5 ? GRAVEL : COBBLE : nn(seed, x, z, 14, 7043) > 0.6 ? m("poisoned_soil") : nn(seed, x, z, 9, 7044) > 0.6 ? v(Blocks.COARSE_DIRT) : v(Blocks.PODZOL), DIRT); if (c < 7 && g < F + 11) w.fill(x, g + 1, F + 11, z, m("green_slick")); if (c < 7) { if (u(seed, x, z, 7045) < 0.05) w.fill(x, g + 1, F + 12, z, COBBLE); return; }
            boolean town = Math.abs(a) < 200 && Math.abs(b) < 200; if (!town) { int q = 8, i = fd(x, q), j = fd(z, q), tx = i * q + 1 + ri(seed, i, j, 7046, 6), tz = j * q + 1 + ri(seed, i, j, 7047, 6); if (Math.abs(b) < 5) { w.set(x, g, z, m("asphalt")); return; } if (x == tx && z == tz && u(seed, i, j, 7048) < 0.7) { int H = 9 + ri(seed, i, j, 7049, 14); w.fill(x, g + 1, g + H, z, v(Blocks.STRIPPED_SPRUCE_LOG)); return; } int dd = Math.abs(x - tx) + Math.abs(z - tz); if (dd == 1 && u(seed, i, j, 7048) < 0.7) { int H = 9 + ri(seed, i, j, 7049, 14), ty = ground(seed, tx, tz); for (int k = 4; k < H; k++) if (u(seed, x, z * 50 + k, 7050) < 0.4) w.set(x, ty + k, z, v(Blocks.SPRUCE_FENCE)); } if (u(seed, x, z, 7051) < 0.04) w.set(x, g + 1, z, v(Blocks.DEAD_BUSH)); return; }
            // 市中心的核電廠：炸開的廠房，裡面還在發光
            if (Math.abs(a - 20) < 62 && Math.abs(b) < 40) { int p = a - 20, ax = Math.abs(p), az = Math.abs(b); double r = Math.hypot(p + 18, b); w.set(x, y, z, m("cracked_earth")); int top = 34 - (int) (nn(seed, x, z, 9, 7052) * 12) - (int) Math.max(0, 22 - r) ; boolean shell = ax > 57 && ax < 61 && az < 34 || az > 30 && az < 34 && ax < 61; if (r < 15) { w.set(x, y, z, r < 9 ? m("reactor_glow") : m("scorched_grit")); if (r < 9) w.fill(x, y - 6, y, z, r < 7 ? m("reactor_glow") : v(Blocks.MAGMA_BLOCK)); if (r > 12) w.fill(x, y + 1, y + 3 + (int) (nn(seed, x, z, 4, 7053) * 9), z, m("damp_concrete")); return; } if (shell) { w.fill(x, y + 1, y + Math.max(5, top), z, m("soviet_panel")); if (az > 30 && fm(p, 9) < 4) w.fill(x, y + 8, y + 14, z, AIR); if (Math.abs(p) < 4 && b > 0) w.fill(x, y + 1, y + 6, z, AIR); } else if (ax < 58 && az < 31) { if (nn(seed, x, z, 6, 7054) > 0.7) w.fill(x, y + 1, y + 1 + ri(seed, x, z, 7055, 3), z, m("damp_concrete")); if (ax > 30 && fm(az, 15) < 5 && fm(ax, 14) < 6) w.fill(x, y + 1, y + 9, z, m("boiler_plate")); if (ax > 24 && fm(x, 12) == 0) w.set(x, y + 26, z, m("rail_iron")); } return; }
            if (Math.hypot(a - 100, b + 26) < 9) { double r = Math.hypot(a - 100, b + 26); for (int k = 0; k < 74; k++) { double rr = 8 - k * 0.055; if (r < rr && r > rr - 1.6) w.set(x, y + 1 + k, z, k / 8 % 2 == 0 ? v(Blocks.WHITE_CONCRETE) : v(Blocks.RED_CONCRETE)); } return; }
            int B = 50, p = fm(a, B), q = fm(b, B), i = fd(a, B), j = fd(b, B); if (p < 8 || q < 8) { w.set(x, y, z, (p > 1 && p < 6 || q > 1 && q < 6) ? u(seed, x, z, 7056) < 0.1 ? m("cracked_earth") : m("asphalt") : m("sidewalk")); if (p == 7 && fm(b, 25) == 12) { w.fill(x, y + 1, y + 6, z, v(Blocks.IRON_BARS)); } if (u(seed, x, z, 7057) < 0.02) w.set(x, y + 1, z, v(Blocks.DEAD_BUSH)); return; }
            double k = u(seed, i, j, 7058); int pp = p - 13, qq = q - 14; if (k < 0.7 && pp >= 0 && pp < 32 && qq >= 0 && qq < 13) {           // 五層樓的赫魯雪夫樓
                int fl = 5; boolean e = pp == 0 || pp == 31 || qq == 0 || qq == 12; w.set(x, y, z, v(Blocks.SMOOTH_STONE)); for (int f = 0; f < fl; f++) { int yy = y + f * 5; w.fill(x, yy + 1, yy + 4, z, e ? m("soviet_panel") : AIR); w.set(x, yy + 5, z, e ? m("damp_concrete") : v(Blocks.SMOOTH_STONE)); if (e && (qq == 0 || qq == 12) && fm(pp, 4) > 1 && !(f == 0 && qq == 12)) w.fill(x, yy + 2, yy + 3, z, u(seed, x, z + f * 9, 7059) < 0.45 ? AIR : PANE); if (!e && (fm(pp, 8) == 7 && qq != 6 && qq != 5 || qq == 7 && fm(pp, 8) != 3)) w.fill(x, yy + 1, yy + 4, z, m("peeling_wallpaper")); if (f == 0 && qq == 12 && fm(pp, 8) == 3) w.fill(x, yy + 1, yy + 3, z, AIR); if (pp > 0 && pp < 7 && qq == 9 && f < fl) { int s = pp - 1; w.fill(x, yy + 1 + s, yy + 5, z, AIR); if (s < 5) w.set(x, yy + 1 + s, z, step(Blocks.STONE_BRICK_STAIRS, EAST, false)); } if (!e && fm(pp, 8) == 2 && qq == 2 && u(seed, pp, qq + f * 3 + i * 7 + j, 7060) < 0.5) w.set(x, yy + 1, z, m("old_mattress")); if (!e && fm(pp, 8) == 5 && qq == 1) w.set(x, yy + 1, z, u(seed, pp + i, f + j, 7061) < 0.12 ? v(Blocks.BARREL) : m("table_wood")); if (pp == 30 && qq == 1 && f == 4) w.chest(x, yy + 1, z, S, h(seed, x, z, 7062)); } return; }
            if (u(seed, x, z, 7063) < 0.05) w.set(x, y + 1, z, v(Blocks.DEAD_BUSH)); if (fm(p, 21) == 10 && fm(q, 21) == 10) w.fill(x, y + 1, y + 9, z, v(Blocks.SPRUCE_FENCE)); w.set(x, y, z, nn(seed, x, z, 8, 7064) > 0.55 ? m("poisoned_soil") : v(Blocks.COARSE_DIRT));
        }
    }

    /** 熙雍：聚會所接著聚會所。教室、摺疊椅的大廳、洗禮池、管風琴。 */
    static final class L490 extends Kit4 {
        static final int C = 52;
        L490() { super("level_490"); }
        static int kind(long s, int i, int j) { double k = u(s, i, j, 7071); return k < 0.3 ? 0 : k < 0.55 ? 1 : k < 0.72 ? 2 : k < 0.9 ? 3 : 4; }
        @Override public BlockPos spawn(int x, int z, long seed) { int i = fd(x, C), j = fd(z, C); for (int k = 0; k < 80; k++) if (kind(seed, i + k % 9, j + k / 9) == 2) return at((i + k % 9) * C + 29, F + 1, (j + k / 9) * C + 38); return at(i * C + 2, F + 1, j * C + 20); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, C), b = fm(z, C), i = fd(x, C), j = fd(z, C), kd = kind(seed, i, j); BlockState cmu = m("painted_cmu"), white = v(Blocks.WHITE_TERRACOTTA), oak = v(Blocks.STRIPPED_OAK_WOOD); w.fill(x, F - 6, F + 26, z, STONE); if (a < 5 || b < 5) { w.set(x, F, z, m("zion_carpet")); w.fill(x, F + 1, F + 4, z, AIR); w.set(x, F + 5, z, a == 2 && fm(b, 8) == 4 || b == 2 && fm(a, 8) == 4 ? LAMP : m("clean_ceiling")); if (a == 0 && fm(b, 17) == 11 || b == 0 && fm(a, 17) == 11) w.fill(x, F + 2, F + 3, z, m(u(seed, x, z, 7072) < 0.06 ? "cursed_painting" : u(seed, x, z, 7072) < 0.5 ? "art_field" : "art_temple")); if (b == 0 && a > 5 && fm(a, 26) == 20) w.set(x, F + 1, z, seat("seat_green", S)); return; }
            int p = a - 5, q = b - 5, W = C - 5, H = kd == 0 ? 6 : kd == 1 ? 14 : kd == 2 ? 8 : 4; boolean e = p == 0 || q == 0; if (e) { boolean d = Math.abs((p == 0 ? q : p) - 23) < 2; w.fill(x, F + 1, F + H, z, kd == 1 ? v(Blocks.BRICKS) : white); if (kd == 4) w.fill(x, F + 1, F + 4, z, v(Blocks.BRICKS)); if (d) w.fill(x, F + 1, F + 3, z, AIR); return; }
            w.fill(x, F + 1, F + H, z, AIR); w.set(x, F, z, m("zion_carpet")); w.set(x, F + H + 1, z, fm(p, 9) == 4 && fm(q, 7) < 3 ? LAMP : m("clean_ceiling"));
            switch (kd) {
                case 0 -> { int c = fm(p, 23), d = fm(q, 23); if (c == 22 || d == 22 && p != 0) { w.fill(x, F + 1, F + H, z, cmu); if (c == 22 && Math.abs(d - 11) < 2 || d == 22 && Math.abs(c - 11) < 2) w.fill(x, F + 1, F + 3, z, AIR); return; } if (c > 5 && c < 18 && d > 5 && d < 18 && fm(d, 3) == 0) w.set(x, F + 1, z, fm(c, 2) == 0 ? m("plastic_chairs") : AIR); if (d == 1 && c > 5 && c < 17) w.fill(x, F + 2, F + 3, z, m("chalkboard")); if (d == 3 && c == 11) w.set(x, F + 1, z, v(Blocks.LECTERN)); if (c == 20 && d == 2) w.set(x, F + 1, z, m("table_wood")); if (c == 20 && d == 20 && u(seed, x, z, 7073) < 0.12) w.chest(x, F + 1, z, N, h(seed, x, z, 7074)); }
                case 1 -> { int c = Math.abs(p - 23), hh = 14 - c / 3; w.fill(x, F + hh + 1, F + 15, z, oak); if (c == 22) { w.fill(x, F + 1, F + 14, z, v(Blocks.BRICKS)); if (fm(q, 8) < 2) w.fill(x, F + 4, F + 9, z, v(Blocks.YELLOW_STAINED_GLASS)); return; } if (q < 12) { if (q < 10) w.set(x, F + 1, z, m("zion_carpet")); if (q == 1 && c < 13) w.fill(x, F + 2, F + 6 + (13 - c) / 2, z, m("organ_pipes")); if (q == 4 && c < 3) w.set(x, F + 2, z, c == 0 ? m("piano_keys") : oak); if (q == 6 && c == 0) w.set(x, F + 2, z, seat("seat_wood", N)); if (q == 9 && c == 0) w.set(x, F + 2, z, v(Blocks.LECTERN)); if (q == 7 && c > 5 && c < 18) w.set(x, F + 2, z, seat("seat_wood", S)); } else if (c > 2 && c < 20 && fm(q, 3) == 0 && q > 14) w.set(x, F + 1, z, step(Blocks.OAK_STAIRS, S, false)); if (fm(q, 9) == 6 && c == 9) { w.fill(x, F + 9, F + 14, z, CHAIN); w.set(x, F + 8, z, glow(15)); } if (fm(q, 9) == 2 && (c == 0 || c == 14)) w.set(x, F + 6, z, glow(13)); }
                case 2 -> { int c = Math.abs(p - 24), d = Math.abs(q - 20); if (c < 9 && d < 7) { w.fill(x, F - 4, F, z, m("bath_tile")); w.set(x, F - 3, z, fm(p, 4) == 0 && fm(q, 4) == 0 ? m("pool_light") : v(Blocks.PRISMARINE_BRICKS)); w.fill(x, F - 2, F, z, WATER); if (c == 8 || d == 6) w.fill(x, F - 3, F, z, v(Blocks.PRISMARINE_BRICKS)); if (d < 2 && q > 0 && p - 24 < -3) { int s = 24 - p - 3; w.fill(x, F - 3, F - 3 + s, z, v(Blocks.PRISMARINE_BRICKS)); if (s > 2) w.set(x, F, z, WATER); } } else { w.set(x, F, z, m("bath_tile")); if (c == 9 && d < 8 && d > 2 || d == 7 && c < 9) w.set(x, F + 1, z, v(Blocks.IRON_BARS)); } if (q == 1 && c < 10) w.fill(x, F + 2, F + 6, z, m("sea_mural")); if (q > 34 && fm(q, 3) == 0 && c < 16) w.set(x, F + 1, z, m("plastic_chairs")); if (c == 21 && q == 20) w.chest(x, F + 1, z, p < 24 ? EAST : WEST, h(seed, x, z, 7075)); }
                case 3 -> { if (q == 23) { w.fill(x, F + 1, F + 4, z, v(Blocks.BRICKS)); if (Math.abs(p - 23) < 2) w.fill(x, F + 1, F + 3, z, AIR); return; } if (q < 23) { if (q == 2) w.set(x, F + 1, z, fm(p, 8) == 3 ? v(Blocks.FURNACE).setValue(net.minecraft.world.level.block.FurnaceBlock.FACING, S) : fm(p, 8) == 6 ? v(Blocks.CAULDRON) : v(Blocks.STRIPPED_BIRCH_WOOD)); if (q > 7 && q < 18 && fm(p, 8) == 4) w.set(x, F + 1, z, m("table_white")); if (q > 7 && q < 18 && (fm(p, 8) == 3 || fm(p, 8) == 5) && fm(q, 2) == 0) w.set(x, F + 1, z, seat("seat_wood", fm(p, 8) == 3 ? EAST : WEST)); } else { if (fm(p, 6) == 3 && fm(q, 5) == 2) w.set(x, F + 1, z, seat("seat_green", N)); if (q == 45 && fm(p, 5) < 3) w.fill(x, F + 1, F + 2, z, v(Blocks.BOOKSHELF)); } }
                default -> { w.set(x, F + 5, z, AIR); w.fill(x, F + 5, F + 18, z, AIR); w.set(x, F + 19, z, glow(12)); boolean path = Math.abs(p - 23) < 2 || Math.abs(q - 23) < 2; w.set(x, F, z, path ? v(Blocks.STONE_BRICKS) : GRASS); double r = Math.hypot(p - 23, q - 23); if (r < 5) { w.set(x, F, z, r < 3.6 ? v(Blocks.CHISELED_STONE_BRICKS) : v(Blocks.STONE_BRICKS)); if (r > 3.6) w.set(x, F + 1, z, half(Blocks.STONE_BRICK_SLAB, false)); if (r < 1) w.fill(x, F + 1, F + 5, z, v(Blocks.QUARTZ_PILLAR)); return; } if (!path && u(seed, x, z, 7076) < 0.15) w.set(x, F + 1, z, v(u(seed, x, z, 7077) < 0.5 ? Blocks.LILY_OF_THE_VALLEY : Blocks.WHITE_TULIP)); if (!path && fm(p, 14) == 10 && fm(q, 14) == 10) { w.fill(x, F + 1, F + 5, z, v(Blocks.OAK_LOG)); } double t = Math.hypot(fm(p, 14) - 10, fm(q, 14) - 10); if (t < 3.6 && t >= 1) w.fill(x, F + 5, F + 9 - (int) t, z, leaf(Blocks.OAK_LEAVES)); if (p == 23 && q == 46) exit(w, x, F + 1, z, "wooden"); }
            }
        }
    }

    /** 鏡湖高中：每走 0.9 公里就回到原地的白橡樹林。中央的學校，和學校中庭那面什麼都看得到的湖。 */
    static final class L494 extends Kit4 {
        static final int P = 900;
        L494() { super("level_494"); }
        static double lake(int a, int b) { return Math.hypot(a, b) + 2.4 * Math.sin(Math.atan2(b, a) * 3); }
        static int ground(long s, int x, int z) { int a = fm(x, P) - 450, b = fm(z, P) - 450; double r = Math.max(Math.abs(a), Math.abs(b)), t = Math.min(1, Math.max(0, r - 80) / 50.0); int g = F + 10 + (int) ((nn(s, fm(x, P), fm(z, P), 70, 7081) - 0.3) * 9 * t); double l = lake(a, b); return l < 26 ? F + 9 - (int) Math.min(13, (26 - l) * 0.8) : g; }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 450, sz = fd(z, P) * P + 450 + 130; return at(sx, ground(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int g = ground(seed, x, z), a = fm(x, P) - 450, b = fm(z, P) - 450, ax = Math.abs(a), az = Math.abs(b), y = F + 10; double l = lake(a, b); terr(w, x, z, g, l < 26 ? MUD : nn(seed, x, z, 11, 7082) > 0.62 ? v(Blocks.COARSE_DIRT) : m("sepia_grass"), DIRT); if (l < 26) { w.fill(x, g + 1, F + 9, z, WATER); if (l < 9) { w.set(x, g, z, m("mirror_bed")); w.set(x, g - 1, z, MUD); } return; }
            if (ax < 74 && az < 66 && (ax > 42 || az > 40)) {                            // 回字型的三層老校舍，北翼塌了一角
                boolean ruin = a > 30 && b < -30; double br = nn(seed, x, z, 7, 7083); int fl = 3; w.set(x, y, z, m("school_floor")); boolean out = ax == 73 || az == 65, in = ax == 43 && az <= 41 || az == 41 && ax <= 43; int o = ax == 73 || ax == 43 && az <= 41 ? b : a; for (int f = 0; f < fl; f++) { int yy = y + f * 6; if (ruin && br * 3.4 < f + 0.4) break; boolean gate = f == 0 && ax < 3 && b > 0 || f == 0 && ax < 2 && b < 0 && !out; w.fill(x, yy + 1, yy + 5, z, out || in ? v(Blocks.BRICKS) : AIR); w.set(x, yy + 6, z, out || in ? v(Blocks.SMOOTH_SANDSTONE) : f == fl - 1 ? v(Blocks.DARK_OAK_PLANKS) : m("school_floor")); if (gate) { w.fill(x, yy + 1, yy + 4, z, AIR); continue; } if (out || in) { if (fm(o, 6) > 1 && fm(o, 6) < 5) w.fill(x, yy + 2, yy + 4, z, u(seed, x, z + f * 9, 7084) < 0.4 ? AIR : PANE); continue; }
                    boolean ew = ax > 43 && az <= 41 || ax > 43; int depth = ax > 43 && az < 41 ? 73 - ax : 65 - az, along = ax > 43 && az < 41 ? b : a; if (ax > 43 && az >= 41) { depth = Math.min(73 - ax, 65 - az); along = 0; } boolean partition = depth == 15 && fm(along, 16) > 1; if (partition) { w.fill(x, yy + 1, yy + 5, z, m("school_stripe")); if (fm(along, 16) == 14) w.fill(x, yy + 1, yy + 3, z, AIR); } else if (depth < 15 && fm(along, 16) == 0 && !(ax > 43 && az >= 41)) w.fill(x, yy + 1, yy + 5, z, m("school_stripe")); else if (depth < 15 && !(ax > 43 && az >= 41)) { int c = fm(along, 16); if (fm(c, 3) == 0 && fm(depth, 3) == 1 && depth > 2 && depth < 13) w.set(x, yy + 1, z, u(seed, x, z + f, 7085) < 0.75 ? m("table_wood") : AIR); if (c == 1 && depth > 4 && depth < 11) w.fill(x, yy + 2, yy + 3, z, m("chalkboard")); if (c == 13 && depth == 2 && u(seed, x, z + f, 7086) < 0.08) w.chest(x, yy + 1, z, N, h(seed, x, z + f, 7087)); } else if (depth == 16 && fm(along, 5) < 3) w.fill(x, yy + 1, yy + 2, z, m("school_locker"));
                    if (f < 2 && ax > 46 && ax < 54 && b > 47 && b < 50 && a < 0) { int s = ax - 47; w.fill(x, yy + 1 + s, yy + 9, z, AIR); if (s < 6 && s >= 0) w.set(x, yy + 1 + s, z, step(Blocks.OAK_STAIRS, WEST, false)); } } if (u(seed, x, z, 7088) < 0.02) w.set(x, y + 1, z, m("scattered_paper")); return; }
            if (b > 65 && ax < 4) { w.set(x, g, z, GRAVEL); return; } if (ax < 44 && az < 42) { if (l < 30 && u(seed, x, z, 7089) < 0.25) w.fill(x, g + 1, g + 2, z, m("cattail")); else if (Outdoor2.tree(w, x, z, g, 15, 9, 0.35, Blocks.STRIPPED_OAK_LOG, leaf(Blocks.OAK_LEAVES), seed, 7090, (s, t) -> { int p = fm(s, P) - 450, q = fm(t, P) - 450; return lake(p, q) < 31 || Math.abs(p) > 38 || Math.abs(q) > 36 ? -60 : F + 10; })) return; return; }
            if (Outdoor2.tree(w, x, z, g, 11, 15, 0.8, Blocks.BIRCH_LOG, leaf(Blocks.OAK_LEAVES), seed, 7096, (s, t) -> { int p = Math.abs(fm(s, P) - 450), q = Math.abs(fm(t, P) - 450); return p < 80 && q < 72 || p < 6 || p > 446 || q > 446 ? -60 : ground(seed, s, t); })) return; if (u(seed, x, z, 7102) < 0.2) w.set(x, g + 1, z, v(u(seed, x, z, 7103) < 0.5 ? Blocks.DEAD_BUSH : Blocks.FERN));
        }
    }

    /** 冥河阿刻戎：灰沙、黑水。擺渡人提著這裡唯一有顏色的東西。 */
    static final class L495 extends Kit4 {
        static final int P = 760;
        L495() { super("level_495"); }
        static double river(int x, int z) { return fm(x, P) - 380 - Math.sin(z / 83.0) * 46 - Math.sin(z / 37.0) * 12; }
        static int bank(int z) { return (int) (380 + Math.sin(z / 83.0) * 46 + Math.sin(z / 37.0) * 12); }
        static int ground(long s, int x, int z) { double d = Math.abs(river(x, z)); return d < 78 ? F - 3 - (int) ((78 - d) / 7) : F + (int) Math.min(6, (d - 78) / 5) + (int) (Math.max(0, d - 110) / 270 * nn(s, x, z, 60, 7111) * 26); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sz = fd(z, 190) * 190 + 70, sx = fd(x, P) * P + bank(sz) + 104; return at(sx, ground(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            double o = river(x, z), d = Math.abs(o); int g = ground(seed, x, z); terr(w, x, z, g, m("acheron_sand"), m("acheron_sand")); int zz = fm(z, 190) - 70, bx = bank(z - zz); int a = fm(x, P) - bx; if (d < 78) { w.fill(x, g + 1, F, z, WATER); if (g < F - 4) w.set(x, g + 1, z, WATER); }
            if (Math.abs(zz) < 9 && a > 62 && a < 92) {                                    // 渡口：船、篙、燈
                if (Math.abs(zz) < 2 && a > 72 && a < 90) { w.set(x, F + 1, z, v(Blocks.DARK_OAK_PLANKS)); if (a % 6 == 0 && Math.abs(zz) == 1) w.fill(x, g + 1, F + 1, z, v(Blocks.DARK_OAK_LOG)); } double hull = Math.hypot((zz) / 7.0, (a - 67) / 2.8); if (hull < 1 && a > 63) { w.set(x, F, z, v(Blocks.DARK_OAK_PLANKS)); if (hull > 0.72) w.set(x, F + 1, z, v(Blocks.DARK_OAK_PLANKS)); } if (a == 67 && zz == -3) { w.set(x, F + 1, z, m("ferryman_lo")); w.set(x, F + 2, z, m("ferryman_hi")); } if (a == 67 && zz == -6) { w.fill(x, F + 1, F + 4, z, v(Blocks.DARK_OAK_FENCE)); w.set(x, F + 5, z, m("ferry_lamp")); } if (a == 70 && zz < 3 && zz > -4 && hull >= 1) w.set(x, F + 1, z, v(Blocks.DARK_OAK_PLANKS)); return; }
            if (d > 90 && u(seed, x, z, 7112) < 0.0014) w.fill(x, g + 1, g + 1 + ri(seed, x, z, 7113, 3), z, v(Blocks.LIGHT_GRAY_CONCRETE)); if (d > 80 && d < 100 && fm(z, 23) == 5 && u(seed, x, z, 7114) < 0.08) { w.set(x, g + 1, z, m("mourner")); }          // 河邊排著隊的人影
            int c = 60, i = fd(x, c), j = fd(z, c), tx = i * c + 30, tz = j * c + 30; if (d > 120 && u(seed, i, j, 7115) < 0.3 && x == tx && z == tz) w.fill(x, g + 1, g + 7 + ri(seed, i, j, 7116, 8), z, v(Blocks.GRAY_CONCRETE)); else if (d > 120 && u(seed, i, j, 7115) < 0.3 && Math.abs(x - tx) + Math.abs(z - tz) < 5 && (x == tx || z == tz)) { int k = Math.abs(x - tx) + Math.abs(z - tz); w.set(x, ground(seed, tx, tz) + 5 + k + fm(x + z, 2), z, v(Blocks.GRAY_CONCRETE)); }
        }
    }

    /** 迷宮：森林、洞穴、泥磚大廳、叢林、天花板上倒著長的林子，全部互相穿插。 */
    static final class L499 extends Kit4 {
        static final int TOP = F + 58;
        L499() { super("level_499"); }
        static int zone(long s, int x, int z) { double k = nn(s, x, z, 150, 7121), q = nn(s, x, z, 90, 7122); return k < 0.36 ? 0 : k < 0.52 ? 1 : k < 0.68 ? 2 : q > 0.7 ? 4 : 3; }
        static int ground(long s, int x, int z) { return F + 8 + (int) (nn(s, x, z, 70, 7123) * 14); }
        static int roof(long s, int x, int z) { return TOP - 6 + (int) (nn(s, x, z, 60, 7124) * 14); }
        static boolean solid(long s, int x, int z) { return Math.min(Math.abs(nn(s, x, z, 64, 7125) - 0.5) * 64, Math.abs(nn(s, x, z, 92, 7126) - 0.5) * 92) > 11; }       // 通道以外都是實心
        @Override public BlockPos spawn(int x, int z, long seed) { for (int k = 0; k < 500; k++) { int sx = x + (k % 25) * 6, sz = z + k / 25 * 6; if (zone(seed, sx, sz) == 2 && !solid(seed, sx, sz) && fm(sx, 16) > 3 && fm(sz, 16) > 3) return at(sx, F + 9, sz); } return at(x, ground(seed, x, z) + 1, z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int zn = zone(seed, x, z), g = ground(seed, x, z), R = roof(seed, x, z); boolean rock = solid(seed, x, z); double riv = Math.abs(nn(seed, x, z, 80, 7127) - 0.5);
            if (zn == 2) {                                                                // 泥磚迷宮：紅棕色的牆、褪色的壁畫
                w.fill(x, F - 4, TOP + 12, z, STONE); g = F + 8; int c = 16, a = fm(x, c), b = fm(z, c), i = fd(x, c), j = fd(z, c), H = 9 + (int) (nn(seed, x, z, 100, 7128) * 10); boolean wa = a < 2, wb = b < 2, wall = wa && (b < 2 || u(seed, i, j, 7129) < 0.62) || wb && (a < 2 || u(seed, i, j, 7130) < 0.62); BlockState ad = m("adobe"); w.fill(x, F, g, z, ad); w.set(x, g, z, u(seed, x, z, 7131) < 0.15 ? v(Blocks.PACKED_MUD) : v(Blocks.BRICKS)); w.fill(x, g + 1, g + H, z, wall ? ad : AIR); w.set(x, g + H + 1, z, ad); if (wall && !(wa && wb)) { int o = wa ? b : a; if (o > 6 && o < 11 && u(seed, i * 2 + (wa ? 0 : 1), j, 7132) < 0.3) w.fill(x, g + 1, g + 5 - Math.abs(o - 8) / 2, z, AIR); else if (u(seed, x, z, 7133) < 0.05) w.set(x, g + 3, z, m("cave_painting")); } if (!wall) { if (u(seed, x, z, 7134) < 0.05) w.fill(x, g + H - ri(seed, x, z, 7135, 6), g + H, z, leaf(Blocks.OAK_LEAVES)); if (u(seed, x, z, 7136) < 0.05) w.set(x, g + 1, z, leaf(Blocks.JUNGLE_LEAVES)); if (a == 9 && b == 9 && u(seed, i, j, 7137) < 0.3) w.set(x, g + 4, z, m("ghost_light")); if (a == 3 && b == 3 && u(seed, i, j, 7138) < 0.03) w.chest(x, g + 1, z, S, h(seed, x, z, 7139)); if (a == 8 && b == 8 && fm(i, 3) == 0) { w.fill(x, g + H - 2, g + H, z, CHAIN); w.set(x, g + H - 3, z, v(Blocks.LANTERN).setValue(net.minecraft.world.level.block.LanternBlock.HANGING, true)); } } return; }
            BlockState in = zn == 1 ? STONE : zn == 4 ? BLACK : v(Blocks.PACKED_MUD); w.fill(x, 1, TOP + 14, z, in); w.set(x, 0, z, BEDROCK); if (rock && zn != 4) { if (nn(seed, x, z, 7, 7140) > 0.6) w.fill(x, g + 1, R, z, zn == 1 ? COBBLE : v(Blocks.MOSS_BLOCK)); return; }
            w.fill(x, g + 1, R, z, AIR); if (zn == 4) { w.set(x, g, z, u(seed, x, z, 7141) < 0.02 ? v(Blocks.CRYING_OBSIDIAN) : BLACK); return; } if (riv < 0.02) { w.fill(x, g - 2, g, z, WATER); w.set(x, g - 3, z, in); } else w.set(x, g, z, zn == 1 ? v(Blocks.MOSSY_COBBLESTONE) : GRASS);
            if (zn == 1) { w.set(x, R + 1, z, STONE); if (u(seed, x, z, 7142) < 0.02) w.fill(x, R - ri(seed, x, z, 7143, 9), R, z, STONE); if (riv > 0.03 && u(seed, x, z, 7144) < 0.02) w.set(x, g + 1, z, m("glow_shroom")); if (u(seed, x, z, 7145) < 0.0008) w.set(x, g + 4, z, m("ghost_light")); return; }
            // 天花板上的倒森林
            w.fill(x, R + 1, R + 2, z, GRASS); int c = 9, i = fd(x, c), j = fd(z, c), tx = i * c + 2 + ri(seed, i, j, 7146, 5), tz = j * c + 2 + ri(seed, i, j, 7147, 5); double d = Math.hypot(x - tx, z - tz); Block log = zn == 0 ? Blocks.OAK_LOG : Blocks.JUNGLE_LOG; BlockState lf = leaf(zn == 0 ? Blocks.OAK_LEAVES : Blocks.JUNGLE_LEAVES); double k = u(seed, i, j, 7148); boolean clear = !solid(seed, tx, tz);
            if (clear && k < 0.55) { int ty = roof(seed, tx, tz), H = 8 + ri(seed, i, j, 7149, 8); if (d < 0.8) w.fill(x, ty - H, ty, z, v(log)); else if (d < 4) { int q = (int) (d * 1.1); w.fill(x, ty - H - 3 + q, ty - H + 3 - q / 2, z, lf); } } if (clear && k > 0.35 && k < 0.95) { int ty = ground(seed, tx, tz), H = zn == 0 ? 9 + ri(seed, i, j, 7150, 6) : 13 + ri(seed, i, j, 7150, 9); if (d < 0.8) w.fill(x, Math.min(g, ty), ty + H, z, v(log)); else if (d < 4.4) { int q = (int) (d * 1.1); w.fill(x, ty + H - 3 + q / 2, ty + H + 3 - q, z, lf); } }
            if (fm(x, 64) == 20 && fm(z, 64) == 20) { w.fill(x, g + 1, R, z, v(log)); } if (fm(x, 64) == 20 && fm(z, 64) == 21) { w.fill(x, g + 1, R + 1, z, ladder(S)); w.set(x, R + 1, z, m("ceiling_hole")); w.set(x, R + 2, z, m("ceiling_hole")); return; }
            if (riv > 0.02) { double f = u(seed, x, z, 7151); if (f < 0.3) w.set(x, g + 1, z, v(f < 0.12 ? Blocks.FERN : Blocks.SHORT_GRASS)); else if (f < 0.302) w.set(x, g + 3, z, m("ghost_light")); else if (f < 0.32 && zn == 3) w.set(x, g + 1, z, leaf(Blocks.JUNGLE_LEAVES)); } if (u(seed, x, z, 7152) < 0.03) w.fill(x, R - ri(seed, x, z, 7153, 12), R, z, leaf(Blocks.JUNGLE_LEAVES));
        }
    }

    /** 上層甲板：軍艦的走廊和艙房。無線電一直在發求救訊號，海一直很平靜。 */
    static final class L500 extends Kit4 {
        static final int X = 24, Z = 40;
        L500() { super("level_500"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, X) * X + 1, F + 1, fd(z, Z) * Z + 10); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, X), b = fm(z, Z), i = fd(x, X), j = fd(z, Z); BlockState steel = m("navy_steel"); w.fill(x, F - 4, F + 26, z, steel); int lv = 3;
            for (int f = 0; f < lv; f++) {
                int y = F + f * 7; double k = u(seed, i, j * 5 + f, 7161); w.set(x, y, z, m("deck_plate")); boolean hall = a < 3 || b < 3; if (hall) { w.fill(x, y + 1, y + 4, z, AIR); w.set(x, y + 5, z, (a == 1 && fm(b, 9) == 5 || b == 1 && fm(a, 8) == 5) ? (k < 0.25 ? m("red_bulb") : BULB) : a == 0 || b == 2 ? m("rusty_pipes") : steel); if (a < 3 && b > 3 && fm(b, 13) == 3) { w.fill(x, y + 4, y + 4, z, steel); }
                    if (f < lv - 1 && a == 0 && b == 20 && k < 0.6) { w.fill(x, y + 1, y + 8, z, ladder(EAST)); } if (f > 0 && a == 0 && b == 20 && u(seed, i, j * 5 + f - 1, 7161) < 0.6) w.fill(x, y - 2, y + 1, z, ladder(EAST)); continue; }
                boolean e = a == 3 || b == 3 || a == X - 1 || b == Z - 1; int bb = b < 21 ? 0 : 1, q = bb == 0 ? b - 3 : b - 21; double r = u(seed, i, j * 10 + f * 2 + bb, 7162); if (e || b == 20 || b == 21) { w.fill(x, y + 1, y + 5, z, steel); if (a == 3 && q == 8) { if (r < 0.16) { exit(w, x, y + 1, z, "metal"); } else w.fill(x, y + 1, y + 2, z, AIR); } if (a == X - 1 && (q == 5 || q == 9 || q == 13)) w.set(x, y + 3, z, m("sea_window")); if (a == X - 1 && r > 0.55 && r < 0.75 && q > 3 && q < 15) w.fill(x, y + 2, y + 4, z, m("sea_window")); continue; }
                w.fill(x, y + 1, y + 5, z, AIR); boolean red = r < 0.4; if (fm(a, 7) == 5 && fm(q, 7) == 4) w.set(x, y + 6, z, red ? m("red_bulb") : LAMP); int c = a - 4;
                if (r < 0.4) { if (c == 17) { w.fill(x, y + 1, y + 3, z, m(fm(q, 5) == 2 ? "radar_screen" : "radio_rack")); } if (c == 16 && q > 2 && q < 14) w.set(x, y + 1, z, half(Blocks.SMOOTH_STONE_SLAB, true)); if (c == 14 && fm(q, 3) == 1) w.set(x, y + 1, z, seat("seat_blue", EAST)); if (c > 4 && c < 11 && Math.abs(q - 8) < 3) { w.set(x, y + 1, z, v(Blocks.IRON_BLOCK)); if (c == 7 && q == 8) w.set(x, y + 2, z, m("radar_screen")); } if (c == 1 && fm(q, 4) == 1) w.fill(x, y + 1, y + 4, z, m("gauge_panel")); }
                else if (r < 0.55) { if (fm(c, 5) == 1 && q < 14 && q > 2 && fm(q, 4) != 0) for (int t = 1; t < 5; t += 2) w.set(x, y + t, z, m("old_mattress")); if (fm(c, 5) == 1 && q < 15 && q > 1 && fm(q, 4) == 0) w.fill(x, y + 1, y + 5, z, v(Blocks.IRON_BARS)); if (c == 17 && q == 2 && r < 0.45) w.chest(x, y + 1, z, WEST, h(seed, x, z + f, 7163)); }
                else if (r < 0.75) { if (c == 16 && Math.abs(q - 8) < 5) w.set(x, y + 1, z, m("gauge_panel")); if (c == 14 && q == 8) w.set(x, y + 1, z, v(Blocks.SPRUCE_FENCE)); if (c == 14 && q == 8) w.set(x, y + 2, z, m("wooden_gear")); if (c == 6 && Math.abs(q - 8) < 3) { w.set(x, y + 1, z, m("table_wood")); if (q == 8) w.set(x, y + 2, z, m("scattered_paper")); } if (c == 3 && q == 14) w.fill(x, y + 1, y + 3, z, m("radio_rack")); }
                else { if (fm(c, 6) == 3 && fm(q, 7) > 1 && fm(q, 7) < 6) w.set(x, y + 1, z, v(Blocks.SMOOTH_STONE)); if ((fm(c, 6) == 1 || fm(c, 6) == 5) && fm(q, 7) == 3) w.set(x, y + 1, z, seat("seat_blue", fm(c, 6) == 1 ? EAST : WEST)); if (q == 15) w.set(x, y + 1, z, fm(c, 4) == 0 ? v(Blocks.FURNACE) : IRON); }
            }
        }
    }

    private FourHundreds4() {}
}
