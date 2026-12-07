package com.yunke.helper.task.data;
public class h {
    public static java.util.concurrent.LinkedBlockingQueue a;
    public static java.util.concurrent.LinkedBlockingQueue b;
    public static java.util.concurrent.LinkedBlockingQueue c;
    public static java.util.List d;
    public static java.util.List e;
    public static java.util.List f;
    public static java.util.List g;
    public static java.util.List h;
    public static java.util.List i;
    private static int j;
    private static int k;
    private static int l;
    private static int m;
    private static String n;
    private static String o;
    private static boolean p;
    private static int q;
    private static Long r;
    private static String s;
    private static boolean t;
    private static com.yunke.common.net.entity.BreakUpLabelItemEntity u;
    private static boolean v;
    private static boolean w;
    private static boolean x;
    private static int y;
    private static String z;

    static h()
    {
        com.yunke.helper.task.data.h.a = new java.util.concurrent.LinkedBlockingQueue();
        com.yunke.helper.task.data.h.b = new java.util.concurrent.LinkedBlockingQueue();
        com.yunke.helper.task.data.h.c = new java.util.concurrent.LinkedBlockingQueue();
        return;
    }

    public h()
    {
        return;
    }

    public static boolean A(String p2)
    {
        java.util.Iterator v0_1 = com.yunke.helper.task.data.h.c.iterator();
        while (v0_1.hasNext()) {
            if (p2.contains(((String) v0_1.next()))) {
                return 1;
            }
        }
        return 0;
    }

    public static boolean B()
    {
        return com.yunke.helper.task.data.h.v;
    }

    public static boolean C()
    {
        return com.yunke.helper.task.data.h.p;
    }

    public static boolean D()
    {
        return com.yunke.helper.task.data.h.t;
    }

    public static boolean E()
    {
        return com.yunke.helper.task.data.h.w;
    }

    public static boolean F()
    {
        return com.yunke.helper.task.data.h.x;
    }

    public static void G(int p0, int p1, String p2, String p3, java.util.List p4, Long p5)
    {
        com.yunke.helper.task.data.h.k = p0;
        com.yunke.helper.task.data.h.l = p1;
        com.yunke.helper.task.data.h.m = 0;
        com.yunke.helper.task.data.h.n = "";
        com.yunke.helper.task.data.h.o = p2;
        com.yunke.helper.task.data.h.p = 0;
        com.yunke.helper.task.data.h.q = 1;
        long v2_2 = new StringBuilder();
        v2_2.append(p3);
        v2_2.append("-");
        com.yunke.helper.task.data.h.s = v2_2.toString();
        com.yunke.helper.task.data.h.t = 0;
        if (com.yunke.helper.task.data.h.k == 1) {
            if (com.yunke.helper.task.data.h.a == null) {
                com.yunke.helper.task.data.h.a = new java.util.concurrent.LinkedBlockingQueue();
            }
            com.yunke.helper.task.data.h.a.clear();
            if (p4 != null) {
                com.yunke.helper.task.data.h.a.addAll(p4);
            }
        }
        java.util.ArrayList v0_10;
        if (p5.longValue() <= 0) {
            v0_10 = 5;
        } else {
            v0_10 = p5.longValue();
        }
        com.yunke.helper.task.data.h.r = Long.valueOf(v0_10);
        com.yunke.helper.task.data.h.d = new java.util.ArrayList();
        return;
    }

