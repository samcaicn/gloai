package com.yunke.helper.action;
public class ActionMoreSearchFriend implements com.yunke.helper.action.Action {

    public ActionMoreSearchFriend()
    {
        return;
    }

    private void b(com.yunke.util.h p8)
    {
        long v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_LIST_VIEW);
        if (v0_1 != 0) {
            p8.b = "";
            int v2 = 0;
            while (v2 < v0_1.getChildCount()) {
                android.view.accessibility.AccessibilityNodeInfo v3_0 = v0_1.getChild(v2);
                boolean v4_2 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(v3_0, com.yunke.helper.util.WechatUI.ID_WECHAT_WID));
                p8.b = v4_2;
                if ((android.text.TextUtils.isEmpty(v4_2)) || ((v4_2.substring(0, 3).equals("微信号")) || (!v4_2.substring(4).equals(com.yunke.helper.task.data.o0.j())))) {
                    v2++;
                } else {
                    com.yunke.helper.accessibility.n.N0(v3_0);
                    com.yunke.helper.w0.j();
                    com.yunke.helper.task.data.o0.O(1);
                    com.yunke.helper.task.TaskId.stop();
                    return;
                }
            }
            if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p8.c())) {
                com.yunke.helper.accessibility.n.L0();
                com.yunke.helper.task.TaskId.stop(95, "搜索昵称完毕,暂未发现好友");
            } else {
                com.yunke.helper.accessibility.n.z0(v0_1);
                com.yunke.helper.w0.h(1300);
                this.b(p8);
                return;
            }
        }
        return;
    }

    private void c(String p2, String p3)
    {
        this.d(p2, p3, new com.yunke.util.h());
        return;
    }

    private void d(String p8, String p9, com.yunke.util.h p10)
    {
        com.yunke.helper.a0$i v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_LIST_VIEW);
        if (v0_1 != null) {
            p10.b = "";
            String v1_5 = 0;
            while (v1_5 < v0_1.getChildCount()) {
                String v2_1 = v0_1.getChild(v1_5);
                int v3_3 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(v2_1, com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD));
                p10.b = v3_3;
                if ((android.text.TextUtils.isEmpty(v3_3)) || (!p8.equals(v3_3))) {
                    v1_5++;
                } else {
                    com.yunke.helper.accessibility.n.N0(v2_1);
                    return;
                }
            }
            if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p10.c())) {
                if (!com.yunke.helper.task.TaskId.assertTaskId(117)) {
                    com.yunke.helper.a0.n().p().h(com.yunke.helper.task.TaskId.get().mTaskKey, p9, 3, 0, 2, 0);
                } else {
                    com.yunke.helper.task.data.a0.a(new com.yunke.common.net.request.TaskBatchNewsBody().setId(p9).setStatus("3"));
                }
                com.yunke.helper.accessibility.n.L0();
            } else {
                com.yunke.helper.accessibility.n.z0(v0_1);
                com.yunke.helper.w0.h(1300);
                this.d(p8, p9, p10);
                return;
            }
        }
        return;
    }

    private void e(com.yunke.util.h p6)
    {
        long v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_LIST_VIEW);
        if (v0_2 != 0) {
            p6.b = "";
            boolean v1_4 = 0;
            while (v1_4 < v0_2.getChildCount()) {
                android.view.accessibility.AccessibilityNodeInfo v2_0 = v0_2.getChild(v1_4);
                boolean v3_2 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(v2_0, com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD));
                p6.b = v3_2;
                if ((android.text.TextUtils.isEmpty(v3_2)) || (!com.yunke.helper.action.SayHelloMem.D().equals(v3_2))) {
                    v1_4++;
                } else {
                    com.yunke.helper.accessibility.n.N0(v2_0);
                    com.yunke.helper.task.TaskId.stop();
                    this.f();
                    return;
                }
            }
            if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p6.c())) {
                com.yunke.helper.accessibility.n.L0();
                com.yunke.helper.task.TaskId.stop(103, "暂未发现好友");
            } else {
                com.yunke.helper.accessibility.n.z0(v0_2);
                com.yunke.helper.w0.h(1300);
                this.e(p6);
                return;
            }
        }
        return;
    }

    private void f()
    {
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new com.yunke.helper.action.ActionMoreSearchFriend$1(this));
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        if (!com.yunke.helper.task.TaskId.assertTaskId(103)) {
            if (!com.yunke.helper.task.TaskId.assertTaskId(114)) {
                if (!com.yunke.helper.task.TaskId.assertTaskId(115)) {
                    if (!com.yunke.helper.task.TaskId.assertTaskId(117)) {
                        this.b(new com.yunke.util.h());
                        return;
                    } else {
                        this.c(com.yunke.helper.task.data.a0.m().getFriendNickname(), ((com.yunke.common.net.entity.FriendsEntity) com.yunke.helper.task.data.a0.c().getFriends().get(0)).getId());
                        return;
                    }
                } else {
                    this.c(com.yunke.helper.task.data.a0.m().getFriendNickname(), com.yunke.helper.task.data.a0.m().getId());
                    return;
                }
            } else {
                this.c(com.yunke.helper.task.data.a0.l().getFriendNickname(), com.yunke.helper.task.data.a0.l().getId());
                return;
            }
        } else {
            this.e(new com.yunke.util.h());
            return;
        }
    }
}
