package com.yunke.helper.condition;
public class ConditionWeworkMain implements com.yunke.helper.condition.Condition {

    public ConditionWeworkMain()
    {
        return;
    }

    public boolean c()
    {
        com.yunke.helper.action.WechatCurrentActivity.j();
        if (com.yunke.helper.action.WechatCurrentActivity.j().i) {
            int v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_MAIN_BUTTOM);
            android.view.accessibility.AccessibilityNodeInfo v2_1 = com.yunke.helper.accessibility.n.T("消息");
            android.view.accessibility.AccessibilityNodeInfo v3_1 = com.yunke.helper.accessibility.n.T("通讯录");
            android.view.accessibility.AccessibilityNodeInfo v4_1 = com.yunke.helper.accessibility.n.T("工作台");
            android.view.accessibility.AccessibilityNodeInfo v5_1 = com.yunke.helper.accessibility.n.T("我的企业");
            android.view.accessibility.AccessibilityNodeInfo v6_1 = com.yunke.helper.accessibility.n.T("全新创建企业");
            android.view.accessibility.AccessibilityNodeInfo vtmp9 = com.yunke.helper.accessibility.n.T("加入其他企业");
            if (((v0_1 == 0) || ((v2_1 == null) || ((v3_1 == null) || (v4_1 == null)))) && ((v5_1 == null) || ((v6_1 == null) || (vtmp9 == null)))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }
}
