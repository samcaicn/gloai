package com.yunke.helper.task.data;
public class a {
    private static boolean A;
    private static java.util.List B;
    private static boolean C;
    private static java.util.List D;
    private static int E;
    private static boolean F;
    private static java.util.List G;
    private static boolean H;
    private static boolean I;
    private static android.util.ArrayMap J;
    private static android.util.ArrayMap K;
    public static java.util.concurrent.LinkedBlockingQueue a;
    public static com.yunke.common.net.entity.AddFriendItemEntity b;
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
    public static String o;
    public static boolean p;
    public static boolean q;
    public static boolean r;
    private static boolean s;
    private static com.yunke.common.net.request.wechat.UserInfoBody t;
    private static java.util.List u;
    private static String v;
    private static String w;
    private static String x;
    private static int y;
    private static boolean z;

    static a()
    {
        com.yunke.helper.task.data.a.a = new java.util.concurrent.LinkedBlockingQueue();
        com.yunke.helper.task.data.a.e = new java.util.concurrent.LinkedBlockingQueue();
        com.yunke.helper.task.data.a.f = 0;
        com.yunke.helper.task.data.a.l = new java.util.ArrayList();
        return;
    }

    public a()
    {
        return;
    }

    public static boolean A()
    {
        return com.yunke.helper.task.data.a.I;
    }

    public static boolean B()
    {
        return com.yunke.helper.task.data.a.q;
    }

    public static boolean C()
    {
        return com.yunke.helper.task.data.a.p;
    }

    public static boolean D()
    {
        return com.yunke.helper.task.data.a.z;
    }

    public static boolean E()
    {
        return com.yunke.helper.task.data.a.r;
    }

    public static boolean F()
    {
        return com.yunke.helper.task.data.a.A;
    }

    public static boolean G()
    {
        return com.yunke.helper.task.data.a.F;
    }

    public static boolean H()
    {
        return com.yunke.helper.task.data.a.s;
    }

    public static boolean I()
    {
        return com.yunke.helper.task.data.a.H;
    }

    public static boolean J(String p1)
    {
        return com.yunke.helper.task.data.a.u.contains(p1);
    }

    public static String K()
    {
        return com.yunke.helper.task.data.a.d;
    }

    public static boolean L()
    {
        return com.yunke.helper.task.data.a.h;
    }

    public static void M()
    {
        com.yunke.helper.task.data.a.n = 1;
        return;
    }

    public static String N()
    {
        String v0_2 = ((String) com.yunke.helper.task.data.a.e.poll());
        com.yunke.helper.task.data.a.c = v0_2;
        return v0_2;
    }

    public static void O(int p1, String p2)
    {
        com.yunke.helper.task.data.a.d = p2;
        com.yunke.helper.task.data.a.P(p1, p2, 0);
        return;
    }

    public static void P(int p1, String p2, int p3)
    {
        com.yunke.helper.task.data.a.a = new java.util.concurrent.LinkedBlockingQueue();
        com.yunke.helper.task.data.a.l = new java.util.ArrayList();
        com.yunke.helper.task.data.a.m = 0;
        com.yunke.helper.task.data.a.n = 0;
        com.yunke.helper.task.data.a.f = 0;
        com.yunke.helper.task.data.a.b = 0;
        com.yunke.helper.task.data.a.c = 0;
        com.yunke.helper.task.data.a.d = p2;
        com.yunke.helper.task.data.a.g = 1;
        com.yunke.helper.task.data.a.i = p1;
        com.yunke.helper.task.data.a.j = p3;
        return;
    }

    public static void Q(int p1, String p2, String p3)
    {
        com.yunke.helper.task.data.a.R(p1, p2, p3, 0);
        return;
    }

    public static void R(int p1, String p2, String p3, int p4)
    {
        com.yunke.helper.task.data.a.S(p1, p2, p3, p4, -1);
        return;
    }

    public static void S(int p0, String p1, String p2, int p3, int p4)
    {
        com.yunke.helper.task.data.a.P(p0, p1, p3);
        com.yunke.helper.task.data.a.k = p4;
        com.yunke.helper.task.data.a.e.clear();
        int v1_1 = 0;
        if (android.text.TextUtils.isEmpty(p2)) {
            com.yunke.helper.task.data.a.h = 0;
            return;
        } else {
            com.yunke.helper.task.data.a.e.addAll(java.util.Arrays.asList(p2.split(",")));
            if (com.yunke.helper.task.data.a.e.size() > 0) {
                v1_1 = 1;
            }
            com.yunke.helper.task.data.a.h = v1_1;
            return;
        }
    }

