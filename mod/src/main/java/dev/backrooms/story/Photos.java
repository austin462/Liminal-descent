package dev.backrooms.story;

import dev.backrooms.BackroomsMod;
import dev.backrooms.entity.BackroomsEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import java.lang.reflect.Method;
import java.util.List;

/**
 * 相機（Exposure 模組）拍下的證據。每一種實體、每一個層級，第一次拍到各算一份。
 * 用反射接 Exposure 的事件：沒裝那個模組也能正常啟動，只是主線不再要求證據。
 */
public final class Photos {
    private static final String EVENT = "io.github.mortuusars.exposure.neoforge.api.event.FrameAddedEvent";
    private static final int[] MARKS = {1, 5, 15, 30, 60};
    private static Method holder, player, entities;
    private static boolean on;

    public static boolean on() { return on; }

    @SuppressWarnings("unchecked")
    public static void init() {
        if (!ModList.get().isLoaded("exposure")) return;
        try {
            Class<? extends Event> c = (Class<? extends Event>) Class.forName(EVENT);
            holder = c.getMethod("getCameraHolder");
            player = holder.getReturnType().getMethod("getPlayerExecutingExposure");
            entities = c.getMethod("getEntitiesInFrame");
            NeoForge.EVENT_BUS.addListener(EventPriority.NORMAL, false, (Class<Event>) c, Photos::taken);
            NeoForge.EVENT_BUS.addListener(Photos::use);
            NeoForge.EVENT_BUS.addListener(Photos::aim);
            on = true;
        } catch (ReflectiveOperationException e) {
            BackroomsMod.LOGGER.warn("Exposure is installed but its photo event was not found; photographs will not count as evidence", e);
        }
    }

    // ---------- 證據 ----------

    private static ListTag list(ServerPlayer p) { return Story.data(p).getList("photos", Tag.TAG_STRING); }

    public static int count(ServerPlayer p) { return list(p).size(); }

    /** 這件裝置要幾份證據；沒有相機模組就不要求。 */
    public static int need(Story.Device d) { return on ? d.photos() : 0; }

    static boolean add(ServerPlayer p, String id) {
        CompoundTag d = Story.data(p);
        ListTag l = list(p);
        if (l.stream().anyMatch(t -> t.getAsString().equals(id))) return false;
        l.add(StringTag.valueOf(id));
        d.put("photos", l);
        for (int m : MARKS) if (l.size() >= m) Story.award(p, "evidence_" + m);
        for (Story.Device v : Story.DEVICES)
            if (v.photos() == l.size() && Story.studied(p) >= v.studied() && Story.pages(p) >= v.page() && !Story.made(p, v.id())) Story.note(p, "ready", Component.translatable("item.backrooms." + v.id()));
        return true;
    }

    private static void taken(Event e) {
        try {
            Object who = ((java.util.Optional<?>) player.invoke(holder.invoke(e))).orElse(null);
            if (who instanceof ServerPlayer p && !p.isSpectator()) shot(p, (List<?>) entities.invoke(e));
        } catch (ReflectiveOperationException | ClassCastException x) {
            BackroomsMod.LOGGER.warn("Could not read the photograph", x);
        }
    }

    /** 快門按下去了：畫面裡的實體，再加上這一層。 */
    static void shot(ServerPlayer p, List<?> seen) {
        var dim = p.level().dimension().location();
        if (!dim.getNamespace().equals(BackroomsMod.MODID)) return;
        Component got = null;
        for (Object o : seen) {
            if (!(o instanceof BackroomsEntity b)) continue;
            String look = b.getLook();
            if (look.equals("under")) continue;                              // 還在地底下，拍不到
            String id = BuiltInRegistries.ENTITY_TYPE.getKey(b.getType()).getPath();
            Component name = b.getType().getDescription();
            if (look.startsWith("p:") || look.startsWith("i:")) p.sendSystemMessage(Story.t(look.startsWith("p:") ? "photo.disguise" : "photo.shape", name).copy().withStyle(ChatFormatting.RED));
            if (add(p, id)) {
                got = name;
                var a = p.server.getAdvancements().get(BackroomsMod.id("photo/" + id));
                if (a != null) for (String c : a.value().criteria().keySet()) p.getAdvancements().award(a, c);
            }
        }
        boolean level = dim.getPath().startsWith("level_") && add(p, dim.getPath());
        if (got == null && !level) return;
        p.playNotifySound(SoundEvents.VILLAGER_WORK_CARTOGRAPHER, SoundSource.PLAYERS, 0.7f, 1.2f);
        p.sendSystemMessage(Story.t("photo.new", got != null ? got : Component.translatable("backrooms.level." + dim.getPath()), count(p)).copy().withStyle(ChatFormatting.GREEN));
    }

    /** Blanche 的圖書館：「相機在這裡沒有用。」 */
    private static void use(PlayerInteractEvent.RightClickItem e) {
        ItemStack s = e.getItemStack();
        Level l = e.getLevel();
        if (!l.dimension().location().getPath().equals("level_906") || !camera(s)) return;
        e.setCanceled(true);
        e.setCancellationResult(InteractionResult.FAIL);
        if (e.getEntity() instanceof ServerPlayer p) p.displayClientMessage(Story.t("photo.blanche"), true);
    }

    /** 拿著相機對實體按右鍵是要拍牠，不是要跟牠說話。 */
    private static void aim(PlayerInteractEvent.EntityInteract e) {
        if (!(e.getTarget() instanceof BackroomsEntity) || !camera(e.getItemStack())) return;
        e.setCanceled(true);
        e.setCancellationResult(InteractionResult.PASS);
    }

    private static boolean camera(ItemStack s) { return BuiltInRegistries.ITEM.getKey(s.getItem()).toString().equals("exposure:camera"); }

    private Photos() {}
}
