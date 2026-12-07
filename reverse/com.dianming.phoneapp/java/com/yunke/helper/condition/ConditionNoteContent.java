package com.yunke.helper.condition;
public class ConditionNoteContent implements com.yunke.helper.condition.Condition {

    public ConditionNoteContent()
    {
        return;
    }

    public boolean c()
    {
        int v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ACTIVITY_TITLE_BAR_TITLE);
        com.yunke.rpa.uni.UiObject v1_0 = com.yunke.rpa.api.By.a.q("android.view.View").v("笔记").P(-1);
        if ((!android.text.TextUtils.equals("笔记详情", com.yunke.helper.accessibility.n.g0(v0_3))) && (v1_0 == null)) {
            return 0;
        } else {
            return 1;
        }
    }
}
