package com.yunke.helper.condition;
public class ConditionAppBrand implements com.yunke.helper.condition.Condition {

    public ConditionAppBrand()
    {
        return;
    }

    public boolean c()
    {
        int v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MINI_MORE);
        android.view.accessibility.AccessibilityNodeInfo vtmp2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MINI_CLOSE);
        if ((v0_2 == 0) || (vtmp2 == null)) {
            return 0;
        } else {
            return 1;
        }
    }
}
