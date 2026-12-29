package dev.backrooms;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

/** 層級本身的危害（每秒檢查一次）。 */
public final class Hazards {
    /** 戰壕口的高度：腳到這裡（或人在兩條戰壕之間）、頭頂又看得到天空，就等於離開了戰壕。 */
    private static final int PARAPET = 38;

    private static final net.minecraft.resources.ResourceLocation WEAK = BackroomsMod.id("weak_gravity");

    /** 正站在 Level 16 變成冰河期的地方？ */
    static boolean iceAge(ServerPlayer p) {
        return p.level().dimension().location().getPath().equals("level_16") && p.serverLevel().getChunkSource().getGenerator() instanceof dev.backrooms.gen.BackroomsChunkGenerator gen
                && dev.backrooms.gen.Level16Layout.ice(gen.seed(p.serverLevel().getChunkSource().randomState()), p.getBlockX(), p.getBlockZ());
    }

    /** Level 16 的雨林重力很弱；變成冰河期的地方就恢復正常。 */
    private static void gravity(ServerPlayer p) {
        String lv = p.level().dimension().location().getPath();
        boolean weak = lv.equals("level_78") || lv.equals("level_149") || lv.equals("level_463") || lv.equals("level_599") || lv.equals("level_698") || lv.equals("level_16") && !iceAge(p);     // 78：太空站，幾乎沒有重力
        var g = p.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.GRAVITY);
        var fall = p.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.SAFE_FALL_DISTANCE);
        if (g == null || fall == null || weak == g.hasModifier(WEAK)) return;
        if (weak) {
            g.addTransientModifier(new net.minecraft.world.entity.ai.attributes.AttributeModifier(WEAK, lv.equals("level_78") ? -0.9 : lv.equals("level_463") ? -0.6 : -0.7, net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
            fall.addOrUpdateTransientModifier(new net.minecraft.world.entity.ai.attributes.AttributeModifier(WEAK, 9, net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_VALUE));
        } else { g.removeModifier(WEAK); fall.removeModifier(WEAK); }
    }

    private static void cold(ServerPlayer p, boolean deadly) { if (deadly || p.getTicksFrozen() < 100) p.setTicksFrozen(deadly ? 260 : 130); }

    /** 附近不到 n 隻就補上一隻：鸚鵡、那頭牛。 */
    private static <T extends net.minecraft.world.entity.Mob> void pets(ServerPlayer p, net.minecraft.world.entity.EntityType<T> type, int n, BlockPos where) {
        if (p.level().getEntities(type, p.getBoundingBox().inflate(140), e -> true).size() >= n) return;
        T e = type.create(p.serverLevel()); if (e == null) return;
        e.moveTo(where.getX() + 0.5, where.getY(), where.getZ() + 0.5, p.getRandom().nextFloat() * 360, 0); e.setPersistenceRequired(); e.setHealth(e.getMaxHealth()); p.level().addFreshEntity(e);
    }

    private static void warn(ServerPlayer p, String key) { p.displayClientMessage(Component.translatable("backrooms.hazard." + key), true); }

    /** 每 tick：螺旋樓梯接回頂端；燈塔的光束。 */
    static void tick(ServerPlayer p) {
        String lv = p.level().dimension().location().getPath();
        if (lv.equals("level_54") && p.isAlive() && p.getY() < 15 && p.fallDistance < 12) {      // 無限往下的樓梯：每 32 格的走廊都一樣，直接接回上面（用摔的會摔死）
            var v = p.getDeltaMovement();
            p.connection.teleport(p.getX(), p.getY() + 192, p.getZ(), p.getYRot(), p.getXRot());
            p.setDeltaMovement(v);
        }
        if (!lv.equals("level_97")) return;
        int P = dev.backrooms.gen.Nineties.L97.P;
        double cx = Math.floorDiv(p.getBlockX(), P) * P + P / 2.0, cz = Math.floorDiv(p.getBlockZ(), P) * P + P / 2.0, cy = dev.backrooms.gen.Nineties.L97.LIGHT + 6;
        double an = dev.backrooms.gen.Nineties.L97.beam(p.level().getGameTime()), dx = p.getX() - cx, dz = p.getZ() - cz, d = Math.hypot(dx, dz);
        if (p.isCreative() || p.isSpectator() || d < 16 || d > 230 || p.isInWater()) return;
        double diff = Math.abs(net.minecraft.util.Mth.wrapDegrees(Math.toDegrees(Math.atan2(dz, dx) - an)));
        if (diff < 1.6 && p.level().canSeeSky(p.blockPosition().above()) && p.tickCount - p.getPersistentData().getInt("backrooms_beam") > 60) {
            p.getPersistentData().putInt("backrooms_beam", p.tickCount);
            warn(p, "beam");
            p.hurt(p.damageSources().magic(), 7);
            p.setRemainingFireTicks(40);
        }
        if (p.getPersistentData().getInt("backrooms_beam") > p.tickCount) p.getPersistentData().putInt("backrooms_beam", 0);
    }

    static void second(ServerPlayer p) {
        gravity(p);
        if (p.isCreative() || p.isSpectator()) return;
        BlockPos at = p.blockPosition();
        switch (p.level().dimension().location().getPath()) {
            case "level_49" -> {      // Wiki：試圖離開戰壕的人都瞬間死亡，防護裝備毫無效果
                var data = p.getPersistentData();
                if (p.getY() < PARAPET && dev.backrooms.gen.Trenches.inside(at.getX(), at.getZ()) || !p.level().canSeeSky(at.above())) { data.putInt("backrooms_sniper", 0); return; }
                int n = data.getInt("backrooms_sniper") + 1;
                data.putInt("backrooms_sniper", n);
                p.level().playSound(null, at, SoundEvents.GENERIC_EXPLODE.value(), SoundSource.HOSTILE, 0.5f, 2f);
                if (n == 1) p.displayClientMessage(Component.translatable("backrooms.hazard.trench"), true);
                if (n >= 3) { data.putInt("backrooms_sniper", 0); p.hurt(p.damageSources().genericKill(), Float.MAX_VALUE); }
            }
            case "level_46" -> {      // 白天酷熱、夜晚酷寒；綠洲（水邊）與室內不受影響
                if (p.tickCount % 200 >= 20 || !p.level().canSeeSky(at.above()) || p.isInWater()) return;
                boolean day = p.level().getDayTime() % 24000 < 12500;
                p.addEffect(new MobEffectInstance(day ? MobEffects.HUNGER : MobEffects.MOVEMENT_SLOWDOWN, 120, 0, true, false));
            }
            case "level_56" -> {      // 越靠近「奇點」越冷，核心是絕對零度
                double d = Math.hypot(Math.floorMod(at.getX(), 576) - 288, Math.floorMod(at.getZ(), 576) - 288);
                if (d < 90) cold(p, d < 34);
                if (d < 34) warn(p, "absolute_zero");
            }
            case "level_70", "level_93" -> {
                if (p.level().canSeeSky(at.above())) cold(p, false);
                if (p.level().dimension().location().getPath().equals("level_93") && p.isSprinting()) p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 0, true, false));     // 缺氧
            }
            case "level_88", "level_72" -> { if (p.isInWater()) cold(p, false); }
            case "level_68" -> {      // 坐在影廳的椅子上 = 被消化
                if (!p.isPassenger()) return;
                warn(p, "digest");
                if (p.tickCount % 40 < 20) p.hurt(p.damageSources().magic(), 2);
            }
            case "level_85" -> { if (p.isInWater() && p.tickCount % 40 < 20) { warn(p, "sewage"); p.hurt(p.damageSources().magic(), 1); } }
            case "level_99" -> {      // 空氣裡三成是鏽；屋子裡或戴著東西就沒事
                if (p.tickCount % 240 >= 20 || !p.level().canSeeSky(at.above()) || !p.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.HEAD).isEmpty()) return;
                warn(p, "rust");
                if (p.getHealth() > 6) p.hurt(p.damageSources().magic(), 1); else p.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 260, 0, true, false));
            }
            case "level_110", "level_129", "level_152", "level_168" -> { if (p.level().canSeeSky(at.above()) || p.level().dimension().location().getPath().equals("level_152")) cold(p, false); }
            case "level_146", "level_159" -> { if (p.level().canSeeSky(at.above())) cold(p, false); }      // 暴風雪；進到屋裡就暖了
            case "level_127" -> {      // 米黃色的牆看久了會頭痛、噁心
                if (p.tickCount % 1800 < 20 && p.tickCount > 1800) { warn(p, "headache"); p.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 160, 0, true, false)); }
            }
            case "level_141", "level_187" -> {      // 熔爐 56 度、永夏的田野：越跑越渴
                if (p.tickCount % 400 < 20) { warn(p, "heat"); p.addEffect(new MobEffectInstance(MobEffects.HUNGER, 200, p.isSprinting() ? 1 : 0, true, false)); }
            }
            case "level_154" -> { if (p.level().getBlockState(at).is(BuiltInRegistries.BLOCK.get(BackroomsMod.id("laser")))) p.hurt(p.damageSources().magic(), 3); }      // 光束會割人
            case "level_166" -> {      // 站在燈照不到的地方，人會慢慢消失
                if (p.level().getMaxLocalRawBrightness(at) > 2) { p.getPersistentData().putInt("backrooms_dark", 0); return; }
                int n = p.getPersistentData().getInt("backrooms_dark") + 1; p.getPersistentData().putInt("backrooms_dark", n);
                if (n > 6) { warn(p, "vanish"); p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 60, 0, true, false)); if (n > 14) p.hurt(p.damageSources().magic(), 2); }
            }
            case "level_172" -> {      // 纜椅坐得越久越冷
                int n = p.isPassenger() ? p.getPersistentData().getInt("backrooms_lift") + 1 : 0; p.getPersistentData().putInt("backrooms_lift", n);
                if (n > 60) cold(p, n > 420); if (n == 60 || n == 300) warn(p, "lift");
            }
            case "level_177" -> {      // 劇院的座椅：坐久了就不想站起來
                if (!p.isPassenger()) return;
                p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 200, 2, true, false));
                if (p.tickCount % 100 < 20) { warn(p, "theatre"); p.hurt(p.damageSources().magic(), 2); }
            }
            case "level_380" -> {      // 站在車道上：先聽見喇叭，再來就是車
                String on = BuiltInRegistries.BLOCK.getKey(p.level().getBlockState(p.getBlockPosBelowThatAffectsMyMovement()).getBlock()).getPath();
                int n = on.equals("deadly_road") || on.equals("yellow_concrete") ? p.getPersistentData().getInt("backrooms_road") + 1 : 0; p.getPersistentData().putInt("backrooms_road", n);
                if (n == 1) { warn(p, "road"); p.level().playSound(null, at, net.minecraft.sounds.SoundEvents.RAVAGER_ROAR, net.minecraft.sounds.SoundSource.BLOCKS, 1.2f, 0.5f); }
                if (n > 2) p.hurt(p.damageSources().flyIntoWall(), 200);
            }
            case "level_322" -> { if (p.tickCount % 900 < 20 && p.tickCount > 900) { warn(p, "strobe"); p.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 160, 0, true, false)); } }      // 一直閃的牆
            case "level_402" -> {      // 塑膠化：手腳先沒感覺
                int n = stay(p); if (n > 240 && n % 30 == 0) { if (n % 120 == 0) warn(p, "plastic"); p.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 700, n > 720 ? 1 : 0, true, false)); if (n > 480) p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 700, n > 900 ? 1 : 0, true, false)); }
            }
            case "level_405" -> {      // 每四分鐘一道浪：站在浮木或船上才不會被捲走
                int n = stay(p) % 240; if (n == 150) { warn(p, "tide_far"); p.playNotifySound(SoundEvents.ELDER_GUARDIAN_AMBIENT_LAND, SoundSource.AMBIENT, 2f, 0.5f); } if (n == 205) warn(p, "tide_near"); if (n > 205) p.playNotifySound(SoundEvents.GENERIC_EXPLODE.value(), SoundSource.AMBIENT, (n - 200) / 40f, 0.5f);
                if (n == 0 && stay(p, 0) > 0) {
                    boolean raft = p.isPassenger() || on(p).endsWith("_slab") || on(p).equals("barrel"); p.playNotifySound(SoundEvents.PLAYER_SPLASH_HIGH_SPEED, SoundSource.AMBIENT, 2f, 0.5f);
                    if (raft) warn(p, "tide_ride"); else { p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 80, 0, true, false)); p.setDeltaMovement(p.getRandom().nextDouble() * 4 - 2, 0.8, p.getRandom().nextDouble() * 4 - 2); p.hurtMarked = true; p.hurt(p.damageSources().drown(), 15); }
                }
            }
            case "level_406" -> { p.getFoodData().eat(1, 0.5f); if (p.tickCount % 60 < 20) p.heal(1); }      // 不會餓，也不會老
            case "level_407" -> {      // 待太久：昏過去，醒來在草地上
                if (Math.floorMod(at.getX(), 4096) >= 2048) return; int n = stay(p); if (n == 210) warn(p, "gravel_sleep"); if (n > 210) p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 1, true, false)); if (n > 234) p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 100, 0, true, false));
                if (n > 240) { move(p, 2048); warn(p, "gravel_wake"); }
            }
            case "level_408" -> { if (stay(p) == 44) { warn(p, "interview"); p.playNotifySound(SoundEvents.NOTE_BLOCK_BELL.value(), SoundSource.AMBIENT, 1f, 1f); } }
            case "level_412" -> { int n = stay(p); if (n % 30 == 0) { p.setHealth(Math.max(n > 1200 ? 0 : 1, p.getHealth() - 1)); if (n % 90 == 0) warn(p, "rot"); } }      // 身體慢慢少掉，但不會痛（沒有受傷的聲音和紅光）
            case "level_420" -> {      // 沒有遮蔽、沒有火就會失溫
                if (!p.level().canSeeSky(at.above()) || p.level().getBrightness(net.minecraft.world.level.LightLayer.BLOCK, at) > 9) { p.getPersistentData().putInt("backrooms_ice", 0); return; }
                int n = p.getPersistentData().getInt("backrooms_ice") + 1; p.getPersistentData().putInt("backrooms_ice", n); if (n > 90) cold(p, n > 300 || p.isInWater());
            }
            case "level_421" -> {      // 越掙扎沉得越深
                String in = BuiltInRegistries.BLOCK.getKey(p.level().getBlockState(at).getBlock()).getPath();
                if (in.equals("smooth_cilia")) { warn(p, "cilia"); p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 3, true, false)); p.setDeltaMovement(0, -0.7, 0); p.hurtMarked = true; p.hurt(p.damageSources().magic(), 2); }
                else if (p.isSprinting() || p.isSwimming()) { p.setDeltaMovement(p.getDeltaMovement().x * 0.3, -0.55, p.getDeltaMovement().z * 0.3); p.hurtMarked = true; if (p.tickCount % 200 < 20) warn(p, "balls"); }
            }
            case "level_432" -> { int n = stay(p) % 420; if (n == 390) warn(p, "power_cut"); if (n >= 390) p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 60, 0, true, false)); }      // 定時停電
            case "level_440" -> {      // 沸騰的流沙
                boolean hot = on(p).equals("boiling_sand") || p.level().getBlockState(at).is(BuiltInRegistries.BLOCK.get(BackroomsMod.id("boiling_sand"))); int n = hot ? p.getPersistentData().getInt("backrooms_boil") + 1 : 0; p.getPersistentData().putInt("backrooms_boil", n);
                if (n == 1) warn(p, "boiling"); if (n > 1) { p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 30, Math.min(4, n / 2), true, false)); p.hurt(p.damageSources().hotFloor(), 1 + n / 3); }
                if (!hot && p.tickCount % 500 < 20) { warn(p, "heat"); p.addEffect(new MobEffectInstance(MobEffects.HUNGER, 200, 0, true, false)); }
            }
            case "level_442" -> { int n = stay(p); if (n == 120 || n == 260 || n == 400) warn(p, "forget_" + (n == 120 ? 1 : n == 260 ? 2 : 3)); if (n > 260 && n % 90 == 0) p.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 120, 0, true, false)); }
            case "level_444" -> {      // 結構變換：燈暗、全部重排（四種排法輪流，往東 1024 格就是下一種）
                int n = stay(p) % 480; if (n == 470) warn(p, "shift_soon"); if (n > 470) p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 80, 0, true, false));
                if (n == 0 && stay(p, 0) > 0) { move(p, 1024); warn(p, "shift"); p.playNotifySound(SoundEvents.PISTON_CONTRACT, SoundSource.AMBIENT, 2f, 0.5f); }
            }
            case "level_451" -> { int n = stay(p); if (n == 240) warn(p, "wither_town"); if (n > 240 && n % 20 == 0) p.addEffect(new MobEffectInstance(MobEffects.HUNGER, 400, 0, true, false)); }      // 鎮上的東西一碰就爛
            case "level_456" -> {      // 零下 68 度、甲烷；重力忽然消失幾秒
                if (at.getY() < 26 && !p.level().canSeeSky(at.above())) { p.getPersistentData().putInt("backrooms_ice", 0); if (near(p, "blue_ice", 3)) cold(p, false); return; }
                int n = p.getPersistentData().getInt("backrooms_ice") + 1; p.getPersistentData().putInt("backrooms_ice", n); if (n == 8) warn(p, "deep_space"); if (n > 12) cold(p, n > 150 || p.isInWater()); if (n % 45 == 44) { warn(p, "no_gravity"); p.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 50, 3, true, false)); p.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 160, 0, true, false)); }
            }
            case "level_463" -> { int n = stay(p) % 300; if (n == 230) warn(p, "dust_storm"); if (n >= 240 && p.level().canSeeSky(at.above())) { p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 40, 0, true, false)); p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 0, true, false)); p.playNotifySound(SoundEvents.ELYTRA_FLYING, SoundSource.WEATHER, 0.4f, 0.6f); if (n % 6 == 0) p.hurt(p.damageSources().generic(), 1); } }
            case "level_466" -> { if (near(p, "firelight", 6)) { warn(p, "firelight"); p.hurt(p.damageSources().onFire(), 3); p.setRemainingFireTicks(40); p.playNotifySound(SoundEvents.BLAZE_SHOOT, SoundSource.HOSTILE, 0.6f, 1.6f); } }      // EN-466 的領土意識很強
            case "level_470" -> {      // 跨過柵欄就會回到屋裡
                int a = Math.floorMod(at.getX(), 640) - 320, b = Math.floorMod(at.getZ(), 640) - 320; if (Math.max(Math.abs(a), Math.abs(b)) > 39) { p.teleportTo(p.serverLevel(), at.getX() - a + 4.5, 43, at.getZ() - b + 5.5, p.getYRot(), 0); warn(p, "home_again"); }
                if (p.tickCount % 60 < 20) p.heal(1);
            }
            case "level_471" -> {      // 停電：待太久才會開始
                int n = stay(p); if (n < 240) return; n %= 240; if (n == 0) { warn(p, "blackout"); p.playNotifySound(SoundEvents.BEACON_DEACTIVATE, SoundSource.AMBIENT, 2f, 0.6f); } if (n < 45) { p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60, 0, true, false)); if (n % 7 == 3) p.playNotifySound(n % 2 == 0 ? SoundEvents.RAVAGER_ROAR : SoundEvents.GHAST_SCREAM, SoundSource.HOSTILE, 0.8f, 0.5f); if (n > 20 && n % 5 == 0) p.hurt(p.damageSources().generic(), 3); }
            }
            case "level_474" -> { if (at.getY() < 70) { int n = p.getPersistentData().getInt("backrooms_ice") + 1; p.getPersistentData().putInt("backrooms_ice", n); if (n == 30) warn(p, "no_answer"); if (n > 60) p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 60, 0, true, false)); if (n % 40 == 0) p.playNotifySound(SoundEvents.NOTE_BLOCK_BIT.value(), SoundSource.AMBIENT, 0.5f, 0.6f); } else p.getPersistentData().putInt("backrooms_ice", 0); }
            case "level_479" -> { int n = stay(p); if (n % 60 == 30) { warn(p, "forget_words_" + (1 + n / 60 % 3)); p.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 160, 0, true, false)); } if (n > 150 && n % 25 == 0) p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 100, 0, true, false)); if (n > 300) p.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 60, 1, true, false)); }
            case "level_480" -> {      // 誘殺陷阱：靠在貨架上的時候，有東西會笑
                if (p.getRandom().nextInt(14) != 0 || !near(p, "goods_", 1)) return; warn(p, "trap_laugh"); p.playNotifySound(SoundEvents.WITCH_CELEBRATE, SoundSource.HOSTILE, 0.7f, 1.9f);
                switch (p.getRandom().nextInt(4)) { case 0 -> { p.hurt(p.damageSources().hotFloor(), 2); p.setRemainingFireTicks(30); } case 1 -> { p.playNotifySound(SoundEvents.FIREWORK_ROCKET_BLAST, SoundSource.HOSTILE, 1f, 1f); p.hurt(p.damageSources().explosion(null, null), 4); p.setDeltaMovement(p.getLookAngle().scale(-0.8).add(0, 0.4, 0)); p.hurtMarked = true; } case 2 -> p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 200, 4, true, false)); default -> p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 160, 0, true, false)); }
            }
            case "level_481" -> { int n = stay(p) % 150; if (n == 140) warn(p, "desync"); if (n >= 140) p.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 80, 0, true, false)); if (n == 0 && stay(p, 0) > 0) { move(p, p.getRandom().nextBoolean() ? 48 : -48); p.playNotifySound(SoundEvents.ENDERMAN_TELEPORT, SoundSource.AMBIENT, 1f, 0.4f); } }
            case "level_482" -> { int n = stay(p); if (n == 120 || n > 120 && n % 180 == 0) warn(p, "whisper"); if (n > 120 && n % 60 == 0) p.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 140, 0, true, false)); if (n > 300 && n % 20 == 0) { p.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 440, 0, true, false)); p.causeFoodExhaustion(2); } if (n > 480 && n % 30 == 0) p.hurt(p.damageSources().magic(), 1); }
            case "level_483" -> { int n = stay(p); if (n == 5) { warn(p, "why_here"); p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60, 0, true, false)); } if (n % 140 == 100) { warn(p, "giggle"); p.playNotifySound(SoundEvents.WITCH_AMBIENT, SoundSource.HOSTILE, 0.35f, 1.8f); } }
            case "level_486" -> {      // 輻射會累積；越靠近反應爐越快
                double d = Math.hypot(Math.floorMod(at.getX(), 860) - 432, Math.floorMod(at.getZ(), 860) - 430); int n = stay(p, d < 60 ? 8 : d < 200 ? 2 : 1); if (d < 60) warn(p, "reactor"); else if (n % 120 < 2) warn(p, "geiger"); if (p.getRandom().nextInt(d < 60 ? 1 : 4) == 0) p.playNotifySound(SoundEvents.NOTE_BLOCK_HAT.value(), SoundSource.AMBIENT, 0.4f, 2f); if (n > 240 && p.tickCount % 200 < 20) { p.hurt(p.damageSources().magic(), n > 900 ? 3 : 1); p.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 240, 0, true, false)); }
            }
            case "level_494" -> {      // 湖邊的幻覺；進過學校的人，走出校園就會死
                int a = Math.floorMod(at.getX(), 900) - 450, b = Math.floorMod(at.getZ(), 900) - 450; var data = p.getPersistentData(); boolean ground = Math.abs(a) < 80 && Math.abs(b) < 72, inside = ground && !p.level().canSeeSky(at.above()) && Math.max(Math.abs(a) - 42, Math.abs(b) - 40) > 0; if (stay(p) <= 1) data.putBoolean("backrooms_pupil", false);
                if (inside && !data.getBoolean("backrooms_pupil")) { data.putBoolean("backrooms_pupil", true); warn(p, "pupil"); } if (!ground && data.getBoolean("backrooms_pupil")) { warn(p, "truant"); p.hurt(p.damageSources().magic(), 4); } if (Math.hypot(a, b) < 40 && p.tickCount % 400 < 20) { warn(p, "remember"); p.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 160, 0, true, false)); }
            }
            case "level_495" -> { if (p.isInWater()) { warn(p, "acheron"); p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 2, true, false)); if (p.tickCount % 60 < 20) p.hurt(p.damageSources().magic(), 2); } else if (stay(p) % 200 == 60) warn(p, "ferryman"); }
            case "level_499" -> { if (on(p).equals("black_concrete") || on(p).equals("crying_obsidian")) p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 60, 0, true, false)); }      // 迷宮裡的虛空地帶
            case "level_502" -> { int n = stay(p); if (n % 70 == 45) { warn(p, "hot_servers"); p.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 140, 0, true, false)); } if (n > 240 && n % 60 == 0) { warn(p, "wires"); p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 200, 1, true, false)); p.hurt(p.damageSources().hotFloor(), 1); } }
            case "level_505" -> {      // 它在玩你：關門、通電、抽氧氣；越靠近核心輻射越強
                int n = stay(p), P = 832; double r = Math.hypot(Math.floorMod(at.getX(), P) - 416, Math.floorMod(at.getZ(), P) - 416);
                if (r < 110) { if (n % 12 == 0) warn(p, "hate_core"); p.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 140, 0, true, false)); if (r < 40 && n % 4 == 0) p.hurt(p.damageSources().magic(), 2); }
                else switch (n % 120) { case 40 -> { warn(p, "hate_door"); p.playNotifySound(SoundEvents.IRON_DOOR_CLOSE, SoundSource.HOSTILE, 1.4f, 0.4f); } case 75 -> warn(p, "hate_floor"); case 80, 81, 82 -> { if (p.onGround() && on(p).equals("metal_grating")) p.hurt(p.damageSources().lightningBolt(), 2); } case 110 -> { warn(p, "hate_air"); p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 160, 1, true, false)); p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 160, 0, true, false)); } default -> { } }
            }
            case "level_508" -> { if (stay(p) % 80 == 50) { warn(p, "corn"); p.playNotifySound(SoundEvents.CROP_BREAK, SoundSource.HOSTILE, 1.6f, 0.5f); } }
            case "level_510" -> {      // 510 症候群：五分鐘頭暈、十分鐘咳嗽、十五分鐘天花板變高、二十五分鐘長出羽毛
                int n = stay(p); if (n % 75 == 20) { warn(p, "sos"); p.playNotifySound(SoundEvents.ZOMBIE_ATTACK_WOODEN_DOOR, SoundSource.AMBIENT, 0.25f, 0.5f); }
                if (n == 300 || n > 300 && n % 90 == 0) { warn(p, n < 600 ? "sos_dizzy" : n < 900 ? "sos_cough" : n < 1500 ? "sos_tall" : "sos_feather"); p.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 160, 0, true, false)); }
                if (n > 600 && n % 60 == 0) p.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 1300, 0, true, false)); if (n > 1500 && n % 10 == 0) { p.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 300, 0, true, false)); p.hurt(p.damageSources().magic(), 2); }
            }
            case "level_511" -> { int n = stay(p); if (n == 150 || n > 150 && n % 120 == 0) { warn(p, "plague"); p.addEffect(new MobEffectInstance(MobEffects.POISON, 100, 0, true, false)); p.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 1200, 0, true, false)); } if (n > 420 && n % 20 == 0) p.causeFoodExhaustion(4); }
            case "level_512" -> { if (on(p).equals("asphalt") && stay(p) % 40 == 30) warn(p, "entity_9"); else stay(p); }
            case "level_515" -> { if (on(p).equals("magma_block")) warn(p, "ignition"); }
            case "level_532" -> {      // 每半天天空黑白交換一次；夜裡影子會走下來
                boolean night = p.level().getGameTime() / 6000 % 2 == 1; int n = stay(p); if (at.getY() < 14) { if (n % 60 == 10) warn(p, "one_eye"); return; } if (p.level().getGameTime() % 6000 < 20) warn(p, night ? "abyss_black" : "abyss_white"); if (night) p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 80, 0, true, false)); else p.removeEffect(MobEffects.DARKNESS);
            }
            case "level_540" -> { if (p.isInWater() && near(p, "waxed_oxidized", 5)) { warn(p, "fountain"); p.addEffect(new MobEffectInstance(MobEffects.HUNGER, 600, 1, true, false)); } }
            case "level_550" -> { int n = stay(p); if (n % 90 == 60) { warn(p, "film"); p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 200, 1, true, false)); p.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 160, 0, true, false)); } }
            case "level_554" -> {      // 流血之後工廠才會醒；撐得夠久，它就膩了
                var d = p.getPersistentData(); int n = stay(p), hunt = n < 3 ? 0 : d.getInt("backrooms_clock"); if (n < 3) d.putInt("backrooms_clock", 0); if (hunt == 0 && p.getHealth() < p.getMaxHealth() - 0.5f) { hunt = 1; warn(p, "bleed"); p.playNotifySound(SoundEvents.PISTON_EXTEND, SoundSource.HOSTILE, 1.6f, 0.4f); }
                if (hunt > 0) { hunt++; d.putInt("backrooms_clock", hunt > 180 ? 0 : hunt); if (hunt % 2 == 0) p.playNotifySound(SoundEvents.WARDEN_HEARTBEAT, SoundSource.HOSTILE, 1f, 1f); if (hunt % 9 == 0 && near(p, "saw_blade", 3)) p.hurt(p.damageSources().cactus(), 4); if (hunt % 17 == 0 && near(p, "spike_floor", 2)) p.hurt(p.damageSources().cactus(), 3); if (hunt > 180) { warn(p, "bored"); p.setHealth(Math.max(p.getHealth(), p.getMaxHealth() - 0.4f)); } }
            }
            case "level_555" -> {      // 站著不動會長滿藤蔓；偶爾有星星掉下來；待得太久，人會開始往上飄
                int n = stay(p); if (p.walkDist == p.walkDistO && n % 15 == 0) { warn(p, "vines"); p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 120, 2, true, false)); }
                if (n % 110 == 80) { warn(p, "star_fall"); p.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 60, 0, true, false)); } if (n % 110 == 83) { double a = p.getRandom().nextDouble() * 6.28, r = 7 + p.getRandom().nextInt(16); BlockPos q = p.level().getHeightmapPos(net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING, at.offset((int) (Math.cos(a) * r), 0, (int) (Math.sin(a) * r))); p.level().explode(null, q.getX(), q.getY(), q.getZ(), 4, net.minecraft.world.level.Level.ExplosionInteraction.NONE); }
                if (n > 600 && n % 30 == 0) { warn(p, "ascend"); p.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 100, 0, true, false)); if (n > 780) p.hurt(p.damageSources().magic(), 6); }
            }
            case "level_557" -> { int n = stay(p); cold(p, false); if (n % 100 == 70) { warn(p, "sticky_air"); p.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 160, 0, true, false)); p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 200, 0, true, false)); } }
            case "level_559" -> { int n = stay(p); if (at.getY() < 90 && n % 80 == 30) warn(p, "blue_rain"); if (near(p, "hate_puddle", 1)) { warn(p, "hate_puddle"); p.addEffect(new MobEffectInstance(MobEffects.WITHER, 40, 0, true, false)); } }
            case "level_571" -> {      // 黑暗輪班：每隔幾分鐘，燈一間一間熄掉
                int n = stay(p) % 240; if (n == 170) warn(p, "dark_shift"); if (n >= 170 && n < 205) p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 60, 0, true, false)); if (near(p, "mold_cloud", 1)) { warn(p, "mold"); p.addEffect(new MobEffectInstance(MobEffects.POISON, 60, 0, true, false)); }
            }
            case "level_580" -> {      // 沒有機械神的世界：手電筒一拿出來就壞
                int n = stay(p); if (n % 120 == 40) warn(p, "rams"); String held = BuiltInRegistries.ITEM.getKey(p.getMainHandItem().getItem()).getPath(); if (held.contains("flashlight") && p.getMainHandItem().isDamageableItem()) { var it = p.getMainHandItem(); if (it.getDamageValue() < it.getMaxDamage() - 1) { it.setDamageValue(it.getMaxDamage() - 1); warn(p, "no_machine"); } }
            }
            case "level_586" -> { if (stay(p) % 60 == 35) { warn(p, "lost_data"); p.playNotifySound(SoundEvents.NOTE_BLOCK_BIT.value(), SoundSource.AMBIENT, 0.5f, 0.5f + p.getRandom().nextFloat()); } }
            case "level_588" -> { int n = stay(p); if (n > 300 && n % 90 == 0) { warn(p, "addict"); p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 300, 0, true, false)); } }
            case "level_598" -> {      // 光一直換位置；薄玻璃踩久了會破
                int n = stay(p); if (n % 45 == 30) { warn(p, "glass_light"); p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 30, 0, true, false)); } if (p.onGround() && (on(p).equals("glass") || on(p).equals("light_blue_stained_glass")) && p.level().getBlockState(at.below(2)).isAir()) for (BlockPos q : BlockPos.betweenClosed(at.offset(-1, -1, -1), at.offset(1, -1, 1))) if (p.level().getBlockState(q.below()).isAir()) p.level().destroyBlock(q, false);
            }
            case "level_599" -> { int P = 700; double dx = 350 - Math.floorMod(at.getX(), P), dz = 350 - Math.floorMod(at.getZ(), P), r = Math.hypot(dx, dz); int n = stay(p); if (n % 60 == 30) warn(p, "nadir"); if (r > 1 && !p.onGround()) { p.push(dx / r * 0.12, 0, dz / r * 0.12); p.hurtMarked = true; } if (r < 82) { p.setRemainingFireTicks(60); p.hurt(p.damageSources().lava(), 4); } }
            case "level_600" -> { if (near(p, "noneuclid_sign", 3) && stay(p) % 15 == 5) { warn(p, "room_sign"); if (p.getRandom().nextInt(4) == 0) move(p, p.getRandom().nextBoolean() ? 58 : -58); } }
            case "level_601" -> { if (stay(p) % 120 == 60) { warn(p, "end_near"); p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 60, 0, true, false)); } }
            case "level_602" -> { int n = stay(p); if (n % 90 == 40) { warn(p, "mirage"); p.causeFoodExhaustion(6); } }
            case "level_603" -> {      // 越靠近電纜的盡頭越乾渴；工廠正中央是餌
                int n = stay(p); double r = Math.hypot(Math.floorMod(at.getX(), 1800) - 900, Math.floorMod(at.getZ(), 1800) - 900); if (r < 26) { if (n % 10 == 0) warn(p, "lure"); p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 1, true, false)); if (n % 3 == 0) p.addEffect(new MobEffectInstance(MobEffects.WITHER, 50, 0, true, false)); } else if (r < 560 && n % 40 == 20) { warn(p, "parched"); p.causeFoodExhaustion(10); }
            }
            case "level_607" -> { double a = Math.floorMod(at.getX(), 700) - 350, b = Math.floorMod(at.getZ(), 700) - 350, m = -99; for (int i = 0; i < 5; i++) { double t = i * 1.2566 + 0.3; m = Math.max(m, a * Math.cos(t) + b * Math.sin(t)); } if (m > 118 && p.level().canSeeSky(at.above())) { int n = stay(p); warn(p, "sniper"); if (n % 5 == 4) { p.playNotifySound(SoundEvents.GENERIC_EXPLODE.value(), SoundSource.HOSTILE, 0.5f, 1.9f); p.hurt(p.damageSources().generic(), 9); } } }
            case "level_609" -> { if (stay(p) % 60 == 35) { warn(p, "creak"); p.playNotifySound(SoundEvents.WOODEN_DOOR_OPEN, SoundSource.AMBIENT, 0.7f, 0.4f); } }
            case "level_610" -> { int n = stay(p); if (n % 25 == 12) warn(p, "still_looking"); if (n % 20 == 0) p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 200, 0, true, false)); }
            case "level_611" -> { stay(p); String o = on(p); if (o.equals("filth_floor") && p.isSprinting()) { warn(p, "slick"); p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 2, true, false)); p.hurt(p.damageSources().fall(), 1); } if (o.equals("viscera")) p.addEffect(new MobEffectInstance(MobEffects.POISON, 60, 0, true, false)); }
            case "level_613" -> { int n = stay(p); if (n % 70 == 30) { warn(p, "swamp_breath"); p.causeFoodExhaustion(5); p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 200, 0, true, false)); } }
            case "level_614" -> { stay(p); if (near(p, "geyser_steam", 1)) { warn(p, "geyser"); p.push(0, 1.7, 0); p.hurtMarked = true; p.hurt(p.damageSources().hotFloor(), 5); } if (near(p, "dread_tablet", 6)) { warn(p, "tablet"); p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 2, true, false)); p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 80, 0, true, false)); } }
            case "level_621" -> { if (stay(p) % 20 == 10 && near(p, "hollow_man", 4)) warn(p, "hollow"); }
            case "level_626" -> {      // 眼睛每隔一陣子轉過來；站在看得到天空的地方就會被掃到
                int n = stay(p) % 60; double r = Math.hypot(Math.floorMod(at.getX(), 1000) - 500, Math.floorMod(at.getZ(), 1000) - 500); cold(p, false); if (r < 230 && r > 20) { if (n == 40) { warn(p, "father_turns"); p.playNotifySound(SoundEvents.BEACON_AMBIENT, SoundSource.HOSTILE, 2f, 0.5f); } if (n == 50 && p.level().canSeeSky(at.above())) { warn(p, "father_sees"); p.playNotifySound(SoundEvents.WARDEN_SONIC_BOOM, SoundSource.HOSTILE, 1.2f, 0.7f); p.hurt(p.damageSources().magic(), 12); } }
            }
            case "level_635" -> { int n = stay(p) % 200; if (n == 110) warn(p, "isle_storm"); if (n > 115 && n < 145 && p.level().canSeeSky(at.above())) { if (Math.floorMod(at.getX() / 104 + at.getZ() / 104, 2) == 0) p.setTicksFrozen(200); else if (n % 3 == 0) p.hurt(p.damageSources().hotFloor(), 1); p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 50, 0, true, false)); } }
            case "level_638" -> { if (stay(p) % 60 == 25) warn(p, "cold_rain"); if (p.level().canSeeSky(at.above())) cold(p, false); }
            case "level_644" -> { if (stay(p) % 15 == 7 && near(p, "blank_epitaph", 4)) warn(p, "no_flowers"); }
            case "level_648" -> { if (stay(p) % 180 == 90) { warn(p, "falls_again"); p.playNotifySound(SoundEvents.PLAYER_BIG_FALL, SoundSource.AMBIENT, 1.4f, 0.5f); } }
            case "level_650" -> { stay(p); long day = p.level().getDayTime() % 24000; if (day > 13200 && day < 22800 && p.level().canSeeSky(at.above())) { warn(p, "solid_dark"); p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60, 0, true, false)); if (p.tickCount % 100 < 20) p.hurt(p.damageSources().magic(), 1); } }
            case "level_665" -> {      // 人行道開始害怕；再往外，院子裡的東西會伸手
                int n = stay(p); String o = on(p); if (o.equals("sidewalk")) { warn(p, "sidewalk"); p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 1, true, false)); p.playNotifySound(SoundEvents.WARDEN_HEARTBEAT, SoundSource.HOSTILE, 1f, 1.2f); } else if (p.onGround() && java.util.Set.of("snow_block", "spruce_planks", "concrete_floor", "grass_block").contains(o)) { p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 80, 0, true, false)); if (n % 4 == 0) { warn(p, "yard"); p.hurt(p.damageSources().magic(), 5); } } cold(p, false);
            }
            case "level_666" -> { int n = stay(p); if (n % 45 == 20) { warn(p, "hell"); p.playNotifySound(SoundEvents.AMBIENT_CAVE.value(), SoundSource.HOSTILE, 1.4f, 0.5f); p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 100, 0, true, false)); } if (n % 30 == 0) { p.causeFoodExhaustion(5); p.hurt(p.damageSources().hotFloor(), 1); } }
            case "level_667" -> { int n = stay(p); if (p.isInWater()) { warn(p, "heavy_water"); p.addEffect(new MobEffectInstance(MobEffects.POISON, 60, 0, true, false)); } if (n == 30 || n % 240 == 0 && n > 0) { warn(p, "heavy_water"); p.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 200, 0, true, false)); } }
            case "level_668" -> { if (stay(p) % 70 == 40) { warn(p, "eyesight"); p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60, 0, true, false)); } }
            case "level_669" -> { if (stay(p) % 120 == 60) { warn(p, "no_way_out"); p.causeFoodExhaustion(6); } }
            case "level_676" -> { stay(p); if (p.isSprinting() || !p.onGround() && p.getDeltaMovement().y > 0.1) { warn(p, "be_silent"); p.hurt(p.damageSources().magic(), 3); } }
            case "level_677" -> { if (stay(p) % 40 == 15) { warn(p, "burden"); p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 300, 1, true, false)); p.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 300, 0, true, false)); p.playNotifySound(SoundEvents.WARDEN_HEARTBEAT, SoundSource.AMBIENT, 1f, 0.6f); } }
            case "level_678" -> { int n = stay(p) % 420; if (n >= 390) { if (n == 390) warn(p, "shutdown"); p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 60, 0, true, false)); } }
            case "level_682" -> {      // 拿著光會引來鋼鐵巨獸；沒有光，噬光者會靠過來
                int n = stay(p) % 90; if (n >= 60 && n < 72) { String held = BuiltInRegistries.ITEM.getKey(p.getMainHandItem().getItem()).getPath(); boolean lit = held.contains("flashlight") || held.contains("torch") || held.contains("lantern"); if (n == 60) warn(p, lit ? "steel_beast" : "light_eater"); if (lit) { p.playNotifySound(SoundEvents.RAVAGER_STEP, SoundSource.HOSTILE, 1.6f, 0.4f); if (n % 4 == 3) p.hurt(p.damageSources().generic(), 3); } else p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 60, 0, true, false)); }
            }
            case "level_683" -> { int n = stay(p); if (n % 50 == 25) warn(p, "furniture"); if (n > 90 && n % 60 == 0) p.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 200, 0, true, false)); }
            case "level_684" -> { if (stay(p) % 80 == 30) warn(p, "small_talk"); }
            case "level_695" -> {
                int n = stay(p); if (on(p).equals("wet_asphalt")) { if (n % 12 == 6) { warn(p, "silk_car"); p.playNotifySound(SoundEvents.MINECART_RIDING, SoundSource.HOSTILE, 0.9f, 0.6f); } if (n % 12 == 10) { p.hurt(p.damageSources().generic(), 4); p.push(0, 0.4, 0.9); p.hurtMarked = true; } } if (n > 600 && n % 60 == 0) { warn(p, "fog_lungs"); p.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 1300, 0, true, false)); if (n > 1500) p.hurt(p.damageSources().drown(), 3); }
            }
            case "level_698" -> { int n = stay(p); if (n % 90 == 60) { warn(p, "stars_reject"); p.playNotifySound(SoundEvents.BEACON_ACTIVATE, SoundSource.HOSTILE, 1.4f, 1.8f); } if (n % 90 > 66 && n % 90 < 74 && n % 2 == 0) { p.setRemainingFireTicks(50); p.hurt(p.damageSources().onFire(), 2); } cold(p, false); }
            case "level_699" -> { int n = stay(p) % 240; boolean sky = p.level().canSeeSky(at.above()); if (n == 140) warn(p, "blizzard"); if (sky) cold(p, n >= 155 && n < 205); if (sky && n >= 155 && n < 205) p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 50, 0, true, false)); }
            case "level_700" -> { if (on(p).equals("paper_ledge")) warn(p, "thin_ledge"); else stay(p); }
            case "level_701" -> { if (stay(p) % 90 == 45) { warn(p, "dials"); p.playNotifySound(SoundEvents.BELL_BLOCK, SoundSource.AMBIENT, 0.8f, 0.5f); } }
            case "level_703" -> { int n = stay(p); if (n % 55 == 30) { warn(p, "recut"); p.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 120, 0, true, false)); p.randomTeleport(p.getX() + p.getRandom().nextInt(27) - 13, p.getY(), p.getZ() + p.getRandom().nextInt(27) - 13, true); } }
            case "level_705" -> { stay(p); if (p.isInWater()) { warn(p, "thin_river"); p.hurt(p.damageSources().hotFloor(), 2); p.push(0, -0.25, 0); p.hurtMarked = true; } }      // 滾燙、浮不起來的河
            case "level_707" -> { boolean wet = p.level().canSeeSky(at.above()); int n = stay(p); if (n % 6 == 0) p.playNotifySound(SoundEvents.WEATHER_RAIN, SoundSource.WEATHER, wet ? 0.7f : 0.3f, 1f); if (wet && n > 120 && n % 60 == 0) { warn(p, "soaked"); cold(p, false); p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 200, 0, true, false)); } }
            case "level_710" -> { if (stay(p) % 120 == 40) warn(p, "ring_asks"); }
            case "level_711" -> { int n = stay(p); if (n % 100 == 60 && near(p, "riveted_hull", 6)) { warn(p, "wreck"); p.playNotifySound(SoundEvents.WOODEN_DOOR_CLOSE, SoundSource.AMBIENT, 0.8f, 0.4f); } }
            case "level_712" -> { int n = stay(p); if (n % 20 == 4) pets(p, net.minecraft.world.entity.EntityType.PARROT, 4, at.above(3)); if (n % 90 == 50) { warn(p, "parrots"); p.playNotifySound(SoundEvents.PARROT_AMBIENT, SoundSource.AMBIENT, 1f, 0.8f); } }
            case "level_714", "level_750" -> { int n = stay(p); p.playNotifySound(SoundEvents.NOTE_BLOCK_BASEDRUM.value(), SoundSource.RECORDS, 0.6f, 0.8f); if (n % 2 == 1) p.playNotifySound(SoundEvents.NOTE_BLOCK_BASS.value(), SoundSource.RECORDS, 0.5f, n % 8 < 4 ? 0.7f : 0.9f); if (n % 120 == 100) warn(p, "bass"); }
            case "level_715", "level_730" -> { int n = stay(p); if (n % 60 == 30) { p.heal(2); if (n % 180 == 30) warn(p, p.level().dimension().location().getPath().equals("level_715") ? "healing" : "guide"); } }
            case "level_718" -> { if (stay(p) % 240 == 200) warn(p, "bluesky"); }
            case "level_722" -> { stay(p); if (on(p).equals("spike_floor")) { warn(p, "sin"); p.hurt(p.damageSources().cactus(), 4); } if (on(p).equals("viscera")) { warn(p, "sin"); p.addEffect(new MobEffectInstance(MobEffects.POISON, 60, 0, true, false)); } if (near(p, "voyeur_photos", 4)) p.addEffect(new MobEffectInstance(MobEffects.GLOWING, 60, 0, true, false)); }
            case "level_725" -> { int n = stay(p); if (near(p, "mirror_bloody", 5)) { if (n % 6 == 0) { warn(p, "reflection"); p.playNotifySound(SoundEvents.GLASS_BREAK, SoundSource.HOSTILE, 0.8f, 0.6f); p.hurt(p.damageSources().magic(), 3); } } }
            case "level_729" -> { int n = stay(p); if (p.isSprinting() && n % 5 == 0) { warn(p, "heard"); p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 100, 0, true, false)); p.hurt(p.damageSources().magic(), 2); } }
            case "level_731" -> { if (stay(p) % 80 == 25) { warn(p, "alarm731"); p.playNotifySound(SoundEvents.NOTE_BLOCK_BIT.value(), SoundSource.AMBIENT, 1f, 0.5f); } }
            case "level_735" -> { int n = stay(p) % 260; if (n == 150) warn(p, "sea_storm"); if (n > 165 && n < 215 && p.level().canSeeSky(at.above())) { if (n % 4 == 0) p.playNotifySound(SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.WEATHER, 1f, 0.7f); if (p.isInWater() || at.getY() < 126) { p.push(p.getRandom().nextDouble() - 0.5, 0.15, p.getRandom().nextDouble() - 0.5); p.hurtMarked = true; if (n % 3 == 0) p.hurt(p.damageSources().drown(), 2); } } }      // 暴風雨
            case "level_737" -> { int n = stay(p); if (p.level().canSeeSky(at.above()) || at.getY() < 200 && !near(p, "pyramid_stone", 3)) { if (n % 8 == 2) warn(p, "midas"); if (n > 12 && n % 3 == 0) { p.setRemainingFireTicks(50); p.hurt(p.damageSources().onFire(), 2); } } }
            case "level_755" -> { if (stay(p) % 70 == 20) { warn(p, "applause"); p.playNotifySound(SoundEvents.FIREWORK_ROCKET_TWINKLE, SoundSource.AMBIENT, 0.8f, 1.4f); } }
            case "level_756" -> { if (stay(p) % 20 == 2) { int cx = Math.floorDiv(at.getX(), 700) * 700 + 356, cz = Math.floorDiv(at.getZ(), 700) * 700 + 354; if (at.distSqr(new BlockPos(cx, at.getY(), cz)) < 90 * 90) pets(p, net.minecraft.world.entity.EntityType.COW, 1, p.level().getHeightmapPos(net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, new BlockPos(cx, 0, cz))); } }      // 大島上只有一頭牛
            case "level_772" -> { int n = stay(p), t = Math.floorMod(at.getX(), 1500) / 300; if (t == 0 && n % 60 == 30) warn(p, "lonely"); if (t == 0 && n % 60 == 30) p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 160, 0, true, false)); if (t == 3) { if (n % 20 == 5) warn(p, "red_fog"); if (n % 6 == 0) p.addEffect(new MobEffectInstance(MobEffects.WITHER, 50, 0, true, false)); } }
            case "level_777" -> { if (stay(p) % 150 == 120) warn(p, "house"); }
            case "level_789" -> { int n = stay(p); if (near(p, "incorrect_space", 3)) { if (n % 5 == 0) warn(p, "mis"); p.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 25, 1, true, false)); p.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 120, 0, true, false)); } }
            case "level_790" -> { int n = stay(p) % 100; cold(p, false); if (n == 60) warn(p, "accident"); if (n == 63) { if (on(p).equals("") || p.level().canSeeSky(at.above())) { var a = net.minecraft.world.entity.item.FallingBlockEntity.fall(p.serverLevel(), at.above(14), net.minecraft.world.level.block.Blocks.DAMAGED_ANVIL.defaultBlockState()); a.setHurtsEntities(2f, 14); a.dropItem = false; a.disableDrop(); } } if (n == 70) warn(p, "accident2"); }      // 致命的「意外」
            case "level_799" -> { if (stay(p) % 110 == 60) warn(p, "selene"); }
            // ---- 801–900 ----
            case "level_801" -> { int n = stay(p); if (near(p, "forgotten_patch", 0)) { if (n % 8 == 1) warn(p, "lost_patch"); p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 50, 0, true, false)); if (n % 8 == 1) p.playNotifySound(SoundEvents.BEACON_DEACTIVATE, SoundSource.AMBIENT, 0.6f, 2f); } }
            case "level_807" -> { if (stay(p) % 240 == 60) { warn(p, "rain807"); p.playNotifySound(SoundEvents.WEATHER_RAIN_ABOVE, SoundSource.WEATHER, 1f, 1f); } }
            case "level_808" -> { if (stay(p) % 260 == 200) warn(p, "synth_night"); }
            case "level_811" -> { if (stay(p) % 45 == 20 && near(p, "titan_", 6)) { warn(p, "titan_pulse"); p.playNotifySound(SoundEvents.BEACON_AMBIENT, SoundSource.AMBIENT, 1f, 0.5f); } }
            case "level_812" -> { if (stay(p) % 110 == 80) { warn(p, "lost_road"); move(p, 170 * (p.getRandom().nextBoolean() ? 1 : -1)); } }
            case "level_813" -> { int n = stay(p); if (n > 30 && at.getY() > 74 && p.level().canSeeSky(at.above())) { if (n % 40 == 31) warn(p, "freeze813"); cold(p, at.getY() > 110 && n > 90 && !near(p, "campfire", 5)); } if (at.getY() > 130 && n % 25 == 0) p.playNotifySound(SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.WEATHER, 0.7f, 0.6f); }
            case "level_822" -> { int n = stay(p); if (n % 4 == 0) p.playNotifySound(SoundEvents.WEATHER_RAIN, SoundSource.WEATHER, 0.35f, 0.8f); if (n % 90 == 40) { warn(p, "sister"); p.playNotifySound(SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.WEATHER, 0.8f, 0.7f); } if (n % 30 == 12 && near(p, "breathing_bark", 2)) { warn(p, "breathing"); p.playNotifySound(SoundEvents.WARDEN_HEARTBEAT, SoundSource.AMBIENT, 0.8f, 0.6f); } }
            case "level_825" -> { int n = stay(p); if (n == 4) warn(p, "healed825"); if (n % 5 == 0 && p.getHealth() < p.getMaxHealth()) p.heal(1); }
            case "level_826" -> { int n = stay(p); if (n % 60 == 25) warn(p, "bone_heat"); if (n > 60 && n % 6 == 0) p.causeFoodExhaustion(3f); if (n > 420 && n % 12 == 0) p.hurt(p.damageSources().wither(), 2); }
            case "level_827" -> { int n = stay(p); if (p.isShiftKeyDown()) { if (near(p, "beach_sheet_green", 0)) { warn(p, "bed_green"); p.hurt(p.damageSources().magic(), 6); } else if (near(p, "beach_sheet_black", 0)) { warn(p, "bed_black"); p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 160, 0, true, false)); p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 100, 4, true, false)); if (n % 2 == 0) p.hurt(p.damageSources().magic(), 2); } else if (near(p, "beach_sheet_blue", 0)) { warn(p, "bed_blue"); p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 120, 0, true, false)); p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 120, 5, true, false)); } else if (near(p, "beach_sheet_purple", 0)) { if (n % 3 == 0) warn(p, "bed_purple"); } else if (near(p, "beach_sheet_orange", 0) && n % 5 == 0) { p.teleportTo(p.getX() + 400 * (p.getRandom().nextInt(5) + 1), p.getY() + 1, p.getZ()); warn(p, "bed_orange"); } } }
            case "level_828" -> { int n = stay(p); if (n == 10) warn(p, "pillow_rest"); if (n % 6 == 0 && p.getHealth() < p.getMaxHealth()) p.heal(1); }
            case "level_834" -> { int n = stay(p) % 34; if (n == 24) { warn(p, "gale"); p.playNotifySound(SoundEvents.ELYTRA_FLYING, SoundSource.WEATHER, 0.7f, 0.6f); } if (n > 26 && n < 31 && !p.isShiftKeyDown()) { p.push((p.getRandom().nextDouble() - 0.5) * 0.7, 0.05, (p.getRandom().nextDouble() - 0.5) * 0.7); p.hurtMarked = true; } }
            case "level_841" -> { int n = stay(p); if (n % 70 == 25) { warn(p, "marble_talk"); p.playNotifySound(SoundEvents.VILLAGER_AMBIENT, SoundSource.AMBIENT, 0.4f, 0.5f); } if (n % 6 == 0 && near(p, "marble_weeper", 4)) { warn(p, "weeper"); p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 200, 0, true, false)); p.hurt(p.damageSources().magic(), 3); } }
            case "level_848" -> { if (stay(p) % 50 == 20 && near(p, "scorched_wall", 6)) { warn(p, "burnt_stage"); p.playNotifySound(SoundEvents.WITCH_CELEBRATE, SoundSource.HOSTILE, 0.5f, 1.3f); } }
            case "level_850" -> { int n = stay(p); if (n % 25 == 12 && p.level().getMaxLocalRawBrightness(at) < 3) { warn(p, "playground_dark"); p.playNotifySound(SoundEvents.FOX_SCREECH, SoundSource.HOSTILE, 1f, 0.6f); p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 140, 0, true, false)); } }
            case "level_852" -> { if (stay(p) % 130 == 70) { warn(p, "escalator"); p.playNotifySound(SoundEvents.ANVIL_LAND, SoundSource.AMBIENT, 0.3f, 0.5f); } }
            case "level_853" -> { int n = stay(p) % 90; if (n == 60) { warn(p, "lights351"); p.playNotifySound(SoundEvents.WOODEN_DOOR_OPEN, SoundSource.HOSTILE, 1f, 0.6f); } if (n >= 60 && n < 78) { p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 60, 0, true, false)); if (n % 3 == 0 && near(p, "smiler_door", 4)) p.hurt(p.damageSources().magic(), 4); } if (near(p, "detergent_pool", 0)) { if (n % 5 == 0) warn(p, "detergent"); p.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 140, 0, true, false)); } }
            case "level_854" -> { int n = stay(p), f = (at.getY() - 32) / 9; if (f < 1 || f < 2 && n % 2 == 0) { if (!p.isShiftKeyDown()) { if (n % 6 == 0) warn(p, "house_smoke"); if (n % (f < 1 ? 3 : 8) == 0) p.hurt(p.damageSources().inFire(), 2); p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 40, 0, true, false)); } } if (n % 70 == 35) { warn(p, "the_woman"); p.playNotifySound(SoundEvents.GHAST_AMBIENT, SoundSource.HOSTILE, 0.5f, 0.6f); } }
            case "level_859" -> { if (stay(p) % 120 == 30) warn(p, "tom"); }
            case "level_864" -> { int n = stay(p); if (n % 3 == 0) p.playNotifySound(SoundEvents.MINECART_INSIDE, SoundSource.AMBIENT, 0.25f, 0.6f); if (n % 60 == 40) { warn(p, "rv_shift"); p.push(0.25, 0, 0); p.hurtMarked = true; } }
            case "level_876" -> { if (stay(p) % 180 == 90) warn(p, "park_he"); }
            case "level_878" -> { int n = stay(p); if (n % 110 == 50) { warn(p, "auld_yin"); p.playNotifySound(SoundEvents.ENDER_DRAGON_FLAP, SoundSource.AMBIENT, 1f, 0.6f); } double mx = Math.floorMod(at.getX(), 1100) - 550, mz = Math.floorMod(at.getZ(), 1100) - 550, r = Math.hypot(mx, mz); if (r < 46 && n % 4 == 0) { warn(p, "auld_gust"); p.playNotifySound(SoundEvents.ENDER_DRAGON_FLAP, SoundSource.HOSTILE, 1f, 0.8f); p.push(mx / Math.max(1, r) * 1.1, 0.35, mz / Math.max(1, r) * 1.1); p.hurtMarked = true; } }
            case "level_888" -> { int n = stay(p); if (n % 20 == 3) pets(p, net.minecraft.world.entity.EntityType.WOLF, 1, at.offset(6, 2, 4)); if (n == 12) warn(p, "amica"); if (n > 45 && n % 14 == 0) { if (n % 42 == 0) warn(p, "dust888"); p.hurt(p.damageSources().dryOut(), 1); } }
            case "level_890" -> { int n = stay(p); if (near(p, "dark_tent", 2) && !p.level().canSeeSky(at.above())) { if (n % 8 == 0) warn(p, "dark_dwelling"); p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 100, 0, true, false)); if (n % 4 == 0) p.hurt(p.damageSources().magic(), 3); } else if (n % 15 == 0 && near(p, "animatronic", 2)) { warn(p, "statues890"); p.hurt(p.damageSources().magic(), 3); } if (n % 70 == 30) p.playNotifySound(SoundEvents.NOTE_BLOCK_BELL.value(), SoundSource.AMBIENT, 0.5f, 0.8f); }
            case "level_899" -> { int n = stay(p); if (n % 100 == 20) warn(p, "nine_am"); if (n > 480 && n % 60 == 10) { warn(p, "stay899"); p.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 1300, 0, true, false)); p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 1300, 0, true, false)); } }
            case "level_900" -> { int n = stay(p); if (n % 140 == 60) { warn(p, "lullaby"); p.playNotifySound(SoundEvents.NOTE_BLOCK_CHIME.value(), SoundSource.AMBIENT, 0.6f, 1.2f); } if (n % 100 == 99) p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 40, 0, true, false)); int mz = Math.floorMod(at.getZ(), 3400) - 1700; if (p.isShiftKeyDown() && Math.abs(mz) > 60 && near(p, "show_mattress", 0)) { p.teleportTo(p.getX(), p.getY(), p.getZ() - mz); warn(p, "bare_mattress"); } }
            case "level_236" -> { int n = stay(p); if (n % 160 == 12) warn(p, n < 60 ? "maker236" : "stay236"); if (n % 6 == 0 && p.getHealth() < p.getMaxHealth()) p.heal(1); if (n % 20 == 0 && near(p, "fresh_pizza", 2)) p.getFoodData().eat(2, 0.3f); }
            case "level_254" -> { int n = stay(p); if (n == 8) warn(p, "free254"); if (n % 200 == 150) warn(p, "family254"); p.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 60, 0, true, false)); p.addEffect(new MobEffectInstance(MobEffects.JUMP, 60, 4, true, false)); if (p.isSprinting()) { var l = p.getLookAngle(); p.push(l.x * 1.1, Math.max(0.1, l.y * 1.3 + 0.35), l.z * 1.1); p.hurtMarked = true; } if (p.getY() < 40) p.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 60, 14, true, false)); }
            case "level_604" -> { int n = stay(p); boolean lily = p.getMainHandItem().is(net.minecraft.tags.ItemTags.SMALL_FLOWERS) || BuiltInRegistries.ITEM.getKey(p.getMainHandItem().getItem()).getPath().equals("anodyne_lily") || BuiltInRegistries.ITEM.getKey(p.getOffhandItem().getItem()).getPath().equals("anodyne_lily"); if (n % 130 == 30) warn(p, "swamp604"); if (n % 5 == 0 && (p.isInWater() || near(p, "red_eyes", 3))) { if (lily) { if (n % 20 == 0) warn(p, "lily604"); } else if (p.getRandom().nextInt(3) == 0) { warn(p, "gator604"); p.playNotifySound(SoundEvents.RAVAGER_ATTACK, SoundSource.HOSTILE, 1f, 0.8f); p.hurt(p.damageSources().generic(), 6); p.getPersistentData().putInt("backrooms_redeyes", 1); } } if (p.getPersistentData().getInt("backrooms_redeyes") > 0 && n % 45 == 20) { warn(p, "scales604"); p.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 500, 0, true, false)); p.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 500, 0, true, false)); p.addEffect(new MobEffectInstance(MobEffects.HUNGER, 200, 1, true, false)); p.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 160, 0, true, false)); } }
            case "level_901" -> { int n = stay(p); if (n % 120 == 40 && near(p, "factory_brick", 14)) warn(p, "soot901"); if (near(p, "smoke_plume", 1) && n % 3 == 0) p.hurt(p.damageSources().magic(), 2); if (n % 150 == 100) warn(p, "bird901"); }
            case "level_902" -> { int n = stay(p); if (on(p).startsWith("belt_")) { boolean ew = on(p).equals("belt_x"); double s = Math.floorDiv(ew ? at.getZ() : at.getX(), 30) % 2 == 0 ? 0.5 : -0.5; p.push(ew ? s : 0, 0, ew ? 0 : s); p.hurtMarked = true; if (n % 6 == 0) p.playNotifySound(SoundEvents.MINECART_INSIDE, SoundSource.AMBIENT, 0.3f, 0.5f); } if (n % 45 == 20) warn(p, "heat902"); if (n % 10 == 0) p.causeFoodExhaustion(1.5f); if (n % 55 == 50 && near(p, "supply_crate", 6)) { warn(p, "crate902"); p.playNotifySound(SoundEvents.ANVIL_LAND, SoundSource.AMBIENT, 0.4f, 0.6f); p.hurt(p.damageSources().generic(), 3); } }
            case "level_903" -> { int n = stay(p); if (n % 4 == 0) p.playNotifySound(SoundEvents.MINECART_INSIDE, SoundSource.AMBIENT, 0.25f, 0.8f); if (n % 60 == 30) { warn(p, "station903"); p.playNotifySound(SoundEvents.NOTE_BLOCK_CHIME.value(), SoundSource.AMBIENT, 0.8f, 1f); } if (n > 228) { if (n == 229) warn(p, "dark903"); p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 100, 0, true, false)); } }
            case "level_904" -> { int n = stay(p); if (n % 40 == 15) p.playNotifySound(SoundEvents.MINECART_RIDING, SoundSource.AMBIENT, 0.25f, 0.5f); if (n % 200 >= 180) { if (n % 200 == 180) warn(p, "bells904"); if (n % 4 == 0) p.playNotifySound(SoundEvents.BELL_BLOCK, SoundSource.HOSTILE, 1f, 0.5f); if (n % 200 > 188 && p.level().getHeight(net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING, at.getX(), at.getZ()) <= at.getY() + 1 && n % 3 == 0) p.hurt(p.damageSources().magic(), 3); } }
            case "level_909" -> { int n = stay(p); if (n == 6) warn(p, "smell909"); if (n > 14) p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 60, 0, true, false)); if (n > 40 && n % 25 < 6) p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 40, 0, true, false)); if (n % 3 == 0) p.playNotifySound(SoundEvents.WARDEN_HEARTBEAT, SoundSource.AMBIENT, 0.5f, 0.5f + n % 9 * 0.05f); if (n > 60 && n % 12 == 0) { warn(p, "nerves909"); p.hurt(p.damageSources().magic(), 3); } }
            case "level_910" -> { int n = stay(p); if (n % 70 == 40 && p.level().canSeeSky(at.above())) { warn(p, "shot910"); p.playNotifySound(SoundEvents.CROSSBOW_SHOOT, SoundSource.HOSTILE, 1f, 0.6f); if (!p.isShiftKeyDown() && p.getRandom().nextInt(3) == 0) p.hurt(p.damageSources().generic(), 5); } }
            case "level_911" -> { int n = stay(p); if (n == 8) warn(p, "words911"); if (n % 80 == 50) { p.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 120, 0, true, false)); p.playNotifySound(SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.AMBIENT, 1f, 0.7f); } }
            case "level_912" -> { int n = stay(p); if (n % 14 == 6) p.playNotifySound(SoundEvents.SILVERFISH_AMBIENT, SoundSource.HOSTILE, 0.4f, 1.4f); if (n == 10) warn(p, "crawl912"); if (n > 40 && n % 30 == 0 && near(p, "torn_wallpaper", 1)) { warn(p, "swarm912"); p.addEffect(new MobEffectInstance(MobEffects.POISON, 80, 0, true, false)); } }
            case "level_913" -> { int n = stay(p) % 150; if (n == 100) { warn(p, "dark913"); p.playNotifySound(SoundEvents.WITCH_CELEBRATE, SoundSource.HOSTILE, 0.5f, 0.7f); } if (n >= 100 && n < 125) { p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 60, 0, true, false)); if (n > 108 && n % 4 == 0 && near(p, "follow_light", 5)) { warn(p, "light913"); p.hurt(p.damageSources().magic(), 5); } } }
            case "level_915" -> { int n = stay(p); if (n % 60 == 25 && near(p, "barber_mirror", 5)) { warn(p, "mirror915"); p.playNotifySound(SoundEvents.SHEEP_SHEAR, SoundSource.AMBIENT, 1f, 0.8f); } }
            case "level_916" -> { int n = stay(p); if (n % 35 == 15 && near(p, "toy_phone", 7)) { warn(p, "phone916"); p.playNotifySound(SoundEvents.NOTE_BLOCK_BELL.value(), SoundSource.AMBIENT, 1f, 1.6f); } if (n % 10 == 0 && near(p, "crayon_smile", 3) && p.getHealth() < p.getMaxHealth()) p.heal(1); if (n % 90 == 60 && near(p, "molly", 6)) { warn(p, "molly"); p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 80, 0, true, false)); } }
            case "level_919" -> { int n = stay(p); if (n % 160 == 30) warn(p, "picnic919"); if (n % 20 == 0 && near(p, "picnic_basket", 3)) p.getFoodData().eat(1, 0.2f); }
            case "level_920" -> { int n = stay(p); if (n % 25 == 5) p.playNotifySound(SoundEvents.PARROT_AMBIENT, SoundSource.AMBIENT, 0.2f, 1.2f); if (n % 120 == 70 && near(p, "lona_", 6)) warn(p, "lona920"); if (n % 30 == 0 && p.level().canSeeSky(at.above())) p.causeFoodExhaustion(1.5f); }
            case "level_922" -> { int n = stay(p); if (p.getY() > 222) p.teleportTo(p.serverLevel(), p.getX(), p.getY() - 144, p.getZ(), p.getYRot(), p.getXRot()); else if (p.getY() < 34) p.teleportTo(p.serverLevel(), p.getX(), p.getY() + 144, p.getZ(), p.getYRot(), p.getXRot()); if (n % 2 == 0) p.playNotifySound(SoundEvents.WARDEN_HEARTBEAT, SoundSource.AMBIENT, 0.35f, 0.8f); if (n % 50 == 30) { warn(p, "stairs922"); p.playNotifySound(SoundEvents.WARDEN_AMBIENT, SoundSource.AMBIENT, 0.4f, 0.5f); } }
            case "level_923" -> { int n = stay(p); if (n % 24 == 12) p.playNotifySound(SoundEvents.ENDERMAN_STARE, SoundSource.AMBIENT, 0.15f, 0.5f); if (n % 65 == 40) { warn(p, "shift923"); p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 120, 0, true, false)); } if (n % 5 == 0 && near(p, "wall_eye", 2)) p.hurt(p.damageSources().magic(), 1); }
            case "level_924" -> { int n = stay(p); if (n % 130 == 45) warn(p, "perfect924"); if (n % 10 == 0 && p.getHealth() < p.getMaxHealth()) p.heal(1); if (n > 600 && n % 60 == 0) { warn(p, "stay924"); p.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 160, 0, true, false)); } }
            case "level_925" -> { int n = stay(p); if (n % 140 == 30) warn(p, "clouds925"); if (n % 8 == 0 && p.getHealth() < p.getMaxHealth()) p.heal(1); if (p.getY() < 40) { warn(p, "angel925"); p.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 200, 0, true, false)); BlockPos to = Noclip.findSafe(p.serverLevel(), p.getBlockX(), p.getBlockZ(), p.getRandom()); p.teleportTo(p.serverLevel(), to.getX() + 0.5, to.getY(), to.getZ() + 0.5, p.getYRot(), 0); } }
            case "level_926" -> { int n = stay(p); if (n == 10) warn(p, "warm926"); if (p.isInWater() && n % 4 == 0 && p.getHealth() < p.getMaxHealth()) p.heal(1); }
            case "level_930" -> { int n = stay(p); if (n % 28 == 9) p.playNotifySound(SoundEvents.ANVIL_LAND, SoundSource.AMBIENT, 0.3f, 0.4f); if (n % 100 == 60) warn(p, "engine930"); if (n % 5 == 0 && on(p).startsWith("hubris_")) { warn(p, "filth930"); p.addEffect(new MobEffectInstance(MobEffects.POISON, 60, 0, true, false)); } if (n > 300 && n % 20 == 0) { warn(p, "hunt930"); p.hurt(p.damageSources().magic(), 4); } }
            case "level_935" -> { int n = stay(p); if (n % 90 == 50) p.playNotifySound(SoundEvents.CHAIN_STEP, SoundSource.AMBIENT, 1f, 0.5f); if (near(p, "nameless_sage", 4)) { if (p.isShiftKeyDown() && !p.hasEffect(MobEffects.LUCK)) { warn(p, "wish935"); p.addEffect(new MobEffectInstance(MobEffects.LUCK, 6000, 0, true, false)); if (p.getRandom().nextBoolean()) { p.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 1200, 1)); p.addEffect(new MobEffectInstance(MobEffects.HUNGER, 1200, 2)); } else { p.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 2400, 1)); p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 2400, 1)); } } else if (n % 12 == 0) { warn(p, "stare935"); p.hurt(p.damageSources().magic(), 3); } } }
            case "level_939" -> { int n = stay(p); if (n % 50 == 35) { warn(p, "fall939"); p.playNotifySound(SoundEvents.DEEPSLATE_BREAK, SoundSource.AMBIENT, 1f, 0.5f); } if (n % 50 == 39 && near(p, "sunken_brick_cracked", 1) && !p.isShiftKeyDown()) p.hurt(p.damageSources().inWall(), 4); }
            case "level_940" -> { int n = stay(p); if (n % 45 == 30) { warn(p, "scream940"); p.playNotifySound(SoundEvents.GHAST_SCREAM, SoundSource.HOSTILE, 0.3f, 0.5f); } double gx = Math.floorMod(at.getX(), 432) - 216, gz = Math.floorMod(at.getZ(), 432) - 212; if (Math.hypot(gx, gz) > 90) { if (n % 40 == 5) warn(p, "far940"); if (n % 8 == 0) p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 80, 0, true, false)); if (n % 15 == 0) p.hurt(p.damageSources().magic(), 3); } }
            case "level_943" -> { int n = stay(p); if (n % 6 == 0) p.playNotifySound(SoundEvents.BEE_LOOP, SoundSource.AMBIENT, 0.15f, 1.4f); if (n == 8) warn(p, "smell943"); if (n % 9 == 0) for (String who : new String[]{"mama_roach", "buster_slug", "cilia_moth", "fester_boil"}) if (near(p, who, 3)) { warn(p, who); p.addEffect(new MobEffectInstance(MobEffects.POISON, 80, 0, true, false)); break; } if (n > 180 && n % 25 == 0) { warn(p, "sick943"); p.addEffect(new MobEffectInstance(MobEffects.POISON, 100, 0, true, false)); p.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 160, 0, true, false)); } }
            case "level_944" -> { int n = stay(p); if (n % 9 == 0) p.playNotifySound(SoundEvents.WEATHER_RAIN, SoundSource.WEATHER, 0.8f, 0.6f); if (n % 17 == 8) { p.playNotifySound(SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.WEATHER, 0.8f, 0.6f); p.push((p.getRandom().nextDouble() - 0.5) * 0.9, 0.1, (p.getRandom().nextDouble() - 0.5) * 0.9); p.hurtMarked = true; } if (n == 12) warn(p, "boat944"); if (n > 60) { if (n % 20 == 0) warn(p, "sink944"); if (p.isInWater()) { p.push(0, -0.35, 0); p.hurtMarked = true; } else if (n % 8 == 0) { p.push(p.getRandom().nextBoolean() ? 0.9 : -0.9, 0.35, 0); p.hurtMarked = true; } } }
            case "level_945" -> { int n = stay(p); if (n % 7 == 0) p.playNotifySound(SoundEvents.AMBIENT_UNDERWATER_LOOP, SoundSource.AMBIENT, 0.1f, 1.6f); if (n % 200 == 90) warn(p, "bluebird"); }
            case "level_948" -> { int n = stay(p); if (n % 180 == 40) warn(p, "granny948"); if (n % 6 == 0 && p.getHealth() < p.getMaxHealth()) p.heal(1); if (p.fallDistance > 2) p.resetFallDistance(); }
            case "level_950" -> { int n = stay(p); if (n % 26 == 10) { p.playNotifySound(SoundEvents.SOUL_ESCAPE.value(), SoundSource.AMBIENT, 1f, 0.6f); if (n % 78 == 10) warn(p, "souls950"); } }
            case "level_956" -> { int n = stay(p); if (n % 90 == 10) { warn(p, "welcome956"); p.playNotifySound(SoundEvents.NOTE_BLOCK_XYLOPHONE.value(), SoundSource.AMBIENT, 0.8f, 1.2f); } int b = Math.floorMod(at.getZ(), 430); if (b > 320 && n % 8 == 0) { p.playNotifySound(SoundEvents.NOTE_BLOCK_FLUTE.value(), SoundSource.HOSTILE, 1f, 0.5f + p.getRandom().nextInt(5) * 0.1f); if (n % 40 == 0) { warn(p, "queen956"); p.hurt(p.damageSources().magic(), 3); } } }
            case "level_957" -> { int n = stay(p); if (n % 80 == 20) warn(p, "hate957"); int x7 = Math.floorMod(at.getX(), 110), z7 = Math.floorMod(at.getZ(), 110); if (n % 11 == 0 && (x7 > 2 && x7 < 21 || z7 > 2 && z7 < 21) && on(p).equals("asphalt")) { p.playNotifySound(SoundEvents.GOAT_HORN_SOUND_VARIANTS.get(0).value(), SoundSource.HOSTILE, 0.8f, 0.5f); if (n % 33 == 0) { warn(p, "car957"); p.hurt(p.damageSources().generic(), 9); p.push(z7 > 2 && z7 < 21 ? 1.6 : 0, 0.5, z7 > 2 && z7 < 21 ? 0 : 1.6); p.hurtMarked = true; } } }
            case "level_964" -> { int n = stay(p); if (n % 15 == 0) p.playNotifySound(SoundEvents.NOTE_BLOCK_CHIME.value(), SoundSource.AMBIENT, 0.3f, new float[]{0.7f, 0.94f, 1.05f, 0.84f}[n / 15 % 4]); if (n % 75 == 30) warn(p, "echo964"); }
            case "level_965" -> { int n = stay(p); int x9 = Math.floorMod(at.getX(), 2000); double yaw = Math.toRadians(p.getYRot()); if ((x9 < 260 && -Math.sin(yaw) < -0.6 || x9 > 1900 && -Math.sin(yaw) > 0.6) && n % 3 == 0) { if (n % 12 == 0) warn(p, "rainbow965"); p.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 160, 0, true, false)); if (n % 9 == 0) p.hurt(p.damageSources().magic(), 2); } if (n % 30 == 8) p.playNotifySound(SoundEvents.ELYTRA_FLYING, SoundSource.AMBIENT, 0.12f, 0.6f); }
            case "level_966" -> { int n = stay(p); boolean dark = Math.floorMod(at.getX(), 760) < 250; if (!dark) { if (n % 50 == 10) warn(p, "burn966"); if (n % 14 == 0 && !p.hasEffect(MobEffects.FIRE_RESISTANCE)) p.hurt(p.damageSources().hotFloor(), 1); } if (near(p, "golden_flame", 0)) { warn(p, "flame966"); p.hurt(p.damageSources().inFire(), 4); } }
            case "level_967" -> { int n = stay(p); int z6 = Math.floorMod(at.getZ(), 640) - 226; if (z6 > 1 && z6 < 14 && on(p).equals("asphalt") && n % 14 == 0) { warn(p, "car967"); p.playNotifySound(SoundEvents.MINECART_RIDING, SoundSource.HOSTILE, 1f, 1.6f); p.hurt(p.damageSources().generic(), 8); p.push(1.8, 0.5, 0); p.hurtMarked = true; } if (n % 150 == 80) warn(p, "code967"); }
            case "level_974" -> { int n = stay(p); if (n % 75 == 20) warn(p, "kitty974"); if (n > 240 && n % 30 == 0) { warn(p, "gift974"); p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 100, 0, true, false)); } }
            case "level_977" -> { int n = stay(p); if (n % 21 == 6) p.playNotifySound(SoundEvents.ANVIL_LAND, SoundSource.HOSTILE, 0.25f, 1.6f); if (n % 95 == 30) warn(p, "hand977"); if (p.isInWater() && n % 4 == 0) { warn(p, "blood977"); p.hurt(p.damageSources().magic(), 2); } }
            case "level_979" -> { int n = stay(p); if (n == 10) warn(p, "ox979"); if (n % 6 == 0 && near(p, "despair_ooze", 3)) { warn(p, "seep979"); p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 120, 0, true, false)); if (n % 12 == 0) p.hurt(p.damageSources().magic(), 3); } else if (n % 40 == 20 && near(p, "service_fly", 5)) warn(p, "fly979"); }
            case "level_980" -> { int n = stay(p); if (n % 70 == 40) warn(p, n > 300 ? "forget980" : "attic980"); if (n > 300 && n % 30 == 0) { p.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 160, 0, true, false)); p.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 600, 0, true, false)); } if (n % 22 == 10) p.playNotifySound(SoundEvents.WOODEN_TRAPDOOR_OPEN, SoundSource.AMBIENT, 0.3f, 0.5f); }
            case "level_986" -> { int n = stay(p); if (n == 500) { warn(p, "sloth1"); p.playNotifySound(SoundEvents.WARDEN_AMBIENT, SoundSource.HOSTILE, 1f, 0.5f); } if (n > 500 && n % 5 == 0) p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 140, n > 700 ? 3 : 1, true, false)); if (n == 700) warn(p, "sloth2"); if (n > 860) { if (n % 40 == 21) warn(p, "sloth3"); if (n % 8 == 0) p.hurt(p.damageSources().magic(), 3); p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 60, 0, true, false)); } else if (n % 30 == 0) p.playNotifySound(SoundEvents.FOX_SLEEP, SoundSource.AMBIENT, 1f, 0.5f); }
            case "level_988" -> { int n = stay(p); if (n % 2 == 0) p.playNotifySound(SoundEvents.NOTE_BLOCK_HAT.value(), SoundSource.AMBIENT, 0.12f, n % 4 == 0 ? 1.2f : 1.5f); if (n % 100 == 30) warn(p, "still988"); }
            case "level_989" -> { int n = stay(p); if (n == 12) warn(p, "welkin1"); if (n > 60) { int c = n % 150; if (c == 0) warn(p, "welkin2"); if (c < 45 && p.level().canSeeSky(at.above())) { if (c % 7 == 0) { p.playNotifySound(SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.WEATHER, 1f, 0.8f); p.hurt(p.damageSources().magic(), 2); } } if (c == 90) warn(p, "welkin3"); if (c > 90 && c < 125 && c % 6 == 0 && p.level().canSeeSky(at.above())) { p.igniteForSeconds(3); } } }
            case "level_990" -> { int n = stay(p) % 240; if (n == 170) { warn(p, "storm990"); p.playNotifySound(SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.WEATHER, 1f, 0.7f); } if (n > 170 && n % 5 == 0) p.playNotifySound(SoundEvents.WEATHER_RAIN, SoundSource.WEATHER, 0.8f, 0.8f); if (at.getY() < 44) { if (n > 178) { if (n % 12 == 0) warn(p, "flood990"); p.setAirSupply(Math.max(-19, p.getAirSupply() - 34)); if (p.getAirSupply() <= -10 && n % 2 == 0) p.hurt(p.damageSources().drown(), 2); } else if (n % 20 == 0 && p.isInWater()) { warn(p, "leech990"); p.addEffect(new MobEffectInstance(MobEffects.POISON, 80, 0, true, false)); } } else if (n > 170 && n % 25 == 0) warn(p, "shade990"); }
            case "level_991" -> { int n = stay(p); if (n % 33 == 14) p.playNotifySound(SoundEvents.STONE_STEP, SoundSource.HOSTILE, 1f, 0.6f); if (n % 33 == 15 && near(p, "lerelon", 9)) warn(p, "follow991"); if (n > 30 && n % 12 == 0 && near(p, "lerelon", 3)) { warn(p, "grab991"); p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 80, 4, true, false)); p.hurt(p.damageSources().magic(), 6); } }
            case "level_993" -> { int n = stay(p), b = Math.floorMod(at.getZ(), 1200); boolean fire = near(p, "campfire", 5); if (b < 330) { if (n % 40 == 5) warn(p, "geiger993"); if (n % 2 == 0) p.playNotifySound(SoundEvents.NOTE_BLOCK_HAT.value(), SoundSource.HOSTILE, 0.5f, 1.9f); cold(p, true); if (b < 250 && n % 8 == 0) p.hurt(p.damageSources().magic(), 2); } else if (!fire && p.level().canSeeSky(at.above())) cold(p, false); if (n % 160 == 80 && fire) warn(p, "village993"); }
            case "level_994" -> { int n = stay(p); if (n % 6 == 0) p.playNotifySound(SoundEvents.AMBIENT_UNDERWATER_LOOP, SoundSource.AMBIENT, 0.1f, 1.5f); if (n % 120 == 60) warn(p, "stay994"); if (n > 260) { if (n % 30 == 0) warn(p, "tide994"); if (at.getY() < 40 + Math.min(12, (n - 260) / 10) && Math.floorMod(at.getX(), 420) > 90) { p.setAirSupply(Math.max(-19, p.getAirSupply() - 50)); p.push(0.5, 0, 0); p.hurtMarked = true; if (p.getAirSupply() < 0) p.hurt(p.damageSources().drown(), 3); } } }
            case "level_995" -> { int n = stay(p); if (Math.abs(Math.floorMod(at.getX(), 88) - 44) > 41) { warn(p, "loop995"); BlockPos to = new BlockPos(Math.floorDiv(at.getX(), 88) * 88 + 44, 33, at.getZ()); p.teleportTo(p.serverLevel(), to.getX() + 0.5, to.getY(), to.getZ() + 0.5, p.getYRot(), 0); } if (n % 55 == 25 && near(p, "fused_junk", 3)) { warn(p, "warp995"); p.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 160, 0, true, false)); p.hurt(p.damageSources().magic(), 2); } }
            case "level_996" -> { int n = stay(p); if (n % 140 == 60) warn(p, "up996"); if (n % 7 == 0 && near(p, "odd_bulb", 2)) { warn(p, "bulb996"); p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60, 0, true, false)); p.hurt(p.damageSources().magic(), 3); } if (n > 200 && n % 40 == 0) p.causeFoodExhaustion(6f); }
            case "level_997" -> { int n = stay(p); int b = Math.floorMod(at.getZ(), 1100); if (b < 380 && n % 12 == 0) p.playNotifySound(SoundEvents.NOTE_BLOCK_BASS.value(), SoundSource.AMBIENT, 0.3f, 0.5f + p.getRandom().nextInt(6) * 0.12f); if (n % 110 == 20 && b < 380) warn(p, "radio997"); if (n % 85 > 70 && b < 720) { if (n % 85 == 71) warn(p, "whisper997"); p.playNotifySound(SoundEvents.SOUL_ESCAPE.value(), SoundSource.HOSTILE, 1f, 0.5f); if (n % 85 > 78 && n % 3 == 0) p.hurt(p.damageSources().magic(), 3); } if (near(p, "aurora_violet", 6)) p.push(0, 0, 0.35); if (near(p, "creeping_flesh", 3) && n % 9 == 0) { warn(p, "nest997"); p.hurt(p.damageSources().magic(), 4); } }
            case "level_998" -> { int n = stay(p); double r = Math.hypot(Math.floorMod(at.getX(), 5200) - 2600, Math.floorMod(at.getZ(), 5200) - 2600); if (r < 520) { if (n % 150 == 40) warn(p, "clouds998"); } else if (r < 1000) { if (n % 60 == 10) warn(p, "gray998"); } else { if (n % 45 == 5) warn(p, "black998"); p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 80, 0, true, false)); if (n % 4 == 0) p.playNotifySound(SoundEvents.WEATHER_RAIN, SoundSource.WEATHER, 1f, 0.6f); if (n % 6 == 0) { p.push((p.getRandom().nextDouble() - 0.5) * 1.1, 0.1, (p.getRandom().nextDouble() - 0.5) * 1.1); p.hurtMarked = true; } if (n % 15 == 0 && p.getHealth() > 4) p.hurt(p.damageSources().magic(), 2); } }
            case "level_999" -> { int n = stay(p); if (n % 9 == 0) p.playNotifySound(SoundEvents.ELYTRA_FLYING, SoundSource.AMBIENT, 0.08f, 0.5f); if (n % 200 == 30) warn(p, "still999"); }
            case "level_500" -> { int n = stay(p) % 40; if (n < 9) p.playNotifySound(SoundEvents.NOTE_BLOCK_BIT.value(), SoundSource.AMBIENT, 0.18f, n > 2 && n < 6 ? 0.9f : 1.5f); if (stay(p, 0) == 20) warn(p, "sos"); }      // 一直在發的 S.O.S.
            default -> { }
        }
    }

    /** 這一次在這一層待了幾秒（換層就歸零）；每秒呼叫一次。 */
    private static int stay(ServerPlayer p) { return stay(p, 1); }
    /** 測試用：當作已經待了這麼久（/backrooms stay）。 */
    public static void skip(ServerPlayer p, int seconds) { stay(p, seconds); }
    private static int stay(ServerPlayer p, int add) {
        var d = p.getPersistentData(); String lv = p.level().dimension().location().getPath(); int n = (d.getString("backrooms_hz_in").equals(lv) ? d.getInt("backrooms_hz") : 0) + add;
        d.putString("backrooms_hz_in", lv); d.putInt("backrooms_hz", n); return n;
    }

    /** 腳下的方塊名稱。 */
    private static String on(ServerPlayer p) { return BuiltInRegistries.BLOCK.getKey(p.level().getBlockState(p.getBlockPosBelowThatAffectsMyMovement()).getBlock()).getPath(); }

    /** 旁邊 r 格內有沒有名字以 name 開頭的方塊。 */
    private static boolean near(ServerPlayer p, String name, int r) {
        for (BlockPos q : BlockPos.betweenClosed(p.blockPosition().offset(-r, -1, -r), p.blockPosition().offset(r, 2, r))) if (BuiltInRegistries.BLOCK.getKey(p.level().getBlockState(q).getBlock()).getPath().startsWith(name)) return true; return false;
    }

    /** 同一層裡往東移 dx 格，落在那邊能站的地方。 */
    private static void move(ServerPlayer p, int dx) {
        BlockPos to = Noclip.findSafe(p.serverLevel(), p.getBlockX() + dx, p.getBlockZ(), p.getRandom()); p.teleportTo(p.serverLevel(), to.getX() + 0.5, to.getY(), to.getZ() + 0.5, p.getYRot(), 0);
    }

    private Hazards() {}
}
