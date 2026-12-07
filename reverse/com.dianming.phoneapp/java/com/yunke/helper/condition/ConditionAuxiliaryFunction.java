package com.yunke.helper.condition;
public class ConditionAuxiliaryFunction implements com.yunke.helper.condition.Condition {

    public ConditionAuxiliaryFunction()
    {
        return;
    }

    public boolean c()
    {
        if (!com.yunke.helper.util.g.g(com.yunke.helper.a0.n().p().a())) {
            return android.text.TextUtils.equals(com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME)), "辅助功能");
        } else {
            if (com.yunke.helper.util.g.g(com.yunke.helper.a0.n().p().a())) {
                boolean v0_11 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME);
                if ((v0_11) && (!v0_11.isEmpty())) {
                    return android.text.TextUtils.equals(com.yunke.helper.accessibility.n.g0(((android.view.accessibility.AccessibilityNodeInfo) v0_11.get(Math.max((v0_11.size() - 1), 0)))), "辅助功能");
                }
            }
            return 0;
        }
    }
}
