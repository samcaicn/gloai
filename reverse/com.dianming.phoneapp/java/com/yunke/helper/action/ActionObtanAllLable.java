package com.yunke.helper.action;
public class ActionObtanAllLable implements com.yunke.helper.action.Action {

    public ActionObtanAllLable()
    {
        return;
    }

    private void b(String p6, int p7)
    {
        com.yunke.helper.w0.j();
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE);
        String v1_0 = "";
        long v2_3 = 0;
        while ((v0_1 != null) && (v2_3 < v0_1.getChildCount())) {
            String v1_1 = v0_1.getChild(v2_3);
            boolean v3_2 = com.yunke.helper.accessibility.n.N(v1_1, com.yunke.helper.util.WechatUI.ID_SON_LABLE);
            int v4_1 = com.yunke.helper.accessibility.n.g0(v3_2);
            if ((v3_2) && (!android.text.TextUtils.isEmpty(v4_1))) {
                com.yunke.util.j.a("标签", v4_1);
                if ((com.yunke.helper.action.LabelSettingMem.f(v4_1)) && (!com.yunke.helper.action.LabelSettingMem.o(v4_1))) {
                    com.yunke.helper.accessibility.n.N0(v1_1);
                    com.yunke.helper.task.data.n.d(v4_1);
                    return;
                }
            }
            v2_3++;
            v1_0 = v4_1;
        }
        if ((p7 >= 3) || ((v0_1 == null) || (v0_1.getChildCount() < 4))) {
            if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.label.ui.ContactLabelManagerUI")) {
                com.yunke.util.j.c("wxz", "ContactLabelManagerUI 页面lable list 滑不动了，准备结束任务。listView: ");
                com.yunke.helper.task.data.o0.K(1);
                com.yunke.helper.task.TaskId.stop();
            }
            return;
        } else {
            if (v1_0.equals(p6)) {
                p7++;
            }
            com.yunke.helper.w0.i();
            if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.label.ui.ContactLabelManagerUI")) {
                v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE);
            }
            com.yunke.helper.accessibility.n.z0(v0_1);
            com.yunke.helper.w0.h(1300);
            this.b(v1_0, p7);
            return;
        }
    }

    private void c(String p8, int p9)
    {
        long v0_3;
        if (com.yunke.helper.task.data.h.y() != 0) {
            v0_3 = com.yunke.helper.task.data.h.i();
        } else {
            v0_3 = com.yunke.helper.task.data.h.h();
        }
        if (v0_3 != 0) {
            android.view.accessibility.AccessibilityNodeInfo v1_0 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE);
            if (v1_0 == null) {
                com.yunke.helper.w0.j();
                v1_0 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE);
                if (v1_0 == null) {
                    com.yunke.helper.w0.j();
                    com.yunke.helper.w0.j();
                    v1_0 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE);
                }
            }
            if (v1_0 != null) {
                String v3_0 = "";
                int v4_0 = 0;
                while (v4_0 < v1_0.getChildCount()) {
                    String v3_1 = v1_0.getChild(v4_0);
                    boolean v5_2 = com.yunke.helper.accessibility.n.N(v3_1, com.yunke.helper.util.WechatUI.ID_SON_LABLE);
                    String v6 = com.yunke.helper.accessibility.n.g0(v5_2);
                    if ((v5_2) && (!android.text.TextUtils.isEmpty(v6))) {
                        v0_3.getLabelName();
                        if (v0_3.getLabelName().equals(v6)) {
                            com.yunke.helper.w0.i();
                            com.yunke.helper.accessibility.n.N0(v3_1);
                            return;
                        }
                    }
                    v4_0++;
                    v3_0 = v6;
                }
                if ((p9 >= 3) || (v1_0.getChildCount() < 4)) {
                    com.yunke.helper.w0.i();
                    com.yunke.helper.task.data.w.L(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE), 0);
                    com.yunke.helper.w0.i();
                    com.yunke.helper.task.data.h.e();
                } else {
                    if (v3_0.equals(p8)) {
                        p9++;
                    }
                    com.yunke.helper.accessibility.n.z0(v1_0);
                    com.yunke.helper.w0.h(1300);
                }
                this.c(v3_0, p9);
            }
            return;
        } else {
            com.yunke.helper.task.TaskId.stop();
            return;
        }
    }

    private void d(String p8, String p9, int p10)
    {
        int v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE);
        if (v0_2 == 0) {
            com.yunke.helper.w0.j();
            v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE);
            if (v0_2 == 0) {
                com.yunke.helper.w0.j();
                com.yunke.helper.w0.j();
                v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE);
            }
        }
        if (v0_2 != 0) {
            long v3_0 = 0;
            String v4_1 = "";
            while (v3_0 < v0_2.getChildCount()) {
                String v4_0 = v0_2.getChild(v3_0);
                boolean v5_1 = com.yunke.helper.accessibility.n.N(v4_0, com.yunke.helper.util.WechatUI.ID_SON_LABLE);
                String v6 = com.yunke.helper.accessibility.n.g0(v5_1);
                if ((!v5_1) || ((android.text.TextUtils.isEmpty(v6)) || (!p8.equals(v6)))) {
                    v3_0++;
                    v4_1 = v6;
                } else {
                    com.yunke.helper.accessibility.n.N0(v4_0);
                    return;
                }
            }
            if ((p10 >= 3) || (v0_2.getChildCount() < 4)) {
                if (!com.yunke.helper.task.TaskId.assertTaskId(131)) {
                    if (!com.yunke.helper.task.TaskId.assertTaskId(130)) {
                        if (!com.yunke.helper.task.TaskId.assertTaskId(151)) {
                            if ((!com.yunke.helper.task.TaskId.assertTaskId(152)) && ((!com.yunke.helper.task.TaskId.assertTaskId(153)) && (!com.yunke.helper.task.TaskId.assertTaskId(154)))) {
                                if (com.yunke.helper.task.TaskId.assertTaskId(166)) {
                                    com.yunke.helper.task.data.n0.g();
                                    String v8_19 = com.yunke.helper.task.data.n0.j();
                                    if (android.text.TextUtils.isEmpty(v8_19)) {
                                        com.yunke.helper.task.TaskId.stop();
                                        return;
                                    } else {
                                        com.yunke.helper.task.data.w.L(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE), 0);
                                        this.d(v8_19, "", 0);
                                        return;
                                    }
                                }
                            } else {
                                com.yunke.helper.w0.h(500);
                                if ((!com.yunke.helper.task.TaskId.assertTaskId(154)) || ((!com.yunke.helper.task.data.h.B()) || (com.yunke.helper.task.data.h.x().isEmpty()))) {
                                    String v8_28;
                                    com.yunke.helper.task.data.w.L(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE), 0);
                                    com.yunke.helper.w0.i();
                                    if ((!com.yunke.helper.task.TaskId.assertTaskId(153)) || (!com.yunke.helper.task.data.h.C())) {
                                        v8_28 = com.yunke.helper.task.data.h.j();
                                    } else {
                                        v8_28 = com.yunke.helper.task.data.h.l();
                                    }
                                    if (!android.text.TextUtils.isEmpty(v8_28)) {
                                        this.d(v8_28, "", 0);
                                    } else {
                                        com.yunke.helper.task.TaskId.stop("暂未找到该标签");
                                        return;
                                    }
                                } else {
                                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_LABEL_CREATE_BTN);
                                    return;
                                }
                            }
                        } else {
                            com.yunke.helper.task.data.h.V(1);
                            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_LABEL_CREATE_BTN);
                            return;
                        }
                    } else {
                        if ((com.yunke.helper.task.data.g.u()) || (!com.yunke.helper.task.data.g.v())) {
                            com.yunke.helper.task.data.g.H(1);
                            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_LABEL_CREATE_BTN);
                            return;
                        } else {
                            com.yunke.helper.task.TaskId.stop("暂未找到该标签");
                            return;
                        }
                    }
                } else {
                    com.yunke.helper.task.data.g.H(1);
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_LABEL_CREATE_BTN);
                    return;
                }
            } else {
                if (v4_1.equals(p9)) {
                    p10++;
                }
                com.yunke.helper.accessibility.n.z0(v0_2);
                com.yunke.helper.w0.h(1300);
                this.d(p8, v4_1, p10);
                return;
            }
        }
        return;
    }

    private void e(String p6)
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE);
        if (v0_1 == null) {
            com.yunke.helper.w0.j();
            v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE);
            if (v0_1 == null) {
                com.yunke.helper.w0.j();
                com.yunke.helper.w0.j();
            }
        }
        if (v0_1 != null) {
            int v2 = 0;
            while (v2 < v0_1.getChildCount()) {
                String v3_2 = com.yunke.helper.accessibility.n.N(v0_1.getChild(v2), com.yunke.helper.util.WechatUI.ID_SON_LABLE);
                String v4_1 = com.yunke.helper.accessibility.n.g0(v3_2);
                if ((v3_2 != null) && (!android.text.TextUtils.isEmpty(v4_1))) {
                    if (!p6.equals(v4_1)) {
                        String v3_10;
                        com.yunke.helper.task.data.w.L(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE), 0);
                        com.yunke.helper.w0.i();
                        if ((!com.yunke.helper.task.TaskId.assertTaskId(153)) || (!com.yunke.helper.task.data.h.C())) {
                            v3_10 = com.yunke.helper.task.data.h.j();
                        } else {
                            v3_10 = com.yunke.helper.task.data.h.l();
                        }
                        if (!android.text.TextUtils.isEmpty(v3_10)) {
                            this.d(v3_10, "", 0);
                        } else {
                            com.yunke.helper.task.TaskId.stop("暂未找到该标签");
                        }
                    } else {
                        com.yunke.helper.w0.i();
                        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_LABEL_CREATE_BTN);
                        return;
                    }
                }
                v2++;
            }
        }
        return;
    }

    private void f(android.view.accessibility.AccessibilityNodeInfo p6, String p7, int p8)
    {
        com.yunke.helper.task.data.LabelEntity v0_0 = "";
        int v1_0 = 0;
        while ((p6 != null) && (v1_0 < p6.getChildCount())) {
            com.yunke.helper.task.data.LabelEntity v0_1 = p6.getChild(v1_0);
            boolean v2_2 = com.yunke.helper.accessibility.n.N(v0_1, com.yunke.helper.util.WechatUI.ID_SON_LABLE);
            com.yunke.helper.task.data.LabelEntity v0_2 = com.yunke.helper.accessibility.n.N(v0_1, com.yunke.helper.util.WechatUI.ID_LABELS_COUNT);
            String v3_1 = com.yunke.helper.accessibility.n.g0(v2_2);
            String v4 = com.yunke.helper.accessibility.n.g0(v0_2);
            if ((v2_2) && ((!android.text.TextUtils.isEmpty(v3_1)) && ((v0_2 != null) && ((!android.text.TextUtils.isEmpty(v4)) && ((!com.yunke.helper.action.SayHelloMem.x(v3_1)) && (!"未设置标签的朋友".equals(v3_1))))))) {
                com.yunke.helper.task.data.LabelEntity v0_8 = new com.yunke.helper.task.data.LabelEntity();
                v0_8.setLabelName(v3_1);
                v0_8.setLabelCount(v4);
                com.yunke.helper.action.SayHelloMem.b(v0_8);
                com.yunke.helper.action.SayHelloMem.a(v3_1);
            }
            v1_0++;
            v0_0 = v3_1;
        }
        com.yunke.helper.w0.j();
        if ((p8 >= 3) || ((p6 == null) || (p6.getChildCount() < 4))) {
            com.yunke.common.utils.b0.s("key_wechat_only_labels", new com.google.gson.Gson().toJson(com.yunke.helper.action.SayHelloMem.m()));
            com.yunke.helper.accessibility.n.L0();
            com.yunke.helper.task.TaskId.stop(51);
            return;
        } else {
            if (v0_0.equals(p7)) {
                p8++;
            }
            com.yunke.helper.accessibility.n.z0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE));
            com.yunke.helper.w0.h(1300);
            this.f(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE), v0_0, p8);
            return;
        }
    }

    private void g(android.view.accessibility.AccessibilityNodeInfo p4, java.util.Set p5, String p6, int p7)
    {
        String v0_0 = "";
        long v1_0 = 0;
        while ((p4 != null) && (v1_0 < p4.getChildCount())) {
            String v0_2 = com.yunke.helper.accessibility.n.N(p4.getChild(v1_0), com.yunke.helper.util.WechatUI.ID_SON_LABLE);
            int v2_2 = com.yunke.helper.accessibility.n.g0(v0_2);
            if ((v0_2 != null) && (!android.text.TextUtils.isEmpty(v2_2))) {
                p5.add(v2_2);
            }
            v1_0++;
            v0_0 = v2_2;
        }
        if ((p7 < 3) && ((p4 != null) && (p4.getChildCount() >= 4))) {
            if (v0_0.equals(p6)) {
                p7++;
            }
            com.yunke.helper.w0.g();
            com.yunke.helper.accessibility.n.z0(p4);
            com.yunke.helper.w0.h(1300);
            this.g(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE), p5, v0_0, p7);
        }
        return;
    }

    private void h(android.view.accessibility.AccessibilityNodeInfo p8, String p9, int p10)
    {
        String v0_0 = "";
        int v1_0 = 0;
        while ((p8 != null) && (v1_0 < p8.getChildCount())) {
            String v0_1 = p8.getChild(v1_0);
            boolean v3_2 = com.yunke.helper.accessibility.n.N(v0_1, com.yunke.helper.util.WechatUI.ID_SON_LABLE);
            String v4_1 = com.yunke.helper.accessibility.n.N(v0_1, com.yunke.helper.util.WechatUI.ID_LABELS_COUNT);
            String v5 = com.yunke.helper.accessibility.n.g0(v3_2);
            String v6 = com.yunke.helper.accessibility.n.g0(v4_1);
            if ((v3_2) && ((!android.text.TextUtils.isEmpty(v5)) && ((v4_1 != null) && (!"(0)".equals(v6))))) {
                boolean v3_7 = new StringBuilder();
                v3_7.append("nodeInfosById1.getText().toString():  ");
                v3_7.append(v5);
                com.yunke.util.j.c("wxz", v3_7.toString());
                if ((!com.yunke.helper.action.SayHelloMem.A(v5)) && (!"未设置标签的朋友".equals(v5))) {
                    String v8_14 = new StringBuilder();
                    v8_14.append("未加入的---:  ");
                    v8_14.append(v5);
                    com.yunke.util.j.c("wxz", v8_14.toString());
                    com.yunke.helper.action.SayHelloMem.d(v5);
                    com.yunke.helper.action.SayHelloMem.S(v6);
                    com.yunke.helper.accessibility.n.N0(v0_1);
                    return;
                }
            }
            v1_0++;
            v0_0 = v5;
        }
        com.yunke.util.j.c("wxz", "obtainLableAndClick---------obtainLableAndClick-------");
        if ((p10 >= 3) || ((p8 == null) || (p8.getChildCount() < 4))) {
            com.yunke.util.j.c("wxz", "obtainLableAndClick----无法滑动准备结束");
            com.yunke.common.utils.b0.s("key_wechat_friend_label", new com.google.gson.Gson().toJson(com.yunke.helper.action.SayHelloMem.m()));
            com.yunke.helper.accessibility.n.L0();
            com.yunke.helper.task.TaskId.stop(51);
            return;
        } else {
            if (v0_0.equals(p9)) {
                p10++;
            }
            com.yunke.helper.w0.i();
            com.yunke.helper.accessibility.n.z0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE));
            com.yunke.helper.w0.h(1300);
            this.h(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE), v0_0, p10);
            return;
        }
    }

    private void i(int p5)
    {
        if ((p5 < 20) && (com.yunke.rpa.api.By.a.q("TextView").n0("搜索").w0(1).P(-1) == null)) {
            android.view.accessibility.AccessibilityNodeInfo v0_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE);
            if (v0_4 == null) {
                com.yunke.helper.w0.j();
                v0_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE);
                if (v0_4 == null) {
                    com.yunke.helper.w0.j();
                    com.yunke.helper.w0.j();
                    v0_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE);
                }
            }
            if (v0_4 != null) {
                int v5_1 = (p5 + 1);
                com.yunke.helper.w0.g();
                com.yunke.helper.accessibility.n.F1(v0_4);
                com.yunke.helper.w0.i();
                this.i(v5_1);
            }
        }
        return;
    }

    private void j()
    {
        com.yunke.helper.w0.h(2000);
        if ((com.yunke.helper.accessibility.n.I("android.widget.ProgressBar") == null) && (com.yunke.helper.accessibility.n.T("请稍候...") == null)) {
            return;
        } else {
            com.yunke.helper.w0.h(3000);
            this.j();
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p15)
    {
        com.yunke.helper.w0.i();
        this.j();
        com.yunke.util.j.c("wxz", "到了标签列表界面");
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.label.ui.ContactLabelManagerUI")) {
            if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE) == null) {
                com.yunke.helper.w0.j();
                if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE) == null) {
                    com.yunke.helper.w0.j();
                    com.yunke.helper.w0.j();
                }
            }
            if (!com.yunke.helper.task.TaskId.assertTaskId(99)) {
                if ((!com.yunke.helper.task.TaskId.assertTaskId(139)) && ((!com.yunke.helper.task.TaskId.assertTaskId(140)) && (!com.yunke.helper.task.TaskId.assertTaskId(151)))) {
                    if ((!com.yunke.helper.task.TaskId.assertTaskId(152)) && ((!com.yunke.helper.task.TaskId.assertTaskId(153)) && (!com.yunke.helper.task.TaskId.assertTaskId(154)))) {
                        if (!com.yunke.helper.task.TaskId.assertTaskId(3)) {
                            if (!com.yunke.helper.task.TaskId.assertTaskId(51)) {
                                if (!com.yunke.helper.task.TaskId.assertTaskId(131)) {
                                    if (!com.yunke.helper.task.TaskId.assertTaskId(130)) {
                                        if (!com.yunke.helper.task.TaskId.assertTaskId(166)) {
                                            if (com.yunke.helper.task.TaskId.get().mCurrentId > -1) {
                                                if (com.yunke.helper.task.TaskId.assertTaskId(6)) {
                                                    com.yunke.helper.task.data.h0.B0(0);
                                                }
                                                if (com.yunke.helper.action.LabelSettingMem.h()) {
                                                    if (com.yunke.helper.task.TaskId.assertTaskId(84)) {
                                                        long v4_0;
                                                        long v6_0;
                                                        android.view.accessibility.AccessibilityNodeInfo v15_80 = com.yunke.helper.task.data.w.q();
                                                        java.util.Map$Entry v1_32 = com.yunke.helper.task.data.w.l();
                                                        if (v1_32 == null) {
                                                            v4_0 = 0;
                                                            v6_0 = 0;
                                                        } else {
                                                            v1_32.toString();
                                                            v4_0 = v1_32.g();
                                                            v6_0 = v1_32.f();
                                                            v15_80.put(v1_32, Boolean.TRUE);
                                                        }
                                                        android.view.accessibility.AccessibilityNodeInfo v15_2 = v15_80.entrySet().iterator();
                                                        while (v15_2.hasNext()) {
                                                            java.util.Map$Entry v1_9 = ((java.util.Map$Entry) v15_2.next());
                                                            if (!((Boolean) v1_9.getValue()).booleanValue()) {
                                                                long v6_1 = (v6_0 - (System.currentTimeMillis() - v4_0));
                                                                if (v6_1 > 0) {
                                                                    com.yunke.helper.w0.h(v6_1);
                                                                }
                                                                android.view.accessibility.AccessibilityNodeInfo v15_11 = ((com.yunke.helper.task.data.z) v1_9.getKey());
                                                                v15_11.l(System.currentTimeMillis());
                                                                com.yunke.helper.task.data.w.N(v15_11);
                                                                v15_11.toString();
                                                                com.yunke.helper.action.LabelSettingMem.e();
                                                                com.yunke.helper.task.data.o0.b();
                                                                com.yunke.helper.task.data.w.L(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE), 0);
                                                                return;
                                                            }
                                                        }
                                                    }
                                                    com.yunke.util.j.c("wxz", "ContactLabelManagerUI 页面所有标签都发完了，准备结束任务。");
                                                    if (com.yunke.helper.action.LabelSettingMem.g != null) {
                                                        android.view.accessibility.AccessibilityNodeInfo v15_6 = new StringBuilder();
                                                        v15_6.append("最终已发送：");
                                                        v15_6.append(com.yunke.helper.action.LabelSettingMem.g.size());
                                                        v15_6.append("个。\n");
                                                        v15_6.append(java.util.Arrays.toString(com.yunke.helper.action.LabelSettingMem.g.toArray()));
                                                        com.yunke.util.j.c("wxz", v15_6.toString());
                                                    }
                                                    com.yunke.helper.task.data.o0.K(1);
                                                    com.yunke.helper.task.TaskId.stop();
                                                    return;
                                                } else {
                                                    this.b("", 0);
                                                    return;
                                                }
                                            }
                                        } else {
                                            android.view.accessibility.AccessibilityNodeInfo v15_15 = com.yunke.helper.task.data.n0.j();
                                            if (android.text.TextUtils.isEmpty(v15_15)) {
                                                com.yunke.helper.task.TaskId.stop();
                                                return;
                                            } else {
                                                this.d(v15_15, "", 0);
                                                return;
                                            }
                                        }
                                    } else {
                                        if ((com.yunke.helper.task.data.g.u()) || (!com.yunke.helper.task.data.g.v())) {
                                            this.i(0);
                                            android.view.accessibility.AccessibilityNodeInfo v15_18 = com.yunke.helper.task.data.g.e();
                                            if (android.text.TextUtils.isEmpty(v15_18)) {
                                                com.yunke.helper.task.TaskId.stop();
                                                return;
                                            } else {
                                                com.yunke.helper.task.data.g.E(0);
                                                this.d(v15_18, "", 0);
                                                return;
                                            }
                                        } else {
                                            this.d(com.yunke.helper.task.data.g.k(), "", 0);
                                            return;
                                        }
                                    }
                                } else {
                                    this.d(com.yunke.helper.task.data.g.j(), "", 0);
                                    return;
                                }
                            } else {
                                android.view.accessibility.AccessibilityNodeInfo v15_24 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE);
                                if (v15_24 == null) {
                                    com.yunke.util.j.c("wxz", "-----nodeInfosById==null");
                                    com.yunke.helper.w0.h(3000);
                                    v15_24 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE);
                                }
                                if (v15_24 == null) {
                                    long v2_1;
                                    com.yunke.util.j.c("wxz", "-----nodeInfosById==还是没获取到,再次等待");
                                    com.yunke.helper.w0.h(3000);
                                    v15_24 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE);
                                    java.util.Map$Entry v1_12 = new StringBuilder();
                                    v1_12.append("-----nodeInfosById！=null");
                                    if (v15_24 == null) {
                                        v2_1 = 0;
                                    } else {
                                        v2_1 = 1;
                                    }
                                    v1_12.append(v2_1);
                                    com.yunke.util.j.c("wxz", v1_12.toString());
                                }
                                if (com.yunke.helper.action.SayHelloMem.s() < 1) {
                                    this.h(v15_24, "", 0);
                                    return;
                                } else {
                                    this.f(v15_24, "", 0);
                                    return;
                                }
                            }
                        } else {
                            long v0_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE);
                            java.util.Map$Entry v1_15 = new java.util.HashSet();
                            this.g(v0_5, v1_15, "", 0);
                            com.yunke.common.utils.b0.s("key_wechat_labels", new com.google.gson.Gson().toJson(v1_15));
                            new com.google.gson.Gson().toJson(v1_15);
                            com.yunke.helper.accessibility.n.L0();
                            com.yunke.helper.task.TaskId.stop(3);
                            return;
                        }
                    } else {
                        com.yunke.helper.task.data.w.L(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE), 0);
                        com.yunke.helper.w0.i();
                        if (com.yunke.helper.task.data.h.C()) {
                            com.yunke.helper.task.data.h.T(0);
                            long v0_15 = com.yunke.helper.a0.n().p();
                            java.util.Map$Entry v1_18 = new StringBuilder();
                            v1_18.append("等待时间（");
                            v1_18.append(com.yunke.helper.task.data.h.m());
                            v1_18.append("）秒");
                            v0_15.N(v1_18.toString());
                            com.yunke.helper.w0.h((com.yunke.helper.task.data.h.m().longValue() * 1000));
                            com.yunke.helper.a0.n().p().N(0);
                        }
                        long v0_21 = com.yunke.helper.task.data.h.j();
                        if (android.text.TextUtils.isEmpty(v0_21)) {
                            if (!com.yunke.helper.task.TaskId.assertTaskId(152)) {
                                if (!com.yunke.helper.task.TaskId.assertTaskId(154)) {
                                    com.yunke.helper.task.data.h.T(1);
                                    android.view.accessibility.AccessibilityNodeInfo v15_33 = com.yunke.helper.task.data.h.l();
                                    if (android.text.TextUtils.isEmpty(v15_33)) {
                                        if (com.yunke.helper.task.TaskId.assertTaskId(153)) {
                                            com.yunke.helper.task.data.h.U(1);
                                        }
                                        com.yunke.helper.task.TaskId.stop();
                                        return;
                                    } else {
                                        this.d(v15_33, "", 0);
                                        return;
                                    }
                                } else {
                                    if (com.yunke.helper.task.data.h.x().isEmpty()) {
                                        com.yunke.helper.task.TaskId.stop("暂未发现重复好友");
                                        return;
                                    } else {
                                        com.yunke.helper.task.data.h.S(1);
                                        this.d(com.yunke.helper.task.data.h.r(), "", 0);
                                        return;
                                    }
                                }
                            } else {
                                com.yunke.helper.task.data.h.U(1);
                                com.yunke.helper.task.TaskId.stop();
                                return;
                            }
                        } else {
                            this.d(v0_21, "", 0);
                            return;
                        }
                    }
                } else {
                    if ((com.yunke.helper.task.TaskId.assertTaskId(151)) && (com.yunke.helper.task.data.h.F())) {
                        long v0_27 = com.yunke.helper.a0.n().p();
                        java.util.Map$Entry v1_22 = new StringBuilder();
                        v1_22.append("等待时间（");
                        v1_22.append(com.yunke.helper.task.data.h.m());
                        v1_22.append("）秒");
                        v0_27.N(v1_22.toString());
                        com.yunke.helper.w0.h((com.yunke.helper.task.data.h.m().longValue() * 1000));
                        com.yunke.helper.a0.n().p().N(0);
                        com.yunke.helper.task.data.h.W(0);
                    }
                    if (!com.yunke.helper.task.data.h.D()) {
                        if ((com.yunke.helper.task.data.h.y() != 1) || ((!com.yunke.helper.task.TaskId.assertTaskId(139)) || (com.yunke.helper.task.data.h.e() != -1))) {
                            com.yunke.helper.task.data.w.L(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE), 0);
                            com.yunke.helper.w0.i();
                            com.yunke.helper.task.data.h.T(0);
                            if (!com.yunke.helper.task.TaskId.assertTaskId(139)) {
                                if (!com.yunke.helper.task.TaskId.assertTaskId(140)) {
                                    if (com.yunke.helper.task.TaskId.assertTaskId(151)) {
                                        com.yunke.helper.w0.i();
                                        this.d(com.yunke.helper.task.data.h.r(), "", 0);
                                    }
                                } else {
                                    if (com.yunke.helper.task.data.h.g() > 1) {
                                        android.view.accessibility.AccessibilityNodeInfo v15_45 = com.yunke.helper.a0.n().p();
                                        long v0_40 = new StringBuilder();
                                        v0_40.append("等待时间（");
                                        v0_40.append(com.yunke.helper.task.data.h.m());
                                        v0_40.append("）秒");
                                        v15_45.N(v0_40.toString());
                                        com.yunke.helper.w0.h((com.yunke.helper.task.data.h.m().longValue() * 1000));
                                        com.yunke.helper.a0.n().p().N(0);
                                    }
                                    this.c("", 0);
                                    return;
                                }
                            } else {
                                if (com.yunke.helper.task.data.h.g() <= 1) {
                                    b3.f.h(com.yunke.helper.task.data.h.r(), "", 0);
                                    return;
                                } else {
                                    android.view.accessibility.AccessibilityNodeInfo v15_53 = com.yunke.helper.a0.n().p();
                                    long v0_45 = new StringBuilder();
                                    v0_45.append("等待时间（");
                                    v0_45.append(com.yunke.helper.task.data.h.m());
                                    v0_45.append("）秒");
                                    v15_53.N(v0_45.toString());
                                    com.yunke.helper.w0.h((com.yunke.helper.task.data.h.m().longValue() * 1000));
                                    com.yunke.helper.a0.n().p().N(0);
                                    com.yunke.helper.w0.i();
                                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_LABEL_CREATE_BTN);
                                    return;
                                }
                            }
                        } else {
                            com.yunke.helper.task.TaskId.stop();
                            return;
                        }
                    } else {
                        com.yunke.helper.task.TaskId.stop();
                        return;
                    }
                }
            } else {
                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_LABEL_CREATE_BTN);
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
