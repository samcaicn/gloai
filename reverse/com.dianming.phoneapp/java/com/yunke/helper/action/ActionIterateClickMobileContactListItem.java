package com.yunke.helper.action;
public class ActionIterateClickMobileContactListItem implements com.yunke.helper.action.Action {

    public ActionIterateClickMobileContactListItem()
    {
        return;
    }

    private void b(com.yunke.util.h p7)
    {
        long v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_NEW_FRIEND_MOBILE_WECHAT_LIST_VIEW);
        if ((v0_1 != 0) && (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.account.bind.ui.MobileFriendUI"))) {
            p7.b = "";
            boolean v1_0 = 0;
            while (v1_0 < v0_1.getChildCount()) {
                android.view.accessibility.AccessibilityNodeInfo v2_1 = v0_1.getChild(v1_0);
                boolean v3_1 = com.yunke.helper.accessibility.n.N(v2_1, com.yunke.helper.util.WechatUI.ID_ADD_FRIEND_NAME);
                String v4_1 = com.yunke.helper.accessibility.n.N(v2_1, com.yunke.helper.util.WechatUI.ID_ADD_NEW_FRIEND_MOBILE_WECHAT_NICK_NAME);
                boolean v3_2 = com.yunke.helper.accessibility.n.g0(v3_1);
                String v4_2 = com.yunke.helper.accessibility.n.g0(v4_1);
                String v5_1 = new StringBuilder();
                v5_1.append(v3_2);
                v5_1.append(v4_2);
                p7.b = v5_1.toString();
                if ((android.text.TextUtils.isEmpty(v3_2)) || ((android.text.TextUtils.isEmpty(v4_2)) || ((!com.yunke.helper.task.data.o0.c().equals(v3_2)) || (!com.yunke.helper.task.data.o0.j().equals(com.yunke.helper.util.h.y(v4_2, "微信:")))))) {
                    v1_0++;
                } else {
                    com.yunke.helper.accessibility.n.N0(v2_1);
                    return;
                }
            }
            if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p7.c())) {
                com.yunke.helper.task.TaskId.stop("暂未发现该通讯录好友");
            } else {
                com.yunke.helper.accessibility.n.z0(v0_1);
                com.yunke.helper.w0.h(1300);
                this.b(p7);
                return;
            }
        }
        return;
    }

    private void d(android.view.accessibility.AccessibilityNodeInfo p10, com.yunke.util.h p11)
    {
        if ((p10) && (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.account.bind.ui.MobileFriendUI"))) {
            p11.b = "";
            int v0_2 = 0;
            while (v0_2 < p10.getChildCount()) {
                int v6_4;
                android.view.accessibility.AccessibilityNodeInfo v1_0 = p10.getChild(v0_2);
                android.view.accessibility.AccessibilityNodeInfo v3_1 = com.yunke.helper.accessibility.n.N(v1_0, com.yunke.helper.util.WechatUI.ID_ADD_NEW_FRIEND_MOBILE_CONTACT_ACCEPT_BTN);
                String v4_1 = com.yunke.helper.accessibility.n.N(v1_0, com.yunke.helper.util.WechatUI.ID_ADD_NEW_FRIEND_MOBILE_WECHAT_NICK_NAME);
                String v5_1 = com.yunke.helper.accessibility.n.N(v1_0, com.yunke.helper.util.WechatUI.ID_ADD_FRIEND_NAME);
                if (!com.yunke.helper.util.g.N(com.yunke.helper.a0.n().p().a())) {
                    v6_4 = 0;
                } else {
                    v6_4 = com.yunke.helper.accessibility.n.N(v1_0, com.yunke.helper.util.WechatUI.ID_ADD_NEW_FRIEND_MOBILE_CONTACT_BTN);
                }
                String v4_2 = com.yunke.helper.accessibility.n.g0(v4_1);
                String v7 = com.yunke.helper.accessibility.n.g0(v3_1);
                String v5_2 = com.yunke.helper.accessibility.n.g0(v5_1);
                boolean v8_1 = new StringBuilder();
                v8_1.append(v4_2);
                v8_1.append(v7);
                v8_1.append(v5_2);
                p11.b = v8_1.toString();
                if ((!com.yunke.helper.task.TaskId.assertTaskId(45)) || ((android.text.TextUtils.isEmpty(v4_2)) || ((v3_1 == null) || (!"已添加".equals(v7))))) {
                    if ((com.yunke.helper.task.TaskId.assertTaskId(16)) && (!android.text.TextUtils.isEmpty(v4_2))) {
                        if (!com.yunke.helper.util.g.N(com.yunke.helper.a0.n().p().a())) {
                            if ((v3_1 == null) || (!"添加".equals(v7))) {
                                v0_2++;
                            }
                        } else {
                            if ((v6_4 == 0) || (!v6_4.isClickable())) {
                            }
                        }
                        if (!com.yunke.helper.task.data.k.e(v4_2)) {
                            com.yunke.helper.task.data.k.b(v4_2);
                            if (com.yunke.helper.task.data.k.m()) {
                                com.yunke.helper.task.data.k.a();
                                com.yunke.helper.task.data.k.Q(v4_2);
                                com.yunke.helper.w0.h(((long) (com.yunke.helper.task.data.k.s() * 1000)));
                                com.yunke.helper.accessibility.n.N0(v1_0);
                                if ((!com.yunke.helper.task.data.k.w()) || (android.text.TextUtils.isEmpty(v5_2))) {
                                    return;
                                } else {
                                    com.yunke.helper.task.data.k.S(v5_2);
                                    return;
                                }
                            }
                        }
                    }
                } else {
                    if (!com.yunke.helper.task.data.k.e(v4_2)) {
                        com.yunke.helper.task.data.k.b(v4_2);
                        com.yunke.helper.accessibility.n.N0(v1_0);
                        return;
                    }
                }
            }
            if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p11.c())) {
                if (com.yunke.helper.task.TaskId.assertTaskId(16)) {
                    com.yunke.helper.task.data.k.T(1);
                }
                com.yunke.helper.task.TaskId.stop();
            } else {
                com.yunke.helper.accessibility.n.z0(p10);
                com.yunke.helper.w0.h(1300);
                this.d(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_NEW_FRIEND_MOBILE_WECHAT_LIST_VIEW), p11);
                return;
            }
        }
        return;
    }

    private void e()
    {
        if (com.yunke.helper.accessibility.n.T("正在获取朋友信息") != null) {
            com.yunke.helper.w0.i();
            this.e();
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        com.yunke.helper.w0.g();
        this.e();
        com.yunke.helper.w0.g();
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.account.bind.ui.MobileFriendUI")) {
            com.yunke.helper.a0.n().p().o("fl_window_task_cancel");
            com.yunke.helper.a0.n().p().j0(1);
            com.yunke.helper.w0.h(2000);
            com.yunke.util.h v3_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_NEW_FRIEND_MOBILE_WECHAT_LIST_VIEW);
            if (v3_4 == null) {
                com.yunke.helper.w0.j();
                com.yunke.util.h v3_7 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_NEW_FRIEND_MOBILE_WECHAT_LIST_VIEW);
                if (v3_7 == null) {
                    com.yunke.helper.task.TaskId.stop();
                    return;
                } else {
                    if (!com.yunke.helper.task.TaskId.assertTaskId(129)) {
                        if (!com.yunke.helper.task.TaskId.assertTaskId(125)) {
                            this.d(v3_7, new com.yunke.util.h());
                            return;
                        } else {
                            this.b(new com.yunke.util.h());
                            return;
                        }
                    } else {
                        this.c(new com.yunke.util.h());
                        return;
                    }
                }
            } else {
                if (!com.yunke.helper.task.TaskId.assertTaskId(129)) {
                    if (!com.yunke.helper.task.TaskId.assertTaskId(125)) {
                        this.d(v3_4, new com.yunke.util.h());
                        return;
                    } else {
                        this.b(new com.yunke.util.h());
                        return;
                    }
                } else {
                    this.c(new com.yunke.util.h());
                    return;
                }
            }
        } else {
            return;
        }
    }

    public void c(com.yunke.util.h p14)
    {
        long v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_NEW_FRIEND_MOBILE_WECHAT_LIST_VIEW);
        if ((v0_1 != 0) && (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.account.bind.ui.MobileFriendUI"))) {
            p14.b = "";
            int v2 = 0;
            while (v2 < v0_1.getChildCount()) {
                android.view.accessibility.AccessibilityNodeInfo v3_1 = v0_1.getChild(v2);
                com.yunke.repository.db.AppDB$Companion v4_1 = com.yunke.helper.accessibility.n.N(v3_1, com.yunke.helper.util.WechatUI.ID_ADD_NEW_FRIEND_MOBILE_CONTACT_ACCEPT_BTN);
                com.yunke.repository.db.table.WechatFriendInformationModel v5_3 = com.yunke.helper.accessibility.n.N(v3_1, com.yunke.helper.util.WechatUI.ID_ADD_NEW_FRIEND_MOBILE_WECHAT_NICK_NAME);
                String v9 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(v3_1, com.yunke.helper.util.WechatUI.ID_ADD_FRIEND_NAME));
                com.yunke.repository.db.table.WechatFriendInformationModel v5_4 = com.yunke.helper.accessibility.n.g0(v5_3);
                String v6_2 = com.yunke.helper.accessibility.n.g0(v4_1);
                p14.b = v9;
                if (!android.text.TextUtils.isEmpty(v9)) {
                    String v12;
                    if (android.text.TextUtils.isEmpty(v5_4)) {
                        v12 = "";
                    } else {
                        com.yunke.repository.db.table.WechatFriendInformationModel v5_5 = com.yunke.helper.util.h.y(v5_4, "微信:");
                        if (!android.text.TextUtils.isEmpty(v5_5)) {
                            v12 = v5_5;
                        } else {
                            v2++;
                        }
                    }
                    if (!com.yunke.helper.task.data.g.q(v9)) {
                        com.yunke.helper.task.data.g.a(v9);
                        com.yunke.helper.task.data.g.D(v9);
                        if ((v4_1 == null) || (!"已添加".equals(v6_2))) {
                            if (com.yunke.repository.db.AppDB.Companion.get(com.yunke.helper.a0.n().p().a()).getAddressBookFriendDao().addressBookFriendQuery(v12, v9) == null) {
                                com.yunke.helper.w0.i();
                                com.yunke.helper.accessibility.n.N0(v3_1);
                                return;
                            }
                        } else {
                            com.yunke.repository.db.AppDB$Companion v4_8 = com.yunke.repository.db.AppDB.Companion;
                            if (v4_8.get(com.yunke.helper.a0.n().p().a()).getWechatFriendInformationDao().wechatFriendInformationQueryAddressBookFriendFromModel(2, v9, com.yunke.common.i.d().getUserId(), com.yunke.helper.task.data.g.o(), v12) == null) {
                                com.yunke.helper.w0.i();
                                com.yunke.helper.accessibility.n.N0(v3_1);
                                v4_8.get(com.yunke.helper.a0.n().p().a()).getAddressBookFriendDao().addressBookFriendDelete(v9, v12);
                                return;
                            }
                        }
                    }
                }
            }
            if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p14.c())) {
                com.yunke.helper.w0.i();
                com.yunke.helper.accessibility.n.L0();
                com.yunke.helper.task.TaskId.stop();
            } else {
                com.yunke.helper.accessibility.n.z0(v0_1);
                com.yunke.helper.w0.h(1300);
                this.c(p14);
                return;
            }
        }
        return;
    }
}
