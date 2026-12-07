package com.yunke.helper.condition;
public class ConditionRoomMember implements com.yunke.helper.condition.Condition {

    public ConditionRoomMember()
    {
        return;
    }

    public boolean c()
    {
        int v0_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_GROUP_SEE_ALL_MEMBER_GRIDVIEW);
        String v1_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME);
        String v2 = com.yunke.helper.accessibility.n.g0(v1_3);
        if ((v0_4 == 0) || ((v1_3 == null) || ((v2.length() < 4) || (!android.text.TextUtils.equals("聊天成员", v2.substring(0, 4)))))) {
            return 0;
        } else {
            return 1;
        }
    }
}
