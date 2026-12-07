package com.yunke.helper.action;
public class ActionClickChooseGroup implements com.yunke.helper.action.Action {

    public ActionClickChooseGroup()
    {
        return;
    }

    private void b(android.view.accessibility.AccessibilityNodeInfo p4, String p5, int p6)
    {
        if (p4 != null) {
            long v0_0 = 0;
            while (v0_0 < p4.getChildCount()) {
                int v1_2 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(p4.getChild(v0_0), com.yunke.helper.util.WechatUI.ID_CHOOSE_GROUP_ITEM_GROUP_NAME));
                if ((!android.text.TextUtils.isEmpty(v1_2)) && (!com.yunke.helper.task.data.w.h(v1_2))) {
                    com.yunke.helper.task.data.w.b(v1_2);
                    com.yunke.helper.task.data.n.e();
                }
                if (v0_0 == (p4.getChildCount() - 1)) {
                    if (!v1_2.equals(p5)) {
                        p5 = v1_2;
                    } else {
                        p6++;
                    }
                }
                v0_0++;
            }
            if ((p6 < 2) && (p4.getChildCount() > 2)) {
                com.yunke.helper.accessibility.n.z0(p4);
                com.yunke.helper.w0.h(1300);
                this.b(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_GROUP_FROM_SEND_GROUP), p5, p6);
            }
        }
        return;
    }

    private void c(int p13, String p14, int p15)
    {
        android.view.accessibility.AccessibilityNodeInfo v4_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_GROUP_FROM_SEND_GROUP);
        if (v4_1 != null) {
            int v5 = 0;
            while ((v5 < v4_1.getChildCount()) && (p13 > 0)) {
                boolean v6_4 = v4_1.getChild(v5);
                String v7_1 = com.yunke.helper.accessibility.n.N(v6_4, com.yunke.helper.util.WechatUI.ID_CHOOSE_GROUP_ITEM_GROUP_NAME);
                boolean v6_5 = com.yunke.helper.accessibility.n.N(v6_4, com.yunke.helper.util.WechatUI.ID_FRIEND_CHOOSE_BOX);
                String v7_2 = com.yunke.helper.accessibility.n.g0(v7_1);
                if ((!android.text.TextUtils.isEmpty(v7_2)) && ((v6_5) && (!com.yunke.helper.task.data.d.o(v7_2)))) {
                    boolean v8_9;
                    com.yunke.helper.task.data.d.a(v7_2);
                    boolean v8_7 = com.yunke.helper.task.data.d.g();
                    v8_7.getClass();
                    switch (v8_7.hashCode()) {
                        case 48:
                            if (v8_7.equals("0")) {
                                v8_9 = 0;
                            } else {
                                v8_9 = -1;
                            }
                            break;
                        case 49:
                            if (v8_7.equals("1")) {
                                v8_9 = 1;
                            }
                            break;
                        case 50:
                            if (v8_7.equals("2")) {
                                v8_9 = 2;
                            }
                            break;
                        default:
                    }
                    switch (v8_9) {
                        case 0:
                            if (!v6_5.isChecked()) {
                                com.yunke.helper.accessibility.n.N0(v6_5);
                                com.yunke.helper.w0.h(500);
                            }
                            break;
                        case 1:
                            boolean v8_0 = com.yunke.helper.task.data.d.f();
                            if ((!v8_0) || (v8_0.isEmpty())) {
                                com.yunke.helper.task.data.d.s(1);
                                com.yunke.helper.task.data.d.t(1);
                                com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON));
                                return;
                            } else {
                                if (com.yunke.helper.task.data.d.i(v7_2)) {
                                    com.yunke.helper.accessibility.n.N0(v6_5);
                                    com.yunke.helper.w0.h(500);
                                }
                            }
                        case 2:
                            if (!com.yunke.helper.task.data.d.l(v7_2)) {
                                com.yunke.helper.accessibility.n.N0(v6_5);
                                com.yunke.helper.w0.h(500);
                            }
                            break;
                        default:
                    }
                    p13 += -1;
                }
                if (v5 == (v4_1.getChildCount() - 1)) {
                    if (!v7_2.equals(p14)) {
                        p14 = v7_2;
                    } else {
                        p15++;
                    }
                }
                v5++;
            }
            if (p13 <= 0) {
                com.yunke.helper.task.data.d.s(1);
                com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON));
            } else {
                if ((p15 < 2) && (v4_1.getChildCount() >= 4)) {
                    com.yunke.helper.accessibility.n.z0(v4_1);
                    com.yunke.helper.w0.h(1300);
                    this.c(p13, p14, p15);
                    return;
                } else {
                    int v13_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                    boolean v14_1 = com.yunke.helper.accessibility.n.g0(v13_6);
                    if ((v13_6 != 0) && (!android.text.TextUtils.isEmpty(v14_1))) {
                        if ((!v13_6.isEnabled()) || (v14_1.equals("确定"))) {
                            com.yunke.helper.accessibility.n.L0();
                            com.yunke.helper.task.TaskId.stop();
                            return;
                        } else {
                            com.yunke.helper.task.data.d.s(1);
                            com.yunke.helper.accessibility.n.N0(v13_6);
                            return;
                        }
                    }
                }
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p5)
    {
        com.yunke.util.j.a("测试日志页面", "ActionClickChooseGroup");
        String v1_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_GROUP_FROM_SEND_GROUP);
        if (v1_3 == null) {
            com.yunke.util.j.a("ActionClickChooseGroup", "列表为空---");
            return;
        } else {
            if (!com.yunke.helper.task.TaskId.assertTaskId(17)) {
                if (!com.yunke.helper.task.TaskId.assertTaskId(122)) {
                    if ((!com.yunke.helper.task.TaskId.assertTaskId(144)) && (!com.yunke.helper.task.TaskId.assertTaskId(145))) {
                        if (com.yunke.helper.task.TaskId.assertTaskId(158)) {
                            com.yunke.helper.task.data.r.i();
                        }
                        com.yunke.helper.task.data.w.d("", 0);
                        return;
                    } else {
                        com.yunke.util.j.a("测试日志页面", "ActionClickChooseGroup---11111");
                        com.yunke.util.h v5_3 = com.yunke.helper.task.data.i0.a();
                        if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                            com.yunke.helper.a0.n().p().Q(String.valueOf((v5_3 / 1000)));
                        }
                        com.yunke.helper.w0.h(((long) v5_3));
                        if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                            com.yunke.helper.a0.n().p().Q(0);
                        }
                        com.yunke.helper.task.data.q.x(new com.yunke.util.h());
                        return;
                    }
                } else {
                    this.c(9, "", 0);
                    return;
                }
            } else {
                this.b(v1_3, "", 0);
                com.yunke.helper.task.data.w.M();
                com.yunke.helper.accessibility.n.L0();
                return;
            }
        }
    }
}
