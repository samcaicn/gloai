package com.yunke.helper.action;
public class ActionAIContactInfo implements com.yunke.helper.action.Action {

    public ActionAIContactInfo()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p5)
    {
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.ContactInfoUI")) {
            com.yunke.helper.w0.h(1000);
            if (!com.yunke.helper.task.data.n0.y()) {
                String v5_1 = com.yunke.helper.util.h.k();
                if (v5_1 == null) {
                    com.yunke.util.j.d("ActionAIContactInfo---当前没有朋友圈或者异常，直接返回出去");
                    com.yunke.helper.accessibility.n.L0();
                    return;
                } else {
                    String v0_0 = b3.e.a();
                    String v1 = b3.e.h();
                    String v2 = b3.e.e();
                    String v3 = b3.e.d();
                    com.yunke.helper.task.data.n0.D(v0_0);
                    com.yunke.helper.task.data.n0.H(v1);
                    com.yunke.helper.task.data.n0.F(v2);
                    com.yunke.helper.task.data.n0.E(v3);
                    com.yunke.helper.accessibility.n.N0(v5_1);
                    return;
                }
            } else {
                if (com.yunke.helper.task.data.n0.w()) {
                    com.yunke.helper.task.data.n0.B();
                    com.yunke.helper.w0.h(2000);
                }
                com.yunke.helper.accessibility.n.L0();
                return;
            }
        } else {
            return;
        }
    }
}
