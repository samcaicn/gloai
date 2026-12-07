package com.yunke.helper.condition;
public class ConditionRegistered implements com.yunke.helper.condition.Condition {

    public ConditionRegistered()
    {
        return;
    }

    public boolean c()
    {
        int v1_2;
        boolean v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_REGISTERED_TEXT);
        int v1_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PHONE_REGISTERED_TEXT);
        if ((v1_4 == 0) || (!android.text.TextUtils.equals("手机号注册", com.yunke.helper.accessibility.n.g0(v1_4)))) {
            v1_2 = 0;
        } else {
            v1_2 = 1;
        }
        if (!com.yunke.helper.util.g.f(com.yunke.helper.a0.n().p().a())) {
            if ((!v0_1) || ((!android.text.TextUtils.equals("注册", com.yunke.helper.accessibility.n.g0(v0_1))) || (v1_2 == 0))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return v1_2;
        }
    }
}
