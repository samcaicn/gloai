package com.yunke.aivoicerecorder.domain.model;
public final class MeetDoc {
    public final String a;
    public final java.util.List b;
    public final String c;
    public final java.util.List d;
    public final java.util.List e;

    public MeetDoc(String p2, java.util.List p3, String p4, java.util.List p5, java.util.List p6)
    {
        z4.j.f("timeText", p2);
        z4.j.f("people", p3);
        z4.j.f("background", p4);
        z4.j.f("sections", p5);
        z4.j.f("decisions", p6);
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        return;
    }

    public synthetic MeetDoc(String p3, java.util.List p4, String p5, java.util.List p6, java.util.List p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p3 = "";
        }
        l4.u v1 = l4.u.d;
        if ((p8 & 2) != 0) {
            p4 = v1;
        }
        if ((p8 & 4) != 0) {
            p5 = "";
        }
        if ((p8 & 8) != 0) {
            p6 = v1;
        }
        if ((p8 & 16) != 0) {
            p7 = v1;
        }
        this(p3, p4, p5, p6, p7);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.domain.model.MeetDoc)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.domain.model.MeetDoc) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.domain.model.MeetDoc) p5).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.domain.model.MeetDoc) p5).c)) {
                            if (z4.j.a(this.d, ((com.yunke.aivoicerecorder.domain.model.MeetDoc) p5).d)) {
                                if (z4.j.a(this.e, ((com.yunke.aivoicerecorder.domain.model.MeetDoc) p5).e)) {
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
            return 1;
        }
    }

    public final int hashCode()
    {
        return (this.e.hashCode() + R.Z.e(this.d, A.u.a(R.Z.e(this.b, (this.a.hashCode() * 31), 31), 31, this.c), 31));
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("MeetDoc(timeText=");
        v0_1.append(this.a);
        v0_1.append(", people=");
        v0_1.append(this.b);
        v0_1.append(", background=");
        v0_1.append(this.c);
        v0_1.append(", sections=");
        v0_1.append(this.d);
        v0_1.append(", decisions=");
        v0_1.append(this.e);
        v0_1.append(")");
        return v0_1.toString();
    }
}
