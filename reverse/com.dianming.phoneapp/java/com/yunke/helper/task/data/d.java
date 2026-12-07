package com.yunke.helper.task.data;
public class d {
    private static boolean a;
    private static java.util.LinkedList b;
    private static String c;
    private static int d;
    private static boolean e;
    private static java.util.List f;
    private static String g;
    private static boolean h;
    private static boolean i;

    static d()
    {
        com.yunke.helper.task.data.d.b = new java.util.LinkedList();
        return;
    }

    public d()
    {
        return;
    }

    public static void a(String p1)
    {
        com.yunke.helper.task.data.d.f.add(p1);
        return;
    }

    public static void b()
    {
        com.yunke.helper.task.data.d.d = 9;
        return;
    }

    public static String c()
    {
        if (com.yunke.helper.task.data.d.c == null) {
            com.yunke.helper.task.data.d.c = ((String) com.yunke.helper.task.data.d.b.poll());
        }
        return com.yunke.helper.task.data.d.c;
    }

    public static boolean d()
    {
        int v0_3 = ((String) com.yunke.helper.task.data.d.b.poll());
        com.yunke.helper.task.data.d.c = v0_3;
        if ((v0_3 == 0) || (android.text.TextUtils.isEmpty(v0_3))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static int e()
    {
        return com.yunke.helper.task.data.d.d;
    }

    public static java.util.LinkedList f()
    {
        return com.yunke.helper.task.data.d.b;
    }

    public static String g()
    {
        return com.yunke.helper.task.data.d.g;
    }

    public static boolean h()
    {
        return com.yunke.helper.task.data.d.a;
    }

    public static boolean i(String p1)
    {
        java.util.LinkedList v0_0 = com.yunke.helper.task.data.d.b;
        if ((v0_0 == null) || ((v0_0.isEmpty()) || (!com.yunke.helper.task.data.d.b.contains(p1)))) {
            return 0;
        } else {
            com.yunke.helper.task.data.d.b.remove(p1);
            return 1;
        }
    }

    public static boolean j()
    {
        return com.yunke.helper.task.data.d.i;
    }

    public static boolean k()
    {
        return com.yunke.helper.task.data.d.e;
    }

    public static boolean l(String p1)
    {
        java.util.LinkedList v0_0 = com.yunke.helper.task.data.d.b;
        if ((v0_0 == null) || (v0_0.isEmpty())) {
            return 0;
        } else {
            return com.yunke.helper.task.data.d.b.contains(p1);
        }
    }

    public static boolean m()
    {
        return com.yunke.helper.task.data.d.h;
    }

    public static void n()
    {
        com.yunke.helper.task.data.d.c = 0;
        return;
    }

    public static boolean o(String p1)
    {
        return com.yunke.helper.task.data.d.f.contains(p1);
    }

    public static void p(String p1, String p2)
    {
        com.yunke.helper.task.data.d.a = 1;
        if (com.yunke.helper.task.data.d.b == null) {
            com.yunke.helper.task.data.d.b = new java.util.LinkedList();
        }
        com.yunke.helper.task.data.d.b.clear();
        if (!android.text.TextUtils.isEmpty(p1)) {
            com.yunke.helper.task.data.d.b.addAll(java.util.Arrays.asList(p1.split(",")));
        }
        com.yunke.helper.task.data.d.c = 0;
        com.yunke.helper.task.data.d.d = 9;
        com.yunke.helper.task.data.d.e = 0;
        com.yunke.helper.task.data.d.f = new java.util.ArrayList();
        com.yunke.helper.task.data.d.g = p2;
        com.yunke.helper.task.data.d.h = 0;
        com.yunke.helper.task.data.d.i = 0;
        return;
    }

    public static void q(boolean p0)
    {
        com.yunke.helper.task.data.d.a = p0;
        return;
    }

    public static void r(boolean p0)
    {
        com.yunke.helper.task.data.d.i = p0;
        return;
    }

    public static void s(boolean p0)
    {
        com.yunke.helper.task.data.d.e = p0;
        return;
    }

    public static void t(boolean p0)
    {
        com.yunke.helper.task.data.d.h = p0;
        return;
    }

    public static void u()
    {
        com.yunke.helper.task.data.d.d = (com.yunke.helper.task.data.d.d - 1);
        return;
    }

    public static void v(String p0)
    {
        com.yunke.helper.task.data.d.g = p0;
        return;
    }
}
