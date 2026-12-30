"""「實體檔案」的文字：從實體的行為設定產生，所以寫的一定是遊戲裡真的會發生的事。
AI＝基本行為，TRAIT＝另外的本事，FX＝被打中的後果。每一條 (中, 英)。"""

AI = {
    "hunter": ("看到你就會追。關門、轉彎、拉開距離，別在死路停下來。", "Chases on sight. Shut doors, turn corners and stay out of dead ends."),
    "stare": ("面對牠慢慢後退，牠會跟著退開；轉身就跑，牠就會撲上來。", "Face it and back away and it gives ground. Turn and run and it is on you."),
    "smiler": ("只待在暗處。盯著牠，牠就不動；奔跑和開著的燈會把牠引過來。", "Keeps to the dark. Stare at it and it stays still; running and lit lamps draw it in."),
    "angel": ("有人看著時完全不動，一移開視線就靠近。看著牠，倒退著走。", "Does not move while watched and closes in when you look away. Keep looking and walk backwards."),
    "stalker": ("遠遠跟著你，從不動手。待在牠附近理智會慢慢流失。", "Follows at a distance and never attacks, but your sanity drains near it."),
    "ambush": ("一動也不動，等你走到很近才撲過來。繞遠一點。", "Sits perfectly still until you are close, then lunges. Give it room."),
    "burst": ("靠近之後會鼓起來爆開。看到牠膨脹就往後跑。", "Swells and bursts when it gets close. Run the moment it starts to swell."),
    "swarm": ("一小群一起來。退到窄的地方，一次面對一隻。", "Comes as a small group. Fall back to a narrow spot and face them one by one."),
    "neutral": ("不惹牠就沒事，打了才會還手。", "Leaves you alone unless you hit it first."),
    "passive": ("只是在閒晃，被打就會逃。", "Just wanders about. It runs if hurt."),
    "flee": ("怕人，看到你就躲。站遠一點、用長鏡頭拍。", "Shy; it hides when it sees you. Keep your distance and zoom in for the photo."),
    "friendly": ("友善。可以走過去，對牠按右鍵試試。", "Friendly. Walk up and right-click it."),
    "static": ("不會動。", "Does not move."),
    "trap": ("不會動，但是靠太近就會受傷。", "Does not move, but standing next to it hurts."),
    "elevator": ("對它按右鍵就會搭上去，它會隨便挑一層放你下來。", "Right-click to ride. It lets you off on a random level."),
}

FX = {
    "poison": ("打中會中毒。", "Its hits poison you."), "slow": ("打中會變慢。", "Its hits slow you."), "darkness": ("打中後眼前會變黑。", "Its hits darken your sight."),
    "sanity": ("打中會掉理智。", "Its hits cost sanity."), "wither": ("打中會凋零。", "Its hits wither you."), "hypnosis": ("打中後會恍神。", "Its hits leave you dazed."),
    "teleport": ("打中會把你傳走。", "Its hits teleport you."), "hunger": ("打中會變餓。", "Its hits make you hungry."), "fire": ("打中會著火。", "Its hits set you on fire."),
    "shock": ("打中會觸電。", "Its hits shock you."), "spores": ("打中會沾上孢子。", "Its hits cover you in spores."), "blind": ("打中會看不見。", "Its hits blind you."),
}

