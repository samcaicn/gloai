package com.yunke.helper.task.data;
public class x {
    private static java.util.LinkedList a;
    private static java.util.LinkedList b;
    private static java.util.ArrayList c;
    private static java.util.ArrayList d;
    private static java.util.Set e;
    private static boolean f;
    private static boolean g;
    private static boolean h;
    private static boolean i;
    private static boolean j;
    private static String k;
    private static String l;
    private static String m;
    private static int n;
    private static int o;
    private static int p;
    private static int q;
    private static int r;
    private static int s;
    private static boolean t;
    private static int u;
    private static int v;

    static x()
    {
        com.yunke.helper.task.data.x.a = new java.util.LinkedList();
        com.yunke.helper.task.data.x.b = new java.util.LinkedList();
        com.yunke.helper.task.data.x.e = new java.util.HashSet();
        return;
    }

    public x()
    {
        return;
    }

    public static void A()
    {
        com.yunke.helper.task.data.x.a.addAll(com.yunke.helper.task.data.x.c);
        com.yunke.helper.task.data.x.p = (com.yunke.helper.task.data.x.p + com.yunke.helper.task.data.x.q);
        com.yunke.helper.task.data.x.q = 0;
        com.yunke.helper.task.data.x.c = new java.util.ArrayList();
        return;
    }

    public static void B(String p2, String p3, java.util.List p4, java.util.List p5, int p6, int p7, int p8, boolean p9, int p10, int p11)
    {
        if (com.yunke.helper.task.data.x.a == null) {
            com.yunke.helper.task.data.x.a = new java.util.LinkedList();
        }
        com.yunke.helper.task.data.x.a.clear();
        if ((p5 == null) || (p5.size() <= 0)) {
            com.yunke.helper.task.data.x.n = p6;
        } else {
            com.yunke.helper.task.data.x.a.addAll(p5);
            com.yunke.helper.task.data.x.n = 0;
            com.yunke.helper.task.data.x.s = p6;
        }
        com.yunke.helper.task.data.x.m = p3;
        com.yunke.helper.task.data.x.k = p2;
        if (!"0".equals(p3)) {
            com.yunke.helper.task.data.x.C(p3, p4);
        }
        com.yunke.helper.task.data.x.c = new java.util.ArrayList();
        com.yunke.helper.task.data.x.h = 0;
        com.yunke.helper.task.data.x.i = 0;
        com.yunke.helper.task.data.x.o = p7;
        com.yunke.helper.task.data.x.j = 0;
        com.yunke.helper.task.data.x.p = 0;
        com.yunke.helper.task.data.x.q = 0;
        com.yunke.helper.task.data.x.r = p8;
        com.yunke.helper.task.data.x.d = new java.util.ArrayList();
        com.yunke.helper.task.data.x.t = p9;
        com.yunke.helper.task.data.x.v = p10;
        com.yunke.helper.task.data.x.u = p11;
        com.yunke.helper.task.data.x.g = 0;
        com.yunke.helper.task.data.x.f = 0;
        return;
    }

    private static void C(String p2, java.util.List p3)
    {
        if (!"1".equals(p2)) {
            if ("2".equals(p2)) {
                if (com.yunke.helper.task.data.x.e == null) {
                    com.yunke.helper.task.data.x.e = new java.util.HashSet();
                }
                com.yunke.helper.task.data.x.e.clear();
                java.util.Iterator v2_5 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
                if (!android.text.TextUtils.isEmpty(v2_5)) {
                    java.util.Iterator v2_7 = ((java.util.List) new com.google.gson.Gson().fromJson(v2_5, new com.yunke.helper.task.data.x$a().getType()));
                    if ((v2_7 != null) && (v2_7.size() > 0)) {
                        java.util.Iterator v2_8 = v2_7.iterator();
                        while (v2_8.hasNext()) {
                            java.util.Collection v0_10 = ((com.yunke.helper.task.data.LabelEntity) v2_8.next());
                            if (p3.contains(v0_10.getLabelName())) {
                                java.util.Collection v0_11 = v0_10.getLabelFriends();
                                java.util.Objects.requireNonNull(v0_11);
                                com.yunke.helper.task.data.x.e.addAll(((java.util.Collection) v0_11));
                            }
                        }
                    }
                }
            }
            return;
        } else {
            if (com.yunke.helper.task.data.x.b == null) {
                com.yunke.helper.task.data.x.b = new java.util.LinkedList();
            }
            com.yunke.helper.task.data.x.b.clear();
            com.yunke.helper.task.data.x.b.addAll(p3);
            return;
        }
    }

