package com.yunke.helper.action;
public class WwActionClickSendAddFriendVerifyBtn implements com.yunke.helper.action.Action {

    public WwActionClickSendAddFriendVerifyBtn()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p15)
    {
        com.yunke.helper.w0.j();
        if (!com.yunke.helper.task.TaskId.assertTaskId(126)) {
            if (!com.yunke.helper.task.data.a.y()) {
                if ((com.yunke.helper.task.TaskId.assertTaskId(124)) && (com.yunke.helper.task.data.a.B())) {
                    com.yunke.helper.action.WechatCurrentActivity v15_9 = com.yunke.helper.accessibility.n.T("发消息");
                    if (v15_9 != null) {
                        com.yunke.helper.accessibility.n.N0(v15_9);
                        com.yunke.helper.task.TaskId.stop();
                        return;
                    }
                }
                com.yunke.helper.accessibility.n.L0();
                com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.wework.contact.controller.ContactDetailActivity");
                return;
            } else {
                com.yunke.helper.action.WechatCurrentActivity v15_12 = com.yunke.helper.accessibility.n.T("发送申请");
                if (v15_12 != null) {
                    int v3_5 = new android.graphics.Rect();
                    v15_12.getBoundsInScreen(v3_5);
                    com.yunke.helper.accessibility.n.S0(((float) (v3_5.left + com.yunke.common.utils.e0.a(com.yunke.helper.a0.n().p().a(), 50))), ((float) (v3_5.top - com.yunke.common.utils.e0.a(com.yunke.helper.a0.n().p().a(), 80))));
                    com.yunke.helper.w0.g();
                    if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.a.b.getMessage())) {
                        com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.I("android.widget.EditText"), com.yunke.helper.task.data.a.b.getMessage());
                    }
                    com.yunke.helper.accessibility.n.N0(v15_12);
                    if (com.yunke.helper.task.data.a.b != null) {
                        com.yunke.helper.a0.n().p().V(com.yunke.helper.task.TaskId.get().mTaskKey, com.yunke.helper.task.data.a.b.getAddFriendId(), com.yunke.helper.task.data.a.b.getFriendKey(), com.yunke.helper.task.data.a.b.getSecurityFriendKey(), "3", com.yunke.helper.task.data.a.p().isEmpty(), "", com.yunke.common.utils.b0.d());
                    }
                    com.yunke.helper.task.data.a.f();
                    com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.wework.contact.controller.ContactDetailActivity");
                }
            }
        } else {
            if (!com.yunke.helper.task.data.g.p()) {
                com.yunke.helper.action.WechatCurrentActivity v15_4 = com.yunke.helper.accessibility.n.T("发送申请");
                if (v15_4 != null) {
                    int v3_1 = new android.graphics.Rect();
                    v15_4.getBoundsInScreen(v3_1);
                    com.yunke.helper.accessibility.n.S0(((float) (v3_1.left + com.yunke.common.utils.e0.a(com.yunke.helper.a0.n().p().a(), 50))), ((float) (v3_1.top - com.yunke.common.utils.e0.a(com.yunke.helper.a0.n().p().a(), 80))));
                    com.yunke.helper.w0.g();
                    com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.I("android.widget.EditText"), "");
                    com.yunke.helper.accessibility.n.N0(v15_4);
                    com.yunke.helper.w0.i();
                    com.yunke.helper.task.TaskId.stop();
                    return;
                }
            } else {
                com.yunke.helper.accessibility.n.L0();
                return;
            }
        }
        return;
    }
}
