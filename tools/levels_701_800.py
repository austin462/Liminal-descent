"""Level 701–800 的設定：照 wikidot 層級頁一條一條寫（沒有頁面的層級不在這裡，維持佔位）。格式同 levels_601_700.py。"""


def build(E, S):
    L = {}

    unknown = E("other", "unknown", "沒有任何出口的紀錄", "No exits on record")

    L[701] = dict(kind="FIELD", dtype="dawn", fog=0xE8D8C0, far=130, sky=0xE0C8D0, grass=0xC8B060, drain=0.1, exits=[unknown])
    L[703] = dict(kind="OFFICE", dtype="lit", fog=0x9A90A8, far=70, sky=0x9A90A8, drain=0.35, exits=[unknown])
    L[705] = dict(kind="CITY", dtype="overcast", fog=0xB8C2C6, far=170, sky=0xB8C2C6, grass=0x5A7A3A, water=0x6A5A40, drain=0.2, exits=[
        S("in:glow_vine_hole", "level_369", "西邊未開發區的藤蔓隧道，走到最裡面", "The far end of a vine tunnel in the undeveloped west", weight=3), S("in:glow_vine_hole", "level_414", "西邊未開發區的藤蔓隧道，走到最裡面", "The far end of a vine tunnel in the undeveloped west", weight=2),
        S("on:rust_hatch", "level_688", "東邊廢墟區瓦礫底下的下水道人孔", "A sewer hatch under the rubble of the ruined eastern zone", weight=3),
        S("walk:brt_panel:20", "level_854", "在重建好的大樓附近多待一會", "Linger close to the rebuilt towers", weight=2), S("walk:sidewalk:240", "level_605", "在城區裡一直走", "Keep walking the city streets", weight=2), S("walk:sidewalk:240", "level_22", "在城區裡一直走", "Keep walking the city streets", weight=2), S("walk:sidewalk:240", "level_990", "在城區裡一直走", "Keep walking the city streets", weight=1),
        S("walk:asphalt:300", "level_901", "在大橋上走得夠久，橋會變成另一座橋", "Walk the bridge long enough and it becomes another bridge", weight=2)])
    L[707] = dict(kind="FIELD", dtype="outdoor_night", fog=0x1C2430, far=110, sky=0x141C28, grass=0x4A6A4A, drain=0.08, exits=[
        S("time:420-240", "anywhere", "等到音樂停下來", "Wait for the music to end", weight=3), S("near:reading_shelf:60", "level_11", "在屋簷下睡著", "Fall asleep under a roof", weight=2)])
    L[708] = dict(kind="HOTEL", dtype="dusk", fog=0x2A3E68, far=256, sky=0x2A4A8C, drain=0.15, exits=[unknown])
    L[710] = dict(kind="CONCRETE", dtype="overcast", fog=0xA8B0B8, far=240, sky=0xB0BCC8, grass=0x7A8A5A, drain=0.08, exits=[
        S("time:480-300", "anywhere", "環戒看夠了你的選擇，就會放你走", "The Ring lets you go once it has seen enough of your choices", weight=3), S("touch:pilgrim_carving", "anywhere", "朝聖者之路石門上的雕刻，用手碰它", "Touch the carving on the gates of the pilgrims' road", weight=2)])
    L[711] = dict(kind="OCEAN", dtype="sky_day", fog=0xBCE4F0, far=256, sky=0x58B0E8, grass=0x8AC83C, water=0x2CC8C8, drain=0.1, exits=[
        S("in:cave_mouth", "level_8", "大島的山洞，往最深處走", "The deepest part of the caves in a large island", weight=3), S("sit:launch_seat:6", "level_817", "小型單引擎飛機的駕駛座", "The cockpit seat of a small single-engine plane", weight=2), S("near:soaked_plank:90", "anywhere", "在船骸裡被水浸透的木板之間待著", "Stay among the waterlogged planks of a wreck", weight=1)])
    L[712] = dict(kind="FIELD", dtype="overcast", fog=0xC4C8C4, far=90, sky=0xC4C8C4, grass=0x6A8A48, drain=0.12, exits=[
        E("door", "anywhere", "山頂向日葵田裡的那扇門", "The door in the sunflower field on the summit", style="wooden", weight=4), S("near:minecraft.oak_log:90", "level_9", "一直靠在枯樹旁邊", "Keep leaning against a dead tree", weight=1), S("say:讚美Jerry|讚美jerry|赞美Jerry|praise jerry|Praise Jerry", "anywhere", "向鸚鵡大聲讚美 Jerry", "Praise Jerry aloud to the parrots", weight=1)])
    L[713] = dict(kind="FOREST", dtype="outdoor_day", fog=0xC0D0C4, far=200, sky=0xA8C8E0, grass=0x5A8A3A, drain=0.1, exits=[
        E("door", "level_901", "灰色大樓的金屬門", "The metal door of the grey building", style="metal", weight=3), S("near:minecraft.cherry_log:8", "level_997", "靠近盛開的櫻花樹", "Stand close to the blooming cherry tree", weight=3),
        E("door", "level_943", "窗戶全部釘死的屋子", "The house with every window boarded up", style="wooden", weight=2), E("door", "level_990", "像從城裡搬來的磚樓，白色的門", "The white door of a brick building that belongs in a city", style="white", weight=2)])
    L[714] = dict(kind="CONCRETE", dtype="lit", fog=0x2A1C40, far=130, sky=0x2A1C40, drain=0.0, exits=[E("door", "back", "長廊盡頭「直播中」燈牌底下的門", "The door under the ON AIR sign at the end of the hall", style="metal")])
    L[715] = dict(kind="CITY", dtype="sky_day", fog=0xF4ECD8, far=160, sky=0x9AD0F4, grass=0x8AC850, drain=-0.1, exits=[
        S("late:persian_rug:150", "back", "好好待過一陣子之後，回到小時候的房間，站在地毯上", "Once you have stayed a while, stand on the rug in your childhood bedroom", weight=3), S("near:kind_shadow:40", "back", "公園長椅旁那個溫柔的影子，陪它坐一會", "Sit a while with the kind shadow on the park bench", weight=2)])
    L[718] = dict(kind="CONCRETE", dtype="sky_day", fog=0xC4E2FA, far=256, sky=0x6CB8F4, drain=-0.05, exits=[
        S("near:historian_light:12", "level_719", "一直靠近發光的歷史學家", "Keep approaching the shining historian", weight=3), S("in:fog_wall", "level_717", "平原上那團白霧", "The bank of white fog on the plain", weight=3),
        S("time:900-300", "level_717", "待太久，藍天會把你換到別的地方", "Overstay, and the blue sky puts you somewhere else", weight=1), S("time:900-300", "level_4", "待太久", "Overstay", weight=1), S("time:900-300", "level_0", "待太久", "Overstay", weight=1)])
    L[721] = dict(kind="HOUSE", dtype="gloom", fog=0x1A2444, far=60, sky=0x1A2444, drain=0.08, exits=[E("door", "level_57", "孩子房間的木門", "The wooden door of the child's bedroom", style="wooden")])
    L[722] = dict(kind="HOUSE", dtype="lit", fog=0xC8C8C8, far=110, sky=0xC8C8C8, drain=0.5, exits=[
        E("door", "level_5", "走廊邊一扇白色的門", "A white door off the corridor", style="white", weight=4), S("use:slave_machine", "level_3", "拉下沒有用途的機器上的拉桿", "Pull the lever on a machine with no purpose", weight=2), S("touch:painter_painting", "level_57", "畫裡的畫家伸出手，握住它", "The painter in the painting holds out a hand. Take it", weight=2)])
    L[725] = dict(kind="DARK", dtype="gloom", fog=0x0C1212, far=60, sky=0x0C1212, drain=0.45, exits=[
        S("in:rippling_mirror", "anywhere", "會起漣漪的鏡子：大多只通往另一間更破的鏡室", "The rippling mirror. Mostly it leads to a more broken copy of this place", weight=3), S("touch:mirror_cracked", "back", "裂開的鏡壁，手能伸進去", "A cracked mirror wall your hand passes through", weight=2)])
    L[726] = dict(kind="HOUSE", dtype="dusk", fog=0x9AA890, far=120, sky=0xC8B8A8, drain=-0.2, exits=[
        E("door", "level_1", "客廳的門", "The living-room door", style="wooden", weight=6), E("door", "level_39", "客廳的門", "The living-room door", style="wooden", weight=3)])
    L[729] = dict(kind="LIMINAL", dtype="bright", fog=0xF0D080, far=90, sky=0xF0D080, drain=0.35, exits=[E("door", "level_283", "單色牆上一扇白色的門", "A white door in a wall of one flat colour", style="white")])
    L[730] = dict(kind="FOREST", dtype="dawn", fog=0x4A5868, far=140, sky=0x4A5A78, grass=0x3E6A3A, drain=-0.15, exits=[S("time:540-300", "anywhere", "走到心裡的傷好了為止", "Walk until whatever hurt you no longer does")])
    L[731] = dict(kind="INDUSTRIAL", dtype="gloom", fog=0x0E1A1A, far=130, sky=0x0E1A1A, drain=0.5, exits=[E("other", "unknown", "出口受阻。以前南翼的艙門通往 Level 76 和 Level 11", "Exits blocked. The south hatch used to lead to Level 76 and Level 11")])
    L[735] = dict(kind="OCEAN", dtype="moonsea", fog=0x16202C, far=160, sky=0x1C2A3C, water=0x3A5A5A, drain=0.25, exits=[
        S("in:cave_mouth", "level_8", "有些島的水面下有開口，游進去，走到碎石洞的最底", "Some islands have an opening beneath the water. Swim in and go to the bottom", weight=6), S("in:cave_mouth", "level_60", "有些島的水面下有開口", "Some islands have an opening beneath the water", weight=3)])
    L[737] = dict(kind="DESERT", dtype="sunset", fog=0xE8902A, far=230, sky=0xB02408, drain=0.5, exits=[unknown])
    L[750] = dict(kind="MALL", dtype="gloom", fog=0x200A30, far=130, sky=0x200A30, drain=0.0, exits=[unknown])
    L[751] = dict(kind="CITY", dtype="outdoor_night", fog=0x2A2430, far=170, sky=0x1C2038, grass=0x7A6A34, water=0x34485A, drain=0.02, exits=[unknown])
    L[755] = dict(kind="LIMINAL", dtype="bright", fog=0xFFFFFF, far=150, sky=0xFFFFFF, drain=0.3, exits=[E("door", "anywhere", "一扇你自己想像出來、慢慢變成實體的門", "A door you imagined, slowly turning solid", style="white")])
    L[756] = dict(kind="FIELD", dtype="dawn", fog=0xDCE4E4, far=210, sky=0xC8DCE8, grass=0x6AAA48, drain=-0.2, exits=[S("late:minecraft.grass_block:240", "anywhere", "躺在草地上睡一覺", "Lie down on the grass and sleep")])
    L[770] = dict(kind="SNOW", dtype="sky_day", fog=0xC8DCF0, far=256, sky=0x78B0E8, grass=0x6A9A5A, drain=0.0, exits=[S("touch:scylla_crystal", "level_771", "錫拉山頂的水晶：碰它，選一座天堂", "The crystal on the summit of Mount Scylla. Touch it and choose a paradise", weight=6), S("touch:scylla_crystal", "level_414", "錫拉山頂的水晶", "The crystal on the summit", weight=2), S("touch:scylla_crystal", "level_369", "錫拉山頂的水晶", "The crystal on the summit", weight=2), S("touch:scylla_crystal", "level_303", "錫拉山頂的水晶", "The crystal on the summit", weight=2)])
    L[771] = dict(kind="OCEAN", dtype="sky_day", fog=0xBCDCF0, far=256, sky=0x5AA0E8, grass=0x78B048, water=0x1E9AB4, drain=-0.1, exits=[
        S("touch:orb_purple", "level_997", "古廟前廳的紫色寶珠", "The purple orb in the front hall of the old temple", weight=2), S("touch:orb_azure", "level_770", "古城廢墟中央的淺藍色寶珠", "The pale blue orb at the centre of the ruined city", weight=2), S("touch:orb_green", "level_414", "城堡花園迷宮正中間的綠色寶珠", "The green orb in the middle of the castle maze", weight=2),
        S("swim:4-9", "level_303", "南邊海底的大洞，潛到最深", "Dive to the bottom of the great hole in the southern sea", weight=2), S("walk:kitchen_tile:14", "level_37", "海面下用白磁磚砌成的通道", "The underwater passage of white tiles", weight=2), S("touch:orb_rainbow", "level_772", "古廟聖間裡的彩虹色寶珠", "The rainbow orb in the temple's holy of holies", weight=2)])
    L[772] = dict(kind="DARK", dtype="outdoor_stars", fog=0x181418, far=150, sky=0x0A080C, grass=0x5A6A3A, water=0x4A6A8A, drain=0.5, exits=[E("door", "level_771", "五場考驗的最後：神廟盡頭的門", "Past all five trials: the door at the end of the temple", style="white")])
    L[777] = dict(kind="CITY", dtype="outdoor_night", fog=0x3A1420, far=210, sky=0x1A0A18, drain=0.12, exits=[
        E("door", "level_0", "大廳深處的電梯", "The lift at the back of the lobby", style="elevator", weight=3), S("near:big_three_table:25", "level_4", "在三巨頭的賭場贏一把", "Win a hand at the casino of the Big Three", weight=3), S("walk:minecraft.purple_wool:15", "level_6", "紫色布幕後面的塔羅牌房間", "The tarot room behind the purple curtain", weight=2), S("touch:glitch_roulette", "anywhere", "故障的輪盤", "The glitching roulette", weight=1)])
    L[789] = dict(kind="LIMINAL", dtype="bright", fog=0xF0F2F6, far=130, sky=0xF0F2F6, drain=0.2, exits=[
        S("touch:paper_polyhedron", "level_440", "撕開大型的紙多面體", "Tear open one of the large paper polyhedra", weight=3), S("touch:paper_polyhedron", "level_137", "撕開大型的紙多面體", "Tear open one of the large paper polyhedra", weight=2),
        S("touch:digital_exhibit", "level_522", "數位展品的螢幕", "The screen of a digital exhibit", weight=2), S("touch:digital_exhibit", "level_25", "數位展品的螢幕", "The screen of a digital exhibit", weight=2), S("in:incorrect_space", "anywhere", "數學錯誤空間", "Mathematically incorrect space", weight=2)])
    L[790] = dict(kind="SNOW", dtype="overcast", fog=0xD4DAE0, far=130, sky=0xD0D8E0, grass=0x9AA890, drain=0.3, exits=[unknown])
    L[797] = dict(kind="FOREST", dtype="overcast", fog=0xC0CCC8, far=220, sky=0xC8D4D8, grass=0x4E7A3A, water=0x3A7A7E, drain=0.05, exits=[S("in:leafy_hole", f"level_{n}", "岩壁上被植物蓋住的洞。每一個通往不同的地方", "A hole in the rock, hidden by leaves. Each one goes somewhere else", weight=2) for n in (10, 39, 84, 134, 170, 300, 743)])
    L[799] = dict(kind="WAREHOUSE", dtype="gloom", fog=0x2A2620, far=110, sky=0x2A3A50, drain=0.2, exits=[E("door", "level_172", "倉庫外牆生鏽的門", "A rusty door in the outer wall of a warehouse", style="rusty")])
    return L
