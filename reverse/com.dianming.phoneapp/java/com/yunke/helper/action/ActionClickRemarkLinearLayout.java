package com.yunke.helper.action;
public class ActionClickRemarkLinearLayout implements com.yunke.helper.action.Action {

    public ActionClickRemarkLinearLayout()
    {
        return;
    }

    private boolean b()
    {
        int v0_7 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_ANDROID_TEXTVIEW_TITLE).iterator();
        while (v0_7.hasNext()) {
            android.view.accessibility.AccessibilityNodeInfo v1_1 = ((android.view.accessibility.AccessibilityNodeInfo) v0_7.next());
            if ("设置备注和标签".equals(com.yunke.helper.accessibility.n.g0(v1_1))) {
                com.yunke.helper.accessibility.n.N0(v1_1);
                return 1;
            }
        }
        int v0_1 = com.yunke.helper.util.h.m();
        if (v0_1 == 0) {
            int v0_2 = com.yunke.helper.accessibility.n.T("设置备注和标签");
            if (v0_2 == 0) {
                int v0_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FIREND_DETAIL_DESPRATION);
                if (v0_4 == 0) {
                    return 0;
                } else {
                    com.yunke.helper.accessibility.n.V0(v0_4);
                    return 1;
                }
            } else {
                com.yunke.helper.accessibility.n.N0(v0_2);
                return 1;
            }
        } else {
            com.yunke.helper.accessibility.n.N0(v0_1);
            return 1;
        }
    }

    private boolean c(String p5, String p6)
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

    public void a(android.view.accessibility.AccessibilityEvent p6)
    {
        com.yunke.helper.w0.g();
        if (!com.yunke.helper.task.TaskId.assertTaskId(29)) {
            if (!com.yunke.helper.task.TaskId.assertTaskId(88)) {
                if (!com.yunke.helper.task.TaskId.assertTaskId(89)) {
                    if (!com.yunke.helper.task.TaskId.assertTaskId(135)) {
                        if (((!com.yunke.helper.task.TaskId.assertTaskId(30)) || ((com.yunke.helper.task.data.b.T()) || (com.yunke.helper.task.data.b.k()))) && ((com.yunke.helper.task.TaskId.assertTaskId(30)) || (!com.yunke.helper.task.data.k.t()))) {
                            if (!com.yunke.helper.task.TaskId.assertTaskId(30)) {
                                com.yunke.helper.accessibility.n.M0("com.tencent.mm.plugin.profile.ui.ContactInfoUI");
                            }
                        } else {
                            com.yunke.helper.w0.j();
                            android.view.accessibility.AccessibilityNodeInfo v6_18 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_ANDROID_TEXTVIEW_TITLE).iterator();
                            while (v6_18.hasNext()) {
                                android.view.accessibility.AccessibilityNodeInfo v1_15 = ((android.view.accessibility.AccessibilityNodeInfo) v6_18.next());
                                if ("设置备注和标签".equals(com.yunke.helper.accessibility.n.g0(v1_15))) {
                                    com.yunke.helper.accessibility.n.N0(v1_15);
                                    com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.mm.ui.contact.ModRemarkNameUI");
                                    return;
                                }
                            }
                            android.view.accessibility.AccessibilityNodeInfo v6_19 = com.yunke.helper.util.h.m();
                            if (v6_19 == null) {
                                android.view.accessibility.AccessibilityNodeInfo v6_20 = com.yunke.helper.accessibility.n.T("设置备注和标签");
                                if (v6_20 == null) {
                                    android.view.accessibility.AccessibilityNodeInfo v6_22 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FIREND_DETAIL_DESPRATION);
                                    if (v6_22 == null) {
                                        com.yunke.helper.task.data.k.g();
                                        com.yunke.helper.accessibility.n.M0("com.tencent.mm.plugin.profile.ui.ContactInfoUI");
                                        return;
                                    } else {
                                        com.yunke.helper.accessibility.n.V0(v6_22);
                                        return;
                                    }
                                } else {
                                    com.yunke.helper.accessibility.n.N0(v6_20);
                                    com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.mm.ui.contact.ModRemarkNameUI");
                                    return;
                                }
                            } else {
                                com.yunke.helper.accessibility.n.N0(v6_19);
                                com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.mm.ui.contact.ModRemarkNameUI");
                                return;
                            }
                        }
                    } else {
                        if (com.yunke.helper.task.data.c.f()) {
                            com.yunke.helper.task.TaskId.stop();
                            return;
                        } else {
                            this.b();
                            return;
                        }
                    }
                } else {
                    if (!com.yunke.helper.task.data.k.t()) {
                        android.view.accessibility.AccessibilityNodeInfo v6_31 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                        if ((v6_31 == null) || (!v6_31.isEnabled())) {
                            com.yunke.helper.accessibility.n.L0();
                            return;
                        } else {
                            com.yunke.helper.accessibility.n.N0(v6_31);
                            return;
                        }
                    } else {
                        if (!this.b()) {
                            com.yunke.helper.task.data.k.g();
                            com.yunke.helper.accessibility.n.L0();
                            return;
                        }
                    }
                }
            } else {
                if (!com.yunke.helper.action.SyncLableMem.b) {
                    this.b();
                    return;
                } else {
                    com.yunke.helper.task.TaskId.stop();
                    return;
                }
            }
        } else {
            if (com.yunke.helper.task.data.h0.J()) {
                android.view.accessibility.AccessibilityNodeInfo v6_6 = com.yunke.helper.util.h.m();
                android.view.accessibility.AccessibilityNodeInfo v1_0 = com.yunke.helper.task.data.h0.r();
                android.view.accessibility.AccessibilityNodeInfo v6_7 = com.yunke.helper.accessibility.n.g0(v6_6);
                v1_0.getClass();
                boolean v2_0 = -1;
                switch (v1_0.hashCode()) {
                    case 48:
                        if (v1_0.equals("0")) {
                            v2_0 = 0;
                        } else {
                        }
                    case 49:
                        if (v1_0.equals("1")) {
                            v2_0 = 1;
                        } else {
                        }
                        break;
                    case 50:
                        if (v1_0.equals("2")) {
                            v2_0 = 2;
                        } else {
                        }
                        break;
                    default:
                }
                switch (v2_0) {
                    case 0:
                        if (!this.b()) {
                            com.yunke.helper.task.data.h0.l();
                            com.yunke.helper.accessibility.n.M0("com.tencent.mm.plugin.profile.ui.ContactInfoUI");
                            return;
                        }
                    case 1:
                        if ((android.text.TextUtils.isEmpty(v6_7)) || (!this.c(com.yunke.helper.task.data.h0.v(), v6_7))) {
                        }
                        break;
                    case 2:
                        if ((android.text.TextUtils.isEmpty(v6_7)) || (this.c(com.yunke.helper.task.data.h0.v(), v6_7))) {
                        }
                        break;
                    default:
                }
                com.yunke.helper.accessibility.n.M0("com.tencent.mm.plugin.profile.ui.ContactInfoUI");
                com.yunke.helper.task.data.h0.l();
                return;
            } else {
                com.yunke.helper.w0.g();
                com.yunke.helper.accessibility.n.M0("com.tencent.mm.plugin.profile.ui.ContactInfoUI");
                return;
            }
        }
        return;
    }
}
