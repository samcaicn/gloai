package com.yunke.api.home;
public final class h {
    public static final com.yunke.api.home.h a;

    static h()
    {
        com.yunke.api.home.h.a = new com.yunke.api.home.h();
        return;
    }

    private h()
    {
        return;
    }

    public final boolean a()
    {
        return com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c().getBoolean("home_wx_auto_start", 0);
    }

    public final void b(boolean p2)
    {
        com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c().putBoolean("home_wx_auto_start", p2);
        return;
    }
}
