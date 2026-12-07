package com.yunke.helper.condition;
public class ConditionLabelFriend implements com.yunke.helper.condition.Condition {

    public ConditionLabelFriend()
    {
        return;
    }

    public boolean c()
    {
        int v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND);
        android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
        android.view.accessibility.AccessibilityNodeInfo v2_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_CHOOSE_BOX);
        android.view.accessibility.AccessibilityNodeInfo v3_0 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME);
        String v4 = com.yunke.helper.accessibility.n.g0(v3_0);
        if ((v0_2 == 0) || ((v1_1 == null) || ((v2_1 == null) || ((v3_0 == null) || ((android.text.TextUtils.equals("选择联系人", v4)) || (android.text.TextUtils.equals("选择收信人", v4))))))) {
            return 0;
        } else {
            return 1;
        }
    }
}
