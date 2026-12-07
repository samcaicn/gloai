package com.yunke.rpa;
public class b {
    private static com.yunke.rpa.b d;
    private final android.app.Application a;
    private final android.content.Context b;
    private com.yunke.rpa.activity.ActivityInfoProvider c;

    protected b(android.app.Application p2)
    {
        this.a = p2;
        m3.b v2_2 = p2.getApplicationContext();
        this.b = v2_2;
        this.c = new com.yunke.rpa.activity.ActivityInfoProvider(v2_2);
        this.b();
        m3.b.b().c(new com.yunke.rpa.b$a(this));
        this.g();
        return;
    }

    static bridge synthetic com.yunke.rpa.activity.ActivityInfoProvider a(com.yunke.rpa.b p0)
    {
        return p0.c;
    }

    private void b()
    {
        com.dianming.phoneapp.MyAccessibilityService.addDelegate(300, this.c);
        return;
    }

    public static com.yunke.rpa.b e()
    {
        return com.yunke.rpa.b.d;
    }

    public static declared_synchronized void f(android.app.Application p2)
    {
        if (com.yunke.rpa.b.d == null) {
            com.yunke.rpa.b.d = new com.yunke.rpa.b(p2);
            return;
        } else {
            return;
        }
    }

    private void g()
    {
        return;
    }

    public android.content.Context c()
    {
        return this.b;
    }

    public com.yunke.rpa.activity.ActivityInfoProvider d()
    {
        return this.c;
    }
}
