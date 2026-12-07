package com.yunke.helper.action;
public class ActionSearchInputRemark implements com.yunke.helper.action.Action {

    public ActionSearchInputRemark()
    {
        return;
    }

    private boolean b(android.view.accessibility.AccessibilityNodeInfo p4, com.yunke.common.net.entity.PullGroupsEntity p5)
    {
        com.yunke.helper.accessibility.n.C1(p4, p5.getGroupName());
        com.yunke.helper.w0.j();
        com.yunke.helper.w0.j();
        int v4_5 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD).iterator();
        while (v4_5.hasNext()) {
            android.view.accessibility.AccessibilityNodeInfo v0_3 = ((android.view.accessibility.AccessibilityNodeInfo) v4_5.next());
            boolean v1_0 = com.yunke.helper.accessibility.n.g0(v0_3);
            if ((!android.text.TextUtils.isEmpty(v1_0)) && (v1_0.equals(p5.getGroupName()))) {
                com.yunke.helper.w0.j();
                com.yunke.helper.accessibility.n.N0(v0_3);
                return 1;
            }
        }
        return 0;
    }

    private void c(String p8, String p9, android.view.accessibility.AccessibilityNodeInfo p10)
    {
        com.yunke.helper.w0.j();
        if ((p8 != null) && (!android.text.TextUtils.isEmpty(p8))) {
            com.yunke.helper.accessibility.n.C1(p10, p8);
            com.yunke.helper.w0.j();
            boolean v10_1 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD).iterator();
            while (v10_1.hasNext()) {
                String v0_5 = ((android.view.accessibility.AccessibilityNodeInfo) v10_1.next());
                boolean v1_1 = com.yunke.helper.accessibility.n.g0(v0_5);
                if ((!android.text.TextUtils.isEmpty(v1_1)) && (v1_1.equals(p8))) {
                    com.yunke.helper.accessibility.n.N0(v0_5);
                    com.yunke.helper.w0.j();
                    return;
                }
            }
            android.view.accessibility.AccessibilityNodeInfo v8_2 = com.yunke.helper.accessibility.n.T("更多联系人");
            if ((v8_2 != null) && (v8_2.getClassName().toString().equals("android.widget.TextView"))) {
                com.yunke.helper.accessibility.n.N0(v8_2);
                return;
            }
        }
        com.yunke.helper.w0.i();
        com.yunke.helper.a0.n().p().h(com.yunke.helper.task.TaskId.get().mTaskKey, p9, 3, 0, 2, 0);
        com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.fts.ui.FTSMainUI");
        return;
    }

    private void d(String p2, String p3, android.view.accessibility.AccessibilityNodeInfo p4)
    {
        com.yunke.helper.w0.j();
        if (com.yunke.helper.accessibility.n.P0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NEW_FRIEND_SEARCH_WINDOW))) {
            com.yunke.helper.w0.j();
            com.yunke.helper.w0.j();
            if ((com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.fts.ui.FTSMainUI")) || ((com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.widget.a.d")) || ((com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.widget.b.d")) || ((com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.widget.a.e")) || (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.widget.dialog.")))))) {
                boolean v0_12 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NOT_ADDED_POP);
                if ((v0_12) && (!android.text.TextUtils.isEmpty(com.yunke.helper.accessibility.n.g0(v0_12)))) {
                    com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON));
                    this.c(p2, p3, p4);
                }
            }
        }
        return;
    }

    private void e(android.view.accessibility.AccessibilityNodeInfo p6)
    {
        com.yunke.common.net.request.TaskBatchNewsBody v0_0 = com.yunke.helper.task.data.a0.g();
        if (v0_0 == null) {
            com.yunke.common.net.request.TaskBatchNewsBody v0_1 = com.yunke.helper.task.data.a0.h();
            if (v0_1 == null) {
                this.f();
                return;
            } else {
                com.yunke.helper.task.data.a0.A(v0_1.getFriends());
                v0_0 = com.yunke.helper.task.data.a0.g();
            }
        }
        String v1_1 = com.yunke.common.utils.b0.h("key_note_send_friend_content", "");
        if ((android.text.TextUtils.isEmpty(v1_1)) || (Integer.parseInt(v1_1.split("，")[1]) > 0)) {
            if (v0_0 == null) {
                this.f();
                return;
            } else {
                com.yunke.helper.w0.j();
                if ((v0_0.getFriendNickname() != null) && (!android.text.TextUtils.isEmpty(v0_0.getFriendNickname()))) {
                    com.yunke.helper.accessibility.n.C1(p6, v0_0.getFriendNickname());
                    com.yunke.helper.w0.j();
                    String v1_9 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD).iterator();
                    while (v1_9.hasNext()) {
                        boolean v2_11 = ((android.view.accessibility.AccessibilityNodeInfo) v1_9.next());
                        String v3_2 = com.yunke.helper.accessibility.n.g0(v2_11);
                        if ((!android.text.TextUtils.isEmpty(v3_2)) && (v3_2.equals(v0_0.getFriendNickname()))) {
                            com.yunke.helper.accessibility.n.N0(v2_11);
                            com.yunke.helper.w0.j();
                            return;
                        }
                    }
                    String v1_11 = com.yunke.helper.accessibility.n.T("更多联系人");
                    if ((v1_11 == null) || (!v1_11.getClassName().toString().equals("android.widget.TextView"))) {
                        com.yunke.helper.w0.i();
                        com.yunke.helper.task.data.a0.a(new com.yunke.common.net.request.TaskBatchNewsBody().setId(v0_0.getId()).setStatus("3"));
                        this.e(p6);
                    } else {
                        com.yunke.helper.accessibility.n.N0(v1_11);
                        return;
                    }
                }
                return;
            }
        } else {
            com.yunke.helper.w0.j();
            com.yunke.helper.accessibility.n.L0();
            com.yunke.helper.task.TaskId.stop();
            return;
        }
    }

    private void f()
    {
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.fts.ui.FTSMainUI")) {
            com.yunke.helper.accessibility.n.L0();
        }
        com.yunke.helper.w0.g();
        com.yunke.helper.task.TaskId.stop();
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p5)
    {
        com.yunke.helper.w0.j();
        if (!com.yunke.helper.task.TaskId.assertTaskId(116)) {
            if (!com.yunke.helper.task.TaskId.assertTaskId(114)) {
                if (!com.yunke.helper.task.TaskId.assertTaskId(115)) {
                    if (com.yunke.helper.task.TaskId.assertTaskId(117)) {
                        String v5_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT);
                        com.yunke.helper.task.data.a0.C(0);
                        com.yunke.helper.task.data.a0.B(0);
                        this.e(v5_6);
                    }
                } else {
                    String v5_7 = com.yunke.helper.task.data.a0.d();
                    if (v5_7 != null) {
                        com.yunke.helper.task.data.a0.C(0);
                        com.yunke.helper.task.data.a0.z("");
                        String v0_8 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT);
                        String v1_3 = v5_7.getFriendWxid();
                        String v2_0 = v5_7.getFriendNickname();
                        if ((v1_3 == null) || (android.text.TextUtils.isEmpty(v1_3))) {
                            com.yunke.helper.accessibility.n.C1(v0_8, v2_0);
                            this.c(v2_0, v5_7.getId(), v0_8);
                            return;
                        } else {
                            com.yunke.helper.accessibility.n.C1(v0_8, v1_3);
                            this.d(v2_0, v5_7.getId(), v0_8);
                            return;
                        }
                    }
                }
            } else {
                String v5_12 = com.yunke.helper.task.data.a0.e();
                if (v5_12 != null) {
                    com.yunke.helper.task.data.a0.C(0);
                    String v0_10 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT);
                    String v1_4 = v5_12.getFriendWxid();
                    String v2_1 = v5_12.getFriendNickname();
                    if ((v1_4 == null) || (android.text.TextUtils.isEmpty(v1_4))) {
                        com.yunke.helper.accessibility.n.C1(v0_10, v2_1);
                        this.c(v2_1, v5_12.getId(), v0_10);
                        return;
                    } else {
                        com.yunke.helper.accessibility.n.C1(v0_10, v1_4);
                        this.d(v2_1, v5_12.getId(), v0_10);
                        return;
                    }
                }
            }
            if (!com.yunke.helper.task.TaskId.assertTaskId(117)) {
                this.f();
            }
        } else {
            String v5_18 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT);
            String v0_12 = com.yunke.helper.task.data.a0.k();
            if (v0_12 == null) {
                com.yunke.helper.accessibility.n.L0();
                com.yunke.helper.task.TaskId.stop();
                return;
            } else {
                if (!this.b(v5_18, v0_12)) {
                    String v5_21 = v0_12.getFriends().iterator();
                    while (v5_21.hasNext()) {
                        com.yunke.helper.task.data.a0.a(new com.yunke.common.net.request.TaskBatchNewsBody().setId(((com.yunke.common.net.entity.FriendsEntity) v5_21.next()).getId()).setStatus("5"));
                    }
                    com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.fts.ui.FTSMainUI");
                    return;
                }
            }
        }
        return;
    }
}
