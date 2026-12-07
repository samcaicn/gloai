package com.yunke.helper.action;
public class ActionClickAddressBookNewFriendsLayout implements com.yunke.helper.action.Action {

    public ActionClickAddressBookNewFriendsLayout()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p8)
    {
        if (((!com.yunke.helper.task.TaskId.assertTaskId(45)) || (com.yunke.helper.task.data.h0.n())) && ((!com.yunke.helper.task.TaskId.assertTaskId(30)) || (com.yunke.helper.task.data.b.T()))) {
            if (android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.d())) {
                int v1_5 = com.yunke.helper.util.h.r();
                if (!android.text.TextUtils.isEmpty(v1_5)) {
                    com.yunke.common.utils.b0.s("key_current_login_wxid", v1_5);
                    if ((com.yunke.helper.task.TaskId.assertTaskId(128)) || ((com.yunke.helper.task.TaskId.assertTaskId(129)) || (com.yunke.helper.task.TaskId.assertTaskId(125)))) {
                        com.yunke.helper.task.data.g.K(v1_5);
                    }
                    com.yunke.helper.w0.h(500);
                } else {
                    com.yunke.helper.task.TaskId.stop("当前微信号获取失败");
                    return;
                }
            }
            com.yunke.helper.accessibility.n.E1(1);
            if ((!com.yunke.helper.task.TaskId.assertTaskId(128)) || (!com.yunke.helper.task.data.g.s())) {
                int v1_8 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADDRESS_BOOK_LIST_VIEW);
                if ((v1_8 == 0) && (com.yunke.helper.util.g.u(com.yunke.helper.a0.n().p().a()))) {
                    v1_8 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADDRESS_BOOK_LIST_VIEW_TO);
                }
                com.yunke.helper.task.data.h0.n0();
                if ((com.yunke.helper.task.TaskId.assertTaskId(20)) || ((com.yunke.helper.task.TaskId.assertTaskId(55)) || (com.yunke.helper.task.TaskId.assertTaskId(60)))) {
                    android.view.accessibility.AccessibilityNodeInfo v5_19 = com.yunke.helper.accessibility.n.S(v1_8, "公众号");
                    if (v5_19 == null) {
                        v5_19 = com.yunke.helper.accessibility.n.S(v1_8, "服务号");
                    }
                    if (v5_19 != null) {
                        com.yunke.helper.accessibility.n.N0(v5_19);
                    }
                }
                if ((com.yunke.helper.task.TaskId.assertTaskId(45)) || ((com.yunke.helper.task.TaskId.assertTaskId(16)) || ((com.yunke.helper.task.TaskId.assertTaskId(30)) || ((com.yunke.helper.task.TaskId.assertTaskId(128)) || ((com.yunke.helper.task.TaskId.assertTaskId(129)) || (com.yunke.helper.task.TaskId.assertTaskId(125))))))) {
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_NEW_FRIENDS);
                    return;
                }
            } else {
                boolean v8_9;
                int v0_0 = 0;
                if (!com.yunke.helper.util.g.u(com.yunke.helper.a0.n().p().a())) {
                    v8_9 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CLICK_SEARCH_BOX);
                } else {
                    v8_9 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CLICK_SEARCH_BOX).getChild(0);
                }
                if ((!v8_9) || (v8_9.getChildCount() <= 1)) {
                    return;
                }
                while (v0_0 < v8_9.getChildCount()) {
                    int v1_2 = v8_9.getChild(v0_0);
                    if (!"搜索".equals(com.yunke.helper.accessibility.n.f0(v1_2))) {
                        v0_0++;
                    }
                    if (v1_2 != 0) {
                        com.yunke.helper.accessibility.n.N0(v1_2);
                        return;
                    }
                }
                v1_2 = 0;
            }
        }
        return;
    }
}
