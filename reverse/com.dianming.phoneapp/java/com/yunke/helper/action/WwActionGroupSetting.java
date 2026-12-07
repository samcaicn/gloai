package com.yunke.helper.action;
public class WwActionGroupSetting implements com.yunke.helper.action.Action {

    public WwActionGroupSetting()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        if (com.yunke.helper.util.i.c(com.yunke.helper.a0.n().p().a())) {
            com.yunke.helper.w0.g();
            if (!com.yunke.helper.util.i.m(com.yunke.helper.a0.n().p().a())) {
                android.view.accessibility.AccessibilityNodeInfo v4_6 = com.yunke.helper.accessibility.n.I("android.widget.GridView");
                if ((v4_6 != null) && (v4_6.getChildCount() > 0)) {
                    com.yunke.helper.accessibility.n.N0(v4_6.getChild(0));
                }
            } else {
                com.yunke.helper.w0.i();
                android.view.accessibility.AccessibilityNodeInfo v4_10 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_FRIEND_SETTING_COMPANY_400);
                android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.g0(v4_10);
                if ((v4_10 != null) && ((!android.text.TextUtils.isEmpty(v1_1)) && (v1_1.contains("＠")))) {
                    v1_1.replace("＠", "");
                    com.yunke.helper.task.data.b1.p(v1_1.replace("＠", ""));
                }
                if ((!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b1.b())) || (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b1.a()))) {
                    android.view.accessibility.AccessibilityNodeInfo v4_20 = com.yunke.helper.accessibility.n.I("android.widget.ScrollView");
                    if ((v4_20 != null) && (v4_20.getChild(0) != null)) {
                        com.yunke.helper.accessibility.n.N0(v4_20.getChild(0).getChild(0));
                        return;
                    }
                } else {
                    com.yunke.helper.w0.g();
                    com.yunke.helper.accessibility.n.L0();
                    return;
                }
            }
            return;
        } else {
            return;
        }
    }
}
