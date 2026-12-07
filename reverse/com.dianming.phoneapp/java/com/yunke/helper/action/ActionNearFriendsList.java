package com.yunke.helper.action;
public class ActionNearFriendsList implements com.yunke.helper.action.Action {

    public ActionNearFriendsList()
    {
        return;
    }

    private void b(com.yunke.util.h p6)
    {
        long v0_9 = com.yunke.helper.accessibility.n.s(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ID_NEAR_FRIENDS_NAMES));
        if (v0_9 != 0) {
            p6.b = "";
            int v1_0 = 0;
            while (v1_0 < v0_9.getChildCount()) {
                android.view.accessibility.AccessibilityNodeInfo v2_2 = com.yunke.helper.accessibility.n.N(v0_9.getChild(v1_0), com.yunke.helper.util.WechatUI.ID_ID_NEAR_FRIENDS_NAMES);
                if (v2_2 != null) {
                    boolean v3_1 = com.yunke.helper.accessibility.n.g0(v2_2);
                    p6.b = v3_1;
                    if (!com.yunke.helper.action.SayHelloMem.x(v3_1)) {
                        com.yunke.helper.action.SayHelloMem.a(v3_1);
                        if (com.yunke.helper.task.data.o0.d()) {
                            com.yunke.helper.task.data.o0.a();
                            com.yunke.helper.accessibility.n.N0(v2_2);
                            com.yunke.helper.action.SayHelloMem.G();
                            return;
                        }
                    }
                }
                v1_0++;
            }
            if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p6.c())) {
                com.yunke.helper.task.data.o0.K(1);
                com.yunke.helper.task.TaskId.stop();
            } else {
                com.yunke.helper.accessibility.n.z0(com.yunke.helper.accessibility.n.s(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ID_NEAR_FRIENDS_NAMES)));
                com.yunke.helper.w0.h(1300);
                this.b(p6);
                return;
            }
        }
        return;
    }

    private void c()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
        if (v0_1 != null) {
            com.yunke.helper.accessibility.n.N0(v0_1);
        }
        android.view.accessibility.AccessibilityNodeInfo v0_3 = com.yunke.helper.accessibility.n.T("正在查找附近的人");
        android.view.accessibility.AccessibilityNodeInfo vtmp3 = com.yunke.helper.accessibility.n.T("请稍后");
        if ((v0_3 == null) && (vtmp3 == null)) {
            return;
        } else {
            com.yunke.helper.w0.j();
            this.c();
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p6)
    {
        android.view.accessibility.AccessibilityNodeInfo v6_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NEAR_FRIEND_TEXT);
        if ((v6_4 != null) && (v6_4.getChildCount() > 0)) {
            if (v6_4.getChildCount() < 3) {
                if ((v6_4.getChildCount() != 1) || (v6_4.getChild(0).getChildCount() < 3)) {
                    com.yunke.helper.task.TaskId.stop("查找附近人失败");
                    return;
                } else {
                    com.yunke.helper.accessibility.n.N0(v6_4.getChild(0).getChild(2));
                }
            } else {
                com.yunke.helper.accessibility.n.N0(v6_4.getChild(2));
            }
            com.yunke.helper.w0.h(2000);
            this.c();
        }
        if ((com.yunke.helper.action.SayHelloMem.k()) || (com.yunke.helper.action.SayHelloMem.i().equals("0"))) {
            com.yunke.helper.w0.j();
            this.c();
            com.yunke.helper.w0.h(((long) (com.yunke.helper.action.SayHelloMem.r() * 1000)));
            this.b(new com.yunke.util.h());
            com.yunke.helper.action.SayHelloMem.T(0);
            return;
        } else {
            com.yunke.helper.w0.j();
            com.yunke.helper.w0.j();
            if (!com.yunke.helper.util.g.v(com.yunke.helper.a0.n().p().a())) {
                this.c();
                android.view.accessibility.AccessibilityNodeInfo v6_21 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CARD_SEARCH_FRIEND_BACK_PUS);
                if ((v6_21 != null) && ((v6_21.getParent() != null) && ((v6_21.getParent().getParent() != null) && (v6_21.getParent().getParent().getChildCount() >= 2)))) {
                    com.yunke.helper.accessibility.n.N0(v6_21.getParent().getParent().getChild(2));
                }
            } else {
                this.c();
                android.view.accessibility.AccessibilityNodeInfo v6_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NEAR_MORE_RIGHT);
                if (v6_2 == null) {
                    v6_2 = com.yunke.helper.accessibility.n.A("更多信息");
                }
                if (v6_2 != null) {
                    com.yunke.helper.accessibility.n.N0(v6_2);
                } else {
                    com.yunke.helper.task.TaskId.stop("未找到更多按钮");
                    return;
                }
            }
            com.yunke.helper.w0.g();
            return;
        }
    }
}
