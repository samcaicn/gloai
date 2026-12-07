package com.yunke.helper.action;
public class ActionAllLabelPage implements com.yunke.helper.action.Action {

    public ActionAllLabelPage()
    {
        return;
    }

    private void b()
    {
        com.yunke.helper.task.data.h.U(1);
        com.yunke.helper.w0.h(1000);
        com.yunke.helper.accessibility.n.L0();
        return;
    }

    private void c(String p8, String p9, int p10)
    {
        long v0_0 = this.d();
        if (v0_0 != 0) {
            int v3_1 = 0;
            String v4 = "";
            while (v3_1 < v0_0.getChildCount()) {
                android.view.accessibility.AccessibilityNodeInfo v5_0 = v0_0.getChild(v3_1);
                boolean v6_1 = com.yunke.helper.accessibility.n.N(v5_0, com.yunke.helper.util.WechatUI.ID_SON_LABLE);
                if (v6_1) {
                    v4 = com.yunke.helper.accessibility.n.g0(v6_1);
                    if (p8.equals(v4)) {
                        com.yunke.helper.accessibility.n.N0(v5_0);
                        return;
                    }
                }
                v3_1++;
            }
            if (p10 < 3) {
                if (v4.equals(p9)) {
                    p10++;
                }
                com.yunke.helper.w0.i();
                com.yunke.helper.accessibility.n.z0(v0_0);
                com.yunke.helper.w0.h(1300);
                this.c(p8, v4, p10);
            } else {
                if (!"0".equals(com.yunke.helper.task.data.h.n())) {
                    if (!"1".equals(com.yunke.helper.task.data.h.n())) {
                        if ("2".equals(com.yunke.helper.task.data.h.n())) {
                            this.b();
                            return;
                        }
                    } else {
                        boolean v8_7 = com.yunke.helper.task.data.h.j();
                        if (android.text.TextUtils.isEmpty(v8_7)) {
                            this.b();
                            return;
                        } else {
                            this.c(v8_7, "", 0);
                            return;
                        }
                    }
                } else {
                    com.yunke.helper.task.data.h.V(1);
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_LABEL_CREATE_BTN);
                    return;
                }
            }
        }
        return;
    }

    private android.view.accessibility.AccessibilityNodeInfo d()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE);
        if (v0_2 == null) {
            com.yunke.helper.w0.j();
            v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE);
            if (v0_2 == null) {
                com.yunke.helper.w0.j();
                com.yunke.helper.w0.j();
                v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE);
            }
        }
        return v0_2;
    }

    private void e()
    {
        com.yunke.helper.w0.h(2000);
        if ((com.yunke.helper.accessibility.n.I("android.widget.ProgressBar") == null) && (com.yunke.helper.accessibility.n.T("请稍候...") == null)) {
            return;
        } else {
            com.yunke.helper.w0.h(3000);
            this.e();
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p12)
    {
        com.yunke.helper.w0.i();
        this.e();
        com.yunke.util.j.c("wxz", "到了标签列表界面1");
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.label.ui.ContactLabelManagerUI")) {
            this.d();
            if ((com.yunke.helper.task.data.h.F()) || (com.yunke.helper.task.data.h.C())) {
                if ("1".equals(com.yunke.helper.task.data.h.n())) {
                    com.yunke.helper.task.data.h.T(0);
                }
                String v12_38 = com.yunke.helper.a0.n().p();
                String v7_2 = new StringBuilder();
                v7_2.append("等待时间（");
                v7_2.append(com.yunke.helper.task.data.h.m());
                v7_2.append("）秒");
                v12_38.N(v7_2.toString());
                com.yunke.helper.w0.h((com.yunke.helper.task.data.h.m().longValue() * 1000));
                com.yunke.helper.a0.n().p().N(0);
                com.yunke.helper.task.data.h.W(0);
            }
            if ("0".equals(com.yunke.helper.task.data.h.n())) {
                String v12_45 = com.yunke.helper.task.data.h.t();
                java.util.Objects.toString(v12_45);
                if ((v12_45 != null) && (v12_45.size() != 0)) {
                    com.yunke.helper.a0.n().p().z("正在执行标签合并");
                } else {
                    com.yunke.helper.task.data.h.U(1);
                }
            }
            if (com.yunke.helper.task.data.h.D()) {
                String v12_51 = com.yunke.helper.task.data.h.w();
                String v9_3 = com.yunke.helper.task.data.h.v();
                if ((v12_51 == null) || (v12_51.size() <= 0)) {
                    if ((v9_3 == null) || (v9_3.size() <= 0)) {
                        if (com.yunke.helper.task.data.h.p() <= 0) {
                            com.yunke.helper.task.TaskId.stop();
                            return;
                        } else {
                            com.yunke.helper.a0.n().p().z("正在执行标签拆分");
                            com.yunke.helper.task.data.h.M();
                        }
                    } else {
                        com.yunke.helper.a0.n().p().z("正在执行标签剔除");
                        v9_3.toString();
                        com.yunke.helper.task.data.h.N();
                    }
                } else {
                    v12_51.toString();
                    com.yunke.helper.a0.n().p().z("正在执行标签排除");
                    com.yunke.helper.task.data.h.O();
                }
            }
            if (!"0".equals(com.yunke.helper.task.data.h.n())) {
                if ((!"1".equals(com.yunke.helper.task.data.h.n())) && (!"2".equals(com.yunke.helper.task.data.h.n()))) {
                    if ("3".equals(com.yunke.helper.task.data.h.n())) {
                        com.yunke.helper.task.data.w.L(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE), 0);
                        com.yunke.helper.w0.i();
                        com.yunke.helper.task.data.h.T(0);
                        if (com.yunke.helper.task.data.h.g() <= 1) {
                            b3.f.h(com.yunke.helper.task.data.h.r(), "", 0);
                        } else {
                            String v12_18 = com.yunke.helper.a0.n().p();
                            StringBuilder v5_2 = new StringBuilder();
                            v5_2.append("等待时间（");
                            v5_2.append(com.yunke.helper.task.data.h.m());
                            v5_2.append("）秒");
                            v12_18.N(v5_2.toString());
                            com.yunke.helper.w0.h((com.yunke.helper.task.data.h.m().longValue() * 1000));
                            com.yunke.helper.a0.n().p().N(0);
                            com.yunke.helper.w0.i();
                            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_LABEL_CREATE_BTN);
                            return;
                        }
                    }
                } else {
                    com.yunke.helper.task.data.w.L(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE), 0);
                    com.yunke.helper.w0.i();
                    if (!"1".equals(com.yunke.helper.task.data.h.n())) {
                        String v12_27 = com.yunke.helper.task.data.h.r();
                        if (android.text.TextUtils.isEmpty(v12_27)) {
                            this.b();
                            return;
                        } else {
                            this.c(v12_27, "", 0);
                            return;
                        }
                    } else {
                        String v12_30 = com.yunke.helper.task.data.h.j();
                        if (android.text.TextUtils.isEmpty(v12_30)) {
                            com.yunke.helper.task.data.h.T(1);
                            String v12_31 = com.yunke.helper.task.data.h.r();
                            if (android.text.TextUtils.isEmpty(v12_31)) {
                                this.b();
                                return;
                            } else {
                                this.c(v12_31, "", 0);
                                return;
                            }
                        } else {
                            this.c(v12_30, "", 0);
                            return;
                        }
                    }
                }
            } else {
                this.c(com.yunke.helper.task.data.h.r(), "", 0);
                return;
            }
        } else {
            com.yunke.util.j.d("重复进入标签界面");
            if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.label.ui.ContactLabelEditUI")) {
                com.yunke.util.j.d("当前UI_LABLE_FRIEND_NAME界面");
                com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.label.ui.ContactLabelEditUI");
                return;
            }
        }
        return;
    }
}
