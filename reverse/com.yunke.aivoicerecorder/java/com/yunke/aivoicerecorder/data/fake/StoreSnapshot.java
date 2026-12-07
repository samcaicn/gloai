package com.yunke.aivoicerecorder.data.fake;
public final class StoreSnapshot {
    public final java.util.List a;
    public final java.util.Map b;
    public final java.util.List c;

    public StoreSnapshot(java.util.List p2, java.util.Map p3, java.util.List p4)
    {
        z4.j.f("recordings", p2);
        z4.j.f("details", p3);
        z4.j.f("folders", p4);
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public synthetic StoreSnapshot(java.util.List p2, java.util.Map p3, java.util.List p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        l4.u v0 = l4.u.d;
        if ((p5 & 1) != 0) {
            p2 = v0;
        }
        if ((p5 & 2) != 0) {
            p3 = l4.v.d;
        }
        if ((p5 & 4) != 0) {
            p4 = v0;
        }
        this(p2, p3, p4);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.data.fake.StoreSnapshot)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.data.fake.StoreSnapshot) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.data.fake.StoreSnapshot) p5).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.data.fake.StoreSnapshot) p5).c)) {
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
        return (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31));
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("StoreSnapshot(recordings=");
        v0_1.append(this.a);
        v0_1.append(", details=");
        v0_1.append(this.b);
        v0_1.append(", folders=");
        v0_1.append(this.c);
        v0_1.append(")");
        return v0_1.toString();
    }
}
