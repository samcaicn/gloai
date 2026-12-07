package com.yunke.helper.action;
public class ActionCopySnsSingleLineText implements com.yunke.helper.action.Action {

    public ActionCopySnsSingleLineText()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p1)
    {
        com.yunke.helper.w0.g();
        String v1_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SNS_SINGLE_LINE_TEXT_DETAIL_TEXTVIEW);
        if (v1_1 != null) {
            com.yunke.helper.task.data.y0.s0(com.yunke.helper.accessibility.n.g0(v1_1));
            com.yunke.helper.accessibility.n.L0();
        }
        return;
    }
}
