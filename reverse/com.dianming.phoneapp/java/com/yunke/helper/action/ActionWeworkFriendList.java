package com.yunke.helper.action;
public class ActionWeworkFriendList implements com.yunke.helper.action.Action {

    public ActionWeworkFriendList()
    {
        return;
    }

    private void b(com.yunke.util.h p5)
    {
        int v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADDRESS_BOOK_LIST_VIEW);
        if (v0_1 != 0) {
            p5.b = "";
            boolean v1_8 = com.yunke.helper.task.data.h0.y();
            while (v1_8 < v0_1.getChildCount()) {
                int v2_0 = (v1_8 + 1);
                com.yunke.helper.task.data.h0.z0(v2_0);
                boolean v1_3 = v0_1.getChild(v1_8);
                android.view.accessibility.AccessibilityNodeInfo v3_1 = com.yunke.helper.accessibility.n.N(v1_3, com.yunke.helper.util.WechatUI.ID_FROM_BOOK_FRIENG);
                p5.b = com.yunke.util.h.b(v1_3);
                if (android.text.TextUtils.isEmpty(com.yunke.helper.accessibility.n.g0(v3_1))) {
                    v1_8 = v2_0;
                } else {
                    com.yunke.helper.accessibility.n.N0(v3_1);
                    return;
                }
            }
            if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p5.c())) {
                com.yunke.helper.w0.j();
                com.yunke.helper.accessibility.n.L0();
            } else {
                com.yunke.helper.accessibility.n.z0(v0_1);
                com.yunke.helper.w0.h(1300);
                com.yunke.helper.task.data.h0.z0(0);
                com.yunke.helper.w0.i();
                this.b(p5);
                return;
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p1)
    {
        com.yunke.helper.w0.g();
        this.b(new com.yunke.util.h());
        return;
    }
}
