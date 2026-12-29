package dev.backrooms.entity;

import static dev.backrooms.obj.Obj.*;

import com.google.gson.JsonParser;
import dev.backrooms.BackroomsMod;
import dev.backrooms.Bounds;
import dev.backrooms.Levels;
import dev.backrooms.ModBlocks;
import dev.backrooms.ModEntities;
import dev.backrooms.Noclip;
import dev.backrooms.Sanity;
import dev.backrooms.gen.NineHundreds1.L906;
import dev.backrooms.net.GazePayload;
import dev.backrooms.net.TalkPayload;
import dev.backrooms.obj.Obj;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.ServerChatEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

/**
 * Entity 140「Blanche」與她的天鵝座檔案館（Level 906）。照 Wiki：
 * 進來的唯一方法是她的簽名；離開只能客氣地請她開門；對她無禮會被警告、責備、按住，然後送回原來的地方。
 * 紀錄都在 pd 的 bl_*：bl_from 從哪來、bl_strike 失禮幾次、bl_trust 交情、bl_q 說過哪些事、bl_cup 茶還沒喝。
 */
@EventBusSubscriber(modid = BackroomsMod.MODID)
public final class Blanche {
    public static final int N = 140;
    private static final int QUESTIONS = 7, TOUR = 5;
    private static final ResourceKey<Level> HOME = level("level_906");
    private static final List<String> SAFE = new ArrayList<>(), COLD = new ArrayList<>();
    private static final Pattern RUDE = Pattern.compile("幹你|干你|操你|他媽|他妈|媽的|妈的|靠北|靠杯|白痴|智障|去死|滾開|滚开|垃圾|\\b(fuck\\w*|shit|bitch|asshole|idiot|stupid|moron)\\b", Pattern.CASE_INSENSITIVE);
    private static final ArrayDeque<BlockPos> PILES = new ArrayDeque<>();

    static {
        var in = Blanche.class.getResourceAsStream("/backrooms_safe.json");
        if (in != null) {
            var o = JsonParser.parseReader(new java.io.InputStreamReader(in, java.nio.charset.StandardCharsets.UTF_8)).getAsJsonObject();
            o.getAsJsonArray("safe").forEach(e -> SAFE.add(e.getAsString()));
            o.getAsJsonArray("cold").forEach(e -> COLD.add(e.getAsString()));
        }
    }

    static boolean here(ServerPlayer p) { return p.level().dimension() == HOME; }
    private static String key(ServerPlayer p) { return p.level().dimension().location().getPath(); }
    private static Component line(String k, Object... a) { return Component.translatable("backrooms.blanche." + k, a); }

    // ---------------------------------------------------------------- 進來：她的簽名

    /** 用手指由左到右劃過簽名。四周慢慢變白，兩秒後在她的辦公室。 */
    public static void sign(ServerPlayer p, ItemStack letter) {
        if (here(p)) { bar(p, "blanche.already"); return; }
        if (p.isShiftKeyDown() && (letter.is(Items.WRITTEN_BOOK) || letter.is(Items.WRITABLE_BOOK) || letter.is(Items.PAPER))) {      // 夾在書頁裡的信會送到她的桌上
            if (pending(p, "blanche_reply")) { bar(p, "blanche.letter_wait"); return; }
            letter.shrink(1);
            sound(p, SoundEvents.BOOK_PAGE_TURN, 1, 0.8f);
            say(p, "blanche.letter");
            later(p, 180 * SEC, "blanche_reply");
            return;
        }
        if (now(p.level()) < pd(p).getLong("bl_ban")) { say(p, "blanche.banned"); return; }
        if (pending(p, "blanche_in")) return;
        say(p, "blanche.sign");
        sound(p, SoundEvents.AMETHYST_BLOCK_CHIME, 1, 0.7f);
        for (ServerPlayer q : company(p)) white(q, 9);
        later(p, 40, "blanche_in", t -> t.putString("dim", p.level().dimension().location().toString()));
    }

    /** 碰得到你的人會一起過去。 */
    private static List<ServerPlayer> company(ServerPlayer p) {
        return new ArrayList<>(p.serverLevel().getPlayers(q -> q == p || q.isAlive() && !q.isSpectator() && q.distanceTo(p) < 1.6 && now(q.level()) >= pd(q).getLong("bl_ban")));
    }

