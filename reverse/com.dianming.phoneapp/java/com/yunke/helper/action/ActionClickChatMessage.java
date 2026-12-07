package com.yunke.helper.action;
public class ActionClickChatMessage implements com.yunke.helper.action.Action {

    public ActionClickChatMessage()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p6)
    {
        if (!com.yunke.helper.task.TaskId.assertTaskId(58)) {
            if (!com.yunke.helper.task.TaskId.assertTaskId(106)) {
                if (!com.yunke.helper.task.TaskId.assertTaskId(101)) {
                    if (!com.yunke.helper.task.TaskId.assertTaskId(40)) {
                        if (!com.yunke.helper.task.TaskId.assertTaskId(128)) {
                            if (((!com.yunke.helper.task.TaskId.assertTaskId(89)) && (!com.yunke.helper.task.TaskId.assertTaskId(100))) || (com.yunke.helper.task.data.k.t())) {
                                if ((!com.yunke.helper.task.TaskId.assertTaskId(144)) && ((!com.yunke.helper.task.TaskId.assertTaskId(145)) && (!com.yunke.helper.task.TaskId.assertTaskId(146)))) {
                                    com.yunke.helper.w0.g();
                                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
                                    return;
                                } else {
                                    com.yunke.helper.w0.h(1000);
                                    if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.chatting.ChattingUI")) {
                                        if (!com.yunke.helper.task.data.q.s()) {
                                            if (com.yunke.helper.task.TaskId.assertTaskId(146)) {
                                                com.yunke.helper.w0.h(2000);
                                            }
                                            com.yunke.util.j.c("wxz", "ActionClickChatMessage----Nore-----");
                                            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
                                            return;
                                        } else {
                                            com.yunke.util.j.c("wxz", "ActionClickChatMessage----back-----");
                                            com.yunke.helper.accessibility.n.L0();
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                            } else {
                                com.yunke.helper.w0.g();
                                com.yunke.helper.accessibility.n.L0();
                                return;
                            }
                        } else {
                            if (!com.yunke.helper.task.data.g.p()) {
                                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
                                return;
                            } else {
                                com.yunke.helper.w0.g();
                                com.yunke.helper.accessibility.n.L0();
                                return;
                            }
                        }
                    } else {
                        if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.y0.p())) {
                            if (!com.yunke.helper.task.data.y0.T()) {
                                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
                                return;
                            } else {
                                com.yunke.helper.w0.g();
                                if ((com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.chatting.ChattingUI")) || (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.fts.ui.FTSMainUI"))) {
                                    com.yunke.helper.w0.h(200);
                                    com.yunke.helper.accessibility.n.L0();
                                    return;
                                }
                            }
                        } else {
                            return;
                        }
                    }
                } else {
                    String v6_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SWITCH_KEYBOARD);
                    if ((v6_4 != null) && ("切换到按住说话".equals(com.yunke.helper.accessibility.n.f0(v6_4)))) {
                        com.yunke.helper.accessibility.n.N0(v6_4);
                        com.yunke.helper.w0.j();
                        return;
                    }
                }
                return;
            } else {
                com.yunke.helper.w0.i();
                String v6_7 = new StringBuilder();
                v6_7.append("添加文件传输助手完毕，请手动返回到");
                v6_7.append(com.blankj.utilcode.util.h.l());
                v6_7.append("继续发红包");
                com.yunke.helper.task.TaskId.stop(v6_7.toString());
                return;
            }
        } else {
            com.yunke.helper.w0.h(1000);
            com.yunke.util.j.c("wxz", "点击错了，返回出去");
            com.yunke.helper.accessibility.n.L0();
            return;
        }
    }
}
