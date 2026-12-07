package com.yunke.base.utils;
final class ServiceManager$alarmManager$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.base.utils.ServiceManager$alarmManager$2 INSTANCE;

    static ServiceManager$alarmManager$2()
    {
        com.yunke.base.utils.ServiceManager$alarmManager$2.INSTANCE = new com.yunke.base.utils.ServiceManager$alarmManager$2();
        return;
    }

    public ServiceManager$alarmManager$2()
    {
        super(0);
        return;
    }

    public final android.app.AlarmManager invoke()
    {
        android.app.AlarmManager v1_2 = com.yunke.base.YKAppContext.Companion.getContext().getSystemService("alarm");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2, "null cannot be cast to non-null type android.app.AlarmManager");
        return ((android.app.AlarmManager) v1_2);
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
