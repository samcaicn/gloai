package com.yunke.helper.action;
public class ActionSaveHeadPicture implements com.yunke.helper.action.Action {

    public ActionSaveHeadPicture()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p2)
    {
        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
        com.yunke.helper.w0.g();
        android.view.accessibility.AccessibilityNodeInfo v2_3 = com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_DETAILS_RECYCLERVIEW), "保存到手机");
        if (v2_3 != null) {
            com.yunke.helper.accessibility.n.N0(v2_3);
            com.yunke.helper.w0.g();
            com.yunke.helper.accessibility.n.L0();
        }
        return;
    }
}
