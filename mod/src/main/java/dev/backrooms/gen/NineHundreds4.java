package dev.backrooms.gen;

import static dev.backrooms.gen.G.*;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import static dev.backrooms.gen.NineHundreds2.who;

/** Level 925–944。 */
final class NineHundreds4 {
    /** 雲霧天境：站得上去的雲海，會變成你記得的東西。 */
    static final class L925 extends Kit4 {
        static final int P = 340, Y = 92;
        L925() { super("level_925"); }
        @Override public boolean floats() { return true; }
        static int top(long seed, int x, int z) { double n = nn(seed, x, z, 46, 9700), m = nn(seed, x, z, 15, 9701); return Y + (int) (n * n * 34 + m * 6); }
        @Override public BlockPos spawn(int x, int z, long seed) { int X = fd(x, P) * P + 170, Z = fd(z, P) * P + 176; return at(X, Y + 7, Z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 170, b = fm(z, P) - 170; double r = Math.hypot(a, b), hole = nn(seed, x, z, 34, 9702), k = u(seed, x, z, 9703); int t = top(seed, x, z); BlockState c = m("cloud_firm"), ro = m("cloud_rose"), du = m("cloud_dusk");
            // 高處還有一層零碎的雲
            double hi = nn(seed, x, z, 40, 9704); if (hi > 0.7) { int d = (int) ((hi - 0.7) * 34); w.fill(x, 176 - d / 2, 176 + d, z, d > 5 ? c : ro); }
            if (r < 22) { t = Y + 5; w.fill(x, Y - 12 + (int) (r / 3), t - 1, z, c); w.set(x, t, z, c); int ex = Math.abs(a), ez = b + 6; if (ex < 5 && ez >= -1 && ez < 4) { boolean e = ex == 4 || ez == -1; w.set(x, t + 5, z, QUARTZ); w.set(x, t, z, QUARTZ); if (e) { w.fill(x, t + 1, t + 4, z, QUARTZ); if (ez == -1 && fm(a, 3) == 0 && ex < 4) exit(w, x, t + 1, z, "elevator"); } else if (ex == 0 && ez == 1) w.set(x, t + 4, z, LAMP); return; } if (Math.abs(a) == 9 && b == 4) who(w, x, t + 1, z, "cloud_angel"); return; }
            if (hole < 0.24) return; int th = (int) Math.min(26, (hole - 0.24) * 70 + 1); w.fill(x, t - th, t, z, t - th < Y - 8 || k < 0.1 ? du : c); if (th > 4) w.fill(x, t - th, t - th + th / 3, z, du); w.set(x, t, z, t > Y + 22 ? ro : c); if (k > 0.94) w.set(x, t, z, ro);
            // 雲捏成的東西：椅子、門、房子、鯨魚、城堡
            int Q = 68, i = fd(x, Q), j = fd(z, Q), p = fm(x, Q) - 34, q = fm(z, Q) - 34, kind = ri(seed, i, j, 9705, 6); int X = i * Q + 34, Z = j * Q + 34; if (Math.hypot(fm(X, P) - 170, fm(Z, P) - 170) < 50 || nn(seed, X, Z, 34, 9702) < 0.32) return; int g = top(seed, X, Z); int ap = Math.abs(p), aq = Math.abs(q);
            switch (kind) {
                case 0 -> { if (ap < 9 && aq < 9) { w.fill(x, t, g + 13, z, ap > 6 && aq > 6 ? ro : AIR); w.fill(x, g + 13, g + 15, z, ro); if (q < -6) w.fill(x, g + 16, g + 32, z, fm(p, 5) == 0 || q < -7 ? ro : AIR); } }
                case 1 -> { if (aq < 2 && ap < 11) { boolean in = ap < 8; w.fill(x, t, g + 26, z, in ? AIR : ro); w.fill(x, g + 23, g + 26, z, ro); if (in && p < -1) w.fill(x, t, g + 22, z, c); } }
                case 2 -> { if (ap < 11 && aq < 9) { boolean e = ap == 10 || aq == 8; w.fill(x, t, g + 11, z, e ? c : AIR); w.fill(x, g + 11 + 9 - aq, g + 12 + 9 - aq, z, ro); if (ap == 10) w.fill(x, g + 11, g + 20 - aq, z, c); if (e && (aq == 8 && ap < 2 && q > 0)) w.fill(x, t + 1, g + 5, z, AIR); if (e && fm(p + q, 6) < 2 && ap < 9) w.fill(x, g + 5, g + 7, z, AIR); if (!e) w.set(x, Math.max(t, g), z, c); } }
                case 3 -> { double d = Math.hypot(p / 1.9, q); if (d < 11) ball(w, x, z, d, 11, g + 24, d < 4 ? ro : c); if (p > 18 && p < 28 && aq < 3 + (p - 18)) w.fill(x, g + 25 + (p - 18) / 2, g + 27 + (p - 18) / 2, z, ro); if (Math.hypot(p + 10, q) < 1.5) w.fill(x, g + 35, g + 42, z, c); }
                case 4 -> { { double d = Math.hypot(ap - 12, aq - 12); if (d < 5) { w.fill(x, t, g + 24, z, d > 3.4 ? c : AIR); w.fill(x, g + 24, g + 24 + (int) (5 - d) * 3, z, ro); } } if ((ap == 12 || aq == 12) && ap < 13 && aq < 13) { w.fill(x, t, g + 13 + fm(p + q, 2), z, c); if (ap < 3 && q > 0) w.fill(x, t + 1, g + 7, z, AIR); } }
                default -> { double d = Math.hypot(p, q); if (d < 3) w.fill(x, t, g + 22, z, c); ball(w, x, z, d, 12, g + 28, ro); }
            }
        }
    }

