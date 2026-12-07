package com.yunke.helper.action;
public class ActionAddContactLable implements com.yunke.helper.action.Action {

    public ActionAddContactLable()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p12)
    {
        com.yunke.util.j.a("ActionAddContactLable", "---ActionAddContactLable----");
        com.yunke.helper.w0.h(1000);
        if ((com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.label.ui.ContactLabelUI")) || (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.label.ui.ContactLabelSelectUI"))) {
            if (!com.yunke.helper.task.TaskId.assertTaskId(88)) {
                if (!com.yunke.helper.task.TaskId.assertTaskId(115)) {
                    if (!com.yunke.helper.task.TaskId.assertTaskId(89)) {
                        if (!com.yunke.helper.task.TaskId.assertTaskId(135)) {
                            if (!com.yunke.helper.task.TaskId.assertTaskId(143)) {
                                if (!com.yunke.helper.task.TaskId.assertTaskId(149)) {
                                    if (!com.yunke.helper.task.TaskId.assertTaskId(111)) {
                                        if (!com.yunke.helper.task.TaskId.assertTaskId(2)) {
                                            if (!com.yunke.helper.task.TaskId.assertTaskId(58)) {
                                                if (!com.yunke.helper.task.TaskId.assertTaskId(1)) {
                                                    java.util.List v0_63;
                                                    if (!com.yunke.helper.task.TaskId.assertTaskId(30)) {
                                                        if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.h0.Z())) {
                                                            v0_63 = "";
                                                        } else {
                                                            v0_63 = com.yunke.helper.task.data.h0.Z().split("#,#")[0].trim();
                                                        }
                                                    } else {
                                                        com.yunke.helper.task.data.b.N(1);
                                                        v0_63 = com.yunke.helper.task.data.b.E();
                                                    }
                                                    if (!android.text.TextUtils.isEmpty(v0_63)) {
                                                        this.c(com.yunke.helper.action.c.a(v0_63));
                                                    }
                                                } else {
                                                    com.yunke.util.j.a("标签测试", "ActionAddContactLable====3");
                                                    com.yunke.helper.w0.h(1000);
                                                    this.c(com.yunke.helper.action.b.a(com.yunke.helper.task.data.b.n()));
                                                    com.yunke.helper.task.data.b.Q(1);
                                                }
                                            } else {
                                                if ((com.yunke.helper.task.data.a.u() == null) || (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.a.u().getLabel()))) {
                                                    java.util.List v0_2 = com.yunke.helper.task.data.b.E();
                                                } else {
                                                    v0_2 = com.yunke.helper.task.data.a.u().getLabel();
                                                }
                                                if (!android.text.TextUtils.isEmpty(v0_2)) {
                                                    this.c(com.yunke.helper.action.a.a(v0_2.split(",")));
                                                }
                                                com.yunke.helper.task.data.b.N(1);
                                            }
                                            com.yunke.helper.task.data.h0.l();
                                        } else {
                                            this.c(com.yunke.helper.task.data.k.j());
                                            com.yunke.helper.task.data.k.R(1);
                                        }
                                    } else {
                                        this.c(com.yunke.helper.task.data.a.m());
                                        com.yunke.helper.task.data.a.d0(1);
                                    }
                                } else {
                                    this.c(com.yunke.helper.task.data.m.h());
                                    com.yunke.helper.task.data.m.r(1);
                                }
                            } else {
                                this.c(com.yunke.helper.task.data.v.l());
                                com.yunke.helper.task.data.v.F(1);
                            }
                        } else {
                            if (com.yunke.helper.task.data.c.d() == 1) {
                                this.b();
                            }
                            this.c(com.yunke.helper.task.data.c.b().getLabelList());
                            com.yunke.helper.task.data.c.h(1);
                        }
                    } else {
                        java.util.List v0_14 = com.yunke.helper.action.SyncLableBySearchMem.a;
                        if (v0_14 != null) {
                            java.util.List v0_16 = ((java.util.List) v0_14.get(com.yunke.helper.task.data.k.b));
                            if (v0_16 != null) {
                                this.c(v0_16);
                            }
                        }
                        com.yunke.helper.task.data.k.g();
                    }
                } else {
                    java.util.List v0_18 = com.yunke.helper.task.data.a0.m();
                    if (v0_18.getMethod() == 1) {
                        this.b();
                    }
                    if (!android.text.TextUtils.isEmpty(v0_18.getLabel())) {
                        java.util.List v0_20 = v0_18.getLabel().split(",");
                        if (v0_20.length > 0) {
                            this.c(com.yunke.helper.action.a.a(v0_20));
                        }
                    }
                    com.yunke.helper.task.data.a0.C(1);
                }
            } else {
                if (com.yunke.helper.action.SyncLableMem.c) {
                    this.b();
                }
                this.c(com.yunke.helper.action.SyncLableMem.a);
                com.yunke.helper.action.SyncLableMem.b = 1;
            }
            com.yunke.util.j.a("标签测试", "标签设置完成，准备点击发送按钮");
            com.yunke.helper.w0.h(1000);
            java.util.List v0_26 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
            com.yunke.util.j.a("标签测试", "标签设置完成-----000");
            if (v0_26 == null) {
                com.yunke.util.j.a("标签测试", "标签设置完成-----000---重新获取");
                v0_26 = com.yunke.helper.accessibility.n.J("android.widget.Button", "完成");
            }
            if (v0_26 == null) {
                com.yunke.util.j.a("标签测试", "标签设置完成-----000---重新获取---222");
                v0_26 = com.yunke.helper.accessibility.n.T("完成");
            }
            if (v0_26 == null) {
                com.yunke.util.j.a("标签测试", "标签设置完成-----2222");
                java.util.List v0_34 = com.yunke.rpa.api.By.a.R0("完成").w0(1).P(-1);
                if (v0_34 == null) {
                    if ((!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.label.ui.ContactLabelUI")) || (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.label.ui.ContactLabelSelectUI"))) {
                        com.yunke.util.j.a("标签测试", "标签设置，界面不一致，没有点击确定按钮");
                        java.util.Iterator v12_4 = com.yunke.helper.accessibility.n.E("android.widget.Button");
                        if ((v12_4 != null) && (!v12_4.isEmpty())) {
                            java.util.Iterator v12_5 = v12_4.iterator();
                            while (v12_5.hasNext()) {
                                java.util.List v0_39 = ((android.view.accessibility.AccessibilityNodeInfo) v12_5.next());
                                StringBuilder v1_1 = new StringBuilder();
                                v1_1.append("nodeInfo---");
                                v1_1.append(com.yunke.helper.accessibility.n.g0(v0_39));
                                com.yunke.util.j.a("标签测试", v1_1.toString());
                            }
                        }
                    } else {
                        com.yunke.util.j.a("标签测试", "----当前界面还对，直接执行-----");
                        com.yunke.helper.w0.h(1000);
                        java.util.Iterator v12_7 = com.yunke.helper.accessibility.n.J("android.widget.Button", "完成");
                        if (v12_7 == null) {
                            com.yunke.util.j.a("标签测试", "标签设置完成-----4444");
                            com.yunke.helper.accessibility.n.L0();
                        } else {
                            com.yunke.util.j.a("标签测试", "标签设置完成-----3333");
                            com.yunke.helper.accessibility.n.V0(v12_7);
                        }
                    }
                } else {
                    com.yunke.util.j.a("标签测试", "uiObject存在-----点击按钮");
                    v0_34.q0();
                }
            } else {
                com.yunke.util.j.a("标签测试", "标签设置完成-----111");
                if (!v0_26.isEnabled()) {
                    com.yunke.util.j.a("标签测试", "没有设置内容");
                    com.yunke.helper.accessibility.n.L0();
                } else {
                    com.yunke.util.j.a("标签测试", "标签设置完成-----点击按钮");
                    com.yunke.helper.accessibility.n.V0(v0_26);
                }
            }
            if ((!com.yunke.helper.task.TaskId.assertTaskId(30)) && (!com.yunke.helper.task.TaskId.assertTaskId(1))) {
                com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.mm.ui.contact.ContactRemarkInfoModUI");
                return;
            } else {
                com.yunke.util.j.a("标签测试", "ActionAddContactLable====2");
                com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.mm.ui.contact.ModRemarkNameUI");
                return;
            }
        } else {
            com.yunke.util.j.a("ActionAddContactLable", "----重复进入-----");
            return;
        }
    }

    public void b()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT);
        if ((v0_1 != null) && (v0_1.getParent() != null)) {
            android.view.accessibility.AccessibilityNodeInfo v0_2 = v0_1.getParent();
            if (v0_2 != null) {
                int v1_0 = 0;
                while (v1_0 < v0_2.getChildCount()) {
                    android.view.accessibility.AccessibilityNodeInfo v2_1 = v0_2.getChild(v1_0);
                    if ("android.widget.TextView".equals(v2_1.getClassName().toString())) {
                        com.yunke.helper.accessibility.n.N0(v2_1);
                        com.yunke.helper.w0.j();
                        com.yunke.helper.accessibility.n.N0(v2_1);
                    }
                    v1_0++;
                }
            }
        }
        return;
    }

    public void c(java.util.List p5)
    {
        if (!p5.isEmpty()) {
            com.yunke.util.j.a("标签测试", "editLabels--进入添加标签");
            if (android.text.TextUtils.equals("选择标签", com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ACTIVITY_TITLE_BAR_TITLE)))) {
                com.yunke.util.j.a("标签测试", "editLabels--进入新添加标签");
                com.yunke.helper.action.WechatScriptLableUtil.a.a(p5);
                return;
            } else {
                java.util.Iterator v5_1 = p5.iterator();
                while (v5_1.hasNext()) {
                    float v0_7 = ((String) v5_1.next());
                    com.yunke.util.j.a("标签测试", "editLabels--进入旧添加标签");
                    float v2_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT);
                    if (v2_2 != 0) {
                        com.yunke.helper.accessibility.n.C1(v2_2, v0_7);
                        com.yunke.helper.w0.h(1000);
                        float v0_9 = new android.graphics.Rect();
                        float v2_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT);
                        if (v2_5 != 0) {
                            v2_5.getBoundsInScreen(v0_9);
                            com.yunke.helper.accessibility.n.S0(((float) (v0_9.right + 10)), (((float) (v0_9.top + v0_9.bottom)) / 1073741824));
                        }
                        com.yunke.helper.w0.i();
                    }
                }
                return;
            }
        } else {
            com.yunke.util.j.a("标签测试", "editLabels--数据为空---");
            return;
        }
    }
}
