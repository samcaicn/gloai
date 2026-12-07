package com.yunke.helper.condition;
public class ConditionProfileSettingUI implements com.yunke.helper.condition.Condition {

    public ConditionProfileSettingUI()
    {
        return;
    }

    public boolean c()
    {
        int v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ACTIVITY_TITLE_BAR_TITLE);
        if (v0_3 == 0) {
            return 0;
        } else {
            int v0_4 = com.yunke.helper.accessibility.n.g0(v0_3);
            if ((!android.text.TextUtils.equals(v0_4, "朋友设置")) && (!android.text.TextUtils.equals(v0_4, "资料设置"))) {
                return 0;
            } else {
                return 1;
            }
        }
    }
}
