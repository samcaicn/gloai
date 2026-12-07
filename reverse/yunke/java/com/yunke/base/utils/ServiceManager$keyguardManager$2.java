package com.yunke.base.utils;
final class ServiceManager$keyguardManager$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.base.utils.ServiceManager$keyguardManager$2 INSTANCE;

    static ServiceManager$keyguardManager$2()
    {
        com.yunke.base.utils.ServiceManager$keyguardManager$2.INSTANCE = new com.yunke.base.utils.ServiceManager$keyguardManager$2();
        return;
    }

    public ServiceManager$keyguardManager$2()
    {
        super(0);
        return;
    }

    public final android.app.KeyguardManager invoke()
    {
        android.app.KeyguardManager v1_2 = com.yunke.base.YKAppContext.Companion.getContext().getSystemService("keyguard");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2, "null cannot be cast to non-null type android.app.KeyguardManager");
        return ((android.app.KeyguardManager) v1_2);
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
