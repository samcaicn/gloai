package com.yunke.helper.action;
public class ActionSettingGroupNote implements com.yunke.helper.action.Action {

    public ActionSettingGroupNote()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p2)
    {
        String v2_3 = com.yunke.helper.accessibility.n.I("android.widget.EditText");
        if (v2_3 != null) {
            com.yunke.helper.accessibility.n.N0(v2_3);
            com.yunke.helper.w0.i();
            com.yunke.helper.accessibility.n.C1(v2_3, com.yunke.helper.action.CreateGroupMem.b());
            com.yunke.helper.w0.i();
            com.yunke.helper.action.CreateGroupMem.m("");
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
        }
        return;
    }
}
