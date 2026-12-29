"""Level 601–700 的設定：照 wikidot 層級頁一條一條寫（沒有頁面的層級不在這裡，維持佔位）。格式同 levels_501_600.py。"""


def build(E, S):
    L = {}

    unknown = E("other", "unknown", "沒有任何出口的紀錄", "No exits on record")

    L[601] = dict(kind="LIBRARY", dtype="lit", fog=0xE8DCC0, far=120, drain=0.3, exits=[E("door", "anywhere", "偽現實：書架中間長出一間你認得的房間。那扇門有時候是真的", "A false reality: a room you recognise, grown between the shelves. Sometimes its door is real", style="wooden")])
    L[602] = dict(kind="DESERT", dtype="sky_day", fog=0xC8DCF0, far=256, sky=0x4A90E0, drain=0.12, exits=[S("on:rust_hatch", "level_688", "鹽灘上唯一一塊岩石，頂上有一扇活板門", "The trapdoor on top of the only rock in the salt flat")])
    L[603] = dict(kind="FIELD", dtype="outdoor_day", fog=0xC8C4B4, far=230, sky=0xB0C0CC, grass=0x6A9A3E, drain=0.16, exits=[unknown])
    L[605] = dict(kind="DESERT", dtype="void", fog=0x040406, far=150, sky=0x000002, drain=0.1, exits=[unknown])
    L[606] = dict(kind="DARK", fog=0x0A0A0E, far=40, sky=0x0A0A0E, drain=0.3, exits=[
        S("far:300", "level_0", "一直往黑暗裡走。關於這裡的紀錄，都是在 Level 0 到 Level 8 的屍體身上找到的", "Keep walking into the dark. Every record of this place was found on a body somewhere between Level 0 and Level 8"), S("far:300", "level_8", "一直往黑暗裡走", "Keep walking into the dark")])
    L[607] = dict(kind="CONCRETE", dtype="overcast", fog=0xB4BABC, far=230, sky=0xB8C0C4, grass=0x7A8A52, drain=0.12, exits=[
        E("door", "level_76", "圍籬內生鏽的金屬拱門。所有人都說不准用它", "The rusting metal arch inside the fence. Everyone says it must never be used", style="rusty"), E("door", "level_77", "圍籬內生鏽的金屬拱門", "The rusting metal arch inside the fence", style="rusty")])
    L[608] = dict(kind="MALL", dtype="lit", fog=0xB0AEA4, far=130, drain=-0.02, exits=[
        *[E("door", f"level_{n}", "圓形車庫裡，沒有停車、發著白光的車位", "An empty roundhouse berth that shines white", style="white") for n in (566, 797)],
        *[E("door", f"level_{n}", "走廊上掛著 QR 碼的藍門", "A blue door in the corridor with a QR code beside it", style="blue") for n in (153, 284, 699)], *[E("door", f"level_{n}", "走廊上掛著 QR 碼的普通木門", "An ordinary wooden door in the corridor with a QR code beside it", style="wooden") for n in (374, 402)]])
    L[609] = dict(kind="HOUSE", dtype="overcast", fog=0x4A3E34, far=70, sky=0xA8A498, grass=0x7A8A4A, drain=0.3, exits=[
        E("door", "level_165", "一樓餐廳裡的大門", "The great door in the ground-floor dining room", style="dark_wood"), E("door", "level_486", "外牆上的門，或者打破一扇窗", "A door in the outer wall, or a broken window", style="white"), S("on:blue_channel", "anywhere", "跳進二樓地板的洞：藍色通道", "Drop through the hole in the second floor: the Blue Channel", weight=0.5)])
    L[610] = dict(kind="DARK", fog=0x000000, far=14, drain=0.42, exits=[S("use:right_switch", "anywhere", "整面牆都是開關，只有一個是對的。仔細看，它有一點不一樣", "The walls are nothing but switches and only one is right. Look closely, it is not quite the same")])
    L[611] = dict(kind="INDUSTRIAL", fog=0x2A1408, far=44, drain=0.42, exits=[*[S("in:exit_halo", f"level_{n}", "不穩定的地方會發出一圈光。走進去", "Unstable spots give off a halo. Step in") for n in (11, 566, 817)], S("in:exit_halo", "anywhere", "不穩定的地方會發出一圈光", "Unstable spots give off a halo", weight=0.6)])
    L[612] = dict(kind="DESERT", dtype="dusk", fog=0xC89468, far=230, sky=0xE0A878, drain=-0.04, exits=[
        E("door", "level_153", "半埋在黑沙裡、深棕色的高門", "A tall dark-brown door half buried in the black sand", style="dark_wood"), E("door", "level_89", "雕著花的櫻桃木門", "A carved cherrywood door", style="wooden"), E("door", "anywhere", "其他半埋在沙裡的門", "Any other door half buried in the sand", style="white", weight=0.6), E("door", "anywhere", "其他半埋在沙裡的門", "Any other door half buried in the sand", style="blue", weight=0.6)])
    L[613] = dict(kind="FOREST", dtype="overcast", fog=0xB4B494, far=56, sky=0xC8C8A8, grass=0x6A7A3A, water=0x6A5A34, drain=0.28, exits=[S("kneel:minecraft.mud", "anywhere", "跪進淤泥裡，讓沼澤托住你", "Kneel in the mud and let the swamp hold you")])
    L[614] = dict(kind="FOREST", dtype="outdoor_day", fog=0xC4DCE8, far=250, sky=0x5AA0E8, grass=0x5AA83E, water=0x3A8AA0, drain=-0.04, exits=[S("touch:dread_tablet", "level_699", "中央山丘上那塊讓人不敢靠近的石碑：走進它的正中央", "The dreadful stone tablet on the central hill: walk into the middle of it")])
    L[621] = dict(kind="OFFICE", dtype="lit", fog=0xC4C8B0, far=70, drain=0.3, exits=[E("door", "back", "起點的那扇門。其他門全都是噴上去的", "The door where you started. Every other door is spray paint", style="wooden")])
    L[626] = dict(kind="SNOW", dtype="overcast", fog=0xB8BCC4, far=250, sky=0xA8ACB6, water=0x08080C, drain=0.28, exits=[
        S("swim", "anywhere", "穿過圍牆東南邊的圓洞，把自己整個沉進黑色的海裡十秒", "Go through the round hole in the south-east wall and sink into the black sea for ten seconds"), S("use:name_machine", "anywhere", "塔頂的機器：把你的全名交給它", "The machine at the top of the tower: give it your full name")])
    L[628] = dict(kind="OCEAN", dtype="moonsea", fog=0x8A90D8, far=250, sky=0x4A58B0, water=0x6ABCE0, drain=-0.05, exits=[
        S("on:ferry_deck", "level_777", "登上船，睡一覺", "Board the ship and fall asleep", weight=2), S("far:140", "level_777", "從小島走進大海，走過淺灘就回不去了", "Walk off the small island into the sea. Past the shallows there is no way back"), S("late:periwinkle_sand:300", "anywhere", "在沙灘上睡著", "Fall asleep on the sand", weight=0.5)])
    L[635] = dict(kind="LIMINAL", dtype="outdoor_stars", fog=0x0A1440, far=230, sky=0x081038, grass=0x2A4A9A, drain=0.2, exits=[
        S("in:isle_painting", "anywhere", "跳進飄在島外的油畫", "Jump into a painting that floats off the edge of an island"), S("kneel:noct_quartz", "level_48", "打破石英柱，把自己埋進碎屑裡", "Bury yourself in the dust of a broken quartz pillar", weight=0.6), S("fall", "level_9", "&c掉進島和島之間的天空", "&cFall into the sky between the islands")])
    L[638] = dict(kind="CONCRETE", dtype="overcast", fog=0xA4A8AC, far=60, sky=0xA4A8AC, drain=0.46, exits=[unknown])
    L[644] = dict(kind="LIMINAL", dtype="gloom", fog=0xC8C8C4, far=90, sky=0xC8C8C4, grass=0x8A9A7A, drain=0.3, exits=[unknown])
    L[648] = dict(kind="DESERT", dtype="overcast", fog=0xB0ACBC, far=170, sky=0xB4B0C0, grass=0x7A9A52, drain=0.08, exits=[S("in:person_hole", "anywhere", "沙地上剛好容得下一個人的坑。當地人不想冒險", "A pit in the sand, just the size of one person. The locals will not risk it")])
    L[650] = dict(kind="FOREST", dtype="cycle", fog=0x9AB0AC, far=130, sky=0x8AB4CC, grass=0x4A7A44, drain=0.16, exits=[unknown])
    L[654] = dict(kind="INDUSTRIAL", dtype="lit", fog=0x9AA0A6, far=90, drain=0.02, exits=[E("door", "back", "原路返回", "Go back the way you came", style="metal"), S("in:cave_mouth", "anywhere", "地板上的裂縫", "The cracks in the floor", weight=0.6)])
    L[657] = dict(kind="OCEAN", dtype="sky_day", fog=0xA8D0F4, far=256, sky=0x3A88EC, grass=0x5AB03A, water=0x3A9ACC, drain=-0.08, exits=[S("use:shopping_cart", "anywhere", "陪它坐一會兒，再推它一把", "Keep it company for a while, then give it a push")])
    L[665] = dict(kind="SNOW", dtype="cycle", fog=0xC4CCD8, far=140, sky=0x9AB0CC, grass=0x7A8A5A, drain=0.22, exits=[S("far:900", "level_129", "沿著馬路走很久很久", "Follow the road for a very long time"), S("walk:wet_asphalt:20", "level_172", "雪開始消失的路段", "Where the snow begins to disappear")])
    L[666] = dict(kind="DESERT", dtype="sunset", fog=0xE87A34, far=130, sky=0xF08C40, drain=0.46, exits=[S("kneel:hell_mat", "level_60", "山魔王儀式：跪在寫著「歡迎來到地獄」的墊子上，活著把它做完", "The Mountain King ritual: kneel on the mat that says WELCOME TO HELL and finish it alive")])
    L[667] = dict(kind="CITY", dtype="luminous", fog=0xC8B8E0, far=230, sky=0xB8C8F0, grass=0x4A9A4A, water=0x2A6A9A, drain=0.24, exits=[
        S("touch:viscera", "level_611", "牛排店的後廚，塗滿鮮血的那面牆", "The steakhouse kitchen, the wall painted with blood"), S("kneel:periwinkle_sand", "level_628", "荒廢的球裡，防腐層底下的紫花沙", "The purple sand beneath the preservative layer of a derelict sphere"),
        E("door", "level_277", "四聯尖塔裡，門牌寫著 277 的員工休息室", "The staff room numbered 277 in the four-spired tower", style="white"), S("use:yellow_cup", "anywhere", "照順序喝完三杯咖啡，然後睡著", "Drink three coffees in the right order, then fall asleep", weight=0.6)])
    L[668] = dict(kind="HOSPITAL", dtype="lit", fog=0xD8D8D8, far=250, sky=0xF0F0F0, drain=0.22, exits=[S("on:minecraft.bamboo_mosaic", "anywhere", "驗光機的視孔裡，小路盡頭那顆有顏色的熱氣球", "Inside the eyepiece: the coloured balloon at the end of the path")])
    L[669] = dict(kind="INDUSTRIAL", fog=0x140C06, far=40, drain=0.34, exits=[unknown])
    L[676] = dict(kind="DARK", fog=0x0A0608, far=24, drain=0.4, exits=[E("door", "back", "從外面上鎖的門", "The door that locks from the outside", style="metal"), S("use:stitched_flesh", "anywhere", "十八級臺階底下：把它縫起來。不要出聲", "Eighteen steps down: sew it shut. Make no sound")])
    L[677] = dict(kind="LIMINAL", fog=0x2A1014, far=90, drain=0.34, exits=[S("late:inner_wall:150", "back", "溫柔一點。它最終會離開的", "Be gentle. It will leave in the end")])
    L[678] = dict(kind="FIELD", dtype="sunset", fog=0xD8A878, far=200, sky=0xE8B488, grass=0x6A8A42, drain=0.2, exits=[
        E("door", "level_165", "鐵絲網圍籬的主門", "The main gate in the wire fence", style="metal"), E("door", "level_105", "進出教堂的時候，極小的機率", "Entering or leaving the chapel, very rarely", style="wooden"), S("late:minecraft.grass_block:900", "level_910", "被困在「關機」事件裡", "Get caught in a Shutdown", weight=0.4)])
    L[682] = dict(kind="FOREST", dtype="gloom", fog=0x5A605E, far=80, sky=0x6A706E, grass=0x5A6250, drain=0.38, exits=[S("touch:grey_treehole", "level_47", "鑽進灰樹的樹洞，再出來。聽說已經失效了", "Climb into a hollow grey tree and come out again. They say it no longer works")])
    L[683] = dict(kind="HOUSE", fog=0x020202, far=10, drain=0.42, exits=[E("door", "back", "進來的那扇門。你一沒看著，它就換位置", "The door you came in by. It moves whenever you look away", style="metal")])
    L[684] = dict(kind="OFFICE", dtype="cycle", fog=0xC8D0D4, far=230, sky=0x90BCE4, grass=0x6A9A4A, drain=0.12, exits=[E("door", "anywhere", "東側兩部嘎吱作響的電梯", "The two creaking lifts on the east side", style="elevator"), E("door", "back", "東側兩部嘎吱作響的電梯", "The two creaking lifts on the east side", style="elevator")])
    L[688] = dict(kind="CONCRETE", dtype="overcast", fog=0x5A646A, far=110, sky=0xA8B4BC, water=0x3A5A6A, drain=-0.02, exits=[
        S("on:minecraft.yellow_bed", "level_827", "爬上地表：海邊那張黃色的床。睡一覺", "Climb to the surface: the yellow bed by the sea. Sleep in it"), S("on:rust_hatch", "level_602", "地表岩石上的活板門", "The trapdoor in the rocks on the surface")])
    L[695] = dict(kind="CITY", dtype="gloom", fog=0x4A5468, far=30, sky=0x3A445A, grass=0x4A5A42, drain=0.18, exits=[
        S("in:silk_car_body", "level_11", "攔下一輛絲光體，坐進去", "Flag down a silken vehicle and get in", weight=2), S("in:silk_car_body", "level_69", "在絲光體的後座睡著", "Fall asleep in the back of a silken vehicle", weight=0.5), S("in:silk_car_body", "level_238", "在絲光體的後座睡著", "Fall asleep in the back of a silken vehicle", weight=0.5),
        E("door", "anywhere", "往下沉的那條路盡頭，亮著黃燈的隧道裡", "In the yellow-lit tunnel at the end of the road that sinks", style="metal"), E("door", "anywhere", "往下沉的那條路盡頭，亮著黃燈的隧道裡", "In the yellow-lit tunnel at the end of the road that sinks", style="white")])
    L[696] = dict(kind="CONCRETE", dtype="gloom", fog=0x5A5854, far=80, sky=0x5A5854, drain=0.28, exits=[S("fall", "level_0", "&c死在這裡：從陽台掉下去", "&cDie here: fall from a balcony"), E("door", "anywhere", "按得到 -9999 層的電梯", "A lift with a button for floor -9999", style="elevator")])
    L[698] = dict(kind="LIMINAL", dtype="void", fog=0x000006, far=256, sky=0x000004, drain=0.36, exits=[
        S("touch:plastic_saturn", "level_24", "捏住飄過來的塑膠小土星", "Pinch the little plastic Saturn that drifts past"), E("door", "level_1", "固定在一堵「牆」上的金屬門", "The metal door fixed to a \"wall\"", style="metal"), E("door", "level_78", "太空站，氣閘永遠朝著你", "The space station whose airlock always faces you", style="white"), E("door", "level_45", "虛空裡的消防逃生門", "A fire escape door in the void", style="rusty")])
    L[699] = dict(kind="SNOW", dtype="overcast", fog=0xCCD2D8, far=70, sky=0xCCD2D8, drain=0.3, exits=[E("door", "level_420", "門口亮著紅燈的那一棟，420 號城市", "The marked building with red lamps, in city no. 420", style="metal")])
    L[700] = dict(kind="LIMINAL", dtype="outdoor_day", fog=0xA8E4EC, far=256, sky=0x7ADCEC, grass=0x7A9A5A, drain=0.24, exits=[S("far:220", "anywhere", "轉身，離開崖邊，一直走", "Turn around, walk away from the edge, and keep walking")])
    # 只有英文頁
    L[604] = dict(kind="FOREST", dtype="dawn", fog=0xB8C49A, far=110, sky=0xE8B4A4, grass=0x6A9A3C, water=0x4A6A3A, drain=0.2, exits=[E("door", "anywhere", "一棟半倒的房子，門後面是花和陽光", "A ruined house. Behind its door there are flowers and sunshine", style="wooden")])
    return L
