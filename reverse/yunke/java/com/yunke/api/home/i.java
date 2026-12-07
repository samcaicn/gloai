package com.yunke.api.home;
public final class i {
    public static final com.yunke.api.home.i a;

    static i()
    {
        com.yunke.api.home.i.a = new com.yunke.api.home.i();
        return;
    }

    private i()
    {
        return;
    }

    public final boolean a()
    {
        return com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c().getBoolean("home_wx_landscape_start", 0);
    }

    public final void b(boolean p2)
    {
        com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c().putBoolean("home_wx_landscape_start", p2);
        return;
    }
}
