package com.yunke.helper.condition;
public class ConditionAddLabels implements com.yunke.helper.condition.Condition {

    public ConditionAddLabels()
    {
        return;
    }

    public boolean c()
    {
        boolean v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ACTIVITY_TITLE_BAR_TITLE);
        if (!com.yunke.helper.util.g.u(com.yunke.helper.a0.n().p().a())) {
            if ((!v0_3) || (!android.text.TextUtils.equals("添加标签", com.yunke.helper.accessibility.n.g0(v0_3)))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            if ((!v0_3) || (!android.text.TextUtils.equals("从全部标签中添加", com.yunke.helper.accessibility.n.g0(v0_3)))) {
                return 0;
            } else {
                return 1;
            }
        }
    }
}
