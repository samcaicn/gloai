package com.yunke.aivoicerecorder.domain.model;
public final class MeetSection {
    public final String a;
    public final java.util.List b;

    public MeetSection(String p2, java.util.List p3)
    {
        z4.j.f("title", p2);
        z4.j.f("subs", p3);
        this.a = p2;
        this.b = p3;
        return;
    }

    public synthetic MeetSection(String p1, java.util.List p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = "";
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
            if ((p5 instanceof com.yunke.aivoicerecorder.domain.model.MeetSection)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.domain.model.MeetSection) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.domain.model.MeetSection) p5).b)) {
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
        return (this.b.hashCode() + (this.a.hashCode() * 31));
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("MeetSection(title=");
        v0_1.append(this.a);
        v0_1.append(", subs=");
        v0_1.append(this.b);
        v0_1.append(")");
        return v0_1.toString();
    }
}
