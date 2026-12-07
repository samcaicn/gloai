package com.yunke.tts;
public final class e {
    public final String a;
    public final com.yunke.tts.PrefixType b;
    public final long c;

    public e(String p2, com.yunke.tts.PrefixType p3, long p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "type");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public synthetic e(String p1, com.yunke.tts.PrefixType p2, long p3, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 2) != 0) {
            p2 = com.yunke.tts.PrefixType.CUSTOM;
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
            if ((p6 instanceof com.yunke.tts.e)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.tts.e) p6).a)) {
                    if (this.b == ((com.yunke.tts.e) p6).b) {
                        if (this.c == ((com.yunke.tts.e) p6).c) {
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
        com.yunke.tts.PrefixType v1 = this.b;
        long v2 = this.c;
        String v5_2 = new StringBuilder;
        v5_2();
        v5_2.append("PrefixConfig(text=");
        v5_2.append(v0_0);
        v5_2.append(", type=");
        v5_2.append(v1);
        v5_2.append(", pauseAfterMs=");
        v5_2.append(v2);
        v5_2.append(")");
        return v5_2.toString();
    }
}
