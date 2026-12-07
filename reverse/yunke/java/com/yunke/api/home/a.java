package com.yunke.api.home;
public final class a {
    public static final com.yunke.api.home.a a;

    static a()
    {
        com.yunke.api.home.a.a = new com.yunke.api.home.a();
        return;
    }

    private a()
    {
        return;
    }

    public final boolean a()
    {
        return com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c().getBoolean("home_hide_digital_person_pause", 1);
    }

    public final void b(boolean p2)
    {
        com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c().putBoolean("home_hide_digital_person_pause", p2);
        return;
    }
}
