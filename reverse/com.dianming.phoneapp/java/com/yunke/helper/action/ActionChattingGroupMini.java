package com.yunke.helper.action;
public class ActionChattingGroupMini implements com.yunke.helper.action.Action {

    public ActionChattingGroupMini()
    {
        return;
    }

    private android.view.accessibility.AccessibilityNodeInfo b()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHAT_LIST);
        if (v0_1 == null) {
            com.yunke.helper.w0.j();
            v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHAT_LIST);
        }
        return v0_1;
    }

    private void c(android.view.accessibility.AccessibilityNodeInfo p11)
    {
        if (p11 != null) {
            int v0_1 = (p11.getChildCount() - 1);
            while (v0_1 >= 0) {
                android.view.accessibility.AccessibilityNodeInfo v1_0 = com.yunke.helper.util.h.o(p11.getChild(v0_1));
                if (v1_0 != null) {
                    String v3_4;
                    int v2_0 = v1_0.l();
                    if (!"com.wxz.wgj".equals(com.blankj.utilcode.util.h.n())) {
                        if (!com.yunke.util.PackageUtils.a.b()) {
                            v3_4 = "微小助APP";
                        } else {
                            v3_4 = "云小助";
                        }
                    } else {
                        v3_4 = "微管家app";
                    }
                    String v4_1 = com.yunke.rpa.api.By.a;
                    String v5_2 = v4_1.R0(v3_4).h(v2_0.left, v2_0.top, v2_0.right, (v2_0.bottom + 200)).P(-1);
                    java.util.Objects.toString(v5_2);
                    long v8_1 = 0;
                    if (v5_2 == null) {
                        com.yunke.helper.w0.g();
                        v5_2 = v4_1.R0(v3_4).h(v2_0.left, v2_0.top, v2_0.right, (v2_0.bottom + 200)).P(-1);
                        if (com.yunke.helper.util.g.c(com.yunke.helper.a0.n().p().a())) {
                            v8_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MINI_TEXT);
                        }
                    }
                    if ((v5_2 != null) || (android.text.TextUtils.equals("appName", com.yunke.helper.accessibility.n.g0(v8_1)))) {
                        v1_0.T();
                        com.yunke.helper.w0.j();
                        int v2_12 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MINI_POP_WINDOW);
                        if ((v2_12 == 0) || (v2_12.getChildCount() <= 0)) {
                            com.yunke.helper.accessibility.n.b1(v1_0, 3000);
                            com.yunke.helper.w0.j();
                            android.view.accessibility.AccessibilityNodeInfo v1_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MINI_POP_WINDOW);
                            if ((v1_3 != null) && (v1_3.getChildCount() > 0)) {
                                com.yunke.helper.action.WechatCurrentActivity v11_2 = com.yunke.helper.accessibility.n.G(v1_3.getChild(0), "android.widget.TextView");
                                if ((v11_2 == null) || (android.text.TextUtils.equals("转发", com.yunke.helper.accessibility.n.g0(v11_2)))) {
                                    com.yunke.helper.accessibility.n.N0(v1_3.getChild(0));
                                    com.yunke.helper.task.data.d.q(0);
                                    com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.ui.transmit.SelectConversationUI");
                                    return;
                                } else {
                                    com.yunke.helper.task.TaskId.stop("当前小程序暂不支持转发！");
                                    return;
                                }
                            }
                        } else {
                            com.yunke.helper.action.WechatCurrentActivity v11_8 = com.yunke.helper.accessibility.n.G(v2_12.getChild(0), "android.widget.TextView");
                            if ((v11_8 == null) || (android.text.TextUtils.equals("转发", com.yunke.helper.accessibility.n.g0(v11_8)))) {
                                com.yunke.helper.accessibility.n.N0(v2_12.getChild(0));
                                com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.ui.transmit.SelectConversationUI");
                                com.yunke.helper.task.data.d.q(0);
                                return;
                            } else {
                                com.yunke.helper.task.TaskId.stop("当前小程序暂不支持转发！");
                                return;
                            }
                        }
                    }
                }
                v0_1--;
            }
        }
        com.yunke.helper.task.TaskId.stop();
        return;
    }

    private void d(android.view.accessibility.AccessibilityNodeInfo p13)
    {
        int v1 = 0;
        while (v1 < p13.getChildCount()) {
            android.view.accessibility.AccessibilityNodeInfo v2_2 = p13.getChild(v1);
            int v3_0 = new android.graphics.Rect();
            v2_2.getBoundsInScreen(v3_0);
            String v4_0 = com.yunke.helper.task.data.y0.l;
            if ((v4_0 > null) && ((v3_0.top < v4_0) && (v3_0.bottom > v4_0))) {
                com.yunke.helper.w0.g();
                android.view.accessibility.AccessibilityNodeInfo v2_0 = com.yunke.helper.util.h.o(v2_2);
                if (v2_0 != null) {
                    int v3_2 = v2_0.l();
                    String v4_1 = com.yunke.rpa.api.By.a;
                    String v6_2 = v4_1.R0("小程序").h(v3_2.left, v3_2.top, v3_2.right, (v3_2.bottom + 200)).P(-1);
                    android.view.accessibility.AccessibilityNodeInfo v9_1 = 0;
                    if (v6_2 == null) {
                        com.yunke.helper.w0.g();
                        v6_2 = v4_1.R0("小程序").h(v3_2.left, v3_2.top, v3_2.right, (v3_2.bottom + 200)).P(-1);
                        if (com.yunke.helper.util.g.c(com.yunke.helper.a0.n().p().a())) {
                            v9_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MINI_TEXT);
                        }
                    }
                    if ((v6_2 != null) || (android.text.TextUtils.equals("小程序", com.yunke.helper.accessibility.n.g0(v9_1)))) {
                        v2_0.T();
                        com.yunke.helper.w0.j();
                        int v3_14 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MINI_POP_WINDOW);
                        if ((v3_14 == 0) || (v3_14.getChildCount() <= 0)) {
                            com.yunke.helper.accessibility.n.b1(v2_0, 3000);
                            com.yunke.helper.w0.j();
                            android.view.accessibility.AccessibilityNodeInfo v2_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MINI_POP_WINDOW);
                            if ((v2_4 != null) && (v2_4.getChildCount() > 0)) {
                                android.view.accessibility.AccessibilityNodeInfo v13_9 = com.yunke.helper.accessibility.n.G(v2_4.getChild(0), "android.widget.TextView");
                                if ((v13_9 == null) || (android.text.TextUtils.equals("转发", com.yunke.helper.accessibility.n.g0(v13_9)))) {
                                    com.yunke.helper.accessibility.n.N0(v2_4.getChild(0));
                                    return;
                                } else {
                                    com.yunke.helper.task.TaskId.stop("当前小程序暂不支持转发！");
                                    return;
                                }
                            }
                        } else {
                            android.view.accessibility.AccessibilityNodeInfo v13_4 = com.yunke.helper.accessibility.n.G(v3_14.getChild(0), "android.widget.TextView");
                            if ((v13_4 == null) || (android.text.TextUtils.equals("转发", com.yunke.helper.accessibility.n.g0(v13_4)))) {
                                com.yunke.helper.accessibility.n.N0(v3_14.getChild(0));
                                return;
                            } else {
                                com.yunke.helper.task.TaskId.stop("当前小程序暂不支持转发！");
                                return;
                            }
                        }
                    }
                }
            }
            v1++;
        }
        com.yunke.helper.task.TaskId.stop();
        return;
    }

    private void e(android.view.accessibility.AccessibilityNodeInfo p12)
    {
        com.yunke.util.j.d("---shareReadMini---");
        if (p12 != null) {
            int v0_2 = (p12.getChildCount() - 1);
            while (v0_2 >= 0) {
                android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.util.h.o(p12.getChild(v0_2));
                if (v1_1 != null) {
                    com.yunke.util.j.d("---shareReadMini---111");
                    int v2_1 = v1_1.l();
                    String v3_0 = com.yunke.rpa.api.By.a;
                    String v5_2 = v3_0.R0("小程序").h(v2_1.left, v2_1.top, v2_1.right, (v2_1.bottom + 200)).P(-1);
                    android.view.accessibility.AccessibilityNodeInfo v8_1 = 0;
                    if (v5_2 == null) {
                        com.yunke.util.j.d("---shareReadMini---222");
                        com.yunke.helper.w0.g();
                        v5_2 = v3_0.R0("小程序").h(v2_1.left, v2_1.top, v2_1.right, (v2_1.bottom + 200)).P(-1);
                        if (com.yunke.helper.util.g.c(com.yunke.helper.a0.n().p().a())) {
                            v8_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MINI_TEXT);
                        }
                    }
                    com.yunke.util.j.d("---shareReadMini---333");
                    if ((v5_2 != null) || (android.text.TextUtils.equals("小程序", com.yunke.helper.accessibility.n.g0(v8_1)))) {
                        com.yunke.util.j.d("---shareReadMini---444");
                        v1_1.T();
                        com.yunke.helper.w0.j();
                        int v2_15 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MINI_POP_WINDOW);
                        if ((v2_15 == 0) || (v2_15.getChildCount() <= 0)) {
                            com.yunke.util.j.d("---shareReadMini---666");
                            com.yunke.helper.accessibility.n.b1(v1_1, 2000);
                            com.yunke.helper.w0.h(1000);
                            android.view.accessibility.AccessibilityNodeInfo v1_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MINI_POP_WINDOW);
                            if ((v1_4 != null) && (v1_4.getChildCount() > 0)) {
                                android.view.accessibility.AccessibilityNodeInfo v12_1 = com.yunke.helper.accessibility.n.G(v1_4.getChild(0), "android.widget.TextView");
                                if ((v12_1 == null) || (android.text.TextUtils.equals("转发", com.yunke.helper.accessibility.n.g0(v12_1)))) {
                                    com.yunke.helper.accessibility.n.N0(v1_4.getChild(0));
                                    return;
                                } else {
                                    com.yunke.helper.task.TaskId.stop("当前小程序暂不支持转发！");
                                    return;
                                }
                            }
                        } else {
                            com.yunke.util.j.d("---shareReadMini---555");
                            android.view.accessibility.AccessibilityNodeInfo v12_7 = com.yunke.helper.accessibility.n.G(v2_15.getChild(0), "android.widget.TextView");
                            if ((v12_7 == null) || (android.text.TextUtils.equals("转发", com.yunke.helper.accessibility.n.g0(v12_7)))) {
                                com.yunke.helper.accessibility.n.N0(v2_15.getChild(0));
                                return;
                            } else {
                                com.yunke.helper.task.TaskId.stop("当前小程序暂不支持转发！");
                                return;
                            }
                        }
                    }
                }
                v0_2++;
            }
        }
        com.yunke.util.j.d("---shareReadMini---null--null");
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        com.yunke.helper.w0.h(1000);
        if (!com.yunke.helper.task.TaskId.assertTaskId(52)) {
            boolean v4_18 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE);
            android.view.accessibility.AccessibilityNodeInfo v0_1 = this.b();
            String v1 = com.yunke.helper.accessibility.n.g0(v4_18);
            if ((v4_18) && (v0_1 != null)) {
                com.yunke.helper.a0.n().p().c0("正在执行请勿操作。");
                if ((!com.yunke.helper.task.TaskId.assertTaskId(119)) && (!com.yunke.helper.task.TaskId.assertTaskId(122))) {
                    if ((!com.yunke.helper.task.TaskId.assertTaskId(104)) && (!com.yunke.helper.task.TaskId.assertTaskId(105))) {
                        if ((com.yunke.helper.task.TaskId.assertTaskId(53)) && (!com.yunke.helper.task.data.o.e(v1))) {
                            com.yunke.helper.task.data.o.a(v1);
                        }
                        this.d(v0_1);
                        return;
                    } else {
                        this.e(v0_1);
                        return;
                    }
                } else {
                    this.c(v0_1);
                }
            }
            return;
        } else {
            com.yunke.helper.w0.h(2000);
            android.view.accessibility.AccessibilityNodeInfo v0_3 = com.yunke.helper.accessibility.n.T("步数排行榜");
            if (v0_3 == null) {
                com.yunke.helper.w0.h(1500);
                v0_3 = com.yunke.helper.accessibility.n.T("步数排行榜");
            }
            if (v0_3 == null) {
                com.yunke.helper.task.TaskId.stop("查找步数排行榜失败");
                return;
            } else {
                com.yunke.helper.accessibility.n.V0(v0_3);
                return;
            }
        }
    }
}