    public static void T(int p2, java.util.List p3, String p4, String p5)
    {
        int v0_5;
        p3.size();
        if (p3.isEmpty()) {
            v0_5 = 100;
        } else {
            v0_5 = p3.size();
        }
        int v1_2 = new java.util.concurrent.LinkedBlockingQueue(v0_5);
        com.yunke.helper.task.data.a.a = v1_2;
        v1_2.addAll(p3);
        int v3_2 = new StringBuilder();
        v3_2.append("mQueue数量： ");
        v3_2.append(com.yunke.helper.task.data.a.a.size());
        com.yunke.util.j.d(v3_2.toString());
        com.yunke.helper.task.data.a.f = 0;
        com.yunke.helper.task.data.a.b = 0;
        com.yunke.helper.task.data.a.g = 1;
        com.yunke.helper.task.data.a.i = p2;
        com.yunke.helper.task.data.a.j = 0;
        com.yunke.helper.task.data.a.m = 0;
        com.yunke.helper.task.data.a.n = 0;
        com.yunke.helper.task.data.a.c = 0;
        com.yunke.helper.task.data.a.d = p4;
        com.yunke.helper.task.data.a.o = p5;
        com.yunke.helper.task.data.a.p = 0;
        com.yunke.helper.task.data.a.D = new java.util.ArrayList();
        com.yunke.helper.task.data.a.H = 0;
        return;
    }

    public static void U(int p0, java.util.List p1, String p2, String p3, boolean p4)
    {
        com.yunke.helper.task.data.a.T(p0, p1, p2, p3);
        com.yunke.helper.task.data.a.r = p4;
        com.yunke.helper.task.data.a.s = 0;
        com.yunke.helper.task.data.a.F = 0;
        com.yunke.helper.task.data.a.t = 0;
        return;
    }

    public static void V(int p0, java.util.List p1, String p2, String p3, boolean p4, int p5, boolean p6, int p7)
    {
        com.yunke.helper.task.data.a.U(p0, p1, p2, p3, p4);
        com.yunke.helper.task.data.a.y = p5;
        com.yunke.helper.task.data.a.q = p6;
        com.yunke.helper.task.data.a.z = 1;
        com.yunke.helper.task.data.a.E = p7;
        com.yunke.helper.task.data.a.G = new java.util.ArrayList();
        return;
    }

    public static void W(int p0, java.util.List p1, String p2, String p3, boolean p4, String p5, boolean p6, String p7)
    {
        com.yunke.helper.task.data.a.U(p0, p1, p2, p3, p4);
        com.yunke.helper.task.data.a.v = p5;
        com.yunke.helper.task.data.a.q = p6;
        com.yunke.helper.task.data.a.w = p7;
        com.yunke.helper.task.data.a.A = 0;
        return;
    }

    public static void X(int p0, java.util.List p1, String p2, String p3, boolean p4, boolean p5)
    {
        com.yunke.helper.task.data.a.T(p0, p1, p2, p3);
        com.yunke.helper.task.data.a.q = p4;
        com.yunke.helper.task.data.a.r = p5;
        com.yunke.helper.task.data.a.s = 0;
        com.yunke.helper.task.data.a.t = 0;
        return;
    }

    public static void Y(int p0, java.util.List p1, String p2, String p3, boolean p4, boolean p5, android.util.ArrayMap p6)
    {
        com.yunke.helper.task.data.a.X(p0, p1, p2, p3, p4, p5);
        java.util.ArrayList v0_3 = new android.util.ArrayMap();
        com.yunke.helper.task.data.a.J = v0_3;
        v0_3.putAll(p6);
        java.util.ArrayList v0_5 = new android.util.ArrayMap();
        com.yunke.helper.task.data.a.K = v0_5;
        v0_5.putAll(p6);
        com.yunke.helper.task.data.a.u = new java.util.ArrayList();
        return;
    }

