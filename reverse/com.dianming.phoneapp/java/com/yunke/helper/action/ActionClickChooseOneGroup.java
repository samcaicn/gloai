package com.yunke.helper.action;
public class ActionClickChooseOneGroup implements com.yunke.helper.action.Action {

    public ActionClickChooseOneGroup()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        com.yunke.util.j.a("测试日志页面", "ActionClickChooseOneGroup");
        if (!com.yunke.helper.task.data.w.z()) {
            if (com.yunke.helper.accessibility.n.T("发起群聊") != null) {
                if (!com.yunke.helper.util.g.m(com.yunke.helper.a0.n().p().a())) {
                    com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.P(com.yunke.helper.util.WechatUI.ID_CHOOSE_ONE_GROUP, 0));
                } else {
                    String v3_9 = com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_ONE_GROUP), "选择一个群");
                    if (v3_9 == null) {
                        v3_9 = com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_ONE_GROUP), "选择一个已有的群");
                    }
                    if (v3_9 != null) {
                        com.yunke.helper.accessibility.n.N0(v3_9);
                        com.yunke.helper.w0.h(500);
                        com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.ui.contact.GroupCardSelectUI");
                        com.yunke.util.j.c("wxz", "----performClick(byText);");
                        return;
                    }
                }
            }
            return;
        } else {
            com.yunke.helper.accessibility.n.L0();
            return;
        }
    }
}
