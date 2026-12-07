package com.yunke.helper.action;
public class ActionAnnouncementUi implements com.yunke.helper.action.Action {

    public ActionAnnouncementUi()
    {
        return;
    }

    private void b()
    {
        long v0_1 = com.yunke.helper.accessibility.n.I("android.widget.ProgressBar");
        android.view.accessibility.AccessibilityNodeInfo vtmp2 = com.yunke.helper.accessibility.n.T("正在发布");
        if ((v0_1 == 0) && (vtmp2 == null)) {
            return;
        } else {
            com.yunke.helper.w0.h(500);
            this.b();
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        if (com.yunke.helper.accessibility.n.T("只有群主及管理员可以编辑") == null) {
            android.view.accessibility.AccessibilityNodeInfo v4_9 = com.yunke.helper.accessibility.n.T("编辑");
            if (v4_9 != null) {
                com.yunke.helper.accessibility.n.N0(v4_9);
                com.yunke.helper.w0.h(1500);
            }
            android.view.accessibility.AccessibilityNodeInfo v4_2 = com.yunke.helper.accessibility.n.I("android.widget.EditText");
            if (v4_2 != null) {
                com.yunke.helper.accessibility.n.C1(v4_2, com.yunke.helper.task.data.q.i());
                com.yunke.helper.w0.h(3000);
                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                com.yunke.helper.w0.g();
                android.view.accessibility.AccessibilityNodeInfo v4_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
                if (v4_6 == null) {
                    com.yunke.helper.w0.i();
                    v4_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
                }
                com.yunke.helper.task.data.q.z(1);
                com.yunke.helper.task.data.n.e();
                com.yunke.helper.accessibility.n.N0(v4_6);
                this.b();
            }
            return;
        } else {
            com.yunke.helper.task.data.q.z(1);
            com.yunke.helper.w0.g();
            com.yunke.helper.accessibility.n.L0();
            return;
        }
    }
}
