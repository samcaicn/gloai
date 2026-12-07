package com.yunke.live.interaction;
public abstract synthetic class EnhancedUserActionReplyHandler$a {
    public static final synthetic int[] a;
    public static final synthetic int[] b;
    public static final synthetic int[] c;

    static EnhancedUserActionReplyHandler$a()
    {
        int[] v0_5 = new int[com.yunke.live.interaction.PopularityLevel.values().length];
        com.yunke.live.interaction.PopularityLevel.COLD.ordinal()[int v2_1] = 1;
        com.yunke.live.interaction.PopularityLevel.LOW.ordinal()[int v3_1] = 2;
        com.yunke.live.interaction.PopularityLevel.MEDIUM.ordinal()[int v4_1] = 3;
        try {
            com.yunke.live.interaction.PopularityLevel.HIGH.ordinal()[int v4_3] = 4;
        } catch (NoSuchFieldError) {
        }
        com.yunke.live.interaction.EnhancedUserActionReplyHandler$a.a = v0_5;
        int[] v0_4 = new int[com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.values().length];
        com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.VOICE.ordinal()[int v4_5] = 1;
        com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.BOTH.ordinal()[int v4_7] = 2;
        try {
            com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.SCREEN.ordinal()[int v4_9] = 3;
        } catch (NoSuchFieldError) {
        }
        com.yunke.live.interaction.EnhancedUserActionReplyHandler$a.b = v0_4;
        int[] v0_8 = new int[com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.values().length];
        com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.USER_ACTION_FOLLOW.ordinal()[int v4_11] = 1;
        com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.USER_ACTION_LIKE.ordinal()[int v1_2] = 2;
        try {
            com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.USER_ACTION_ENTER.ordinal()[int v1_4] = 3;
        } catch (NoSuchFieldError) {
        }
        com.yunke.live.interaction.EnhancedUserActionReplyHandler$a.c = v0_8;
        return;
    }
}
