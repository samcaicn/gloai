package com.yunke.helper.action;
public class ActionClickAddressBookLable implements com.yunke.helper.action.Action {

    public ActionClickAddressBookLable()
    {
        return;
    }

    private android.view.accessibility.AccessibilityNodeInfo b(String p2)
    {
        android.view.accessibility.AccessibilityNodeInfo v0_2 = com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ANDROID_LIST_VIEW), p2);
        if (v0_2 == null) {
            return com.yunke.helper.accessibility.n.T(p2);
        } else {
            return v0_2;
        }
    }

    private void c()
    {
        com.yunke.helper.w0.h(1000);
        if (com.yunke.helper.accessibility.n.T("为呵护未成年人健康成长，微信推出青少年模式。该模式下部分功能将受限制使用，请监护人主动设置。") != null) {
            android.view.accessibility.AccessibilityNodeInfo v2_3 = com.yunke.helper.accessibility.n.T("我知道了");
            if (v2_3 == null) {
                com.yunke.helper.accessibility.n.L0();
            } else {
                com.yunke.helper.accessibility.n.N0(v2_3);
            }
        }
        com.yunke.helper.w0.h(1000);
        if (com.yunke.rpa.api.By.a.V0("为呵护未成年人健康成长").m("TextView").P(-1) != null) {
            com.yunke.helper.accessibility.n.L0();
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        if (!com.yunke.helper.task.TaskId.assertTaskId(50)) {
            if (com.yunke.helper.task.TaskId.assertTaskId(139)) {
                com.yunke.helper.w0.i();
            }
            com.yunke.helper.accessibility.n.E1(1);
            android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADDRESS_BOOK_LIST_VIEW);
            if ((v0_1 == null) && (com.yunke.helper.util.g.u(com.yunke.helper.a0.n().p().a()))) {
                v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADDRESS_BOOK_LIST_VIEW_TO);
            }
            com.yunke.helper.accessibility.n.E1(1);
            com.yunke.helper.w0.h(300);
            com.yunke.helper.accessibility.n.E1(1);
            com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.S(v0_1, "标签"));
            return;
        } else {
            if ((com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.LauncherUI")) && (android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.d()))) {
                android.view.accessibility.AccessibilityNodeInfo v0_8 = com.yunke.helper.util.h.r();
                if (!android.text.TextUtils.isEmpty(v0_8)) {
                    com.yunke.common.utils.b0.s("key_current_login_wxid", v0_8);
                    com.yunke.helper.w0.h(500);
                    com.yunke.helper.accessibility.n.E1(0);
                    com.yunke.helper.w0.h(500);
                } else {
                    com.yunke.helper.task.TaskId.stop("当前微信号获取失败");
                    return;
                }
            }
            com.yunke.helper.accessibility.n.E1(2);
            com.yunke.helper.w0.g();
            android.view.accessibility.AccessibilityNodeInfo v0_12 = this.b("直播和附近");
            if ((com.yunke.helper.task.TaskId.assertTaskId(50)) && (v0_12 == null)) {
                v0_12 = this.b("附近");
            }
            if (v0_12 != null) {
                com.yunke.helper.accessibility.n.N0(v0_12);
                com.yunke.helper.w0.g();
                this.c();
            }
            return;
        }
    }
}
