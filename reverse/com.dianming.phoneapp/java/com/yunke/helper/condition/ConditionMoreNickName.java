package com.yunke.helper.condition;
public class ConditionMoreNickName implements com.yunke.helper.condition.Condition {

    public ConditionMoreNickName()
    {
        return;
    }

    public boolean c()
    {
        int v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT);
        android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_LIST_VIEW);
        android.view.accessibility.AccessibilityNodeInfo vtmp3 = com.yunke.helper.accessibility.n.T("更多联系人");
        if ((v0_3 == 0) || ((v1_1 == null) || (vtmp3 != null))) {
            return 0;
        } else {
            return 1;
        }
    }
}
