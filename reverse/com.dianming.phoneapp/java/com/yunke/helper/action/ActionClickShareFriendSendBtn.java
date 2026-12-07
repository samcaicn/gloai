package com.yunke.helper.action;
public class ActionClickShareFriendSendBtn implements com.yunke.helper.action.Action {

    public ActionClickShareFriendSendBtn()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p2)
    {
        android.view.accessibility.AccessibilityNodeInfo v2_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
        if ((v2_1 != null) && (com.yunke.helper.task.data.y0.L())) {
            com.yunke.helper.accessibility.n.N0(v2_1);
        }
        com.yunke.helper.task.TaskId.stop();
        return;
    }
}
