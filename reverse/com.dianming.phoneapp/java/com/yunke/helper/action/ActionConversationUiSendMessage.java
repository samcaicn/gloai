package com.yunke.helper.action;
public class ActionConversationUiSendMessage implements com.yunke.helper.action.Action {

    public ActionConversationUiSendMessage()
    {
        return;
    }

    private boolean b()
    {
        if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
            com.yunke.util.j.c("wxz", "-----clickMyAlbum--");
            int v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_LINEAR_LAYOUT);
            com.yunke.helper.accessibility.n.S(v0_1, "音乐");
            if ((com.yunke.helper.util.g.b(com.yunke.helper.a0.n().p().a())) && (com.yunke.helper.task.TaskId.get().mCurrentId > 0)) {
                com.yunke.helper.accessibility.n.B0(v0_1);
                com.yunke.helper.accessibility.n.B0(v0_1);
                com.yunke.helper.w0.h(1500);
                v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_LINEAR_LAYOUT);
            }
            int v2_8 = 0;
            while ((v0_1 != 0) && (v2_8 < v0_1.getChildCount())) {
                android.view.accessibility.AccessibilityNodeInfo v3_2 = com.yunke.helper.accessibility.n.S(v0_1.getChild(v2_8), "相册");
                if ((v3_2 == null) || (com.yunke.helper.task.TaskId.get().mCurrentId <= 0)) {
                    v2_8++;
                } else {
                    if (com.yunke.helper.o0.f(com.yunke.repository.entity.FunctionalFrequencyType.BATCH_MSG.name())) {
                        com.yunke.helper.w0.h(300);
                        com.yunke.helper.accessibility.n.W0(v3_2.getParent(), 50);
                    }
                    return 1;
                }
            }
        }
        return 0;
    }

    private boolean c()
    {
        if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
            com.yunke.util.j.c("wxz", "-----clickMyFile--");
            int v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_LINEAR_LAYOUT);
            if ((com.yunke.helper.util.g.b(com.yunke.helper.a0.n().p().a())) && (com.yunke.helper.task.TaskId.get().mCurrentId > 0)) {
                com.yunke.helper.accessibility.n.A0(v0_1);
                com.yunke.helper.accessibility.n.A0(v0_1);
                com.yunke.helper.w0.h(1500);
                v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_LINEAR_LAYOUT);
            }
            com.yunke.helper.accessibility.n.S(v0_1, "音乐");
            int v2_8 = 0;
            while ((v0_1 != 0) && (v2_8 < v0_1.getChildCount())) {
                int v3_2 = com.yunke.helper.accessibility.n.S(v0_1.getChild(v2_8), "文件");
                if ((v3_2 == 0) || (com.yunke.helper.task.TaskId.get().mCurrentId <= 0)) {
                    v2_8++;
                } else {
                    if (com.yunke.helper.o0.f(com.yunke.repository.entity.FunctionalFrequencyType.BATCH_MSG.name())) {
                        int v0_9 = new android.graphics.Rect();
                        v3_2.getBoundsInScreen(v0_9);
                        com.yunke.helper.accessibility.n.S0((((float) v0_9.left) + (((float) v0_9.width()) / 1073741824)), ((float) (v0_9.top - (v0_9.height() * 2))));
                    }
                    return 1;
                }
            }
        }
        return 0;
    }

    private void d()
    {
        if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_FROM_FRIEND) == null) {
            com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.I("android.widget.EditText"), "");
            com.yunke.helper.w0.i();
        }
        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_FROM_FRIEND);
        com.yunke.helper.w0.g();
        String v0_2 = com.yunke.helper.accessibility.n.I("android.widget.EditText");
        if ((v0_2 != null) && (v0_2.isFocused())) {
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_FROM_FRIEND);
            com.yunke.helper.w0.i();
        }
        return;
    }

    private boolean e()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        if (v0_0.A("前后置切换,").P(-1) == null) {
            if (v0_0.z("拍照").P(-1) == null) {
                if (v0_0.z("拍摄").P(-1) == null) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p6)
    {
        com.yunke.helper.a0.n().p().c0("");
        com.yunke.helper.w0.g();
        if ((com.yunke.helper.task.data.d0.c() != 1) && (com.yunke.helper.task.data.d0.c() != 4)) {
            com.yunke.helper.task.data.d0.c();
            if (com.yunke.helper.task.data.d0.c() != 2) {
                if (com.yunke.helper.task.data.d0.c() != 3) {
                    if (com.yunke.helper.task.data.d0.c() == 5) {
                        this.d();
                        com.yunke.helper.w0.g();
                        if (!this.c()) {
                            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_FROM_FRIEND);
                            com.yunke.helper.w0.g();
                            this.c();
                        }
                    }
                } else {
                    this.d();
                    com.yunke.helper.w0.g();
                    if (!this.b()) {
                        com.yunke.helper.w0.h(1000);
                        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_FROM_FRIEND);
                        com.yunke.helper.w0.g();
                        this.b();
                        return;
                    }
                }
            } else {
                this.d();
                com.yunke.helper.w0.h(500);
                if (!this.b()) {
                    com.yunke.helper.w0.h(1000);
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_FROM_FRIEND);
                    com.yunke.helper.w0.g();
                    this.b();
                    return;
                }
            }
            return;
        } else {
            String v6_12 = com.yunke.helper.task.data.d0.b();
            if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PRESS_SPEAK) != null) {
                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_SWITCH_KEYBOARD);
            }
            android.view.accessibility.AccessibilityNodeInfo v2_0 = com.yunke.helper.accessibility.n.I("android.widget.EditText");
            if (v2_0 == null) {
                com.yunke.helper.w0.g();
                v2_0 = com.yunke.helper.accessibility.n.I("android.widget.EditText");
                if (v2_0 == null) {
                    com.yunke.helper.w0.g();
                    v2_0 = com.yunke.helper.accessibility.n.I("android.widget.EditText");
                }
            }
            com.yunke.helper.accessibility.n.C1(v2_0, v6_12);
            com.yunke.helper.w0.h(1500);
            if (com.yunke.helper.task.data.d0.c() == 4) {
                com.yunke.helper.util.h.d();
            }
            com.yunke.helper.task.TaskId.stop(48);
            return;
        }
    }
}