TRAIT = {
    "light_lure": ("會被光吸走：把開著的手電筒丟出去，牠會去追光。", "Drawn to light: throw a lit flashlight away and it goes after that."),
    "light_fear": ("怕光。拿著光源照牠，牠會逃。", "Afraid of light. Hold a light and look at it, and it runs."),
    "alert": ("發現你會嚎叫，把同類都叫過來。", "Howls when it spots you and calls its own kind."),
    "scream": ("發現你會尖叫，附近的敵對實體都會過來。", "Screams when it spots you; every hostile nearby comes."),
    "grab": ("手很長，隔著幾格就能把你拉過去。", "Long arms. It can drag you in from several blocks away."),
    "climb": ("會爬牆，站高沒有用。", "Climbs walls, so high ground will not help."),
    "wallgrab": ("會從牆的另一邊伸手抓你。別貼著牆走。", "Reaches through walls. Do not walk along them."),
    "pack": ("打一隻，附近的同類會一起上。", "Hit one and all of them join in."),
    "voice": ("看不到牠的時候會用人聲叫你。別回應、別過去。", "Calls to you with a human voice from out of sight. Do not go to it."),
    "near": ("要靠得很近才會注意到你。", "Only notices you up close."),
    "varied": ("有快有慢，叫聲愈高的跑得愈快。", "Some are slow, some fast; the higher the cry, the faster it runs."),
    "male": ("有些個體很溫馴，不會攻擊。", "Some of them are docile and never attack."),
    "pull": ("靠近會被吸過去。潛行可以抵抗大部分的力道。", "Pulls you in when you are near. Sneaking resists most of it."),
    "protect": ("會對付敵對的實體。", "Fights hostile entities."),
    "follow": ("會跟著你走。", "Follows you around."),
    "rush": ("追得愈久跑得愈快，盡早甩掉牠。", "Gets faster the longer it chases. Lose it early."),
    "phase": ("會穿牆。躲進房間沒有用。", "Moves through walls. Rooms will not save you."),
    "burrow": ("在地底下跟著你，地面會冒碎屑。不要在同一個地方站太久。", "Follows you underground; look for crumbs rising from the floor. Do not stand still for long."),
    "web": ("會吐絲，把你黏在原地幾秒。", "Spits web that pins you for a few seconds."),
    "infect": ("被打中會虛弱、餓得特別快。", "Its hits leave you weak and starving."),
    "warn": ("牠在你身邊不安，代表附近有危險。", "When it grows restless, danger is near."),
    "push": ("靠近的東西都會被推開，有時候會被推進牆的另一邊。", "Pushes everything away, sometimes through a wall."),
    "duo": ("落單就會逃，成對才敢靠近。", "Runs when alone; bold in pairs."),
    "thief": ("會把地上的東西撿走。打倒牠可以拿回來。", "Picks up whatever lies on the floor. Beat it to get things back."),
    "snatch": ("會搶走你手上的東西然後逃跑。追上牠就拿得回來。", "Snatches what you are holding and runs. Catch it to get it back."),
    "eats": ("會吃掉地上的食物。", "Eats food left on the floor."),
    "sound": ("靠聲音找人。潛行走路沒有聲音，丟個東西可以引開牠。", "Hunts by sound. Sneaking is silent, and a thrown item leads it away."),
    "jerky": ("動作一頓一頓的，趁牠停住時移動。", "Moves in jerks. Go while it is frozen."),
    "throw": ("會朝你丟東西。", "Throws things at you."),
    "auto": ("看到你會主動替你帶路。", "Offers to lead the way when it sees you."),
    "prey": ("會追別的實體，不只是你。", "Hunts other entities too, not only you."),
    "pickup": ("可以撿起來用，但它會先扎進你的手。", "You can pick it up and use it, but it bites into your hand first."),
    "memory": ("被打中會忘掉一些事：掉一級經驗。", "Its hits make you forget: you lose one level."),
    "appear": ("你沒在看的時候，它會出現在你面前。", "Appears in front of you when you are not looking."),
    "snap": ("你沒在看的時候，它會換位置。", "Changes place when nobody is looking."),
    "burn": ("身體很燙，站太近會著火。", "Burning hot. Stand too close and you catch fire."),
    "root": ("固定在原地，不會追過來。", "Rooted to the spot; it cannot chase you."),
    "comfort": ("待在牠旁邊，理智會慢慢回來。", "Your sanity recovers beside it."),
    "drain": ("會吸光附近手電筒的電。", "Drains flashlights nearby."),
    "convert": ("想把你變成牠的同類。", "Wants to turn you into one of its own."),
    "relive": ("碰到它會看見過去的事。", "Touch it and you see the past."),
    "lift": ("對牠按右鍵，會讓你飄起來一小段時間。", "Right-click it to float for a little while."),
    "spot": ("眼睛會射出光束，照到你兩秒就會動手。離開光束就沒事。", "Its eye casts a beam. Two seconds in it and it attacks; step out and you are safe."),
    "bribe": ("手上拿著東西給牠，就能打發牠。", "Hand it something and it leaves you be."),
    "box": ("別踏進它畫出來的黑框。", "Do not step into the black frame it draws."),
    "dental": ("被打中會牙痛，餓得快、動作慢。", "Its hits give you a toothache: hungry and slow."),
    "temper": ("看著你太久會失去耐性，早點離開。", "Loses its patience if you stay in sight too long. Leave early."),
    "shape": ("會裝成掉在地上的東西。撿之前多看一眼。", "Pretends to be an item on the floor. Look twice before you pick things up."),
    "charge": ("會直線衝撞。往旁邊閃，別往後退。", "Charges in a straight line. Sidestep; do not back up."),
    "takes": ("碰到它會被帶走。", "Touch it and it takes you away."),
    "flash": ("有人靠近時身上會發光。", "Glows when someone comes near."),
    "guilt": ("傷害過無辜的實體，它就會來找你。", "It comes for those who have hurt harmless entities."),
    "drown": ("在水裡快得多，抓到會讓你溺水。別在水邊跟牠耗。", "Much faster in water, and it drowns what it catches. Stay away from the shore."),
    "ride": ("可以騎。對牠按右鍵。", "You can ride it. Right-click."),
    "shock": ("別用金屬武器打它，會觸電。", "Do not hit it with metal or you get a shock."),
    "fearme": ("別的敵對實體怕它，待在旁邊很安全。", "Other hostiles fear it. Standing beside it is safe."),
    "blind": ("被打中會看不見。", "Its hits blind you."),
    "leap": ("跳得很高。", "Leaps high."),
    "mirror": ("你不動，它也不動。", "When you stop, it stops."),
    "ideas": ("跟牠說話，偶爾會得到小小的好處。", "Talk to it and sometimes you gain a small boon."),
    "vend": ("拿杏仁水、鐵錠或金粒跟它換東西，代價是一點理智。", "Trades for almond water, iron ingots or gold nuggets, and a little of your sanity."),
    "trade": ("可以跟牠買東西。", "Trades with you."),
    "game": ("會找你玩遊戲。贏了有獎品，輸了會痛。", "Wants to play. Winning pays; losing hurts."),
    "joke": ("會講笑話，通常讓人心情變好。", "Tells jokes. They usually help."),
    "eat": ("可以咬一口充飢，味道不好。", "You can take a bite. It is not good."),
    "heal": ("受傷時對牠按右鍵，牠會幫你治療。", "Right-click it when hurt and it heals you."),
    "gift": ("每天會送你一樣東西。", "Gives you one thing a day."),
}


