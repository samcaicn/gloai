package com.yunke.helper.action;
public class ActionClickGroupAssistant implements com.yunke.helper.action.Action {

    public ActionClickGroupAssistant()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p2)
    {
        android.view.accessibility.AccessibilityNodeInfo v2_2 = com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.O("android:id/list"), "群发助手");
        if (v2_2 == null) {
            com.yunke.helper.action.ActionClickSettingBtn.b("群发助手");
            return;
        } else {
            com.yunke.helper.accessibility.n.N0(v2_2);
            return;
        }
    }
}
