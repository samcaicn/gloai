package com.yunke.live.interaction;
public abstract synthetic class InteractionReplyDecider$a {
    public static final synthetic int[] a;
    public static final synthetic int[] b;

    static InteractionReplyDecider$a()
    {
        int[] v0_5 = new int[com.yunke.live.interaction.InteractionReplyDecider$ReplyMode.values().length];
        com.yunke.live.interaction.InteractionReplyDecider$ReplyMode.SCREEN_ONLY.ordinal()[int v2_1] = 1;
        com.yunke.live.interaction.InteractionReplyDecider$ReplyMode.VOICE_ONLY.ordinal()[int v3_1] = 2;
        com.yunke.live.interaction.InteractionReplyDecider$ReplyMode.BOTH.ordinal()[int v4_1] = 3;
        try {
            com.yunke.live.interaction.InteractionReplyDecider$ReplyMode.BY_RATIO.ordinal()[int v4_3] = 4;
        } catch (NoSuchFieldError) {
        }
        com.yunke.live.interaction.InteractionReplyDecider$a.a = v0_5;
        int[] v0_4 = new int[com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.values().length];
        com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.VOICE.ordinal()[int v4_5] = 1;
        com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.BOTH.ordinal()[int v1_1] = 2;
        try {
            com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.SCREEN.ordinal()[int v1_3] = 3;
        } catch (NoSuchFieldError) {
        }
        com.yunke.live.interaction.InteractionReplyDecider$a.b = v0_4;
        return;
    }
}
