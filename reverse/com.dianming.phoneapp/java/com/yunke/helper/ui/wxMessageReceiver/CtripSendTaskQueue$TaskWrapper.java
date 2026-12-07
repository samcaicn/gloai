package com.yunke.helper.ui.wxMessageReceiver;
public final class CtripSendTaskQueue$TaskWrapper {
    public static final int e = 8;
    private final String a;
    private final String b;
    private final com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity c;
    private final java.util.List d;

    static CtripSendTaskQueue$TaskWrapper()
    {
        return;
    }

    public CtripSendTaskQueue$TaskWrapper(String p2, String p3, com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "entity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "msgContents");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        return;
    }

    public static synthetic com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TaskWrapper f(com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TaskWrapper p0, String p1, String p2, com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity p3, java.util.List p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.d;
        }
        return p0.e(p1, p2, p3, p4);
    }

    public final String a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.b;
    }

    public final com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity c()
    {
        return this.c;
    }

    public final java.util.List d()
    {
        return this.d;
    }

    public final com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TaskWrapper e(String p2, String p3, com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "entity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "msgContents");
        return new com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TaskWrapper(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TaskWrapper)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TaskWrapper) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TaskWrapper) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TaskWrapper) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TaskWrapper) p5).d)) {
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
            return 1;
        }
    }

    public final com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity g()
    {
        return this.c;
    }

    public final String h()
    {
        return this.a;
    }

    public int hashCode()
    {
        return ((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode());
    }

    public final java.util.List i()
    {
        return this.d;
    }

    public final String j()
    {
        return this.b;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity v2 = this.c;
        java.util.List v3 = this.d;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("TaskWrapper(message=");
        v4_1.append(v0_0);
        v4_1.append(", type=");
        v4_1.append(v1);
        v4_1.append(", entity=");
        v4_1.append(v2);
        v4_1.append(", msgContents=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
