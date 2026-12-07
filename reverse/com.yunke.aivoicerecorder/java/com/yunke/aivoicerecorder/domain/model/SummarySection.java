package com.yunke.aivoicerecorder.domain.model;
public final class SummarySection {
    public final y3.w a;
    public final String b;
    public final java.util.List c;
    public final java.util.List d;

    public SummarySection(y3.w p2, String p3, java.util.List p4, java.util.List p5)
    {
        z4.j.f("type", p2);
        z4.j.f("title", p3);
        z4.j.f("items", p4);
        z4.j.f("quotes", p5);
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        return;
    }

    public synthetic SummarySection(y3.w p2, String p3, java.util.List p4, java.util.List p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        l4.u v0 = l4.u.d;
        if ((p6 & 4) != 0) {
            p4 = v0;
        }
        if ((p6 & 8) != 0) {
            p5 = v0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.domain.model.SummarySection)) {
                if (this.a == ((com.yunke.aivoicerecorder.domain.model.SummarySection) p5).a) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.domain.model.SummarySection) p5).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.domain.model.SummarySection) p5).c)) {
                            if (z4.j.a(this.d, ((com.yunke.aivoicerecorder.domain.model.SummarySection) p5).d)) {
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

    public final int hashCode()
    {
        return (this.d.hashCode() + R.Z.e(this.c, A.u.a((this.a.hashCode() * 31), 31, this.b), 31));
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("SummarySection(type=");
        v0_1.append(this.a);
        v0_1.append(", title=");
        v0_1.append(this.b);
        v0_1.append(", items=");
        v0_1.append(this.c);
        v0_1.append(", quotes=");
        v0_1.append(this.d);
        v0_1.append(")");
        return v0_1.toString();
    }
}
