package com.yunke.helper.condition;
public class ConditionChatting implements com.yunke.helper.condition.Condition {

    public ConditionChatting()
    {
        return;
    }

    public boolean c()
    {
        int v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE);
        android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_LINEAR_LAYOUT);
        android.view.accessibility.AccessibilityNodeInfo v2_1 = com.yunke.helper.accessibility.n.T("无法在已退出的群聊中发送消息");
        android.view.accessibility.AccessibilityNodeInfo v3_0 = com.yunke.helper.accessibility.n.T("步数排行榜");
        android.view.accessibility.AccessibilityNodeInfo vtmp5 = com.yunke.helper.accessibility.n.T("无法在已停用的群聊中发送消息");
        if ((v0_1 == 0) || ((v1_1 == null) && ((v2_1 == null) && ((v3_0 == null) && (vtmp5 == null))))) {
            return 0;
        } else {
            return 1;
        }
    }
}