    public static void D(boolean p0)
    {
        com.yunke.helper.task.data.x.j = p0;
        return;
    }

    public static void E(boolean p0)
    {
        com.yunke.helper.task.data.x.i = p0;
        return;
    }

    public static void F(boolean p0)
    {
        com.yunke.helper.task.data.x.g = p0;
        return;
    }

    public static void G(boolean p0)
    {
        com.yunke.helper.task.data.x.f = p0;
        return;
    }

    public static void H(boolean p0)
    {
        com.yunke.helper.task.data.x.h = p0;
        return;
    }

    public static void a(String p1)
    {
        com.yunke.helper.task.data.x.d.add(p1);
        com.yunke.helper.task.data.x.l = "";
        return;
    }

    public static void b(String p1)
    {
        com.yunke.helper.task.data.x.a.add(p1);
        return;
    }

    public static void c(String p1)
    {
        com.yunke.helper.task.data.x.c.add(p1);
        return;
    }

    public static String d()
    {
        if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.x.l)) {
            com.yunke.helper.task.data.x.l = ((String) com.yunke.helper.task.data.x.b.poll());
        }
        return com.yunke.helper.task.data.x.l;
    }

    public static String e()
    {
        return com.yunke.helper.task.data.x.k;
    }

    public static boolean f(String p1)
    {
        return com.yunke.helper.task.data.x.e.contains(p1);
    }

    public static int g()
    {
        int v0_0 = com.yunke.helper.task.data.x.s;
        if (v0_0 <= 0) {
            return com.yunke.helper.task.data.x.p;
        } else {
            return (v0_0 + com.yunke.helper.task.data.x.p);
        }
    }

    public static int h()
    {
        return com.yunke.helper.task.data.x.v;
    }

    public static int i()
    {
        return com.yunke.helper.task.data.x.o;
    }

    public static int j()
    {
        return com.yunke.helper.task.data.x.u;
    }

    public static java.util.LinkedList k()
    {
        return com.yunke.helper.task.data.x.a;
    }

    public static int l()
    {
        return com.yunke.helper.task.data.x.r;
    }

    public static int m()
    {
        return com.yunke.helper.task.data.x.n;
    }

    public static int n()
    {
        return com.yunke.helper.task.data.x.q;
    }

    public static java.util.ArrayList o()
    {
        return com.yunke.helper.task.data.x.c;
    }

    public static String p()
    {
        return com.yunke.helper.task.data.x.m;
    }

    public static boolean q(String p1)
    {
        if ((com.yunke.helper.task.data.x.a.contains(p1)) || (com.yunke.helper.task.data.x.c.contains(p1))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean r(String p1)
    {
        return com.yunke.helper.task.data.x.d.contains(p1);
    }

    public static boolean s()
    {
        int v0_1 = (com.yunke.helper.task.data.x.q + 1);
        com.yunke.helper.task.data.x.q = v0_1;
        int v2 = com.yunke.helper.task.data.x.n;
        if ((v2 > 0) && ((com.yunke.helper.task.data.x.p < v2) && (v0_1 < v2))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean t()
    {
        return com.yunke.helper.task.data.x.t;
    }

    public static boolean u()
    {
        return com.yunke.helper.task.data.x.j;
    }

    public static boolean v()
    {
        return com.yunke.helper.task.data.x.i;
    }

    public static boolean w()
    {
        return com.yunke.helper.task.data.x.g;
    }

    public static boolean x()
    {
        return com.yunke.helper.task.data.x.f;
    }

    public static boolean y()
    {
        return com.yunke.helper.task.data.x.h;
    }

    public static void z()
    {
        com.yunke.helper.task.data.x.l = "";
        return;
    }
}
