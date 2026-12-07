package com.yunke.helper.task.data;
public class o {
    private static java.util.Set a;
    private static final java.util.Set b;
    private static java.util.LinkedList c;
    private static String d;
    private static boolean e;
    private static boolean f;
    private static boolean g;
    private static boolean h;
    private static int i;
    private static boolean j;
    private static boolean k;
    private static boolean l;
    private static String m;
    private static String n;
    private static String o;
    private static boolean p;
    private static int q;
    private static int r;
    private static int s;

    static o()
    {
        com.yunke.helper.task.data.o.a = new java.util.HashSet();
        com.yunke.helper.task.data.o.b = new java.util.HashSet();
        com.yunke.helper.task.data.o.c = new java.util.LinkedList();
        return;
    }

    public o()
    {
        return;
    }

    public static boolean A()
    {
        return com.yunke.helper.task.data.o.f;
    }

    public static boolean B()
    {
        return com.yunke.helper.task.data.o.k;
    }

    public static String C()
    {
        return com.yunke.helper.task.data.o.m;
    }

    public static void D(String p0, int p1, String p2, String p3, java.util.List p4)
    {
        com.yunke.helper.task.data.o.G(p0, p1, p2, p3);
        if ((p4 != null) && (!p4.isEmpty())) {
            com.yunke.helper.task.data.o.a.addAll(p4);
            com.yunke.helper.task.data.o.i = 0;
        }
        return;
    }

    public static void E()
    {
        com.yunke.helper.task.data.o.j = 1;
        return;
    }

    public static void F()
    {
        com.yunke.helper.task.data.o.h = 1;
        return;
    }

    public static void G(String p1, int p2, String p3, String p4)
    {
        com.yunke.helper.task.data.o.d = "";
        if (com.yunke.helper.task.data.o.a == null) {
            com.yunke.helper.task.data.o.a = new java.util.HashSet();
        }
        com.yunke.helper.task.data.o.a.clear();
        com.yunke.helper.task.data.o.l = 0;
        com.yunke.helper.task.data.o.j = 0;
        com.yunke.helper.task.data.o.m = p1;
        com.yunke.helper.task.data.o.i = p2;
        com.yunke.helper.task.data.o.n = p3;
        com.yunke.helper.task.data.o.o = p4;
        com.yunke.helper.task.data.o.p = 1;
        if (com.yunke.helper.task.data.o.c == null) {
            com.yunke.helper.task.data.o.c = new java.util.LinkedList();
        }
        com.yunke.helper.task.data.o.s = 0;
        if ("1".equals(p4)) {
            com.yunke.helper.task.data.o.c.clear();
            if (!android.text.TextUtils.isEmpty(p3)) {
                com.yunke.helper.task.data.o.c.addAll(java.util.Arrays.asList(p3.split(",")));
            }
        }
        return;
    }

    public static void H(String p0, int p1, String p2, String p3, int p4)
    {
        com.yunke.helper.task.data.o.G(p0, p1, p2, p3);
        com.yunke.helper.task.data.o.r = p4;
        return;
    }

    public static void I(String p1, int p2, String p3, String p4, java.util.List p5)
    {
        if (com.yunke.helper.task.data.o.a == null) {
            com.yunke.helper.task.data.o.a = new java.util.HashSet();
        }
        com.yunke.helper.task.data.o.a.clear();
        com.yunke.helper.task.data.o.l = 0;
        com.yunke.helper.task.data.o.j = 0;
        com.yunke.helper.task.data.o.m = p1;
        com.yunke.helper.task.data.o.n = p3;
        com.yunke.helper.task.data.o.o = p4;
        com.yunke.helper.task.data.o.p = 1;
        if ((p5 == null) || (p5.isEmpty())) {
            com.yunke.helper.task.data.o.i = p2;
            return;
        } else {
            com.yunke.helper.task.data.o.a.addAll(p5);
            com.yunke.helper.task.data.o.i = 0;
            return;
        }
    }

