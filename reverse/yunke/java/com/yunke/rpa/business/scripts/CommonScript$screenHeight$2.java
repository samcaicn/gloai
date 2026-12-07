package com.yunke.rpa.business.scripts;
final class CommonScript$screenHeight$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.rpa.business.scripts.CommonScript$screenHeight$2 INSTANCE;

    static CommonScript$screenHeight$2()
    {
        com.yunke.rpa.business.scripts.CommonScript$screenHeight$2.INSTANCE = new com.yunke.rpa.business.scripts.CommonScript$screenHeight$2();
        return;
    }

    public CommonScript$screenHeight$2()
    {
        super(0);
        return;
    }

    public final Integer invoke()
    {
        return Integer.valueOf(com.yunke.base.utils.ScreenEx.a.a());
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
