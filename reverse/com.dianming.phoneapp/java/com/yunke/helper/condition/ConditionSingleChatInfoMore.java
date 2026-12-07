package com.yunke.helper.condition;
public class ConditionSingleChatInfoMore implements com.yunke.helper.condition.Condition {

    public ConditionSingleChatInfoMore()
    {
        return;
    }

    public boolean c()
    {
        int v2_4;
        boolean v0_1 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_CONVERSATION_DETAIL_CONTACT_LIST_ITEM_NAME);
        String v1_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CARD_SEARCH_FRIEND_BACK_PUS);
        int v2_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME);
        android.view.accessibility.AccessibilityNodeInfo v3_0 = com.yunke.helper.accessibility.n.T("群聊名称");
        String v4_0 = com.yunke.helper.accessibility.n.g0(v2_6);
        if ((v2_6 == 0) || ((android.text.TextUtils.isEmpty(v4_0)) || ((v4_0.length() < 4) || (!"聊天信息".equals(v4_0.substring(0, 4)))))) {
            v2_4 = 0;
        } else {
            v2_4 = 1;
        }
        String v1_1;
        if (v1_2 == null) {
            v1_1 = "";
        } else {
            if (!com.yunke.helper.util.g.f(com.yunke.helper.a0.n().p().a())) {
                v1_1 = com.yunke.helper.accessibility.n.f0(v1_2);
            } else {
                v1_1 = "返回";
            }
        }
        if ((v0_1.size() != 1) || ((v2_4 == 0) || ((!"返回".equals(v1_1)) || (v3_0 != null)))) {
            return 0;
        } else {
            return 1;
        }
    }
}
