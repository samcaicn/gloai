package com.yunke.helper.action;
public class ActionChooseArticleFriend implements com.yunke.helper.action.Action {

    public ActionChooseArticleFriend()
    {
        return;
    }

    private void b(int p7, com.yunke.util.h p8)
    {
        long v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND);
        if ((v0_2 == 0) && (com.yunke.helper.util.g.c(com.yunke.helper.a0.n().p().a()))) {
            v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MORE_FRIEND_LIST);
        }
        if (v0_2 != 0) {
            p8.b = "";
            int v1_2 = 0;
            while ((v1_2 < v0_2.getChildCount()) && (p7 > 0)) {
                android.view.accessibility.AccessibilityNodeInfo v3_4;
                long v2_4 = v0_2.getChild(v1_2);
                if (!com.yunke.helper.util.g.l(com.yunke.helper.a0.n().p().a())) {
                    v3_4 = com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD;
                } else {
                    v3_4 = com.yunke.helper.util.WechatUI.ID_FROM_BOOK_FRIENG;
                }
                android.view.accessibility.AccessibilityNodeInfo v3_5 = com.yunke.helper.accessibility.n.N(v2_4, v3_4);
                long v2_5 = com.yunke.helper.accessibility.n.N(v2_4, com.yunke.helper.util.WechatUI.ID_FRIEND_CHOOSE_BOX);
                String v4_1 = com.yunke.helper.accessibility.n.g0(v3_5);
                p8.b = v4_1;
                if ((v3_5 != null) && ((!android.text.TextUtils.isEmpty(v4_1)) && ((v2_5 != 0) && (!com.yunke.helper.task.data.d.o(v4_1))))) {
                    com.yunke.helper.task.data.d.a(v4_1);
                    if (!v2_5.isChecked()) {
                        com.yunke.helper.accessibility.n.N0(v3_5);
                        com.yunke.helper.w0.h(500);
                        p7--;
                    }
                }
                v1_2++;
            }
            if (p7 <= 0) {
                com.yunke.helper.task.data.d.s(1);
                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
            } else {
                if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p8.c())) {
                    int v7_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                    if (v7_3 != 0) {
                        if (!v7_3.isEnabled()) {
                            com.yunke.helper.accessibility.n.L0();
                            com.yunke.helper.task.TaskId.stop();
                            return;
                        } else {
                            com.yunke.helper.task.data.d.s(1);
                            com.yunke.helper.accessibility.n.N0(v7_3);
                            return;
                        }
                    }
                } else {
                    com.yunke.helper.accessibility.n.z0(v0_2);
                    com.yunke.helper.w0.h(1300);
                    this.b(p7, p8);
                    return;
                }
            }
        }
        return;
    }

    private void c(android.view.accessibility.AccessibilityNodeInfo p5)
    {
        if (p5 != null) {
            int v0_0 = 0;
            while (v0_0 < p5.getChildCount()) {
                android.view.accessibility.AccessibilityNodeInfo v1_0 = p5.getChild(v0_0);
                boolean v2_0 = com.yunke.helper.accessibility.n.g0(v1_0);
                if ((v1_0 == null) || ((android.text.TextUtils.isEmpty(v2_0)) || ((com.yunke.helper.task.data.d.c() == null) || (!v2_0.equals(com.yunke.helper.task.data.d.c()))))) {
                    v0_0++;
                } else {
                    com.yunke.helper.accessibility.n.N0(v1_0);
                    return;
                }
            }
            if (!com.yunke.helper.task.data.d.d()) {
                android.view.accessibility.AccessibilityNodeInfo v5_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                if (v5_1 != null) {
                    if (!v5_1.isEnabled()) {
                        com.yunke.helper.accessibility.n.L0();
                        com.yunke.helper.task.TaskId.stop();
                    } else {
                        com.yunke.helper.task.data.d.s(1);
                        com.yunke.helper.accessibility.n.N0(v5_1);
                        return;
                    }
                }
            } else {
                com.yunke.helper.w0.g();
                this.c(p5);
                return;
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p2)
    {
        if (!com.yunke.helper.task.TaskId.assertTaskId(119)) {
            if (com.yunke.helper.task.TaskId.assertTaskId(122)) {
                com.yunke.helper.w0.g();
                if (com.yunke.helper.task.data.d.k()) {
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                } else {
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_CHOOSE_ONE_GROUP);
                    return;
                }
            }
            return;
        } else {
            if (!"1".equals(com.yunke.helper.task.data.d.g())) {
                this.b(9, new com.yunke.util.h());
                return;
            } else {
                if (com.yunke.helper.task.data.d.e() <= 0) {
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                    return;
                } else {
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_RECIPIENT_TEXT_BOX);
                    com.yunke.helper.w0.g();
                    this.c(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_LABLE));
                    return;
                }
            }
        }
    }
}
