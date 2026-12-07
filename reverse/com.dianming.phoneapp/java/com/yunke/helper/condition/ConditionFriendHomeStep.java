package com.yunke.helper.condition;
public class ConditionFriendHomeStep implements com.yunke.helper.condition.Condition {

    public ConditionFriendHomeStep()
    {
        return;
    }

    public boolean c()
    {
        int v0_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME);
        android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_STEP_FRIEND_HOME_LIST);
        String v2 = com.yunke.helper.accessibility.n.g0(v0_6);
        if ((v0_6 == 0) || ((android.text.TextUtils.isEmpty(v2)) || ((!v2.contains("的主页")) || (v1_1 == null)))) {
            return 0;
        } else {
            return 1;
        }
    }
}
