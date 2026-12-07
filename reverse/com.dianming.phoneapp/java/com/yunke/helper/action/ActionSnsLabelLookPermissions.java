package com.yunke.helper.action;
public class ActionSnsLabelLookPermissions implements com.yunke.helper.action.Action {
    private java.util.ArrayList a;

    public ActionSnsLabelLookPermissions()
    {
        this.a = new java.util.ArrayList();
        return;
    }

    private boolean b(String p5, java.util.List p6)
    {
        java.util.Iterator v6_1 = p6.iterator();
        while (v6_1.hasNext()) {
            boolean v0_4 = ((String) v6_1.next());
            if (com.yunke.helper.task.data.y0.D() != 2) {
                if (v0_4.equals(p5)) {
                    return 1;
                }
            } else {
                if (p5.contains(v0_4)) {
                    return 1;
                }
            }
        }
        return 0;
    }

    private void c(java.util.List p7, String p8, int p9)
    {
        long v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SNS_LABEL_LIST);
        if (v0_2 != 0) {
            int v1_0 = 0;
            while (v1_0 < v0_2.getChildCount()) {
                boolean v2_0 = v0_2.getChild(v1_0);
                String v3_1 = com.yunke.helper.accessibility.n.N(v2_0, com.yunke.helper.util.WechatUI.ID_SNS_LABEL_NAME);
                java.util.ArrayList v4_1 = com.yunke.helper.accessibility.n.N(v2_0, com.yunke.helper.util.WechatUI.ID_SNS_LABEL_FOLD);
                String v3_2 = com.yunke.helper.accessibility.n.g0(v3_1);
                if ((!android.text.TextUtils.isEmpty(v3_2)) && (v4_1 != null)) {
                    if ((this.b(v3_2, p7)) && (!this.a.contains(v3_2))) {
                        com.yunke.helper.w0.g();
                        this.a.add(v3_2);
                        com.yunke.helper.accessibility.n.N0(v2_0);
                        com.yunke.helper.w0.i();
                    }
                    if (v1_0 == (v0_2.getChildCount() - 1)) {
                        if (!v3_2.equals(p8)) {
                            p8 = v3_2;
                        } else {
                            p9++;
                        }
                    }
                }
                v1_0++;
            }
            if (p9 < 2) {
                com.yunke.helper.accessibility.n.z0(v0_2);
                com.yunke.helper.w0.h(1300);
                this.c(p7, p8, p9);
            } else {
                if (this.a.size() <= 0) {
                    com.yunke.helper.accessibility.n.L0();
                } else {
                    com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON));
                }
                if (com.yunke.helper.task.TaskId.assertTaskId(40)) {
                    this.a.clear();
                }
                com.yunke.helper.task.data.y0.R0(Boolean.TRUE);
                return;
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p7)
    {
        if (!com.yunke.helper.task.data.y0.b0()) {
            com.yunke.helper.action.WechatCurrentActivity v7_9 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SNS_LABEL_LIST);
            String v0_2 = com.yunke.helper.task.data.y0.x();
            if (v7_9 != null) {
                com.yunke.helper.w0.i();
                int v2 = 0;
                while (v2 < v7_9.getChildCount()) {
                    android.view.accessibility.AccessibilityNodeInfo v3_2 = com.yunke.helper.accessibility.n.N(v7_9.getChild(v2), com.yunke.helper.util.WechatUI.ID_SNS_LABEL_NAME);
                    if ((v3_2 == null) || (!"部分可见".equals(com.yunke.helper.accessibility.n.g0(v3_2)))) {
                        v2++;
                    } else {
                        com.yunke.helper.action.WechatCurrentActivity v7_5;
                        com.yunke.helper.accessibility.n.N0(v3_2);
                        com.yunke.helper.w0.j();
                        if ((com.yunke.helper.task.data.y0.z() == null) || (com.yunke.helper.task.data.y0.z().isEmpty())) {
                            v7_5 = "标签里的朋友可见，若在标签中新增或移出朋友，可见范围也将更新";
                        } else {
                            v7_5 = "选中的朋友可见";
                        }
                        com.yunke.helper.action.WechatCurrentActivity v7_6 = com.yunke.helper.accessibility.n.T(v7_5);
                        if (v7_6 == null) {
                            this.c(v0_2, "", 0);
                            com.yunke.helper.w0.i();
                            com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                            return;
                        } else {
                            com.yunke.helper.accessibility.n.N0(v7_6);
                            return;
                        }
                    }
                }
            }
            return;
        } else {
            com.yunke.helper.action.WechatCurrentActivity v7_11 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
            if ((v7_11 == null) || (!v7_11.isEnabled())) {
                com.yunke.helper.accessibility.n.L0();
                return;
            } else {
                com.yunke.helper.accessibility.n.N0(v7_11);
                return;
            }
        }
    }
}
