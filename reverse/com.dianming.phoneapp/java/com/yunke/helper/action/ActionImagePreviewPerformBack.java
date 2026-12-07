package com.yunke.helper.action;
public class ActionImagePreviewPerformBack implements com.yunke.helper.action.Action {

    public ActionImagePreviewPerformBack()
    {
        return;
    }

    private void b()
    {
        com.yunke.helper.w0.g();
        if ((com.yunke.helper.accessibility.n.I("android.widget.ProgressBar") == null) && ((com.yunke.helper.accessibility.n.T("请稍候...") == null) && (com.yunke.helper.accessibility.n.T("正在发送...") == null))) {
            return;
        } else {
            com.yunke.helper.w0.h(3000);
            this.b();
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        com.yunke.util.j.a("测试日志页面", "ActionImagePreviewPerformBack");
        com.yunke.helper.w0.g();
        boolean v4_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
        if ((!com.yunke.helper.task.TaskId.assertTaskId(35)) && ((!com.yunke.helper.task.TaskId.assertTaskId(41)) && ((!com.yunke.helper.task.TaskId.assertTaskId(40)) && (!com.yunke.helper.task.TaskId.assertTaskId(68))))) {
            if ((!com.yunke.helper.task.TaskId.assertTaskId(4)) && (!com.yunke.helper.task.TaskId.assertTaskId(48))) {
                com.yunke.helper.accessibility.n.L0();
                return;
            } else {
                if ((!v4_6) || (!v4_6.isEnabled())) {
                    this.b();
                    if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.gallery.ui.ImagePreviewUI")) {
                        com.yunke.helper.task.TaskId.stop();
                        return;
                    }
                } else {
                    com.yunke.helper.accessibility.n.N0(v4_6);
                    if ((com.yunke.helper.task.TaskId.assertTaskId(48)) || (com.yunke.helper.task.TaskId.assertTaskId(68))) {
                        com.yunke.helper.task.TaskId.stop();
                    }
                    this.b();
                    return;
                }
            }
        } else {
            if (v4_6) {
                if (!v4_6.isEnabled()) {
                    com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.T("选择"));
                    com.yunke.helper.w0.g();
                }
                com.yunke.helper.accessibility.n.N0(v4_6);
                if (com.yunke.helper.task.TaskId.assertTaskId(68)) {
                    com.yunke.helper.task.TaskId.stop();
                }
                this.b();
            }
        }
        return;
    }
}
