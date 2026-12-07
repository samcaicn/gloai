package com.yunke.helper.action;
public class ActionAISnsUi implements com.yunke.helper.action.Action {

    public ActionAISnsUi()
    {
        return;
    }

    private static void b(String p1)
    {
        if (!android.text.TextUtils.isEmpty(p1)) {
            if (!com.yunke.helper.task.data.n0.t(p1).booleanValue()) {
                com.yunke.helper.task.data.n0.a(p1);
                com.yunke.common.net.request.AiSnsContentsBody v0_1 = new com.yunke.common.net.request.AiSnsContentsBody();
                v0_1.setContent(p1);
                v0_1.setSendTime(com.yunke.helper.task.data.n0.i());
                com.yunke.helper.task.data.n0.b(v0_1);
            }
            return;
        } else {
            return;
        }
    }

    private static void c(com.yunke.util.h p9)
    {
        long v0_0 = com.yunke.util.TaskAutoManager.a;
        if ((!v0_0.k()) || (!v0_0.n("key_auto_task_queue_ai"))) {
            long v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_LIST_VIEW);
            if (v0_1 != 0) {
                p9.b = "";
                int v1_1 = 0;
                while (v1_1 < v0_1.getChildCount()) {
                    boolean v2_5 = v0_1.getChild(v1_1);
                    String v4_16 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(v2_5, com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_YEAR_TEXT));
                    if (android.text.TextUtils.isEmpty(v4_16)) {
                        if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.n0.s())) {
                            String v4_21 = String.valueOf(java.util.Calendar.getInstance().get(1));
                            String v5_4 = new StringBuilder();
                            v5_4.append(v4_21);
                            v5_4.append("年");
                            com.yunke.helper.task.data.n0.P(v5_4.toString());
                        }
                    } else {
                        com.yunke.helper.task.data.n0.P(v4_16);
                    }
                    String v4_25 = com.yunke.helper.accessibility.n.N(v2_5, com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_DAY_TEXT);
                    String v5_6 = com.yunke.helper.accessibility.n.N(v2_5, com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_MONTH_TEXT);
                    StringBuilder v6_10 = com.yunke.helper.accessibility.n.g0(v4_25);
                    int v7_0 = com.yunke.helper.accessibility.n.g0(v5_6);
                    if ((v4_25 == null) || (v5_6 != null)) {
                        if ((v4_25 != null) && ((!android.text.TextUtils.isEmpty(v6_10)) && (!android.text.TextUtils.isEmpty(v7_0)))) {
                            com.yunke.helper.task.data.n0.O(v7_0);
                            com.yunke.helper.task.data.n0.N(v6_10);
                        }
                    } else {
                        if (!android.text.TextUtils.isEmpty(v6_10)) {
                            if (!"今天".equals(v6_10)) {
                                if ("昨天".equals(v6_10)) {
                                    StringBuilder v6_4;
                                    String v4_33 = java.util.Calendar.getInstance();
                                    v4_33.set(11, -24);
                                    StringBuilder v6_3 = (v4_33.get(2) + 1);
                                    String v4_0 = v4_33.get(5);
                                    if (v6_3 < 10) {
                                        StringBuilder v8_3 = new StringBuilder();
                                        v8_3.append("0");
                                        v8_3.append(v6_3);
                                        v6_4 = v8_3.toString();
                                    } else {
                                        v6_4 = String.valueOf(v6_3);
                                    }
                                    String v4_1;
                                    com.yunke.helper.task.data.n0.O(v6_4);
                                    if (v4_0 < 10) {
                                        StringBuilder v6_6 = new StringBuilder();
                                        v6_6.append("0");
                                        v6_6.append(v4_0);
                                        v4_1 = v6_6.toString();
                                    } else {
                                        v4_1 = String.valueOf(v4_0);
                                    }
                                    com.yunke.helper.task.data.n0.N(v4_1);
                                }
                            } else {
                                String v4_6;
                                String v4_5 = (new java.util.Date().getMonth() + 1);
                                StringBuilder v6_9 = new java.util.Date().getDate();
                                if (v4_5 < 10) {
                                    StringBuilder v8_5 = new StringBuilder();
                                    v8_5.append("0");
                                    v8_5.append(v4_5);
                                    v4_6 = v8_5.toString();
                                } else {
                                    v4_6 = String.valueOf(v4_5);
                                }
                                String v4_9;
                                com.yunke.helper.task.data.n0.O(v4_6);
                                if (v6_9 < 10) {
                                    String v4_8 = new StringBuilder();
                                    v4_8.append("0");
                                    v4_8.append(v6_9);
                                    v4_9 = v4_8.toString();
                                } else {
                                    v4_9 = String.valueOf(v6_9);
                                }
                                com.yunke.helper.task.data.n0.N(v4_9);
                            }
                        }
                    }
                    p9.b = com.yunke.helper.task.data.n0.i();
                    String v4_12 = com.yunke.helper.accessibility.n.N(v2_5, com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_NOTE);
                    boolean v2_2 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(v2_5, com.yunke.helper.util.WechatUI.ID_WECHAT_WID));
                    String v4_13 = com.yunke.helper.accessibility.n.g0(v4_12);
                    if (!android.text.TextUtils.isEmpty(v2_2)) {
                        com.yunke.helper.action.ActionAISnsUi.b(v2_2);
                    }
                    if (!android.text.TextUtils.isEmpty(v4_13)) {
                        com.yunke.helper.action.ActionAISnsUi.b(v4_13);
                    }
                    if (!com.yunke.helper.task.data.n0.v()) {
                        v1_1++;
                    } else {
                        com.yunke.helper.task.data.n0.M(1);
                        com.yunke.helper.accessibility.n.L0();
                        return;
                    }
                }
                if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p9.c())) {
                    com.yunke.helper.task.data.n0.M(1);
                    com.yunke.helper.accessibility.n.L0();
                } else {
                    com.yunke.helper.accessibility.n.z0(v0_1);
                    com.yunke.helper.w0.h(1300);
                    com.yunke.helper.action.ActionAISnsUi.c(p9);
                    return;
                }
            }
            return;
        } else {
            com.yunke.helper.task.TaskId.stop();
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        com.yunke.helper.w0.h(3000);
        if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.n0.m())) {
            com.yunke.util.h v3_0 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SNS_HEAD_BOTTOM_REMARK));
            if (!android.text.TextUtils.isEmpty(v3_0)) {
                com.yunke.helper.task.data.n0.J(v3_0);
            }
        }
        com.yunke.helper.action.ActionAISnsUi.c(new com.yunke.util.h());
        return;
    }
}
