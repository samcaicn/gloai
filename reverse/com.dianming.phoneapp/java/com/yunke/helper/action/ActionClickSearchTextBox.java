package com.yunke.helper.action;
public class ActionClickSearchTextBox implements com.yunke.helper.action.Action {

    public ActionClickSearchTextBox()
    {
        return;
    }

    private void b()
    {
        com.yunke.util.j.c("wxz", "clickLable()----");
        String v0_2 = com.yunke.helper.task.data.x.d();
        if (android.text.TextUtils.isEmpty(v0_2)) {
            this.c();
            return;
        } else {
            android.view.accessibility.AccessibilityNodeInfo v2_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_LABLE);
            int v3 = 0;
            while ((v2_1 != null) && (v3 < v2_1.getChildCount())) {
                android.view.accessibility.AccessibilityNodeInfo v4_1 = v2_1.getChild(v3);
                if (v4_1 != null) {
                    boolean v5_0 = com.yunke.helper.accessibility.n.g0(v4_1);
                    if (!android.text.TextUtils.isEmpty(v5_0)) {
                        if ((2 != com.yunke.helper.task.data.x.l()) || (com.yunke.helper.task.data.x.r(v5_0))) {
                            if (v0_2.equals(v5_0)) {
                                com.yunke.helper.accessibility.n.N0(v4_1);
                                com.yunke.util.j.c("wxz", "clickLable()----lable.equals(child.getText().toString()");
                                return;
                            }
                        } else {
                            if (v5_0.contains(v0_2)) {
                                com.yunke.helper.accessibility.n.N0(v4_1);
                                com.yunke.util.j.c("wxz", "clickLable()----child.getText().toString().contains(lable)");
                                return;
                            }
                        }
                    }
                }
                v3++;
            }
            com.yunke.util.j.c("wxz", "clickLable()----l也有可能没找到 ，因为没有人被标注 这个标签 继续下一个");
            com.yunke.helper.task.data.x.z();
            this.b();
            return;
        }
    }

    private void c()
    {
        com.yunke.util.j.c("wxz", "clickNextStep()");
        if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
            com.yunke.helper.w0.h(500);
            com.yunke.rpa.uni.UiObject v2_1 = com.yunke.rpa.api.By.E(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
            if (v2_1 == null) {
                v2_1 = com.yunke.rpa.api.By.a.q("Button").r0("选中").P(-1);
            }
            if (v2_1 == null) {
                com.yunke.util.j.d("找不到下一步按钮");
            } else {
                if (v2_1.H()) {
                    com.yunke.util.j.c("wxz", "clickNextStep()----2222222");
                    v2_1.q0();
                    com.yunke.helper.task.data.x.E(1);
                    com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.masssend.ui.MassSendMsgUI");
                    return;
                } else {
                    com.yunke.util.j.c("wxz", "clickNextStep()----1111111");
                    com.yunke.helper.task.data.x.D(1);
                    com.yunke.helper.task.TaskId.stop(4, "群发完毕。");
                    return;
                }
            }
        }
        return;
    }

    private static android.view.accessibility.AccessibilityNodeInfo d()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND);
        if (v0_1 == null) {
            v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MORE_FRIEND_LIST);
        }
        return v0_1;
    }

    private void e(boolean p12, com.yunke.util.h p13)
    {
        long v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND);
        if (v0_1 == 0) {
            v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MORE_FRIEND_LIST);
        }
        if (v0_1 != 0) {
            p13.b = "";
            int v2 = 0;
            while ((com.yunke.helper.task.TaskId.get().mCurrentId > 0) && (v2 < v0_1.getChildCount())) {
                float v3_7 = v0_1.getChild(v2);
                float v4_4 = com.yunke.helper.accessibility.n.N(v3_7, com.yunke.helper.util.WechatUI.ID_FRIEND_CHOOSE_BOX);
                float v5_1 = com.yunke.helper.accessibility.n.N(v3_7, com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD);
                if (v5_1 == 0) {
                    v5_1 = com.yunke.helper.accessibility.n.N(v3_7, com.yunke.helper.util.WechatUI.ID_FROM_BOOK_FRIENG);
                }
                String v6 = com.yunke.helper.accessibility.n.g0(v5_1);
                p13.b = v6;
                if ((v4_4 != 0) && ((!v4_4.isChecked()) && (!android.text.TextUtils.isEmpty(v6)))) {
                    if (com.yunke.helper.task.data.x.q(v6)) {
                        if (com.yunke.helper.task.data.x.s()) {
                            if ((p12 == 0) || (!com.yunke.helper.task.data.x.f(v6))) {
                                com.yunke.helper.w0.h(200);
                                if (!v3_7.isClickable()) {
                                    float v3_9 = new android.graphics.Rect();
                                    v4_4.getBoundsInScreen(v3_9);
                                    if (v2 != (v0_1.getChildCount() - 1)) {
                                        com.yunke.helper.accessibility.n.T0((((float) v3_9.left) + (((float) v3_9.width()) / 1073741824)), ((float) v3_9.bottom), 300);
                                    } else {
                                        com.yunke.helper.accessibility.n.N0(v5_1);
                                    }
                                } else {
                                    com.yunke.helper.accessibility.n.N0(v3_7);
                                }
                                com.yunke.helper.task.data.x.c(v6);
                                com.yunke.helper.task.data.n.e();
                                com.yunke.helper.w0.h(300);
                                com.yunke.helper.o0.h("");
                            } else {
                                v2++;
                            }
                        } else {
                            com.yunke.helper.task.data.x.b(v6);
                        }
                    }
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
            if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p13.c())) {
                com.yunke.util.j.c("wxz", "ActionClickSearchTextBox---都发完了 标记--11111");
            } else {
                com.yunke.helper.accessibility.n.z0(v0_1);
                com.yunke.helper.w0.h(1300);
                this.f(p12, p13);
                return;
            }
        }
        return;
    }

    private void f(boolean p6, com.yunke.util.h p7)
    {
        if (com.yunke.helper.util.g.j(com.yunke.helper.a0.n().p().a())) {
            int v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_EDIT_PARENT);
            long v1_1 = com.yunke.helper.accessibility.n.P(com.yunke.helper.util.WechatUI.ID_FRIEND_CHOOSE_BOX, 1);
            int v3_1 = com.yunke.helper.accessibility.n.P(com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD, 1);
            boolean v2_1 = com.yunke.helper.accessibility.n.P(com.yunke.helper.util.WechatUI.ID_FROM_BOOK_FRIENG, 1);
            int v3_2 = com.yunke.helper.accessibility.n.g0(v3_1);
            boolean v2_2 = com.yunke.helper.accessibility.n.g0(v2_1);
            if ((android.text.TextUtils.isEmpty(v3_2)) || (com.yunke.helper.task.data.x.q(v3_2))) {
                if ((android.text.TextUtils.isEmpty(v2_2)) || (com.yunke.helper.task.data.x.q(v2_2))) {
                    if ((v0_1 != 0) && (v1_1 != 0)) {
                        int v0_4 = new android.graphics.Rect();
                        v1_1.getBoundsInScreen(v0_4);
                        com.yunke.helper.w0.h(500);
                        int v3_9 = (com.yunke.common.utils.h.b(com.yunke.helper.a0.n().p().a()) / 2);
                        com.yunke.helper.accessibility.n.i1((com.yunke.common.utils.h.c(com.yunke.helper.a0.n().p().a()) / 2), v3_9, (((v0_4.height() * 3) + v3_9) + 20));
                        com.yunke.helper.w0.h(500);
                    }
                } else {
                    this.e(p6, p7);
                    return;
                }
            } else {
                this.e(p6, p7);
                return;
            }
        }
        this.e(p6, p7);
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        com.yunke.util.j.c("wxz", "进入---ActionClickSearchTextBox");
        com.yunke.helper.w0.g();
        if ((com.yunke.helper.accessibility.n.T("选择收信人") != null) || (com.yunke.helper.accessibility.n.T("选择朋友") != null)) {
            com.yunke.helper.w0.h(400);
            if ((com.yunke.helper.task.data.x.o().size() < com.yunke.helper.task.data.x.h()) && (!com.yunke.helper.task.data.x.u())) {
                if ((!"0".equals(com.yunke.helper.task.data.x.p())) && (!"2".equals(com.yunke.helper.task.data.x.p()))) {
                    if ("1".equals(com.yunke.helper.task.data.x.p())) {
                        com.yunke.util.j.c("wxz", "--ActionClickSearchTextBox---需要选择标签");
                        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_RECIPIENT_TEXT_BOX);
                        String v4_15 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_LABLE);
                        if (v4_15 == null) {
                            com.yunke.helper.w0.h(1500);
                            v4_15 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_LABLE);
                        }
                        if ((v4_15 == null) || (v4_15.getChildCount() > 0)) {
                            this.b();
                        } else {
                            com.yunke.helper.task.TaskId.stop("根据微信改版，请至少存在两排标签");
                            return;
                        }
                    }
                    return;
                } else {
                    com.yunke.util.j.c("wxz", "--ActionClickSearchTextBox---无需选择标签");
                    this.e("2".equals(com.yunke.helper.task.data.x.p()), new com.yunke.util.h());
                    com.yunke.helper.w0.h(2000);
                    this.c();
                    return;
                }
            } else {
                this.c();
                return;
            }
        } else {
            com.yunke.util.j.c("wxz", "--ActionClickSearchTextBox---不是这个界面 ，返回");
            return;
        }
    }
}
