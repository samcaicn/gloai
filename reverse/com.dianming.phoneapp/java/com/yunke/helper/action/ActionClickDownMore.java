package com.yunke.helper.action;
public class ActionClickDownMore implements com.yunke.helper.action.Action {

    public ActionClickDownMore()
    {
        return;
    }

    private void b()
    {
        String v1_1;
        com.yunke.util.j.c("wxz", "--------DOWN------22222");
        boolean v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_LINEAR_LAYOUT);
        com.yunke.helper.w0.g();
        if (!com.yunke.helper.task.TaskId.assertTaskId(10)) {
            v1_1 = "我的收藏";
        } else {
            v1_1 = "文件";
        }
        if ((com.yunke.helper.task.TaskId.assertTaskId(9)) || (com.yunke.helper.task.TaskId.assertTaskId(62))) {
            v1_1 = "名片";
        }
        if (!this.e(v1_1, v0_3)) {
            if (com.yunke.helper.util.g.b(com.yunke.helper.a0.n().p().a())) {
                com.yunke.helper.accessibility.n.A0(v0_3);
                com.yunke.helper.accessibility.n.A0(v0_3);
                com.yunke.helper.w0.h(1500);
                v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_LINEAR_LAYOUT);
            }
            if (!this.e(v1_1, v0_3)) {
                com.yunke.helper.task.TaskId.stop();
            }
        }
        return;
    }

    private void c()
    {
        com.yunke.helper.w0.g();
        com.yunke.helper.accessibility.n.L0();
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.chatting.ChattingUI")) {
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_GROUP_OVER_RETURN);
            com.yunke.helper.w0.h(700);
        }
        com.yunke.helper.accessibility.n.L0();
        long v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_BACK_PUSH);
        if (v0_1 != 0) {
            com.yunke.helper.accessibility.n.N0(v0_1);
            com.yunke.helper.w0.h(700);
        }
        long v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_HOME_MAIN_BOTTOM);
        if (v0_3 == 0) {
            com.yunke.helper.accessibility.n.L0();
            com.yunke.helper.w0.h(700);
            v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_HOME_MAIN_BOTTOM);
        }
        if (v0_3 == 0) {
            com.yunke.helper.accessibility.n.L0();
            if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_HOME_MAIN_BOTTOM) != null) {
                com.yunke.helper.w0.h(500);
                com.yunke.helper.accessibility.n.L0();
            }
        } else {
            com.yunke.helper.accessibility.n.L0();
        }
        if (!com.yunke.helper.task.TaskId.assertTaskId(164)) {
            com.yunke.helper.task.TaskId.stop();
            return;
        } else {
            com.yunke.helper.task.TaskId.stopOrNext(164);
            return;
        }
    }

    private boolean d(String p6)
    {
        com.yunke.helper.w0.h(500);
        android.view.accessibility.AccessibilityNodeInfo v0_7 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SWITCH_KEYBOARD);
        int v1_2 = com.yunke.helper.accessibility.n.f0(v0_7);
        if ((v0_7 != null) && ("切换到键盘".equals(v1_2))) {
            com.yunke.helper.accessibility.n.N0(v0_7);
        }
        android.view.accessibility.AccessibilityNodeInfo v0_2 = com.yunke.helper.accessibility.n.I("android.widget.EditText");
        if (v0_2 != null) {
            com.yunke.helper.accessibility.n.N0(v0_2);
            com.yunke.helper.w0.i();
            com.yunke.helper.accessibility.n.C1(v0_2, "");
            com.yunke.helper.w0.g();
            com.yunke.helper.accessibility.n.C1(v0_2, "@");
            com.yunke.helper.w0.h(1000);
            boolean v4_0 = com.yunke.helper.accessibility.n.T("选择提醒的人");
            if (!v4_0) {
                com.yunke.helper.w0.h(1000);
                v4_0 = com.yunke.helper.accessibility.n.T("选择提醒的人");
            }
            if (v4_0) {
                android.view.accessibility.AccessibilityNodeInfo v0_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_RECIPIENT_TEXT_BOX);
                if (v0_6 != null) {
                    com.yunke.helper.accessibility.n.C1(v0_6, p6);
                    com.yunke.helper.w0.h(1500);
                    android.view.accessibility.AccessibilityNodeInfo v0_9 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CARD_SEARCH_LIST);
                    if (v0_9 != null) {
                        int v2_4 = 0;
                        while (v2_4 < v0_9.getChildCount()) {
                            android.view.accessibility.AccessibilityNodeInfo v3_2 = com.yunke.helper.accessibility.n.N(v0_9.getChild(v2_4), com.yunke.helper.util.WechatUI.ID_FROM_BOOK_FRIENG);
                            if ((v3_2 == null) || (!android.text.TextUtils.equals(p6, com.yunke.helper.accessibility.n.g0(v3_2)))) {
                                v2_4++;
                            } else {
                                com.yunke.helper.accessibility.n.N0(v3_2);
                                return 1;
                            }
                        }
                    }
                }
            }
        }
        com.yunke.helper.accessibility.n.L0();
        return 0;
    }

    private boolean e(String p7, android.view.accessibility.AccessibilityNodeInfo p8)
    {
        String v1_0 = 0;
        while ((p8 != null) && (v1_0 < p8.getChildCount())) {
            int v2_4 = p8.getChild(v1_0);
            android.view.accessibility.AccessibilityNodeInfo v3_0 = com.yunke.helper.accessibility.n.S(v2_4, p7);
            if ((p7.equals("我的收藏")) && (v3_0 == null)) {
                v3_0 = com.yunke.helper.accessibility.n.S(v2_4, "收藏");
            }
            if ((v3_0 == null) || (!v3_0.isVisibleToUser())) {
                v1_0++;
            } else {
                com.yunke.util.j.c("wxz", "--------DOWN------33333");
                if (com.yunke.helper.o0.f(com.yunke.common.utils.b0.d())) {
                    com.yunke.helper.w0.h(800);
                    com.yunke.helper.accessibility.n.V0(v3_0.getParent());
                    com.yunke.helper.w0.h(800);
                    if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.chatting.ChattingUI")) {
                        String v8_8 = new android.graphics.Rect();
                        v3_0.getBoundsInScreen(v8_8);
                        com.yunke.helper.accessibility.n.S0(((float) v8_8.centerX()), ((float) (v8_8.centerY() - v8_8.height())));
                        com.yunke.helper.w0.h(500);
                    }
                    if (p7.equals("我的收藏")) {
                        com.yunke.util.j.c("wxz", "--------DOWN------44444");
                        com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.fav.ui.FavSelectUI");
                    }
                    if (p7.equals("名片")) {
                        com.yunke.util.j.c("wxz", "--------DOWN------5555");
                        com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.ui.contact.SelectContactUI");
                    }
                }
                return 1;
            }
        }
        return 0;
    }

    private void f()
    {
        if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_FROM_FRIEND) == null) {
            com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.I("android.widget.EditText"), "");
            com.yunke.helper.w0.i();
        }
        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_FROM_FRIEND);
        com.yunke.helper.w0.g();
        String v0_2 = com.yunke.helper.accessibility.n.I("android.widget.EditText");
        if ((v0_2 != null) && (v0_2.isFocused())) {
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_FROM_FRIEND);
            com.yunke.helper.w0.i();
        }
        return;
    }

    private void g(int p3)
    {
        com.yunke.helper.w0.h(500);
        if (p3 >= 10) {
            com.yunke.helper.task.TaskId.stopOrNext(164);
            return;
        } else {
            if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_HOME_MAIN_BOTTOM) != null) {
                com.yunke.helper.accessibility.n.L0();
                com.yunke.helper.task.TaskId.stopOrNext(164);
                return;
            } else {
                com.yunke.helper.accessibility.n.L0();
                this.g((p3 + 1));
                return;
            }
        }
    }

    private String h()
    {
        if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.h0.z())) {
            return "";
        } else {
            return com.yunke.helper.task.data.s.a(com.yunke.helper.task.data.h0.z());
        }
    }

    private void i(long p5, String p7)
    {
        long v0_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SWITCH_KEYBOARD);
        if (v0_5 != 0) {
            if ("切换到按住说话".equals(com.yunke.helper.accessibility.n.f0(v0_5))) {
                com.yunke.helper.accessibility.n.N0(v0_5);
                com.yunke.helper.w0.j();
            }
            com.yunke.helper.accessibility.n.a1(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PRESS_SPEAK), (2000 + p5));
            long v0_4 = new android.content.Intent();
            v0_4.setComponent(new android.content.ComponentName(com.blankj.utilcode.util.h.n(), "com.yunke.helper.service.PlayAudioService"));
            v0_4.putExtra("path", p7);
            com.yunke.helper.a0.n().p().a().startService(v0_4);
            com.yunke.helper.w0.h((p5 + 1000));
            if (android.text.TextUtils.isEmpty(p7)) {
                com.yunke.helper.task.data.h0.d();
                com.yunke.helper.task.data.h0.y0(1);
            }
        }
        return;
    }

    private void j(String p4)
    {
        com.yunke.helper.w0.h(500);
        long v0_8 = new StringBuilder();
        v0_8.append("sendPopText----");
        v0_8.append(p4);
        com.yunke.util.j.d(v0_8.toString());
        if (com.yunke.helper.o0.f(com.yunke.common.utils.b0.d())) {
            long v0_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SWITCH_KEYBOARD);
            boolean v1_0 = com.yunke.helper.accessibility.n.f0(v0_4);
            if ((v0_4 != 0) && ("切换到键盘".equals(v1_0))) {
                com.yunke.helper.accessibility.n.N0(v0_4);
            }
            long v0_7 = com.yunke.helper.accessibility.n.I("android.widget.EditText");
            if (v0_7 != 0) {
                com.yunke.helper.accessibility.n.N0(v0_7);
                com.yunke.helper.w0.i();
                com.yunke.helper.accessibility.n.C1(v0_7, p4);
                com.yunke.helper.w0.h(1500);
            }
            com.yunke.helper.util.h.d();
        }
        return;
    }

    private void k(String p4)
    {
        if ((!android.text.TextUtils.isEmpty(p4)) && (com.yunke.helper.o0.f(com.yunke.common.utils.b0.d()))) {
            long v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SWITCH_KEYBOARD);
            if ((v0_1 != 0) && ("切换到键盘".equals(com.yunke.helper.accessibility.n.f0(v0_1)))) {
                com.yunke.helper.accessibility.n.N0(v0_1);
            }
            android.view.accessibility.AccessibilityNodeInfo v1_2 = com.yunke.helper.accessibility.n.I("android.widget.EditText");
            if (v1_2 == null) {
                com.yunke.helper.w0.h(1500);
                v1_2 = com.yunke.helper.accessibility.n.I("android.widget.EditText");
            }
            if (v1_2 != null) {
                com.yunke.helper.accessibility.n.N0(v1_2);
                com.yunke.helper.w0.i();
                com.yunke.helper.accessibility.n.C1(v1_2, p4);
                com.yunke.helper.w0.h(2000);
            }
            com.yunke.helper.util.h.d();
        }
        com.yunke.helper.task.data.o0.N(1);
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p13)
    {
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.chatting.ChattingUI")) {
            com.yunke.helper.a0.n().p().k0(Float.valueOf(1045220557));
            if (((com.yunke.helper.task.TaskId.assertTaskId(8)) || (com.yunke.helper.task.TaskId.assertTaskId(63))) && (com.yunke.helper.task.data.h0.N())) {
                com.yunke.helper.a0.n().p().o("fl_bottom_progress");
            }
            if (((!com.yunke.helper.task.TaskId.assertTaskId(66)) && (!com.yunke.helper.task.TaskId.assertTaskId(67))) || ((!com.yunke.helper.task.data.h0.V()) || (!com.yunke.helper.task.data.o0.s()))) {
                if (com.yunke.helper.task.TaskId.assertTaskId(10)) {
                    com.yunke.helper.a0.n().p().c0(0);
                }
                if ((!com.yunke.helper.task.TaskId.assertTaskId(9)) || (!com.yunke.helper.task.data.h0.Y())) {
                    if ((!com.yunke.helper.task.TaskId.assertTaskId(41)) && (!com.yunke.helper.task.TaskId.assertTaskId(42))) {
                        com.yunke.helper.task.data.h0.J();
                        com.yunke.helper.task.data.w.A();
                        if ((((!com.yunke.helper.task.TaskId.assertTaskId(8)) && ((!com.yunke.helper.task.TaskId.assertTaskId(9)) && ((!com.yunke.helper.task.TaskId.assertTaskId(10)) && (!com.yunke.helper.task.TaskId.assertTaskId(67))))) || (!com.yunke.helper.task.data.h0.J())) && (((!com.yunke.helper.task.TaskId.assertTaskId(63)) && ((!com.yunke.helper.task.TaskId.assertTaskId(62)) && (!com.yunke.helper.task.TaskId.assertTaskId(66)))) || (!com.yunke.helper.task.data.w.A()))) {
                            if (!com.yunke.helper.task.TaskId.assertTaskId(163)) {
                                if (!com.yunke.helper.task.TaskId.assertTaskId(164)) {
                                    if (((com.yunke.helper.task.TaskId.assertTaskId(10)) || (com.yunke.helper.task.TaskId.assertTaskId(8))) && (com.yunke.helper.task.data.o0.n())) {
                                        this.k(com.yunke.helper.task.data.s.a(com.yunke.helper.task.data.h0.z()));
                                        com.yunke.helper.w0.g();
                                    }
                                    if ((com.yunke.helper.task.TaskId.assertTaskId(63)) && ((com.yunke.helper.task.data.o0.n()) && (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.h0.z())))) {
                                        this.k(com.yunke.helper.task.data.h0.z());
                                        com.yunke.helper.w0.g();
                                    }
                                    com.yunke.helper.util.h.b("返回");
                                    return;
                                } else {
                                    String v13_13 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE));
                                    if (android.text.TextUtils.isEmpty(v13_13)) {
                                        com.yunke.util.j.d("---当前title为空，接着发");
                                    } else {
                                        String v0_9 = new StringBuilder();
                                        v0_9.append("---当前title--");
                                        v0_9.append(v13_13);
                                        com.yunke.util.j.d(v0_9.toString());
                                        if (!com.yunke.helper.task.data.s0.a().equals(v13_13)) {
                                            com.yunke.util.j.d("----当前不匹配返回出去，在重新进入");
                                            return;
                                        }
                                    }
                                    com.yunke.helper.a0.n().p().n("正在发送语音");
                                    this.i((((long) (com.yunke.helper.task.data.s0.b() + 2)) * 1000), com.yunke.helper.task.data.s0.c());
                                    com.yunke.helper.w0.h(500);
                                    this.g(0);
                                    return;
                                }
                            } else {
                                String v13_22 = com.yunke.helper.task.data.c0.a();
                                if (v13_22.getMsgType() != 2) {
                                    String v13_24 = com.yunke.helper.task.data.c0.b().iterator();
                                    while (v13_24.hasNext()) {
                                        String v0_18 = ((com.yunke.common.net.entity.PopMsgEntity$msgs) v13_24.next());
                                        if (!android.text.TextUtils.isEmpty(v0_18.getMsgContent())) {
                                            this.j(v0_18.getMsgContent());
                                        }
                                    }
                                } else {
                                    if (android.text.TextUtils.isEmpty(v13_22.getFriendRemark())) {
                                        this.j(v13_22.getMsgContent());
                                    } else {
                                        if (!this.d(v13_22.getFriendRemark())) {
                                            com.yunke.helper.w0.h(500);
                                            com.yunke.util.j.d("--当前没有找到@的人");
                                        } else {
                                            com.yunke.helper.w0.h(1000);
                                            String v0_26 = com.yunke.helper.accessibility.n.I("android.widget.EditText");
                                            if (v0_26 != null) {
                                                StringBuilder v1_5 = new StringBuilder();
                                                v1_5.append(com.yunke.helper.accessibility.n.g0(v0_26));
                                                v1_5.append(v13_22.getMsgContent());
                                                com.yunke.helper.accessibility.n.C1(v0_26, v1_5.toString());
                                                com.yunke.helper.w0.h(1500);
                                                com.yunke.helper.util.h.d();
                                            }
                                        }
                                    }
                                }
                                com.yunke.util.j.d("发送完成了，返回到首页去");
                                this.c();
                                return;
                            }
                        } else {
                            com.yunke.util.j.c("wxz", "--------DOWN------11111");
                            if ((!com.yunke.helper.task.TaskId.assertTaskId(66)) && (!com.yunke.helper.task.TaskId.assertTaskId(67))) {
                                if ((!com.yunke.helper.task.data.o0.n()) && ((!com.yunke.helper.task.data.o0.s()) && (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.h0.z())))) {
                                    String v0_36 = com.yunke.helper.task.data.h0.z();
                                    if ((com.yunke.helper.task.TaskId.assertTaskId(10)) || ((com.yunke.helper.task.TaskId.assertTaskId(8)) || ((com.yunke.helper.task.TaskId.assertTaskId(9)) || (com.yunke.helper.task.TaskId.assertTaskId(67))))) {
                                        v0_36 = com.yunke.helper.task.data.s.a(com.yunke.helper.task.data.h0.z());
                                    }
                                    this.k(v0_36);
                                    com.yunke.helper.w0.g();
                                }
                                this.f();
                                com.yunke.util.j.c("wxz", "--------DOWN------02020202");
                                this.b();
                                return;
                            } else {
                                if ((com.yunke.helper.task.data.h0.F() == 0) || (com.yunke.helper.task.data.h0.F() > 55)) {
                                    if ((!com.yunke.helper.task.data.o0.n()) && ((!com.yunke.helper.task.data.o0.s()) && (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.h0.z())))) {
                                        String v13_42 = com.yunke.helper.task.data.h0.z();
                                        if (com.yunke.helper.task.TaskId.assertTaskId(67)) {
                                            v13_42 = com.yunke.helper.task.data.s.a(com.yunke.helper.task.data.h0.z());
                                        }
                                        this.k(v13_42);
                                        com.yunke.helper.w0.g();
                                    }
                                    this.f();
                                    com.yunke.util.j.c("wxz", "--------DOWN------01010101");
                                    this.b();
                                    return;
                                } else {
                                    if (!com.yunke.helper.util.g.M(com.yunke.helper.a0.n().p().a())) {
                                        com.yunke.helper.a0.n().p().n("正在发送语音");
                                    }
                                    if (com.yunke.helper.task.data.o0.n()) {
                                        if (!com.yunke.helper.task.data.h0.V()) {
                                            this.i((((long) com.yunke.helper.task.data.h0.F()) * 1000), "");
                                        }
                                        this.k(this.h());
                                        return;
                                    } else {
                                        this.h();
                                        this.k(this.h());
                                        com.yunke.helper.w0.g();
                                        this.i((((long) com.yunke.helper.task.data.h0.F()) * 1000), "");
                                        return;
                                    }
                                }
                            }
                        }
                    } else {
                        if (com.yunke.helper.task.data.y0.T()) {
                            com.yunke.helper.w0.g();
                            com.yunke.helper.accessibility.n.L0();
                        }
                        return;
                    }
                } else {
                    com.yunke.helper.w0.i();
                    com.yunke.helper.task.data.h0.E0(0);
                    com.yunke.helper.task.data.h0.l();
                    com.yunke.helper.util.h.b("返回");
                    return;
                }
            } else {
                com.yunke.helper.w0.j();
                if ((com.yunke.helper.task.data.h0.F() <= 55) && (!com.yunke.helper.util.g.M(com.yunke.helper.a0.n().p().a()))) {
                    String v13_64 = com.yunke.helper.a0.n().p();
                    String v0_41 = new StringBuilder();
                    v0_41.append("发送完毕  已发送");
                    v0_41.append(com.yunke.helper.task.data.h0.x());
                    v0_41.append("条");
                    v13_64.n(v0_41.toString());
                }
                com.yunke.helper.task.data.h0.l();
                com.yunke.helper.accessibility.n.L0();
                return;
            }
        } else {
            return;
        }
    }
}
