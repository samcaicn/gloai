package com.yunke.helper.task.data;
public class v0 {
    private static java.util.LinkedList a = None;
    private static String b = "";
    private static String c = "";
    private static String d = "";
    private static boolean e = False;
    private static int f = 0;
    private static final int g = 50;
    private static boolean h;

    static v0()
    {
        com.yunke.helper.task.data.v0.a = new java.util.LinkedList();
        return;
    }

    public v0()
    {
        return;
    }

    static bridge synthetic java.util.LinkedList a()
    {
        return com.yunke.helper.task.data.v0.a;
    }

    static bridge synthetic int b()
    {
        return com.yunke.helper.task.data.v0.f;
    }

    static bridge synthetic void c(boolean p0)
    {
        com.yunke.helper.task.data.v0.e = p0;
        return;
    }

    static bridge synthetic void d(int p0)
    {
        com.yunke.helper.task.data.v0.f = p0;
        return;
    }

    static bridge synthetic void e()
    {
        com.yunke.helper.task.data.v0.f();
        return;
    }

    private static void f()
    {
        if (!com.yunke.helper.task.data.v0.e) {
            com.yunke.helper.task.data.v0.f = (com.yunke.helper.task.data.v0.f + 1);
            com.yunke.common.net.d.with().c1(new com.yunke.common.net.request.AssociatedBody().setPageNum(com.yunke.helper.task.data.v0.f).setPageSize(50).setTaskKey(com.yunke.helper.task.TaskId.get().mTaskKey)).enqueue(new com.yunke.helper.task.data.v0$a());
        }
        return;
    }

    public static String g()
    {
        String v0_3 = ((com.yunke.common.net.entity.AssociatedEntity) com.yunke.helper.task.data.v0.a.poll());
        if (v0_3 != null) {
            com.yunke.helper.task.data.v0.a.size();
            v0_3.toString();
        }
        String v2;
        String v1_0 = "";
        if (v0_3 == null) {
            v2 = "";
        } else {
            v2 = v0_3.getPhone();
        }
        com.yunke.helper.task.data.v0.c = v2;
        if (v0_3 != null) {
            v1_0 = v0_3.getId();
        }
        com.yunke.helper.task.data.v0.d = v1_0;
        com.yunke.helper.task.data.v0.f();
        return com.yunke.helper.task.data.v0.c;
    }

    public static String h()
    {
        return com.yunke.helper.task.data.v0.b;
    }

    public static String i()
    {
        return com.yunke.helper.task.data.v0.d;
    }

    public static String j()
    {
        return com.yunke.helper.task.data.v0.c;
    }

    public static boolean k()
    {
        return com.yunke.helper.task.data.v0.h;
    }

    public static boolean l()
    {
        if (com.yunke.helper.task.data.v0.a.size() != 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public static void m(java.util.List p1, boolean p2, boolean p3)
    {
        if (com.yunke.helper.task.data.v0.a == null) {
            com.yunke.helper.task.data.v0.a = new java.util.LinkedList();
        }
        com.yunke.helper.task.data.v0.a.clear();
        if (p1 != 0) {
            com.yunke.helper.task.data.v0.a.addAll(p1);
        }
        com.yunke.helper.task.data.v0.b = "";
        com.yunke.helper.task.data.v0.c = "";
        com.yunke.helper.task.data.v0.e = p2;
        com.yunke.helper.task.data.v0.f = 1;
        com.yunke.helper.task.data.v0.h = p3;
        return;
    }

    public static void n(String p0)
    {
        com.yunke.helper.task.data.v0.b = p0;
        return;
    }
}
