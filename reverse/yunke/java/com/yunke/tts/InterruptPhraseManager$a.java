package com.yunke.tts;
public final class InterruptPhraseManager$a {
    public final String a;
    public final String b;
    public final long c;

    public InterruptPhraseManager$a(String p2, String p3, long p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "displayName");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public final String a()
    {
        return this.b;
    }

    public final long b()
    {
        return this.c;
    }

    public final String c()
    {
        return this.a;
    }

    public boolean equals(Object p6)
    {
        if (this != p6) {
            if ((p6 instanceof com.yunke.tts.InterruptPhraseManager$a)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.tts.InterruptPhraseManager$a) p6).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.tts.InterruptPhraseManager$a) p6).b)) {
                        if (this.c == ((com.yunke.tts.InterruptPhraseManager$a) p6).c) {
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
        String v1 = this.b;
        long v2 = this.c;
        String v5_2 = new StringBuilder;
        v5_2();
        v5_2.append("PresetPhrase(text=");
        v5_2.append(v0_0);
        v5_2.append(", displayName=");
        v5_2.append(v1);
        v5_2.append(", pauseDurationMs=");
        v5_2.append(v2);
        v5_2.append(")");
        return v5_2.toString();
    }
}
