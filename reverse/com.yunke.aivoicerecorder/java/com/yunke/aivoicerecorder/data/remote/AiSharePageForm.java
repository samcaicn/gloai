package com.yunke.aivoicerecorder.data.remote;
public final class AiSharePageForm {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final java.util.List h;
    public final java.util.List i;

    public AiSharePageForm(String p2, String p3, String p4, String p5, String p6, String p7, String p8, java.util.List p9, java.util.List p10)
    {
        z4.j.f("recordingId", p2);
        z4.j.f("title", p3);
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        this.h = p9;
        this.i = p10;
        return;
    }

    public synthetic AiSharePageForm(String p2, String p3, String p4, String p5, String p6, String p7, String p8, java.util.List p9, java.util.List p10, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
        if ((p11 & 4) != 0) {
            p4 = 0;
        }
        if ((p11 & 8) != 0) {
            p5 = 0;
        }
        if ((p11 & 16) != 0) {
            p6 = 0;
        }
        if ((p11 & 32) != 0) {
            p7 = 0;
        }
        if ((p11 & 64) != 0) {
            p8 = 0;
        }
        if ((p11 & 128) != 0) {
            p9 = 0;
        }
        if ((p11 & 256) != 0) {
            p10 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.data.remote.AiSharePageForm)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.data.remote.AiSharePageForm) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.data.remote.AiSharePageForm) p5).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.data.remote.AiSharePageForm) p5).c)) {
                            if (z4.j.a(this.d, ((com.yunke.aivoicerecorder.data.remote.AiSharePageForm) p5).d)) {
                                if (z4.j.a(this.e, ((com.yunke.aivoicerecorder.data.remote.AiSharePageForm) p5).e)) {
                                    if (z4.j.a(this.f, ((com.yunke.aivoicerecorder.data.remote.AiSharePageForm) p5).f)) {
                                        if (z4.j.a(this.g, ((com.yunke.aivoicerecorder.data.remote.AiSharePageForm) p5).g)) {
                                            if (z4.j.a(this.h, ((com.yunke.aivoicerecorder.data.remote.AiSharePageForm) p5).h)) {
                                                if (z4.j.a(this.i, ((com.yunke.aivoicerecorder.data.remote.AiSharePageForm) p5).i)) {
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
        int v3_0;
        int v0_16 = A.u.a((this.a.hashCode() * 31), 31, this.b);
        int v2_1 = 0;
        int v3_11 = this.c;
        if (v3_11 != 0) {
            v3_0 = v3_11.hashCode();
        } else {
            v3_0 = 0;
        }
        int v3_2;
        int v0_2 = ((v0_16 + v3_0) * 31);
        int v3_1 = this.d;
        if (v3_1 != 0) {
            v3_2 = v3_1.hashCode();
        } else {
            v3_2 = 0;
        }
        int v3_4;
        int v0_5 = ((v0_2 + v3_2) * 31);
        int v3_3 = this.e;
        if (v3_3 != 0) {
            v3_4 = v3_3.hashCode();
        } else {
            v3_4 = 0;
        }
        int v3_6;
        int v0_7 = ((v0_5 + v3_4) * 31);
        int v3_5 = this.f;
        if (v3_5 != 0) {
            v3_6 = v3_5.hashCode();
        } else {
            v3_6 = 0;
        }
        int v3_8;
        int v0_9 = ((v0_7 + v3_6) * 31);
        int v3_7 = this.g;
        if (v3_7 != 0) {
            v3_8 = v3_7.hashCode();
        } else {
            v3_8 = 0;
        }
        int v3_10;
        int v0_12 = ((v0_9 + v3_8) * 31);
        int v3_9 = this.h;
        if (v3_9 != 0) {
            v3_10 = v3_9.hashCode();
        } else {
            v3_10 = 0;
        }
        int v0_14 = ((v0_12 + v3_10) * 31);
        java.util.List v4_1 = this.i;
        if (v4_1 != null) {
            v2_1 = v4_1.hashCode();
        }
        return (v0_14 + v2_1);
    }

    public final String toString()
    {
        StringBuilder v0_1 = R.Z.t("AiSharePageForm(recordingId=", this.a, ", title=", this.b, ", startTime=");
        R.Z.w(v0_1, this.c, ", duration=", this.d, ", source=");
        R.Z.w(v0_1, this.e, ", minutesUrl=", this.f, ", audioUrl=");
        v0_1.append(this.g);
        v0_1.append(", transcript=");
        v0_1.append(this.h);
        v0_1.append(", chapters=");
        v0_1.append(this.i);
        v0_1.append(")");
        return v0_1.toString();
    }
}
