package com.yunke.helper.action;
public class ActionContactAddress implements com.yunke.helper.action.Action {

    public ActionContactAddress()
    {
        return;
    }

    private void b()
    {
        int v0_0 = com.yunke.helper.task.data.y0.n();
        if (android.text.TextUtils.isEmpty(v0_0)) {
            com.yunke.helper.task.data.y0.q0(1);
            this.c();
            return;
        } else {
            android.view.accessibility.AccessibilityNodeInfo v1_0 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_LABLE);
            int v2 = 0;
            while ((v1_0 != null) && (v2 < v1_0.getChildCount())) {
                android.view.accessibility.AccessibilityNodeInfo v3_1 = v1_0.getChild(v2);
                if (!v0_0.equals(com.yunke.helper.accessibility.n.g0(v3_1))) {
                    v2++;
                } else {
                    com.yunke.helper.accessibility.n.N0(v3_1);
                    return;
                }
            }
            this.b();
            return;
        }
    }

    private void c()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
        if ((v0_1 == null) || (!v0_1.isEnabled())) {
            com.yunke.helper.accessibility.n.L0();
            return;
        } else {
            com.yunke.helper.accessibility.n.N0(v0_1);
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        com.yunke.helper.w0.i();
        if (!com.yunke.helper.task.data.y0.M()) {
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_RECIPIENT_TEXT_BOX);
            com.yunke.helper.w0.i();
            int v3_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_LABLE);
            if (v3_1 == 0) {
                com.yunke.helper.w0.h(1500);
                v3_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_LABLE);
            }
            if ((v3_1 == 0) || (v3_1.getChildCount() > 0)) {
                this.b();
                return;
            } else {
                com.yunke.helper.w0.i();
                com.yunke.helper.task.data.y0.q0(1);
                com.yunke.helper.accessibility.n.L0();
                return;
            }
        } else {
            this.b();
            return;
        }
    }
}