    public static void H(int p1, int p2, String p3, java.util.List p4, java.util.List p5, Long p6)
    {
        com.yunke.helper.task.data.h.k = p1;
        com.yunke.helper.task.data.h.l = p2;
        com.yunke.helper.task.data.h.m = 0;
        com.yunke.helper.task.data.h.n = "";
        com.yunke.helper.task.data.h.o = p3;
        com.yunke.helper.task.data.h.p = 0;
        com.yunke.helper.task.data.h.q = 1;
        com.yunke.helper.task.data.h.t = 0;
        if (p1 != null) {
            if (p1 == 1) {
                if (com.yunke.helper.task.data.h.a == null) {
                    com.yunke.helper.task.data.h.a = new java.util.concurrent.LinkedBlockingQueue();
                }
                com.yunke.helper.task.data.h.a.clear();
                if (p5 != null) {
                    com.yunke.helper.task.data.h.a.addAll(p5);
                }
            }
        } else {
            if (com.yunke.helper.task.data.h.b == null) {
                com.yunke.helper.task.data.h.b = new java.util.concurrent.LinkedBlockingQueue();
            }
            com.yunke.helper.task.data.h.b.clear();
            if (p4 != null) {
                com.yunke.helper.task.data.h.b.addAll(p4);
            }
        }
        java.util.ArrayList v1_14;
        com.yunke.helper.task.data.h.u = 0;
        if (p6.longValue() <= 0) {
            v1_14 = 5;
        } else {
            v1_14 = p6.longValue();
        }
        com.yunke.helper.task.data.h.r = Long.valueOf(v1_14);
        com.yunke.helper.task.data.h.d = new java.util.ArrayList();
        return;
    }

    public static void I(String p4, java.util.List p5, Long p6)
    {
        if (com.yunke.helper.task.data.h.b == null) {
            com.yunke.helper.task.data.h.b = new java.util.concurrent.LinkedBlockingQueue();
        }
        com.yunke.helper.task.data.h.b.clear();
        if (p5 != null) {
            com.yunke.helper.task.data.h.b.addAll(p5);
        }
        java.util.ArrayList v5_4;
        com.yunke.helper.task.data.h.o = p4;
        com.yunke.helper.task.data.h.p = 0;
        com.yunke.helper.task.data.h.t = 0;
        com.yunke.helper.task.data.h.d = new java.util.ArrayList();
        if (p6.longValue() <= 0) {
            v5_4 = 5;
        } else {
            v5_4 = p6.longValue();
        }
        com.yunke.helper.task.data.h.r = Long.valueOf(v5_4);
        com.yunke.helper.task.data.h.f = new java.util.ArrayList();
        com.yunke.helper.task.data.h.e = new java.util.ArrayList();
        com.yunke.helper.task.data.h.v = 0;
        return;
    }

    public static void J(String p4, java.util.List p5, Long p6, int p7)
    {
        if (com.yunke.helper.task.data.h.b == null) {
            com.yunke.helper.task.data.h.b = new java.util.concurrent.LinkedBlockingQueue();
        }
        com.yunke.helper.task.data.h.b.clear();
        if (p5 != null) {
            com.yunke.helper.task.data.h.b.addAll(p5);
        }
        Long v5_4;
        com.yunke.helper.task.data.h.o = p4;
        com.yunke.helper.task.data.h.p = 0;
        com.yunke.helper.task.data.h.t = 0;
        com.yunke.helper.task.data.h.d = new java.util.ArrayList();
        if (p6.longValue() <= 0) {
            v5_4 = 5;
        } else {
            v5_4 = p6.longValue();
        }
        com.yunke.helper.task.data.h.r = Long.valueOf(v5_4);
        com.yunke.helper.task.data.h.w = 0;
        com.yunke.helper.task.data.h.x = 0;
        com.yunke.helper.task.data.h.y = p7;
        return;
    }

