package com.yunke.helper.action;
public class ActionAiMainUI implements com.yunke.helper.action.Action {

    public ActionAiMainUI()
    {
        return;
    }

    private String b()
    {
        com.yunke.helper.w0.g();
        String v0_4 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MY_WECHAT_ID));
        if (android.text.TextUtils.isEmpty(v0_4)) {
            return "";
        } else {
            return v0_4.substring(4).trim();
        }
    }

    private String c()
    {
        String v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MY_WECHAT_ID);
        if (v0_2 == null) {
            return "";
        } else {
            return com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.u(v0_2, "android.view.View"));
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p6)
    {
        com.yunke.helper.w0.h(1000);
        if (com.yunke.helper.task.TaskId.assertTaskId(166)) {
            if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.n0.n())) {
                com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.P(com.yunke.helper.util.WechatUI.ID_MAIN_ADDRESSBOOK, 3));
                com.yunke.helper.w0.h(1000);
                android.view.accessibility.AccessibilityNodeInfo v6_2 = this.b();
                String v3_1 = this.c();
                if (!android.text.TextUtils.isEmpty(v6_2)) {
                    if (!android.text.TextUtils.isEmpty(v3_1)) {
                        com.yunke.helper.task.data.n0.K(v6_2);
                        com.yunke.helper.task.data.n0.L(v3_1);
                        com.yunke.helper.w0.h(1000);
                        com.yunke.helper.accessibility.n.E1(1);
                        com.yunke.helper.w0.h(1000);
                    } else {
                        com.yunke.util.j.d("--任务异常，获取昵称失败--");
                        com.yunke.helper.task.TaskId.stop("任务异常，获取昵称失败");
                        return;
                    }
                } else {
                    com.yunke.util.j.d("--任务异常，获取ID失败--");
                    com.yunke.helper.task.TaskId.stop("任务异常，获取ID失败");
                    return;
                }
            }
            if (com.yunke.helper.task.data.n0.r() != 1) {
                android.view.accessibility.AccessibilityNodeInfo v6_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADDRESS_BOOK_LIST_VIEW);
                if ((v6_6 == null) && (com.yunke.helper.util.g.u(com.yunke.helper.a0.n().p().a()))) {
                    v6_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADDRESS_BOOK_LIST_VIEW_TO);
                }
                com.yunke.helper.task.data.h0.n0();
                com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.S(v6_6, "标签"));
            } else {
                com.yunke.helper.task.data.n0.f();
                com.yunke.helper.task.data.n0.d();
                return;
            }
        }
        return;
    }
}
