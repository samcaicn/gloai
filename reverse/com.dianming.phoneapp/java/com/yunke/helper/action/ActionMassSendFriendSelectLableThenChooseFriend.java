package com.yunke.helper.action;
public class ActionMassSendFriendSelectLableThenChooseFriend implements com.yunke.helper.action.Action {

    public ActionMassSendFriendSelectLableThenChooseFriend()
    {
        return;
    }

    private void b(int p8, com.yunke.util.h p9)
    {
        long v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND);
        if (v0_1 != 0) {
            p9.b = "";
            int v2_3 = 0;
            while (v2_3 < v0_1.getChildCount()) {
                int v3_0 = v0_1.getChild(v2_3);
                long v5_1 = com.yunke.helper.accessibility.n.N(v3_0, com.yunke.helper.util.WechatUI.ID_FRIEND_CHOOSE_BOX);
                int v3_2 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(v3_0, com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD));
                p9.b = v3_2;
                if ((v5_1 != 0) && ((!v5_1.isChecked()) && ((!android.text.TextUtils.isEmpty(v3_2)) && (!com.yunke.helper.task.data.h.z(v3_2))))) {
                    com.yunke.helper.task.data.h.a(v3_2);
                    com.yunke.helper.accessibility.n.N0(v5_1);
                    p8++;
                    com.yunke.helper.w0.h(200);
                }
                if (p8 < com.yunke.helper.task.data.h.s()) {
                    v2_3++;
                } else {
                    com.yunke.util.j.d("到达上限了-----");
                    int v8_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                    if ((v8_6 == 0) || (!v8_6.isEnabled())) {
                        com.yunke.util.j.d("到达上限了-----失败---");
                        return;
                    } else {
                        com.yunke.helper.task.data.h.T(1);
                        com.yunke.helper.accessibility.n.N0(v8_6);
                        return;
                    }
                }
            }
            if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p9.c())) {
                com.yunke.util.j.d("已经选择完一个，直接记录+1---");
                com.yunke.helper.task.data.h.k(0);
                com.yunke.helper.task.data.n.e();
                int v8_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                if ((v8_3 == 0) || (!v8_3.isEnabled())) {
                    com.yunke.helper.accessibility.n.L0();
                } else {
                    com.yunke.helper.task.data.h.T(1);
                    com.yunke.helper.accessibility.n.N0(v8_3);
                    return;
                }
            } else {
                com.yunke.helper.accessibility.n.z0(v0_1);
                com.yunke.util.j.d("正常滑动执行下轮操作---");
                com.yunke.helper.w0.h(1300);
                this.b(p8, p9);
                return;
            }
        }
        return;
    }

    private void c(android.view.accessibility.AccessibilityNodeInfo p8, com.yunke.util.h p9)
    {
        if (p8 != null) {
            p9.b = "";
            long v0_5 = 0;
            while (v0_5 < p8.getChildCount()) {
                int v1_0 = p8.getChild(v0_5);
                long v3_1 = com.yunke.helper.accessibility.n.N(v1_0, com.yunke.helper.util.WechatUI.ID_FRIEND_CHOOSE_BOX);
                int v1_2 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(v1_0, com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD));
                p9.b = v1_2;
                if ((v3_1 != 0) && ((!v3_1.isChecked()) && ((!android.text.TextUtils.isEmpty(v1_2)) && (!com.yunke.helper.task.data.k.v(v1_2))))) {
                    com.yunke.helper.task.data.k.c(v1_2);
                    if (com.yunke.helper.task.data.k.W() > 0) {
                        com.yunke.helper.task.data.k.h();
                    } else {
                        com.yunke.helper.accessibility.n.N0(v3_1);
                        com.yunke.helper.w0.g();
                        com.yunke.helper.task.data.n.e();
                        com.yunke.helper.task.data.k.g();
                        try {
                            if ((android.text.TextUtils.isEmpty(com.yunke.helper.task.data.k.B())) || (((long) com.yunke.helper.task.data.k.X()) < Long.valueOf(com.yunke.helper.task.data.k.B()).longValue())) {
                                if (com.yunke.helper.task.data.k.o() >= 39) {
                                    return;
                                }
                            } else {
                                com.yunke.helper.task.data.o.M();
                                return;
                            }
                        } catch (Exception) {
                        }
                    }
                }
                v0_5++;
            }
            if ((com.yunke.helper.task.data.k.o() < 39) && ((com.yunke.helper.task.TaskId.get().mCurrentId > 0) && (p9.c()))) {
                com.yunke.helper.accessibility.n.z0(p8);
                com.yunke.helper.w0.h(1300);
                this.c(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND), p9);
            }
        }
        return;
    }

    private void d(int p10, int p11, String p12, com.yunke.util.h p13)
    {
        long v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND);
        if (v0_1 != 0) {
            p13.b = "";
            int v2 = 0;
            while (v2 < v0_1.getChildCount()) {
                int v3_13 = v0_1.getChild(v2);
                if (v3_13 != 0) {
                    com.yunke.helper.w0.h(50);
                    boolean v5_7 = com.yunke.helper.accessibility.n.N(v3_13, com.yunke.helper.util.WechatUI.ID_FRIEND_CHOOSE_BOX);
                    long v6_3 = com.yunke.helper.accessibility.n.N(v3_13, com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD);
                    String v7 = com.yunke.helper.accessibility.n.g0(v6_3);
                    p13.b = v7;
                    if ((!android.text.TextUtils.isEmpty(v7)) && ((v5_7) && ((!v5_7.isChecked()) || (!v5_7.isEnabled())))) {
                        if ((v2 != 0) || (android.text.TextUtils.isEmpty(p12))) {
                            if (!com.yunke.helper.task.data.h.z(v7)) {
                                if ((com.yunke.helper.task.data.h.y() != 1) || (p10 <= null)) {
                                    com.yunke.helper.task.data.h.a(v7);
                                    boolean v5_13 = new StringBuilder();
                                    v5_13.append("--点击的人：");
                                    v5_13.append(v7);
                                    com.yunke.util.j.d(v5_13.toString());
                                    if (!v3_13.isClickable()) {
                                        com.yunke.helper.accessibility.n.N0(v6_3);
                                    } else {
                                        com.yunke.helper.accessibility.n.N0(v3_13);
                                    }
                                    com.yunke.helper.w0.i();
                                    if (v2 != (v0_1.getChildCount() - 1)) {
                                        p11--;
                                    } else {
                                        p12 = v7;
                                    }
                                } else {
                                    com.yunke.util.j.d("--还没到达指定位置---");
                                    com.yunke.helper.task.data.h.a(v7);
                                    p10--;
                                }
                            }
                        } else {
                            if (com.yunke.helper.accessibility.n.G0(v3_13)) {
                                com.yunke.util.j.d("当前第一个点击成功---");
                                com.yunke.helper.task.data.h.a(v7);
                                if (!p12.equals(v7)) {
                                    com.yunke.util.j.d("当前第一个不是上次的结尾,输了减1---");
                                }
                            } else {
                                int v3_11 = (com.yunke.common.utils.h.c(com.yunke.helper.a0.n().p().a()) / 2);
                                boolean v5_4 = (com.yunke.common.utils.h.b(com.yunke.helper.a0.n().p().a()) / 2);
                                com.yunke.helper.accessibility.n.j1(v3_11, v5_4, v3_11, ((long) (v5_4 + 300)));
                                com.yunke.util.j.d("点击失败，往下滑动一下重新执行");
                                this.d(p10, p11, "", p13);
                            }
                        }
                        if (p11 == null) {
                            com.yunke.util.j.d("选够了---");
                            com.yunke.helper.task.data.h.T(1);
                            if (com.yunke.helper.task.TaskId.assertTaskId(140)) {
                                com.yunke.helper.task.data.h.e();
                            }
                            String v10_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                            if (v10_5 == null) {
                                return;
                            } else {
                                if (!v10_5.isEnabled()) {
                                    com.yunke.util.j.d("--确定按钮无法点击，直接返回---");
                                    com.yunke.helper.accessibility.n.L0();
                                    return;
                                } else {
                                    com.yunke.util.j.d("--确定按钮可以点击---");
                                    com.yunke.helper.accessibility.n.N0(v10_5);
                                    return;
                                }
                            }
                        }
                    }
                }
                v2++;
            }
            if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p13.c())) {
                com.yunke.util.j.d("--当前到达末尾，无法滑动，---");
                if (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.contact.SelectLabelContactUI")) {
                    com.yunke.util.j.d("当前不是结束界面，异常了啊");
                    com.yunke.helper.task.TaskId.stop();
                } else {
                    String v10_12 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                    if ((v10_12 == null) || (!v10_12.isEnabled())) {
                        com.yunke.helper.task.data.h.U(1);
                        com.yunke.helper.accessibility.n.L0();
                        com.yunke.helper.w0.i();
                        com.yunke.helper.accessibility.n.L0();
                        com.yunke.helper.task.TaskId.stop();
                        return;
                    } else {
                        com.yunke.helper.task.data.h.T(1);
                        com.yunke.helper.task.data.h.U(1);
                        com.yunke.helper.accessibility.n.N0(v10_12);
                        return;
                    }
                }
            } else {
                com.yunke.helper.accessibility.n.z0(v0_1);
                com.yunke.util.j.d("--滑动正常，执行下一轮---");
                com.yunke.helper.w0.h(1300);
                this.d(p10, p11, p12, p13);
                return;
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.contact.SelectLabelContactUI")) {
            com.yunke.helper.w0.i();
            String v0_4 = 0;
            if ((!com.yunke.helper.task.TaskId.assertTaskId(139)) && ((!com.yunke.helper.task.TaskId.assertTaskId(140)) && ((!com.yunke.helper.task.TaskId.assertTaskId(167)) || (!"3".equals(com.yunke.helper.task.data.h.n()))))) {
                if ((!com.yunke.helper.task.TaskId.assertTaskId(151)) && (!com.yunke.helper.task.TaskId.assertTaskId(167))) {
                    this.c(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND), new com.yunke.util.h());
                    com.yunke.helper.action.WechatCurrentActivity v4_9 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                    if ((v4_9 == null) || (!v4_9.isEnabled())) {
                        com.yunke.helper.action.LabelSettingMem.g(0);
                        com.yunke.helper.accessibility.n.L0();
                        return;
                    } else {
                        if (com.yunke.helper.task.data.k.o() < 39) {
                            com.yunke.helper.action.LabelSettingMem.g(0);
                        }
                        com.yunke.helper.a0.n().p().k0(Float.valueOf(1050253722));
                        com.yunke.helper.w0.h(2000);
                        com.yunke.helper.accessibility.n.N0(v4_9);
                        com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.masssend.ui.MassSendSelectContactUI");
                        return;
                    }
                } else {
                    this.b(0, new com.yunke.util.h());
                    return;
                }
            } else {
                if (com.yunke.helper.task.data.h.y() == 1) {
                    v0_4 = com.yunke.helper.task.data.h.d();
                }
                this.d(v0_4, com.yunke.helper.task.data.h.q(), "", new com.yunke.util.h());
            }
        }
        return;
    }
}
