package com.yunke.helper.condition;
public class ConditionMainSearch implements com.yunke.helper.condition.Condition {

    public ConditionMainSearch()
    {
        return;
    }

    public boolean c()
    {
        int v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT);
        android.view.accessibility.AccessibilityNodeInfo vtmp2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_BACK_PUSH);
        if ((v0_2 == 0) || (vtmp2 == null)) {
            return 0;
        } else {
            return 1;
        }
    }
}
