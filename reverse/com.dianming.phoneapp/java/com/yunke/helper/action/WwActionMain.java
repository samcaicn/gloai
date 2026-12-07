package com.yunke.helper.action;
public class WwActionMain implements com.yunke.helper.action.Action {

    public WwActionMain()
    {
        return;
    }

    private void b(String p4)
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_MAIN_BUTTOM);
        if (v0_1 != null) {
            int v1 = 0;
            while (v1 < v0_1.getChildCount()) {
                android.view.accessibility.AccessibilityNodeInfo v2_1 = com.yunke.helper.accessibility.n.S(v0_1.getChild(v1), p4);
                if (v2_1 != null) {
                    com.yunke.helper.accessibility.n.N0(v2_1);
                }
                v1++;
            }
        }
        return;
    }

    private boolean c()
    {
        int v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_MAIN_BUTTOM);
        if (v0_2 != 0) {
            int v2 = 0;
            while (v2 < v0_2.getChildCount()) {
                android.view.accessibility.AccessibilityNodeInfo v3_1 = com.yunke.helper.accessibility.n.S(v0_2.getChild(v2), "我");
                if (v3_1 == null) {
                    v2++;
                } else {
                    com.yunke.helper.accessibility.n.N0(v3_1);
                    return 1;
                }
            }
        }
        return 0;
    }

    public void a(android.view.accessibility.AccessibilityEvent p2)
    {
        if (com.yunke.helper.util.i.c(com.yunke.helper.a0.n().p().a())) {
            com.yunke.helper.w0.g();
            if (com.yunke.helper.task.TaskId.assertTaskId(132)) {
                if (!this.c()) {
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WeworkUI.ID_HOME_LEFT_BUTTON);
                    com.yunke.helper.w0.j();
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WeworkUI.ID_CUSTOMER_INFO_NOTE);
                    com.yunke.helper.w0.j();
                    String v2_8 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_MY_COMPANY));
                    if (!android.text.TextUtils.isEmpty(v2_8)) {
                        com.yunke.helper.task.data.b1.m(v2_8);
                    }
                    String v2_12 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_CUSTOMER_INFO_NOTE));
                    if (!android.text.TextUtils.isEmpty(v2_12)) {
                        com.yunke.helper.task.data.b1.n(v2_12);
                    }
                    com.yunke.helper.accessibility.n.L0();
                    com.yunke.helper.w0.i();
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WeworkUI.ID_HOME_LEFT_BUTTON);
                } else {
                    com.yunke.helper.w0.i();
                    String v2_17 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_MY_COMPANY));
                    if (!android.text.TextUtils.isEmpty(v2_17)) {
                        com.yunke.helper.task.data.b1.m(v2_17);
                    }
                    String v2_20 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_CUSTOMER_INFO_NOTE));
                    if (!android.text.TextUtils.isEmpty(v2_20)) {
                        com.yunke.helper.task.data.b1.n(v2_20);
                    }
                }
                com.yunke.helper.a0.n().p().c0(0);
            }
            com.yunke.helper.w0.j();
            this.b("通讯录");
            com.yunke.helper.w0.i();
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WeworkUI.ID_ADDRESS_SEARCH);
            com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.wework.contact.controller.DepartmentSearchActivity");
            return;
        } else {
            return;
        }
    }
}
