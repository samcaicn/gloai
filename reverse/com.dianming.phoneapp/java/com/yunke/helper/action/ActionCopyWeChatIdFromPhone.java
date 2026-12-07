package com.yunke.helper.action;
public class ActionCopyWeChatIdFromPhone implements com.yunke.helper.action.Action {

    public ActionCopyWeChatIdFromPhone()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p1)
    {
        android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_WECHAT_ID);
        if (v1_1 != null) {
            com.yunke.helper.accessibility.n.g0(v1_1);
            com.yunke.helper.accessibility.n.L0();
        }
        return;
    }
}
