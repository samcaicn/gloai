package com.yunke.helper.action;
public class ActionShareSearchFriend implements com.yunke.helper.action.Action {

    public ActionShareSearchFriend()
    {
        return;
    }

    private void b()
    {
        com.yunke.helper.w0.g();
        com.yunke.helper.a0$i v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
        if (v0_2 == null) {
            com.yunke.helper.w0.j();
            v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
        }
        if (v0_2 == null) {
            v0_2 = com.yunke.helper.accessibility.n.C("android.widget.TextView", "多选");
        }
        if ((v0_2 == null) || (!"多选".equals(com.yunke.helper.accessibility.n.g0(v0_2)))) {
            com.yunke.util.j.c("选择页面111111", "当前没有多选，准备结束");
            com.yunke.helper.task.TaskId.stop("该类型暂不支持转发！");
            return;
        } else {
            com.yunke.helper.accessibility.n.N0(v0_2);
            com.yunke.helper.a0.n().p().p0(1);
            com.yunke.helper.w0.i();
            com.yunke.helper.a0$i v0_8 = com.yunke.helper.accessibility.n.T("从通讯录选择");
            com.yunke.util.j.a("选择页面111111", "5555");
            if (v0_8 == null) {
                com.yunke.util.j.a("选择页面111111", "6666");
                v0_8 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SHARE_CHOOSE_ADDRESS_BOOK_TEXT);
            }
            if (v0_8 != null) {
                com.yunke.util.j.a("选择页面111111", "7777");
                com.yunke.helper.a0$i v0_11 = com.yunke.helper.accessibility.n.j0(v0_8);
                com.yunke.helper.accessibility.n.S0(((float) v0_11.centerX()), ((float) (v0_11.bottom - (v0_11.height() / 3))));
            }
            com.yunke.helper.w0.h(500);
            com.yunke.helper.a0.n().p().p0(0);
            return;
        }
    }

    private void c()
    {
        com.yunke.util.j.c("ActionShareSearchFriend", "searchFriend");
        String v0_2 = com.yunke.helper.task.data.j.f();
        if (v0_2 == null) {
            com.yunke.helper.accessibility.n.L0();
            com.yunke.helper.w0.i();
            com.yunke.helper.accessibility.n.L0();
            com.yunke.helper.task.TaskId.stop();
            return;
        } else {
            if (com.yunke.helper.task.data.j.t(v0_2.getFriendWxid())) {
                this.c();
                return;
            } else {
                String v0_3;
                com.yunke.helper.task.data.j.c(v0_2.getFriendWxid());
                com.yunke.helper.w0.i();
                if (!v0_2.getFriendWxid().startsWith("wxid_")) {
                    com.yunke.util.j.c("ActionShareSearchFriend", "     searchWxid");
                    com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT), v0_2.getFriendWxid());
                    com.yunke.helper.w0.i();
                    v0_3 = this.e(v0_2.getFriendWxid());
                } else {
                    com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT), v0_2.getFriendNickName());
                    com.yunke.util.j.c("ActionShareSearchFriend", "friend.getFriendWxid().startsWith(");
                    com.yunke.helper.w0.i();
                    v0_3 = this.d(v0_2.getFriendNickName());
                }
                if (v0_3 == null) {
                    com.yunke.util.j.c("ActionShareSearchFriend", "找不到下一个");
                    this.c();
                    return;
                } else {
                    com.yunke.helper.accessibility.n.N0(v0_3);
                    com.yunke.helper.w0.i();
                    com.yunke.helper.task.data.n.e();
                    this.f("");
                    return;
                }
            }
        }
    }

    private android.view.accessibility.AccessibilityNodeInfo d(String p7)
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND);
        if (v0_1 == null) {
            com.yunke.helper.w0.h(2000);
            v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND);
        }
        if (v0_1 != null) {
            int v1 = 0;
            while (v1 < v0_1.getChildCount()) {
                android.view.accessibility.AccessibilityNodeInfo v2_1 = v0_1.getChild(v1);
                if (v2_1 != null) {
                    android.view.accessibility.AccessibilityNodeInfo v2_2 = com.yunke.helper.accessibility.n.N(v2_1, com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD);
                    boolean v3_1 = com.yunke.helper.accessibility.n.g0(v2_2);
                    if (!android.text.TextUtils.isEmpty(v3_1)) {
                        String v4_2 = new StringBuilder();
                        v4_2.append("nodeInfosById.getText().toString():  ");
                        v4_2.append(v3_1);
                        com.yunke.util.j.c("ActionShareSearchFriend", v4_2.toString());
                        if (p7.equals(v3_1)) {
                            return v2_2;
                        }
                    }
                }
                v1++;
            }
        }
        return 0;
    }

    private android.view.accessibility.AccessibilityNodeInfo e(String p6)
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND);
        if (v0_1 == null) {
            com.yunke.helper.w0.h(2000);
            v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND);
        }
        if (v0_1 != null) {
            int v1 = 0;
            while (v1 < v0_1.getChildCount()) {
                android.view.accessibility.AccessibilityNodeInfo v2_1 = v0_1.getChild(v1);
                if (v2_1 != null) {
                    android.view.accessibility.AccessibilityNodeInfo v2_2 = com.yunke.helper.accessibility.n.N(v2_1, com.yunke.helper.util.WechatUI.ID_WECHAT_WID);
                    boolean v3_1 = com.yunke.helper.accessibility.n.g0(v2_2);
                    if (!android.text.TextUtils.isEmpty(v3_1)) {
                        com.yunke.util.j.c("ActionShareSearchFriend", v3_1);
                        if (v3_1.substring(5).trim().equals(p6)) {
                            return v2_2;
                        }
                    }
                }
                v1++;
            }
        }
        return 0;
    }

    private void f(String p2)
    {
        if (!android.text.TextUtils.isEmpty(p2)) {
            android.view.accessibility.AccessibilityNodeInfo v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SHARE_FRIEND_DIALOG_EDITTEXT);
            if (v0_2 == null) {
                v0_2 = com.yunke.helper.accessibility.n.I("android.widget.EditText");
            }
            com.yunke.helper.accessibility.n.C1(v0_2, p2);
            com.yunke.helper.w0.g();
        }
        android.view.accessibility.AccessibilityNodeInfo v2_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
        if (v2_2 == null) {
            com.yunke.helper.util.h.i();
        } else {
            com.yunke.helper.accessibility.n.N0(v2_2);
        }
        com.yunke.helper.w0.i();
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        com.yunke.helper.w0.h(2000);
        com.yunke.util.j.d("---ActionShareSearchFriend---");
        if (!com.yunke.helper.task.data.j.v()) {
            com.yunke.util.j.c("ActionShareSearchFriend", "--0000");
            if (com.yunke.helper.task.data.j.l() != 0) {
                com.yunke.util.j.c("ActionShareSearchFriend", "--2222");
                if (com.yunke.helper.task.data.j.w()) {
                    String v0_3;
                    com.yunke.util.j.d("--4444");
                    com.yunke.helper.w0.i();
                    com.yunke.helper.util.h.i();
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                    com.yunke.helper.w0.h(600);
                    if (!com.yunke.helper.task.TaskId.assertTaskId(148)) {
                        v0_3 = "";
                    } else {
                        v0_3 = com.yunke.helper.task.data.j.o();
                    }
                    this.f(v0_3);
                    com.yunke.helper.task.data.j.F(0);
                    if ((com.yunke.helper.task.TaskId.assertTaskId(136)) || (com.yunke.helper.task.TaskId.assertTaskId(148))) {
                        com.yunke.helper.task.data.j.d();
                    }
                    com.yunke.helper.w0.h(1000);
                    com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.ui.chatting.ChattingUI");
                    return;
                } else {
                    com.yunke.util.j.c("ActionShareSearchFriend", "--3333");
                    this.b();
                    return;
                }
            } else {
                com.yunke.util.j.c("ActionShareSearchFriend", "--1111");
                com.yunke.helper.action.WechatCurrentActivity v3_13 = com.yunke.helper.accessibility.n.T("搜索");
                if (v3_13 != null) {
                    com.yunke.helper.accessibility.n.N0(v3_13);
                }
                this.c();
                return;
            }
        } else {
            com.yunke.helper.accessibility.n.L0();
            com.yunke.helper.w0.i();
            com.yunke.helper.accessibility.n.L0();
            com.yunke.helper.w0.i();
            com.yunke.helper.accessibility.n.L0();
            com.yunke.helper.task.TaskId.stop();
            return;
        }
    }
}
