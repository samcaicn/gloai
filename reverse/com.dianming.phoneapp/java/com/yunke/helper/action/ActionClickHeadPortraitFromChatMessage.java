package com.yunke.helper.action;
public class ActionClickHeadPortraitFromChatMessage implements com.yunke.helper.action.Action {

    public ActionClickHeadPortraitFromChatMessage()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        if ((!com.yunke.helper.task.TaskId.assertTaskId(100)) || (com.yunke.helper.task.data.k.t())) {
            if (((!com.yunke.helper.task.TaskId.assertTaskId(114)) && (!com.yunke.helper.task.TaskId.assertTaskId(115))) || (!com.yunke.helper.task.data.a0.s())) {
                if ((!com.yunke.helper.task.TaskId.assertTaskId(31)) || (com.yunke.helper.task.data.h0.n())) {
                    if ((!com.yunke.helper.task.TaskId.assertTaskId(11)) || ((com.yunke.helper.task.data.o.n() != 2) || (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.SingleChatInfoUI")))) {
                        android.view.accessibility.AccessibilityNodeInfo v3_15 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONVERSATION_DETAIL_PP_LIST);
                        if (!com.yunke.helper.task.TaskId.assertTaskId(40)) {
                            if (!com.yunke.helper.task.TaskId.assertTaskId(128)) {
                                if ((!com.yunke.helper.task.TaskId.assertTaskId(42)) && (!com.yunke.helper.task.TaskId.assertTaskId(41))) {
                                    if ((!com.yunke.helper.task.TaskId.assertTaskId(54)) || (!com.yunke.helper.task.data.p.a)) {
                                        if ((!com.yunke.helper.task.TaskId.assertTaskId(89)) || (com.yunke.helper.task.data.k.t())) {
                                            com.yunke.helper.accessibility.n.N0(v3_15.getChild(0));
                                            return;
                                        } else {
                                            com.yunke.helper.w0.g();
                                            com.yunke.helper.accessibility.n.L0();
                                            return;
                                        }
                                    } else {
                                        com.yunke.helper.accessibility.n.L0();
                                        return;
                                    }
                                } else {
                                    if (com.yunke.helper.task.data.y0.T()) {
                                        com.yunke.helper.w0.g();
                                        com.yunke.helper.accessibility.n.L0();
                                    }
                                    return;
                                }
                            } else {
                                if ((com.yunke.helper.task.data.g.p()) || (v3_15 == null)) {
                                    com.yunke.helper.accessibility.n.L0();
                                    return;
                                } else {
                                    com.yunke.helper.accessibility.n.N0(v3_15.getChild(0));
                                    return;
                                }
                            }
                        } else {
                            if ((com.yunke.helper.task.data.y0.T()) || (v3_15 == null)) {
                                com.yunke.helper.accessibility.n.L0();
                                return;
                            } else {
                                com.yunke.helper.accessibility.n.N0(v3_15.getChild(0));
                                return;
                            }
                        }
                    } else {
                        com.yunke.helper.accessibility.n.L0();
                        return;
                    }
                } else {
                    com.yunke.helper.accessibility.n.L0();
                    return;
                }
            } else {
                com.yunke.helper.accessibility.n.L0();
                return;
            }
        } else {
            com.yunke.helper.accessibility.n.L0();
            return;
        }
    }
}
