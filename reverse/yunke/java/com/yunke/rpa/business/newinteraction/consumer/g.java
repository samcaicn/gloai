package com.yunke.rpa.business.newinteraction.consumer;
public abstract synthetic class g {
    public static final synthetic int[] a;
    public static final synthetic int[] b;
    public static final synthetic int[] c;

    static g()
    {
        int[] v0_2 = new int[com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.values().length];
        com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.COMMENT_MATCH.ordinal()[int v2_2] = 1;
        com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.COMMENT_NOT_MATCH.ordinal()[int v3_1] = 2;
        com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.TIMED_INTERACT_BY_USER_SET.ordinal()[int v4_1] = 3;
        com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.TIMED_INTERACT_BY_BEFORE_CLOSE.ordinal()[int v5_1] = 4;
        try {
            com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.TIMED_INTERACT_BY_AI_WARM_UP.ordinal()[int v6_1] = 5;
        } catch (NoSuchFieldError) {
        }
        com.yunke.rpa.business.newinteraction.consumer.g.a = v0_2;
        int[] v0_5 = new int[com.yunke.rpa.business.newinteraction.model.RPAInteractionType.values().length];
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType.MANUAL_REPLY.ordinal()[int v6_3] = 1;
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType.USER_ACTION.ordinal()[int v6_5] = 2;
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType.TIMED_INTERACT.ordinal()[int v6_7] = 3;
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType.COMMENT.ordinal()[int v6_9] = 4;
        try {
            com.yunke.rpa.business.newinteraction.model.RPAInteractionType.GOODS_CHANGE.ordinal()[int v6_11] = 5;
        } catch (NoSuchFieldError) {
        }
        com.yunke.rpa.business.newinteraction.consumer.g.b = v0_5;
        int[] v0_8 = new int[com.yunke.api.live.model.LivePlatform.values().length];
        com.yunke.api.live.model.LivePlatform.DY.ordinal()[int v6_13] = 1;
        com.yunke.api.live.model.LivePlatform.TIKTOK.ordinal()[int v1_3] = 2;
        com.yunke.api.live.model.LivePlatform.MT.ordinal()[int v1_5] = 3;
        com.yunke.api.live.model.LivePlatform.XHS.ordinal()[int v1_7] = 4;
        com.yunke.api.live.model.LivePlatform.WX_VIDEO.ordinal()[int v1_9] = 5;
        com.yunke.api.live.model.LivePlatform.KS.ordinal()[int v1_11] = 6;
        com.yunke.api.live.model.LivePlatform.SHOPEE.ordinal()[int v1_13] = 7;
        com.yunke.api.live.model.LivePlatform.LAZADA.ordinal()[int v1_15] = 8;
        com.yunke.api.live.model.LivePlatform.FACEBOOK.ordinal()[int v1_17] = 9;
        try {
            com.yunke.api.live.model.LivePlatform.TB.ordinal()[int v1_0] = 10;
        } catch (NoSuchFieldError) {
        }
        com.yunke.rpa.business.newinteraction.consumer.g.c = v0_8;
        return;
    }
}
