package com.yunke.helper.task.data;
public class u0 {
    private static String a;
    private static int b;
    private static String c;
    private static String d;
    private static String e;
    private static java.util.List f;
    private static String g;
    private static java.util.List h;
    private static int i;
    private static int j;
    private static boolean k;
    private static boolean l;
    private static String m;

    public u0()
    {
        return;
    }

    public static void a()
    {
        com.yunke.helper.task.data.u0.i = (com.yunke.helper.task.data.u0.i + 1);
        return;
    }

    public static void b(String p1)
    {
        com.yunke.helper.task.data.u0.f.add(p1);
        return;
    }

    public static int c()
    {
        return com.yunke.helper.task.data.u0.h.size();
    }

    public static int d()
    {
        return com.yunke.helper.task.data.u0.i;
    }

    public static String e()
    {
        return com.yunke.helper.task.data.u0.c;
    }

    public static int f()
    {
        return com.yunke.helper.task.data.u0.b;
    }

    public static String g()
    {
        return com.yunke.helper.task.data.u0.e;
    }

    public static int h()
    {
        return com.yunke.helper.task.data.u0.j;
    }

    public static String i()
    {
        return com.yunke.helper.task.data.u0.d;
    }

    public static String j()
    {
        return com.yunke.helper.task.data.u0.a;
    }

    public static java.util.List k()
    {
        return com.yunke.helper.task.data.u0.f;
    }

    public static String l()
    {
        return com.yunke.helper.task.data.u0.m;
    }

    public static String m()
    {
        return com.yunke.helper.task.data.u0.g;
    }

    public static boolean n(String p4)
    {
        java.util.Iterator v0_1 = com.yunke.helper.task.data.u0.h.iterator();
        while (v0_1.hasNext()) {
            boolean v1_0 = ((String) v0_1.next());
            if (!"1".equals(com.yunke.helper.task.data.u0.g)) {
                if (p4.contains(v1_0)) {
                    return 1;
                }
            } else {
                if (p4.equals(v1_0)) {
                    return 1;
                }
            }
        }
        return 0;
    }

    public static boolean o(String p1)
    {
        return (com.yunke.helper.task.data.u0.f.contains(p1) ^ 1);
    }

    public static boolean p()
    {
        return com.yunke.helper.task.data.u0.k;
    }

    public static boolean q()
    {
        return com.yunke.helper.task.data.u0.l;
    }

    public static void r(int p0, String p1, String p2, String p3, boolean p4)
    {
        com.yunke.helper.task.data.u0.b = p0;
        com.yunke.helper.task.data.u0.c = p1;
        com.yunke.helper.task.data.u0.f = new java.util.ArrayList();
        com.yunke.helper.task.data.u0.g = p2;
        com.yunke.helper.task.data.u0.h = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(p3)) {
            com.yunke.helper.task.data.u0.h.addAll(java.util.Arrays.asList(p3.split(",")));
        }
        com.yunke.helper.task.data.u0.i = 0;
        com.yunke.helper.task.data.u0.l = p4;
        return;
    }

    public static void s(String p0, int p1, String p2, String p3, String p4, int p5, boolean p6, String p7, boolean p8)
    {
        com.yunke.helper.task.data.u0.a = p0;
        com.yunke.helper.task.data.u0.b = p1;
        com.yunke.helper.task.data.u0.c = p2;
        com.yunke.helper.task.data.u0.d = p3;
        com.yunke.helper.task.data.u0.e = p4;
        com.yunke.helper.task.data.u0.j = p5;
        com.yunke.helper.task.data.u0.k = p6;
        if (!android.text.TextUtils.isEmpty(p7)) {
            com.yunke.helper.task.data.u0.m = p7;
        } else {
            com.yunke.helper.task.data.u0.m = "";
        }
        com.yunke.helper.task.data.u0.l = p8;
        return;
    }

    public static void t(String p0)
    {
        com.yunke.helper.task.data.u0.c = p0;
        return;
    }

    public static void u(int p0)
    {
        com.yunke.helper.task.data.u0.b = p0;
        return;
    }

    public static void v(String p0)
    {
        com.yunke.helper.task.data.u0.e = p0;
        return;
    }

    public static void w(String p0)
    {
        com.yunke.helper.task.data.u0.d = p0;
        return;
    }

    public static void x(String p0)
    {
        com.yunke.helper.task.data.u0.a = p0;
        return;
    }
}
