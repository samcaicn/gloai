package com.yunke.aivoicerecorder.domain.model;
public final class Quote {
    public final String a;
    public final String b;
    public final long c;
    public final boolean d;

    public Quote(String p2, String p3, long p4, boolean p6)
    {
        z4.j.f("text", p2);
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p6;
        return;
    }

    public synthetic Quote(String p7, String p8, long p9, boolean p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 2) != 0) {
            p8 = 0;
        }
        if ((p12 & 8) != 0) {
            p11 = 0;
        }
        this(p7, p8, p9, p11);
        return;
    }

    public final boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.aivoicerecorder.domain.model.Quote)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.domain.model.Quote) p8).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.domain.model.Quote) p8).b)) {
                        if (this.c == ((com.yunke.aivoicerecorder.domain.model.Quote) p8).c) {
                            if (this.d == ((com.yunke.aivoicerecorder.domain.model.Quote) p8).d) {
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
        long v2_2;
        int v0_5 = (this.a.hashCode() * 31);
        long v2_1 = this.b;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        return (Boolean.hashCode(this.d) + R.Z.d(this.c, ((v0_5 + v2_2) * 31), 31));
    }

    public final String toString()
    {
        StringBuilder v0_1 = R.Z.t("Quote(text=", this.a, ", speakerName=", this.b, ", timeMs=");
        v0_1.append(this.c);
        v0_1.append(", conflicting=");
        v0_1.append(this.d);
        v0_1.append(")");
        return v0_1.toString();
    }
}
