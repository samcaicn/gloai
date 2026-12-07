package com.yunke.helper.task.wework;
public class b {

    public b()
    {
        return;
    }

    public static void A(long p0)
    {
        try {
            Thread.sleep(p0);
        } catch (InterruptedException) {
        }
        return;
    }

    public static boolean B()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_2 = v0_0.q("TextView").r0("添加").S();
        int v0_3 = v0_0.q("TextView").n0("搜索客户手机号添加").S();
        if ((v2_2 == null) || (v0_3 == 0)) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean C()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_2 = v0_0.q("TextView").n0("消息").P(50);
        com.yunke.rpa.uni.UiObject v5_2 = v0_0.q("TextView").n0("工作台").P(50);
        int v0_3 = v0_0.q("TextView").n0("通讯录").P(50);
        if ((v2_2 == null) || ((v5_2 == null) || (v0_3 == 0))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean D()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_2 = v0_0.q("TextView").n0("消息").P(50);
        com.yunke.rpa.uni.UiObject v5_2 = v0_0.q("TextView").n0("文档").P(50);
        int v0_3 = v0_0.q("TextView").n0("团队").P(50);
        if ((v2_2 == null) || ((v5_2 == null) || (v0_3 == 0))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean E()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_2 = v0_0.q("TextView").n0("个人信息").S();
        com.yunke.rpa.uni.UiObject v3_2 = v0_0.q("TextView").n0("客户信息").S();
        com.yunke.rpa.uni.UiObject v4_3 = v0_0.q("TextView").n0("客户详情").S();
        com.yunke.rpa.uni.UiObject v5_3 = v0_0.q("TextView").n0("发消息").S();
        int v0_3 = v0_0.q("TextView").n0("添加为联系人").S();
        if (((v2_2 == null) && ((v3_2 == null) && (v4_3 == null))) || ((v5_3 == null) && (v0_3 == 0))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean F()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_2 = v0_0.q("TextView").n0("图片和视频").S();
        com.yunke.rpa.uni.UiObject v3_2 = v0_0.q("TextView").n0("发送").S();
        com.yunke.rpa.uni.UiObject v1_3 = v0_0.q("TextView").n0("预览").S();
        if ((v0_0.q("android.widget.GridView").S() == null) || ((v2_2 == null) || ((v1_3 == null) || (v3_2 == null)))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean G()
    {
        int v0_4 = com.yunke.rpa.api.By.a.q("EditText").S();
        com.yunke.rpa.uni.UiObject vtmp3 = com.yunke.rpa.api.By.E(com.yunke.helper.util.WeworkUI.ID_CHATTING_BACK_BUTTON);
        if ((v0_4 == 0) || (vtmp3 == null)) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean H()
    {
        if (com.yunke.rpa.api.By.a.q("TextView").n0("对方同时使用微信和企业微信").S() == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public static void a()
    {
        com.yunke.helper.w0.h(2000);
        com.yunke.rpa.uni.UiObject v2_1 = com.yunke.rpa.api.By.a;
        if (v2_1.S0("想要打开 企业微信").m("TextView").P(100) != null) {
            com.yunke.util.j.d("-----想要打开 企业微信");
            com.yunke.rpa.uni.UiObject v2_3 = v2_1.R0("允许").m("Button").P(500);
            if (v2_3 != null) {
                com.yunke.util.j.d("-----允许");
                v2_3.s();
                com.yunke.helper.w0.h(2000);
            }
        }
        com.yunke.util.j.d("backToMain");
        if (com.yunke.helper.task.wework.b.p()) {
            com.yunke.util.j.d("不是第一次进来，直接看是否是首页");
            com.yunke.helper.task.wework.b.b(1);
            return;
        } else {
            com.yunke.util.j.d("当前是第一次进来，需要等待");
            com.yunke.helper.task.wework.b.y(1);
            return;
        }
    }

    public static void b(int p2)
    {
        com.yunke.util.j.d("backToWeWorkMain");
        if (p2 < 15) {
            if (com.yunke.helper.task.wework.b.z()) {
                com.yunke.util.j.d("backToWeWorkMain当前到达首页");
                return;
            } else {
                com.yunke.helper.w0.h(1000);
                com.yunke.helper.task.wework.b.d();
                String v2_1 = (p2 + 1);
                long v0_3 = new StringBuilder();
                v0_3.append("back: count");
                v0_3.append(v2_1);
                com.yunke.util.j.d(v0_3.toString());
                if (v2_1 == 8) {
                    com.yunke.util.j.d("--当前可能卡住了，重启一下企业微信---");
                    com.yunke.helper.util.g.T(com.yunke.helper.a0.n().p().a());
                    com.yunke.helper.w0.h(2000);
                }
                com.yunke.helper.task.wework.b.b(v2_1);
                return;
            }
        } else {
            com.yunke.helper.task.TaskId.stop("请手动返回首页再次执行任务");
            return;
        }
    }

    public static void c(String p2)
    {
        int v0_1 = new StringBuilder();
        v0_1.append("breakTask---原因：");
        v0_1.append(p2);
        com.yunke.util.j.d(v0_1.toString());
        com.yunke.helper.task.TaskId.get().mBreak = 1;
        com.yunke.helper.task.TaskId.stop();
        return;
    }

    public static void d()
    {
        com.yunke.rpa.uni.UiObject v0_1 = com.yunke.rpa.api.By.E(com.yunke.helper.util.WeworkUI.ID_CHATTING_BACK_BUTTON);
        if (v0_1 == null) {
            com.yunke.helper.accessibility.n.L0();
            return;
        } else {
            v0_1.q0();
            return;
        }
    }

    public static void e(int p5)
    {
        com.yunke.rpa.uni.UiObject v0_1 = com.yunke.rpa.api.By.E(com.yunke.helper.util.WeworkUI.ID_PHOTO_ALBUM);
        if (v0_1 != null) {
            int v1 = 0;
            while (v1 < v0_1.p()) {
                com.yunke.rpa.uni.UiObject v2_3 = v0_1.o(v1);
                if (v2_3 != null) {
                    com.yunke.rpa.uni.UiObject v2_0 = v2_3.N(com.yunke.rpa.api.By.a.q("TextView"));
                    if (v2_0 != null) {
                        com.yunke.rpa.uni.UiObject v2_1 = v2_0.u0();
                        if (v2_1 != null) {
                            v2_1.q0();
                            p5--;
                        }
                    }
                }
                if (p5 == 0) {
                    break;
                }
                v1++;
            }
        }
        return;
    }

    public static void f(String p7, boolean p8)
    {
        long v0_1 = new StringBuilder();
        v0_1.append("---clickStagingChild----");
        v0_1.append(p7);
        com.yunke.util.j.d(v0_1.toString());
        long v0_3 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").P(100);
        if (v0_3 == 0) {
            com.yunke.util.j.d("--recyclerView == null");
            com.yunke.helper.task.wework.b.c("");
            return;
        } else {
            Boolean v3_0 = 0;
            while (v3_0 < v0_3.p()) {
                Boolean v4_1 = v0_3.o(v3_0);
                if (v4_1 != null) {
                    Boolean v4_2 = v4_1.N(com.yunke.rpa.api.By.a.q("TextView").n0(p7));
                    if (v4_2 != null) {
                        if (v4_2.R0()) {
                            com.yunke.util.j.d("uiObjects.oldClicks();");
                            v4_2.q0();
                            return;
                        } else {
                            com.yunke.util.j.d("当前不可见，滑动一下，然后再点击");
                            com.yunke.helper.accessibility.n.k1((com.yunke.common.utils.h.c(com.yunke.helper.a0.n().p().a()) / 2), (com.yunke.common.utils.h.b(com.yunke.helper.a0.n().p().a()) - 300), 300, Boolean.FALSE, Boolean.TRUE);
                            com.yunke.helper.task.wework.b.A(2000);
                            com.yunke.helper.task.wework.b.f(p7, p8);
                            return;
                        }
                    }
                }
                v3_0++;
            }
            if (!v0_3.D0(0, 1)) {
                com.yunke.helper.task.wework.b.A(1000);
                if (p8 == null) {
                    com.yunke.util.j.d("----当前可能没到顶部，去强制滑动一下");
                    com.yunke.helper.task.wework.b.i(0, p7);
                    return;
                } else {
                    com.yunke.util.j.d("---无法滑动，还是没找到客户朋友圈，肯定是失败了");
                    String v7_3 = com.yunke.rpa.api.By.a;
                    v7_3.f();
                    com.yunke.helper.task.wework.b.A(500);
                    v7_3.f();
                    com.yunke.helper.task.wework.b.c("");
                    return;
                }
            } else {
                com.yunke.helper.task.wework.b.A(500);
                com.yunke.helper.task.wework.b.f(p7, p8);
                return;
            }
        }
    }

    public static boolean g()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        int v1_4 = v0_0.q("android.view.ViewGroup").P(2000);
        if (v1_4 != 0) {
            int v1_1 = v1_4.l();
            long v3_0 = com.blankj.utilcode.util.g1.i();
            int v0_3 = v0_0.q("TextView").h((v3_0 / 2), 0, (v3_0 - 100), v1_1.top).P(1000);
            if (v0_3 != 0) {
                v0_3.q0();
                return 1;
            }
        }
        return 0;
    }

    public static void h(String p4)
    {
        long v0_1 = new StringBuilder();
        v0_1.append("---当前发送的类型---");
        v0_1.append(p4);
        com.yunke.util.j.d(v0_1.toString());
        long v0_9 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_1 = v0_9.q("ListView").P(100);
        if (v1_1 != null) {
            long v0_4 = v1_1.N(v0_9.q("TextView").n0(p4));
            if (v0_4 == 0) {
                if (v1_1.D0(0, 1)) {
                    com.yunke.helper.task.wework.b.A(1500);
                    com.yunke.helper.task.wework.b.h(p4);
                }
            } else {
                v0_4.q0();
                return;
            }
        }
        return;
    }

    public static void i(int p6, String p7)
    {
        if (p6 > 15) {
            com.yunke.helper.task.wework.b.A(1300);
            com.yunke.helper.task.wework.b.f(p7, 1);
            return;
        } else {
            try {
                com.yunke.helper.task.wework.b.A(800);
                com.yunke.helper.accessibility.n.k1((com.yunke.common.utils.h.c(com.yunke.helper.a0.n().p().a()) / 2), 300, (com.yunke.common.utils.h.b(com.yunke.helper.a0.n().p().a()) - 300), Boolean.FALSE, Boolean.TRUE);
                com.yunke.helper.task.wework.b.i((p6 + 1), p7);
                return;
            } catch (String v6_2) {
                com.yunke.util.j.d(v6_2.getMessage());
                return;
            }
        }
    }

    private static com.yunke.rpa.uni.UiObject j(int p2)
    {
        com.yunke.rpa.uni.UiObject v0_3 = com.yunke.rpa.api.By.E(com.yunke.helper.util.WeworkUI.ID_ADMIN_WEWORK_SEARCH_LIST);
        if (p2 < 5) {
            if ((v0_3 != null) && (v0_3.p() != 0)) {
                v0_3.p();
                return v0_3;
            } else {
                com.yunke.helper.task.wework.b.A(2000);
                v0_3 = com.yunke.rpa.api.By.E(com.yunke.helper.util.WeworkUI.ID_ADMIN_WEWORK_SEARCH_LIST);
                com.yunke.helper.task.wework.b.j((p2 + 1));
            }
        }
        return v0_3;
    }

    private static int k(java.util.List p7, String p8)
    {
        if (p7 != 0) {
            int v7_2 = p7.iterator();
            int v1 = 0;
            int v2 = 0;
            while (v7_2.hasNext()) {
                boolean v3_1 = ((com.yunke.rpa.uni.UiObject) v7_2.next());
                java.util.Objects.toString(v3_1.getText());
                boolean v5_2 = new StringBuilder();
                v5_2.append("sss-----");
                v5_2.append(v3_1.getText());
                com.yunke.util.j.d(v5_2.toString());
                boolean v3_2 = v3_1.Q0();
                if (!v3_2.equals(p8)) {
                    if (v3_2.equals("＠微信")) {
                        v2++;
                    }
                } else {
                    v2++;
                    v1 = 1;
                }
            }
            if ((v1 != 0) && (v2 > 0)) {
                if (v2 < 2) {
                    return 2;
                } else {
                    return 1;
                }
            }
        }
        return 0;
    }

    private static com.yunke.rpa.uni.UiObject l(int p2)
    {
        com.yunke.rpa.uni.UiObject v0_3 = com.yunke.rpa.api.By.E(com.yunke.helper.util.WeworkUI.ID_WEWORK_SEARCH_LIST);
        if (p2 < 5) {
            if ((v0_3 != null) && (v0_3.p() != 0)) {
                v0_3.p();
                return v0_3;
            } else {
                com.yunke.helper.task.wework.b.A(2000);
                v0_3 = com.yunke.rpa.api.By.E(com.yunke.helper.util.WeworkUI.ID_WEWORK_SEARCH_LIST);
                com.yunke.helper.task.wework.b.l((p2 + 1));
            }
        }
        return v0_3;
    }

    public static com.yunke.rpa.uni.UiObject m(String p6)
    {
        com.yunke.rpa.uni.BySelector v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_2 = v0_0.q("TextView");
        long v3_3 = new StringBuilder();
        v3_3.append("电话:");
        v3_3.append(p6);
        com.yunke.rpa.uni.UiObject v2_1 = v2_2.n0(v3_3.toString()).P(50);
        com.yunke.rpa.uni.BySelector v0_1 = v0_0.q("TextView");
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("手机:");
        v1_2.append(p6);
        com.yunke.rpa.uni.UiObject v6_3 = v0_1.n0(v1_2.toString()).P(50);
        if (v2_1 == null) {
            return v6_3;
        } else {
            return v2_1;
        }
    }

    private static String n(java.util.List p2, String p3)
    {
        if (p2 != null) {
            String v2_1 = p2.iterator();
            while (v2_1.hasNext()) {
                boolean v0_0 = ((com.yunke.rpa.uni.UiObject) v2_1.next());
                java.util.Objects.toString(v0_0.getText());
                boolean v0_1 = v0_0.Q0();
                if (!v0_1.equals(p3)) {
                    if (v0_1.equals("＠微信")) {
                        return "1";
                    }
                } else {
                    return "2";
                }
            }
        }
        return "0";
    }

    private static com.yunke.rpa.uni.UiObject o()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_2 = v0_0.q("TextView").n0("全部").P(50);
        com.yunke.rpa.uni.UiObject v5_2 = v0_0.q("TextView").n0("联系人").P(50);
        com.yunke.rpa.uni.UiObject v0_3 = v0_0.q("TextView").n0("聊天记录").P(50);
        if ((v2_2 == null) || ((v5_2 == null) || (v0_3 == null))) {
            return com.yunke.helper.task.wework.b.l(0);
        } else {
            return com.yunke.helper.task.wework.b.j(0);
        }
    }

    public static boolean p()
    {
        if ((!com.yunke.helper.task.wework.b.z()) && ((!com.yunke.helper.task.wework.b.C()) && (!com.yunke.helper.task.wework.b.D()))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static void q()
    {
        com.yunke.helper.w0.h(500);
        if ((!com.yunke.helper.task.wework.b.z()) && ((!com.yunke.helper.task.wework.b.C()) && (!com.yunke.helper.task.wework.b.D()))) {
            com.yunke.util.j.d("返回有问题，直接重新启动一下");
            com.yunke.helper.util.g.T(com.yunke.helper.a0.n().p().a());
            com.yunke.helper.w0.h(4000);
        }
        return;
    }

    public static void r()
    {
        com.yunke.util.j.d("---scrollRvTop----");
        long v0_3 = com.yunke.rpa.api.By.a;
        String v2_0 = v0_3.q("androidx.recyclerview.widget.RecyclerView").w0(1).P(200);
        if (v2_0 != null) {
            v2_0.F0();
            v2_0.refresh();
        } else {
            v2_0 = v0_3.q("androidx.recyclerview.widget.RecyclerView").w0(1).P(200);
        }
        if ((v2_0 == null) || (!v2_0.A0(0, 1))) {
            com.yunke.util.j.d("当前已经到顶部");
            com.yunke.helper.task.wework.b.A(1000);
            return;
        } else {
            com.yunke.helper.task.wework.b.A(1000);
            com.yunke.helper.task.wework.b.r();
            return;
        }
    }

    public static boolean s(String p6)
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        long v1_2 = v0.q("EditText").P(2000);
        if (v1_2 != 0) {
            v1_2.J0(p6);
            com.yunke.helper.task.wework.b.A(3000);
            com.yunke.rpa.uni.UiObject v3_3 = v0.q("androidx.recyclerview.widget.RecyclerView").w0(1).P(3000);
            if ((v3_3 != null) && (v3_3.p() >= 1)) {
                com.yunke.rpa.uni.UiObject v6_2 = v3_3.N(v0.q("TextView").n0(p6));
                if (v6_2 != null) {
                    v6_2.q0();
                    com.yunke.helper.task.wework.b.A(3000);
                    return 1;
                }
            }
            v0.f();
        }
        return 0;
    }

    public static com.yunke.rpa.uni.UiObject t(String p6, String p7, String p8)
    {
        com.yunke.rpa.uni.UiObject v8_1 = new StringBuilder();
        v8_1.append("---searchFriend---name--");
        v8_1.append(p6);
        com.yunke.util.j.d(v8_1.toString());
        com.yunke.rpa.uni.UiObject v8_5 = com.yunke.rpa.api.By.a;
        int v1_1 = v8_5.q("EditText").P(50);
        if (v1_1 == 0) {
            com.yunke.helper.task.wework.b.A(2000);
            v1_1 = v8_5.q("EditText").P(50);
        }
        if (v1_1 != 0) {
            v1_1.J0(p6);
            com.yunke.helper.task.wework.b.A(2000);
            com.yunke.rpa.uni.UiObject v8_3 = com.yunke.helper.task.wework.b.o();
            if (v8_3 != null) {
                v8_3.p();
                int v1_2 = 0;
                while (v1_2 < v8_3.p()) {
                    java.util.List v2_2 = v8_3.o(v1_2);
                    if (v2_2 != null) {
                        java.util.List v2_3 = v2_2.I(com.yunke.rpa.api.By.a.q("TextView"));
                        if (!"-1".equals(p7)) {
                            boolean v3_4 = com.yunke.helper.task.wework.b.k(v2_3, p6);
                            if ((v3_4) && (p7.equals(String.valueOf(v3_4)))) {
                                return ((com.yunke.rpa.uni.UiObject) v2_3.get(0));
                            }
                        } else {
                            if ((v2_3 != null) && (v2_3.size() > 0)) {
                                boolean v3_10 = ((com.yunke.rpa.uni.UiObject) v2_3.get(0)).Q0();
                                String v4_3 = new StringBuilder();
                                v4_3.append("searchResult:");
                                v4_3.append(v3_10);
                                com.yunke.util.j.d(v4_3.toString());
                                if (v3_10.trim().equals(p6)) {
                                    return ((com.yunke.rpa.uni.UiObject) v2_3.get(0));
                                }
                            }
                        }
                    }
                    v1_2++;
                }
            }
        }
        return 0;
    }

    public static com.yunke.rpa.uni.UiObject u(String p7)
    {
        com.yunke.rpa.uni.BySelector v0_0 = com.yunke.rpa.api.By.a;
        StringBuilder v2_0 = v0_0.q("EditText").P(50);
        if (v2_0 == null) {
            com.yunke.helper.task.wework.b.A(2000);
            v2_0 = v0_0.q("EditText").P(50);
        }
        if (v2_0 == null) {
            return 0;
        } else {
            v2_0.J0(p7);
            com.yunke.helper.task.wework.b.A(2000);
            com.yunke.rpa.uni.UiObject v1_2 = com.yunke.helper.task.wework.b.o();
            com.yunke.rpa.uni.BySelector v0_1 = v0_0.q("TextView");
            StringBuilder v2_3 = new StringBuilder();
            v2_3.append(":");
            v2_3.append(p7);
            return v1_2.N(v0_1.p0(v2_3.toString()));
        }
    }

    public static com.yunke.rpa.uni.UiObject v(String p7, String p8, String p9)
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        int v2_0 = v0_0.q("EditText").P(50);
        if (v2_0 == 0) {
            com.yunke.helper.task.wework.b.A(2000);
            v2_0 = v0_0.q("EditText").P(50);
        }
        if (v2_0 != 0) {
            v2_0.J0(p7);
            com.yunke.helper.task.wework.b.A(2000);
            com.yunke.rpa.uni.UiObject v0_2 = com.yunke.helper.task.wework.b.o();
            if (v0_2 != null) {
                v0_2.p();
                int v2_1 = 0;
                while (v2_1 < v0_2.p()) {
                    java.util.List v3_1 = v0_2.o(v2_1);
                    if (v3_1 != null) {
                        if (!"-1".equals(p8)) {
                            if (com.yunke.helper.task.wework.b.m(p7) != null) {
                                java.util.List v3_3 = v3_1.I(com.yunke.rpa.api.By.a.q("TextView"));
                                if (com.yunke.helper.task.wework.b.n(v3_3, p9).equals(p8)) {
                                    return ((com.yunke.rpa.uni.UiObject) v3_3.get(0));
                                }
                            }
                        } else {
                            java.util.List v3_4 = v3_1.N(com.yunke.rpa.api.By.a.q("TextView"));
                            if (v3_4 != null) {
                                v3_4.Q0();
                                if (!"联系人".equals(v3_4.Q0())) {
                                    return v3_4;
                                }
                            }
                        }
                    }
                    v2_1++;
                }
            }
        }
        return 0;
    }

    public static boolean w(String p6)
    {
        com.yunke.helper.task.wework.b.A(1500);
        com.yunke.rpa.api.By v2 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v3_0 = v2.q("TextView").n0("发消息").P(50);
        if (v3_0 != null) {
            v3_0.q0();
            com.yunke.helper.task.wework.b.A(1500);
        }
        com.yunke.rpa.uni.UiObject v3_3 = v2.q("android.widget.EditText").P(50);
        if (v3_3 != null) {
            v3_3.q0();
            com.yunke.helper.task.wework.b.A(1500);
        }
        if (v3_3 != null) {
            v3_3.J0(p6);
            com.yunke.helper.task.wework.b.A(2000);
            int v6_4 = v2.q("Button").n0("发送").P(50);
            if (v6_4 != 0) {
                v6_4.q0();
                return 1;
            }
        }
        return 0;
    }

    public static boolean x(int p9, String p10)
    {
        com.yunke.rpa.api.By v0_2 = com.yunke.rpa.api.By.E(com.yunke.helper.util.WeworkUI.ID_GROUP_ADD_IMAGE);
        if (v0_2 != null) {
            v0_2.q0();
            com.yunke.helper.task.wework.b.A(1500);
            com.yunke.rpa.api.By v0_7 = com.yunke.rpa.api.By.a;
            int v6_2 = v0_7.q("android.widget.GridView").P(50);
            if (v6_2 != 0) {
                com.yunke.rpa.api.By v0_4 = v6_2.N(v0_7.q("TextView").n0("图片"));
                if (v0_4 != null) {
                    v0_4.q0();
                }
            }
        }
        com.yunke.helper.task.wework.b.A(1500);
        if (com.yunke.helper.task.wework.b.F()) {
            com.yunke.rpa.api.By v0_6 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.uni.UiObject v7_3 = v0_6.q("TextView").n0("标注").P(50);
            if (v7_3 != null) {
                com.yunke.rpa.uni.UiObject v7_4 = v7_3.u0();
                if ((v7_4 != null) && (v7_4.p() > 0)) {
                    com.yunke.rpa.uni.UiObject v7_5 = v7_4.o(0);
                    if (v7_5 != null) {
                        v7_5.q0();
                        com.yunke.helper.task.wework.b.h(p10);
                        com.yunke.helper.task.wework.b.A(1500);
                        com.yunke.helper.task.wework.b.e(p9);
                        com.yunke.helper.task.wework.b.A(1000);
                        int v9_4 = v0_6.q("TextView").o0("发送").P(50);
                        if (v9_4 != 0) {
                            v9_4.q0();
                            return 1;
                        }
                    }
                }
            }
        }
        return 0;
    }

    private static void y(int p3)
    {
        if (p3 > 15) {
            com.yunke.helper.task.TaskId.stop("任务执行异常");
            return;
        } else {
            com.yunke.helper.w0.h(1000);
            if (com.yunke.helper.task.wework.b.z()) {
                com.yunke.util.j.d("------sleepLoading----当前已经到达首页");
                return;
            } else {
                String v3_2 = (p3 + 1);
                if (v3_2 != 5) {
                    if (v3_2 != 10) {
                        if (v3_2 != 12) {
                            if (v3_2 == 14) {
                                com.yunke.rpa.api.By.a.f();
                                com.yunke.helper.w0.h(1000);
                                com.yunke.util.j.d("--sleepLoading，重启一下企业微信---");
                                com.yunke.helper.util.g.T(com.yunke.helper.a0.n().p().a());
                                com.yunke.helper.w0.h(1500);
                            }
                        } else {
                            com.yunke.util.j.d("--sleepLoading，sleepCount == 12---返回一下");
                            com.yunke.rpa.api.By.a.f();
                        }
                    } else {
                        com.yunke.util.j.d("--sleepLoading，sleepCount == 10---返回一下");
                        com.yunke.rpa.api.By.a.f();
                    }
                } else {
                    com.yunke.util.j.d("--sleepLoading，sleepCount == 5---返回一下");
                    com.yunke.rpa.api.By.a.f();
                }
                com.yunke.helper.task.wework.b.y(v3_2);
                return;
            }
        }
    }

    public static boolean z()
    {
        int v0_0 = com.blankj.utilcode.util.g1.g();
        String v1_0 = com.yunke.rpa.api.By.a;
        int v2 = (v0_0 + -500);
        com.yunke.rpa.uni.UiObject v3_2 = v1_0.n(0, v2, com.blankj.utilcode.util.g1.d(), v0_0).m("TextView").n0("工作台").P(100);
        int v0_4 = v1_0.n(0, v2, com.blankj.utilcode.util.g1.d(), v0_0).m("TextView").n0("通讯录").P(100);
        if ((v3_2 == null) && (v0_4 == 0)) {
            return 0;
        } else {
            return 1;
        }
    }
}
