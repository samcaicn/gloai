package com.yunke.helper.action;
public class WwActionClickContactItemSendMsg implements com.yunke.helper.action.Action {

    public WwActionClickContactItemSendMsg()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        com.yunke.util.h v4_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_MAIN_BUTTOM);
        if (v4_3 != null) {
            int v0_1 = 0;
            while (v0_1 < v4_3.getChildCount()) {
                android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.S(v4_3.getChild(v0_1), "通讯录");
                if (v1_1 != null) {
                    com.yunke.helper.accessibility.n.N0(v1_1);
                }
                v0_1++;
            }
        }
        com.yunke.helper.w0.g();
        com.yunke.util.h v4_1 = com.yunke.helper.accessibility.n.I("android.widget.ListView");
        if ((!com.yunke.helper.task.data.d1.r()) && (v4_1 != null)) {
            com.yunke.helper.task.data.d1.E(v4_1);
            com.yunke.helper.task.data.d1.F();
        }
        if (!com.yunke.helper.task.data.d1.s()) {
            com.yunke.helper.task.data.d1.c(new com.yunke.util.h());
        }
        return;
    }
}
