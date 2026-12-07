package com.yunke.tts;
public final class TTSSynthesisScheduler$a$b extends com.yunke.tts.TTSSynthesisScheduler$a {
    public final String a;
    public final Throwable b;

    public TTSSynthesisScheduler$a$b(String p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "segmentId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "error");
        super(0);
        super.a = p2;
        super.b = p3;
        return;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.tts.TTSSynthesisScheduler$a$b)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.tts.TTSSynthesisScheduler$a$b) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.tts.TTSSynthesisScheduler$a$b) p5).b)) {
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
            return 1;
        }
    }

    public int hashCode()
    {
        return ((this.a.hashCode() * 31) + this.b.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v3_1 = this.b;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("Error(segmentId=");
        v1_1.append(v0_0);
        v1_1.append(", error=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
