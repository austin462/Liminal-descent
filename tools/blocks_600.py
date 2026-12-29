"""Level 601–700 的方塊。格式同 blocks_500.py。"""
P = lambda *c, k=6: ("plain", c, k)  # noqa: E731
Q = lambda n, *c: ("pat", n, *c)  # noqa: E731
BLOCKS_600 = [
    # 601 終點
    ("empty_shelf", "cube", 0, "Empty Bookshelf", "空書架", "空书架", None), ("steel_letter", "cube", 4, "Steel Letter", "金屬字", "金属字", Q("gloss", (150, 152, 156), (226, 228, 232))), ("library_counter", "cube", 0, "Library Counter", "圖書館櫃檯", "图书馆柜台", Q("stripes", (206, 160, 98), (182, 136, 78))),
    # 602 夷原
    ("salt_flat", "cube", 0, "Salt Flat", "鹽灘", "盐滩", Q("cracks", (236, 238, 240), (206, 212, 220))),
    # 605 休歇站
    ("truckstop_sign", "cube", 13, "Truck Stop Sign", "休歇站招牌", "休歇站招牌", None), ("cb_counter", "cube", 9, "C.B. Supplies", "C.B. 用品櫃", "C.B. 用品柜", None),
    # 607 限制通行
    ("bunker_rock", "cube", 0, "Blasted Rock Face", "炸開的岩壁", "炸开的岩壁", Q("blot", (120, 116, 104), (92, 92, 78))), ("sniper_glint", "cube", 7, "Something Glints", "有東西反光了一下", "有东西反光了一下", Q("core", (70, 74, 70), (255, 255, 240))),
    # 608 鐵路博物館
    ("loco_green", "cube", 0, "Locomotive (Green)", "機車頭（綠）", "机车头（绿）", Q("gloss", (30, 74, 48), (62, 116, 80))), ("loco_black", "cube", 0, "Locomotive (Black)", "機車頭（黑）", "机车头（黑）", Q("gloss", (24, 24, 28), (92, 94, 102))), ("loco_gold", "cube", 0, "Locomotive (Improved Engine Green)", "機車頭（金）", "机车头（金）", Q("gloss", (172, 112, 32), (226, 172, 82))),
    ("loco_nose", "cube", 0, "Yellow Warning End", "黃色車頭", "黄色车头", None), ("loco_wheel", "cube", 0, "Driving Wheel", "動輪", "动轮", None), ("museum_plate", "cube", 5, "Museum Notice: Never an Entry Fee", "博物館告示：永無需入場費", "博物馆告示：永无需入场费", None),
    # 609 衰變帶
    ("creaky_floor", "cube", 0, "Creaking Floorboards", "嘎吱作響的地板", "嘎吱作响的地板", Q("boards", (96, 62, 38), (56, 34, 22))), ("mansion_panel", "cube", 0, "Darkened Oak Wainscot", "發黑的橡木牆板", "发黑的橡木墙板", Q("frame", (62, 38, 24), (98, 62, 38))), ("sagging_plaster", "cube", 0, "Sagging Plaster", "往下垂的灰泥", "往下垂的灰泥", Q("blot", (196, 172, 144), (148, 118, 92))),
    # 610 開關
    ("light_switch", "cube", 0, "Light Switch", "電燈開關", "电灯开关", None), ("grey_switch", "cube", 2, "Another Light Switch", "又一個開關", "又一个开关", None), ("right_switch", "cube", 3, "Light Switch", "電燈開關", "电灯开关", None), ("watching_eyes", "cross", 6, "They Are Still Looking at You", "它們還是那樣看著你", "它们还是那样看着你", None),
    # 611 迷宮生物怪物
    ("filth_wall", "cube", 0, "Filthy Wall", "汙穢的牆", "污秽的墙", Q("blot", (168, 102, 40), (110, 54, 22))), ("filth_floor", "cube", 0, "Slick Film of Filth", "滑膩的薄膜", "滑腻的薄膜", Q("blot", (128, 62, 32), (176, 118, 52))), ("viscera", "cube", 0, "Entrails", "內臟", "内脏", Q("waves", (142, 38, 34), (206, 92, 80))), ("exit_halo", "wade", 10, "Halo Around an Unstable Spot", "不穩定處的光環", "不稳定处的光环", Q("core", (120, 80, 200), (240, 224, 255))),
    # 612、614
    ("window_box", "cube", 9, "Bedroom Window", "臥室的窗", "卧室的窗", None), ("dread_tablet", "cube", 0, "Stone Tablet", "石碑", "石碑", None), ("hot_spring_crust", "cube", 0, "Sinter Crust", "矽華", "硅华", Q("blot", (222, 208, 182), (196, 150, 98))),
    # 621
    ("office_checker", "cube", 0, "Green and Cream Tiles", "綠白相間的地磚", "绿白相间的地砖", None), ("sage_plaster", "cube", 0, "Sage Office Wall", "灰綠色的辦公室牆", "灰绿色的办公室墙", P(178, 180, 152, k=3)), ("painted_door_lo", "cube", 0, "Sprayed-On Door", "噴上去的門", "喷上去的门", None), ("painted_door_hi", "cube", 0, "Sprayed-On Door", "噴上去的門", "喷上去的门", None), ("hollow_man", "cube", 0, "Sprayed-On Hollow Man", "噴上去的空心人", "喷上去的空心人", None),
    # 626 父親之眼
    ("wall_of_father", "cube", 0, "Fifty-Metre Wall", "五十公尺高牆", "五十米高墙", Q("slats", (98, 100, 104), (72, 74, 78))), ("father_iris", "cube", 9, "Father's Iris", "父親的虹膜", "父亲的虹膜", Q("core", (72, 74, 80), (196, 202, 212))), ("father_ring", "cube", 0, "Black Ring", "黑環", "黑环", P(14, 14, 16, k=3)), ("grey_ray", "wade", 12, "Grey Ray", "灰色的光束", "灰色的光束", Q("stripes", (150, 154, 162), (214, 218, 224))), ("name_machine", "cube", 6, "Machine That Remembers Names", "會記住名字的機器", "会记住名字的机器", None),
    # 628 島嶼
    ("periwinkle_sand", "cube", 0, "Periwinkle Sand", "長春花色的沙", "长春花色的沙", Q("speck", (178, 170, 232), (152, 142, 212))),
    # 635 黑光群島
    ("noct_quartz", "cube", 3, "Blacklight Quartz", "黑光石英", "黑光石英", Q("cracks", (206, 208, 232), (130, 134, 196))), ("noct_soil", "cube", 0, "Blacklight Turf", "黑光草皮", "黑光草皮", Q("speck", (28, 44, 96), (56, 92, 168))), ("sapphire_block", "cube", 9, "Sapphire Masonry", "藍寶石砌塊", "蓝宝石砌块", Q("grid8", (28, 72, 190), (110, 170, 255))), ("isle_painting", "wade", 8, "Floating Painting", "懸浮油畫", "悬浮油画", None), ("grief_vent", "cube", 8, "Mourning Geyser", "悲曜間歇泉", "悲曜间歇泉", Q("core", (52, 34, 74), (232, 214, 255))),
    # 638 療方
    ("wet_tile", "cube", 0, "Wet Grey Tile", "濕灰磚", "湿灰砖", Q("slats", (58, 58, 58), (92, 92, 90))), ("beach_photo", "cube", 4, "Photo from the Beach", "海灘上的合照", "海滩上的合照", None),
    # 648 面具之城
    ("fallen_worker", "low", 0, "Someone Who Fell from the Sky", "從天上掉下來的人", "从天上掉下来的人", None), ("person_hole", "wade", 0, "Hole the Size of One Person", "剛好容得下一個人的坑", "刚好容得下一个人的坑", P(10, 8, 8, k=2)),
    # 654
    ("freight_panel_blue", "cube", 0, "Blue Tunnel Panel", "藍色嵌板", "蓝色嵌板", Q("slats", (56, 82, 124), (38, 58, 92))), ("freight_panel_grey", "cube", 0, "Grey Tunnel Panel", "灰色嵌板", "灰色嵌板", Q("slats", (156, 160, 162), (118, 122, 126))), ("missing_poster", "cube", 6, "Outpost 'Centre'", "前哨站「央」", "前哨站“央”", None),
    # 665、666
    ("falu_red", "cube", 0, "Falu Red Boards", "法倫紅木板", "法伦红木板", Q("stripes", (142, 44, 34), (110, 30, 26))), ("nordic_yellow", "cube", 0, "Nordic Yellow Boards", "北歐黃木板", "北欧黄木板", Q("stripes", (220, 180, 96), (190, 150, 74))), ("warm_window", "cube", 14, "Window with Someone Home", "有人在家的窗", "有人在家的窗", Q("frame", (244, 238, 226), (255, 206, 110))), ("yard_figure", "cross", 0, "665-A1", "665-A1", "665-A1", None),
    ("hell_board", "cube", 6, "Hot Yellow Roof Board", "發燙的黃屋頂板", "发烫的黄屋顶板", Q("slats", (250, 210, 40), (226, 160, 30))), ("hell_plank", "cube", 0, "Blistered Orange Planks", "起泡的橘木板", "起泡的橘木板", Q("boards", (214, 92, 26), (150, 50, 16))), ("hell_mat", "flat", 0, "WELCOME TO HELL", "歡迎來到地獄", "欢迎来到地狱", None),
    # 667
    ("acrylic_shell", "cube", 2, "Acrylic Sphere", "有機玻璃球殼", "有机玻璃球壳", Q("gloss", (190, 214, 226), (248, 254, 255))), ("eco_violet", "cube", 0, "Violet Terrace", "紫色露臺", "紫色露台", Q("slats", (92, 58, 124), (150, 104, 190))), ("eco_light", "cube", 14, "Terrace Light", "露臺燈帶", "露台灯带", P(240, 214, 255, k=3)), ("fusion_core", "cube", 15, "Fusion Core", "聚變爐心", "聚变炉心", Q("core", (60, 130, 230), (246, 255, 255))),
    # 668
    ("moire_field", "cube", 4, "The False Mirror", "錯誤的鏡子", "错误的镜子", None), ("mono_soil", "cube", 0, "Colourless Field", "沒有顏色的田", "没有颜色的田", Q("speck", (150, 150, 150), (104, 104, 104))), ("mono_wheat", "cross", 0, "Colourless Wheat", "沒有顏色的麥子", "没有颜色的麦子", None), ("eye_canvas", "cube", 5, "The False Mirror (Painting)", "《錯誤的鏡子》", "《错误的镜子》", None),
    # 669
    ("pale_prop", "cube", 0, "Withered Mine Prop", "凋零的坑木", "凋零的坑木", Q("bark", (168, 156, 138), (128, 116, 100))), ("orange_strata", "cube", 0, "Orange Sediment", "橙色沉積岩", "橙色沉积岩", Q("slats", (158, 98, 54), (124, 72, 40))), ("slate_bedrock", "cube", 0, "Slate Fused with Bedrock", "板岩與基岩的混合體", "板岩与基岩的混合体", Q("blot", (56, 58, 64), (28, 28, 32))),
    # 676、677
    ("stitched_flesh", "cube", 0, "It Needs Sewing Shut", "需要縫起來的東西", "需要缝起来的东西", None), ("needle_cushion", "low", 0, "One Sewing Needle", "一根縫衣針", "一根缝衣针", P(160, 40, 46)), ("instruction_sheet", "cube", 4, "Delivery Instructions", "運送指示", "运送指示", None), ("inner_wall", "cube", 1, "The Inside of Someone", "某人的裡面", "某人的里面", Q("waves", (92, 34, 40), (134, 62, 64))), ("burden_star", "cube", 10, "Four-Dimensional Star", "四維的星形", "四维的星形", Q("core", (90, 40, 160), (220, 190, 255))),
    # 678、682
    ("old_headstone", "cube", 0, "Weathered Headstone", "風化的墓碑", "风化的墓碑", None), ("chapel_stone", "cube", 0, "Dusty Chapel Stone", "蒙塵的教堂石牆", "蒙尘的教堂石墙", Q("grid8", (146, 138, 126), (112, 106, 98))), ("grey_treehole", "cube", 0, "Hollow Grey Tree", "灰樹的樹洞", "灰树的树洞", None), ("beast_steel", "cube", 0, "Hide of the Steel Beast", "鋼鐵巨獸的外殼", "钢铁巨兽的外壳", Q("quilt", (66, 70, 70), (40, 42, 44))),
    # 684
    ("lime_wash", "cube", 0, "Whitewashed Wall", "石灰白牆", "石灰白墙", P(230, 230, 226, k=3)), ("grey_loop_carpet", "cube", 0, "Grey Loop Carpet", "灰色圈絨地毯", "灰色圈绒地毯", P(112, 114, 116, k=12)), ("walking_commuter", "cross", 0, "A Commuter", "上班的人影", "上班的人影", None), ("commuter_lo", "cross", 0, "A Commuter", "上班的人影", "上班的人影", None),
    # 688
    ("hewn_rock", "cube", 0, "Hewn Rock", "鑿開的岩壁", "凿开的岩壁", Q("blot", (112, 110, 120), (78, 78, 84))), ("wet_slab", "cube", 0, "Slick Concrete", "濕滑的水泥地", "湿滑的水泥地", Q("blot", (84, 84, 84), (54, 56, 60))), ("ore_seep", "cube", 0, "Seeping Ore", "滲水的礦脈", "渗水的矿脉", Q("smear", (108, 104, 110), (186, 160, 92))),
    # 695
    ("silk_car_light", "cube", 14, "Headlights in the Fog", "霧裡的車燈", "雾里的车灯", Q("core", (190, 180, 150), (255, 255, 236))), ("silk_car_body", "wade", 3, "Silken Vehicle", "絲光體", "丝光体", Q("gloss", (150, 156, 172), (226, 232, 246))), ("graffiti_tile", "cube", 0, "Stained Tunnel Tile", "滿是汙漬的隧道磚", "满是污渍的隧道砖", Q("smear", (188, 158, 92), (110, 80, 44))),
    # 696
    ("ruin_concrete", "cube", 0, "Pale Ruined Concrete", "淺灰色的廢墟混凝土", "浅灰色的废墟混凝土", Q("blot", (152, 150, 146), (138, 133, 126))), ("ruin_teal", "cube", 0, "Peeling Teal Plaster", "剝落的青色灰泥", "剥落的青色灰泥", Q("blot", (150, 138, 128), (96, 158, 150))), *[(f"floor_label_{k}", "cube", 6, f"Floor {t}", f"樓層 {t}", f"楼层 {t}", None) for k, t in enumerate(("A", "B1", "B2", "C", "77", "404", "-9", "13"))],
    # 698
    ("void_mirror", "cube", 0, "Cold Mirror Ground", "冰冷的鏡面", "冰冷的镜面", Q("speck", (8, 8, 18), (60, 64, 96))), *[(f"far_star_{k}", "cube", 15, "Star That Does Not Want You", "排斥你的星辰", "排斥你的星辰", Q("core", c, d)) for k, c, d in (("pink", (200, 20, 100), (255, 120, 190)), ("green", (16, 170, 100), (120, 255, 190)), ("violet", (140, 40, 190), (226, 140, 255)), ("red", (200, 40, 20), (255, 140, 90)), ("amber", (190, 130, 20), (255, 220, 120)))], ("plastic_saturn", "cube", 12, "Little Plastic Saturn", "塑膠小土星", "塑料小土星", Q("slats", (222, 184, 116), (184, 140, 84))),
    # 700
    ("bridge_steel", "cube", 0, "Rust-Red Bridge Steel", "鏽紅色的橋鋼", "锈红色的桥钢", Q("gloss", (142, 52, 38), (176, 82, 62))), ("paper_ledge", "cube", 0, "Ground as Thin as Paper", "薄得像紙的地面", "薄得像纸的地面", Q("cracks", (150, 144, 132), (110, 104, 96))),
]
