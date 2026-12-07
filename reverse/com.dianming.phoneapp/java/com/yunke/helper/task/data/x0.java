package com.yunke.helper.task.data;
public class x0 {
    private static int a;
    private static java.util.List b;
    private static java.util.Map c;
    private static String d;
    private static String e;
    private static String f;
    private static String g;
    private static String h;

    public x0()
    {
        return;
    }

    public static void a(String p1)
    {
        com.yunke.helper.task.data.x0.b.add(p1);
        return;
    }

    public static java.util.Map b()
    {
        return com.yunke.helper.task.data.x0.c;
    }

    public static int c()
    {
        return com.yunke.helper.task.data.x0.a;
    }

    private static void d()
    {
        com.yunke.helper.task.data.x0.b = new java.util.ArrayList();
        java.io.File[] v0_4 = new java.io.File("/storage/emulated/0/Pictures/WeiXin");
        if ((v0_4.exists()) && (v0_4.listFiles() != null)) {
            v0_4.listFiles();
            java.io.File[] v0_2 = v0_4.listFiles();
            int v1_1 = v0_2.length;
            int v2 = 0;
            while (v2 < v1_1) {
                String v3_0 = v0_2[v2];
                v3_0.getAbsolutePath();
                com.yunke.helper.task.data.x0.b.add(v3_0.getAbsolutePath());
                v2++;
            }
        }
        return;
    }

    public static String e()
    {
        return com.yunke.helper.task.data.x0.h;
    }

    public static String f()
    {
        return com.yunke.helper.task.data.x0.f;
    }

    public static String g()
    {
        return com.yunke.helper.task.data.x0.d;
    }

    public static String h()
    {
        return com.yunke.helper.task.data.x0.e;
    }

    public static String i()
    {
        return com.yunke.helper.task.data.x0.g;
    }

    public static boolean j(String p1)
    {
        return com.yunke.helper.task.data.x0.b.contains(p1);
    }

    public static void k()
    {
        com.yunke.helper.task.data.x0.a = 0;
        com.yunke.helper.task.data.x0.d();
        com.yunke.helper.task.data.x0.c = new java.util.HashMap();
        return;
    }

    public static void l(int p0)
    {
        com.yunke.helper.task.data.x0.d = "";
        com.yunke.helper.task.data.x0.e = "";
        return;
    }

    public static void m(String p1, String p2)
    {
        com.yunke.helper.task.data.x0.c.put(p1, p2);
        return;
    }

    public static void n()
    {
        com.yunke.helper.task.data.x0.a = (com.yunke.helper.task.data.x0.a + 1);
        return;
    }

    public static void o(String p0)
    {
        com.yunke.helper.task.data.x0.h = p0;
        return;
    }

    public static void p(String p0)
    {
        com.yunke.helper.task.data.x0.f = p0;
        return;
    }

    public static void q(String p0)
    {
        com.yunke.helper.task.data.x0.d = p0;
        return;
    }

    public static void r(String p0)
    {
        com.yunke.helper.task.data.x0.e = p0;
        return;
    }

    public static void s(String p0)
    {
        com.yunke.helper.task.data.x0.g = p0;
        return;
    }
}
