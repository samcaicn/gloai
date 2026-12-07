package com.yunke.helper.condition;
public class ConditionContactMoreInfo implements com.yunke.helper.condition.Condition {

    public ConditionContactMoreInfo()
    {
        return;
    }

    public boolean c()
    {
        int v0_5 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ACTIVITY_TITLE_BAR_TITLE));
        if ((!android.text.TextUtils.equals("资料", v0_5)) && (!android.text.TextUtils.equals("朋友资料", v0_5))) {
            return 0;
        } else {
            return 1;
        }
    }
}
