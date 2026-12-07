package com.yunke.helper.action;
public class WwActionClickSendVerifyBtn implements com.yunke.helper.action.Action {

    public WwActionClickSendVerifyBtn()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p15)
    {
        com.yunke.helper.w0.j();
        if (!com.yunke.helper.task.TaskId.assertTaskId(126)) {
            if (!com.yunke.helper.task.data.a.y()) {
                com.yunke.helper.accessibility.n.L0();
                com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.wework.contact.controller.WechatContactInfoActivity");
                return;
            } else {
                com.yunke.helper.action.WechatCurrentActivity v15_4 = com.yunke.helper.accessibility.n.T("发送添加邀请");
                if (v15_4 != null) {
                    int v3_4 = new android.graphics.Rect();
                    v15_4.getBoundsInScreen(v3_4);
                    com.yunke.helper.accessibility.n.S0(((float) (v3_4.left + com.yunke.common.utils.e0.a(com.yunke.helper.a0.n().p().a(), 50))), ((float) (v3_4.top - com.yunke.common.utils.e0.a(com.yunke.helper.a0.n().p().a(), 80))));
                    com.yunke.helper.w0.g();
                    if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.a.b.getMessage())) {
                        com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.I("android.widget.EditText"), com.yunke.helper.task.data.a.b.getMessage());
                    }
                    com.yunke.helper.accessibility.n.N0(v15_4);
                    if (com.yunke.helper.task.data.a.b != null) {
                        com.yunke.helper.a0.n().p().V(com.yunke.helper.task.TaskId.get().mTaskKey, com.yunke.helper.task.data.a.b.getAddFriendId(), com.yunke.helper.task.data.a.b.getFriendKey(), com.yunke.helper.task.data.a.b.getSecurityFriendKey(), "3", com.yunke.helper.task.data.a.p().isEmpty(), "", "");
                    }
                    com.yunke.helper.task.data.a.f();
                    com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.wework.contact.controller.WechatContactInfoActivity");
                }
            }
        } else {
            com.yunke.helper.w0.g();
            if (!com.yunke.helper.task.data.g.p()) {
                com.yunke.helper.action.WechatCurrentActivity v15_15 = com.yunke.helper.accessibility.n.T("发送添加邀请");
                if (v15_15 != null) {
                    int v3_0 = new android.graphics.Rect();
                    v15_15.getBoundsInScreen(v3_0);
                    com.yunke.helper.accessibility.n.S0(((float) (v3_0.left + com.yunke.common.utils.e0.a(com.yunke.helper.a0.n().p().a(), 50))), ((float) (v3_0.top - com.yunke.common.utils.e0.a(com.yunke.helper.a0.n().p().a(), 80))));
                    com.yunke.helper.w0.g();
                    com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.I("android.widget.EditText"), "");
                    com.yunke.helper.accessibility.n.N0(v15_15);
                    com.yunke.helper.w0.i();
                    com.yunke.helper.task.data.g.E(1);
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
