package dev.backrooms.net;

import dev.backrooms.BackroomsMod;
import java.util.List;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

/** 對話框：誰在說、說什麼、可以怎麼回答。options 空的 = 關掉。 */
public record TalkPayload(int entity, Component line, List<String> options) implements CustomPacketPayload {
    public static final Type<TalkPayload> TYPE = new Type<>(BackroomsMod.id("talk"));
    public static final StreamCodec<RegistryFriendlyByteBuf, TalkPayload> STREAM_CODEC = StreamCodec.composite(ByteBufCodecs.INT, TalkPayload::entity, ComponentSerialization.STREAM_CODEC, TalkPayload::line,
            ByteBufCodecs.STRING_UTF8.apply(ByteBufCodecs.list(16)), TalkPayload::options, TalkPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() { return TYPE; }

    /** 玩家選的回答。 */
    public record Reply(String option) implements CustomPacketPayload {
        public static final Type<Reply> TYPE = new Type<>(BackroomsMod.id("talk_reply"));
        public static final StreamCodec<RegistryFriendlyByteBuf, Reply> STREAM_CODEC = StreamCodec.composite(ByteBufCodecs.stringUtf8(64), Reply::option, Reply::new);

        @Override
        public Type<? extends CustomPacketPayload> type() { return TYPE; }
    }
}
