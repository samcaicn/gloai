package com.yunke.mqtt.service;
public final class MqttKeepAliveService$Companion {

    private MqttKeepAliveService$Companion()
    {
        return;
    }

    public synthetic MqttKeepAliveService$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final void a(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        if (!com.yunke.mqtt.service.MqttKeepAliveService.h()) {
            p3.startForegroundService(new android.content.Intent(p3, com.yunke.mqtt.service.MqttKeepAliveService));
            return;
        } else {
            return;
        }
    }

    public final void b(android.content.Context p3, String p4, String p5, String p6, String p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "appId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "version");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "imei");
        if (!com.yunke.mqtt.service.MqttKeepAliveService.h()) {
            android.content.Intent v0_4 = new android.content.Intent(p3, com.yunke.mqtt.service.MqttKeepAliveService);
            v0_4.putExtra("extra_app_id", p4);
            v0_4.putExtra("extra_user_id", p5);
            v0_4.putExtra("extra_package_name", p6);
            v0_4.putExtra("extra_version", p7);
            v0_4.putExtra("extra_imei", p8);
            p3.startForegroundService(v0_4);
            return;
        } else {
            return;
        }
    }

    public final void c(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        p3.stopService(new android.content.Intent(p3, com.yunke.mqtt.service.MqttKeepAliveService));
        com.yunke.mqtt.service.MqttKeepAliveService.j(0);
        return;
    }
}
