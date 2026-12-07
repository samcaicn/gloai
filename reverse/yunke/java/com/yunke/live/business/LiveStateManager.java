package com.yunke.live.business;
public final class LiveStateManager {
    public static final com.yunke.live.business.LiveStateManager a;
    public static final kotlinx.coroutines.flow.q b;
    public static final kotlinx.coroutines.flow.q c;
    public static boolean d;

    static LiveStateManager()
    {
        com.yunke.live.business.LiveStateManager.a = new com.yunke.live.business.LiveStateManager();
        kotlinx.coroutines.flow.q v0_2 = Boolean.FALSE;
        com.yunke.live.business.LiveStateManager.b = kotlinx.coroutines.flow.z.a(v0_2);
        com.yunke.live.business.LiveStateManager.c = kotlinx.coroutines.flow.z.a(v0_2);
        return;
    }

    private LiveStateManager()
    {
        return;
    }

    public final kotlinx.coroutines.flow.y a()
    {
        return com.yunke.live.business.LiveStateManager.b;
    }

    public final void b()
    {
        com.yunke.live.business.LiveStateManager.b.setValue(Boolean.TRUE);
        l3.c.a.f();
        this.f();
        return;
    }

    public final void c()
    {
        com.yunke.live.business.LiveStateManager.b.setValue(Boolean.FALSE);
        l3.c.a.c();
        this.f();
        return;
    }

    public final void d()
    {
        com.yunke.live.business.LiveStateManager.c.setValue(Boolean.TRUE);
        this.f();
        return;
    }

    public final void e()
    {
        com.yunke.live.business.LiveStateManager.c.setValue(Boolean.FALSE);
        this.f();
        return;
    }

    public final void f()
    {
        if ((!((Boolean) com.yunke.live.business.LiveStateManager.c.getValue()).booleanValue()) && (!((Boolean) com.yunke.live.business.LiveStateManager.b.getValue()).booleanValue())) {
            int v7_3 = 0;
        } else {
            v7_3 = 1;
        }
        if (v7_3 != com.yunke.live.business.LiveStateManager.d) {
            com.yunke.live.business.LiveStateManager.d = v7_3;
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.business.LiveStateManager$processRpaState$1(v7_3, 0), 3, 0);
        }
        return;
    }
}
