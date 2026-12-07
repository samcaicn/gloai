package com.yunke.material;
public final enum class j0 extends java.lang.Enum {
    public static final enum com.yunke.material.j0 c;
    public static final enum com.yunke.material.j0 d;
    public static final enum com.yunke.material.j0 e;
    public static final enum com.yunke.material.j0 f;
    private static final synthetic com.yunke.material.j0[] g;
    private int a;
    private String b;

    static j0()
    {
        com.yunke.material.j0.c = new com.yunke.material.j0("STATUS_UNKBOW", 0, -1, "");
        com.yunke.material.j0.d = new com.yunke.material.j0("STATUS_WAIT", 1, 1, "审核中");
        com.yunke.material.j0.e = new com.yunke.material.j0("STATUS_PASS", 2, 2, "审核通过");
        com.yunke.material.j0.f = new com.yunke.material.j0("STATUS_DENY", 3, 3, "审核失败");
        com.yunke.material.j0.g = com.yunke.material.j0.a();
        return;
    }

    private j0(String p1, int p2, int p3, String p4)
    {
        super(p1, p2);
        super.a = p3;
        super.b = p4;
        return;
    }

    private static synthetic com.yunke.material.j0[] a()
    {
        return new com.yunke.material.j0[] {com.yunke.material.j0.c, com.yunke.material.j0.d, com.yunke.material.j0.e, com.yunke.material.j0.f});
    }

    public static com.yunke.material.j0 d(int p5)
    {
        com.yunke.material.j0[] v0 = com.yunke.material.j0.values();
        int v2 = 0;
        while (v2 < v0.length) {
            com.yunke.material.j0 v3 = v0[v2];
            if (v3.b() != p5) {
                v2++;
            } else {
                return v3;
            }
        }
        return com.yunke.material.j0.c;
    }

    public static com.yunke.material.j0 valueOf(String p1)
    {
        return ((com.yunke.material.j0) Enum.valueOf(com.yunke.material.j0, p1));
    }

    public static com.yunke.material.j0[] values()
    {
        return ((com.yunke.material.j0[]) com.yunke.material.j0.g.clone());
    }

    public int b()
    {
        return this.a;
    }

    public String c()
    {
        return this.b;
    }

    public void e(int p1)
    {
        this.a = p1;
        return;
    }

    public void f(String p1)
    {
        this.b = p1;
        return;
    }
}
