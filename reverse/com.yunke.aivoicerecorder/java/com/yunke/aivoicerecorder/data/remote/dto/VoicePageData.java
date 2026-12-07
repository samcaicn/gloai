package com.yunke.aivoicerecorder.data.remote.dto;
public final class VoicePageData {
    public final Integer a;
    public final Long b;
    public final Long c;
    public final Long d;
    public final Integer e;
    public final Integer f;
    public final java.util.List g;
    public final java.util.List h;

    public VoicePageData(Integer p1, Long p2, Long p3, Long p4, Integer p5, Integer p6, java.util.List p7, java.util.List p8)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        return;
    }

    public synthetic VoicePageData(Integer p2, Long p3, Long p4, Long p5, Integer p6, Integer p7, java.util.List p8, java.util.List p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 1) != 0) {
            p2 = 0;
        }
        if ((p10 & 2) != 0) {
            p3 = 0;
        }
        if ((p10 & 4) != 0) {
            p4 = 0;
        }
        if ((p10 & 8) != 0) {
            p5 = 0;
        }
        if ((p10 & 16) != 0) {
            p6 = 0;
        }
        if ((p10 & 32) != 0) {
            p7 = 0;
        }
        if ((p10 & 64) != 0) {
            p8 = 0;
        }
        if ((p10 & 128) != 0) {
            p9 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.data.remote.dto.VoicePageData)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.data.remote.dto.VoicePageData) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.data.remote.dto.VoicePageData) p5).b)) {
                        if (z4.j.a(this.c, ((com.yunke.aivoicerecorder.data.remote.dto.VoicePageData) p5).c)) {
                            if (z4.j.a(this.d, ((com.yunke.aivoicerecorder.data.remote.dto.VoicePageData) p5).d)) {
                                if (z4.j.a(this.e, ((com.yunke.aivoicerecorder.data.remote.dto.VoicePageData) p5).e)) {
                                    if (z4.j.a(this.f, ((com.yunke.aivoicerecorder.data.remote.dto.VoicePageData) p5).f)) {
                                        if (z4.j.a(this.g, ((com.yunke.aivoicerecorder.data.remote.dto.VoicePageData) p5).g)) {
                                            if (z4.j.a(this.h, ((com.yunke.aivoicerecorder.data.remote.dto.VoicePageData) p5).h)) {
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
        int v1_15 = (v1_9 * 31);
        int v2_11 = this.b;
        if (v2_11 != 0) {
            v2_0 = v2_11.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v1_2 = ((v1_15 + v2_0) * 31);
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
        int v2_10;
        int v1_11 = ((v1_8 + v2_8) * 31);
        int v2_9 = this.g;
        if (v2_9 != 0) {
            v2_10 = v2_9.hashCode();
        } else {
            v2_10 = 0;
        }
        int v1_13 = ((v1_11 + v2_10) * 31);
        java.util.List v3_1 = this.h;
        if (v3_1 != null) {
            v0 = v3_1.hashCode();
        }
        return (v1_13 + v0);
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("VoicePageData(pageNum=");
        v0_1.append(this.a);
        v0_1.append(", total=");
        v0_1.append(this.b);
        v0_1.append(", totalCount=");
        v0_1.append(this.c);
        v0_1.append(", pages=");
        v0_1.append(this.d);
        v0_1.append(", pageIndex=");
        v0_1.append(this.e);
        v0_1.append(", pageSize=");
        v0_1.append(this.f);
        v0_1.append(", page=");
        v0_1.append(this.g);
        v0_1.append(", voices=");
        v0_1.append(this.h);
        v0_1.append(")");
        return v0_1.toString();
    }
}
