package com.yunke.material;
public final enum class MaterialLiveDataStatus extends java.lang.Enum {
    public static final enum com.yunke.material.MaterialLiveDataStatus b;
    public static final enum com.yunke.material.MaterialLiveDataStatus c;
    public static final enum com.yunke.material.MaterialLiveDataStatus d;
    public static final enum com.yunke.material.MaterialLiveDataStatus e;
    public static final enum com.yunke.material.MaterialLiveDataStatus f;
    private static final synthetic com.yunke.material.MaterialLiveDataStatus[] g;
    private String a;

    static MaterialLiveDataStatus()
    {
        com.yunke.material.MaterialLiveDataStatus.b = new com.yunke.material.MaterialLiveDataStatus("START", 0);
        com.yunke.material.MaterialLiveDataStatus.c = new com.yunke.material.MaterialLiveDataStatus("SUCCESS", 1);
        com.yunke.material.MaterialLiveDataStatus.d = new com.yunke.material.MaterialLiveDataStatus("ERROR", 2);
        com.yunke.material.MaterialLiveDataStatus.e = new com.yunke.material.MaterialLiveDataStatus("COMPLETE", 3);
        com.yunke.material.MaterialLiveDataStatus.f = new com.yunke.material.MaterialLiveDataStatus("RESET", 4);
        com.yunke.material.MaterialLiveDataStatus.g = com.yunke.material.MaterialLiveDataStatus.a();
        return;
    }

    private MaterialLiveDataStatus(String p1, int p2)
    {
        super(p1, p2);
        super.a = super.toString();
        return;
    }

    private static final synthetic com.yunke.material.MaterialLiveDataStatus[] a()
    {
        return new com.yunke.material.MaterialLiveDataStatus[] {com.yunke.material.MaterialLiveDataStatus.b, com.yunke.material.MaterialLiveDataStatus.c, com.yunke.material.MaterialLiveDataStatus.d, com.yunke.material.MaterialLiveDataStatus.e, com.yunke.material.MaterialLiveDataStatus.f});
    }

    public static synthetic com.yunke.material.MaterialLiveDataStatus d(com.yunke.material.MaterialLiveDataStatus p0, String p1, int p2, Object p3)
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

    public static com.yunke.material.MaterialLiveDataStatus valueOf(String p1)
    {
        return ((com.yunke.material.MaterialLiveDataStatus) Enum.valueOf(com.yunke.material.MaterialLiveDataStatus, p1));
    }

    public static com.yunke.material.MaterialLiveDataStatus[] values()
    {
        return ((com.yunke.material.MaterialLiveDataStatus[]) com.yunke.material.MaterialLiveDataStatus.g.clone());
    }

    public final String b()
    {
        return this.a;
    }

    public final com.yunke.material.MaterialLiveDataStatus c(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "message");
        this.a = p2;
        return this;
    }
}
