package com.yunke.helper.action;
public class ActionClickSearchBoxFromBusinessCardAddInputText implements com.yunke.helper.action.Action {

    public ActionClickSearchBoxFromBusinessCardAddInputText()
    {
        return;
    }

    private void b()
    {
        com.yunke.util.j.d("---clickDialogSendBtn---");
        com.yunke.helper.w0.h(1500);
        if ((!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.h0.z())) && (com.yunke.helper.task.data.o0.n())) {
            com.yunke.util.j.d("---clickDialogSendBtn---11111");
            long v0_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SHARE_FRIEND_DIALOG_EDITTEXT);
            if (v0_4 == 0) {
                v0_4 = com.yunke.helper.accessibility.n.I("android.widget.EditText");
            }
            if (v0_4 != 0) {
                com.yunke.helper.accessibility.n.C1(v0_4, com.yunke.helper.task.data.s.a(com.yunke.helper.task.data.h0.z()));
                com.yunke.helper.w0.h(3000);
            }
        }
        if (!com.yunke.helper.task.TaskId.assertTaskId(9)) {
            if (com.yunke.helper.task.TaskId.assertTaskId(62)) {
                com.yunke.helper.task.data.w.f();
            }
        } else {
            com.yunke.helper.task.data.h0.l();
        }
        com.yunke.helper.util.h.i();
        return;
    }

    private android.view.accessibility.AccessibilityNodeInfo c()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_RECIPIENT_TEXT_BOX);
        if (v0_6 != null) {
            com.yunke.helper.accessibility.n.C1(v0_6, com.yunke.helper.task.data.h0.Z());
            com.yunke.helper.w0.h(1500);
            if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.contact.SelectContactUI")) {
                com.yunke.helper.w0.h(1000);
                android.view.accessibility.AccessibilityNodeInfo v0_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND);
                if (v0_5 == null) {
                    v0_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CARD_SEARCH_LIST);
                }
                return v0_5;
            }
        }
        return 0;
    }

    private void d()
    {
        if (!com.yunke.helper.task.TaskId.assertTaskId(9)) {
            com.yunke.helper.task.TaskId.stop("发送失败，暂未找到该名片，请确定后重新发送");
            return;
        } else {
            if (com.yunke.helper.task.data.h0.D() < 3) {
                com.yunke.helper.task.data.h0.D0();
                com.yunke.helper.task.data.h0.E0(1);
                com.yunke.helper.util.h.b("返回");
                return;
            } else {
                com.yunke.helper.task.TaskId.stop("发送失败，暂未找到该名片，请确定后重新发送");
                return;
            }
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p8)
    {
        String v8_9 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME);
        if ((v8_9 != null) && (android.text.TextUtils.equals("选择联系人", com.yunke.helper.accessibility.n.g0(v8_9)))) {
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_RECIPIENT_TEXT_BOX);
            if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.contact.SelectContactUI")) {
                String v8_8 = this.c();
                if (v8_8 == null) {
                    com.yunke.helper.w0.j();
                    v8_8 = this.c();
                }
                if (v8_8 == null) {
                    this.d();
                } else {
                    String v0_5 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_RECIPIENT_TEXT_BOX));
                    int v1_1 = new StringBuilder();
                    v1_1.append("------发名片输入的字体:   ");
                    v1_1.append(v0_5);
                    com.yunke.util.j.c("wxz", v1_1.toString());
                    if (v8_8.getChildCount() > 0) {
                        int v1_4 = 0;
                        while (v1_4 < v8_8.getChildCount()) {
                            boolean v4_4;
                            android.view.accessibility.AccessibilityNodeInfo v3_1 = v8_8.getChild(v1_4);
                            if (!com.yunke.helper.util.g.j(com.yunke.helper.a0.n().p().a())) {
                                v4_4 = com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD;
                            } else {
                                v4_4 = com.yunke.helper.util.WechatUI.ID_FROM_BOOK_FRIENG;
                            }
                            boolean v4_5 = com.yunke.helper.accessibility.n.N(v3_1, v4_4);
                            String v5_1 = com.yunke.helper.accessibility.n.N(v3_1, com.yunke.helper.util.WechatUI.ID_WECHAT_WID);
                            if ((v5_1 == null) || (android.text.TextUtils.isEmpty(com.yunke.helper.accessibility.n.g0(v5_1)))) {
                                boolean v4_6 = com.yunke.helper.accessibility.n.g0(v4_5);
                                if (!android.text.TextUtils.isEmpty(v4_6)) {
                                    boolean v4_7 = v4_6.trim();
                                    String v5_7 = new StringBuilder();
                                    v5_7.append("------发名片备注:   ");
                                    v5_7.append(v4_7);
                                    com.yunke.util.j.c("wxz", v5_7.toString());
                                    if (v0_5.equals(v4_7)) {
                                        com.yunke.helper.accessibility.n.N0(v3_1);
                                        com.yunke.helper.w0.h(1500);
                                        com.yunke.helper.task.data.h0.l();
                                        com.yunke.helper.task.data.h0.m0();
                                        com.yunke.helper.util.h.c("返回", com.yunke.helper.util.WechatUI.ID_CARD_SEARCH_FRIEND_BACK_PUS);
                                        com.yunke.helper.w0.j();
                                        this.b();
                                        return;
                                    }
                                }
                                v1_4++;
                            } else {
                                String v5_4 = com.yunke.helper.accessibility.n.g0(v5_1).substring(5).trim();
                                if (!v5_4.equals(v0_5)) {
                                } else {
                                    String v8_3 = new StringBuilder();
                                    v8_3.append("------发名片EXID:   ");
                                    v8_3.append(v5_4);
                                    com.yunke.util.j.c("wxz", v8_3.toString());
                                    com.yunke.helper.accessibility.n.N0(v3_1);
                                }
                            }
                            com.yunke.helper.task.data.h0.l();
                            com.yunke.helper.task.data.h0.m0();
                            com.yunke.helper.util.h.c("返回", com.yunke.helper.util.WechatUI.ID_CARD_SEARCH_FRIEND_BACK_PUS);
                            com.yunke.helper.w0.j();
                            this.b();
                            return;
                        }
                    }
                    this.d();
                    return;
                }
            }
        }
        return;
    }
}
