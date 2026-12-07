package com.yunke.helper.task.data;
public class r {
    private static java.util.List a;
    private static boolean b;
    private static int c;
    private static int d;

    public r()
    {
        return;
    }

    public static void a(int p1)
    {
        com.yunke.helper.task.data.r.c = (com.yunke.helper.task.data.r.c + p1);
        return;
    }

    public static void b(int p1)
    {
        com.yunke.helper.task.data.r.d = (com.yunke.helper.task.data.r.d + p1);
        return;
    }

    public static com.yunke.common.net.entity.MaterialMsgsEntity c()
    {
        if (com.yunke.helper.task.data.r.c >= com.yunke.helper.task.data.r.a.size()) {
            return 0;
        } else {
            return ((com.yunke.common.net.entity.MaterialMsgsEntity) com.yunke.helper.task.data.r.a.get(com.yunke.helper.task.data.r.c));
        }
    }

    public static java.util.List d()
    {
        return com.yunke.helper.task.data.r.a;
    }

    public static int e()
    {
        int v0 = 0;
        while (((com.yunke.helper.task.data.r.c + v0) < com.yunke.helper.task.data.r.a.size()) && (v0 < 5)) {
            boolean v1_2 = ((com.yunke.common.net.entity.MaterialMsgsEntity) com.yunke.helper.task.data.r.a.get((com.yunke.helper.task.data.r.c + v0)));
            if ((!"2".equals(v1_2.getType())) && (!"3".equals(v1_2.getType()))) {
                break;
            }
            v0++;
        }
        return v0;
    }

    public static int f()
    {
        return com.yunke.helper.task.data.r.d;
    }

    public static boolean g()
    {
        if (com.yunke.helper.task.data.r.c >= com.yunke.helper.task.data.r.a.size()) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean h()
    {
        return com.yunke.helper.task.data.r.b;
    }

    public static void i()
    {
        com.yunke.helper.task.data.r.c = 0;
        com.yunke.helper.task.data.r.d = 0;
        com.yunke.helper.task.data.r.b = 0;
        return;
    }

    public static void j(java.util.List p2)
    {
        com.yunke.helper.task.data.r.c = 0;
        com.yunke.helper.task.data.r.b = 0;
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        com.yunke.helper.task.data.r.a = v1_1;
        v1_1.addAll(p2);
        com.yunke.helper.task.data.r.d = 0;
        return;
    }
}
