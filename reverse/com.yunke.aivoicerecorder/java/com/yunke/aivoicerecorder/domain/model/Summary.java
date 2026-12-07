package com.yunke.aivoicerecorder.domain.model;
public final class Summary {
    public final y3.v a;
    public final java.util.List b;
    public final java.util.List c;
    public final com.yunke.aivoicerecorder.domain.model.MinFacts d;

    public Summary(y3.v p2, java.util.List p3, java.util.List p4, com.yunke.aivoicerecorder.domain.model.MinFacts p5)
    {
        z4.j.f("sceneTemplate", p2);
        z4.j.f("sections", p3);
        z4.j.f("keywords", p4);
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        return;
    }

    public synthetic Summary(y3.v p1, java.util.List p2, java.util.List p3, com.yunke.aivoicerecorder.domain.model.MinFacts p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 4) != 0) {
            p3 = l4.u.d;
        }
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        this(p1, p2, p3, p4);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.domain.model.Summary)) {
                if (this.a == ((com.yunke.aivoicerecorder.domain.model.Summary) p5).a) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.domain.model.Summary) p5).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.domain.model.Summary) p5).c)) {
                            if (z4.j.a(this.d, ((com.yunke.aivoicerecorder.domain.model.Summary) p5).d)) {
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
        int v3_2;
        int v0_1 = R.Z.e(this.c, R.Z.e(this.b, (this.a.hashCode() * 31), 31), 31);
        int v3_1 = this.d;
        if (v3_1 != 0) {
            v3_2 = v3_1.hashCode();
        } else {
            v3_2 = 0;
        }
        return (v0_1 + v3_2);
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("Summary(sceneTemplate=");
        v0_1.append(this.a);
        v0_1.append(", sections=");
        v0_1.append(this.b);
        v0_1.append(", keywords=");
        v0_1.append(this.c);
        v0_1.append(", facts=");
        v0_1.append(this.d);
        v0_1.append(")");
        return v0_1.toString();
    }
}
