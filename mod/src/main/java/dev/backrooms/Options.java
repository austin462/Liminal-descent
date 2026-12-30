package dev.backrooms;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.GameRules;
import net.neoforged.fml.ModList;

/**
 * 玩家可以調整的東西。真正的值是遊戲規則（跟著存檔走）；任務書的「遊戲設定」那一頁只是按鈕：
 * 每個選項是一個任務，打勾 → 執行 /backrooms option → 改遊戲規則，然後這裡把同一排的其他選項取消，只留現在的值亮著。
 * 選項和任務 ID 由 tools/options_def.py 產生（backrooms_options.json）。
 */
public final class Options {
    public static GameRules.Key<GameRules.IntegerValue> SPAWN, DAMAGE, SANITY;
    /** 設定名 → 值 → 任務 ID。 */
    private static final Map<String, Map<String, String>> QUESTS = load();
    private static final Map<UUID, Map<String, Integer>> SHOWN = new HashMap<>();

    private static Map<String, Map<String, String>> load() {
        var in = Options.class.getResourceAsStream("/backrooms_options.json");
        return in == null ? Map.of() : new Gson().fromJson(new InputStreamReader(in, StandardCharsets.UTF_8), new TypeToken<LinkedHashMap<String, LinkedHashMap<String, String>>>() {}.getType());
    }

    static void rules() {
        SPAWN = GameRules.register("backroomsEntityRate", GameRules.Category.SPAWNING, GameRules.IntegerValue.create(100));
        DAMAGE = GameRules.register("backroomsEntityDamage", GameRules.Category.MOBS, GameRules.IntegerValue.create(100));
        SANITY = GameRules.register("backroomsSanityLoss", GameRules.Category.PLAYER, GameRules.IntegerValue.create(100));
    }

    public static float factor(net.minecraft.world.level.Level l, GameRules.Key<GameRules.IntegerValue> k) { return Math.clamp(l.getGameRules().getInt(k), 0, 1000) / 100f; }

    private static GameRules.Key<GameRules.IntegerValue> rule(String key) {
        return switch (key) {
            case "death" -> Home.LOSS;
            case "spawn" -> SPAWN;
            case "damage" -> DAMAGE;
            case "sanity" -> SANITY;
            case "noclip" -> SelfNoclip.DELAY;
            default -> null;
        };
    }

    public static java.util.Set<String> keys() { return QUESTS.keySet(); }

    /** 改設定。沒有這個設定 → false。 */
    public static boolean set(MinecraftServer server, String key, int value) {
        var k = rule(key);
        if (k == null) return false;
        server.getGameRules().getRule(k).set(value, server);
        return true;
    }

    static void forget(ServerPlayer p) { SHOWN.remove(p.getUUID()); }

    /** 每秒一次：任務書上亮著的選項要和遊戲規則一致（用指令改的也算）。 */
    static void second(ServerPlayer p) {
        if (!ModList.get().isLoaded("ftbquests")) return;
        Map<String, Integer> shown = SHOWN.computeIfAbsent(p.getUUID(), u -> new HashMap<>());
        QUESTS.forEach((key, values) -> {
            int now = p.server.getGameRules().getInt(rule(key));
            Integer was = shown.put(key, now);
            if (was != null && was == now) return;
            CommandSourceStack src = p.createCommandSourceStack().withPermission(4).withSuppressedOutput();
            values.forEach((v, id) -> { if (Integer.parseInt(v) != now) p.server.getCommands().performPrefixedCommand(src, "ftbquests change_progress @s reset " + id); });
            String id = values.get(String.valueOf(now));
            if (id != null) p.server.getCommands().performPrefixedCommand(src, "ftbquests change_progress @s complete " + id);
        });
    }

    private Options() {}
}
