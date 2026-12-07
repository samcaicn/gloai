package com.yunke.material;
public final enum class i0 extends java.lang.Enum {
    public static final enum com.yunke.material.i0 c;
    public static final enum com.yunke.material.i0 d;
    public static final enum com.yunke.material.i0 e;
    public static final enum com.yunke.material.i0 f;
    private static final synthetic com.yunke.material.i0[] g;
    private int a;
    private String b;

    static i0()
    {
        com.yunke.material.i0.c = new com.yunke.material.i0("TYPE_WECHAT_FRIEND", 0, 1, "微信好友");
        com.yunke.material.i0.d = new com.yunke.material.i0("TYPE_WECHAT_CIRCLE", 1, 2, "朋友圈");
        com.yunke.material.i0.e = new com.yunke.material.i0("TYPE_WEIXIAO_FRIEND", 2, 3, "微销好友");
        com.yunke.material.i0.f = new com.yunke.material.i0("TYPE_WEIXIAO_CIRCLE", 3, 4, "微销朋友圈");
        com.yunke.material.i0.g = com.yunke.material.i0.a();
        return;
    }

    private i0(String p1, int p2, int p3, String p4)
    {
        super(p1, p2);
        super.a = p3;
        super.b = p4;
        return;
    }

    private static synthetic com.yunke.material.i0[] a()
    {
        return new com.yunke.material.i0[] {com.yunke.material.i0.c, com.yunke.material.i0.d, com.yunke.material.i0.e, com.yunke.material.i0.f});
    }

    public static com.yunke.material.i0 valueOf(String p1)
    {
        return ((com.yunke.material.i0) Enum.valueOf(com.yunke.material.i0, p1));
    }

    public static com.yunke.material.i0[] values()
    {
        return ((com.yunke.material.i0[]) com.yunke.material.i0.g.clone());
    }

    public int b()
    {
        return this.a;
    }

    public void c(int p1)
    {
        this.a = p1;
        return;
    }
}
