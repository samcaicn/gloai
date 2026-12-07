package com.yunke.helper.action;
public class ActionClickGroupDetailAddBtn implements com.yunke.helper.action.Action {

    public ActionClickGroupDetailAddBtn()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p5)
    {
        if (!com.yunke.helper.task.TaskId.assertTaskId(116)) {
            if (!com.yunke.helper.task.data.k.m) {
                com.yunke.helper.task.data.k.m = 1;
                com.yunke.helper.a0.n().p().c0(0);
            }
            com.yunke.helper.a0.n().p().o("fl_window_task_cancel");
            com.yunke.helper.a0.n().p().U(1);
            com.yunke.helper.w0.h(2000);
            if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NOT_ADDED_POP) != null) {
                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
            }
            if (com.yunke.helper.task.data.o.s()) {
                com.yunke.helper.task.TaskId.stop(26);
                return;
            } else {
                com.yunke.helper.task.data.k.O();
                b3.f.o("添加成员", 0);
                return;
            }
        } else {
            com.yunke.helper.w0.j();
            if (!com.yunke.helper.task.data.a0.s()) {
                b3.f.o("添加成员", 0);
                return;
            } else {
                com.yunke.helper.accessibility.n.L0();
                return;
            }
        }
    }
}
