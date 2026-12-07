package com.yunke.api.home;
public final class g {
    public static final com.yunke.api.home.g a;

    static g()
    {
        com.yunke.api.home.g.a = new com.yunke.api.home.g();
        return;
    }

    private g()
    {
        return;
    }

    public final boolean a()
    {
        return com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c().getBoolean("home_enable_voice_pause", 0);
    }

    public final void b(boolean p2)
    {
        com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c().putBoolean("home_enable_voice_pause", p2);
        return;
    }
}
