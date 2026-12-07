package com.yunke.helper.condition;
public class ConditionWeworkInternalWeworkFriend implements com.yunke.helper.condition.Condition {

    public ConditionWeworkInternalWeworkFriend()
    {
        return;
    }

    public boolean c()
    {
        com.yunke.helper.action.WechatCurrentActivity.j();
        if (com.yunke.helper.action.WechatCurrentActivity.j().i) {
            if (com.yunke.helper.util.i.c(com.yunke.helper.a0.n().p().a())) {
                int v0_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_MY_COMPANY);
                android.view.accessibility.AccessibilityNodeInfo v2_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_CUSTOMER_INFO_NOTE);
                android.view.accessibility.AccessibilityNodeInfo v3_1 = com.yunke.helper.accessibility.n.T("发消息");
                android.view.accessibility.AccessibilityNodeInfo vtmp10 = com.yunke.helper.accessibility.n.T("查看日程");
                if ((v0_5 != 0) || ((v2_1 == null) || ((v3_1 == null) || (vtmp10 == null)))) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }
}
