package com.yunke.helper.task.data;
public class t {
    private static java.util.LinkedList a;
    private static boolean b;
    private static boolean c;
    private static String d;
    private static String e;
    private static int f;
    private static String g;
    private static Long h;
    private static boolean i;

    static t()
    {
        com.yunke.helper.task.data.t.a = new java.util.LinkedList();
        return;
    }

    public t()
    {
        return;
    }

    public static void a()
    {
        com.yunke.helper.task.data.t.b = 0;
        com.yunke.helper.task.data.t.c = 0;
        com.yunke.helper.task.data.t.d = "";
        com.yunke.helper.task.data.t.f = 0;
        com.yunke.helper.task.data.t.g = "";
        return;
    }

    public static Long b()
    {
        return com.yunke.helper.task.data.t.h;
    }

    public static com.yunke.common.net.entity.LzhAddFriendInfo c()
    {
        com.yunke.common.net.entity.LzhAddFriendInfo v0_2 = ((com.yunke.common.net.entity.LzhAddFriendInfo) com.yunke.helper.task.data.t.a.poll());
        if (v0_2 != null) {
            com.yunke.helper.task.data.t.h = v0_2.getId();
        }
        return v0_2;
    }

    public static int d()
    {
        return ((new java.util.Random().nextInt(10) + 1) * 1000);
    }

    public static String e()
    {
        return com.yunke.helper.task.data.t.g;
    }

    public static int f()
    {
        return com.yunke.helper.task.data.t.f;
    }

    public static String g()
    {
        return com.yunke.helper.task.data.t.e;
    }

    public static String h()
    {
        return com.yunke.helper.task.data.t.d;
    }

    public static boolean i()
    {
        return com.yunke.helper.task.data.t.b;
    }

    public static boolean j()
    {
        return com.yunke.helper.task.data.t.c;
    }

    public static boolean k()
    {
        return com.yunke.helper.task.data.t.i;
    }

    public static void l(java.util.List p1)
    {
        if (com.yunke.helper.task.data.t.a == null) {
            com.yunke.helper.task.data.t.a = new java.util.LinkedList();
        }
        com.yunke.helper.task.data.t.a.clear();
        if (p1 != 0) {
            com.yunke.helper.task.data.t.a.addAll(p1);
        }
        com.yunke.helper.task.data.t.b = 0;
        com.yunke.helper.task.data.t.c = 0;
        com.yunke.helper.task.data.t.d = "";
        com.yunke.helper.task.data.t.f = 0;
        com.yunke.helper.task.data.t.g = "";
        com.yunke.helper.task.data.t.e = "";
        com.yunke.helper.task.data.t.i = 0;
        return;
    }

    public static void m(boolean p0)
    {
        com.yunke.helper.task.data.t.b = p0;
        return;
    }

    public static void n(boolean p0)
    {
        com.yunke.helper.task.data.t.c = p0;
        return;
    }

    public static void o(boolean p0)
    {
        com.yunke.helper.task.data.t.i = p0;
        return;
    }

    public static void p(String p0)
    {
        com.yunke.helper.task.data.t.g = p0;
        return;
    }

    public static void q(int p0)
    {
        com.yunke.helper.task.data.t.f = p0;
        return;
    }

    public static void r(String p0)
    {
        com.yunke.helper.task.data.t.e = p0;
        return;
    }

    public static void s(String p0)
    {
        com.yunke.helper.task.data.t.d = p0;
        return;
    }
}
