package com.yunke.tts;
public final class TextSegmenter$d {
    public final String a;
    public final long b;
    public final long c;
    public final float d;

    public TextSegmenter$d(String p2, long p3, long p5, float p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "word");
        this.a = p2;
        this.b = p3;
        this.c = p5;
        this.d = p7;
        return;
    }

    public final long a()
    {
        return this.c;
    }

    public final long b()
    {
        return this.b;
    }

    public final String c()
    {
        return this.a;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.tts.TextSegmenter$d)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.tts.TextSegmenter$d) p8).a)) {
                    if (this.b == ((com.yunke.tts.TextSegmenter$d) p8).b) {
                        if (this.c == ((com.yunke.tts.TextSegmenter$d) p8).c) {
                            if (Float.compare(this.d, ((com.yunke.tts.TextSegmenter$d) p8).d) == 0) {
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

    public int hashCode()
    {
        return ((((((this.a.hashCode() * 31) + Long.hashCode(this.b)) * 31) + Long.hashCode(this.c)) * 31) + Float.hashCode(this.d));
    }

    public String toString()
    {
        String v0_0 = this.a;
        long v1 = this.b;
        long v3 = this.c;
        String v7_3 = this.d;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("WordTimestamp(word=");
        v5_1.append(v0_0);
        v5_1.append(", startTimeMs=");
        v5_1.append(v1);
        v5_1.append(", endTimeMs=");
        v5_1.append(v3);
        v5_1.append(", confidence=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }
}
