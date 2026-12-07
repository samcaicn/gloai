package com.yunke.live.interaction;
public final enum class InteractionReplyDecider$ReplyMode extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.live.interaction.InteractionReplyDecider$ReplyMode[] $VALUES;
    public static final enum com.yunke.live.interaction.InteractionReplyDecider$ReplyMode BOTH;
    public static final enum com.yunke.live.interaction.InteractionReplyDecider$ReplyMode BY_RATIO;
    public static final enum com.yunke.live.interaction.InteractionReplyDecider$ReplyMode SCREEN_ONLY;
    public static final enum com.yunke.live.interaction.InteractionReplyDecider$ReplyMode VOICE_ONLY;

    private static final synthetic com.yunke.live.interaction.InteractionReplyDecider$ReplyMode[] $values()
    {
        return new com.yunke.live.interaction.InteractionReplyDecider$ReplyMode[] {com.yunke.live.interaction.InteractionReplyDecider$ReplyMode.SCREEN_ONLY, com.yunke.live.interaction.InteractionReplyDecider$ReplyMode.VOICE_ONLY, com.yunke.live.interaction.InteractionReplyDecider$ReplyMode.BOTH, com.yunke.live.interaction.InteractionReplyDecider$ReplyMode.BY_RATIO});
    }

    static InteractionReplyDecider$ReplyMode()
    {
        com.yunke.live.interaction.InteractionReplyDecider$ReplyMode.SCREEN_ONLY = new com.yunke.live.interaction.InteractionReplyDecider$ReplyMode("SCREEN_ONLY", 0);
        com.yunke.live.interaction.InteractionReplyDecider$ReplyMode.VOICE_ONLY = new com.yunke.live.interaction.InteractionReplyDecider$ReplyMode("VOICE_ONLY", 1);
        com.yunke.live.interaction.InteractionReplyDecider$ReplyMode.BOTH = new com.yunke.live.interaction.InteractionReplyDecider$ReplyMode("BOTH", 2);
        com.yunke.live.interaction.InteractionReplyDecider$ReplyMode.BY_RATIO = new com.yunke.live.interaction.InteractionReplyDecider$ReplyMode("BY_RATIO", 3);
        kotlin.enums.a v0_5 = com.yunke.live.interaction.InteractionReplyDecider$ReplyMode.$values();
        com.yunke.live.interaction.InteractionReplyDecider$ReplyMode.$VALUES = v0_5;
        com.yunke.live.interaction.InteractionReplyDecider$ReplyMode.$ENTRIES = kotlin.enums.b.a(v0_5);
        return;
    }

    private InteractionReplyDecider$ReplyMode(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.live.interaction.InteractionReplyDecider$ReplyMode.$ENTRIES;
    }

    public static com.yunke.live.interaction.InteractionReplyDecider$ReplyMode valueOf(String p1)
    {
        return ((com.yunke.live.interaction.InteractionReplyDecider$ReplyMode) Enum.valueOf(com.yunke.live.interaction.InteractionReplyDecider$ReplyMode, p1));
    }

    public static com.yunke.live.interaction.InteractionReplyDecider$ReplyMode[] values()
    {
        return ((com.yunke.live.interaction.InteractionReplyDecider$ReplyMode[]) com.yunke.live.interaction.InteractionReplyDecider$ReplyMode.$VALUES.clone());
    }
}