    public static void K(String p4, java.util.List p5, Long p6, int p7, java.util.List p8, java.util.List p9, int p10, String p11)
    {
        com.yunke.helper.task.data.h.i = new java.util.ArrayList();
        if (com.yunke.helper.task.data.h.b == null) {
            com.yunke.helper.task.data.h.b = new java.util.concurrent.LinkedBlockingQueue();
        }
        com.yunke.helper.task.data.h.b.clear();
        if ((p5 != null) && (p5.size() > 0)) {
            com.yunke.helper.task.data.h.b.addAll(p5);
            com.yunke.helper.task.data.h.i.addAll(p5);
        }
        if (com.yunke.helper.task.data.h.c == null) {
            com.yunke.helper.task.data.h.c = new java.util.concurrent.LinkedBlockingQueue();
        }
        com.yunke.helper.task.data.h.c.clear();
        if (p4 != null) {
            com.yunke.helper.task.data.h.c.add(p4);
        }
        String v5_9;
        com.yunke.helper.task.data.h.o = p4;
        com.yunke.helper.task.data.h.p = 0;
        com.yunke.helper.task.data.h.t = 0;
        com.yunke.helper.task.data.h.d = new java.util.ArrayList();
        if (p6.longValue() <= 0) {
            v5_9 = 5;
        } else {
            v5_9 = p6.longValue();
        }
        com.yunke.helper.task.data.h.r = Long.valueOf(v5_9);
        com.yunke.helper.task.data.h.w = 0;
        com.yunke.helper.task.data.h.x = 0;
        com.yunke.helper.task.data.h.y = p7;
        com.yunke.helper.task.data.h.h = new java.util.ArrayList();
        com.yunke.helper.task.data.h.g = new java.util.ArrayList();
        if ((p8 != null) && (p8.size() > 0)) {
            com.yunke.helper.task.data.h.g.addAll(p8);
        }
        if ((p9 != null) && (p9.size() > 0)) {
            com.yunke.helper.task.data.h.h.addAll(p9);
        }
        com.yunke.helper.task.data.h.z = "0";
        com.yunke.helper.task.data.h.l = p10;
        com.yunke.helper.task.data.h.j = p10;
        java.util.List v4_12 = new StringBuilder();
        v4_12.append(p11);
        v4_12.append("-");
        com.yunke.helper.task.data.h.s = v4_12.toString();
        return;
    }

    public static void L(java.util.List p2, java.util.List p3, Long p4)
    {
        if (com.yunke.helper.task.data.h.b == null) {
            com.yunke.helper.task.data.h.b = new java.util.concurrent.LinkedBlockingQueue();
        }
        com.yunke.helper.task.data.h.b.clear();
        if (p3 != null) {
            com.yunke.helper.task.data.h.b.addAll(p3);
        }
        if (com.yunke.helper.task.data.h.c == null) {
            com.yunke.helper.task.data.h.c = new java.util.concurrent.LinkedBlockingQueue();
        }
        com.yunke.helper.task.data.h.c.clear();
        if (p2 != null) {
            com.yunke.helper.task.data.h.c.addAll(p2);
        }
        java.util.ArrayList v2_6;
        com.yunke.helper.task.data.h.p = 0;
        com.yunke.helper.task.data.h.t = 0;
        com.yunke.helper.task.data.h.d = new java.util.ArrayList();
        if (p4.longValue() <= 0) {
            v2_6 = 5;
        } else {
            v2_6 = p4.longValue();
        }
        com.yunke.helper.task.data.h.r = Long.valueOf(v2_6);
        com.yunke.helper.task.data.h.f = new java.util.ArrayList();
        com.yunke.helper.task.data.h.e = new java.util.ArrayList();
        return;
    }

    public static void M()
    {
        com.yunke.helper.task.data.h.j = 0;
        com.yunke.helper.task.data.h.z = "3";
        com.yunke.helper.task.data.h.k = 0;
        com.yunke.helper.task.data.h.m = 0;
        com.yunke.helper.task.data.h.n = "";
        com.yunke.helper.task.data.h.p = 0;
        com.yunke.helper.task.data.h.q = 1;
        com.yunke.helper.task.data.h.t = 0;
        com.yunke.helper.task.data.h.d = new java.util.ArrayList();
        return;
    }

