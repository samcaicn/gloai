package com.yunke.common.utils;
public final enum class i0 extends java.lang.Enum {
    public static final enum com.yunke.common.utils.i0 b;
    public static final enum com.yunke.common.utils.i0 c;
    private static final synthetic com.yunke.common.utils.i0[] d;
    private final long a;

    static i0()
    {
        com.yunke.common.utils.i0.b = new com.yunke.common.utils.i0("REQUEST_UPDATE_MIN_INTERVAL", 0, 59000);
        com.yunke.common.utils.i0.c = new com.yunke.common.utils.i0("UPDATE_APP_INTERVAL", 1, 3600000);
        com.yunke.common.utils.i0.d = com.yunke.common.utils.i0.a();
        return;
    }

    private i0(String p1, int p2, long p3)
    {
        super(p1, p2);
        super.a = p3;
        return;
    }

    private static synthetic com.yunke.common.utils.i0[] a()
    {
        return new com.yunke.common.utils.i0[] {com.yunke.common.utils.i0.b, com.yunke.common.utils.i0.c});
    }

    public static com.yunke.common.utils.i0 valueOf(String p1)
    {
        return ((com.yunke.common.utils.i0) Enum.valueOf(com.yunke.common.utils.i0, p1));
    }

    public static com.yunke.common.utils.i0[] values()
    {
        return ((com.yunke.common.utils.i0[]) com.yunke.common.utils.i0.d.clone());
    }

    public long b()
    {
        return this.a;
    }
}
