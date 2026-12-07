package com.yunke.aivoicerecorder.data.remote;
public final class KnownRemoteIds {
    public final String a;
    public final java.util.List b;

    public KnownRemoteIds(String p2, java.util.List p3)
    {
        z4.j.f("ids", p3);
        this.a = p2;
        this.b = p3;
        return;
    }

    public synthetic KnownRemoteIds(String p1, java.util.List p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        if ((p3 & 2) != 0) {
            p2 = l4.u.d;
        }
        this(p1, p2);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.data.remote.KnownRemoteIds)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.data.remote.KnownRemoteIds) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.data.remote.KnownRemoteIds) p5).b)) {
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
        int v0_1;
        int v0_0 = this.a;
        if (v0_0 != 0) {
            v0_1 = v0_0.hashCode();
        } else {
            v0_1 = 0;
        }
        return (this.b.hashCode() + (v0_1 * 31));
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("KnownRemoteIds(userId=");
        v0_1.append(this.a);
        v0_1.append(", ids=");
        v0_1.append(this.b);
        v0_1.append(")");
        return v0_1.toString();
    }
}
