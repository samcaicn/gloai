package com.yunke.helper.task.data;
public class g0 {
    private static java.util.concurrent.LinkedBlockingQueue a;
    private static String b;
    private static String c;
    private static String d;
    private static String e;
    private static String f;
    private static boolean g;
    private static boolean h;
    private static boolean i;
    private static boolean j;
    private static int k;

    static g0()
    {
        com.yunke.helper.task.data.g0.a = new java.util.concurrent.LinkedBlockingQueue();
        return;
    }

    public g0()
    {
        return;
    }

    public static String a()
    {
        return ((String) com.yunke.helper.task.data.g0.a.poll());
    }

    public static String b()
    {
        return com.yunke.helper.task.data.g0.b;
    }

    public static int c()
    {
        return com.yunke.helper.task.data.g0.a.size();
    }

    public static String d()
    {
        return com.yunke.helper.task.data.g0.d;
    }

    public static String e()
    {
        return com.yunke.helper.task.data.g0.c;
    }

    public static String f()
    {
        return com.yunke.helper.task.data.g0.e;
    }

    public static int g()
    {
        return com.yunke.helper.task.data.g0.k;
    }

    public static String h()
    {
        return com.yunke.helper.task.data.g0.f;
    }

    public static boolean i()
    {
        return com.yunke.helper.task.data.g0.j;
    }

    public static boolean j()
    {
        return com.yunke.helper.task.data.g0.g;
    }

    public static boolean k()
    {
        return com.yunke.helper.task.data.g0.i;
    }

    public static boolean l()
    {
        return com.yunke.helper.task.data.g0.h;
    }

    public static void m(String p1, int p2, String p3, String p4, String p5, String p6, boolean p7)
    {
        java.util.concurrent.LinkedBlockingQueue v0_1 = new java.util.concurrent.LinkedBlockingQueue();
        com.yunke.helper.task.data.g0.a = v0_1;
        v0_1.add(p3);
        com.yunke.helper.task.data.g0.a.add(p4);
        com.yunke.helper.task.data.g0.e = p3;
        com.yunke.helper.task.data.g0.f = p4;
        com.yunke.helper.task.data.g0.g = 0;
        com.yunke.helper.task.data.g0.i = 0;
        com.yunke.helper.task.data.g0.h = 0;
        com.yunke.helper.task.data.g0.b = p1;
        com.yunke.helper.task.data.g0.k = p2;
        com.yunke.helper.task.data.g0.c = p5;
        com.yunke.helper.task.data.g0.d = p6;
        com.yunke.helper.task.data.g0.j = p7;
        return;
    }

    public static void n(boolean p0)
    {
        com.yunke.helper.task.data.g0.g = p0;
        return;
    }

    public static void o(String p0)
    {
        com.yunke.helper.task.data.g0.b = p0;
        return;
    }

    public static void p(String p0)
    {
        com.yunke.helper.task.data.g0.d = p0;
        return;
    }

    public static void q(boolean p0)
    {
        com.yunke.helper.task.data.g0.i = p0;
        return;
    }

    public static void r(boolean p0)
    {
        com.yunke.helper.task.data.g0.h = p0;
        return;
    }
}