    public static void Z(int p0, java.util.List p1, String p2, String p3, boolean p4, boolean p5, java.util.List p6)
    {
        com.yunke.helper.task.data.a.X(p0, p1, p2, p3, p4, p5);
        int v0_2 = new java.util.ArrayList();
        com.yunke.helper.task.data.a.B = v0_2;
        if (p6 != null) {
            v0_2.addAll(p6);
        }
        com.yunke.helper.task.data.a.C = 0;
        return;
    }

    public static void a(com.yunke.common.net.entity.AddFriendItemEntity p1)
    {
        com.yunke.helper.task.data.a.a.add(p1);
        return;
    }

    public static void a0(com.yunke.common.net.request.wechat.UserInfoBody p0)
    {
        com.yunke.helper.task.data.a.t = p0;
        return;
    }

    public static void b(String p1)
    {
        com.yunke.helper.task.data.a.u.add(p1);
        return;
    }

    public static void b0(com.yunke.common.net.entity.AddFriendItemEntity p0)
    {
        com.yunke.helper.task.data.a.b = p0;
        return;
    }

    public static boolean c()
    {
        if (!com.yunke.helper.task.TaskId.assertTaskId(com.yunke.helper.task.data.a.i)) {
            return 1;
        } else {
            if ((!com.yunke.helper.task.data.a.g) || (!com.yunke.helper.task.data.a.a.isEmpty())) {
                return 0;
            } else {
                com.yunke.helper.task.TaskId.stop(com.yunke.helper.task.data.a.i);
                com.yunke.helper.task.data.a.i = -1;
                com.yunke.helper.task.data.a.g = 0;
                return 1;
            }
        }
    }

    public static void c0(boolean p0)
    {
        com.yunke.helper.task.data.a.A = p0;
        return;
    }

    public static boolean d(String p1)
    {
        return com.yunke.helper.task.data.a.a.contains(p1);
    }

    public static void d0(boolean p0)
    {
        com.yunke.helper.task.data.a.C = p0;
        return;
    }

