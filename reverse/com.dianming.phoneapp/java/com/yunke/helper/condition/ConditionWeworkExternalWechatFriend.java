package com.yunke.helper.condition;
public class ConditionWeworkExternalWechatFriend implements com.yunke.helper.condition.Condition {

    public ConditionWeworkExternalWechatFriend()
    {
        return;
    }

    public boolean c()
    {
        if (com.yunke.helper.action.WechatCurrentActivity.j().i) {
            if (com.yunke.helper.util.i.c(com.yunke.helper.a0.n().p().a())) {
                int v0_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_MY_COMPANY);
                android.view.accessibility.AccessibilityNodeInfo v2_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_CUSTOMER_INFO_NOTE);
                android.view.accessibility.AccessibilityNodeInfo v3_1 = com.yunke.helper.accessibility.n.T("发消息");
                if ((v0_4 == 0) || ((!android.text.TextUtils.equals("微信", com.yunke.helper.accessibility.n.g0(v0_4))) || ((v2_1 == null) || (v3_1 == null)))) {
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
