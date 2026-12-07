package com.yunke.helper.task.data;
public class n0 {
    public static java.util.LinkedList a;
    private static String b;
    private static String c;
    private static java.util.List d;
    private static java.util.List e;
    private static java.util.List f;
    private static com.yunke.common.net.request.AiQuestionBody g;
    private static String h;
    private static String i;
    private static String j;
    private static String k;
    private static boolean l;
    private static int m;
    private static int n;
    private static int o;
    private static int p;

    static n0()
    {
        com.yunke.helper.task.data.n0.a = new java.util.LinkedList();
        return;
    }

    public n0()
    {
        return;
    }

    private static boolean A(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        String v0_0 = com.yunke.helper.accessibility.n.g0(p2);
        if ((android.text.TextUtils.isEmpty(v0_0)) || (com.yunke.helper.task.data.n0.u(v0_0).booleanValue())) {
            return 0;
        } else {
            com.yunke.helper.task.data.n0.c(v0_0);
            com.yunke.helper.accessibility.n.N0(p2);
            int v2_3 = new StringBuilder();
            v2_3.append("正在点击标签好友---");
            v2_3.append(v0_0);
            com.yunke.util.j.c("wxz", v2_3.toString());
            com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.profile.ui.ContactInfoUI");
            return 1;
        }
    }

    public static void B()
    {
        if (com.yunke.helper.task.data.n0.d.size() > 0) {
            com.yunke.helper.task.data.n0.g.setUserWxId(com.yunke.helper.task.data.n0.b);
            com.yunke.helper.task.data.n0.g.setUserWxNickName(com.yunke.helper.task.data.n0.c);
            com.yunke.helper.task.data.n0.g.setContents(com.yunke.helper.task.data.n0.d);
            com.yunke.helper.task.data.n0.g.setQuestionType(4);
            if (com.yunke.util.TaskAutoManager.a.k()) {
                com.yunke.helper.task.data.n0.g.setExecuteBatchId(com.yunke.helper.task.TaskId.get().taskCreateUUID);
                String v0_8 = new StringBuilder();
                v0_8.append("pushSnsContent11");
                v0_8.append(com.yunke.helper.task.TaskId.get().taskCreateUUID);
                com.yunke.util.j.a("AutoTaskQueueService", v0_8.toString());
            }
            String v0_10 = com.yunke.util.GsonUtils.a;
            v0_10.d(com.yunke.helper.task.data.n0.g);
            android.content.Context v1_11 = com.yunke.helper.a0.n().p().a();
            android.content.Intent v2_1 = new android.content.Intent();
            v2_1.setComponent(new android.content.ComponentName(com.blankj.utilcode.util.h.n(), "com.yunke.helper.service.PushBackgroundAiService"));
            v2_1.putExtra("questionBody", v0_10.d(com.yunke.helper.task.data.n0.g));
            v1_11.startService(v2_1);
        }
        return;
    }

    public static void C(java.util.List p1, int p2, int p3, int p4, java.util.List p5)
    {
        if (com.yunke.helper.task.data.n0.a == null) {
            com.yunke.helper.task.data.n0.a = new java.util.LinkedList();
        }
        com.yunke.helper.task.data.n0.a.clear();
        com.yunke.helper.task.data.n0.a.addAll(p1);
        com.yunke.helper.task.data.n0.b = "";
        com.yunke.helper.task.data.n0.c = "";
        com.yunke.helper.task.data.n0.k = "";
        com.yunke.helper.task.data.n0.h = "";
        com.yunke.helper.task.data.n0.i = "";
        com.yunke.helper.task.data.n0.j = "";
        com.yunke.helper.task.data.n0.e = new java.util.ArrayList();
        com.yunke.helper.task.data.n0.f = new java.util.ArrayList();
        com.yunke.helper.task.data.n0.d = new java.util.ArrayList();
        com.yunke.helper.task.data.n0.g = new com.yunke.common.net.request.AiQuestionBody();
        com.yunke.helper.task.data.n0.l = 0;
        com.yunke.helper.task.data.n0.m = p2;
        com.yunke.helper.task.data.n0.n = p3;
        com.yunke.helper.task.data.n0.o = p4;
        if ((p5 != null) && (!p5.isEmpty())) {
            com.yunke.helper.task.data.n0.f.addAll(p5);
        }
        com.yunke.helper.task.data.n0.p = 30;
        return;
    }

    public static void D(String p1)
    {
        if (!android.text.TextUtils.isEmpty(p1)) {
            com.yunke.helper.task.data.n0.g.setCusWxRegion(p1);
        }
        return;
    }

    public static void E(String p1)
    {
        if (!android.text.TextUtils.isEmpty(p1)) {
            com.yunke.helper.task.data.n0.g.setCusWxLabel(p1);
        }
        return;
    }

    public static void F(String p1)
    {
        if (!android.text.TextUtils.isEmpty(p1)) {
            com.yunke.helper.task.data.n0.g.setCusWxNickName(p1);
        }
        return;
    }

    public static void G(String p1)
    {
        if (!android.text.TextUtils.isEmpty(p1)) {
            com.yunke.helper.task.data.n0.g.setCusWxSign(p1);
        }
        return;
    }

