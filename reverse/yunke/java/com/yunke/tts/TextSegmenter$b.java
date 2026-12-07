package com.yunke.tts;
public final class TextSegmenter$b {
    public final String a;
    public final String b;
    public final com.yunke.tts.TextSegmenter$SegmentType c;
    public final int d;
    public final int e;
    public final java.util.List f;
    public final int g;
    public final int h;
    public final boolean i;

    public TextSegmenter$b(String p2, String p3, com.yunke.tts.TextSegmenter$SegmentType p4, int p5, int p6, java.util.List p7, int p8, int p9, boolean p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "breakPoints");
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

    public synthetic TextSegmenter$b(String p2, String p3, com.yunke.tts.TextSegmenter$SegmentType p4, int p5, int p6, java.util.List p7, int p8, int p9, boolean p10, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
        if ((p11 & 128) != 0) {
            p9 = 0;
        }
        if ((p11 & 256) != 0) {
            p10 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    public static synthetic com.yunke.tts.TextSegmenter$b b(com.yunke.tts.TextSegmenter$b p0, String p1, String p2, com.yunke.tts.TextSegmenter$SegmentType p3, int p4, int p5, java.util.List p6, int p7, int p8, boolean p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p10 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p10 & 32) != 0) {
            p6 = p0.f;
        }
        if ((p10 & 64) != 0) {
            p7 = p0.g;
        }
        if ((p10 & 128) != 0) {
            p8 = p0.h;
        }
        if ((p10 & 256) != 0) {
            p9 = p0.i;
        }
        return p0.a(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public final com.yunke.tts.TextSegmenter$b a(String p11, String p12, com.yunke.tts.TextSegmenter$SegmentType p13, int p14, int p15, java.util.List p16, int p17, int p18, boolean p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "breakPoints");
        return new com.yunke.tts.TextSegmenter$b(p11, p12, p13, p14, p15, p16, p17, p18, p19);
    }

    public final java.util.List c()
    {
        return this.f;
    }

    public final String d()
    {
        return this.a;
    }

    public final String e()
    {
        return this.b;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.tts.TextSegmenter$b)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.tts.TextSegmenter$b) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.tts.TextSegmenter$b) p5).b)) {
                        if (this.c == ((com.yunke.tts.TextSegmenter$b) p5).c) {
                            if (this.d == ((com.yunke.tts.TextSegmenter$b) p5).d) {
                                if (this.e == ((com.yunke.tts.TextSegmenter$b) p5).e) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.tts.TextSegmenter$b) p5).f)) {
                                        if (this.g == ((com.yunke.tts.TextSegmenter$b) p5).g) {
                                            if (this.h == ((com.yunke.tts.TextSegmenter$b) p5).h) {
                                                if (this.i == ((com.yunke.tts.TextSegmenter$b) p5).i) {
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

    public final com.yunke.tts.TextSegmenter$SegmentType f()
    {
        return this.c;
    }

    public final boolean g()
    {
        return this.i;
    }

    public int hashCode()
    {
        return ((((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + Integer.hashCode(this.d)) * 31) + Integer.hashCode(this.e)) * 31) + this.f.hashCode()) * 31) + Integer.hashCode(this.g)) * 31) + Integer.hashCode(this.h)) * 31) + Boolean.hashCode(this.i));
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        com.yunke.tts.TextSegmenter$SegmentType v2 = this.c;
        int v3 = this.d;
        int v4 = this.e;
        java.util.List v5 = this.f;
        int v6 = this.g;
        int v7 = this.h;
        String v10_3 = this.i;
        StringBuilder v8_0 = new StringBuilder();
        v8_0.append("Segment(id=");
        v8_0.append(v0_0);
        v8_0.append(", text=");
        v8_0.append(v1);
        v8_0.append(", type=");
        v8_0.append(v2);
        v8_0.append(", startIndex=");
        v8_0.append(v3);
        v8_0.append(", endIndex=");
        v8_0.append(v4);
        v8_0.append(", breakPoints=");
        v8_0.append(v5);
        v8_0.append(", sequenceIndex=");
        v8_0.append(v6);
        v8_0.append(", paragraphIndex=");
        v8_0.append(v7);
        v8_0.append(", isParagraphEnd=");
        v8_0.append(v10_3);
        v8_0.append(")");
        return v8_0.toString();
    }
}
