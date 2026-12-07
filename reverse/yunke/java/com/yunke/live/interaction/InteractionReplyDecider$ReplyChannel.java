package com.yunke.live.interaction;
public final enum class InteractionReplyDecider$ReplyChannel extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel[] $VALUES;
    public static final enum com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel BOTH;
    public static final enum com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel SCREEN;
    public static final enum com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel VOICE;

    private static final synthetic com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel[] $values()
    {
        return new com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel[] {com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.SCREEN, com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.VOICE, com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.BOTH});
    }

    static InteractionReplyDecider$ReplyChannel()
    {
        com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.SCREEN = new com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel("SCREEN", 0);
        com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.VOICE = new com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel("VOICE", 1);
        com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.BOTH = new com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel("BOTH", 2);
        kotlin.enums.a v0_3 = com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.$values();
        com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.$VALUES = v0_3;
        com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.$ENTRIES = kotlin.enums.b.a(v0_3);
        return;
    }

    private InteractionReplyDecider$ReplyChannel(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.$ENTRIES;
    }

    public static com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel valueOf(String p1)
    {
        return ((com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel) Enum.valueOf(com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel, p1));
    }

    public static com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel[] values()
    {
        return ((com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel[]) com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.$VALUES.clone());
    }
}
