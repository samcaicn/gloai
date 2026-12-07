package com.yunke.helper.condition;
public class ConditionEditorImage implements com.yunke.helper.condition.Condition {

    public ConditionEditorImage()
    {
        return;
    }

    public boolean c()
    {
        int v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_EDITOR_IMAGE);
        android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_LONG_CLICK_COMPLETE);
        android.view.accessibility.AccessibilityNodeInfo v2_1 = com.yunke.helper.accessibility.n.T("更多编辑功能");
        android.view.accessibility.AccessibilityNodeInfo v3_0 = com.yunke.helper.accessibility.n.A("裁剪");
        android.view.accessibility.AccessibilityNodeInfo v4_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CUT_LONG_VIDEO);
        if (((v0_2 == 0) || (!android.text.TextUtils.equals("完成", com.yunke.helper.accessibility.n.g0(v1_1)))) && (((v1_1 == null) || ((v2_1 == null) && (v3_0 == null))) && (!android.text.TextUtils.equals("完成", com.yunke.helper.accessibility.n.g0(v4_1))))) {
            return 0;
        } else {
            return 1;
        }
    }
}
