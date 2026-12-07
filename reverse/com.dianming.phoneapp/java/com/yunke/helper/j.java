package com.yunke.helper;
public class j {
    private static com.yunke.helper.j f;
    private com.umeng.message.PushAgent a;
    private com.yunke.helper.NetBroadcastReceiver b;
    private boolean c;
    private boolean d;
    private boolean e;

    private j()
    {
        return;
    }

    static bridge synthetic com.umeng.message.PushAgent a(com.yunke.helper.j p0)
    {
        return p0.a;
    }

    public static com.yunke.helper.j c()
    {
        if (com.yunke.helper.j.f == null) {
            com.yunke.helper.j.f = new com.yunke.helper.j();
        }
        return com.yunke.helper.j.f;
    }

    private void k(android.content.Context p3)
    {
        android.content.IntentFilter v0_1 = new android.content.IntentFilter();
        v0_1.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        com.yunke.helper.NetBroadcastReceiver v1_2 = new com.yunke.helper.NetBroadcastReceiver();
        this.b = v1_2;
        p3.registerReceiver(v1_2, v0_1);
        return;
    }

    private void m(android.content.Context p1)
    {
        this.a = com.umeng.message.PushAgent.getInstance(p1);
        return;
    }

    private void n(String p1, String p2, String p3, android.content.Context p4, String p5, String p6, String p7)
    {
        com.yunke.common.net.d.x(p1);
        com.yunke.common.net.d.p(p2);
        com.yunke.common.net.d.w(p3);
        com.yunke.common.net.d.t(p5);
        com.yunke.common.net.d.v(p5);
        com.yunke.common.net.d.s(p6);
        com.yunke.common.net.d.u(p7);
        com.yunke.net.d.b().f(p4, p1, new com.yunke.common.net.a());
        com.yunke.net.d.b().g(0);
        return;
    }

    public String b(String p3)
    {
        if ((p3 == null) || (p3.endsWith("/"))) {
            com.yunke.util.j.a("LogIntercepto", p3);
            return p3;
        } else {
            return p3.concat("/");
        }
    }

    public boolean d()
    {
        return this.c;
    }

    public void e(String p9, String p10, String p11, android.content.Context p12, String p13, String p14, String p15)
    {
        com.yunke.helper.a0 v1_1 = new StringBuilder();
        v1_1.append("-----------Initer=");
        v1_1.append(this.c);
        com.yunke.util.j.c("wxz", v1_1.toString());
        this.n(this.b(p9), p10, p11, p12, p13, p14, p15);
        if (!this.c) {
            this.c = 1;
            com.yunke.common.i.a().e(p12, -75, new com.yunke.helper.j$a(this), com.yunke.helper.utils.k.f());
            com.yunke.helper.a0.n().x(p12, new com.yunke.helper.c0());
            this.m(p12);
            this.k(p12);
            return;
        } else {
            return;
        }
    }

    public void f(android.content.Context p5)
    {
        com.yunke.util.j.c("wxz", "------initAppModule");
        com.yunke.net.d.b().g(0);
        com.yunke.common.i.a().e(p5, -75, new com.yunke.helper.j$a(this), com.yunke.helper.utils.k.f());
        com.yunke.helper.a0.n().x(p5, new com.yunke.helper.c0());
        return;
    }

    public void g(String p10, android.content.Context p11)
    {
        if (!this.c) {
            this.c = 1;
            this.n(p10, "", "", p11, "", "", "");
            com.yunke.common.i.a().e(p11, -75, new com.yunke.helper.j$a(this), com.yunke.helper.utils.k.f());
            com.yunke.helper.a0.n().x(p11, new com.yunke.helper.c0());
            this.m(p11);
            return;
        } else {
            return;
        }
    }

    public boolean h()
    {
        if ((!this.e) && (this.d)) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean i()
    {
        return this.e;
    }

    public boolean j()
    {
        return this.d;
    }

    public void l(boolean p1, boolean p2)
    {
        this.d = p1;
        this.e = p2;
        return;
    }
}