    public static void N()
    {
        com.yunke.helper.task.data.h.i = 0;
        if (com.yunke.helper.task.data.h.c == null) {
            com.yunke.helper.task.data.h.c = new java.util.concurrent.LinkedBlockingQueue();
        }
        com.yunke.helper.task.data.h.c.clear();
        java.util.List v1_4 = com.yunke.helper.task.data.h.h;
        if (v1_4 != null) {
            com.yunke.helper.task.data.h.c.addAll(v1_4);
            com.yunke.helper.task.data.h.h = 0;
        }
        com.yunke.helper.task.data.h.p = 0;
        com.yunke.helper.task.data.h.t = 0;
        com.yunke.helper.task.data.h.d = new java.util.ArrayList();
        com.yunke.helper.task.data.h.f = new java.util.ArrayList();
        com.yunke.helper.task.data.h.e = new java.util.ArrayList();
        com.yunke.helper.task.data.h.z = "2";
        return;
    }

    public static void O()
    {
        com.yunke.helper.task.data.h.i = 0;
        if (com.yunke.helper.task.data.h.b == null) {
            com.yunke.helper.task.data.h.b = new java.util.concurrent.LinkedBlockingQueue();
        }
        com.yunke.helper.task.data.h.b.clear();
        java.util.List v1_4 = com.yunke.helper.task.data.h.g;
        if (v1_4 != null) {
            com.yunke.helper.task.data.h.b.addAll(v1_4);
            com.yunke.helper.task.data.h.g = 0;
        }
        com.yunke.helper.task.data.h.p = 0;
        com.yunke.helper.task.data.h.t = 0;
        com.yunke.helper.task.data.h.d = new java.util.ArrayList();
        com.yunke.helper.task.data.h.f = new java.util.ArrayList();
        com.yunke.helper.task.data.h.e = new java.util.ArrayList();
        com.yunke.helper.task.data.h.z = "1";
        return;
    }

    public static void P(int p0)
    {
        com.yunke.helper.task.data.h.m = p0;
        return;
    }

    public static void Q()
    {
        com.yunke.helper.task.data.h.q = (com.yunke.helper.task.data.h.q + 1);
        if (com.yunke.helper.task.data.h.k == 0) {
            com.yunke.helper.task.data.h.m = (com.yunke.helper.task.data.h.m + com.yunke.helper.task.data.h.l);
        }
        com.yunke.helper.task.data.n.e();
        return;
    }

    public static void R(String p0)
    {
        com.yunke.helper.task.data.h.n = p0;
        return;
    }

    public static void S(boolean p0)
    {
        com.yunke.helper.task.data.h.v = p0;
        return;
    }

    public static void T(boolean p0)
    {
        com.yunke.helper.task.data.h.p = p0;
        return;
    }

    public static void U(boolean p0)
    {
        com.yunke.helper.task.data.h.t = p0;
        return;
    }

    public static void V(boolean p0)
    {
        com.yunke.helper.task.data.h.w = p0;
        return;
    }

    public static void W(boolean p0)
    {
        com.yunke.helper.task.data.h.x = p0;
        return;
    }

    public static void a(String p1)
    {
        if (!com.yunke.helper.task.data.h.d.contains(p1)) {
            com.yunke.helper.task.data.h.d.add(p1);
        }
        return;
    }

    public static void b()
    {
        java.util.List v0_1 = com.yunke.helper.task.data.h.e.iterator();
        while (v0_1.hasNext()) {
            String v1_1 = ((String) v0_1.next());
            if (!com.yunke.helper.task.data.h.d.contains(v1_1)) {
                com.yunke.helper.task.data.h.d.add(v1_1);
            } else {
                if (!com.yunke.helper.task.data.h.f.contains(v1_1)) {
                    com.yunke.helper.task.data.h.f.add(v1_1);
                }
            }
        }
        com.yunke.helper.task.data.h.e.clear();
        return;
    }

    public static void c(String p1)
    {
        if (!com.yunke.helper.task.data.h.e.contains(p1)) {
            com.yunke.helper.task.data.h.e.add(p1);
        }
        return;
    }

    public static int d()
    {
        return com.yunke.helper.task.data.h.m;
    }

