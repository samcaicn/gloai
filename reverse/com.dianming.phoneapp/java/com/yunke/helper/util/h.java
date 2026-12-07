package com.yunke.helper.util;
public class h {
    private static final java.util.List a;
    private static final java.util.List b;

    static h()
    {
        String v3 = com.yunke.helper.util.WechatUI.ID_FIREND_LABEL_LEFT_TEXT_8062;
        String v5 = com.yunke.helper.util.WechatUI.ID_FIREND_LABEL_LEFT_TEXT_8064;
        String v7 = com.yunke.helper.util.WechatUI.ID_FIREND_LABEL_LEFT_TEXT_8066;
        String v9 = com.yunke.helper.util.WechatUI.ID_FIREND_LABEL_LEFT_TEXT_8068;
        String v11 = com.yunke.helper.util.WechatUI.ID_FIREND_LABEL_LEFT_TEXT_8071;
        String v13 = com.yunke.helper.util.WechatUI.ID_FIREND_LABEL_LEFT_TEXT_8074;
        String v15 = com.yunke.helper.util.WechatUI.ID_FIREND_LABEL_LEFT_TEXT_8077;
        String v17 = com.yunke.helper.util.WechatUI.ID_FIREND_LABEL_LEFT_TEXT_8079;
        com.yunke.helper.util.h.a = java.util.Arrays.asList(new String[] {com.yunke.helper.util.WechatUI.ID_FIREND_LABEL_LEFT_TEXT_8060, com.yunke.helper.util.WechatUI.ID_FIREND_LABEL_LEFT_TEXT_8080}));
        v3 = com.yunke.helper.util.WechatUI.ID_FIREND_DETAIL_LABEL_TEXT_8062;
        v5 = com.yunke.helper.util.WechatUI.ID_FIREND_DETAIL_LABEL_TEXT_8064;
        v7 = com.yunke.helper.util.WechatUI.ID_FIREND_DETAIL_LABEL_TEXT_8066;
        v9 = com.yunke.helper.util.WechatUI.ID_FIREND_DETAIL_LABEL_TEXT_8068;
        v11 = com.yunke.helper.util.WechatUI.ID_FIREND_DETAIL_LABEL_TEXT_8071;
        v13 = com.yunke.helper.util.WechatUI.ID_FIREND_DETAIL_LABEL_TEXT_8074;
        v15 = com.yunke.helper.util.WechatUI.ID_FIREND_DETAIL_LABEL_TEXT_8077;
        v17 = com.yunke.helper.util.WechatUI.ID_FIREND_DETAIL_LABEL_TEXT_8079;
        com.yunke.helper.util.h.b = java.util.Arrays.asList(new String[] {com.yunke.helper.util.WechatUI.ID_FIREND_DETAIL_LABEL_TEXT_8060, com.yunke.helper.util.WechatUI.ID_FIREND_DETAIL_LABEL_TEXT_8080}));
        return;
    }

    public h()
    {
        return;
    }

    public static void a(String p7)
    {
        com.yunke.util.j.d("----clickAddDialog----");
        com.yunke.helper.w0.h(1000);
        long v0_2 = com.yunke.rpa.api.By.a;
        if (v0_2.S0("要向群主或群管理员申请").w0(1).P(-1) != null) {
            com.yunke.util.j.d("----clickAddDialog----11111");
            if (!android.text.TextUtils.isEmpty(p7)) {
                com.yunke.rpa.uni.UiObject v1_5 = new StringBuilder();
                v1_5.append("----clickAddDialog----11111--需要输入--");
                v1_5.append(p7);
                com.yunke.util.j.d(v1_5.toString());
                com.yunke.rpa.uni.UiObject v1_10 = v0_2.q("android.widget.EditText").w0(1).P(-1);
                if (v1_10 != null) {
                    v1_10.J0(p7);
                    com.yunke.util.j.d("----clickAddDialog----11111--成功输入--");
                    com.yunke.helper.w0.h(2500);
                }
            }
            com.yunke.rpa.uni.UiObject v1_15 = v0_2.R0("发送").m("Button").w0(1).P(-1);
            if (v1_15 == null) {
                v1_15 = v0_2.R0("发送").w0(1).P(-1);
            }
            if (v1_15 == null) {
                v1_15 = v0_2.V0("发送").w0(1).P(-1);
            }
            if (v1_15 != null) {
                com.yunke.util.j.d("----clickAddDialog----2222");
                v1_15.q0();
                com.yunke.helper.w0.h(500);
            }
        }
        return;
    }

    public static void b(String p1)
    {
        String v1_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_GROUP_OVER_RETURN);
        if (v1_1 == null) {
            com.yunke.util.j.d("-----系统返回---");
            com.yunke.helper.accessibility.n.L0();
            return;
        } else {
            com.yunke.util.j.d("-----点击ID返回");
            com.yunke.helper.accessibility.n.N0(v1_1);
            return;
        }
    }

    public static void c(String p2, String p3)
    {
        if (com.yunke.helper.util.g.p(com.yunke.helper.a0.n().p().a())) {
            com.yunke.rpa.uni.UiObject v2_2 = com.yunke.rpa.api.By.a.z(p2).P(50);
            if (v2_2 != null) {
                if ((v2_2.y()) || (v2_2.u0() == null)) {
                    v2_2.q0();
                    return;
                } else {
                    v2_2.u0().q0();
                    return;
                }
            }
        }
        com.yunke.helper.accessibility.n.O0(p3);
        return;
    }

    public static void d()
    {
        com.yunke.util.j.d("----clickChattingSendBtn----");
        String v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_TEXT_SEND_KEYS);
        if (v0_2 == null) {
            com.yunke.util.j.d("----clickChattingSendBtn----nodeInfosById == null");
            com.yunke.helper.w0.h(2000);
            v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_TEXT_SEND_KEYS);
        }
        if (v0_2 != null) {
            com.yunke.util.j.d("----clickChattingSendBtn----11111");
            com.yunke.helper.accessibility.n.N0(v0_2);
            com.yunke.helper.w0.h(1000);
            String v0_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_TEXT_SEND_KEYS);
            if (v0_6 != null) {
                com.yunke.util.j.d("----clickChattingSendBtn----22222");
                com.yunke.helper.accessibility.n.N0(v0_6);
            }
        }
        com.yunke.util.j.d("----clickChattingSendBtn----33333");
        return;
    }

    public static boolean e()
    {
        int v0_2 = com.yunke.helper.accessibility.n.T("发送添加朋友申请");
        if (v0_2 == 0) {
            v0_2 = com.yunke.helper.accessibility.n.T("设置备注");
        }
        if (v0_2 == 0) {
            com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "---备注---备注---");
            v0_2 = com.yunke.helper.accessibility.n.T("备注");
        }
        if (v0_2 == 0) {
            return 0;
        } else {
            com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "---点击界面让输入法关闭");
            com.yunke.helper.accessibility.n.V0(v0_2);
            com.yunke.helper.w0.h(2000);
            return 1;
        }
    }

    public static boolean f()
    {
        int v0_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
        if (v0_4 == 0) {
            int v0_1 = com.yunke.helper.accessibility.n.J("android.widget.Button", "删除");
            if (v0_1 == 0) {
                com.yunke.util.j.a("删除弹窗", "删除按钮查找失败");
                return 0;
            } else {
                com.yunke.helper.accessibility.n.N0(v0_1);
                com.yunke.helper.w0.h(2000);
                return 1;
            }
        } else {
            com.yunke.helper.accessibility.n.N0(v0_4);
            com.yunke.helper.w0.h(2000);
            com.yunke.util.j.a("删除弹窗", "deleteTitleBtn===11111");
            return 1;
        }
    }

    public static boolean g()
    {
        int v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
        if (v0_3 != 0) {
            com.yunke.helper.accessibility.n.N0(v0_3);
            com.yunke.helper.w0.h(1500);
            int v0_1 = com.yunke.helper.accessibility.n.M("android.widget.TextView", "备注和标签");
            if (v0_1 == 0) {
                v0_1 = com.yunke.helper.util.h.j();
            }
            if (v0_1 == 0) {
                com.yunke.helper.accessibility.n.L0();
            } else {
                com.yunke.helper.accessibility.n.N0(v0_1);
                com.yunke.helper.w0.j();
                return 1;
            }
        }
        return 0;
    }

    public static void h()
    {
        long v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
        if ((v0_2 == 0) || (!v0_2.isEnabled())) {
            com.yunke.helper.accessibility.n.L0();
            return;
        } else {
            com.yunke.helper.accessibility.n.N0(v0_2);
            com.yunke.helper.w0.h(2000);
            if (com.yunke.helper.accessibility.n.T("正在保存") != null) {
                com.yunke.helper.w0.h(2000);
            }
            return;
        }
    }

    public static void i()
    {
        com.yunke.util.j.c("clickSendBtn", "---clickSendBtn--准备开始--");
        com.yunke.helper.w0.h(1000);
        String v0_5 = 0;
        java.util.Iterator v4_0 = 0;
        while (v4_0 < 6) {
            v0_5 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("发送").w0(1).P(-1);
            if (v0_5 != null) {
                break;
            }
            com.yunke.helper.w0.h(500);
            v4_0++;
        }
        if (v0_5 == null) {
            String v0_7 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
            java.util.Iterator v4_1 = com.yunke.helper.accessibility.n.V("发送");
            String v5_5 = new StringBuilder();
            v5_5.append("---去获取btn--sst--");
            v5_5.append(v4_1.size());
            com.yunke.util.j.c("clickSendBtn", v5_5.toString());
            java.util.Iterator v4_2 = v4_1.iterator();
            while (v4_2.hasNext()) {
                String v5_10 = ((android.view.accessibility.AccessibilityNodeInfo) v4_2.next());
                String v8_5 = com.yunke.helper.accessibility.n.j0(v5_10);
                StringBuilder v9_1 = new StringBuilder();
                v9_1.append("---点击发送按钮----sst---");
                v9_1.append(v8_5.centerX());
                v9_1.append("----");
                v9_1.append(v8_5.centerY());
                v9_1.append("---");
                v9_1.append(v5_10.getViewIdResourceName());
                com.yunke.util.j.c("clickSendBtn", v9_1.toString());
            }
            if (v0_7 == null) {
                com.yunke.helper.w0.h(1000);
                com.yunke.util.j.c("clickSendBtn", "---去获取btn--222");
                v0_7 = com.yunke.helper.accessibility.n.C("android.widget.Button", "发送");
            }
            if (v0_7 == null) {
                com.yunke.helper.w0.h(200);
                com.yunke.util.j.c("clickSendBtn", "---去获取btn--111");
                v0_7 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_SEND_BUTTON_8056);
            }
            if (v0_7 == null) {
                com.yunke.helper.w0.h(200);
                com.yunke.util.j.c("clickSendBtn", "---去获取btn--333");
                v0_7 = com.yunke.helper.accessibility.n.J("android.widget.Button", "发送");
            }
            if (v0_7 == null) {
                com.yunke.helper.w0.h(200);
                com.yunke.util.j.c("clickSendBtn", "---去获取btn--444");
                v0_7 = com.yunke.helper.accessibility.n.T("发送");
            }
            if (v0_7 == null) {
                com.yunke.util.j.c("clickSendBtn", "---未查找到发送按钮----");
                return;
            } else {
                String v2_4 = new StringBuilder();
                v2_4.append("---点击发送按钮----");
                v2_4.append(v0_7.isVisibleToUser());
                com.yunke.util.j.c("clickSendBtn", v2_4.toString());
                com.yunke.helper.accessibility.n.N0(v0_7);
                return;
            }
        } else {
            com.yunke.util.j.c("clickSendBtn", "---clickSendBtn--新方案--");
            v0_5.p0();
            return;
        }
    }

    public static android.view.accessibility.AccessibilityNodeInfo j()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.T("设置备注和标签");
        if (v0_1 == null) {
            v0_1 = com.yunke.helper.accessibility.n.T("设置朋友资料");
        }
        return v0_1;
    }

    public static android.view.accessibility.AccessibilityNodeInfo k()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONTACT_INFO_SNS);
        if ((v0_3 == null) || (!android.text.TextUtils.equals("朋友圈", com.yunke.helper.accessibility.n.g0(v0_3)))) {
            return com.yunke.helper.accessibility.n.B("朋友圈个人相册");
        } else {
            return v0_3;
        }
    }

    public static java.util.List l()
    {
        int v0_1 = com.yunke.helper.util.h.a.iterator();
        while (v0_1.hasNext()) {
            java.util.List v1_1 = com.yunke.helper.accessibility.n.W(((String) v0_1.next()));
            if ((v1_1 != null) && (!v1_1.isEmpty())) {
                return v1_1;
            }
        }
        return 0;
    }

    public static android.view.accessibility.AccessibilityNodeInfo m()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FIREND_DETAIL_LABEL_TEXT);
        if (v0_4 == null) {
            android.view.accessibility.AccessibilityNodeInfo v0_2 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_FIREND_DETAIL_LABEL_TEXT_8056);
            if ((v0_2 == null) || (v0_2.isEmpty())) {
                v0_2 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_FIREND_DETAIL_LABEL_TEXT_8057);
            }
            if ((v0_2 == null) || (v0_2.isEmpty())) {
                v0_4 = com.yunke.helper.util.h.s("标签");
            } else {
                if (v0_2.size() != 1) {
                    return ((android.view.accessibility.AccessibilityNodeInfo) v0_2.get(1));
                } else {
                    return ((android.view.accessibility.AccessibilityNodeInfo) v0_2.get(0));
                }
            }
        }
        return v0_4;
    }

    public static java.util.List n()
    {
        int v0_1 = com.yunke.helper.util.h.b.iterator();
        while (v0_1.hasNext()) {
            java.util.List v1_1 = com.yunke.helper.accessibility.n.W(((String) v0_1.next()));
            if ((v1_1 != null) && (!v1_1.isEmpty())) {
                return v1_1;
            }
        }
        return 0;
    }

    public static com.yunke.rpa.uni.UiObject o(android.view.accessibility.AccessibilityNodeInfo p3)
    {
        com.yunke.util.j.d("---getLongClickView---");
        String v0_7 = com.yunke.helper.accessibility.n.N(p3, com.yunke.helper.util.WechatUI.ID_MINI_LONG_CLICK);
        android.view.accessibility.AccessibilityNodeInfo vtmp2 = com.yunke.helper.accessibility.n.N(p3, com.yunke.helper.util.WechatUI.ID_SEND_KEYS_NEWS);
        if ((v0_7 == null) && (vtmp2 == null)) {
            com.yunke.util.j.d("---getLongClickView---11111");
            boolean v1_1 = com.yunke.rpa.api.By.a;
            int v3_1 = v1_1.y(p3);
            if (v3_1 != 0) {
                int v3_5 = v3_1.I(v1_1.f0(1));
                String v0_5 = new StringBuilder();
                v0_5.append("---getLongClickView---22222---uiObjects--");
                v0_5.append(v3_5.size());
                com.yunke.util.j.d(v0_5.toString());
                int v3_6 = v3_5.iterator();
                while (v3_6.hasNext()) {
                    String v0_10 = ((com.yunke.rpa.uni.UiObject) v3_6.next());
                    boolean v1_5 = new StringBuilder();
                    v1_5.append("---UiObject---");
                    v1_5.append(v0_10.F());
                    com.yunke.util.j.d(v1_5.toString());
                    if (v0_10.F() != null) {
                        boolean v1_9 = v0_10.F();
                        java.util.Objects.requireNonNull(v1_9);
                        if (v1_9.contains("头像")) {
                            com.yunke.util.j.d("---UiObject---头像略过");
                        }
                    }
                    return v0_10;
                }
                return 0;
            }
        }
        com.yunke.util.j.d("---getLongClickView---33333-");
        return com.yunke.rpa.api.By.a.y(v0_7);
    }

    public static android.view.accessibility.AccessibilityNodeInfo p()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_WECHAT_MAIN_LIST_VIEW);
        if (v0_1 == null) {
            v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_WECHAT_MAIN_LIST_VIEW_8080);
        }
        int v2_0;
        String v1_2 = new StringBuilder();
        v1_2.append("getMainList id命中=");
        if (v0_1 == null) {
            v2_0 = 0;
        } else {
            v2_0 = 1;
        }
        v1_2.append(v2_0);
        com.yunke.util.j.d(v1_2.toString());
        return v0_1;
    }

    public static android.view.accessibility.AccessibilityNodeInfo q()
    {
        int v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_WECHAT_MAIN_LIST_VIEW);
        if (v0_2 == 0) {
            int v0_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_WECHAT_MAIN_LIST_VIEW_8080);
            if (v0_4 == 0) {
                return 0;
            } else {
                return v0_4.getChild(0);
            }
        } else {
            return v0_2;
        }
    }

    public static String r()
    {
        com.yunke.helper.accessibility.n.E1(3);
        com.yunke.helper.w0.h(1000);
        com.yunke.rpa.uni.UiObject v2_1 = com.yunke.rpa.api.By.a.q("TextView").n0("我").P(-1);
        if (v2_1 != null) {
            com.yunke.util.j.a("", "找不到我的按钮");
            v2_1.q0();
            com.yunke.helper.w0.h(1000);
        }
        return com.yunke.helper.util.h.y(com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MY_WECHAT_ID)), "微信号:");
    }

    public static android.view.accessibility.AccessibilityNodeInfo s(String p3)
    {
        int v1_0;
        boolean v0_0 = com.yunke.helper.util.h.l();
        if ((!v0_0) || (v0_0.isEmpty())) {
            v1_0 = -1;
        } else {
            v1_0 = 0;
            while (v1_0 < v0_0.size()) {
                boolean v2_1 = ((android.view.accessibility.AccessibilityNodeInfo) v0_0.get(v1_0));
                if ((!v2_1) || (!p3.equals(com.yunke.helper.accessibility.n.g0(v2_1)))) {
                    v1_0++;
                }
            }
        }
        if (v1_0 >= 0) {
            android.view.accessibility.AccessibilityNodeInfo v3_1 = com.yunke.helper.util.h.n();
            if ((v3_1 != null) && (v1_0 < v3_1.size())) {
                android.view.accessibility.AccessibilityNodeInfo v3_3 = ((android.view.accessibility.AccessibilityNodeInfo) v3_1.get(v1_0));
                if ((v3_3 != null) && (!android.text.TextUtils.isEmpty(com.yunke.helper.accessibility.n.g0(v3_3)))) {
                    return v3_3;
                }
            }
        }
        return 0;
    }

    public static android.view.accessibility.AccessibilityNodeInfo t()
    {
        com.yunke.util.j.c("getNextBtn", "---getSendBtn--111");
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
        if (v0_1 == null) {
            com.yunke.util.j.c("getNextBtn", "---getSendBtn--2222---");
            v0_1 = com.yunke.helper.accessibility.n.T("发送(");
            if (v0_1 == null) {
                v0_1 = com.yunke.helper.accessibility.n.T("发送");
            }
            if (v0_1 == null) {
                v0_1 = com.yunke.helper.accessibility.n.T("完成(");
            }
            if (v0_1 == null) {
                v0_1 = com.yunke.helper.accessibility.n.T("完成");
            }
            if (v0_1 == null) {
                v0_1 = com.yunke.helper.accessibility.n.T("下一步");
            }
            if (v0_1 == null) {
                v0_1 = com.yunke.helper.accessibility.n.T("下一步(");
            }
            if (v0_1 == null) {
                v0_1 = com.yunke.helper.accessibility.n.T("导入");
            }
            if (v0_1 == null) {
                v0_1 = com.yunke.helper.accessibility.n.T("导入(");
            }
        }
        if (v0_1 != null) {
            com.yunke.util.j.c("getNextBtn", "---getSendBtn--333---");
            if (!v0_1.isEnabled()) {
                com.yunke.util.j.c("getNextBtn", "---getSendBtn--444");
            } else {
                return v0_1;
            }
        }
        com.yunke.util.j.c("getNextBtn", "---getSendBtn--555---");
        return 0;
    }

    public static android.view.accessibility.AccessibilityNodeInfo u()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_REMARK_EDIT);
        if ((v0_4 != null) && (android.text.TextUtils.equals(v0_4.getClassName(), "android.widget.EditText"))) {
            return v0_4;
        } else {
            return com.yunke.helper.accessibility.n.w(com.yunke.helper.accessibility.n.T("备注"), "android.widget.EditText");
        }
    }

    public static android.view.accessibility.AccessibilityNodeInfo v()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_REMARK_TEXT);
        if (v0_1 == null) {
            v0_1 = com.yunke.helper.accessibility.n.w(com.yunke.helper.accessibility.n.T("备注"), "android.widget.EditText");
        }
        return v0_1;
    }

    public static android.view.accessibility.AccessibilityNodeInfo w()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
        if (v0_1 == null) {
            com.yunke.helper.w0.h(1000);
            com.yunke.util.j.c("clickSendBtn", "---getSendBtn--222");
            v0_1 = com.yunke.helper.accessibility.n.C("android.widget.Button", "发送");
        }
        if (v0_1 == null) {
            com.yunke.util.j.c("clickSendBtn", "---getSendBtn--111");
            v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_SEND_BUTTON_8056);
        }
        if (v0_1 == null) {
            com.yunke.util.j.c("clickSendBtn", "---getSendBtn--333");
            v0_1 = com.yunke.helper.accessibility.n.J("android.widget.Button", "发送");
        }
        if (v0_1 == null) {
            com.yunke.util.j.c("clickSendBtn", "---getSendBtn--444");
            v0_1 = com.yunke.helper.accessibility.n.T("发送");
        }
        return v0_1;
    }

    public static boolean x()
    {
        if (android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.d())) {
            int v0_4 = com.yunke.helper.util.h.r();
            if (!android.text.TextUtils.isEmpty(v0_4)) {
                com.yunke.common.utils.b0.s("key_current_login_wxid", v0_4);
            } else {
                return 0;
            }
        }
        return 1;
    }

    public static String y(String p2, String p3)
    {
        if ((android.text.TextUtils.isEmpty(p2)) || ((android.text.TextUtils.isEmpty(p3)) || (p2.length() < p3.length()))) {
            return "";
        } else {
            return p2.substring(p3.length()).trim();
        }
    }

    public static void z(String p1)
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SHARE_FRIEND_DIALOG_EDITTEXT);
        if (v0_1 == null) {
            v0_1 = com.yunke.helper.accessibility.n.I("android.widget.EditText");
        }
        if (v0_1 != null) {
            com.yunke.helper.accessibility.n.C1(v0_1, p1);
        }
        return;
    }
}
