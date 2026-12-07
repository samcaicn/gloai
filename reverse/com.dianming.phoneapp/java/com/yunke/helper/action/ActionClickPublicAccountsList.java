package com.yunke.helper.action;
public class ActionClickPublicAccountsList implements com.yunke.helper.action.Action {

    public ActionClickPublicAccountsList()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p6)
    {
        if ((!com.yunke.helper.task.TaskId.assertTaskId(55)) && (!com.yunke.helper.task.TaskId.assertTaskId(60))) {
            if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                com.yunke.helper.action.WechatCurrentActivity v6_3 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_PUBLIC_ACCOUNTS_NAME);
                if ((v6_3 != null) && (!v6_3.isEmpty())) {
                    com.yunke.helper.action.WechatCurrentActivity v6_5 = v6_3.iterator();
                    while (v6_5.hasNext()) {
                        android.view.accessibility.AccessibilityNodeInfo v2_3 = ((android.view.accessibility.AccessibilityNodeInfo) v6_5.next());
                        boolean v3_1 = com.yunke.helper.accessibility.n.G(v2_3, "android.widget.TextView");
                        if ((v3_1) && (!com.yunke.helper.task.data.k.k().contains(com.yunke.helper.accessibility.n.g0(v3_1)))) {
                            com.yunke.helper.accessibility.n.Z0(v2_3);
                            com.yunke.helper.w0.j();
                            com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.T("不再关注"));
                            com.yunke.helper.task.data.n.e();
                            com.yunke.helper.w0.j();
                            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
                            com.yunke.helper.w0.j();
                            com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.mm.plugin.brandservice.ui.BrandServiceIndexUI");
                            return;
                        }
                    }
                    com.yunke.helper.accessibility.n.L0();
                    com.yunke.helper.task.TaskId.stop(20);
                    return;
                } else {
                    if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.brandservice.ui.BrandServiceIndexUI")) {
                        com.yunke.helper.accessibility.n.L0();
                        com.yunke.helper.task.TaskId.stop(20);
                    }
                }
            }
            return;
        } else {
            if (com.yunke.helper.util.g.e(com.yunke.helper.a0.n().p().a())) {
                com.yunke.helper.action.WechatCurrentActivity v6_18 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PUBLIC_ACCOUNTS_NO_ATTENTION);
                android.view.accessibility.AccessibilityNodeInfo vtmp10 = com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.I("android.widget.Button"), "发消息");
                if ((v6_18 != null) || (vtmp10 != null)) {
                    com.yunke.helper.w0.j();
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_PUBLIC_MORE);
                    com.yunke.helper.a0.n().p().c0(0);
                    return;
                }
            }
            com.yunke.helper.a0.n().p().c0("请选择您要群发的公众号并进入详情页");
            return;
        }
    }
}
