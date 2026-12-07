package com.yunke.aivoicerecorder.domain.model;
public final class TranscriptSegment {
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final String e;
    public final float f;
    public final boolean g;
    public final boolean h;

    public TranscriptSegment(String p2, String p3, long p4, long p6, String p8, float p9, boolean p10, boolean p11)
    {
        z4.j.f("id", p2);
        z4.j.f("speakerName", p3);
        z4.j.f("text", p8);
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p6;
        this.e = p8;
        this.f = p9;
        this.g = p10;
        this.h = p11;
        return;
    }

    public synthetic TranscriptSegment(String p14, String p15, long p16, long p18, String p20, float p21, boolean p22, boolean p23, int p24, kotlin.jvm.internal.DefaultConstructorMarker p25)
    {
        float v10;
        if ((p24 & 32) == 0) {
            v10 = p21;
        } else {
            v10 = 1065353216;
        }
        boolean v11;
        if ((p24 & 64) == 0) {
            v11 = p22;
        } else {
            v11 = 0;
        }
        String v4;
        boolean v12;
        String v9;
        long v5;
        String v3;
        com.yunke.aivoicerecorder.domain.model.TranscriptSegment v2_0;
        long v7;
        if ((p24 & 128) == 0) {
            v12 = p23;
            v2_0 = this;
            v3 = p14;
            v4 = p15;
            v5 = p16;
            v7 = p18;
            v9 = p20;
        } else {
            v12 = 0;
            v3 = p14;
            v4 = p15;
            v5 = p16;
            v7 = p18;
            v9 = p20;
            v2_0 = this;
        }
        v2_0(v3, v4, v5, v7, v9, v10, v11, v12);
        return;
    }

    public final boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.aivoicerecorder.domain.model.TranscriptSegment)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.domain.model.TranscriptSegment) p8).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.domain.model.TranscriptSegment) p8).b)) {
                        if (this.c == ((com.yunke.aivoicerecorder.domain.model.TranscriptSegment) p8).c) {
                            if (this.d == ((com.yunke.aivoicerecorder.domain.model.TranscriptSegment) p8).d) {
                                if (z4.j.a(this.e, ((com.yunke.aivoicerecorder.domain.model.TranscriptSegment) p8).e)) {
                                    if (Float.compare(this.f, ((com.yunke.aivoicerecorder.domain.model.TranscriptSegment) p8).f) == 0) {
                                        if (this.g == ((com.yunke.aivoicerecorder.domain.model.TranscriptSegment) p8).g) {
                                            if (this.h == ((com.yunke.aivoicerecorder.domain.model.TranscriptSegment) p8).h) {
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
        return (Boolean.hashCode(this.h) + R.Z.c(R.Z.b(this.f, A.u.a(R.Z.d(this.d, R.Z.d(this.c, A.u.a((this.a.hashCode() * 31), 31, this.b), 31), 31), 31, this.e), 31), 31, this.g));
    }

    public final String toString()
    {
        StringBuilder v0_1 = R.Z.t("TranscriptSegment(id=", this.a, ", speakerName=", this.b, ", startMs=");
        v0_1.append(this.c);
        v0_1.append(", endMs=");
        v0_1.append(this.d);
        v0_1.append(", text=");
        v0_1.append(this.e);
        v0_1.append(", confidence=");
        v0_1.append(this.f);
        v0_1.append(", needsReview=");
        v0_1.append(this.g);
        v0_1.append(", edited=");
        v0_1.append(this.h);
        v0_1.append(")");
        return v0_1.toString();
    }
}
