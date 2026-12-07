package com.yunke.aivoicerecorder.core.util;
public final class AccountUtils$MdmLoginInfoJson {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final Integer g;

    public AccountUtils$MdmLoginInfoJson(String p1, String p2, String p3, String p4, String p5, String p6, Integer p7)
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

    public synthetic AccountUtils$MdmLoginInfoJson(String p2, String p3, String p4, String p5, String p6, String p7, Integer p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
        if ((p9 & 1) != 0) {
            p2 = 0;
        }
        if ((p9 & 2) != 0) {
            p3 = 0;
        }
        if ((p9 & 4) != 0) {
            p4 = 0;
        }
        if ((p9 & 8) != 0) {
            p5 = 0;
        }
        if ((p9 & 16) != 0) {
            p6 = 0;
        }
        if ((p9 & 32) != 0) {
            p7 = 0;
        }
        if ((p9 & 64) != 0) {
            p8 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public final com.yunke.aivoicerecorder.core.util.AccountUtils$MdmLoginInfoJson copy(String p1, String p2, String p3, String p4, String p5, String p6, Integer p7)
    {
        return new com.yunke.aivoicerecorder.core.util.AccountUtils$MdmLoginInfoJson(p1, p2, p3, p4, p5, p6, p7);
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.core.util.AccountUtils$MdmLoginInfoJson)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.core.util.AccountUtils$MdmLoginInfoJson) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.core.util.AccountUtils$MdmLoginInfoJson) p5).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.core.util.AccountUtils$MdmLoginInfoJson) p5).c)) {
                            if (z4.j.a(this.d, ((com.yunke.aivoicerecorder.core.util.AccountUtils$MdmLoginInfoJson) p5).d)) {
                                if (z4.j.a(this.e, ((com.yunke.aivoicerecorder.core.util.AccountUtils$MdmLoginInfoJson) p5).e)) {
                                    if (z4.j.a(this.f, ((com.yunke.aivoicerecorder.core.util.AccountUtils$MdmLoginInfoJson) p5).f)) {
                                        if (z4.j.a(this.g, ((com.yunke.aivoicerecorder.core.util.AccountUtils$MdmLoginInfoJson) p5).g)) {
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
        int v1_9;
        int v0 = 0;
        int v1_0 = this.a;
        if (v1_0 != 0) {
            v1_9 = v1_0.hashCode();
        } else {
            v1_9 = 0;
        }
        int v2_0;
        int v1_13 = (v1_9 * 31);
        int v2_9 = this.b;
        if (v2_9 != 0) {
            v2_0 = v2_9.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v1_2 = ((v1_13 + v2_0) * 31);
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
        int v2_6;
        int v1_6 = ((v1_4 + v2_4) * 31);
        int v2_5 = this.e;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v1_8 = ((v1_6 + v2_6) * 31);
        int v2_7 = this.f;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v1_11 = ((v1_8 + v2_8) * 31);
        Integer v3_1 = this.g;
        if (v3_1 != null) {
            v0 = v3_1.hashCode();
        }
        return (v1_11 + v0);
    }

    public final String toString()
    {
        StringBuilder v0_1 = R.Z.t("MdmLoginInfoJson(userId=", this.a, ", company=", this.b, ", userCompanyId=");
        R.Z.w(v0_1, this.c, ", name=", this.d, ", phone=");
        R.Z.w(v0_1, this.e, ", token=", this.f, ", userType=");
        v0_1.append(this.g);
        v0_1.append(")");
        return v0_1.toString();
    }
}
