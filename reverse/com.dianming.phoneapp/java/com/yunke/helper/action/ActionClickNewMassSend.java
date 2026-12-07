package com.yunke.helper.action;
public class ActionClickNewMassSend implements com.yunke.helper.action.Action {

    public ActionClickNewMassSend()
    {
        return;
    }

    private void b()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1;
        if (!com.yunke.helper.util.g.e(com.yunke.helper.a0.n().p().a())) {
            v0_1 = com.yunke.helper.accessibility.n.V("再发一条");
        } else {
            v0_1 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_MASSAGE_SEND_AGAIN);
        }
        if (v0_1.size() > 0) {
            com.yunke.helper.accessibility.n.N0(((android.view.accessibility.AccessibilityNodeInfo) v0_1.get((v0_1.size() - 1))));
        }
        return;
    }

    private void c()
    {
        com.yunke.util.j.c("wxz", "---ActionClickNewMassSend--newTask");
        android.view.accessibility.AccessibilityNodeInfo v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NEW_MASS_SEND);
        android.view.accessibility.AccessibilityNodeInfo v1_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NEW_MASS_SEND_TWO);
        if (v0_2 == null) {
            if (v1_2 != null) {
                com.yunke.helper.accessibility.n.N0(v1_2);
            }
            return;
        } else {
            com.yunke.helper.accessibility.n.N0(v0_2);
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        com.yunke.util.j.c("wxz", "进入---ActionClickNewMassSend1");
        com.yunke.helper.a0.n().p().q0(com.yunke.helper.task.TaskId.get().mTaskKey);
        if (com.yunke.helper.task.data.x.y()) {
            if (((com.yunke.helper.task.data.o0.k() <= 0) || (com.yunke.helper.task.data.x.w())) && ((android.text.TextUtils.isEmpty(com.yunke.helper.task.data.x.e())) || (com.yunke.helper.task.data.x.x()))) {
                if (!com.yunke.helper.task.data.x.u()) {
                    com.yunke.helper.task.data.x.o().toString();
                    com.yunke.util.j.c("wxz", "--发完了 新建---");
                    if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.TaskId.get().mTaskKey)) {
                        com.yunke.util.j.c("wxz", "--任务去分批发送---");
                        com.yunke.helper.a0.n().p().m(com.yunke.helper.task.TaskId.get().mTaskKey, com.yunke.helper.task.data.x.o());
                    }
                    com.yunke.helper.task.data.x.F(0);
                    com.yunke.helper.task.data.x.G(0);
                    com.yunke.helper.task.data.o0.u();
                    com.yunke.helper.task.data.x.A();
                    this.c();
                    return;
                } else {
                    com.yunke.helper.task.data.x.o().toString();
                    com.yunke.helper.task.data.x.k().toString();
                    com.yunke.helper.task.TaskId.stop();
                    return;
                }
            } else {
                this.b();
                return;
            }
        } else {
            com.yunke.util.j.c("wxz", "--第一次进来直接新建---");
            com.yunke.helper.task.data.x.H(1);
            this.c();
            return;
        }
    }
}
