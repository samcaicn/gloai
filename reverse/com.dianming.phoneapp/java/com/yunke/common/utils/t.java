package com.yunke.common.utils;
public class t {

    public t()
    {
        return;
    }

    public static void a(android.content.Context p1, int p2)
    {
        android.widget.Toast.makeText(p1, p2, 0).show();
        return;
    }

    public static void b(android.content.Context p1, CharSequence p2)
    {
        android.widget.Toast.makeText(p1, p2, 0).show();
        return;
    }

    public static void c(android.view.View p0, int p1)
    {
        com.yunke.common.utils.t.a(p0.getContext(), p1);
        return;
    }

    public static void d(android.view.View p0, CharSequence p1)
    {
        com.yunke.common.utils.t.b(p0.getContext(), p1);
        return;
    }

    public static void e(String p2)
    {
        android.widget.Toast.makeText(com.yunke.common.i.c().a(), p2, 0).show();
        return;
    }
}
