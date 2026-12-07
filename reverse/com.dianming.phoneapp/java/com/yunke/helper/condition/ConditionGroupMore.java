package com.yunke.helper.condition;
public class ConditionGroupMore implements com.yunke.helper.condition.Condition {

    public ConditionGroupMore()
    {
        return;
    }

    public boolean c()
    {
        int v2_4;
        int v0_1 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_CONVERSATION_DETAIL_CONTACT_LIST_ITEM_NAME);
        int v1_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CARD_SEARCH_FRIEND_BACK_PUS);
        int v2_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME);
        android.view.accessibility.AccessibilityNodeInfo v3_0 = com.yunke.helper.accessibility.n.T("群聊名称");
        android.view.accessibility.AccessibilityNodeInfo v4_1 = com.yunke.helper.accessibility.n.T("删除并退出");
        android.view.accessibility.AccessibilityNodeInfo v5_1 = com.yunke.helper.accessibility.n.T("我在群里的昵称");
        android.view.accessibility.AccessibilityNodeInfo v6_1 = com.yunke.helper.accessibility.n.T("删除");
        android.view.accessibility.AccessibilityNodeInfo v7_1 = com.yunke.helper.accessibility.n.T("备注");
        String v8 = com.yunke.helper.accessibility.n.g0(v2_6);
        if ((v2_6 == 0) || ((android.text.TextUtils.isEmpty(v8)) || ((v8.length() < 4) || (!"聊天信息".equals(v8.substring(0, 4)))))) {
            v2_4 = 0;
        } else {
            v2_4 = 1;
        }
        int v1_1;
        if (v1_2 == 0) {
            v1_1 = "";
        } else {
            if (!com.yunke.helper.util.g.f(com.yunke.helper.a0.n().p().a())) {
                v1_1 = com.yunke.helper.accessibility.n.f0(v1_2);
            } else {
                v1_1 = "返回";
            }
        }
        if (((v0_1.size() < 2) && ((v3_0 == null) && ((v4_1 == null) && (v5_1 == null)))) || ((v2_4 == 0) || (!"返回".equals(v1_1)))) {
            int v0_4 = 0;
        } else {
            v0_4 = 1;
        }
        if ((v6_1 == null) || ((v7_1 == null) || ((v2_4 == 0) || (v8.length() != 4)))) {
            int v1_4 = 0;
        } else {
            v1_4 = 1;
        }
        if ((v0_4 == 0) && (v1_4 == 0)) {
            return 0;
        } else {
            return 1;
        }
    }
}
