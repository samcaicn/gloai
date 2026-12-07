package com.yunke.helper.action;
public class ActionInputMassText implements com.yunke.helper.action.Action {

    public ActionInputMassText()
    {
        return;
    }

    private boolean b()
    {
        int v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_LINEAR_LAYOUT);
        int v2 = 0;
        while ((v0_3 != 0) && (v2 < v0_3.getChildCount())) {
            android.view.accessibility.AccessibilityNodeInfo v3_1 = com.yunke.helper.accessibility.n.S(v0_3.getChild(v2), "相册");
            if (v3_1 == null) {
                v2++;
            } else {
                if (com.yunke.helper.o0.f("")) {
                    com.yunke.helper.accessibility.n.V0(v3_1.getParent());
                }
                return 1;
            }
        }
        return 0;
    }

    private void c()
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

    private android.view.accessibility.AccessibilityNodeInfo d()
    {
        com.yunke.util.j.c("wxz", "ActionInputMassText  getEditTextView");
        android.view.accessibility.AccessibilityNodeInfo v2_2 = com.yunke.helper.accessibility.n.I("android.widget.EditText");
        if (v2_2 != null) {
            return v2_2;
        } else {
            com.yunke.util.j.c("wxz", "ActionInputMassText  找不到输入框--1111");
            android.view.accessibility.AccessibilityNodeInfo v2_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SWITCH_KEYBOARD);
            if ((v2_1 != null) && ("切换到键盘".equals(com.yunke.helper.accessibility.n.f0(v2_1)))) {
                com.yunke.util.j.c("wxz", "ActionInputMassText  切换到键盘");
                com.yunke.helper.accessibility.n.N0(v2_1);
                com.yunke.helper.w0.h(2000);
            }
            return com.yunke.helper.accessibility.n.I("android.widget.EditText");
        }
    }

    private void e(android.view.accessibility.AccessibilityNodeInfo p6, String p7)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("ActionInputMassText  String message: ");
        v0_1.append(p7);
        com.yunke.util.j.c("wxz", v0_1.toString());
        com.yunke.helper.w0.h(1000);
        com.yunke.helper.a0.n().p().o("fl_window_task_cancel");
        com.yunke.helper.accessibility.n.N0(p6);
        com.yunke.helper.w0.h(1000);
        com.yunke.helper.accessibility.n.C1(p6, "");
        com.yunke.helper.w0.g();
        com.yunke.helper.accessibility.n.C1(p6, p7);
        com.yunke.helper.w0.h(1500);
        if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_TEXT_SEND_KEYS) == null) {
            com.yunke.util.j.c("wxz", "ActionInputMassText  发送按钮查找失败");
            com.yunke.helper.task.TaskId.stop("关闭回车键发消息后重试");
            return;
        } else {
            com.yunke.util.j.c("wxz", "ActionInputMassText  nodeSend != null");
            com.yunke.helper.util.h.d();
            com.yunke.helper.task.data.x.G(1);
            com.yunke.util.j.c("wxz", "ActionInputMassText  成功输入了数据，点击确定");
            this.g();
            return;
        }
    }

    private void f(android.view.accessibility.AccessibilityNodeInfo p3)
    {
        com.yunke.helper.accessibility.n.C1(p3, "");
        com.yunke.helper.w0.g();
        this.c();
        com.yunke.helper.w0.h(1000);
        if (!this.b()) {
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_FROM_FRIEND);
            com.yunke.helper.w0.j();
            this.b();
        }
        return;
    }

    private void g()
    {
        com.yunke.util.j.d("ActionImagePreviewPerformBack------34444444");
        com.yunke.helper.w0.h(2000);
        android.view.accessibility.AccessibilityNodeInfo v0_9 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_1 = v0_9.q("TextView").r0("分别发送给").P(-1);
        com.yunke.rpa.uni.UiObject v1_2 = v0_9.q("TextView").r0("发送给").P(-1);
        android.view.accessibility.AccessibilityNodeInfo v0_4 = v0_9.q("Button").n0("发送").P(-1);
        if (((v2_1 == null) && (v1_2 == null)) || (v0_4 == null)) {
            if ((com.yunke.helper.accessibility.n.I("android.widget.ProgressBar") == null) && ((com.yunke.helper.accessibility.n.T("请稍候...") == null) && ((com.yunke.helper.accessibility.n.T("正在发送...") == null) && (com.yunke.helper.accessibility.n.T("正在发送") == null)))) {
                return;
            } else {
                com.yunke.helper.w0.h(3000);
                this.g();
                return;
            }
        } else {
            v0_4.q0();
            this.g();
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p7)
    {
        com.yunke.util.j.d("进入---ActionInputMassText");
        com.yunke.helper.w0.j();
        com.yunke.helper.a0.n().p().k0(Float.valueOf(1045220557));
        if (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.masssend.ui.MassSendHistoryUI")) {
            android.view.accessibility.AccessibilityNodeInfo v0_9 = com.yunke.helper.accessibility.n.I("android.widget.EditText");
            if (v0_9 == null) {
                com.yunke.helper.w0.h(1500);
                v0_9 = com.yunke.helper.accessibility.n.I("android.widget.EditText");
            }
            String v7_7 = com.yunke.helper.task.data.x.e();
            boolean v1_4 = new StringBuilder();
            v1_4.append("ActionInputMassText0000  String message: ");
            v1_4.append(v7_7);
            com.yunke.util.j.c("wxz", v1_4.toString());
            boolean v1_7 = new StringBuilder();
            v1_7.append("MassageSendGroupFriendsMem.ismSendText(): ");
            v1_7.append(com.yunke.helper.task.data.x.x());
            com.yunke.util.j.c("wxz", v1_7.toString());
            boolean v1_10 = new StringBuilder();
            v1_10.append("MassageSendGroupFriendsMem.ismSendPhoto():");
            v1_10.append(com.yunke.helper.task.data.x.w());
            com.yunke.util.j.c("wxz", v1_10.toString());
            boolean v1_13 = new StringBuilder();
            v1_13.append("StartCountSettingMem.getmPhotoCount():");
            v1_13.append(com.yunke.helper.task.data.o0.k());
            com.yunke.util.j.c("wxz", v1_13.toString());
            if (!com.yunke.helper.task.data.o0.n()) {
                com.yunke.util.j.c("wxz", "ActionInputMassText  先发送文字");
                com.yunke.helper.task.data.x.x();
                com.yunke.helper.task.data.x.w();
                if ((android.text.TextUtils.isEmpty(v7_7)) || (com.yunke.helper.task.data.x.x())) {
                    if ((com.yunke.helper.task.data.o0.k() > 0) && (!com.yunke.helper.task.data.x.w())) {
                        com.yunke.util.j.c("wxz", "ActionInputMassText  还没发送图片--222");
                        this.f(v0_9);
                        com.yunke.util.j.c("wxz", "ActionInputMassText  发送图片完成-222");
                    }
                    if ((com.yunke.helper.task.data.x.x()) && (com.yunke.helper.task.data.o0.k() < 0)) {
                        com.yunke.util.j.d("----当前发送异常");
                        com.yunke.helper.task.TaskId.stop("发送异常，请重试或联系管理员！");
                    }
                } else {
                    com.yunke.util.j.c("wxz", "ActionInputMassText  还没发送文字-222");
                    com.yunke.helper.w0.i();
                    android.view.accessibility.AccessibilityNodeInfo v0_1 = this.d();
                    if (v0_1 == null) {
                        com.yunke.util.j.c("wxz", "ActionInputMassText  找不到输入框--222");
                        com.yunke.helper.task.TaskId.stop("界面异常，请重试");
                        return;
                    } else {
                        this.e(v0_1, v7_7);
                        return;
                    }
                }
            } else {
                com.yunke.util.j.c("wxz", "ActionInputMassText  先发送图片-111");
                if ((com.yunke.helper.task.data.o0.k() <= 0) || (com.yunke.helper.task.data.x.w())) {
                    if ((!android.text.TextUtils.isEmpty(v7_7)) && (!com.yunke.helper.task.data.x.x())) {
                        com.yunke.util.j.c("wxz", "ActionInputMassText  还没发送文字-111");
                        com.yunke.helper.w0.i();
                        android.view.accessibility.AccessibilityNodeInfo v0_5 = this.d();
                        if (v0_5 == null) {
                            com.yunke.util.j.c("wxz", "ActionInputMassText  找不到输入框--222");
                            com.yunke.helper.task.TaskId.stop("界面异常，请重试");
                        } else {
                            this.e(v0_5, v7_7);
                            return;
                        }
                    }
                    if ((com.yunke.helper.task.data.x.w()) && (com.yunke.helper.task.data.x.x())) {
                        com.yunke.util.j.d("----当前发送异常--111111");
                        com.yunke.helper.task.TaskId.stop("发送异常，请重试或联系管理员！");
                        return;
                    }
                } else {
                    this.f(v0_9);
                    com.yunke.util.j.c("wxz", "ActionInputMassText  发送图片完成");
                    return;
                }
            }
            return;
        } else {
            com.yunke.util.j.d("当前群发助手界面，有问题啊");
            com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.masssend.ui.MassSendHistoryUI");
            return;
        }
    }
}