    public static void J(boolean p1, int p2)
    {
        if (com.yunke.helper.task.data.o.a == null) {
            com.yunke.helper.task.data.o.a = new java.util.HashSet();
        }
        com.yunke.helper.task.data.o.a.clear();
        com.yunke.helper.task.data.o.b.clear();
        com.yunke.helper.task.data.o.e = 0;
        com.yunke.helper.task.data.o.h = 0;
        com.yunke.helper.task.data.o.g = 0;
        com.yunke.helper.task.data.o.f = p1;
        com.yunke.helper.task.data.o.i = p2;
        com.yunke.helper.task.data.o.q = 0;
        return;
    }

    public static void K(String p0)
    {
        com.yunke.helper.task.data.o.n = p0;
        return;
    }

    public static void L()
    {
        com.yunke.helper.task.data.o.s = 0;
        return;
    }

    public static void M()
    {
        com.yunke.helper.task.data.o.e = 1;
        return;
    }

    public static void N(boolean p0)
    {
        com.yunke.helper.task.data.o.p = p0;
        return;
    }

    public static void O()
    {
        com.yunke.helper.task.data.o.d = 0;
        return;
    }

    public static void P(int p0)
    {
        com.yunke.helper.task.data.o.q = p0;
        return;
    }

    public static int Q()
    {
        return com.yunke.helper.task.data.o.i;
    }

    public static void a(String p1)
    {
        com.yunke.helper.task.data.o.a.add(p1);
        return;
    }

    public static void b(String p1)
    {
        com.yunke.helper.task.data.o.b.add(p1);
        return;
    }

    public static void c(String[] p1)
    {
        com.yunke.helper.task.data.o.b.addAll(java.util.Arrays.asList(p1));
        return;
    }

    public static void d()
    {
        com.yunke.helper.task.data.o.s = (com.yunke.helper.task.data.o.s + 1);
        return;
    }

    public static boolean e(String p1)
    {
        return com.yunke.helper.task.data.o.a.contains(p1);
    }

    public static void f()
    {
        if (com.yunke.helper.task.data.o.a == null) {
            com.yunke.helper.task.data.o.a = new java.util.HashSet();
        }
        com.yunke.helper.task.data.o.a.clear();
        com.yunke.helper.task.data.o.g = 1;
        return;
    }

    public static int g()
    {
        return com.yunke.helper.task.data.o.a.size();
    }

    public static String h()
    {
        if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.o.d)) {
            com.yunke.helper.task.data.o.d = ((String) com.yunke.helper.task.data.o.c.poll());
        }
        return com.yunke.helper.task.data.o.d;
    }

    public static java.util.List i()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        v0_1.addAll(com.yunke.helper.task.data.o.a);
        return v0_1;
    }

    public static String j()
    {
        return com.yunke.helper.task.data.o.n;
    }

    public static String k()
    {
        return com.yunke.helper.task.data.o.o;
    }

    public static int l()
    {
        return com.yunke.helper.task.data.o.s;
    }

    public static String m()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("成功检测出死粉");
        java.util.Set v1_1 = com.yunke.helper.task.data.o.b;
        v0_1.append(v1_1.size());
        v0_1.append("个。\n");
        v0_1.append(v1_1);
        return v0_1.toString();
    }

    public static int n()
    {
        return com.yunke.helper.task.data.o.q;
    }

    public static java.util.Set o()
    {
        return com.yunke.helper.task.data.o.b;
    }

    public static int p()
    {
        return com.yunke.helper.task.data.o.r;
    }

    public static boolean q()
    {
        return com.yunke.helper.task.data.o.g;
    }

    public static boolean r()
    {
        return com.yunke.helper.task.data.o.h;
    }

    public static boolean s()
    {
        return com.yunke.helper.task.data.o.e;
    }

    public static void t()
    {
        com.yunke.helper.task.data.o.i = (com.yunke.helper.task.data.o.i - 1);
        return;
    }

    public static boolean u()
    {
        return com.yunke.helper.task.data.o.j;
    }

    public static void v()
    {
        com.yunke.helper.task.data.o.l = 0;
        return;
    }

    public static void w()
    {
        com.yunke.helper.task.data.o.l = 1;
        return;
    }

    public static boolean x()
    {
        int v0_0 = com.yunke.helper.task.data.o.i;
        if (v0_0 > 0) {
            com.yunke.helper.task.data.o.i = (v0_0 - 1);
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean y()
    {
        return com.yunke.helper.task.data.o.p;
    }

    public static boolean z()
    {
        return com.yunke.helper.task.data.o.l;
    }
}
