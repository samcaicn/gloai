package com.yunke.rpa.business.scripts;
final class CommonScript$screenWidth$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.rpa.business.scripts.CommonScript$screenWidth$2 INSTANCE;

    static CommonScript$screenWidth$2()
    {
        com.yunke.rpa.business.scripts.CommonScript$screenWidth$2.INSTANCE = new com.yunke.rpa.business.scripts.CommonScript$screenWidth$2();
        return;
    }

    public CommonScript$screenWidth$2()
    {
        super(0);
        return;
    }

    public final Integer invoke()
    {
        return Integer.valueOf(com.yunke.base.utils.ScreenEx.a.b());
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
