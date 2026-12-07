package com.yunke.aivoicerecorder.data.remote.dto;
public final class CallRecordQueryForm {
    public final String a;
    public final Integer b;
    public final String c;
    public final String d;
    public final String e;

    public synthetic CallRecordQueryForm(String p3, Integer p4, String p5, String p6, String p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p3 = 0;
        }
        if ((p8 & 2) != 0) {
            p4 = 0;
        }
        if ((p8 & 4) != 0) {
            p5 = 0;
        }
        if ((p8 & 8) != 0) {
            p6 = 0;
        }
        int v5_1;
        int v7_1;
        int v6_1;
        int v4_1;
        if ((p8 & 16) == 0) {
            v7_1 = p4;
            v4_1 = p5;
            v5_1 = p6;
            v6_1 = p7;
        } else {
            v7_1 = p4;
            v4_1 = p5;
            v5_1 = p6;
            v6_1 = 0;
        }
        this(p3, v4_1, v5_1, v6_1, v7_1);
        return;
    }

    public CallRecordQueryForm(String p1, String p2, String p3, String p4, Integer p5)
    {
        this.a = p1;
        this.b = p5;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.data.remote.dto.CallRecordQueryForm)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordQueryForm) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordQueryForm) p5).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordQueryForm) p5).c)) {
                            if (z4.j.a(this.d, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordQueryForm) p5).d)) {
                                if (z4.j.a(this.e, ((com.yunke.aivoicerecorder.data.remote.dto.CallRecordQueryForm) p5).e)) {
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
        int v1_8;
        int v0 = 0;
        int v1_0 = this.a;
        if (v1_0 != 0) {
            v1_8 = v1_0.hashCode();
        } else {
            v1_8 = 0;
        }
        int v2_0;
        int v1_9 = (v1_8 * 31);
        int v2_5 = this.b;
        if (v2_5 != 0) {
            v2_0 = v2_5.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v1_2 = ((v1_9 + v2_0) * 31);
        int v2_1 = this.c;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v1_4 = ((v1_2 + v2_2) * 31);
        int v2_3 = this.d;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v1_6 = ((v1_4 + v2_4) * 31);
        String v3_1 = this.e;
        if (v3_1 != null) {
            v0 = v3_1.hashCode();
        }
        return (v1_6 + v0);
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("CallRecordQueryForm(userId=");
        v0_1.append(this.a);
        v0_1.append(", page=");
        v0_1.append(this.b);
        v0_1.append(", lastConnectTimeStart=");
        R.Z.w(v0_1, this.c, ", lastConnectTimeEnd=", this.d, ", searchPhone=");
        return R.Z.r(v0_1, this.e, ")");
    }
}
