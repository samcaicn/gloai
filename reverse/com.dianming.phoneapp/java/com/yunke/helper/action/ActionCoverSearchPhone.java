package com.yunke.helper.action;
 class ActionCoverSearchPhone implements com.yunke.helper.action.Action {

    ActionCoverSearchPhone()
    {
        return;
    }

    private void b()
    {
        com.yunke.helper.accessibility.n.L0();
        if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_HOME_MAIN_BOTTOM) == null) {
            com.yunke.helper.accessibility.n.L0();
        }
        return;
    }

    private static void c()
    {
        if (b3.h.c(1)) {
            com.yunke.helper.w0.j();
            b3.a.b();
            int v1_1 = com.yunke.helper.task.data.v.i();
            if ((android.text.TextUtils.isEmpty(v1_1)) || ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (com.yunke.helper.task.data.v.c() < 0))) {
                com.yunke.helper.task.data.v.C(1);
                com.yunke.helper.task.TaskId.stop();
            } else {
                java.util.Date v2_8 = com.yunke.helper.task.data.v.h();
                if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                    com.yunke.helper.a0.n().p().Q(String.valueOf((v2_8 / 1000)));
                }
                com.yunke.helper.w0.h(((long) v2_8));
                if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                    com.yunke.helper.a0.n().p().Q(0);
                }
                java.util.Date v2_14 = b3.a.d();
                if ((v2_14 != null) && (com.yunke.helper.task.TaskId.get().mCurrentId > 0)) {
                    String v3_10 = new StringBuilder();
                    v3_10.append("手动input   ");
                    v3_10.append(v1_1);
                    com.yunke.util.j.c("wxz", v3_10.toString());
                    com.yunke.helper.accessibility.n.C1(v2_14, v1_1);
                    com.yunke.helper.task.data.n.b();
                    com.yunke.helper.w0.j();
                    java.util.Date v2_15 = b3.a.e();
                    if (v2_15 == null) {
                        com.yunke.util.j.c("wxz", "手动input 异常下一个");
                        if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                            com.yunke.helper.action.ActionCoverSearchPhone.c();
                            return;
                        }
                    } else {
                        if (com.yunke.helper.o0.b(com.yunke.common.utils.b0.d())) {
                            com.yunke.helper.accessibility.n.N0(v2_15);
                            java.util.Date v2_16 = b3.a.c();
                            if (v2_16 <= null) {
                                if (v2_16 != -1) {
                                    b3.a.a();
                                    return;
                                } else {
                                    com.yunke.helper.task.TaskId.get().mBreak = 1;
                                    com.yunke.helper.task.TaskId.get().mTaskWaiting = 0;
                                    com.yunke.helper.task.TaskId.stop("操作过于频繁，请稍后再试");
                                    return;
                                }
                            } else {
                                com.yunke.helper.task.data.v.u();
                                com.yunke.helper.task.data.n.q();
                                com.yunke.helper.w0.i();
                                com.yunke.repository.db.AppDB.Companion.get(com.yunke.helper.a0.n().p().a()).getInputAddDao().inputAddPersonQueryState(2, new java.util.Date(), com.yunke.common.i.d().getUserId(), v1_1);
                                String v0_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
                                if (v0_5 != null) {
                                    com.yunke.helper.accessibility.n.N0(v0_5);
                                }
                                com.yunke.helper.w0.g();
                                if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                                    com.yunke.helper.action.ActionCoverSearchPhone.c();
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    private static void d()
    {
        if (b3.h.c(1)) {
            com.yunke.helper.w0.j();
            b3.a.b();
            int v1_5 = com.yunke.helper.task.data.m.c();
            if ((!com.yunke.helper.task.data.n.p()) || (v1_5 == 0)) {
                com.yunke.helper.task.TaskId.stop();
            } else {
                int v1_0 = v1_5.getPhone();
                if (android.text.TextUtils.isEmpty(v1_0)) {
                    com.yunke.helper.action.ActionCoverSearchPhone.d();
                    return;
                } else {
                    com.yunke.helper.action.ActionCoverSearchPhone.h(com.yunke.helper.task.data.j0.a());
                    java.util.Date v2_2 = b3.a.d();
                    if ((v2_2 != null) && (com.yunke.helper.task.TaskId.get().mCurrentId > 0)) {
                        int v3_3 = new StringBuilder();
                        v3_3.append("手动input   ");
                        v3_3.append(v1_0);
                        com.yunke.util.j.c("wxz", v3_3.toString());
                        com.yunke.helper.accessibility.n.C1(v2_2, v1_0);
                        com.yunke.helper.task.data.n.b();
                        com.yunke.helper.w0.j();
                        java.util.Date v2_3 = b3.a.e();
                        if (v2_3 == null) {
                            com.yunke.util.j.c("wxz", "手动input 异常下一个");
                            com.yunke.helper.action.ActionCoverSearchPhone.d();
                            return;
                        } else {
                            if (com.yunke.helper.o0.b(com.yunke.common.utils.b0.d())) {
                                com.yunke.helper.accessibility.n.N0(v2_3);
                                java.util.Date v2_4 = b3.a.c();
                                if (v2_4 <= null) {
                                    if (v2_4 != -1) {
                                        b3.a.a();
                                        return;
                                    } else {
                                        com.yunke.helper.task.TaskId.get().mBreak = 1;
                                        com.yunke.helper.task.TaskId.get().mTaskWaiting = 0;
                                        com.yunke.helper.task.TaskId.stop("操作过于频繁，请稍后再试");
                                        return;
                                    }
                                } else {
                                    com.yunke.helper.task.data.n.q();
                                    com.yunke.helper.w0.i();
                                    com.yunke.repository.db.AppDB.Companion.get(com.yunke.helper.a0.n().p().a()).getPhoneAddressBookDao().phoneAddressBookQueryUpdate(2, v1_0, new java.util.Date());
                                    String v0_8 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
                                    if (v0_8 != null) {
                                        com.yunke.helper.accessibility.n.N0(v0_8);
                                    }
                                    com.yunke.helper.w0.g();
                                    if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                                        com.yunke.helper.action.ActionCoverSearchPhone.d();
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    private void e()
    {
        if (!b3.h.e(1)) {
            com.yunke.util.j.c("wxz", "-----到达搜索界面失败");
            return;
        } else {
            com.yunke.helper.w0.j();
            b3.a.b();
            String v1_0 = b3.a.d();
            if (v1_0 == null) {
                com.yunke.util.j.c("wxz", "-----遮挡加微信---getEditNodeInfo==null");
            }
            if (com.yunke.helper.task.TaskId.assertTaskId(113)) {
                com.yunke.helper.task.data.a.e0(0);
            }
            if (com.yunke.helper.task.data.a.y()) {
                com.yunke.util.j.c("wxz", "-----???????");
                com.yunke.helper.task.data.a.j(0);
                com.yunke.helper.task.data.a.f();
                if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                    com.yunke.util.j.c("wxz", "-----0000000---失败了直接下一个吧，记录一下");
                    this.e();
                }
            } else {
                int v4_5 = com.yunke.helper.task.data.a.e();
                if ((v4_5 == 0) || (android.text.TextUtils.isEmpty(v4_5.getFriendKey()))) {
                    if (com.yunke.helper.task.TaskId.assertTaskId(91)) {
                        com.yunke.helper.task.data.a.c0(1);
                    }
                    if (com.yunke.helper.task.data.a.c()) {
                        com.yunke.helper.accessibility.n.d1(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_BACK_PUSH));
                        com.yunke.helper.task.TaskId.stop();
                        return;
                    }
                } else {
                    com.yunke.helper.accessibility.n.C1(v1_0, v4_5.getFriendKey());
                    String v1_9 = new StringBuilder();
                    v1_9.append("-----遮挡加微信 输入的手机号：");
                    v1_9.append(v4_5.getFriendKey());
                    com.yunke.util.j.c("wxz", v1_9.toString());
                    v4_5.getFriendKey();
                    com.yunke.helper.w0.j();
                    String v1_11 = b3.a.e();
                    if (v1_11 == null) {
                        com.yunke.util.j.c("wxz", "-----遮挡加微信---输入手机号后找不到输入框。");
                        if (com.yunke.helper.task.data.a.b != null) {
                            com.blankj.utilcode.util.ToastUtils.V("搜索异常，跳过该号码");
                        }
                        com.yunke.helper.task.data.a.f();
                        if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                            this.e();
                            return;
                        }
                    } else {
                        if (com.yunke.helper.o0.b(com.yunke.common.utils.b0.d())) {
                            com.yunke.util.j.c("wxz", "-遮挡加微信---找到了输入手机号后的输入框");
                            com.yunke.helper.accessibility.n.d1(v1_11);
                            String v1_12 = b3.a.c();
                            int v4_10 = new StringBuilder();
                            v4_10.append("-----ss1Dia：");
                            v4_10.append(v1_12);
                            com.yunke.util.j.c("wxz", v4_10.toString());
                            if (v1_12 != -1) {
                                if (v1_12 <= null) {
                                    if ((!b3.a.a()) && (com.yunke.helper.task.TaskId.assertTaskId(111))) {
                                        com.yunke.util.j.c("wxz", "-----遮挡加微信 遮挡的时候判断不了界面不点击弹窗");
                                        if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NOT_ADDED_POP) != null) {
                                            com.yunke.util.j.c("wxz", "-----遮挡加微信 遮挡的时候判断不了   弹窗存在存在");
                                            com.yunke.helper.accessibility.n.d1(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON));
                                            com.yunke.helper.w0.i();
                                            String v0_10 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_BACK_PUSH);
                                            if (v0_10 == null) {
                                                com.yunke.util.j.c("wxz", "-----遮挡加微信 遮挡的时候判断不了   不点击返回按钮  系统的返回，然后停止");
                                                com.yunke.helper.accessibility.n.L0();
                                                if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_HOME_MAIN_BOTTOM) == null) {
                                                    com.yunke.helper.accessibility.n.L0();
                                                    com.yunke.helper.task.TaskId.stop();
                                                    return;
                                                }
                                            } else {
                                                com.yunke.util.j.c("wxz", "-----遮挡加微信 遮挡的时候判断不了   点击返回按钮");
                                                com.yunke.helper.accessibility.n.d1(v0_10);
                                                com.yunke.helper.w0.g();
                                                com.yunke.helper.task.TaskId.stop();
                                                return;
                                            }
                                        }
                                    }
                                } else {
                                    if (v1_12 != 1) {
                                        if (v1_12 == 2) {
                                            if (com.yunke.helper.task.TaskId.assertTaskId(91)) {
                                                com.yunke.helper.a0.n().p().u0("被添加账号异常。");
                                            }
                                            if (com.yunke.helper.task.data.a.b != null) {
                                                com.yunke.helper.a0.n().p().V(com.yunke.helper.task.TaskId.get().mTaskKey, com.yunke.helper.task.data.a.b.getAddFriendId(), com.yunke.helper.task.data.a.b.getFriendKey(), com.yunke.helper.task.data.a.b.getSecurityFriendKey(), "5", com.yunke.helper.task.data.a.p().isEmpty(), "", com.yunke.common.utils.b0.d());
                                            }
                                        }
                                    } else {
                                        if (com.yunke.helper.task.TaskId.assertTaskId(91)) {
                                            com.yunke.helper.a0.n().p().u0("用户不存在。");
                                        }
                                        if (com.yunke.helper.task.data.a.b != null) {
                                            com.yunke.helper.a0.n().p().V(com.yunke.helper.task.TaskId.get().mTaskKey, com.yunke.helper.task.data.a.b.getAddFriendId(), com.yunke.helper.task.data.a.b.getFriendKey(), com.yunke.helper.task.data.a.b.getSecurityFriendKey(), "1", com.yunke.helper.task.data.a.p().isEmpty(), "", com.yunke.common.utils.b0.d());
                                        }
                                    }
                                    if (com.yunke.helper.task.TaskId.assertTaskId(111)) {
                                        com.yunke.helper.a0.n().p().u0("被添加账号异常");
                                    }
                                    com.yunke.helper.task.data.a.f();
                                    String v0_39 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
                                    if (v0_39 != null) {
                                        com.yunke.helper.accessibility.n.d1(v0_39);
                                    }
                                    if (!com.yunke.helper.task.TaskId.assertTaskId(113)) {
                                        String v0_43 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_BACK_PUSH);
                                        if (v0_43 == null) {
                                            this.b();
                                            return;
                                        } else {
                                            com.yunke.helper.accessibility.n.d1(v0_43);
                                            com.yunke.helper.w0.h(500);
                                            if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mmsssssssssssss")) {
                                                com.yunke.util.j.d("--cjdddd(UI_ADD_FRIEND_LAUNCHER_UI)");
                                                com.yunke.helper.accessibility.n.L0();
                                                return;
                                            }
                                        }
                                    } else {
                                        com.yunke.helper.w0.g();
                                        if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                                            this.e();
                                            return;
                                        }
                                    }
                                }
                            } else {
                                com.yunke.util.j.c("wxz", "-----走到这里肯定有问题，频繁或者出异常了,直接结束啊啊啊");
                                com.yunke.helper.task.data.a.f();
                                if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                                    String v0_54 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_BACK_PUSH);
                                    if (v0_54 == null) {
                                        this.b();
                                    } else {
                                        com.yunke.helper.accessibility.n.d1(v0_54);
                                        com.yunke.helper.w0.h(1000);
                                        com.yunke.helper.accessibility.n.L0();
                                    }
                                    if (!com.yunke.helper.task.TaskId.assertTaskId(91)) {
                                        com.yunke.helper.task.TaskId.stop("操作过于频繁，请稍后再试。");
                                        return;
                                    } else {
                                        com.yunke.helper.a0.n().p().u0("操作过于频繁，请稍后再试。");
                                        this.e();
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return;
        }
    }

    private static void f(String p4)
    {
        if (b3.h.c(1)) {
            com.yunke.helper.w0.j();
            b3.a.b();
            int v1_6 = com.yunke.helper.task.data.g0.a();
            if (android.text.TextUtils.isEmpty(v1_6)) {
                if (com.yunke.helper.task.data.g0.c() > 0) {
                    com.yunke.helper.action.ActionCoverSearchPhone.f(p4);
                } else {
                    com.yunke.helper.a0.n().p().d(com.yunke.helper.task.TaskId.get().mTaskKey, p4, com.yunke.helper.task.data.g0.f(), com.yunke.helper.task.data.g0.h());
                    com.yunke.helper.accessibility.n.L0();
                    com.yunke.helper.task.TaskId.stop();
                    return;
                }
            } else {
                String v4_1 = b3.a.d();
                if ((v4_1 != null) && (com.yunke.helper.task.TaskId.get().mCurrentId > 0)) {
                    String v2_4 = new StringBuilder();
                    v2_4.append("手动inputId   ");
                    v2_4.append(v1_6);
                    com.yunke.util.j.c("wxz", v2_4.toString());
                    com.yunke.helper.accessibility.n.C1(v4_1, v1_6);
                    com.yunke.helper.w0.j();
                    String v4_2 = b3.a.e();
                    if ((v4_2 != null) && (com.yunke.helper.o0.b(com.yunke.common.utils.b0.d()))) {
                        com.yunke.helper.accessibility.n.N0(v4_2);
                        String v4_3 = b3.a.c();
                        if (v4_3 <= null) {
                            if (v4_3 != -1) {
                                b3.a.a();
                            } else {
                                com.yunke.helper.task.TaskId.get().mBreak = 1;
                                com.yunke.helper.task.TaskId.get().mTaskWaiting = 0;
                                com.yunke.helper.task.TaskId.stop("操作过于频繁，请稍后再试");
                                return;
                            }
                        } else {
                            com.yunke.helper.w0.g();
                            if (com.yunke.helper.task.TaskId.get().mCurrentId <= 0) {
                                return;
                            } else {
                                String v4_7;
                                if (v4_3 != 1) {
                                    v4_7 = "1";
                                } else {
                                    v4_7 = "2";
                                }
                                com.yunke.helper.action.ActionCoverSearchPhone.f(v4_7);
                                return;
                            }
                        }
                    }
                }
                return;
            }
        }
        return;
    }

    private void g()
    {
        if (com.yunke.helper.task.TaskId.get().mCurrentId < 0) {
            com.yunke.util.j.c("wxz", "-----0000000---shouyeshibia");
            com.yunke.helper.task.TaskId.stop();
            return;
        } else {
            if (!b3.h.e(1)) {
                com.yunke.util.j.c("wxz", "-----0000000---到达首页失败");
                return;
            } else {
                com.yunke.helper.w0.j();
                b3.a.b();
                com.yunke.helper.w0.h(500);
                if (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.chatting.ChattingUI")) {
                    com.yunke.helper.task.data.b.N(0);
                    com.yunke.helper.task.data.a.e0(0);
                    com.yunke.helper.a0$i v5_2 = b3.a.d();
                    if (com.yunke.helper.task.data.a.y()) {
                        com.yunke.util.j.c("wxz", "-----0000000---AddFriendBySearchTaskMem.isAvalible()");
                        com.yunke.helper.task.data.a.j(0);
                        com.yunke.helper.task.data.a.f();
                        if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                            com.yunke.util.j.c("wxz", "-----0000000---失败了直接下一个吧，记录一下");
                            this.g();
                        }
                    } else {
                        String v6_3 = com.yunke.helper.task.data.a.j(1);
                        if ((v6_3 == null) || (android.text.TextUtils.isEmpty(v6_3.getFriendKey()))) {
                            com.yunke.util.j.c("wxz", "-----0000000---没东西了，停止了哦");
                            com.yunke.helper.accessibility.n.f1(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_BACK_PUSH);
                            com.yunke.helper.task.TaskId.stop();
                            return;
                        } else {
                            if (!com.yunke.helper.task.data.a.D()) {
                                int v2_9 = com.yunke.helper.task.data.a.r();
                                if ((com.yunke.helper.task.TaskId.get().mCurrentId > 0) && (v2_9 > 50)) {
                                    com.yunke.helper.a0.n().p().Q(String.valueOf(com.yunke.helper.task.data.a.i()));
                                }
                                int v3_8 = new StringBuilder();
                                v3_8.append("当前休息时间--------");
                                v3_8.append(v2_9);
                                com.yunke.util.j.c("wxz", v3_8.toString());
                                com.yunke.helper.w0.h(((long) v2_9));
                                if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                                    com.yunke.helper.a0.n().p().Q(0);
                                }
                            } else {
                                com.yunke.helper.w0.h(500);
                                com.yunke.helper.task.data.a.h0(0);
                            }
                            com.yunke.helper.accessibility.n.C1(v5_2, v6_3.getFriendKey());
                            int v2_2 = new StringBuilder();
                            v2_2.append("-----11加微信 输入的手机号：");
                            v2_2.append(v6_3.getFriendKey());
                            com.yunke.util.j.c("wxz", v2_2.toString());
                            v6_3.getFriendKey();
                            com.yunke.helper.w0.j();
                            com.yunke.helper.task.TaskId v1_0 = b3.a.e();
                            if (v1_0 == null) {
                                com.yunke.util.j.d("----ActionCoverSearchPhone---AddFriendBySearchTaskMem.getCurrent(false)--22222");
                                com.yunke.helper.task.data.a.j(0);
                                com.yunke.helper.task.data.a.f();
                                if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                                    this.g();
                                    return;
                                }
                            } else {
                                if (com.yunke.helper.o0.b(com.yunke.common.utils.b0.d())) {
                                    com.yunke.helper.accessibility.n.d1(v1_0);
                                    com.yunke.helper.task.TaskId v1_1 = b3.a.c();
                                    if (v1_1 <= null) {
                                        if (v1_1 != -1) {
                                            b3.a.a();
                                            return;
                                        } else {
                                            com.yunke.helper.task.TaskId.get().mBreak = 1;
                                            com.yunke.helper.task.TaskId.get().mTaskWaiting = 0;
                                            com.yunke.helper.task.TaskId.stop("操作过于频繁，请稍后再试");
                                            return;
                                        }
                                    } else {
                                        if (v1_1 != 1) {
                                            if ((v1_1 == 2) && (com.yunke.helper.task.data.a.b != null)) {
                                                com.yunke.helper.a0.n().p().V(com.yunke.helper.task.TaskId.get().mTaskKey, com.yunke.helper.task.data.a.b.getAddFriendId(), com.yunke.helper.task.data.a.b.getFriendKey(), com.yunke.helper.task.data.a.b.getSecurityFriendKey(), "5", com.yunke.helper.task.data.a.p().isEmpty(), "", com.yunke.common.utils.b0.d());
                                            }
                                        } else {
                                            if (com.yunke.helper.task.data.a.b != null) {
                                                com.yunke.helper.a0.n().p().V(com.yunke.helper.task.TaskId.get().mTaskKey, com.yunke.helper.task.data.a.b.getAddFriendId(), com.yunke.helper.task.data.a.b.getFriendKey(), com.yunke.helper.task.data.a.b.getSecurityFriendKey(), "1", com.yunke.helper.task.data.a.p().isEmpty(), "", com.yunke.common.utils.b0.d());
                                            }
                                        }
                                        com.yunke.util.j.d("----ActionCoverSearchPhone---AddFriendBySearchTaskMem.getCurrent(false)--11111");
                                        com.yunke.helper.task.data.a.j(0);
                                        com.yunke.helper.task.data.a.f();
                                        java.util.concurrent.LinkedBlockingQueue v0_25 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
                                        if (v0_25 != null) {
                                            com.yunke.helper.accessibility.n.d1(v0_25);
                                        }
                                        com.yunke.helper.w0.g();
                                        if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                                            this.g();
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return;
                } else {
                    com.yunke.util.j.d("--点到了消息界面，直接返回出去");
                    com.yunke.helper.w0.h(1000);
                    com.yunke.helper.accessibility.n.L0();
                    return;
                }
            }
        }
    }

    private static void h(int p2)
    {
        if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
            com.yunke.helper.a0.n().p().Q(String.valueOf((p2 / 1000)));
        }
        com.yunke.helper.w0.h(((long) p2));
        if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
            com.yunke.helper.a0.n().p().Q(0);
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p7)
    {
        com.yunke.util.j.c("wxz", "-----进入 ActionCoverSearchPhone ");
        if (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.LauncherUI")) {
            if (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.fts.ui.FTSMainUI")) {
                com.yunke.util.j.c("wxz", "当前界面不对，看是不是详情界面");
                com.yunke.helper.w0.h(800);
                if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.ContactInfoUI")) {
                    com.yunke.util.j.c("wxz", "好友INFO界面");
                    return;
                }
            } else {
                com.yunke.util.j.c("wxz", "输入框界面");
            }
        } else {
            com.yunke.util.j.c("wxz", "主界面");
        }
        if (android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.d())) {
            android.view.accessibility.AccessibilityNodeInfo v7_26 = com.yunke.helper.util.h.r();
            if (!android.text.TextUtils.isEmpty(v7_26)) {
                com.yunke.common.utils.b0.s("key_current_login_wxid", v7_26);
                com.yunke.helper.w0.h(500);
            } else {
                com.yunke.helper.task.TaskId.stop("当前微信号获取失败");
                return;
            }
        }
        com.yunke.helper.accessibility.n.E1(0);
        com.yunke.helper.w0.h(1000);
        com.yunke.helper.a0.n().p().k0(Float.valueOf(1053609165));
        if (!com.yunke.helper.task.TaskId.assertTaskId(143)) {
            if (!com.yunke.helper.task.TaskId.assertTaskId(149)) {
                if (!com.yunke.helper.task.TaskId.assertTaskId(58)) {
                    if (!com.yunke.helper.task.TaskId.assertTaskId(2)) {
                        if (!com.yunke.helper.task.TaskId.assertTaskId(156)) {
                            com.yunke.util.j.c("wxz", "-----到了 ActionClickSearchBox 界面，主界面，准备去点击  输入框");
                            if (("1".equals(com.yunke.helper.task.data.a.t())) && ((!com.yunke.helper.task.data.a.C()) && (!com.yunke.helper.a0.n().p().W("function_cover_phone_jd")))) {
                                com.yunke.helper.a0.n().p().T(1);
                                com.yunke.helper.w0.i();
                            }
                            if ((com.yunke.helper.task.TaskId.get().mCurrentId < 0) || (com.yunke.helper.task.data.a.p().size() <= 0)) {
                                com.yunke.util.j.c("wxz", "-----AddFriendBySearchTaskMem--fffff");
                                android.view.accessibility.AccessibilityNodeInfo v7_3 = b3.a.d();
                                if (v7_3 != null) {
                                    com.yunke.util.j.c("wxz", "-----没数据了，直接清空--");
                                    com.yunke.helper.accessibility.n.C1(v7_3, "");
                                }
                                android.view.accessibility.AccessibilityNodeInfo v7_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_BACK_PUSH);
                                if (v7_5 != null) {
                                    com.yunke.util.j.d("点击一下返回，然后关闭");
                                    com.yunke.helper.accessibility.n.N0(v7_5);
                                }
                                com.yunke.helper.w0.h(1000);
                                com.yunke.helper.accessibility.n.L0();
                                com.yunke.helper.task.data.a.c0(1);
                                com.yunke.helper.task.TaskId.stop();
                                return;
                            } else {
                                com.yunke.util.j.c("wxz", "-----AddFriendBySearchTaskMem--hhhhh");
                                com.yunke.helper.w0.i();
                                this.e();
                                String v0_4 = new android.content.Intent("com.wxz.service.control.addfriend");
                                v0_4.setPackage("com.wxz.service");
                                v0_4.putExtra("control_add_friend_jd", 0);
                                com.yunke.helper.a0.n().p().a().sendBroadcast(v0_4);
                                return;
                            }
                        } else {
                            if (!com.yunke.helper.task.data.g0.j()) {
                                com.yunke.helper.action.ActionCoverSearchPhone.f("0");
                                return;
                            } else {
                                com.yunke.helper.task.TaskId.stop();
                                return;
                            }
                        }
                    } else {
                        b3.a.f();
                        return;
                    }
                } else {
                    com.yunke.helper.a0.n().p().z("正在执行，请勿操作");
                    this.g();
                    return;
                }
            } else {
                if (com.yunke.helper.task.TaskId.get().mCurrentId <= 0) {
                    com.yunke.helper.task.TaskId.stop();
                    return;
                } else {
                    com.yunke.helper.action.ActionCoverSearchPhone.d();
                    return;
                }
            }
        } else {
            if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || ((com.yunke.helper.task.data.v.m().size() <= 0) || (com.yunke.helper.task.data.v.c() < 0))) {
                com.yunke.util.j.c("wxz", "ManualInputAddSettingMem.getQueue().size()==0");
                com.yunke.helper.task.TaskId.stop();
                return;
            } else {
                com.yunke.helper.task.data.v.E(0);
                com.yunke.util.j.c("wxz", "---searchAdd---");
                com.yunke.helper.action.ActionCoverSearchPhone.c();
                return;
            }
        }
    }
}
