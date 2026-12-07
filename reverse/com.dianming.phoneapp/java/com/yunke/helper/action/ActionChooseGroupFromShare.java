package com.yunke.helper.action;
public class ActionChooseGroupFromShare implements com.yunke.helper.action.Action {

    public ActionChooseGroupFromShare()
    {
        return;
    }

    private void b(android.view.accessibility.AccessibilityNodeInfo p8, int p9, com.yunke.util.h p10)
    {
        if (p8 != null) {
            p10.b = "";
            int v0_1 = 0;
            int v1_0 = 0;
            while (v1_0 < p8.getChildCount()) {
                android.view.accessibility.AccessibilityNodeInfo v2_0 = p8.getChild(v1_0);
                boolean v4_1 = com.yunke.helper.accessibility.n.N(v2_0, com.yunke.helper.util.WechatUI.ID_FRIEND_CHOOSE_BOX);
                android.view.accessibility.AccessibilityNodeInfo v2_1 = com.yunke.helper.accessibility.n.N(v2_0, com.yunke.helper.util.WechatUI.ID_CHOOSE_GROUP_ITEM_GROUP_NAME);
                String v5_1 = com.yunke.helper.accessibility.n.g0(v2_1);
                p10.b = v5_1;
                if ((!v4_1) || ((v4_1.isChecked()) || (android.text.TextUtils.isEmpty(v5_1)))) {
                    if (p9 == 0) {
                        com.yunke.helper.task.data.j.F(1);
                        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                        return;
                    }
                } else {
                    com.yunke.helper.w0.g();
                    if (com.yunke.helper.task.data.j.t(v5_1)) {
                    } else {
                        com.yunke.helper.task.data.j.c(v5_1);
                        com.yunke.helper.task.data.j.l();
                        if (com.yunke.helper.task.data.j.r() <= 0) {
                            if (com.yunke.helper.task.data.j.l() != 4) {
                                if ((com.yunke.helper.task.data.j.l() != 5) || (!com.yunke.helper.task.data.j.u(v5_1))) {
                                    if ((com.yunke.helper.task.data.j.l() != 6) || (com.yunke.helper.task.data.j.s(v5_1))) {
                                    } else {
                                        com.yunke.helper.accessibility.n.N0(v2_1);
                                        com.yunke.helper.task.data.n.e();
                                    }
                                } else {
                                    com.yunke.helper.accessibility.n.N0(v2_1);
                                    com.yunke.helper.task.data.n.e();
                                }
                            } else {
                                com.yunke.helper.accessibility.n.N0(v2_1);
                                com.yunke.helper.task.data.n.e();
                            }
                            p9--;
                        } else {
                            com.yunke.helper.task.data.j.G();
                        }
                    }
                }
                v1_0++;
            }
            com.yunke.helper.w0.g();
            if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p10.c())) {
                com.yunke.helper.task.data.j.F(1);
                if (p9 != 9) {
                    String v8_3 = com.yunke.helper.util.h.t();
                    int v9_2 = new StringBuilder();
                    v9_2.append("---点击右上角--nextBtn--");
                    if (v8_3 != null) {
                        v0_1 = 1;
                    }
                    v9_2.append(v0_1);
                    com.yunke.util.j.d(v9_2.toString());
                    if (v8_3 != null) {
                        com.yunke.helper.accessibility.n.N0(v8_3);
                    } else {
                        com.yunke.helper.task.TaskId.stop("未找到下一步按钮");
                        return;
                    }
                } else {
                    com.yunke.helper.task.data.j.E(1);
                    com.yunke.helper.accessibility.n.L0();
                    return;
                }
            } else {
                com.yunke.helper.accessibility.n.z0(p8);
                com.yunke.helper.w0.h(1300);
                this.b(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_GROUP_FROM_SEND_GROUP), p9, p10);
                return;
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        this.b(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_GROUP_FROM_SEND_GROUP), 9, new com.yunke.util.h());
        return;
    }
}
