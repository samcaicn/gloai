package com.yunke.aivoicerecorder.data.remote.dto;
public final class ShowFieldItem {
    public final String a;
    public final int b;
    public final int c;
    public final com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig d;
    public final java.util.List e;
    public final int f;
    public final int g;

    public ShowFieldItem(String p1, int p2, int p3, com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig p4, java.util.List p5, int p6, int p7)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        return;
    }

    public synthetic ShowFieldItem(String p3, int p4, int p5, com.yunke.aivoicerecorder.data.remote.dto.ShowFieldConfig p6, java.util.List p7, int p8, int p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 1) != 0) {
            p3 = 0;
        }
        if ((p10 & 2) != 0) {
            p4 = 0;
        }
        if ((p10 & 4) != 0) {
            p5 = 0;
        }
        if ((p10 & 8) != 0) {
            p6 = 0;
        }
        if ((p10 & 16) != 0) {
            p7 = 0;
        }
        if ((p10 & 32) != 0) {
            p8 = 0;
        }
        if ((p10 & 64) != 0) {
            p9 = 30;
        }
        this(p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.data.remote.dto.ShowFieldItem)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldItem) p5).a)) {
                    if (this.b == ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldItem) p5).b) {
                        if (this.c == ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldItem) p5).c) {
                            if (z4.j.a(this.d, ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldItem) p5).d)) {
                                if (z4.j.a(this.e, ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldItem) p5).e)) {
                                    if (this.f == ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldItem) p5).f) {
                                        if (this.g == ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldItem) p5).g) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final int hashCode()
    {
        int v1_7;
        int v0_0 = 0;
        int v1_0 = this.a;
        if (v1_0 != 0) {
            v1_7 = v1_0.hashCode();
        } else {
            v1_7 = 0;
        }
        java.util.List v3_2;
        int v1_2 = r.i.a(this.c, r.i.a(this.b, (v1_7 * 31), 31), 31);
        java.util.List v3_1 = this.d;
        if (v3_1 != null) {
            v3_2 = v3_1.hashCode();
        } else {
            v3_2 = 0;
        }
        int v1_4 = ((v1_2 + v3_2) * 31);
        java.util.List v3_3 = this.e;
        if (v3_3 != null) {
            v0_0 = v3_3.hashCode();
        }
        return (Integer.hashCode(this.g) + r.i.a(this.f, ((v1_4 + v0_0) * 31), 31));
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("ShowFieldItem(fn=");
        v0_1.append(this.a);
        v0_1.append(", ft=");
        v0_1.append(this.b);
        v0_1.append(", id=");
        v0_1.append(this.c);
        v0_1.append(", showField=");
        v0_1.append(this.d);
        v0_1.append(", options=");
        v0_1.append(this.e);
        v0_1.append(", showHms=");
        v0_1.append(this.f);
        v0_1.append(", limitSize=");
        return A.u.l(v0_1, this.g, ")");
    }
}
