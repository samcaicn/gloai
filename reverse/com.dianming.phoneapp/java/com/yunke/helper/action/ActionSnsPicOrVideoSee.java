package com.yunke.helper.action;
public class ActionSnsPicOrVideoSee implements com.yunke.helper.action.Action {

    public ActionSnsPicOrVideoSee()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p2)
    {
        com.yunke.helper.w0.j();
        if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_USER_SNS_ITEM_PIC_OR_VIDEO_DETAIL_BOTTOM_MENU) == null) {
            com.yunke.helper.task.data.h0.p0(1);
            if ("1".equals(com.yunke.helper.task.data.h0.G())) {
                com.yunke.helper.task.data.h0.j();
            }
        }
        com.yunke.helper.task.data.h0.l();
        com.yunke.helper.accessibility.n.L0();
        return;
    }
}
