package com.yunke.home.ui.liveStream.interactivestrategy;
public final enum class InteractionReplyModeHelper$ReplyMode extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode[] $VALUES;
    public static final enum com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode BOTH;
    public static final enum com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode BY_RATIO;
    public static final enum com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode SCREEN_ONLY;
    public static final enum com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode VOICE_ONLY;

    private static final synthetic com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode[] $values()
    {
        return new com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode[] {com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.SCREEN_ONLY, com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.VOICE_ONLY, com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.BOTH, com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.BY_RATIO});
    }

    static InteractionReplyModeHelper$ReplyMode()
    {
        com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.SCREEN_ONLY = new com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode("SCREEN_ONLY", 0);
        com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.VOICE_ONLY = new com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode("VOICE_ONLY", 1);
        com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.BOTH = new com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode("BOTH", 2);
        com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.BY_RATIO = new com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode("BY_RATIO", 3);
        kotlin.enums.a v0_5 = com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.$values();
        com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.$VALUES = v0_5;
        com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.$ENTRIES = kotlin.enums.b.a(v0_5);
        return;
    }

    private InteractionReplyModeHelper$ReplyMode(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.$ENTRIES;
    }

    public static com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode valueOf(String p1)
    {
        return ((com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode) Enum.valueOf(com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode, p1));
    }

    public static com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode[] values()
    {
        return ((com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode[]) com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.$VALUES.clone());
    }
}
