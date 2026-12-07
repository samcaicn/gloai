package com.yunke.aivoicerecorder.domain.model;
public final class CustomerLink {
    public final String a;
    public final String b;
    public final java.util.List c;

    public CustomerLink(String p2, String p3, java.util.List p4)
    {
        z4.j.f("customerId", p2);
        z4.j.f("sections", p4);
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public synthetic CustomerLink(String p1, String p2, java.util.List p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = l4.u.d;
        }
        this(p1, p2, p3);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.domain.model.CustomerLink)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.domain.model.CustomerLink) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.domain.model.CustomerLink) p5).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.domain.model.CustomerLink) p5).c)) {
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
        int v1_1;
        int v0_3 = (this.a.hashCode() * 31);
        int v1_0 = this.b;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        return (this.c.hashCode() + ((v0_3 + v1_1) * 31));
    }

    public final String toString()
    {
        StringBuilder v0_1 = R.Z.t("CustomerLink(customerId=", this.a, ", relatedSummary=", this.b, ", sections=");
        v0_1.append(this.c);
        v0_1.append(")");
        return v0_1.toString();
    }
}
