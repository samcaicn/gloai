package com.yunke.material.ui;
public final enum class a$a extends java.lang.Enum {
    public static final enum com.yunke.material.ui.a$a a;
    public static final enum com.yunke.material.ui.a$a b;
    private static final synthetic com.yunke.material.ui.a$a[] c;

    static a$a()
    {
        com.yunke.material.ui.a$a.a = new com.yunke.material.ui.a$a("MASS_SEND_FIRNEDS", 0);
        com.yunke.material.ui.a$a.b = new com.yunke.material.ui.a$a("MASS_SEND_GROUP", 1);
        com.yunke.material.ui.a$a.c = com.yunke.material.ui.a$a.a();
        return;
    }

    private a$a(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static synthetic com.yunke.material.ui.a$a[] a()
    {
        return new com.yunke.material.ui.a$a[] {com.yunke.material.ui.a$a.a, com.yunke.material.ui.a$a.b});
    }

    public static com.yunke.material.ui.a$a valueOf(String p1)
    {
        return ((com.yunke.material.ui.a$a) Enum.valueOf(com.yunke.material.ui.a$a, p1));
    }

    public static com.yunke.material.ui.a$a[] values()
    {
        return ((com.yunke.material.ui.a$a[]) com.yunke.material.ui.a$a.c.clone());
    }
}
