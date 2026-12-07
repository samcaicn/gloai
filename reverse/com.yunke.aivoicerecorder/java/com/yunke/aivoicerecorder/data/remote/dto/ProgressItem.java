package com.yunke.aivoicerecorder.data.remote.dto;
public final class ProgressItem {
    public final Integer a;
    public final String b;

    public ProgressItem(Integer p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public synthetic ProgressItem(Integer p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = 0;
        }
        if ((p4 & 2) != 0) {
            p3 = 0;
        }
        this(p2, p3);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.data.remote.dto.ProgressItem)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.data.remote.dto.ProgressItem) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.data.remote.dto.ProgressItem) p5).b)) {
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
        int v1_2;
        int v0 = 0;
        int v1_0 = this.a;
        if (v1_0 != 0) {
            v1_2 = v1_0.hashCode();
        } else {
            v1_2 = 0;
        }
        int v1_3 = (v1_2 * 31);
        String v2_1 = this.b;
        if (v2_1 != null) {
            v0 = v2_1.hashCode();
        }
        return (v1_3 + v0);
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("ProgressItem(id=");
        v0_1.append(this.a);
        v0_1.append(", name=");
        v0_1.append(this.b);
        v0_1.append(")");
        return v0_1.toString();
    }
}
