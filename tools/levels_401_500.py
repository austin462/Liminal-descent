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
        S("low", "level_291", "在深水區一直往下潛", "Keep diving in the deep zone"), S("in:cave_mouth", "level_628", "沉在海底的沙城，門裡一片漆黑的那一棟", "The one house in the sunken sand city whose doorway is pure black"), S("kneel:minecraft.sand", "level_39", "在淺水區睡著", "Fall asleep in the shallows", weight=0.5)])
    L[427] = dict(kind="HOUSE", fog=0x1A0E06, far=54, drain=0.14, exits=[*[E("door", f"level_{n}", "迷宮裡少數打得開的木門", "One of the few wooden doors in the maze that opens", style="wooden") for n in (3, 19, 800, 922)]])
    L[429] = dict(kind="HOUSE", fog=0x4A3844, far=44, drain=0.03, exits=[unknown])
    L[432] = dict(kind="HOUSE", fog=0x14120E, far=36, drain=0.2, exits=[S("touch:basement_white", "level_0", "窗外通常是黑的。找一扇外面是白色的窗", "The windows are usually black. Find one that is white outside")])
    L[434] = dict(kind="HOUSE", fog=0x2A2622, far=36, drain=0.16, exits=[E("door", "back", "公寓的大門", "The front door of the apartment", style="metal")])
    L[436] = dict(kind="OCEAN", dtype="sunset", fog=0xD09AB0, far=256, sky=0xA07AC0, grass=0x6A9A5A, water=0x3A5A9A, drain=-0.02, exits=[
        E("door", "level_5", "碼頭上某家商店的門", "The door of a shop on the pier", style="wooden"), S("low", "level_7", "潛進變冷的海水裡", "Dive to where the water turns cold"), *many("far:900", (7, 48, 422), "駕船一直往外海去", "Sail out to sea and do not turn back")])
    L[440] = dict(kind="DESERT", dtype="sky_day", fog=0xF0B878, far=200, sky=0xE4A050, drain=0.22, exits=[E("door", "anywhere", "埋在沙丘裡、受損的鋼門", "A damaged steel door buried in a dune", style="metal")])
    L[442] = dict(kind="FIELD", dtype="overcast", fog=0xB4A8C8, far=210, sky=0xB0A4CC, grass=0x7AA05A, drain=0.06, exits=[S("time:420-240", "anywhere", "忘記自己要去哪裡之後，出口會自己來找你", "Once you forget where you were going, the way out finds you")])
    L[444] = dict(kind="LIMINAL", fog=0x2A2420, far=60, drain=0.2, exits=[E("door", "level_176", "只在某一次變換之後才存在的木門", "A wooden door that only exists after one of the shifts", style="wooden")])
    return L
