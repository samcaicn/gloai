package com.yunke.helper.action;
public class WwActionSelectAddWxContactOpt implements com.yunke.helper.action.Action {

    public WwActionSelectAddWxContactOpt()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        if (!com.yunke.helper.task.TaskId.assertTaskId(126)) {
            if (!com.yunke.helper.task.data.a.y()) {
                if (com.yunke.helper.accessibility.n.L0()) {
                    com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.wework.friends.controller.WechatFriendAddSearchActivity");
                }
            } else {
                android.view.accessibility.AccessibilityNodeInfo v4_2 = com.yunke.helper.accessibility.n.T("对方同时使用微信和企业微信");
                if (v4_2 != null) {
                    String v0_2 = new android.graphics.Rect();
                    v4_2.getBoundsInScreen(v0_2);
                    com.yunke.helper.accessibility.n.S0(((float) (v0_2.left + com.yunke.common.utils.e0.a(com.yunke.helper.a0.n().p().a(), 50))), ((float) (v0_2.bottom + com.yunke.common.utils.e0.a(com.yunke.helper.a0.n().p().a(), 50))));
                    return;
                }
            }
        } else {
            if (!com.yunke.helper.task.data.g.p()) {
                if ((com.yunke.helper.accessibility.n.T("对方同时使用微信和企业微信") != null) && (com.yunke.helper.util.i.a(com.yunke.helper.a0.n().p().a()))) {
                    android.view.accessibility.AccessibilityNodeInfo v4_15 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_WEWORK_FRIEND_CARD);
                    if (v4_15 != null) {
                        com.yunke.helper.accessibility.n.N0(v4_15);
                        return;
                    }
                }
            } else {
                com.yunke.helper.accessibility.n.L0();
                return;
            }
        }
        return;
    }
}