    private static void white(ServerPlayer p, int state) { PacketDistributor.sendToPlayer(p, new GazePayload(state)); }

    /** ObjectLife 的佇列到期。 */
    public static void due(ServerPlayer p, String k, CompoundTag t) {
        switch (k) {
            case "blanche_in" -> {
                if (!p.level().dimension().location().toString().equals(t.getString("dim"))) { white(p, 10); return; }
                for (ServerPlayer q : company(p)) arrive(q);
            }
            case "blanche_reply" -> {
                ItemStack s = Obj.stack("blanche_letter", 1);
                int n = Math.min(4, pd(p).getInt("bl_letters"));
                pd(p).putInt("bl_letters", n + 1);
                edit(s, x -> x.putInt("n", n));
                give(p, s);
                sound(p, SoundEvents.BOOK_PAGE_TURN, 1, 1.2f);
                say(p, "blanche.reply");
            }
            case "blanche_out" -> out(p);
            default -> { }
        }
    }

    private static void arrive(ServerPlayer p) {
        CompoundTag d = pd(p);
        d.putString("bl_from", p.level().dimension().location().toString());
        d.putInt("bl_visits", d.getInt("bl_visits") + 1);
        d.remove("bl_strike"); d.remove("bl_door");
        Noclip.travel(p, HOME, Noclip.Mode.THRESHOLD);
        p.connection.teleport(L906.OFFICE.getX() + 0.5, L906.OFFICE.getY(), L906.OFFICE.getZ() + 0.5, 0, 0);      // 面向書桌
        white(p, 10);
        d.putInt("bl_greet", 5);
        BackroomsEntity b = who(p.serverLevel());
        if (b != null) stand(b, L906.DESK, p);
    }

    // ---------------------------------------------------------------- 她本人

    /** 這一層的 Blanche；不在就讓她出現。整層只有一個。 */
    static BackroomsEntity who(ServerLevel l) {
        var type = ModEntities.MOBS.get(N).get();
        List<BackroomsEntity> all = new ArrayList<>();
        for (var e : l.getEntities(type, e -> e.isAlive())) all.add(e);
        for (int i = 1; i < all.size(); i++) all.get(i).discard();
        if (!all.isEmpty()) return all.get(0);
        BackroomsEntity b = type.create(l);
        if (b == null) return null;
        l.getChunk(L906.DESK);
        b.moveTo(L906.DESK.getX() + 0.5, L906.DESK.getY(), L906.DESK.getZ() + 0.5, 180, 0);
        b.finalizeSpawn(l, l.getCurrentDifficultyAt(L906.DESK), MobSpawnType.EVENT, null);
        b.setPersistenceRequired();
        l.addFreshEntity(b);
        return b;
    }

    /** 她不走路過來：只是忽然就在那裡了。 */
    private static void stand(BackroomsEntity b, BlockPos at, ServerPlayer look) {
        ServerLevel l = (ServerLevel) b.level();
        l.sendParticles(ParticleTypes.END_ROD, b.getX(), b.getY() + 1, b.getZ(), 12, 0.3, 0.7, 0.3, 0.01);
        b.getNavigation().stop();
        b.teleportTo(at.getX() + 0.5, at.getY(), at.getZ() + 0.5);
        if (look != null) pd(look).putLong("bl_stare", now(l) + 80);
        l.sendParticles(ParticleTypes.END_ROD, b.getX(), b.getY() + 1, b.getZ(), 12, 0.3, 0.7, 0.3, 0.01);
        sound(l, b.position(), SoundEvents.AMETHYST_BLOCK_CHIME, 0.5f, 1.4f);
    }

    /** p 身邊、站得住的一格。 */
    private static BlockPos beside(ServerPlayer p, double min, double max) {
        RandomSource r = p.getRandom();
        for (int i = 0; i < 40; i++) {
            double a = r.nextDouble() * Math.PI * 2, d = min + r.nextDouble() * (max - min);
            for (int dy = 1; dy >= -2; dy--) {
                BlockPos b = BlockPos.containing(p.getX() + Math.cos(a) * d, p.getY() + dy, p.getZ() + Math.sin(a) * d);
                if (room(p.level(), b)) return b;
            }
        }
        return null;
    }