    public static void H(String p1)
    {
        if (!android.text.TextUtils.isEmpty(p1)) {
            com.yunke.helper.task.data.n0.g.setCusWxId(p1);
        }
        return;
    }

    public static void I(String p0)
    {
        com.yunke.helper.task.data.n0.k = p0;
        return;
    }

    public static void J(String p1)
    {
        if (!android.text.TextUtils.isEmpty(p1)) {
            com.yunke.helper.task.data.n0.g.setCusWxSign(p1);
        }
        return;
    }

    public static void K(String p0)
    {
        com.yunke.helper.task.data.n0.b = p0;
        return;
    }

    public static void L(String p0)
    {
        com.yunke.helper.task.data.n0.c = p0;
        return;
    }

    public static void M(boolean p0)
    {
        com.yunke.helper.task.data.n0.l = p0;
        return;
    }

    public static void N(String p0)
    {
        com.yunke.helper.task.data.n0.j = p0;
        return;
    }

    public static void O(String p0)
    {
        com.yunke.helper.task.data.n0.i = p0;
        return;
    }

    public static void P(String p0)
    {
        com.yunke.helper.task.data.n0.h = p0;
        return;
    }

    public static void a(String p1)
    {
        com.yunke.helper.task.data.n0.e.add(p1);
        return;
    }

    public static void b(com.yunke.common.net.request.AiSnsContentsBody p1)
    {
        p1.setWxId(com.yunke.helper.task.data.n0.g.getCusWxId());
        p1.setWxNickName(com.yunke.helper.task.data.n0.g.getCusWxNickName());
        p1.setWxAvatar("");
        com.yunke.helper.task.data.n0.d.add(p1);
        return;
    }

    public static void c(String p1)
    {
        com.yunke.helper.task.data.n0.f.add(p1);
        return;
    }

