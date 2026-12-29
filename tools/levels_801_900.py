"""Level 801–900 的環境與出口。"""


def build(E, S):
    L = {}
    unknown = E("other", "unknown", "沒有任何出口的紀錄", "No exits on record")
    L[801] = dict(kind="CITY", dtype="sky_day", fog=0xC8D8E6, far=190, sky=0x9CC0E0, grass=0x5C9E3E, drain=0.35, exits=[unknown])
    L[807] = dict(kind="FOREST", dtype="cycle", fog=0xC4CCBC, far=170, sky=0xA8C0D0, grass=0x6A8A3A, water=0x4A8A9A, drain=-0.05, exits=[
        S("touch:baobab_bark", "back", "碰一棵猴麵包樹：回到你來的地方", "Touch a baobab tree: back to where you came from", weight=5), S("touch:baobab_bark", "level_182", "如果 Level 16 那時候不是雨林，猴麵包樹會把你送到 Level 182", "If Level 16 is not in its rainforest state, the baobab sends you to Level 182", weight=2)])
    L[808] = dict(kind="CITY", dtype="sunset", fog=0x5A1E5E, far=256, sky=0x3A1452, water=0x2A6AE0, drain=0.0, exits=[E("door", "anywhere", "日落城市裡標著「中轉處」的地鐵站，搭車去 Level C-61", "The subway station marked TRANSFER in Sunset City: the train to Level C-61", style="elevator")])
    L[811] = dict(kind="FIELD", dtype="cycle", fog=0xC8D4DC, far=256, sky=0x8AB4DC, grass=0x7A9A4A, water=0x4A7AA8, drain=0.05, exits=[
        S("near:rust_figure:3", "level_817", "跟著山洞裡指向前方的鏽人走：龍骷峰", "Follow the rusted figures pointing the way in the cave: the Dragon Skull Peak"), S("low:24", "level_170", "伊卡洛斯附近的坑洞，據說通往 Level 170", "The pits near Icarus are said to lead to Level 170"),
        S("swim:0-54", "level_466", "潛進岡尼爾周圍的河，從 Level 466 的湖裡浮出來", "Dive into the river around Gungnir and surface in the lake of Level 466")])
    L[812] = dict(kind="DESERT", dtype="overcast", fog=0xC6D0CC, far=230, sky=0xA8C4C8, drain=0.2, exits=[S("low:20", "anywhere", "找到這一層的邊緣，從邊緣跳出去：藍色通道", "Find the edge of the level and jump off it: the Blue Channel")])
    L[813] = dict(kind="SNOW", dtype="overcast", fog=0x8C8678, far=200, sky=0x8A8274, grass=0x7A8068, water=0x4A5058, drain=0.15, exits=[
        S("on:arch_ember", "level_11", "海岸上的大理石拱門，底下的地會發出溫暖的橙光", "The marble arch on the coast, over ground with a warm orange glow", weight=3), S("on:arch_ember", "anywhere", "內陸的拱門通往哪裡，沒有人知道", "Nobody knows where the inland arches lead", weight=1)])
    L[817] = dict(kind="DESERT", dtype="outdoor_day", fog=0xE6D8B8, far=230, sky=0x9CC4E4, drain=0.05, exits=[
        S("touch:scrap_wall", "level_1", "垃圾場的金屬牆：切出去可能會到 Level 1", "The metal walls of the scrapyard: noclip and you may reach Level 1", weight=3), S("walk:asphalt:90", "level_9", "沿著裂開的高速公路一直走到盡頭", "Walk the broken highway to its end"),
        S("near:fire_salt_ore:4", "level_797", "龍骷峰的洞穴深處", "Deep in the caves of the Dragon Skull Peak", weight=6), S("near:fire_salt_ore:4", "level_75", "龍骷峰的洞穴，極少數時候", "The caves of the Dragon Skull Peak, very rarely", weight=1)])
    L[822] = dict(kind="FOREST", dtype="outdoor_night", fog=0x0A0C12, far=90, sky=0x07080D, grass=0x33452C, drain=0.35, exits=[S("walk:wet_asphalt:150", "level_11", "沿著公路一直走。遠處那點微弱的光，是一座無垠的城市", "Keep to the road. The faint light ahead is a boundless city")])
    L[825] = dict(kind="FIELD", dtype="cycle", fog=0xE6D2A8, far=230, sky=0x8CB8DC, grass=0x86A83C, water=0x4A86B0, drain=-0.4, exits=[S("time:360-300", "anywhere", "待到天空覺得你該走了。所有有天空的層級都有可能", "Stay until the sky decides you should go. Any level with a sky may be next")])
    L[826] = dict(kind="DARK", dtype="lit", fog=0x0A0A0A, far=150, sky=0x020202, drain=0.4, exits=[S("time:480-240", "back", "這是一場夢。睡夠六到八個小時，你就會在原來的地方醒來", "This is a dream. After six to eight hours you wake where you fell asleep"), S("low:12", "anywhere", "掉進巨手下面的坑裡。沒有人知道會怎樣", "Fall into the pit below the great hand. Nobody knows what happens then")])
    L[827] = dict(kind="OCEAN", dtype="moonsea", fog=0x3A4866, far=180, sky=0x2A3654, water=0x2E5A86, drain=0.15, exits=[
        *[S("kneel:beach_sheet_yellow", f"level_{n}", f"在黃色的床上睡著（蹲下）：可能到 Level {n}", f"Fall asleep (crouch) on a yellow bed: perhaps Level {n}", weight=3) for n in (48, 72, 100, 134, 149, 201, 303, 436, 994)],
        *[S("kneel:beach_sheet_red", f"level_{n}", f"在紅色的床上睡著（蹲下）：可能到 Level {n}，都比較危險", f"Fall asleep (crouch) on a red bed: perhaps Level {n}, all of them worse", weight=2) for n in (127, 141, 187, 368, 440, 854, 966)]])
    L[828] = dict(kind="CONCRETE", dtype="lit", fog=0x9A7C54, far=48, sky=0x9A7C54, drain=-0.5, exits=[
        S("touch:pine_wardrobe", "level_11", "從同一個衣櫃出去", "Leave through the same wardrobe"), E("noclip", "level_18", "硬要切出去的話", "If you insist on nocliping"), E("noclip", "level_63", "硬要切出去的話", "If you insist on nocliping")])
    L[831] = dict(kind="INDUSTRIAL", dtype="gloom", fog=0x14120F, far=70, sky=0x14120F, drain=0.35, exits=[E("door", "back", "走廊盡頭有出口標誌的門，通往你進來的地方", "The door with an exit sign at the end of the corridor, to where you came in", style="metal", weight=3), E("door", "level_817", "同一扇門，也可能是 Level 817 公路旁的地堡", "The same door may be the bunker by the highway in Level 817", style="metal", weight=2)])
    L[834] = dict(kind="INDUSTRIAL", dtype="overcast", fog=0x5A636C, far=110, sky=0x5A636C, drain=0.55, exits=[
        *[E("door", f"level_{n}", "平台上的金屬逃生門。看到就快跑，它隨時會被吹走", "A metal fire door on a landing. Run when you see one: the wind can take it at any time", style="metal", weight=2) for n in (54, 92, 280)]])
    L[841] = dict(kind="CONCRETE", dtype="archive", fog=0x120C08, far=80, sky=0x120C08, drain=0.3, exits=[
        S("time:260-200", "anywhere", "談話聲夠多的時候，你會很自然地離開", "When there has been enough humming talk, you leave quite naturally"), S("use:marble_switch", "anywhere", "關掉開關，從他們為黑暗勇士準備的門離開", "Turn off the switch and leave by the door they keep for the brave in the dark")])
    L[848] = dict(kind="MALL", dtype="archive", fog=0x2A1410, far=130, sky=0x2A1410, drain=0.15, exits=[E("door", "level_847", "後台的玻璃門", "The glass door backstage", style="glass"), S("on:pink_step", "level_849", "走下後台的粉紅色樓梯", "Walk down the pink stairs backstage")])
    L[850] = dict(kind="FOREST", dtype="outdoor_night", fog=0x04070A, far=100, sky=0x030508, grass=0x2E7A38, drain=0.45, exits=[S("on:minecraft.podzol", "level_273", "在小徑的死胡同向左走", "Turn left at a dead end of the trail")])
    L[852] = dict(kind="MALL", dtype="bright", fog=0xD8C4B4, far=110, sky=0xD8C4B4, drain=0.25, exits=[
        S("near:promo_rack:5", "level_1", "找到促銷層，拿兩瓶杏仁水", "Find the promotion floor and take two bottles of almond water"), S("kneel:teal_lift_door", "level_853", "從電梯的地板切出去（在電梯角落蹲下）", "Noclip through the floor of the lift (crouch in its corner)")])
    L[853] = dict(kind="CONCRETE", dtype="archive", fog=0x5A6450, far=52, sky=0x5A6450, drain=0.6, exits=[
        E("door", "level_854", "門楣上刻著 351 的門", "The door under a panel reading 351", style="wooden"), S("walk:rot_carpet:260", "level_0", "一直跟著遠處的微光走", "Keep following the small light far ahead", weight=1)])
    L[854] = dict(kind="HOUSE", dtype="gloom", fog=0x1C0E08, far=60, sky=0x160A06, drain=0.65, exits=[
        E("door", "level_855", "底層的房屋前門", "The front door on the ground floor", style="dark_wood"), S("kneel:clay_red_brick", "level_902", "在壁爐前蹲下，切進去", "Crouch at the fireplace and noclip in"), S("near:the_woman:2", "level_217", "「女人」逃走時緊跟著她", "Stay right behind the Woman when she flees")])
    L[859] = dict(kind="CITY", dtype="bright", fog=0xCADCE8, far=140, sky=0xA8CCE8, drain=0.0, exits=[
        E("door", "level_4", "一扇白色的門", "A white door", style="white"), S("low:6", "level_8", "地板上的大洞", "The large hole in the floor"), S("touch:yellow_glow", "level_0", "碰一扇發著黃光的窗戶", "Touch a window that glows yellow")])
    L[864] = dict(kind="DESERT", dtype="sunset", fog=0xD8A878, far=230, sky=0xC88A6A, drain=0.0, exits=[
        S("on:minecraft.sand", "level_50", "跳到路邊：沙漠", "Jump to the roadside: desert"), S("on:minecraft.red_sand", "level_125", "跳到路邊：立著 66 號公路牌的地方", "Jump to the roadside: by the Route 66 sign"),
        S("on:minecraft.black_concrete_powder", "level_69", "跳到路邊：天全黑、車燈照出濃霧的地方", "Jump to the roadside: where it is black and the headlights show fog"), S("on:minecraft.terracotta", "level_80", "跳到路邊：遠處有雪山的沙漠", "Jump to the roadside: desert with snowy mountains far off"),
        S("on:void_sand", "level_812", "跳到路邊：有峽谷和廢車的地方，廢墟之路", "Jump to the roadside: canyons and stuck cars, the Road of Ruins"), S("sit:seat_blue:25", "level_238", "在駕駛座上睡著（極少數）", "Fall asleep in the driver's seat (very rarely)", weight=1)])
    L[876] = dict(kind="FIELD", dtype="overcast", fog=0xC0C8C4, far=130, sky=0xC4CCCC, grass=0x5C8A34, water=0x5A6A5E, drain=0.1, exits=[S("walk:asphalt:220", "level_445", "在小徑上遊蕩很長一段路", "Wander the paths for a long way")])
    L[878] = dict(kind="FIELD", dtype="sky_day", fog=0xD0E0EC, far=256, sky=0x7CB4EC, grass=0x9CA84C, water=0x4A6A7A, drain=-0.2, exits=[S("swim", "level_303", "帶著離開的念頭，把自己浸到河水裡", "Lower yourself into the river, meaning to leave")])
    L[888] = dict(kind="FOREST", dtype="overcast", fog=0xA8AEB2, far=80, sky=0xA0A6AA, drain=0.35, exits=[
        S("near:light_helix:4", "level_11", "接觸天外存在之後，會在別的地方醒來", "After contact with the Being Beyond the Sky you wake elsewhere", weight=3), S("near:light_helix:4", "level_974", "接觸天外存在之後，偶爾會是 Level 974", "After contact with the Being Beyond the Sky, sometimes Level 974", weight=1),
        E("other", "unknown", "據說殺死把你當獵物的負蚤織工，會切入 Level 63", "It is said that killing a flea-bearing weaver that hunts you takes you to Level 63")])
    L[890] = dict(kind="CITY", dtype="sky_day", fog=0xF4DCE0, far=200, sky=0xA0D0F0, grass=0x6AB04A, water=0x5AB4D0, drain=0.1, exits=[
        E("door", "level_448", "紀念品店裡標著「出口」的門", "The door marked EXIT in a souvenir shop", style="metal"), S("touch:mall_mural", "level_122", "切進寫著「商場」的彩色牆", "Noclip into the coloured wall that reads MALL")])
    L[899] = dict(kind="FIELD", dtype="outdoor_stars", fog=0x14102A, far=256, sky=0x0E0A20, grass=0x4A8A6A, water=0x3A6AAA, drain=-0.3, exits=[S("near:keeper_karl:3", "back", "跟管理員卡爾說你不能留下，她會帶你走回去", "Tell Karl the keeper that you cannot stay, and she walks you back", weight=3)])
    L[900] = dict(kind="MALL", dtype="bright", fog=0xDCD4E0, far=130, sky=0xDCD4E0, drain=-0.05, exits=[S("kneel:old_mattress", "level_11", "店後面的巷子裡，在那張髒床墊上睡一覺（蹲下）", "Sleep on the dirty mattress in the alley behind the store (crouch)")])
    return L
