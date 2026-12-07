package com.yunke.helper.task.data;
public class b {
    public static java.util.LinkedList a;
    public static java.util.Set b;
    public static java.util.Set c;
    private static String d;
    private static String e;
    private static String f;
    private static int g;
    private static boolean h;
    private static boolean i;
    private static boolean j;
    private static String k;
    private static String l;
    private static int m;
    private static String n;
    public static int o;
    private static String p;
    private static boolean q;
    private static boolean r;
    private static String s;
    private static java.util.List t;
    private static java.util.List u;
    private static String v;
    private static String w;

    static b()
    {
        com.yunke.helper.task.data.b.a = new java.util.LinkedList();
        com.yunke.helper.task.data.b.b = new java.util.HashSet();
        com.yunke.helper.task.data.b.c = new java.util.HashSet();
        return;
    }

    public b()
    {
        return;
    }

    public static boolean A()
    {
        return com.yunke.helper.task.data.b.a.isEmpty();
    }

    public static boolean B(String p2)
    {
        java.util.Iterator v0_1 = com.yunke.helper.task.data.b.u.iterator();
        while (v0_1.hasNext()) {
            if (p2.contains(((String) v0_1.next()))) {
                return 1;
            }
        }
        return 0;
    }

    public static boolean C()
    {
        return com.yunke.helper.task.data.b.q;
    }

    public static boolean D()
    {
        return com.yunke.helper.task.data.b.r;
    }

    public static String E()
    {
        return com.yunke.helper.task.data.b.l;
    }

    public static String F()
    {
        return com.yunke.helper.task.data.b.e;
    }

    public static String G()
    {
        return com.yunke.helper.task.data.b.k;
    }

    public static void H(String p2, String p3, int p4, boolean p5)
    {
        if (com.yunke.helper.task.data.b.a == null) {
            com.yunke.helper.task.data.b.a = new java.util.LinkedList();
        }
        com.yunke.helper.task.data.b.a.clear();
        com.yunke.helper.task.data.b.b.clear();
        com.yunke.helper.task.data.b.c.clear();
        com.yunke.helper.task.data.b.d = 0;
        com.yunke.helper.task.data.b.i = 0;
        com.yunke.helper.task.data.b.e = 0;
        com.yunke.helper.task.data.b.g = 0;
        com.yunke.helper.task.data.b.f = 0;
        com.yunke.helper.task.data.b.h = 0;
        com.yunke.helper.task.data.b.j = 1;
        com.yunke.helper.task.data.b.o = p4;
        com.yunke.helper.task.data.b.k = p2;
        com.yunke.helper.task.data.b.l = p3;
        com.yunke.helper.task.data.b.r = p5;
        return;
    }

