package com.yunke.mqtt;
public final class l {
    public final String a;
    public final String b;
    public final long c;

    public l(long p2, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "pushType");
        this.a = p4;
        this.b = p5;
        this.c = p2;
        return;
    }

    public final boolean equals(Object p6)
    {
        if (this != p6) {
            if ((p6 instanceof com.yunke.mqtt.l)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.mqtt.l) p6).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.mqtt.l) p6).b)) {
                        if (this.c == ((com.yunke.mqtt.l) p6).c) {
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
            return 1;
        }
    }

    public final int hashCode()
    {
        long v1_2;
        int v0_3 = (this.a.hashCode() * 31);
        long v1_1 = this.b;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        return (Long.hashCode(this.c) + ((v0_3 + v1_2) * 31));
    }

    public final String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        long v2 = this.c;
        String v5_2 = new StringBuilder;
        v5_2();
        v5_2.append("YKMqttMessage(pushType=");
        v5_2.append(v0_0);
        v5_2.append(", data=");
        v5_2.append(v1);
        v5_2.append(", timestamp=");
        v5_2.append(v2);
        v5_2.append(")");
        return v5_2.toString();
    }
}
