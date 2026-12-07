package com.yunke.helper.task.data;
public class j {
    private static java.util.LinkedList a;
    public static java.util.concurrent.LinkedBlockingQueue b;
    private static java.util.List c;
    private static int d;
    private static boolean e;
    private static int f;
    private static com.yunke.common.net.entity.AddressBookChattingGroupEntity g;
    private static int h;
    private static java.util.List i;
    private static boolean j;
    private static java.util.List k;
    private static int l;
    private static int m;
    private static int n;
    private static String o;
    private static int p;
    private static int q;

    static j()
    {
        com.yunke.helper.task.data.j.a = new java.util.LinkedList();
        com.yunke.helper.task.data.j.b = new java.util.concurrent.LinkedBlockingQueue();
        return;
    }

    public j()
    {
        return;
    }

    public static void A(String p1, int p2, String p3, java.util.List p4, int p5, int p6, java.util.List p7)
    {
        com.yunke.helper.task.data.j.x(1, p2, p3, p6);
        com.yunke.helper.task.data.j.n = 0;
        com.yunke.helper.task.data.j.o = p1;
        java.util.List v1_4 = new java.util.ArrayList();
        com.yunke.helper.task.data.j.k = v1_4;
        if (p4 != null) {
            v1_4.addAll(p4);
        }
        if ((p7 == null) || (p7.isEmpty())) {
            com.yunke.helper.task.data.j.m = p5;
            return;
        } else {
            com.yunke.helper.task.data.j.c.addAll(p7);
            com.yunke.helper.task.data.j.q = p5;
            com.yunke.helper.task.data.j.m = 0;
            return;
        }
    }

    public static void B(java.util.List p2, int p3, int p4, java.util.List p5, int p6)
    {
        com.yunke.helper.task.data.j.e = 0;
        com.yunke.helper.task.data.j.c = new java.util.ArrayList();
        com.yunke.helper.task.data.j.d = p4;
        com.yunke.helper.task.data.j.f = p3;
        if (p4 != 0) {
            if (com.yunke.helper.task.data.j.b == null) {
                com.yunke.helper.task.data.j.b = new java.util.concurrent.LinkedBlockingQueue();
            }
            com.yunke.helper.task.data.j.b.clear();
            if (p5 != null) {
                com.yunke.helper.task.data.j.b.addAll(p5);
            }
        } else {
            if (com.yunke.helper.task.data.j.a == null) {
                com.yunke.helper.task.data.j.a = new java.util.LinkedList();
            }
            com.yunke.helper.task.data.j.a.clear();
            if (p2 != null) {
                com.yunke.helper.task.data.j.a.addAll(p2);
            }
        }
        com.yunke.helper.task.data.j.h = 0;
        com.yunke.helper.task.data.j.j = 0;
        com.yunke.helper.task.data.j.l = 0;
        com.yunke.helper.task.data.j.m = p6;
        com.yunke.helper.task.data.j.n = 0;
        return;
    }

    public static void C()
    {
        com.yunke.helper.task.data.j.l = 0;
        return;
    }

    public static void D()
    {
        com.yunke.helper.task.data.j.l = (com.yunke.helper.task.data.j.l + 1);
        return;
    }

    public static void E(boolean p0)
    {
        com.yunke.helper.task.data.j.j = p0;
        return;
    }

    public static void F(boolean p0)
    {
        com.yunke.helper.task.data.j.e = p0;
        return;
    }

    public static void G()
    {
        com.yunke.helper.task.data.j.m = (com.yunke.helper.task.data.j.m - 1);
        return;
    }

    public static void a()
    {
        com.yunke.helper.task.data.j.h = (com.yunke.helper.task.data.j.h + 1);
        return;
    }

    public static void b()
    {
        com.yunke.helper.task.data.j.n = (com.yunke.helper.task.data.j.n + 1);
        return;
    }

    public static void c(String p1)
    {
        com.yunke.helper.task.data.j.c.add(p1);
        return;
    }

    public static void d()
    {
        com.yunke.helper.task.data.j.h = 0;
        return;
    }

    public static int e()
    {
        return com.yunke.helper.task.data.j.h;
    }

    public static com.yunke.common.net.entity.AddressBookChattingGroupEntity f()
    {
        com.yunke.common.net.entity.AddressBookChattingGroupEntity v0_2 = ((com.yunke.common.net.entity.AddressBookChattingGroupEntity) com.yunke.helper.task.data.j.a.poll());
        com.yunke.helper.task.data.j.g = v0_2;
        return v0_2;
    }

