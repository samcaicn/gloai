package com.yunke.helper.condition;
public class ConditionVideoPublic implements com.yunke.helper.condition.Condition {

    public ConditionVideoPublic()
    {
        return;
    }

    public boolean c()
    {
        int v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_VIDEO_PUBLIC_SHARE);
        android.view.accessibility.AccessibilityNodeInfo vtmp2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_VIDEO_PUBLIC_SHARE_VIEW_GROUP);
        if ((v0_2 == 0) || (vtmp2 == null)) {
            return 0;
        } else {
            return 1;
        }
    }
}
