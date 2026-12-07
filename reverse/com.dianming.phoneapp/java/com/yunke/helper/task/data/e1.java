package com.yunke.helper.task.data;
public class e1 {
    private static int a;
    private static int b;
    private static boolean c;
    private static String d;

    public e1()
    {
        return;
    }

    public static void a()
    {
        com.yunke.helper.task.data.e1.b = (com.yunke.helper.task.data.e1.b + 1);
        return;
    }

    public static boolean b()
    {
        int v0_0 = com.yunke.helper.task.data.e1.b;
        if (v0_0 < com.yunke.helper.task.data.e1.a) {
            com.yunke.helper.task.data.e1.b = (v0_0 + 1);
            return 0;
        } else {
            return 1;
        }
    }

    public static int c()
    {
        return com.yunke.helper.task.data.e1.b;
    }

    public static String d()
    {
        return com.yunke.helper.task.data.e1.d;
    }

    public static boolean e()
    {
        return com.yunke.helper.task.data.e1.c;
    }

    public static void f(int p0)
    {
        com.yunke.helper.task.data.e1.a = p0;
        com.yunke.helper.task.data.e1.c = 0;
        com.yunke.helper.task.data.e1.b = 0;
        return;
    }

    public static void g(int p0, String p1)
    {
        com.yunke.helper.task.data.e1.f(p0);
        com.yunke.helper.task.data.e1.d = p1;
        return;
    }

    public static void h(boolean p0)
    {
        com.yunke.helper.task.data.e1.c = p0;
        return;
    }
}
