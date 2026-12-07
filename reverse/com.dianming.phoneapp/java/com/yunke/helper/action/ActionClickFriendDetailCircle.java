package com.yunke.helper.action;
public class ActionClickFriendDetailCircle implements com.yunke.helper.action.Action {

    public ActionClickFriendDetailCircle()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p6)
    {
        if (((!com.yunke.helper.task.TaskId.assertTaskId(42)) && (!com.yunke.helper.task.TaskId.assertTaskId(41))) || ((!com.yunke.helper.task.data.y0.Z()) || (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.y0.C())))) {
            if ((!com.yunke.helper.task.TaskId.assertTaskId(43)) && (!com.yunke.helper.task.TaskId.assertTaskId(35))) {
                if (com.yunke.helper.task.data.y0.T()) {
                    com.yunke.helper.w0.h(200);
                    if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.ContactInfoUI")) {
                        com.yunke.helper.accessibility.n.L0();
                    }
                    return;
                } else {
                    int v6_16 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_WECHAT_ID);
                    if (!com.yunke.helper.task.TaskId.assertTaskId(40)) {
                        int v6_18 = com.yunke.helper.accessibility.n.g0(v6_16);
                        if (!android.text.TextUtils.isEmpty(v6_18)) {
                            com.yunke.helper.task.data.y0.u0(v6_18.substring(4).trim());
                        }
                    } else {
                        com.yunke.helper.task.data.y0.q0(0);
                        if (!com.yunke.helper.task.data.y0.J()) {
                            com.yunke.helper.a0.n().p().c0("(正在执行，请勿操作)");
                            com.yunke.util.j.c("wxz", "到这里说明没点进去啊 ");
                            if (com.yunke.helper.util.g.f(com.yunke.helper.a0.n().p().a())) {
                                int v6_31 = b3.e.e();
                                String v1 = b3.e.h();
                                String v2 = b3.e.f();
                                String v3_1 = new StringBuilder();
                                v3_1.append("friendName:  ");
                                v3_1.append(v6_31);
                                com.yunke.util.j.c("wxz", v3_1.toString());
                                com.yunke.helper.task.data.y0.u0(v6_31);
                                com.yunke.helper.task.data.y0.F0(v1);
                                com.yunke.helper.task.data.y0.A0(v2);
                                com.yunke.helper.task.data.y0.p0(1);
                                com.yunke.helper.w0.g();
                            }
                        }
                    }
                    com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONTACT_INFO_SNS));
                    return;
                }
            } else {
                com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONTACT_INFO_SNS));
                return;
            }
        } else {
            com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONTACT_INFO_SNS));
            return;
        }
    }
}