    /** 深海終點：溫暖的海底洞窟，會發光的水和圓潤的石頭。只來得了一次。 */
    static final class L926 extends Kit4 {
        static final int P = 260, WL = F + 14;
        L926() { super("level_926"); }
        static double bed(long seed, int x, int z) { int a = fm(x, P) - 130, b = fm(z, P) - 130; double r = Math.hypot(a, b), n = nn(seed, x, z, 22, 9710); return r < 22 ? WL + 3 + n * 3 - Math.max(0, r - 14) * 0.6 : WL + 2 - (r - 22) * 0.55 + n * 7 + (nn(seed, x, z, 9, 9711) > 0.78 ? 7 : 0); }
        @Override public BlockPos spawn(int x, int z, long seed) { int X = fd(x, P) * P + 130, Z = fd(z, P) * P + 130; return at(X, (int) bed(seed, X, Z) + 1, Z); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 130, b = fm(z, P) - 130; double r = Math.hypot(a, b) + (nn(seed, x, z, 20, 9712) - 0.5) * 26, k = u(seed, x, z, 9713); w.set(x, 0, z, BEDROCK); BlockState rock = nn(seed, x, z, 12, 9714) < 0.5 ? m("smooth_boulder_teal") : m("smooth_boulder_violet"), wall = k < 0.02 ? m("sea_glow") : v(Blocks.DEEPSLATE);
            int top = WL + (int) (66 * Math.sqrt(Math.max(0, 1 - r * r / 13900)) - nn(seed, x, z, 8, 9715) * 5), g = Math.max(4, (int) bed(seed, x, z)); if (r > 115 || top <= WL + 1 && g >= top) { w.fill(x, 1, WL + 72, z, wall); return; }
            w.fill(x, 1, g - 1, z, v(Blocks.DEEPSLATE)); w.set(x, g, z, rock); w.fill(x, Math.max(g, top), WL + 72, z, wall); if (k > 0.985) w.set(x, top, z, m("sea_glow")); if (k > 0.996) { int n = 4 + (int) (nn(seed, x, z, 3, 9716) * 14); w.fill(x, top - n, top, z, v(Blocks.DEEPSLATE)); w.set(x, top - n - 1, z, m("sea_glow")); }
            // 圓潤的大石頭
            for (int i = -1; i <= 1; i++) for (int j = -1; j <= 1; j++) { int ci = fd(x, 19) + i, cj = fd(z, 19) + j, cx = ci * 19 + ri(seed, ci, cj, 9717, 19), cz = cj * 19 + ri(seed, ci, cj, 9718, 19); if (u(seed, ci, cj, 9719) > 0.75) continue; double R = 2.5 + u(seed, ci, cj, 9720) * 6.5, d = Math.hypot(x - cx, z - cz); if (d < R && Math.hypot(fm(cx, P) - 130, fm(cz, P) - 130) > 12) { int cy = (int) (bed(seed, cx, cz) + R * 0.4); ball(w, x, z, d, R, cy, u(seed, ci, cj, 9721) < 0.5 ? m("smooth_boulder_teal") : m("smooth_boulder_violet")); g = Math.max(g, cy + (int) Math.sqrt(R * R - d * d)); } }
            if (g < WL) { w.fill(x, g + 1, WL, z, WATER); if (k < 0.05) w.set(x, g, z, m("sea_glow")); else if (k < 0.1 && g < WL - 3) w.set(x, g + 1, z, v(Blocks.SEA_PICKLE).setValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.WATERLOGGED, true)); soft(w, x, z, 11, Math.max(g + 1, WL - 5), 12); }
        }
    }

