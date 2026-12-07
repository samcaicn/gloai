package com.yunke.helper.task.data;
public class k {
    private static java.util.List A;
    private static boolean B;
    public static java.util.concurrent.LinkedBlockingQueue a;
    public static String b;
    public static String c;
    private static String d;
    public static java.util.concurrent.LinkedBlockingQueue e;
    private static int f;
    private static boolean g;
    private static boolean h;
    private static int i;
    private static int j;
    private static int k;
    public static java.util.ArrayList l;
    public static boolean m;
    public static int n;
    private static int o;
    private static boolean p;
    private static String q;
    private static int r;
    private static boolean s;
    private static boolean t;
    private static boolean u;
    private static boolean v;
    private static com.yunke.common.net.request.wechat.UserInfoBody w;
    private static String x;
    private static java.util.List y;
    private static int z;

    static k()
    {
        com.yunke.helper.task.data.k.a = new java.util.concurrent.LinkedBlockingQueue();
        com.yunke.helper.task.data.k.e = new java.util.concurrent.LinkedBlockingQueue();
        com.yunke.helper.task.data.k.f = 0;
        com.yunke.helper.task.data.k.l = new java.util.ArrayList();
        return;
    }

    public k()
    {
        return;
    }

    public static boolean A()
    {
        return com.yunke.helper.task.data.k.v;
    }

    public static String B()
    {
        return com.yunke.helper.task.data.k.d;
    }

    public static boolean C()
    {
        return com.yunke.helper.task.data.k.h;
    }

    public static void D()
    {
        com.yunke.helper.task.data.k.n = 1;
        return;
    }

    public static String E()
    {
        String v0_2 = ((String) com.yunke.helper.task.data.k.e.poll());
        com.yunke.helper.task.data.k.c = v0_2;
        return v0_2;
    }

    public static void F(int p1, String p2)
    {
        com.yunke.helper.task.data.k.d = p2;
        com.yunke.helper.task.data.k.G(p1, p2, 0);
        return;
    }

    public static void G(int p1, String p2, int p3)
    {
        com.yunke.helper.task.data.k.a = new java.util.concurrent.LinkedBlockingQueue();
        com.yunke.helper.task.data.k.l = new java.util.ArrayList();
        com.yunke.helper.task.data.k.m = 0;
        com.yunke.helper.task.data.k.n = 0;
        com.yunke.helper.task.data.k.f = 0;
        com.yunke.helper.task.data.k.b = 0;
        com.yunke.helper.task.data.k.c = 0;
        com.yunke.helper.task.data.k.d = p2;
        com.yunke.helper.task.data.k.g = 1;
        com.yunke.helper.task.data.k.i = p1;
        com.yunke.helper.task.data.k.j = p3;
        return;
    }

    public static void H(int p0, String p1, int p2, int p3, boolean p4)
    {
        com.yunke.helper.task.data.k.d = p1;
        com.yunke.helper.task.data.k.G(p0, p1, p2);
        com.yunke.helper.task.data.k.o = p3;
        com.yunke.helper.task.data.k.p = p4;
        com.yunke.helper.task.data.k.q = "";
        com.yunke.helper.task.data.k.r = 0;
        com.yunke.helper.task.data.k.s = 0;
        return;
    }

    public static void I(int p1, String p2, String p3, int p4)
    {
        com.yunke.helper.task.data.k.J(p1, p2, p3, p4, -1);
        com.yunke.helper.task.data.k.y = new java.util.ArrayList();
        com.yunke.helper.task.data.k.z = 0;
        return;
    }

    public static void J(int p0, String p1, String p2, int p3, int p4)
    {
        com.yunke.helper.task.data.k.G(p0, p1, p3);
        com.yunke.helper.task.data.k.k = p4;
        com.yunke.helper.task.data.k.e.clear();
        int v1_1 = 0;
        if (android.text.TextUtils.isEmpty(p2)) {
            com.yunke.helper.task.data.k.h = 0;
            return;
        } else {
            com.yunke.helper.task.data.k.e.addAll(java.util.Arrays.asList(p2.split(",")));
            if (com.yunke.helper.task.data.k.e.size() > 0) {
                v1_1 = 1;
            }
            com.yunke.helper.task.data.k.h = v1_1;
            return;
        }
    }

    public static void K(int p1, java.util.List p2, String p3)
    {
        int v0_1 = new java.util.concurrent.LinkedBlockingQueue();
        com.yunke.helper.task.data.k.a = v0_1;
        if (p2 != 0) {
            v0_1.addAll(p2);
        }
        com.yunke.helper.task.data.k.f = 0;
        com.yunke.helper.task.data.k.b = 0;
        com.yunke.helper.task.data.k.d = p3;
        com.yunke.helper.task.data.k.g = 1;
        com.yunke.helper.task.data.k.i = p1;
        com.yunke.helper.task.data.k.j = 0;
        return;
    }

    public static void L(int p0, java.util.List p1, String p2, boolean p3, boolean p4, String p5)
    {
        com.yunke.helper.task.data.k.K(p0, p1, p2);
        com.yunke.helper.task.data.k.t = p3;
        com.yunke.helper.task.data.k.u = p4;
        com.yunke.helper.task.data.k.v = 0;
        com.yunke.helper.task.data.k.w = 0;
        com.yunke.helper.task.data.k.x = p5;
        return;
    }

