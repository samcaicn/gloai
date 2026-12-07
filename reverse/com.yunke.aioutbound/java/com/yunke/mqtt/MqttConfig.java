package com.yunke.mqtt;
public final class MqttConfig {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;

    static MqttConfig()
    {
        new com.yunke.mqtt.MqttConfig$Companion(0);
        return;
    }

    public MqttConfig(String p1, int p2, String p3, String p4, String p5)
    {
        s12.t(p3, p4, p5);
        this.a = p1;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p2;
        return;
    }

    public final boolean equals(Object p3)
    {
        if ((this == p3) || (((p3 instanceof com.yunke.mqtt.MqttConfig)) && ((kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.mqtt.MqttConfig) p3).a)) && ((kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.mqtt.MqttConfig) p3).b)) && ((kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.mqtt.MqttConfig) p3).c)) && ((kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.mqtt.MqttConfig) p3).d)) && ((kotlin.jvm.internal.Intrinsics.areEqual(0, 0)) && ((kotlin.jvm.internal.Intrinsics.areEqual(0, 0)) && (this.e == ((com.yunke.mqtt.MqttConfig) p3).e))))))))) {
            return 1;
        } else {
            return 0;
        }
    }

    public final int hashCode()
    {
        int v1 = 31;
        return (Integer.hashCode(this.e) + qq0.c(qq0.c(s12.c(0, ax3.b(ax3.b(ax3.b((this.a.hashCode() * 31), 31, this.b), 31, this.c), 29791, this.d), 31), v1, 0), v1, 1));
    }

    public final String toString()
    {
        StringBuilder v0_1 = qq0.m("MqttConfig(clientId=", this.a, ", packageName=", this.b, ", version=");
        qq0.x(v0_1, this.c, ", imei=", this.d, ", willTopic=null, willMessage=null, willQos=0, willRetained=false, enableCustomHeartbeat=true, heartbeatIntervalSeconds=");
        return ee.j(v0_1, this.e, ")");
    }
}
