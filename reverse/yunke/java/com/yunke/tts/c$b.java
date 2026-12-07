package com.yunke.tts;
public final class c$b extends com.yunke.tts.c {
    public final Throwable a;

    public c$b(Throwable p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "error");
        super(0);
        super.a = p2;
        return;
    }

    public final Throwable a()
    {
        return this.a;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.tts.c$b)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.tts.c$b) p4).a)) {
                    return 1;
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
        return this.a.hashCode();
    }

    public String toString()
    {
        String v2_1 = this.a;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("Error(error=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
