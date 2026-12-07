package com.yunke.helper.ui.home;
final class MainActivity$checkAppConfig$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.home.MainActivity$checkAppConfig$1 a;

    static MainActivity$checkAppConfig$1()
    {
        com.yunke.helper.ui.home.MainActivity$checkAppConfig$1.a = new com.yunke.helper.ui.home.MainActivity$checkAppConfig$1();
        return;
    }

    MainActivity$checkAppConfig$1()
    {
        super(1);
        return;
    }

    public final void a(com.yunke.common.module.AppApkConfigModel p2)
    {
        com.yunke.helper.rgx.DownApkManagerV2.getInstance().down(p2);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.module.AppApkConfigModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
