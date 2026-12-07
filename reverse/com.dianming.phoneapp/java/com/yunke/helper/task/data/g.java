package com.yunke.helper.task.data;
public class g {
    public static java.util.LinkedList a;
    private static java.util.List b;
    private static String c;
    private static String d;
    private static String e;
    private static int f;
    private static com.yunke.repository.db.table.WechatFriendInformationModel g;
    private static boolean h;
    private static boolean i;
    private static boolean j;
    private static String k;
    private static String l;
    private static boolean m;
    private static boolean n;
    private static java.util.List o;
    private static boolean p;
    private static int q;
    private static String r;
    private static java.util.List s;

    static g()
    {
        com.yunke.helper.task.data.g.a = new java.util.LinkedList();
        return;
    }

    public g()
    {
        return;
    }

    public static void A(java.util.List p0, String p1)
    {
        if (p0 != 0) {
            com.yunke.helper.task.data.g.b = p0;
        }
        com.yunke.helper.task.data.g.k = p1;
        com.yunke.helper.task.data.g.m = 0;
        com.yunke.helper.task.data.g.j = 0;
        return;
    }

    public static void B(java.util.List p0, java.util.List p1, String p2)
    {
        if (p0 != 0) {
            com.yunke.helper.task.data.g.b = p0;
        }
        int v0_1 = 0;
        com.yunke.helper.task.data.g.m = 0;
        com.yunke.helper.task.data.g.j = 0;
        com.yunke.helper.task.data.g.l = p2;
        com.yunke.helper.task.data.g.n = 0;
        if (p1) {
            com.yunke.helper.task.data.g.o = p1;
        }
        if ((!android.text.TextUtils.isEmpty(p2)) && ((!"未分组".equals(p2)) && (!"null".equals(p2)))) {
            v0_1 = 1;
        }
        com.yunke.helper.task.data.g.p = v0_1;
        return;
    }

    public static void C(boolean p0)
    {
        com.yunke.helper.task.data.g.x();
        com.yunke.helper.task.data.g.h = p0;
        com.yunke.helper.task.data.g.i = 0;
        return;
    }

    public static void D(String p0)
    {
        com.yunke.helper.task.data.g.d = p0;
        return;
    }

    public static void E(boolean p0)
    {
        com.yunke.helper.task.data.g.j = p0;
        return;
    }

    public static void F(boolean p0)
    {
        com.yunke.helper.task.data.g.n = p0;
        return;
    }

    public static void G(String p0)
    {
        com.yunke.helper.task.data.g.k = p0;
        return;
    }

    public static void H(boolean p0)
    {
        com.yunke.helper.task.data.g.m = p0;
        return;
    }

    public static void I(String p0)
    {
        com.yunke.helper.task.data.g.l = p0;
        return;
    }

    public static void J(String p0)
    {
        com.yunke.helper.task.data.g.r = p0;
        return;
    }

    public static void K(String p0)
    {
        com.yunke.helper.task.data.g.c = p0;
        return;
    }

    public static void a(String p1)
    {
        com.yunke.helper.task.data.g.b.add(p1);
        return;
    }

    public static void b(String p1)
    {
        com.yunke.helper.task.data.g.s.add(p1);
        return;
    }

    public static void c()
    {
        com.yunke.helper.task.data.g.d = "";
        return;
    }

    public static String d()
    {
        return com.yunke.helper.task.data.g.d;
    }

    public static String e()
    {
        String v0_0 = com.yunke.helper.task.data.g.o;
        if ((v0_0 == null) || (v0_0.size() <= 0)) {
            return "";
        } else {
            com.yunke.helper.task.data.g.k = ((String) com.yunke.helper.task.data.g.o.get(0));
            com.yunke.helper.task.data.g.o.remove(0);
            return ((String) com.yunke.helper.task.data.g.o.get(0));
        }
    }

    public static String f()
    {
        return ((String) com.yunke.helper.task.data.g.a.poll());
    }

    public static com.yunke.repository.db.table.WechatFriendInformationModel g()
    {
        return com.yunke.helper.task.data.g.g;
    }

    public static java.util.List h()
    {
        return com.yunke.helper.task.data.g.b;
    }

    public static int i()
    {
        return com.yunke.helper.task.data.g.q;
    }

    public static String j()
    {
        return com.yunke.helper.task.data.g.k;
    }

    public static String k()
    {
        return com.yunke.helper.task.data.g.l;
    }

    public static String l()
    {
        return com.yunke.helper.task.data.g.e;
    }

    public static String m()
    {
        return com.yunke.helper.task.data.g.r;
    }

    public static int n()
    {
        return com.yunke.helper.task.data.g.f;
    }

    public static String o()
    {
        return com.yunke.helper.task.data.g.c;
    }

    public static boolean p()
    {
        return com.yunke.helper.task.data.g.j;
    }

    public static boolean q(String p1)
    {
        return com.yunke.helper.task.data.g.b.contains(p1);
    }

    public static boolean r()
    {
        return com.yunke.helper.task.data.g.h;
    }

    public static boolean s()
    {
        return com.yunke.helper.task.data.g.i;
    }

    public static boolean t(String p1)
    {
        return com.yunke.helper.task.data.g.s.contains(p1);
    }

    public static boolean u()
    {
        return com.yunke.helper.task.data.g.n;
    }

    public static boolean v()
    {
        return com.yunke.helper.task.data.g.p;
    }

    public static boolean w()
    {
        return com.yunke.helper.task.data.g.m;
    }

    public static void x()
    {
        com.yunke.helper.task.data.g.b = new java.util.ArrayList();
        com.yunke.helper.task.data.g.c = "";
        com.yunke.helper.task.data.g.d = "";
        com.yunke.helper.task.data.g.s = new java.util.ArrayList();
        return;
    }

    public static void y(String p0, int p1, com.yunke.repository.db.table.WechatFriendInformationModel p2, int p3)
    {
        com.yunke.helper.task.data.g.e = p0;
        com.yunke.helper.task.data.g.f = p1;
        com.yunke.helper.task.data.g.g = p2;
        com.yunke.helper.task.data.g.q = p3;
        com.yunke.helper.task.data.g.j = 0;
        com.yunke.helper.task.data.g.r = "";
        return;
    }

    public static void z(java.util.List p1)
    {
        if (com.yunke.helper.task.data.g.a == null) {
            com.yunke.helper.task.data.g.a = new java.util.LinkedList();
        }
        com.yunke.helper.task.data.g.a.clear();
        if (p1 != 0) {
            com.yunke.helper.task.data.g.a.addAll(p1);
        }
        com.yunke.helper.task.data.g.i = 1;
        com.yunke.helper.task.data.g.j = 0;
        com.yunke.helper.task.data.g.x();
        return;
    }
}