    public static com.yunke.common.net.entity.AddFriendItemEntity e()
    {
        com.yunke.common.net.entity.AddFriendItemEntity v0_1 = new StringBuilder();
        v0_1.append("减去一，减去之前的数量：");
        v0_1.append(com.yunke.helper.task.data.a.a.size());
        com.yunke.util.j.d(v0_1.toString());
        com.yunke.helper.task.data.a.b = ((com.yunke.common.net.entity.AddFriendItemEntity) com.yunke.helper.task.data.a.a.poll());
        com.yunke.helper.task.data.a.G = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.a.b.getMessage())) {
            com.yunke.helper.task.data.a.G.addAll(java.util.Arrays.asList(com.yunke.helper.task.data.a.b.getMessage().split(";;")));
        }
        com.yunke.common.net.entity.AddFriendItemEntity v0_12 = new StringBuilder();
        v0_12.append("减去一，减去之后的数量：");
        v0_12.append(com.yunke.helper.task.data.a.a.size());
        com.yunke.util.j.d(v0_12.toString());
        return com.yunke.helper.task.data.a.b;
    }

    public static void e0(boolean p0)
    {
        com.yunke.helper.task.data.a.F = p0;
        return;
    }

    public static void f()
    {
        com.yunke.helper.task.data.a.f = (com.yunke.helper.task.data.a.f + 1);
        com.yunke.helper.task.data.a.b = 0;
        return;
    }

    public static void f0(boolean p2)
    {
        if (!p2) {
            java.util.List v0_1 = new android.util.ArrayMap();
            com.yunke.helper.task.data.a.K = v0_1;
            v0_1.putAll(com.yunke.helper.task.data.a.J);
            com.yunke.helper.task.data.a.u.clear();
        }
        com.yunke.helper.task.data.a.I = p2;
        return;
    }

    public static void g(String p1)
    {
        com.yunke.helper.task.data.a.K.remove(p1);
        return;
    }

    public static void g0(boolean p0)
    {
        com.yunke.helper.task.data.a.p = p0;
        return;
    }

    public static int h()
    {
        return com.yunke.helper.task.data.a.k;
    }

    public static void h0(boolean p0)
    {
        com.yunke.helper.task.data.a.z = p0;
        return;
    }

    public static int i()
    {
        return com.yunke.helper.task.data.a.y;
    }

    public static void i0(String p0)
    {
        com.yunke.helper.task.data.a.w = p0;
        return;
    }

    public static com.yunke.common.net.entity.AddFriendItemEntity j(boolean p2)
    {
        com.yunke.helper.task.data.a.G = new java.util.ArrayList();
        if (p2 == null) {
            if (com.yunke.helper.task.data.a.D == null) {
                com.yunke.helper.task.data.a.D = new java.util.ArrayList();
            }
            if (!com.yunke.helper.task.data.a.D.contains(com.yunke.helper.task.data.a.b.getFriendKey())) {
                String v2_4 = ((com.yunke.common.net.entity.AddFriendItemEntity) com.yunke.helper.task.data.a.a.poll());
                if (v2_4 != null) {
                    com.yunke.helper.task.data.a.D.add(v2_4.getFriendKey());
                }
                String v2_7 = new StringBuilder();
                v2_7.append("减去一，减去之后的数量：");
                v2_7.append(com.yunke.helper.task.data.a.a.size());
                com.yunke.util.j.d(v2_7.toString());
            } else {
                com.yunke.util.j.d("当前要减去的数据已经存在了，不用减去了。");
            }
        } else {
            com.yunke.helper.task.data.a.b = ((com.yunke.common.net.entity.AddFriendItemEntity) com.yunke.helper.task.data.a.a.peek());
            String v2_15 = new StringBuilder();
            v2_15.append("当前没有减，数量：");
            v2_15.append(com.yunke.helper.task.data.a.a.size());
            com.yunke.util.j.d(v2_15.toString());
            String v2_17 = com.yunke.helper.task.data.a.b;
            if ((v2_17 != null) && (!android.text.TextUtils.isEmpty(v2_17.getMessage()))) {
                com.yunke.helper.task.data.a.G.addAll(java.util.Arrays.asList(com.yunke.helper.task.data.a.b.getMessage().split(";;")));
            }
        }
        return com.yunke.helper.task.data.a.b;
    }

    public static void j0(boolean p0)
    {
        com.yunke.helper.task.data.a.s = p0;
        return;
    }

    public static boolean k(String p1)
    {
        return com.yunke.helper.task.data.a.K.containsKey(p1);
    }

    public static void k0(boolean p0)
    {
        com.yunke.helper.task.data.a.H = p0;
        return;
    }

    public static java.util.List l(String p1)
    {
        return ((java.util.List) com.yunke.helper.task.data.a.K.get(p1));
    }

    public static int l0()
    {
        return com.yunke.helper.task.data.a.j;
    }

    public static java.util.List m()
    {
        return com.yunke.helper.task.data.a.B;
    }

    public static int m0()
    {
        return com.yunke.helper.task.data.a.f;
    }

    public static int n()
    {
        int v0_0 = com.yunke.helper.task.data.a.G;
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.size();
        }
    }

    public static String o()
    {
        return com.yunke.helper.task.data.a.v;
    }

    public static java.util.concurrent.LinkedBlockingQueue p()
    {
        return com.yunke.helper.task.data.a.a;
    }

    public static String q()
    {
        String v0_0 = com.yunke.helper.task.data.a.G;
        if ((v0_0 == null) || (v0_0.isEmpty())) {
            return "";
        } else {
            return ((String) com.yunke.helper.task.data.a.G.remove(0));
        }
    }

    public static int r()
    {
        if (com.yunke.helper.task.data.a.y <= 0) {
            return 50;
        } else {
            return ((com.yunke.helper.task.data.a.y * 60000) + (new java.util.Random().nextInt(4501) + 500));
        }
    }

    public static com.yunke.common.net.request.wechat.UserInfoBody s()
    {
        return com.yunke.helper.task.data.a.t;
    }

    public static String t()
    {
        return com.yunke.helper.task.data.a.o;
    }

    public static com.yunke.common.net.entity.AddFriendItemEntity u()
    {
        return com.yunke.helper.task.data.a.b;
    }

    public static android.util.ArrayMap v()
    {
        return com.yunke.helper.task.data.a.J;
    }

    public static String w()
    {
        return com.yunke.helper.task.data.a.w;
    }

    public static int x()
    {
        return com.yunke.helper.task.data.a.E;
    }

    public static boolean y()
    {
        if (com.yunke.helper.task.data.a.b == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean z()
    {
        return com.yunke.helper.task.data.a.C;
    }
}
