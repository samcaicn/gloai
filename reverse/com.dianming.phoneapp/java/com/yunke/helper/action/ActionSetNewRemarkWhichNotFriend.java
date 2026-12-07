package com.yunke.helper.action;
public class ActionSetNewRemarkWhichNotFriend implements com.yunke.helper.action.Action {

    public ActionSetNewRemarkWhichNotFriend()
    {
        return;
    }

    private void b()
    {
        com.yunke.util.j.c("wxz", "ActionSetNewRemarkWhichNotFriend------clickLabel");
        com.yunke.helper.action.WechatCurrentActivity v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SET_REMARK_LABLE_LABLE_TEXTVIEW);
        if (v0_3 == null) {
            com.yunke.util.j.c("wxz", "ActionSetNewRemarkWhichNotFriend------nodeInfoLableTextView =========== null");
            com.yunke.helper.accessibility.n.f1(com.yunke.helper.util.WechatUI.ID_SET_REMARK_LABLE_LABLE_VIEWGROUP);
        } else {
            com.yunke.util.j.c("wxz", "ActionSetNewRemarkWhichNotFriend------nodeInfoLableTextView != null");
            com.yunke.helper.accessibility.n.e1(v0_3, 3);
        }
        com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.mm.plugin.label.ui.ContactLabelUI");
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p6)
    {
        if (((com.yunke.helper.task.TaskId.assertTaskId(2)) || ((com.yunke.helper.task.TaskId.assertTaskId(91)) || (com.yunke.helper.task.TaskId.assertTaskId(111)))) && (((!com.yunke.helper.util.g.f(com.yunke.helper.a0.n().p().a())) && ((com.yunke.helper.task.TaskId.assertTaskId(2)) && (!com.yunke.helper.task.data.k.A()))) || ((!com.yunke.helper.task.TaskId.assertTaskId(2)) && (!com.yunke.helper.task.data.a.H())))) {
            com.yunke.util.j.c("wxz", "ActionSetNewRemarkWhichNotFriend------获取备注来了啊");
            boolean v0_15 = com.yunke.helper.util.h.u();
            if ((v0_15) && ((com.yunke.helper.task.data.a.E()) || (com.yunke.helper.task.data.k.y()))) {
                boolean v0_4 = com.yunke.helper.accessibility.n.g0(v0_15);
                if (!com.yunke.helper.task.TaskId.assertTaskId(2)) {
                    if (com.yunke.helper.task.data.a.s() != null) {
                        com.yunke.helper.task.data.a.s().setFriendNickName(v0_4);
                        com.yunke.helper.task.data.a.j0(1);
                    }
                } else {
                    if (com.yunke.helper.task.data.k.n() != null) {
                        com.yunke.helper.task.data.k.n().setFriendNickName(v0_4);
                        com.yunke.helper.task.data.k.U(1);
                    }
                }
                com.yunke.helper.accessibility.n.L0();
                return;
            }
        }
        if (!com.yunke.helper.task.TaskId.assertTaskId(127)) {
            com.yunke.util.j.c("wxz", "ActionSetNewRemarkWhichNotFriend------来了啊熊");
            if ((!com.yunke.helper.task.TaskId.assertTaskId(30)) || ((android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b.E())) || (com.yunke.helper.task.data.b.k()))) {
                if (!com.yunke.helper.task.TaskId.assertTaskId(1)) {
                    boolean v6_17;
                    boolean v0_22 = com.yunke.helper.util.h.u();
                    if (!com.yunke.helper.task.TaskId.assertTaskId(30)) {
                        v6_17 = com.yunke.helper.task.data.k.B();
                    } else {
                        v6_17 = com.yunke.helper.task.data.b.G();
                        com.yunke.helper.task.data.b.N(1);
                    }
                    if ((!v0_22) || (android.text.TextUtils.isEmpty(v6_17))) {
                        String v2_2 = "";
                    } else {
                        v2_2 = com.yunke.helper.accessibility.n.g0(v0_22);
                        if (!v2_2.startsWith(v6_17)) {
                            v2_2 = v6_17.concat(v2_2);
                        }
                        com.yunke.helper.accessibility.n.C1(v0_22, v2_2);
                        com.yunke.helper.w0.h(1000);
                    }
                    com.yunke.helper.task.data.k.g();
                    boolean v6_18 = com.yunke.helper.accessibility.n.T("保存");
                    if ((!v6_18) || (!v6_18.isEnabled())) {
                        com.yunke.helper.accessibility.n.L0();
                    } else {
                        com.yunke.helper.accessibility.n.N0(v6_18);
                    }
                    if ((!android.text.TextUtils.isEmpty(v2_2)) && (!com.yunke.helper.task.data.h0.m(v2_2))) {
                        com.yunke.helper.task.data.h0.b(v2_2);
                    }
                    return;
                } else {
                    if (com.yunke.helper.task.data.b.C()) {
                        boolean v6_4 = com.yunke.helper.accessibility.n.T("保存");
                        if ((!v6_4) || (!v6_4.isEnabled())) {
                            com.yunke.helper.accessibility.n.L0();
                            return;
                        } else {
                            com.yunke.helper.accessibility.n.N0(v6_4);
                            return;
                        }
                    } else {
                        this.b();
                        return;
                    }
                }
            } else {
                this.b();
                return;
            }
        } else {
            com.yunke.helper.w0.g();
            boolean v6_6 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.util.h.u());
            if (!android.text.TextUtils.isEmpty(v6_6)) {
                com.yunke.helper.task.data.v0.n(v6_6);
            }
            com.yunke.helper.accessibility.n.L0();
            return;
        }
    }
}
