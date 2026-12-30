"""任務書「遊戲設定」那一頁。(key, 遊戲規則, 圖示, (繁, 英), 預設, [(值, 標籤)], 說明（繁）, 說明（英）)"""
P = lambda *vs: [(v, f"{v}%") for v in vs]
OPTIONS = [
    ("death", "backroomsDeathLoss", "minecraft:skeleton_skull", ("死亡掉落", "Items lost on death"), 50, P(0, 25, 50, 75, 100),
     "死在後室時，身上的東西會有多少掉在原地。背包本身、鑰匙和主線的東西永遠不會掉。", "How much of what you carry is left where you die. The backpack itself, keys and story items never drop."),
    ("spawn", "backroomsEntityRate", "minecraft:zombie_head", ("怪物數量", "Hostile entities"), 100, P(0, 50, 100, 200, 300),
     "敵對實體多久出現一次。100% 是照 Wiki 的數量調的；0% 就不會再出現新的。固定住在某一層的頭目不受影響。", "How often hostile entities appear. 100% follows the wiki; at 0% no new ones come. Bosses that live on a level are not affected."),
    ("damage", "backroomsEntityDamage", "minecraft:iron_sword", ("怪物傷害", "Entity damage"), 100, P(25, 50, 100, 150, 200),
     "後室的實體和頭目打你有多痛。", "How hard entities and bosses hit you."),
    ("sanity", "backroomsSanityLoss", "minecraft:ender_eye", ("理智流失", "Sanity loss"), 100, P(0, 50, 100, 150, 200),
     "掉理智的速度，包括待在黑暗裡和被嚇到。0% 就完全不會掉。", "How fast you lose sanity, darkness and scares included. At 0% you never lose any."),
    ("noclip", "backroomsNoclipDelay", "minecraft:ender_pearl", ("主動切出", "Noclip key"), 300, [(60, "1 min"), (180, "3 min"), (300, "5 min"), (600, "10 min"), (-1, "OFF")],
     "在同一層待多久之後，才能按住 G 把自己推出去。關掉的話，就只能老老實實找出口。", "How long you must stay on a level before holding G pushes you out. Turn it off and you have to find the real exits."),
]