    /** p 面前兩三格；沒位置就旁邊。 */
    private static BlockPos front(ServerPlayer p) {
        for (int a : new int[]{0, 25, -25, 50, -50, 75, -75}) for (double d = 2.5; d <= 4; d += 0.75) {
            BlockPos b = BlockPos.containing(p.position().add(Vec3.directionFromRotation(0, p.getYRot() + a).scale(d)));
            if (room(p.level(), b) && p.level().clip(new net.minecraft.world.level.ClipContext(p.getEyePosition(), Vec3.atCenterOf(b.above()), net.minecraft.world.level.ClipContext.Block.VISUAL, net.minecraft.world.level.ClipContext.Fluid.NONE, p)).getType() == net.minecraft.world.phys.HitResult.Type.MISS) return b;
        }
        return beside(p, 1.5, 4);
    }

    private static boolean room(Level l, BlockPos b) { return l.getBlockState(b.below()).isFaceSturdy(l, b.below(), net.minecraft.core.Direction.UP) && l.getBlockState(b).isAir() && l.getBlockState(b.above()).isAir(); }

    private static void speak(ServerPlayer p, String k, Object... a) {
        p.sendSystemMessage(Component.literal("<").append(ModEntities.MOBS.get(N).get().getDescription()).append("> ").append(line(k, a)));
    }

    // ---------------------------------------------------------------- 對話

    private static void show(ServerPlayer p, BackroomsEntity b, Component c, List<String> opts) {
        CompoundTag d = pd(p);
        d.putString("bl_opts", String.join(" ", opts));
        PacketDistributor.sendToPlayer(p, new TalkPayload(b.getId(), c, opts));
        b.getNavigation().stop();
        b.lookAt(net.minecraft.commands.arguments.EntityAnchorArgument.Anchor.EYES, p.getEyePosition());
    }

    private static void show(ServerPlayer p, BackroomsEntity b, Component c, String... opts) { show(p, b, c, List.of(opts)); }

    private static void close(ServerPlayer p) { pd(p).remove("bl_opts"); PacketDistributor.sendToPlayer(p, new TalkPayload(0, Component.empty(), List.of())); }

    /** 右鍵她。 */
    public static boolean talk(ServerPlayer p, BackroomsEntity b) {
        CompoundTag d = pd(p);
        if (!here(p)) {                                                                    // 在別的層遇到出門的她
            show(p, b, line("outside." + p.getRandom().nextInt(3)), now(p.level()) < d.getLong("bl_ban") ? new String[]{"sorry", "bye"} : new String[]{"visit", "bye"});
            return true;
        }
        if (p.getHealth() < p.getMaxHealth() * 0.5f) { heal(p, b); return true; }          // 受傷的客人先治好再說
        if (!d.getBoolean("bl_pendant") && d.getInt("bl_trust") >= 9 && d.getInt("bl_books") > 0) {
            d.putBoolean("bl_pendant", true);
            give(p, stack("blanche_pendant", 1));
            show(p, b, line("pendant"), "more", "bye");
            return true;
        }
        menu(p, b, line(d.getInt("bl_strike") > 0 ? "menu.cool" : "menu." + p.getRandom().nextInt(5)));
        return true;
    }

    private static void heal(ServerPlayer p, BackroomsEntity b) {
        p.stopRiding();
        p.connection.teleport(L906.GUEST.getX() + 0.5, L906.GUEST.getY(), L906.GUEST.getZ() + 0.5, 180, 0);
        BlockPos at = front(p);
        stand(b, at == null ? L906.GUEST : at, p);
        p.removeAllEffects();
        fx(p, MobEffects.REGENERATION, 30, 3);
        sanity(p, 30);
        show(p, b, line("heal"), "more", "bye");
    }

