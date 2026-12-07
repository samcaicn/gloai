package com.yunke.helper.condition;
public class ConditionGeneral implements com.yunke.helper.condition.Condition {

    public ConditionGeneral()
    {
        return;
    }

    public boolean c()
    {
        if (!com.yunke.helper.util.g.g(com.yunke.helper.a0.n().p().a())) {
            return "通用".equals(com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME)));
        } else {
            if (com.yunke.helper.util.g.g(com.yunke.helper.a0.n().p().a())) {
                boolean v0_11 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME);
                if ((v0_11) && (!v0_11.isEmpty())) {
                    boolean v0_14 = com.yunke.helper.accessibility.n.g0(((android.view.accessibility.AccessibilityNodeInfo) v0_11.get(Math.max((v0_11.size() - 1), 0))));
                    if (!android.text.TextUtils.isEmpty(v0_14)) {
                        return v0_14.equals("通用");
                    }
                }
            }
            return 0;
        }
    }
}
