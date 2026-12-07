package com.yunke.common.module;
public final enum class PatchStatus extends java.lang.Enum {
    public static final enum com.yunke.common.module.PatchStatus a;
    public static final enum com.yunke.common.module.PatchStatus b;
    public static final enum com.yunke.common.module.PatchStatus c;
    public static final enum com.yunke.common.module.PatchStatus d;
    private static final synthetic com.yunke.common.module.PatchStatus[] e;

    static PatchStatus()
    {
        com.yunke.common.module.PatchStatus.a = new com.yunke.common.module.PatchStatus("NOT_DOWNLOADED", 0);
        com.yunke.common.module.PatchStatus.b = new com.yunke.common.module.PatchStatus("DOWNLOADED", 1);
        com.yunke.common.module.PatchStatus.c = new com.yunke.common.module.PatchStatus("LOADED", 2);
        com.yunke.common.module.PatchStatus.d = new com.yunke.common.module.PatchStatus("ACTIVATED", 3);
        com.yunke.common.module.PatchStatus.e = com.yunke.common.module.PatchStatus.a();
        return;
    }

    private PatchStatus(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.common.module.PatchStatus[] a()
    {
        return new com.yunke.common.module.PatchStatus[] {com.yunke.common.module.PatchStatus.a, com.yunke.common.module.PatchStatus.b, com.yunke.common.module.PatchStatus.c, com.yunke.common.module.PatchStatus.d});
    }

    public static com.yunke.common.module.PatchStatus valueOf(String p1)
    {
        return ((com.yunke.common.module.PatchStatus) Enum.valueOf(com.yunke.common.module.PatchStatus, p1));
    }

    public static com.yunke.common.module.PatchStatus[] values()
    {
        return ((com.yunke.common.module.PatchStatus[]) com.yunke.common.module.PatchStatus.e.clone());
    }
}
