package com.yunke.helper.action;
public class ActionClickPublicAccountsDatails implements com.yunke.helper.action.Action {

    public ActionClickPublicAccountsDatails()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        if ((!com.yunke.helper.task.TaskId.assertTaskId(55)) && (!com.yunke.helper.task.TaskId.assertTaskId(60))) {
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_PUBLIC_ACCOUNTS_NO_ATTENTION);
            return;
        } else {
            com.yunke.helper.w0.j();
            if (!com.yunke.helper.util.g.b(com.yunke.helper.a0.n().p().a())) {
                android.view.accessibility.AccessibilityNodeInfo v4_8 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE).iterator();
                while (v4_8.hasNext()) {
                    android.view.accessibility.AccessibilityNodeInfo v0_2 = ((android.view.accessibility.AccessibilityNodeInfo) v4_8.next());
                    if (!"搜索".equals(com.yunke.helper.accessibility.n.f0(v0_2))) {
                        com.yunke.helper.accessibility.n.N0(v0_2);
                        break;
                    }
                }
            } else {
                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_PUBLIC_MORE);
                com.yunke.helper.w0.h(2000);
                android.view.accessibility.AccessibilityNodeInfo v4_12 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_DETAILS_RECYCLERVIEW);
                if (v4_12 != null) {
                    android.view.accessibility.AccessibilityNodeInfo v4_13 = com.yunke.helper.accessibility.n.S(v4_12, "推荐给朋友");
                    if (v4_13 != null) {
                        com.yunke.helper.accessibility.n.N0(v4_13);
                        return;
                    }
                }
            }
            return;
        }
    }
}
