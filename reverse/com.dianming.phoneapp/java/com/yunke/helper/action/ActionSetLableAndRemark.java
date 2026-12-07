package com.yunke.helper.action;
public class ActionSetLableAndRemark implements com.yunke.helper.action.Action {

    public ActionSetLableAndRemark()
    {
        return;
    }

    private void b()
    {
        com.yunke.helper.action.WechatCurrentActivity v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SET_REMARK_LABLE_LABLE_TEXTVIEW);
        if (v0_1 == null) {
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_SET_REMARK_LABLE_LABLE_VIEWGROUP);
        } else {
            com.yunke.helper.accessibility.n.N0(v0_1);
        }
        com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.mm.plugin.label.ui.ContactLabelUI");
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p8)
    {
        com.yunke.helper.w0.g();
        if (!com.yunke.helper.task.TaskId.assertTaskId(88)) {
            if (!com.yunke.helper.task.TaskId.assertTaskId(89)) {
                if ((!com.yunke.helper.task.data.h0.J()) && ((!com.yunke.helper.task.TaskId.assertTaskId(31)) || (!com.yunke.helper.task.data.h0.n()))) {
                    if ((!com.yunke.helper.task.TaskId.assertTaskId(30)) || (com.yunke.helper.task.data.b.k())) {
                        if ((!com.yunke.helper.task.TaskId.assertTaskId(135)) || (com.yunke.helper.task.data.c.f())) {
                            com.yunke.helper.util.h.h();
                            return;
                        } else {
                            this.b();
                            return;
                        }
                    } else {
                        if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b.E())) {
                            this.b();
                        }
                    }
                } else {
                    String v8_27;
                    String v1_5;
                    String v8_23 = com.yunke.helper.task.data.h0.Z().split("#,#");
                    if (!com.yunke.helper.task.TaskId.assertTaskId(31)) {
                        v1_5 = v8_23[0].trim();
                        v8_27 = v8_23[1].trim();
                    } else {
                        v1_5 = 0;
                        if (!"0".equals(com.yunke.helper.task.data.h0.G())) {
                            v8_27 = "A00被屏蔽_";
                        } else {
                            v8_27 = "A00非好友_";
                        }
                    }
                    if (!android.text.TextUtils.isEmpty(v8_27)) {
                        String v4;
                        boolean v3_2 = com.yunke.helper.util.h.v();
                        if (!v3_2) {
                            v4 = "";
                        } else {
                            v4 = com.yunke.helper.accessibility.n.g0(v3_2);
                        }
                        if (!v4.startsWith(v8_27)) {
                            com.yunke.helper.accessibility.n.N0(v3_2);
                            com.yunke.helper.w0.g();
                            boolean v3_3 = com.yunke.helper.util.h.u();
                            if (!v3_3) {
                                v3_3 = com.yunke.helper.util.h.u();
                            }
                            if (v3_3) {
                                String v8_31 = v8_27.concat(v4);
                                com.yunke.helper.accessibility.n.C1(v3_3, v8_31);
                                com.yunke.helper.w0.h(1500);
                                com.yunke.helper.task.data.h0.a.add(v8_31);
                                if (com.yunke.helper.task.TaskId.assertTaskId(29)) {
                                    com.yunke.helper.action.LabelSettingMem.c(v8_31);
                                }
                            }
                        }
                    }
                    if (android.text.TextUtils.isEmpty(v1_5)) {
                        if (com.yunke.helper.task.TaskId.assertTaskId(31)) {
                            com.yunke.helper.task.data.h0.p0(0);
                        }
                        com.yunke.helper.task.data.h0.l();
                        com.yunke.helper.util.h.h();
                        return;
                    } else {
                        this.b();
                        return;
                    }
                }
            } else {
                if (!com.yunke.helper.task.data.k.t()) {
                    com.yunke.helper.w0.i();
                    com.yunke.helper.accessibility.n.L0();
                    String v8_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NOT_ADDED_POP);
                    if ((v8_6 != null) && (!android.text.TextUtils.isEmpty(com.yunke.helper.accessibility.n.g0(v8_6)))) {
                        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
                        return;
                    }
                } else {
                    this.b();
                    return;
                }
            }
            return;
        } else {
            if (com.yunke.helper.action.SyncLableMem.b) {
                com.yunke.helper.accessibility.n.L0();
                return;
            } else {
                this.b();
                return;
            }
        }
    }
}
