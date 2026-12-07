package com.yunke.earphonehub;
public final class CapabilityStatus$Companion {

    private CapabilityStatus$Companion()
    {
        return;
    }

    public synthetic CapabilityStatus$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic com.yunke.earphonehub.CapabilityStatus available$default(com.yunke.earphonehub.CapabilityStatus$Companion p0, long p1, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = android.os.SystemClock.elapsedRealtime();
        }
        return p0.available(p1);
    }

    public static synthetic com.yunke.earphonehub.CapabilityStatus busy$default(com.yunke.earphonehub.CapabilityStatus$Companion p0, int p1, String p2, long p3, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = com.yunke.earphonehub.HubReason.INSTANCE.defaultMessage(p1);
        }
        if ((p5 & 4) != 0) {
            p3 = android.os.SystemClock.elapsedRealtime();
        }
        return p0.busy(p1, p2, p3);
    }

    public static synthetic com.yunke.earphonehub.CapabilityStatus unavailable$default(com.yunke.earphonehub.CapabilityStatus$Companion p0, int p1, String p2, long p3, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = com.yunke.earphonehub.HubReason.INSTANCE.defaultMessage(p1);
        }
        if ((p5 & 4) != 0) {
            p3 = android.os.SystemClock.elapsedRealtime();
        }
        return p0.unavailable(p1, p2, p3);
    }

    public final com.yunke.earphonehub.CapabilityStatus available(long p7)
    {
        return new com.yunke.earphonehub.CapabilityStatus(0, 0, "", p7);
    }

    public final com.yunke.earphonehub.CapabilityStatus busy(int p7, String p8, long p9)
    {
        p8.getClass();
        return new com.yunke.earphonehub.CapabilityStatus(1, p7, p8, p9);
    }

    public final com.yunke.earphonehub.CapabilityStatus unavailable(int p7, String p8, long p9)
    {
        p8.getClass();
        return new com.yunke.earphonehub.CapabilityStatus(2, p7, p8, p9);
    }
}
