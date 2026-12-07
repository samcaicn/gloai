package com.yunke.rpa.business.newinteraction.consumer;
public abstract synthetic class a {
    public static final synthetic int[] a;
    public static final synthetic int[] b;

    static a()
    {
        int[] v0_5 = new int[com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.values().length];
        com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.COMMENT_MATCH.ordinal()[int v2_2] = 1;
        com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.TIMED_INTERACT_BY_USER_SET.ordinal()[int v3_1] = 2;
        try {
            com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.TIMED_INTERACT_BY_BEFORE_CLOSE.ordinal()[int v4_1] = 3;
        } catch (NoSuchFieldError) {
        }
        com.yunke.rpa.business.newinteraction.consumer.a.a = v0_5;
        int[] v0_4 = new int[com.yunke.rpa.business.newinteraction.model.RPAInteractionType.values().length];
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType.MANUAL_REPLY.ordinal()[int v4_3] = 1;
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType.USER_ACTION.ordinal()[int v1_1] = 2;
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType.TIMED_INTERACT.ordinal()[int v1_3] = 3;
        try {
            com.yunke.rpa.business.newinteraction.model.RPAInteractionType.COMMENT.ordinal()[int v1_5] = 4;
        } catch (NoSuchFieldError) {
        }
        com.yunke.rpa.business.newinteraction.consumer.a.b = v0_4;
        return;
    }
}
