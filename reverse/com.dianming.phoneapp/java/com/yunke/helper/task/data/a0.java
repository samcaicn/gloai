package com.yunke.helper.task.data;
public class a0 {
    private static boolean a;
    private static com.yunke.common.net.entity.EditRemarkEntity b;
    private static com.yunke.common.net.entity.LabelsEntity c;
    private static java.util.LinkedList d;
    private static java.util.LinkedList e;
    private static String f;
    private static com.yunke.common.net.entity.BulkFriendsEntity g;
    private static java.util.LinkedList h;
    private static java.util.List i;
    private static java.util.LinkedList j;
    private static com.yunke.common.net.entity.PullGroupsEntity k;
    private static boolean l;
    private static com.yunke.common.net.entity.FriendsEntity m;
    private static java.util.LinkedList n;
    private static int o;

    public a0()
    {
        return;
    }

    public static void A(java.util.List p1)
    {
        if (com.yunke.helper.task.data.a0.n == null) {
            com.yunke.helper.task.data.a0.n = new java.util.LinkedList();
        }
        com.yunke.helper.task.data.a0.n.clear();
        if (p1 != null) {
            com.yunke.helper.task.data.a0.n.addAll(p1);
        }
        return;
    }

    public static void B(boolean p0)
    {
        com.yunke.helper.task.data.a0.l = p0;
        return;
    }

    public static void C(boolean p0)
    {
        com.yunke.helper.task.data.a0.a = p0;
        return;
    }

    public static void a(com.yunke.common.net.request.TaskBatchNewsBody p1)
    {
        com.yunke.helper.task.data.a0.i.add(p1);
        return;
    }

    public static java.util.List b()
    {
        return com.yunke.helper.task.data.a0.i;
    }

    public static com.yunke.common.net.entity.BulkFriendsEntity c()
    {
        return com.yunke.helper.task.data.a0.g;
    }

    public static com.yunke.common.net.entity.LabelsEntity d()
    {
        com.yunke.common.net.entity.LabelsEntity v0_2 = ((com.yunke.common.net.entity.LabelsEntity) com.yunke.helper.task.data.a0.e.poll());
        com.yunke.helper.task.data.a0.c = v0_2;
        return v0_2;
    }

    public static com.yunke.common.net.entity.EditRemarkEntity e()
    {
        com.yunke.common.net.entity.EditRemarkEntity v0_2 = ((com.yunke.common.net.entity.EditRemarkEntity) com.yunke.helper.task.data.a0.d.poll());
        com.yunke.helper.task.data.a0.b = v0_2;
        return v0_2;
    }

    public static com.yunke.common.net.entity.FriendsEntity f()
    {
        return com.yunke.helper.task.data.a0.m;
    }

    public static com.yunke.common.net.entity.FriendsEntity g()
    {
        com.yunke.common.net.entity.FriendsEntity v0_2 = ((com.yunke.common.net.entity.FriendsEntity) com.yunke.helper.task.data.a0.n.poll());
        com.yunke.helper.task.data.a0.m = v0_2;
        return v0_2;
    }

    public static com.yunke.common.net.entity.BulkFriendsEntity h()
    {
        com.yunke.common.net.entity.BulkFriendsEntity v0_2 = ((com.yunke.common.net.entity.BulkFriendsEntity) com.yunke.helper.task.data.a0.h.poll());
        com.yunke.helper.task.data.a0.g = v0_2;
        return v0_2;
    }

    public static String i()
    {
        return com.yunke.helper.task.data.a0.f;
    }

    public static com.yunke.common.net.entity.PullGroupsEntity j()
    {
        return com.yunke.helper.task.data.a0.k;
    }

    public static com.yunke.common.net.entity.PullGroupsEntity k()
    {
        com.yunke.common.net.entity.PullGroupsEntity v0_2 = ((com.yunke.common.net.entity.PullGroupsEntity) com.yunke.helper.task.data.a0.j.poll());
        com.yunke.helper.task.data.a0.k = v0_2;
        return v0_2;
    }

