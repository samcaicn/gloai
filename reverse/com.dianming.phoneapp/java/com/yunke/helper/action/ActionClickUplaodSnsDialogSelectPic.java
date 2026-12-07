package com.yunke.helper.action;
public class ActionClickUplaodSnsDialogSelectPic implements com.yunke.helper.action.Action {

    public ActionClickUplaodSnsDialogSelectPic()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        com.yunke.helper.w0.g();
        android.view.accessibility.AccessibilityNodeInfo v3_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SELECT_PIC_LIST_VIEW);
        if ((v3_2 != null) && (v3_2.getChildCount() > 1)) {
            com.yunke.helper.accessibility.n.N0(v3_2.getChild(1));
        }
        return;
    }
}
