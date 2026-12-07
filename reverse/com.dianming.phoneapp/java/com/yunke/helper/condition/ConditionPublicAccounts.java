package com.yunke.helper.condition;
public class ConditionPublicAccounts implements com.yunke.helper.condition.Condition {

    public ConditionPublicAccounts()
    {
        return;
    }

    public boolean c()
    {
        int v0_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ACTIVITY_TITLE_BAR_TITLE);
        String v1 = com.yunke.helper.accessibility.n.g0(v0_5);
        if ((v0_5 == 0) || ((!android.text.TextUtils.equals("公众号", v1)) && (!android.text.TextUtils.equals("服务号", v1)))) {
            return 0;
        } else {
            return 1;
        }
    }
}
