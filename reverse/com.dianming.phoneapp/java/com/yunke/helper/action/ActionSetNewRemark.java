package com.yunke.helper.action;
public class ActionSetNewRemark implements com.yunke.helper.action.Action {

    public ActionSetNewRemark()
    {
        return;
    }

    private boolean b(String p5, String p6)
    {
        int v5_3 = java.util.Arrays.asList(p5.split(","));
        String[] v6_1 = p6.split("，");
        int v2 = 0;
        while (v2 < v6_1.length) {
            if (!v5_3.contains(v6_1[v2])) {
                v2++;
            } else {
                return 1;
            }
        }
        return 0;
    }

    public void a(android.view.accessibility.AccessibilityEvent p9)
    {
        if (!com.yunke.helper.task.TaskId.assertTaskId(100)) {
            if (!com.yunke.helper.task.TaskId.assertTaskId(115)) {
                if (com.yunke.helper.task.TaskId.assertTaskId(40)) {
                    String v9_6 = com.yunke.helper.util.h.v();
                    int v1_3 = com.yunke.helper.accessibility.n.g0(v9_6);
                    if ((v9_6 != null) && (!android.text.TextUtils.isEmpty(v1_3))) {
                        v1_3.trim();
                        com.yunke.helper.task.data.y0.u0(v1_3.trim());
                        com.yunke.helper.task.data.y0.p0(1);
                        com.yunke.helper.w0.g();
                        com.yunke.helper.accessibility.n.L0();
                        return;
                    }
                }
                String v9_15 = com.yunke.helper.util.h.v();
                int v1_6 = com.yunke.helper.accessibility.n.g0(v9_15);
                if (!com.yunke.helper.task.TaskId.assertTaskId(114)) {
                    String v0_11;
                    if (!com.yunke.helper.task.TaskId.assertTaskId(11)) {
                        if (com.yunke.helper.task.data.k.B() != null) {
                            v0_11 = com.yunke.helper.task.data.k.B();
                        } else {
                            v0_11 = "";
                        }
                    } else {
                        com.yunke.helper.task.data.o.P(2);
                        v0_11 = "A000非好友_";
                    }
                    if (!v1_6.startsWith(v0_11)) {
                        com.yunke.helper.accessibility.n.N0(v9_15);
                        com.yunke.helper.w0.h(1500);
                        String v9_17 = com.yunke.helper.util.h.u();
                        if ((v9_17 != null) && (!android.text.TextUtils.isEmpty(v0_11))) {
                            v0_11.concat(v1_6);
                            com.yunke.helper.accessibility.n.C1(v9_17, v0_11.concat(v1_6));
                            com.yunke.helper.w0.h(1000);
                            String v9_19 = com.yunke.helper.util.h.u();
                            String v2_17 = com.yunke.helper.accessibility.n.g0(v9_19);
                            if ((v9_19 == null) || (android.text.TextUtils.isEmpty(v2_17))) {
                                com.yunke.helper.task.data.h0.b(v0_11.concat(v1_6));
                            } else {
                                com.yunke.helper.task.data.h0.b(v2_17);
                            }
                        }
                    }
                    if (com.yunke.helper.task.TaskId.assertTaskId(27)) {
                        com.yunke.helper.task.data.k.g();
                    }
                    com.yunke.helper.util.h.h();
                    return;
                } else {
                    String v2_20;
                    String v9_24 = com.yunke.helper.util.h.u();
                    String v5_1 = com.yunke.helper.accessibility.n.g0(v9_24);
                    int v1_7 = com.yunke.helper.task.data.a0.l();
                    if (v1_7.getMethod() != 1) {
                        v2_20 = v1_7.getRemark().concat(v5_1);
                    } else {
                        v2_20 = v1_7.getRemark();
                    }
                    com.yunke.helper.accessibility.n.C1(v9_24, v2_20);
                    com.yunke.helper.task.data.a0.C(1);
                    com.yunke.helper.util.h.h();
                    com.yunke.helper.a0.n().p().h(com.yunke.helper.task.TaskId.get().mTaskKey, v1_7.getId(), 2, v5_1, 2, 0);
                    return;
                }
            } else {
                if (com.yunke.helper.task.data.a0.s()) {
                    String v9_5 = com.yunke.helper.task.data.a0.m();
                    com.yunke.helper.task.data.a0.C(1);
                    com.yunke.helper.util.h.h();
                    com.yunke.helper.a0.n().p().h(com.yunke.helper.task.TaskId.get().mTaskKey, v9_5.getId(), 2, com.yunke.helper.task.data.a0.i(), 2, 0);
                    return;
                } else {
                    String v9_8 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SET_REMARK_LABLE_LABLE_VIEWGROUP);
                    if (v9_8 != null) {
                        int v1_2 = 0;
                        while (v1_2 < v9_8.getChildCount()) {
                            String v2_3 = v9_8.getChild(v1_2);
                            String v3_2 = com.yunke.helper.accessibility.n.g0(v2_3);
                            if ((v2_3 != null) && (!android.text.TextUtils.isEmpty(v3_2))) {
                                if (v1_2 == (v9_8.getChildCount() - 1)) {
                                    com.yunke.helper.task.data.a0.z(v3_2);
                                } else {
                                    String v2_8 = new StringBuilder();
                                    v2_8.append(v3_2);
                                    v2_8.append(",");
                                    com.yunke.helper.task.data.a0.z(v2_8.toString());
                                }
                            }
                            v1_2++;
                        }
                    }
                    String v0_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SET_REMARK_LABLE_LABLE_TEXTVIEW);
                    if (v0_4 == null) {
                        com.yunke.helper.accessibility.n.N0(v9_8);
                        return;
                    } else {
                        com.yunke.helper.accessibility.n.N0(v0_4);
                        return;
                    }
                }
            }
        } else {
            if (!com.yunke.helper.task.data.k.t()) {
                com.yunke.helper.accessibility.n.L0();
                return;
            } else {
                String v9_13 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_FRIEND_PHONE).iterator();
                while (v9_13.hasNext()) {
                    String v0_7 = ((android.view.accessibility.AccessibilityNodeInfo) v9_13.next());
                    if ((v0_7 != null) && (v0_7.isFocusable())) {
                        com.yunke.helper.w0.j();
                        com.yunke.helper.accessibility.n.N0(v0_7);
                        com.yunke.helper.w0.g();
                        com.yunke.helper.accessibility.n.C1(v0_7, " ");
                        com.yunke.helper.w0.j();
                    }
                }
                com.yunke.helper.task.data.k.g();
                com.yunke.helper.util.h.h();
                return;
            }
        }
    }
}
