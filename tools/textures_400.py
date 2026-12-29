"""Level 401–999 單獨畫的材質。draw(T, base, rng) 由 textures_300.py 最後呼叫。"""
import numpy as np

yy, xx = np.mgrid[0:16, 0:16]
O = (0, 0, 0, 0)


def art(rows, pal):
    a = np.zeros((16, 16, 4))
    for y, r in enumerate(rows):
        for x, ch in enumerate(r):
            if ch in pal: a[y, x] = (*pal[ch], 255)
    return a


def scale2x(a):
    """放大兩倍，斜線會變順（EPX）。"""
    h, w = a.shape[:2]; o = np.repeat(np.repeat(a, 2, 0), 2, 1); same = lambda p, q: (p == q).all()  # noqa: E731
    for y in range(1, h - 1):
        for x in range(1, w - 1):
            u, d, l, r = a[y - 1, x], a[y + 1, x], a[y, x - 1], a[y, x + 1]
            if same(u, d) or same(l, r): continue
            if same(l, u): o[2 * y, 2 * x] = l
            if same(u, r): o[2 * y, 2 * x + 1] = r
            if same(l, d): o[2 * y + 1, 2 * x] = l
            if same(d, r): o[2 * y + 1, 2 * x + 1] = r
    return o


def draw(T, base, rng):
    r = rng(4001)
    A = lambda c: np.array(c, float)  # noqa: E731
    GOLD, GOLD2, WOOD, WOOD2 = A((208, 169, 44)), A((150, 112, 30)), A((62, 36, 20)), A((36, 20, 11))
    a = base((28, 44, 104), 5, 4002); a[[0, 1, 14, 15]] = GOLD; a[[1, 14]] = GOLD2; a[7:9, 7:9] = GOLD
    for k in range(4): a[4 + k, 7 - k] = a[4 + k, 8 + k] = a[11 - k, 7 - k] = a[11 - k, 8 + k] = GOLD
    T("velvet_gold", a)
    a = base(tuple(WOOD), 5, 4003); a[[0, 15]] = WOOD2; a[:, [0, 15]] = WOOD2; a[2, 2:14] = a[13, 2:14] = (92, 56, 32); a[2:14, 2] = a[2:14, 13] = (92, 56, 32)
    for y, x in ((5, 7), (5, 8), (6, 6), (6, 9), (7, 5), (7, 10), (8, 5), (8, 10), (9, 6), (9, 9), (10, 7), (10, 8)): a[y, x] = (118, 76, 42)
    a[7:9, 7:9] = GOLD2; T("carved_oak", a)
    a = base((74, 45, 26), 4, 4006); a[::, 0] = WOOD2; a[0] = WOOD * .8; a[15] = (96, 60, 35)
    a[2:14, 3] = a[2:14, 12] = a[2, 3:13] = WOOD2; a[13, 3:13] = a[3:14, 13] = (104, 66, 39); a[4:13, 5:12] *= 1.10; T("oak_panel", a)
    a = base((82, 50, 29), 4, 4007); a[:, [2, 6, 10, 14]] = WOOD2; a[:, [3, 7, 11, 15]] = (112, 72, 43); T("oak_column", a)
    cols = [(120, 34, 28), (92, 26, 30), (46, 74, 50), (38, 56, 92), (160, 128, 78), (186, 162, 116), (110, 72, 38), (72, 40, 60)]

    def shelf(seed, label=None):
        q = rng(seed); a = base(tuple(WOOD), 4, seed)
        for top in (1, 9):
            x = 0
            while x < 16:
                w = int(q.integers(1, 4)); h = int(q.integers(4, 7)); c = A(cols[int(q.integers(0, 8))]) * q.uniform(.62, .95)
                a[top:top + 6, x:x + w] = WOOD2; a[top + 6 - h:top + 6, x:x + w] = c
                if w > 1: a[top + 6 - h:top + 6, min(15, x + w - 1)] = c * .7
                a[top + 7 - h if h > 4 else top + 3, x:x + w] = GOLD * .62
                x += w
            a[top + 6] = WOOD * 1.35
        if label: a[7, 3:13] = (236, 226, 196); a[7, 4:12:2] = (70, 50, 40)
        return a
    for i in range(3): T(f"archive_shelf_{i}", shelf(4010 + i))
    T("reading_shelf", shelf(4020, True))
    # 天鵝彩繪玻璃
    rows = ["LLLLLLLLLLLLLLLL", "LBBBLBBBBBBLBBBL", "LBBBLBWWBBBLBBCL", "LBBLBWWWWBBBLCCL", "LBLBBWWLYBBBBLCL", "LLBBBBWWLBBBBBLL", "LBBBBBBWWLBBBBBL", "LBBBWWWBWWLBBBBL", "LBBWWWWWWWLBCBBL", "LBWWWWWWWWLCCCBL", "LBBWWWWWWLCCCCBL", "LLCCWWWWLCCCCLLL", "LCLCCCCCCCCCLCCL", "LCCLCGCCCGCLCCCL", "LCCCLCCCCCLCCCCL", "LLLLLLLLLLLLLLLL"]
    T("swan_glass", art(rows, {"L": (30, 28, 40), "B": (52, 92, 186), "C": (34, 142, 160), "W": (240, 240, 250), "Y": (240, 150, 50), "G": (208, 169, 44)})[..., :3])
    for i, (sky, far, near) in enumerate((((150, 186, 214), (92, 122, 118), (66, 96, 52)), ((232, 178, 128), (140, 98, 110), (90, 74, 54)), ((120, 150, 200), (196, 206, 216), (54, 92, 110)))):
        a = base(sky, 4, 4030 + i); h1 = 7 + (np.sin(np.arange(16) / 16 * 6.283 + i) * 2).astype(int); h2 = 11 + (np.sin(np.arange(16) / 16 * 12.566 + i * 2)).astype(int)
        for x in range(16): a[h1[x]:, x] = A(far) + r.normal(0, 4, (16 - h1[x], 1)); a[h2[x]:, x] = A(near) + r.normal(0, 6, (16 - h2[x], 1))
        a[2:4, 3 + i * 3:7 + i * 3] = A(sky) * .5 + 127
        T(f"ceiling_art_{i}", a)
    pal = {"g": (196, 146, 66), "G": (138, 96, 38), "b": (44, 26, 22), "o": (120, 60, 34), "H": (240, 216, 150), "h": (208, 178, 104), "S": (242, 206, 184), "s": (216, 170, 150), "E": (60, 150, 170), "F": (74, 150, 214), "D": (196, 218, 230), "d": (156, 184, 204), "W": (246, 246, 250), "J": (32, 90, 220), "m": (206, 128, 122)}
    top = art(["GGGGGGGGGGGGGGGG", "GggggggggggggggG", "GgbobbobbobbobgG", "GgbobHHHHHbbobgG", "GgobHHHHHHHFobgG", "GgobHHhHHhFFFbgG", "GgbHHhSSShHFhbgG", "GgbHHSESESHHHbgG", "GgbHhSSSSSHHHogG", "GgbHHSSmSShHHbgG", "GgbHHhSSShHHHbgG", "GgHHhbsSsbhHHHgG", "GgHHDSSSSSDhHHgG", "GgHWDDSJSDDWHhgG", "GgHWWDDDDDWWHhgG", "GghSSDdDDDSShhgG"], pal)[..., :3]
    bottom = art(["GghSSDDDdDSShhgG", "GgbSSDDDDDSShbgG", "GgbSSWWWWWSSbbgG", "GgbbSDDdDDSbobgG", "GgobSSSSSSSbobgG", "GgobDDSSSDDbobgG", "GgbDDdDDDdDDbbgG", "GgbDDDDdDDDDbbgG", "GgDDDdDDDDdDDbgG", "GgDDDDDdDDDDDbgG", "GgWDDdDDDDdDWbgG", "GgWWDDDDDDDWWbgG", "GgbWWWWWWWWWbbgG", "GgbbobbobbobbmgG", "GggggggggggggggG", "GGGGGGGGGGGGGGGG"], pal)[..., :3]
    big = scale2x(np.concatenate([top, bottom]))
    for i in range(8): T(f"portrait_{i}", big[(3 - i // 2) * 16:(4 - i // 2) * 16, (i % 2) * 16:(i % 2 + 1) * 16])
    pal = {"N": (34, 44, 86), "n": (24, 30, 62), "G": (214, 176, 60), "W": (244, 240, 230), "S": (232, 196, 160), "B": (24, 20, 24), "b": (92, 58, 34), "p": (236, 150, 150), "w": (206, 200, 186)}
    T("captain_plush_hi", art(["", "    NNNNNNNN    ", "   NNNNGGNNNN   ", "   WWWWGGWWWW   ", "  BBBBBBBBBBBB  ", "   SSSSSSSSSS   ", "   SSBSSSSBSS   ", "   SSBSSSSBSS   ", "   SpSSBBSSpS   ", "   WWSSSSSSWW   ", "    WWWWWWWW    ", "   GWWWWWWWWG   ", "  NNNwwwwwwNNN  ", " NNNNwBBBBwNNNN ", " NNNNwwwwwwNNNN ", " NNNNNNGGNNNNNN "], pal))
    T("captain_plush_lo", art([" NNNNNNNGNNNNNN ", " NNNNNNNNNNNNNN ", " SSNNNNNGNNNNSS ", " SSNNNNNNNNNNSS ", "   NNNNNGNNNN   ", "   BBBBGGBBBB   ", "   WWWWWWWWWW   ", "   WWWWWWWWWW   ", "   WWWW  WWWW   ", "   WWWW  WWWW   ", "   WWWW  WWWW   ", "   WWWW  WWWW   ", "  BBBBB  BBBBB  ", "  BBBBB  BBBBB  ", " BBBBBB  BBBBBB ", " BBBBBB  BBBBBB "], pal))
    T("columbina_mask", art([""] * 4 + ["  G          G  ", " GWG   GG   GWG ", " WWWWWGWWGWWWWW ", " WWBBBWWWWBBBWW ", " WWBBBWWWWBBBWW ", "  WWWWWGGWWWWW  ", "   GGWWWWWWGG   ", "      WWWW      ", "       bb       ", "       bb       ", "      bbbb      ", "     bbbbbb     "], pal))
    T("tea_set", art([""] * 7 + ["      GG        ", "     WWWW       ", "   WWWNNWWW     ", "   W WWWW W WWW ", "   WWWNNWWW NNWW", "     WWWW   WWW ", "WWW GWWWWG  GWG ", "NNWW        GGG ", "GGG GGGGGG      "], pal))
    pb = {"r": (128, 36, 30), "R": (92, 24, 22), "g": (44, 78, 52), "G": (208, 169, 44), "b": (36, 54, 100), "W": (236, 226, 200), "t": (150, 112, 66)}
    T("book_pile", art([""] * 6 + ["     tttttttt   ", "     tWWWWWWt   ", "   bbbbbbbbbb   ", "   bGWWWWWWGb   ", "    gggggggggg  ", "    gWWWWWWWWg  ", "  rrrrrrrrrrr   ", "  rGWWWWWWWGr   ", "   ttttttttttt  ", "   tWWWWWWWWWt  "], pb))
    T("sheet_folder", art([""] * 5 + ["   WWWW  WWWW   ", "  WWWWWWWWWWWW  ", "  WbbbbWWbbbbW  ", "  WWWWWWWWWWWW  ", "  WbbbbWWbbbbW  ", "  WWWWWWWWWWWW  ", "  WbbbbWWbbbbW  ", "  WWWWWWWWWWWW  ", "  RRRRRRRRRRRR  ", "       RR       ", "     RRRRRR     "], pb))
    draw_a(T, base, rng)
    draw_b(T, base, rng)


def draw_a(T, base, rng):
    """401–444。"""
    A = lambda *c: np.array(c, float)  # noqa: E731
    q = rng(4100)
    def text(a, rows, x, y, c):                         # 3×5 小字
        f = {"C": "111100100100111", "H": "101101111101101", "O": "111101101101111", "S": "111100111001111", "E": "111100111100111", "M": "101111111101101", "0": "111101101101111", "2": "111001111100111", ":": "000010000010000"}
        for k, ch in enumerate(rows):
            for i, b in enumerate(f[ch]):
                if b == "1": a[y + i // 3, x + k * 4 - (k if ":" in rows else 0) + i % 3] = c
    a = base((228, 226, 220), 3, 4101); a[3:13, 1:15] = A(128, 84, 52); a[3, 1:15] = a[12, 1:15] = A(84, 52, 30); a[5, 3:13:2] = a[6, 4:12:3] = A(226, 206, 170)
    for s, x0 in ((-1, 6), (1, 9)):
        for k in range(4): a[9, x0 + s * k] = A(236, 220, 190)
        a[8, x0 + s * 2] = a[10, x0 + s * 2] = A(236, 220, 190)
    T("choice_sign", a)
    a = base((228, 226, 220), 3, 4102); a[4:12, 1:15] = A(170, 128, 74); a[4, 1:15] = a[11, 1:15] = A(120, 84, 46); a[6, 3:13] = a[8, 4:12] = a[9, 6:10] = A(70, 44, 24); T("choice_oak_sign", a)
    a = base((214, 210, 202), 3, 4103); a[:, 0] = a[:, 15] = A(150, 146, 140); text(a, "CHO", 2, 1, A(120, 30, 30)); text(a, "OSE", 2, 7, A(120, 30, 30)); a[13, 12:14] = A(190, 160, 80); T("choose_me", a)
    for nm, c, crack in (("plastic_person", (196, 176, 150), False), ("plastic_person_2", (150, 160, 168), True)):
        b = np.zeros((16, 16, 4)); b[0:4, 6:10] = (*c, 255); b[4:10, 5:11] = (*(A(*c) * .82), 255); b[4:9, 4] = b[4:9, 11] = (*(A(*c) * .7), 255); b[10:16, 6:8] = b[10:16, 9:11] = (*(A(*c) * .72), 255); b[1:3, 6] = (255, 255, 255, 255); b[2, 7] = b[2, 9] = (40, 36, 34, 255); b[5, 6:8] = (*(A(*c) * 1.15).clip(0, 255), 255)
        if crack: b[3:8, 8] = (30, 30, 34, 255); b[7, 9:11] = (30, 30, 34, 255); b[4:7, 11] = 0
        T(nm, b)
    T("miracle_serum", art(["................"] * 6 + ["......kk........", "......ww........", ".....wggw.......", "....wggggw......", "....wLLLLw......", "....wLrLLw......", "....wrrrLw......", "....wLrLLw......", "....wggggw......", ".....wwww......."], {"k": (70, 50, 40), "w": (206, 224, 226), "g": (110, 214, 190), "L": (244, 244, 236), "r": (206, 40, 50)}))
    a = base((20, 22, 26), 2, 4106); a[2:13, 1:15] = A(206, 10, 140); a[2:7, 1:15] = A(168, 6, 120); a[7, 1:15] = A(120, 8, 90); a[8:13, 1:15] = A(236, 232, 240); a[9, 3:8] = a[11, 8:14] = A(198, 186, 206); a[3, 12:14] = A(255, 60, 60); T("drone_feed", a)
    T("mistletoe", art(["......g...g.....", "...g..gg.g..g...", "....ggg.gg.g....", "..gg.wgggwgg.g..", "...ggggwggggg...", ".g.gwggggggw.g..", "..gggggwggggg...", "...g.gggggwg....", "....gg.gg.gg....", "...g..g..g..g...", "......g...g.....", "................"], {"g": (124, 142, 70), "w": (240, 240, 220)}))
    a = base((172, 44, 40), 5, 4110); a[0:5] = A(226, 222, 208); a[1:4, 3:9] = A(250, 250, 246); a[2, 4:8] = A(90, 90, 110); a[1:4, 11:13] = A(60, 60, 70); a[5] = A(120, 26, 24); T("visitor_log", a)
    T("candy_bowl", art(["................"] * 8 + ["....r.y.b.g.....", "...yrgbyrbyg....", "..wrybgrygbrw...", "..wwwwwwwwwww...", "...wwwwwwwww....", "....wwwwwww.....", ".....wwwww......", "................"], {"r": (214, 50, 54), "y": (240, 206, 70), "b": (70, 120, 220), "g": (90, 180, 90), "w": (232, 230, 224)}))
    a = base((232, 230, 224), 3, 4111); a[::4] = A(176, 174, 168); a[2::4, 6:10] = A(130, 130, 134); a[1::4, 3:6] = A(250, 246, 220); a[:, 0] = a[:, 15] = A(190, 188, 182); T("inquiry_cabinet", a)
    a = base((206, 58, 40), 5, 4112); a[0:7] = A(196, 194, 186); a[1:3, 2:14] = A(120, 120, 124); a[4, 3:13] = A(248, 248, 246); a[5, 11:13] = A(90, 200, 90); a[7] = A(150, 34, 24); a[11, 5:11] = A(240, 236, 230); T("printer_cooler", a)
    for i, c in enumerate(((120, 70, 190), (246, 206, 40), (226, 90, 130), (80, 110, 226), (206, 30, 44), (250, 186, 210), (250, 226, 160))):
        a = base((168, 164, 152), 6, 4120 + i); r = rng(4130 + i); a[::5] = A(130, 126, 116); a[:, 7] = A(136, 132, 122)
        for _ in range(9):
            y, x = int(r.integers(1, 15)), int(r.integers(1, 15)); a[y, x] = A(250, 230, 120) if i != 1 else A(230, 150, 30)
            for dy, dx in ((0, 1), (1, 0), (0, -1), (-1, 0)): a[y + dy, x + dx] = A(*c)
        T(f"petal_path_{i}", a)
    T("left_luggage", art(["................"] * 5 + ["......kkkk......", "......k..k......", "..bbbbbbbbbbbb..", "..bddbbbbbbddb..", "..bbbbbggbbbbb..", "..bbbbbggbbbbb..", "..bbbbbbbbbbbb..", "..bddbbbbbbddb..", "..bbbbbbbbbbbb..", "..kk........kk..", "................"], {"k": (40, 34, 30), "b": (120, 72, 44), "d": (84, 48, 30), "g": (214, 180, 90)}))
    a = base((44, 46, 54), 5, 4140)
    for y, x in ((2, 4), (6, 9), (10, 4), (13, 10)): a[y:y + 2, x:x + 2] = A(96, 98, 108); a[min(15, y + 2), x] = A(80, 82, 92)
    T("safe_fork", a)
    a = np.zeros((16, 16, 3)); a[:] = A(150, 24, 24)
    for cy in range(0, 16, 8):
        for cx in range(0, 16, 8):
            d = np.hypot((yy % 8) - 3.5, (xx % 8) - 3.5); m = (yy // 8 * 8 == cy) & (xx // 8 * 8 == cx); a[m & (d < 3.9)] = A(214, 44, 40); a[m & (np.hypot((yy % 8) - 2, (xx % 8) - 2) < 1.2)] = A(255, 190, 180)
    T("mono_balls", a)
    # 球池之海：四顆一排、錯開的塑膠球，有高光有陰影
    cols = [(214, 60, 56), (232, 190, 50), (56, 112, 210), (72, 172, 84), (226, 122, 48), (196, 84, 168)]; a = base((14, 12, 20), 3, 4031)
    for gy in range(3):
        for gx in range(3):
            c = np.array(cols[(gy * 5 + gx * 7 + gy * gx) % 6]); cy, cx = 2.6 + gy * 5.33, (2.6 + gx * 5.33 + (gy % 2) * 2.6) % 16
            for i in range(16):
                for j in range(16):
                    dx = min(abs(j - cx), 16 - abs(j - cx)); d = ((i - cy) ** 2 + dx ** 2) ** 0.5
                    if d < 2.9: a[i, j] = np.clip(c * (1.12 - 0.13 * d - 0.05 * (i - cy)), 0, 255)
            a[int(cy) - 1, int(cx - 1) % 16] = (250, 246, 246)
    T("ball_sea", a)
    b = np.zeros((16, 16, 4))
    for k, x0 in enumerate((3, 7, 11, 13)):
        for y in range(16): x = int(round(x0 + np.sin(y / 3.1 + k) * 1.6)); b[y, x % 16] = (*(A(70, 64, 92) + y * 3), 255); b[y, (x + 1) % 16] = (*(A(108, 100, 132) + y * 3), 255)
    T("smooth_cilia", b)
    a = base((150, 104, 50), 4, 4150); a[2:14, 2:14] = A(60, 38, 20); a[2:14:2, 2:14] = A(176, 128, 66); a[2:14, 3:14:3] = A(190, 142, 76); a[1, 1:15] = a[14, 1:15] = A(104, 70, 34); a[1:15, 1] = a[1:15, 14] = A(104, 70, 34); T("wicker_vent", a)
    a = base((238, 242, 248), 3, 4151)
    for x in (4, 10): a[4:6, x:x + 2] = A(232, 196, 40); a[4, x] = A(250, 230, 120)
    a[7:11, 7:9] = A(232, 104, 30); a[10, 7:9] = A(180, 66, 16); a[12, 5:11] = A(200, 206, 216); T("snowman_face", a)
    for nm, c in (("basement_black", (6, 7, 10)), ("basement_white", (246, 248, 250))):
        a = base((104, 96, 88), 5, 4152); a[3:13, 1:15] = A(210, 206, 196); a[4:12, 2:14] = A(*c); a[4:12, 7:9] = A(190, 186, 176); T(nm, a)
    a = base((112, 104, 96), 5, 4153); a[2:14, 2:14] = A(244, 242, 232); a[11, 3:13] = A(90, 90, 200); a[4:11, 3] = a[4, 3:13] = A(90, 90, 200); a[6, 8] = a[7:10, 8] = a[8, 7:10] = A(200, 40, 40); a[10, 7] = a[10, 9] = A(200, 40, 40); a[5, 11] = A(240, 190, 40); T("child_drawing", a)
    a = base((240, 176, 196), 3, 4154)
    for oy, ox in ((1, 1), (9, 9)):
        for y, x in ((1, 4), (2, 3), (2, 4), (2, 5), (3, 0), (3, 1), (3, 2), (3, 3), (4, 1), (4, 2), (4, 3), (5, 1), (5, 3)): a[oy + y, ox + x] = A(252, 246, 250)
        a[oy + 1, ox + 3] = a[oy + 3, ox + 0] = A(180, 110, 200)
    T("pony_wallpaper", a)
    a = base((226, 226, 220), 3, 4155); a[6] = A(170, 170, 166); a[2:5, 13] = a[8:12, 13] = A(130, 130, 134)
    for y, x, c in ((1, 2, (120, 150, 190)), (2, 7, (200, 160, 120)), (8, 3, (150, 180, 120)), (10, 8, (210, 170, 180))): a[y:y + 4, x:x + 4] = A(250, 250, 246); a[y + 1:y + 3, x + 1:x + 3] = A(*c)
    T("fridge_photos", a)
    T("teddy_bear", art(["................"] * 5 + ["....bb...bb.....", "....bbbbbbb.....", "....bkbbbkb.....", "....bbcccbb.....", ".....bckcb......", "...bbbbbbbbb....", "...bbcccccbb....", ".....ccccc......", "....bbbbbbb.....", "...bbb...bbb....", "................"], {"b": (150, 104, 62), "c": (214, 178, 130), "k": (30, 24, 20)}))
    b = np.zeros((16, 16, 4))
    for y in range(16):
        w = 1 + int(abs(np.sin(y / 2.6)) * 4); b[y, 8 - w:8 + w] = (*(A(92, 98, 46) * (1.1 if y % 5 else .75)), 255); b[y, 8] = (60, 62, 30, 255)
    T("kelp_paddle", b)
    T("ember_plant", art(["................", "................", ".......y........", "......yoy...y...", "...y..oro..yo...", "..yo..oro..oro..", "..oro.orroorr...", "...orrorrorr....", "..y.orrkrro..y..", "..oo.rkkkr..oo..", "...orrkkkrrro...", "....rrkkkrr.....", "......kkk.......", "......kk........", ".....kkkk.......", "................"], {"y": (255, 224, 110), "o": (250, 150, 40), "r": (214, 66, 24), "k": (56, 40, 30)}))
    a = np.zeros((16, 16, 3)); m = ((yy // 8) + (xx // 8)) % 2 == 0; a[m] = A(20, 0, 20); a[~m] = A(236, 0, 236); T("no_texture", a)
    a = base((34, 34, 38), 3, 4160); a[4:12] = A(10, 8, 8); text(a, "02:00", 1, 6, A(240, 40, 30)); T("shift_timer", a)
    a = base((176, 164, 140), 6, 4161); r = rng(4162)
    for y, x in ((2, 2), (4, 10), (8, 5), (11, 12), (13, 2)):
        for k in range(-2, 3): a[(y + (0 if abs(k) < 2 else 0)) % 16, (x + k) % 16] = A(240, 236, 226)
        a[(y - 1) % 16, [(x - 1) % 16, x % 16, (x + 1) % 16]] = A(60, 44, 40); a[(y + 1) % 16, [(x - 1) % 16, x % 16, (x + 1) % 16]] = A(150, 110, 100); a[y % 16, x % 16] = A(16, 12, 12); a[y % 16, (x + 1) % 16] = A(110, 40, 30)
    T("staring_wall", a)



def draw_b(T, base, rng):
    """445–500"""
    A = lambda *c: np.array(c, float)  # noqa: E731
    r = rng(5000)

    def rnd(a, pts, c):
        for y, x in pts: a[y % 16, x % 16] = A(*c)

    a = base((196, 184, 156), 6, 5001); a[0] = a[15] = A(140, 126, 100)
    for y in range(2, 14, 2):
        for x in range(1, 15):
            if r.random() < 0.62: a[y, x] = A(104, 88, 66)
    T("greek_tablet", a)
    a = base((150, 146, 138), 6, 5002); a[:, 7:9] = A(60, 56, 52); a[0] = a[15] = A(110, 106, 98); a[2:13, 2:6] = a[2:13, 10:14] = A(128, 124, 116); a[7:9, 5] = a[7:9, 10] = A(70, 60, 44); T("stone_door_twin", a)
    a = base((204, 190, 160), 5, 5003)
    for x, l in ((2, 9), (5, 5), (8, 13), (11, 7), (14, 10)): a[:l, x] = A(224, 176, 40); a[l, x] = A(250, 214, 90); a[max(0, l - 3):l, (x + 1) % 16] = A(196, 146, 30)
    a[0, :] = A(90, 70, 30); T("grease_crack", a)
    a = base((40, 34, 32), 3, 5004); a[1:15, 1:15] = A(24, 22, 22)
    for y in range(2, 14, 2):
        for x in range(2, 9):
            if r.random() < 0.7: a[y, x] = A(236, 226, 200)
    yx = np.hypot(yy - 7, xx - 11.5); a[yx < 3] = A(226, 170, 70); rnd(a, ((6, 11), (8, 12), (7, 13)), (190, 40, 30)); T("pizza_menu", a)
    b = np.zeros((16, 16, 4)); d = np.hypot(yy - 7.5, xx - 7.5); b[d < 7.6] = (188, 130, 66, 255); b[d < 6.2] = (232, 178, 74, 255); b[(d < 6) & ((yy * 5 + xx * 3) % 7 < 2)] = (206, 60, 36, 255); b[(d < 5) & ((yy * 3 + xx * 5) % 13 == 1)] = (62, 122, 44, 255); T("fresh_pizza", b)
    a = base((110, 90, 70), 5, 5006); a[1:, 2:14] = A(40, 86, 214)
    for x, l in ((3, 4), (6, 9), (9, 3), (12, 12)): a[l:, x] = A(28, 62, 176); a[l - 1, x] = A(120, 160, 250)
    a[8, 12] = A(220, 200, 90); T("blue_drip_door", a)
    a = base((92, 74, 58), 5, 5007); a[1:, 2:14] = A(128, 104, 82); a[3:7, 4:12] = A(226, 222, 210); a[4, 5:11] = A(190, 40, 34); a[5, 5:11:2] = A(190, 40, 34); a[9, 12] = A(200, 200, 204); T("occupied_door", a)
    a = base((120, 112, 104), 4, 5008); a[1:15, 1:15] = A(170, 190, 196); a[(yy + xx) % 9 == 3] = A(214, 228, 232); a[5:14, 5:9] = A(96, 104, 112); a[4:13, 8:11] = A(130, 142, 148); a[0] = a[15] = A(90, 84, 78); T("late_mirror", a)
    b = np.zeros((16, 16, 4))
    for y, x in ((2, 5), (5, 11), (7, 3), (9, 9), (12, 6), (13, 13)): b[y, x] = (255, 244, 150, 255); b[(y + 1) % 16, x] = (226, 190, 60, 200)
    T("firelight", b)
    T("bluebonnet", art(["................", ".......w........", "......bwb.......", "......bbb....w..", ".....bbbbb..bbb.", "......bbb...bbb.", "..w..bbdbb.bbbbb", ".bbb..bbb...bdb.", ".bbb..bdb...bbb.", "bbbbb..g.....g..", ".bdb...g.....g..", ".bbb.g.g..g.gg..", "..g..ggg.gg.g...", "..gg..gg..ggg...", "...ggggg.gg.g...", "....g.gggg.gg..."], {"w": (236, 236, 250), "b": (74, 84, 206), "d": (52, 56, 158), "g": (74, 134, 52)}))
    a = base((200, 188, 168), 4, 5011); a[2:14, 1:15] = A(96, 66, 40); a[3:13, 2:14] = A(200, 214, 226); a[9:13, 2:14] = A(130, 164, 96); a[6:11, 5:7] = A(214, 120, 96); a[6:11, 9:11] = A(90, 120, 186); a[5, 5:7] = a[5, 9:11] = A(236, 200, 170); T("memory_frame", a)
    a = base((222, 214, 196), 4, 5012); a[4:12] = A(250, 246, 232); a[6, 2:14] = A(90, 80, 110)
    for x in (2, 4, 5, 7, 9, 10, 12): a[8, x] = a[9, x] = A(90, 80, 110)
    T("time_to_go", a)
    a = base((255, 190, 104), 8, 5013); d = np.hypot(yy - 7.5, xx - 7.5); a[d < 5] = A(255, 226, 170); a[d < 2.5] = A(255, 248, 226); T("sodium_lamp", a)
    a = base((62, 92, 70), 6, 5014); a[1, 1:15] = a[14, 1:15] = A(170, 172, 160); rnd(a, [(y, x) for y in (4, 7, 10) for x in range(2, 14) if r.random() < 0.55], (172, 176, 164))
    for _ in range(46): a[r.integers(0, 16), r.integers(0, 16)] = A(134 + r.integers(-20, 20), 72, 34)
    T("rusted_sign", a)
    a = base((104, 72, 42), 6, 5015); a[1:15, 1:15] = A(186, 154, 108); a[2:9, 2:14] = A(60, 96, 66); a[3, 3:13] = a[5, 4:12] = a[7, 3:13:2] = A(244, 244, 236); a[10:14, 2:7] = A(236, 232, 210); a[10:14, 9:14] = A(250, 250, 250); a[11:13, 10:13] = A(70, 70, 80); T("park_board", a)
    a = base((250, 250, 250), 2, 5016); a[2:14, 2:14] = A(214, 216, 218); a[3:13, 3:13] = A(236, 238, 238); a[9:13, 3:13] = A(222, 226, 222); a[6:9, 8:11] = A(226, 228, 230); T("faded_photo", a)
    T("paint_bucket", art(["................"] * 5 + [".....kkkkkk.....", "....k......k....", "...ssssssssss...", "...swwwwwwwws...", "...swwwwwwwws...", "...ssswwsssss...", "...ssswssssss...", "...ssswssssss...", "...ssssssssss...", "....ssssssss....", "...............w"], {"k": (110, 112, 116), "s": (176, 180, 184), "w": (250, 250, 250)}))
    a = base((52, 34, 26), 4, 5018); a[1:15, 1:15] = A(8, 12, 30); a[10:15, 1:15] = A(12, 20, 16); a[9, 6:15] = A(12, 20, 16); a[8, 10:14] = A(12, 20, 16); a[7, 12] = A(230, 240, 255); a[3, 4] = a[5, 9] = A(180, 190, 220); a[1:15, 7] = A(52, 34, 26); a[7, 1:15] = np.where(xx[7, 1:15, None] == 12, A(230, 240, 255), A(52, 34, 26)); T("fake_night_window", a)
    a = base((46, 32, 28), 4, 5019); a[2:14, 2:14] = A(110, 96, 78); a[6:14, 6:11] = A(214, 208, 196); a[3:6, 7:10] = A(60, 50, 44); a[4, 8] = A(196, 176, 156); a[3:9, 11] = a[3:9, 5] = A(180, 172, 160); a[2:6, 13] = A(24, 20, 20); T("bride_photo", a)
    a = base((60, 44, 34), 4, 5020); a[1:15, 1:15] = A(180, 140, 60); a[2:14, 2:14] = A(56, 40, 66)
    for i in range(12): a[2 + (i * 7) % 12, 2 + (i * 5) % 12] = A(190, 60, 40); a[2 + (i * 3) % 12, 2 + i] = A(226, 170, 80)
    a[6:10, 6:10] = A(16, 10, 20); a[7, 7] = a[7, 9] = A(250, 230, 120); T("cursed_painting", a)
    coat, face = (52, 52, 58), (104, 102, 104)
    T("ferryman_hi", art(["................", "................", "......cccc...p..", ".....cccccc..p..", ".....ckkkkc..p..", ".....ckfffc..p..", ".....ckfkfc..p..", "....cckfffcc.p..", "...ccccffccccp..", "...cccccccccfp..", "..ccccccccccfp..", "..cccccccccc.p..", "..ccdcccccdc.p..", "..ccdcccccdc.p..", "..ccdcccccdc.p..", "...cdcccccdc.p.."], {"c": coat, "k": (12, 12, 14), "f": face, "d": (36, 36, 42), "p": (110, 84, 56)}))
    T("ferryman_lo", art(["....dcccccdc.p..", "....dccccccd.p..", "....cccdcccc.p..", "...ccccdcccc.p..", "...ccccdccccc...", "...cccddccccc...", "...cccdcccccc...", "...cccdcccdcc...", "..ccccdcccdcc...", "..cccddcccdcc...", "..cccdccccdccc..", "..cccdcccddccc..", "..ccddcccdcccc..", ".cccdccccdcccc..", ".cccdccccdccccc.", ".ccccccccccccc.."], {"c": coat, "d": (36, 36, 42), "p": (110, 84, 56)}))
    b = np.zeros((16, 16, 4)); d = np.hypot(yy - 7.5, xx - 7.5); b[d < 5.5] = (250, 130, 40, 120); b[d < 3.8] = (255, 170, 70, 210); b[d < 2.2] = (255, 236, 180, 255); T("ghost_light", b)
    a = base((70, 78, 82), 4, 5024)
    for y in (1, 6, 11): a[y:y + 4, 1:15] = A(40, 44, 48); a[y + 1, 2:7] = A(226, 170, 60); a[y + 2, 9] = A(220, 60, 50); a[y + 2, 11] = A(80, 220, 110); a[y + 1:y + 3, 13] = A(150, 156, 160)
    T("radio_rack", a)
    a = base((64, 70, 74), 4, 5025); d = np.hypot(yy - 7.5, xx - 7.5); a[d < 6.8] = A(8, 30, 14); a[(abs(d - 5.5) < .5) | (abs(d - 2.8) < .5)] = A(40, 130, 60); m = (d < 6.5) & (abs((yy - 7.5) + (xx - 7.5)) < 1) & (xx > 7); a[m] = A(150, 255, 160); a[4, 5] = a[9, 11] = A(190, 255, 190); T("radar_screen", a)
    a = base((142, 152, 156), 4, 5026); d = np.hypot(yy - 7.5, xx - 7.5); a[d < 7] = A(84, 92, 98); a[d < 5.6] = A(150, 204, 230); a[(d < 5.6) & (yy > 8)] = A(46, 108, 146); a[(d < 5.6) & (yy == 10) & (xx % 3 == 0)] = A(120, 176, 200); T("sea_window", a)
