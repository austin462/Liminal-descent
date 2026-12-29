package dev.backrooms.net;

import dev.backrooms.BackroomsMod;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

/** 客戶端→伺服器：玩家還按著「主動切出」鍵（按下時一次，之後每半秒一次）。 */
public record SelfNoclipPayload() implements CustomPacketPayload {
    public static final SelfNoclipPayload INSTANCE = new SelfNoclipPayload();
    public static final Type<SelfNoclipPayload> TYPE = new Type<>(BackroomsMod.id("self_noclip"));
    public static final StreamCodec<ByteBuf, SelfNoclipPayload> STREAM_CODEC = StreamCodec.unit(INSTANCE);

    @Override
    public Type<? extends CustomPacketPayload> type() { return TYPE; }
}
