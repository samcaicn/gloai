package com.yunke.helper.action;
public class ActionClickGroupMore implements com.yunke.helper.action.Action {

    public ActionClickGroupMore()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p1)
    {
        if ((!com.yunke.helper.task.TaskId.assertTaskId(114)) && (!com.yunke.helper.task.TaskId.assertTaskId(115))) {
            return;
        } else {
            if (!com.yunke.helper.task.data.a0.s()) {
                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
                return;
            } else {
                com.yunke.helper.accessibility.n.L0();
                return;
            }
        }
    }
}
