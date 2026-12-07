package com.yunke.material.common.utils;
public final enum class d extends java.lang.Enum {
    public static final enum com.yunke.material.common.utils.d b;
    private static final synthetic com.yunke.material.common.utils.d[] c;
    private final long a;

    static d()
    {
        com.yunke.material.common.utils.d.b = new com.yunke.material.common.utils.d("REQUEST_MATERIAL_LABLE_MIN_INTERVAL", 0, 10000);
        com.yunke.material.common.utils.d.c = com.yunke.material.common.utils.d.a();
        return;
    }

    private d(String p1, int p2, long p3)
    {
        super(p1, p2);
        super.a = p3;
        return;
    }

    private static synthetic com.yunke.material.common.utils.d[] a()
    {
        return new com.yunke.material.common.utils.d[] {com.yunke.material.common.utils.d.b});
    }

    public static com.yunke.material.common.utils.d valueOf(String p1)
    {
        return ((com.yunke.material.common.utils.d) Enum.valueOf(com.yunke.material.common.utils.d, p1));
    }

    public static com.yunke.material.common.utils.d[] values()
    {
        return ((com.yunke.material.common.utils.d[]) com.yunke.material.common.utils.d.c.clone());
    }

    public long b()
    {
        return this.a;
    }
}