    public static com.yunke.common.net.entity.EditRemarkEntity l()
    {
        return com.yunke.helper.task.data.a0.b;
    }

    public static com.yunke.common.net.entity.LabelsEntity m()
    {
        return com.yunke.helper.task.data.a0.c;
    }

    public static java.util.LinkedList n()
    {
        return com.yunke.helper.task.data.a0.e;
    }

    public static int o()
    {
        return com.yunke.helper.task.data.a0.o;
    }

    public static java.util.LinkedList p()
    {
        return com.yunke.helper.task.data.a0.d;
    }

    public static java.util.LinkedList q()
    {
        return com.yunke.helper.task.data.a0.h;
    }

    public static boolean r()
    {
        return com.yunke.helper.task.data.a0.l;
    }

    public static boolean s()
    {
        return com.yunke.helper.task.data.a0.a;
    }

    public static void t(java.util.List p1)
    {
        com.yunke.helper.task.data.a0.a = 0;
        if (com.yunke.helper.task.data.a0.d == null) {
            com.yunke.helper.task.data.a0.d = new java.util.LinkedList();
        }
        com.yunke.helper.task.data.a0.d.clear();
        if (p1 != null) {
            com.yunke.helper.task.data.a0.d.addAll(p1);
        }
        return;
    }

    public static void u(java.util.List p2, int p3)
    {
        if (p3 != 1) {
            if (com.yunke.helper.task.data.a0.h == null) {
                com.yunke.helper.task.data.a0.h = new java.util.LinkedList();
            }
            com.yunke.helper.task.data.a0.h.clear();
            if (p2 != null) {
                com.yunke.helper.task.data.a0.h.addAll(p2);
            }
            java.util.List v2_3 = ((com.yunke.common.net.entity.BulkFriendsEntity) com.yunke.helper.task.data.a0.h.poll());
            com.yunke.helper.task.data.a0.g = v2_3;
            com.yunke.helper.task.data.a0.A(v2_3.getFriends());
        } else {
            java.util.List v2_6 = ((com.yunke.common.net.entity.BulkFriendsEntity) p2.get(0));
            com.yunke.helper.task.data.a0.g = v2_6;
            com.yunke.helper.task.data.a0.A(v2_6.getFriends());
        }
        com.yunke.helper.task.data.a0.i = new java.util.ArrayList();
        com.yunke.helper.task.data.a0.l = 0;
        return;
    }

    public static void v(java.util.List p0, int p1, int p2)
    {
        com.yunke.helper.task.data.a0.u(p0, p1);
        com.yunke.helper.task.data.a0.o = p2;
        return;
    }

    public static void w(java.util.List p0, String p1)
    {
        com.yunke.helper.task.data.a0.a = 0;
        if (com.yunke.helper.task.data.a0.e == null) {
            com.yunke.helper.task.data.a0.e = new java.util.LinkedList();
        }
        com.yunke.helper.task.data.a0.e.clear();
        if (p0 != null) {
            com.yunke.helper.task.data.a0.e.addAll(p0);
        }
        com.yunke.helper.task.data.a0.f = "";
        return;
    }

    public static void x(java.util.List p1)
    {
        if (com.yunke.helper.task.data.a0.j == null) {
            com.yunke.helper.task.data.a0.j = new java.util.LinkedList();
        }
        com.yunke.helper.task.data.a0.j.clear();
        if (p1 != 0) {
            com.yunke.helper.task.data.a0.j.addAll(p1);
        }
        com.yunke.helper.task.data.a0.i = new java.util.ArrayList();
        com.yunke.helper.task.data.a0.a = 0;
        return;
    }

    public static void y(com.yunke.common.net.entity.FriendsEntity p0)
    {
        com.yunke.helper.task.data.a0.m = p0;
        return;
    }

    public static void z(String p0)
    {
        com.yunke.helper.task.data.a0.f = p0;
        return;
    }
}
