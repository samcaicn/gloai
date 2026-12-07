package com.yunke.helper.task.data;
public class f1 {
    public static int a = 0;
    public static long b = 1;
    public static String c = "";
    public static String d = "";

    static f1()
    {
        return;
    }

    public f1()
    {
        return;
    }

    public static String a()
    {
        return com.yunke.helper.task.data.f1.c;
    }

    public static String b()
    {
        return com.yunke.helper.task.data.f1.d;
    }

    public static long c()
    {
        return com.yunke.helper.task.data.f1.b;
    }

    public static int d()
    {
        return com.yunke.helper.task.data.f1.a;
    }

    public static void f(String p0)
    {
        com.yunke.helper.task.data.f1.c = p0;
        return;
    }

    public static void g(String p0)
    {
        com.yunke.helper.task.data.f1.d = p0;
        return;
    }

    public static void h(long p0)
    {
        com.yunke.helper.task.data.f1.b = p0;
        return;
    }

    public static void i(int p0)
    {
        com.yunke.helper.task.data.f1.a = p0;
        return;
    }

    public void e()
    {
        com.yunke.helper.task.data.f1.a = 0;
        com.yunke.helper.task.data.f1.b = 1;
        com.yunke.helper.task.data.f1.c = "";
        com.yunke.helper.task.data.f1.d = "";
        return;
    }
}
