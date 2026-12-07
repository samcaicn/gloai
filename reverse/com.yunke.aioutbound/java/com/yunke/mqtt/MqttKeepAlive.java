package com.yunke.mqtt;
public final class MqttKeepAlive {
    public static final com.yunke.mqtt.MqttKeepAlive a;
    public static volatile android.os.PowerManager$WakeLock b;
    public static volatile boolean c;
    public static volatile long d;
    public static com.yunke.mqtt.MqttKeepAlive$start$1$r$1 e;
    public static android.app.PendingIntent f;
    public static final Object g;

    static MqttKeepAlive()
    {
        com.yunke.mqtt.MqttKeepAlive.a = new com.yunke.mqtt.MqttKeepAlive();
        com.yunke.mqtt.MqttKeepAlive.g = new Object();
        return;
    }

    private MqttKeepAlive()
    {
        return;
    }

    public static void a(android.os.PowerManager$WakeLock p1)
    {
        try {
            if (p1.isHeld()) {
                p1.release();
            }
        } catch (Exception) {
            wk4.a.g("MqttKeepAlive");
            Object[] v1_3 = new Object[0];
            mi4.i(v1_3);
            return;
        }
        return;
    }

    public static void b(android.content.Context p6)
    {
        android.app.PendingIntent v0 = com.yunke.mqtt.MqttKeepAlive.f;
        if (v0 != null) {
            android.app.AlarmManager v6_1 = p6.getSystemService("alarm");
            v6_1.getClass();
            android.app.AlarmManager v6_2 = ((android.app.AlarmManager) v6_1);
            long v1_0 = (android.os.SystemClock.elapsedRealtime() + com.yunke.mqtt.MqttKeepAlive.d);
            try {
                if ((android.os.Build$VERSION.SDK_INT < 31) || (zh.x(v6_2))) {
                    v6_2.setExactAndAllowWhileIdle(2, v1_0, v0);
                    return;
                } else {
                    v6_2.setAndAllowWhileIdle(2, v1_0, v0);
                    return;
                }
            } catch (SecurityException) {
                wk4.a.g("MqttKeepAlive");
                boolean v4_4 = new Object[0];
                mi4.i(v4_4);
                v6_2.setAndAllowWhileIdle(2, v1_0, v0);
                return;
            }
        } else {
            return;
        }
    }
}
