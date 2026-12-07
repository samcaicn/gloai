package com.yunke.helper.action;
public class ActionRecordCheckedFileOver implements com.yunke.helper.action.Action {

    public ActionRecordCheckedFileOver()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p1)
    {
        if (!com.yunke.helper.task.TaskId.assertTaskId(50)) {
            if (com.yunke.helper.task.data.h0.n()) {
                if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.pluginsdk.ui.tools.NewFileExplorerUI")) {
                    com.yunke.helper.task.data.h0.p0(1);
                    com.yunke.helper.task.data.h0.l();
                }
            } else {
                if ((com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.widget.a.d")) || (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.widget.a.e"))) {
                }
            }
            return;
        } else {
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_NO_PROMPT);
            com.yunke.helper.w0.g();
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
            return;
        }
    }
}
