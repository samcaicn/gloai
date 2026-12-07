package com.yunke.helper.condition;
public class ConditionChooseFriend implements com.yunke.helper.condition.Condition {

    public ConditionChooseFriend()
    {
        return;
    }

    public boolean c()
    {
        if (com.yunke.helper.util.g.d(com.yunke.helper.a0.n().p().a())) {
            int v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ACTIVITY_TITLE_BAR_TITLE);
            android.view.accessibility.AccessibilityNodeInfo v2_2 = com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_ONE_GROUP), "选择群聊");
            android.view.accessibility.AccessibilityNodeInfo v3_3 = com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_ONE_GROUP), "企业微信联系人");
            if (v3_3 == null) {
                v3_3 = com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_ONE_GROUP), "选择企业微信联系人");
            }
            String v4_2 = com.yunke.helper.accessibility.n.g0(v0_2);
            if ((v0_2 != 0) && ((!android.text.TextUtils.isEmpty(v4_2)) && (("选择联系人".equals(v4_2)) && ((v2_2 != null) && (v3_3 != null))))) {
                return 1;
            }
        }
        return 0;
    }
}
