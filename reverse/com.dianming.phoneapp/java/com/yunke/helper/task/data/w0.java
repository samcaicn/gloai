package com.yunke.helper.task.data;
public class w0 {
    private static java.util.List a;
    private static String b;
    private static boolean c;
    private static int d;
    private static int e;

    public w0()
    {
        return;
    }

    public static java.util.List a()
    {
        return com.yunke.helper.task.data.w0.a;
    }

    public static int b()
    {
        return com.yunke.helper.task.data.w0.e;
    }

    public static String c()
    {
        com.yunke.helper.task.data.w0.d = (com.yunke.helper.task.data.w0.d + 1);
        return ((String) com.yunke.helper.task.data.w0.a.remove(0));
    }

    public static String d()
    {
        return com.yunke.helper.task.data.w0.b;
    }

    public static int e()
    {
        return com.yunke.helper.task.data.w0.d;
    }

    public static boolean f()
    {
        return com.yunke.helper.task.data.w0.c;
    }

    public static void g(java.util.List p1, String p2)
    {
        com.yunke.helper.task.data.w0.e = p1.size();
        com.yunke.helper.task.data.w0.a = p1;
        com.yunke.helper.task.data.w0.b = p2;
        com.yunke.helper.task.data.w0.c = 0;
        com.yunke.helper.task.data.w0.d = 0;
        return;
    }

    public static void h(java.util.List p0)
    {
        com.yunke.helper.task.data.w0.a = p0;
        return;
    }

    public static void i(boolean p0)
    {
        com.yunke.helper.task.data.w0.c = p0;
        return;
    }
}
