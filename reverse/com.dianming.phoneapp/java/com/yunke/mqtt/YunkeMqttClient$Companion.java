package com.yunke.mqtt;
public final class YunkeMqttClient$Companion {

    private YunkeMqttClient$Companion()
    {
        return;
    }

    public synthetic YunkeMqttClient$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final void a()
    {
        kotlin.Unit v0_0 = com.yunke.mqtt.YunkeMqttClient.k();
        if (v0_0 != null) {
            v0_0.Y();
        }
        com.yunke.mqtt.YunkeMqttClient.x(0);
        return;
    }

    public final com.yunke.mqtt.YunkeMqttClient b()
    {
        return com.yunke.mqtt.YunkeMqttClient.k();
    }

    public final com.yunke.mqtt.YunkeMqttClient c(android.content.Context p9, String p10, String p11, String p12, String p13, String p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "appId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "version");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "imei");
        try {
            com.yunke.mqtt.YunkeMqttClient v0_2 = com.yunke.mqtt.YunkeMqttClient.k();
        } catch (com.yunke.mqtt.YunkeMqttClient v0_9) {
            throw v0_9;
        }
        if (v0_2 != null) {
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.mqtt.YunkeMqttClient.g(v0_2), p10)) || (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.mqtt.YunkeMqttClient.t(v0_2), p11))) {
                com.yunke.mqtt.YunkeMqttClient.g(v0_2);
                com.yunke.mqtt.YunkeMqttClient.t(v0_2);
                v0_2.Y();
                com.yunke.mqtt.YunkeMqttClient.x(0);
            } else {
                return v0_2;
            }
        }
        com.yunke.mqtt.YunkeMqttClient v0_5 = new StringBuilder();
        v0_5.append(p10);
        v0_5.append("-");
        v0_5.append(p11);
        com.yunke.mqtt.YunkeMqttClient v0_6 = v0_5.toString();
        android.content.Context v1_2 = ((com.yunke.mqtt.utils.NetworkUtils$BlacklistCheckResponse) kotlinx.coroutines.BuildersKt.runBlocking$default(0, new com.yunke.mqtt.YunkeMqttClient$Companion$a(v0_6, 0), 1, 0));
        if (v1_2 != null) {
            if (v1_2.h()) {
                String v10_2 = new StringBuilder();
                v10_2.append("客户端 ");
                v10_2.append(v0_6);
                v10_2.append(" 在黑名单中，无法创建MQTT连接");
                throw new SecurityException(v10_2.toString());
            } else {
            }
        }
        android.content.Context v1_4 = p9.getApplicationContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "context.applicationContext");
        com.yunke.mqtt.YunkeMqttClient v0_11 = new com.yunke.mqtt.YunkeMqttClient(v1_4, p10, p11, p12, p13, p14, 0);
        com.yunke.mqtt.YunkeMqttClient.x(v0_11);
        return v0_11;
    }
}
