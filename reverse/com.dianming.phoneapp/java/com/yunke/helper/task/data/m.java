package com.yunke.helper.task.data;
public class m {
    private static java.util.LinkedList a;
    private static com.yunke.repository.db.table.PhoneAddressBookModel b;
    private static String c;
    private static java.util.List d;
    private static java.util.List e;
    private static java.util.List f;
    private static int g;
    private static boolean h;
    private static boolean i;
    private static boolean j;
    private static String k;

    static m()
    {
        com.yunke.helper.task.data.m.a = new java.util.LinkedList();
        return;
    }

    public m()
    {
        return;
    }

    public static void a()
    {
        com.yunke.helper.task.data.m.h = 0;
        return;
    }

    public static com.yunke.repository.db.table.PhoneAddressBookModel b()
    {
        return com.yunke.helper.task.data.m.b;
    }

    public static com.yunke.repository.db.table.PhoneAddressBookModel c()
    {
        com.yunke.repository.db.table.PhoneAddressBookModel v0_2 = ((com.yunke.repository.db.table.PhoneAddressBookModel) com.yunke.helper.task.data.m.a.poll());
        com.yunke.helper.task.data.m.b = v0_2;
        return v0_2;
    }

    public static java.util.List d()
    {
        return com.yunke.helper.task.data.m.f;
    }

    public static int e()
    {
        return com.yunke.helper.task.data.m.g;
    }

    public static java.util.List f()
    {
        return com.yunke.helper.task.data.m.e;
    }

    public static String g()
    {
        return com.yunke.helper.task.data.m.k;
    }

    public static java.util.List h()
    {
        return com.yunke.helper.task.data.m.d;
    }

    public static String i()
    {
        return com.yunke.helper.task.data.m.c;
    }

    public static boolean j(String p1)
    {
        return com.yunke.helper.task.data.m.e.contains(p1);
    }

    public static boolean k()
    {
        return com.yunke.helper.task.data.m.i;
    }

    public static boolean l()
    {
        return com.yunke.helper.task.data.m.j;
    }

    public static boolean m(String p2)
    {
        java.util.Iterator v0_1 = com.yunke.helper.task.data.m.f.iterator();
        while (v0_1.hasNext()) {
            if (p2.contains(((String) v0_1.next()))) {
                return 1;
            }
        }
        return 0;
    }

    public static boolean n()
    {
        return com.yunke.helper.task.data.m.h;
    }

    public static void o(String p0, java.util.List p1, String p2, int p3, String p4, boolean p5, boolean p6, java.util.List p7)
    {
        com.yunke.helper.task.data.m.c = p0;
        if (com.yunke.helper.task.data.m.a == null) {
            com.yunke.helper.task.data.m.a = new java.util.LinkedList();
        }
        com.yunke.helper.task.data.m.a.clear();
        com.yunke.helper.task.data.m.a.addAll(p1);
        com.yunke.helper.task.data.m.e = new java.util.ArrayList();
        com.yunke.helper.task.data.m.f = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(p2)) {
            com.yunke.helper.task.data.m.e.addAll(java.util.Arrays.asList(p2.split("#")));
        }
        com.yunke.helper.task.data.m.g = p3;
        if (!android.text.TextUtils.isEmpty(p4)) {
            com.yunke.helper.task.data.m.f.addAll(java.util.Arrays.asList(p4.split("#")));
        }
        com.yunke.helper.task.data.m.i = p5;
        com.yunke.helper.task.data.m.j = p6;
        com.yunke.helper.task.data.m.d = p7;
        com.yunke.helper.task.data.m.k = "";
        return;
    }

    public static void p()
    {
        com.yunke.helper.task.data.m.b = 0;
        return;
    }

    public static void q(String p0)
    {
        com.yunke.helper.task.data.m.k = p0;
        return;
    }

    public static void r(boolean p0)
    {
        com.yunke.helper.task.data.m.h = p0;
        return;
    }
}
