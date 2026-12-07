package com.yunke.helper.condition;
public class ConditionAppBrandPro implements com.yunke.helper.condition.Condition {

    public ConditionAppBrandPro()
    {
        return;
    }

    public boolean c()
    {
        int v0_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MINI_GROUP_RECOMMENDED);
        String v1_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_GOTO_MINI);
        int v0_7 = com.yunke.helper.accessibility.n.g0(v0_5);
        String v1_2 = com.yunke.helper.accessibility.n.g0(v1_1);
        if ((!android.text.TextUtils.equals("推荐给朋友", v0_7)) || (!android.text.TextUtils.equals("进入小程序", v1_2))) {
            return 0;
        } else {
            return 1;
        }
    }
}
