package com.yunke.helper.condition;
public class ConditionSnsUpload implements com.yunke.helper.condition.Condition {

    public ConditionSnsUpload()
    {
        return;
    }

    public boolean c()
    {
        boolean v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PUBLISH_EDITTEXT);
        android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
        android.view.accessibility.AccessibilityNodeInfo v2_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME);
        android.view.accessibility.AccessibilityNodeInfo v3_0 = com.yunke.helper.accessibility.n.T("所在位置");
        String v4 = com.yunke.helper.accessibility.n.g0(v0_3);
        String v5 = com.yunke.helper.accessibility.n.g0(v2_1);
        if (((!v0_3) || (((!android.text.TextUtils.equals("这一刻的想法...", v4)) && ((v2_1 == null) || ((!android.text.TextUtils.equals("微信", v5)) && (!android.text.TextUtils.equals("发表文字", v5))))) && (v3_0 == null))) || (v1_1 == null)) {
            return 0;
        } else {
            return 1;
        }
    }
}
