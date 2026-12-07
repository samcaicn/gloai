package com.yunke.earphonehub;
public final class HubAvailability$Companion {

    private HubAvailability$Companion()
    {
        return;
    }

    public synthetic HubAvailability$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic com.yunke.earphonehub.HubAvailability allUnavailable$default(com.yunke.earphonehub.HubAvailability$Companion p0, int p1, long p2, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = android.os.SystemClock.elapsedRealtime();
        }
        return p0.allUnavailable(p1, p2);
    }

    public final com.yunke.earphonehub.HubAvailability allUnavailable(int p16, long p17)
    {
        com.yunke.earphonehub.CapabilityStatus v8 = com.yunke.earphonehub.CapabilityStatus$Companion.unavailable$default(com.yunke.earphonehub.CapabilityStatus.Companion, p16, 0, p17, 2, 0);
        return new com.yunke.earphonehub.HubAvailability(v8, v8, v8, v8, v8, 0, 0);
    }
}