    public static String g(boolean p0)
    {
        if (p0 == null) {
            return ((String) com.yunke.helper.task.data.j.b.poll());
        } else {
            return ((String) com.yunke.helper.task.data.j.b.peek());
        }
    }

    public static int h()
    {
        return com.yunke.helper.task.data.j.l;
    }

    public static int i()
    {
        return com.yunke.helper.task.data.j.f;
    }

    public static int j()
    {
        return com.yunke.helper.task.data.j.n;
    }

    public static com.yunke.common.net.entity.AddressBookChattingGroupEntity k()
    {
        return com.yunke.helper.task.data.j.g;
    }

    public static int l()
    {
        return com.yunke.helper.task.data.j.d;
    }

    public static int m()
    {
        return com.yunke.helper.task.data.j.q;
    }

    public static java.util.List n()
    {
        return com.yunke.helper.task.data.j.c;
    }

    public static String o()
    {
        return com.yunke.helper.task.data.j.o;
    }

    public static boolean p(String p1)
    {
        return com.yunke.helper.task.data.j.k.contains(p1);
    }

    public static int q()
    {
        return com.yunke.helper.task.data.j.p;
    }

    public static int r()
    {
        return com.yunke.helper.task.data.j.m;
    }

    public static boolean s(String p2)
    {
        java.util.Iterator v0_1 = com.yunke.helper.task.data.j.i.iterator();
        while (v0_1.hasNext()) {
            if (((String) v0_1.next()).equals(p2)) {
                return 1;
            }
        }
        return 0;
    }

    public static boolean t(String p1)
    {
        return com.yunke.helper.task.data.j.c.contains(p1);
    }

    public static boolean u(String p1)
    {
        return com.yunke.helper.task.data.j.i.contains(p1);
    }

    public static boolean v()
    {
        return com.yunke.helper.task.data.j.j;
    }

    public static boolean w()
    {
        return com.yunke.helper.task.data.j.e;
    }

    public static void x(int p2, int p3, String p4, int p5)
    {
        com.yunke.helper.task.data.j.e = 0;
        com.yunke.helper.task.data.j.c = new java.util.ArrayList();
        com.yunke.helper.task.data.j.d = p3;
        com.yunke.helper.task.data.j.f = p2;
        com.yunke.helper.task.data.j.h = 0;
        com.yunke.helper.task.data.j.j = 0;
        if (p3 != 1) {
            if ((p3 == 3) || ((p3 == 5) || (p3 == 6))) {
                int v2_5 = new java.util.ArrayList();
                com.yunke.helper.task.data.j.i = v2_5;
                v2_5.addAll(java.util.Arrays.asList(p4.split(",")));
            }
        } else {
            if (com.yunke.helper.task.data.j.b == null) {
                com.yunke.helper.task.data.j.b = new java.util.concurrent.LinkedBlockingQueue();
            }
            com.yunke.helper.task.data.j.b.clear();
            com.yunke.helper.task.data.j.b.addAll(java.util.Arrays.asList(p4.split(",")));
        }
        com.yunke.helper.task.data.j.l = 0;
        com.yunke.helper.task.data.j.n = 0;
        com.yunke.helper.task.data.j.p = p5;
        return;
    }

    public static void y(int p0, int p1, String p2, int p3, java.util.List p4, int p5)
    {
        com.yunke.helper.task.data.j.x(p0, p1, p2, p3);
        com.yunke.helper.task.data.j.m = p5;
        if ((p4 != null) && (!p4.isEmpty())) {
            com.yunke.helper.task.data.j.c.addAll(p4);
            com.yunke.helper.task.data.j.q = p5;
            com.yunke.helper.task.data.j.m = 0;
        }
        return;
    }

    public static void z(int p0, int p1, String p2, java.util.List p3, int p4, int p5, java.util.List p6)
    {
        com.yunke.helper.task.data.j.x(p0, p1, p2, p5);
        com.yunke.helper.task.data.j.n = 0;
        java.util.List v1_4 = new java.util.ArrayList();
        com.yunke.helper.task.data.j.k = v1_4;
        if (p3 != null) {
            v1_4.addAll(p3);
        }
        if ((p6 == null) || (p6.isEmpty())) {
            com.yunke.helper.task.data.j.m = p4;
            return;
        } else {
            com.yunke.helper.task.data.j.c.addAll(p6);
            com.yunke.helper.task.data.j.q = p4;
            com.yunke.helper.task.data.j.m = 0;
            return;
        }
    }
}
