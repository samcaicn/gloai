package com.yunke.home.ui.liveStream.interactivestrategy;
public abstract synthetic class InteractionReplyModeHelper$a {
    public static final synthetic int[] a;

    static InteractionReplyModeHelper$a()
    {
        int[] v0_2 = new int[com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.values().length];
        com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.SCREEN_ONLY.ordinal()[int v1_6] = 1;
        com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.VOICE_ONLY.ordinal()[int v1_0] = 2;
        com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.BOTH.ordinal()[int v1_2] = 3;
        try {
            com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.BY_RATIO.ordinal()[int v1_4] = 4;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$a.a = v0_2;
        return;
    }
}
