package com.yunke.helper.condition;
public class ConditionBrowseSnsPic implements com.yunke.helper.condition.Condition {

    public ConditionBrowseSnsPic()
    {
        return;
    }

    public boolean c()
    {
        if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_BROWSE_UI_IMAGEVIEW) == null) {
            return 0;
        } else {
            return 1;
        }
    }
}
