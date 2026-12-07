package com.yunke.helper.condition;
public class ConditionSetting implements com.yunke.helper.condition.Condition {

    public ConditionSetting()
    {
        return;
    }

    public boolean c()
    {
        if (!com.yunke.helper.util.g.g(com.yunke.helper.a0.n().p().a())) {
            boolean v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME);
            if (v0_2) {
                return android.text.TextUtils.equals(com.yunke.helper.accessibility.n.g0(v0_2), "设置");
            }
        } else {
            if (com.yunke.helper.util.g.g(com.yunke.helper.a0.n().p().a())) {
                boolean v0_11 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME);
                if ((v0_11) && (v0_11.size() > 0)) {
                    boolean v0_13 = ((android.view.accessibility.AccessibilityNodeInfo) v0_11.get(Math.max((v0_11.size() - 1), 0)));
                    if (v0_13) {
                        return android.text.TextUtils.equals(com.yunke.helper.accessibility.n.g0(v0_13), "设置");
                    }
                }
            }
        }
        return 0;
    }
}
