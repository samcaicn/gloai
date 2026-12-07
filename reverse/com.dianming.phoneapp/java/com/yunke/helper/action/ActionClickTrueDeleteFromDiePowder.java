package com.yunke.helper.action;
public class ActionClickTrueDeleteFromDiePowder implements com.yunke.helper.action.Action {

    public ActionClickTrueDeleteFromDiePowder()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        com.yunke.helper.w0.j();
        if (!com.yunke.helper.task.TaskId.assertTaskId(22)) {
            if (!com.yunke.helper.task.TaskId.assertTaskId(148)) {
                if (com.yunke.helper.task.TaskId.assertTaskId(31)) {
                    com.yunke.helper.task.data.h0.p0(0);
                    if (com.yunke.helper.accessibility.n.T("你输入的备注过长") != null) {
                        com.yunke.helper.accessibility.n.L0();
                        com.yunke.helper.w0.i();
                        com.yunke.helper.accessibility.n.L0();
                        com.yunke.helper.w0.j();
                    }
                    if (com.yunke.helper.accessibility.n.T("保存本次编辑？") != null) {
                        com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.T("不保存"));
                        return;
                    }
                }
                if (!com.yunke.helper.util.h.f()) {
                    com.yunke.helper.task.TaskId.stop("删除按钮查找失败");
                }
                com.yunke.helper.w0.h(1000);
                if (com.yunke.helper.task.TaskId.assertTaskId(11)) {
                    com.yunke.helper.task.data.o.P(0);
                    com.yunke.helper.w0.j();
                    if (com.yunke.helper.accessibility.n.r("请稍后") != null) {
                        com.yunke.helper.w0.h(3000);
                    }
                    com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.mm.ui.LauncherUI");
                }
                if (com.yunke.helper.task.TaskId.assertTaskId(14)) {
                    com.yunke.helper.task.data.h0.l();
                }
                return;
            } else {
                return;
            }
        } else {
            com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SHARE_FRIEND_DIALOG_EDITTEXT), com.yunke.helper.task.data.h0.Z());
            com.yunke.helper.task.TaskId.onlyStopTask(22);
            return;
        }
    }
}
