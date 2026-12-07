package com.yunke.helper.condition;
public class ConditionAllLabels implements com.yunke.helper.condition.Condition {

    public ConditionAllLabels()
    {
        return;
    }

    public boolean c()
    {
        int v0_5 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ACTIVITY_TITLE_BAR_TITLE));
        if ((android.text.TextUtils.isEmpty(v0_5)) || ((!android.text.TextUtils.equals("通讯录标签", v0_5)) && (!android.text.TextUtils.equals("所有标签", v0_5)))) {
            return 0;
        } else {
            return 1;
        }
    }
}
