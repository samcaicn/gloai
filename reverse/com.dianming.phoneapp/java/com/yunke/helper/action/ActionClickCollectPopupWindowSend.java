package com.yunke.helper.action;
public class ActionClickCollectPopupWindowSend implements com.yunke.helper.action.Action {

    public ActionClickCollectPopupWindowSend()
    {
        return;
    }

    private void b(android.view.accessibility.AccessibilityNodeInfo p4)
    {
        boolean v4_1 = com.yunke.helper.accessibility.n.g0(p4);
        if (!android.text.TextUtils.isEmpty(v4_1)) {
            String v0_7 = new StringBuilder();
            v0_7.append("---换群弹窗--");
            v0_7.append(v4_1);
            com.yunke.util.j.c("wxz", v0_7.toString());
            if (!v4_1.contains("群主或管理员已启用“群聊邀请确认”，邀请朋友进群可向群主或群管理员描述原因。")) {
                if (!v4_1.contains("当前群聊人数较多。为减少打扰，对方同意邀请后才会进入群聊，现在邀请？")) {
                    com.yunke.helper.w0.h(500);
                    com.yunke.helper.util.h.i();
                    this.d();
                } else {
                    com.yunke.helper.w0.h(500);
                    com.yunke.helper.util.h.i();
                    this.d();
                }
            } else {
                this.c(com.yunke.helper.task.data.q.i());
                com.yunke.helper.w0.h(500);
                com.yunke.helper.util.h.i();
                this.d();
            }
        }
        com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.chatroom.ui.ChatroomInfoUI");
        return;
    }

    private void c(String p2)
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SHARE_FRIEND_DIALOG_EDITTEXT);
        if (v0_1 == null) {
            v0_1 = com.yunke.helper.accessibility.n.I("android.widget.EditText");
        }
        if (v0_1 != null) {
            com.yunke.helper.accessibility.n.C1(v0_1, p2);
        }
        return;
    }

    private void d()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_4 = com.yunke.helper.accessibility.n.I("android.widget.ProgressBar");
        if ((com.yunke.helper.accessibility.n.T("正在发送邀请") == null) && (v0_4 == null)) {
            android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NOT_ADDED_POP);
            if (v0_1 == null) {
                com.yunke.helper.w0.h(500);
                v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NOT_ADDED_POP);
            }
            this.b(v0_1);
            return;
        } else {
            com.yunke.helper.w0.i();
            this.d();
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p6)
    {
        if (!com.yunke.helper.task.TaskId.assertTaskId(146)) {
            if ((!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.LauncherUI")) || ((!com.yunke.helper.task.TaskId.assertTaskId(67)) && (!com.yunke.helper.task.TaskId.assertTaskId(66)))) {
                if ((!com.yunke.helper.task.TaskId.assertTaskId(85)) && (!com.yunke.helper.task.TaskId.assertTaskId(84))) {
                    if (((com.yunke.helper.task.TaskId.assertTaskId(8)) || ((com.yunke.helper.task.TaskId.assertTaskId(63)) || ((com.yunke.helper.task.TaskId.assertTaskId(10)) || ((com.yunke.helper.task.TaskId.assertTaskId(66)) || (com.yunke.helper.task.TaskId.assertTaskId(67)))))) && ((!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.h0.z())) && (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.h0.Z())))) {
                        if (!com.yunke.helper.task.TaskId.assertTaskId(67)) {
                            if ((com.yunke.helper.task.data.o0.n()) && ((com.yunke.helper.task.TaskId.assertTaskId(8)) && ((com.yunke.helper.task.TaskId.assertTaskId(10)) && (com.yunke.helper.task.TaskId.assertTaskId(9))))) {
                                this.c(com.yunke.helper.task.data.h0.z());
                            }
                        } else {
                            if (com.yunke.helper.task.data.o0.n()) {
                                this.c(com.yunke.helper.task.data.s.a(com.yunke.helper.task.data.h0.z()));
                            }
                        }
                        com.yunke.helper.w0.g();
                    }
                    if ((com.yunke.helper.task.TaskId.assertTaskId(119)) || (com.yunke.helper.task.TaskId.assertTaskId(122))) {
                        com.yunke.helper.task.data.d.s(0);
                        com.yunke.helper.task.data.d.b();
                        if ((com.yunke.helper.task.TaskId.assertTaskId(122)) && (com.yunke.helper.task.data.d.m())) {
                            com.yunke.helper.util.h.i();
                            com.yunke.helper.task.TaskId.stop();
                            return;
                        }
                    }
                    com.yunke.helper.util.h.i();
                    if ((com.yunke.helper.task.TaskId.assertTaskId(8)) || ((com.yunke.helper.task.TaskId.assertTaskId(63)) || ((com.yunke.helper.task.TaskId.assertTaskId(66)) || (com.yunke.helper.task.TaskId.assertTaskId(67))))) {
                        com.yunke.helper.w0.j();
                        com.yunke.helper.w0.j();
                        com.yunke.helper.w0.j();
                        com.yunke.helper.accessibility.n.L0();
                    }
                    if (com.yunke.helper.task.TaskId.assertTaskId(48)) {
                        com.yunke.helper.task.TaskId.stop();
                    }
                } else {
                    com.yunke.helper.util.h.i();
                    return;
                }
            }
            return;
        } else {
            boolean v6_8 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NOT_ADDED_POP);
            if (!v6_8) {
                com.yunke.helper.w0.h(500);
                v6_8 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NOT_ADDED_POP);
            }
            if (!v6_8) {
                com.yunke.helper.w0.h(1000);
                v6_8 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NOT_ADDED_POP);
            }
            this.b(v6_8);
            return;
        }
    }
}
