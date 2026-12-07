package com.yunke.mqtt;
public final class k extends android.content.BroadcastReceiver {
    public static final synthetic int a;

    public k()
    {
        return;
    }

    public static void b(com.yunke.base.YKAppContext p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        try {
            com.yunke.base.utils.ServiceManager.a.a().cancel(android.app.PendingIntent.getBroadcast(p3, 1550, new android.content.Intent("com.yunke.base.mqtt.YKAlarmPingSender"), 67108864));
            return;
        } catch (Throwable v3_1) {
            timber.log.Timber.a.s(v3_1);
            return;
        }
    }

    public final void a(com.yunke.base.YKAppContext p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        p5.unregisterReceiver(this);
        try {
            android.content.Intent v1_2 = new android.content.Intent("com.yunke.base.mqtt.YKAlarmPingSender");
            androidx.core.content.ContextCompat.registerReceiver(p5, this, new android.content.IntentFilter("com.yunke.base.mqtt.YKAlarmPingSender"), 2);
            Throwable v4_2 = android.app.PendingIntent.getBroadcast(p5, 1550, v1_2, 67108864);
            timber.log.Timber$a v5_1 = com.yunke.base.utils.ServiceManager.a;
            v5_1.a().cancel(v4_2);
            v5_1.a().setExactAndAllowWhileIdle(0, (System.currentTimeMillis() + 150000), v4_2);
        } catch (Throwable v4_3) {
            timber.log.Timber.a.s(v4_3);
        }
        return;
    }

    public final void onReceive(android.content.Context p7, android.content.Intent p8)
    {
        com.yunke.mqtt.f v8_1;
        if (p8 == null) {
            v8_1 = 0;
        } else {
            v8_1 = p8.getAction();
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(v8_1, "com.yunke.base.mqtt.YKAlarmPingSender")) {
            com.yunke.mqtt.f v8_3 = com.yunke.mqtt.f.i;
            v8_3.getClass();
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.mqtt.MqttManager$sendHearBeat$1(v8_3, 0), 3, 0);
            this.a(com.yunke.base.YKAppContext.Companion.getContext());
        }
        return;
    }
}
