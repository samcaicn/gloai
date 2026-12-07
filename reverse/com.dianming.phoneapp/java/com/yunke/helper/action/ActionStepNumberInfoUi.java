package com.yunke.helper.action;
public class ActionStepNumberInfoUi implements com.yunke.helper.action.Action {

    public ActionStepNumberInfoUi()
    {
        return;
    }

    private android.view.accessibility.AccessibilityNodeInfo b(String p3)
    {
        long v0_0 = com.yunke.helper.accessibility.n.T(p3);
        if (v0_0 != 0) {
            return v0_0;
        } else {
            com.yunke.helper.w0.h(1500);
            return com.yunke.helper.accessibility.n.T(p3);
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        com.yunke.helper.w0.h(1000);
        if (com.yunke.helper.accessibility.n.T("启用该功能") == null) {
            String v3_5 = this.b("进入微信运动");
            if (v3_5 == null) {
                com.yunke.helper.task.TaskId.stop("查找进入微信运动失败");
                return;
            } else {
                com.yunke.helper.accessibility.n.N0(v3_5);
                return;
            }
        } else {
            com.yunke.helper.task.TaskId.stop("请启用该功能");
            return;
        }
    }
}
