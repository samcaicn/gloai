package com.yunke.helper.action;
public class ActionChooseShareFriend implements com.yunke.helper.action.Action {

    public ActionChooseShareFriend()
    {
        return;
    }

    private void b()
    {
        com.yunke.util.j.c("ActionChooseShareFriend", "---clickPopSendDialog--");
        com.yunke.helper.w0.h(2500);
        if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.o.C())) {
            com.yunke.util.j.c("ActionChooseShareFriend", "---clickPopSendDialog--11111");
            com.yunke.helper.util.h.z(com.yunke.helper.task.data.o.C());
        }
        com.yunke.helper.w0.h(2300);
        com.yunke.util.j.c("ActionChooseShareFriend", "---clickPopSendDialog--输入完成准备获取输入框");
        int v0_4 = com.yunke.helper.util.h.w();
        if ((v0_4 != 0) && (!v0_4.isVisibleToUser())) {
            com.yunke.util.j.c("ActionChooseShareFriend", "---clickPopSendDialog--返回一下重新获取");
            com.yunke.helper.accessibility.n.L0();
            com.yunke.helper.w0.h(1000);
        }
        com.yunke.helper.util.h.i();
        com.yunke.util.j.c("ActionChooseShareFriend", "---clickPopSendDialog--22222");
        com.yunke.helper.w0.h(1500);
        if ((!com.yunke.helper.task.data.o.u()) && (!com.yunke.helper.action.SayHelloMem.z())) {
            return;
        } else {
            com.yunke.util.j.c("ActionChooseShareFriend", "---clickPopSendDialog--33333");
            com.yunke.helper.task.data.o0.K(1);
            com.yunke.helper.task.TaskId.stop();
            return;
        }
    }

    private void c(String p8, String p9, int p10)
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND);
        if (v0_1 != null) {
            String v1 = "";
            long v2_1 = 0;
            while (v2_1 < v0_1.getChildCount()) {
                android.view.accessibility.AccessibilityNodeInfo v3_0 = v0_1.getChild(v2_1);
                android.view.accessibility.AccessibilityNodeInfo v4_1 = com.yunke.helper.accessibility.n.S(v3_0, "更多联系人");
                android.view.accessibility.AccessibilityNodeInfo v3_1 = com.yunke.helper.accessibility.n.N(v3_0, com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD);
                String v5_1 = com.yunke.helper.accessibility.n.g0(v3_1);
                if ((android.text.TextUtils.isEmpty(v5_1)) || (!p8.equals(v5_1))) {
                    if (v4_1 != null) {
                        com.yunke.helper.accessibility.n.N0(v4_1);
                        com.yunke.helper.w0.j();
                        this.c(p8, v1, p10);
                    }
                    v2_1++;
                    v1 = v5_1;
                } else {
                    com.yunke.helper.accessibility.n.N0(v3_1);
                    return;
                }
            }
            if (p10 < 3) {
                if (v1.equals(p9)) {
                    p10++;
                }
                com.yunke.helper.accessibility.n.z0(v0_1);
                com.yunke.helper.w0.h(1300);
                this.c(p8, v1, p10);
            }
        }
        return;
    }

    private void d(String p4)
    {
        com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_RECIPIENT_TEXT_BOX), p4);
        com.yunke.helper.action.SayHelloMem.a(p4);
        com.yunke.helper.w0.h(1500);
        android.view.accessibility.AccessibilityNodeInfo v0_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_CHOOSE_BOX);
        if (v0_6 == null) {
            android.view.accessibility.AccessibilityNodeInfo v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONVERSATION_TITLE);
            if ((v0_2 != null) && (android.text.TextUtils.equals(com.yunke.helper.accessibility.n.g0(v0_2), p4))) {
                com.yunke.helper.accessibility.n.N0(v0_2);
                com.yunke.helper.task.data.n.e();
                com.yunke.helper.w0.g();
            }
        } else {
            String v1_2 = com.yunke.helper.accessibility.n.N(v0_6.getParent(), com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD);
            if ((v1_2 != null) && (android.text.TextUtils.equals(com.yunke.helper.accessibility.n.g0(v1_2), p4))) {
                com.yunke.helper.accessibility.n.N0(v0_6);
                com.yunke.helper.task.data.n.e();
                com.yunke.helper.w0.g();
                return;
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p8)
    {
        com.yunke.util.j.c("ActionChooseShareFriend", "-----ActionChooseShareFriend------进来了");
        String v1_3 = 0;
        if (!com.yunke.helper.task.TaskId.assertTaskId(103)) {
            if (!com.yunke.helper.task.data.o.z()) {
                com.yunke.helper.w0.g();
                com.yunke.helper.action.WechatCurrentActivity v8_17 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                if (v8_17 == null) {
                    com.yunke.helper.w0.j();
                    v8_17 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                }
                if (v8_17 == null) {
                    v8_17 = com.yunke.helper.accessibility.n.C("android.widget.TextView", "多选");
                }
                if (v8_17 == null) {
                    com.yunke.helper.action.WechatCurrentActivity v8_31 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_ONE_GROUP);
                    if ((v8_31 != null) && ("创建新聊天".equals(com.yunke.helper.accessibility.n.g0(v8_31)))) {
                        com.yunke.helper.accessibility.n.N0(v8_31);
                        com.yunke.helper.action.SayHelloMem.I();
                    }
                } else {
                    String v4_0 = com.yunke.helper.accessibility.n.g0(v8_17);
                    String v5_1 = new StringBuilder();
                    v5_1.append("---nodeInfosById1---nodeInfosById1--");
                    v5_1.append(v4_0);
                    com.yunke.util.j.c("ActionChooseShareFriend", v5_1.toString());
                    if (!android.text.TextUtils.equals("多选", v4_0.trim())) {
                        if ((!android.text.TextUtils.isEmpty(v4_0)) && ((v4_0.trim().contains("发送")) || (v4_0.trim().contains("完成")))) {
                            com.yunke.util.j.c("ActionChooseShareFriend", "-----DDDDDD----");
                            if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.transmit.SelectConversationUI")) {
                                com.yunke.helper.accessibility.n.N0(v8_17);
                                this.b();
                                return;
                            } else {
                                com.yunke.util.j.c("ActionChooseShareFriend", "-----当前不是这个界面，但是进来了----");
                                return;
                            }
                        }
                    } else {
                        com.yunke.helper.accessibility.n.N0(v8_17);
                    }
                    com.yunke.helper.a0.n().p().o("fl_window_task_cancel");
                    com.yunke.helper.a0.n().p().k0(Float.valueOf(1058642330));
                    com.yunke.helper.w0.h(2000);
                    com.yunke.helper.action.WechatCurrentActivity v8_3 = com.yunke.helper.accessibility.n.T("从通讯录选择");
                    if (v8_3 == null) {
                        v8_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SHARE_CHOOSE_ADDRESS_BOOK_TEXT);
                    }
                    if (v8_3 == null) {
                        com.yunke.helper.action.WechatCurrentActivity v8_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_ONE_GROUP);
                        if ((v8_5 != null) && ("更多联系人".equals(com.yunke.helper.accessibility.n.g0(v8_5)))) {
                            com.yunke.helper.accessibility.n.N0(v8_5);
                        }
                    } else {
                        com.yunke.helper.action.WechatCurrentActivity v8_6 = com.yunke.helper.accessibility.n.j0(v8_3);
                        com.yunke.helper.accessibility.n.S0(((float) v8_6.centerX()), ((float) (v8_6.bottom - (v8_6.height() / 3))));
                    }
                    com.yunke.helper.w0.h(20);
                    com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.ui.contact.SelectContactUI");
                    return;
                }
            } else {
                com.yunke.util.j.c("ActionChooseShareFriend", "-----ActionChooseShareFriend------去点击发送按钮---");
                if (com.yunke.helper.task.TaskId.assertTaskId(53)) {
                    com.yunke.helper.task.data.o.L();
                }
                com.yunke.helper.action.WechatCurrentActivity v8_16 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append("=====nodeInfosById---");
                if (v8_16 != null) {
                    v1_3 = 1;
                }
                v2_1.append(v1_3);
                com.yunke.util.j.c("ActionChooseShareFriend", v2_1.toString());
                com.yunke.helper.accessibility.n.N0(v8_16);
                com.yunke.helper.task.data.o.v();
                this.b();
                return;
            }
        } else {
            com.yunke.helper.w0.h(2000);
            com.yunke.helper.action.WechatCurrentActivity v8_19 = com.yunke.helper.accessibility.n.T("搜索");
            if (v8_19 != null) {
                com.yunke.helper.accessibility.n.N0(v8_19);
            }
            com.yunke.helper.w0.i();
            com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT), com.yunke.helper.action.SayHelloMem.D());
            com.yunke.helper.w0.i();
            this.c(com.yunke.helper.action.SayHelloMem.D(), "", 0);
            com.yunke.helper.w0.j();
            com.yunke.helper.action.WechatCurrentActivity v8_25 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
            if (v8_25 != null) {
                com.yunke.helper.accessibility.n.N0(v8_25);
                com.yunke.helper.w0.i();
                com.yunke.helper.action.WechatCurrentActivity v8_28 = com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON), "留在微信");
                if (v8_28 != null) {
                    com.yunke.helper.accessibility.n.N0(v8_28);
                    return;
                }
            }
        }
        return;
    }
}
