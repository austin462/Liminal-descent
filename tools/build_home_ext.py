"""「家」的擴建：東邊一大片平地、北邊一片小樹林。舊的房子和院子（home.nbt）完全不動。
SKILL=<minecraft-architect>/scripts python3 tools/build_home_ext.py → structure/home_ext.nbt。
座標和 build_home.py 一樣；(0,0,0) 對應室內 (-21, LOW, -45)。舊牆會被這一塊蓋掉，所以舊存檔也能直接接上去。"""
import os, sys, math
sys.argv = sys.argv[:1]
import build_home as B
from build_home import H, noise, tree, conifer, tidy, connect_all, fix_stairs, lamp_hook, Pen
import nbtlib as N
R, TOP, LOW = B.R, B.TOP, B.LOW
EAST, NORTH = 53, -45                                    # 新的東牆、北牆
new = lambda x, z: x > R or z < -R
b, shell = {}, {}
for x in range(-R - 1, EAST + 1):
    for z in range(NORTH, R + 2):
        if not new(x, z): continue
        shell[x, LOW, z] = 'home_wallpaper'
        shell[x, TOP, z] = 'home_cloud' if noise(x / 1.7, z / 1.7, 4, 4, 81) > .66 else 'home_sky'
        if x in (-R - 1, EAST) or z in (NORTH, R + 1):
            u = 400 - x if z == R + 1 else 200 + z if x == EAST else x if z == NORTH else 600 - z
            for y in range(LOW + 1, TOP): shell[x, y, z] = 'home_wallpaper' if y < 1 else B.mural(u, y)
            continue
        for y in range(LOW + 1, 0): b[x, y, z] = 'dirt'
        b[x, 0, z] = 'grass_block[snowy=false]'
# 通往平地的小路和兩盞燈
for x in range(R + 1, 27):
    for z in range(13, 18):
        if abs(z - 15) < 1.6 + (noise(x, z, 3, 3, 9) - .5) * 1.5 - max(0, x - 23) * .5:
            b[x, 0, z] = ('packed_mud', 'gravel', 'dirt_path', 'coarse_dirt')[int(noise(x, z, 3, 3, 21) * 3.99)]
lamp_hook(Pen(b, (23, 1, 11), 0)); lamp_hook(Pen(b, (23, 1, 19), 0))
# 北邊的小樹林（x <= 18；再往東全部是平地）
for x, z, h, s in ((-13, -29, 10, 3), (-2, -38, 12, 9), (9, -30, 9, 14), (17, -40, 8, 21)): tree(b, x, 1, z, h=h, seed=s, spread=4)
for x, z, h, s, r in ((-17, -39, 12, 4, 3), (-8, -41, 9, 6, 2), (4, -26, 8, 11, 2), (13, -36, 11, 13, 3), (-4, -28, 7, 17, 2)): conifer(b, x, 1, z, h=h, seed=s, R=r)
FLW = ('oxeye_daisy', 'cornflower', 'allium', 'poppy', 'azure_bluet')
for x in range(-R, 21):
    for z in range(NORTH + 1, -R - 1):
        if (x, 1, z) in b or not b.get((x, 0, z), '').startswith('grass'): continue
        n, v = noise(x, z, 5, 5, 31), H(x, z, 32)
        if n > .7 and v < .5: b[x, 1, z] = FLW[int(noise(x, z, 9, 9, 5) * 4.99)]
        elif n > .45 and v < .5: b[x, 1, z] = 'short_grass' if v < .4 else 'fern'
for k, v in list(b.items()):
    x, y, z = k
    if v in (None, 'air') or k in shell or not new(x, z) or not (-R <= x < EAST and NORTH < z <= R): del b[k]; continue
    n = v.split('[')[0]
    if n in B.SWAP: b[k] = B.SWAP[n] + v[len(n):]
fix_stairs(b); connect_all(b); tidy(b)
# 舊的東牆、北牆：地面以上全部打掉
for y in range(1, TOP):
    for z in range(-R - 1, R + 1): b.setdefault((R + 1, y, z), 'air')
    for x in range(-R, R + 2): b.setdefault((x, y, -R - 1), 'air')
allb = {**{k: 'minecraft:' + v for k, v in b.items()}, **{k: 'backrooms:' + v for k, v in shell.items()}}
pal, idx, blocks = [], {}, []
for (x, y, z), v in sorted(allb.items(), key=lambda t: (t[0][1], t[0][2], t[0][0])):
    if v not in idx:
        n, _, p = v.rstrip(']').partition('[')
        e = {'Name': N.String(n)}
        if p: e['Properties'] = N.Compound({a: N.String(c) for a, c in (q.split('=') for q in p.split(','))})
        idx[v] = len(pal); pal.append(N.Compound(e))
    blocks.append(N.Compound({'pos': N.List[N.Int]([x + R + 1, y - LOW, z - NORTH]), 'state': N.Int(idx[v])}))
N.File({'DataVersion': N.Int(3955), 'size': N.List[N.Int]([EAST + R + 2, TOP - LOW + 1, R + 2 - NORTH]), 'palette': N.List[N.Compound](pal),
        'blocks': N.List[N.Compound](blocks), 'entities': N.List[N.Compound]([])}, gzipped=True).save(
    os.path.join(os.path.dirname(os.path.abspath(__file__)), '../mod/src/main/resources/data/backrooms/structure/home_ext.nbt'))
print('home_ext', len(blocks), 'blocks,', sorted({v.split('[')[0] for v in allb.values()}))
