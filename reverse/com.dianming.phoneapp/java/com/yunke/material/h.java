package com.yunke.material;
public class h {
    private static com.yunke.material.h f;
    private String a;
    private String b;
    private String c;
    private int d;
    long e;

    public h()
    {
        return;
    }

    static bridge synthetic String a(com.yunke.material.h p0)
    {
        return p0.c;
    }

    static bridge synthetic String b(com.yunke.material.h p0)
    {
        return p0.b;
    }

    static bridge synthetic int c(com.yunke.material.h p0)
    {
        return p0.d;
    }

    static bridge synthetic String d(com.yunke.material.h p0)
    {
        return p0.a;
    }

    public static com.yunke.material.h f()
    {
        com.yunke.material.h v0_0 = com.yunke.material.h.f;
        if (v0_0 == null) {
            v0_0 = new com.yunke.material.h();
            com.yunke.material.h.f = v0_0;
        }
        return v0_0;
    }

    private void j(String p2)
    {
        com.liulishuo.filedownloader.w.i().f(p2).Q(i3.d.c(p2)).L(new com.yunke.material.h$a(this)).r("Range").start();
        return;
    }

    public com.yunke.material.h e(String p1)
    {
        this.c = p1;
        return this;
    }

    public com.yunke.material.h g(String p1)
    {
        this.b = p1;
        return this;
    }

    public com.yunke.material.h h(int p1)
    {
        this.d = p1;
        return this;
    }

    public void i()
    {
        this.j(this.a);
        return;
    }

    public com.yunke.material.h k(String p1)
    {
        this.a = p1;
        return this;
    }
}
