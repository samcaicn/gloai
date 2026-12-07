package com.yunke.helper.condition;
public class ConditionChooseShare implements com.yunke.helper.condition.Condition {

    public ConditionChooseShare()
    {
        return;
    }

    public boolean c()
    {
        boolean v0_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ACTIVITY_TITLE_BAR_TITLE);
        String v1 = com.yunke.helper.accessibility.n.g0(v0_6);
        if ((!v0_6) || ((android.text.TextUtils.isEmpty(v1)) || ((!"选择一个聊天".equals(v1)) && ((!"选择多个聊天".equals(v1)) && (!"选择聊天".equals(v1)))))) {
            return 0;
        } else {
            return 1;
        }
    }
}