    private static void menu(ServerPlayer p, BackroomsEntity b, Component c) {
        CompoundTag d = pd(p);
        List<String> o = new ArrayList<>();
        if (d.getInt("bl_strike") > 0) o.add("sorry");
        if (cooling(p, "bl_tea") == 0 && !d.getBoolean("bl_cup")) o.add("tea");
        if (question(d) >= 0) o.add("talk");
        o.add("tour");
        if (books(p) > 0) o.add("return");
        if (!d.getBoolean("bl_perfume")) o.add("perfume");
        if (!d.getBoolean("bl_doll") && Sanity.get(p) < 60) o.add("dream");
        if (!d.getBoolean("bl_blanket") && COLD.contains(d.getString("bl_from").replace("backrooms:", ""))) o.add("cold");
        o.add("about");
        o.add("leave");
        o.add("bye");
        show(p, b, c, o);
    }

    private static int question(CompoundTag d) { for (int i = 0; i < QUESTIONS; i++) if ((d.getInt("bl_q") >> i & 1) == 0) return i; return -1; }

    /** 不是她借給你的書。 */
    private static int books(ServerPlayer p) {
        int n = 0;
        for (ItemStack s : p.getInventory().items) if (s.is(item("object_96")) && !tag(s).getBoolean("lent")) n += s.getCount();
        return n;
    }

    private static void trust(ServerPlayer p, int n) { pd(p).putInt("bl_trust", Math.max(0, pd(p).getInt("bl_trust") + n)); }

    private static ItemStack lent() { ItemStack s = stack("object_96", 1); edit(s, t -> t.putBoolean("lent", true)); return s; }

    /** 玩家選了一句話。只接受剛才真的給過的選項。 */
    public static void reply(ServerPlayer p, String o) {
        CompoundTag d = pd(p);
        if (o.equals("close")) { d.remove("bl_opts"); return; }
        if (!List.of(d.getString("bl_opts").split(" ")).contains(o)) return;
        BackroomsEntity b = null;
        for (BackroomsEntity e : p.level().getEntitiesOfClass(BackroomsEntity.class, p.getBoundingBox().inflate(16), e -> e.def().n() == N && e.isAlive())) b = e;
        if (b == null) { close(p); return; }
        d.remove("bl_opts");
        if (o.startsWith("a:")) {                                                          // 回答她的問題 a:題:選項
            String[] s = o.split(":");
            int q = Integer.parseInt(s[1]);
            if ((d.getInt("bl_q") >> q & 1) == 0) { d.putInt("bl_q", d.getInt("bl_q") | 1 << q); trust(p, 1); sanity(p, 6); }
            if (question(d) >= 0) show(p, b, line("r." + q + "." + s[2]), "talk", "more", "bye"); else show(p, b, line("r." + q + "." + s[2]), "more", "bye");
            return;
        }
        if (o.startsWith("go:")) { open(p, b, o.substring(3)); return; }
        switch (o) {
            case "bye" -> { close(p); speak(p, here(p) ? "bye" : "bye_out"); }
            case "more" -> menu(p, b, line("menu." + p.getRandom().nextInt(5)));
            case "visit" -> { close(p); for (ServerPlayer q : company(p)) { white(q, 9); arrive(q); } }
            case "sorry" -> {
                if (!here(p)) { d.remove("bl_ban"); show(p, b, line("forgive_out"), "visit", "bye"); }
                else { d.putInt("bl_strike", Math.max(0, d.getInt("bl_strike") - 1)); show(p, b, line("forgive"), "more", "bye"); }
            }
            case "tea" -> show(p, b, line("tea.invite"), "tea_yes", "tea_no");
            case "tea_no" -> menu(p, b, line("tea.no"));
            case "tea_yes" -> {
                go(p, L906.TEA, 0);
                BlockPos at = front(p);
                stand(b, at == null ? L906.TEA : at, p);
                ItemStack cup = stack("blanche_tea", 1);
                int kind = p.getRandom().nextInt(6);
                edit(cup, t -> t.putInt("n", kind));
                give(p, cup);
                d.putBoolean("bl_cup", true);
                sound(p, SoundEvents.BREWING_STAND_BREW, 0.6f, 1.3f);
                show(p, b, line("tea.pour." + kind), question(d) >= 0 ? new String[]{"talk", "bye"} : new String[]{"about", "bye"});
            }
            case "talk" -> {
                int q = question(d);
                if (q < 0) { menu(p, b, line("menu.0")); return; }
                show(p, b, line("q." + q), "a:" + q + ":0", "a:" + q + ":1", "a:" + q + ":2");
            }
            case "about" -> show(p, b, line("about." + p.getRandom().nextInt(8)), "about", "more", "bye");
            case "tour" -> tour(p, b, 0);
            case "tour_next" -> tour(p, b, d.getInt("bl_tour") + 1);
            case "perfume" -> { d.putBoolean("bl_perfume", true); trust(p, 1); give(p, stack("blanche_perfume", 1)); show(p, b, line("perfume"), "more", "bye"); }
            case "dream" -> { d.putBoolean("bl_doll", true); give(p, stack("blanche_doll", 1)); sanity(p, 20); show(p, b, line("dream"), "more", "bye"); }
            case "cold" -> { d.putBoolean("bl_blanket", true); give(p, stack("blanche_blanket", 1)); show(p, b, line("cold"), "more", "bye"); }
            case "return" -> {
                int n = books(p);
                for (ItemStack s : p.getInventory().items) if (s.is(item("object_96")) && !tag(s).getBoolean("lent")) s.setCount(0);
                d.putInt("bl_books", d.getInt("bl_books") + n);
                trust(p, Math.min(3, n));
                give(p, stack("blanche_bento", 1));
                if (count(p, "object_96") == 0) { give(p, lent()); show(p, b, line("return.lend", n), "more", "bye"); } else show(p, b, line("return", n), "more", "bye");
            }
            case "leave", "other" -> {
                if (d.getBoolean("bl_cup") && count(p, "blanche_tea") > 0) { show(p, b, line("tea.finish"), "more", "bye"); return; }
                List<String> l = new ArrayList<>();
                String from = d.getString("bl_from").replace("backrooms:", "");
                if (SAFE.contains(from)) l.add("go:" + from);
                List<String> pool = new ArrayList<>(SAFE);
                Collections.shuffle(pool, new java.util.Random(p.getRandom().nextLong()));
                if (o.equals("leave")) { pool.removeAll(List.of("level_1", "level_4", "level_11")); pool.addAll(0, List.of("level_1", "level_4", "level_11")); }
                for (String s : pool) if (l.size() < 6 && !l.contains("go:" + s)) l.add("go:" + s);
                l.add("other"); l.add("more");
                show(p, b, line(o.equals("other") ? "leave.other" : SAFE.contains(from) || from.isEmpty() ? "leave" : "leave.danger"), l);
            }
            default -> close(p);
        }
    }

