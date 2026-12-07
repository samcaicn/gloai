package com.yunke.tts;
public final class InterruptResult$Companion {

    private InterruptResult$Companion()
    {
        return;
    }

    public synthetic InterruptResult$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic com.yunke.tts.InterruptResult success$default(com.yunke.tts.InterruptResult$Companion p1, boolean p2, boolean p3, boolean p4, long p5, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p2 = 0;
        }
        if ((p7 & 2) != 0) {
            p3 = 0;
        }
        if ((p7 & 4) != 0) {
            p4 = 0;
        }
        if ((p7 & 8) != 0) {
            p5 = 0;
        }
        return p1.success(p2, p3, p4, p5);
    }

    public final com.yunke.tts.InterruptResult failure(Throwable p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "error");
        return new com.yunke.tts.InterruptResult(0, 0, 0, 0, 0, p11, 30, 0);
    }

    public final com.yunke.tts.InterruptResult success(boolean p11, boolean p12, boolean p13, long p14)
    {
        return new com.yunke.tts.InterruptResult(1, p11, p12, p13, p14, 0, 32, 0);
    }
}
