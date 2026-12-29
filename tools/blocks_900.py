"""Level 901–999 的方塊。格式同 blocks_600.py。"""
P = lambda *c, k=6: ("plain", c, k)  # noqa: E731
Q = lambda n, *c: ("pat", n, *c)  # noqa: E731


def B(i, kind, light, en, zh, cn, tex=None):
    return (i, kind, light, en, zh, cn, tex)


def who(i, en, zh, cn):
    return [B(i, "cross", 0, en, zh, cn), B(i + "_lo", "cross", 0, en + " (Lower Half)", zh + "（下半身）", cn + "（下半身）")]


BLOCKS_900 = [
    # 236、254、604：只有英文頁
    B("puzzle_cube", "cube", 5, "Puzzle Maker's Cube", "謎題製作者的魔術方塊", "谜题制作者的魔术方块"), B("rainbow_blanket", "cube", 0, "Soft Rainbow Blanket", "柔軟的彩虹毯", "柔软的彩虹毯"), B("play_zigzag", "cube", 0, "Zigzag Play Floor", "鋸齒花紋的遊樂場地板", "锯齿花纹的游乐场地板"), B("anodyne_lily", "cross", 7, "Anodyne Lily", "鎮痛百合", "镇痛百合"), B("willow_veil", "cross", 0, "Hanging Willow Leaves", "垂柳的葉子", "垂柳的叶子"), B("red_eyes", "cross", 4, "Red Eyes in the Water", "水裡的紅眼睛", "水里的红眼睛"), B("nebula_ember", "cube", 9, "Ember Nebula", "橙紅色的星雲", "橙红色的星云"), B("nebula_teal", "cube", 9, "Teal Nebula", "青綠色的星雲", "青绿色的星云"), B("comet_ice", "cube", 13, "Comet Ice", "彗星的冰", "彗星的冰"),
    # 901 沒有顏色的世界（965、999 共用）
    B("gray_turf", "cube", 0, "Colourless Turf", "沒有顏色的草皮", "没有颜色的草皮", Q("speck", (92, 92, 92), (122, 122, 122))), B("gray_soil", "cube", 0, "Colourless Soil", "沒有顏色的泥土", "没有颜色的泥土", Q("speck", (68, 68, 68), (52, 52, 52))),
    B("gray_log", "cube", 0, "Colourless Bark", "沒有顏色的樹皮", "没有颜色的树皮", Q("bark", (54, 54, 54), (28, 28, 28))), B("gray_leaves", "cube", 0, "Colourless Leaves", "沒有顏色的樹葉", "没有颜色的树叶", Q("leafy", (66, 66, 66), (104, 104, 104))),
    B("gray_weed", "cross", 0, "Colourless Weeds", "沒有顏色的雜草", "没有颜色的杂草"), B("factory_brick", "cube", 0, "Sooty Factory Brick", "熏黑的工廠磚", "熏黑的工厂砖"), B("smoke_plume", "wade", 0, "Factory Smoke", "工廠的濃煙", "工厂的浓烟", Q("smear", (150, 150, 150), (186, 186, 186))),
    B("cargo_pad", "cube", 6, "Cargo Terminal Floor", "貨運終端的地板", "货运终端的地板", Q("chev", (58, 58, 58), (196, 196, 196))), B("gray_seam", "cube", 0, "Coal Seam", "煤礦脈", "煤矿脉", Q("speck", (88, 88, 88), (18, 18, 18))),
    # 902
    B("copper_duct", "cube", 0, "Brown Metal Tunnel", "類似銅的棕色金屬管壁", "类似铜的棕色金属管壁"), B("belt_x", "cube", 0, "Conveyor Belt (East–West)", "傳送帶（東西向）", "传送带（东西向）"), B("belt_z", "cube", 0, "Conveyor Belt (North–South)", "傳送帶（南北向）", "传送带（南北向）"),
    B("supply_crate", "cube", 0, "Indestructible Supply Crate", "打不壞的補給板條箱", "打不坏的补给板条箱"),
    # 903、904
    B("metro_panel", "cube", 0, "Metro Car Panel", "地鐵車廂的壁板", "地铁车厢的壁板"), B("metro_floor", "cube", 0, "Metro Car Floor", "地鐵車廂的地板", "地铁车厢的地板", Q("speck", (72, 76, 84), (120, 126, 134))), B("metro_door", "cube", 0, "Metro Door", "地鐵的車門", "地铁的车门"),
    B("metro_ad", "cube", 6, "Billboard That Is Not There", "切得進去的廣告看板", "切得进去的广告看板"), B("tunnel_streak", "cube", 5, "Tunnel Rushing Past", "飛快往後退的隧道", "飞快往后退的隧道"), B("metro_pole", "wire", 0, "Metro Pole", "車廂裡的扶手桿", "车厢里的扶手杆", P(206, 210, 214)),
    B("red_candle", "cross", 5, "Red Candle", "門邊的紅蠟燭", "门边的红蜡烛"), B("red_bell", "cube", 4, "Great Red Bell", "巨大的紅鐘", "巨大的红钟", Q("slats", (150, 16, 12), (70, 6, 6))), B("rail_lamp_red", "cube", 13, "Red Railway Lamp", "照著鐵軌的紅色大燈", "照着铁轨的红色大灯", Q("core", (190, 40, 20), (255, 190, 140))),
    B("dark_siding", "cube", 0, "Lightless House Wall", "沒有燈光的房屋外牆", "没有灯光的房屋外墙", Q("slats", (44, 38, 42), (28, 24, 28))), B("track_ballast", "cube", 0, "Track Ballast", "鐵軌底下的道碴", "铁轨底下的道碴", Q("speck", (74, 52, 46), (40, 30, 28))),
    *who("dark_priest", "Dark Priest", "黑暗祭司", "黑暗祭司"),
    # 909
    B("senseless_flesh", "cube", 0, "Something That Breathes", "會喘息的東西", "会喘息的东西", Q("smear", (58, 14, 14), (24, 6, 8))), B("tooth_growth", "cube", 0, "Teeth Growing in Rows", "正在長出來的牙齒", "正在长出来的牙齿"), B("data_missing", "cube", 5, "[Data Missing...]", "[資料遺失……]", "[资料遗失……]"),
    # 910
    B("calendar_1999", "cube", 0, "Calendar: December 31, 1999", "日曆：1999 年 12 月 31 日", "日历：1999 年 12 月 31 日"), B("street_tag_0", "cube", 0, "Graffiti (Teeth)", "畫著利齒怪物的塗鴉", "画着利齿怪物的涂鸦"), B("street_tag_1", "cube", 0, "Graffiti", "塗鴉", "涂鸦"),
    # 911
    B("flimmer_0", "cube", 11, "Flimmer (Rose)", "顫絲（玫瑰色）", "颤丝（玫瑰色）", Q("waves", (244, 96, 150), (255, 196, 220))), B("flimmer_1", "cube", 11, "Flimmer (Teal)", "顫絲（青色）", "颤丝（青色）", Q("waves", (60, 206, 190), (190, 255, 240))), B("flimmer_2", "cube", 11, "Flimmer (Amber)", "顫絲（琥珀色）", "颤丝（琥珀色）", Q("waves", (246, 170, 60), (255, 226, 160))),
    B("flimmer_3", "cube", 11, "Flimmer (Violet)", "顫絲（紫色）", "颤丝（紫色）", Q("waves", (150, 90, 240), (214, 190, 255))), B("flimmer_off", "cube", 1, "Closed Flimmer", "暫時關閉的顫絲", "暂时关闭的颤丝", Q("waves", (64, 60, 70), (92, 88, 100))),
    B("dreppo", "cube", 0, "Drepositor", "積澱體", "积淀体", Q("blot", (196, 178, 196), (150, 128, 156))), B("slynk_tile", "cube", 0, "Despecatulated Floor", "淨滑態的地面", "净滑态的地面", Q("gloss", (214, 220, 222), (240, 246, 248))), B("rumo_box", "cube", 0, "Empty Rumo Box", "Rumo 的空包裝盒", "Rumo 的空包装盒"),
    B("dreppo_scrawl", "cube", 0, "FORGET THE DREPPOS", "寫著「忘了那些積澱，記住我們的愛」的牆", "写着“忘了那些积淀，记住我们的爱”的墙"),
    # 912、913
    B("blank_wallpaper", "cube", 0, "Plain White Wallpaper", "沒有圖案的白壁紙", "没有图案的白壁纸", P(232, 232, 228, k=2)), B("bulging_wallpaper", "cube", 0, "Wallpaper With Something Under It", "底下有東西在爬的壁紙", "底下有东西在爬的壁纸"), B("torn_wallpaper", "cube", 0, "Torn Wallpaper", "破掉的壁紙", "破掉的壁纸"),
    B("wall_ac", "cube", 0, "Wall Air Conditioner", "牆上的空調", "墙上的空调"), B("fuse_box", "cube", 0, "Electrical Box", "牆上的電箱", "墙上的电箱"), B("follow_light", "cube", 7, "Window With a Following Light", "有光點跟著你的窗戶", "有光点跟着你的窗户"), B("lone_pillar", "cube", 0, "Square Concrete Pillar", "方形水泥立柱", "方形水泥立柱", P(178, 178, 174, k=8)),
    # 915
    *[B(f"barber_neon_{i}", "cube", 10, f"Barber's Neon Sign ({s})", f"理髮店的霓虹招牌（{z}）", f"理发店的霓虹招牌（{c}）") for i, s, z, c in ((0, "HAIR", "髮", "发"), (1, "CUTS", "剪", "剪"), (2, "OPEN", "營業中", "营业中"), (3, "WE SEE", "看見", "看见"))],
    B("barber_mirror", "cube", 0, "Barber's Mirror", "理髮店的長方形鏡子", "理发店的长方形镜子", Q("gloss", (176, 192, 200), (222, 234, 240))), B("globe_lamp", "cube", 15, "Great Globe Lamp", "巨大的球燈", "巨大的球灯", P(255, 248, 226, k=2)), B("barber_pole", "wire", 8, "Barber Pole", "理髮店的旋轉燈", "理发店的旋转灯"),
    # 916
    B("toy_phone", "cross", 0, "Toy Phone That Watches You", "會盯著人看的玩具電話", "会盯着人看的玩具电话"), B("crayon_smile", "cube", 0, "Pink and Purple Smiles", "粉色和紫色的笑臉塗鴉", "粉色和紫色的笑脸涂鸦"), B("nursery_wall", "cube", 0, "Nursery Wall", "育嬰堂的牆", "育婴堂的墙", Q("stripes", (236, 222, 200), (206, 216, 226))), B("tiny_toilet", "slip", 0, "Small Toilet", "小小的馬桶", "小小的马桶", P(238, 238, 238, k=2)),
    *who("molly", "Molly", "莫莉", "莫莉"),
    # 919、920
    B("gingham_cloth", "low", 0, "Red and White Checked Cloth", "紅白格子桌布", "红白格子桌布"), B("picnic_basket", "cross", 0, "Picnic Basket", "野餐籃", "野餐篮"), B("leaf_litter", "flat", 0, "Fallen Leaves", "落葉", "落叶"), *who("lonely_guest", "The Other Wanderer", "坐在桌邊的流浪者", "坐在桌边的流浪者"),
    B("fine_arts_sign", "cube", 9, "Fine Arts Cinema Sign", "「美術」影院的招牌", "“美术”影院的招牌"), B("marquee_board", "cube", 11, "Cinema Marquee", "影院的看板燈", "影院的看板灯"), B("ruby_awning", "cube", 0, "Ruby's Awning", "Ruby 小餐館的遮陽棚", "Ruby 小餐馆的遮阳棚", Q("stripes", (150, 24, 30), (230, 224, 214))), *who("lona_man", "Texas Lona Local", "德克薩斯洛納的居民", "得克萨斯洛纳的居民"), *who("lona_woman", "Texas Lona Local", "德克薩斯洛納的居民", "得克萨斯洛纳的居民"),
    # 923
    B("wall_eye", "cube", 2, "Wall With an Eye", "長了眼睛的牆", "长了眼睛的墙"), B("terra_bright", "cube", 7, "Beautiful for a Moment", "只美麗一瞬間的牆", "只美丽一瞬间的墙", Q("waves", (120, 190, 220), (250, 214, 170))), B("terra_gray", "cube", 0, "Dead Gray", "灰暗的死域", "灰暗的死域", Q("smear", (74, 74, 80), (52, 52, 58))),
    # 924
    B("family_poster", "cube", 4, "Fifties Family Poster", "五〇年代的幸福家庭海報", "五〇年代的幸福家庭海报"), B("pastel_teal", "cube", 0, "Pastel Siding (Teal)", "粉彩外牆（青）", "粉彩外墙（青）", Q("slats", (142, 206, 198), (112, 176, 170))), B("pastel_pink", "cube", 0, "Pastel Siding (Pink)", "粉彩外牆（粉）", "粉彩外墙（粉）", Q("slats", (240, 178, 184), (212, 148, 156))), B("pastel_yellow", "cube", 0, "Pastel Siding (Yellow)", "粉彩外牆（黃）", "粉彩外墙（黄）", Q("slats", (244, 226, 150), (218, 198, 120))),
    *who("housewife", "Smiling Resident", "微笑的居民", "微笑的居民"), *who("husband", "Smiling Resident", "微笑的居民", "微笑的居民"),
    # 925
    B("cloud_firm", "cube", 0, "Cloud You Can Stand On", "站得上去的雲", "站得上去的云", Q("smear", (244, 214, 208), (255, 236, 226))), B("cloud_rose", "cube", 3, "Rose Cloud", "粉紅色的雲", "粉红色的云", Q("smear", (246, 172, 186), (255, 206, 200))), B("cloud_dusk", "cube", 0, "Cloud in Shade", "雲的陰影", "云的阴影", Q("smear", (150, 140, 186), (178, 162, 202))), *who("cloud_angel", "Angel of the Clouds", "雲之天使", "云之天使"),
    # 926
    B("smooth_boulder_teal", "cube", 4, "Smooth Boulder (Teal)", "光滑的石頭（藍綠）", "光滑的石头（蓝绿）", Q("gloss", (32, 98, 104), (62, 150, 140))), B("smooth_boulder_violet", "cube", 4, "Smooth Boulder (Violet)", "光滑的石頭（紫）", "光滑的石头（紫）", Q("gloss", (62, 52, 122), (104, 88, 180))), B("sea_glow", "cube", 11, "Living Light", "生物光", "生物光", Q("speck", (40, 150, 170), (150, 255, 236))),
    # 930
    B("hubris_tile", "cube", 0, "Corrupted Laboratory Tile", "被汙濁侵蝕的磁磚", "被污浊侵蚀的瓷砖", Q("char", (112, 130, 104), (44, 62, 40))), B("hubris_pipe", "cube", 0, "Machine Conduit", "「機器」的管線", "“机器”的管线"), B("hubris_lamp", "cube", 12, "Radiant Green Lamp", "泛著放射性綠光的燈", "泛着放射性绿光的灯", Q("core", (90, 200, 70), (220, 255, 180))), B("hubris_core", "cube", 9, "The Core", "核心", "核心", Q("cracks", (18, 40, 20), (130, 255, 100))),
    *who("hubris_ghost", "Ghost of a Scientist", "科學家的幽靈", "科学家的幽灵"),
    # 935、950
    B("strife_stone", "cube", 0, "Stone of Strife", "紛爭之殿的石牆", "纷争之殿的石墙"), B("gold_script", "cube", 3, "Gold Inscription", "金墨銘文", "金墨铭文"), *who("nameless_sage", "The Hermit / The Nameless", "尊隱者／無名者", "尊隐者／无名者"),
    B("strife_glyph", "cube", 0, "Silhouettes of War", "刻著戰亂剪影的牆", "刻着战乱剪影的墙"), B("lost_wisp", "wade", 12, "A Bundle of Light", "一束光明", "一束光明", P(214, 224, 255)),
    # 939
    B("sunken_brick", "cube", 0, "Sunken Red Brick", "湮沒的紅磚", "湮没的红砖"), B("sunken_brick_cracked", "cube", 0, "Crumbling Red Brick", "快要崩碎的紅磚", "快要崩碎的红砖"), B("threshold_growth", "cube", 0, "Wallpaper Growing Over Brick", "吞噬磚牆的黃壁紙", "吞噬砖墙的黄壁纸"), B("dead_torch", "cross", 0, "Torch, Long Out", "早已熄滅的火把", "早已熄灭的火把"),
    # 940
    B("red_lot_lamp", "cube", 14, "Parking Lot Lamp", "停車場的路燈", "停车场的路灯", Q("core", (240, 70, 30), (255, 220, 150))), B("blood_trail", "flat", 0, "Blood Trail", "血跡", "血迹"),
    # 943
    B("rot_wallpaper", "cube", 0, "Damp, Filthy Wallpaper", "潮濕發霉的壁紙", "潮湿发霉的壁纸", Q("blot", (150, 138, 104), (92, 92, 54))), B("filth_carpet", "cube", 0, "Sticky Carpet", "黏答答的地毯", "黏答答的地毯", Q("blot", (112, 84, 62), (74, 60, 40))), B("household_trash", "cube", 0, "Household Trash", "堆積的家庭垃圾", "堆积的家庭垃圾"), B("filthy_sink", "cube", 0, "Filthy Sink", "滿是汙垢的水槽", "满是污垢的水槽"),
    B("chalk_door", "cube", 0, "Door With Chalk Flowers", "畫著粉筆花的門", "画着粉笔花的门"), B("fester_boil", "cross", 0, "Fester and Boil", "腐爛與癤子", "腐烂与疖子"), B("buster_slug", "cross", 0, "Buster", "大塊頭", "大块头"), B("mama_roach", "cross", 0, "Mama", "瑪瑪", "玛玛"), B("cilia_moth", "cross", 0, "Cilia", "睫毛", "睫毛"),
    # 945
    B("bluebird_drawing", "cube", 0, "Child's Drawing of a Blue Bird", "小孩畫的藍鳥", "小孩画的蓝鸟"),
    # 948
    *[B(f"quilt_{i}", "cube", 0, f"Giant Quilt ({e})", f"巨大的被褥（{z}）", f"巨大的被褥（{c}）") for i, (e, z, c) in enumerate((("Linen", "亞麻", "亚麻"), ("Paisley", "變形蟲紋", "佩斯利"), ("Rose", "玫瑰", "玫瑰"), ("Blue Gray", "藍灰", "蓝灰"), ("Speckled", "碎點", "碎点"), ("Patchwork", "拼布", "拼布")))],
    # 956
    B("fun_dots", "cube", 6, "Blacklight Polka Dots", "黑光圓點牆", "黑光圆点墙"), B("fun_stripes", "cube", 4, "Funhouse Stripes", "歡樂之屋的條紋牆", "欢乐之屋的条纹墙", Q("stripes", (190, 24, 40), (246, 196, 40))), B("fun_mirror", "cube", 2, "Mystic Maze Mirror", "神祕迷宮的鏡子", "神秘迷宫的镜子", Q("gloss", (90, 110, 150), (190, 214, 246))), B("glaknar", "cube", 7, "The Mysterious Glaknar", "神祕莫測的 Glaknar", "神秘莫测的 Glaknar"),
    B("marble_blue", "cube", 4, "Marble Kingdom Stone", "Marble 王國的石牆", "Marble 王国的石墙", Q("frame", (44, 40, 150), (74, 66, 210))), B("great_organ", "cube", 9, "The Marble Queen's Organ", "Marble 女王的大風琴", "Marble 女王的大风琴"), B("lodge_trophy", "cube", 0, "Lodge Trophy", "獵人小屋的標本", "猎人小屋的标本"), *who("marble_knight", "White Knight", "白衣騎士", "白衣骑士"), *who("mcgallagher", "Mr. McGallagher", "McGallagher 先生", "McGallagher 先生"),
    # 957
    B("bus_stop", "cross", 0, "Bus Stop", "公車站牌", "公交站牌"), B("crossing_light", "cube", 9, "Railway Crossing Light", "平交道的警示燈", "铁道口的警示灯"), B("warehouse_siding", "cube", 0, "Warehouse Siding", "倉庫的外牆", "仓库的外墙", Q("slats", (128, 128, 122), (98, 98, 94))),
    # 965
    B("rainbow_barrier", "shell", 13, "The Impassable Barrier", "時光難逾之障", "时光难逾之障"), B("floodgate", "cube", 0, "Abandoned Floodgate", "廢棄的防洪障", "废弃的防洪障", P(150, 150, 150, k=10)),
    # 966
    B("golden_flame", "wade", 15, "The Golden Flame", "金色聖焰", "金色圣焰", Q("waves", (255, 186, 40), (255, 244, 170))), B("purgatory_soil", "cube", 3, "Scorching Soil", "熾熱的土壤", "炽热的土壤", Q("cracks", (52, 34, 28), (236, 96, 26))), B("ember_log", "cube", 5, "Burning Trunk", "燃燒的樹幹", "燃烧的树干", Q("bark", (44, 26, 20), (240, 110, 30))), B("dark_wood_bark", "cube", 0, "Bark of the Dark Forest", "幽暗森林的樹皮", "幽暗森林的树皮", Q("bark", (30, 36, 28), (16, 20, 16))), B("tarragon_stone", "cube", 0, "Dragon Statue Stone", "駢首之龍的石頭", "骈首之龙的石头", Q("cracks", (86, 96, 78), (56, 64, 50))),
    # 967
    B("glitch_turf", "cube", 0, "Glitched Turf", "出錯的草地", "出错的草地"), B("steel_tank", "cube", 0, "Steel Water Tank", "不鏽鋼水塔", "不锈钢水塔", Q("slats", (190, 194, 198), (150, 156, 162))),
    # 974
    B("kitty_wall", "cube", 0, "Pink Wallpaper", "粉紅色的壁紙", "粉红色的壁纸"), B("kitty_carpet", "cube", 0, "Pink Carpet", "粉紅色的地毯", "粉红色的地毯", Q("speck", (240, 176, 194), (250, 204, 214))), B("kitty_poster", "cube", 0, "Cute Poster", "「可愛」的海報", "“可爱”的海报"), B("painted_window", "cube", 9, "Painted Window", "畫出來的窗外風景", "画出来的窗外风景"), *who("kitty_shadow", "Kitty", "Kitty", "Kitty"),
    # 977
    B("ruby_brick", "cube", 0, "Blood-Red Brick", "血紅色的磚", "血红色的砖"), B("stained_cobble", "cube", 0, "Stained Cobblestone", "染紅的鋪路石", "染红的铺路石", Q("blot", (84, 66, 64), (120, 18, 20))), B("heart_glass", "cube", 9, "The Heart (Stained Glass)", "心臟（彩繪玻璃）", "心脏（彩绘玻璃）"), B("drop_hatch", "cube", 0, "Wooden Trapdoor to Anywhere", "通往任何地方的木活板門", "通往任何地方的木活板门"),
    # 979
    B("ox_carpet", "cube", 0, "Ox Hotel Carpet", "奧克斯旅店的地毯", "奥克斯旅店的地毯"), B("ox_wallpaper", "cube", 0, "Ox Hotel Wallpaper", "奧克斯旅店的壁紙", "奥克斯旅店的壁纸"), B("ox_gold", "cube", 8, "Golden Ceiling Lights", "餐廳的金色天花板", "餐厅的金色天花板"), B("ox_marble", "cube", 0, "Polished Lobby Floor", "大廳的拋光地磚", "大厅的抛光地砖", Q("gloss", (222, 196, 150), (242, 224, 190))), B("despair_ooze", "wade", 0, "Despair Ooze", "絕望滲流", "绝望渗流", Q("smear", (26, 22, 34), (48, 40, 62))),
    B("ox_pool_table", "low", 0, "Pool Table", "撞球桌", "台球桌", Q("frame", (92, 54, 28), (30, 116, 74))), *who("service_fly", "Service Fly", "傭蠅", "佣蝇"),
    # 980
    B("attic_board", "cube", 0, "Raw Attic Boards", "閣樓的粗木板", "阁楼的粗木板", Q("boards", (138, 98, 62), (92, 62, 38))), B("popcorn_plaster", "cube", 0, "Popcorn Plaster", "米色的爆米花石膏板", "米色的爆米花石膏板", Q("speck", (214, 202, 178), (236, 226, 204))), B("crooked_frame", "cube", 0, "Picture Hung Crooked", "沒掛正的畫", "没挂正的画"), B("memory_box", "cube", 0, "Box of Someone's Things", "裝滿舊東西的紙箱", "装满旧东西的纸箱"), B("disc_trophy", "cross", 0, "Trophy: Neon Cascades, 2012", "2012 年冠軍的飛盤獎盃", "2012 年冠军的飞盘奖杯"),
    # 986
    B("clay_path", "cube", 0, "Damp Pink Clay", "潮濕的粉紅陶土", "潮湿的粉红陶土", Q("speck", (206, 156, 158), (222, 180, 176))), B("cloth_bark", "cube", 0, "Bark Made of Cloth", "像布料的樹皮", "像布料的树皮", Q("quilt", (138, 106, 126), (106, 78, 98))), B("sloth_fur", "cube", 0, "Sloth's Plush Fur", "樹懶的灰色絨毛", "树懒的灰色绒毛", Q("speck", (92, 82, 78), (112, 102, 96))), B("sloth_cream", "cube", 0, "Sloth's Pale Plush", "樹懶的白色絨布", "树懒的白色绒布", Q("speck", (222, 206, 188), (238, 226, 208))),
    # 988
    B("cabin_board", "cube", 0, "Dark Cabin Paneling", "小屋的深色木牆板", "小屋的深色木墙板", Q("boards", (92, 58, 36), (60, 36, 22))), B("china_cabinet", "cube", 3, "China Cabinet", "放瓷器的白櫃子", "放瓷器的白柜子"), B("still_burger", "cross", 0, "The Burger in Snapshot 87", "快照 87 裡的漢堡", "快照 87 里的汉堡"), B("green_pickup", "cube", 0, "The Pickup in Snapshot 672", "快照 672 的小貨車", "快照 672 的小货车", Q("gloss", (48, 104, 66), (84, 146, 98))),
    *who("john_smith", "John Smith", "John Smith", "John Smith"), *who("jane_smith", "Jane Smith", "Jane Smith", "Jane Smith"),
    # 990、991
    B("verdant_concrete", "cube", 0, "Overgrown Concrete", "長滿植物的混凝土", "长满植物的混凝土", Q("leafy", (116, 122, 108), (64, 112, 52))), B("sewer_slime", "cube", 0, "Sewer Slime", "下水道的菌膜", "下水道的菌膜", Q("blot", (78, 86, 66), (52, 74, 44))), B("unknown_script", "cube", 6, "Sign in an Unknown Language", "看不懂的招牌", "看不懂的招牌"), *who("distant_shade", "Distant Shade", "遠方之影", "远方之影"),
    B("red_bracken", "cross", 0, "Red Bracken", "枯紅的蕨", "枯红的蕨"), B("amnion_silk", "cube", 0, "Cocoon Silk", "繭上的絲", "茧上的丝", Q("cracks", (150, 136, 104), (222, 210, 176))), B("amnion", "cube", 6, "Amnion", "阿姆尼恩", "阿姆尼恩"), *who("lerelon", "Lerelon", "勒爾隆", "勒尔隆"),
    # 993
    B("thorn_wood", "cube", 0, "Thorn Wood", "巨大的木刺", "巨大的木刺", Q("bark", (74, 62, 54), (40, 34, 30))), B("cave_frost", "cube", 0, "Frosted Cave Rock", "結霜的洞穴岩石", "结霜的洞穴岩石", Q("smear", (96, 104, 114), (156, 172, 186))), B("no_honor_plaque", "cube", 3, "This Is Not a Place of Honour", "「此地並非榮耀之所」", "“此地并非荣耀之所”"), B("radiation_plate", "cube", 3, "Radiation Warning", "放射性警示標誌", "放射性警示标志"),
    # 995、996
    B("cottage_siding", "cube", 0, "White Cottage Siding", "白色小屋的牆板", "白色小屋的墙板", Q("slats", (236, 236, 232), (204, 206, 204))), B("blue_siding", "cube", 0, "Blue House Siding", "藍色房子的牆板", "蓝色房子的墙板", Q("slats", (70, 112, 176), (48, 84, 140))), B("fused_junk", "cube", 0, "Fused Appliances", "融合在一起的家電", "融合在一起的家电"),
    B("kowloon_wall_0", "cube", 0, "Walled City Front", "城寨的樓面", "城寨的楼面"), B("kowloon_wall_1", "cube", 0, "Walled City Front (Barred)", "城寨的鐵窗樓面", "城寨的铁窗楼面"), B("kowloon_sign", "cube", 8, "Walled City Sign", "城寨的招牌", "城寨的招牌"), B("odd_bulb", "cube", 13, "A Bulb That Is Not a Lamp", "不是燈的燈泡", "不是灯的灯泡", Q("core", (240, 190, 90), (255, 250, 220))),
    # 997
    B("station_panel", "cube", 0, "Space Station Panel", "太空站的牆板", "太空站的墙板", Q("frame", (150, 154, 164), (184, 188, 198))), B("station_ruin", "cube", 0, "Ruined Station Panel", "損壞的太空站牆板", "损坏的太空站墙板", Q("char", (92, 90, 96), (40, 34, 36))), B("violet_void", "shell", 5, "Window on the Violet Void", "看得見紫色虛空的窗", "看得见紫色虚空的窗"), B("airlock_button", "cube", 9, "Airlock Button", "氣閘室的紅色按鈕", "气闸室的红色按钮"),
    # 998
    B("cloud_print", "cube", 0, "Printed Clouds", "印在地上的雲", "印在地上的云"), B("cloud_print_gray", "cube", 0, "Printed Clouds (Gray)", "印在地上的灰雲", "印在地上的灰云"), B("cloud_print_black", "cube", 0, "Printed Clouds (Black)", "印在地上的黑雲", "印在地上的黑云"), B("painted_pebbles", "flat", 0, "Painted Pebbles", "彩繪鵝卵石", "彩绘鹅卵石"),
    # 999
    B("still_sand", "cube", 0, "Sand Without Colour", "沒有顏色的沙", "没有颜色的沙", Q("speck", (132, 132, 134), (152, 152, 154))), B("rot_granary", "cube", 0, "Rotten Granary Boards", "腐敗倉廩的木板", "腐败仓廪的木板", Q("boards", (70, 70, 70), (40, 40, 40))), B("last_hatch", "cube", 1, "The Hatch at the End", "最後的地門", "最后的地门"),
]
