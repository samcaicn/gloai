package com.yunke.helper.action;
public class ActionClickAuxiliaryFunction implements com.yunke.helper.action.Action {

    public ActionClickAuxiliaryFunction()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p2)
    {
        android.view.accessibility.AccessibilityNodeInfo v2_2 = com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.O("android:id/list"), "辅助功能");
        if (v2_2 == null) {
            com.yunke.helper.action.ActionClickSettingBtn.b("辅助功能");
            return;
        } else {
            com.yunke.helper.accessibility.n.N0(v2_2);
            return;
        }
    }
}
