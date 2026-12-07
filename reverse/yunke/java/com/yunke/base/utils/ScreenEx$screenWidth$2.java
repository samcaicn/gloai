package com.yunke.base.utils;
final class ScreenEx$screenWidth$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.base.utils.ScreenEx$screenWidth$2 INSTANCE;

    static ScreenEx$screenWidth$2()
    {
        com.yunke.base.utils.ScreenEx$screenWidth$2.INSTANCE = new com.yunke.base.utils.ScreenEx$screenWidth$2();
        return;
    }

    public ScreenEx$screenWidth$2()
    {
        super(0);
        return;
    }

    public final Integer invoke()
    {
        return Integer.valueOf(com.android.lib.base.utils.i.b(com.yunke.base.YKAppContext.Companion.getContext()));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
