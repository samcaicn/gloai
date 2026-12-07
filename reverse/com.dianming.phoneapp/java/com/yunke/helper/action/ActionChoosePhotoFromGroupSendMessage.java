package com.yunke.helper.action;
public class ActionChoosePhotoFromGroupSendMessage implements com.yunke.helper.action.Action {

    public ActionChoosePhotoFromGroupSendMessage()
    {
        return;
    }

    private void b(android.view.accessibility.AccessibilityNodeInfo p4)
    {
        if ((p4 != null) && (p4.getChildCount() > 0)) {
            int v0_0 = 0;
            while (v0_0 < com.yunke.helper.task.data.o0.k()) {
                android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.N(p4.getChild(v0_0), com.yunke.helper.util.WechatUI.ID_ALBUM_GIRD_VIEW_ITEM_CHECK_BOX);
                if (v1_1 != null) {
                    com.yunke.helper.accessibility.n.N0(v1_1);
                }
                v0_0++;
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p1)
    {
        com.yunke.helper.w0.g();
        this.b(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALBUM_GIRD_VIEW));
        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
        com.yunke.helper.task.data.h0.v0(0);
        com.yunke.helper.task.data.o0.L(1);
        return;
    }
}
