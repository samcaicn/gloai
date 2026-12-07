package com.yunke.helper.task.data;
public class q {
    private static java.util.List a;
    private static String b;
    private static int c;
    private static int d;
    private static int e;
    private static java.util.List f;
    private static String g;
    private static boolean h;
    private static boolean i;
    private static int j;
    private static java.util.List k;
    private static java.util.LinkedList l;
    private static String m;
    private static String n;

    static q()
    {
        com.yunke.helper.task.data.q.l = new java.util.LinkedList();
        return;
    }

    public q()
    {
        return;
    }

    public static void a()
    {
        com.yunke.helper.task.data.q.j = (com.yunke.helper.task.data.q.j + 1);
        return;
    }

    public static boolean b()
    {
        int v0_0 = com.yunke.helper.task.data.q.e;
        if (v0_0 > 0) {
            com.yunke.helper.task.data.q.e = (v0_0 - 1);
            com.yunke.helper.task.data.q.j = (com.yunke.helper.task.data.q.j + 1);
        }
        if (com.yunke.helper.task.data.q.e <= 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public static int c()
    {
        return com.yunke.helper.task.data.q.j;
    }

    public static String d()
    {
        return com.yunke.helper.task.data.q.m;
    }

    public static String e()
    {
        return ((String) com.yunke.helper.task.data.q.l.poll());
    }

    public static java.util.List f()
    {
        return com.yunke.helper.task.data.q.k;
    }

    public static java.util.List g()
    {
        return com.yunke.helper.task.data.q.f;
    }

    public static int h()
    {
        return com.yunke.helper.task.data.q.d;
    }

    public static String i()
    {
        return com.yunke.helper.task.data.q.g;
    }

    public static java.util.List j()
    {
        return com.yunke.helper.task.data.q.a;
    }

    public static String k()
    {
        return com.yunke.helper.task.data.q.b;
    }

    public static String l()
    {
        return com.yunke.helper.task.data.q.n;
    }

    public static boolean m()
    {
        if (com.yunke.helper.task.data.q.e <= 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public static Boolean n(android.view.accessibility.AccessibilityNodeInfo p4, android.view.accessibility.AccessibilityNodeInfo p5, String p6, int p7, int p8, int p9)
    {
        if (p4 != null) {
            String v0_5 = new android.graphics.Rect();
            p5.getBoundsInScreen(v0_5);
            com.yunke.helper.accessibility.n.T0(((float) (v0_5.left + (v0_5.width() / 2))), ((float) (v0_5.top + (v0_5.height() / 2))), 250);
            com.yunke.helper.w0.h(1000);
            com.yunke.util.j.a("wxz:", "群组页面-，点击一次");
            if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.contact.GroupCardSelectUI")) {
                if (!p4.isClickable()) {
                    p4 = p5;
                }
                com.yunke.helper.accessibility.n.N0(p4);
                com.yunke.helper.w0.h(800);
                com.yunke.util.j.a("wxz:", "isClick---还在当前页面，在点击一次1");
            }
            if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.contact.GroupCardSelectUI")) {
                com.yunke.util.j.a("wxz:", "isClick---还在当前页面，移除，后续在点击一次2");
                com.yunke.helper.task.data.q.c = p7;
                com.yunke.helper.task.data.q.e = p8;
                com.yunke.helper.task.data.q.j = p9;
                com.yunke.helper.task.data.q.a.remove(p6);
            }
            return Boolean.TRUE;
        } else {
            return Boolean.FALSE;
        }
    }

    public static boolean o()
    {
        int v0_0 = com.yunke.helper.task.data.q.c;
        if (v0_0 > 0) {
            com.yunke.helper.task.data.q.c = (v0_0 - 1);
        }
        if (com.yunke.helper.task.data.q.c <= 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean p(String p2)
    {
        java.util.Iterator v0_1 = com.yunke.helper.task.data.q.f.iterator();
        while (v0_1.hasNext()) {
            if (((String) v0_1.next()).equals(p2)) {
                return 1;
            }
        }
        return 0;
    }

    public static boolean q(String p1)
    {
        return com.yunke.helper.task.data.q.a.contains(p1);
    }

    public static boolean r()
    {
        return com.yunke.helper.task.data.q.i;
    }

    public static boolean s()
    {
        return com.yunke.helper.task.data.q.h;
    }

    public static void t(String p1)
    {
        com.yunke.helper.task.data.q.a.add(p1);
        return;
    }

    public static void u(String p0, String p1, java.util.List p2, int p3, int p4, java.util.List p5)
    {
        com.yunke.helper.task.data.q.g = p0;
        com.yunke.helper.task.data.q.v(p1, p2, p3, p4, p5);
        return;
    }

    public static void v(String p1, java.util.List p2, int p3, int p4, java.util.List p5)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        com.yunke.helper.task.data.q.a = v0_1;
        if (p2 != null) {
            com.yunke.helper.task.data.q.f = p2;
        }
        com.yunke.helper.task.data.q.c = p3;
        com.yunke.helper.task.data.q.e = p4;
        com.yunke.helper.task.data.q.b = p1;
        com.yunke.helper.task.data.q.h = 0;
        com.yunke.helper.task.data.q.i = 0;
        com.yunke.helper.task.data.q.j = 0;
        if (p5 != null) {
            v0_1.addAll(p5);
        }
        return;
    }

    public static void w(String p1, java.util.List p2, int p3, java.util.List p4, String p5, String p6, String p7, java.util.List p8)
    {
        com.yunke.helper.task.data.q.a = new java.util.ArrayList();
        if (p2 != 0) {
            com.yunke.helper.task.data.q.f = p2;
        }
        com.yunke.helper.task.data.q.b = p1;
        com.yunke.helper.task.data.q.h = 0;
        com.yunke.helper.task.data.q.j = 0;
        if (p4 != null) {
            com.yunke.helper.task.data.q.k = p4;
        }
        com.yunke.helper.task.data.q.g = p5;
        com.yunke.helper.task.data.q.m = p6;
        com.yunke.helper.task.data.q.n = p7;
        com.yunke.helper.task.data.q.l = new java.util.LinkedList();
        if (("1".equals(p6)) && ("1".equals(com.yunke.helper.task.data.q.b))) {
            com.yunke.helper.task.data.q.l.clear();
            com.yunke.helper.task.data.q.l.addAll(com.yunke.helper.task.data.q.f);
        }
        if ((p8 == null) || (p8.size() <= 0)) {
            com.yunke.helper.task.data.q.c = p3;
            return;
        } else {
            com.yunke.helper.task.data.q.d = p3;
            com.yunke.helper.task.data.q.c = 0;
            com.yunke.helper.task.data.q.a.addAll(p8);
            return;
        }
    }

    public static void x(com.yunke.util.h p11)
    {
        p11.b = "";
        long v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_GROUP_FROM_SEND_GROUP);
        if (v0_3 != 0) {
            com.yunke.util.j.d("---scrollClickGroup---111");
            String v1_0 = 0;
            while (v1_0 < v0_3.getChildCount()) {
                android.view.accessibility.AccessibilityNodeInfo v3 = v0_3.getChild(v1_0);
                android.view.accessibility.AccessibilityNodeInfo v4 = com.yunke.helper.accessibility.n.N(v3, com.yunke.helper.util.WechatUI.ID_CHOOSE_GROUP_ITEM_GROUP_NAME);
                com.yunke.helper.accessibility.n.g0(v4);
                String v5 = com.yunke.helper.accessibility.n.g0(v4);
                p11.b = v5;
                boolean v2_4 = new StringBuilder();
                v2_4.append("---scrollClickGroup---name--");
                v2_4.append(v5);
                com.yunke.util.j.d(v2_4.toString());
                if ((!android.text.TextUtils.isEmpty(v5)) && (!com.yunke.helper.task.data.q.a.contains(v5))) {
                    com.yunke.helper.task.data.q.a.add(v5);
                    int v6_1 = com.yunke.helper.task.data.q.c;
                    int v7 = com.yunke.helper.task.data.q.e;
                    int v8 = com.yunke.helper.task.data.q.j;
                    if (!com.yunke.helper.task.data.q.o()) {
                        if (com.yunke.helper.task.data.q.m()) {
                            if (!"0".equals(com.yunke.helper.task.data.q.b)) {
                                if (!"1".equals(com.yunke.helper.task.data.q.b)) {
                                    if ("2".equals(com.yunke.helper.task.data.q.b)) {
                                        com.yunke.util.j.d("---scrollClickGroup---33333--");
                                        if (!com.yunke.helper.task.data.q.p(v5)) {
                                            com.yunke.util.j.a("群组页面，点击一次", "222");
                                            com.yunke.helper.task.data.q.n(v3, v4, v5, v6_1, v7, v8);
                                            com.yunke.helper.task.data.q.b();
                                            return;
                                        }
                                    }
                                } else {
                                    com.yunke.util.j.d("---scrollClickGroup---2222222--");
                                    if (com.yunke.helper.task.data.q.p(v5)) {
                                        com.yunke.helper.task.data.q.n(v3, v4, v5, v6_1, v7, v8);
                                        com.yunke.util.j.a("群组页面，点击一次", "111");
                                        com.yunke.helper.task.data.q.b();
                                        return;
                                    }
                                }
                            } else {
                                com.yunke.util.j.a("群组页面，点击一次", "000");
                                com.yunke.helper.task.data.q.n(v3, v4, v5, v6_1, v7, v8);
                                com.yunke.helper.task.data.q.b();
                                return;
                            }
                        } else {
                            com.yunke.util.j.d("---scrollClickGroup---已到上限--");
                            com.yunke.helper.task.TaskId.stop();
                            return;
                        }
                    } else {
                        com.yunke.util.j.d("---scrollClickGroup---未到起点--");
                    }
                }
                v1_0++;
            }
            if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p11.c())) {
                com.yunke.util.j.d("---scrollClickGroup---没数据了--");
                com.yunke.helper.accessibility.n.L0();
                com.yunke.helper.task.data.q.y(1);
                com.yunke.helper.task.TaskId.stop();
            } else {
                com.yunke.util.j.d("---scrollClickGroup---44444--");
                com.yunke.helper.accessibility.n.z0(v0_3);
                com.yunke.helper.w0.h(1300);
                com.yunke.helper.task.data.q.x(p11);
                return;
            }
        }
        return;
    }

    public static void y(boolean p0)
    {
        com.yunke.helper.task.data.q.i = p0;
        return;
    }

    public static void z(boolean p0)
    {
        com.yunke.helper.task.data.q.h = p0;
        return;
    }
}
