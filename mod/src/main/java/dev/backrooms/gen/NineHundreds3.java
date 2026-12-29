package dev.backrooms.gen;

import static dev.backrooms.gen.G.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import static dev.backrooms.gen.NineHundreds2.who;

/** Level 913–924。 */
final class NineHundreds3 {
    /** 白也無涯：純白的長廊，中央一排方柱。窗外的黑暗裡，有個光點跟著你走。 */
    static final class L913 extends Kit4 {
        static final int P = 44, H = 17;
        L913() { super("level_913"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 26, F + 1, z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, P), a = fm(x, P) - 22, ad = Math.abs(a), b = fm(z, 14), j = fd(z, 14); double k = u(seed, x, z, 9610); w.set(x, 0, z, BEDROCK);
            if (ad > 13) { w.fill(x, 1, F + H + 2, z, BLACK); return; } w.fill(x, 1, F - 1, z, STONE); w.set(x, F, z, WHITE); w.set(x, F + H, z, WHITE); w.set(x, F + H + 1, z, WHITE);
            if (ad >= 12) { w.fill(x, F + 1, F + H, z, WHITE); if (ad == 12) { int kind = ri(seed, i * 2 + (a > 0 ? 1 : 0), j, 9611, 7); if (kind < 3 && b > 4 && b < 11) { w.fill(x, F + 3, F + 8, z, BLACK); if (b == 7) w.set(x, F + 6, z, m("follow_light")); } else if (kind == 3 && b > 5 && b < 9) w.fill(x, F + 9, F + 10, z, m("wall_ac")); else if (kind == 4 && b == 7) w.fill(x, F + 2, F + 3, z, m("fuse_box")); else if (kind == 5 && b == 7) putDoor(w, x, F + 1, z, v(Blocks.IRON_DOOR).setValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.HORIZONTAL_FACING, a > 0 ? WEST : EAST)); if (fm(b, 7) == 0) w.set(x, F + 13, z, v(Blocks.LIGHT_GRAY_CONCRETE)); } return; }
            if (ad < 2 && fm(z, 9) < 3) { w.fill(x, F + 1, F + H - 1, z, m("lone_pillar")); return; }
            if (ad == 7 && fm(z, 9) > 2) { double dead = u(seed, i, fd(z, 27), 9612); w.set(x, F + H - 1, z, dead < 0.1 ? v(Blocks.LIGHT_GRAY_CONCRETE) : LAMP); }
            if (ad == 11 && fm(z, 57) == 20) w.fill(x, F + 1, F + H - 1, z, v(Blocks.LIGHT_GRAY_CONCRETE)); if (k < 0.0012) w.set(x, F + 1, z, m("scattered_paper"));
        }
    }

    /** 理髮店：夜裡的街上只有這一間亮著。 */
    static final class L915 extends Kit4 {
        static final int P = 176, ROW = 60;
        L915() { super("level_915"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 88, F + 1, fd(z, ROW) * ROW + 40); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, P), j = fd(z, ROW), a = fm(x, P) - 88, b = fm(z, ROW); double k = u(seed, x, z, 9620); w.fill(x, 1, F - 1, z, STONE); w.set(x, 0, z, BEDROCK);
            boolean cross = Math.abs(a) > 80; if (cross || b >= 32) { boolean walk = !cross && (b < 35 || b > 56) || cross && b < 32 && Math.abs(a) < 83; w.set(x, F, z, walk ? m("sidewalk") : m("wet_asphalt")); if (!cross && b == 46 && fm(a, 8) < 4) w.set(x, F, z, WHITE); if (!cross && (b == 33 || b == 58) && fm(a, 26) == 13 && Math.abs(a) > 20) { w.fill(x, F + 1, F + 8, z, v(Blocks.POLISHED_BLACKSTONE_WALL)); w.set(x, F + 9, z, u(seed, x, z, 9621) < 0.35 ? m("dim_bulb") : GRAY); } if (!cross && b == 36 && Math.abs(a) > 14) car(w, x, F + 1, z, 1, fm(a, 14) - 4, BLACK, false, true, seed); return; }
            if (Math.abs(a) <= 10 && b > 8) { shop(w, x, z, a, 31 - b, i, j, seed); return; }
            // 兩側是全黑的樓：高低不一，沒有一扇窗是亮的
            int c = fd(a + 88, 16), p = fm(a + 88, 16), hh = 18 + ri(seed, i * 11 + c, j, 9622, 46); boolean mid = Math.abs(a) <= 10; if (mid) { w.fill(x, F, F + 40, z, v(Blocks.DEEPSLATE_TILES)); return; } BlockState wl = dye(seed, i * 11 + c, j, 9623, Blocks.GRAY_TERRACOTTA, Blocks.BLACK_TERRACOTTA, Blocks.DEEPSLATE_BRICKS, Blocks.POLISHED_BLACKSTONE_BRICKS); boolean e = p == 0 || p == 15 || b == 31 || b == 0; w.fill(x, F, F + hh, z, e ? wl : v(Blocks.DEEPSLATE)); if ((b == 31 || b == 0) && fm(p, 5) > 1) for (int y = 4; y < hh - 2; y += 5) w.fill(x, F + y, F + y + 2, z, BLACK); if (b == 31 && p > 5 && p < 11) { w.fill(x, F + 1, F + 3, z, v(Blocks.IRON_BARS)); } if (e) w.set(x, F + hh + 1, z, wl);
        }

        private void shop(Writer w, int x, int z, int a, int d, int i, int j, long seed) {
            int ad = Math.abs(a); boolean e = ad == 10 || d == 0 || d == 22; w.set(x, F, z, fm(a + d, 2) == 0 ? WHITE : v(Blocks.WHITE_TERRACOTTA)); w.set(x, F + 8, z, WHITE); w.fill(x, F + 9, F + 16, z, d == 0 || ad == 10 ? v(Blocks.BRICKS) : v(Blocks.DEEPSLATE_TILES));
            if (e) { w.fill(x, F + 1, F + 7, z, WHITE); if (d == 0) { if (ad < 9 && ad > 1) w.fill(x, F + 2, F + 5, z, GLASS); if (a == 0) { exit(w, x, F + 1, z, "glass"); w.set(x, F + 3, z, m("barber_neon_2")); } if (ad < 8) w.set(x, F + 10, z, fm(a, 2) == 0 ? m(new String[]{"barber_neon_0", "barber_neon_1", "barber_neon_3"}[ri(seed, i, j, 9625, 3)]) : BLACK); if (ad == 9) w.fill(x, F + 2, F + 5, z, m("barber_pole")); } return; }
            // 六張椅子、六面鏡子，左右完全對稱
            if (ad == 9 && d > 3 && d < 20 && fm(d - 4, 6) < 3) { w.fill(x, F + 2, F + 5, z, m("barber_mirror")); w.set(x, F + 1, z, QUARTZ); return; } if (ad == 9 && d > 2 && d < 21) { w.set(x, F + 1, z, QUARTZ); return; } if (ad == 6 && d > 3 && d < 20 && fm(d - 4, 6) == 1) { w.set(x, F + 1, z, seat("seat_red", a > 0 ? EAST : WEST)); return; }
            if (ad < 3 && (d > 3 && d < 9 || d > 13 && d < 19)) w.set(x, F, z, m("persian_rug")); double r = Math.hypot(a, d - 11); for (int y = 0; y < 5; y++) if (Math.hypot(r, y - 2) < 2.4) w.set(x, F + 3 + y + 1, z, m("globe_lamp")); if (d == 21 && ad < 5) w.set(x, F + 1, z, ad == 3 ? m("glassware_shelf") : v(Blocks.BOOKSHELF));
        }
    }

    /** 聖所育嬰堂：莫莉的遊戲間。 */
    static final class L916 extends Kit4 {
        static final int P = 20, H = 8;
        L916() { super("level_916"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 10, F + 1, fd(z, P) * P + 10); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, P), j = fd(z, P), a = fm(x, P), b = fm(z, P), kind = ri(seed, i, j, 9630, 6); double k = u(seed, x, z, 9631); boolean ea = a == 0, eb = b == 0; w.fill(x, 1, F - 1, z, STONE); w.set(x, 0, z, BEDROCK); w.set(x, F, z, kind == 4 ? v(Blocks.WHITE_TERRACOTTA) : dye(seed, i, j, 9632, Blocks.PINK_WOOL, Blocks.OAK_PLANKS)); w.set(x, F + H, z, WHITE); w.set(x, F + H + 1, z, WHITE);
            if (ea || eb) { int o = ea ? b : a; w.fill(x, F + 1, F + H - 1, z, m("nursery_wall")); if (ea && eb) return; boolean opening = u(seed, i * 2 + (ea ? 1 : 0), j, 9633) < 0.72; if (opening && Math.abs(o - 10) < 2) { w.fill(x, F + 1, F + 4, z, AIR); return; } if (!opening && o == 10) { double q = u(seed, i * 2 + (ea ? 1 : 0), j, 9634); if (q < 0.5) { exit(w, x, F + 1, z, q < 0.32 ? "wooden" : "metal"); return; } } if (k < 0.16) w.set(x, F + 2 + (k < 0.08 ? 1 : 0), z, m("crayon_smile")); else if (k < 0.2) w.set(x, F + 3, z, m("child_drawing")); return; }
            if (fm(a, 5) == 0 && fm(b, 5) == 0) w.set(x, F + H, z, LAMP); int p = a - 10, q = b - 10; double r = Math.hypot(p, q);
            switch (kind) {
                case 0 -> { if (r < 4) w.set(x, F, z, fm((int) (Math.atan2(q, p) * 3), 2) == 0 ? v(Blocks.LIGHT_BLUE_WOOL) : v(Blocks.YELLOW_WOOL)); if (p == 0 && q == 0) w.set(x, F + 1, z, m("toy_phone")); else if (k < 0.05) w.set(x, F + 1, z, m("toy_box")); }
                case 1 -> { if (Math.abs(p) < 6 && fm(p, 4) == 0 && fm(q, 5) < 2 && Math.abs(q) < 8) w.set(x, F + 1, z, bed(Blocks.PINK_BED, S, fm(q, 5) == 1)); else if (k < 0.02) w.set(x, F + 1, z, m("teddy_bear")); }
                case 2 -> { if (Math.abs(p) == 4 && Math.abs(q) < 5) w.set(x, F + 1, z, fm(q, 3) == 0 ? m("table_wood") : seat("seat_wood", p > 0 ? WEST : EAST)); else if (k < 0.06) w.set(x, F + 1, z, m("scattered_paper")); }
                case 3 -> { if (Math.abs(p) < 7 && Math.abs(q) < 4) { int h2 = Math.abs(q) < 2 ? 7 - Math.abs(p) : 0; if (p < 0 && h2 > 0) w.fill(x, F + 1, F + Math.min(4, h2), z, m("playground_teal")); else if (h2 > 0) w.fill(x, F + 1, F + Math.min(4, h2), z, v(Blocks.YELLOW_CONCRETE)); } else if (k < 0.04) w.set(x, F + 1, z, m("cloud_pillow")); }
                case 4 -> { if (a == 2 && fm(b, 4) == 2) w.set(x, F + 1, z, m("tiny_toilet")); else if (a > 2 && a < 5 && fm(b, 4) == 0) w.fill(x, F + 1, F + 2, z, v(Blocks.LIGHT_BLUE_CONCRETE)); else if (a == 18 && fm(b, 3) != 0) w.set(x, F + 1, z, QUARTZ); }
                default -> { if (u(seed, i, j, 9635) < 0.35 && p == 0 && q == -3) who(w, x, F + 1, z, "molly"); else if (b == 1 && a < 17 && a > 2) w.fill(x, F + 1, F + 2, z, k < 0.5 ? m("toy_box") : v(Blocks.BOOKSHELF)); if (p == 6 && q == 6) w.chest(x, F + 1, z, N, h(seed, x, z, 9636)); }
            }
        }
    }

    /** 世界上最孤獨的野餐：起霧的秋天田野，走十分鐘就會回到同一張桌子。 */
    static final class L919 extends Kit4 {
        static final int P = 128;
        L919() { super("level_919"); }
        static int g(long seed, int x, int z) { int a = fm(x, P) - 64, b = fm(z, P) - 64; double r = Math.hypot(a, b); return F + 6 + (int) (Math.min(1, r / 40) * (3 + Math.sin(a * 0.098) * 3 + Math.cos(b * 0.147) * 2.4)); }
        @Override public BlockPos spawn(int x, int z, long seed) { int X = fd(x, P) * P + 64, Z = fd(z, P) * P + 86; return at(X, g(seed, X, Z) + 1, Z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 64, b = fm(z, P) - 64, g = g(seed, x, z); double r = Math.hypot(a, b), k = u(seed, fm(x, P), fm(z, P), 9640); terr(w, x, z, g, k < 0.4 ? v(Blocks.COARSE_DIRT) : k < 0.7 ? v(Blocks.ROOTED_DIRT) : k < 0.85 ? v(Blocks.GRASS_BLOCK) : v(Blocks.PODZOL), v(Blocks.TERRACOTTA));
            if (r < 14) { if (Math.abs(a) < 2 && Math.abs(b) < 1) { w.set(x, g + 1, z, m("table_wood")); w.set(x, g + 2, z, a == 0 ? m("picnic_basket") : m("gingham_cloth")); } else if (Math.abs(b) == 2 && Math.abs(a) < 2) { w.set(x, g + 1, z, seat("seat_wood", b > 0 ? N : S)); if (a == 1 && b == -2) w.set(x, g + 2, z, m("lonely_guest")); } else if (k > 0.72) w.set(x, g + 1, z, m("leaf_litter")); return; }
            // 又細又高的光禿樹。用週期內的座標當種子，所以每一圈都一模一樣
            int ca = fd(fm(x, P), 8), cb = fd(fm(z, P), 8), ta = 2 + ri(seed, ca, cb, 9641, 5), tb = 2 + ri(seed, ca, cb, 9642, 5), dx = fm(x, 8) - ta, dz = fm(z, 8) - tb; double tr = Math.hypot(ca * 8 + ta - 64, cb * 8 + tb - 64);
            if (u(seed, ca, cb, 9643) < 0.62 && tr > 19) { int gg = g(seed, x - dx, z - dz), H = 11 + ri(seed, ca, cb, 9644, 9); if (dx == 0 && dz == 0) { w.fill(x, g + 1, gg + H, z, v(Blocks.DARK_OAK_LOG)); return; } if (Math.abs(dx) + Math.abs(dz) == 1) for (int y = H / 2; y < H; y += 3) if (u(seed, ca * 9 + dx, cb * 9 + dz + y, 9645) < 0.5) w.set(x, gg + y, z, v(Blocks.DARK_OAK_FENCE)); if (Math.abs(dx) + Math.abs(dz) == 2 && dx * dz == 0 && u(seed, ca * 9 + dx, cb * 9 + dz, 9646) < 0.5) w.set(x, gg + H * 2 / 3, z, v(Blocks.DARK_OAK_FENCE)); }
            if (k > 0.66) w.set(x, g + 1, z, m("leaf_litter")); else if (k < 0.03) w.set(x, g + 1, z, v(Blocks.DEAD_BUSH));
        }
    }

    /** 德克薩斯洛納：出太陽的小鎮，電影院、Ruby 小餐館，和一條可能會不見的小巷。 */
    static final class L920 extends Kit4 {
        static final int P = 420, B = 84, G0 = F + 8;
        L920() { super("level_920"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 60, G0 + 1, fd(z, P) * P + 9); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P), b = fm(z, P); double k = u(seed, x, z, 9650); BlockState dust = k < 0.5 ? v(Blocks.COARSE_DIRT) : k < 0.75 ? v(Blocks.PACKED_MUD) : GRASS; w.fill(x, 1, G0 - 1, z, STONE); w.set(x, 0, z, BEDROCK); w.set(x, G0, z, dust);
            // 遠處的高速公路
            if (b > 380 && b < 406) { w.set(x, G0 + 9, z, b == 381 || b == 405 ? WHITE : Math.abs(b - 393) == 1 ? v(Blocks.YELLOW_CONCRETE) : m("asphalt")); w.set(x, G0 + 8, z, GRAY); if (b == 381 || b == 405) w.set(x, G0 + 10, z, WHITE); if (fm(a, 28) < 3 && Math.abs(b - 393) < 8 && Math.abs(b - 393) > 4) w.fill(x, G0 + 1, G0 + 7, z, GRAY); return; }
            boolean road = b < 18 || fm(a, B) < 14; if (road) { boolean main = b < 18, walk = main && (b < 3 || b > 14) || !main && (fm(a, B) < 2 || fm(a, B) > 11); boolean cr = main && fm(a, B) < 14; w.set(x, G0, z, walk && !cr ? m("sidewalk") : k < 0.05 ? v(Blocks.GRAVEL) : m("asphalt")); if (main && !cr && b == 9 && fm(a, 9) < 5 || !main && fm(a, B) == 7 && fm(b, 9) < 5) w.set(x, G0, z, v(Blocks.YELLOW_CONCRETE)); if (main && b == 15 && fm(a, 28) == 20) { w.fill(x, G0 + 1, G0 + 13, z, v(Blocks.STRIPPED_SPRUCE_LOG)); } if (main && Math.abs(b - 15) < 3 && fm(a, 28) == 20) w.set(x, G0 + 12, z, v(Blocks.SPRUCE_PLANKS)); if (main && (b == 13 || b == 17)) w.set(x, G0 + 13, z, v(Blocks.TRIPWIRE)); int q = fm(a, 11); if (main && !cr && u(seed, fd(x, 11), fd(z, P), 9652) < 0.35 && b > 3 && b < 7) sideCar(w, x, z, q, b - 4, dye(seed, fd(x, 11), fd(z, P), 9653, Blocks.RED_CONCRETE, Blocks.WHITE_CONCRETE, Blocks.CYAN_TERRACOTTA, Blocks.BROWN_CONCRETE)); return; }
            int i = fd(x, B), p = fm(a, B) - 14; int j = fd(b - 18, 62), q = fm(b - 18, 62), jj = fd(z, P) * 9 + j;
            if (j == 0) {                                            // 主街的店面：沿街一長排紅磚
                int c = fd(p, 17), s = fm(p, 17), sh = fm(i, 5); if (c > 3) return; boolean alley = c == 3 && s > 11; if (q > 30) { w.set(x, G0, z, k < 0.4 ? GRAVEL : m("asphalt")); if (fm(p, 6) == 0 && q > 34 && q < 46) w.set(x, G0, z, WHITE); if (q > 34 && q < 46 && u(seed, fd(x, 6), jj, 9654) < 0.4) car(w, x, G0 + 1, z, fm(p, 6) - 2, q - 37, dye(seed, fd(x, 6), jj, 9655, Blocks.LIGHT_BLUE_TERRACOTTA, Blocks.WHITE_CONCRETE, Blocks.GREEN_TERRACOTTA), false, false, seed); if (q > 56 && fm(p, 3) == 0) w.set(x, G0 + 1, z, v(Blocks.OAK_FENCE)); return; }
                if (alley) { if (s == 12 || s == 16) w.fill(x, G0 + 1, G0 + 9, z, v(Blocks.BRICKS)); else { w.set(x, G0, z, COBBLE); if (q > 22 && u(seed, i, jj, 9656) < 0.7) { w.fill(x, G0 + 1, G0 + 5, z, m("fog_wall")); if (q == 30) w.fill(x, G0 + 1, G0 + 9, z, v(Blocks.BRICKS)); } else if (q == 30) w.fill(x, G0 + 1, G0 + 9, z, v(Blocks.BRICKS)); if (s == 13 && fm(q, 8) == 3) w.set(x, G0 + 1, z, m("plastic_bin")); } return; }
                shop(w, x, z, s, q, c == 3 ? 12 : 17, sh == 1 && c == 1 ? 1 : sh == 3 && c == 2 ? 2 : 0, ri(seed, i, c + jj * 5, 9657, 4), k, seed); return; }
            if (j > 5) return;                                       // 後面是住宅
            int c = fd(p, 23), s = fm(p, 23) - 3, t = q - 14; if (c > 2 || t < -1) { if (q < 3 && c < 3) w.set(x, G0, z, m("sidewalk")); return; } w.set(x, G0, z, k < 0.6 ? GRASS : v(Blocks.COARSE_DIRT)); if (t < 18 && t >= -1) { BlockState wl = dye(seed, i * 5 + c, jj, 9658, Blocks.WHITE_TERRACOTTA, Blocks.BRICKS, Blocks.YELLOW_TERRACOTTA, Blocks.LIGHT_GRAY_CONCRETE); House hs = new House(17, 17, 1, 5, wl, v(Blocks.OAK_PLANKS), v(Blocks.BROWN_TERRACOTTA), PANE, LAMP, "living", "bed", "kitchen"); house(w, x, z, s, t, G0, hs, v(Blocks.OAK_DOOR), seed); } else if (s == 8 && t < 40) w.set(x, G0, z, m("sidewalk")); if (s == -3 && t < 40) w.set(x, G0 + 1, z, v(Blocks.OAK_FENCE)); if (s == 14 && t == 26) w.fill(x, G0 + 1, G0 + 5, z, v(Blocks.OAK_LOG)); if (Math.hypot(s - 14, t - 26) < 3.6) w.fill(x, G0 + 5, G0 + 8, z, leaf(Blocks.OAK_LEAVES));
        }
        private static void sideCar(Writer w, int x, int z, int q, int l, BlockState paint) { if (q > 5 || l > 2) return; w.set(x, G0 + 1, z, l != 1 && (q == 1 || q == 4) ? m("tire") : paint); if (q > 0 && q < 5) { w.set(x, G0 + 2, z, v(Blocks.BLACK_STAINED_GLASS)); if (q > 1) w.set(x, G0 + 3, z, half(Blocks.SMOOTH_QUARTZ_SLAB, false)); } }

        /** kind：0 一般商店、1 Ruby 的小餐館、2「美術」影院。q = 0 是街面。 */
        private void shop(Writer w, int x, int z, int s, int q, int wd, int kind, int look, double k, long seed) {
            int y = G0, H = kind == 2 ? 15 : 7; boolean e = s == 0 || s == wd - 1 || q == 0 || q == 30; BlockState wl = kind == 1 ? WHITE : look == 0 ? v(Blocks.BRICKS) : look == 1 ? m("clay_red_brick") : look == 2 ? v(Blocks.RED_TERRACOTTA) : v(Blocks.BRICKS); w.set(x, y, z, kind == 1 ? m("diner_check") : kind == 2 ? v(Blocks.RED_WOOL) : v(Blocks.OAK_PLANKS)); w.set(x, y + H, z, GRAY); if (e) { w.fill(x, y + 1, y + H + (q == 0 ? 3 : 1), z, wl); if (q == 0 && s > 1 && s < wd - 2) { if (Math.abs(s - wd / 2) < 1) w.fill(x, y + 1, y + 3, z, AIR); else if (kind != 2) w.fill(x, y + 2, y + 4, z, GLASS); if (kind == 1) w.fill(x, y + 6, y + 7, z, m("ruby_awning")); if (kind == 2) { w.fill(x, y + 6, y + 8, z, m("marquee_board")); if (fm(s, 3) == 0) w.fill(x, y + 10, y + 15, z, m("fine_arts_sign")); } if (kind == 0) w.set(x, y + 5, z, dye(seed, look, fd(x, 17), 9659, Blocks.GREEN_WOOL, Blocks.BLUE_WOOL, Blocks.ORANGE_WOOL, Blocks.WHITE_WOOL)); } return; }
            if (fm(s, 6) == 3 && fm(q, 6) == 3) w.set(x, y + H - 1, z, LAMP);
            if (kind == 1) { if (q > 12 && q < 24 && s == 5) w.set(x, y + 1, z, v(Blocks.SMOOTH_QUARTZ)); else if (q > 12 && q < 24 && s == 7 && fm(q, 2) == 0) w.set(x, y + 1, z, seat("seat_red", WEST)); else if (s == 2 && q == 18) who(w, x, y + 1, z, "lona_woman"); else if (s == 1 && q > 12 && q < 24) w.set(x, y + 1, z, fm(q, 3) == 0 ? m("burger_grill") : v(Blocks.SMOKER)); else if (s == 13 && q > 2 && fm(q, 5) == 0) w.set(x, y + 1, z, m("table_wood")); else if (s == 13 && q > 2 && fm(q, 5) != 2 && fm(q, 5) != 3) w.set(x, y + 1, z, seat("seat_red", fm(q, 5) == 1 ? N : S)); else if (s == 12 && q == 27) w.set(x, y + 4, z, m("static_tv")); return; }
            if (kind == 2) { if (q == 28) w.fill(x, y + 3, y + 11, z, m("blank_screen")); else if (q > 7 && q < 25 && fm(q, 2) == 0 && s > 2 && s < wd - 3 && s != 8) w.set(x, y + 1, z, seat("seat_red", S)); else if (q == 3 && s > 9 && s < 14) w.set(x, y + 1, z, m("glassware_shelf")); if (q == 6 && Math.abs(s - 8) > 1) w.fill(x, y + 1, y + H - 1, z, v(Blocks.RED_WOOL)); return; }
            if (s > 2 && fm(s, 4) == 0 && s < wd - 2 && q > 4 && q < 22) w.fill(x, y + 1, y + 2, z, k < 0.45 ? m("goods_1") : m("empty_shelf")); else if (q == 25 && s > 3 && s < 9) w.set(x, y + 1, z, m("oak_panel")); else if (q == 27 && s == 5) who(w, x, y + 1, z, "lona_man"); else if (q == 28 && s == 2) w.chest(x, y + 1, z, N, h(seed, x, z, 9660));
        }
    }

    /** 沒有盡頭的樓梯間：黑、白，和頂端那道永遠不會變近的光。往上走會接回下面。 */
    static final class L922 extends Kit4 {
        static final int P = 34;
        L922() { super("level_922"); }
        @Override public boolean floats() { return true; }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 17 - 8 - 2, 96 + 1, fd(z, P) * P + 17 - 10); }

        /** 方形螺旋：四段樓梯各 12 階，轉一圈剛好 48 格。 */
        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 17, b = fm(z, P) - 17, m = Math.max(Math.abs(a), Math.abs(b)); BlockState bl = v(Blocks.GRAY_CONCRETE), wh = v(Blocks.SMOOTH_QUARTZ);
            if (m >= 13) { boolean c = m >= 15 || Math.abs(a) > 11 && Math.abs(b) > 11; int o = Math.abs(a) >= 13 ? b : a; for (int y = 0; y < 256; y++) { int t = fm(y, 24); boolean open = !c && Math.abs(o) < 5 && t > 3 && t < 5 + 9 + round(o, 5, 2) || m >= 15 && Math.abs(o) < 5 && t > 3 && t < 14 + round(o, 5, 2); if (!open) w.set(x, y, z, fm(y, 24) < 2 ? wh : fm(o, 8) == 0 ? BLACK : bl); } return; }
            if (m < 7) { if (m < 6) w.fill(x, 253, 254, z, SEA); return; }
            int q, al; if (b <= -7 && a < 7) { q = 0; al = a + 6; } else if (a >= 7 && b < 7) { q = 1; al = b + 6; } else if (b >= 7 && a > -7) { q = 2; al = 6 - a; } else { q = 3; al = 6 - b; }
            boolean flat = al < 0 || al >= 12; int s = q * 12 + Math.max(0, Math.min(12, al + 1)); if (al < 0) s = q * 12; Direction up = new Direction[]{EAST, S, WEST, N}[q];
            for (int k = -1; k < 6; k++) { int y = k * 48 + s; if (y < 0 || y > 250) continue; w.set(x, y, z, flat ? fm(a + b, 2) == 0 ? BLACK : wh : stairs(fm(al, 2) == 0 ? Blocks.POLISHED_BLACKSTONE_STAIRS : Blocks.SMOOTH_QUARTZ_STAIRS, up)); if (y > 1) w.fill(x, y - 2, y - 1, z, bl); if (m == 7) { w.set(x, y + 1, z, bl); w.set(x, y + 2, z, fm(al, 3) == 0 ? wh : v(Blocks.IRON_BARS)); } if (flat && m == 12 && Math.abs(a) == Math.abs(b)) w.set(x, y + 4, z, LAMP); }
        }
    }

    /** 越地末土：不停變換的封閉迷宮，一下美麗，一下是死灰。 */
    static final class L923 extends Kit4 {
        static final int P = 260, C = 15;
        L923() { super("level_923"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 9, F + 1, fd(z, P) * P + 9); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 130, b = fm(z, P) - 130, m = Math.max(Math.abs(a), Math.abs(b)); double k = u(seed, x, z, 9680), n = nn(seed, x, z, 40, 9681); boolean live = n > 0.55; BlockState wl = live ? m("terra_bright") : m("terra_gray"); w.fill(x, 1, F - 1, z, STONE); w.set(x, 0, z, BEDROCK);
            int top = F + 14 + (int) (nn(seed, x, z, 24, 9682) * 26); if (m < 28) top = F + 58; w.set(x, F, z, live ? GRASS : k < 0.5 ? v(Blocks.GRAY_CONCRETE_POWDER) : v(Blocks.COARSE_DIRT)); w.fill(x, top, top + 3, z, m("terra_gray")); 
            if (m < 28) { double r = Math.hypot(a, b); if (m > 25) { if (Math.abs(a) > 3 && Math.abs(b) > 3) w.fill(x, F + 1, top, z, fm(a * 3 + b, 17) == 0 ? m("wall_eye") : m("terra_gray")); return; } if (Math.abs(a) < 3 && Math.abs(b) < 3) { w.fill(x, F + 1, F + 40 - (Math.abs(a) + Math.abs(b)) * 2, z, m("obelisk_black")); return; } if (r < 20) w.set(x, F, z, m("terra_gray")); if (r > 14 && r < 16 && k < 0.3) w.set(x, F + 1, z, m("dim_bulb")); soft(w, x, z, 9, F + 12, 9); return; }
            // 牆每一段各自決定開口；約三成的牆上有眼睛
            if (wall(a + 130, b + 130, C, 2, 5, 0.7, seed, 9683) && !(fm(a + 130, C) >= 2 && fm(b + 130, C) >= 2)) { w.fill(x, F + 1, top, z, wl); if (k < 0.05) w.set(x, F + 2 + (int) (k * 80), z, m("wall_eye")); return; }
            int p = fm(a + 130, C), q = fm(b + 130, C); if (p == 8 && q == 8) w.set(x, top - 3, z, glow(live ? 14 : 6)); if (live) { if (k > 0.7) w.set(x, F + 1, z, k > 0.95 ? v(Blocks.AZURE_BLUET) : v(Blocks.SHORT_GRASS)); else if (k < 0.01) w.fill(x, F + 1, F + 6, z, v(Blocks.CHERRY_LOG)); } else { if (k > 0.97) w.set(x, F + 1, z, v(Blocks.DEAD_BUSH)); if (p == 4 && q == 11 && k < 0.5) who(w, x, F + 1, z, "distant_shade"); } if (p == 12 && q == 3 && k < 0.12) w.chest(x, F + 1, z, N, h(seed, x, z, 9684));
        }
    }

    /** 核之家：四〇到六〇年代的完美小鎮。每個人都在微笑，我們不需要離開。 */
    static final class L924 extends Kit4 {
        static final int P = 480, G0 = F + 8;
        L924() { super("level_924"); }
        static final Block[] CAR = {Blocks.LIGHT_BLUE_CONCRETE, Blocks.PINK_CONCRETE, Blocks.WHITE_CONCRETE, Blocks.RED_CONCRETE, Blocks.YELLOW_CONCRETE};
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 5, G0 + 1, fd(z, P) * P + 30); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P), b = fm(z, P); double k = u(seed, x, z, 9690); w.fill(x, 1, G0 - 1, z, STONE); w.set(x, 0, z, BEDROCK); w.set(x, G0, z, GRASS);
            if (a > 300 && b > 300) { plant(w, x, z, a - 390, b - 390, k, seed); return; }
            int i = fd(x, 60), j = fd(z, 60), p = fm(a, 60), q = fm(b, 60); if (p < 12 || q < 12) { boolean walk = p < 12 && q >= 12 && (p < 2 || p > 9) || q < 12 && p >= 12 && (q < 2 || q > 9); w.set(x, G0, z, walk ? m("sidewalk") : m("asphalt")); if (!walk && (p == 5 && q >= 12 || q == 5 && p >= 12) && fm(p + q, 8) < 4) w.set(x, G0, z, v(Blocks.YELLOW_CONCRETE)); if (p == 1 && q == 34 || q == 1 && p == 34) { w.fill(x, G0 + 1, G0 + 6, z, v(Blocks.IRON_BARS)); w.set(x, G0 + 7, z, v(Blocks.SEA_LANTERN)); } return; }
            if (fm(i, 8) == 2 && fm(j, 8) == 2) { tank(w, x, z, p - 36, q - 36); return; } if (fm(j, 8) == 3) { store(w, x, z, p - 12, q - 12, i, j, k, seed); return; }
            // 一個街區四棟：粉彩外牆、草皮、白籬笆、車道
            int s = fm(p - 12, 24), t = q - 12, c = fd(p - 12, 24), back = t > 23 ? 1 : 0, tt = back == 1 ? 47 - t : t; int id = i * 2 + c, jd = j * 2 + back; if (s == 0 || tt == 23) { w.set(x, G0 + 1, z, v(Blocks.BIRCH_FENCE)); return; } String[] col = {"pastel_teal", "pastel_pink", "pastel_yellow"}; House hs = new House(15, 13, 2, 4, m(col[ri(seed, id, jd, 9691, 3)]), v(Blocks.OAK_PLANKS), dye(seed, id, jd, 9692, Blocks.RED_TERRACOTTA, Blocks.CYAN_TERRACOTTA, Blocks.BROWN_TERRACOTTA), GLASS, LAMP, "living", "kitchen", "bath", "bed", "bed", "living");
            int hb = back == 1 ? t - 28 : t - 7; boolean in = house(w, x, z, s - 6, hb, G0, hs, v(Blocks.BIRCH_DOOR), seed); if (in) { if (s == 11 && hb == 10) w.set(x, G0 + 2, z, m("family_poster")); return; }
            if (s > 1 && s < 5 && back == 0 && tt < 16) { w.set(x, G0, z, v(Blocks.LIGHT_GRAY_CONCRETE)); if (u(seed, id, jd, 9693) < 0.7) car(w, x, G0 + 1, z, s - 2, tt - 5, dye(seed, id, jd, 9694, CAR), false, false, seed); } else if (k > 0.985) w.set(x, G0 + 1, z, v(Blocks.PINK_TULIP)); if (s == 13 && hb == 14 && u(seed, id, jd, 9695) < 0.35) who(w, x, G0 + 1, z, u(seed, id, jd, 9696) < 0.5 ? "housewife" : "husband");
        }

        private static void tank(Writer w, int x, int z, int p, int q) { double r = Math.hypot(p, q); if (Math.abs(Math.abs(p) - 7) < 1 && Math.abs(Math.abs(q) - 7) < 1) w.fill(x, G0 + 1, G0 + 30, z, m("steel_tank")); if (r < 2) w.fill(x, G0 + 1, G0 + 34, z, m("steel_tank")); if (r < 12) { int d = (int) Math.sqrt(144 - r * r); w.fill(x, G0 + 38 - d / 2, G0 + 38 + d / 2, z, r > 10 ? v(Blocks.LIGHT_BLUE_CONCRETE) : WHITE); w.set(x, G0 + 39 + d / 2, z, v(Blocks.RED_TERRACOTTA)); } }

        private void store(Writer w, int x, int z, int p, int q, int i, int j, double k, long seed) {
            if (q > 30) { w.set(x, G0, z, m("asphalt")); if (fm(p, 6) == 0) w.set(x, G0, z, WHITE); if (q > 34 && u(seed, fd(x, 6), j, 9697) < 0.5) car(w, x, G0 + 1, z, fm(p, 6) - 2, q - 37, dye(seed, fd(x, 6), j, 9698, CAR), false, false, seed); return; }
            boolean e = p == 0 || p == 47 || q == 0 || q == 30 || p == 24; w.set(x, G0, z, m("diner_check")); w.set(x, G0 + 8, z, m("pastel_teal")); if (e) { w.fill(x, G0 + 1, G0 + 9, z, m(p < 25 ? "pastel_pink" : "pastel_yellow")); if (q == 30 && p != 24 && p > 0 && p < 47) { if (fm(p, 24) == 12 || fm(p, 24) == 11) w.fill(x, G0 + 1, G0 + 3, z, AIR); else w.fill(x, G0 + 1, G0 + 5, z, GLASS); if (fm(p, 24) > 4 && fm(p, 24) < 20) w.set(x, G0 + 7, z, m("marquee_board")); } return; }
            int s = fm(p, 24); if (fm(s, 7) == 3 && fm(q, 7) == 3) w.set(x, G0 + 7, z, LAMP); if (fm(s, 5) == 0 && q > 5 && q < 22) w.fill(x, G0 + 1, G0 + 2, z, m("goods_1")); else if (q == 25 && s > 4 && s < 9) w.set(x, G0 + 1, z, m("oak_panel")); else if (q == 23 && s == 6) who(w, x, G0 + 1, z, "housewife"); else if (q == 1 && s == 12) w.chest(x, G0 + 1, z, S, h(seed, x, z, 9699)); else if (q == 1 && fm(s, 4) == 2) w.set(x, G0 + 2, z, m("family_poster"));
        }

        /** 核電廠：兩座冷卻塔和反應爐圓頂。 */
        private static void plant(Writer w, int x, int z, int p, int q, double k, long seed) {
            if (Math.max(Math.abs(p), Math.abs(q)) == 84) { w.fill(x, G0 + 1, G0 + 3, z, IRON); if (Math.abs(p) < 5) w.fill(x, G0 + 1, G0 + 3, z, AIR); return; } if (Math.max(Math.abs(p), Math.abs(q)) > 84) return; w.set(x, G0, z, k < 0.2 ? GRAVEL : m("asphalt"));
            for (int s = -1; s < 2; s += 2) { double r = Math.hypot(p - s * 38, q + 34); if (r < 34) for (int y = 0; y < 92; y++) { double R = 20 + Math.pow((y - 66) / 66.0, 2) * 12; if (Math.abs(r - R) < 1.1 && !(y < 7 && fm((int) (Math.atan2(q + 34, p - s * 38) * 9), 2) == 0)) w.set(x, G0 + 1 + y, z, y > 78 && y < 84 ? v(Blocks.RED_CONCRETE) : v(Blocks.LIGHT_GRAY_CONCRETE)); } if (r < 18) w.fill(x, G0 + 80, G0 + 80 + (int) (18 - r), z, m("smoke_plume")); }
            double d = Math.hypot(p, q - 36); if (d < 22) { int t = d < 20 ? (int) Math.sqrt(400 - d * d) : 0; if (d >= 20) w.fill(x, G0 + 1, G0 + 18, z, WHITE); w.set(x, G0 + 18 + t, z, WHITE); if (t > 0) w.set(x, G0 + 17 + t, z, WHITE); if (Math.abs(p) < 3 && q > 50) w.fill(x, G0 + 1, G0 + 4, z, AIR); if (d < 20) { if (d < 7) w.fill(x, G0 + 1, G0 + 12, z, d < 4 ? m("hubris_core") : v(Blocks.LIGHT_GRAY_CONCRETE)); if (d > 13 && d < 14) w.set(x, G0 + 14, z, LAMP); } }
        }
    }

    private NineHundreds3() {}
}
