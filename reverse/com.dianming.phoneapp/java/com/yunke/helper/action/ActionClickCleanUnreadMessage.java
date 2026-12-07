package com.yunke.helper.action;
public class ActionClickCleanUnreadMessage implements com.yunke.helper.action.Action {

    public ActionClickCleanUnreadMessage()
    {
        return;
    }

    private void b()
    {
        com.yunke.helper.w0.g();
        if (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.chatting.ChattingUI")) {
            if (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.LauncherUI")) {
                String v0_1 = com.yunke.rpa.api.By.a;
                com.yunke.rpa.uni.UiObject v1_1 = v0_1.A("返回").P(-1);
                com.yunke.rpa.uni.UiObject v4_2 = v0_1.A("菜单").P(-1);
                com.yunke.rpa.uni.UiObject vtmp8 = v0_1.A("微信游戏").P(-1);
                if ((v4_2 != null) || ((v1_1 != null) || (vtmp8 != null))) {
                    com.yunke.util.j.d("-----返回---菜单");
                    com.yunke.helper.accessibility.n.L0();
                }
            }
            return;
        } else {
            com.yunke.helper.util.h.b("返回");
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p1)
    {
        this.c();
        return;
    }

    public void c()
    {
        if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
            String v0_13 = com.yunke.helper.accessibility.n.n0(0);
            if (v0_13 != null) {
                com.yunke.helper.accessibility.n.Q0(v0_13);
                com.yunke.helper.w0.h(1500);
                String v0_1 = this.d();
                if ((v0_1 == null) || (!com.yunke.helper.task.TaskId.assertTaskId(21))) {
                    if (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.LauncherUI")) {
                        com.yunke.helper.w0.i();
                        this.c();
                    } else {
                        com.yunke.helper.w0.j();
                        String v0_5 = com.yunke.helper.util.h.p();
                        android.view.accessibility.AccessibilityNodeInfo v2_2 = com.yunke.helper.accessibility.n.N(v0_5, com.yunke.helper.util.WechatUI.ID_CLEA_NUNREAD_MESSAGE_READ);
                        android.view.accessibility.AccessibilityNodeInfo vtmp12 = com.yunke.helper.accessibility.n.N(v0_5, com.yunke.helper.util.WechatUI.ID_CLEA_NUNREAD_MESSAGE_READ_);
                        if ((v2_2 == null) && (vtmp12 == null)) {
                            com.yunke.helper.task.TaskId.stop(21);
                            return;
                        } else {
                            this.c();
                            return;
                        }
                    }
                } else {
                    String v0_8 = v0_1.l();
                    com.yunke.helper.accessibility.n.S0(((float) v0_8.centerX()), ((float) v0_8.bottom));
                    com.yunke.helper.w0.j();
                    String v0_12 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_GROUP_OVER_RETURN);
                    android.view.accessibility.AccessibilityNodeInfo vtmp9 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CARD_SEARCH_FRIEND_BACK_PUS);
                    if (v0_12 == null) {
                        if (vtmp9 == null) {
                            this.b();
                            com.yunke.helper.w0.g();
                        } else {
                            com.yunke.helper.util.h.c("返回", com.yunke.helper.util.WechatUI.ID_CARD_SEARCH_FRIEND_BACK_PUS);
                            this.b();
                            com.yunke.helper.w0.g();
                        }
                    } else {
                        com.yunke.helper.w0.g();
                        com.yunke.helper.util.h.b("返回");
                        this.b();
                        com.yunke.helper.w0.g();
                    }
                    com.yunke.helper.task.data.n.e();
                    com.yunke.helper.w0.i();
                    this.c();
                    return;
                }
            } else {
                com.yunke.util.j.d("---未读消息---null");
                com.yunke.helper.task.TaskId.stop();
                return;
            }
        }
        return;
    }

    public com.yunke.rpa.uni.UiObject d()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_2 = v0_0.y(com.yunke.helper.util.h.p());
        if (v1_2 == null) {
            return 0;
        } else {
            com.yunke.rpa.uni.UiObject v2_2 = v1_2.N(v0_0.X(com.yunke.helper.util.WechatUI.ID_CLEA_NUNREAD_MESSAGE_READ).w0(1));
            com.yunke.rpa.uni.UiObject v1_1 = v1_2.N(v0_0.X(com.yunke.helper.util.WechatUI.ID_CLEA_NUNREAD_MESSAGE_READ_).w0(1));
            if ((v2_2 == null) && (v1_1 == null)) {
                boolean v3_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CLEA_NUNREAD_MESSAGE_READ);
                android.view.accessibility.AccessibilityNodeInfo v4_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CLEA_NUNREAD_MESSAGE_READ_);
                if ((!v3_3) || (!v3_3.isVisibleToUser())) {
                    if ((v4_3 != null) && (v4_3.isVisibleToUser())) {
                        return v0_0.y(v4_3);
                    }
                } else {
                    return v0_0.y(v3_3);
                }
            }
            if (v2_2 == null) {
                return v1_1;
            } else {
                return v2_2;
            }
        }
    }
}
