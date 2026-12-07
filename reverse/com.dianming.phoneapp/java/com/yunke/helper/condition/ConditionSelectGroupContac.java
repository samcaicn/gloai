package com.yunke.helper.condition;
public class ConditionSelectGroupContac implements com.yunke.helper.condition.Condition {

    public ConditionSelectGroupContac()
    {
        return;
    }

    public boolean c()
    {
        boolean v0_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME);
        String v1 = com.yunke.helper.accessibility.n.g0(v0_6);
        if ((!v0_6) || ((!android.text.TextUtils.equals("发起群聊", v1)) && ((!android.text.TextUtils.equals("选择联系人", v1)) && (!android.text.TextUtils.equals("选择朋友", v1))))) {
            return 0;
        } else {
            return 1;
        }
    }
}
