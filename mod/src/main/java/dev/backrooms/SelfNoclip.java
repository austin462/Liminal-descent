package dev.backrooms;

import dev.backrooms.graph.LevelGraph;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;

/**
 * 主動切出：在同一層待夠久（遊戲規則 backroomsNoclipDelay，預設 300 秒）之後，按住按鍵三秒，就能把自己推出這一層。
 * 換層、死亡、在同一層的別處醒來，時間都重新算。
 */
public final class SelfNoclip {
    public static final String KEY_NAME = "key.backrooms.noclip";
    private static final String STAY = "backrooms_noclip_stay";
    /** 半秒一次，第 7 次＝按滿三秒。 */
    private static final int NEED = 7;

    private record Hold(int last, int n) {}
    private static final java.util.Map<java.util.UUID, Hold> HOLDS = new java.util.HashMap<>();

    public static GameRules.Key<GameRules.IntegerValue> DELAY;

    static void rules() { DELAY = GameRules.register("backroomsNoclipDelay", GameRules.Category.PLAYER, GameRules.IntegerValue.create(300)); }

    /** 負數＝關掉。 */
    private static int delay(ServerPlayer p) { return p.level().getGameRules().getInt(DELAY); }

    private static CompoundTag stay(ServerPlayer p) {
        CompoundTag t = p.getPersistentData().getCompound(STAY);
        String here = p.level().dimension().location().toString();
        if (!t.getString("in").equals(here)) { t = new CompoundTag(); t.putString("in", here); }
        p.getPersistentData().put(STAY, t);
        return t;
    }

    static void arrived(ServerPlayer p) { p.getPersistentData().remove(STAY); }

    static void forget(ServerPlayer p) { HOLDS.remove(p.getUUID()); SPOKE.remove(p.getUUID()); }

    /** 測試用：假裝已經多待了幾秒。 */
    public static void skip(ServerPlayer p, int secs) { CompoundTag t = stay(p); t.putInt("secs", t.getInt("secs") + secs); }

    /** 在後室裡每秒一次。 */
    static void second(ServerPlayer p) {
        if (p.isSpectator()) return;
        CompoundTag t = stay(p);
        t.putInt("secs", t.getInt("secs") + 1);
        if (t.getInt("secs") >= delay(p) && delay(p) > 0 && !t.getBoolean("told")) {
            t.putBoolean("told", true);
            say(p, "ready", Component.keybind(KEY_NAME));
            p.playNotifySound(ModSounds.LIGHT_BUZZ.get(), SoundSource.AMBIENT, 0.35f, 0.6f);
        }
    }

    /** 玩家還按著鍵（半秒一次）。 */
    public static void onHold(ServerPlayer p) {
        if (p.isSpectator() || !p.isAlive() || p.isOnPortalCooldown()) { forget(p); return; }
        Hold h = HOLDS.get(p.getUUID());
        int gap = h == null ? 1000 : p.tickCount - h.last;
        if (gap >= 0 && gap < 5) return;                                  // 網路卡住後一次湧進來的不算
        int n = gap < 0 || gap > 25 ? 1 : h.n + 1;
        HOLDS.put(p.getUUID(), new Hold(p.tickCount, n));
        if (!Levels.isBackrooms(p.level().dimension())) { if (n == 1) say(p, "not_here"); return; }
        if (delay(p) < 0) { if (n == 1) say(p, "off"); return; }
        int left = delay(p) - stay(p).getInt("secs");
        if (left > 0) {
            say(p, "wait", String.format(java.util.Locale.ROOT, "%d:%02d", left / 60, left % 60));
            if (n == 1) p.playNotifySound(SoundEvents.STONE_HIT, SoundSource.BLOCKS, 0.7f, 0.5f);
            HOLDS.put(p.getUUID(), new Hold(p.tickCount, 1));             // 時間到了也要從頭按滿三秒
            return;
        }
        say(p, "pushing");
        if (n % 2 == 1) p.playNotifySound(ModSounds.LIGHT_BUZZ.get(), SoundSource.AMBIENT, 0.3f + n * 0.1f, 0.6f + n * 0.08f);
        if (n >= 3) p.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 80, 0, false, false));
        if (n < NEED) return;
        forget(p);
        leave(p);
    }

    /** 有切出記錄的層照切出記錄走；沒有的，從這一層 Wiki 上寫的其他出口裡挑一個；連出口都沒有，就退回上一個做好的層。 */
    private static void leave(ServerPlayer p) {
        ResourceKey<Level> here = p.level().dimension();
        LevelGraph.Node node = LevelGraph.get(here);
        LevelGraph.Exit e = LevelGraph.pick(usable(node.noclip(), here), p.getRandom().nextLong());
        if (e == null) e = LevelGraph.pick(usable(node.all(), here), p.getRandom().nextLong());
        ResourceKey<Level> to = e != null ? e.to() : Noclip.lastBuilt(p);
        if (to == here) to = here == Levels.LEVEL_1.key() ? Levels.LEVEL_0.key() : Levels.LEVEL_1.key();
        Noclip.travel(p, to, Noclip.Mode.NOCLIP);
    }

    private static List<LevelGraph.Exit> usable(List<LevelGraph.Exit> list, ResourceKey<Level> here) {
        List<LevelGraph.Exit> out = new ArrayList<>();
        for (LevelGraph.Exit e : list) if (e.to() != here && (Levels.isBackrooms(e.to()) || LevelGraph.pseudo(e.to()))) out.add(e);
        return out;
    }

    /** 剛剛說過話：別的提示先讓開，不要蓋掉。 */
    private static final java.util.Map<java.util.UUID, Integer> SPOKE = new java.util.HashMap<>();
    static boolean speaking(ServerPlayer p) { int ago = p.tickCount - SPOKE.getOrDefault(p.getUUID(), -1000); return ago >= 0 && ago < 60; }

    private static void say(ServerPlayer p, String key, Object... a) { SPOKE.put(p.getUUID(), p.tickCount); p.displayClientMessage(Component.translatable("backrooms.noclip_key." + key, a), true); }

    private SelfNoclip() {}
}
