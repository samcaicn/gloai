package com.yunke.mqtt;
public final class MqttConfig {
    public static final com.yunke.mqtt.MqttConfig$Companion j = None;
    public static final String k = "tcp://mqtt-broker.yunkecn.com:1883";
    public static final String l = "yk_client_1.0.1";
    public static final String m = "";
    public static final int n = 135;
    public static final int o = 110;
    public static final boolean p = False;
    public static final boolean q = True;
    public static final boolean r = True;
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final int g;
    private final boolean h;
    private final boolean i;

    static MqttConfig()
    {
        com.yunke.mqtt.MqttConfig.j = new com.yunke.mqtt.MqttConfig$Companion(0);
        return;
    }

    public MqttConfig(String p2, String p3, String p4, String p5, String p6, String p7, int p8, boolean p9, boolean p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "clientId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "version");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "imei");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        this.h = p9;
        this.i = p10;
        return;
    }

    public synthetic MqttConfig(String p2, String p3, String p4, String p5, String p6, String p7, int p8, boolean p9, boolean p10, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
        if ((p11 & 2) != 0) {
            p3 = "";
        }
        if ((p11 & 4) != 0) {
            p4 = "";
        }
        if ((p11 & 8) != 0) {
            p5 = "";
        }
        if ((p11 & 16) != 0) {
            p6 = 0;
        }
        if ((p11 & 32) != 0) {
            p7 = 0;
        }
        if ((p11 & 64) != 0) {
            p8 = 0;
        }
        if ((p11 & 128) != 0) {
            p9 = 0;
        }
        if ((p11 & 256) != 0) {
            p10 = 1;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    public static synthetic com.yunke.mqtt.MqttConfig k(com.yunke.mqtt.MqttConfig p0, String p1, String p2, String p3, String p4, String p5, String p6, int p7, boolean p8, boolean p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p10 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p10 & 32) != 0) {
            p6 = p0.f;
        }
        if ((p10 & 64) != 0) {
            p7 = p0.g;
        }
        if ((p10 & 128) != 0) {
            p8 = p0.h;
        }
        if ((p10 & 256) != 0) {
            p9 = p0.i;
        }
        return p0.j(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public final boolean A()
    {
        return this.h;
    }

    public final String B()
    {
        return this.e;
    }

    public final String a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.b;
    }

    public final String c()
    {
        return this.c;
    }

    public final String d()
    {
        return this.d;
    }

    public final String e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.mqtt.MqttConfig)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.mqtt.MqttConfig) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.mqtt.MqttConfig) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.mqtt.MqttConfig) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.mqtt.MqttConfig) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.mqtt.MqttConfig) p5).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.mqtt.MqttConfig) p5).f)) {
                                        if (this.g == ((com.yunke.mqtt.MqttConfig) p5).g) {
                                            if (this.h == ((com.yunke.mqtt.MqttConfig) p5).h) {
                                                if (this.i == ((com.yunke.mqtt.MqttConfig) p5).i) {
                                                    return 1;
                                                } else {
                                                    return 0;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String f()
    {
        return this.f;
    }

    public final int g()
    {
        return this.g;
    }

    public final boolean h()
    {
        return this.h;
    }

    public int hashCode()
    {
        boolean v1_4;
        int v0_4 = (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31);
        boolean v1_3 = this.e;
        boolean v2_0 = 0;
        if (v1_3) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        int v0_7 = ((v0_4 + v1_4) * 31);
        boolean v1_5 = this.f;
        if (v1_5) {
            v2_0 = v1_5.hashCode();
        }
        int v0_11 = (((v0_7 + v2_0) * 31) + Integer.hashCode(this.g));
        boolean v1_8 = this.h;
        boolean v2_1 = 1;
        if (v1_8) {
            v1_8 = 1;
        }
        boolean v1_10 = this.i;
        if (!v1_10) {
            v2_1 = v1_10;
        }
        return ((((v0_11 * 31) + v1_8) * 31) + v2_1);
    }

    public final boolean i()
    {
        return this.i;
    }

    public final com.yunke.mqtt.MqttConfig j(String p12, String p13, String p14, String p15, String p16, String p17, int p18, boolean p19, boolean p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "clientId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "version");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "imei");
        return new com.yunke.mqtt.MqttConfig(p12, p13, p14, p15, p16, p17, p18, p19, p20);
    }

    public final String l()
    {
        return this.a;
    }

    public final boolean m()
    {
        return 0;
    }

    public final boolean n()
    {
        return 1;
    }

    public final String o()
    {
        return this.a;
    }

    public final int p()
    {
        return 135;
    }

    public final boolean q()
    {
        return this.i;
    }

    public final String r()
    {
        return this.d;
    }

    public final int s()
    {
        return 110;
    }

    public final String t()
    {
        return this.b;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        String v3 = this.d;
        String v4 = this.e;
        String v5 = this.f;
        int v6 = this.g;
        boolean v7 = this.h;
        boolean v8 = this.i;
        StringBuilder v9_0 = new StringBuilder();
        v9_0.append("MqttConfig(clientId=");
        v9_0.append(v0_0);
        v9_0.append(", packageName=");
        v9_0.append(v1);
        v9_0.append(", version=");
        v9_0.append(v2);
        v9_0.append(", imei=");
        v9_0.append(v3);
        v9_0.append(", willTopic=");
        v9_0.append(v4);
        v9_0.append(", willMessage=");
        v9_0.append(v5);
        v9_0.append(", willQos=");
        v9_0.append(v6);
        v9_0.append(", willRetained=");
        v9_0.append(v7);
        v9_0.append(", enableCustomHeartbeat=");
        v9_0.append(v8);
        v9_0.append(")");
        return v9_0.toString();
    }

    public final String u()
    {
        String v0_0 = this.b;
        String v1 = this.c;
        String v2 = this.d;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("{\"packageName\":\"");
        v3_1.append(v0_0);
        v3_1.append("\",\"version\":\"");
        v3_1.append(v1);
        v3_1.append("\",\"imei\":\"");
        v3_1.append(v2);
        v3_1.append("\"}");
        return v3_1.toString();
    }

    public final String v()
    {
        return "tcp://mqtt-broker.yunkecn.com:1883";
    }

    public final String w()
    {
        return "yk_client_1.0.1";
    }

    public final String x()
    {
        return this.c;
    }

    public final String y()
    {
        return this.f;
    }

    public final int z()
    {
        return this.g;
    }
}
