package com.yunke.aivoicerecorder.data.remote;
public final class AiAck {
    public final boolean a;
    public final String b;

    public AiAck(String p1, boolean p2)
    {
        this.a = p2;
        this.b = p1;
        return;
    }

    public synthetic AiAck(boolean p1, String p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p2, p1);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.data.remote.AiAck)) {
                if (this.a == ((com.yunke.aivoicerecorder.data.remote.AiAck) p5).a) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.data.remote.AiAck) p5).b)) {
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
            return 1;
        }
    }

    public final int hashCode()
    {
        int v1_2;
        int v0_2 = (Boolean.hashCode(this.a) * 31);
        int v1_1 = this.b;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        return (v0_2 + v1_2);
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("AiAck(success=");
        v0_1.append(this.a);
        v0_1.append(", message=");
        v0_1.append(this.b);
        v0_1.append(")");
        return v0_1.toString();
    }
}
