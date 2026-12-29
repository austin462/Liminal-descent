package dev.backrooms.gen;

import static dev.backrooms.gen.G.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/** Level 401–414。 */
final class FourHundreds1 {
    /** 抉擇：走廊、指示牌、左右兩扇門。房間每次都不一樣，走到最後還是同一條走廊，只是更舊。 */
    static final class L401 extends Kit4 {
        static final int CX = 84, CZ = 176;
        L401() { super("level_401"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, CX) * CX + 41, F + 1, fd(z, CZ) * CZ + 4); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, CX), j = fd(z, CZ), a = fm(x, CX) - 41, b = fm(z, CZ), old = fm(j + i * 2, 5); w.fill(x, F - 14, F + 30, z, STONE);
            BlockState wall = old == 0 ? m("clean_plaster") : old == 1 ? WHITE : old == 2 ? m("rotten_plaster") : old == 3 ? nn(seed, x, z, 4, 6100) > 0.6 ? m("moldy_wall") : m("rotten_plaster") : m("cream_wall"), floor = old < 2 ? v(Blocks.OAK_PLANKS) : old == 4 ? v(Blocks.YELLOW_TERRACOTTA) : m("rotten_planks");
            boolean run = b < 92 || b >= 164;
            if (run) {                                                                   // 白色長廊
                int c = Math.abs(a); if (c > 4) return; w.set(x, F, z, floor); w.fill(x, F + 1, F + 6, z, c >= 3 ? wall : AIR); w.set(x, F + 7, z, wall);
                if (a == 0 && fm(b, 9) == 4) { w.set(x, F + 7, z, old == 2 && u(seed, x, z, 6101) < 0.5 ? BULB : LAMP); } if (c == 3 && old >= 2 && u(seed, x, z, 6102) < 0.05) w.set(x, F + 1 + ri(seed, x, z, 6103, 4), z, m("blue_peeling_bad")); return;
            }
            if (b < 100) {                                                               // 盡頭：指示牌與兩扇門
                int c = Math.abs(a); if (c > 8) return; w.set(x, F, z, floor); w.set(x, F + 7, z, a == 0 && b == 95 ? LAMP : wall); boolean e = c == 8 || b == 99 || b == 92 && c > 2; w.fill(x, F + 1, F + 6, z, e ? wall : AIR);
                if (b == 99 && c == 5) w.fill(x, F + 1, F + 2, z, AIR); if (b == 99 && c < 2) w.set(x, F + 2, z, m(old == 4 ? "choice_oak_sign" : "choice_sign")); if (b == 99 && (c == 4 || c == 6)) w.fill(x, F + 1, F + 3, z, WHITE); return;
            }
            if (b >= 156) {                                                              // 兩間房間後面的走廊，又合成一條
                int c = Math.abs(a); if (c > 27) return; w.set(x, F, z, floor); boolean e = b == 156 && c != 5 && c != 22 || b == 163 && c > 2 || c == 27; w.fill(x, F + 1, F + 6, z, e ? wall : AIR); if (b == 156 && !e) w.fill(x, F + 3, F + 6, z, wall); w.set(x, F + 7, z, b == 160 && fm(a, 8) == 0 ? LAMP : wall); return;
            }
            boolean L = a < 0; int p = L ? -1 - a : a - 1, q = b - 100; if (a == 0 || p > 38) return;                     // 房間 39 × 56
            int kind = ri(seed, i * 2 + (L ? 0 : 1), j, 6104, 8); boolean e = p == 0 || p == 38 || q == 0 || q == 55; int H = kind == 3 ? 26 : kind == 2 ? 15 : 9; w.fill(x, F + 1, F + H, z, e ? kind == 6 ? m("yellower_wallpaper") : kind == 3 ? m("crayon_sky") : kind == 1 ? m("black_plaster") : kind == 4 ? m("moldy_wall") : WHITE : AIR); w.set(x, F, z, WHITE); w.set(x, F + H + 1, z, WHITE);
            if ((q == 0 && p == 4 || q == 55 && (p == 4 || p == 21))) { w.fill(x, F + 1, F + 2, z, AIR); return; } if (e) return;
            switch (kind) {
                case 0 -> {                                                              // 尖刺坑，中間一條窄木板
                    boolean way = Math.abs(p - 4 - (int) (6 * Math.sin(q / 7.0) + 6) * (q > 6 && q < 48 ? 1 : 0)) <= (u(seed, x, z, 6105) < 0.2 ? 0 : 1) || q < 4 || q > 51; if (!way) { w.fill(x, F - 10, F, z, AIR); w.set(x, F - 11, z, STONE); w.set(x, F - 10, z, v(Blocks.POINTED_DRIPSTONE)); if (u(seed, x, z, 6106) < 0.04) w.set(x, F - 10, z, v(Blocks.BONE_BLOCK)); } else w.set(x, F, z, v(Blocks.SPRUCE_PLANKS)); if (fm(p, 12) == 6 && fm(q, 12) == 6) w.set(x, F + H + 1, z, LAMP);
                }
                case 1 -> { w.set(x, F, z, BLACK); if (fm(p, 9) < 2 && fm(q, 9) < 2) w.fill(x, F + 1, F + H, z, m("black_plaster")); if (q > 52 && Math.abs(p - 21) < 2) w.set(x, F + 4, z, glow(6)); if (u(seed, x, z, 6107) < 0.02) w.set(x, F + 1, z, v(Blocks.BONE_BLOCK)); }                 // 黑房間：獵犬
                case 2 -> {                                                              // 天花板螳螂：瓷磚掀起來，白色的脛骨尖刺慢慢降下來
                    w.set(x, F + H + 1, z, fm(p, 4) == 0 || fm(q, 4) == 0 ? v(Blocks.LIGHT_GRAY_CONCRETE) : fm(p, 8) == 5 && fm(q, 8) == 5 ? LAMP : WHITE); int s = fm(p, 13), t = fm(q, 11); if (s >= 5 && s <= 8 && t >= 4 && t <= 7) { w.fill(x, F + H + 1, F + H + 5, z, AIR); w.set(x, F + H + 6, z, BLACK); if ((s == 6 || s == 7) && t == 5) { int d = 3 + ri(seed, fd(p, 13) + i * 9, fd(q, 11) + j * 9, 6108, 8); w.fill(x, F + H - d, F + H + 5, z, v(Blocks.BONE_BLOCK)); w.set(x, F + H - d - 1, z, v(Blocks.POINTED_DRIPSTONE).setValue(net.minecraft.world.level.block.PointedDripstoneBlock.TIP_DIRECTION, Direction.DOWN)); } }
                }
                case 3 -> {                                                              // 塑膠做的故鄉
                    w.set(x, F, z, Math.abs(q - 27) < 3 ? m("tunnel_road") : m("plastic_grass")); w.set(x, F + H + 1, z, m("crayon_sky")); int s = fm(p - 6, 16), t = q < 27 ? q - 10 : 45 - q; if (fd(p - 6, 16) >= 0 && fd(p - 6, 16) < 2) { boolean in = cottage(w, x, z, s - 1, t, 11, 10, F, 4, fd(p - 6, 16) == 0 ? m("cream_wall") : v(Blocks.LIGHT_BLUE_CONCRETE), m("plastic_white"), v(Blocks.RED_CONCRETE), v(Blocks.WHITE_STAINED_GLASS)); if (in && s == 6 && t == 4) w.set(x, F + 1, z, m("table_wood")); }
                    if (Math.abs(q - 27) == 4 && fm(p, 7) == 3) w.set(x, F + 1, z, m("plastic_person" + (fm(p, 2) == 0 ? "_2" : ""))); if (fm(p, 10) == 5 && fm(q, 18) == 9) w.set(x, F + 18, z, glow(15)); if (fm(p, 19) == 2 && Math.abs(q - 27) == 6) { w.fill(x, F + 1, F + 4, z, m("plastic_trunk")); w.fill(x, F + 5, F + 7, z, m("plastic_leaf")); }
                }
                case 4 -> { w.set(x, F, z, m("concrete_floor")); if (fm(p, 5) == 2) w.fill(x, F + H - 1, F + H, z, m("oily_steel")); if (fm(q, 7) == 3) w.set(x, F + H - 2, z, v(Blocks.EXPOSED_COPPER)); if (fm(p, 5) == 2 && fm(q, 14) == 3) w.fill(x, F + 1, F + H, z, m("oily_steel")); if (fm(p, 9) == 5 && fm(q, 9) == 5) w.set(x, F + H + 1, z, BULB); }                    // 冒熱氣的水管
                case 5 -> { if (fm(p, 7) == 3 && fm(q, 6) == 3) { w.fill(x, F + 1, F + 3, z, m("choose_me")); w.set(x, F + 1, z, m("hotel_door_fake")); } if (fm(p, 7) == 3 && fm(q, 6) == 2) w.fill(x, F + 1, F + 3, z, v(Blocks.BRICKS)); if (fm(p, 10) == 5 && fm(q, 10) == 5) w.set(x, F + H + 1, z, LAMP); }                                                          // 無數扇「選擇我」，後面都是磚牆
                case 6 -> { w.set(x, F, z, m("yellower_carpet")); w.set(x, F + 6, z, fm(p, 6) == 3 && fm(q, 6) == 3 ? LAMP : m("plastic_white")); w.fill(x, F + 7, F + H, z, m("plastic_white")); if ((fm(p, 8) == 0 && u(seed, fd(q, 6), p + i * 50, 6109) < 0.55 || fm(q, 6) == 0 && u(seed, fd(p, 8) + 9 * i, q, 6110) < 0.4) && q > 3 && q < 52) w.fill(x, F + 1, F + 5, z, m("yellower_wallpaper")); }           // 塑膠的 Level 0
                default -> { double d = Math.hypot(p - 23, (q - 26) * 0.8); if (d < 11) { int h = (int) (Math.sqrt(121 - d * d) * 0.6 + nn(seed, x, z, 5, 6111) * 3); w.fill(x, F, F + Math.min(h, H - 1), z, m("orchid_flesh")); if (u(seed, x, z, 6112) < 0.12) w.set(x, F + Math.min(h, H - 1), z, v(Blocks.BONE_BLOCK)); } if (fm(p, 12) == 6 && fm(q, 12) == 6) w.set(x, F + H + 1, z, LAMP); }     // 黏在地上的肉塊
            }
        }
    }

    /** 塑膠城：巨大的黑暗室內裡，一座三公尺高的塑膠城市。每一個人都是雕像。 */
    static final class L402 extends Kit4 {
        static final int P = 720, H = 78;
        L402() { super("level_402"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 290, F + 1, fd(z, P) * P + 360); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 290, b = fm(z, P) - 360; w.fill(x, F - 6, F - 1, z, STONE); w.fill(x, F + H, F + H + 2, z, m("clay_cream")); w.set(x, F, z, m("clay_grass_dark"));
            if (fm(x, 72) < 3 && fm(z, 72) < 3 && Math.hypot(a, b) > 60) { w.fill(x, F, F + H - 1, z, m("clay_red_brick")); return; } if (fm(x, 24) == 12 && fm(z, 24) == 12) w.set(x, F + H - 1, z, glow(7));
            double r = Math.hypot(a, b);
            if (r < 52) {                                                                // 主廣場：暗紅色黏土磚的圓環
                w.set(x, F, z, r > 20 || r < 8 ? m("clay_red_brick") : m("clay_cream")); double an = Math.abs(Math.atan2(b, a)); boolean gate = an < 0.16 || an > 2.98; if (r > 46 && r < 50 && !gate) { w.fill(x, F + 1, F + 9, z, m("clay_red_brick")); if (fm((int) (Math.atan2(b, a) * 48), 6) < 3) w.fill(x, F + 2, F + 7, z, AIR); w.set(x, F + 10, z, m("clay_cream")); }
                if (r < 3) { w.fill(x, F + 1, F + 3, z, m("clay_red_brick")); w.set(x, F + 4, z, r < 1 ? m("plastic_person") : AIR); } if (r > 28 && r < 30 && fm((int) (Math.atan2(b, a) * 20), 5) == 0) w.set(x, F + 1, z, m(u(seed, x, z, 6121) < 0.5 ? "plastic_person" : "plastic_person_2")); if (r > 38 && r < 39.2 && fm((int) (Math.atan2(b, a) * 12), 6) == 0) { w.fill(x, F + 1, F + 4, z, v(Blocks.IRON_BARS)); w.set(x, F + 5, z, m("work_lamp")); }
                if (a > 24 && a < 36 && b > 14 && b < 24) { int p = a - 25, q = b - 15; if (cottage(w, x, z, p, q, 9, 7, F, 4, m("plastic_white"), m("concrete_floor"), m("corrugated_white"), PANE)) { if (p == 1) w.set(x, F + 1, z, q == 3 ? m("terminal") : v(Blocks.BARREL)); if (p == 4 && q == 3) w.set(x, F + 5, z, BULB); if (p == 6 && q == 2) w.set(x, F + 1, z, m("plastic_person_2")); } } return;
            }
            if (a > 0) {                                                                 // 城市：三公尺高的房子、一格半寬的路
                if (Math.abs(b) < 3 && a < 400) { w.set(x, F, z, m("tunnel_road")); if (b == 0 && fm(a, 5) < 2) w.set(x, F, z, WHITE); if (Math.abs(b) == 2 && fm(a, 18) == 9) { w.fill(x, F + 1, F + 3, z, v(Blocks.IRON_BARS)); w.set(x, F + 4, z, m("work_lamp")); } return; }
                int tp = a - 200, tq = b + 26;                                           // 鐘樓：外面五格寬，裡面三十公尺高的塑膠齒輪
                if (Math.abs(tp) <= 11 && Math.abs(tq) <= 11) {
                    int c = Math.max(Math.abs(tp), Math.abs(tq)), T = 58; w.set(x, F, z, m("clay_red_brick")); if (c == 11) return; if (c > 8) { if (c == 9) w.fill(x, F + 1, F + 2, z, m("clay_cream")); return; } w.fill(x, F + 1, F + T, z, c == 8 ? fm(tp + tq, 4) == 0 ? m("clay_red_brick") : m("clay_cream") : AIR); w.set(x, F + T + 1, z, m("clay_roof")); if (c < 7) w.set(x, F + T + 2 + (7 - c), z, m("clay_roof")); if (c == 8) { if (tq == 8 && Math.abs(tp) < 2) w.fill(x, F + 1, F + 3, z, AIR); int o = Math.abs(tp) == 8 ? tq : tp; if (Math.abs(o) < 6) { for (int y = F + 40; y < F + 52; y++) { double d = Math.hypot(o, y - F - 45.5); if (d < 5.6) w.set(x, y, z, d > 4.6 ? BLACK : o == 0 && y > F + 45 && d < 4 || y == F + 45 && o > 0 && o < 4 ? BLACK : WHITE); } } return; }
                    int st = c == 7 ? stairIndex(tp, tq) : -1; if (st >= 0) for (int y = F + 1 + st / 2; y < F + T - 6; y += 28) w.set(x, y, z, half(Blocks.SMOOTH_QUARTZ_SLAB, fm(st, 2) == 1)); for (int k = 0; k < 4; k++) if (gear(tp, fm(k, 2) == 0 ? tq : tq, 6, 12) && c < 6) w.set(x, F + 8 + k * 11, z, m("gear_plate")); if (c == 0) w.fill(x, F + 1, F + T - 7, z, m("oily_steel")); if (c < 8) { if (c < 7) w.set(x, F + T - 6, z, m("clay_cream")); if (tp == -5 && tq == 0) w.fill(x, F + T - 5, F + T - 4, z, m("sealed_door")); if (tp == -5 && tq != 0) w.fill(x, F + T - 5, F + T - 1, z, m("clay_cream")); } if (c == 6 && fm(tp * 3 + tq, 12) == 0) for (int y = F + 5; y < F + T - 8; y += 9) w.set(x, y, z, glow(10)); return;
                }
                int hx = fm(a - 60, 150) - 50, hz = fm(b, 130) - 60;                     // 醫院、警局、便利店：做得最細的三種
                if (hx >= 0 && hx < 40 && hz >= 0 && hz < 22 && a < 400) {
                    int kind = fm(fd(a - 60, 150) + fd(b, 130) * 2, 3); if (hx == 39 || hz == 21) { w.set(x, F, z, m("tunnel_road")); return; } int h = kind == 0 ? 8 : 5; boolean e = hx == 0 || hz == 0 || hx == 38 || hz == 20; w.set(x, F, z, m("plastic_white")); w.fill(x, F + 1, F + h, z, e ? kind == 0 ? WHITE : kind == 1 ? m("plastic_turf_blue") : v(Blocks.LIME_CONCRETE) : AIR); w.set(x, F + h + 1, z, WHITE); if (e && fm(hx + hz, 5) > 2 && !(hx == 0 && hz == 0)) w.fill(x, F + 2, F + 3, z, PANE);
                    if (hz == 20 && hx == 19) { exit(w, x, F + 1, z, "metal"); w.set(x, F + 3, z, kind == 0 ? v(Blocks.RED_CONCRETE) : kind == 1 ? v(Blocks.BLUE_CONCRETE) : m("till")); return; } if (e) return; if (fm(hx, 8) == 4 && fm(hz, 7) == 3) w.set(x, F + h + 1, z, LAMP);
                    if (kind == 0) { if (hz == 10 && hx != 19 && hx != 20 && hx > 2) w.fill(x, F + 1, F + h, z, m("green_tile")); if (fm(hx, 6) == 0 && hz < 10 && hz != 8) w.fill(x, F + 1, F + h, z, WHITE); if (fm(hx, 6) == 3 && hz == 2) w.set(x, F + 1, z, m("gurney")); if (fm(hx, 6) == 4 && hz == 4) w.set(x, F + 1, z, m("plastic_person")); if (hz == 13 && hx > 25 && hx < 34) { w.set(x, F + 1, z, QUARTZ); if (fm(hx, 3) == 0) w.set(x, F + 2, z, m("miracle_serum")); } }
                    else if (kind == 1) { if (hx > 26 && (fm(hz, 6) == 0)) w.fill(x, F + 1, F + h, z, m("plastic_white")); if (hx == 26) w.fill(x, F + 1, F + h, z, IRON); if (hx > 28 && fm(hz, 6) == 3 && hx == 32) w.set(x, F + 1, z, m("plastic_person_2")); if (hz == 6 && hx > 4 && hx < 20) w.set(x, F + 1, z, fm(hx, 4) == 0 ? m("terminal") : m("table_wood")); if (hz == 5 && hx > 4 && hx < 20 && fm(hx, 4) == 2) w.set(x, F + 1, z, m("plastic_person")); if (hz == 15 && hx > 8 && hx < 24 && fm(hx, 5) == 0) w.set(x, F + 1, z, m("plastic_person")); }
                    else { if (fm(hz, 4) == 2 && hx > 3 && hx < 30) w.fill(x, F + 1, F + 2, z, m("goods_" + ri(seed, fd(hx, 3), hz, 6122, 5))); if (hx == 33 && hz > 8 && hz < 14) w.set(x, F + 1, z, hz == 11 ? m("till") : QUARTZ); if (hx == 35 && hz == 11) w.set(x, F + 1, z, m("plastic_person_2")); if (hx == 36 && hz == 3) w.chest(x, F + 1, z, WEST, h(seed, x, z, 6123)); } return;
                }
                int c = 9, p = fm(a, c), q = fm(b, c), i = fd(a, c), j = fd(b, c); if (p > 6 || q > 7) { w.set(x, F, z, p > 6 ? m("tunnel_road") : m("concrete_floor")); if (p == 8 && q == 4 && u(seed, i, j, 6124) < 0.12) w.set(x, F + 1, z, m("plastic_person" + (fm(i, 2) == 0 ? "" : "_2"))); return; }
                int h = 3 + ri(seed, i, j, 6125, 4) + (u(seed, i, j, 6126) < 0.06 ? 9 : 0); BlockState col = dye(seed, i, j, 6127, Blocks.RED_CONCRETE, Blocks.YELLOW_CONCRETE, Blocks.LIGHT_BLUE_CONCRETE, Blocks.WHITE_CONCRETE, Blocks.ORANGE_CONCRETE, Blocks.LIGHT_GRAY_CONCRETE, Blocks.BROWN_CONCRETE); boolean e = p == 0 || p == 6 || q == 0 || q == 7; w.set(x, F, z, m("plastic_white")); w.fill(x, F + 1, F + h, z, e ? col : AIR); w.set(x, F + h + 1, z, p > 0 && p < 6 && q > 0 && q < 7 ? GRAY : col);
                if (e) { for (int y = 2; y <= h; y += 3) if ((p == 2 || p == 4) && (q == 0 || q == 7) || (q == 2 || q == 5) && (p == 0 || p == 6)) w.set(x, F + y, z, u(seed, i * 7 + p, j * 7 + y, 6128) < 0.1 ? m("lit_window") : v(Blocks.GRAY_STAINED_GLASS)); if (q == 7 && p == 3) { if (u(seed, i, j, 6129) < 0.12) exit(w, x, F + 1, z, "metal"); else w.fill(x, F + 1, F + 2, z, AIR); } } return;
            }
            // 村莊：被遺棄的郊區小屋，塑膠樹、帳篷、散落的袋子
            if (Math.abs(b) < 2) { w.set(x, F, z, m("tunnel_road")); return; } int c = 26, p = fm(a, c) - 5, q = fm(b, c) - 5, i = fd(a, c), j = fd(b, c); double k = u(seed, i, j, 6131); w.set(x, F, z, m("clay_grass"));
            if (k < 0.55) { boolean in = cottage(w, x, z, p, q, 13, 11, F, 4, dye(seed, i, j, 6132, Blocks.WHITE_CONCRETE, Blocks.LIGHT_BLUE_CONCRETE, Blocks.PINK_CONCRETE), m("plastic_white"), m("clay_roof"), v(Blocks.LIGHT_GRAY_STAINED_GLASS)); if (p == 6 && q == 10 && u(seed, i, j, 6133) < 0.4) exit(w, x, F + 1, z, "metal"); if (in) { if (p == 3 && q == 3) w.set(x, F + 1, z, m("table_wood")); if (p == 9 && q == 3) w.set(x, F + 1, z, m("old_mattress")); if (p == 3 && q == 5 || p == 9 && q == 7) w.set(x, F + 1, z, m("plastic_person_2")); if (p == 1 && q == 8 && k < 0.2) w.chest(x, F + 1, z, EAST, h(seed, x, z, 6134)); if (p == 6 && q == 5 && k < 0.3) w.set(x, F + 5, z, BULB); } }
            else if (k < 0.72 && p >= 0 && p < 7 && q >= 0 && q < 8) { int d = Math.abs(p - 3); w.set(x, F + 4 - d, z, m("tent_cloth")); if (q == 7 && d < 3) w.fill(x, F + 1, F + 3 - d, z, d == 0 ? AIR : m("tent_cloth")); if (q == 0) w.fill(x, F + 1, F + 3 - d, z, m("tent_cloth")); }
            else if (p > 2 && p < 14 && q > 2 && q < 14) { double d = Math.hypot(p - 8, q - 8); if (d < 1) w.fill(x, F + 1, F + 6, z, m("plastic_trunk")); if (d < 4) w.fill(x, F + 6 + (int) d / 2, F + 10 - (int) d, z, m("plastic_leaf")); } if (u(seed, x, z, 6135) < 0.004 && fm(p, 26) > 18) w.set(x, F + 1, z, m("left_luggage"));
        }

        /** 沿著 15 × 15 的內牆繞一圈的編號（56 格）。 */
        private static int stairIndex(int p, int q) { return q == -7 ? p + 7 : p == 7 ? 14 + q + 7 : q == 7 ? 28 + 7 - p : 42 + 7 - q; }
    }

    /** 錯誤 403 禁止訪問：刺目的藍色大地上，一顆進不去的黑色珍珠。裡面是唯一沒被碰過的白色荒原。 */
    static final class L403 extends Kit4 {
        static final int P = 620, R = 84;
        L403() { super("level_403"); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 310, sz = fd(z, P) * P + 440; return at(sx, ground(seed, sx, sz) + 1, sz); }
        static int ground(long s, int x, int z) { return F + 8 + (int) (nn(s, x, z, 90, 6141) * 16); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 310, b = fm(z, P) - 310, g = ground(seed, x, z); double r = Math.hypot(a, b); terr(w, x, z, g, m("glaring_blue"), m("glaring_blue"));
            if (r < R) {
                int C = F + 34, u = (int) Math.sqrt(R * R - r * r); double q = R - 3.5; int s = r < q ? (int) Math.sqrt(q * q - r * r) : -1; w.fill(x, Math.max(2, C - u), Math.min(C + u, 250), z, m("pearl_shell")); if (s < 0) return; int lo = Math.max(3, C - s), f = Math.max(lo, F + 6 + (int) (nn(seed, x, z, 40, 6142) * 16)), hi = C + s;      // 裡面：白沙、洋紅色的天
                w.fill(x, lo, f, z, v(Blocks.QUARTZ_BLOCK)); w.set(x, f, z, v(Blocks.WHITE_CONCRETE_POWDER)); w.fill(x, f + 1, hi, z, AIR); w.set(x, hi, z, m("magenta_sky")); if (r > R - 14 && f + 14 < hi) { int k = (int) (nn(seed, x, z, 9, 6143) * 12); w.fill(x, f + 1, f + k, z, m("magenta_sky")); } if (u(seed, x, z, 6144) < 0.01) w.set(x, f + 1, z, m("white_flower")); return;
            }
            int cx = fd(x, 124), cz = fd(z, 124); if (u(seed, cx, cz, 6145) < 0.7) {     // 半埋在地裡的大玻璃齒輪
                int gx = cx * 124 + 62, gz = cz * 124 + 62; boolean turn = u(seed, cx, cz, 6146) < 0.5; int along = turn ? x - gx : z - gz, across = turn ? z - gz : x - gx; int rad = 22 + ri(seed, cx, cz, 6147, 30); double lean = (u(seed, cx, cz, 6148) - 0.5) * 0.9; int bx = fm(gx, P) - 310, bz = fm(gz, P) - 310; if (Math.hypot(bx, bz) > R + rad + 6 && Math.hypot(bx, bz - 130) > rad + 8 && Math.abs(along) <= rad) { int cy = ground(seed, gx, gz) + rad / 2; for (int y = Math.max(g - 2, cy - rad); y <= cy + rad; y++) { double off = across - (y - cy) * lean; if (Math.abs(off) < 2 && gear(along, y - cy, rad, 14)) w.set(x, y, z, m("heart_gear")); } }
            }
            int p = a - 14, q = b - 118; if (Math.abs(p) < 5 && Math.abs(q) < 4) { int y = ground(seed, x - p, z - q); w.fill(x, Math.min(g, y), y, z, m("metal_turf")); w.fill(x, y + 1, y + 7, z, AIR); if (q == -2 && Math.abs(p) < 3) { w.set(x, y + 1, z, m("terminal")); w.fill(x, y + 2, y + 3, z, m("drone_feed")); } if (Math.abs(p) == 4 && Math.abs(q) == 3) w.fill(x, y + 1, y + 4, z, v(Blocks.IRON_BARS)); if (p == 3 && q == 2) w.chest(x, y + 1, z, N, h(seed, x, z, 6149)); }
        }
    }

    /** 我深深破碎的你：平面相交、折斷，天空是被拖開的顏色。 */
    static final class L404 extends Kit4 {
        L404() { super("level_404"); }
        static int ground(long s, int x, int z) { int c = 5; double t = n(s, fd(x, c), fd(z, c), 14, 6151); int tear = u(s, fd(x, 40), fd(z, 7), 6152) < 0.16 ? 9 : 0; return F + 4 + (int) (t * 20) + tear + (int) (Math.abs(fm(x + z / 3, 96) - 48) * 0.35); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(x, ground(seed, x, z) + 1, z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int g = ground(seed, x, z); double hole = n(seed, x, z, 44, 6153); BlockState top = u(seed, fd(x, 5), fd(z, 5), 6154) < 0.7 ? m("glitch_noise") : fm(x, 5) < 2 ? BLACK : WHITE;
            if (hole < 0.8) { w.set(x, 0, z, BEDROCK); w.fill(x, Math.max(1, g - 30), g - 1, z, fm(fd(x, 5) + fd(z, 5), 3) == 0 ? BLACK : m("glitch_noise")); w.set(x, g, z, top); } else { w.set(x, 0, z, BEDROCK); w.fill(x, 1, F - 20, z, m("glitch_green")); for (int y = F - 10; y < g; y += 7) if (fm(x + y, 7) < 4) w.set(x, y, z, BLACK); }
            int t = fm(x, 230) - 115, s = fm(z, 230); if (Math.abs(t) < 46) {            // 一層套一層、越來越歪的方框
                int k = fd(s, 9); if (fm(s, 9) < 3 && k < 24) { double an = k * 0.13 + n(seed, k, fd(x, 230), 3, 6155) * 0.4, ca = Math.cos(an), sa = Math.sin(an); double half = 40 - k * 1.5; int cy = F + 46; for (int y = F + 2; y < F + 96; y++) { double p = Math.abs(t * ca + (y - cy) * sa), q = Math.abs(-t * sa + (y - cy) * ca), d = Math.max(p, q * 0.92); if (d < half && d > half - 4 - k * 0.08) w.set(x, y, z, fm(k, 2) == 0 ? m("glitch_green") : BLACK); } }
            }
            int cx = fd(x, 90), cz = fd(z, 90), dx = fm(x, 90) - 45, dz = fm(z, 90) - 45; if (u(seed, cx, cz, 6156) < 0.45) { int y0 = g + 1; for (int k = 0; k < 6; k++) { double an = k * 0.7 + cx, ca = Math.cos(an), sa = Math.sin(an); int ox = (int) (Math.sin(k * 2.1 + cz) * k * 1.6), oz = (int) (Math.cos(k * 1.7 + cx) * k * 1.6); double p = Math.abs((dx - ox) * ca + (dz - oz) * sa), q = Math.abs(-(dx - ox) * sa + (dz - oz) * ca); double e = 9 - k * 1.1; if (p < e && q < e) w.fill(x, F + 16 + k * 11, F + 16 + k * 11 + (int) (e * 1.5), z, fm(k, 3) == 2 ? m("glitch_violet") : u(seed, fd(x, 2), fd(z, 2) + k * 50, 6157) < 0.5 ? BLACK : m("glitch_noise")); } }          // 疊起來的方塊碑
            if (u(seed, fd(x, 3), fd(z, 60), 6158) < 0.05 && Math.abs(t) > 48) { int lo = F + 60 + ri(seed, fd(x, 3), fd(z, 60), 6159, 60); w.fill(x, lo, 230, z, fm(fd(x, 3), 3) == 0 ? m("glitch_violet") : fm(fd(x, 3), 3) == 1 ? v(Blocks.LIGHT_GRAY_CONCRETE) : v(Blocks.PURPLE_CONCRETE)); }          // 掛在天上的色條
        }
    }

    /** 即將襲來的海嘯：一公尺深的黑色黏液，地面越走越低，四面八方都是立起來的浪。 */
    static final class L405 extends Kit4 {
        static final int P = 380;
        L405() { super("level_405"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 190, F + 6, fd(z, P) * P + 190); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 190, b = fm(z, P) - 190; double r = Math.hypot(a, b) + (nn(seed, x, z, 40, 6161) - 0.5) * 26; int sea = F + 4, g = sea - 1 - (int) Math.min(26, Math.max(0, r - 12) * 0.32); terr(w, x, z, g, m("black_sand"), m("black_sand")); if (g < sea) w.fill(x, g + 1, sea, z, m("tide_mire"));
            double d = r - 138; if (d > -14 && d < 60) {                                 // 環繞的巨浪：前面陡、頂端往裡捲
                double h = d < 0 ? 0 : 46 * Math.exp(-d * d / 900) * (0.72 + 0.5 * n(seed, x, z, 46, 6162)); if (d >= 0) { w.fill(x, sea - 4, sea + (int) h, z, m("tide_wall")); w.set(x, sea + (int) h, z, d < 9 || u(seed, x, z, 6163) < 0.2 ? m("tide_foam") : m("tide_wall")); } else { double crest = 46 * (0.72 + 0.5 * n(seed, x, z, 46, 6162)); int lip = (int) (crest + d * 0.5 - d * d * 0.12); int th = (int) (5 + d * 0.3); if (th > 0) { w.fill(x, sea + lip - th, sea + lip, z, m("tide_wall")); w.set(x, sea + lip - th, z, m("tide_foam")); w.set(x, sea + lip, z, m("tide_foam")); } }
            }
            if (Math.abs(a) < 4 && Math.abs(b) < 3) w.fill(x, sea, sea + 1, z, Math.abs(a) == 3 && b == 1 ? v(Blocks.BARREL) : v(Blocks.SPRUCE_PLANKS));      // 出生時腳下的破木筏
            if (r < 130 && r > 16) { double c = nn(seed, x, z, 14, 6164); if (c > 0.7) w.set(x, sea, z, m("tide_foam")); }
            if (u(seed, fd(x, 24), fd(z, 24), 6165) < 0.3 && r < 118) { int p = fm(x, 24) - 10, q = fm(z, 24) - 10; if (p >= 0 && p < 4 && q >= 0 && q < 3) { w.set(x, sea + 1, z, half(Blocks.SPRUCE_SLAB, false)); if (p == 1 && q == 1 && u(seed, fd(x, 24), fd(z, 24), 6166) < 0.5) w.set(x, sea + 1, z, v(Blocks.BARREL)); } }         // 漂浮的木板
        }
    }

    /** 獨「目」女皇之地：無垠海上一座小島、一艘小船、一彎殘月，還有在這裡靜候的祂。 */
    static final class L406 extends Kit4 {
        static final int P = 520;
        L406() { super("level_406"); }
        static double isle(long s, int x, int z) { int a = fm(x, P) - 260, b = fm(z, P) - 260; return Math.hypot(a * 0.72, b) + (nn(s, x, z, 9, 6171) - 0.5) * 8; }
        static int ground(long s, int x, int z) { double r = isle(s, x, z); int sk = u(s, fd(x, 130), fd(z, 130), 6172) < 0.4 ? (int) (9 - Math.hypot(fm(x, 130) - 65, fm(z, 130) - 65) * 1.3) : -99; return Math.max(sk > -20 ? F + sk : 0, r < 20 ? F + 1 + (int) ((20 - r) * 0.22) : Math.max(F - 26, F + 1 - (int) ((r - 20) * 0.7))); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 268, sz = fd(z, P) * P + 274; return at(sx, Math.max(F + 1, ground(seed, sx, sz) + 1), sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 260, b = fm(z, P) - 260, g = ground(seed, x, z); terr(w, x, z, g, v(Blocks.SAND), v(Blocks.SAND)); if (g < F) w.fill(x, g + 1, F, z, WATER);
            double r = isle(seed, x, z); if (r < 17) for (int k = 0; k < 7; k++) {       // 枯黃、滑膩、被自己壓彎的樹
                int tx = (int) (Math.cos(k * 0.9 + 0.6) * (9 + k % 3 * 3)), tz = (int) (Math.sin(k * 0.9 + 0.6) * (7 + k % 2 * 4)), lean = fm(k, 2) == 0 ? 1 : -1, dz = b - tz, s = (a - tx) * lean; int y = ground(seed, x - a + tx, z - b + tz); if (dz == 0 && s >= 0 && s < 7) { int top = s < 2 ? 7 + s * 2 : 11 - (s - 3) * (s - 3) / 2; w.fill(x, s == 0 ? y : y + (s < 2 ? 6 : top - 1), y + top, z, m("slick_log")); }
                if (Math.abs(dz) <= 1 && s >= 3 && s <= 8) { int top = 12 - (s - 3) * (s - 3) / 3; if (u(seed, x, z, 6173 + k) < 0.7) { w.set(x, y + top, z, leaf(Blocks.AZALEA_LEAVES)); if (u(seed, x, z, 6183 + k) < 0.6) w.set(x, y + top - 1, z, m("mistletoe")); } }
            }
            int p = a + 15, q = b + 1; double d = Math.hypot(p, q * 1.3); if (d < 4.6) {      // 祂
                int up = (int) (11 - d * d * 0.42 + n(seed, x, z, 3, 6190) * 4); w.fill(x, g, g + Math.max(1, up), z, m("hodr_flesh")); if (d < 2) w.fill(x, g + up, g + up + 2, z, m("grey_root")); if (u(seed, x, z, 6191) < 0.35) w.set(x, g + Math.max(1, up) + 1, z, m("mistletoe"));
            } else if (d < 10 && (Math.abs(p * 2 - q) < 2 || Math.abs(p + q * 2) < 2 || Math.abs(p - q * 3) < 2)) w.set(x, g + 1, z, m("grey_root"));
            int bx = a - 12, bz = b - 21; if (Math.abs(bx) <= 5 && Math.abs(bz) <= 2 - (Math.abs(bx) > 3 ? 1 : 0)) { int y = F; boolean rim = Math.abs(bz) == 2 - (Math.abs(bx) > 3 ? 1 : 0) || Math.abs(bx) == 5; w.fill(x, Math.min(g, y), y, z, v(Blocks.DARK_OAK_PLANKS)); w.set(x, y + 1, z, rim ? v(Blocks.DARK_OAK_PLANKS) : AIR); if (bx == 0 && bz == 0) w.fill(x, y + 1, y + 12, z, v(Blocks.DARK_OAK_LOG)); if (bz == 1 && bx == 2) w.set(x, y + 1, z, v(Blocks.BARREL)); } if (bz == 0 && bx > 0 && bx < 6) for (int y = 3; y < 12 - bx; y++) if (u(seed, x, y, 6192) < 0.85) w.set(x, F + y, z, v(Blocks.BLACK_WOOL));
        }
    }

    /** 迷失靈魂棲息在死寂草地：灰色沙礫，待久了會被帶到更糟的地方。東邊 2048 格外是那片草地。 */
    static final class L407 extends Kit4 {
        L407() { super("level_407"); }
        static boolean meadow(int x) { return fm(x, 4096) >= 2048; }
        static int ground(long s, int x, int z) { if (meadow(x)) return F + 6 + (int) (nn(s, x, z, 120, 6201) * 5); double r = Math.abs(nn(s, x, z, 110, 6202) - 0.5) * 2; return F + 6 + (int) (nn(s, x, z, 60, 6203) * 14 + Math.pow(1 - r, 9) * 42); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, 4096) * 4096 + 900; return at(sx, ground(seed, sx, z) + 1, z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int g = ground(seed, x, z);
            if (!meadow(x)) { double r = Math.abs(nn(seed, x, z, 110, 6202) - 0.5) * 2; terr(w, x, z, g, r < 0.1 ? v(Blocks.ANDESITE) : nn(seed, x, z, 7, 6204) > 0.62 ? v(Blocks.LIGHT_GRAY_CONCRETE_POWDER) : m("glass_gravel"), r < 0.16 ? v(Blocks.ANDESITE) : m("glass_gravel")); if (u(seed, x, z, 6205) < 0.0015) w.set(x, g + 1, z, v(Blocks.LIGHT_GRAY_STAINED_GLASS_PANE)); return; }
            terr(w, x, z, g, m("bone_grass"), v(Blocks.COARSE_DIRT)); if (n(seed, x, z, 150, 6206) > 0.52 && Outdoor2.tree(w, x, z, g, 9, 12, 0.75, Blocks.STRIPPED_BIRCH_LOG, AIR, seed, 6207, (s, t) -> ground(seed, s, t))) return; if (u(seed, x, z, 6208) < 0.05) w.set(x, g + 1, z, v(Blocks.DEAD_BUSH));
            int cx = fd(x, 512), dx = fm(x, 512) - 256, dz = fm(z, 512) - 256; double d = Math.hypot(dx, dz); if (d < 34) w.fill(x, F + 118, F + 119, z, d > 29 && nn(seed, x, z, 4, 6209) > 0.42 ? v(Blocks.BLACK_WOOL) : BLACK);       // 冒著泡的黑色圓盤
        }
    }

    /** 問訊間：一間等候室，和它的鏡像。五十六秒。 */
    static final class L408 extends Kit4 {
        static final int CX = 40, CZ = 48;
        L408() { super("level_408"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, CX) * CX + 8, F + 1, fd(z, CZ) * CZ + 9); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, CX), b0 = fm(z, CZ), b = Math.min(b0, 26 - b0); w.fill(x, F - 6, F + 8, z, STONE); if (a > 14 || b0 > 26) return;       // 13 為鏡面
            boolean e = a == 0 || a == 14 || b == 0; w.set(x, F, z, m("lime_carpet")); w.fill(x, F + 1, F + 4, z, e ? m("cream_wall") : AIR); w.set(x, F + 5, z, !e && fm(a, 5) == 2 && fm(b, 5) == 3 ? LAMP : m("clean_ceiling"));
            if (b == 13) { w.fill(x, F + 1, F + 4, z, a == 7 ? AIR : a > 2 && a < 12 && Math.abs(a - 7) > 1 ? m("office_blinds") : m("cream_wall")); if (a == 7) w.fill(x, F + 3, F + 4, z, v(Blocks.OAK_PLANKS)); if (Math.abs(a - 7) == 1) w.fill(x, F + 1, F + 3, z, v(Blocks.OAK_PLANKS)); return; } if (e) return; Direction to = b0 < 13 ? S : N;
            if (b == 12 && a == 3) w.set(x, F + 1, z, m("visitor_log")); if (b == 11 && a == 2) w.set(x, F + 1, z, seat("seat_red", to)); if (b == 12 && a == 2) { w.set(x, F + 1, z, m("candy_bowl")); } if (b == 12 && a == 11) w.fill(x, F + 1, F + 2, z, m("inquiry_cabinet")); if (b == 12 && a == 12) w.set(x, F + 1, z, m("printer_cooler"));
            if (b == 3 && fm(a, 3) == 2) w.set(x, F + 1, z, seat("seat_red", to)); if (b == 6 && a > 5 && a < 9) w.set(x, F + 1, z, a == 7 ? m("table_wood") : v(Blocks.RED_CONCRETE)); if (a == 1 && b == 4) w.set(x, F + 1, z, v(Blocks.POTTED_FERN)); if (a == 12 && b == 2 && u(seed, x, z, 6211) < 0.5) w.chest(x, F + 1, z, WEST, h(seed, x, z, 6212));
        }
    }

    /** 我就是這幢房子：麥田裡一直是同一幢房子——完好的、裂開的、泡水的、燒起來的。 */
    static final class L410 extends Kit4 {
        static final int P = 190;
        L410() { super("level_410"); }
        static int ground(long s, int x, int z) { int a = fm(x, P) - 95, b = fm(z, P) - 95; double d = Math.max(Math.abs(a) - 14, Math.abs(b) - 12), t = Math.min(1, Math.max(0, d) / 26); int y0 = F + 6 + (int) (nn(s, x - a, z - b, 130, 6221) * 14); return (int) (y0 + (F + 6 + (int) (nn(s, x, z, 130, 6221) * 14) - y0) * t); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 95, sz = fd(z, P) * P + 126; return at(sx, ground(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 95, b = fm(z, P) - 95, g = ground(seed, x, z), i = fd(x, P), j = fd(z, P), st = fm(i + j * 3, 4); boolean yard = Math.abs(a) < 26 && Math.abs(b) < 24; terr(w, x, z, g, yard ? st == 3 && nn(seed, x, z, 6, 6222) > 0.5 ? m("charred_floor") : GRASS : v(Blocks.FARMLAND).setValue(net.minecraft.world.level.block.FarmBlock.MOISTURE, 7), DIRT);
            int p = a + 11, q = b + 7, W = 23, D = 15, y = g; boolean crack = st == 1 && Math.abs(a - 1 - (int) (Math.sin(b * 0.9) * 2)) < 1; BlockState wall = st == 3 ? u(seed, x, z, 6223) < 0.6 ? m("charred_wood") : WHITE : st == 2 ? v(Blocks.LIGHT_GRAY_CONCRETE) : v(Blocks.SMOOTH_QUARTZ), roof = st == 3 ? v(Blocks.BROWN_TERRACOTTA) : v(Blocks.BRICKS);
            if (p >= -1 && q >= -1 && p <= W && q <= D) {                                // 白牆、紅瓦、紅窗板，門在南邊
                boolean in = cottage(w, x, z, p, q, W, D, y, 5, wall, v(Blocks.OAK_PLANKS), roof, PANE); if (q == D - 1 && p > 0 && p < W - 1 && fm(p, 4) != 2 && fm(p, 4) != 0 && p != W / 2 && p != W / 2 + 1) w.fill(x, y + 2, y + 3, z, v(Blocks.RED_TERRACOTTA)); if (q == D - 1 && p == W / 2) exit(w, x, y + 1, z, "dark_wood"); int up = y + 6 + Math.min(q + 1, D - q);
                if (in) {
                    if (p == 8 && q != 7 || p == 15 && q != 7) w.fill(x, y + 1, y + 5, z, v(Blocks.STRIPPED_OAK_WOOD)); if (p == 4 && q == 4) w.set(x, y + 1, z, m("table_wood")); if (p == 4 && q == 5) w.set(x, y + 1, z, seat("seat_wood", N)); if (p == 4 && q == 3) w.set(x, y + 1, z, seat("seat_wood", S)); if (p == 1 && q > 2 && q < 7) w.set(x, y + 1, z, q == 4 ? v(Blocks.FURNACE).setValue(net.minecraft.world.level.block.FurnaceBlock.FACING, EAST) : v(Blocks.SMOKER));
                    if (p == 18 && q == 3) w.set(x, y + 1, z, bed(Blocks.WHITE_BED, N, false)); if (p == 18 && q == 2) w.set(x, y + 1, z, bed(Blocks.WHITE_BED, N, true)); if (p > 15 && q > 3 && u(seed, x, z, 6224) < 0.22) w.set(x, y + 1, z, v(Blocks.WHITE_CARPET)); if (p == 11 && q == 2) w.set(x, y + 1, z, v(Blocks.JUKEBOX)); if (q == 1 && p > 8 && p < 15 && fm(p, 2) == 0) w.set(x, y + 3, z, m("empty_frame")); if (p == 20 && q == 11) w.set(x, y + 1, z, m("faint_mirror")); if (p == 11 && q == 7 && st != 3) w.set(x, y + 5, z, HUNG);
                    if (st == 3 && u(seed, x, z, 6225) < 0.16) w.set(x, y + 1, z, m("paper_fire")); if (st == 2 && u(seed, x, z, 6226) < 0.3) w.set(x, y + 1, z, m("floor_puddle")); if (p == 21 && q == 1 && st == 0) w.chest(x, y + 1, z, S, h(seed, x, z, 6227)); } 
                if (crack) w.fill(x, y + 1, up, z, AIR); if (st == 3 && nn(seed, x, z, 7, 6228) > 0.56) w.fill(x, y + 4, up, z, AIR); if (st == 3 && u(seed, x, z, 6229) < 0.1 && !in) w.set(x, up, z, m("ember_wood")); if (q == D && (p == W / 2 - 2 || p == W / 2 + 2)) w.set(x, y + 1, z, v(st > 1 ? Blocks.POTTED_DEAD_BUSH : Blocks.POTTED_OXEYE_DAISY)); return;
            }
            if (yard) { if (u(seed, x, z, 6230) < 0.3) w.set(x, g + 1, z, v(st == 3 ? Blocks.DEAD_BUSH : Blocks.SHORT_GRASS)); if ((Math.abs(a) == 20 || b == -18) && Math.abs(b) < 20 && fm(a + b, 2) == 0) w.fill(x, g + 1, g + 3, z, leaf(Blocks.OAK_LEAVES)); double t = Math.hypot(a - 16, b + 12); if (t < 3.4) { if (t < 1) w.fill(x, g + 1, g + 6, z, v(Blocks.SPRUCE_LOG)); w.fill(x, g + 4 + (int) t, g + 17 - (int) (t * 3.4), z, st == 3 ? m("charred_wood") : leaf(Blocks.SPRUCE_LEAVES)); } return; }
            if (Math.abs(a) < 2 && b > 0) { w.set(x, g, z, v(Blocks.DIRT_PATH)); return; } if (fm(x, 95) == 0 && n(seed, x, z, 30, 6231) > 0.4) { w.fill(x, g + 1, g + 4, z, leaf(Blocks.DARK_OAK_LEAVES)); return; } w.set(x, g + 1, z, v(Blocks.WHEAT).setValue(net.minecraft.world.level.block.CropBlock.AGE, 7));
        }
    }

    /** 掠鷲野：烤焦的混凝土荒野，長在地上的混凝土怪物，和一棵不一定存在的樹。 */
    static final class L412 extends Kit4 {
        static final int P = 560;
        L412() { super("level_412"); }
        static int ground(long s, int x, int z) { return F + 14 + (int) (nn(s, x, z, 80, 6241) * 9); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 60, sz = fd(z, P) * P + 60; return at(sx, ground(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int g = ground(seed, x, z), a = fm(x, P) - 330, b = fm(z, P) - 330; double r = Math.hypot(a, b); double c1 = Math.abs(nn(seed, x, z, 26, 6242) - 0.5), c2 = Math.abs(n(seed, x + 999, z, 15, 6243) - 0.5); terr(w, x, z, g, c1 < 0.045 || c2 < 0.03 ? m("hot_concrete") : u(seed, x, z, 6240) < 0.12 ? v(Blocks.LIGHT_GRAY_CONCRETE_POWDER) : v(Blocks.LIGHT_GRAY_CONCRETE), v(Blocks.LIGHT_GRAY_CONCRETE));
            if (r < 34) {                                                                // 混凝土巨樹：樹根抬起來，底下有一條低矮的通道和一個筆直的洞
                int y0 = ground(seed, x - a, z - b); BlockState T = v(Blocks.LIGHT_GRAY_CONCRETE); w.fill(x, Math.min(g, y0), y0, z, m("hot_concrete")); w.fill(x, y0 + 1, g + 1, z, AIR); double an = Math.atan2(b, a), root = Math.pow(Math.abs(Math.cos(an * 3.5 + r * 0.05)), 5); int up = r < 7 ? 44 : (int) (Math.max(0, 24 - r) * root * 0.7); if (up > 0) w.fill(x, y0 + 1, y0 + up, z, T);
                if (Math.abs(b) < 2 && a >= 0 && a < 24) { int f = y0 - (int) (Math.max(0, 22 - a) * 0.5); w.fill(x, f + 1, Math.max(f + 3, a > 8 ? y0 + 1 : f + 3), z, AIR); w.set(x, f, z, m("hot_concrete")); } if (r < 2.2) { w.fill(x, y0 - 30, y0 - 7, z, m("concrete_hollow")); w.fill(x, y0 - 6, y0 - 4, z, AIR); }
                for (int k = 0; k < 9; k++) { double t = k * 0.7, d = a * Math.cos(t) + b * Math.sin(t), o = Math.abs(-a * Math.sin(t) + b * Math.cos(t)); if (o < 2 && d > 4 && d < 31) { int len = 24 + k % 3 * 3; int y = y0 + 34 + k % 3 * 5 + (int) (Math.sin(Math.min(1, d / len) * 2.2) * 13) - (d > len - 5 ? (int) ((d - len + 5) * 2.4) : 0); w.fill(x, y - (d < 14 ? 2 : 0), y, z, T); } } return;                  // 枝條末端往內捲
            }
            if (c1 < 0.012 || c2 < 0.007) { int d = 3 + (int) (n(seed, x, z, 20, 6244) * 11); w.fill(x, g - d, g, z, AIR); w.set(x, g - d, z, v(Blocks.GRAVEL)); return; }
            int cx = fd(x, 78), cz = fd(z, 78); if (u(seed, cx, cz, 6245) < 0.6 && r > 50) { int dx = fm(x, 78) - 39, dz = fm(z, 78) - 39, y = ground(seed, x - dx, z - dz); int top = 0; boolean hollow = false; for (int k = 0; k < 7; k++) { double an = u(seed, cx * 11 + k, cz, 6246) * 3; int ox = ri(seed, cx * 11 + k, cz, 6247, 24) - 12, oz = ri(seed, cx * 11 + k, cz, 6248, 24) - 12; double p = Math.abs((dx - ox) * Math.cos(an) + (dz - oz) * Math.sin(an)), q = Math.abs(-(dx - ox) * Math.sin(an) + (dz - oz) * Math.cos(an)); double L = 4 + u(seed, cx * 11 + k, cz, 6249) * 9, W = 2 + u(seed, cx * 11 + k, cz, 6250) * 3; if (p < L && q < W) { int h = (int) (6 + u(seed, cx * 11 + k, cz, 6251) * 22 - p * (k % 2 == 0 ? 0.9 : 0)); if (h > top) top = h; if (p < L - 1 && q < W - 1 && k % 3 == 0) hollow = true; } }          // 結構體
                if (top > 0) { w.fill(x, Math.min(g, y), y + top, z, v(Blocks.LIGHT_GRAY_CONCRETE)); if (hollow && top > 9) { w.fill(x, y + 1, y + 5, z, AIR); if (u(seed, x, z, 6252) < 0.2) w.set(x, y + 1, z, m("creeping_flesh")); } else if (nn(seed, x, z, 5, 6253) > 0.62) w.set(x, y + top, z, m("creeping_flesh")); } }
        }
    }

    /** 永恆花園：山上的大溫室、開滿花的山谷、正中央爬滿常春藤的城堡。七條小徑，看花就知道去哪裡。 */
    static final class L414 extends Kit4 {
        static final int P = 860;
        static final int[][] ARCH = {{0, 190}, {150, 150}, {-150, 150}, {190, 0}, {-190, 0}, {130, -160}, {-130, -160}};
        L414() { super("level_414"); }
        static int raw(long s, int x, int z) { double v = Math.abs(nn(s, x, z, 150, 6261) - 0.5) * 2; return F + 6 + (int) (Math.pow(v, 0.8) * 34); }
        static int ground(long s, int x, int z) { int a = fm(x, P) - 430, b = fm(z, P) - 430; double d = Math.hypot(a, b), t = Math.min(1, Math.max(0, d - 70) / 60), h = Math.hypot(a - 285, b + 40), k = Math.min(1, Math.max(0, h - 50) / 50); double y = (F + 12) + (raw(s, x, z) - F - 12) * t; return (int) (y * k + (F + 38) * (1 - k)); }
        @Override public BlockPos spawn(int x, int z, long seed) { int sx = fd(x, P) * P + 430, sz = fd(z, P) * P + 550; return at(sx, ground(seed, sx, sz) + 1, sz); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 430, b = fm(z, P) - 430, g = ground(seed, x, z); terr(w, x, z, g, GRASS, DIRT); double r = Math.hypot(a, b);
            for (int k = 0; k < 7; k++) { int px = ARCH[k][0], pz = ARCH[k][1]; double L = Math.hypot(px, pz), t = (a * px + b * pz) / L, o = Math.abs(-a * pz + b * px) / L; if (t > 66 && t < L + 40 && o < 5) {       // 石板小徑：只有一邊開花
                double side = (-a * pz + b * px) / L; if (Math.abs(side) < 1.7) w.set(x, g, z, t > L ? m("petal_path_" + k) : u(seed, x, z, 6262) < 0.7 ? v(Blocks.STONE_BRICKS) : v(Blocks.MOSSY_STONE_BRICKS)); else if (side > 1.7 && side < 4) w.set(x, g + 1, z, bloom(k)); if (Math.abs(t - L) < 1.2) { int y = round(side, 4.6, 4); w.fill(x, g + 1, g + 9, z, y < 0 ? AIR : Math.abs(side) > 3.4 ? m("shimmer_vine") : AIR); if (Math.abs(side) <= 4.6) w.fill(x, g + Math.max(4, y), g + 9, z, leaf(Blocks.FLOWERING_AZALEA_LEAVES)); } return; } }
            if (r < 62) {                                                                // 常春中庭
                int y = F + 12, c = Math.max(Math.abs(a), Math.abs(b)); boolean tw = Math.abs(Math.abs(a) - 40) < 8 && Math.abs(Math.abs(b) - 40) < 8; double td = Math.hypot(Math.abs(a) - 40, Math.abs(b) - 40); BlockState wall = nn(seed, x, z, 5, 6263) > 0.5 ? v(Blocks.MOSSY_STONE_BRICKS) : v(Blocks.CALCITE);
                if (td < 8) { int T = 46; w.fill(x, y, y + T, z, td > 6.4 ? wall : AIR); if (td > 6.4 && nn(seed, x, z, 3, 6264) > 0.5) w.fill(x, y + ri(seed, x, z, 6265, 12), y + T - 4, z, leaf(Blocks.OAK_LEAVES)); w.set(x, y, z, v(Blocks.POLISHED_DIORITE)); w.set(x, y + T, z, v(Blocks.CALCITE)); w.fill(x, y + T + 1, y + T + (int) ((8 - td) * 2.6), z, leaf(Blocks.CHERRY_LEAVES)); if (Math.abs(td - 7) < 0.8 && (a == 40 || b == 40 || a == -40 || b == -40)) for (int f = 6; f < T; f += 9) w.fill(x, y + f, y + f + 2, z, v(Blocks.LIME_STAINED_GLASS)); if ((Math.abs(a) < 36 && Math.abs(Math.abs(b) - 40) < 2) && td > 6) w.fill(x, y + 1, y + 4, z, AIR); if (td < 1) w.set(x, y + 9, z, glow(13)); return; }
                if (c >= 38 && c <= 42 && Math.min(Math.abs(a), Math.abs(b)) < 34) { int m = Math.min(Math.abs(a), Math.abs(b)), arch = b > 0 || Math.abs(b) < 34 ? round(m, 5, 8) : -1; w.fill(x, y, y + 22, z, wall); if (arch > 0) w.fill(x, y + 1, y + arch, z, AIR); else if (fm(m, 9) == 4) w.fill(x, y + 8, y + 15, z, v(Blocks.GREEN_STAINED_GLASS)); if (nn(seed, x, z, 4, 6266) > 0.52 && arch < 0) w.fill(x, y + 3, y + 20, z, leaf(Blocks.AZALEA_LEAVES)); if (fm(a + b, 3) == 0) w.set(x, y + 23, z, wall); return; }
                if (c < 38) { w.set(x, y, z, r < 8 || Math.abs(a) < 2 || Math.abs(b) < 2 ? v(Blocks.POLISHED_DIORITE) : GRASS); w.fill(x, y + 1, g + 1, z, AIR); double tr = r; if (tr < 3) w.fill(x, y + 1, y + 34, z, v(Blocks.CHERRY_WOOD)); else if (tr < 5 && fm(a * 3 + b, 4) == 0) w.fill(x, y + 1, y + 5, z, v(Blocks.CHERRY_WOOD)); if (tr < 27) { int up = (int) (Math.sqrt(729 - tr * tr) * 0.55); if (nn(seed, x, z, 4, 6267) > 0.32) w.fill(x, y + 34 - up / 4, y + 33 + up, z, leaf(Blocks.CHERRY_LEAVES)); if (u(seed, x, z, 6268) < 0.012) w.set(x, y + 33 - up / 4, z, glow(14)); } if (tr > 5 && Math.abs(a) > 1 && Math.abs(b) > 1 && u(seed, x, z, 6269) < 0.4) w.set(x, y + 1, z, bloom(ri(seed, fd(x, 4), fd(z, 4), 6270, 7))); if (tr > 5 && tr < 6 && fm(a, 4) == 0) w.set(x, y + 1, z, m("amethyst_crystal")); }      // 本源
                return;
            }
            int ga = a - 285, gb = b + 40; double h = Math.hypot(ga, gb); if (h < 48) {  // 叢生都市：山頂的巨大溫室，中間一道瀑布
                int y = F + 38; double R = 46; w.fill(x, y + 1, g + 1, z, AIR); w.set(x, y, z, h > 40 || Math.abs(h - 24) < 2 ? v(Blocks.STONE_BRICKS) : GRASS); if (h < R) { int up = (int) (Math.sqrt(R * R - h * h) * 0.9), un = h < R - 1.3 ? (int) (Math.sqrt((R - 1.3) * (R - 1.3) - h * h) * 0.9) : 0; boolean rib = fm((int) (Math.atan2(gb, ga) * 16), 5) == 0 || fm(up, 7) == 0; boolean gate = Math.abs(gb) < 3 && ga < 0; w.fill(x, y + (gate && h > R - 6 ? 6 : un), y + up, z, rib ? WHITE : GLASS); }
                if (h < 6) { w.set(x, y, z, WATER); if (h > 3.4 && h < 5) w.fill(x, y + 1, y + 40, z, m("falls_bright")); if (h < 5) w.set(x, y + 40, z, v(Blocks.STONE_BRICKS)); } int s = (int) Math.floor((Math.atan2(gb, ga) + Math.PI) * 24 / Math.PI / 4); if (h > 27 && h < 38 && fm(s, 2) == 0) { double an = Math.atan2(gb, ga) * 6; boolean e = h < 28.5 || h > 36.5; if (h < 28.5) { w.fill(x, y + 1, y + 1, z, v(Blocks.STRIPPED_CHERRY_WOOD)); w.set(x, y + 4, z, dye(seed, s, 0, 6271, Blocks.PINK_WOOL, Blocks.LIME_WOOL, Blocks.YELLOW_WOOL)); } else w.set(x, y + 5, z, leaf(Blocks.FLOWERING_AZALEA_LEAVES)); if (h > 36.5) w.fill(x, y + 1, y + 4, z, v(Blocks.STONE_BRICKS)); if (h > 34 && h < 35 && u(seed, x, z, 6272) < 0.4) w.set(x, y + 1, z, u(seed, x, z, 6273) < 0.25 ? v(Blocks.BARREL) : m("carnelian_crystal")); } if (h > 8 && h < 22) { if (palm(w, x, z, 9, 0.7, seed, 6274, (i, j) -> { int c = fm(i, P) - 715, d = fm(j, P) - 390; double q = Math.hypot(c, d); return q > 10 && q < 20 ? y : -60; })) return; if (u(seed, x, z, 6275) < 0.3) w.set(x, y + 1, z, v(Blocks.FERN)); } return;
            }
            double vv = Math.abs(nn(seed, x, z, 150, 6261) - 0.5) * 2; if (vv < 0.035 && r > 90) { w.set(x, g, z, WATER); w.set(x, g - 1, z, v(Blocks.CLAY)); return; } if (vv < 0.24) { if (u(seed, x, z, 6276) < 0.62) w.set(x, g + 1, z, bloom(ri(seed, fd(x, 11), fd(z, 11), 6277, 7))); return; }        // 大花谷
            Outdoor2.Ground gg = (s, t) -> { int c = fm(s, P) - 430, d = fm(t, P) - 430; return Math.hypot(c, d) < 205 && Math.hypot(c, d) > 60 || Math.hypot(c, d) <= 66 || Math.hypot(c - 285, d + 40) < 56 || Math.abs(nn(seed, s, t, 150, 6261) - 0.5) * 2 < 0.28 ? -60 : ground(seed, s, t); };
            if (Outdoor2.tree(w, x, z, g, 10, 12, 0.7, Blocks.CHERRY_LOG, leaf(Blocks.CHERRY_LEAVES), seed, 6278, gg) || Outdoor2.tree(w, x, z, g, 13, 14, 0.6, Blocks.OAK_LOG, leaf(Blocks.FLOWERING_AZALEA_LEAVES), seed, 6284, gg)) return; if (u(seed, x, z, 6290) < 0.2) w.set(x, g + 1, z, u(seed, x, z, 6291) < 0.3 ? bloom(ri(seed, x, z, 6292, 7)) : v(Blocks.SHORT_GRASS));
        }

        private static BlockState bloom(int k) { return switch (k) { case 0 -> m("violet"); case 1 -> v(Blocks.DANDELION); case 2 -> v(Blocks.PINK_TULIP); case 3 -> v(Blocks.CORNFLOWER); case 4 -> v(Blocks.POPPY); case 5 -> v(Blocks.PINK_PETALS); default -> v(Blocks.OXEYE_DAISY); }; }
    }

    private FourHundreds1() {}
}
