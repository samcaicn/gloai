package com.yunke.helper.action;
public class ActionClickCollectPop implements com.yunke.helper.action.Action {

    public ActionClickCollectPop()
    {
        return;
    }

    private void b()
    {
        if (com.yunke.helper.accessibility.n.T("请稍后") != null) {
            com.yunke.helper.w0.h(1000);
            this.b();
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        com.yunke.helper.w0.j();
        this.b();
        if (!com.yunke.helper.task.TaskId.assertTaskId(85)) {
            android.os.Handler v3_8 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
            if ((v3_8 != null) && ("收藏".equals(com.yunke.helper.accessibility.n.g0(v3_8)))) {
                com.yunke.helper.accessibility.n.N0(v3_8);
                com.yunke.helper.task.TaskId.stop();
                com.yunke.helper.w0.g();
                new android.os.Handler(android.os.Looper.getMainLooper()).post(new com.yunke.helper.action.ActionClickCollectPop$1(this));
            }
            return;
        } else {
            android.os.Handler v3_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
            if ((v3_4 != null) && ("收藏".equals(com.yunke.helper.accessibility.n.g0(v3_4)))) {
                com.yunke.helper.accessibility.n.N0(v3_4);
            }
            com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.mm.ui.LauncherUI");
            return;
        }
    }
}
