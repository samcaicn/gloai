package com.yunke.aivoicerecorder.data.remote.dto;
public final class ShowFieldOption {
    public final int a;
    public final String b;
    public final String c;
    public final boolean d;

    public ShowFieldOption(int p1, String p2, String p3, boolean p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public synthetic ShowFieldOption(int p3, String p4, String p5, boolean p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p3 = 0;
        }
        if ((p7 & 2) != 0) {
            p4 = 0;
        }
        if ((p7 & 4) != 0) {
            p5 = 0;
        }
        if ((p7 & 8) != 0) {
            p6 = 0;
        }
        this(p3, p4, p5, p6);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.data.remote.dto.ShowFieldOption)) {
                if (this.a == ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldOption) p5).a) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldOption) p5).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldOption) p5).c)) {
                            if (this.d == ((com.yunke.aivoicerecorder.data.remote.dto.ShowFieldOption) p5).d) {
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
        String v2_2;
        int v0_6 = (Integer.hashCode(this.a) * 31);
        int v1 = 0;
        String v2_1 = this.b;
        if (v2_1 != null) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v0_2 = ((v0_6 + v2_2) * 31);
        String v2_0 = this.c;
        if (v2_0 != null) {
            v1 = v2_0.hashCode();
        }
        return (Boolean.hashCode(this.d) + ((v0_2 + v1) * 31));
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("ShowFieldOption(id=");
        v0_1.append(this.a);
        v0_1.append(", n=");
        v0_1.append(this.b);
        v0_1.append(", optionName=");
        v0_1.append(this.c);
        v0_1.append(", ht=");
        v0_1.append(this.d);
        v0_1.append(")");
        return v0_1.toString();
    }
}
