package com.yunke.mqtt;
public final class MqttKeepAlive$start$1$r$1 extends android.content.BroadcastReceiver {

    public MqttKeepAlive$start$1$r$1()
    {
        return;
    }

    public final void onReceive(android.content.Context p6, android.content.Intent p7)
    {
        p6.getClass();
        p7.getClass();
        kotlin.Unit v6_1 = p6.getApplicationContext();
        v6_1.getClass();
        com.yunke.mqtt.MqttKeepAlive.a.getClass();
        if (com.yunke.mqtt.MqttKeepAlive.c) {
            com.yunke.mqtt.YunkeMqttClient.p.getClass();
            if (com.yunke.mqtt.YunkeMqttClient.q != null) {
                Throwable v5_1 = v6_1.getApplicationContext();
                v5_1.getClass();
                android.os.PowerManager$WakeLock v0 = com.yunke.mqtt.MqttKeepAlive.b;
                if (v0 == null) {
                    try {
                        android.os.PowerManager$WakeLock v2_0 = com.yunke.mqtt.MqttKeepAlive.b;
                    } catch (Throwable v5_7) {
                        throw v5_7;
                    }
                    if (v2_0 == null) {
                        android.os.PowerManager$WakeLock v2_2 = v5_1.getSystemService("power");
                        v2_2.getClass();
                        android.os.PowerManager$WakeLock v2_3 = ((android.os.PowerManager) v2_2);
                        Throwable v5_3 = v5_1.getPackageName();
                        mi4 v3_1 = new StringBuilder();
                        v3_1.append(v5_3);
                        v3_1.append(":mqtt-keepalive");
                        Throwable v5_5 = v3_1.toString();
                        v2_0 = v2_3.newWakeLock(1, v5_5);
                        v2_0.setReferenceCounted(0);
                        com.yunke.mqtt.MqttKeepAlive.b = v2_0;
                        wk4.a.g("MqttKeepAlive");
                        "创建 WakeLock，tag=".concat(v5_5);
                        Throwable v5_6 = new Object[0];
                        mi4.a(v5_6);
                    }
                    v0 = v2_0;
                }
                try {
                    v0.acquire(8000);
                    try {
                        com.yunke.mqtt.YunkeMqttClient.p.getClass();
                        Throwable v5_11 = com.yunke.mqtt.YunkeMqttClient.q;
                    } catch (Throwable v5_12) {
                        com.yunke.mqtt.MqttKeepAlive.a(v0);
                        throw v5_12;
                    }
                    if (v5_11 != null) {
                        v5_11.a();
                    }
                    com.yunke.mqtt.MqttKeepAlive.a(v0);
                } catch (Exception) {
                    wk4.a.g("MqttKeepAlive");
                    Throwable v5_9 = new Object[0];
                    mi4.i(v5_9);
                }
            }
            if (com.yunke.mqtt.MqttKeepAlive.c) {
                com.yunke.mqtt.YunkeMqttClient.p.getClass();
                if (com.yunke.mqtt.YunkeMqttClient.q != null) {
                    com.yunke.mqtt.MqttKeepAlive.a.getClass();
                    com.yunke.mqtt.MqttKeepAlive.b(v6_1);
                }
            }
            return;
        } else {
            return;
        }
    }
}
