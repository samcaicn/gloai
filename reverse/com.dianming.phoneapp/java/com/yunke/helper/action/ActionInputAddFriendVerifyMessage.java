package com.yunke.helper.action;
public class ActionInputAddFriendVerifyMessage implements com.yunke.helper.action.Action {

    public ActionInputAddFriendVerifyMessage()
    {
        return;
    }

    private void b()
    {
        com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "clickBtn--------------。");
        android.view.accessibility.AccessibilityNodeInfo v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_FIREND_BTN);
        if (v0_3 == null) {
            com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "perform_scroll_forward--------------。");
            com.yunke.helper.accessibility.n.z0(com.yunke.helper.accessibility.n.O("android.widget.ScrollView"));
            com.yunke.helper.w0.h(1300);
            v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_FIREND_BTN);
        }
        if (v0_3 != null) {
            String v2_2 = new StringBuilder();
            v2_2.append("--nodeInfosById1--click---");
            v2_2.append(v0_3.isVisibleToUser());
            com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", v2_2.toString());
            if (!v0_3.isVisibleToUser()) {
                com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "不可见滑动一下");
                com.yunke.helper.action.ActionInputAddFriendVerifyMessage.g();
                v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_FIREND_BTN);
                if ((v0_3 == null) || (!v0_3.isVisibleToUser())) {
                    com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "--再次滑动一下---");
                    com.yunke.helper.w0.h(800);
                    com.yunke.helper.action.ActionInputAddFriendVerifyMessage.g();
                    v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_FIREND_BTN);
                }
                if (v0_3 != null) {
                    String v2_8 = new StringBuilder();
                    v2_8.append("--滑动后的可见---");
                    v2_8.append(v0_3.isVisibleToUser());
                    com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", v2_8.toString());
                }
            }
            if ((v0_3 == null) || (!v0_3.isVisibleToUser())) {
                com.yunke.helper.accessibility.n.L0();
                com.yunke.helper.w0.h(1000);
                String v2_13 = new StringBuilder();
                v2_13.append("back--back--");
                v2_13.append(com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI"));
                com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", v2_13.toString());
            }
            com.yunke.helper.accessibility.n.d1(v0_3);
        }
        return;
    }

    private boolean c()
    {
        com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "--clickDialogSaveBtn--1111--");
        android.view.accessibility.AccessibilityNodeInfo v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
        if (v0_2 == null) {
            com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "--clickDialogSaveBtn--2222--");
            v0_2 = com.yunke.helper.accessibility.n.J("android.widget.Button", "完成");
        }
        if (v0_2 == null) {
            com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "--clickDialogSaveBtn--3333--");
            v0_2 = com.yunke.helper.accessibility.n.T("完成");
        }
        if (v0_2 != null) {
            com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "--clickDialogSaveBtn--4444--");
            if (!v0_2.isEnabled()) {
                com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "--clickDialogSaveBtn--6666--");
                com.yunke.helper.accessibility.n.L0();
                com.yunke.helper.w0.h(1500);
                android.view.accessibility.AccessibilityNodeInfo v0_7 = com.yunke.helper.accessibility.n.T("保存");
                if (v0_7 != null) {
                    com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "--clickDialogSaveBtn--9999--");
                    com.yunke.helper.accessibility.n.N0(v0_7);
                    return 1;
                }
            } else {
                com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "--clickDialogSaveBtn--5555--");
                com.yunke.helper.accessibility.n.N0(v0_2);
                return 1;
            }
        }
        com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "--clickDialogSaveBtn--7777--");
        return 0;
    }

    private void d()
    {
        com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "---clickLabel---");
        com.yunke.helper.action.WechatCurrentActivity v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SET_REMARK_LABLE_LABLE_TEXTVIEW);
        if (v0_3 == null) {
            com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "---clickLabel---222");
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_SET_REMARK_LABLE_LABLE_VIEWGROUP);
        } else {
            com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "---clickLabel---111");
            com.yunke.helper.accessibility.n.N0(v0_3);
        }
        com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.mm.plugin.label.ui.ContactLabelUI");
        return;
    }

    private boolean e()
    {
        com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "---clickNoteEdit---");
        int v0_7 = com.yunke.helper.accessibility.n.T("添加备忘");
        if (v0_7 == 0) {
            com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "---clickNoteEdit---当前已经有备忘内容--");
            int v0_2 = com.yunke.helper.accessibility.n.T("备忘");
            if (v0_2 == 0) {
                return 0;
            } else {
                com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "---clickNoteEdit---当前已经有备忘内容--1111");
                float v1_2 = new android.graphics.Rect();
                v0_2.getBoundsInScreen(v1_2);
                com.yunke.helper.accessibility.n.S0(((float) v1_2.centerX()), ((float) (v1_2.centerY() + v1_2.height())));
                return 1;
            }
        } else {
            com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "---clickNoteEdit---当前存在添加备忘");
            com.yunke.helper.accessibility.n.N0(v0_7);
            return 1;
        }
    }

    private android.view.accessibility.AccessibilityNodeInfo f()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_FIREND_VERIFY_REMARK);
        if ((v0_1 != null) && (!android.text.TextUtils.equals(v0_1.getClassName(), "android.widget.EditText"))) {
            com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "---hhh---输入框重新获取---");
            v0_1 = com.yunke.helper.accessibility.n.G(v0_1, "android.widget.EditText");
        }
        if (v0_1 != null) {
            String v2_1 = com.yunke.helper.accessibility.n.j0(v0_1);
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("---hhh---outBounds---");
            v3_1.append(v2_1.centerX());
            v3_1.append("--------");
            v3_1.append(v2_1.centerY());
            com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", v3_1.toString());
        }
        return v0_1;
    }

    private static void g()
    {
        com.yunke.helper.accessibility.n.i1(500, (com.blankj.utilcode.util.g1.g() / 2), 200);
        com.yunke.helper.w0.h(1800);
        com.yunke.helper.accessibility.n.i1(500, (com.blankj.utilcode.util.g1.g() / 2), 200);
        com.yunke.helper.w0.h(1800);
        return;
    }

    private void h()
    {
        com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "---waiting---");
        com.yunke.helper.w0.g();
        if ((com.yunke.helper.accessibility.n.I("android.widget.ProgressBar") == null) && ((com.yunke.helper.accessibility.n.T("正在发送") == null) && (com.yunke.helper.accessibility.n.T("正在发送...") == null))) {
            com.yunke.helper.w0.h(1000);
            return;
        } else {
            com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "---请稍候---");
            com.yunke.helper.w0.h(3000);
            this.h();
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p39)
    {
        com.yunke.helper.w0.g();
        com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "---ActionInputAddFriendVerifyMessage");
        if ((com.yunke.helper.task.TaskId.assertTaskId(91)) || ((com.yunke.helper.task.TaskId.assertTaskId(111)) || (com.yunke.helper.task.TaskId.assertTaskId(113)))) {
            com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "-----到了ActionInputAddFriendVerifyMessage 界面，输入验证信息");
        }
        if (!com.yunke.helper.task.TaskId.assertTaskId(111)) {
            if (!com.yunke.helper.task.TaskId.assertTaskId(2)) {
                if (!com.yunke.helper.task.TaskId.assertTaskId(1)) {
                    if (!com.yunke.helper.task.TaskId.assertTaskId(58)) {
                        com.yunke.helper.task.data.b.E();
                        com.yunke.helper.task.data.b.k();
                        if ((!com.yunke.helper.task.TaskId.assertTaskId(156)) && ((!com.yunke.helper.task.TaskId.assertTaskId(133)) && ((!com.yunke.helper.task.TaskId.assertTaskId(16)) && ((!com.yunke.helper.task.TaskId.assertTaskId(91)) && ((!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b.E())) && (!com.yunke.helper.task.data.b.k())))))) {
                            this.d();
                            return;
                        }
                    } else {
                        String v2_30;
                        String v2_27 = com.yunke.helper.task.data.a.u();
                        if ((v2_27 == null) || (android.text.TextUtils.isEmpty(v2_27.getLabel()))) {
                            v2_30 = 0;
                        } else {
                            v2_30 = 1;
                        }
                        if ((!com.yunke.helper.task.data.b.k()) && ((!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b.E())) || (v2_30 != null))) {
                            this.d();
                            return;
                        }
                    }
                } else {
                    com.yunke.helper.task.data.b.n();
                    com.yunke.helper.task.data.b.C();
                    if ((!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b.n())) && (!com.yunke.helper.task.data.b.C())) {
                        com.yunke.helper.a0.n().p().U(0);
                        this.d();
                        return;
                    }
                }
            } else {
                if ((!com.yunke.helper.task.data.k.j().isEmpty()) && (!com.yunke.helper.task.data.k.u())) {
                    this.d();
                    return;
                }
            }
        } else {
            if ((!com.yunke.helper.task.data.a.m().isEmpty()) && (!com.yunke.helper.task.data.a.z())) {
                this.d();
                return;
            }
        }
        if ((!com.yunke.helper.task.TaskId.assertTaskId(58)) && (!com.yunke.helper.task.TaskId.assertTaskId(113))) {
            android.view.accessibility.AccessibilityNodeInfo v18_3 = 113;
            android.view.accessibility.AccessibilityNodeInfo v19_1 = 111;
        } else {
            android.view.accessibility.AccessibilityNodeInfo v18_2;
            String v2_9 = com.yunke.helper.task.data.a.u();
            if ((v2_9 == null) || (android.text.TextUtils.isEmpty(v2_9.getDetail()))) {
                v18_2 = 0;
            } else {
                v18_2 = 1;
            }
            if ((com.yunke.helper.task.data.a.G()) || (v18_2 == null)) {
            } else {
                if (!this.e()) {
                    v18_3 = 113;
                    v19_1 = 111;
                } else {
                    v18_3 = 113;
                    com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "---点击备忘成功，准备设置输入---");
                    com.yunke.helper.w0.h(2000);
                    if (com.yunke.helper.accessibility.n.T("编辑备忘") == null) {
                    } else {
                        com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "---编辑备忘存在---");
                        StringBuilder v3_4 = com.yunke.helper.accessibility.n.I("android.widget.EditText");
                        if (v3_4 == null) {
                        } else {
                            v19_1 = 111;
                            com.yunke.helper.accessibility.n.C1(v3_4, v2_9.getDetail());
                            StringBuilder v3_6 = new StringBuilder();
                            v3_6.append("---成功设置备忘内容---");
                            v3_6.append(v2_9.getDetail());
                            com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", v3_6.toString());
                            com.yunke.helper.w0.h(2500);
                            if (this.c()) {
                                StringBuilder v3_10 = new StringBuilder();
                                v3_10.append("---成功保存备忘内容---");
                                v3_10.append(v2_9.getDetail());
                                com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", v3_10.toString());
                            }
                            com.yunke.helper.w0.h(1500);
                        }
                    }
                }
                com.yunke.helper.task.data.a.e0(1);
            }
        }
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI")) {
            StringBuilder v3_13 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_FIREND_VERIFY_MESSAGE);
            String v4_4 = this.f();
            if ((v3_13 != null) && (!android.text.TextUtils.equals(v3_13.getClassName(), "android.widget.EditText"))) {
                v3_13 = com.yunke.helper.accessibility.n.G(v3_13, "android.widget.EditText");
            }
            String v21;
            String v0_2 = com.yunke.helper.accessibility.n.g0(v4_4);
            if (v3_13 == null) {
                v21 = 133;
                com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "---111");
                com.yunke.helper.accessibility.n.e1(v4_4, 3);
            } else {
                v21 = 133;
                com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "---000");
                com.yunke.helper.accessibility.n.d1(v3_13);
            }
            int v25;
            void v27;
            void v12_1;
            long v26_0;
            boolean v20_1;
            String v5_5;
            if (!com.yunke.helper.task.TaskId.assertTaskId(1)) {
                v25 = 156;
                if (!com.yunke.helper.task.TaskId.assertTaskId(30)) {
                    String v6_20;
                    if (!com.yunke.helper.task.TaskId.assertTaskId(2)) {
                        if ((!com.yunke.helper.task.TaskId.assertTaskId(58)) && ((!com.yunke.helper.task.TaskId.assertTaskId(91)) && ((!com.yunke.helper.task.TaskId.assertTaskId(v19_1)) && (!com.yunke.helper.task.TaskId.assertTaskId(v18_3))))) {
                            if (!com.yunke.helper.task.TaskId.assertTaskId(16)) {
                                if ((!com.yunke.helper.task.TaskId.assertTaskId(72)) && (!com.yunke.helper.task.TaskId.assertTaskId(92))) {
                                    if (!com.yunke.helper.task.TaskId.assertTaskId(79)) {
                                        if (!com.yunke.helper.task.TaskId.assertTaskId(156)) {
                                            v20_1 = 2;
                                            v26_0 = 58;
                                            v5_5 = 0;
                                            v27 = 2000;
                                            v12_1 = this;
                                            com.yunke.helper.w0.j();
                                            com.yunke.helper.w0.j();
                                            if ((!com.yunke.helper.util.h.e()) && (v5_5 != null)) {
                                                com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "---有输入但是没有点击返回，手动返回下---");
                                                com.yunke.helper.accessibility.n.V0(v3_13);
                                                com.yunke.helper.w0.h(1500);
                                                com.yunke.helper.accessibility.n.L0();
                                                com.yunke.helper.w0.h(1500);
                                            }
                                            String v4_37 = com.yunke.helper.accessibility.n.T("允许对方看到你的朋友圈、状态、微信运动等。");
                                            if (v4_37 != null) {
                                                if (!v4_37.isVisibleToUser()) {
                                                    com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "不可见，滑动一下");
                                                    com.yunke.helper.action.ActionInputAddFriendVerifyMessage.g();
                                                    v4_37 = com.yunke.helper.accessibility.n.T("允许对方看到你的朋友圈、状态、微信运动等。");
                                                }
                                                if ((v4_37 == null) || (!v4_37.isVisibleToUser())) {
                                                    com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "不可见，滑动一下--222");
                                                    com.yunke.helper.action.ActionInputAddFriendVerifyMessage.g();
                                                    v4_37 = com.yunke.helper.accessibility.n.T("允许对方看到你的朋友圈、状态、微信运动等。");
                                                }
                                                if (v4_37 != null) {
                                                    String v5_16 = new StringBuilder();
                                                    v5_16.append("---允许对方看到你的朋友圈--是否可见--");
                                                    v5_16.append(v4_37.isVisibleToUser());
                                                    com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", v5_16.toString());
                                                    com.yunke.helper.accessibility.n.d1(v4_37);
                                                    com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "允许对方看到你的朋友圈、状态、微信运动等。");
                                                    com.yunke.helper.w0.j();
                                                }
                                            }
                                            if (!com.yunke.helper.util.g.u(com.yunke.helper.a0.n().p().a())) {
                                                com.yunke.helper.accessibility.n.d1(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON));
                                                com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "添加好友发送验证消息低于8。0。6版本");
                                            } else {
                                                v12_1 = v12_1.b();
                                            }
                                            com.yunke.helper.w0.j();
                                            void v12_5 = v12_1.h();
                                            StringBuilder v3_23 = com.yunke.helper.accessibility.n.T("前往验证");
                                            if (v3_23 != null) {
                                                com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "前往验证");
                                                com.yunke.helper.accessibility.n.N0(v3_23);
                                                com.yunke.helper.w0.h(3000);
                                                void v12_6 = v12_5.b();
                                                com.yunke.helper.w0.j();
                                                v12_6.h();
                                            }
                                            if (!com.yunke.helper.task.TaskId.assertTaskId(30)) {
                                                if ((com.yunke.helper.task.TaskId.assertTaskId(72)) || (com.yunke.helper.task.TaskId.assertTaskId(92))) {
                                                    com.yunke.helper.task.data.y0.C0();
                                                }
                                                if (com.yunke.helper.task.TaskId.assertTaskId(79)) {
                                                    com.yunke.helper.task.data.w0.i(1);
                                                }
                                                if (com.yunke.helper.task.TaskId.assertTaskId(v21)) {
                                                    com.yunke.helper.task.data.t.n(1);
                                                }
                                                if (com.yunke.helper.task.TaskId.assertTaskId(125)) {
                                                    com.yunke.helper.task.TaskId.stop();
                                                }
                                                if (com.yunke.helper.task.TaskId.assertTaskId(v25)) {
                                                    com.yunke.helper.a0.n().p().d(com.yunke.helper.task.TaskId.get().mTaskKey, "4", com.yunke.helper.task.data.g0.f(), com.yunke.helper.task.data.g0.h());
                                                    com.yunke.helper.task.data.g0.n(1);
                                                }
                                                if (!com.yunke.helper.task.TaskId.assertTaskId(1)) {
                                                    if (!com.yunke.helper.task.TaskId.assertTaskId(v20_1)) {
                                                        if ((com.yunke.helper.task.TaskId.assertTaskId(v26_0)) || ((com.yunke.helper.task.TaskId.assertTaskId(91)) || ((com.yunke.helper.task.TaskId.assertTaskId(v19_1)) || (com.yunke.helper.task.TaskId.assertTaskId(v18_3))))) {
                                                            if ((com.yunke.helper.task.data.a.b != null) && (com.yunke.helper.task.data.a.n() == 0)) {
                                                                StringBuilder v3_48 = new StringBuilder();
                                                                v3_48.append("ActionInputAddFriendVerifyMessage------上传状态---currentNikeNam");
                                                                v3_48.append(v0_2);
                                                                com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", v3_48.toString());
                                                                com.yunke.helper.a0.n().p().V(com.yunke.helper.task.TaskId.get().mTaskKey, com.yunke.helper.task.data.a.b.getAddFriendId(), com.yunke.helper.task.data.a.b.getFriendKey(), com.yunke.helper.task.data.a.b.getSecurityFriendKey(), "3", com.yunke.helper.task.data.a.p().isEmpty(), v0_2, com.yunke.common.utils.b0.d());
                                                            }
                                                            if (com.yunke.helper.task.data.a.n() <= 0) {
                                                                if (com.yunke.helper.task.TaskId.assertTaskId(v26_0)) {
                                                                    com.yunke.util.j.d("----ActionInputAddFriendVerifyMessage---AddFriendBySearchTaskMem.getCurrent(false)");
                                                                    com.yunke.helper.task.data.a.j(0);
                                                                }
                                                                com.yunke.helper.task.data.a.f();
                                                                com.yunke.util.j.d("---currentSuccess----");
                                                            }
                                                        }
                                                    } else {
                                                        com.yunke.helper.task.data.k.g();
                                                    }
                                                } else {
                                                    com.yunke.helper.task.data.b.g();
                                                }
                                                String v0_9 = com.yunke.helper.accessibility.n.T("对方拒绝接收你的消息");
                                                android.view.accessibility.AccessibilityNodeInfo vtmp205 = com.yunke.helper.accessibility.n.T("朋友请求已过期，请主动添加对方");
                                                if ((v0_9 == null) && (vtmp205 == null)) {
                                                    if (com.yunke.helper.accessibility.n.T("建议确认对方身份后再添加") != null) {
                                                        com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "---继续添加------");
                                                        com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.T("继续添加"));
                                                        com.yunke.helper.w0.j();
                                                    }
                                                    if ((com.yunke.helper.accessibility.n.T("操作过于频繁，请稍后再试。") == null) && (com.yunke.rpa.api.By.a.S0("操作过于频繁").P(-1) == null)) {
                                                        String v0_21 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NOT_ADDED_POP);
                                                        if (v0_21 != null) {
                                                            com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "添加好友，有弹窗----");
                                                            String v0_22 = com.yunke.helper.accessibility.n.g0(v0_21);
                                                            if (!android.text.TextUtils.isEmpty(v0_22)) {
                                                                StringBuilder v3_60 = new StringBuilder();
                                                                v3_60.append("添加好友，弹窗内容----");
                                                                v3_60.append(v0_22);
                                                                com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", v3_60.toString());
                                                                if (!v0_22.contains("由于对方的隐私设置，你无法")) {
                                                                    com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "添加好友发送验证消息, ---222----2222");
                                                                    com.yunke.helper.accessibility.n.L0();
                                                                    if (com.yunke.helper.task.TaskId.assertTaskId(91)) {
                                                                        com.yunke.helper.a0$i v1_3 = com.yunke.helper.a0.n().p();
                                                                        StringBuilder v3_66 = new StringBuilder();
                                                                        v3_66.append("添加异常：");
                                                                        v3_66.append(v0_22);
                                                                        v1_3.u0(v3_66.toString());
                                                                    }
                                                                    com.yunke.helper.w0.h(v27);
                                                                    com.yunke.helper.accessibility.n.L0();
                                                                } else {
                                                                    com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "添加好友发送验证消息, 由于对方的隐私设置，你无法添加");
                                                                    com.yunke.helper.accessibility.n.d1(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON));
                                                                    com.yunke.helper.w0.g();
                                                                    com.yunke.helper.accessibility.n.L0();
                                                                }
                                                            }
                                                        }
                                                        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI")) {
                                                            com.yunke.helper.w0.h(500);
                                                            if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI")) {
                                                                com.yunke.helper.accessibility.n.L0();
                                                            }
                                                        }
                                                        return;
                                                    } else {
                                                        com.yunke.helper.task.TaskId.get().mBreak = 1;
                                                        com.yunke.helper.task.TaskId.get().mTaskWaiting = 0;
                                                        com.yunke.helper.task.TaskId.stop("操作过于频繁，请稍后再试");
                                                        return;
                                                    }
                                                } else {
                                                    com.yunke.util.j.d("---byText2!=null || byText3!=null----");
                                                    com.yunke.helper.w0.h(1000);
                                                    com.yunke.helper.accessibility.n.L0();
                                                    com.yunke.helper.w0.h(1000);
                                                    com.yunke.helper.accessibility.n.L0();
                                                    com.yunke.helper.w0.h(1000);
                                                    return;
                                                }
                                            } else {
                                                com.yunke.helper.w0.g();
                                                com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.mm.plugin.profile.ui.ContactInfoUI");
                                                return;
                                            }
                                        } else {
                                            com.yunke.helper.accessibility.n.d1(v3_13);
                                            if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.g0.e())) {
                                                v6_20 = 0;
                                            } else {
                                                com.yunke.helper.w0.g();
                                                com.yunke.helper.accessibility.n.C1(v3_13, com.yunke.helper.task.data.g0.e());
                                                com.yunke.helper.w0.h(2500);
                                                v6_20 = 1;
                                            }
                                            if ((v4_4 == null) || (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.g0.d()))) {
                                                v5_5 = v6_20;
                                                v20_1 = 2;
                                                v26_0 = 58;
                                            } else {
                                                com.yunke.helper.task.data.k.r();
                                                com.yunke.helper.accessibility.n.e1(v4_4, 3);
                                                com.yunke.helper.w0.g();
                                                com.yunke.helper.util.h.e();
                                                com.yunke.helper.w0.h(1000);
                                                String v4_5 = this.f();
                                                com.yunke.helper.accessibility.n.N0(v4_5);
                                                com.yunke.helper.w0.h(1000);
                                                com.yunke.helper.accessibility.n.C1(v4_5, com.yunke.helper.task.data.g0.d());
                                                com.yunke.helper.w0.h(2500);
                                            }
                                        }
                                    } else {
                                        if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.w0.d())) {
                                        } else {
                                            com.yunke.helper.w0.g();
                                            com.yunke.helper.accessibility.n.C1(v3_13, com.yunke.helper.task.data.w0.d());
                                            com.yunke.helper.w0.h(2500);
                                        }
                                    }
                                } else {
                                    com.yunke.helper.w0.g();
                                    com.yunke.helper.accessibility.n.C1(v3_13, com.yunke.helper.task.data.y0.o());
                                    com.yunke.helper.w0.h(2500);
                                }
                                v20_1 = 2;
                                v26_0 = 58;
                                v5_5 = 1;
                            } else {
                                if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.k.B())) {
                                    v5_5 = 0;
                                } else {
                                    com.yunke.helper.w0.g();
                                    com.yunke.helper.accessibility.n.C1(v3_13, com.yunke.helper.task.data.k.B());
                                    com.yunke.helper.w0.h(2500);
                                    v5_5 = 1;
                                }
                                if ((!com.yunke.helper.task.data.k.w()) || (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.k.q()))) {
                                } else {
                                    com.yunke.helper.util.h.e();
                                    com.yunke.helper.w0.h(800);
                                    String v4_16 = this.f();
                                    com.yunke.helper.accessibility.n.N0(v4_16);
                                    com.yunke.helper.w0.h(800);
                                    com.yunke.helper.accessibility.n.C1(v4_16, com.yunke.helper.task.data.k.q());
                                    com.yunke.helper.task.data.k.S("");
                                    com.yunke.helper.w0.h(2500);
                                }
                            }
                        } else {
                            if (!com.yunke.helper.task.data.a.I()) {
                                com.yunke.helper.task.data.a.k0(1);
                                String v6_24 = com.yunke.helper.task.data.a.b;
                                com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "---333");
                                if (v6_24 == null) {
                                    v20_1 = 2;
                                    v26_0 = 58;
                                    v27 = 2000;
                                    v12_1 = this;
                                    com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "nucreeeee ======  bacccccccllllll");
                                    com.yunke.helper.accessibility.n.L0();
                                    v5_5 = 0;
                                } else {
                                    String v7_12;
                                    String v7_6 = new StringBuilder();
                                    v20_1 = 2;
                                    v7_6.append("ActionInputAddFriendVerifyMessage----mCurrent:");
                                    v7_6.append(com.yunke.util.GsonUtils.a.d(v6_24));
                                    com.yunke.util.j.c("wxz", v7_6.toString());
                                    com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", "有备注就不晴空");
                                    if ((v3_13 == null) || ((v6_24.getMessage() == null) || (android.text.TextUtils.isEmpty(v6_24.getMessage())))) {
                                        v7_12 = 0;
                                    } else {
                                        com.yunke.helper.accessibility.n.N0(v3_13);
                                        com.yunke.helper.w0.i();
                                        String v7_14 = new StringBuilder();
                                        v7_14.append("mCurrent.getMessage()");
                                        v7_14.append(v6_24.getMessage());
                                        com.yunke.util.j.c("wxz", v7_14.toString());
                                        com.yunke.helper.accessibility.n.C1(v3_13, com.yunke.helper.task.data.a.q());
                                        com.yunke.helper.w0.h(2500);
                                        v7_12 = 1;
                                    }
                                    if (v4_4 == null) {
                                        v26_0 = 58;
                                        v27 = 2000;
                                        v12_1 = this;
                                    } else {
                                        if (!com.yunke.helper.task.TaskId.assertTaskId(91)) {
                                            v26_0 = 58;
                                            v27 = 2000;
                                            v12_1 = this;
                                        } else {
                                            v26_0 = 58;
                                            v27 = 2000;
                                            v12_1 = this;
                                            com.yunke.common.net.d.E().p(new com.yunke.common.net.request.AuFriendBody().setFriendName(v0_2).setFriendPhone(v6_24.getFriendKey())).enqueue(new com.yunke.helper.action.ActionInputAddFriendVerifyMessage$1(this));
                                        }
                                        if (!android.text.TextUtils.isEmpty(v6_24.getRemark())) {
                                            v6_24.getRemark();
                                            String v8_15 = new StringBuilder();
                                            v8_15.append("mCurrent.getRemark():  ");
                                            v8_15.append(v6_24.getRemark());
                                            com.yunke.util.j.c("ActionInputAddFriendVerifyMessage", v8_15.toString());
                                            com.yunke.helper.accessibility.n.e1(v4_4, 3);
                                            com.yunke.helper.util.h.e();
                                            com.yunke.helper.w0.h(1000);
                                            String v4_18 = v12_1.f();
                                            com.yunke.helper.accessibility.n.N0(v4_18);
                                            com.yunke.helper.w0.i();
                                            com.yunke.helper.accessibility.n.C1(v4_18, v6_24.getRemark());
                                            com.yunke.helper.w0.h(2500);
                                        }
                                    }
                                    v5_5 = v7_12;
                                }
                            } else {
                                return;
                            }
                        }
                    } else {
                        com.yunke.helper.accessibility.n.d1(v3_13);
                        if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.k.B())) {
                            v6_20 = 0;
                        } else {
                            com.yunke.helper.w0.i();
                            com.yunke.helper.accessibility.n.C1(v3_13, com.yunke.helper.task.data.k.B());
                            com.yunke.helper.w0.h(2500);
                            v6_20 = 1;
                        }
                        if ((v4_4 != null) && (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.k.r()))) {
                            com.yunke.helper.task.data.k.r();
                            com.yunke.helper.accessibility.n.e1(v4_4, 3);
                            com.yunke.helper.util.h.e();
                            com.yunke.helper.w0.h(1000);
                            String v4_19 = this.f();
                            com.yunke.helper.accessibility.n.N0(v4_19);
                            com.yunke.helper.w0.h(1000);
                            com.yunke.helper.accessibility.n.C1(v4_19, com.yunke.helper.task.data.k.r());
                            com.yunke.helper.w0.h(2500);
                        }
                    }
                } else {
                    if (v4_4 != null) {
                        if ((android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b.G())) || (v0_2.startsWith(com.yunke.helper.task.data.b.G()))) {
                            String v4_24 = v0_2;
                        } else {
                            v4_24 = com.yunke.helper.task.data.b.G().concat(java.util.regex.Pattern.compile("^\\d+").matcher(v0_2).replaceAll(""));
                        }
                        String v5_9 = this.f();
                        com.yunke.helper.accessibility.n.N0(v5_9);
                        com.yunke.helper.w0.i();
                        com.yunke.helper.accessibility.n.C1(v5_9, v4_24);
                        com.yunke.helper.w0.h(2500);
                    }
                }
            } else {
                if ((v3_13 == null) || (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b.F()))) {
                    v5_5 = 0;
                } else {
                    com.yunke.helper.accessibility.n.C1(v3_13, com.yunke.helper.task.data.b.F());
                    com.yunke.helper.w0.h(2500);
                    v5_5 = 1;
                }
                if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b.t())) {
                    v0_2 = com.yunke.helper.task.data.b.t();
                }
                if ((v4_4 == null) || ((android.text.TextUtils.isEmpty(v0_2)) || (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b.v())))) {
                    v25 = 156;
                } else {
                    com.yunke.helper.util.h.e();
                    com.yunke.helper.w0.h(1000);
                    String v4_32 = com.yunke.helper.task.data.b.v();
                    if (!v0_2.startsWith(com.yunke.helper.task.data.b.v())) {
                        String v4_34 = new StringBuilder();
                        v4_34.append(com.yunke.helper.task.data.b.v());
                        v4_34.append(v0_2);
                        v4_32 = v4_34.toString();
                    }
                    if ((android.text.TextUtils.isEmpty(v0_2)) || (android.text.TextUtils.isEmpty(v4_32))) {
                        v25 = 156;
                    } else {
                        v25 = 156;
                        if (v0_2.length() >= v4_32.length()) {
                            v4_32 = v0_2;
                        }
                    }
                    String v6_37 = new StringBuilder();
                    v6_37.append("name");
                    v6_37.append(v0_2);
                    v6_37.append("text");
                    v6_37.append(v4_32);
                    com.yunke.util.j.a("群内好友", v6_37.toString());
                    String v6_39 = this.f();
                    com.yunke.helper.accessibility.n.N0(v6_39);
                    com.yunke.helper.w0.h(1000);
                    com.yunke.helper.accessibility.n.C1(v6_39, v4_32);
                    com.yunke.helper.w0.h(2500);
                }
            }
        } else {
            return;
        }
    }
}
