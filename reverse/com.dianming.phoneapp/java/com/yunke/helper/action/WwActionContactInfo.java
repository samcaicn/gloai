package com.yunke.helper.action;
 class WwActionContactInfo implements com.yunke.helper.action.Action {

    WwActionContactInfo()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        if (com.yunke.helper.util.i.c(com.yunke.helper.a0.n().p().a())) {
            com.yunke.helper.action.WechatCurrentActivity v4_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_LABEL_TOP_NAME);
            String v0_0 = com.yunke.helper.accessibility.n.g0(v4_1);
            if (!com.yunke.helper.util.i.d(com.yunke.helper.a0.n().p().a())) {
                if ((android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b1.e())) && (!android.text.TextUtils.isEmpty(v0_0))) {
                    com.yunke.helper.task.data.b1.q(v0_0);
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WeworkUI.ID_HOME_TOP_SEARCH);
                    com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.wework.msg.controller.GroupSettingActivity");
                    return;
                }
            } else {
                if (!android.text.TextUtils.isEmpty(v0_0)) {
                    com.yunke.helper.task.data.b1.q(v0_0);
                    com.yunke.helper.action.WechatCurrentActivity v4_9 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.w(v4_1, "android.widget.TextView"));
                    if ((!android.text.TextUtils.isEmpty(v4_9)) && (v4_9.contains("＠"))) {
                        v4_9.replace("＠", "");
                        com.yunke.helper.task.data.b1.p(v4_9.replace("＠", ""));
                    }
                }
            }
            if ((android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b1.b())) || (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b1.a()))) {
                com.yunke.helper.a0.n().p().c0("当前登录企业微信信息未获取到，前往获取...");
                com.yunke.helper.task.data.b1.l();
                com.yunke.helper.accessibility.n.L0();
                return;
            } else {
                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WeworkUI.ID_HOME_TOP_SEARCH);
                com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.wework.msg.controller.GroupSettingActivity");
                return;
            }
        } else {
            return;
        }
    }
}
