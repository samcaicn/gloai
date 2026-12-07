package com.yunke.helper.condition;
public class ConditionCollectPageUi implements com.yunke.helper.condition.Condition {

    public ConditionCollectPageUi()
    {
        return;
    }

    public boolean c()
    {
        int v0_5 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ACTIVITY_TITLE_BAR_TITLE));
        if ((!android.text.TextUtils.equals("发送收藏", v0_5)) && (!android.text.TextUtils.equals("发送收藏内容", v0_5))) {
            return 0;
        } else {
            return 1;
        }
    }
}
