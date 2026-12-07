package com.yunke.helper.action;
public class ActionObtainLableNames implements com.yunke.helper.action.Action {

    public ActionObtainLableNames()
    {
        return;
    }

    private void b(android.view.accessibility.AccessibilityNodeInfo p19, String p20, int p21)
    {
        boolean v1_0 = p21;
        boolean v2_0 = 84;
        if (com.yunke.helper.task.TaskId.assertTaskId(84)) {
            com.yunke.helper.task.data.w.l();
            com.yunke.helper.task.data.w.q();
            if ((com.yunke.helper.task.data.w.l() == null) && (com.yunke.helper.task.data.w.q() != null)) {
                com.yunke.helper.task.data.z v3_3 = com.yunke.helper.task.data.w.q().entrySet().iterator();
                while (v3_3.hasNext()) {
                    String v4_3 = ((java.util.Map$Entry) v3_3.next());
                    if (!((Boolean) v4_3.getValue()).booleanValue()) {
                        com.yunke.helper.task.data.z v3_5 = ((com.yunke.helper.task.data.z) v4_3.getKey());
                        v3_5.l(System.currentTimeMillis());
                        com.yunke.helper.task.data.w.N(v3_5);
                        break;
                    }
                }
            }
        }
        if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
            String v4_0 = "";
            int v5_0 = 0;
            while ((p19 != null) && (v5_0 < p19.getChildCount())) {
                boolean v16_0;
                int v7_2 = p19.getChild(v5_0);
                String v8_5 = com.yunke.helper.accessibility.n.N(v7_2, com.yunke.helper.util.WechatUI.ID_CONVERSATION_DETAIL_PP_LIST);
                if (v8_5 == null) {
                    v16_0 = v2_0;
                    boolean v2_19 = b3.f.f(v7_2);
                    v4_0 = com.yunke.helper.accessibility.n.g0(v2_19);
                    if (!android.text.TextUtils.isEmpty(v4_0)) {
                        com.yunke.helper.w0.h(200);
                        if ((!com.yunke.helper.task.TaskId.assertTaskId(v16_0)) || (!com.yunke.helper.task.data.h0.J())) {
                            if (!android.text.TextUtils.isEmpty(v4_0)) {
                                String v8_2 = new StringBuilder();
                                v8_2.append("标签下的姓名3：");
                                v8_2.append(v4_0);
                                v8_2.append(" ,");
                                v8_2.append(com.yunke.helper.action.LabelSettingMem.j());
                                com.yunke.util.j.c("wxz", v8_2.toString());
                                if (com.yunke.helper.action.LabelSettingMem.p(v4_0)) {
                                    com.yunke.helper.DeamonService.d = 1;
                                    com.yunke.helper.w0.h(100);
                                } else {
                                    com.yunke.helper.action.LabelSettingMem.j();
                                    com.yunke.helper.action.LabelSettingMem.c(v4_0);
                                    if (((com.yunke.helper.task.data.o0.d()) && ((!com.yunke.helper.task.TaskId.assertTaskId(9)) || (!v4_0.equals(com.yunke.helper.task.data.h0.Z())))) && ((!com.yunke.helper.task.TaskId.assertTaskId(v16_0)) || ((!com.yunke.helper.task.data.h0.O()) || (com.yunke.helper.task.data.h0.L(v4_0))))) {
                                        com.yunke.helper.task.data.o0.a();
                                        com.yunke.helper.task.data.h0.x0(v4_0);
                                        com.yunke.helper.action.WechatCurrentActivity v0_1 = com.yunke.helper.task.data.h0.E();
                                        if (v0_1 <= null) {
                                            com.yunke.helper.w0.i();
                                        } else {
                                            com.yunke.helper.w0.h(((long) (v0_1 * 1000)));
                                        }
                                        com.yunke.helper.task.data.k.n = (com.yunke.helper.task.data.k.n & 1);
                                        com.yunke.helper.DeamonService.d = 1;
                                        com.yunke.helper.task.data.s.d(v4_0);
                                        com.yunke.helper.action.WechatCurrentActivity v0_6 = b3.f.j();
                                        boolean v1_1 = v2_19.isClickable();
                                        if ((v0_6 == null) || (v1_1)) {
                                            com.yunke.helper.accessibility.n.N0(v2_19);
                                        } else {
                                            com.yunke.helper.accessibility.n.N0(v7_2);
                                        }
                                        com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.profile.ui.ContactInfoUI");
                                        return;
                                    }
                                }
                            }
                        } else {
                            if (android.text.TextUtils.equals(v4_0, com.yunke.helper.task.data.h0.k())) {
                                com.yunke.helper.accessibility.n.N0(v2_19);
                                return;
                            }
                        }
                    }
                } else {
                    int v7_0 = 0;
                    while (v7_0 < v8_5.getChildCount()) {
                        boolean v16_3;
                        com.yunke.helper.w0.h(200);
                        boolean v15_1 = v8_5.getChild(v7_0);
                        boolean v16_1 = b3.f.f(v15_1);
                        if (!v16_1) {
                            v16_3 = v2_0;
                        } else {
                            v4_0 = com.yunke.helper.accessibility.n.g0(v16_1);
                            if ((!com.yunke.helper.task.TaskId.assertTaskId(v2_0)) || (!com.yunke.helper.task.data.h0.J())) {
                                if (android.text.TextUtils.isEmpty(v4_0)) {
                                } else {
                                    com.yunke.helper.action.LabelSettingMem.j();
                                    v16_3 = v2_0;
                                    boolean v2_2 = new StringBuilder();
                                    v2_2.append("标签下的姓名2：");
                                    v2_2.append(v4_0);
                                    v2_2.append(" ,");
                                    v2_2.append(com.yunke.helper.action.LabelSettingMem.j());
                                    com.yunke.util.j.c("wxz", v2_2.toString());
                                    if (com.yunke.helper.action.LabelSettingMem.p(v4_0)) {
                                        com.yunke.util.j.c("wxz", "当前备注重复1111111111：  ");
                                    } else {
                                        if (com.yunke.helper.task.data.o0.d()) {
                                            if (((!com.yunke.helper.task.TaskId.assertTaskId(9)) || (!v4_0.equals(com.yunke.helper.task.data.h0.Z()))) && ((!com.yunke.helper.task.TaskId.assertTaskId(v16_3)) || ((!com.yunke.helper.task.data.h0.O()) || (com.yunke.helper.task.data.h0.L(v4_0))))) {
                                                com.yunke.helper.DeamonService.d = 1;
                                                com.yunke.helper.task.data.o0.a();
                                                com.yunke.helper.task.data.h0.x0(v4_0);
                                                com.yunke.helper.action.LabelSettingMem.c(v4_0);
                                                com.yunke.helper.action.WechatCurrentActivity v0_8 = com.yunke.helper.task.data.h0.E();
                                                if (v0_8 <= null) {
                                                    com.yunke.helper.w0.i();
                                                } else {
                                                    com.yunke.helper.w0.h(((long) (v0_8 * 1000)));
                                                }
                                                com.yunke.helper.task.data.k.n = (com.yunke.helper.task.data.k.n & 1);
                                                com.yunke.helper.w0.i();
                                                com.yunke.helper.task.data.s.d(v4_0);
                                                com.yunke.helper.accessibility.n.N0(v15_1);
                                                com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.profile.ui.ContactInfoUI");
                                                return;
                                            }
                                        } else {
                                            com.yunke.util.j.c("wxz", "跳过当前");
                                        }
                                    }
                                }
                            } else {
                                if (!android.text.TextUtils.equals(v4_0, com.yunke.helper.task.data.h0.k())) {
                                } else {
                                    com.yunke.helper.accessibility.n.N0(v16_1);
                                    return;
                                }
                            }
                        }
                        v7_0++;
                        v2_0 = v16_3;
                    }
                    v16_0 = v2_0;
                }
                v5_0++;
                v2_0 = v16_0;
            }
            if (p21 >= 3) {
                com.yunke.helper.w0.j();
                com.yunke.util.j.c("wxz", "ContactLabelEditUI 页面向上滑不动了，准备滑到顶部并返回。listView： ");
                b3.f.q(b3.f.i(), 0);
                return;
            } else {
                if (v4_0.equals(p20)) {
                    v1_0 = (p21 + 1);
                }
                com.yunke.helper.accessibility.n.z0(p19);
                com.yunke.helper.w0.h(1300);
                this.b(b3.f.i(), v4_0, v1_0);
                return;
            }
        } else {
            return;
        }
    }

    private void c(java.util.List p9, com.yunke.util.h p10)
    {
        com.yunke.helper.w0.j();
        long v0_0 = b3.f.i();
        if (v0_0 != 0) {
            p10.b = "";
            int v2 = 0;
            if (!com.yunke.helper.util.g.b(com.yunke.helper.a0.n().p().a())) {
                while (v2 < v0_0.getChildCount()) {
                    boolean v1_3 = v0_0.getChild(v2);
                    android.view.accessibility.AccessibilityNodeInfo v3_0 = b3.f.e(v1_3);
                    boolean v1_5 = com.yunke.helper.accessibility.n.g0(b3.f.f(v1_3));
                    p10.b = v1_5;
                    if ((!android.text.TextUtils.isEmpty(v1_5)) && ((v3_0 != null) && (p9.contains(v1_5)))) {
                        com.yunke.helper.w0.i();
                        com.yunke.helper.accessibility.n.V0(v3_0);
                        if (com.yunke.helper.task.TaskId.assertTaskId(153)) {
                            com.yunke.helper.task.data.n.e();
                        }
                        this.c(p9, p10);
                    }
                    v2++;
                }
            } else {
                boolean v1_10 = 0;
                while (v1_10 < v0_0.getChildCount()) {
                    android.view.accessibility.AccessibilityNodeInfo v3_2 = v0_0.getChild(v1_10);
                    int v4_1 = 0;
                    while ((v3_2 != null) && (v4_1 < v3_2.getChildCount())) {
                        boolean v5_1 = v3_2.getChild(v4_1);
                        android.view.accessibility.AccessibilityNodeInfo v6 = b3.f.e(v5_1);
                        boolean v5_3 = com.yunke.helper.accessibility.n.g0(b3.f.f(v5_1));
                        p10.b = v5_3;
                        if ((!android.text.TextUtils.isEmpty(v5_3)) && ((v6 != null) && (p9.contains(v5_3)))) {
                            com.yunke.helper.w0.j();
                            com.yunke.helper.accessibility.n.V0(v6);
                            com.yunke.helper.w0.i();
                            this.c(p9, p10);
                        }
                        v4_1++;
                    }
                    v1_10++;
                }
            }
            if ((com.yunke.helper.task.TaskId.get().mCurrentId > 0) && (p10.c())) {
                com.yunke.helper.accessibility.n.z0(v0_0);
                com.yunke.helper.w0.h(1300);
                this.c(p9, p10);
            }
        }
        return;
    }

    private void d()
    {
        com.yunke.util.j.d("--loading----");
        com.yunke.helper.w0.h(1000);
        if ((com.yunke.helper.accessibility.n.O("android.widget.ProgressBar") == null) && (com.yunke.helper.accessibility.n.T("标签保存中...") == null)) {
            return;
        } else {
            com.yunke.helper.w0.h(1500);
            this.d();
            return;
        }
    }

    public static boolean e(String p1)
    {
        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT);
        com.yunke.helper.w0.i();
        com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT), p1);
        com.yunke.helper.w0.i();
        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
        com.yunke.helper.w0.i();
        if (com.yunke.helper.accessibility.n.T("标签最多支持36个字,已经超过") == null) {
            return 1;
        } else {
            com.yunke.helper.task.TaskId.stop("标签最多支持36个字,已经超过");
            return 0;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p7)
    {
        if (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.contact.SelectContactUI")) {
            b3.f.t();
            if (!com.yunke.helper.task.TaskId.assertTaskId(99)) {
                if (!com.yunke.helper.task.TaskId.assertTaskId(139)) {
                    if (!com.yunke.helper.task.TaskId.assertTaskId(140)) {
                        if (!com.yunke.helper.task.TaskId.assertTaskId(151)) {
                            if (!com.yunke.helper.task.TaskId.assertTaskId(153)) {
                                if (!com.yunke.helper.task.TaskId.assertTaskId(154)) {
                                    if (!com.yunke.helper.task.TaskId.assertTaskId(152)) {
                                        if (!com.yunke.helper.task.TaskId.assertTaskId(131)) {
                                            if (!com.yunke.helper.task.TaskId.assertTaskId(130)) {
                                                if (!com.yunke.helper.task.TaskId.assertTaskId(164)) {
                                                    if (!com.yunke.helper.task.TaskId.assertTaskId(166)) {
                                                        com.yunke.helper.w0.i();
                                                        String v7_78 = b3.f.i();
                                                        if (!com.yunke.helper.task.TaskId.assertTaskId(51)) {
                                                            if ((com.yunke.helper.task.TaskId.assertTaskId(67)) && ((com.yunke.helper.task.data.h0.F() <= 55) && (!com.yunke.helper.util.g.M(com.yunke.helper.a0.n().p().a())))) {
                                                                com.yunke.helper.a0.n().p().n("正在切换好友");
                                                            }
                                                            if ((com.yunke.helper.task.TaskId.assertTaskId(6)) && (!com.yunke.helper.task.data.h0.W())) {
                                                                com.yunke.util.j.d("发图文到好友，标签人数过多时，列表会变化，首次进入等待3秒，刷新一下");
                                                                com.yunke.helper.a0.n().p().c0("等待列表加载中，请稍后");
                                                                com.yunke.helper.w0.h(3000);
                                                                v7_78.refresh();
                                                                com.yunke.helper.task.data.h0.B0(1);
                                                                com.yunke.helper.a0.n().p().c0("");
                                                            }
                                                            this.b(v7_78, "", 0);
                                                            return;
                                                        } else {
                                                            b3.f.n(v7_78, "", 0);
                                                            if (com.yunke.helper.action.SayHelloMem.n() != null) {
                                                                com.yunke.helper.action.SayHelloMem.c();
                                                                com.yunke.helper.action.SayHelloMem.C();
                                                                com.yunke.helper.task.data.n.e();
                                                            }
                                                            com.yunke.helper.accessibility.n.L0();
                                                            return;
                                                        }
                                                    } else {
                                                        if (com.yunke.helper.task.data.n0.y()) {
                                                            com.yunke.helper.task.data.n0.f();
                                                        }
                                                        com.yunke.helper.task.data.n0.e(new com.yunke.util.h());
                                                        return;
                                                    }
                                                } else {
                                                    com.yunke.helper.task.data.n0.e(new com.yunke.util.h());
                                                    return;
                                                }
                                            } else {
                                                if ((com.yunke.helper.task.data.g.u()) || (!com.yunke.helper.task.data.g.v())) {
                                                    if (!com.yunke.helper.task.data.g.w()) {
                                                        if (!com.yunke.helper.task.data.g.p()) {
                                                            b3.f.o("添加成员", 0);
                                                            return;
                                                        }
                                                    } else {
                                                        String v7_14 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT);
                                                        com.yunke.helper.accessibility.n.N0(v7_14);
                                                        com.yunke.helper.w0.g();
                                                        com.yunke.helper.accessibility.n.C1(v7_14, com.yunke.helper.task.data.g.j());
                                                    }
                                                    com.yunke.helper.w0.i();
                                                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                                                    return;
                                                } else {
                                                    b3.f.o("删除成员", 0);
                                                    com.yunke.helper.w0.j();
                                                    com.yunke.helper.w0.j();
                                                    b3.f.q(b3.f.i(), 0);
                                                    com.yunke.helper.w0.j();
                                                    this.c(com.yunke.helper.task.data.g.h(), new com.yunke.util.h());
                                                    com.yunke.helper.w0.i();
                                                    com.yunke.helper.task.data.g.F(1);
                                                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                                                    com.yunke.helper.w0.g();
                                                    return;
                                                }
                                            }
                                        } else {
                                            if (!com.yunke.helper.task.data.g.w()) {
                                                if (!com.yunke.helper.task.data.g.p()) {
                                                    b3.f.o("添加成员", 0);
                                                    return;
                                                }
                                            } else {
                                                String v7_24 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT);
                                                com.yunke.helper.accessibility.n.N0(v7_24);
                                                com.yunke.helper.w0.g();
                                                com.yunke.helper.accessibility.n.C1(v7_24, com.yunke.helper.task.data.g.j());
                                            }
                                            com.yunke.helper.w0.i();
                                            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                                            com.yunke.helper.task.TaskId.stop();
                                            return;
                                        }
                                    } else {
                                        b3.f.d();
                                        b3.f.c(Boolean.FALSE, "", 0);
                                        com.yunke.helper.task.data.h.T(1);
                                        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                                        com.yunke.helper.w0.i();
                                        this.d();
                                        return;
                                    }
                                } else {
                                    if (!com.yunke.helper.task.data.h.D()) {
                                        if (!com.yunke.helper.task.data.h.B()) {
                                            String v7_33 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ANDROID_LIST_VIEW);
                                            if (v7_33 == null) {
                                                v7_33 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_DELETE_CHAT_MEMBER);
                                            }
                                            b3.f.n(v7_33, "", 0);
                                            com.yunke.helper.task.data.h.b();
                                            com.yunke.helper.accessibility.n.L0();
                                            return;
                                        } else {
                                            b3.f.o("添加成员", 0);
                                            return;
                                        }
                                    } else {
                                        if (com.yunke.helper.action.ActionObtainLableNames.e(com.yunke.helper.task.data.h.r())) {
                                            com.yunke.helper.task.TaskId.stop();
                                        }
                                    }
                                }
                            } else {
                                if (!com.yunke.helper.task.data.h.C()) {
                                    String v7_39 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ANDROID_LIST_VIEW);
                                    if (v7_39 == null) {
                                        v7_39 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_DELETE_CHAT_MEMBER);
                                    }
                                    b3.f.n(v7_39, "", 0);
                                    com.yunke.helper.accessibility.n.L0();
                                    return;
                                } else {
                                    b3.f.d();
                                    b3.f.c(Boolean.FALSE, "", 0);
                                    com.yunke.helper.task.data.h.T(1);
                                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                                    com.yunke.helper.w0.i();
                                    this.d();
                                    return;
                                }
                            }
                        } else {
                            if (com.yunke.helper.task.data.h.D()) {
                                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                                com.yunke.helper.w0.i();
                                this.d();
                                com.yunke.helper.task.TaskId.stop();
                                return;
                            } else {
                                com.yunke.helper.task.data.h.E();
                                if (com.yunke.helper.task.data.h.E()) {
                                    String v7_49 = com.yunke.helper.accessibility.n.I("android.widget.EditText");
                                    if (v7_49 != null) {
                                        com.yunke.helper.a0$i v0_8 = com.yunke.helper.accessibility.n.g0(v7_49);
                                        if ((android.text.TextUtils.isEmpty(v0_8)) || (!v0_8.equals(com.yunke.helper.task.data.h.r()))) {
                                            com.yunke.helper.accessibility.n.C1(v7_49, com.yunke.helper.task.data.h.r());
                                            com.yunke.helper.w0.i();
                                        }
                                    }
                                    com.yunke.helper.task.data.h.V(0);
                                    com.yunke.helper.task.data.h.W(1);
                                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                                    com.yunke.helper.w0.i();
                                    this.d();
                                    return;
                                } else {
                                    com.yunke.helper.a0.n().p().o("fl_window_task_cancel");
                                    com.yunke.helper.a0.n().p().p0(1);
                                    com.yunke.helper.w0.h(2000);
                                    com.yunke.helper.task.data.h.T(0);
                                    com.yunke.helper.task.data.h.V(1);
                                    b3.f.o("添加成员", 0);
                                    com.yunke.helper.a0.n().p().p0(0);
                                    return;
                                }
                            }
                        }
                    } else {
                        if (com.yunke.helper.task.data.h.C()) {
                            com.yunke.helper.task.data.h.Q();
                            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                            com.yunke.helper.w0.i();
                            this.d();
                            return;
                        } else {
                            b3.f.o("添加成员", 0);
                            return;
                        }
                    }
                } else {
                    String v7_62 = new StringBuilder();
                    v7_62.append(com.yunke.helper.task.data.h.r());
                    v7_62.append(com.yunke.helper.task.data.h.u());
                    v7_62.append(com.yunke.helper.task.data.h.g());
                    b3.f.s(v7_62.toString());
                    return;
                }
            } else {
                String v7_66 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT);
                if (v7_66 != null) {
                    com.yunke.helper.accessibility.n.C1(v7_66, com.yunke.helper.action.CreateGroupMem.c());
                    com.yunke.helper.w0.i();
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                    com.yunke.helper.task.TaskId.stop();
                    return;
                }
            }
            return;
        } else {
            com.yunke.util.j.d("----错了界面---UI_LABLE_CHOOSE_FRIEND");
            com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.ui.contact.SelectContactUI");
            return;
        }
    }
}