    private static void go(ServerPlayer p, BlockPos at, float yaw) {
        p.stopRiding();
        p.connection.teleport(at.getX() + 0.5, at.getY(), at.getZ() + 0.5, yaw, 0);
        p.fallDistance = 0;
    }

    private static void tour(ServerPlayer p, BackroomsEntity b, int step) {
        if (step >= TOUR) { if (!pd(p).getBoolean("bl_toured")) { pd(p).putBoolean("bl_toured", true); trust(p, 1); } menu(p, b, line("tour.end")); return; }
        pd(p).putInt("bl_tour", step);
        go(p, new BlockPos[]{L906.HALL, L906.STACKS, L906.TEA, L906.GUEST, L906.OFFICE}[step], new float[]{180, 0, 0, 180, 0}[step]);
        BlockPos at = front(p);
        if (at != null) stand(b, at, p);
        show(p, b, line("tour." + step), "tour_next", "more");
    }

    // ---------------------------------------------------------------- 離開：她為你開的門

    private static void open(ServerPlayer p, BackroomsEntity b, String to) {
        if (!SAFE.contains(to) || p.server.getLevel(level(to)) == null) return;
        close(p);
        shut(p);
        BlockPos at = null;
        Vec3 f = Vec3.directionFromRotation(0, p.getYRot());
        for (double d = 2.5; d <= 5 && at == null; d += 0.5) { BlockPos t = BlockPos.containing(p.position().add(f.scale(d))); if (room(p.level(), t)) at = t; }
        if (at == null) at = beside(p, 2, 5);
        if (at == null) return;
        BlockState s = ModBlocks.more("archive_exit");
        p.level().setBlock(at, s, 2);
        p.level().setBlock(at.above(), s, 2);
        CompoundTag t = new CompoundTag();
        t.putLong("at", at.asLong()); t.putString("to", to); t.putLong("end", now(p.level()) + 60 * SEC);
        pd(p).put("bl_door", t);
        sound(p, SoundEvents.AMETHYST_BLOCK_CHIME, 1, 1);
        p.serverLevel().sendParticles(ParticleTypes.END_ROD, at.getX() + 0.5, at.getY() + 1, at.getZ() + 0.5, 40, 0.4, 0.9, 0.4, 0.02);
        if (count(p, "object_96") == 0 && pd(p).getInt("bl_trust") > 0 && pd(p).getInt("bl_strike") == 0) { give(p, lent()); speak(p, "lend"); }      // 好客人可以帶一本走，隨時回來
        speak(p, "door", Component.translatable("backrooms.level." + to));
    }

