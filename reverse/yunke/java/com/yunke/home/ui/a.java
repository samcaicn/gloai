package com.yunke.home.ui;
public final class a {
    public static final com.yunke.home.ui.a a;
    public static e1.g b;
    public static android.os.CountDownTimer c;

    static a()
    {
        com.yunke.home.ui.a.a = new com.yunke.home.ui.a();
        return;
    }

    private a()
    {
        return;
    }

    public static final synthetic void a(android.os.CountDownTimer p0)
    {
        com.yunke.home.ui.a.c = p0;
        return;
    }

    public final void b()
    {
        e1.g.i("task_time");
        e1.g.E("task_time");
        com.yunke.home.ui.a.b = 0;
        android.os.CountDownTimer v0 = com.yunke.home.ui.a.c;
        if (v0 != null) {
            v0.cancel();
        }
        com.yunke.home.ui.a.c = 0;
        return;
    }
}
