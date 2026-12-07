package com.yunke.helper.condition;
public class ConditionNearbyFriendsTabLay implements com.yunke.helper.condition.Condition {

    public ConditionNearbyFriendsTabLay()
    {
        return;
    }

    public boolean c()
    {
        int v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NEAR_FRIEND_TEXT);
        if ((v0_1 == 0) || (v0_1.getChildCount() <= 0)) {
            return 0;
        } else {
            if ((v0_1.getChildCount() < 3) && ((v0_1.getChildCount() != 1) || ((v0_1.getChild(0) == null) || (v0_1.getChild(0).getChildCount() < 3)))) {
                return 0;
            } else {
                return 1;
            }
        }
    }
}
