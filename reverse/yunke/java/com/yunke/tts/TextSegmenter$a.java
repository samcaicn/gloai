package com.yunke.tts;
public final class TextSegmenter$a {
    public final int a;
    public final com.yunke.tts.TextSegmenter$BreakPointType b;
    public long c;

    public TextSegmenter$a(int p2, com.yunke.tts.TextSegmenter$BreakPointType p3, long p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "type");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public final int a()
    {
        return this.a;
    }

    public boolean equals(Object p6)
    {
        if (this != p6) {
            if ((p6 instanceof com.yunke.tts.TextSegmenter$a)) {
                if (this.a == ((com.yunke.tts.TextSegmenter$a) p6).a) {
                    if (this.b == ((com.yunke.tts.TextSegmenter$a) p6).b) {
                        if (this.c == ((com.yunke.tts.TextSegmenter$a) p6).c) {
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
            return 1;
        }
    }

    public int hashCode()
    {
        return ((((Integer.hashCode(this.a) * 31) + this.b.hashCode()) * 31) + Long.hashCode(this.c));
    }

    public String toString()
    {
        String v0_0 = this.a;
        com.yunke.tts.TextSegmenter$BreakPointType v1 = this.b;
        long v2 = this.c;
        String v5_2 = new StringBuilder;
        v5_2();
        v5_2.append("BreakPoint(position=");
        v5_2.append(v0_0);
        v5_2.append(", type=");
        v5_2.append(v1);
        v5_2.append(", estimatedTimeMs=");
        v5_2.append(v2);
        v5_2.append(")");
        return v5_2.toString();
    }
}
