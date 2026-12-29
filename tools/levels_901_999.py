"""Level 901–999 的設定：照 wikidot 層級頁一條一條寫。格式同 levels_101_200.py。"""


def build(E, S):
    L = {}
    unknown = E("other", "unknown", "沒有任何出口的紀錄", "No exits on record")
    L[901] = dict(kind="FOREST", dtype="overcast", fog=0xA2A2A2, far=200, sky=0x9A9A9A, grass=0x7A7A7A, water=0x5A5A5A, drain=0.05, exits=[S("low:18", "level_11", "森林「生命之奧秘」正中央的寬闊山洞，一路往下走", "The wide cave in the very middle of the forest: keep going down")])
    L[902] = dict(kind="INDUSTRIAL", dtype="gloom", fog=0x0A0806, far=48, sky=0x000000, drain=0.35, exits=[
        S("touch:supply_crate", "level_230", "把自己擠進一個板條箱：Level 230 的碼頭", "Press yourself into a crate: the docks of Level 230", weight=6), S("touch:supply_crate", "level_1", "把自己擠進一個板條箱：也可能掉到 Level 1", "Press yourself into a crate: or possibly Level 1", weight=2), S("touch:supply_crate", "level_3", "把自己擠進一個板條箱：也可能掉到 Level 3", "Press yourself into a crate: or possibly Level 3", weight=2),
        S("low:12", "anywhere", "跟著箱子從管線的盡頭掉進虛空：會到一個補給很多的層級", "Follow the crates off the end of the line into the void: some level rich in supplies")])
    L[903] = dict(kind="INDUSTRIAL", dtype="lit", fog=0x1A1C22, far=80, sky=0x000000, drain=0.05, exits=[
        E("door", "anywhere", "車停下來的時候開的那扇門，沒有人知道外面是哪一站", "The door that opens when the train stops. Nobody knows which station is outside", style="metal"), S("touch:metro_ad", "anywhere", "有一扇窗換成了廣告看板，切得進去", "One window has been replaced by a billboard. You can noclip into it"),
        S("time:240-12", "level_904", "車廂的燈全部熄掉，等燈再亮起來，窗外已經是別的地方", "All the lights go out. When they come back, it is somewhere else outside")])
    L[904] = dict(kind="CITY", dtype="moon", fog=0x2A1418, far=130, sky=0x050308, grass=0x2A2420, drain=0.35, exits=[
        S("walk:track_ballast:20", "level_0", "沿著鐵軌走進火車隧道，一直走到底", "Follow the rails into the train tunnel and keep walking", weight=5), S("walk:track_ballast:20", "level_3", "隧道偶爾通往 Level 3，走出來的人都精神錯亂", "The tunnel sometimes comes out in Level 3, and those who come out are not well", weight=1)])
    L[909] = dict(kind="DARK", dtype="archive", fog=0x1E0406, far=18, sky=0x1E0406, drain=0.8, exits=[unknown])
    L[910] = dict(kind="CITY", dtype="sky_day", fog=0xD8C49C, far=230, sky=0xC8B88C, grass=0x9A8A4A, water=0x7A6A4A, drain=0.3, exits=[S("low:8", "anywhere", "走到陸地斷裂的邊緣，跳下去", "Walk to the edge where the land breaks off, and jump")])
    L[911] = dict(kind="LIMINAL", dtype="archive", fog=0xB4A4BC, far=170, sky=0xB4A4BC, drain=0.0, exits=[
        S("near:flimmer_off:12", "level_67", "待在一根暫時關閉的顫絲旁邊，等它重新變強", "Wait beside a closed flimmer until it grows strong again", weight=6), S("near:flimmer_off:12", "anywhere", "偶爾會到其他沒有顫絲的層級", "Now and then, some other level without flimmers", weight=1)])
    L[912] = dict(kind="LIMINAL", dtype="lit", fog=0xE8E8E4, far=40, sky=0xE8E8E4, drain=0.25, exits=[
        S("touch:bulging_wallpaper", "level_611", "隔著壁紙，從底下的蟑螂切出去", "Noclip through one of the cockroaches under the wallpaper"), E("noclip", "level_114", "切入牆壁", "Noclip through the wall")])
    L[913] = dict(kind="LIMINAL", dtype="bright", fog=0xF4F4F0, far=130, sky=0xFFFFFF, drain=0.2, exits=[S("kneel:lone_pillar", "anywhere", "在兩根立柱之間閉上眼睛（蹲著不動），相信自己還在往前走", "Close your eyes between two pillars (crouch and keep still) and trust that you are still walking")])
    L[915] = dict(kind="CITY", dtype="outdoor_night", fog=0x0A0A12, far=120, sky=0x04040A, drain=0.15, exits=[unknown])
    L[916] = dict(kind="SCHOOL", dtype="lit", fog=0xF0E0D8, far=90, sky=0xF0E0D8, drain=-0.05, exits=[
        E("door", "level_2", "底層的木門", "The wooden door on the lowest floor", style="wooden"), E("door", "level_9", "通往外界的沉重大門：會重重摔進 Level 9，不推薦", "The heavy door to the outside: a hard fall into Level 9. Not recommended", style="metal"), E("noclip", "anywhere", "切入其他牆面會抵達藍色通道", "Noclipping into other walls leads to the Blue Channel")])
    L[919] = dict(kind="FIELD", dtype="overcast", fog=0xB8AC9C, far=62, sky=0xB0A698, grass=0x8A7A4A, drain=0.1, exits=[unknown])
    L[920] = dict(kind="CITY", dtype="sky_day", fog=0xE4D4B4, far=220, sky=0x7AB4E4, grass=0xA8A04E, drain=-0.05, exits=[S("in:fog_wall", "level_11", "進來時的那條小巷，前提是它還在", "The alley you came in by, if it is still there")])
    L[922] = dict(kind="LIMINAL", dtype="lit", fog=0xC4C4C4, far=120, sky=0xFFFFFF, drain=0.2, exits=[S("time:600-300", "back", "沒有獎勵，也沒有懲罰。爬得夠久之後，你會回到起點", "No reward and no punishment. Climb for long enough and you are back where you began")])
    L[923] = dict(kind="LIMINAL", dtype="moon", fog=0x4A4A56, far=80, sky=0x3A3A44, grass=0x7AA85A, drain=0.4, exits=[S("touch:obelisk_black", "anywhere", "觸碰迷宮中心那座黑色方尖碑", "Touch the black obelisk at the centre of the maze")])
    L[924] = dict(kind="CITY", dtype="sky_day", fog=0xD4E8F0, far=230, sky=0x84C4EC, grass=0x6CB83E, drain=-0.02, exits=[E("other", "unknown", "「我們不需要離開。我們有一切需要的東西。一切都是完美的。」", "\"We do not need to leave. We have everything we need. Everything is perfect.\"")])
    L[925] = dict(kind="FIELD", dtype="sunset", fog=0xF4B49C, far=230, sky=0xE88C8C, drain=-0.1, exits=[
        E("door", "level_63", "雲之天使做的電梯，按下第一個按鈕：Level 63", "The elevator the Angels of the Clouds made. First button: Level 63", style="elevator"), E("door", "level_998", "第二個按鈕：Level 998", "Second button: Level 998", style="elevator"), E("door", "back", "第三個按鈕：你來的地方", "Third button: where you came from", style="elevator")])
    L[926] = dict(kind="OCEAN", dtype="gloom", fog=0x0C3A48, far=130, sky=0x04141C, water=0x1C8C96, drain=-0.15, exits=[S("swim:0-22", "back", "潛到最深的地方。這裡一生只來得了一次", "Dive to the very bottom. You only ever come here once")])
    L[930] = dict(kind="INDUSTRIAL", dtype="archive", fog=0x1E3A1E, far=130, sky=0x0A140A, drain=0.4, exits=[
        E("door", "level_3", "通往 Level 3 的通道", "The passage to Level 3", style="metal"), E("door", "level_903", "通往後室地鐵的通道", "The passage to the Backrooms Metro", style="rusty"), E("door", "anywhere", "通往「鑄造廠」的通道", "The passage to the Foundry", style="glass")])
    L[935] = dict(kind="LIMINAL", dtype="overcast", fog=0x9C9CA0, far=230, sky=0x8C8C90, grass=0x6C6C6C, drain=0.35, exits=[unknown])
    L[939] = dict(kind="DARK", dtype="archive", fog=0x1A0C08, far=44, sky=0x000000, water=0x4A3A30, drain=0.35, exits=[S("touch:threshold_growth", "level_0", "黃壁紙正在吞掉這些磚牆。靠著壁紙最厚的地方，就會回到閾界（Level 0）", "Yellow wallpaper is swallowing the brick. Lean on it where it is thickest and you are back in the Threshold (Level 0)")])
    L[940] = dict(kind="CITY", dtype="outdoor_night", fog=0x1A0806, far=90, sky=0x080204, drain=0.5, exits=[E("door", "anywhere", "你一開始那間車庫裡的門。別走太遠，每間車庫都長得一樣", "The door in the garage you started in. Do not go far: every garage looks the same", style="white")])
    L[943] = dict(kind="HOUSE", dtype="gloom", fog=0x4A4428, far=60, sky=0x4A4428, grass=0x6A6A34, drain=0.4, exits=[
        E("door", "level_9", "前門：會到 Level 9 的隔離區", "The front door: a quarantine area in Level 9", style="rusty"), E("door", "level_276", "側門：Level 276", "The side door: Level 276", style="wooden")])
    L[944] = dict(kind="OCEAN", dtype="outdoor_night", fog=0x1C2430, far=70, sky=0x0C1018, water=0x1A2A3A, drain=0.5, exits=[S("drown:0-90", "anywhere", "沉下去。沒有人知道海底下是哪裡", "Go under. Nobody knows what is below")])
    L[945] = dict(kind="OCEAN", dtype="sky_day", fog=0xC4E4F0, far=256, sky=0x64B4EC, water=0x2ABCC4, grass=0x5CB03C, drain=-0.1, exits=[
        S("time:900-300", "level_62", "在島上待滿一個星期", "Stay on the island for a week"), S("drown:0-70", "level_944", "在水底下憋氣，一直憋到沒有氣為止", "Hold your breath under water until there is none left"), S("west:420", "level_4", "逆著洋流一直往西走", "Go west against the current, and keep going")])
    L[948] = dict(kind="FIELD", dtype="bright", fog=0xCCE4F2, far=230, sky=0xA4D4F0, grass=0xB4A0C0, drain=-0.15, exits=[unknown])
    L[950] = dict(kind="DARK", dtype="archive", fog=0x0A0A16, far=200, sky=0x000000, drain=0.35, exits=[unknown])
    L[956] = dict(kind="LIMINAL", dtype="lit", fog=0x241040, far=120, sky=0x000000, drain=0.15, exits=[
        S("touch:rippling_mirror", "level_0", "神祕迷宮裡有幾面會起漣漪的鏡子", "A few mirrors in the Mystic Maze ripple when you touch them"), S("near:glaknar:15", "level_906", "站在神祕莫測的 Glaknar 面前苦苦哀求", "Stand before the Mysterious Glaknar and beg"),
        E("door", "anywhere", "穿過 Marble 王國，最後那扇寫著「出口」的門", "The door marked EXIT past the Marble Kingdom", style="dark_wood")])
    L[957] = dict(kind="CITY", dtype="outdoor_night", fog=0x2A221A, far=170, sky=0x14100E, grass=0x3A3A2A, drain=0.4, exits=[S("near:bus_stop:20", f"level_{n}", f"在站牌旁邊等公車，它會開到 Level {n}", f"Wait at the bus stop. The bus goes to Level {n}") for n in (9, 10, 11, 215)])
    L[964] = dict(kind="LIMINAL", dtype="lit", fog=0x050508, far=150, sky=0x000000, drain=0.25, exits=[unknown])
    L[965] = dict(kind="FIELD", dtype="bright", fog=0xCCDCE6, far=256, sky=0xA8CCE4, grass=0x7A7A7A, drain=0.0, exits=[unknown])
    L[966] = dict(kind="DESERT", dtype="sunset", fog=0x5A2010, far=190, sky=0x7A2A10, grass=0x4A5A2A, drain=0.35, exits=[S("in:golden_flame", "anywhere", "把自己獻給金色聖焰。這是唯一的出路", "Give yourself to the Golden Flame. It is the only way out")])
    L[967] = dict(kind="FIELD", dtype="sky_day", fog=0xC8E0F0, far=230, sky=0x74B8F0, grass=0x68BC40, drain=0.0, exits=[
        S("on:glitch_turf", "anywhere", "踩穿出錯的地面（購物中心的停車場最多），掉進藍色通道", "Fall through the glitched ground, most of it in the mall car park, into the Blue Channel"), E("door", "anywhere", "學校和醫院裡，偶爾有一扇門接到別的地方", "Now and then a door in the school or hospital opens on somewhere else", style="white")])
    L[974] = dict(kind="HOUSE", dtype="lit", fog=0xFFD4E0, far=50, sky=0xFFD4E0, drain=0.05, exits=[S("use:kitty_shadow", "anywhere", "送 Kitty 一樣「可愛」的東西（對牠按右鍵）。牠高興了，就會送你去安全的地方", "Give Kitty something cute (right-click). If it is pleased, it sends you somewhere safe")])
    L[977] = dict(kind="CITY", dtype="sunset", fog=0x5A1414, far=170, sky=0x6A1010, water=0x7A0A0A, drain=0.45, exits=[S("on:drop_hatch", "anywhere", "大教堂正中央的木活板門", "The wooden trapdoor at the very centre of the cathedral")])
    L[979] = dict(kind="HOTEL", dtype="lit", fog=0x3A2412, far=120, sky=0x000000, water=0x4AA8B4, drain=0.05, exits=[
        E("door", "level_11", "大廳的正門", "The front doors of the lobby", style="metal"), S("swim", "level_37", "切入游泳池", "Noclip into the swimming pool"), S("touch:ox_pool_table", "level_370", "切入任何一張撞球桌", "Noclip into any pool table"), S("in:despair_ooze", "anywhere", "掉進絕望滲流：沒有人知道會到哪裡", "Fall into the Despair Seep: nobody knows where")])
    L[980] = dict(kind="HOUSE", dtype="lit", fog=0x2A2018, far=70, sky=0x000000, drain=0.35, exits=[E("door", "back", "活板門底下那條走廊裡的木門。你不記得自己是怎麼來的，但它記得", "A wooden door in the hallway under the hatch. You do not remember how you came here, but it does", style="wooden")])
    L[986] = dict(kind="FOREST", dtype="dusk", fog=0xBCA4CC, far=130, sky=0xB49CC8, grass=0x7A8A5C, drain=0.1, exits=[
        S("far:1100", "anywhere", "沿著陶土小路走到盡頭", "Follow the clay path to its end")] + [S("touch:cloth_bark", f"level_{n}", f"跑向那棵看起來怪怪的樹：Level {n}", f"Run at the tree that looks wrong: Level {n}") for n in (14, 32, 129, 166, 266, 345)])
    L[988] = dict(kind="HOUSE", dtype="bright", fog=0xCCD8E0, far=90, sky=0x9CC4E4, grass=0x6CA04C, drain=0.15, exits=[
        S("low:16", "level_149", "雪天快照裡，前哨站旁邊有一個埋著沙的洞", "In a snowy snapshot, the hole filled with sand beside the outpost"), S("use:still_burger", "level_213", "吃掉快照 87 裡的那個漢堡", "Eat the burger in Snapshot 87"), S("touch:green_pickup", "level_69", "坐進快照 672 的小貨車", "Get into the pickup in Snapshot 672")])
    L[989] = dict(kind="FIELD", dtype="sky_day", fog=0xBCD8EC, far=256, sky=0x4C94E0, grass=0x62B434, drain=0.3, exits=[S("storm", "anywhere", "「逃離絕無可能……幾乎。」等他終於受夠了你，用一道雷把你趕出去", "\"Escape is impossible... almost.\" Wait until he has had enough of you and throws you out with a bolt of lightning")])
    L[990] = dict(kind="CITY", dtype="overcast", fog=0xB4C4B8, far=150, sky=0xA4B4AC, grass=0x4C8A34, water=0x3A5A4A, drain=0.2, exits=[
        E("door", "level_11", "少數幾棟完全沒有植物的乾淨大樓", "One of the few clean buildings with no plants on it", style="white"), S("walk:sewer_slime:90", "level_34", "在下水道裡待得夠久", "Stay in the sewers for long enough"), S("drown:0-48", "level_76", "下水道淹水的時候，在溺死之前", "In the sewers during a flood, just before you drown")])
    L[991] = dict(kind="FOREST", dtype="sunset", fog=0x8A6A4C, far=100, sky=0x9A7A5A, grass=0x8A7A34, drain=0.4, exits=[E("door", "anywhere", "樹林邊緣很容易找到的出口。沒有理由往聖殿裡面走", "The easy way out at the edge of the woods. There is no reason to go deeper into the temple", style="wooden")])
    L[993] = dict(kind="SNOW", dtype="overcast", fog=0xD4DCE6, far=130, sky=0xC4D0DC, grass=0xC4D0C4, drain=0.1, exits=[
        E("door", "level_8", "走回來時的那座洞穴", "Go back into the cave you came from", style="metal"), S("late:minecraft.packed_ice:240", "level_1", "在荊棘之地凍到失去知覺（在冰上站得夠久）", "Freeze in the Landscape of Thorns until you pass out (stand on the ice for long enough)"), S("touch:minecraft.spruce_log", "level_260", "切入樹木", "Noclip into a tree"), S("touch:cave_frost", "level_557", "切入大型岩石", "Noclip into a large rock")])
    L[994] = dict(kind="OCEAN", dtype="sunset", fog=0xECB48C, far=220, sky=0xD88C7C, water=0x3A7A9C, grass=0x7A9A54, drain=0.1, exits=[E("door", "back", "漲潮以前，從你進來的那道岩縫回去", "Before the tide comes in, go back through the gap in the rock you came in by", style="rusty")])
    L[995] = dict(kind="CITY", dtype="overcast", fog=0xC4C8C8, far=170, sky=0xB8C0C4, grass=0x7CA054, drain=0.3, exits=[E("door", "level_63", "那棟藍色的房子", "The house that is blue", style="blue")])
    L[996] = dict(kind="CITY", dtype="dusk", fog=0x8A6A54, far=170, sky=0xA47C64, drain=0.25, exits=[E("door", "back", "最可靠的方法：從原來的入口回去", "The most reliable way: go back out through the entrance", style="rusty")])
    L[997] = dict(kind="INDUSTRIAL", dtype="archive", fog=0x1C1030, far=130, sky=0x1C0C34, drain=0.35, exits=[
        S("low:12", "anywhere", "氣閘室 01：直接通往虛空", "Airlock 01: straight into the void"), S("in:fog_wall", "level_217", "氣閘室 02：Level 217", "Airlock 02: Level 217", weight=3), S("in:fog_wall", "level_78", "氣閘室 02：也可能是 Level 78", "Airlock 02: or perhaps Level 78", weight=2), S("in:aurora_violet", "anywhere", "氣閘室 03：聲音大得不可思議，吸力比虛空還強", "Airlock 03: unbelievably loud, and it pulls harder than the void does")])
    L[998] = dict(kind="FIELD", dtype="bright", fog=0xE4ECF4, far=256, sky=0xD4E4F4, drain=0.1, exits=[S("far:1500", "anywhere", "穿過黑雲和風暴一直走。沒有人知道後面有什麼；有些人選擇相信", "Walk on through the black clouds and the storm. Nobody knows what is past it; some choose to believe")])
    L[999] = dict(kind="FIELD", dtype="starlit", fog=0x1C1C1C, far=230, sky=0x05050C, grass=0x5A5A5A, drain=0.05, exits=[S("on:last_hatch", "anywhere", "島中央的「腐敗倉廩」，地門藏在桌椅底下。另一扇在迴響囚廊的深處", "The Rotten Granary at the centre of the island: the hatch is hidden among tables and chairs. Another lies deep in the Echoing Cells")])
    L[906] = dict(kind="LIBRARY", dtype="archive", fog=0x2A1E14, far=256, drain=-0.12, ambient="level_906", exits=[
        S("ask:e_140", "anywhere", "客氣地請 Blanche 送你離開。她會為你開一扇門，地方由你選——只要那裡是安全的", "Politely ask Blanche to see you out. She opens a door to a place you choose, as long as it is safe"),
        S("rude:e_140", "back", "對她無禮：先是警告，再是責備，最後被看不見的力量按住，送回你來的地方", "Be rude to her: first a warning, then a scolding, then an unseen force holds you and sends you back where you came from")])
    return L
