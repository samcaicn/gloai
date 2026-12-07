package com.yunke.helper.task.data;
public class v {
    private static java.util.LinkedList a;
    private static String b;
    private static String c;
    private static int d;
    private static int e;
    private static java.util.List f;
    private static boolean g;
    private static String h;
    private static boolean i;
    private static boolean j;
    private static int k;
    private static java.util.List l;
    private static int m;
    private static int n;
    private static String o;
    private static boolean p;
    private static int q;
    private static String r;

    static v()
    {
        com.yunke.helper.task.data.v.a = new java.util.LinkedList();
        return;
    }

    public v()
    {
        return;
    }

    public static void A(String p0)
    {
        com.yunke.helper.task.data.v.h = p0;
        return;
    }

    public static void B(java.util.List p0)
    {
        com.yunke.helper.task.data.v.f = p0;
        return;
    }

    public static void C(boolean p0)
    {
        com.yunke.helper.task.data.v.p = p0;
        return;
    }

    public static void D(String p0)
    {
        com.yunke.helper.task.data.v.c = p0;
        return;
    }

    public static void E(boolean p0)
    {
        com.yunke.helper.task.data.v.i = p0;
        if (p0 == 0) {
            com.yunke.helper.task.data.v.q = 0;
        }
        return;
    }

    public static void F(boolean p0)
    {
        com.yunke.helper.task.data.v.j = p0;
        return;
    }

    public static void a()
    {
        com.yunke.helper.task.data.v.k = (com.yunke.helper.task.data.v.k + 1);
        com.yunke.helper.task.data.v.e = (com.yunke.helper.task.data.v.e - 1);
        return;
    }

    public static void b()
    {
        com.yunke.helper.task.data.v.j = 0;
        return;
    }

    public static int c()
    {
        return com.yunke.helper.task.data.v.e;
    }

    public static int d()
    {
        return com.yunke.helper.task.data.v.d;
    }

    public static String e()
    {
        return com.yunke.helper.task.data.v.r;
    }

    public static String f()
    {
        return com.yunke.helper.task.data.v.b;
    }

    public static String g()
    {
        return com.yunke.helper.task.data.v.o;
    }

    public static int h()
    {
        if (com.yunke.helper.task.data.v.n <= 0) {
            return 100;
        } else {
            return ((new java.util.Random().nextInt(((com.yunke.helper.task.data.v.n - com.yunke.helper.task.data.v.m) + 1)) + com.yunke.helper.task.data.v.m) * 1000);
        }
    }

    public static String i()
    {
        String v0_2 = ((String) com.yunke.helper.task.data.v.a.poll());
        com.yunke.helper.task.data.v.h = v0_2;
        return v0_2;
    }

    public static String j()
    {
        return com.yunke.helper.task.data.v.h;
    }

    public static int k()
    {
        return com.yunke.helper.task.data.v.k;
    }

    public static java.util.List l()
    {
        return com.yunke.helper.task.data.v.f;
    }

    public static java.util.LinkedList m()
    {
        return com.yunke.helper.task.data.v.a;
    }

    public static String n()
    {
        return com.yunke.helper.task.data.v.c;
    }

    public static boolean o()
    {
        int v0_0 = com.yunke.helper.task.data.v.q;
        if (v0_0 > 3) {
            return 1;
        } else {
            com.yunke.helper.task.data.v.q = (v0_0 + 1);
            return 0;
        }
    }

    public static boolean p()
    {
        return com.yunke.helper.task.data.v.g;
    }

    public static boolean q()
    {
        return com.yunke.helper.task.data.v.p;
    }

    public static boolean r()
    {
        return com.yunke.helper.task.data.v.i;
    }

    public static boolean s()
    {
        return com.yunke.helper.task.data.v.j;
    }

    public static void t(java.util.List p5, String p6, String p7, int p8, int p9, boolean p10, java.util.List p11, boolean p12, int p13, int p14, String p15)
    {
        if (com.yunke.helper.task.data.v.a == null) {
            com.yunke.helper.task.data.v.a = new java.util.LinkedList();
        }
        com.yunke.helper.task.data.v.a.clear();
        com.yunke.helper.task.data.v.l = new java.util.ArrayList();
        if (p9 > 1) {
            java.util.LinkedList v2_0 = (p9 - 1);
            int v3_0 = p5.subList(0, v2_0);
            java.util.Objects.toString(v3_0);
            com.yunke.helper.task.data.v.l.addAll(v3_0);
            p5 = p5.subList(v2_0, p5.size());
            java.util.Objects.toString(p5);
        }
        if (p5 != null) {
            com.yunke.helper.task.data.v.a.addAll(p5);
        }
        com.yunke.helper.task.data.v.b = p6;
        com.yunke.helper.task.data.v.c = p7;
        com.yunke.helper.task.data.v.e = p8;
        com.yunke.helper.task.data.v.d = p9;
        com.yunke.helper.task.data.v.g = p10;
        com.yunke.helper.task.data.v.h = "";
        com.yunke.helper.task.data.v.f = p11;
        com.yunke.helper.task.data.v.i = 0;
        com.yunke.helper.task.data.v.j = 0;
        com.yunke.helper.task.data.v.k = 0;
        if (p12) {
            if (p13 <= 0) {
                p13 = 1;
            }
            com.yunke.helper.task.data.v.m = p13;
            com.yunke.helper.task.data.v.n = p14;
        } else {
            com.yunke.helper.task.data.v.m = 1;
            com.yunke.helper.task.data.v.n = 10;
        }
        com.yunke.helper.task.data.v.o = p15;
        com.yunke.helper.task.data.v.p = 0;
        com.yunke.helper.task.data.v.q = 0;
        com.yunke.helper.task.data.v.r = "";
        return;
    }

    public static void u()
    {
        com.yunke.helper.task.data.v.e = (com.yunke.helper.task.data.v.e - 1);
        return;
    }

    public static void v(int p0)
    {
        com.yunke.helper.task.data.v.e = p0;
        return;
    }

    public static void w(int p0)
    {
        com.yunke.helper.task.data.v.d = p0;
        return;
    }

    public static void x(String p0)
    {
        com.yunke.helper.task.data.v.r = p0;
        return;
    }

    public static void y(String p0)
    {
        com.yunke.helper.task.data.v.b = p0;
        return;
    }

    public static void z(boolean p0)
    {
        com.yunke.helper.task.data.v.g = p0;
        return;
    }
}
