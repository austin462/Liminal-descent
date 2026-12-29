"""Level 401–500 的設定：照 wikidot 層級頁一條一條寫（沒有頁面的層級不在這裡，維持佔位）。格式同 levels_101_200.py。"""


def build(E, S):
    L = {}

    def many(trigger, ns, zh, en, **k): return [S(trigger, f"level_{n}", zh, en, **k) for n in ns]

    unknown = E("other", "unknown", "沒有任何出口的紀錄", "No exits on record")

    L[401] = dict(kind="LIMINAL", dtype="lit", fog=0xC8C8C0, far=70, drain=0.18, exits=[E("other", "unknown", "左邊或右邊，最後都回到同一條走廊", "Left or right, you always end up in the same corridor")])
    L[402] = dict(kind="CITY", fog=0x181420, far=130, grass=0x5A9A4A, drain=0.2, exits=[
        E("door", "level_11", "塑膠城裡某棟建築的門", "The door of a building in the plastic city", style="metal"), S("on:tent_cloth", "level_118", "爬上村莊裡的帳篷", "Climb onto a tent in the village", weight=0.3), S("touch:plastic_trunk", "level_182", "貼著塑膠樹的樹幹", "Lean against the trunk of a plastic tree", weight=0.3)])
    L[403] = dict(kind="DESERT", dtype="blank", fog=0x3A7AF0, far=220, sky=0x3A7AF0, drain=0.12, exits=[unknown])
    L[404] = dict(kind="LIMINAL", dtype="lit", fog=0x16121E, far=170, drain=0.25, exits=[unknown])
    L[405] = dict(kind="OCEAN", dtype="overcast", fog=0x6A6A6A, far=190, sky=0x8A8A8A, water=0x101010, drain=0.35, exits=[unknown])
    L[406] = dict(kind="OCEAN", dtype="crescent", fog=0x060A16, far=200, sky=0x02040C, grass=0x4A5A2A, water=0x0A1A38, drain=0.05, exits=[E("other", "unknown", "靜候。沒有別的事可以做", "Wait. There is nothing else to do")])
    L[407] = dict(kind="DESERT", dtype="overcast", fog=0x8A8A8C, far=170, sky=0x9A9A9E, grass=0x9A9276, drain=0.22, exits=[unknown])
    L[408] = dict(kind="OFFICE", dtype="lit", fog=0xD0D8C8, far=40, drain=0.05, exits=[S("time:56-1", "back", "五十六秒一到，你就會被請出去", "After fifty-six seconds you are shown out")])
    L[410] = dict(kind="FIELD", dtype="dusk", fog=0xD89A5A, far=170, sky=0xC0603A, grass=0x9A9A3A, drain=0.12, exits=[E("door", "back", "那幢房子的大門。要等它燒起來", "The front door of the house. Wait until it burns", style="dark_wood")])
    L[412] = dict(kind="DESERT", dtype="sky_day", fog=0xD0C4B0, far=230, sky=0xB8C0C4, drain=0.2, exits=[S("in:concrete_hollow", "anywhere", "混凝土巨樹的樹根底下，跳進那個筆直的洞", "Under the roots of the concrete tree, drop into the straight shaft")])
    L[414] = dict(kind="FIELD", dtype="cycle", fog=0xC8E4E8, far=256, sky=0x78BCEC, grass=0x5ABA4A, water=0x4AC0D8, drain=-0.12, exits=[
        *many("on:petal_path_0", (10, 29), "開著紫羅蘭的石徑，走過拱門", "The path lined with violets, past the arch"), *many("on:petal_path_1", (11, 125), "開著蒲公英的石徑", "The path lined with dandelions"), *many("on:petal_path_2", (48, 149), "開著木槿的石徑", "The path lined with hibiscus"),
        S("on:petal_path_3", "level_63", "開著牽牛花的石徑", "The path lined with morning glories"), *many("on:petal_path_4", (90, 186), "開著玫瑰的石徑", "The path lined with roses"), S("on:petal_path_5", "level_178", "開著櫻花的石徑", "The path lined with cherry blossom"), S("on:petal_path_6", "level_224", "開著忍冬的石徑", "The path lined with honeysuckle")])
    L[415] = dict(kind="FOREST", dtype="outdoor_night", fog=0x0E1C3C, far=110, sky=0x04060E, grass=0x2A3A2A, water=0x0A1424, drain=0.08, exits=[*many("on:safe_fork", (39, 60, 77, 469, 901), "岔路走到底，地上有別人留下的腳印", "The far end of a side path, where others have left footprints")])
    L[420] = dict(kind="DESERT", dtype="cycle_fog", fog=0xDCE8F0, far=200, sky=0xC4D8E8, grass=0x8AA08A, water=0x3A6A9A, drain=0.1, exits=[
        E("door", "level_9", "紅木小屋的門", "The door of a redwood cabin", style="dark_wood"), S("storm", "level_790", "在暴風雪裡迷路", "Lose your way in a blizzard", weight=0.25), S("in:gallium_cave", "level_75", "山裡冰洞深處，金屬會流動的地方", "Deep in the ice caves, where the metal runs like water"), S("leap", "level_515", "從山頂跳下去", "Leap from a mountain top")])
    L[421] = dict(kind="POOL", fog=0x100814, far=16, drain=0.3, exits=[S("in:mono_balls", "level_729", "游進只剩一種顏色的球裡", "Swim into the part where every ball is the same colour")])
    L[422] = dict(kind="OCEAN", dtype="cycle", fog=0xA8D0E0, far=230, sky=0x6AB0E4, grass=0x6AAA4A, water=0x1A8AB8, drain=0.04, exits=[
        S("low:50", "level_291", "在深水區一直往下潛", "Keep diving in the deep zone"), S("in:cave_mouth", "level_628", "沉在海底的沙城，門裡一片漆黑的那一棟", "The one house in the sunken sand city whose doorway is pure black"), S("kneel:minecraft.sand", "level_39", "在淺水區睡著", "Fall asleep in the shallows", weight=0.5)])
    L[427] = dict(kind="HOUSE", fog=0x1A0E06, far=54, drain=0.14, exits=[*[E("door", f"level_{n}", "迷宮裡少數打得開的木門", "One of the few wooden doors in the maze that opens", style="wooden") for n in (3, 19, 800, 922)]])
    L[429] = dict(kind="HOUSE", fog=0x4A3844, far=44, drain=0.03, exits=[unknown])
    L[432] = dict(kind="HOUSE", fog=0x14120E, far=36, drain=0.2, exits=[S("touch:basement_white", "level_0", "窗外通常是黑的。找一扇外面是白色的窗", "The windows are usually black. Find one that is white outside")])
    L[434] = dict(kind="HOUSE", fog=0x2A2622, far=36, drain=0.16, exits=[E("door", "back", "公寓的大門", "The front door of the apartment", style="metal")])
    L[436] = dict(kind="OCEAN", dtype="sunset", fog=0xD09AB0, far=256, sky=0xA07AC0, grass=0x6A9A5A, water=0x3A5A9A, drain=-0.02, exits=[
        E("door", "level_5", "碼頭上某家商店的門", "The door of a shop on the pier", style="wooden"), S("low:38", "level_7", "潛進變冷的海水裡", "Dive to where the water turns cold"), *many("far:900", (7, 48, 422), "駕船一直往外海去", "Sail out to sea and do not turn back")])
    L[440] = dict(kind="DESERT", dtype="sky_day", fog=0xF0B878, far=200, sky=0xE4A050, drain=0.22, exits=[E("door", "anywhere", "埋在沙丘裡、受損的鋼門", "A damaged steel door buried in a dune", style="metal")])
    L[442] = dict(kind="FIELD", dtype="overcast", fog=0xB4A8C8, far=210, sky=0xB0A4CC, grass=0x7AA05A, drain=0.06, exits=[S("time:420-240", "anywhere", "忘記自己要去哪裡之後，出口會自己來找你", "Once you forget where you were going, the way out finds you")])
    L[444] = dict(kind="LIMINAL", fog=0x2A2420, far=60, drain=0.2, exits=[E("door", "level_176", "只在某一次變換之後才存在的木門", "A wooden door that only exists after one of the shifts", style="wooden")])
    # ---- 445–500 ----
    L[445] = dict(kind="FOREST", fog=0x06080A, far=52, grass=0x3A5A34, drain=0.18, exits=[S("touch:shining_tree", "level_482", "一棵奇怪而發亮的樹", "A strange tree that shines"), S("in:odd_pool", "level_544", "沉進那座狹小、奇異的水池", "Sink into the small, odd pool"), S("touch:jet_black_tree", "level_864", "一棵黑得看不見的樹", "A tree so black you cannot see it"), S("touch:jet_black_tree", "level_923", "一棵黑得看不見的樹", "A tree so black you cannot see it")])
    L[448] = dict(kind="OCEAN", dtype="moon", fog=0x0E3844, far=230, sky=0x0C4452, grass=0x6A6A4A, water=0x3A6A5E, drain=0.2, exits=[S("touch:cave_mouth", "level_377", "泥質平原裡的洞穴", "A cave in the mud plain"), E("door", "level_155", "監獄裡少數打得開的牢門", "One of the few cell doors that opens", style="metal")])
    L[450] = dict(kind="LIBRARY", fog=0x1C160E, far=48, drain=0.04, exits=[S("touch:stone_door_twin", "level_11", "那兩扇一模一樣的石門。離開以後你不會記得這裡", "The two identical stone doors. You will not remember this place")])
    L[451] = dict(kind="FIELD", dtype="sky_day", fog=0xC4DCF0, far=230, sky=0x78B0EC, grass=0x74B04A, drain=0.02, exits=[S("on:dirt_hatch", "level_3", "花田中間那個大洞的底部", "The bottom of the huge pit in the flower field")])
    L[456] = dict(kind="DARK", dtype="outdoor_night", fog=0x101C30, far=150, sky=0x0A1424, water=0x142A44, drain=0.26, exits=[E("door", "back", "鍋爐房深處，凍傷室裡面的門", "The door inside the freezing room, deep in a boiler room", style="metal")])
    L[458] = dict(kind="HOTEL", fog=0x2A1C10, far=44, drain=0.12, exits=[S("touch:blue_drip_door", "level_255", "天花板滴著藍色油漆的走廊盡頭", "The end of a corridor whose ceiling drips blue paint"), S("touch:occupied_door", "level_189", "上了鎖、刻著「已有人」的廁所門", "A locked restroom door marked OCCUPIED"), S("touch:late_mirror", "level_696", "貼著廁所裡慢半秒的鏡子", "Press against the restroom mirror that lags behind"), S("in:lightless_storage", "level_64", "走進完全黑暗的儲藏室深處", "Walk deep into the pitch-dark storeroom")])
    L[463] = dict(kind="DESERT", dtype="sky_day", fog=0xDCE2E8, far=256, sky=0x6AA4E4, drain=0.1, exits=[S("in:frame_threshold", "anywhere", "廢墟裡沒有門板的門框。通往某個工業層級", "A door frame with no door, inside a ruin. It leads to some industrial level")])
    L[466] = dict(kind="FIELD", dtype="dusk", fog=0x33565E, far=190, sky=0x2C5468, grass=0x3E6A4A, water=0x1A4458, drain=0.16, exits=[S("kneel:ancient_bark", "level_47", "在一棵沒有年輪的老樹旁邊睡著", "Fall asleep beside a tree with no rings"), S("in:cube_hollow", "level_107", "湖灘上半埋在沙裡的混凝土立方體", "A concrete cube half buried in a lake beach"), S("in:lake_cave", "level_302", "湖底的洞穴，直到看不見光", "A cave under a lake, until no light is left")])
    L[469] = dict(kind="FIELD", dtype="sky_day", fog=0xC8DCEC, far=220, sky=0x74ACE8, grass=0x6EA044, drain=0.0, exits=[S("far:450", f"level_{n}", "低著頭一直走，走到路開始重複", "Keep walking with your head down until the road repeats") for n in (10, 125, 237, 369)])
    L[470] = dict(kind="HOUSE", dtype="cycle", fog=0xC8D8E4, far=230, sky=0x7CB0E4, grass=0x7AB85A, drain=-0.05, exits=[E("door", "level_11", "屋子裡那扇寫著「是時候回去了」的門", "The door in the house that says it is time to go back", style="wooden")])
    L[471] = dict(kind="CITY", dtype="outdoor_night", fog=0x9A4C14, far=130, sky=0x8A4210, drain=0.18, exits=[S("on:manhole", "level_34", "路面上的下水道井蓋", "A manhole cover in the road", weight=0.5), S("touch:rusted_sign", "level_9", "試著破壞鏽蝕的標牌", "Try to break one of the rusted signs"), S("fall", "level_78", "從公路上掉下去", "Fall off the highway")])
    L[474] = dict(kind="FOREST", dtype="cycle", fog=0xC4D0DC, far=200, sky=0x8AB4DC, grass=0x5A7A54, drain=0.08, exits=[unknown])
    L[479] = dict(kind="HOSPITAL", fog=0x0C0A06, far=20, drain=0.34, exits=[S("time:240-120", "back", "撐一到兩個小時，它會自己放你走", "Last an hour or two and it lets you go", weight=3), S("time:240-120", "anywhere", "有時候放你去的不是原來的地方", "Sometimes it is not where you came from")])
    L[480] = dict(kind="MALL", fog=0x6A6E70, far=120, drain=0.12, exits=[E("door", "level_122", "某些店面的門會回到商場", "Some shop doors go back to the mall", style="glass", weight=3), E("door", "level_2", "連接商店的走廊，走著走著變成水管通道", "A corridor between shops that turns into pipe tunnels", style="glass")])
    L[481] = dict(kind="INDUSTRIAL", fog=0x1C3C36, far=56, drain=0.24, exits=[E("noclip", "anywhere", "這裡到處都切得出去，只是不知道切去哪", "You can noclip out almost anywhere. You cannot choose where")])
    L[482] = dict(kind="FOREST", dtype="overcast", fog=0x2438A0, far=120, sky=0x2840B0, grass=0x243C84, drain=0.2, exits=[unknown])
    L[483] = dict(kind="FOREST", dtype="overcast", fog=0xE8DCC2, far=120, sky=0xE8DCC2, drain=0.12, exits=[unknown])
    L[484] = dict(kind="LIMINAL", dtype="lit", fog=0xFAFAFA, far=90, drain=0.14, exits=[E("door", "level_287", "比別的門更亮的那一扇", "The door that is brighter than the others", style="white")])
    L[485] = dict(kind="HOUSE", fog=0x0A0608, far=34, drain=0.24, exits=[unknown])
    L[486] = dict(kind="FOREST", dtype="overcast", fog=0x868C7A, far=170, sky=0x80887A, grass=0x74704A, water=0x4A5A2E, drain=0.26, exits=[S("far:500", "level_10", "在森林裡走得夠久，樹會變成田", "Walk the forest long enough and the trees turn into fields")])
    L[490] = dict(kind="SCHOOL", water=0x3AB4AA, fog=0x3A3630, far=60, drain=0.02, exits=[E("door", "level_415", "庭院小徑盡頭的門", "The door at the end of the courtyard path", style="wooden"), S("touch:cursed_painting", "level_186", "觸碰那幅受詛咒的畫", "Touch the cursed painting"), S("touch:organ_pipes", "level_176", "穿過管風琴的琴管", "Pass through the pipes of the organ")])
    L[494] = dict(kind="SCHOOL", dtype="overcast", fog=0xB8A488, far=170, sky=0xC0AE92, grass=0x84765A, water=0x4A463C, drain=0.14, exits=[S("on:mirror_bed", "anywhere", "鏡湖之底。記住", "The bottom of the mirror lake. Remember")])
    L[495] = dict(kind="OCEAN", dtype="gloom", fog=0x343436, far=190, sky=0x2A2A2C, water=0x1A1A1C, drain=0.2, exits=[unknown])
    L[499] = dict(kind="FOREST", dtype="lit", fog=0x26342A, far=100, grass=0x5A8A3A, drain=0.16, exits=[S("in:ceiling_hole", "level_39", "爬過森林天花板上的洞", "Climb through a hole in the forest's ceiling"), S("far:350", "level_62", "穿過某片森林，出來時已經在另一邊", "Pass through a certain forest and come out on the other side"), S("far:350", "level_648", "一條通往沙漠的隧道，回頭就不見了", "A tunnel into a desert. Turn around and it is gone")])
    L[500] = dict(kind="INDUSTRIAL", fog=0x1C2226, far=48, drain=0.1, exits=[E("door", "back", "走廊牆上沒有上鎖的艙門", "An unlocked hatch in a corridor wall", style="metal")])
    return L
