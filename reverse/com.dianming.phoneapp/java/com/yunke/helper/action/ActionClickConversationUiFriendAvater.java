package com.yunke.helper.action;
public class ActionClickConversationUiFriendAvater implements com.yunke.helper.action.Action {

    public ActionClickConversationUiFriendAvater()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p10)
    {
        com.yunke.helper.a0.n().p().c0("");
        if (!com.yunke.helper.task.data.p.a) {
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
            return;
        } else {
            com.yunke.helper.a0.n().p().A(com.yunke.helper.task.data.p.c, com.yunke.helper.task.data.p.d, com.yunke.helper.task.data.p.e, com.yunke.helper.task.data.p.f, com.yunke.helper.task.data.p.i, com.yunke.helper.task.data.p.g, com.yunke.helper.task.data.p.h, com.yunke.helper.task.data.p.a());
            com.yunke.helper.task.TaskId.stop(0);
            return;
        }
    }
}
