package com.yunke.helper.condition;
public class ConditionDeleteGroup implements com.yunke.helper.condition.Condition {

    public ConditionDeleteGroup()
    {
        return;
    }

    public boolean c()
    {
        int v0_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_DELETE_CHAT_MEMBER);
        android.view.accessibility.AccessibilityNodeInfo vtmp2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
        if ((v0_4 == 0) || (!android.text.TextUtils.equals("删除", com.yunke.helper.accessibility.n.g0(vtmp2)))) {
            return 0;
        } else {
            return 1;
        }
    }
}
