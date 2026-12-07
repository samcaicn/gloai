package com.yunke.helper.action;
public class ActionEasyShuttleLabelInfo implements com.yunke.helper.action.Action {

    public ActionEasyShuttleLabelInfo()
    {
        return;
    }

    private void b()
    {
        if (!com.yunke.helper.task.data.h.C()) {
            android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ANDROID_LIST_VIEW);
            if (v0_1 == null) {
                v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_DELETE_CHAT_MEMBER);
            }
            b3.f.n(v0_1, "", 0);
            com.yunke.helper.accessibility.n.L0();
            return;
        } else {
            b3.f.d();
            b3.f.c(Boolean.FALSE, "", 0);
            com.yunke.helper.task.data.h.T(1);
            com.yunke.helper.task.data.h.U(1);
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
            com.yunke.helper.w0.i();
            this.c();
            return;
        }
    }

    private void c()
    {
        com.yunke.util.j.d("--loading----");
        com.yunke.helper.w0.h(1000);
        if ((com.yunke.helper.accessibility.n.O("android.widget.ProgressBar") == null) && (com.yunke.helper.accessibility.n.T("标签保存中...") == null)) {
            return;
        } else {
            com.yunke.helper.w0.h(1500);
            this.c();
            return;
        }
    }

    private void d()
    {
        if (com.yunke.helper.task.data.h.D()) {
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
            com.yunke.helper.w0.i();
            this.c();
            return;
        } else {
            com.yunke.helper.task.data.h.E();
            if (com.yunke.helper.task.data.h.E()) {
                String v0_3 = com.yunke.helper.accessibility.n.I("android.widget.EditText");
                if ((v0_3 != null) && ((android.text.TextUtils.isEmpty(com.yunke.helper.accessibility.n.g0(v0_3))) || (!android.text.TextUtils.equals(com.yunke.helper.task.data.h.r(), com.yunke.helper.accessibility.n.g0(v0_3))))) {
                    com.yunke.helper.accessibility.n.C1(v0_3, com.yunke.helper.task.data.h.r());
                    com.yunke.helper.w0.i();
                }
                com.yunke.helper.task.data.h.V(0);
                com.yunke.helper.task.data.h.W(1);
                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                com.yunke.helper.w0.i();
                this.c();
                return;
            } else {
                com.yunke.helper.a0.n().p().o("fl_window_task_cancel");
                com.yunke.helper.a0.n().p().p0(1);
                com.yunke.helper.w0.h(2000);
                com.yunke.helper.task.data.h.T(0);
                com.yunke.helper.task.data.h.V(1);
                b3.f.o("添加成员", 0);
                com.yunke.helper.a0.n().p().p0(0);
                return;
            }
        }
    }

    private void e()
    {
        b3.f.d();
        b3.f.c(Boolean.FALSE, "", 0);
        com.yunke.helper.task.data.h.T(1);
        com.yunke.helper.task.data.h.U(1);
        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
        com.yunke.helper.w0.i();
        this.c();
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p2)
    {
        com.yunke.helper.w0.i();
        com.yunke.util.j.c("wxz", "到了标签详细界面");
        if (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.contact.SelectContactUI")) {
            b3.f.t();
            if (!"0".equals(com.yunke.helper.task.data.h.n())) {
                if (!"1".equals(com.yunke.helper.task.data.h.n())) {
                    if (!"2".equals(com.yunke.helper.task.data.h.n())) {
                        if ("3".equals(com.yunke.helper.task.data.h.n())) {
                            com.yunke.helper.a0.n().p().p0(0);
                            String v2_12 = new StringBuilder();
                            v2_12.append(com.yunke.helper.task.data.h.r());
                            v2_12.append(com.yunke.helper.task.data.h.u());
                            v2_12.append(com.yunke.helper.task.data.h.g());
                            b3.f.s(v2_12.toString());
                        }
                        return;
                    } else {
                        this.e();
                        return;
                    }
                } else {
                    this.b();
                    return;
                }
            } else {
                this.d();
                return;
            }
        } else {
            com.yunke.util.j.d("----错了界面---UI_LABLE_CHOOSE_FRIEND");
            com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.ui.contact.SelectContactUI");
            return;
        }
    }
}
