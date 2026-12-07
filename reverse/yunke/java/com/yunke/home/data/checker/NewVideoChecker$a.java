package com.yunke.home.data.checker;
public abstract synthetic class NewVideoChecker$a {
    public static final synthetic int[] a;
    public static final synthetic int[] b;
    public static final synthetic int[] c;

    static NewVideoChecker$a()
    {
        int[] v0_5 = new int[com.yunke.home.model.response.MergeWaitPhase.values().length];
        com.yunke.home.model.response.MergeWaitPhase.ALREADY_PUSHING.ordinal()[int v2_1] = 1;
        com.yunke.home.model.response.MergeWaitPhase.FAILED.ordinal()[int v3_1] = 2;
        com.yunke.home.model.response.MergeWaitPhase.COMPOSING.ordinal()[int v4_1] = 3;
        try {
            com.yunke.home.model.response.MergeWaitPhase.READY_TO_PUSH.ordinal()[int v4_3] = 4;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.data.checker.NewVideoChecker$a.a = v0_5;
        int[] v0_4 = new int[com.yunke.home.model.response.ExistingRoomDisposition.values().length];
        com.yunke.home.model.response.ExistingRoomDisposition.PUSH_READY.ordinal()[int v4_5] = 1;
        com.yunke.home.model.response.ExistingRoomDisposition.ALREADY_PUSHING.ordinal()[int v4_7] = 2;
        try {
            com.yunke.home.model.response.ExistingRoomDisposition.COLD_START.ordinal()[int v4_9] = 3;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.data.checker.NewVideoChecker$a.b = v0_4;
        int[] v0_8 = new int[com.yunke.home.model.response.CarouselGenPhase.values().length];
        com.yunke.home.model.response.CarouselGenPhase.FAILED.ordinal()[int v4_11] = 1;
        com.yunke.home.model.response.CarouselGenPhase.ENTERED_MERGE.ordinal()[int v1_2] = 2;
        try {
            com.yunke.home.model.response.CarouselGenPhase.GENERATING.ordinal()[int v1_4] = 3;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.data.checker.NewVideoChecker$a.c = v0_8;
        return;
    }
}