    public static void M(int p0, java.util.List p1, String p2, boolean p3, boolean p4, String p5, java.util.List p6)
    {
        com.yunke.helper.task.data.k.L(p0, p1, p2, p3, p4, p5);
        int v0_2 = new java.util.ArrayList();
        com.yunke.helper.task.data.k.A = v0_2;
        if (p6 != null) {
            v0_2.addAll(p6);
        }
        com.yunke.helper.task.data.k.B = 0;
        return;
    }

    public static void N(java.util.List p1)
    {
        com.yunke.helper.task.data.k.a = new java.util.concurrent.LinkedBlockingQueue();
        if ((p1 != 0) && (p1.size() > 0)) {
            com.yunke.helper.task.data.k.a.addAll(p1);
        }
        com.yunke.helper.task.data.k.b = 0;
        return;
    }

    public static void O()
    {
        com.yunke.helper.task.data.k.z = 0;
        return;
    }

    public static void P(com.yunke.common.net.request.wechat.UserInfoBody p0)
    {
        com.yunke.helper.task.data.k.w = p0;
        return;
    }

    public static void Q(String p0)
    {
        com.yunke.helper.task.data.k.b = p0;
        return;
    }

    public static void R(boolean p0)
    {
        com.yunke.helper.task.data.k.B = p0;
        return;
    }

    public static void S(String p0)
    {
        com.yunke.helper.task.data.k.q = p0;
        return;
    }

    public static void T(boolean p0)
    {
        com.yunke.helper.task.data.k.s = p0;
        return;
    }

    public static void U(boolean p0)
    {
        com.yunke.helper.task.data.k.v = p0;
        return;
    }

    public static void V(String p0)
    {
        com.yunke.helper.task.data.k.x = p0;
        return;
    }

    public static int W()
    {
        return com.yunke.helper.task.data.k.j;
    }

    public static int X()
    {
        return com.yunke.helper.task.data.k.f;
    }

    public static void a()
    {
        com.yunke.helper.task.data.k.r = (com.yunke.helper.task.data.k.r + 1);
        return;
    }

    public static void b(String p1)
    {
        com.yunke.helper.task.data.k.a.add(p1);
        return;
    }

    public static void c(String p1)
    {
        com.yunke.helper.task.data.k.y.add(p1);
        com.yunke.helper.task.data.k.z = (com.yunke.helper.task.data.k.z + 1);
        return;
    }

    public static boolean d()
    {
        if (!com.yunke.helper.task.TaskId.assertTaskId(com.yunke.helper.task.data.k.i)) {
            return 1;
        } else {
            if ((!com.yunke.helper.task.data.k.g) || (!com.yunke.helper.task.data.k.a.isEmpty())) {
                return 0;
            } else {
                com.yunke.helper.task.TaskId.stop(com.yunke.helper.task.data.k.i);
                com.yunke.helper.task.data.k.i = -1;
                com.yunke.helper.task.data.k.g = 0;
                return 1;
            }
        }
    }

    public static boolean e(String p1)
    {
        return com.yunke.helper.task.data.k.a.contains(p1);
    }

    public static String f()
    {
        String v0_2 = ((String) com.yunke.helper.task.data.k.a.poll());
        com.yunke.helper.task.data.k.b = v0_2;
        return v0_2;
    }

    public static void g()
    {
        com.yunke.helper.task.data.k.f = (com.yunke.helper.task.data.k.f + 1);
        com.yunke.helper.task.data.k.b = 0;
        return;
    }

    public static int h()
    {
        int v0 = com.yunke.helper.task.data.k.j;
        com.yunke.helper.task.data.k.j = (v0 - 1);
        return v0;
    }

    public static int i()
    {
        return com.yunke.helper.task.data.k.k;
    }

    public static java.util.List j()
    {
        return com.yunke.helper.task.data.k.A;
    }

    public static java.util.concurrent.LinkedBlockingQueue k()
    {
        return com.yunke.helper.task.data.k.a;
    }

    public static java.util.List l()
    {
        return new java.util.ArrayList(com.yunke.helper.task.data.k.a);
    }

    public static boolean m()
    {
        int v0_0 = com.yunke.helper.task.data.k.r;
        if (v0_0 < com.yunke.helper.task.data.k.j) {
            com.yunke.helper.task.data.k.r = (v0_0 + 1);
            return 0;
        } else {
            return 1;
        }
    }

    public static com.yunke.common.net.request.wechat.UserInfoBody n()
    {
        return com.yunke.helper.task.data.k.w;
    }

    public static int o()
    {
        return com.yunke.helper.task.data.k.z;
    }

    public static int p()
    {
        return com.yunke.helper.task.data.k.r;
    }

    public static String q()
    {
        return com.yunke.helper.task.data.k.q;
    }

    public static String r()
    {
        return com.yunke.helper.task.data.k.x;
    }

    public static int s()
    {
        return com.yunke.helper.task.data.k.o;
    }

    public static boolean t()
    {
        if (com.yunke.helper.task.data.k.b == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean u()
    {
        return com.yunke.helper.task.data.k.B;
    }

    public static boolean v(String p1)
    {
        if (com.yunke.helper.task.data.k.y == null) {
            new java.util.ArrayList();
        }
        return com.yunke.helper.task.data.k.y.contains(p1);
    }

    public static boolean w()
    {
        return com.yunke.helper.task.data.k.p;
    }

    public static boolean x()
    {
        return com.yunke.helper.task.data.k.t;
    }

    public static boolean y()
    {
        return com.yunke.helper.task.data.k.u;
    }

    public static boolean z()
    {
        return com.yunke.helper.task.data.k.s;
    }
}
