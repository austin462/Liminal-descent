#!/usr/bin/env python3
"""任務書「實體檔案」用的拍立得小照片：把實體模型離線畫出來，放進白框。沒有變的不重畫。"""
import hashlib
import json
import os
import sys
from concurrent.futures import ProcessPoolExecutor

from PIL import Image, ImageDraw, ImageEnhance

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import entity_sheet as es  # noqa: E402

OUT = os.path.join(es.RES, "assets", "backrooms", "textures", "gui", "photo")
SEEN = os.path.join(os.path.dirname(os.path.abspath(__file__)), "entity_photos.json")


def key(n):
    e = es.ENT[n]
    tex = open(os.path.join(es.RES, f"assets/backrooms/textures/entity/e_{n}.png"), "rb").read()
    return hashlib.sha1(tex + json.dumps(es.MOD[e["arch"]], sort_keys=True).encode()).hexdigest()[:12]


def one(n):
    im = es.draw(n, 220, 260).crop((0, 6, 220, 236))                      # 去掉下面的名字
    im = ImageEnhance.Contrast(im).enhance(1.15).resize((52, 48), Image.LANCZOS)
    px = im.load()
    for y in range(48):                                                   # 四角暗一點，像底片
        for x in range(52):
            f = 1 - 0.55 * min(1, ((x - 26) ** 2 / 676 + (y - 24) ** 2 / 576) * 0.6)
            px[x, y] = tuple(int(c * f) for c in px[x, y])
    card = Image.new("RGBA", (64, 64), (0, 0, 0, 0))
    d = ImageDraw.Draw(card)
    d.rectangle((3, 1, 60, 62), fill=(236, 230, 212, 255), outline=(150, 140, 116, 255))
    card.paste(im, (6, 4))
    card.save(os.path.join(OUT, f"e_{n}.png"))


def main():
    os.makedirs(OUT, exist_ok=True)
    old = json.load(open(SEEN)) if os.path.exists(SEEN) else {}
    new = {str(n): key(n) for n in sorted(es.ENT)}
    todo = [int(n) for n, k in new.items() if old.get(n) != k or not os.path.exists(os.path.join(OUT, f"e_{n}.png"))]
    if todo:
        with ProcessPoolExecutor() as ex:
            list(ex.map(one, todo))
    json.dump(new, open(SEEN, "w"), indent=0)
    print("entity photos:", len(new), "redrawn:", len(todo))


if __name__ == "__main__":
    main()
