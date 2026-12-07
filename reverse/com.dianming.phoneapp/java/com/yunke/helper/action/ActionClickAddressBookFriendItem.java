package com.yunke.helper.action;
public class ActionClickAddressBookFriendItem implements com.yunke.helper.action.Action {

    public ActionClickAddressBookFriendItem()
    {
        return;
    }

    private void b(String p3)
    {
        long v0_0 = com.yunke.helper.task.data.c.a();
        if (v0_0 == 0) {
            com.yunke.helper.task.TaskId.stop("当前微信与修改微信不一致");
            return;
        } else {
            v0_0.getUserWxid();
            if (!p3.equals(v0_0.getUserWxid())) {
                this.b(p3);
                return;
            } else {
                com.yunke.helper.w0.h(1000);
                com.yunke.helper.accessibility.n.E1(0);
                com.yunke.helper.w0.h(1000);
                b3.h.d();
                return;
            }
        }
    }

    private void c(String p5)
    {
        com.yunke.helper.w0.i();
        java.util.Iterator v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT);
        com.yunke.helper.w0.i();
        com.yunke.helper.accessibility.n.C1(v0_3, p5);
        com.yunke.helper.w0.j();
        com.yunke.helper.w0.j();
        java.util.Iterator v0_2 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD).iterator();
        while (v0_2.hasNext()) {
            com.yunke.helper.action.WechatCurrentActivity v1_2 = ((android.view.accessibility.AccessibilityNodeInfo) v0_2.next());
            String v2_0 = com.yunke.helper.accessibility.n.g0(v1_2);
            if ((!android.text.TextUtils.isEmpty(v2_0)) && (v2_0.equals(p5))) {
                com.yunke.helper.w0.j();
                com.yunke.helper.accessibility.n.N0(v1_2);
                com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.ui.chatting.ChattingUI");
            }
        }
        return;
    }

    private String d()
    {
        com.yunke.helper.w0.g();
        return com.yunke.helper.util.h.y(com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MY_WECHAT_ID)), "微信号:");
    }

    public void a(android.view.accessibility.AccessibilityEvent p13)
    {
        if (com.yunke.helper.task.TaskId.assertTaskId(84)) {
            com.yunke.helper.a0.n().p().c0(com.yunke.helper.task.data.n.g());
            String v0_0 = com.yunke.helper.task.data.w.r();
            if ((v0_0 != null) && (v0_0.size() > 0)) {
                boolean v13_50 = ((com.yunke.helper.task.data.VoiceCollectEntity) v0_0.get(0));
                com.yunke.helper.a0.n().p().p(com.yunke.helper.a0.n().p().a(), v13_50.getPath(), v13_50.getTitle(), v13_50.getDesc(), v13_50.getUrl());
                v0_0.remove(0);
                return;
            }
        }
        if ((!com.yunke.helper.task.TaskId.assertTaskId(136)) && ((!com.yunke.helper.task.TaskId.assertTaskId(138)) && (!com.yunke.helper.task.TaskId.assertTaskId(52)))) {
            if (!com.yunke.helper.task.TaskId.assertTaskId(135)) {
                if ((com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.LauncherUI")) && (android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.d()))) {
                    String v0_15 = com.yunke.helper.util.h.r();
                    if (!android.text.TextUtils.isEmpty(v0_15)) {
                        com.yunke.common.utils.b0.s("key_current_login_wxid", v0_15);
                        com.yunke.helper.w0.h(500);
                        com.yunke.helper.accessibility.n.E1(0);
                        com.yunke.helper.w0.h(500);
                    } else {
                        com.yunke.helper.task.TaskId.stop("当前微信号获取失败");
                        return;
                    }
                }
                if ((com.yunke.helper.task.TaskId.assertTaskId(78)) && (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.h0.H().trim()))) {
                    com.yunke.helper.w0.j();
                    com.yunke.helper.accessibility.n.E1(3);
                    com.yunke.helper.task.data.h0.F0(this.d());
                    com.yunke.helper.w0.i();
                }
                if (com.yunke.helper.task.TaskId.assertTaskId(31)) {
                    com.yunke.helper.task.data.h0.u0(0);
                }
                if (com.yunke.helper.task.TaskId.assertTaskId(67)) {
                    com.yunke.helper.task.data.h0.y0(0);
                }
                if ((com.yunke.helper.task.TaskId.assertTaskId(6)) || ((com.yunke.helper.task.TaskId.assertTaskId(10)) || ((com.yunke.helper.task.TaskId.assertTaskId(8)) || ((com.yunke.helper.task.TaskId.assertTaskId(9)) || (com.yunke.helper.task.TaskId.assertTaskId(67)))))) {
                    if (com.yunke.helper.task.data.h0.X()) {
                        com.yunke.helper.task.data.h0.v0(1);
                    }
                    com.yunke.helper.task.data.o0.L(0);
                    com.yunke.helper.task.data.o0.N(0);
                }
                if ((!com.yunke.helper.task.TaskId.assertTaskId(119)) && (!com.yunke.helper.task.TaskId.assertTaskId(122))) {
                    String v3_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADDRESS_BOOK_LIST_VIEW);
                    if ((v3_1 == null) && (com.yunke.helper.util.g.u(com.yunke.helper.a0.n().p().a()))) {
                        v3_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADDRESS_BOOK_LIST_VIEW_TO);
                    }
                    if (((!com.yunke.helper.task.TaskId.assertTaskId(6)) && ((!com.yunke.helper.task.TaskId.assertTaskId(84)) && ((!com.yunke.helper.task.TaskId.assertTaskId(10)) && ((!com.yunke.helper.task.TaskId.assertTaskId(8)) && ((!com.yunke.helper.task.TaskId.assertTaskId(9)) && ((!com.yunke.helper.task.TaskId.assertTaskId(67)) && ((!com.yunke.helper.task.TaskId.assertTaskId(29)) && (!com.yunke.helper.task.TaskId.assertTaskId(157))))))))) || ((!"1".equals(com.yunke.helper.task.data.h0.r())) || (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CLICK_SEARCH_BOX) == null))) {
                        if ((!com.yunke.helper.task.data.h0.I()) && (v3_1 != null)) {
                            com.yunke.helper.accessibility.n.E1(1);
                            com.yunke.helper.a0.n().p().c0(0);
                            com.yunke.helper.task.data.h0.n0();
                            com.yunke.helper.task.data.h0.o0();
                            com.yunke.util.j.c("wxz", "点击底部 通讯录菜单-----进来需要先到list的最顶部-----为保证顶部 滑一下");
                        }
                        boolean v13_19 = new StringBuilder();
                        v13_19.append("1--taskId=");
                        v13_19.append(com.yunke.helper.task.TaskId.get().mCurrentId);
                        com.yunke.util.j.c("智能清理死粉", v13_19.toString());
                        if (com.yunke.helper.task.data.h0.J()) {
                            com.yunke.util.j.c("智能清理死粉", "3");
                            com.yunke.util.j.c("wxz", "发送消息失败不满足-----------");
                            if ((com.yunke.helper.task.TaskId.assertTaskId(31)) || (com.yunke.helper.task.TaskId.assertTaskId(11))) {
                                com.yunke.helper.task.TaskId.stop();
                                return;
                            }
                        } else {
                            if (com.yunke.helper.task.TaskId.assertTaskId(11)) {
                                com.yunke.helper.task.data.o.P(0);
                            }
                            if (!com.yunke.helper.task.TaskId.assertTaskId(78)) {
                                com.yunke.helper.accessibility.n.E1(1);
                            }
                            com.yunke.helper.w0.g();
                            com.yunke.util.j.c("智能清理死粉", "2");
                            com.yunke.util.j.c("wxz", "开始发送消息-----------");
                            if (!com.yunke.helper.task.TaskId.assertTaskId(6)) {
                                com.yunke.helper.task.data.h0.i();
                                return;
                            } else {
                                com.yunke.helper.task.data.h0.h();
                                return;
                            }
                        }
                    } else {
                        com.yunke.helper.accessibility.n.E1(1);
                        com.yunke.helper.a0.n().p().c0(0);
                        com.yunke.helper.w0.g();
                        com.yunke.helper.task.data.h0.n0();
                        com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.S(v3_1, "标签"));
                        return;
                    }
                } else {
                    com.yunke.util.j.d("-------1111111");
                    com.yunke.helper.w0.h(500);
                    if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CLICK_SEARCH_BOX) == null) {
                        com.yunke.util.j.d("-------22222");
                        if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_BACK_PUSH) != null) {
                            com.yunke.util.j.d("-------5555");
                            this.c("文件传输助手");
                            return;
                        }
                    } else {
                        com.yunke.helper.accessibility.n.E1(0);
                        com.yunke.helper.w0.g();
                        com.yunke.util.j.d("-------33333");
                        if (b3.h.d()) {
                            com.yunke.util.j.d("-------44444");
                            this.c("文件传输助手");
                            return;
                        }
                    }
                }
            } else {
                com.yunke.helper.w0.j();
                com.yunke.helper.accessibility.n.E1(3);
                this.b(this.d());
                return;
            }
        } else {
            com.yunke.helper.w0.i();
            if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CLICK_SEARCH_BOX) != null) {
                com.yunke.helper.accessibility.n.E1(0);
                com.yunke.helper.w0.g();
                b3.h.d();
            }
        }
        return;
    }
}
