package com.yunke.helper.action;
public class ActionSelectCollectContent implements com.yunke.helper.action.Action {

    public ActionSelectCollectContent()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p15)
    {
        if ((!com.yunke.helper.task.TaskId.assertTaskId(85)) && (!com.yunke.helper.task.TaskId.assertTaskId(84))) {
            if ((!com.yunke.helper.task.data.h0.J()) && (((!com.yunke.helper.task.TaskId.assertTaskId(63)) && (!com.yunke.helper.task.TaskId.assertTaskId(66))) || (!com.yunke.helper.task.data.w.A()))) {
                com.yunke.helper.accessibility.n.L0();
                return;
            } else {
                int v7 = 1;
                if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.h0.Z())) {
                    com.yunke.util.j.c("ActionSelectCollectContent", "ActionSelectCollectContent--22222");
                    com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.T("搜索"));
                    com.yunke.helper.w0.h(1000);
                    boolean v15_27 = com.yunke.helper.accessibility.n.I("android.widget.EditText");
                    if (!v15_27) {
                        v15_27 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT);
                    }
                    if (!v15_27) {
                        com.yunke.util.j.c("ActionSelectCollectContent", "naskdlasdkljlkasjldlajkd");
                        return;
                    } else {
                        com.yunke.helper.accessibility.n.C1(v15_27, com.yunke.helper.task.data.h0.Z());
                        com.yunke.helper.w0.h(1000);
                        long v11_15 = com.yunke.helper.accessibility.n.I("android.widget.ListView");
                        if (v11_15 == 0) {
                            com.yunke.util.j.c("ActionSelectCollectContent", "nodeList == null");
                            com.yunke.helper.w0.h(1500);
                            v11_15 = com.yunke.helper.accessibility.n.I("android.widget.ListView");
                        }
                        if (v11_15 != 0) {
                            boolean v15_37 = v11_15.getChild((com.yunke.helper.util.g.n(com.yunke.helper.a0.n().p().a()) ^ 1));
                            com.yunke.helper.task.data.h0.l();
                            com.yunke.helper.accessibility.n.N0(v15_37);
                            com.yunke.helper.w0.h(300);
                            com.yunke.helper.accessibility.n.N0(v15_37);
                            com.yunke.util.j.c("ActionSelectCollectContent", "點擊了這裡111");
                            if ((com.yunke.helper.task.TaskId.assertTaskId(63)) || (com.yunke.helper.task.TaskId.assertTaskId(66))) {
                                com.yunke.helper.task.data.w.f();
                            }
                            if ((com.yunke.helper.task.TaskId.assertTaskId(8)) || (com.yunke.helper.task.TaskId.assertTaskId(63))) {
                                com.yunke.helper.w0.h(3000);
                                com.yunke.helper.util.h.i();
                                com.yunke.helper.w0.h(3000);
                                if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.fav.ui.FavSelectUI")) {
                                    com.yunke.util.j.d("ActionSelectCollectContent--还在这个界面，接着等待一会");
                                    com.yunke.helper.w0.h(2000);
                                    return;
                                }
                            }
                        } else {
                            com.yunke.util.j.c("ActionSelectCollectContent", "暂未发现收藏内容");
                            com.yunke.helper.task.TaskId.stop("暂未发现收藏内容");
                            return;
                        }
                    }
                } else {
                    com.yunke.util.j.c("ActionSelectCollectContent", "ActionSelectCollectContent--11111");
                    boolean v15_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_COLLECT_CONTENT_LIST_VIEW);
                    if (v15_5) {
                        if (!com.yunke.helper.util.g.n(com.yunke.helper.a0.n().p().a())) {
                            if (!com.yunke.helper.util.g.m(com.yunke.helper.a0.n().p().a())) {
                                v7 = 3;
                            }
                        } else {
                            v7 = 0;
                        }
                        long v11_9 = new StringBuilder();
                        v11_9.append("index:");
                        v11_9.append(v7);
                        com.yunke.util.j.c("ActionSelectCollectContent", v11_9.toString());
                        long v11_12 = new StringBuilder();
                        v11_12.append("nodeInfosById:");
                        v11_12.append(v15_5.getChildCount());
                        com.yunke.util.j.c("ActionSelectCollectContent", v11_12.toString());
                        boolean v15_7 = v15_5.getChild(v7);
                        com.yunke.helper.task.data.h0.l();
                        com.yunke.helper.accessibility.n.N0(v15_7);
                        com.yunke.util.j.c("ActionSelectCollectContent", "點擊了這裡");
                        if ((com.yunke.helper.task.TaskId.assertTaskId(63)) || (com.yunke.helper.task.TaskId.assertTaskId(66))) {
                            com.yunke.helper.task.data.w.f();
                        }
                        if ((com.yunke.helper.task.TaskId.assertTaskId(8)) || (com.yunke.helper.task.TaskId.assertTaskId(63))) {
                            com.yunke.util.j.c("ActionSelectCollectContent", "hhhhhhhhh:");
                            com.yunke.helper.w0.h(3000);
                            com.yunke.helper.util.h.i();
                            com.yunke.helper.w0.h(3000);
                            if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.fav.ui.FavSelectUI")) {
                                com.yunke.util.j.d("ActionSelectCollectContent--还在这个界面，接着等待一会");
                                com.yunke.helper.w0.h(2000);
                                return;
                            }
                        }
                    }
                }
            }
        } else {
            if (com.yunke.helper.task.data.w.m() != null) {
                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
            }
        }
        return;
    }
}
