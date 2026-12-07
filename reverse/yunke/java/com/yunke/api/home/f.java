package com.yunke.api.home;
public final class f {
    public static final com.yunke.api.home.f a;

    static f()
    {
        com.yunke.api.home.f.a = new com.yunke.api.home.f();
        return;
    }

    private f()
    {
        return;
    }

    public final boolean a()
    {
        return com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c().getBoolean("home_violation_auto_stop", 1);
    }

    public final void b(boolean p2)
    {
        com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c().putBoolean("home_violation_auto_stop", p2);
        return;
    }
}