    public static void d()
    {
        com.yunke.helper.action.WechatCurrentActivity v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADDRESS_BOOK_LIST_VIEW);
        if ((v0_3 == null) && (com.yunke.helper.util.g.u(com.yunke.helper.a0.n().p().a()))) {
            v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADDRESS_BOOK_LIST_VIEW_TO);
        }
        if (v0_3 == null) {
            com.yunke.helper.w0.h(2000);
            v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADDRESS_BOOK_LIST_VIEW);
            if ((v0_3 == null) && (com.yunke.helper.util.g.u(com.yunke.helper.a0.n().p().a()))) {
                v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADDRESS_BOOK_LIST_VIEW_TO);
            }
        }
        if (v0_3 != null) {
            int v3_0 = 0;
            while (v3_0 < v0_3.getChildCount()) {
                int v4_5 = v0_3.getChild(v3_0);
                boolean v5_3 = com.yunke.helper.accessibility.n.N(v4_5, com.yunke.helper.util.WechatUI.ID_FROM_BOOK_FRIENG);
                if (v5_3) {
                    boolean v5_5 = com.yunke.helper.accessibility.n.g0(v5_3).trim();
                    if (!android.text.TextUtils.isEmpty(v5_5)) {
                        if (com.yunke.helper.task.data.n0.p > 0) {
                            if (!com.yunke.helper.task.data.n0.u(v5_5).booleanValue()) {
                                com.yunke.helper.task.data.n0.c(v5_5);
                                com.yunke.helper.task.data.n0.p = (com.yunke.helper.task.data.n0.p - 1);
                                if ((!"微信团队".equals(v5_5)) && (!"文件传输助手".equals(v5_5))) {
                                    com.yunke.helper.accessibility.n.N0(v4_5);
                                    com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.profile.ui.ContactInfoUI");
                                    return;
                                }
                            }
                        } else {
                            com.yunke.helper.task.TaskId.stop();
                            return;
                        }
                    }
                }
                v3_0++;
            }
            if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (com.yunke.helper.task.data.n0.k())) {
                com.yunke.helper.task.TaskId.stop();
            } else {
                int v3_12 = (com.yunke.common.utils.h.c(com.yunke.helper.a0.n().p().a()) / 2);
                int v4_2 = new android.graphics.Rect();
                v0_3.getBoundsInScreen(v4_2);
                com.yunke.helper.accessibility.n.j1(v3_12, (v4_2.bottom + -200), (v4_2.top + 200), 500);
                com.yunke.helper.w0.h(2000);
                com.yunke.helper.task.data.n0.d();
                return;
            }
        }
        return;
    }

    public static void e(com.yunke.util.h p5)
    {
        long v0_0 = com.yunke.util.TaskAutoManager.a;
        if ((!v0_0.k()) || (!v0_0.n("key_auto_task_queue_ai"))) {
            long v0_3 = b3.f.i();
            if (v0_3 != 0) {
                p5.b = "";
                int v1_1 = 0;
                while (v1_1 < v0_3.getChildCount()) {
                    boolean v2_1 = v0_3.getChild(v1_1);
                    boolean v3_1 = com.yunke.helper.accessibility.n.N(v2_1, com.yunke.helper.util.WechatUI.ID_CONVERSATION_DETAIL_PP_LIST);
                    p5.b = com.yunke.util.h.b(v2_1);
                    if (!v3_1) {
                        boolean v2_2 = b3.f.f(v2_1);
                        if ((v2_2) && ((!android.text.TextUtils.isEmpty(com.yunke.helper.accessibility.n.g0(v2_2))) && (com.yunke.helper.task.data.n0.A(v2_2)))) {
                            return;
                        }
                    } else {
                        if (com.yunke.helper.task.data.n0.z(v3_1)) {
                            return;
                        }
                    }
                    v1_1++;
                }
                if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p5.c())) {
                    com.yunke.helper.w0.j();
                    com.yunke.helper.task.data.n0.g();
                    com.yunke.helper.accessibility.n.L0();
                } else {
                    com.yunke.helper.accessibility.n.z0(v0_3);
                    com.yunke.helper.w0.h(1300);
                    com.yunke.helper.task.data.n0.e(p5);
                    return;
                }
            }
            return;
        } else {
            com.yunke.helper.task.TaskId.stop();
            return;
        }
    }

    public static void f()
    {
        com.yunke.helper.task.data.n0.e.clear();
        com.yunke.helper.task.data.n0.e = new java.util.ArrayList();
        com.yunke.helper.task.data.n0.d = new java.util.ArrayList();
        com.yunke.helper.task.data.n0.g = new com.yunke.common.net.request.AiQuestionBody();
        com.yunke.helper.task.data.n0.h = "";
        com.yunke.helper.task.data.n0.i = "";
        com.yunke.helper.task.data.n0.j = "";
        com.yunke.helper.task.data.n0.l = 0;
        return;
    }

    public static void g()
    {
        java.util.LinkedList v0 = com.yunke.helper.task.data.n0.a;
        if (v0 != null) {
            v0.poll();
        }
        return;
    }

    public static String h()
    {
        return com.yunke.helper.task.data.n0.k;
    }

    public static String i()
    {
        String v0_1 = new StringBuilder();
        v0_1.append(com.yunke.helper.task.data.n0.h);
        v0_1.append(com.yunke.helper.task.data.n0.i);
        v0_1.append(com.yunke.helper.task.data.n0.j);
        return v0_1.toString();
    }

    public static String j()
    {
        return ((String) com.yunke.helper.task.data.n0.a.peek());
    }

    private static boolean k()
    {
        int v0_5 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_TEXT_ALL_FRIEND));
        if ((android.text.TextUtils.isEmpty(v0_5)) || (!v0_5.contains("个朋友"))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static java.util.List l()
    {
        return com.yunke.helper.task.data.n0.f;
    }

    public static String m()
    {
        return com.yunke.helper.task.data.n0.g.getCusWxSign();
    }

    public static String n()
    {
        return com.yunke.helper.task.data.n0.b;
    }

    public static String o()
    {
        return com.yunke.helper.task.data.n0.c;
    }

    public static String p()
    {
        return com.yunke.helper.task.data.n0.j;
    }

    public static String q()
    {
        return com.yunke.helper.task.data.n0.i;
    }

    public static int r()
    {
        return com.yunke.helper.task.data.n0.n;
    }

    public static String s()
    {
        return com.yunke.helper.task.data.n0.h;
    }

    public static Boolean t(String p1)
    {
        return Boolean.valueOf(com.yunke.helper.task.data.n0.e.contains(p1));
    }

    public static Boolean u(String p1)
    {
        return Boolean.valueOf(com.yunke.helper.task.data.n0.f.contains(p1));
    }

    public static boolean v()
    {
        if (com.yunke.helper.task.data.n0.e.size() < com.yunke.helper.task.data.n0.o) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean w()
    {
        if (com.yunke.helper.task.data.n0.d.size() <= 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean x(String p2)
    {
        if (com.yunke.helper.task.data.n0.m != 1) {
            return com.yunke.common.utils.e.z(p2);
        } else {
            return com.yunke.common.utils.e.A(p2);
        }
    }

    public static boolean y()
    {
        return com.yunke.helper.task.data.n0.l;
    }

    private static boolean z(android.view.accessibility.AccessibilityNodeInfo p5)
    {
        int v1 = 0;
        while (v1 < p5.getChildCount()) {
            android.view.accessibility.AccessibilityNodeInfo v2_1 = p5.getChild(v1);
            String v3_1 = b3.f.f(v2_1);
            if (v3_1 != null) {
                String v3_0 = com.yunke.helper.accessibility.n.g0(v3_1);
                if ((!android.text.TextUtils.isEmpty(v3_0)) && (!com.yunke.helper.task.data.n0.u(v3_0).booleanValue())) {
                    com.yunke.helper.task.data.n0.c(v3_0);
                    com.yunke.helper.accessibility.n.N0(v2_1);
                    int v5_2 = new StringBuilder();
                    v5_2.append("正在点击标签好友---");
                    v5_2.append(v3_0);
                    com.yunke.util.j.c("wxz", v5_2.toString());
                    com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.profile.ui.ContactInfoUI");
                    return 1;
                }
            }
            v1++;
        }
        return 0;
    }
}
