package com.yunke.helper.condition;
public class ConditionSettingsPlugins implements com.yunke.helper.condition.Condition {

    public ConditionSettingsPlugins()
    {
        return;
    }

    public boolean c()
    {
        int v0_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME);
        android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_GROUP_OVER_RETURN);
        if ((v0_4 == 0) || ((!"群发".equals(com.yunke.helper.accessibility.n.g0(v0_4))) || (v1_1 == null))) {
            return 0;
        } else {
            return 1;
        }
    }
}
