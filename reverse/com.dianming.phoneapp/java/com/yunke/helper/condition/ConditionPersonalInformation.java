package com.yunke.helper.condition;
public class ConditionPersonalInformation implements com.yunke.helper.condition.Condition {

    public ConditionPersonalInformation()
    {
        return;
    }

    public boolean c()
    {
        if (!com.yunke.helper.util.g.g(com.yunke.helper.a0.n().p().a())) {
            boolean v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME);
            boolean v3_0 = com.yunke.helper.accessibility.n.g0(v0_2);
            if ((v0_2) && (!android.text.TextUtils.isEmpty(v3_0))) {
                return "个人信息".equals(v3_0);
            }
        } else {
            if (com.yunke.helper.util.g.g(com.yunke.helper.a0.n().p().a())) {
                boolean v0_11 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME);
                if ((v0_11) && (!v0_11.isEmpty())) {
                    boolean v0_14 = com.yunke.helper.accessibility.n.g0(((android.view.accessibility.AccessibilityNodeInfo) v0_11.get(Math.max((v0_11.size() - 1), 0))));
                    if (!android.text.TextUtils.isEmpty(v0_14)) {
                        return v0_14.equals("个人信息");
                    }
                }
            }
        }
        return 0;
    }
}
