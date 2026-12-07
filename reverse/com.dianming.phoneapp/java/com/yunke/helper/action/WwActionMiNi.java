package com.yunke.helper.action;
public class WwActionMiNi implements com.yunke.helper.action.Action {

    public WwActionMiNi()
    {
        return;
    }

    private void b(com.yunke.util.h p7)
    {
        long v0_1 = com.yunke.helper.accessibility.n.W("com.tencent.wework:id/c28");
        if (v0_1 != 0) {
            v0_1.size();
        }
        long v0_4 = com.yunke.helper.accessibility.n.I("android.widget.ListView");
        if (v0_4 != 0) {
            p7.b = "";
            int v2 = 0;
            while (v2 < v0_4.getChildCount()) {
                android.view.accessibility.AccessibilityNodeInfo v3_1 = v0_4.getChild(v2);
                if (v3_1 != null) {
                    boolean v4_1 = com.yunke.helper.accessibility.n.N(v3_1, com.yunke.helper.util.WeworkUI.ID_SEARCH_COMPANY_VIEW_GROUP);
                    p7.b = com.yunke.util.h.b(v3_1);
                    if ((v4_1) && (v4_1.getChildCount() > 0)) {
                        boolean v4_2 = v4_1.getChild(0);
                        if ((v4_2) && (!android.text.TextUtils.isEmpty(com.yunke.helper.accessibility.n.g0(v4_2)))) {
                            com.yunke.helper.accessibility.n.N0(v3_1);
                        }
                    }
                }
                v2++;
            }
            if ((com.yunke.helper.task.TaskId.get().mCurrentId > 0) && (p7.c())) {
                com.yunke.helper.accessibility.n.z0(v0_4);
                com.yunke.helper.w0.h(1300);
                this.b(p7);
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p1)
    {
        com.yunke.helper.w0.g();
        com.yunke.helper.accessibility.n.O0("com.tencent.wework:id/kkp");
        com.yunke.helper.w0.i();
        com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.T("从通讯录选择"));
        com.yunke.helper.w0.i();
        com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.T("企业通讯录"));
        com.yunke.helper.w0.i();
        this.b(new com.yunke.util.h());
        return;
    }
}