    private static void shut(ServerPlayer p) {
        CompoundTag t = pd(p).getCompound("bl_door");
        pd(p).remove("bl_door");
        ServerLevel l = p.server.getLevel(HOME);
        if (!t.contains("at") || l == null) return;
        BlockPos at = BlockPos.of(t.getLong("at"));
        for (BlockPos b : new BlockPos[]{at, at.above()}) if (l.getBlockState(b).is(ModBlocks.more("archive_exit").getBlock())) l.setBlock(b, Blocks.AIR.defaultBlockState(), 2);
    }

    // ---------------------------------------------------------------- 規矩

    /** 失禮：警告 → 責備 → 被看不見的力量按住，送回原來的地方。 */
    public static void offend(ServerPlayer p, String why) {
        if (!here(p)) { speak(p, "rude_out"); return; }
        CompoundTag d = pd(p);
        if (p.isCreative() || pending(p, "blanche_out") || now(p.level()) < d.getLong("bl_rude")) return;
        d.putLong("bl_rude", now(p.level()) + 40);
        int n = d.getInt("bl_strike") + 1;
        d.putInt("bl_strike", n);
        trust(p, -1);
        close(p);
        BackroomsEntity b = who(p.serverLevel());
        if (b != null) { BlockPos at = front(p); if (at != null) stand(b, at, p); }
        if (n < 3) { speak(p, "rude." + why); if (n == 2) speak(p, "rude.last"); return; }
        speak(p, "rude.out");
        fx(p, MobEffects.MOVEMENT_SLOWDOWN, 5, 9);
        fx(p, MobEffects.JUMP, 5, 128);
        fx(p, MobEffects.WEAKNESS, 5, 9);
        fx(p, MobEffects.DIG_SLOWDOWN, 5, 9);
        sound(p, SoundEvents.BEACON_DEACTIVATE, 1, 1.4f);
        later(p, 70, "blanche_out");
    }

    private static void out(ServerPlayer p) {
        CompoundTag d = pd(p);
        d.remove("bl_strike"); d.remove("bl_cup");
        d.putLong("bl_ban", now(p.level()) + DAY);
        for (ItemStack s : p.getInventory().items) if (s.is(item("object_96")) && tag(s).getBoolean("lent")) s.setCount(0);      // 借的書收回去
        ResourceKey<Level> to = home(p);
        Noclip.travel(p, to, Noclip.Mode.NOCLIP);
    }

    private static ResourceKey<Level> home(ServerPlayer p) {
        String f = pd(p).getString("bl_from");
        return f.startsWith("backrooms:level_") && !f.endsWith("level_906") ? level(f.substring(10)) : Levels.LEVEL_1.key();
    }

    /** 打她沒有用。 */
    static float hurt(BackroomsEntity b, net.minecraft.world.damagesource.DamageSource src) {
        if (src.is(net.minecraft.tags.DamageTypeTags.BYPASSES_INVULNERABILITY)) return 1;
        if (src.getEntity() instanceof ServerPlayer p) offend(p, "hit");
        return 0;
    }

