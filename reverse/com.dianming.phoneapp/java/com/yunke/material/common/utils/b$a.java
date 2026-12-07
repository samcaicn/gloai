package com.yunke.material.common.utils;
public final enum class b$a extends java.lang.Enum {
    public static final enum com.yunke.material.common.utils.b$a a;
    public static final enum com.yunke.material.common.utils.b$a b;
    public static final enum com.yunke.material.common.utils.b$a c;
    private static final synthetic com.yunke.material.common.utils.b$a[] d;

    static b$a()
    {
        com.yunke.material.common.utils.b$a.a = new com.yunke.material.common.utils.b$a("ALL", 0);
        com.yunke.material.common.utils.b$a.b = new com.yunke.material.common.utils.b$a("WORD", 1);
        com.yunke.material.common.utils.b$a.c = new com.yunke.material.common.utils.b$a("FIRST", 2);
        com.yunke.material.common.utils.b$a.d = com.yunke.material.common.utils.b$a.a();
        return;
    }

    private b$a(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static synthetic com.yunke.material.common.utils.b$a[] a()
    {
        return new com.yunke.material.common.utils.b$a[] {com.yunke.material.common.utils.b$a.a, com.yunke.material.common.utils.b$a.b, com.yunke.material.common.utils.b$a.c});
    }

    public static com.yunke.material.common.utils.b$a valueOf(String p1)
    {
        return ((com.yunke.material.common.utils.b$a) Enum.valueOf(com.yunke.material.common.utils.b$a, p1));
    }

    public static com.yunke.material.common.utils.b$a[] values()
    {
        return ((com.yunke.material.common.utils.b$a[]) com.yunke.material.common.utils.b$a.d.clone());
    }
}
