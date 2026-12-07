package com.yunke.helper.task.data;
public class d1 {
    public static java.util.LinkedList a;
    private static String b;
    private static String c;
    private static int d;
    private static int e;
    private static boolean f;
    private static boolean g;
    private static String h;
    private static int i;
    private static String j;
    private static boolean k;
    private static boolean l;
    public static boolean m;
    private static String n;
    private static int o;
    private static String p;
    private static String q;

    static d1()
    {
        com.yunke.helper.task.data.d1.a = new java.util.LinkedList();
        com.yunke.helper.task.data.d1.d = 0;
        com.yunke.helper.task.data.d1.e = 0;
        return;
    }

    public d1()
    {
        return;
    }

    public static void A(String p0, String p1, int p2)
    {
        com.yunke.helper.task.data.d1.y(p0);
        com.yunke.helper.task.data.d1.h = p1;
        com.yunke.helper.task.data.d1.i = p2;
        com.yunke.helper.task.data.d1.j = "";
        return;
    }

    public static void B(String p0, String p1, int p2, String p3, int p4, String p5)
    {
        com.yunke.helper.task.data.d1.y(p0);
        com.yunke.helper.task.data.d1.h = p1;
        com.yunke.helper.task.data.d1.i = p2;
        com.yunke.helper.task.data.d1.j = "";
        com.yunke.helper.task.data.d1.n = p3;
        com.yunke.helper.task.data.d1.o = p4;
        com.yunke.helper.task.data.d1.q = p5;
        return;
    }

    public static void C(String p0, String p1, int p2, String p3, int p4, String p5, String p6)
    {
        com.yunke.helper.task.data.d1.y(p0);
        com.yunke.helper.task.data.d1.h = p1;
        com.yunke.helper.task.data.d1.i = p2;
        com.yunke.helper.task.data.d1.j = "";
        com.yunke.helper.task.data.d1.n = p3;
        com.yunke.helper.task.data.d1.o = p4;
        com.yunke.helper.task.data.d1.p = p6;
        return;
    }

    public static void D(String p1, String p2, String p3)
    {
        com.yunke.helper.task.data.d1.A(p1, p2, 0);
        com.yunke.helper.task.data.d1.n = p3;
        return;
    }

    public static void E(android.view.accessibility.AccessibilityNodeInfo p1)
    {
        if ((com.yunke.helper.task.TaskId.get().mCurrentId > 0) && (com.yunke.helper.accessibility.n.F1(p1))) {
            com.yunke.helper.w0.g();
            com.yunke.helper.task.data.d1.E(p1);
        }
        return;
    }

    public static void F()
    {
        com.yunke.helper.task.data.d1.g = 1;
        return;
    }

    public static void G(boolean p0)
    {
        com.yunke.helper.task.data.d1.f = p0;
        return;
    }

    public static void H(String p0)
    {
        com.yunke.helper.task.data.d1.c = p0;
        return;
    }

    public static void I(boolean p0)
    {
        com.yunke.helper.task.data.d1.l = p0;
        return;
    }

    public static void J(boolean p0)
    {
        com.yunke.helper.task.data.d1.m = p0;
        return;
    }

    public static void K(String p0)
    {
        com.yunke.helper.task.data.d1.j = p0;
        return;
    }

    public static void L(boolean p0)
    {
        com.yunke.helper.task.data.d1.k = p0;
        return;
    }

    public static void a(int p1, String p2)
    {
        com.yunke.helper.task.data.d1.a.add(p1, p2);
        return;
    }

    public static void b(String p1)
    {
        com.yunke.helper.task.data.d1.a.add(p1);
        return;
    }

