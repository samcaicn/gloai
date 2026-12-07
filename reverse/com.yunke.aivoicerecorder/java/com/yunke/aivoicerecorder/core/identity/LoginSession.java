package com.yunke.aivoicerecorder.core.identity;
public final class LoginSession {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public LoginSession(String p2, String p3, String p4, String p5, String p6, String p7, String p8)
    {
        z4.j.f("userId", p2);
        z4.j.f("companyCode", p3);
        z4.j.f("token", p4);
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        return;
    }

    public synthetic LoginSession(String p2, String p3, String p4, String p5, String p6, String p7, String p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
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

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.core.identity.LoginSession)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.core.identity.LoginSession) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.core.identity.LoginSession) p5).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.core.identity.LoginSession) p5).c)) {
                            if (z4.j.a(this.d, ((com.yunke.aivoicerecorder.core.identity.LoginSession) p5).d)) {
                                if (z4.j.a(this.e, ((com.yunke.aivoicerecorder.core.identity.LoginSession) p5).e)) {
                                    if (z4.j.a(this.f, ((com.yunke.aivoicerecorder.core.identity.LoginSession) p5).f)) {
                                        if (z4.j.a(this.g, ((com.yunke.aivoicerecorder.core.identity.LoginSession) p5).g)) {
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
        int v3_1;
        int v0_1 = A.u.a(A.u.a((this.a.hashCode() * 31), 31, this.b), 31, this.c);
        int v2_0 = 0;
        int v3_0 = this.d;
        if (v3_0 != 0) {
            v3_1 = v3_0.hashCode();
        } else {
            v3_1 = 0;
        }
        int v3_3;
        int v0_3 = ((v0_1 + v3_1) * 31);
        int v3_2 = this.e;
        if (v3_2 != 0) {
            v3_3 = v3_2.hashCode();
        } else {
            v3_3 = 0;
        }
        int v3_5;
        int v0_6 = ((v0_3 + v3_3) * 31);
        int v3_4 = this.f;
        if (v3_4 != 0) {
            v3_5 = v3_4.hashCode();
        } else {
            v3_5 = 0;
        }
        int v0_8 = ((v0_6 + v3_5) * 31);
        String v4_1 = this.g;
        if (v4_1 != null) {
            v2_0 = v4_1.hashCode();
        }
        return (v0_8 + v2_0);
    }

    public final String toString()
    {
        StringBuilder v0_1 = R.Z.t("LoginSession(userId=", this.a, ", companyCode=", this.b, ", token=");
        R.Z.w(v0_1, this.c, ", userName=", this.d, ", phone=");
        R.Z.w(v0_1, this.e, ", headUrl=", this.f, ", companyName=");
        return R.Z.r(v0_1, this.g, ")");
    }
}
