package com.yunke.helper.action;
public class ActionJumpFromGroupConversation2DetailByWindowStateChage implements com.yunke.helper.action.Action {

    public ActionJumpFromGroupConversation2DetailByWindowStateChage()
    {
        return;
    }

    private void b()
    {
        com.yunke.helper.w0.i();
        String v0_1 = com.yunke.rpa.api.By.a.q("TextView").n0("加入群聊").P(-1);
        if (v0_1 != null) {
            if (!v0_1.s()) {
                com.yunke.helper.accessibility.n.Y0(v0_1);
                com.yunke.helper.w0.i();
                String v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NOT_ADDED_POP);
                if (v0_3 != null) {
                    com.yunke.helper.task.TaskId.stop(com.yunke.helper.accessibility.n.g0(v0_3));
                }
            }
            return;
        } else {
            this.b();
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p5)
    {
        if ((!com.yunke.helper.task.TaskId.assertTaskId(116)) || (!com.yunke.helper.task.data.a0.s())) {
            if (!com.yunke.helper.task.TaskId.assertTaskId(147)) {
                boolean v5_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
                long v2_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_FROM_FRIEND);
                if (((v5_6) && ("聊天信息".equals(com.yunke.helper.accessibility.n.f0(v5_6)))) || (v2_2 != 0)) {
                    if ((!com.yunke.helper.task.TaskId.assertTaskId(1)) || (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b.u()))) {
                        boolean v5_14 = new StringBuilder();
                        v5_14.append("--当前群名称是--");
                        v5_14.append(com.yunke.helper.task.data.b.u());
                        com.yunke.util.j.c("群内好友", v5_14.toString());
                        boolean v5_17 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PUBLIC_MORE);
                        if (!v5_17) {
                            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
                        } else {
                            com.yunke.helper.accessibility.n.N0(v5_17);
                            return;
                        }
                    } else {
                        com.yunke.helper.w0.h(1000);
                        com.yunke.util.j.c("群内好友", "--悬浮窗来的，没有群组名称，返回去获取当前登录的微信号--");
                        boolean v5_22 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE);
                        String v1_2 = com.yunke.helper.accessibility.n.g0(v5_22);
                        if ((v5_22) && (!android.text.TextUtils.isEmpty(v1_2))) {
                            com.yunke.helper.task.data.b.P(v1_2.substring(0, v1_2.indexOf("(")));
                            com.yunke.helper.accessibility.n.L0();
                            com.yunke.helper.w0.h(500);
                            if (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.LauncherUI")) {
                                com.yunke.helper.accessibility.n.L0();
                                return;
                            }
                        } else {
                            com.yunke.helper.task.TaskId.stop("获取群组名称失败");
                            return;
                        }
                    }
                }
            } else {
                boolean v5_32 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHAT_LIST);
                if (v5_32) {
                    long v0_0 = (v5_32.getChildCount() - 1);
                    while (v0_0 > 0) {
                        String v1_4 = com.yunke.helper.accessibility.n.N(v5_32.getChild(v0_0), "com.tencent.mm:id/b2z");
                        long v2_0 = com.yunke.helper.accessibility.n.g0(v1_4);
                        if (android.text.TextUtils.isEmpty(v2_0)) {
                            v0_0--;
                        } else {
                            v2_0.lastIndexOf("邀请你加入群聊\"");
                            v2_0.indexOf("\"，");
                            v2_0.substring((v2_0.indexOf("邀请你加入群聊\"") + 9), v2_0.indexOf("\"，"));
                            com.yunke.helper.accessibility.n.V0(v1_4);
                            this.b();
                            return;
                        }
                    }
                }
            }
            return;
        } else {
            com.yunke.helper.w0.i();
            com.yunke.helper.accessibility.n.L0();
            com.yunke.helper.task.data.a0.C(0);
            return;
        }
    }
}
