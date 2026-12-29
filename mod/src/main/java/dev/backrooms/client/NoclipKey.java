package dev.backrooms.client;

import com.mojang.blaze3d.platform.InputConstants;
import dev.backrooms.BackroomsMod;
import dev.backrooms.net.SelfNoclipPayload;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.network.PacketDistributor;

/** 主動切出：按住這個鍵。能不能走、要按多久，都由伺服器決定（SelfNoclip）。 */
@EventBusSubscriber(modid = BackroomsMod.MODID, value = Dist.CLIENT)
public final class NoclipKey {
    static final KeyMapping KEY = new KeyMapping(dev.backrooms.SelfNoclip.KEY_NAME, InputConstants.KEY_G, "key.categories.backrooms");
    private static int held;

    @SubscribeEvent
    public static void tick(ClientTickEvent.Post event) {
        var mc = Minecraft.getInstance();
        if (mc.player == null || mc.screen != null || mc.isPaused() || !KEY.isDown()) { held = 0; return; }
        if (held++ % 10 == 0) PacketDistributor.sendToServer(SelfNoclipPayload.INSTANCE);
    }

    @EventBusSubscriber(modid = BackroomsMod.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static final class Keys {
        @SubscribeEvent
        public static void register(RegisterKeyMappingsEvent event) { event.register(KEY); }
    }

    private NoclipKey() {}
}
