package com.yunke.helper.action;
public class ActionClickSeeSnsLinearLayout implements com.yunke.helper.action.Action {

    public ActionClickSeeSnsLinearLayout()
    {
        return;
    }

    private void b()
    {
        com.yunke.helper.w0.j();
        if (com.yunke.helper.accessibility.n.T("语音通话") != null) {
            com.yunke.helper.w0.j();
            com.yunke.helper.accessibility.n.L0();
            com.yunke.helper.w0.i();
            com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PP_DETAIL_ADD2CONTACTS), "发消息"));
            this.b();
        }
        return;
    }

    private boolean c(android.view.accessibility.AccessibilityNodeInfo p9)
    {
        int v9_1 = com.yunke.helper.accessibility.n.g0(p9);
        if (!android.text.TextUtils.isEmpty(v9_1)) {
            int v9_3 = v9_1.split("，");
            String[] v0_0 = com.yunke.helper.task.data.h0.v();
            if (!android.text.TextUtils.isEmpty(v0_0)) {
                String[] v0_1 = v0_0.split(",");
                int v3 = 0;
                while (v3 < v9_3.length) {
                    int v6 = 0;
                    while (v6 < v0_1.length) {
                        if (!v9_3[v3].equals(v0_1[v6])) {
                            v6++;
                        } else {
                            return 1;
                        }
                    }
                    v3++;
                }
            }
        }
        return 0;
    }

    public void a(android.view.accessibility.AccessibilityEvent p7)
    {
        com.yunke.helper.w0.h(1000);
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.ContactInfoUI")) {
            boolean v2_17 = com.yunke.helper.util.h.m();
            if ((!v2_17) || (!this.c(v2_17))) {
                if ((!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.ContactInfoUI")) || (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE) != null)) {
                    if (!com.yunke.helper.task.data.h0.J()) {
                        if (!com.yunke.helper.task.data.h0.n()) {
                            com.yunke.helper.w0.g();
                            if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.ContactInfoUI")) {
                                com.yunke.helper.accessibility.n.L0();
                            }
                        } else {
                            if ((!"0".equals(com.yunke.helper.task.data.h0.G())) || ((android.text.TextUtils.isEmpty(com.yunke.helper.task.data.h0.Z())) || (com.yunke.helper.task.data.h0.S()))) {
                                if (!com.yunke.helper.task.data.h0.M()) {
                                    com.yunke.helper.w0.h(1000);
                                    int v0_6 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_ANDROID_TEXTVIEW_TITLE).iterator();
                                    while (v0_6.hasNext()) {
                                        android.view.accessibility.AccessibilityNodeInfo v1_0 = ((android.view.accessibility.AccessibilityNodeInfo) v0_6.next());
                                        String v4 = com.yunke.helper.accessibility.n.g0(v1_0);
                                        if ((!android.text.TextUtils.isEmpty(v4)) && (("设置备注和标签".equals(v4)) || (v4.contains("资料")))) {
                                            com.yunke.helper.accessibility.n.N0(v1_0);
                                            com.yunke.helper.w0.g();
                                            com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI");
                                            return;
                                        }
                                    }
                                    int v0_7 = com.yunke.helper.util.h.m();
                                    if (v0_7 == 0) {
                                        int v0_8 = com.yunke.helper.accessibility.n.T("设置备注和标签");
                                        if (v0_8 == 0) {
                                            int v0_10 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FIREND_DETAIL_DESPRATION);
                                            if (v0_10 == 0) {
                                                if (!com.yunke.helper.util.h.g()) {
                                                    com.yunke.helper.task.data.h0.p0(0);
                                                    com.yunke.helper.w0.g();
                                                    if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.ContactInfoUI")) {
                                                        com.yunke.helper.accessibility.n.L0();
                                                        return;
                                                    }
                                                }
                                            } else {
                                                com.yunke.helper.accessibility.n.V0(v0_10);
                                                com.yunke.helper.w0.g();
                                                com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI");
                                                return;
                                            }
                                        } else {
                                            com.yunke.helper.accessibility.n.N0(v0_8);
                                            com.yunke.helper.w0.g();
                                            com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI");
                                            return;
                                        }
                                    } else {
                                        com.yunke.helper.accessibility.n.N0(v0_7);
                                        com.yunke.helper.w0.g();
                                        com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI");
                                        return;
                                    }
                                } else {
                                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
                                    return;
                                }
                            } else {
                                com.yunke.helper.w0.g();
                                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_CONTACT_SEND_INFO);
                                this.b();
                                return;
                            }
                        }
                        return;
                    } else {
                        boolean v7_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONTACT_INFO_SNS);
                        int v0_2 = com.yunke.helper.accessibility.n.S(v7_4, "朋友圈");
                        if (v0_2 == 0) {
                            v0_2 = com.yunke.helper.accessibility.n.B("朋友圈个人相册,");
                        }
                        if (v0_2 == 0) {
                            com.yunke.helper.task.data.h0.l();
                            com.yunke.helper.accessibility.n.L0();
                            return;
                        } else {
                            com.yunke.helper.accessibility.n.N0(v7_4);
                            com.yunke.helper.task.data.n.e();
                            return;
                        }
                    }
                } else {
                    com.yunke.helper.task.data.h0.l();
                    com.yunke.helper.accessibility.n.L0();
                    return;
                }
            } else {
                com.yunke.helper.task.data.h0.l();
                com.yunke.helper.accessibility.n.L0();
                return;
            }
        } else {
            return;
        }
    }
}
