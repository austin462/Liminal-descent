"""Level 901–999 的設定：照 wikidot 層級頁一條一條寫。格式同 levels_101_200.py。"""


def build(E, S):
    L = {}
    L[906] = dict(kind="LIBRARY", dtype="archive", fog=0x2A1E14, far=256, drain=-0.12, ambient="level_906", exits=[
        S("ask:e_140", "anywhere", "客氣地請 Blanche 送你離開。她會為你開一扇門，地方由你選——只要那裡是安全的", "Politely ask Blanche to see you out. She opens a door to a place you choose, as long as it is safe"),
        S("rude:e_140", "back", "對她無禮：先是警告，再是責備，最後被看不見的力量按住，送回你來的地方", "Be rude to her: first a warning, then a scolding, then an unseen force holds you and sends you back where you came from")])
    return L