    public static void c(com.yunke.util.h p6)
    {
        String v0_1 = com.yunke.helper.accessibility.n.I("android.widget.ListView");
        if (v0_1 != null) {
            p6.b = "";
            boolean v1_4 = 0;
            while (v1_4 < v0_1.getChildCount()) {
                android.view.accessibility.AccessibilityNodeInfo v2_2 = com.yunke.helper.accessibility.n.G(com.yunke.helper.accessibility.n.N(v0_1.getChild(v1_4), com.yunke.helper.util.WeworkUI.ID_MAIN_FRIEND_NAME), "android.widget.TextView");
                if (v2_2 != null) {
                    long v3_2 = com.yunke.helper.accessibility.n.g0(v2_2);
                    p6.b = v3_2;
                    if ((!com.yunke.helper.task.data.d1.a.contains(v3_2)) && ((!"外部联系人".equals(v3_2)) && ((!"新的联系人".equals(v3_2)) && (!"我的客户".equals(v3_2))))) {
                        com.yunke.helper.task.data.d1.a.add(v3_2);
                        if ((com.yunke.helper.task.data.d1.i <= 0) || ((com.yunke.helper.task.data.d1.a.size() - 1) >= com.yunke.helper.task.data.d1.i)) {
                            if ((!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.d1.p)) && (("0".equals(com.yunke.helper.task.data.d1.p)) || ("2".equals(com.yunke.helper.task.data.d1.p)))) {
                                com.yunke.helper.task.data.d1.K(v3_2);
                            }
                            com.yunke.helper.task.data.d1.b = v3_2;
                            com.yunke.helper.task.data.d1.e = (com.yunke.helper.task.data.d1.e + 1);
                            com.yunke.helper.w0.h((((long) com.yunke.helper.task.data.d1.o) * 1000));
                            com.yunke.helper.task.data.k.n = (com.yunke.helper.task.data.k.n & 1);
                            com.yunke.helper.accessibility.n.N0(v2_2);
                            return;
                        }
                    }
                }
                v1_4++;
            }
            if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p6.c())) {
                if (com.yunke.helper.task.data.d1.b == null) {
                    com.yunke.helper.task.TaskId.stop();
                }
            } else {
                com.yunke.helper.accessibility.n.z0(v0_1);
                com.yunke.helper.w0.h(1300);
                com.yunke.helper.task.data.d1.c(p6);
                return;
            }
        }
        return;
    }

    public static void d()
    {
        com.yunke.helper.task.data.d1.d = (com.yunke.helper.task.data.d1.d + 1);
        return;
    }

    public static String e()
    {
        return com.yunke.helper.task.data.d1.b;
    }

    public static void f()
    {
        com.yunke.helper.task.data.d1.b = 0;
        return;
    }

    public static boolean g(String p1)
    {
        return com.yunke.helper.task.data.d1.a.contains(p1);
    }

    public static boolean h()
    {
        return com.yunke.helper.task.data.d1.f;
    }

    public static int i()
    {
        return com.yunke.helper.task.data.d1.d;
    }

    public static int j()
    {
        return com.yunke.helper.task.data.d1.e;
    }

    public static boolean k(String p1)
    {
        return (com.yunke.helper.task.data.d1.a.contains(p1) ^ 1);
    }

    public static String l()
    {
        return com.yunke.helper.task.data.d1.n;
    }

    public static String m()
    {
        return com.yunke.helper.task.data.d1.h;
    }

    public static String n()
    {
        return com.yunke.helper.task.data.d1.q;
    }

    public static String o()
    {
        return com.yunke.helper.task.data.d1.j;
    }

    public static String p()
    {
        return com.yunke.helper.task.data.d1.p;
    }

    public static int q()
    {
        return com.yunke.helper.task.data.d1.o;
    }

    public static boolean r()
    {
        return com.yunke.helper.task.data.d1.g;
    }

    public static boolean s()
    {
        if (com.yunke.helper.task.data.d1.b == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean t()
    {
        return com.yunke.helper.task.data.d1.a.isEmpty();
    }

    public static boolean u()
    {
        return com.yunke.helper.task.data.d1.l;
    }

    public static boolean v()
    {
        return com.yunke.helper.task.data.d1.m;
    }

    public static boolean w()
    {
        return com.yunke.helper.task.data.d1.k;
    }

    public static String x()
    {
        return com.yunke.helper.task.data.d1.c;
    }

    public static void y(String p2)
    {
        if (com.yunke.helper.task.data.d1.a == null) {
            com.yunke.helper.task.data.d1.a = new java.util.LinkedList();
        }
        com.yunke.helper.task.data.d1.a.clear();
        com.yunke.helper.task.data.d1.d = 0;
        com.yunke.helper.task.data.d1.e = 0;
        com.yunke.helper.task.data.d1.b = 0;
        com.yunke.helper.task.data.d1.g = 0;
        com.yunke.helper.task.data.d1.f = 0;
        com.yunke.helper.task.data.d1.c = p2;
        com.yunke.helper.task.data.d1.h = 0;
        com.yunke.helper.task.data.d1.i = 0;
        return;
    }

    public static void z(String p1, String p2)
    {
        com.yunke.helper.task.data.d1.A(p1, p2, 0);
        return;
    }
}
