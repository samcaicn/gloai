package com.yunke.helper.action;
public class ActionInputAddFriendMessage implements com.yunke.helper.action.Action {

    public ActionInputAddFriendMessage()
    {
        return;
    }

    private boolean b(java.util.List p1, boolean p2)
    {
        if ((p1 == 0) || ((p1.size() <= 0) || (p2 != null))) {
            return 0;
        } else {
            int v1_7 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SET_REMARK_LABLE_LABLE_TEXTVIEW);
            if (v1_7 == 0) {
                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_SET_REMARK_LABLE_LABLE_VIEWGROUP);
            } else {
                com.yunke.helper.accessibility.n.N0(v1_7);
            }
            com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.mm.plugin.label.ui.ContactLabelUI");
            return 1;
        }
    }

    private void c(String p4)
    {
        long v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_FIREND_VERIFY_MESSAGE);
        if ((v0_1 != 0) && (!android.text.TextUtils.equals(v0_1.getClassName(), "android.widget.EditText"))) {
            v0_1 = com.yunke.helper.accessibility.n.G(v0_1, "android.widget.EditText");
        }
        if ((v0_1 != 0) && (!android.text.TextUtils.isEmpty(p4))) {
            com.yunke.helper.accessibility.n.N0(v0_1);
            com.yunke.helper.accessibility.n.C1(v0_1, p4);
            com.yunke.helper.w0.h(2000);
        }
        return;
    }

    private void d(String p4)
    {
        long v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_FIREND_VERIFY_REMARK);
        if ((v0_1 != 0) && (!android.text.TextUtils.equals(v0_1.getClassName(), "android.widget.EditText"))) {
            v0_1 = com.yunke.helper.accessibility.n.G(v0_1, "android.widget.EditText");
        }
        if ((v0_1 != 0) && (!android.text.TextUtils.isEmpty(p4))) {
            com.yunke.helper.accessibility.n.N0(v0_1);
            com.yunke.helper.w0.h(1000);
            com.yunke.helper.accessibility.n.C1(v0_1, p4);
            com.yunke.helper.w0.h(2000);
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p10)
    {
        long v0_58;
        com.yunke.helper.w0.g();
        if (!com.yunke.helper.task.TaskId.assertTaskId(143)) {
            v0_58 = com.yunke.helper.task.data.m.h();
        } else {
            v0_58 = com.yunke.helper.task.data.v.l();
        }
        java.util.Date v1_1;
        if (!com.yunke.helper.task.TaskId.assertTaskId(143)) {
            v1_1 = com.yunke.helper.task.data.m.n();
        } else {
            v1_1 = com.yunke.helper.task.data.v.s();
        }
        if (!this.b(v0_58, v1_1)) {
            long v0_36;
            if (!com.yunke.helper.task.TaskId.assertTaskId(143)) {
                v0_36 = com.yunke.helper.task.data.m.i();
            } else {
                v0_36 = com.yunke.helper.task.data.v.f();
            }
            this.c(v0_36);
            if (!com.yunke.helper.task.TaskId.assertTaskId(143)) {
                if ((com.yunke.helper.task.TaskId.assertTaskId(149)) && (com.yunke.helper.task.data.m.k())) {
                    long v0_53 = new StringBuilder();
                    v0_53.append(com.yunke.helper.task.data.m.b().getName());
                    v0_53.append("_");
                    v0_53.append(com.yunke.helper.task.data.m.g());
                    this.d(v0_53.toString());
                }
            } else {
                if (!com.yunke.helper.task.data.v.r()) {
                    if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.v.n())) {
                        long v0_62;
                        int v2_5;
                        if (!"0".equals(com.yunke.helper.task.data.v.g())) {
                            v0_62 = new StringBuilder();
                            v0_62.append(com.yunke.helper.task.data.v.n());
                            v0_62.append("_");
                            v2_5 = com.yunke.helper.task.data.v.e();
                        } else {
                            v0_62 = new StringBuilder();
                            v0_62.append(com.yunke.helper.task.data.v.n());
                            v0_62.append("_");
                            v2_5 = com.yunke.helper.task.data.v.j();
                        }
                        v0_62.append(v2_5);
                        this.d(v0_62.toString());
                    }
                } else {
                    com.yunke.util.j.c("ActionInputAddFriendMessage", "---重复进入---");
                    if (!com.yunke.helper.task.data.v.o()) {
                        return;
                    } else {
                        com.yunke.helper.w0.h(1000);
                        com.yunke.helper.accessibility.n.L0();
                        return;
                    }
                }
            }
            com.yunke.helper.util.h.e();
            if (((com.yunke.helper.task.TaskId.assertTaskId(143)) && (com.yunke.helper.task.data.v.p())) || ((com.yunke.helper.task.TaskId.assertTaskId(149)) && (com.yunke.helper.task.data.m.l()))) {
                long v0_0 = com.yunke.helper.accessibility.n.T("仅聊天");
                if (v0_0 != 0) {
                    com.yunke.helper.accessibility.n.N0(v0_0);
                }
            }
            com.yunke.helper.w0.i();
            String v4_0 = com.yunke.helper.accessibility.n.T("你的联系人较多，添加新的朋友时需选择权限");
            int v6_0 = com.yunke.helper.accessibility.n.T("允许对方看到你的朋友圈、状态、微信运动等。");
            long v7_1 = com.yunke.helper.accessibility.n.M("android.widget.TextView", "你的联系人较多");
            if ((v4_0 != null) || ((v6_0 != 0) || (v7_1 != 0))) {
                if (v4_0 != null) {
                    com.yunke.util.j.c("ActionInputAddFriendMessage", "你的联系人较多，添加新的朋友时需选择权限");
                }
                if (v6_0 != 0) {
                    com.yunke.util.j.c("ActionInputAddFriendMessage", "允许对方看到你的朋友圈、状态、微信运动等。");
                }
                if (v7_1 != 0) {
                    com.yunke.util.j.c("ActionInputAddFriendMessage", "containsText!=null---。");
                }
                com.yunke.helper.accessibility.n.i1(500, (com.blankj.utilcode.util.g1.g() / 2), 200);
                com.yunke.helper.w0.h(1800);
                com.yunke.helper.accessibility.n.i1(500, (com.blankj.utilcode.util.g1.g() / 2), 200);
                com.yunke.helper.w0.h(1800);
                long v0_7 = com.yunke.helper.accessibility.n.T("允许对方看到你的朋友圈、状态、微信运动等。");
                if (!com.yunke.helper.task.data.v.p()) {
                    if (v0_7 == 0) {
                        com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.T("朋友圈"));
                    } else {
                        com.yunke.helper.accessibility.n.N0(v0_7);
                    }
                } else {
                    long v0_11 = com.yunke.helper.accessibility.n.T("对方看不到你的朋友圈、状态、微信运动等。");
                    if (v0_11 == 0) {
                        com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.T("仅聊天"));
                    } else {
                        com.yunke.util.j.c("ActionInputAddFriendMessage", "你的联系人较多，---1111111");
                        com.yunke.helper.accessibility.n.N0(v0_11);
                    }
                }
                com.yunke.helper.accessibility.n.i1(500, (com.blankj.utilcode.util.g1.g() + -400), 300);
                com.yunke.helper.w0.j();
            }
            if (!com.yunke.helper.util.g.u(com.yunke.helper.a0.n().p().a())) {
                com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON));
                com.yunke.util.j.c("ActionInputAddFriendMessage", "添加好友发送验证消息低于8。0。6版本");
            } else {
                long v0_24 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_FIREND_BTN);
                if (v0_24 == 0) {
                    com.yunke.util.j.c("ActionInputAddFriendMessage", "二次查找发送按钮---");
                    com.yunke.helper.accessibility.n.z0(com.yunke.helper.accessibility.n.O("android.widget.ScrollView"));
                    com.yunke.helper.w0.h(1300);
                    v0_24 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_FIREND_BTN);
                }
                int v5_3;
                String v4_4 = new StringBuilder();
                v4_4.append("二次查找结果---");
                if (v0_24 == 0) {
                    v5_3 = 0;
                } else {
                    v5_3 = 1;
                }
                v4_4.append(v5_3);
                com.yunke.util.j.c("ActionInputAddFriendMessage", v4_4.toString());
                if (v0_24 == 0) {
                    com.yunke.util.j.c("ActionInputAddFriendMessage", "按钮最终为空");
                } else {
                    com.yunke.helper.accessibility.n.V0(v0_24);
                    com.yunke.util.j.c("ActionInputAddFriendMessage", "添加好友发送验证消息成功");
                }
            }
            com.yunke.helper.w0.i();
            com.yunke.util.j.c("ActionInputAddFriendMessage", "添加好友---1111");
            if (!com.yunke.helper.task.TaskId.assertTaskId(143)) {
                if (com.yunke.helper.task.TaskId.assertTaskId(149)) {
                    com.yunke.repository.db.AppDB.Companion.get(com.yunke.helper.a0.n().p().a()).getPhoneAddressBookDao().phoneAddressBookQueryUpdate(1, com.yunke.helper.task.data.m.b().getPhone(), new java.util.Date());
                    com.yunke.helper.task.data.m.p();
                }
            } else {
                com.yunke.repository.db.AppDB.Companion.get(com.yunke.helper.a0.n().p().a()).getInputAddDao().inputAddPersonQueryState(1, new java.util.Date(), com.yunke.common.i.d().getUserId(), com.yunke.helper.task.data.v.j());
                if (!com.yunke.helper.task.data.v.r()) {
                    com.yunke.helper.task.data.v.a();
                }
                com.yunke.helper.task.data.v.E(1);
            }
            String v10_11 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NOT_ADDED_POP);
            long v0_44 = com.yunke.helper.accessibility.n.g0(v10_11);
            if ((v10_11 != null) && ((!android.text.TextUtils.isEmpty(v0_44)) && (v0_44.contains("由于对方的隐私设置，你无法")))) {
                com.yunke.util.j.c("ActionInputAddFriendMessage", "添加好友发送验证消息, 由于对方的隐私设置，你无法添加");
                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
                com.yunke.helper.w0.g();
                com.yunke.helper.accessibility.n.L0();
            }
            if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI")) {
                com.yunke.helper.w0.h(500);
                if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI")) {
                    com.yunke.helper.accessibility.n.L0();
                }
            }
        }
        return;
    }
}
