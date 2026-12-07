package com.yunke.helper.action;
public class ActionClickPlusAdd implements com.yunke.helper.action.Action {

    public ActionClickPlusAdd()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p10)
    {
        com.yunke.util.j.a("测试日志页面", "ActionClickPlusAdd");
        if (com.yunke.helper.task.TaskId.assertTaskId(85)) {
            com.yunke.helper.a0.n().p().c0(com.yunke.helper.task.data.n.g());
            String v0_9 = com.yunke.helper.task.data.w.r();
            if ((v0_9 != null) && (!v0_9.isEmpty())) {
                com.yunke.helper.action.WechatCurrentActivity v10_7 = ((com.yunke.helper.task.data.VoiceCollectEntity) v0_9.get(0));
                com.yunke.helper.a0.n().p().p(com.yunke.helper.a0.n().p().a(), v10_7.getPath(), v10_7.getTitle(), v10_7.getDesc(), v10_7.getUrl());
                v0_9.remove(0);
                return;
            }
        }
        if (!com.yunke.helper.task.TaskId.assertTaskId(17)) {
            com.yunke.helper.task.data.o0.L(0);
            com.yunke.helper.task.data.o0.N(0);
        }
        if (com.yunke.helper.task.TaskId.assertTaskId(66)) {
            com.yunke.helper.a0.n().p().c0(0);
            com.yunke.helper.task.data.h0.y0(0);
        }
        if (!com.yunke.helper.task.TaskId.assertTaskId(146)) {
            if ((com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.LauncherUI")) && (android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.d()))) {
                int v2_16 = com.yunke.helper.util.h.r();
                if (!android.text.TextUtils.isEmpty(v2_16)) {
                    com.yunke.common.utils.b0.s("key_current_login_wxid", v2_16);
                    com.yunke.helper.w0.h(500);
                    com.yunke.helper.accessibility.n.E1(0);
                    com.yunke.helper.w0.h(1000);
                } else {
                    com.yunke.helper.task.TaskId.stop("当前微信号获取失败");
                    return;
                }
            }
            com.yunke.helper.task.data.w.z();
            if (com.yunke.helper.task.data.w.z()) {
                if ((com.yunke.helper.task.TaskId.assertTaskId(5)) || ((com.yunke.helper.task.TaskId.assertTaskId(158)) || ((com.yunke.helper.task.TaskId.assertTaskId(85)) || ((com.yunke.helper.task.TaskId.assertTaskId(63)) || (com.yunke.helper.task.TaskId.assertTaskId(62)))))) {
                    com.yunke.helper.task.data.o0.K(1);
                }
                if (android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.d())) {
                    com.yunke.helper.action.WechatCurrentActivity v10_16 = com.yunke.helper.util.h.r();
                    if (!android.text.TextUtils.isEmpty(v10_16)) {
                        com.yunke.common.utils.b0.s("key_current_login_wxid", v10_16);
                        com.yunke.helper.w0.h(500);
                    } else {
                        com.yunke.helper.task.TaskId.stop("当前微信号获取失败");
                        return;
                    }
                }
                if (com.yunke.helper.task.TaskId.assertTaskId(17)) {
                    com.yunke.helper.w0.g();
                    com.yunke.helper.accessibility.n.E1(1);
                    com.yunke.helper.w0.i();
                    com.yunke.helper.action.WechatCurrentActivity v10_3 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_STEP_RELATIVE_LAYOUT);
                    if ((v10_3 != null) && (!v10_3.isEmpty())) {
                        com.yunke.helper.action.WechatCurrentActivity v10_4 = v10_3.iterator();
                        while (v10_4.hasNext()) {
                            String v0_6 = com.yunke.helper.accessibility.n.S(((android.view.accessibility.AccessibilityNodeInfo) v10_4.next()), "群聊");
                            if (v0_6 != null) {
                                com.yunke.helper.accessibility.n.N0(v0_6);
                                com.yunke.helper.w0.h(800);
                                com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.ui.contact.ChatroomContactUI");
                                return;
                            }
                        }
                    }
                }
                com.yunke.helper.task.TaskId.stop();
                return;
            } else {
                com.yunke.helper.accessibility.n.E1(0);
                com.yunke.helper.w0.g();
                b3.h.c(0);
                return;
            }
        } else {
            com.yunke.helper.w0.h(500);
            b3.h.a();
            return;
        }
    }
}
