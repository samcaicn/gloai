package com.yunke.helper.action;
public class ActionClickSendNewsFromSearch implements com.yunke.helper.action.Action {

    public ActionClickSendNewsFromSearch()
    {
        return;
    }

    private void b(String p9)
    {
        com.yunke.helper.a0.n().p().h(com.yunke.helper.task.TaskId.get().mTaskKey, p9, 6, 0, 2, 0);
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        if ((!com.yunke.helper.task.TaskId.assertTaskId(114)) && (!com.yunke.helper.task.TaskId.assertTaskId(115))) {
            int v3_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONTACT_SEND_INFO);
            if (v3_1 == 0) {
                com.yunke.helper.accessibility.n.L0();
                com.yunke.helper.task.data.k.g();
                return;
            } else {
                com.yunke.helper.accessibility.n.N0(v3_1);
                return;
            }
        } else {
            com.yunke.helper.w0.i();
            boolean v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PP_DETAIL_ADD2CONTACTS);
            if ((!v0_2) || (!"添加到通讯录".equals(com.yunke.helper.accessibility.n.g0(v0_2)))) {
                if (com.yunke.helper.task.data.a0.s()) {
                    com.yunke.helper.accessibility.n.L0();
                    return;
                } else {
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
                    return;
                }
            } else {
                int v3_6;
                if (!com.yunke.helper.task.TaskId.assertTaskId(114)) {
                    v3_6 = com.yunke.helper.task.data.a0.m().getId();
                } else {
                    v3_6 = com.yunke.helper.task.data.a0.l().getId();
                }
                this.b(v3_6);
                com.yunke.helper.task.data.a0.C(1);
                com.yunke.helper.accessibility.n.L0();
                return;
            }
        }
    }
}
