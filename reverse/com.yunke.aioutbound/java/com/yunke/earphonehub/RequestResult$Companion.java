package com.yunke.earphonehub;
public final class RequestResult$Companion {

    private RequestResult$Companion()
    {
        return;
    }

    public synthetic RequestResult$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic com.yunke.earphonehub.RequestResult error$default(com.yunke.earphonehub.RequestResult$Companion p0, int p1, com.yunke.earphonehub.HubAvailability p2, String p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = com.yunke.earphonehub.HubReason.INSTANCE.defaultMessage(p1);
        }
        return p0.error(p1, p2, p3);
    }

    public static synthetic com.yunke.earphonehub.RequestResult ok$default(com.yunke.earphonehub.RequestResult$Companion p0, com.yunke.earphonehub.HubAvailability p1, int p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.ok(p1, p2);
    }

    public static synthetic com.yunke.earphonehub.RequestResult rejected$default(com.yunke.earphonehub.RequestResult$Companion p0, int p1, com.yunke.earphonehub.HubAvailability p2, String p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = com.yunke.earphonehub.HubReason.INSTANCE.defaultMessage(p1);
        }
        return p0.rejected(p1, p2, p3);
    }

    public final com.yunke.earphonehub.RequestResult error(int p2, com.yunke.earphonehub.HubAvailability p3, String p4)
    {
        p3.getClass();
        p4.getClass();
        this = new com.yunke.earphonehub.RequestResult;
        this(3, p2, p4, p3);
        return this;
    }

    public final com.yunke.earphonehub.RequestResult ok(com.yunke.earphonehub.HubAvailability p3, int p4)
    {
        p3.getClass();
        this = new com.yunke.earphonehub.RequestResult;
        this(p4, 0, "", p3);
        return this;
    }

    public final com.yunke.earphonehub.RequestResult rejected(int p2, com.yunke.earphonehub.HubAvailability p3, String p4)
    {
        p3.getClass();
        p4.getClass();
        this = new com.yunke.earphonehub.RequestResult;
        this(2, p2, p4, p3);
        return this;
    }
}
