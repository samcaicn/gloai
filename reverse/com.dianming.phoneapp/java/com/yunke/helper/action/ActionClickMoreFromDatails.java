package com.yunke.helper.action;
public class ActionClickMoreFromDatails implements com.yunke.helper.action.Action {

    public ActionClickMoreFromDatails()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p2)
    {
        com.yunke.helper.w0.g();
        String v2_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
        if (v2_1 == null) {
            com.yunke.helper.util.h.c("返回", com.yunke.helper.util.WechatUI.ID_CARD_SEARCH_FRIEND_BACK_PUS);
            com.yunke.helper.task.data.h0.l();
            return;
        } else {
            com.yunke.helper.accessibility.n.N0(v2_1);
            return;
        }
    }
}
