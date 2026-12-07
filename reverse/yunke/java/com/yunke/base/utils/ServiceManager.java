package com.yunke.base.utils;
public final class ServiceManager {
    public static final com.yunke.base.utils.ServiceManager a;
    public static final kotlin.c b;
    public static final kotlin.c c;
    public static final kotlin.c d;

    static ServiceManager()
    {
        com.yunke.base.utils.ServiceManager.a = new com.yunke.base.utils.ServiceManager();
        com.yunke.base.utils.ServiceManager.b = kotlin.d.a(com.yunke.base.utils.ServiceManager$alarmManager$2.INSTANCE);
        com.yunke.base.utils.ServiceManager.c = kotlin.d.a(com.yunke.base.utils.ServiceManager$keyguardManager$2.INSTANCE);
        com.yunke.base.utils.ServiceManager.d = kotlin.d.a(com.yunke.base.utils.ServiceManager$windowManager$2.INSTANCE);
        return;
    }

    private ServiceManager()
    {
        return;
    }

    public final android.app.AlarmManager a()
    {
        return ((android.app.AlarmManager) com.yunke.base.utils.ServiceManager.b.getValue());
    }

    public final android.app.KeyguardManager b()
    {
        return ((android.app.KeyguardManager) com.yunke.base.utils.ServiceManager.c.getValue());
    }

    public final android.os.PowerManager c()
    {
        android.os.PowerManager v1_2 = com.yunke.base.YKAppContext.Companion.getContext().getSystemService("power");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2, "null cannot be cast to non-null type android.os.PowerManager");
        return ((android.os.PowerManager) v1_2);
    }
}
