package com.yunke.helper.action;
public class ActionContactMoreInfoUI implements com.yunke.helper.action.Action {

    public ActionContactMoreInfoUI()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p6)
    {
        com.yunke.helper.w0.h(1000);
        if (!com.yunke.helper.task.TaskId.assertTaskId(31)) {
            if (!com.yunke.helper.task.TaskId.assertTaskId(11)) {
                if (com.yunke.helper.task.TaskId.assertTaskId(89)) {
                    com.yunke.helper.w0.h(1000);
                    if (!com.yunke.helper.task.data.k.t()) {
                        com.yunke.helper.w0.i();
                        com.yunke.helper.accessibility.n.L0();
                        String v6_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NOT_ADDED_POP);
                        if ((v6_6 != null) && (!android.text.TextUtils.isEmpty(com.yunke.helper.accessibility.n.g0(v6_6)))) {
                            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
                        }
                    } else {
                        com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.T("备注名"));
                        com.yunke.helper.w0.h(1000);
                        com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.mm.plugin.label.ui.ContactLabelUI");
                        return;
                    }
                }
                return;
            } else {
                com.yunke.helper.task.data.o.n();
                if (com.yunke.helper.task.data.o.n() != 1) {
                    com.yunke.helper.accessibility.n.L0();
                    return;
                } else {
                    com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.T("备注名"));
                    com.yunke.helper.w0.h(1000);
                    com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.ui.contact.ContactRemarkInfoModUI");
                    return;
                }
            }
        } else {
            if (!com.yunke.helper.task.data.h0.n()) {
                com.yunke.helper.accessibility.n.L0();
                return;
            } else {
                com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.T("备注名"));
                com.yunke.helper.w0.h(1000);
                com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.ui.contact.ContactRemarkInfoModUI");
                return;
            }
        }
    }
}
