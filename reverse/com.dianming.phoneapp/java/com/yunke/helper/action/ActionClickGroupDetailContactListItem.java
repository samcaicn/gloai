package com.yunke.helper.action;
public class ActionClickGroupDetailContactListItem implements com.yunke.helper.action.Action {

    public ActionClickGroupDetailContactListItem()
    {
        return;
    }

    private boolean b(com.yunke.util.h p12)
    {
        p12.b = "";
        android.view.accessibility.AccessibilityNodeInfo v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ANDROID_LIST_VIEW);
        if (v0_2 != null) {
            long v2_3 = 0;
            int v3_1 = 0;
            while (v2_3 < v0_2.getChildCount()) {
                boolean v4_1 = v0_2.getChild(v2_3);
                android.view.accessibility.AccessibilityNodeInfo v6_1 = com.yunke.helper.accessibility.n.N(v4_1, com.yunke.helper.util.WechatUI.ID_ANDROID_TEXTVIEW_TITLE);
                String v7 = com.yunke.helper.accessibility.n.g0(v6_1);
                com.yunke.rpa.uni.BySelector v8_0 = com.yunke.rpa.api.By.a;
                boolean v4_2 = v8_0.y(v4_1);
                if ((v4_2) && (v4_2.N(v8_0.z("添加成员").w0(1)) != null)) {
                    com.yunke.util.j.c("wxz", "查看更多群成员--444");
                    v3_1 = 1;
                }
                p12.b = v7;
                if (!android.text.TextUtils.isEmpty(v7)) {
                    if (!"查看更多群成员".equals(v7)) {
                        if ("更多群成员".equals(v7)) {
                            com.yunke.util.j.c("wxz", "查看更多群成员--333");
                            com.yunke.helper.accessibility.n.N0(v6_1);
                            com.yunke.helper.w0.h(2000);
                            return 0;
                        }
                    } else {
                        com.yunke.util.j.c("wxz", "查看更多群成员--111");
                        com.yunke.helper.task.data.b.i();
                        return 1;
                    }
                }
                v2_3++;
            }
            if (v3_1 == 0) {
                if ((com.yunke.helper.task.TaskId.get().mCurrentId > 0) && (p12.c())) {
                    com.yunke.helper.accessibility.n.z0(v0_2);
                    return this.b(p12);
                }
            } else {
                com.yunke.util.j.c("wxz", "查看更多群成员--555");
                return 0;
            }
        }
        return 0;
    }

    private void c(com.yunke.util.h p7)
    {
        com.yunke.util.j.c("wxz", "--clickSeeAllGroupMember-----");
        String v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ANDROID_LIST_VIEW);
        if (v0_2 != null) {
            p7.b = "";
            int v3 = 0;
            if (!com.yunke.helper.util.g.u(com.yunke.helper.a0.n().p().a())) {
                int v2_4 = 0;
                while (v2_4 < v0_2.getChildCount()) {
                    if ((v0_2.getChild(v2_4).getChildCount() != 1) || (!android.text.TextUtils.equals("查看全部群成员", com.yunke.helper.accessibility.n.g0(v0_2.getChild(v2_4).getChild(0))))) {
                        v2_4++;
                    } else {
                        com.yunke.helper.accessibility.n.N0(v0_2.getChild(v2_4));
                        com.yunke.util.j.c("wxz", "查看更多群成员--111");
                        return;
                    }
                }
            } else {
                while (v3 < v0_2.getChildCount()) {
                    int v2_12 = com.yunke.helper.accessibility.n.N(v0_2.getChild(v3), com.yunke.helper.util.WechatUI.ID_ANDROID_TEXTVIEW_TITLE);
                    boolean v4_8 = com.yunke.helper.accessibility.n.g0(v2_12);
                    p7.b = v4_8;
                    if ((android.text.TextUtils.isEmpty(v4_8)) || (!"查看更多群成员".equals(v4_8))) {
                        v3++;
                    } else {
                        com.yunke.util.j.c("wxz", "查看更多群成员--000");
                        com.yunke.helper.accessibility.n.N0(v2_12);
                        return;
                    }
                    return;
                }
            }
            if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p7.c())) {
                com.yunke.helper.task.data.b.K(v0_2, new com.yunke.util.h());
                this.b(new com.yunke.util.h());
            } else {
                com.yunke.helper.accessibility.n.z0(v0_2);
                com.yunke.helper.w0.h(1300);
                com.yunke.util.j.c("wxz", "没找到--scroll");
                this.c(p7);
                return;
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p5)
    {
        com.yunke.util.j.c("wxz", "--ActionClickGroupDetailContactListItem");
        if (!com.yunke.helper.task.data.k.m) {
            com.yunke.util.j.c("wxz", "没有进入过群组详情界面");
            com.yunke.helper.task.data.k.m = 1;
        }
        com.yunke.helper.a0.n().p().o("fl_window_task_cancel");
        com.yunke.helper.a0.n().p().U(1);
        com.yunke.helper.w0.h(2000);
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.chatroom.ui.ChatroomInfoUI")) {
            com.yunke.util.j.c("wxz", "--UI_CHATROOM-----");
            String v5_10 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ANDROID_LIST_VIEW);
            if (!com.yunke.helper.task.data.b.T()) {
                com.yunke.util.j.c("wxz", "--去点击查看全部群成员----");
                com.yunke.helper.task.data.b.L();
                this.c(new com.yunke.util.h());
            } else {
                if (com.yunke.helper.task.data.b.s() > 0) {
                    if ((!com.yunke.helper.task.data.b.x()) && (v5_10 != null)) {
                        com.yunke.helper.task.data.b.K(v5_10, new com.yunke.util.h());
                        com.yunke.util.j.c("wxz", "--为保证顶部 滑一下-----");
                        if (!this.b(new com.yunke.util.h())) {
                            com.yunke.helper.task.data.b.K(v5_10, new com.yunke.util.h());
                            com.yunke.helper.task.data.b.M();
                            com.yunke.util.j.c("wxz", "--找不到了----");
                        } else {
                            com.yunke.util.j.c("wxz", "--不使用这个页面 去点击查看全部群成员-----");
                            com.yunke.helper.task.data.b.L();
                            this.c(new com.yunke.util.h());
                            com.yunke.util.j.c("wxz", "--不使用这个页面 去点击查看全部群成员-00000-----");
                            return;
                        }
                    }
                    if (!com.yunke.helper.task.data.b.y()) {
                        com.yunke.helper.task.data.b.Q(0);
                        com.yunke.util.j.c("wxz", "--开始发送消息----");
                        com.yunke.helper.task.data.b.d(new com.yunke.util.h());
                        return;
                    }
                } else {
                    com.yunke.helper.task.data.o0.K(1);
                    com.yunke.util.j.c("wxz", "--到达上限了，结束-----");
                    com.yunke.helper.task.TaskId.stop();
                    return;
                }
            }
        }
        return;
    }
}
