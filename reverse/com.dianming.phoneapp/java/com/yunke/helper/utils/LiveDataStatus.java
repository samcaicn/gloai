package com.yunke.helper.utils;
public final enum class LiveDataStatus extends java.lang.Enum {
    public static final enum com.yunke.helper.utils.LiveDataStatus b;
    public static final enum com.yunke.helper.utils.LiveDataStatus c;
    public static final enum com.yunke.helper.utils.LiveDataStatus d;
    public static final enum com.yunke.helper.utils.LiveDataStatus e;
    public static final enum com.yunke.helper.utils.LiveDataStatus f;
    private static final synthetic com.yunke.helper.utils.LiveDataStatus[] g;
    private String a;

    static LiveDataStatus()
    {
        com.yunke.helper.utils.LiveDataStatus.b = new com.yunke.helper.utils.LiveDataStatus("START", 0);
        com.yunke.helper.utils.LiveDataStatus.c = new com.yunke.helper.utils.LiveDataStatus("SUCCESS", 1);
        com.yunke.helper.utils.LiveDataStatus.d = new com.yunke.helper.utils.LiveDataStatus("ERROR", 2);
        com.yunke.helper.utils.LiveDataStatus.e = new com.yunke.helper.utils.LiveDataStatus("COMPLETE", 3);
        com.yunke.helper.utils.LiveDataStatus.f = new com.yunke.helper.utils.LiveDataStatus("RESET", 4);
        com.yunke.helper.utils.LiveDataStatus.g = com.yunke.helper.utils.LiveDataStatus.a();
        return;
    }

    private LiveDataStatus(String p1, int p2)
    {
        super(p1, p2);
        super.a = super.toString();
        return;
    }

    private static final synthetic com.yunke.helper.utils.LiveDataStatus[] a()
    {
        return new com.yunke.helper.utils.LiveDataStatus[] {com.yunke.helper.utils.LiveDataStatus.b, com.yunke.helper.utils.LiveDataStatus.c, com.yunke.helper.utils.LiveDataStatus.d, com.yunke.helper.utils.LiveDataStatus.e, com.yunke.helper.utils.LiveDataStatus.f});
    }

    public static synthetic com.yunke.helper.utils.LiveDataStatus d(com.yunke.helper.utils.LiveDataStatus p0, String p1, int p2, Object p3)
    {
        if (p3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setMessage");
        } else {
            if ((p2 & 1) != 0) {
                p1 = "";
            }
            return p0.c(p1);
        }
    }

    public static com.yunke.helper.utils.LiveDataStatus valueOf(String p1)
    {
        return ((com.yunke.helper.utils.LiveDataStatus) Enum.valueOf(com.yunke.helper.utils.LiveDataStatus, p1));
    }

    public static com.yunke.helper.utils.LiveDataStatus[] values()
    {
        return ((com.yunke.helper.utils.LiveDataStatus[]) com.yunke.helper.utils.LiveDataStatus.g.clone());
    }

    public final String b()
    {
        return this.a;
    }

    public final com.yunke.helper.utils.LiveDataStatus c(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "message");
        this.a = p2;
        return this;
    }
}
