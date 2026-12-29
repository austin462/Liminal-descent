"""Level 501–999 的方塊。格式同 blocks_300.py；材質設定 None = 在 textures_500.py 裡單獨畫。"""
P = lambda *c, k=6: ("plain", c, k)  # noqa: E731
Q = lambda n, *c: ("pat", n, *c)  # noqa: E731
BLOCKS_500 = [
    # 502 靈魂伺服器
    ("hot_server", "cube", 6, "Overheating Server", "過熱的伺服器", "过热的服务器", None), ("obelisk_black", "cube", 0, "Matte Black Obelisk", "啞光黑的方尖碑", "哑光黑的方尖碑", P(10, 10, 12, k=2)),
    ("wired_victim", "cross", 0, "Someone Wired to the Servers", "被接上伺服器的人", "被接上服务器的人", None), ("intel_lo", "cross", 0, "\"Information Here!\"", "「情報」機器人", "“情报”机器人", None), ("intel_hi", "cross", 3, "\"Information Here!\"", "「情報」機器人", "“情报”机器人", None),
    # 505 憎惡機器
    ("engine_yellow", "cube", 0, "Yellow Engine Block", "黃色引擎", "黄色引擎", Q("gloss", (196, 142, 30), (232, 184, 74))), ("lens_panel", "cube", 2, "Panel with a Lens in It", "藏著鏡頭的面板", "藏着镜头的面板", None), ("valve_panel", "cube", 2, "Valves and Dials", "閥門與儀表", "阀门与仪表", None),
    ("hate_core", "cube", 0, "The Thing That Hates", "它恨著的核心", "它恨着的核心", P(6, 4, 8, k=3)), ("rad_canister", "cube", 12, "Canister of Something Radioactive", "裝著輻射物的容器", "装着辐射物的容器", Q("core", (40, 110, 70), (170, 255, 170))), ("core_pipe", "cube", 0, "Green Coolant Pipe", "綠色冷卻管", "绿色冷却管", Q("stripes", (62, 118, 84), (28, 58, 42))),
    ("machine_ramp", "cube", 7, "Ramp Beneath the Core", "核心正下方的坡道", "核心正下方的坡道", Q("chev", (60, 60, 62), (214, 170, 40))),
    # 508 玉米
    ("corn_lo", "cross", 0, "Corn Stalk", "玉米稈", "玉米秆", None), ("corn_mid", "cross", 0, "Corn Stalk", "玉米稈", "玉米秆", None), ("corn_top", "cross", 0, "Corn Tassel", "玉米穗", "玉米穗", None), ("corn_ground", "cube", 0, "Trampled Husks", "踩爛的枯稈地", "踩烂的枯秆地", Q("speck", (112, 84, 56), (176, 148, 98))),
    # 510 摩斯碼
    ("tunnel_grey", "cube", 0, "Grey Tunnel Wall", "灰色隧道牆", "灰色隧道墙", P(112, 112, 114, k=7)), ("morse_wall", "cube", 0, "Scratched: ... --- ...", "刻著 ... --- ... 的牆", "刻着 ... --- ... 的墙", None), ("grey_sparrow", "cross", 0, "Grey Sparrow", "灰麻雀", "灰麻雀", None),
    # 511 醫院
    *[(f"ward_{k}", "cube", 0, "Hospital Wall with a Coloured Band", "有色帶的醫院牆", "有色带的医院墙", None) for k in ("red", "blue", "yellow", "green")], ("hospital_floor", "cube", 0, "Polished Hospital Floor", "打過蠟的醫院地板", "打过蜡的医院地板", P(206, 200, 184, k=3)),
    ("op_table", "low", 0, "Operating Table", "手術台", "手术台", P(66, 82, 92, k=5)), ("med_monitor", "cube", 6, "Bedside Monitor", "生命監測儀", "生命监测仪", None),
    # 512 未命名
    ("kitchen_tile", "cube", 0, "Cream Kitchen Tile", "奶油色廚房磚", "奶油色厨房砖", Q("grid8", (232, 220, 160), (196, 180, 116))), *[(f"type_label_{k}", "cube", 5, t, z, z, None) for k, t, z in ((0, "STRUCTURE_TYPE=HOUSE", "結構_類型=房屋"), (1, "STRUCTURE_TYPE=ROAD", "結構_類型=公路"), (2, "ENTITY_TYPE=9", "實體_類型=9"))],
    # 515 土星五號
    ("rocket_white", "cube", 0, "Rocket Skin", "火箭外殼", "火箭外壳", Q("grid8", (236, 236, 232), (212, 212, 210))), ("gantry_red", "cube", 0, "Red Gantry", "紅色發射塔架", "红色发射塔架", None), ("vab_panel", "cube", 0, "Assembly Building Panel", "組裝大樓的牆板", "组装大楼的墙板", Q("slats", (206, 208, 208), (184, 186, 188))),
    # 520 倉庫
    ("roller_door", "cube", 0, "Rolling Dock Door", "碼頭捲門", "码头卷帘门", Q("slats", (150, 152, 152), (104, 106, 108))), *[(f"container_{k}", "cube", 0, "Shipping Container", "貨櫃", "集装箱", Q("stripes", c, d)) for k, c, d in (("blue", (44, 92, 160), (28, 62, 118)), ("green", (66, 128, 96), (42, 90, 66)), ("yellow", (196, 162, 68), (146, 116, 42)), ("red", (150, 58, 48), (104, 36, 30)))],
    ("pallet_boxes", "cube", 0, "Boxes on a Pallet", "棧板上的箱子", "栈板上的箱子", None), ("bay_sign", "cube", 8, "Shelvers' Union Notice", "貨架工聯合會告示", "货架工联合会告示", None),
    # 522 機器人總部
    ("tech_junk", "cube", 2, "Technological Junk", "科技垃圾", "科技垃圾", None), ("cable_mass", "cube", 0, "Mass of Cables", "一整團電纜", "一整团电缆", None),
    # 532 深淵
    ("abyss_plaster", "cube", 0, "Weathered Courtyard Wall", "風化的庭院牆", "风化的庭院墙", Q("blot", (206, 200, 186), (150, 142, 128))), ("ash_jar", "cube", 0, "Giant Jar of Ash and Bone", "裝著骨灰的巨罐", "装着骨灰的巨罐", Q("slats", (128, 118, 102), (98, 90, 78))),
    *[(f"abyss_{k}", "cube", 5, f"Carved: {t}", z, z2, None) for k, t, z, z2 in (("skull", "a Skull", "石刻：骷髏頭", "石刻：骷髅头"), ("star", "a Star", "石刻：星星", "石刻：星星"), ("book", "a Book", "石刻：書", "石刻：书"), ("brain", "a Crossed-Out Brain", "石刻：被劃掉的大腦", "石刻：被划掉的大脑"), ("cross", "a Cross", "石刻：十字", "石刻：十字"), ("spark", "a Bright Spark", "石刻：明亮的火花", "石刻：明亮的火花"))],
    # 540 動物園
    ("zoo_sand", "cube", 0, "Zoo Path", "動物園的沙徑", "动物园的沙径", Q("speck", (206, 178, 138), (184, 154, 116))), ("exhibit_label", "cube", 5, "Exhibit Label", "展區說明牌", "展区说明牌", None), ("uv_lamp", "cube", 9, "Ultraviolet Lamp", "紫外燈", "紫外灯", P(150, 90, 255, k=8)), ("zoo_rock", "cube", 0, "Painted Fake Rock", "塗漆的假岩壁", "涂漆的假岩壁", Q("blot", (176, 124, 76), (138, 92, 54))), ("gift_shirt", "cross", 0, "Souvenir Shirt", "紀念衫", "纪念衫", None),
    # 544 輝光
    ("luminary", "cube", 15, "Luminary", "天上的發光體", "天上的发光体", Q("core", (255, 196, 84), (255, 250, 214))), ("opal_rock", "cube", 6, "Opal-Veined Rock", "蛋白石脈的巨岩", "蛋白石脉的巨岩", None), ("rust_hatch", "cube", 0, "Padlocked Steel Hatch", "掛著鎖的鋼活板門", "挂着锁的钢活板门", None), ("totem_wood", "cube", 0, "Ebony Totem", "烏木圖騰", "乌木图腾", None),
    # 550 失傳媒體
    ("film_dark", "cube", 0, "Overexposed Dark", "底片的黑", "底片的黑", P(46, 46, 46, k=16)), ("film_mid", "cube", 0, "Film Grain Grey", "底片的灰", "底片的灰", P(128, 128, 128, k=18)), ("film_light", "cube", 0, "Overexposed Light", "底片的白", "底片的白", P(214, 214, 214, k=16)), ("film_window", "cube", 0, "Building Window on Film", "影片裡的窗", "影片里的窗", None), ("film_tree", "cube", 0, "Leaves on Film", "影片裡的樹葉", "影片里的树叶", Q("leafy", (70, 70, 70), (112, 112, 112))),
    ("film_person", "cross", 0, "A Figure in the Video", "影片裡的人", "影片里的人", None), ("media_missing", "cube", 10, "THIS VIDEO IS NO LONGER AVAILABLE", "此影片已無法觀看", "此视频已无法观看", None), ("film_manhole", "wade", 0, "The Manhole in the Video", "影片裡的窨井口", "影片里的窨井口", P(12, 12, 12, k=6)),
    # 554 鐘鑀金械
    ("blood_steel", "cube", 0, "Steel That Wants Blood", "嗜血的鋼板", "嗜血的钢板", Q("smear", (62, 54, 52), (112, 22, 18))), ("saw_blade", "cross", 0, "Saw Blade", "鋸片", "锯片", None), ("spike_floor", "cross", 0, "Spikes", "尖刺", "尖刺", None),
    # 555 失落之城
    ("dead_star", "cube", 13, "Fallen Star", "墜落的星星", "坠落的星星", Q("core", (150, 170, 255), (255, 255, 255))), ("dead_earth", "cube", 0, "Earth Without Stars", "沒有星星的大地", "没有星星的大地", P(26, 26, 32, k=6)), ("snake_scale", "cube", 0, "Scales of Ixtal", "Ixtal 的鱗", "Ixtal 的鳞", None), ("dead_star_dust", "cross", 7, "Star Splinter", "星星的碎片", "星星的碎片", None),
    # 557 雪景球
    ("globe_glass", "cube", 7, "Inside of the Globe", "雪景球的內壁", "雪景球的内壁", Q("gloss", (226, 234, 240), (255, 255, 255))),
    # 559 愚者之天堂
    ("dutch_brick", "cube", 0, "Old Village Brick", "老村莊的磚", "老村庄的砖", Q("grid4", (74, 92, 118), (52, 66, 90))), ("stone_wood", "cube", 0, "Petrifying Wood", "正在石化的木頭", "正在石化的木头", Q("bark", (74, 82, 96), (50, 56, 70))), ("prisoner_window", "cube", 5, "Someone Is Behind the Glass", "窗後有人", "窗后有人", None), ("hate_puddle", "flat", 0, "Puddle Full of Hatred", "滿是恨意的積水", "满是恨意的积水", None), ("spa_tile", "cube", 0, "Healing Centre Tile", "療養中心的磁磚", "疗养中心的瓷砖", Q("grid4", (54, 150, 196), (30, 100, 146))),
    # 566 工廠、571 急診
    ("organ_vat", "cube", 9, "Vat with Something Growing", "養著東西的培養槽", "养着东西的培养槽", None), ("old_machine", "cube", 0, "Dead Dense Machinery", "停擺的精密機器", "停摆的精密机器", None), ("water_cooler", "cross", 5, "Dispenser of Pale Blue Water", "淡藍色的飲水器", "淡蓝色的饮水器", None), ("mold_cloud", "wade", 0, "Burning Mould Cloud", "會灼傷人的黴雲", "会灼伤人的霉云", P(92, 108, 58, k=16)),
    # 580 沒有機械神、586 迷失數據
    ("mist_grass", "cube", 0, "Wet Island Grass", "濕冷的島草", "湿冷的岛草", Q("speck", (96, 128, 84), (74, 106, 70))), ("ram_face", "cube", 0, "The Lambram Is Looking at You", "朗勃羊在看你", "朗勃羊在看你", None), ("pdf_page", "cube", 9, "A Page Out of a PDF", "PDF 的一頁", "PDF 的一页", None), ("data_bit", "cube", 11, "A Solid Bit", "實體的位元", "实体的位元", Q("led", (30, 110, 60), (140, 255, 170))), ("lost_photo", "cube", 7, "Corrupted Photograph", "損毀的照片", "损毁的照片", None),
    # 587 樹屋
    ("board_lilac", "cube", 0, "Lilac Boards", "淡紫色木板", "淡紫色木板", Q("stripes", (156, 134, 176), (116, 98, 136))), ("board_sky", "cube", 0, "Pale Blue Boards", "淡藍色木板", "淡蓝色木板", Q("stripes", (128, 168, 198), (92, 128, 158))), ("board_butter", "cube", 0, "Butter-Yellow Boards", "奶油黃木板", "奶油黄木板", Q("stripes", (214, 200, 142), (168, 154, 102))), ("blanket_fort", "cube", 3, "Patchwork Quilt", "拼布被", "拼布被", None), ("treasure_shelf", "cube", 0, "Pine Cones, Odd Stones, Good Sticks", "松果、怪石頭、好樹枝", "松果、怪石头、好树枝", None),
    # 588 沉迷
    ("dusk_pink", "cube", 0, "Seamless Pink", "沒有瑕疵的粉色", "没有瑕疵的粉色", P(238, 158, 168, k=1)), ("dusk_orange", "cube", 0, "Seamless Orange", "沒有瑕疵的橘", "没有瑕疵的橘", P(244, 176, 132, k=1)), ("dusk_lilac", "cube", 0, "Seamless Lilac", "沒有瑕疵的紫", "没有瑕疵的紫", P(182, 144, 210, k=1)), ("dusk_plant", "cross", 0, "Little Plant, Part of the Ground", "跟地面一體的小植物", "跟地面一体的小植物", None), ("dusk_leaves", "cube", 0, "Lone Tree Leaves", "孤樹的葉", "孤树的叶", Q("leafy", (190, 90, 150), (226, 130, 176))), ("blue_silk", "wade", 3, "Blue Silk Curtain", "格格不入的藍絲簾", "格格不入的蓝丝帘", P(60, 110, 220, k=6)), ("dusk_mosaic", "cube", 0, "Pool Mosaic", "泳池的仿瓷磚", "泳池的仿瓷砖", Q("grid4", (96, 190, 182), (68, 152, 150))), ("cloud_pillow", "cube", 3, "Pillow of Cloud", "像雲一樣的枕頭", "像云一样的枕头", P(240, 206, 232, k=3)),
    # 595 大壩
    ("dam_concrete", "cube", 0, "Cracked Dam Concrete", "龜裂的壩體", "龟裂的坝体", Q("cracks", (138, 136, 128), (92, 90, 84))), ("dam_glow", "cube", 14, "Lit Dam Arch", "亮著燈的壩拱", "亮着灯的坝拱", P(248, 222, 146, k=5)), ("super_bag", "flat", 0, "Backrooms Supercenter Bag", "後室超商的塑膠袋", "后室超商的塑料袋", None), ("shopping_cart", "cross", 0, "Shopping Cart", "購物車", "购物车", None), ("blue_channel", "wade", 9, "The Blue Channel", "藍色通道", "蓝色通道", P(58, 176, 255, k=2)), ("fake_stump", "cube", 0, "Plastic Under the Bark", "樹皮底下是塑膠", "树皮底下是塑料", Q("bark", (62, 48, 38), (92, 74, 58))),
    # 598 玻璃洞
    ("cave_glass", "cube", 3, "Fragile Cave Glass", "脆弱的洞窟玻璃", "脆弱的洞窟玻璃", Q("gloss", (196, 214, 224), (246, 252, 255))), ("glass_spike", "cross", 3, "Glass Spike", "玻璃地刺", "玻璃地刺", None), ("false_light", "cube", 15, "Light That Moves When You Blink", "一眨眼就換位置的光", "一眨眼就换位置的光", P(255, 255, 250, k=2)),
    # 599 群星
    ("star_red", "cube", 14, "Red Dwarf", "紅矮星", "红矮星", Q("blot", (236, 92, 40), (255, 170, 80))), ("star_blue", "cube", 15, "Nadir", "Nadir", "Nadir", Q("blot", (96, 150, 255), (220, 236, 255))), ("star_gold", "cube", 15, "Main Sequence Star", "主序星", "主序星", Q("blot", (255, 206, 96), (255, 244, 200))), ("asteroid", "cube", 0, "Asteroid", "小行星", "小行星", Q("blot", (84, 80, 78), (54, 50, 50))),
    # 600 場景 -01.1
    ("noneuclid_sign", "cube", 5, "NON-EUCLIDEAN ROOM AHEAD", "前方房間：非歐幾里得", "前方房间：非欧几里得", None), ("driverless_car", "cube", 0, "Driverless Car", "沒有人開的車", "没有人开的车", Q("gloss", (170, 178, 186), (226, 230, 234))),
]
