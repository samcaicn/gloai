package com.yunke.helper.action;
public class ActionStepRankingSetting implements com.yunke.helper.action.Action {

    public ActionStepRankingSetting()
    {
        return;
    }

    private void b(android.view.accessibility.AccessibilityNodeInfo p1, android.view.accessibility.AccessibilityNodeInfo p2, android.view.accessibility.AccessibilityNodeInfo p3)
    {
        p2 = com.yunke.helper.accessibility.n.g0(p1);
        if ((p1) && (!com.yunke.helper.action.SayHelloMem.x(p2))) {
            com.yunke.helper.action.SayHelloMem.a(p2);
            com.yunke.helper.accessibility.n.N0(p3);
            com.yunke.helper.task.data.n.e();
            com.yunke.helper.w0.g();
        }
        return;
    }

    private void c(android.view.accessibility.AccessibilityNodeInfo p11, java.util.Set p12, int p13, com.yunke.util.h p14)
    {
        if ((com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.exdevice.ui.ExdeviceRankInfoUI")) && (p11 != null)) {
            p14.b = "";
            int v2 = 0;
            while (v2 < p11.getChildCount()) {
                int v3_3 = com.yunke.helper.accessibility.n.N(p11.getChild(v2), com.yunke.helper.util.WechatUI.ID_STEP_RELATIVE_LAYOUT);
                java.util.Iterator v5_9 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(v3_3, com.yunke.helper.util.WechatUI.ID_STEP_LIST_TEXT_INDEX)).trim();
                p14.b = v5_9;
                if ((v3_3 != 0) && (!android.text.TextUtils.isEmpty(v5_9))) {
                    android.view.accessibility.AccessibilityNodeInfo v6_2 = com.yunke.helper.accessibility.n.N(v3_3, com.yunke.helper.util.WechatUI.ID_STEP_NAME);
                    android.view.accessibility.AccessibilityNodeInfo v7_1 = com.yunke.helper.accessibility.n.N(v3_3, com.yunke.helper.util.WechatUI.ID_STEP_NUMBER);
                    int v3_4 = com.yunke.helper.accessibility.n.N(v3_3, com.yunke.helper.util.WechatUI.ID_STEP_LIKE_IMAGE);
                    if ((com.yunke.helper.action.SayHelloMem.q() == 0) || (Integer.parseInt(com.yunke.helper.accessibility.n.g0(v7_1).trim()) >= com.yunke.helper.action.SayHelloMem.q())) {
                        if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.o.j().trim())) {
                            if (!com.yunke.helper.action.SayHelloMem.V(v5_9)) {
                                com.yunke.helper.action.SayHelloMem.U(v5_9);
                                com.yunke.helper.accessibility.n.N0(v3_4);
                                com.yunke.helper.task.data.n.e();
                                com.yunke.helper.w0.g();
                            }
                        } else {
                            String v4_0 = com.yunke.helper.accessibility.n.g0(v6_2).trim();
                            if (v4_0.trim().endsWith("…")) {
                                v4_0 = v4_0.substring(0, (v4_0.length() - 1));
                            }
                            if (!android.text.TextUtils.isEmpty(v4_0)) {
                                java.util.Iterator v5_4 = p12.iterator();
                                while (v5_4.hasNext()) {
                                    if (((String) v5_4.next()).contains(v4_0)) {
                                        this.b(v6_2, v7_1, v3_4);
                                    }
                                }
                            }
                        }
                    } else {
                        p13++;
                        if (p13 > 2) {
                            com.yunke.helper.task.TaskId.stop(52);
                            return;
                        }
                    }
                }
                v2++;
            }
            if ((!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.exdevice.ui.ExdeviceRankInfoUI")) || ((!com.yunke.helper.task.TaskId.assertTaskId(52)) || ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p14.c())))) {
                if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.exdevice.ui.ExdeviceRankInfoUI")) {
                    com.yunke.helper.task.TaskId.stop(52);
                }
            } else {
                com.yunke.helper.accessibility.n.z0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_STEP_LIST));
                com.yunke.helper.w0.h(2000);
                this.c(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_STEP_LIST), p12, p13, p14);
                return;
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p6)
    {
        com.yunke.helper.a0.n().p().c0(0);
        com.yunke.helper.w0.j();
        com.yunke.helper.w0.j();
        com.yunke.util.h v6_3 = new java.util.ArrayList();
        java.util.Iterator v0_1 = new java.util.ArrayList();
        android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_STEP_LIST);
        if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.o.j().trim())) {
            v6_3 = new java.util.ArrayList(java.util.Arrays.asList(com.yunke.helper.task.data.o.j().split(",")));
            java.util.HashSet v2_7 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
            if (!android.text.TextUtils.isEmpty(v2_7)) {
                v0_1 = ((java.util.List) new com.google.gson.Gson().fromJson(v2_7, new com.yunke.helper.action.ActionStepRankingSetting$1(this).getType()));
            }
        }
        if (v1_1 != null) {
            java.util.HashSet v2_9 = new java.util.HashSet();
            if ((v6_3.size() > 0) && (v0_1.size() > 0)) {
                java.util.Iterator v0_6 = v0_1.iterator();
                while (v0_6.hasNext()) {
                    java.util.Set v3_10 = ((com.yunke.helper.task.data.LabelEntity) v0_6.next());
                    if (v6_3.contains(v3_10.getLabelName())) {
                        v2_9.addAll(v3_10.getLabelFriends());
                    }
                }
            }
            v2_9.toString();
            this.c(v1_1, v2_9, 0, new com.yunke.util.h());
        }
        return;
    }
}
