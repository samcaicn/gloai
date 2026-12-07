package com.yunke.helper.condition;
public class ConditionNotFriendRemarkName implements com.yunke.helper.condition.Condition {

    public ConditionNotFriendRemarkName()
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
        String v1 = com.yunke.helper.accessibility.n.g0(v0_1);
        String vtmp9 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON));
        if (((v0_1 == 0) || ((!android.text.TextUtils.equals("设置备注和标签", v1)) && (!android.text.TextUtils.equals("设置朋友资料", v1)))) || (!android.text.TextUtils.equals("保存", vtmp9))) {
            return 0;
        } else {
            return 1;
        }
    }
}
