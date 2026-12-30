package dev.backrooms.net;

import dev.backrooms.BackroomsMod;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

/** 打開（或更新）研究桌。 */
public record DeskPayload(int pages, int studied, int photos) implements CustomPacketPayload {
    public static final Type<DeskPayload> TYPE = new Type<>(BackroomsMod.id("desk"));
    public static final StreamCodec<RegistryFriendlyByteBuf, DeskPayload> STREAM_CODEC = StreamCodec.composite(ByteBufCodecs.INT, DeskPayload::pages, ByteBufCodecs.INT, DeskPayload::studied, ByteBufCodecs.INT, DeskPayload::photos, DeskPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() { return TYPE; }
}
