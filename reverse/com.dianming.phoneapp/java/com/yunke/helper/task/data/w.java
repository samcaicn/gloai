package com.yunke.helper.task.data;
public class w {
    public static java.util.LinkedList a;
    public static String b;
    public static java.util.LinkedList c;
    private static String d;
    private static String e;
    private static String f;
    private static int g;
    private static boolean h;
    private static int i;
    private static boolean j;
    private static String k;
    private static int l;
    private static java.util.List m;
    private static java.util.List n;
    private static java.util.LinkedHashMap o;
    private static com.yunke.helper.task.data.y p;
    private static com.yunke.helper.task.data.z q;
    private static String r;
    private static String s;
    private static String t;
    private static String u;
    private static String v;
    private static int w;

    static w()
    {
        com.yunke.helper.task.data.w.a = new java.util.LinkedList();
        com.yunke.helper.task.data.w.b = "";
        com.yunke.helper.task.data.w.c = new java.util.LinkedList();
        com.yunke.helper.task.data.w.g = 0;
        return;
    }

    public w()
    {
        return;
    }

    public static boolean A()
    {
        if (com.yunke.helper.task.data.w.d == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public static String B()
    {
        return com.yunke.helper.task.data.w.e;
    }

    public static void C(String p2, String p3, String p4)
    {
        if (com.yunke.helper.task.data.w.a == null) {
            com.yunke.helper.task.data.w.a = new java.util.LinkedList();
        }
        com.yunke.helper.task.data.w.a.clear();
        com.yunke.helper.task.data.w.g = 0;
        com.yunke.helper.task.data.w.d = 0;
        com.yunke.helper.task.data.w.j = 0;
        com.yunke.helper.task.data.w.e = p2;
        com.yunke.helper.task.data.w.f = p3;
        com.yunke.helper.task.data.w.h = 1;
        com.yunke.helper.task.data.w.k = p4;
        com.yunke.helper.task.data.w.l = 0;
        com.yunke.helper.task.data.w.i = 0;
        com.yunke.helper.task.data.w.o = 0;
        com.yunke.helper.task.data.w.m = 0;
        com.yunke.helper.task.data.w.n = 0;
        com.yunke.helper.task.data.w.p = 0;
        com.yunke.helper.task.data.w.q = 0;
        return;
    }

    public static void D(String p0, String p1, String p2, int p3)
    {
        com.yunke.helper.task.data.w.C(p0, p1, p2);
        com.yunke.helper.task.data.w.l = p3;
        return;
    }

    public static void E(String p8, String p9, String p10, int p11, int p12)
    {
        com.yunke.helper.task.data.w.H(0, 0, 0, p8, p9, p10, p11, p12);
        return;
    }

    public static void F(String p8, String p9, String p10, int p11, int p12, java.util.List p13)
    {
        com.yunke.helper.task.data.w.H(0, 0, 0, p8, p9, p10, p11, p12);
        if ((p13 != null) && (p13.size() > 0)) {
            com.yunke.helper.task.data.w.a.addAll(p13);
            com.yunke.helper.task.data.w.i = 0;
        }
        return;
    }

    public static void G(String p2, String p3, String p4, String p5, String p6, java.util.List p7)
    {
        if (com.yunke.helper.task.data.w.a == null) {
            com.yunke.helper.task.data.w.a = new java.util.LinkedList();
        }
        com.yunke.helper.task.data.w.a.clear();
        com.yunke.helper.task.data.w.j = 0;
        com.yunke.helper.task.data.w.p = 0;
        com.yunke.helper.task.data.w.r = p2;
        com.yunke.helper.task.data.w.s = p3;
        com.yunke.helper.task.data.w.t = p4;
        com.yunke.helper.task.data.w.u = p5;
        com.yunke.helper.task.data.w.w = 0;
        com.yunke.helper.task.data.w.v = p6;
        com.yunke.helper.task.data.w.k = "0";
        if (p7 != null) {
            com.yunke.helper.task.data.w.n = p7;
        }
        return;
    }

    public static void H(java.util.LinkedHashMap p0, java.util.List p1, java.util.List p2, String p3, String p4, String p5, int p6, int p7)
    {
        com.yunke.helper.task.data.w.C(p3, p4, p5);
        com.yunke.helper.task.data.w.l = p6;
        com.yunke.helper.task.data.w.i = p7;
        com.yunke.helper.task.data.w.o = p0;
        if (p1 != null) {
            com.yunke.helper.task.data.w.m = p1;
        }
        if (p2 != null) {
            com.yunke.helper.task.data.w.n = p2;
        }
        return;
    }

    public static void I(java.util.LinkedHashMap p0, java.util.List p1, java.util.List p2, String p3, String p4, String p5, int p6, int p7, java.util.List p8)
    {
        com.yunke.helper.task.data.w.C(p3, p4, p5);
        com.yunke.helper.task.data.w.l = p6;
        com.yunke.helper.task.data.w.i = p7;
        com.yunke.helper.task.data.w.o = p0;
        if (p1 != null) {
            com.yunke.helper.task.data.w.m = p1;
        }
        if (p2 != null) {
            com.yunke.helper.task.data.w.n = p2;
        }
        if ((p8 != null) && (!p8.isEmpty())) {
            com.yunke.helper.task.data.w.a.addAll(p8);
        }
        return;
    }

    public static void J()
    {
        com.yunke.helper.task.data.w.j = 0;
        return;
    }

    public static void K(String p2)
    {
        com.yunke.helper.task.data.w.C("", "", "0");
        com.yunke.helper.task.data.w.i = 0;
        com.yunke.helper.task.data.w.k = "0";
        com.yunke.helper.task.data.w.n = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(p2)) {
            com.yunke.helper.task.data.w.n = java.util.Arrays.asList(p2.split(","));
        }
        com.yunke.helper.task.data.w.n.toString();
        return;
    }

    public static void L(android.view.accessibility.AccessibilityNodeInfo p4, int p5)
    {
        if ((p5 < 20) && (com.yunke.rpa.api.By.a.q("TextView").n0("搜索").w0(1).P(-1) == null)) {
            com.yunke.helper.w0.g();
            com.yunke.helper.accessibility.n.F1(p4);
            int v5_1 = (p5 + 1);
            com.yunke.helper.w0.g();
            com.yunke.helper.task.data.w.L(p4, v5_1);
        }
        return;
    }

    public static void M()
    {
        com.yunke.helper.task.data.w.j = 1;
        return;
    }

    public static void N(com.yunke.helper.task.data.z p0)
    {
        java.util.Objects.toString(p0);
        com.yunke.helper.task.data.w.q = p0;
        return;
    }

    public static void O(com.yunke.helper.task.data.y p0)
    {
        com.yunke.helper.task.data.w.p = p0;
        return;
    }

    public static void P(int p1, String p2, String p3)
    {
        com.yunke.helper.task.data.w.C(0, p2, p3);
        com.yunke.helper.task.data.w.l = p1;
        com.yunke.helper.task.data.w.i = 0;
        return;
    }

    public static void a(int p1, String p2)
    {
        com.yunke.helper.task.data.w.a.add(p1, p2);
        return;
    }

    public static void b(String p1)
    {
        com.yunke.helper.task.data.w.a.add(p1);
        return;
    }

    public static void c()
    {
        com.yunke.helper.task.data.w.w = (com.yunke.helper.task.data.w.w + 1);
        return;
    }

    public static void d(String p22, int p23)
    {
        boolean v0_21 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_GROUP_FROM_SEND_GROUP);
        android.view.accessibility.AccessibilityNodeInfo vtmp2 = com.yunke.helper.accessibility.n.T("选择群聊");
        if ((!v0_21) || (vtmp2 == null)) {
            com.yunke.util.j.a("clickGroup2SendMessage", "---条件不满足---");
            return;
        } else {
            String v1_2 = new java.util.ArrayList();
            if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.w.g())) {
                String v1_5 = com.yunke.helper.task.data.w.g().split(",");
                java.util.Arrays.toString(v1_5);
                v1_2 = java.util.Arrays.asList(v1_5);
            }
            boolean v3_11 = 85;
            if (com.yunke.helper.task.TaskId.assertTaskId(85)) {
                if (com.yunke.helper.task.data.w.q == null) {
                    boolean v4_12 = com.yunke.helper.task.data.w.o;
                    if (v4_12) {
                        boolean v4_16 = v4_12.entrySet().iterator();
                        while (v4_16.hasNext()) {
                            long v6_5 = ((java.util.Map$Entry) v4_16.next());
                            if (!((Boolean) v6_5.getValue()).booleanValue()) {
                                boolean v4_19 = ((com.yunke.helper.task.data.z) v6_5.getKey());
                                com.yunke.helper.task.data.w.q = v4_19;
                                v4_19.l(System.currentTimeMillis());
                                break;
                            }
                        }
                    }
                }
                if (com.yunke.helper.task.data.w.A()) {
                    com.yunke.helper.task.data.w.i(com.yunke.helper.task.data.w.d, "", 0);
                    return;
                }
            }
            boolean v4_17 = 66;
            if ((com.yunke.helper.task.TaskId.assertTaskId(66)) && ((com.yunke.helper.task.data.h0.F() <= 55) && (!com.yunke.helper.util.g.M(com.yunke.helper.a0.n().p().a())))) {
                com.yunke.helper.a0.n().p().n("正在切换群组");
            }
            long v6_2 = p22;
            int v7_0 = p23;
            java.util.Map$Entry v8_4 = 0;
            while (v8_4 < v0_21.getChildCount()) {
                com.yunke.helper.task.data.z v17;
                int v16_0;
                android.view.accessibility.AccessibilityNodeInfo v9_6 = v0_21.getChild(v8_4);
                android.view.accessibility.AccessibilityNodeInfo v11_1 = com.yunke.helper.accessibility.n.N(v9_6, com.yunke.helper.util.WechatUI.ID_CHOOSE_GROUP_ITEM_GROUP_NAME);
                String v12 = com.yunke.helper.accessibility.n.g0(v11_1);
                if ((v11_1 == null) || ((android.text.TextUtils.isEmpty(v12)) || (com.yunke.helper.task.data.w.a.contains(v12)))) {
                    v16_0 = v3_11;
                    v17 = v4_17;
                    if (v8_4 == (v0_21.getChildCount() - 1)) {
                        if (!v12.equals(v6_2)) {
                            v6_2 = v12;
                        } else {
                            v7_0++;
                        }
                    }
                } else {
                    com.yunke.helper.task.data.w.a.add(v12);
                    v16_0 = v3_11;
                    v17 = v4_17;
                    if ((!com.yunke.helper.task.TaskId.assertTaskId(5)) && ((!com.yunke.helper.task.TaskId.assertTaskId(v16_0)) && ((!com.yunke.helper.task.TaskId.assertTaskId(63)) && ((!com.yunke.helper.task.TaskId.assertTaskId(62)) && ((!com.yunke.helper.task.TaskId.assertTaskId(97)) && (!com.yunke.helper.task.TaskId.assertTaskId(158))))))) {
                        if (((com.yunke.helper.task.data.w.i > 0) && ((com.yunke.helper.task.data.w.a.size() - 1) < com.yunke.helper.task.data.w.i)) || (((!"2".equals(com.yunke.helper.task.data.w.p())) || (v1_2.contains(v12))) && (((!"1".equals(com.yunke.helper.task.data.w.p())) || (!v1_2.contains(v12))) && ((!"0".equals(com.yunke.helper.task.data.w.p())) && (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.w.p())))))) {
                        } else {
                            if (com.yunke.helper.task.TaskId.assertTaskId(v17)) {
                                com.yunke.helper.task.data.n.e();
                            }
                            com.yunke.helper.task.data.w.d = v12;
                            com.yunke.helper.w0.h((((long) com.yunke.helper.task.data.w.l) * 1000));
                            com.yunke.helper.task.data.k.n = (com.yunke.helper.task.data.k.n & 1);
                            if (!v9_6.isClickable()) {
                                v9_6 = v11_1;
                            }
                            com.yunke.helper.accessibility.n.N0(v9_6);
                            return;
                        }
                    } else {
                        if (com.yunke.helper.task.data.o0.d()) {
                            com.yunke.helper.task.data.o0.a();
                            com.yunke.helper.task.data.w.p();
                            if (((!"2".equals(com.yunke.helper.task.data.w.p())) || (v1_2.contains(v12))) && (((!"1".equals(com.yunke.helper.task.data.w.p())) || (!v1_2.contains(v12))) && ((!"0".equals(com.yunke.helper.task.data.w.p())) && (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.w.p()))))) {
                            } else {
                                if ((com.yunke.helper.task.TaskId.assertTaskId(v16_0)) || ((com.yunke.helper.task.TaskId.assertTaskId(5)) || ((com.yunke.helper.task.TaskId.assertTaskId(97)) || (com.yunke.helper.task.TaskId.assertTaskId(158))))) {
                                    boolean v3_25 = com.yunke.helper.task.data.w.n;
                                    if ((v3_25) && (!v3_25.isEmpty())) {
                                        boolean v3_28 = com.yunke.helper.task.data.w.n.iterator();
                                        while (v3_28.hasNext()) {
                                            boolean v4_11 = ((String) v3_28.next());
                                            if (com.yunke.helper.task.data.o0.l() != 1) {
                                                if (v12.contains(v4_11)) {
                                                }
                                            } else {
                                                if (v12.equals(v4_11)) {
                                                }
                                            }
                                        }
                                        v8_4++;
                                        v3_11 = v16_0;
                                        v4_17 = v17;
                                    }
                                }
                                com.yunke.helper.task.data.w.d = v12;
                                boolean v0_29 = com.yunke.helper.task.data.w.l;
                                if (v0_29) {
                                    com.yunke.helper.w0.h((((long) v0_29) * 1000));
                                }
                                com.yunke.helper.task.data.k.n = (com.yunke.helper.task.data.k.n & 1);
                                boolean v0_35 = new android.graphics.Rect();
                                v11_1.getBoundsInScreen(v0_35);
                                String v1_8 = new StringBuilder();
                                v1_8.append("---current---");
                                v1_8.append(v12);
                                com.yunke.util.j.a("clickGroup2SendMessage", v1_8.toString());
                                com.yunke.helper.accessibility.n.T0(((float) (v0_35.left + (v0_35.width() / 2))), ((float) (v0_35.top + (v0_35.height() / 2))), 250);
                                com.yunke.helper.w0.h(1000);
                                com.yunke.util.j.a("wxz:", "群组页面-，点击一次");
                                if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.contact.GroupCardSelectUI")) {
                                    if (!v9_6.isClickable()) {
                                        v9_6 = v11_1;
                                    }
                                    com.yunke.helper.accessibility.n.N0(v9_6);
                                    com.yunke.helper.w0.h(800);
                                    com.yunke.util.j.a("wxz:", "remove---还在当前页面，在点击一次1");
                                }
                                if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.contact.GroupCardSelectUI")) {
                                    com.yunke.util.j.a("wxz:", "remove---还在当前页面，移除，后续在点击一次2");
                                    com.yunke.helper.task.data.o0.G();
                                    com.yunke.helper.task.data.w.a.remove(v12);
                                }
                                if ((com.yunke.helper.task.TaskId.assertTaskId(v16_0)) || ((com.yunke.helper.task.TaskId.assertTaskId(5)) || (com.yunke.helper.task.TaskId.assertTaskId(158)))) {
                                    com.yunke.helper.task.data.n.a(v12);
                                }
                                if (!com.yunke.helper.task.TaskId.assertTaskId(v16_0)) {
                                    com.yunke.helper.task.data.n.e();
                                }
                                return;
                            }
                        }
                    }
                }
            }
            if ((v7_0 < 5) && (v0_21.getChildCount() >= 3)) {
                com.yunke.helper.w0.j();
                com.yunke.helper.accessibility.n.z0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_GROUP_FROM_SEND_GROUP));
                com.yunke.helper.w0.h(1300);
                com.yunke.helper.task.data.w.d(v6_2, v7_0);
                return;
            } else {
                if (com.yunke.helper.task.TaskId.assertTaskId(v3_11)) {
                    long v6_0;
                    boolean v3_0;
                    if (com.yunke.helper.task.data.w.q == null) {
                        v3_0 = 0;
                        v6_0 = 0;
                    } else {
                        java.util.Objects.toString(com.yunke.helper.task.data.w.q);
                        v3_0 = com.yunke.helper.task.data.w.q.g();
                        v6_0 = com.yunke.helper.task.data.w.q.f();
                        com.yunke.helper.task.data.w.o.put(com.yunke.helper.task.data.w.q, Boolean.TRUE);
                    }
                    boolean v0_11 = com.yunke.helper.task.data.w.o.entrySet().iterator();
                    while (v0_11.hasNext()) {
                        java.util.Map$Entry v8_3 = ((java.util.Map$Entry) v0_11.next());
                        if (!((Boolean) v8_3.getValue()).booleanValue()) {
                            long v6_1 = (v6_0 - (System.currentTimeMillis() - v3_0));
                            if (v6_1 > 0) {
                                com.yunke.helper.w0.h(v6_1);
                            }
                            com.yunke.helper.task.data.w.q = ((com.yunke.helper.task.data.z) v8_3.getKey());
                            java.util.Objects.toString(com.yunke.helper.task.data.w.q);
                            com.yunke.helper.task.data.w.q.l(System.currentTimeMillis());
                            java.util.Objects.toString(com.yunke.helper.task.data.w.q);
                            com.yunke.helper.task.data.w.a.clear();
                            com.yunke.helper.task.data.w.L(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_GROUP_FROM_SEND_GROUP), 0);
                            return;
                        }
                    }
                }
                com.yunke.helper.task.data.w.M();
                com.yunke.helper.accessibility.n.L0();
                return;
            }
        }
    }

    public static String e()
    {
        return com.yunke.helper.task.data.w.d;
    }

    public static void f()
    {
        com.yunke.helper.task.data.w.g = (com.yunke.helper.task.data.w.g + 1);
        com.yunke.helper.task.data.w.d = 0;
        return;
    }

    public static String g()
    {
        return com.yunke.helper.task.data.w.f;
    }

    public static boolean h(String p1)
    {
        return com.yunke.helper.task.data.w.a.contains(p1);
    }

    private static void i(String p7, String p8, int p9)
    {
        long v0_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_GROUP_FROM_SEND_GROUP);
        int v1 = 0;
        while ((v0_4 != 0) && (v1 < v0_4.getChildCount())) {
            android.view.accessibility.AccessibilityNodeInfo v3_0 = v0_4.getChild(v1);
            android.view.accessibility.AccessibilityNodeInfo v4_1 = com.yunke.helper.accessibility.n.N(v3_0, com.yunke.helper.util.WechatUI.ID_CHOOSE_GROUP_ITEM_GROUP_NAME);
            String v5 = com.yunke.helper.accessibility.n.g0(v4_1);
            if (!android.text.TextUtils.isEmpty(v5)) {
                if (com.yunke.helper.task.data.o0.l() != 2) {
                    if (android.text.TextUtils.equals(p7, v5)) {
                        if (!v3_0.isClickable()) {
                            v3_0 = v4_1;
                        }
                        com.yunke.helper.accessibility.n.N0(v3_0);
                        return;
                    }
                } else {
                    if (v5.contains(p7)) {
                        if (!v3_0.isClickable()) {
                            v3_0 = v4_1;
                        }
                        com.yunke.helper.accessibility.n.N0(v3_0);
                        return;
                    }
                }
            }
            if (v1 == (v0_4.getChildCount() - 1)) {
                if (!v5.equals(p8)) {
                    p8 = v5;
                } else {
                    p9++;
                }
            }
            v1++;
        }
        if (p9 < 2) {
            com.yunke.helper.accessibility.n.z0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_GROUP_FROM_SEND_GROUP));
            com.yunke.helper.w0.h(1300);
            com.yunke.helper.task.data.w.i(p7, p8, p9);
            return;
        } else {
            com.yunke.helper.task.data.w.f();
            com.yunke.helper.accessibility.n.L0();
            return;
        }
    }

    public static String j()
    {
        return com.yunke.helper.task.data.w.v;
    }

    public static java.util.List k()
    {
        return com.yunke.helper.task.data.w.n;
    }

    public static com.yunke.helper.task.data.z l()
    {
        return com.yunke.helper.task.data.w.q;
    }

    public static com.yunke.helper.task.data.y m()
    {
        return com.yunke.helper.task.data.w.p;
    }

    public static java.util.List n()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v1_1 = com.yunke.helper.task.data.w.a.iterator();
        while (v1_1.hasNext()) {
            String v2_1 = ((String) v1_1.next());
            com.yunke.helper.task.data.LabelEntity v3_1 = new com.yunke.helper.task.data.LabelEntity();
            v3_1.setLabelName(v2_1);
            v0_1.add(v3_1);
        }
        return v0_1;
    }

    public static boolean o(String p1)
    {
        return (com.yunke.helper.task.data.w.a.contains(p1) ^ 1);
    }

    public static String p()
    {
        return com.yunke.helper.task.data.w.k;
    }

    public static java.util.LinkedHashMap q()
    {
        return com.yunke.helper.task.data.w.o;
    }

    public static java.util.List r()
    {
        return com.yunke.helper.task.data.w.m;
    }

    public static String s()
    {
        return com.yunke.helper.task.data.w.t;
    }

    public static String t()
    {
        return com.yunke.helper.task.data.w.r;
    }

    public static java.util.List u()
    {
        return com.yunke.helper.task.data.w.a;
    }

    public static int v()
    {
        return com.yunke.helper.task.data.w.w;
    }

    public static int w()
    {
        return com.yunke.helper.task.data.w.l;
    }

    public static String x()
    {
        return com.yunke.helper.task.data.w.s;
    }

    public static String y()
    {
        return com.yunke.helper.task.data.w.u;
    }

    public static boolean z()
    {
        return com.yunke.helper.task.data.w.j;
    }
}