    public static void I(String p2, String p3, String p4, int p5, int p6, int p7, String p8, String p9, String p10, String p11, String p12)
    {
        if (com.yunke.helper.task.data.b.a == null) {
            com.yunke.helper.task.data.b.a = new java.util.LinkedList();
        }
        com.yunke.helper.task.data.b.a.clear();
        com.yunke.helper.task.data.b.b.clear();
        com.yunke.helper.task.data.b.c.clear();
        com.yunke.helper.task.data.b.d = 0;
        com.yunke.helper.task.data.b.i = 0;
        com.yunke.helper.task.data.b.e = p2;
        com.yunke.helper.task.data.b.g = p5;
        com.yunke.helper.task.data.b.f = p4;
        com.yunke.helper.task.data.b.h = 0;
        com.yunke.helper.task.data.b.j = 1;
        com.yunke.helper.task.data.b.l = 0;
        com.yunke.helper.task.data.b.m = p6;
        com.yunke.helper.task.data.b.n = p3;
        com.yunke.helper.task.data.b.o = p7;
        com.yunke.helper.task.data.b.p = p8;
        com.yunke.helper.task.data.b.q = 0;
        com.yunke.helper.task.data.b.t = new java.util.ArrayList();
        com.yunke.helper.task.data.b.u = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(p9)) {
            com.yunke.helper.task.data.b.t.addAll(java.util.Arrays.asList(p9.split("#")));
        }
        com.yunke.helper.task.data.b.s = p10;
        if (!android.text.TextUtils.isEmpty(p11)) {
            com.yunke.helper.task.data.b.u.addAll(java.util.Arrays.asList(p11.split("#")));
        }
        com.yunke.helper.task.data.b.v = p12;
        com.yunke.helper.task.data.b.w = "";
        return;
    }

    public static void J(String p1)
    {
        com.yunke.helper.task.data.b.h = 0;
        com.yunke.helper.task.data.b.l = p1;
        return;
    }

    public static void K(android.view.accessibility.AccessibilityNodeInfo p2, com.yunke.util.h p3)
    {
        p3.b = "";
        long v0_7 = com.yunke.helper.accessibility.n.T("群聊名称");
        if ((com.yunke.helper.accessibility.n.T("删除并退出") == null) && (v0_7 == 0)) {
            p3.b = com.yunke.util.h.b(p2);
            com.yunke.helper.w0.g();
            if ((com.yunke.helper.task.TaskId.get().mCurrentId > 0) && (p3.c())) {
                com.yunke.helper.accessibility.n.F1(p2);
                com.yunke.helper.w0.h(1300);
                com.yunke.helper.task.data.b.K(p2, p3);
            }
        }
        return;
    }

    public static void L()
    {
        com.yunke.helper.task.data.b.i = 0;
        return;
    }

    public static void M()
    {
        com.yunke.helper.task.data.b.i = 1;
        return;
    }

    public static void N(boolean p0)
    {
        com.yunke.helper.task.data.b.h = p0;
        return;
    }

    public static void O(String p2)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("---设置提前昵称--");
        v0_1.append(p2);
        com.yunke.util.j.d(v0_1.toString());
        com.yunke.helper.task.data.b.w = p2;
        return;
    }

    public static void P(String p0)
    {
        com.yunke.helper.task.data.b.v = p0;
        return;
    }

    public static void Q(boolean p0)
    {
        com.yunke.helper.task.data.b.q = p0;
        return;
    }

    public static int R()
    {
        return com.yunke.helper.task.data.b.g;
    }

    public static void S()
    {
        com.yunke.helper.task.data.o0.K(1);
        com.yunke.helper.task.TaskId.stop();
        return;
    }

    public static boolean T()
    {
        return com.yunke.helper.task.data.b.j;
    }

    public static void a(int p1, String p2)
    {
        com.yunke.helper.task.data.b.a.add(p1, p2);
        return;
    }

    public static void b(String p1)
    {
        com.yunke.helper.task.data.b.a.add(p1);
        return;
    }

    public static void c()
    {
        com.yunke.helper.task.data.b.o = (com.yunke.helper.task.data.b.o - 1);
        return;
    }

    public static void d(com.yunke.util.h p12)
    {
        com.yunke.util.j.c("wxz", "--clickFriend2ContactInfo----");
        if (com.yunke.helper.task.data.b.T()) {
            com.yunke.util.j.c("wxz", "--clickFriend2ContactInfo----111");
            if (com.yunke.helper.task.data.b.x()) {
                com.yunke.util.j.c("wxz", "--clickFriend2ContactInfo----222");
                int v0_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ANDROID_LIST_VIEW);
                if (v0_6 != 0) {
                    com.yunke.util.j.c("wxz", "--clickFriend2ContactInfo----333");
                    long v2_4 = v0_6.findAccessibilityNodeInfosByViewId(com.yunke.helper.util.WechatUI.ID_CONVERSATION_DETAIL_PP_LIST);
                    p12.b = "";
                    long v4_1 = 0;
                    while (v4_1 < v2_4.size()) {
                        android.view.accessibility.AccessibilityNodeInfo v5_2 = ((android.view.accessibility.AccessibilityNodeInfo) v2_4.get(v4_1));
                        int v6 = 0;
                        while (v6 < v5_2.getChildCount()) {
                            com.yunke.helper.w0.g();
                            android.view.accessibility.AccessibilityNodeInfo v7_1 = v5_2.getChild(v6);
                            String v8_2 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(v7_1, com.yunke.helper.util.WechatUI.ID_CONVERSATION_DETAIL_CONTACT_LIST_ITEM_NAME));
                            boolean v9_7 = new StringBuilder();
                            v9_7.append("--clickFriend2ContactInfo----name---");
                            v9_7.append(v8_2);
                            com.yunke.util.j.c("wxz", v9_7.toString());
                            if (!android.text.TextUtils.isEmpty(v8_2)) {
                                p12.b = v8_2;
                                if (!com.yunke.helper.task.data.b.a.contains(v8_2)) {
                                    com.yunke.helper.task.data.b.a.add(v8_2);
                                    String v10_3 = new StringBuilder();
                                    v10_3.append(com.yunke.helper.task.data.b.v());
                                    v10_3.append(v8_2);
                                    com.yunke.helper.task.data.b.a.add(v10_3.toString());
                                    if (((com.yunke.helper.task.data.o0.d()) && ((!"0".equals(com.yunke.helper.task.data.b.q())) || ((!com.yunke.helper.task.data.b.p()) || (com.yunke.helper.task.data.b.B(v8_2))))) && ((!"1".equals(com.yunke.helper.task.data.b.q())) || ((!com.yunke.helper.task.data.b.p()) || (!com.yunke.helper.task.data.b.B(v8_2))))) {
                                        com.yunke.helper.task.data.o0.a();
                                        com.yunke.helper.task.data.b.d = v8_2;
                                        if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                                            com.yunke.helper.a0.n().p().Q(String.valueOf(com.yunke.helper.task.data.b.m));
                                        }
                                        com.yunke.helper.w0.h((((long) com.yunke.helper.task.data.b.m) * 1000));
                                        if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                                            com.yunke.helper.a0.n().p().Q(0);
                                        }
                                        com.yunke.util.j.c("wxz", "--clickFriend2ContactInfo----click---");
                                        com.yunke.helper.accessibility.n.N0(v7_1);
                                        return;
                                    }
                                }
                            }
                            v6++;
                        }
                        v4_1++;
                    }
                    if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p12.c())) {
                        if (com.yunke.helper.task.data.b.d == null) {
                            com.yunke.util.j.c("wxz", "--clickFriend2ContactInfo---stop-");
                            com.yunke.helper.task.data.b.S();
                        }
                    } else {
                        com.yunke.helper.accessibility.n.z0(v0_6);
                        com.yunke.helper.w0.h(1300);
                        com.yunke.helper.task.data.b.d(p12);
                        return;
                    }
                }
            }
        }
        return;
    }

    public static void e(com.yunke.util.h p8)
    {
        com.yunke.util.j.c("wxz", "--clickFriend2ContactInfoInAllMember----");
        if (com.yunke.helper.task.data.b.x()) {
            int v0_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_GROUP_SEE_ALL_MEMBER_GRIDVIEW);
            if (v0_5 != 0) {
                long v2_1 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_SEE_ALL_GROUP_MEMBER_ITEM_NAME);
                p8.b = "";
                int v3_0 = 0;
                while (v3_0 < v2_1.size()) {
                    android.view.accessibility.AccessibilityNodeInfo v4_2 = ((android.view.accessibility.AccessibilityNodeInfo) v2_1.get(v3_0));
                    String v5 = com.yunke.helper.accessibility.n.g0(v4_2);
                    if (!android.text.TextUtils.isEmpty(v5)) {
                        p8.b = v5;
                        if (!com.yunke.helper.task.data.b.a.contains(v5)) {
                            com.yunke.helper.task.data.b.a.add(v5);
                            if (((com.yunke.helper.task.data.o0.d()) && ((!"0".equals(com.yunke.helper.task.data.b.q())) || ((!com.yunke.helper.task.data.b.p()) || (com.yunke.helper.task.data.b.B(v5))))) && ((!"1".equals(com.yunke.helper.task.data.b.q())) || ((!com.yunke.helper.task.data.b.p()) || (!com.yunke.helper.task.data.b.B(v5))))) {
                                com.yunke.helper.task.data.o0.a();
                                com.yunke.helper.task.data.b.d = v5;
                                if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                                    com.yunke.helper.a0.n().p().Q(String.valueOf(com.yunke.helper.task.data.b.m));
                                }
                                com.yunke.helper.w0.h((((long) com.yunke.helper.task.data.b.m) * 1000));
                                if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                                    com.yunke.helper.a0.n().p().Q(0);
                                }
                                com.yunke.helper.accessibility.n.N0(v4_2);
                                return;
                            }
                        }
                    }
                    v3_0++;
                }
                if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p8.c())) {
                    if (com.yunke.helper.task.data.b.d == null) {
                        com.yunke.util.j.c("wxz", "--clickFriend2ContactInfoInAllMember---stop-");
                        com.yunke.helper.task.data.b.S();
                    }
                } else {
                    com.yunke.helper.accessibility.n.z0(v0_5);
                    com.yunke.helper.w0.h(1300);
                    com.yunke.helper.task.data.b.e(p8);
                    return;
                }
            }
        }
        return;
    }

    public static String f()
    {
        return com.yunke.helper.task.data.b.d;
    }

    public static void g()
    {
        if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b.d)) {
            com.yunke.helper.task.data.b.c.add(com.yunke.helper.task.data.b.d);
        }
        com.yunke.helper.task.data.b.h();
        return;
    }

    public static void h()
    {
        if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b.d)) {
            com.yunke.helper.task.data.b.b.add(com.yunke.helper.task.data.b.d);
        }
        com.yunke.helper.task.data.b.d = 0;
        return;
    }

    public static void i()
    {
        com.yunke.helper.task.data.b.a.clear();
        com.yunke.helper.task.data.b.j = 0;
        return;
    }

    public static boolean j(String p1)
    {
        return com.yunke.helper.task.data.b.a.contains(p1);
    }

    public static boolean k()
    {
        return com.yunke.helper.task.data.b.h;
    }

    public static String l()
    {
        return com.yunke.helper.task.data.b.f;
    }

    public static String m()
    {
        String v0_2 = ((String) com.yunke.helper.task.data.b.a.poll());
        com.yunke.helper.task.data.b.d = v0_2;
        return v0_2;
    }

    public static String n()
    {
        return com.yunke.helper.task.data.b.p;
    }

    public static String o()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("成功操作");
        v0_1.append(com.yunke.helper.task.data.b.b.size());
        v0_1.append("个联系人,其中发送好友验证消息");
        v0_1.append(com.yunke.helper.task.data.b.c.size());
        v0_1.append("个。");
        return v0_1.toString();
    }

    public static boolean p()
    {
        if (com.yunke.helper.task.data.b.u.size() <= 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public static String q()
    {
        return com.yunke.helper.task.data.b.s;
    }

    public static int r()
    {
        return com.yunke.helper.task.data.b.t.size();
    }

    public static int s()
    {
        return com.yunke.helper.task.data.b.o;
    }

    public static String t()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("---获取提前昵称--");
        v0_1.append(com.yunke.helper.task.data.b.w);
        com.yunke.util.j.d(v0_1.toString());
        return com.yunke.helper.task.data.b.w;
    }

    public static String u()
    {
        return com.yunke.helper.task.data.b.v;
    }

    public static String v()
    {
        return com.yunke.helper.task.data.b.n;
    }

    public static int w()
    {
        return com.yunke.helper.task.data.b.m;
    }

    public static boolean x()
    {
        return com.yunke.helper.task.data.b.i;
    }

    public static boolean y()
    {
        if (com.yunke.helper.task.data.b.d == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean z(String p1)
    {
        return com.yunke.helper.task.data.b.t.contains(p1);
    }
}
