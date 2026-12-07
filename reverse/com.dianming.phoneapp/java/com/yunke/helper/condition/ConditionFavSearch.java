package com.yunke.helper.condition;
public class ConditionFavSearch implements com.yunke.helper.condition.Condition {

    public ConditionFavSearch()
    {
        return;
    }

    public boolean c()
    {
        int v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT);
        android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_BACK_PUSH);
        android.view.accessibility.AccessibilityNodeInfo v2_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_COLLECT_SEARCH_LIST);
        android.view.accessibility.AccessibilityNodeInfo vtmp4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_COLLECTION_SEARCH_LISTVIEW);
        if ((v0_3 == 0) || ((v1_1 == null) || ((v2_1 == null) && (vtmp4 == null)))) {
            return 0;
        } else {
            return 1;
        }
    }
}
