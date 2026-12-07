package com.yunke.aivoicerecorder.data.remote.dto;
public final class ComCustomerValue {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final java.util.List e;
    public final String f;

    public ComCustomerValue(String p2, int p3, int p4, int p5, java.util.List p6, String p7)
    {
        z4.j.f("fn", p2);
        z4.j.f("v", p6);
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        return;
    }

    public synthetic ComCustomerValue(String p8, int p9, int p10, int p11, java.util.List p12, String p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 32) != 0) {
            p13 = 0;
        }
        this(p8, p9, p10, p11, p12, p13);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.data.remote.dto.ComCustomerValue)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.data.remote.dto.ComCustomerValue) p5).a)) {
                    if (this.b == ((com.yunke.aivoicerecorder.data.remote.dto.ComCustomerValue) p5).b) {
                        if (this.c == ((com.yunke.aivoicerecorder.data.remote.dto.ComCustomerValue) p5).c) {
                            if (this.d == ((com.yunke.aivoicerecorder.data.remote.dto.ComCustomerValue) p5).d) {
                                if (z4.j.a(this.e, ((com.yunke.aivoicerecorder.data.remote.dto.ComCustomerValue) p5).e)) {
                                    if (z4.j.a(this.f, ((com.yunke.aivoicerecorder.data.remote.dto.ComCustomerValue) p5).f)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final int hashCode()
    {
        int v3_2;
        int v0_3 = R.Z.e(this.e, r.i.a(this.d, r.i.a(this.c, r.i.a(this.b, (this.a.hashCode() * 31), 31), 31), 31), 31);
        int v3_1 = this.f;
        if (v3_1 != 0) {
            v3_2 = v3_1.hashCode();
        } else {
            v3_2 = 0;
        }
        return (v0_3 + v3_2);
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("ComCustomerValue(fn=");
        v0_1.append(this.a);
        v0_1.append(", id=");
        v0_1.append(this.b);
        v0_1.append(", ft=");
        v0_1.append(this.c);
        v0_1.append(", type=");
        v0_1.append(this.d);
        v0_1.append(", v=");
        v0_1.append(this.e);
        v0_1.append(", t=");
        v0_1.append(this.f);
        v0_1.append(")");
        return v0_1.toString();
    }
}