    public static int e()
    {
        if (com.yunke.helper.task.data.h.k != 0) {
            com.yunke.common.net.entity.BreakUpLabelItemEntity v0_17 = ((com.yunke.common.net.entity.BreakUpLabelItemEntity) com.yunke.helper.task.data.h.a.poll());
            com.yunke.helper.task.data.h.u = v0_17;
            if (v0_17 != null) {
                com.yunke.common.net.entity.BreakUpLabelItemEntity v0_5;
                if (!v0_17.getStartText().equals("0")) {
                    v0_5 = Integer.parseInt(com.yunke.helper.task.data.h.u.getStartText());
                } else {
                    v0_5 = 1;
                }
                com.yunke.helper.task.data.h.m = (v0_5 - 1);
                com.yunke.helper.task.data.h.l = (Integer.parseInt(com.yunke.helper.task.data.h.u.getEndText()) - com.yunke.helper.task.data.h.m);
                com.yunke.helper.task.data.h.u.toString();
            }
        } else {
            com.yunke.helper.task.data.h.u = 0;
        }
        if (com.yunke.helper.task.data.h.u != null) {
            return 1;
        } else {
            return -1;
        }
    }

    public static java.util.List f()
    {
        return com.yunke.helper.task.data.h.d;
    }

    public static int g()
    {
        return com.yunke.helper.task.data.h.q;
    }

    public static com.yunke.common.net.entity.BreakUpLabelItemEntity h()
    {
        if (com.yunke.helper.task.data.h.u == null) {
            int v0_4 = ((String) com.yunke.helper.task.data.h.b.poll());
            if (android.text.TextUtils.isEmpty(v0_4)) {
                com.yunke.helper.task.data.h.u = 0;
            } else {
                com.yunke.common.net.entity.BreakUpLabelItemEntity v1_1 = new com.yunke.common.net.entity.BreakUpLabelItemEntity();
                v1_1.setLabelName(v0_4);
                com.yunke.helper.task.data.h.u = v1_1;
            }
        }
        return com.yunke.helper.task.data.h.u;
    }

    public static com.yunke.common.net.entity.BreakUpLabelItemEntity i()
    {
        if (com.yunke.helper.task.data.h.u == null) {
            com.yunke.helper.task.data.h.e();
        }
        return com.yunke.helper.task.data.h.u;
    }

    public static String j()
    {
        return ((String) com.yunke.helper.task.data.h.b.poll());
    }

    public static String k(boolean p0)
    {
        if (p0 == null) {
            return ((String) com.yunke.helper.task.data.h.b.poll());
        } else {
            return ((String) com.yunke.helper.task.data.h.b.peek());
        }
    }

    public static String l()
    {
        return ((String) com.yunke.helper.task.data.h.c.poll());
    }

    public static Long m()
    {
        return com.yunke.helper.task.data.h.r;
    }

    public static String n()
    {
        return com.yunke.helper.task.data.h.z;
    }

    public static String o()
    {
        return com.yunke.helper.task.data.h.n;
    }

    public static int p()
    {
        return com.yunke.helper.task.data.h.j;
    }

    public static int q()
    {
        return com.yunke.helper.task.data.h.l;
    }

    public static String r()
    {
        return com.yunke.helper.task.data.h.o;
    }

    public static int s()
    {
        return com.yunke.helper.task.data.h.y;
    }

    public static java.util.List t()
    {
        return com.yunke.helper.task.data.h.i;
    }

    public static String u()
    {
        return com.yunke.helper.task.data.h.s;
    }

    public static java.util.List v()
    {
        return com.yunke.helper.task.data.h.h;
    }

    public static java.util.List w()
    {
        return com.yunke.helper.task.data.h.g;
    }

    public static java.util.List x()
    {
        return com.yunke.helper.task.data.h.f;
    }

    public static int y()
    {
        return com.yunke.helper.task.data.h.k;
    }

    public static boolean z(String p1)
    {
        return com.yunke.helper.task.data.h.d.contains(p1);
    }
}
