package com.yunke.base.utils;
final class ScreenEx$screenHeight$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.base.utils.ScreenEx$screenHeight$2 INSTANCE;

    static ScreenEx$screenHeight$2()
    {
        com.yunke.base.utils.ScreenEx$screenHeight$2.INSTANCE = new com.yunke.base.utils.ScreenEx$screenHeight$2();
        return;
    }

    public ScreenEx$screenHeight$2()
    {
        super(0);
        return;
    }

    public final Integer invoke()
    {
        return Integer.valueOf(com.android.lib.base.utils.i.a(com.yunke.base.YKAppContext.Companion.getContext()));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
