package com.yunke.helper.action;
public class ActionAddFirendFailForToastBlackYou implements com.yunke.helper.action.Action {

    public ActionAddFirendFailForToastBlackYou()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p17)
    {
        if ((com.yunke.helper.task.TaskId.get().mCurrentId > 0) && ((p17.getText() != null) && (!p17.getText().isEmpty()))) {
            boolean v0_13 = new StringBuilder();
            v0_13.append("---------ActionAddFirendFailForToastBlackYou----Toast ");
            v0_13.append(((CharSequence) p17.getText().get(0)).toString());
            com.yunke.util.j.c("wxz", v0_13.toString());
            if (com.yunke.helper.task.TaskId.assertTaskId(91)) {
                com.yunke.helper.a0.n().p().u0(((CharSequence) p17.getText().get(0)).toString());
            }
        }
        if (((!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.ContactInfoUI")) && (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI"))) || ((p17.getText() == null) || (p17.getText().isEmpty()))) {
            if ((!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.masssend.ui.MassSendMsgUI")) || ((p17.getText() == null) || (p17.getText().isEmpty()))) {
                if ((!com.yunke.helper.task.TaskId.assertTaskId(40)) || ((p17.getText() == null) || (p17.getText().isEmpty()))) {
                    boolean v0_52 = ((CharSequence) p17.getText().get(0)).toString();
                    String v1_13 = new StringBuilder();
                    v1_13.append("---------ActionAddFirendFailForToastBlackYou加微信  未知Toast ");
                    v1_13.append(v0_52);
                    com.yunke.util.j.c("wxz", v1_13.toString());
                    return;
                } else {
                    if (((CharSequence) p17.getText().get(0)).toString().contains("下载原图失败")) {
                        com.yunke.helper.task.data.y0.z0(0);
                        com.yunke.helper.accessibility.n.L0();
                    }
                }
            } else {
                boolean v0_10 = ((CharSequence) p17.getText().get(0)).toString();
                if (((v0_10.contains("根据相关法律法规和政策，你的消息未能发送")) || (v0_10.contains("操作太频繁，请稍后再试"))) && (com.yunke.helper.task.TaskId.assertTaskId(4))) {
                    com.yunke.helper.a0.n().p().C(com.yunke.helper.task.TaskId.get().mCurrentId, com.yunke.helper.task.TaskId.get().mTaskKey, v0_10);
                    com.yunke.helper.task.TaskId.stop(4, v0_10);
                    return;
                }
            }
        } else {
            String v4_5 = ((CharSequence) p17.getText().get(0)).toString();
            if (com.yunke.helper.task.TaskId.assertTaskId(111)) {
                com.yunke.helper.a0.n().p().u0(v4_5);
            }
            String v7_4 = new StringBuilder();
            v7_4.append("---------ActionAddFirendFailForToastBlackYou加微信  微信Toast ");
            v7_4.append(v4_5);
            com.yunke.util.j.c("wxz", v7_4.toString());
            if ((!v4_5.contains("添加联系人失败")) && ((!v4_5.contains("操作过于频繁")) && ((!v4_5.contains("你回复太快了，请休息一下稍后再试")) && ((!v4_5.contains("对方帐号异常，无法添加朋友。")) && ((!v4_5.contains("由于对方的隐私设置")) && ((!v4_5.contains("发送失败")) && ((!v4_5.contains("对方被加好友过于频繁，请稍后再试。")) && ((!v4_5.contains("对方被添加为朋友过于频繁")) && ((!v4_5.contains("发送失败。")) && ((!v4_5.contains("被搜帐号状态异常，无法显示")) && ((!v4_5.contains("微信：对方帐号违反了《微信个人帐号使用规范》，无法添加朋友，可引导对方查看微信团队消息了解详情。")) && (!v4_5.contains("对方账号违反了"))))))))))))) {
                if (v4_5.contains("你的账号暂时无法")) {
                    com.yunke.helper.task.TaskId.stop(v4_5);
                    return;
                }
            } else {
                if (!com.yunke.helper.task.TaskId.assertTaskId(1)) {
                    if ((!com.yunke.helper.task.TaskId.assertTaskId(2)) && (!com.yunke.helper.task.TaskId.assertTaskId(16))) {
                        if ((!com.yunke.helper.task.TaskId.assertTaskId(58)) && ((!com.yunke.helper.task.TaskId.assertTaskId(91)) && ((!com.yunke.helper.task.TaskId.assertTaskId(111)) && (!com.yunke.helper.task.TaskId.assertTaskId(113))))) {
                            if (!com.yunke.helper.task.TaskId.assertTaskId(127)) {
                                if (!com.yunke.helper.task.TaskId.assertTaskId(133)) {
                                    if (!com.yunke.helper.task.TaskId.assertTaskId(125)) {
                                        if (!com.yunke.helper.task.TaskId.assertTaskId(143)) {
                                            if (!com.yunke.helper.task.TaskId.assertTaskId(149)) {
                                                if (com.yunke.helper.task.TaskId.assertTaskId(156)) {
                                                    if (!v4_5.contains("操作过于频繁")) {
                                                        if (com.yunke.helper.task.TaskId.get().mTaskKey != null) {
                                                            com.yunke.helper.a0.n().p().d(com.yunke.helper.task.TaskId.get().mTaskKey, "5", com.yunke.helper.task.data.g0.f(), com.yunke.helper.task.data.g0.h());
                                                        }
                                                        com.yunke.helper.task.TaskId.stop();
                                                    } else {
                                                        com.yunke.helper.task.TaskId.stop("操作过于频繁，请稍后再试");
                                                    }
                                                }
                                            } else {
                                                com.yunke.helper.task.data.m.a();
                                                com.yunke.helper.task.data.m.p();
                                                com.yunke.helper.task.data.n.q();
                                                com.yunke.helper.accessibility.n.L0();
                                                if (v4_5.contains("操作过于频繁")) {
                                                    com.yunke.helper.task.TaskId.stop("操作过于频繁，请稍后再试");
                                                }
                                            }
                                        } else {
                                            com.yunke.helper.task.data.v.b();
                                            com.yunke.helper.task.data.n.q();
                                            com.yunke.helper.accessibility.n.L0();
                                            if (v4_5.contains("操作过于频繁")) {
                                                com.yunke.helper.task.TaskId.stop("操作过于频繁，请稍后再试");
                                            }
                                        }
                                    } else {
                                        com.yunke.helper.accessibility.n.L0();
                                        com.yunke.helper.task.TaskId.stop();
                                    }
                                }
                            } else {
                                if (com.yunke.helper.task.TaskId.get().mTaskKey != null) {
                                    com.yunke.helper.a0.n().p().l(com.yunke.helper.task.TaskId.get().mTaskKey, com.yunke.helper.task.data.v0.i(), "5", 0, com.yunke.helper.task.data.v0.l(), "");
                                }
                            }
                        } else {
                            if (com.yunke.helper.task.TaskId.assertTaskId(58)) {
                                com.yunke.util.j.d("----ActionAddFirendFailForToastBlackYou---AddFriendBySearchTaskMem.getCurrent(false)");
                                com.yunke.helper.task.data.a.j(0);
                                if (v4_5.contains("操作过于频繁")) {
                                    com.yunke.helper.accessibility.n.L0();
                                    com.yunke.helper.task.TaskId.get().mBreak = 1;
                                    com.yunke.helper.task.TaskId.get().mTaskWaiting = 0;
                                    com.yunke.helper.task.TaskId.stop("操作过于频繁，请稍后再试");
                                    return;
                                }
                            }
                            if (com.yunke.helper.task.data.a.b != null) {
                                com.yunke.helper.a0.n().p().V(com.yunke.helper.task.TaskId.get().mTaskKey, com.yunke.helper.task.data.a.b.getAddFriendId(), com.yunke.helper.task.data.a.b.getFriendKey(), com.yunke.helper.task.data.a.b.getSecurityFriendKey(), "5", com.yunke.helper.task.data.a.p().isEmpty(), "", com.yunke.common.utils.b0.d());
                            }
                            com.yunke.helper.task.data.a.f();
                        }
                    } else {
                        com.yunke.helper.task.data.k.g();
                    }
                } else {
                    com.yunke.helper.task.data.b.h();
                }
                com.yunke.helper.accessibility.n.L0();
                if ((com.yunke.helper.task.TaskId.assertTaskId(91)) || (com.yunke.helper.task.TaskId.assertTaskId(111))) {
                    if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI")) {
                        com.yunke.util.j.d("---WechatCurrentActivity.isCurrentActivity(UI_ADD_FRIEND_VERIFY_APPLY)");
                        com.yunke.helper.accessibility.n.L0();
                        com.yunke.helper.w0.h(1000);
                    }
                    if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.ContactInfoUI")) {
                        com.yunke.util.j.d("---WechatCurrentActivity.isCurrentActivity(UI_CONTACT_INFO)");
                        com.yunke.helper.accessibility.n.L0();
                        com.yunke.helper.w0.h(1000);
                    }
                    com.yunke.util.j.d("---先判断有没有取消按钮");
                    boolean v0_27 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_BACK_PUSH);
                    if (!v0_27) {
                        com.yunke.helper.accessibility.n.L0();
                        if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_HOME_MAIN_BOTTOM) == null) {
                            com.yunke.helper.accessibility.n.L0();
                            if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mmsssssssssssss")) {
                                com.yunke.util.j.d("----WechatCurrentActivity.isCurrentActivity(UI_ADD_FRIEND_LAUNCHER_UI)22222");
                                com.yunke.helper.accessibility.n.L0();
                                com.yunke.helper.w0.h(1000);
                            }
                            if (com.yunke.helper.task.TaskId.assertTaskId(111)) {
                                com.yunke.helper.task.TaskId.stop();
                            }
                        }
                    } else {
                        com.yunke.helper.accessibility.n.d1(v0_27);
                        com.yunke.helper.w0.g();
                        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mmsssssssssssss")) {
                            com.yunke.util.j.d("----WechatCurrentActivity.isCurrentActivity(UI_ADD_FRIEND_LAUNCHER_UI)");
                            com.yunke.helper.accessibility.n.L0();
                            com.yunke.helper.w0.h(1000);
                        }
                        if (com.yunke.helper.task.TaskId.assertTaskId(111)) {
                            com.yunke.helper.task.TaskId.stop();
                        }
                    }
                }
                com.yunke.helper.w0.g();
                if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI")) {
                    com.yunke.helper.accessibility.n.L0();
                    return;
                }
            }
        }
        return;
    }
}
