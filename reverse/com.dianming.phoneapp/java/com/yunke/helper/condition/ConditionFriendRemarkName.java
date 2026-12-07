package com.yunke.helper.condition;
public class ConditionFriendRemarkName implements com.yunke.helper.condition.Condition {

    public ConditionFriendRemarkName()
    {
        return;
    }

    public boolean c()
    {
        int v0_1;
        if (!com.yunke.helper.util.g.u(com.yunke.helper.a0.n().p().a())) {
            v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME);
        } else {
            v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SETTING_NOTE_REMARK_SETTING_TITLE);
        }
        String v1_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
        com.yunke.helper.accessibility.n.g0(v0_1);
        com.yunke.helper.accessibility.n.g0(v1_1);
        if (((v0_1 == 0) || ((!android.text.TextUtils.equals("设置备注和标签", com.yunke.helper.accessibility.n.g0(v0_1))) && (!android.text.TextUtils.equals("设置备注", com.yunke.helper.accessibility.n.g0(v0_1))))) || ((v1_1 == null) || (!android.text.TextUtils.equals("完成", com.yunke.helper.accessibility.n.g0(v1_1))))) {
            return 0;
        } else {
            return 1;
        }
    }
}
