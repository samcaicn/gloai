package com.yunke.home.business.alarm;
public final class a {
    public static final com.yunke.home.business.alarm.a a;

    static a()
    {
        com.yunke.home.business.alarm.a.a = new com.yunke.home.business.alarm.a();
        return;
    }

    private a()
    {
        return;
    }

    public static final void a(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.content.Context v2_1 = p2.getApplicationContext();
        androidx.core.content.ContextCompat.startForegroundService(v2_1, new android.content.Intent(v2_1, com.yunke.home.business.alarm.ScheduleKeepAliveService));
        return;
    }
}
