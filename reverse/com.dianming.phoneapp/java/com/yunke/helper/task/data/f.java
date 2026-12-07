package com.yunke.helper.task.data;
public class f {
    private static boolean a;
    private static boolean b;
    private static int c;
    private static String d;
    private static java.util.List e;
    private static java.util.List f;
    private static String g;

    public f()
    {
        return;
    }

    public static void a(String p1)
    {
        com.yunke.helper.task.data.f.e.add(p1);
        return;
    }

    public static void b(String p1)
    {
        com.yunke.helper.task.data.f.f.add(p1);
        return;
    }

    public static int c()
    {
        return com.yunke.helper.task.data.f.c;
    }

    public static java.util.List d()
    {
        return com.yunke.helper.task.data.f.e;
    }

    public static String e()
    {
        return com.yunke.helper.task.data.f.g;
    }

    public static boolean f(String p1)
    {
        return com.yunke.helper.task.data.f.f.contains(p1);
    }

    public static String g()
    {
        return com.yunke.helper.task.data.f.d;
    }

    public static boolean h(String p3)
    {
        if (com.yunke.helper.task.data.f.b) {
            java.util.Iterator v0_2 = com.yunke.helper.task.data.f.e.iterator();
            while (v0_2.hasNext()) {
                if (((String) v0_2.next()).equals(p3)) {
                    return 0;
                }
            }
            return 1;
        } else {
            return 1;
        }
    }

    public static boolean i()
    {
        return com.yunke.helper.task.data.f.b;
    }

    public static boolean j()
    {
        return com.yunke.helper.task.data.f.a;
    }

    public static void k(int p1, boolean p2, String p3, String p4)
    {
        com.yunke.helper.task.data.f.a = 0;
        com.yunke.helper.task.data.f.c = p1;
        com.yunke.helper.task.data.f.b = p2;
        com.yunke.helper.task.data.f.d = p3;
        com.yunke.helper.task.data.f.f = new java.util.ArrayList();
        com.yunke.helper.task.data.f.e = new java.util.ArrayList();
        com.yunke.helper.task.data.f.g = p4;
        return;
    }

    public static void l(int p0)
    {
        com.yunke.helper.task.data.f.c = p0;
        return;
    }

    public static void m(boolean p0)
    {
        com.yunke.helper.task.data.f.b = p0;
        return;
    }

    public static void n(java.util.List p0)
    {
        com.yunke.helper.task.data.f.e = p0;
        return;
    }

    public static void o(boolean p0)
    {
        com.yunke.helper.task.data.f.a = p0;
        return;
    }

    public static void p(String p0)
    {
        com.yunke.helper.task.data.f.d = p0;
        return;
    }
}