    /** 「HUBRIS」引擎：一整台機器分成好幾區，綠色的汙濁從核心一路爬出來。 */
    static final class L930 extends Kit4 {
        static final int P = 288, H = 44;
        L930() { super("level_930"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 6, F + 1, fd(z, P) * P + 40); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P), b = fm(z, P); double k = u(seed, x, z, 9730), rot = nn(seed, x, z, 26, 9731) + Math.max(0, 1 - Math.hypot(a - 144, b - 144) / 150) * 0.5; BlockState fl = rot > 0.62 ? m("hubris_tile") : k < 0.03 ? m("burnt_tile") : v(Blocks.LIGHT_GRAY_CONCRETE), wl = rot > 0.7 ? m("hubris_tile") : v(Blocks.GRAY_CONCRETE);
            w.fill(x, 1, F - 1, z, STONE); w.set(x, 0, z, BEDROCK); w.set(x, F, z, fl); w.fill(x, F + H, F + H + 3, z, GRAY); int p = a - 144, q = b - 144; double r = Math.hypot(p, q);
            // 核心：中央豎井裡懸著的一顆球
            if (r < 62) { if (r < 36) { w.fill(x, 6, F, z, AIR); w.fill(x, 1, 5, z, r < 34 ? m("hubris_core") : wl); if (r > 34) w.fill(x, 6, F, z, wl); if (Math.abs(p) < 3 || Math.abs(q) < 3) { w.set(x, F, z, m("metal_grating")); if (Math.abs(p) == 2 || Math.abs(q) == 2) w.set(x, F + 1, z, IRON); } if (r < 15) { ball(w, x, z, r, 14, F + 21, m("hubris_core")); if (r < 13) ball(w, x, z, r, 11, F + 21, v(Blocks.BLACK_CONCRETE)); } if (r > 17 && r < 19) w.fill(x, F + 20, F + 22, z, m("hubris_pipe")); double rr = Math.abs(p); if (Math.abs(q) < 1.2) { double d = Math.hypot(rr, 0); for (int y = -24; y < 25; y++) if (Math.abs(Math.hypot(d, y) - 23) < 0.8) w.set(x, F + 21 + y, z, m("uec_steel")); } if (r < 2.5) { w.fill(x, F + 35, F + H, z, m("hubris_pipe")); w.fill(x, 6, F + 7, z, m("hubris_pipe")); } } else if (r < 38) w.set(x, F + 1, z, IRON); else if (Math.abs(r - 58) < 1.4 && fm((int) (Math.atan2(q, p) * 14), 4) != 0) w.fill(x, F + 1, F + 16, z, wl); if (fm(a, 18) == 0 && fm(b, 18) == 0 && r > 40) w.set(x, F + H - 1, z, m("hubris_lamp")); return; }
            // 四周的區段：一格 48，槽、腦、心臟、儲存、辦公室
            int i = fd(a, 48), j = fd(b, 48), s = fm(a, 48), t = fm(b, 48), kind = ri(seed, fd(x, 48), fd(z, 48), 9732, 6); boolean e = s < 2 || t < 2; if (e) { int o = s < 2 ? t : s; if (s < 2 && t < 2 || Math.abs(o - 25) > 5) { w.fill(x, F + 1, F + H, z, wl); if (o == 14 && (s == 1 || t == 1) && u(seed, fd(x, 48) * 2 + (s < 2 ? 1 : 0), fd(z, 48), 9733) < 0.4) { double c = u(seed, fd(x, 48), fd(z, 48) * 3 + (s < 2 ? 1 : 0), 9734); exit(w, x, F + 1, z, c < 0.4 ? "metal" : c < 0.8 ? "rusty" : "glass"); } if (o == 8 || o == 38) w.fill(x, F + 5, F + H - 4, z, m("hubris_pipe")); } else w.fill(x, F + 13, F + H, z, wl); return; }
            if (fm(s, 16) == 9 && fm(t, 16) == 9) w.set(x, F + (kind == 4 ? 7 : H - 1), z, rot > 0.8 ? m("hubris_lamp") : LAMP); if (fm(s, 12) == 5 && kind != 4) w.set(x, F + H - 5, z, m("hubris_pipe")); int u0 = s - 25, v0 = t - 25;
            switch (kind) {
                case 0, 1 -> { int c = fm(s - 2, 15) - 7, d = fm(t - 2, 15) - 7; double rr = Math.hypot(c, d); if (rr < 5.4 && Math.abs(u0) > 3 && Math.abs(v0) > 3) { boolean full = u(seed, fd(x, 48) * 5 + fd(s - 2, 15), fd(z, 48) * 5 + fd(t - 2, 15), 9735) < 0.6; w.fill(x, F + 1, F + 2, z, m("uec_steel")); if (rr > 4.3) w.fill(x, F + 3, F + 24, z, full ? v(Blocks.LIME_STAINED_GLASS) : GLASS); else if (full) w.fill(x, F + 3, F + 18, z, m("hubris_core")); w.fill(x, F + 25, F + 26, z, m("uec_steel")); if (rr < 1.2) w.fill(x, F + 27, F + H - 1, z, m("hubris_pipe")); } }
                case 2 -> { double d = Math.hypot(u0, v0); double hrt = d - Math.sin(Math.atan2(v0, u0) * 2) * 3; if (hrt < 15) ball(w, x, z, hrt, 15, F + 20, k < 0.4 ? m("hubris_pipe") : m("uec_steel")); if (Math.abs(Math.abs(u0) - 11) < 2 && Math.abs(Math.abs(v0) - 11) < 2) w.fill(x, F + 1, F + 14, z, m("uec_steel")); }
                case 3 -> { if (fm(s, 8) > 4 && Math.abs(v0) < 18 && Math.abs(v0) > 3) { w.fill(x, F + 1, F + 11, z, fm(t, 5) == 0 ? m("uec_steel") : k < 0.3 ? m("hubris_pipe") : m("tech_junk")); if (k < 0.1) w.set(x, F + 4, z, m("hubris_lamp")); } }
                case 4 -> { w.fill(x, F + 8, F + 9, z, v(Blocks.LIGHT_GRAY_CONCRETE)); int c = fm(s, 8), d = fm(t, 9); if (c == 3 && d == 3) { w.set(x, F + 1, z, m("table_white")); w.set(x, F + 2, z, m("old_computer")); } else if (c == 3 && d == 4) w.set(x, F + 1, z, seat("seat_black", N)); else if (k < 0.006) who(w, x, F + 1, z, "hubris_ghost"); else if (k > 0.995) w.chest(x, F + 1, z, N, h(seed, x, z, 9736)); }
                default -> { if (rot > 0.55 && k < 0.06) w.fill(x, F + 1, F + 1 + (int) (k * 60), z, m("hubris_tile")); if (k > 0.998) who(w, x, F + 1, z, "hubris_ghost"); if (Math.abs(u0) < 14 && Math.abs(v0) < 14 && (Math.abs(u0) > 11 || Math.abs(v0) > 11)) { w.set(x, F + 10, z, m("metal_grating")); if (Math.abs(u0) == 13 && Math.abs(v0) == 13) w.fill(x, F + 1, F + 10, z, m("uec_steel")); } if (Math.hypot(u0, v0) < 6) w.fill(x, F + 1, F + 30, z, Math.hypot(u0, v0) > 4.6 ? GLASS : m("hubris_core")); }
            }
        }
    }

    /** 紛爭之殿：岩山上的黑白巨殿，大廳盡頭鎖著一位白袍的隱者。 */
    static final class L935 extends Kit4 {
        static final int P = 480, TOP = F + 58;
        L935() { super("level_935"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 240, TOP + 1, fd(z, P) * P + 240 + 128); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 240, b = fm(z, P) - 240, ad = Math.abs(a); double n = nn(seed, x, z, 14, 9740), n2 = nn(seed, x, z, 60, 9741), k = u(seed, x, z, 9742); double m = Math.max(ad, Math.abs(b - 30) * 0.8) + (n - 0.5) * 18; BlockState st = m("strife_stone"); w.set(x, 0, z, BEDROCK);
            if (m > 112) { double f = Math.min(1, (m - 112) / 16); int g = (int) (TOP - f * (TOP - F + 6) + n * 6 * f + n2 * 18 * f); terr(w, x, z, Math.max(5, g), k < 0.5 ? v(Blocks.STONE) : k < 0.8 ? v(Blocks.ANDESITE) : v(Blocks.DEEPSLATE), STONE); if (m > 126 && k > 0.8) w.set(x, Math.max(5, g) + 1, z, m("gray_weed")); return; }
            terr(w, x, z, TOP, fm(a, 6) == 0 || fm(b, 6) == 0 ? v(Blocks.POLISHED_DEEPSLATE) : v(Blocks.POLISHED_ANDESITE), STONE); int y = TOP;
            // 外牆和四角、門樓的塔
            int wx = 92, z0 = -46, z1 = 112; for (int sx = -1; sx < 2; sx++) for (int s = 0; s < 3; s++) { int tx = sx * wx, tz = s == 0 ? z0 : s == 1 ? 34 : z1; if (sx == 0 && s == 1) continue; if (sx == 0) tx = a < 0 ? -14 : 14; double r = Math.hypot(a - tx, b - tz); int R = sx == 0 ? 8 : 12, hh = sx == 0 ? 52 : 44 + s * 8; if (r < R + 1) { if (r > R - 2) w.fill(x, y + 1, y + hh, z, r > R ? (fm((int) (Math.atan2(b - tz, a - tx) * 6), 2) == 0 ? AIR : v(Blocks.DEEPSLATE_BRICKS)) : st); w.set(x, y + hh, z, v(Blocks.POLISHED_DEEPSLATE)); if (r < R) w.fill(x, y + hh + 1, y + hh + (int) ((R - r) * 3.4), z, v(Blocks.DEEPSLATE_TILES)); if (r > R - 2 && r < R && fm((int) (Math.atan2(b - tz, a - tx) * 6), 5) == 0) for (int h = 8; h < hh - 6; h += 11) w.fill(x, y + h, y + h + 3, z, BLACK); return; } }
            boolean wall = (Math.abs(ad - wx) < 3 && b > z0 && b < z1) || (Math.abs(b - z1) < 3 || Math.abs(b - z0) < 3) && ad < wx; if (wall) { boolean gate = Math.abs(b - z1) < 3 && ad < 7; w.fill(x, y + 1, y + 26, z, st); if (gate) w.fill(x, y + 1, y + gothic(a, 6.5, 8), z, AIR); boolean rim = Math.abs(ad - wx) == 2 || Math.abs(b - z1) == 2 || Math.abs(b - z0) == 2; if (rim) w.fill(x, y + 27, y + 27 + fm((a + b) / 2, 2), z, st); return; }
            if (b > z1 || b < z0 || ad > wx) return;
            // 主殿：a ±40、b -34..60，中殿高 70
            if (ad <= 40 && b >= -34 && b <= 60) { boolean e = ad == 40 || b == -34 || b == 60 || ad == 39; int nave = ad < 17 ? 66 : 34; int vault = ad < 17 ? y + 44 + gothic(a, 17, 0) : y + 24 + gothic(Math.abs(ad - 28), 11, 0); w.set(x, y, z, fm(fd(a, 3) + fd(b, 3), 2) == 0 ? v(Blocks.POLISHED_BLACKSTONE) : QUARTZ); w.set(x, y + nave + (ad < 17 ? (17 - ad) : (40 - ad) / 2), z, v(Blocks.DEEPSLATE_TILES)); if (e) { w.fill(x, y + 1, y + 34, z, st); if (b == 60 && ad < 17) w.fill(x, y + 1, y + 66 + 17 - ad, z, st); if (b == -34 && ad < 17) w.fill(x, y + 1, y + 66 + 17 - ad, z, st); if (b == 60 && ad < 6) w.fill(x, y + 1, y + gothic(a, 5.5, 9), z, AIR); else if (ad >= 39 && fm(b, 14) > 4 && fm(b, 14) < 10) w.fill(x, y + 6, y + 6 + gothic(fm(b, 14) - 7, 3, 14), z, v(Blocks.LIGHT_GRAY_STAINED_GLASS)); else if (b == 60 && ad < 9) for (int h = 26; h < 45; h++) { double rr = Math.hypot(a, h - 35); if (rr < 9 && fm((int) (Math.atan2(h - 35, a) * 5 + 20), 2) == 0 && rr > 2) w.set(x, y + h, z, v(Blocks.WHITE_STAINED_GLASS)); } return; }
                if (ad == 17) w.fill(x, y + 24, y + 66, z, fm(b, 14) > 4 && fm(b, 14) < 10 ? v(Blocks.LIGHT_GRAY_STAINED_GLASS) : st); int pz = fm(b, 14); if (pillar(w, x, z, ad - 17, pz > 7 ? pz - 14 : pz, 2, y + 1, y + 34, v(Blocks.POLISHED_BLACKSTONE), Blocks.POLISHED_BLACKSTONE_WALL, QUARTZ)) return; w.fill(x, vault, vault + 1, z, v(Blocks.DEEPSLATE_BRICKS)); if (ad < 4 && b > -18) w.set(x, y, z, v(Blocks.WHITE_WOOL)); if (ad == 8 && pz == 7) hang(w, x, z, vault - 1, 18, SOUL);
                // 王座台：隱者被鍊子鎖著，四周的牆寫滿金墨
                if (b < -16) { int s = Math.min(4, (-16 - b)); if (ad < 14) w.fill(x, y + 1, y + s, z, v(Blocks.POLISHED_BLACKSTONE)); if (b == -33 && ad < 15) w.fill(x, y + 1, y + 28, z, fm(a + 1, 5) < 3 ? m("gold_script") : st); if (a == 0 && b == -26) { who(w, x, y + s + 1, z, "nameless_sage"); } if (ad == 4 && b == -26) w.fill(x, y + s + 1, y + 40, z, CHAIN); if (ad == 2 && b == -26 || ad == 3 && b == -26) w.set(x, y + s + 2, z, CHAIN.setValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.AXIS, Direction.Axis.X)); if (ad == 10 && b == -24) w.set(x, y + s + 1, z, SOUL.setValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.HANGING, false)); if (ad == 12 && b == -30) w.chest(x, y + s + 1, z, S, h(seed, x, z, 9743)); } return; }
            if (ad > 40 && ad < 52 && fm(b, 14) == 7 && b > -34 && b < 60) { int h = 34 - (ad - 40) * 2; w.fill(x, y + h - 6, y + h, z, st); if (ad > 48) w.fill(x, y + 1, y + h, z, st); } if (fm(a, 22) == 11 && fm(b, 22) == 11 && ad > 54) { w.fill(x, y + 1, y + 2, z, v(Blocks.POLISHED_BLACKSTONE)); w.set(x, y + 3, z, m("marble_bust")); }
        }
    }

    /** 湮沒淵底：正在崩塌、又會自己長回來的紅磚地窖。黃壁紙正在吞掉它。 */
    static final class L939 extends Kit4 {
        static final int C = 22;
        L939() { super("level_939"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, C) * C + 12, F + 1, fd(z, C) * C + 12); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int i = fd(x, C), j = fd(z, C), a = fm(x, C), b = fm(z, C); double k = u(seed, x, z, 9750), fall = nn(seed, x, z, 13, 9751), thr = nn(seed, x, z, 48, 9752); int kind = ri(seed, i, j, 9753, 5), H = kind == 0 ? 22 : kind == 1 ? 6 : 11; BlockState wl = thr > 0.72 ? m("threshold_growth") : k < 0.22 ? m("sunken_brick_cracked") : m("sunken_brick"); w.set(x, 0, z, BEDROCK); w.fill(x, 1, F + 34, z, wl); w.set(x, F, z, k < 0.1 ? m("sunken_brick_cracked") : k < 0.13 ? v(Blocks.COARSE_DIRT) : m("sunken_brick"));
            boolean ea = a < 3, eb = b < 3; if (ea || eb) { if (ea && eb) return; int o = (ea ? b : a) - 12; if (u(seed, i * 2 + (ea ? 1 : 0), j, 9754) < 0.68) { int r = round(o, 3, 3); if (r > 0) w.fill(x, F + 1, F + r, z, AIR); } return; }
            int s = a - 12, t = b - 12; double edge = 9.6; int va = Math.max(round(s, edge, H / 2), 0), vb = Math.max(round(t, edge, H / 2), 0), top = Math.min(H + 4, kind == 1 ? H : Math.max(va, vb)); w.fill(x, F + 1, F + Math.max(4, top), z, AIR); if (Math.abs(s) == Math.abs(t) && kind != 1 && top > 4) w.set(x, F + Math.max(4, top), z, v(Blocks.RED_NETHER_BRICKS));
            if (kind == 0 && Math.abs(Math.abs(s) - 5) < 1 && Math.abs(Math.abs(t) - 5) < 1) { w.fill(x, F + 1, F + top, z, m("sunken_brick")); return; }
            // 崩落的磚石堆，壓住半邊房間
            if (fall > 0.66 && Math.abs(s) > 1 && Math.abs(t) > 1) { w.fill(x, F + 1, F + Math.min(top - 1, 1 + (int) ((fall - 0.66) * 26)), z, k < 0.5 ? m("sunken_brick_cracked") : k < 0.7 ? GRAVEL : v(Blocks.COARSE_DIRT)); return; }
            if (fall < 0.17) { w.set(x, F, z, WATER); w.set(x, F - 1, z, m("sunken_brick")); return; } if (Math.abs(s) == 8 && Math.abs(t) == 4) w.set(x, F + 1, z, m("dead_torch")); else if (s == 7 && t == 7 && u(seed, i, j, 9755) < 0.3) w.chest(x, F + 1, z, N, h(seed, x, z, 9756)); else if (k < 0.01) w.set(x, F + 1, z, k < 0.004 ? v(Blocks.BARREL) : v(Blocks.IRON_BARS)); else if (k > 0.993) w.set(x, F + 1, z, v(Blocks.CAULDRON));
        }
    }

    /** 昏頭轉向：小車庫外面，是一片沒有盡頭、每盞燈都長得一樣的夜間停車場。 */
    static final class L940 extends Kit4 {
        static final int P = 432, U = 27;
        L940() { super("level_940"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 216, F + 1, fd(z, P) * P + 212); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 216, b = fm(z, P) - 212, ad = Math.abs(a), p = fm(x, U), q = fm(z, 36); double k = u(seed, x, z, 9760); w.fill(x, 1, F - 1, z, STONE); w.set(x, 0, z, BEDROCK); w.set(x, F, z, k < 0.04 ? GRAVEL : m("asphalt"));
            if (ad < 6 && Math.abs(b) < 6) { boolean e = ad == 5 || b == -5; w.set(x, F, z, k < 0.4 ? m("damp_concrete") : v(Blocks.LIGHT_GRAY_CONCRETE_POWDER)); w.set(x, F + 6, z, m("corrugated_white")); if (e || b == 5 && ad > 3) { w.fill(x, F + 1, F + 5, z, m("grey_boards")); if (fm(a + b, 4) == 0) w.fill(x, F + 1, F + 5, z, v(Blocks.STRIPPED_SPRUCE_LOG)); if (b == -5 && a == 2) exit(w, x, F + 1, z, "white"); } else { if (b == 5) w.set(x, F + 5, z, m("corrugated_white")); if (a == 0 && b == 0) w.set(x, F + 5, z, m("dim_bulb")); if (a == -4 && b > -4 && b < 2) w.fill(x, F + 1, F + (k < 0.5 ? 1 : 2), z, k < 0.4 ? m("tire") : v(Blocks.BARREL)); if (a == 4 && b == -4) w.chest(x, F + 1, z, WEST, h(seed, x, z, 9761)); } return; }
            if (Math.max(ad, Math.abs(b)) < 9) return;
            // 血跡：從車庫口一路拖到遠處
            int tr = (int) (Math.sin(b * 0.11) * 6 + Math.sin(b * 0.037) * 13); if (b > 9 && b < 190 && Math.abs(a - tr) < 2 && k < 0.6) { w.set(x, F + 1, z, m("blood_trail")); return; }
            int l = fm(x, 9); boolean bay = q > 6 && q < 14 || q > 22 && q < 30; if (bay && l == 0) w.set(x, F, z, k < 0.8 ? WHITE : m("asphalt")); if (q == 18 && fm(x, 6) < 3) w.set(x, F, z, v(Blocks.YELLOW_CONCRETE));
            if (p == 0 && q == 0) { w.fill(x, F + 1, F + 11, z, v(Blocks.POLISHED_BLACKSTONE_WALL)); w.set(x, F + 12, z, GRAY); return; } if (q == 0 && p == 1 || q == 0 && p == U - 1) { w.set(x, F + 12, z, m("red_lot_lamp")); return; } if (q == 0 && (p == 2 || p == U - 2)) w.set(x, F + 12, z, GRAY);
            if (bay && u(seed, fd(x, 9), fd(z, 36) * 2 + (q > 20 ? 1 : 0), 9762) < 0.06) car(w, x, F + 1, z, l - 4, q - (q > 20 ? 23 : 7), dye(seed, fd(x, 9), fd(z, 36), 9763, Blocks.GRAY_CONCRETE, Blocks.BLACK_CONCRETE, Blocks.RED_TERRACOTTA), false, u(seed, fd(x, 9), fd(z, 36), 9764) < 0.6, seed);
            // 樣子完全一樣的車庫：裡面是空的，也沒有門
            int g = fm(x + 40, 189) - 20, t = fm(z + 77, 216) - 20; if (Math.abs(g) < 6 && Math.abs(t) < 6 && Math.hypot(a, b) > 40) { boolean e = Math.abs(g) == 5 || t == -5; w.set(x, F + 1, z, AIR); w.set(x, F, z, m("damp_concrete")); w.set(x, F + 6, z, m("corrugated_white")); if (e || t == 5 && Math.abs(g) > 3) w.fill(x, F + 1, F + 5, z, m("grey_boards")); else if (g == 0 && t == 0) w.set(x, F + 1, z, m("blood_trail")); }
        }
    }

    /** 家有腐爛：一棟塞滿垃圾的髒房子，住著一家子放大的蟲。 */
    static final class L943 extends Kit4 {
        static final int P = 132, R = 13;
        L943() { super("level_943"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 66 - 32 + 6, F + 1, fd(z, P) * P + 66 - 26 + 45); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int p = fm(x, P) - 34, q = fm(z, P) - 40; double k = u(seed, x, z, 9770), n = nn(seed, x, z, 9, 9771); w.fill(x, 1, F - 1, z, v(Blocks.DIRT)); w.set(x, 0, z, BEDROCK); int W0 = 65, D0 = 53;
            if (p < 0 || q < 0 || p >= W0 || q >= D0) {              // 院子
                int m = Math.max(Math.abs(fm(x, P) - 66), Math.abs(fm(z, P) - 66)); w.set(x, F, z, k < 0.4 ? v(Blocks.COARSE_DIRT) : k < 0.7 ? MUD : v(Blocks.PODZOL)); if (m >= 64) { w.fill(x, F + 1, F + 30, z, v(Blocks.DARK_OAK_PLANKS)); return; } int pile = (int) ((n - 0.55) * 22); if (pile > 0) w.fill(x, F + 1, F + pile, z, k < 0.7 ? m("household_trash") : k < 0.85 ? m("scrap_heap_1") : m("plastic_bin")); else if (k > 0.93) w.set(x, F + 1, z, k > 0.97 ? v(Blocks.DEAD_BUSH) : v(Blocks.SHORT_GRASS)); if (p == W0 + 14 && q == 20) w.fill(x, F + 1, F + 9, z, v(Blocks.DARK_OAK_LOG)); return; }
            int i = fd(p, R), j = fd(q, R), a = fm(p, R), b = fm(q, R), id = i + j * 5; boolean ea = a == 0, eb = b == 0; int rh = Math.min(p, W0 - 1 - p) / 2; w.set(x, F, z, m("filth_carpet")); w.set(x, F + 6, z, k < 0.3 ? v(Blocks.BROWN_TERRACOTTA) : m("rot_wallpaper")); w.set(x, F + 7 + rh, z, v(Blocks.DARK_OAK_PLANKS)); if (q == 0 || q == D0 - 1) w.fill(x, F + 7, F + 7 + rh, z, v(Blocks.SPRUCE_PLANKS));
            if (ea || eb) { int o = ea ? b : a; boolean out = p == 0 || q == 0 || p == W0 - 1 || q == D0 - 1; w.fill(x, F + 1, F + 5, z, out ? v(Blocks.SPRUCE_PLANKS) : m("rot_wallpaper")); if (ea && eb) return; if (!out && Math.abs(o - 6) < 2 && u(seed, id * 2 + (ea ? 1 : 0), fd(x, P), 9772) < 0.85) w.fill(x, F + 1, F + 3, z, AIR); else if (out && o == 6) { if (q == D0 - 1 && i == 0) exit(w, x, F + 1, z, "rusty"); else if (q == D0 - 1 && i == 2) w.fill(x, F + 1, F + 2, z, AIR); else if (p == W0 - 1 && j == 1) exit(w, x, F + 1, z, "wooden"); } else if (out && fm(o, 6) > 2) w.fill(x, F + 2, F + 3, z, v(Blocks.BROWN_STAINED_GLASS)); if (!out && o == 6 && k < 0.3) w.set(x, F + 4, z, m("chalk_door")); return; }
            if (a == 6 && b == 6) w.set(x, F + 5, z, u(seed, id, fd(z, P), 9773) < 0.7 ? m("dim_bulb") : AIR); int pile = (int) ((n - 0.62) * 13); boolean way = Math.abs(a - 6) < 2 || Math.abs(b - 6) < 2; if (pile > 0 && !way) { w.fill(x, F + 1, F + Math.min(4, pile), z, m("household_trash")); return; }
            switch (id % 8) {
                case 0 -> { if (b == 2 && a < 8 && a > 1) w.set(x, F + 1, z, a == 4 ? m("filthy_sink") : v(Blocks.BARREL)); if (a == 4 && b == 3) w.set(x, F + 1, z, m("fester_boil")); }
                case 1 -> { if (a > 2 && a < 6 && b > 2 && b < 5 || a > 8 && b > 8) w.set(x, F + 1, z, m("old_mattress")); if (a == 9 && b == 4) w.set(x, F + 1, z, m("mama_roach")); }
                case 2 -> { if (a > 1 && a < 5 && b > 1 && b < 8) { boolean rim = a == 2 && b != 4 || a == 4 || b == 2 || b == 7; w.set(x, F + 1, z, QUARTZ); if (rim) w.set(x, F + 2, z, half(Blocks.SMOOTH_QUARTZ_SLAB, false)); else w.set(x, F + 1, z, m("sewer_slime")); } if (a == 3 && b == 5) w.set(x, F + 2, z, m("buster_slug")); if (a == 9 && b == 3) w.set(x, F + 1, z, m("tiny_toilet")); }
                case 3 -> { if (b == 11 && a > 2 && a < 6) w.set(x, F + 1, z, seat("seat_wood", N)); if (b == 1 && a == 4) w.fill(x, F + 1, F + 2, z, m("static_tv")); if (a == 10 && b == 10) w.set(x, F + 1, z, m("mama_roach")); }
                case 4 -> { if (a == 6 && b == 3) w.set(x, F + 1, z, m("cilia_moth")); if (a > 8 && k < 0.5) w.set(x, F + 1, z, m("teddy_bear")); if (k > 0.8 && !way) w.set(x, F + 4, z, v(Blocks.COBWEB)); }
                case 5 -> { if (b == 1 && a > 2) w.fill(x, F + 1, F + 3, z, k < 0.5 ? m("goods_1") : m("empty_shelf")); if (a == 3 && b == 9) w.chest(x, F + 1, z, N, h(seed, x, z, 9774)); }
                case 6 -> { if (k < 0.12 && !way) w.set(x, F + 1, z, v(Blocks.BROWN_MUSHROOM)); if (a == 9 && b == 9) w.set(x, F + 1, z, m("buster_slug")); }
                default -> { if (a == 9 && b == 3) w.set(x, F + 1, z, m("fridge_photos")); if (a > 2 && a < 5 && b > 8 && b < 11) w.set(x, F + 1, z, m("table_wood")); }
            }
        }
    }

    /** 洪水猛獸之腹：暴風雨裡的一艘小船。 */
    static final class L944 extends Kit4 {
        static final int P = 320, WL = F + 42;
        L944() { super("level_944"); }
        @Override public BlockPos spawn(int x, int z, long seed) { return at(fd(x, P) * P + 160, WL + 2, fd(z, P) * P + 160); }

        @Override public void column(Writer w, int x, int z, long seed) {
            int a = fm(x, P) - 160, b = fm(z, P) - 160, ad = Math.abs(a); double k = u(seed, x, z, 9780), n = nn(seed, x, z, 40, 9781); int g = 6 + (int) (n * 16); w.set(x, 0, z, BEDROCK); w.fill(x, 1, g, z, n > 0.6 ? STONE : v(Blocks.CLAY)); w.fill(x, g + 1, WL, z, WATER); if (k < 0.004) w.set(x, g, z, v(Blocks.MAGMA_BLOCK));
            double hw = b > 0 ? 3.4 - Math.max(0, b - 5) * 0.2 : 3.4 - b * b / 40.0; if (b > -11 && b < 11 && ad < hw) { boolean e = ad + 1 >= hw || b == 10 || b == -10; w.fill(x, WL - 1, WL, z, m("soaked_plank")); w.set(x, WL + 1, z, e ? m("soaked_plank") : AIR); if (e && (fm(b, 4) == 0 || b < -7)) w.set(x, WL + 2, z, v(Blocks.DARK_OAK_FENCE)); if (a == 0 && b == -3) w.fill(x, WL + 1, WL + 13, z, v(Blocks.SPRUCE_LOG)); if (a == 0 && b == 6) w.chest(x, WL + 1, z, N, h(seed, x, z, 9782)); if (ad == 1 && b == 3) w.set(x, WL + 1, z, v(Blocks.BARREL)); if (a == 0 && b == -7) w.set(x, WL + 1, z, LANTERN); }
            if (b == -3 && ad < 5 && ad > 0) for (int y = 5; y < 12; y++) if (ad < 1 + (12 - y) && u(seed, x, y, 9783) < 0.8) w.set(x, WL + y, z, v(Blocks.LIGHT_GRAY_WOOL)); if (k > 0.9994) w.fill(x, WL, WL + 1, z, v(Blocks.SPRUCE_PLANKS));
            // 遠處海底沉著更大的船
            int c = a + 70, d = b - 60; if (Math.abs(c) < 9 && Math.abs(d) < 40) { double hh = 8 - Math.max(0, Math.abs(d) - 22) * 0.4; if (Math.abs(c) < hh) { boolean e = Math.abs(c) + 1.4 >= hh; w.fill(x, g, g + (e ? 11 : 1), z, m("riveted_hull")); if (fm(d, 24) == 0 && c == 0) w.fill(x, g + 1, g + 24, z, v(Blocks.DARK_OAK_LOG)); } }
        }
    }

    private NineHundreds4() {}
}
