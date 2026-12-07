package com.yunke.helper.condition;
public class ConditionLabelEdit implements com.yunke.helper.condition.Condition {

    public ConditionLabelEdit()
    {
        return;
    }

    public boolean c()
    {
        int v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME);
        if (v0_2 != 0) {
            android.view.accessibility.AccessibilityNodeInfo v2_1 = com.yunke.helper.accessibility.n.J("android.widget.Button", "添加");
            android.view.accessibility.AccessibilityNodeInfo v3_0 = com.yunke.helper.accessibility.n.J("android.widget.Button", "移出");
            int v0_1 = com.yunke.helper.accessibility.n.g0(v0_2);
            if ((!android.text.TextUtils.equals("保存为标签", v0_1)) && ((!android.text.TextUtils.equals("编辑标签", v0_1)) && ((v2_1 == null) || (v3_0 == null)))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }
}
