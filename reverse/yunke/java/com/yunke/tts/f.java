package com.yunke.tts;
public final class f {
    public final String a;
    public final com.yunke.tts.SuffixType b;
    public final long c;

    public f(String p2, com.yunke.tts.SuffixType p3, long p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "type");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public synthetic f(String p1, com.yunke.tts.SuffixType p2, long p3, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 2) != 0) {
            p2 = com.yunke.tts.SuffixType.CUSTOM;
        }
        if ((p5 & 4) != 0) {
            p3 = 300;
        }
        this(p1, p2, p3);
        return;
    }

    public final long a()
    {
        return this.c;
    }

    public final String b()
    {
        return this.a;
    }

    public boolean equals(Object p6)
    {
        if (this != p6) {
            if ((p6 instanceof com.yunke.tts.f)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.tts.f) p6).a)) {
                    if (this.b == ((com.yunke.tts.f) p6).b) {
                        if (this.c == ((com.yunke.tts.f) p6).c) {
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
        return ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + Long.hashCode(this.c));
    }

    public String toString()
    {
        String v0_0 = this.a;
        com.yunke.tts.SuffixType v1 = this.b;
        long v2 = this.c;
        String v5_2 = new StringBuilder;
        v5_2();
        v5_2.append("SuffixConfig(text=");
        v5_2.append(v0_0);
        v5_2.append(", type=");
        v5_2.append(v1);
        v5_2.append(", pauseBeforeMs=");
        v5_2.append(v2);
        v5_2.append(")");
        return v5_2.toString();
    }
}
