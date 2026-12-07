package com.yunke.aivoicerecorder.data.remote.dto;
public final class OssStsData {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public OssStsData(String p1, String p2, String p3, String p4, String p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        return;
    }

    public synthetic OssStsData(String p2, String p3, String p4, String p5, String p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = 0;
        }
        if ((p7 & 2) != 0) {
            p3 = 0;
        }
        if ((p7 & 4) != 0) {
            p4 = 0;
        }
        if ((p7 & 8) != 0) {
            p5 = 0;
        }
        if ((p7 & 16) != 0) {
            p6 = 0;
        }
        this(p2, p3, p4, p5, p6);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.data.remote.dto.OssStsData)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.data.remote.dto.OssStsData) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.data.remote.dto.OssStsData) p5).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.data.remote.dto.OssStsData) p5).c)) {
                            if (z4.j.a(this.d, ((com.yunke.aivoicerecorder.data.remote.dto.OssStsData) p5).d)) {
                                if (z4.j.a(this.e, ((com.yunke.aivoicerecorder.data.remote.dto.OssStsData) p5).e)) {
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
        StringBuilder v0_1 = R.Z.t("OssStsData(accessKeyId=", this.a, ", accessKeySecret=", this.b, ", securityToken=");
        R.Z.w(v0_1, this.c, ", token=", this.d, ", expiration=");
        return R.Z.r(v0_1, this.e, ")");
    }
}
