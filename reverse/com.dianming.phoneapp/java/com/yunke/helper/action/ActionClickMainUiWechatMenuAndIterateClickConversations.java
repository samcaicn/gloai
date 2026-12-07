package com.yunke.helper.action;
public class ActionClickMainUiWechatMenuAndIterateClickConversations implements com.yunke.helper.action.Action {

    public ActionClickMainUiWechatMenuAndIterateClickConversations()
    {
        return;
    }

    private void b()
    {
        com.yunke.helper.w0.j();
        com.yunke.helper.w0.j();
        android.content.Context v0_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONVERSATION_TOP_ACCEPT_FREND_AVATER);
        if (v0_4 == null) {
            if (!com.yunke.helper.task.data.h0.n()) {
                com.yunke.helper.accessibility.n.L0();
                com.yunke.helper.w0.i();
                com.yunke.helper.HandleAccessibilityEventService.a(com.yunke.helper.a0.n().p().a(), com.yunke.helper.task.data.ObtainWindowStateChangeEvent.obtainEvent("com.tencent.mm.ui.LauncherUI"));
            }
        } else {
            if ((android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b.G())) && (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b.E()))) {
                com.yunke.helper.task.data.b.N(1);
            } else {
                com.yunke.helper.task.data.b.N(0);
            }
            if (com.yunke.helper.o0.i(com.yunke.common.utils.b0.d())) {
                com.yunke.helper.accessibility.n.N0(v0_4);
                com.yunke.helper.task.data.n.e();
                return;
            }
        }
        return;
    }

    private void c(com.yunke.util.h p7)
    {
        long v0_0 = com.yunke.helper.util.h.q();
        if (v0_0 != 0) {
            p7.b = "";
            int v2 = 0;
            while (v2 < v0_0.getChildCount()) {
                android.view.accessibility.AccessibilityNodeInfo v3_1 = com.yunke.helper.accessibility.n.N(v0_0.getChild(v2), com.yunke.helper.util.WechatUI.ID_CONVERSATION_TITLE);
                if (v3_1 != null) {
                    String v4_1 = com.yunke.helper.accessibility.n.g0(v3_1);
                    p7.b = v4_1;
                    if (!com.yunke.helper.task.data.h0.m(v4_1)) {
                        com.yunke.helper.task.data.h0.b(v4_1);
                        com.yunke.helper.accessibility.n.N0(v3_1);
                        com.yunke.helper.task.data.h0.p0(0);
                        this.b();
                        return;
                    }
                }
                v2++;
            }
            if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p7.c())) {
                com.yunke.helper.task.TaskId.stop(30);
            } else {
                com.yunke.helper.accessibility.n.z0(v0_0);
                com.yunke.helper.w0.h(1300);
                this.c(p7);
                return;
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p5)
    {
        com.yunke.helper.w0.h(200);
        int v1 = 0;
        if ((com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.LauncherUI")) && (android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.d()))) {
            android.view.accessibility.AccessibilityNodeInfo v0_2 = com.yunke.helper.util.h.r();
            if (!android.text.TextUtils.isEmpty(v0_2)) {
                com.yunke.common.utils.b0.s("key_current_login_wxid", v0_2);
                com.yunke.helper.w0.h(500);
                com.yunke.helper.accessibility.n.E1(0);
                com.yunke.helper.w0.h(500);
            } else {
                com.yunke.helper.task.TaskId.stop("当前微信号获取失败");
                return;
            }
        }
        if (!com.yunke.helper.task.TaskId.assertTaskId(30)) {
            android.view.accessibility.AccessibilityEvent v5_1 = com.yunke.helper.util.h.q();
            while ((v5_1 != null) && (v1 < v5_1.getChildCount())) {
                android.view.accessibility.AccessibilityNodeInfo v0_7 = com.yunke.helper.accessibility.n.N(v5_1.getChild(v1), "com.tencent.mm:id/fhs");
                if ((v0_7 == null) || (!com.yunke.helper.accessibility.n.g0(v0_7).contains("邀请你加入群聊"))) {
                    v1++;
                } else {
                    com.yunke.helper.accessibility.n.N0(v0_7);
                    return;
                }
            }
            com.yunke.helper.task.TaskId.stop();
            return;
        } else {
            if (!com.yunke.helper.task.data.b.T()) {
                if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE) != null) {
                    com.yunke.helper.accessibility.n.L0();
                    com.yunke.helper.w0.g();
                    com.yunke.helper.HandleAccessibilityEventService.a(com.yunke.helper.a0.n().p().a(), com.yunke.helper.task.data.ObtainWindowStateChangeEvent.obtainEvent("com.tencent.mm.ui.LauncherUI"));
                } else {
                    com.yunke.helper.accessibility.n.E1(0);
                    this.c(new com.yunke.util.h());
                    return;
                }
            }
            return;
        }
    }
}
