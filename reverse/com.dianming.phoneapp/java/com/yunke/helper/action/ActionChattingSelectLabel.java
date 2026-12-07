package com.yunke.helper.action;
 class ActionChattingSelectLabel implements com.yunke.helper.action.Action {

    ActionChattingSelectLabel()
    {
        return;
    }

    private void b()
    {
        String v1 = com.yunke.helper.task.data.j.g(1);
        if (android.text.TextUtils.isEmpty(v1)) {
            com.yunke.helper.task.data.j.F(1);
            this.c();
            return;
        } else {
            android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_LABLE);
            int v3 = 0;
            while ((v0_1 != null) && (v3 < v0_1.getChildCount())) {
                android.view.accessibility.AccessibilityNodeInfo v4_1 = v0_1.getChild(v3);
                if (!v1.equals(com.yunke.helper.accessibility.n.g0(v4_1))) {
                    v3++;
                } else {
                    com.yunke.helper.accessibility.n.N0(v4_1);
                    return;
                }
            }
            com.yunke.helper.task.data.j.g(0);
            this.b();
            return;
        }
    }

    private void c()
    {
        int v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
        if ((v0_1 == 0) || (!v0_1.isEnabled())) {
            com.yunke.helper.task.data.j.E(1);
            com.yunke.helper.accessibility.n.L0();
            return;
        } else {
            com.yunke.helper.accessibility.n.N0(v0_1);
            return;
        }
    }

    private void d(int p8, com.yunke.util.h p9)
    {
        long v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND);
        if (v0_1 == 0) {
            v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MORE_FRIEND_LIST);
        }
        if (v0_1 != 0) {
            p9.b = "";
            int v1_0 = 0;
            while (v1_0 < v0_1.getChildCount()) {
                long v2_1 = v0_1.getChild(v1_0);
                if (v2_1 == 0) {
                    if (p8 == 0) {
                        com.yunke.helper.task.data.j.F(1);
                        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                        return;
                    }
                } else {
                    boolean v4_1 = com.yunke.helper.accessibility.n.N(v2_1, com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD);
                    if (!v4_1) {
                        v4_1 = com.yunke.helper.accessibility.n.N(v2_1, com.yunke.helper.util.WechatUI.ID_FROM_BOOK_FRIENG);
                    }
                    boolean v4_3 = com.yunke.helper.accessibility.n.g0(v4_1);
                    p9.b = v4_3;
                    if (android.text.TextUtils.isEmpty(v4_3)) {
                    } else {
                        com.yunke.helper.w0.i();
                        if (com.yunke.helper.task.data.j.t(v4_3)) {
                        } else {
                            com.yunke.helper.task.data.j.c(v4_3);
                            if (com.yunke.helper.task.data.j.r() <= 0) {
                                if ((com.yunke.helper.task.data.j.l() != 3) || (!com.yunke.helper.task.data.j.p(v4_3))) {
                                    com.yunke.helper.accessibility.n.N0(v2_1);
                                    com.yunke.helper.task.data.n.e();
                                    com.yunke.helper.task.data.j.b();
                                    p8--;
                                } else {
                                    com.yunke.helper.w0.h(500);
                                }
                            } else {
                                com.yunke.helper.task.data.j.G();
                            }
                        }
                    }
                }
                v1_0++;
            }
            if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p9.c())) {
                com.yunke.helper.task.data.j.F(1);
                int v8_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                if ((v8_2 == 0) || (!v8_2.isEnabled())) {
                    com.yunke.helper.task.data.j.E(1);
                    com.yunke.helper.accessibility.n.L0();
                } else {
                    com.yunke.helper.accessibility.n.N0(v8_2);
                    return;
                }
            } else {
                com.yunke.helper.accessibility.n.z0(v0_1);
                com.yunke.helper.w0.h(1300);
                this.d(p8, p9);
                return;
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        com.yunke.helper.w0.h(1000);
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.contact.SelectContactUI")) {
            if (!com.yunke.helper.task.TaskId.assertTaskId(138)) {
                if (!com.yunke.helper.task.data.j.w()) {
                    if (com.yunke.helper.task.data.j.l() != 1) {
                        if ((com.yunke.helper.task.data.j.l() != 2) && (com.yunke.helper.task.data.j.l() != 3)) {
                            return;
                        } else {
                            this.d(9, new com.yunke.util.h());
                            return;
                        }
                    } else {
                        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_RECIPIENT_TEXT_BOX);
                        com.yunke.helper.w0.i();
                        String v3_9 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_LABLE);
                        if (v3_9 == null) {
                            com.yunke.helper.w0.h(1500);
                            v3_9 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_LABLE);
                        }
                        if ((v3_9 == null) || (v3_9.getChildCount() > 0)) {
                            this.b();
                            return;
                        } else {
                            com.yunke.helper.task.TaskId.stop("根据微信改版，请至少存在两行标签");
                            return;
                        }
                    }
                } else {
                    this.c();
                    return;
                }
            } else {
                if (com.yunke.helper.task.data.j.w()) {
                    this.c();
                    return;
                } else {
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_CHOOSE_ONE_GROUP);
                    return;
                }
            }
        } else {
            return;
        }
    }
}
