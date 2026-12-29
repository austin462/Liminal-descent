"""Level 701–800 的方塊。格式同 blocks_600.py。"""
P = lambda *c, k=6: ("plain", c, k)  # noqa: E731
Q = lambda n, *c: ("pat", n, *c)  # noqa: E731
BLOCKS_700 = [
    # 701 狄烏斯之野
    ("clock_face", "cube", 3, "Longcase Clock Dial", "老爺鐘的鐘面", "老爷钟的钟面", None), ("clock_case", "cube", 0, "Longcase Clock Case", "老爺鐘的鐘身", "老爷钟的钟身", None), ("clock_wood", "cube", 0, "Clock Walnut", "鐘櫃的胡桃木", "钟柜的胡桃木", Q("frame", (72, 44, 26), (104, 68, 40))),
    # 705 後室機器人科技
    ("brt_panel", "cube", 0, "Backrooms Robotics Panel", "後室機器人科技的外牆板", "后室机器人科技的外墙板", Q("grid8", (218, 224, 228), (60, 150, 170))), ("brt_light", "cube", 14, "Backrooms Robotics Light Strip", "後室機器人科技的燈條", "后室机器人科技的灯条", Q("led", (120, 220, 240), (240, 252, 255))),
    # 707、708
    ("alley_lantern", "cube", 13, "Alley Lantern", "巷子裡的黃燈籠", "巷子里的黄灯笼", Q("slats", (250, 196, 70), (196, 120, 30))), ("pale_lamp", "cube", 15, "Pale Street Lamp", "月光般的路燈", "月光般的路灯", Q("led", (236, 242, 255), (255, 255, 255))),
    # 710 環戒
    ("ring_silver", "cube", 0, "Silver of the Ring", "環戒的銀", "环戒的银", Q("gloss", (176, 182, 192), (240, 244, 250))), ("ring_inlay", "cube", 10, "Inlay of the Ring", "環戒的鑲線", "环戒的镶线", Q("waves", (140, 196, 220), (236, 250, 255))), ("offering_box", "cube", 0, "Box That Asks for Something of Yours", "要你留下一樣東西的箱子", "要你留下一样东西的箱子", None), ("pilgrim_carving", "cube", 0, "Pilgrim's Carving", "朝聖者之路的雕刻", "朝圣者之路的雕刻", None),
    # 711 墮棄列島
    ("amber_fruit", "cube", 0, "Lime-Palm Fruit", "萊姆棕櫚的果實", "莱姆棕榈的果实", Q("stripes", (232, 190, 50), (202, 150, 30))), ("soaked_plank", "cube", 0, "Waterlogged Planks", "被水浸透的木板", "被水浸透的木板", Q("boards", (62, 52, 42), (34, 32, 30))), ("riveted_hull", "cube", 0, "Riveted Hull", "鉚接的船殼", "铆接的船壳", None),
    # 714 未來放克電台
    ("pixel_graffiti_0", "cube", 0, "Pixel Graffiti", "像素塗鴉", "像素涂鸦", None), ("pixel_graffiti_1", "cube", 0, "Pixel Graffiti", "像素塗鴉", "像素涂鸦", None), ("pixel_graffiti_2", "cube", 0, "Pixel Graffiti", "像素塗鴉", "像素涂鸦", None), ("mixing_desk", "cube", 5, "Mixing Desk", "混音台", "混音台", None), ("studio_monitor", "cube", 0, "Studio Monitor", "監聽喇叭", "监听喇叭", None), ("acoustic_foam", "cube", 0, "Acoustic Foam", "吸音棉", "吸音棉", Q("quilt", (54, 40, 78), (86, 62, 122))), ("on_air_sign", "cube", 12, "ON AIR", "「直播中」", "「直播中」", None),
    # 715 癒傷
    ("kind_shadow", "cross", 0, "Kind Shadow", "溫柔的影子", "温柔的影子", None), ("kind_shadow_lo", "cross", 0, "Kind Shadow", "溫柔的影子", "温柔的影子", None),
    # 718 澄澈藍天
    ("sky_mirror", "cube", 6, "Ground That Is Also Sky", "也是天空的地面", "也是天空的地面", None), ("historian_light", "cube", 15, "Light of the Historian", "歷史學家的光", "历史学家的光", Q("core", (255, 250, 226), (255, 255, 255))), ("silent_monk", "cross", 0, "Silent Monk", "沉默修道士", "沉默修道士", None), ("silent_monk_lo", "cross", 0, "Silent Monk", "沉默修道士", "沉默修道士", None),
    # 721 小事
    ("navy_paint", "cube", 0, "Deep Blue Paint", "深藍色的牆漆", "深蓝色的墙漆", P(34, 48, 92, k=3)), ("wordless_books", "cube", 0, "Books With No Words", "沒有字的書", "没有字的书", None),
    # 722 人心淵惡
    ("trophy_shelf", "cube", 2, "Shelf of Unreadable Awards", "看不懂的獎盃", "看不懂的奖杯", None), ("voyeur_photos", "cube", 0, "Photographs of You", "你的照片", "你的照片", None), ("propaganda_wall", "cube", 0, "They Already Know Too Much", "「他們已經知道太多了」", "「他们已经知道太多了」", None), ("slave_machine", "cube", 3, "Machine With No Purpose", "沒有用途的機器", "没有用途的机器", None), ("painter_painting", "cube", 4, "The Painter Holds Out a Hand", "畫家伸出了手", "画家伸出了手", None), ("locked_crate", "cube", 0, "Locked Strongbox", "上鎖的保險箱", "上锁的保险箱", None),
    # 725 光明與黑暗
    ("mirror_cube", "cube", 5, "Mirror Wall", "鏡壁", "镜壁", None), ("mirror_cracked", "cube", 4, "Cracked Mirror Wall", "裂開的鏡壁", "裂开的镜壁", None), ("mirror_bloody", "cube", 3, "Your Reflection Is Not Moving", "倒影沒有跟著動", "倒影没有跟着动", None), ("rippling_mirror", "wade", 7, "Rippling Mirror", "起漣漪的鏡子", "起涟漪的镜子", Q("waves", (130, 176, 166), (222, 244, 236))),
    # 726 客廳
    ("persian_rug", "cube", 0, "Living-Room Rug", "客廳的地毯", "客厅的地毯", None), ("dog_bowl", "low", 0, "Bowl Marked PANDA", "寫著「潘達」的狗盆", "写着「潘达」的狗盆", None), ("plain_diary", "low", 0, "Someone's Diary", "某個人的日記", "某个人的日记", None),
    # 729 星期一
    ("lazy_cat", "cross", 0, "Lazy Orange Cat", "懶懶的橘貓", "懒懒的橘猫", None), ("sweater_man", "cross", 0, "Man in a Green Sweater", "穿綠毛衣的男人", "穿绿毛衣的男人", None), ("sweater_man_lo", "cross", 0, "Man in a Green Sweater", "穿綠毛衣的男人", "穿绿毛衣的男人", None), ("ears_note", "cube", 0, "\"The Walls Have Ears\"", "「牆壁有耳」", "「墙壁有耳」", None),
    # 730 徒步小徑
    ("redwood_bark", "cube", 0, "Redwood Bark", "紅杉樹皮", "红杉树皮", Q("bark", (128, 74, 48), (78, 42, 28))), ("redwood_hollow", "wade", 0, "Hollow of the Great Tree", "巨樹的裂縫", "巨树的裂缝", Q("bark", (30, 18, 14), (16, 10, 8))),
    # 731 艙室工廠
    ("uec_steel", "cube", 0, "U.E.C. Plating", "U.E.C. 鋼板", "U.E.C. 钢板", Q("frame", (74, 82, 84), (112, 122, 122))), ("uec_sign", "cube", 6, "U.E.C. Notice", "U.E.C. 告示", "U.E.C. 告示", None), ("core_shaft", "cube", 15, "Core Without End", "沒有盡頭的爐心", "没有尽头的炉心", Q("led", (90, 230, 200), (232, 255, 246))),
    # 735、737
    ("shell_rubble", "cube", 0, "Pale Rubble", "粉末狀的碎石", "粉末状的碎石", Q("speck", (196, 158, 146), (232, 206, 190))), ("golden_dust", "cube", 0, "Golden Grains (Object 737/1)", "黃金沙（Object 737/1）", "黄金沙（Object 737/1）", Q("speck", (232, 178, 40), (255, 226, 112))), ("gilded_stone", "cube", 0, "Stone Turned Gold", "變成金子的石頭", "变成金子的石头", Q("cracks", (206, 150, 42), (140, 92, 20))), ("midas_sun", "shell", 15, "Object 737/2", "Object 737/2", "Object 737/2", Q("core", (255, 196, 60), (255, 252, 220))),
    # 750 寰宇夜店
    ("dance_floor_0", "cube", 12, "Dance Floor (Red)", "舞池（紅）", "舞池（红）", Q("frame", (230, 30, 60), (90, 6, 20))), ("dance_floor_1", "cube", 12, "Dance Floor (Violet)", "舞池（紫）", "舞池（紫）", Q("frame", (160, 50, 240), (50, 10, 90))), ("dance_floor_2", "cube", 12, "Dance Floor (Cyan)", "舞池（青）", "舞池（青）", Q("frame", (30, 210, 230), (8, 70, 90))), ("speaker_stack", "cube", 0, "Speaker Stack", "喇叭牆", "喇叭墙", None), ("mirror_ball", "cube", 14, "Mirror Ball", "鏡面球", "镜面球", None), ("bar_bottles", "cube", 6, "Bar Shelf", "吧台酒架", "吧台酒架", None), ("club_wall", "cube", 0, "Black Club Wall", "夜店的黑牆", "夜店的黑墙", P(24, 20, 32, k=4)),
    # 751、755
    ("brown_blanket", "cube", 0, "Brown and Yellow Blanket", "棕黃色的毯子", "棕黄色的毯子", Q("quilt", (150, 104, 52), (196, 148, 72))), ("studio_mic", "cross", 0, "Studio Microphone", "錄音室麥克風", "录音室麦克风", None), ("sky_poster", "cube", 4, "Poster of a Blue Sky", "藍天的海報", "蓝天的海报", None), ("applause_sign", "cube", 13, "APPLAUSE", "「鼓掌」", "「鼓掌」", None), ("audience", "cube", 0, "The Audience", "觀眾", "观众", None),
    # 770、771
    ("scylla_crystal", "cube", 14, "Crystal of Mount Scylla", "錫拉山的水晶", "锡拉山的水晶", Q("chev", (170, 220, 240), (250, 255, 255))), ("orb_purple", "cube", 13, "Purple Orb", "紫色寶珠", "紫色宝珠", Q("core", (120, 40, 190), (240, 200, 255))), ("orb_azure", "cube", 13, "Pale Blue Orb", "淺藍色寶珠", "浅蓝色宝珠", Q("core", (60, 150, 230), (226, 246, 255))), ("orb_green", "cube", 13, "Green Orb", "綠色寶珠", "绿色宝珠", Q("core", (40, 170, 80), (220, 255, 226))), ("orb_rainbow", "cube", 15, "Rainbow Orb", "彩虹寶珠", "彩虹宝珠", None), ("summon_crystal", "cube", 11, "Summoning Crystal (Object 771-A)", "召喚水晶（Object 771-A）", "召唤水晶（Object 771-A）", Q("chev", (40, 190, 110), (190, 255, 210))), ("purple_bloom", "cross", 0, "Carpet of Purple Flowers", "滿地的紫花", "满地的紫花", None), ("castle_ochre", "cube", 0, "Ochre Castle Brick", "赭黃色的城堡磚", "赭黄色的城堡砖", Q("grid4", (190, 146, 88), (150, 110, 64))),
    # 772
    ("black_monolith", "cube", 0, "Tall Black Wall", "高大漆黑的牆", "高大漆黑的墙", P(8, 8, 12, k=2)), ("flicker_lamp", "cube", 9, "Flickering Lamp", "閃爍的路燈", "闪烁的路灯", Q("led", (210, 190, 130), (255, 246, 214))),
    # 777 機遇遊戲
    ("card_table", "cube", 0, "Card Table", "牌桌", "牌桌", None), ("casino_carpet", "cube", 0, "Casino Carpet", "賭場地毯", "赌场地毯", None), ("casino_neon_red", "cube", 13, "Casino Neon (Red)", "賭場霓虹（紅）", "赌场霓虹（红）", Q("led", (240, 40, 40), (255, 190, 160))), ("casino_neon_gold", "cube", 14, "Casino Neon (Gold)", "賭場霓虹（金）", "赌场霓虹（金）", Q("led", (250, 180, 50), (255, 244, 190))), ("glitch_roulette", "cube", 9, "Glitching Roulette", "故障輪盤", "故障轮盘", None), ("big_three_table", "cube", 8, "Table of the Big Three", "三巨頭的賭桌", "三巨头的赌桌", None),
    # 789 為何六害怕七
    ("math_fractal", "cube", 5, "Fractal Print", "碎形畫", "分形画", None), ("math_tiling", "cube", 0, "Plane Tiling", "平面密鋪", "平面密铺", None), ("math_curve", "cube", 4, "Artistic Curve", "藝術曲線", "艺术曲线", None), ("paper_polyhedron", "cube", 0, "Paper Polyhedron", "紙多面體", "纸多面体", None), ("digital_exhibit", "cube", 12, "Digital Exhibit", "數位展品", "数字展品", None), ("incorrect_space", "wade", 9, "Mathematically Incorrect Space", "數學錯誤空間", "数学错误空间", Q("speck", (180, 60, 200), (60, 240, 180))),
    # 790、797、799
    ("buff_brick", "cube", 0, "Buff Brick", "淺黃色的磚", "浅黄色的砖", Q("grid4", (190, 154, 104), (164, 128, 84))), ("wheelie_bin", "cube", 0, "Wheelie Bin", "帶輪子的垃圾桶", "带轮子的垃圾桶", None), ("pebble_road", "cube", 0, "Pebble Road", "碎石路", "碎石路", Q("blot", (140, 136, 130), (104, 102, 98))), ("leafy_hole", "wade", 0, "Hole in the Leaves", "爬滿植物的洞口", "爬满植物的洞口", Q("leafy", (10, 14, 10), (30, 48, 26))), ("uec_terminal", "cube", 8, "U.E.C. Terminal", "U.E.C. 終端機", "U.E.C. 终端机", None), ("crt_shelf", "cube", 3, "Shelf of Old Monitors", "堆滿舊螢幕的架子", "堆满旧屏幕的架子", None), ("brain_tank", "cube", 12, "Something Kept Alive", "還活著的東西", "还活着的东西", None),
]
