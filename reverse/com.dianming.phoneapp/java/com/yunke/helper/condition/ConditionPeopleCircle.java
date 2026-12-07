package com.yunke.helper.condition;
public class ConditionPeopleCircle implements com.yunke.helper.condition.Condition {

    public ConditionPeopleCircle()
    {
        return;
    }

    public boolean c()
    {
        int v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
        android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_LIST_VIEW_TOP);
        if (((v0_3 == 0) || ((!android.text.TextUtils.equals("查看消息", com.yunke.helper.accessibility.n.f0(v0_3))) || (v1_1 == null))) && ((v0_3 != 0) || (v1_1 == null))) {
            return 0;
        } else {
            return 1;
        }
    }
}
