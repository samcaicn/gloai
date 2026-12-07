package com.yunke.helper.condition;
public class ConditionFile implements com.yunke.helper.condition.Condition {

    public ConditionFile()
    {
        return;
    }

    public boolean c()
    {
        if (!com.yunke.helper.util.g.q(com.yunke.helper.a0.n().p().a())) {
            boolean v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME);
            android.view.accessibility.AccessibilityNodeInfo v3_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
            android.view.accessibility.AccessibilityNodeInfo v4_0 = com.yunke.helper.accessibility.n.g0(v0_2);
            if ((!v0_2) || ((!android.text.TextUtils.equals("微信文件", v4_0)) && ((!android.text.TextUtils.equals("手机存储", v4_0)) || (v3_1 == null)))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            if (com.yunke.helper.accessibility.n.J("android.widget.TextView", "聊天") != null) {
                boolean v0_11 = com.yunke.helper.accessibility.n.J("android.widget.TextView", "收藏");
                android.view.accessibility.AccessibilityNodeInfo v4_2 = com.yunke.helper.accessibility.n.J("android.widget.TextView", "手机文件");
                android.view.accessibility.AccessibilityNodeInfo vtmp11 = com.yunke.helper.accessibility.n.J("android.widget.TextView", "选择文件");
                if ((v0_11) && ((v4_2 != null) && (vtmp11 != null))) {
                    return 1;
                }
            }
            return 0;
        }
    }
}
