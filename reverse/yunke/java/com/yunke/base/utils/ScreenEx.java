package com.yunke.base.utils;
public final class ScreenEx {
    public static final com.yunke.base.utils.ScreenEx a;
    public static final kotlin.c b;
    public static final kotlin.c c;

    static ScreenEx()
    {
        com.yunke.base.utils.ScreenEx.a = new com.yunke.base.utils.ScreenEx();
        com.yunke.base.utils.ScreenEx.b = kotlin.d.a(com.yunke.base.utils.ScreenEx$screenWidth$2.INSTANCE);
        com.yunke.base.utils.ScreenEx.c = kotlin.d.a(com.yunke.base.utils.ScreenEx$screenHeight$2.INSTANCE);
        return;
    }

    private ScreenEx()
    {
        return;
    }

    public final int a()
    {
        return ((Number) com.yunke.base.utils.ScreenEx.c.getValue()).intValue();
    }

    public final int b()
    {
        return ((Number) com.yunke.base.utils.ScreenEx.b.getValue()).intValue();
    }
}
