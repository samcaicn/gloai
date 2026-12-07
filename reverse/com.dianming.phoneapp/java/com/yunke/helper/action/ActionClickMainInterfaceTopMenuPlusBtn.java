package com.yunke.helper.action;
public class ActionClickMainInterfaceTopMenuPlusBtn implements com.yunke.helper.action.Action {

    public ActionClickMainInterfaceTopMenuPlusBtn()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        if ((com.yunke.helper.task.TaskId.assertTaskId(144)) || (com.yunke.helper.task.TaskId.assertTaskId(145))) {
            com.yunke.helper.task.data.q.z(0);
        }
        if ((!com.yunke.helper.task.TaskId.assertTaskId(98)) && ((!com.yunke.helper.task.TaskId.assertTaskId(144)) && (!com.yunke.helper.task.TaskId.assertTaskId(145)))) {
            return;
        } else {
            com.yunke.helper.accessibility.n.E1(0);
            com.yunke.helper.w0.g();
            b3.h.c(0);
            return;
        }
    }
}
