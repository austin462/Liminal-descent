"""Level 401–999 的方塊。格式同 blocks_300.py；材質設定 None = 在 textures_400.py 裡單獨畫。"""
P = lambda *c, k=6: ("plain", c, k)  # noqa: E731
Q = lambda n, *c: ("pat", n, *c)  # noqa: E731
BLOCKS_400 = [
    # ---- 906 天鵝座檔案館 ----
    ("velvet_blue", "cube", 0, "Blue Velvet Carpet", "藍絲絨地毯", "蓝丝绒地毯", P(28, 44, 104, k=5)),
    ("velvet_gold", "cube", 0, "Gold-Trimmed Velvet", "金邊藍絲絨地毯", "金边蓝丝绒地毯", None),
    ("carved_oak", "cube", 0, "Carved Dark Oak", "雕花深色木", "雕花深色木", None),
    ("oak_panel", "cube", 0, "Dark Oak Panelling", "深色護牆板", "深色护墙板", None), ("oak_column", "cube", 0, "Fluted Dark Oak", "深色木柱", "深色木柱", None),
    *[(f"archive_shelf_{i}", "cube", 0, "Archive Shelf", "檔案館的書架", "档案馆的书架", None) for i in range(3)],
    ("reading_shelf", "cube", 0, "Shelf Marked \"Reading List\"", "標著「閱讀清單」的書架", "标着“阅读清单”的书架", None),
    ("swan_glass", "cube", 14, "Swan Stained Glass", "天鵝彩繪玻璃", "天鹅彩绘玻璃", None),
    *[(f"ceiling_art_{i}", "cube", 9, "Painted Ceiling", "天花板的風景畫", "天花板的风景画", None) for i in range(3)],
    *[(f"portrait_{i}", "cube", 4, "Portrait of Blanche, signed E. Isle", "Blanche 的肖像，署名 E. Isle", "Blanche 的肖像，署名 E. Isle", None) for i in range(8)],   # 兩格寬、四格高，由下往上
    ("captain_plush_lo", "cross", 0, "Life-Size Captain Plush", "等身大的隊長玩偶", "等身大的队长玩偶", None),
    ("captain_plush_hi", "cross", 0, "Life-Size Captain Plush", "等身大的隊長玩偶", "等身大的队长玩偶", None),
    ("columbina_mask", "cross", 0, "Columbina Mask", "哥倫比納面具", "哥伦比纳面具", None),
    ("tea_set", "cross", 0, "Porcelain Tea Set", "瓷製茶具", "瓷制茶具", None),
    ("book_pile", "cross", 0, "Books That Were Not Here Before", "剛才還不在這裡的書", "刚才还不在这里的书", None),
    ("sheet_folder", "cross", 0, "Folder of Sheet Music", "一夾樂譜", "一夹乐谱", None),
    ("archive_exit", "wade", 14, "The Door Blanche Opens", "Blanche 為你開的門", "Blanche 为你开的门", P(236, 240, 255, k=2)),
]
