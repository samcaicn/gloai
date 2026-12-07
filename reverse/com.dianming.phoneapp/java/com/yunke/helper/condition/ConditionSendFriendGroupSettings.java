package com.yunke.helper.condition;
public class ConditionSendFriendGroupSettings implements com.yunke.helper.condition.Condition {

    public ConditionSendFriendGroupSettings()
    {
        return;
    }

    public boolean c()
    {
        int v0_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME);
        android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
        if ((v0_4 == 0) || ((!"群发助手".equals(com.yunke.helper.accessibility.n.g0(v0_4))) || (v1_1 == null))) {
            return 0;
        } else {
            return 1;
        }
    }
}
