package com.yunke.base.utils;
final class ServiceManager$windowManager$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.base.utils.ServiceManager$windowManager$2 INSTANCE;

    static ServiceManager$windowManager$2()
    {
        com.yunke.base.utils.ServiceManager$windowManager$2.INSTANCE = new com.yunke.base.utils.ServiceManager$windowManager$2();
        return;
    }

    public ServiceManager$windowManager$2()
    {
        super(0);
        return;
    }

    public final android.view.WindowManager invoke()
    {
        android.view.WindowManager v1_2 = com.yunke.base.YKAppContext.Companion.getContext().getSystemService("window");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2, "null cannot be cast to non-null type android.view.WindowManager");
        return ((android.view.WindowManager) v1_2);
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