    /** 牆敲不破，但是對著它敲超過兩秒一樣失禮。 */
    @SubscribeEvent
    public static void onDig(net.neoforged.neoforge.event.entity.player.PlayerInteractEvent.LeftClickBlock e) {
        if (!(e.getEntity() instanceof ServerPlayer p) || !here(p) || p.isCreative()) return;
        CompoundTag d = pd(p);
        if (e.getAction() == net.neoforged.neoforge.event.entity.player.PlayerInteractEvent.LeftClickBlock.Action.START) { d.putLong("bl_dig", now(p.level())); d.putBoolean("bl_digb", p.level().getBlockState(e.getPos()).getBlock().getDescriptionId().matches(".*(shelf|book).*")); }
        else d.remove("bl_dig");
    }

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onBreak(BlockEvent.BreakEvent e) {
        if (!(e.getPlayer() instanceof ServerPlayer p) || !here(p) || p.isCreative()) return;
        if (!Bounds.isOriginal(p.serverLevel(), e.getPos(), e.getState())) return;
        e.setCanceled(true);
        offend(p, e.getState().getBlock().getDescriptionId().contains("shelf") || e.getState().getBlock().getDescriptionId().contains("book") ? "steal" : "break");
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onChat(ServerChatEvent e) {
        ServerPlayer p = e.getPlayer();
        if (!here(p) || !RUDE.matcher(e.getRawText()).find()) return;
        e.setCanceled(true);                                                               // 那句話沒有發出聲音
        p.server.execute(() -> { bar(p, "blanche.mute"); offend(p, "swear"); });
    }

    /** 右鍵圖書館裡的東西。 */
    @SubscribeEvent
    public static void onUse(PlayerInteractEvent.RightClickBlock e) {
        if (!(e.getEntity() instanceof ServerPlayer p) || e.getHand() != net.minecraft.world.InteractionHand.MAIN_HAND || !p.level().dimension().location().getNamespace().equals("backrooms")) return;
        BlockState s = p.level().getBlockState(e.getPos());
        String id = BuiltInRegistries.BLOCK.getKey(s.getBlock()).getPath();
        RandomSource r = p.getRandom();
        switch (id) {
            case "blanche_book" -> sign(p, ItemStack.EMPTY);                               // 書店裡那一本也是她簽的
            case "captain_plush_lo", "captain_plush_hi" -> {
                if (cooling(p, "bl_hug") > 0) { bar(p, "blanche.hug_again"); return; }
                cool(p, "bl_hug", 5 * 60 * SEC);
                sanity(p, 15); say(p, "blanche.hug"); sound(p, SoundEvents.WOOL_PLACE, 1, 0.8f);
            }
            case "reading_shelf" -> say(p, "blanche.list." + r.nextInt(17));
            case "archive_shelf_0", "archive_shelf_1", "archive_shelf_2", "book_pile" -> { bar(p, "blanche.shelf." + r.nextInt(14)); sound(p, SoundEvents.BOOK_PAGE_TURN, 0.7f, 1); }
            case "columbina_mask" -> bar(p, "blanche.mask");
            case "tea_set" -> bar(p, "blanche.tea_set");
            case "piano_keys", "sheet_folder" -> {
                if (!here(p)) return;
                sound(p.level(), Vec3.atCenterOf(e.getPos()), SoundEvents.NOTE_BLOCK_HARP.value(), 0.7f, (float) Math.pow(2, (new int[]{0, 2, 4, 7, 9, 12}[r.nextInt(6)] - 6) / 12.0));
            }
            default -> { if (id.startsWith("portrait_")) bar(p, "blanche.portrait"); else return; }
        }
        p.swing(net.minecraft.world.InteractionHand.MAIN_HAND, true);
    }

    // ---------------------------------------------------------------- 每一刻

    @SubscribeEvent
    public static void onTick(PlayerTickEvent.Post e) {
        if (!(e.getEntity() instanceof ServerPlayer p) || !p.isAlive()) return;
        CompoundTag d = pd(p);
        if (d.contains("bl_dig") && now(p.level()) - d.getLong("bl_dig") > 40) { d.remove("bl_dig"); offend(p, d.getBoolean("bl_digb") ? "steal" : "break"); }
        if (p.tickCount % 3 == 0 && (d.contains("bl_opts") || now(p.level()) < d.getLong("bl_stare"))) for (BackroomsEntity b : p.level().getEntitiesOfClass(BackroomsEntity.class, p.getBoundingBox().inflate(16), x -> x.def().n() == N)) {      // 說話的時候看著你、不走開
            b.getNavigation().stop();
            b.lookAt(net.minecraft.commands.arguments.EntityAnchorArgument.Anchor.EYES, p.getEyePosition());
            b.setYBodyRot(b.getYRot());
        }
        if (p.tickCount % 4 == 0 && d.contains("bl_door")) {
            CompoundTag t = d.getCompound("bl_door");
            if (!here(p) || now(p.level()) > t.getLong("end")) shut(p);
            else if (p.getBoundingBox().intersects(new net.minecraft.world.phys.AABB(BlockPos.of(t.getLong("at"))).inflate(0.05, 1, 0.05))) {
                String to = t.getString("to");
                shut(p);
                d.remove("bl_cup"); d.remove("bl_strike");
                Noclip.travel(p, level(to), Noclip.Mode.DOOR);
                return;
            }
        }
        if (p.tickCount % 20 != 0 || !here(p) || p.isSpectator()) return;
        ServerLevel l = p.serverLevel();
        BackroomsEntity b = who(l);
        if (b == null) return;
        if (d.getInt("bl_greet") > 0) {                                                    // 白光退掉之後，她先開口
            d.putInt("bl_greet", d.getInt("bl_greet") - 1);
            if (d.getInt("bl_greet") == 2) { if (p.getHealth() < p.getMaxHealth() * 0.5f) heal(p, b); else menu(p, b, line(d.getInt("bl_visits") > 1 ? "back" : "hello")); }
            return;
        }
        // 你走遠了：她忽然出現在附近
        boolean far = b.distanceTo(p) > 26 || Math.abs(b.getY() - p.getY()) > 6;
        int away = far ? d.getInt("bl_away") + 1 : 0;
        d.putInt("bl_away", away);
        if (away > 25 && b.level().getEntitiesOfClass(ServerPlayer.class, b.getBoundingBox().inflate(16)).isEmpty()) {
            BlockPos at = beside(p, 5, 10);
            if (at != null) { stand(b, at, p); d.putInt("bl_away", 0); if (p.getRandom().nextInt(3) == 0) speak(p, "found." + p.getRandom().nextInt(4)); }
        }
        if (p.tickCount % 60 == 0) books(p, l);
    }

    /** 書自己出現，又自己不見。 */
    private static void books(ServerPlayer p, ServerLevel l) {
        RandomSource r = p.getRandom();
        BlockState pile = ModBlocks.more("book_pile");
        if (PILES.size() > 10) {
            BlockPos b = PILES.removeFirst();
            if (l.isLoaded(b) && l.getBlockState(b).is(pile.getBlock())) { l.setBlock(b, Blocks.AIR.defaultBlockState(), 2); l.sendParticles(ParticleTypes.ENCHANT, b.getX() + 0.5, b.getY() + 0.8, b.getZ() + 0.5, 20, 0.3, 0.3, 0.3, 0.4); }
        }
        BlockPos b = beside(p, 5, 14);
        if (b == null || b.getY() > 200) return;
        l.setBlock(b, pile, 2);
        l.sendParticles(ParticleTypes.ENCHANT, b.getX() + 0.5, b.getY() + 1, b.getZ() + 0.5, 24, 0.3, 0.4, 0.3, 0.6);
        PILES.addLast(b);
    }

    /** 喝完她泡的茶。 */
    public static void drank(ServerPlayer p, int kind) {
        CompoundTag d = pd(p);
        p.heal(8);
        sanity(p, 45);
        fx(p, MobEffects.REGENERATION, 20, 0);
        if (!d.getBoolean("bl_cup")) return;
        d.remove("bl_cup");
        cool(p, "bl_tea", DAY);
        trust(p, 1);
        give(p, stack("blanche_bento", 1));                                                 // 幾乎每一位有禮貌的客人都會拿到便當
        if (here(p)) speak(p, "tea.done");
    }

    private Blanche() {}
}
