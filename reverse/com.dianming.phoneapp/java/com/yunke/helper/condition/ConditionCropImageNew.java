package com.yunke.helper.condition;
public class ConditionCropImageNew implements com.yunke.helper.condition.Condition {

    public ConditionCropImageNew()
    {
        return;
    }

    public boolean c()
    {
        int v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_GROUP_CROP);
        android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_GROUP_ROTATING);
        android.view.accessibility.AccessibilityNodeInfo v2_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_GROUP_SHRINK);
        android.view.accessibility.AccessibilityNodeInfo v3_0 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_GROUP_BIG);
        android.view.accessibility.AccessibilityNodeInfo vtmp5 = com.yunke.helper.accessibility.n.T("完成");
        if ((v0_1 == 0) || ((v1_1 == null) || ((v2_1 == null) || ((v3_0 == null) || (vtmp5 == null))))) {
            return 0;
        } else {
            return 1;
        }
    }
}
