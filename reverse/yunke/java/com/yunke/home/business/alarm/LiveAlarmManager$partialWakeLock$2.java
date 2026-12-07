package com.yunke.home.business.alarm;
final class LiveAlarmManager$partialWakeLock$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.home.business.alarm.LiveAlarmManager$partialWakeLock$2 INSTANCE;

    static LiveAlarmManager$partialWakeLock$2()
    {
        com.yunke.home.business.alarm.LiveAlarmManager$partialWakeLock$2.INSTANCE = new com.yunke.home.business.alarm.LiveAlarmManager$partialWakeLock$2();
        return;
    }

    public LiveAlarmManager$partialWakeLock$2()
    {
        super(0);
        return;
    }

    public final android.os.PowerManager$WakeLock invoke()
    {
        return com.yunke.base.utils.ServiceManager.a.c().newWakeLock(1, "YKDirector::LivePrepareTimer");
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
