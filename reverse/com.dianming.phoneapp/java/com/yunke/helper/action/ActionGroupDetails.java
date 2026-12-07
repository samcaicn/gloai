package com.yunke.helper.action;
 class ActionGroupDetails implements com.yunke.helper.action.Action {

    ActionGroupDetails()
    {
        return;
    }

    private void b()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ANDROID_LIST_VIEW);
        int v1 = 0;
        while ((v0_1 != null) && (v1 < v0_1.getChildCount())) {
            String v2_0 = v0_1.getChild(v1);
            if (com.yunke.helper.accessibility.n.S(v2_0, "群聊名称") != null) {
                String v2_1 = com.yunke.helper.accessibility.n.N(v2_0, com.yunke.helper.util.WechatUI.ID_ADDRESS_TEXT);
                if (v2_1 != null) {
                    String v2_2 = com.yunke.helper.accessibility.n.g0(v2_1);
                    if (!android.text.TextUtils.isEmpty(v2_2)) {
                        com.yunke.helper.task.data.q.t(v2_2);
                        return;
                    }
                }
            }
            v1++;
        }
        return;
    }

    private void c(com.yunke.util.h p7)
    {
        long v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ANDROID_LIST_VIEW);
        if (v0_1 != 0) {
            p7.b = "";
            int v1_3 = 0;
            while (v1_3 < v0_1.getChildCount()) {
                android.view.accessibility.AccessibilityNodeInfo v2_0 = v0_1.getChild(v1_3);
                android.view.accessibility.AccessibilityNodeInfo v4_1 = com.yunke.helper.accessibility.n.S(v2_0, "备注");
                p7.b = com.yunke.util.h.b(v2_0);
                if (v4_1 != null) {
                    android.view.accessibility.AccessibilityNodeInfo v4_3 = com.yunke.helper.accessibility.n.N(v2_0, com.yunke.helper.util.WechatUI.ID_ADDRESS_TEXT);
                    if (v4_3 == null) {
                        com.yunke.helper.task.data.q.z(1);
                        com.yunke.helper.accessibility.n.L0();
                        return;
                    } else {
                        if (!android.text.TextUtils.isEmpty(com.yunke.helper.accessibility.n.g0(v4_3))) {
                            com.yunke.helper.accessibility.n.N0(v2_0);
                            return;
                        }
                    }
                }
                v1_3++;
            }
            if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p7.c())) {
                com.yunke.helper.task.data.q.z(1);
                com.yunke.helper.accessibility.n.L0();
            } else {
                com.yunke.helper.accessibility.n.z0(v0_1);
                com.yunke.helper.w0.h(1300);
                return;
            }
        }
        return;
    }

    private void d(String p5, com.yunke.util.h p6)
    {
        long v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ANDROID_LIST_VIEW);
        if (v0_2 != 0) {
            p6.b = "";
            boolean v1_3 = 0;
            while (v1_3 < v0_2.getChildCount()) {
                String v2_0 = v0_2.getChild(v1_3);
                android.view.accessibility.AccessibilityNodeInfo v3 = com.yunke.helper.accessibility.n.S(v2_0, p5);
                p6.b = com.yunke.util.h.b(v2_0);
                if (v3 == null) {
                    v1_3++;
                } else {
                    com.yunke.helper.accessibility.n.N0(v3);
                    return;
                }
            }
            if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p6.c())) {
                StringBuilder v6_2 = new StringBuilder();
                v6_2.append("暂未发现");
                v6_2.append(p5);
                com.yunke.helper.task.TaskId.stop(v6_2.toString());
            } else {
                com.yunke.helper.accessibility.n.z0(v0_2);
                com.yunke.helper.w0.h(1300);
                this.d(p5, p6);
                return;
            }
        }
        return;
    }

    private void e(String p8, com.yunke.util.h p9)
    {
        long v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ANDROID_LIST_VIEW);
        if (v0_1 == 0) {
            v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_DELETE_CHAT_MEMBER);
        }
        if (v0_1 != 0) {
            p9.b = "";
            int v2 = 0;
            if (!com.yunke.helper.util.g.b(com.yunke.helper.a0.n().p().a())) {
                while (v2 < v0_1.getChildCount()) {
                    int v1_5 = v0_1.getChild(v2);
                    android.view.accessibility.AccessibilityNodeInfo v3_0 = com.yunke.helper.accessibility.n.S(v1_5, p8);
                    p9.b = com.yunke.util.h.b(v1_5);
                    if (v3_0 == null) {
                        v2++;
                    } else {
                        com.yunke.helper.accessibility.n.N0(v3_0);
                        return;
                    }
                }
            } else {
                int v1_7 = 0;
                while (v1_7 < v0_1.getChildCount()) {
                    android.view.accessibility.AccessibilityNodeInfo v3_2 = v0_1.getChild(v1_7);
                    if ((v3_2 != null) && (v3_2.getChildCount() > 0)) {
                        p9.b = com.yunke.util.h.b(v3_2);
                        int v4_2 = 0;
                        while (v4_2 < v3_2.getChildCount()) {
                            android.view.accessibility.AccessibilityNodeInfo v5_1 = v3_2.getChild(v4_2);
                            boolean v6_1 = com.yunke.helper.accessibility.n.N(v5_1, com.yunke.helper.util.WechatUI.ID_GROUP_ITEM_IMAGE);
                            if ((!v6_1) || (!p8.equals(com.yunke.helper.accessibility.n.f0(v6_1)))) {
                                v4_2++;
                            } else {
                                com.yunke.helper.accessibility.n.N0(v5_1);
                                return;
                            }
                        }
                    }
                    v1_7++;
                }
            }
            if ((com.yunke.helper.task.TaskId.get().mCurrentId > 0) && (p9.c())) {
                com.yunke.helper.accessibility.n.z0(v0_1);
                com.yunke.helper.w0.h(1300);
                this.e(p8, p9);
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.chatroom.ui.ChatroomInfoUI")) {
            if (!com.yunke.helper.task.data.q.s()) {
                if (!com.yunke.helper.task.TaskId.assertTaskId(144)) {
                    if (!com.yunke.helper.task.TaskId.assertTaskId(145)) {
                        if (com.yunke.helper.task.TaskId.assertTaskId(146)) {
                            com.yunke.util.h v3_7 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_CONVERSATION_DETAIL_CONTACT_LIST_ITEM_NAME);
                            if ((v3_7 != null) && (v3_7.size() >= 2)) {
                                com.yunke.helper.a0.n().p().o("fl_window_task_cancel");
                                com.yunke.helper.a0.n().p().U(1);
                                com.yunke.helper.w0.h(2000);
                                this.e("添加成员", new com.yunke.util.h());
                                return;
                            } else {
                                com.yunke.helper.task.data.q.z(1);
                                com.yunke.helper.accessibility.n.L0();
                            }
                        }
                    } else {
                        this.c(new com.yunke.util.h());
                        return;
                    }
                } else {
                    this.d("群公告", new com.yunke.util.h());
                    com.yunke.helper.w0.i();
                    com.yunke.util.h v3_21 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NOT_ADDED_POP);
                    if ((v3_21 != null) && (android.text.TextUtils.equals("只有群主及管理员可以编辑群公告", com.yunke.helper.accessibility.n.g0(v3_21)))) {
                        com.yunke.helper.task.data.q.z(1);
                        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
                        com.yunke.helper.w0.g();
                        com.yunke.helper.accessibility.n.L0();
                        return;
                    }
                }
            } else {
                if (com.yunke.helper.task.TaskId.assertTaskId(145)) {
                    this.b();
                }
                com.yunke.helper.accessibility.n.L0();
                return;
            }
        }
        return;
    }
}
