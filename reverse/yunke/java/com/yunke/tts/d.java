package com.yunke.tts;
public final class d {
    public final com.yunke.tts.TTSSynthesisScheduler$c a;
    public final com.yunke.tts.TTSSynthesisScheduler$c b;
    public final com.yunke.tts.TTSSynthesisScheduler$c c;

    public d(com.yunke.tts.TTSSynthesisScheduler$c p2, com.yunke.tts.TTSSynthesisScheduler$c p3, com.yunke.tts.TTSSynthesisScheduler$c p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "mainAudio");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public final com.yunke.tts.TTSSynthesisScheduler$c a()
    {
        return this.b;
    }

    public final com.yunke.tts.TTSSynthesisScheduler$c b()
    {
        return this.a;
    }

    public final com.yunke.tts.TTSSynthesisScheduler$c c()
    {
        return this.c;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.tts.d)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.tts.d) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.tts.d) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.tts.d) p5).c)) {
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
        int v0_4;
        int v0_0 = this.a;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        int v0_2 = (((v0_4 * 31) + this.b.hashCode()) * 31);
        com.yunke.tts.TTSSynthesisScheduler$c v3_1 = this.c;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public String toString()
    {
        String v0_0 = this.a;
        com.yunke.tts.TTSSynthesisScheduler$c v1 = this.b;
        String v4_3 = this.c;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("PreSynthesizedInterrupt(prefixAudio=");
        v2_1.append(v0_0);
        v2_1.append(", mainAudio=");
        v2_1.append(v1);
        v2_1.append(", suffixAudio=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
