package com.yunke.material;
public class f0 {
    private static final com.yunke.material.f0 c;
    private com.yunke.material.g0 a;
    private com.tencent.mm.opensdk.openapi.IWXAPI b;

    static f0()
    {
        com.yunke.material.f0.c = new com.yunke.material.f0();
        return;
    }

    private f0()
    {
        return;
    }

    private void a(android.content.Context p1)
    {
        com.liulishuo.filedownloader.w.q(p1);
        return;
    }

    public static com.yunke.material.f0 b()
    {
        return com.yunke.material.f0.c;
    }

    private void g(android.content.Context p2)
    {
        java.io.File v2_3 = new java.io.File(com.yunke.material.f.x);
        if (!v2_3.exists()) {
            v2_3.mkdirs();
        }
        java.io.File v2_7 = new java.io.File(com.yunke.material.f.y);
        if (!v2_7.exists()) {
            v2_7.mkdirs();
        }
        java.io.File v2_2 = new java.io.File(com.yunke.material.f.B);
        if (!v2_2.exists()) {
            v2_2.mkdirs();
        }
        java.io.File v2_5 = new java.io.File(com.yunke.material.f.C);
        if (!v2_5.exists()) {
            v2_5.mkdirs();
        }
        return;
    }

    public com.yunke.material.g0 c()
    {
        return this.a;
    }

    public com.tencent.mm.opensdk.openapi.IWXAPI d()
    {
        return this.b;
    }

    public void e(android.content.Context p1, com.yunke.material.g0 p2)
    {
        this.a = p2;
        this.f(p1);
        return;
    }

    public void f(android.content.Context p1)
    {
        this.g(p1);
        this.a(p1);
        return;
    }
}
