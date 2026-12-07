package com.yunke.tts;
public final class TTSSynthesisScheduler$a$d extends com.yunke.tts.TTSSynthesisScheduler$a {
    public final String a;

    public TTSSynthesisScheduler$a$d(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "segmentId");
        super(0);
        super.a = p2;
        return;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.tts.TTSSynthesisScheduler$a$d)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.tts.TTSSynthesisScheduler$a$d) p4).a)) {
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
        v0_1.append("Loading(segmentId=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
