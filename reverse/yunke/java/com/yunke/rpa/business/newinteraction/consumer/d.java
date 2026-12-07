package com.yunke.rpa.business.newinteraction.consumer;
public abstract synthetic class d {
    public static final synthetic int[] a;
    public static final synthetic int[] b;

    static d()
    {
        int[] v0_5 = new int[com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.values().length];
        try {
            com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.COMMENT_MATCH.ordinal()[int v2_5] = 1;
        } catch (NoSuchFieldError) {
        }
        com.yunke.rpa.business.newinteraction.consumer.d.a = v0_5;
        int[] v0_3 = new int[com.yunke.rpa.business.newinteraction.model.RPAInteractionType.values().length];
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType.MANUAL_REPLY.ordinal()[int v2_1] = 1;
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType.USER_ACTION.ordinal()[int v1_1] = 2;
        try {
            com.yunke.rpa.business.newinteraction.model.RPAInteractionType.COMMENT.ordinal()[int v1_3] = 3;
        } catch (NoSuchFieldError) {
        }
        com.yunke.rpa.business.newinteraction.consumer.d.b = v0_3;
        return;
    }
}
