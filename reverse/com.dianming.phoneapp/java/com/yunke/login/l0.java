package com.yunke.login;
public class l0 implements com.yunke.common.i$a {
    private static final com.yunke.login.l0 c;
    private com.yunke.login.l0$b a;
    private android.content.Context b;

    static l0()
    {
        com.yunke.login.l0.c = new com.yunke.login.l0();
        return;
    }

    public l0()
    {
        return;
    }

    public static com.yunke.login.l0 A()
    {
        return com.yunke.login.l0.c;
    }

    public static com.yunke.login.l0$b B()
    {
        return com.yunke.login.l0.c.a;
    }

    public static com.yunke.common.net.entity.APPUser C()
    {
        return com.yunke.login.m1.a();
    }

    public static com.yunke.common.net.entity.APPUser D()
    {
        return com.yunke.login.m1.b();
    }

    public static void I(com.yunke.common.net.entity.APPUser p0)
    {
        com.yunke.login.m1.d(p0);
        return;
    }

    private void J(android.content.Context p4)
    {
        com.yunke.net.d.b().f(p4, "http://ykphone.yunkecn.com/", new com.yunke.common.net.a());
        com.yunke.net.d.b().g(0);
        com.yunke.view.n.c().a(new com.yunke.login.l0$a(this));
        return;
    }

    static bridge synthetic android.content.Context w(com.yunke.login.l0 p0)
    {
        return p0.b;
    }

    public void E(android.app.Activity p2)
    {
        if (this.x()) {
            com.yunke.common.utils.t.e("已有企业");
            return;
        } else {
            p2.startActivity(com.yunke.login.BIndCompanyActivity.X(p2, 2));
            return;
        }
    }

    public void F(android.app.Activity p2)
    {
        if (this.x()) {
            com.yunke.common.utils.t.e("已有企业");
            return;
        } else {
            p2.startActivity(com.yunke.login.ChangeCompanyActivity.X(p2, 1));
            return;
        }
    }

    public void G(android.content.Context p1, com.yunke.login.l0$b p2)
    {
        this.J(p1);
        this.H(p1, p2);
        return;
    }

    public void H(android.content.Context p2, com.yunke.login.l0$b p3)
    {
        com.yunke.common.i.a().f(p2, this);
        this.a = p3;
        this.b = p2;
        com.yunke.login.m1.c(p2);
        return;
    }

    public android.content.Context a()
    {
        return this.b;
    }

    public String b()
    {
        return 0;
    }

    public void c()
    {
        return;
    }

    public void d(String p1)
    {
        com.yunke.common.utils.t.e(p1);
        return;
    }

    public String e()
    {
        return 0;
    }

    public String f()
    {
        return 0;
    }

    public void g()
    {
        return;
    }

    public void h(android.app.Activity p2)
    {
        com.yunke.util.j.c("wxz", "准备 go home in login module");
        return;
    }

    public void i()
    {
        return;
    }

    public boolean j()
    {
        return this.a.addImeiHeader();
    }

    public String k()
    {
        return "";
    }

    public String l()
    {
        return this.a.provideLoginType();
    }

    public void m(android.app.Activity p1)
    {
        return;
    }

    public String n()
    {
        return 0;
    }

    public String o()
    {
        return "";
    }

    public String p()
    {
        return 0;
    }

    public boolean q()
    {
        return 0;
    }

    public String r()
    {
        return 0;
    }

    public void s(android.app.Activity p1)
    {
        return;
    }

    public void t(android.app.Activity p1)
    {
        return;
    }

    public void u(android.content.Context p1)
    {
        return;
    }

    public void v()
    {
        return;
    }

    public boolean x()
    {
        return com.yunke.login.ChangeCompanyActivity.V();
    }

    public void y(android.app.Activity p2)
    {
        if (com.yunke.login.m1.b() != null) {
            com.yunke.login.l0.B().loginOk(p2);
            return;
        } else {
            com.yunke.login.CodeLoginActivity.U(p2);
            return;
        }
    }

    public void z()
    {
        com.yunke.login.m1.d(0);
        return;
    }
}
