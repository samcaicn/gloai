package com.yunke.helper.task.data;
public class c {
    private static java.util.LinkedList a;
    private static int b;
    private static com.yunke.common.net.entity.AddressBookLabelSyncEntity c;
    private static boolean d;
    private static String e;
    private static String f;

    static c()
    {
        com.yunke.helper.task.data.c.a = new java.util.LinkedList();
        return;
    }

    public c()
    {
        return;
    }

    public static com.yunke.common.net.entity.AddressBookLabelSyncEntity a()
    {
        com.yunke.common.net.entity.AddressBookLabelSyncEntity v0_2 = ((com.yunke.common.net.entity.AddressBookLabelSyncEntity) com.yunke.helper.task.data.c.a.poll());
        com.yunke.helper.task.data.c.c = v0_2;
        return v0_2;
    }

    public static com.yunke.common.net.entity.AddressBookLabelSyncEntity b()
    {
        return com.yunke.helper.task.data.c.c;
    }

    public static String c()
    {
        return com.yunke.helper.task.data.c.e;
    }

    public static int d()
    {
        return com.yunke.helper.task.data.c.b;
    }

    public static String e()
    {
        return com.yunke.helper.task.data.c.f;
    }

    public static boolean f()
    {
        return com.yunke.helper.task.data.c.d;
    }

    public static void g(java.util.List p1, int p2, String p3, String p4)
    {
        if (com.yunke.helper.task.data.c.a == null) {
            com.yunke.helper.task.data.c.a = new java.util.LinkedList();
        }
        com.yunke.helper.task.data.c.a.clear();
        if (p1 != 0) {
            com.yunke.helper.task.data.c.a.addAll(p1);
        }
        com.yunke.helper.task.data.c.b = p2;
        com.yunke.helper.task.data.c.d = 0;
        com.yunke.helper.task.data.c.e = p3;
        com.yunke.helper.task.data.c.f = p4;
        return;
    }

    public static void h(boolean p0)
    {
        com.yunke.helper.task.data.c.d = p0;
        return;
    }
}
