package com.yunke.helper.action;
public class MassageSendGroupChooseLabelFriend implements com.yunke.helper.action.Action {

    public MassageSendGroupChooseLabelFriend()
    {
        return;
    }

    private void b(com.yunke.util.h p12)
    {
        int v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND);
        if (v0_3 != 0) {
            p12.b = "";
            int v2 = 0;
            while (v2 < v0_3.getChildCount()) {
                int v3_3 = v0_3.getChild(v2);
                int v4_3 = com.yunke.helper.accessibility.n.N(v3_3, com.yunke.helper.util.WechatUI.ID_FRIEND_CHOOSE_BOX);
                float v5_1 = com.yunke.helper.accessibility.n.N(v3_3, com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD);
                String v6 = com.yunke.helper.accessibility.n.g0(v5_1);
                p12.b = v6;
                if ((v5_1 != 0) && ((!android.text.TextUtils.isEmpty(v6)) && (v4_3 != 0))) {
                    if (com.yunke.helper.task.data.x.q(v6)) {
                        if (com.yunke.helper.task.data.x.s()) {
                            com.yunke.helper.w0.h(200);
                            if (!v3_3.isClickable()) {
                                int v3_5 = new android.graphics.Rect();
                                v4_3.getBoundsInScreen(v3_5);
                                if (v2 != (v0_3.getChildCount() - 1)) {
                                    com.yunke.helper.accessibility.n.T0((((float) v3_5.left) + (((float) v3_5.width()) / 1073741824)), ((float) v3_5.bottom), 300);
                                } else {
                                    com.yunke.helper.accessibility.n.N0(v5_1);
                                }
                            } else {
                                com.yunke.helper.accessibility.n.N0(v3_3);
                            }
                            com.yunke.helper.task.data.x.c(v6);
                            com.yunke.helper.task.data.n.e();
                            com.yunke.helper.w0.h(300);
                            com.yunke.helper.o0.h("");
                        } else {
                            com.yunke.helper.task.data.x.b(v6);
                            v2++;
                        }
                    }
                    com.yunke.helper.task.data.x.o().size();
                    com.yunke.helper.task.data.x.h();
                    if (com.yunke.helper.task.data.x.o().size() < com.yunke.helper.task.data.x.h()) {
                        if (com.yunke.helper.task.data.x.i() <= 0) {
                            if ((com.yunke.helper.task.data.x.t()) && (com.yunke.helper.task.data.n.j() >= com.yunke.helper.task.data.x.j())) {
                                com.yunke.helper.task.data.x.D(1);
                                return;
                            }
                        } else {
                            if (com.yunke.helper.task.data.x.n() >= com.yunke.helper.task.data.x.i()) {
                                com.yunke.helper.task.data.x.D(1);
                                return;
                            }
                        }
                    } else {
                        if ((!com.yunke.helper.task.data.x.t()) || (com.yunke.helper.task.data.n.j() < com.yunke.helper.task.data.x.j())) {
                            return;
                        } else {
                            com.yunke.helper.task.data.x.D(1);
                            return;
                        }
                    }
                }
            }
            if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p12.c())) {
                com.yunke.util.j.c("wxz", "MassageSendGroupChooseLabelFriend---都发完了 标记--11111");
                int v12_7 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME));
                if (!android.text.TextUtils.isEmpty(v12_7)) {
                    com.yunke.helper.task.data.x.a(v12_7);
                }
            } else {
                com.yunke.helper.accessibility.n.z0(v0_3);
                com.yunke.helper.w0.h(1300);
                this.c();
                return;
            }
        }
        return;
    }

    private void c()
    {
        if (com.yunke.helper.util.g.j(com.yunke.helper.a0.n().p().a())) {
            int v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_EDIT_PARENT);
            long v1_1 = com.yunke.helper.accessibility.n.P(com.yunke.helper.util.WechatUI.ID_FRIEND_CHOOSE_BOX, 1);
            int v2_2 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.P(com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD, 1));
            if ((android.text.TextUtils.isEmpty(v2_2)) || (com.yunke.helper.task.data.x.q(v2_2))) {
                if ((v0_1 != 0) && (v1_1 != 0)) {
                    int v2_5 = new android.graphics.Rect();
                    v0_1.getBoundsInScreen(v2_5);
                    int v0_4 = new android.graphics.Rect();
                    v1_1.getBoundsInScreen(v0_4);
                    if (v2_5.bottom >= v0_4.bottom) {
                        com.yunke.helper.w0.h(500);
                        int v3_6 = (com.yunke.common.utils.h.b(com.yunke.helper.a0.n().p().a()) / 2);
                        com.yunke.helper.accessibility.n.i1((com.yunke.common.utils.h.c(com.yunke.helper.a0.n().p().a()) / 2), v3_6, (((v0_4.height() * 2) + v3_6) + 20));
                        com.yunke.helper.w0.h(500);
                    }
                }
            } else {
                this.b(new com.yunke.util.h());
                return;
            }
        }
        this.b(new com.yunke.util.h());
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p2)
    {
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.contact.SelectLabelContactUI")) {
            com.yunke.helper.w0.i();
            this.b(new com.yunke.util.h());
            com.yunke.helper.action.WechatCurrentActivity v2_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
            if ((v2_1 == null) || (!v2_1.isEnabled())) {
                com.yunke.helper.accessibility.n.L0();
            } else {
                com.yunke.helper.accessibility.n.N0(v2_1);
                com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.masssend.ui.MassSendSelectContactUI");
                return;
            }
        }
        return;
    }
}
