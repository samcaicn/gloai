package com.yunke.helper.condition;
public class ConditionPhoneLogin implements com.yunke.helper.condition.Condition {

    public ConditionPhoneLogin()
    {
        return;
    }

    public boolean c()
    {
        int v0_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PHONE_LOADING);
        android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MORE_LOADING);
        String v2 = com.yunke.helper.accessibility.n.g0(v0_5);
        String v3 = com.yunke.helper.accessibility.n.g0(v1_1);
        if ((v0_5 == 0) || ((!android.text.TextUtils.equals("手机号登录", v2)) || ((v1_1 == null) || (!android.text.TextUtils.equals("用微信号/QQ号/邮箱登录", v3))))) {
            return 0;
        } else {
            return 1;
        }
    }
}
