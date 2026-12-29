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
