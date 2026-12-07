package com.yunke.helper.condition;
public class ConditionNearbyFriends implements com.yunke.helper.condition.Condition {

    public ConditionNearbyFriends()
    {
        return;
    }

    public boolean c()
    {
        int v0_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME);
        android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NEAR_FRIENDS_LIST);
        String v2 = com.yunke.helper.accessibility.n.g0(v0_4);
        if ((v0_4 != 0) && (!android.text.TextUtils.isEmpty(v2))) {
            if (v2.length() > 4) {
                v2 = v2.substring(0, 4);
            }
            if ((android.text.TextUtils.equals("附近的人", v2)) && (v1_1 != null)) {
                return 1;
            }
        }
        return 0;
    }
}
