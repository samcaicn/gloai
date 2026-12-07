package com.yunke.helper.condition;
public class ConditionWeWorkMyGroup implements com.yunke.helper.condition.Condition {

    public ConditionWeWorkMyGroup()
    {
        return;
    }

    public boolean c()
    {
        com.yunke.helper.action.WechatCurrentActivity.j();
        if (com.yunke.helper.action.WechatCurrentActivity.j().i) {
            int v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_LABEL_TOP_NAME);
            String v2 = com.yunke.helper.accessibility.n.g0(v0_1);
            if ((v0_1 == 0) || ((android.text.TextUtils.isEmpty(v2)) || ((!android.text.TextUtils.equals("我的客户群", v2)) && (!android.text.TextUtils.equals("企业全部客户群", v2))))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }
}
