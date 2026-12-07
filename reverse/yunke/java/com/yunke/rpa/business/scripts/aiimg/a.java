package com.yunke.rpa.business.scripts.aiimg;
public abstract synthetic class a {
    public static final synthetic int[] a;
    public static final synthetic int[] b;
    public static final synthetic int[] c;

    static a()
    {
        int[] v0_2 = new int[com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.values().length];
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.FULL_SCREEN.ordinal()[int v2_1] = 1;
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.TOP_HALF.ordinal()[int v3_1] = 2;
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.BOTTOM_HALF.ordinal()[int v4_1] = 3;
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.LEFT_HALF.ordinal()[int v5_1] = 4;
        try {
            com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.RIGHT_HALF.ordinal()[int v6_1] = 5;
        } catch (NoSuchFieldError) {
        }
        com.yunke.rpa.business.scripts.aiimg.a.a = v0_2;
        int[] v0_5 = new int[com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy.values().length];
        com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy.CENTER.ordinal()[int v6_3] = 1;
        com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy.TOP_LEFT.ordinal()[int v6_5] = 2;
        com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy.BOTTOM_RIGHT.ordinal()[int v6_7] = 3;
        com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy.TOP_CENTER.ordinal()[int v6_9] = 4;
        try {
            com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy.BOTTOM_CENTER.ordinal()[int v6_11] = 5;
        } catch (NoSuchFieldError) {
        }
        com.yunke.rpa.business.scripts.aiimg.a.b = v0_5;
        int[] v0_8 = new int[com.yunke.rpa.business.scripts.aiimg.TextMatchMode.values().length];
        com.yunke.rpa.business.scripts.aiimg.TextMatchMode.EQUALS.ordinal()[int v6_13] = 1;
        com.yunke.rpa.business.scripts.aiimg.TextMatchMode.CONTAINS.ordinal()[int v1_2] = 2;
        com.yunke.rpa.business.scripts.aiimg.TextMatchMode.STARTS_WITH.ordinal()[int v1_4] = 3;
        com.yunke.rpa.business.scripts.aiimg.TextMatchMode.ENDS_WITH.ordinal()[int v1_6] = 4;
        try {
            com.yunke.rpa.business.scripts.aiimg.TextMatchMode.MATCHES.ordinal()[int v1_8] = 5;
        } catch (NoSuchFieldError) {
        }
        com.yunke.rpa.business.scripts.aiimg.a.c = v0_8;
        return;
    }
}
