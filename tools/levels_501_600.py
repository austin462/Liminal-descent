"""Level 501–600 的設定：照 wikidot 層級頁一條一條寫（沒有頁面的層級不在這裡，維持佔位）。格式同 levels_101_200.py。"""


def build(E, S):
    L = {}

    def many(trigger, ns, zh, en, **k): return [S(trigger, f"level_{n}", zh, en, **k) for n in ns]

    unknown = E("other", "unknown", "沒有任何出口的紀錄", "No exits on record")

    L[502] = dict(kind="CONCRETE", fog=0x0A1018, far=60, drain=0.24, exits=[
        S("near:terminal:6", "level_195", "找一台還開著的終端機，試著連進伺服器。成功的機會很小", "Find a terminal that still works and try to reach the server. It rarely lets you in", weight=0.25), S("low:14", "level_400", "跳進方尖碑周圍的洞", "Drop into the hole around the obelisk")])
    L[505] = dict(kind="INDUSTRIAL", fog=0x14120C, far=54, drain=0.34, exits=[S("on:machine_ramp", "anywhere", "機器核心正下方的斜坡。沒有人知道它通到哪裡", "The ramp directly beneath the core of the machine. Nobody knows where it goes")])
    L[508] = dict(kind="FIELD", dtype="cycle", fog=0xC8C08A, far=80, sky=0x8AB0D0, grass=0x9A9A3A, drain=0.22, exits=[unknown])
    L[510] = dict(kind="LIMINAL", fog=0x1C1C1E, far=36, drain=0.32, exits=[E("door", "level_15", "走廊右邊，有一條會發光的岔路", "On the right-hand side of the corridor, a side passage that glows", style="metal")])
    L[511] = dict(kind="HOSPITAL", dtype="lit", fog=0xC8D4D6, far=80, drain=0.36, exits=[
        E("door", "level_11", "大廳裡的玻璃雙開門", "The glass double doors in the lobby", style="glass"), E("door", "level_109", "門牌上的字讀不通的房門", "A door whose nameplate is gibberish", style="white"),
        S("late:hospital_floor:420", "level_44", "在空蕩的大廳裡待得太久", "Stay too long in one of the vast empty halls", weight=0.4), S("walk:linoleum:180", "level_88", "在同一條長廊裡一直走", "Keep walking down one long corridor", weight=0.4)])
    L[512] = dict(kind="HOUSE", dtype="sky_day", fog=0xC8DCEC, far=170, sky=0x78B0E8, grass=0x6ABA4A, drain=0.1, exits=[S("on:no_texture", "anywhere", "地下室裡，地板還沒寫完的地方", "Where the basement floor was never finished", weight=0.6)])
    L[515] = dict(kind="INDUSTRIAL", dtype="cycle", fog=0xB8CCDC, far=256, sky=0x6AA8E4, grass=0x7AA04A, water=0x3A6A7A, drain=0.02, exits=[
        *[E("door", f"level_{n}", "組裝大樓一樓的電梯", "A lift on the ground floor of the assembly building", style="elevator") for n in (0, 1, 2, 78)]])
    L[520] = dict(kind="WAREHOUSE", dtype="lit", fog=0xB8BCBC, far=120, drain=0.03, exits=[*[E("door", f"level_{n}", "裝卸區北牆的三十扇捲門，每一扇通往不同的地方", "Thirty rolling doors on the north wall of the loading zone, each to a different place", style="metal") for n in (1, 2, 4, 5, 11)], E("door", "anywhere", "還沒登記過的捲門", "A rolling door nobody has logged yet", style="metal")])
    L[522] = dict(kind="INDUSTRIAL", fog=0x101216, far=44, drain=0.26, exits=[E("door", "level_2", "上面亮著 EXIT 的門", "A door under a lit EXIT sign", style="metal"), E("door", "level_3", "上面亮著 EXIT 的門", "A door under a lit EXIT sign", style="metal"), E("door", "level_11", "還會動的電梯", "A lift that still runs", style="elevator", weight=0.5)])
    L[532] = dict(kind="LIMINAL", dtype="gloom", fog=0x2A2826, far=90, drain=0.3, exits=[
        E("door", "level_78", "刻著星星的門", "The door marked with a star", style="metal"), E("door", "level_117", "刻著書的門", "The door marked with a book", style="dark_wood"), E("door", "level_112", "刻著打叉大腦的門", "The door marked with a crossed-out brain", style="white"),
        E("door", "level_584", "刻著十字的門", "The door marked with a cross", style="rusty"), E("door", "level_155", "刻著火花的門", "The door marked with a spark", style="blue"), E("door", "level_404", "沒有任何記號的門", "The door with no mark at all", style="wooden")])
    L[540] = dict(kind="MALL", dtype="lit", fog=0xB8C4A0, far=90, grass=0x5AA03A, water=0x3A8A7A, drain=0.28, exits=[E("door", "level_990", "禮品店後面那扇亮著 EXIT 的綠門", "The green EXIT door at the back of the gift shop", style="metal")])
    L[544] = dict(kind="FOREST", dtype="luminous", fog=0xF0E8C4, far=230, sky=0xF4DC9C, grass=0x7AB04A, water=0x4A8A7A, drain=0.12, exits=[
        E("door", "level_162", "一排古老的石拱門底下", "At the bottom of a row of old stone arches", style="wooden"), S("on:rust_hatch", "level_170", "水泥峭壁裡，掛著鎖的鐵艙口", "The padlocked hatch inside a concrete cliff"), E("door", "level_834", "半埋的水泥箱涵盡頭", "The far end of a half-buried culvert", style="metal"),
        E("door", "level_299", "&c扭曲的鐵樓梯上的防火門。單向，而且致命", "&cThe fire door on a twisted steel stair. One way, and deadly", style="rusty", weight=0.4), S("touch:opal_rock", "level_350", "貼著會變色的巨岩", "Press against the boulder that changes colour", weight=0.4), S("touch:clock_dial", "level_246", "爬滿藤蔓的鐘樓", "The clock tower buried in vines", weight=0.5)])
    L[550] = dict(kind="CITY", dtype="overcast", fog=0xA8A8A8, far=100, sky=0xC8C8C8, grass=0x7A7A7A, drain=0.34, exits=[S("in:film_manhole", "anywhere", "有人在聊天室裡說過：跳進窨井口", "Someone in the chat room said it once: jump into the manhole")])
    L[554] = dict(kind="INDUSTRIAL", fog=0x140A08, far=36, drain=0.4, exits=[E("door", "anywhere", "等它玩膩了，牆上會多出一扇門", "When it grows bored, a door appears in the wall", style="metal")])
    L[555] = dict(kind="FOREST", dtype="moon", fog=0x04040A, far=70, sky=0x000004, grass=0x26302A, drain=0.4, exits=[unknown])
    L[557] = dict(kind="SNOW", dtype="overcast", fog=0xE8EEF2, far=26, sky=0xE8EEF2, drain=0.1, exits=[S("touch:globe_glass", "level_195", "摸到世界的邊緣：一面會反光的玻璃", "Touch the edge of the world: a wall of reflecting glass", weight=2), S("touch:globe_glass", "level_365", "摸到世界的邊緣", "Touch the edge of the world", weight=2), S("touch:globe_glass", "level_725", "摸到世界的邊緣", "Touch the edge of the world", weight=2)])
    L[559] = dict(kind="FIELD", dtype="overcast", fog=0x3A5A8A, far=150, sky=0x2A4470, grass=0x4A6A7A, water=0x3A9AD8, drain=0.3, exits=[unknown])
    L[563] = dict(kind="FOREST", dtype="sky_day", fog=0xC8E0EC, far=220, sky=0x7ABCEC, grass=0x6AB04A, drain=0.06, exits=[
        E("door", "level_11", "路的左邊，摩天大樓的玻璃門", "The glass doors of the towers on the left of the road", style="glass"), S("far:1600", "level_10", "一直往前走。走很遠很遠", "Keep going down the road. Very, very far"), E("door", "level_280", "路邊偶爾會有的一間茅屋", "A thatched hut that sometimes stands by the road", style="wooden")])
    L[566] = dict(kind="INDUSTRIAL", dtype="overcast", fog=0xA8A49A, far=230, sky=0xB4B0A8, grass=0x9A8E5A, drain=0.16, exits=[
        E("door", "level_522", "廠房底下的金屬門", "A metal door beneath the factory", style="metal"), E("door", "level_123", "廠房底下的生鏽鐵門", "A rusted door beneath the factory", style="rusty"), E("door", "level_56", "廠房底下的白門", "A white door beneath the factory", style="white"), E("door", "level_150", "廠房底下的藍門", "A blue door beneath the factory", style="blue")])
    L[571] = dict(kind="HOSPITAL", fog=0x2A3436, far=56, water=0x1A2A2A, drain=0.32, exits=[E("door", "level_511", "五樓黑霧裡的鐵門", "The iron door in the black fog on the fifth floor", style="metal")])
    L[580] = dict(kind="OCEAN", dtype="overcast", fog=0xC4D0D4, far=110, sky=0xCCD6DA, grass=0x7A9A6A, water=0x5A8A9A, drain=0.14, exits=[S("low:44", "anywhere", "游開小島，潛到琉璃般的水面底下，穿過去", "Swim away from the island, dive under the glassy sea and go through")])
    L[586] = dict(kind="DARK", dtype="lit", fog=0x000000, far=130, sky=0x000000, drain=0.26, exits=[unknown])
    L[587] = dict(kind="FOREST", dtype="cycle", fog=0xB4C8C0, far=150, sky=0x7AB0D8, grass=0x5A9A4A, drain=-0.06, exits=[S("far:600", "level_48", "離開樹屋，一直往森林深處走", "Leave the treehouse and keep walking into the forest")])
    L[588] = dict(kind="POOL", dtype="sunset", fog=0xF0B0A8, far=220, sky=0xF0A0A8, grass=0xE89AA8, water=0xB08AE0, drain=-0.02, exits=[
        S("kneel:cloud_pillow", "level_37", "睡在金字塔頂端的那張床上", "Sleep on the bed at the top of the pyramid"), E("noclip", "level_220", "切進結構體的牆裡", "Noclip into the walls of a structure"), S("in:blue_silk", "level_299", "藍色的絲綢簾子後面", "Behind a curtain of blue silk"), S("swim", "level_371", "泡在池子裡，不要起來", "Soak in one of the pools and do not get out")])
    L[595] = dict(kind="FOREST", dtype="moon", fog=0x1A2436, far=190, sky=0x0A1020, grass=0x3A5A3A, water=0x1A2E4A, drain=0.2, exits=[
        E("door", "level_103", "大壩側面的防水門", "The watertight door in the side of the dam", style="metal"), E("door", "level_650", "森林裡標著「波維塔」的對開門", "The double doors in the forest marked 'Poveta'", style="rusty"), S("walk:minecraft.mud:90", "level_39", "沿著森林裡的泥路一直走", "Follow the dirt road through the forest"), S("low:80", "level_422", "潛進湖裡", "Dive into the lake", weight=0.4),
        S("in:shopping_cart", "level_657", "坐進小島上的購物車", "Climb into a shopping cart on one of the islands"), S("in:faint_mirror", "level_365", "小島上的鏡子", "A mirror standing on one of the islands"), S("low:8", "anywhere", "走進森林盡頭的藍色通道", "Step into the Blue Channel beyond the forest")])
    L[598] = dict(kind="CONCRETE", dtype="lit", fog=0xC8E4F0, far=90, water=0x3AA0C8, drain=0.4, exits=[
        S("swim", "level_7", "洞裡天然的水池", "One of the natural pools in the cave"), S("swim", "level_37", "洞裡天然的水池", "One of the natural pools in the cave"), E("door", "level_11_3", "閃著紅光的房子", "The building that flashes red", style="rusty"), S("in:ship_hatch", "level_711", "卡在玻璃裡的船骸", "The shipwreck stuck in the glass"),
        S("on:gallium", "level_75", "一灘會流動的金屬", "A puddle of liquid metal"), S("touch:turquoise_crystal", "level_197", "綠松石色的水晶", "The turquoise crystal"), S("touch:maze_mirror", "level_260", "像極光一樣綠的光", "The light that is green like an aurora"), S("sit:seat_blue:8", "level_399", "一輛被玻璃凍住的巴士", "A bus frozen in the glass")])
    L[599] = dict(kind="DARK", dtype="outdoor_stars", fog=0x02040C, far=256, sky=0x000004, drain=0.18, exits=[unknown])
    L[600] = dict(kind="CITY", dtype="overcast", fog=0xC4CCD0, far=240, sky=0xB4C4D0, grass=0x6A9A5A, water=0x4A7A9A, drain=0.14, exits=[E("door", "anywhere", "城裡某棟空屋最裡面的玻璃門", "The glass door at the back of one of the empty buildings", style="glass"), S("time:900-600", "anywhere", "在森林裡走著走著，就不在那裡了", "Walk the forest long enough and you are no longer in it", weight=0.4)])
    return L
