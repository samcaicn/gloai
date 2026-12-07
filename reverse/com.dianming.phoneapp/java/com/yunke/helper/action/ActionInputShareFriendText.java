package com.yunke.helper.action;
public class ActionInputShareFriendText implements com.yunke.helper.action.Action {

    public ActionInputShareFriendText()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p2)
    {
        if (!com.yunke.helper.task.TaskId.assertTaskId(36)) {
            com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SHARE_FRIEND_DIALOG_EDITTEXT), com.yunke.helper.task.data.y0.o());
            return;
        } else {
            android.view.accessibility.AccessibilityNodeInfo v2_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
            if ((v2_2 != null) && (com.yunke.helper.task.data.y0.L())) {
                com.yunke.helper.accessibility.n.N0(v2_2);
            }
            com.yunke.helper.task.TaskId.stop();
            return;
        }
    }
}
