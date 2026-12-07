package com.yunke.helper.condition;
public class ConditionAddFriendPage implements com.yunke.helper.condition.Condition {

    public ConditionAddFriendPage()
    {
        return;
    }

    public boolean c()
    {
        int v0_1 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME);
        if (v0_1 != 0) {
            int v0_3 = v0_1.iterator();
            while (v0_3.hasNext()) {
                if (android.text.TextUtils.equals("添加朋友", com.yunke.helper.accessibility.n.g0(((android.view.accessibility.AccessibilityNodeInfo) v0_3.next())))) {
                    return 1;
                }
            }
        }
        return 0;
    }
}
