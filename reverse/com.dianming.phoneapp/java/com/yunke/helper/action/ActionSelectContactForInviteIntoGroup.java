package com.yunke.helper.action;
public class ActionSelectContactForInviteIntoGroup implements com.yunke.helper.action.Action {

    public ActionSelectContactForInviteIntoGroup()
    {
        return;
    }

    private void b(android.view.accessibility.AccessibilityNodeInfo p10, int p11, int p12, java.util.List p13, java.util.List p14, com.yunke.util.h p15)
    {
        if (p10 != null) {
            p15.b = "";
            int v3 = p11;
            int v4 = p12;
            int v11_3 = 0;
            while (v11_3 < p10.getChildCount()) {
                android.view.accessibility.AccessibilityNodeInfo v2_5;
                String v12_11 = p10.getChild(v11_3);
                long v1_3 = com.yunke.helper.accessibility.n.N(v12_11, com.yunke.helper.util.WechatUI.ID_FRIEND_CHOOSE_BOX);
                if (!com.yunke.helper.util.g.k(com.yunke.helper.a0.n().p().a())) {
                    v2_5 = com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD;
                } else {
                    v2_5 = com.yunke.helper.util.WechatUI.ID_FROM_BOOK_FRIENG;
                }
                String v12_12 = com.yunke.helper.accessibility.n.N(v12_11, v2_5);
                android.view.accessibility.AccessibilityNodeInfo v2_6 = com.yunke.helper.accessibility.n.g0(v12_12);
                p15.b = v2_6;
                try {
                    if ((v1_3 != 0) && ((!v1_3.isChecked()) && ((v12_12 != null) && ((v12_12.isVisibleToUser()) && ((!android.text.TextUtils.isEmpty(v2_6)) && (!com.yunke.helper.task.data.o.e(v2_6))))))) {
                        com.yunke.helper.task.data.o.a(v2_6);
                        if (v4 != 0) {
                            v4--;
                        } else {
                            if (!"2".equals(com.yunke.helper.action.LabelSettingMem.l())) {
                                com.yunke.helper.accessibility.n.N0(v1_3);
                            } else {
                                if ((!p13.isEmpty()) && (!p14.isEmpty())) {
                                    String v12_21 = p14.iterator();
                                    while (v12_21.hasNext()) {
                                        boolean v5_3 = ((com.yunke.helper.task.data.LabelEntity) v12_21.next());
                                        if ((p13.contains(v5_3.getLabelName())) && (v5_3.getLabelFriends().contains(v2_6))) {
                                            com.yunke.helper.action.LabelSettingMem.A(0);
                                        }
                                    }
                                }
                                if (!com.yunke.helper.action.LabelSettingMem.q()) {
                                    com.yunke.helper.action.LabelSettingMem.A(1);
                                } else {
                                    com.yunke.helper.accessibility.n.N0(v1_3);
                                }
                            }
                            com.yunke.helper.task.data.n.e();
                            v3--;
                            com.yunke.helper.w0.g();
                        }
                        if ((!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.k.B())) && (((long) com.yunke.helper.task.data.o.g()) >= (((long) com.yunke.helper.task.data.k.W()) + Long.valueOf(com.yunke.helper.task.data.k.B()).longValue()))) {
                            com.yunke.helper.task.data.o.M();
                            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_WINDOW_CONFIRM);
                            this.e(0);
                            return;
                        }
                    }
                    if (v3 != 0) {
                        v11_3++;
                    } else {
                        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_WINDOW_CONFIRM);
                        this.e(0);
                        return;
                    }
                } catch (Exception) {
                }
            }
            if (v3 != 0) {
                if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p15.c())) {
                    com.yunke.helper.task.data.o.M();
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_WINDOW_CONFIRM);
                    this.e(0);
                } else {
                    String v10_8;
                    com.yunke.helper.accessibility.n.z0(p10);
                    com.yunke.helper.w0.h(1300);
                    if (!com.yunke.helper.util.g.k(com.yunke.helper.a0.n().p().a())) {
                        v10_8 = com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND;
                    } else {
                        v10_8 = com.yunke.helper.util.WechatUI.ID_MORE_FRIEND_LIST;
                    }
                    this.b(com.yunke.helper.accessibility.n.O(v10_8), v3, v4, p13, p14, p15);
                }
            }
        }
        return;
    }

    private void c()
    {
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.contact.SelectContactUI")) {
            String v0_3 = com.yunke.helper.action.LabelSettingMem.g(1);
            if (android.text.TextUtils.isEmpty(v0_3)) {
                this.d();
            } else {
                android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_LABLE);
                int v3 = 0;
                while ((v1_1 != null) && (v3 < v1_1.getChildCount())) {
                    android.view.accessibility.AccessibilityNodeInfo v4_1 = v1_1.getChild(v3);
                    if (!v0_3.equals(com.yunke.helper.accessibility.n.g0(v4_1))) {
                        v3++;
                    } else {
                        com.yunke.helper.accessibility.n.N0(v4_1);
                        return;
                    }
                }
                com.yunke.helper.action.LabelSettingMem.g(0);
                this.c();
                return;
            }
        }
        return;
    }

    private void d()
    {
        String v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_WINDOW_CONFIRM);
        if ((v0_2 == null) || (v0_2.isEnabled())) {
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_WINDOW_CONFIRM);
            this.e(0);
        } else {
            com.yunke.helper.util.h.c("返回", com.yunke.helper.util.WechatUI.ID_CARD_SEARCH_FRIEND_BACK_PUS);
        }
        com.yunke.helper.task.data.o.M();
        return;
    }

    private void e(boolean p5)
    {
        com.yunke.helper.w0.h(1000);
        if (p5 == null) {
            com.yunke.helper.util.h.a("");
        }
        String v5_6 = com.yunke.helper.accessibility.n.I("android.widget.ProgressBar");
        android.view.accessibility.AccessibilityNodeInfo vtmp2 = com.yunke.helper.accessibility.n.T("正在添加联系人…");
        if ((v5_6 == null) && (vtmp2 == null)) {
            com.yunke.helper.w0.h(500);
            if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NOT_ADDED_POP) != null) {
                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
                this.e(1);
            }
            return;
        } else {
            com.yunke.helper.w0.h(500);
            this.e(1);
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p9)
    {
        com.yunke.helper.w0.h(1000);
        if (com.yunke.helper.task.data.k.o() < 39) {
            if (!"1".equals(com.yunke.helper.action.LabelSettingMem.l())) {
                String v9_2 = new java.util.ArrayList();
                java.util.List v0_2 = new java.util.ArrayList();
                if (("2".equals(com.yunke.helper.action.LabelSettingMem.l())) && (!android.text.TextUtils.isEmpty(com.yunke.helper.action.LabelSettingMem.k()))) {
                    v9_2 = new java.util.ArrayList(java.util.Arrays.asList(com.yunke.helper.action.LabelSettingMem.k().split(",")));
                    v0_2 = ((java.util.List) new com.google.gson.Gson().fromJson(com.yunke.common.utils.b0.h("key_wechat_friend_label", ""), new com.yunke.helper.action.ActionSelectContactForInviteIntoGroup$1(this).getType()));
                }
                java.util.ArrayList v5 = v9_2;
                java.util.ArrayList v6 = v0_2;
                if (!com.yunke.helper.task.data.o.s()) {
                    String v9_11;
                    int v4 = com.yunke.helper.task.data.k.W();
                    if (!com.yunke.helper.util.g.k(com.yunke.helper.a0.n().p().a())) {
                        v9_11 = com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND;
                    } else {
                        v9_11 = com.yunke.helper.util.WechatUI.ID_MORE_FRIEND_LIST;
                    }
                    this.b(com.yunke.helper.accessibility.n.O(v9_11), 39, v4, v5, v6, new com.yunke.util.h());
                    return;
                } else {
                    com.yunke.helper.accessibility.n.L0();
                    return;
                }
            } else {
                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_RECIPIENT_TEXT_BOX);
                com.yunke.helper.w0.g();
                this.c();
                return;
            }
        } else {
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_WINDOW_CONFIRM);
            this.e(0);
            return;
        }
    }
}
