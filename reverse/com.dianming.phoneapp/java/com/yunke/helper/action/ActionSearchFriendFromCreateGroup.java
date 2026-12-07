package com.yunke.helper.action;
public class ActionSearchFriendFromCreateGroup implements com.yunke.helper.action.Action {

    public ActionSearchFriendFromCreateGroup()
    {
        return;
    }

    private void b(String p5)
    {
        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_RECIPIENT_TEXT_BOX);
        com.yunke.helper.w0.i();
        android.view.accessibility.AccessibilityNodeInfo v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_LABLE);
        int v1 = 0;
        while ((v0_2 != null) && (v1 < v0_2.getChildCount())) {
            android.view.accessibility.AccessibilityNodeInfo v2_0 = v0_2.getChild(v1);
            if (!p5.equals(com.yunke.helper.accessibility.n.g0(v2_0))) {
                v1++;
            } else {
                com.yunke.helper.accessibility.n.N0(v2_0);
                return;
            }
        }
        com.yunke.helper.accessibility.n.L0();
        com.yunke.helper.task.TaskId.stop("暂未找到标签");
        return;
    }

    private void c(String p4)
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_WINDOW_CONFIRM);
        if ((v0_1 == null) || (!v0_1.isEnabled())) {
            com.yunke.util.j.c("wxz", "noback");
            com.yunke.helper.task.data.a0.C(1);
            com.yunke.helper.accessibility.n.L0();
            com.yunke.helper.w0.i();
            if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.contact.SelectContactUI")) {
                com.yunke.util.j.c("wxz", "nobackTTT");
                com.yunke.helper.accessibility.n.L0();
            }
            return;
        } else {
            com.yunke.util.j.c("wxz", "back isEnabled");
            com.yunke.helper.accessibility.n.N0(v0_1);
            com.yunke.helper.util.h.a(p4);
            return;
        }
    }

    private void d(com.yunke.util.h p7)
    {
        boolean v1_2 = com.yunke.helper.task.data.h.k(1);
        if (!android.text.TextUtils.isEmpty(v1_2)) {
            long v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_LABLE);
            if (v0_3 != 0) {
                p7.b = "";
                int v3 = 0;
                while (v3 < v0_3.getChildCount()) {
                    android.view.accessibility.AccessibilityNodeInfo v4_1 = v0_3.getChild(v3);
                    p7.b = com.yunke.util.h.b(v4_1);
                    if (!v1_2.equals(com.yunke.helper.accessibility.n.g0(v4_1))) {
                        v3++;
                    } else {
                        com.yunke.helper.accessibility.n.N0(v4_1);
                        return;
                    }
                }
                if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p7.c())) {
                    com.yunke.helper.task.data.h.k(0);
                    this.g("1");
                } else {
                    com.yunke.helper.accessibility.n.z0(v0_3);
                    com.yunke.helper.w0.h(1300);
                    this.d(p7);
                    return;
                }
            }
            return;
        } else {
            com.yunke.helper.task.data.h.U(1);
            com.yunke.helper.accessibility.n.L0();
            return;
        }
    }

    private void e(android.view.accessibility.AccessibilityNodeInfo p4)
    {
        String v4_1 = com.yunke.helper.accessibility.n.g0(p4);
        if (!android.text.TextUtils.isEmpty(v4_1)) {
            String v0_8 = new StringBuilder();
            v0_8.append("---换群弹窗--");
            v0_8.append(v4_1);
            com.yunke.util.j.c("wxz", v0_8.toString());
            if (!v4_1.contains("群主或管理员已启用“群聊邀请确认”，邀请朋友进群可向群主或群管理员描述原因。")) {
                if (!v4_1.contains("当前群聊人数较多。为减少打扰，对方同意邀请后才会进入群聊，现在邀请？")) {
                    com.yunke.helper.w0.h(500);
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
                    this.f();
                } else {
                    com.yunke.helper.w0.h(500);
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
                    this.f();
                }
            } else {
                com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SHARE_FRIEND_DIALOG_EDITTEXT), com.yunke.helper.task.data.q.i());
                com.yunke.helper.w0.h(500);
                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
                this.f();
            }
        }
        com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.chatroom.ui.ChatroomInfoUI");
        return;
    }

    private void f()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_4 = com.yunke.helper.accessibility.n.I("android.widget.ProgressBar");
        if ((com.yunke.helper.accessibility.n.T("正在发送邀请") == null) && (v0_4 == null)) {
            android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NOT_ADDED_POP);
            if (v0_1 == null) {
                com.yunke.helper.w0.h(500);
                v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NOT_ADDED_POP);
            }
            this.e(v0_1);
            return;
        } else {
            com.yunke.helper.w0.i();
            this.f();
            return;
        }
    }

    private void g(String p5)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("---scrollTop---");
        v0_1.append(p5);
        com.yunke.util.j.d(v0_1.toString());
        com.yunke.helper.w0.h(1000);
        String v2_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_LABLE);
        if (v2_1 == null) {
            com.yunke.util.j.d("nodeInfosById ============= null");
            return;
        } else {
            if (!com.yunke.helper.accessibility.n.F1(v2_1)) {
                String v2_4 = new StringBuilder();
                v2_4.append("---s到达了顶部---");
                v2_4.append(p5);
                com.yunke.util.j.d(v2_4.toString());
                com.yunke.helper.w0.h(1000);
                if (!p5.equals("1")) {
                    if (p5.equals("2")) {
                        this.b(com.yunke.helper.task.data.h.r());
                    }
                    return;
                } else {
                    this.d(new com.yunke.util.h());
                    return;
                }
            } else {
                com.yunke.helper.w0.h(1000);
                return;
            }
        }
    }

    private void h(String p10)
    {
        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_RECIPIENT_TEXT_BOX);
        com.yunke.helper.w0.g();
        com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_RECIPIENT_TEXT_BOX), p10);
        com.yunke.helper.w0.j();
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CARD_SEARCH_LIST);
        if (v0_1 == null) {
            com.yunke.helper.w0.h(1500);
            v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CARD_SEARCH_LIST);
        }
        if (v0_1 != null) {
            if (v0_1.getChildCount() <= 0) {
                com.yunke.helper.w0.h(1500);
                v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CARD_SEARCH_LIST);
            }
            int v1_1 = 0;
            while ((v0_1 != null) && (v1_1 < v0_1.getChildCount())) {
                boolean v2_1 = v0_1.getChild(v1_1);
                int v3_2 = com.yunke.helper.accessibility.n.N(v2_1, com.yunke.helper.util.WechatUI.ID_FROM_BOOK_FRIENG);
                android.view.accessibility.AccessibilityNodeInfo v4_1 = com.yunke.helper.accessibility.n.N(v2_1, com.yunke.helper.util.WechatUI.ID_FRIEND_CHOOSE_BOX);
                boolean v2_2 = com.yunke.helper.accessibility.n.N(v2_1, com.yunke.helper.util.WechatUI.ID_WECHAT_WID);
                int v3_3 = com.yunke.helper.accessibility.n.g0(v3_2);
                if (v4_1 != null) {
                    boolean v2_3 = com.yunke.helper.accessibility.n.g0(v2_2);
                    if (android.text.TextUtils.isEmpty(v2_3)) {
                        if ((!android.text.TextUtils.isEmpty(v3_3)) && (p10.equals(v3_3))) {
                            com.yunke.util.j.c("wxz", "click33333:");
                            com.yunke.helper.w0.h(2500);
                            com.yunke.helper.accessibility.n.N0(v4_1);
                            return;
                        }
                    } else {
                        int v3_5 = new StringBuilder();
                        v3_5.append("toString:");
                        v3_5.append(v2_3);
                        com.yunke.util.j.c("wxz", v3_5.toString());
                        if (!v2_3.startsWith("微信号")) {
                            if (v2_3.startsWith("昵称: ")) {
                                v2_3.substring(4);
                                if (p10.equals(v2_3.substring(4))) {
                                    com.yunke.helper.w0.h(2500);
                                    com.yunke.helper.accessibility.n.N0(v4_1);
                                    com.yunke.util.j.c("wxz", "click昵称:");
                                    return;
                                }
                            }
                        } else {
                            v2_3.substring(5);
                            if (p10.equals(v2_3.substring(5))) {
                                com.yunke.helper.w0.h(2500);
                                com.yunke.helper.accessibility.n.N0(v4_1);
                                com.yunke.util.j.c("wxz", "click微信号:");
                                return;
                            }
                        }
                    }
                }
                v1_1++;
            }
        }
        return;
    }

    private void i(String p13, String p14)
    {
        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_RECIPIENT_TEXT_BOX);
        com.yunke.helper.w0.g();
        com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_RECIPIENT_TEXT_BOX), p13);
        com.yunke.helper.w0.j();
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND);
        if (v0_1 != null) {
            int v3 = 0;
            int v4 = 0;
            while (v4 < v0_1.getChildCount()) {
                boolean v5_1 = v0_1.getChild(v4);
                boolean v6_1 = com.yunke.helper.accessibility.n.N(v5_1, com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD);
                android.view.accessibility.AccessibilityNodeInfo v7_1 = com.yunke.helper.accessibility.n.N(v5_1, com.yunke.helper.util.WechatUI.ID_FRIEND_CHOOSE_BOX);
                boolean v5_2 = com.yunke.helper.accessibility.n.N(v5_1, com.yunke.helper.util.WechatUI.ID_WECHAT_WID);
                String v8_1 = com.yunke.helper.accessibility.n.g0(v6_1);
                String v9 = com.yunke.helper.accessibility.n.g0(v5_2);
                if ((!v6_1) || ((v7_1 == null) || (android.text.TextUtils.isEmpty(v8_1)))) {
                    if ((v5_2) && ((v7_1 != null) && (!android.text.TextUtils.isEmpty(v9)))) {
                        boolean v5_5 = v9.substring(4);
                        if (((com.yunke.helper.task.TaskId.assertTaskId(131)) || ((com.yunke.helper.task.TaskId.assertTaskId(130)) || (com.yunke.helper.task.TaskId.assertTaskId(154)))) && (p13.equals(v5_5))) {
                            com.yunke.helper.w0.i();
                            com.yunke.helper.accessibility.n.N0(v7_1);
                            break;
                        }
                    }
                } else {
                    if (!android.text.TextUtils.isEmpty(v8_1)) {
                        if (!com.yunke.helper.task.TaskId.assertTaskId(116)) {
                            if ((!com.yunke.helper.task.TaskId.assertTaskId(131)) && ((!com.yunke.helper.task.TaskId.assertTaskId(130)) && (!com.yunke.helper.task.TaskId.assertTaskId(154)))) {
                                if (v8_1.substring(5).equals(p13)) {
                                    com.yunke.helper.accessibility.n.N0(v7_1);
                                }
                            } else {
                                if (p13.equals(v8_1)) {
                                    com.yunke.helper.w0.i();
                                    com.yunke.helper.accessibility.n.N0(v7_1);
                                    if (!com.yunke.helper.task.TaskId.assertTaskId(154)) {
                                        break;
                                    }
                                    com.yunke.helper.task.data.n.e();
                                    break;
                                }
                            }
                        } else {
                            if (v8_1.equals(p13)) {
                                if (!v7_1.isChecked()) {
                                    com.yunke.helper.accessibility.n.N0(v7_1);
                                }
                                v3 = 1;
                                break;
                            }
                        }
                    }
                }
                v4++;
            }
            if (com.yunke.helper.task.TaskId.assertTaskId(116)) {
                String v14_1;
                boolean v13_4 = new com.yunke.common.net.request.TaskBatchNewsBody().setId(p14);
                if (v3 == 0) {
                    v14_1 = "3";
                } else {
                    v14_1 = "2";
                }
                com.yunke.helper.task.data.a0.a(v13_4.setStatus(v14_1));
            }
        }
        if ((!com.yunke.helper.task.TaskId.assertTaskId(116)) && (!com.yunke.helper.task.TaskId.assertTaskId(154))) {
            boolean v13_8 = com.yunke.helper.action.CreateGroupMem.a();
            if ((v13_8) && (!android.text.TextUtils.isEmpty(v13_8))) {
                com.yunke.helper.w0.j();
                this.i(v13_8, "");
            }
        }
        return;
    }

    private void j()
    {
        com.yunke.helper.w0.h(3000);
        android.view.accessibility.AccessibilityNodeInfo v1 = com.yunke.helper.accessibility.n.I("android.widget.ProgressBar");
        if ((com.yunke.helper.accessibility.n.T("正在添加联系人") == null) && (v1 == null)) {
            if (com.yunke.helper.accessibility.n.I("android.widget.ProgressBar") == null) {
                android.view.accessibility.AccessibilityNodeInfo v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NOT_ADDED_POP);
                if (v0_3 == null) {
                    com.yunke.helper.w0.h(500);
                    v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NOT_ADDED_POP);
                }
                this.e(v0_3);
                return;
            } else {
                com.yunke.helper.w0.i();
                this.j();
                return;
            }
        } else {
            com.yunke.helper.w0.i();
            this.j();
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p6)
    {
        if (!com.yunke.helper.task.TaskId.assertTaskId(116)) {
            if ((!com.yunke.helper.task.TaskId.assertTaskId(139)) && ((!com.yunke.helper.task.TaskId.assertTaskId(140)) && (!com.yunke.helper.task.TaskId.assertTaskId(151)))) {
                if (!com.yunke.helper.task.TaskId.assertTaskId(167)) {
                    if (!com.yunke.helper.task.TaskId.assertTaskId(154)) {
                        if ((!com.yunke.helper.task.TaskId.assertTaskId(131)) && (!com.yunke.helper.task.TaskId.assertTaskId(130))) {
                            if (!com.yunke.helper.task.TaskId.assertTaskId(146)) {
                                String v6_37 = com.yunke.helper.action.CreateGroupMem.a();
                                if ((v6_37 != null) && (!android.text.TextUtils.isEmpty(v6_37))) {
                                    this.i(v6_37, "");
                                    com.yunke.helper.w0.i();
                                    if (!com.yunke.helper.task.TaskId.assertTaskId(98)) {
                                        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                                        return;
                                    } else {
                                        this.c("");
                                        return;
                                    }
                                }
                            } else {
                                String v6_43 = com.yunke.helper.task.data.q.f().iterator();
                                while (v6_43.hasNext()) {
                                    String v0_4 = ((String) v6_43.next());
                                    String v1_11 = new StringBuilder();
                                    v1_11.append("getmFriendKey:");
                                    v1_11.append(v0_4);
                                    com.yunke.util.j.c("wxz", v1_11.toString());
                                    this.h(v0_4);
                                }
                                com.yunke.helper.task.data.n.e();
                                com.yunke.helper.task.data.q.z(1);
                                this.c(com.yunke.helper.task.data.q.i());
                                this.j();
                                return;
                            }
                        } else {
                            String v6_46 = com.yunke.helper.task.data.g.h();
                            if ((v6_46 != null) && (v6_46.size() > 0)) {
                                String v6_47 = v6_46.iterator();
                                while (v6_47.hasNext()) {
                                    this.i(((String) v6_47.next()), "");
                                }
                                com.yunke.helper.w0.i();
                                com.yunke.helper.task.data.g.E(1);
                                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                            }
                        }
                    } else {
                        String v6_2 = com.yunke.helper.task.data.h.x().iterator();
                        while (v6_2.hasNext()) {
                            this.i(((String) v6_2.next()), "");
                        }
                        com.yunke.helper.task.data.h.U(1);
                        com.yunke.helper.w0.i();
                        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                        return;
                    }
                } else {
                    if (com.yunke.helper.task.data.h.C()) {
                        com.yunke.helper.w0.i();
                        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                        return;
                    } else {
                        if (!"0".equals(com.yunke.helper.task.data.h.n())) {
                            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_RECIPIENT_TEXT_BOX);
                            com.yunke.helper.w0.i();
                            this.g("2");
                            return;
                        } else {
                            if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.h.k(1))) {
                                com.yunke.helper.task.data.h.U(1);
                                com.yunke.helper.w0.i();
                                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                                return;
                            } else {
                                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_RECIPIENT_TEXT_BOX);
                                com.yunke.helper.w0.i();
                                this.g("1");
                                return;
                            }
                        }
                    }
                }
            } else {
                if (com.yunke.helper.task.data.h.C()) {
                    com.yunke.helper.w0.i();
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                    return;
                } else {
                    if (!com.yunke.helper.task.TaskId.assertTaskId(151)) {
                        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_RECIPIENT_TEXT_BOX);
                        com.yunke.helper.w0.i();
                        this.g("2");
                        return;
                    } else {
                        if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.h.k(1))) {
                            com.yunke.helper.task.data.h.U(1);
                            com.yunke.helper.task.TaskId.stop();
                            return;
                        } else {
                            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_RECIPIENT_TEXT_BOX);
                            com.yunke.helper.w0.i();
                            this.g("1");
                            return;
                        }
                    }
                }
            }
        } else {
            String v6_25 = com.yunke.helper.task.data.a0.j().getFriends().iterator();
            while (v6_25.hasNext()) {
                String v1_7 = ((com.yunke.common.net.entity.FriendsEntity) v6_25.next());
                if (com.yunke.helper.task.TaskId.get().mCurrentId >= 0) {
                    this.i(v1_7.getFriendNickname(), v1_7.getId());
                }
            }
            this.c("");
            return;
        }
        return;
    }
}