def lines(e):
    """這隻實體的說明，(中文行, 英文行)。"""
    out = [AI[e["ai"]]]
    for k, v in e["tr"].items():
        if k == "disguise":
            out.append(("會打扮成別的樣子混在人群裡。&e用相機拍牠，照片不會騙人。&r", "Goes about in disguise. &eA camera is not fooled by it.&r"))
        elif k == "gaze":
            out.append(("不要盯著牠的眼睛看。", "Do not look it in the eye."))
        elif k == "patient":
            out.append(("平常只是看著你，等你受傷或分心才動手。", "Only watches, until you are hurt or distracted.") if v == "weak" else ("會先站著看你一陣子才動手，趁這時候走開。", "Watches you for a while before it moves. Leave during that time."))
        elif k == "tame":
            food = {"food": ("任何食物", "any food"), "almond": ("杏仁水", "almond water"), "minecraft:bread": ("麵包", "bread")}.get(v)
            out.append((f"餵牠{food[0]}就會變成朋友。", f"Feed it {food[1]} and it becomes a friend.") if food else ("餵對東西就會變成朋友。", "The right food makes it a friend."))
        elif k == "pet":
            out.append(("空手可以摸，摸了理智會回來一點。" + ("有時候會抓人。" if v == "scratch" else ""), "Pet it with an empty hand to regain a little sanity." + (" It may scratch." if v == "scratch" else "")))
        elif k == "guide":
            out.append(("對牠按右鍵，牠會帶你去找箱子。", "Right-click and it leads you to a chest.") if v == "chest" else ("對牠按右鍵，牠會帶你去出口。", "Right-click and it leads you to an exit."))
        elif k == "shoot":
            out.append(("會從遠處攻擊，找東西擋住自己。", "Attacks from range. Get behind something."))
        elif k == "armor":
            out.append(("一般的攻擊幾乎傷不了牠。", "Ordinary hits barely hurt it.") if float(v or 0) < 0.5 else ("很耐打。", "Takes a lot of punishment."))
        elif k == "music":
            out.append({"calm": ("牠的音樂會讓附近的敵對實體平靜下來。", "Its music calms hostiles nearby."), "loud": ("音樂太大聲，會把別的東西引過來。", "The music is loud and draws other things in.")}.get(v, ("牠的音樂讓人心情變好。", "Its music lifts your spirits.")))
        elif k == "talks":
            continue
        else:
            out.append(TRAIT[k])
    if e["fx"] and e["dmg"]:
        out.append(FX[e["fx"]])
    if e["aura"] > 0 and e["ai"] != "stalker":
        out.append(("待在附近會掉理智。", "Your sanity drains near it."))
    if e["uniq"]:
        out.append(("同一層只會有一個。", "Only one to a level."))
    return [a for a, _ in out], [b for _, b in out]


def where(e):
    lv = sorted(int(x[6:]) for x in e["levels"])
    if not lv:
        return "紀錄沒有寫清楚牠在哪裡。", "The records do not say where it lives."
    s = "、".join(map(str, lv[:10])), ", ".join(map(str, lv[:10]))
    return (f"Level {s[0]}" + (f"，還有另外 {len(lv) - 10} 層" if len(lv) > 10 else ""), f"Level {s[1]}" + (f" and {len(lv) - 10} more" if len(lv) > 10 else ""))
