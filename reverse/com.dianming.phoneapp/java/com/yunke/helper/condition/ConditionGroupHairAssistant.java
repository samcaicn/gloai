package com.yunke.helper.condition;
public class ConditionGroupHairAssistant implements com.yunke.helper.condition.Condition {

    public ConditionGroupHairAssistant()
    {
        return;
    }

    public boolean c()
    {
        int v0_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME);
        String v1 = com.yunke.helper.accessibility.n.g0(v0_5);
        if ((v0_5 == 0) || ((!"选择收信人".equals(v1)) && (!"选择朋友".equals(v1)))) {
            return 0;
        } else {
            return 1;
        }
    }
}
