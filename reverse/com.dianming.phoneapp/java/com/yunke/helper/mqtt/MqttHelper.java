package com.yunke.helper.mqtt;
public final class MqttHelper {
    public static final int e = 8;
    private final android.content.Context a;
    private String b;
    private final String c;
    private final String d;

    static MqttHelper()
    {
        return;
    }

    private MqttHelper(android.content.Context p1, String p2, String p3, String p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    synthetic MqttHelper(android.content.Context p2, String p3, String p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 4) != 0) {
            p4 = "";
        }
        if ((p6 & 8) != 0) {
            p5 = "";
        }
        this(p2, p3, p4, p5);
        return;
    }
}
