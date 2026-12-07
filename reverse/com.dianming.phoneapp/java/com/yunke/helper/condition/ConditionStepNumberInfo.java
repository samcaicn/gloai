package com.yunke.helper.condition;
public class ConditionStepNumberInfo implements com.yunke.helper.condition.Condition {

    public ConditionStepNumberInfo()
    {
        return;
    }

    public boolean c()
    {
        int v0_3 = com.yunke.helper.accessibility.n.T("微信运动");
        android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.T("功能介绍");
        android.view.accessibility.AccessibilityNodeInfo vtmp3 = com.yunke.helper.accessibility.n.T("在这里可以看到朋友的运动情况");
        if ((v0_3 == 0) || ((v1_1 == null) || (vtmp3 == null))) {
            return 0;
        } else {
            return 1;
        }
    }
}
