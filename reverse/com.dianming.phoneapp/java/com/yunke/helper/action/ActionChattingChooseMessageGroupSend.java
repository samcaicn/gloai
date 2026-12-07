package com.yunke.helper.action;
public class ActionChattingChooseMessageGroupSend implements com.yunke.helper.action.Action {

    public ActionChattingChooseMessageGroupSend()
    {
        return;
    }

    private void b(int p10)
    {
        com.yunke.helper.w0.i();
        int v0_2 = this.i();
        if (v0_2 != 0) {
            int v1_0 = (v0_2.getChildCount() - 1);
            int v2 = p10;
            while (v1_0 >= 0) {
                this.l();
                String v4_7 = v0_2.getChild(v1_0);
                if (v4_7 != null) {
                    com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "child != null");
                    float v5_3 = com.yunke.helper.accessibility.n.G(v4_7, "android.widget.CheckBox");
                    long v6_1 = com.yunke.helper.accessibility.n.N(v4_7, com.yunke.helper.util.WechatUI.ID_MESSAGE_LIST_ITEM_AVATER);
                    android.view.accessibility.AccessibilityNodeInfo v7_1 = com.yunke.helper.accessibility.n.N(v4_7, com.yunke.helper.util.WechatUI.ID_CHATTING_VIEW);
                    com.yunke.helper.accessibility.n.N(v4_7, com.yunke.helper.util.WechatUI.ID_MINI_TEXT);
                    com.yunke.helper.accessibility.n.N(v4_7, com.yunke.helper.util.WechatUI.ID_CHATTING_TIME);
                    if ((v5_3 != 0) && ((!v5_3.isChecked()) && ((v6_1 != 0) && ((v7_1 != null) && (v5_3.isVisibleToUser()))))) {
                        com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "-------11111");
                        String v4_12 = new android.graphics.Rect();
                        v5_3.getBoundsInScreen(v4_12);
                        com.yunke.helper.accessibility.n.T0(((float) (com.yunke.common.utils.h.c(com.yunke.helper.a0.n().p().a()) / 2)), v4_12.exactCenterY(), 500);
                        com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "-------55555");
                        this.j();
                        v2--;
                    }
                    com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "-------66666");
                    if (v2 != 0) {
                        String v4_3 = new StringBuilder();
                        v4_3.append("-------currentCount---");
                        v4_3.append(v2);
                        com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", v4_3.toString());
                    } else {
                        com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "选完了");
                        this.f();
                        return;
                    }
                }
                v1_0--;
            }
            if (!com.yunke.helper.accessibility.n.F1(v0_2)) {
                if (p10 > null) {
                    com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "实际上没有那么多");
                    com.yunke.helper.task.TaskId.stop("发送条数超过现有消息，请调整后执行");
                }
            } else {
                com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "可以翻页");
                int v0_4 = new StringBuilder();
                v0_4.append("currremtCcccc   ");
                v0_4.append(v2);
                com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", v0_4.toString());
                int v0_7 = new StringBuilder();
                v0_7.append("22222222ccccccc   ");
                v0_7.append(p10);
                com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", v0_7.toString());
                if (v2 != p10) {
                    com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "不一样了 说明有改动，不是最上一页");
                    com.yunke.helper.task.data.j.C();
                } else {
                    com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "可能是最上一页了，但是滑动事件一直是true，五次一样就直接结束");
                    com.yunke.helper.task.data.j.D();
                    if (com.yunke.helper.task.data.j.h() >= 5) {
                        com.yunke.helper.task.TaskId.stop("发送条数超过现有消息，请调整后执行");
                        return;
                    }
                }
                this.j();
                this.b(v2);
                return;
            }
        }
        return;
    }

    private void c()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_3 = com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CLICK_ADD_FRIEND), "转发");
        if (v0_3 == null) {
            com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "byText===null");
            com.yunke.helper.w0.h(1000);
            v0_3 = com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CLICK_ADD_FRIEND), "转发");
        }
        com.yunke.helper.accessibility.n.N0(v0_3);
        return;
    }

    private boolean d()
    {
        com.yunke.helper.w0.h(1500);
        com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "clickMoreChoose");
        String v0_8 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MINI_POP_WINDOW);
        if ((v0_8 == null) || (v0_8.getChildCount() <= 0)) {
            com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "没有找到弹窗id");
            String v0_2 = com.yunke.helper.accessibility.n.J("android.widget.TextView", "多选");
            android.view.accessibility.AccessibilityNodeInfo v2_1 = com.yunke.helper.accessibility.n.J("android.widget.TextView", "转发");
            android.view.accessibility.AccessibilityNodeInfo vtmp5 = com.yunke.helper.accessibility.n.J("android.widget.TextView", "引用");
            if ((v0_2 != null) && ((v2_1 != null) && (vtmp5 != null))) {
                com.yunke.helper.accessibility.n.N0(v0_2);
                com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "nodeInfosByClassName.getText(): 找到了多选");
                return 1;
            }
        } else {
            com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "找到了弹窗");
            String v0_5 = v0_8.getChild((v0_8.getChildCount() - 1));
            String v4_3 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.G(v0_5, "android.widget.TextView"));
            if (!android.text.TextUtils.isEmpty(v4_3)) {
                String v5_7 = new StringBuilder();
                v5_7.append("nodeInfosByClassName.getText(): ");
                v5_7.append(v4_3);
                com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", v5_7.toString());
                if ("多选".equals(v4_3)) {
                    com.yunke.helper.accessibility.n.N0(v0_5);
                    return 1;
                }
            }
        }
        return 0;
    }

    private void e()
    {
        com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "----clickSearch---111");
        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_FILE_TOP_SEARCH);
        com.yunke.helper.w0.h(2000);
        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_BACK_PUSH);
        com.yunke.helper.w0.h(1500);
        return;
    }

    private void f()
    {
        com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "clickShare");
        com.yunke.helper.w0.h(1000);
        long v0_11 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_SHARE_BUTTON);
        if (v0_11 != 0) {
            com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "clickShare---1111");
            com.yunke.helper.w0.i();
            com.yunke.helper.accessibility.n.V0(v0_11.getChild(0));
            com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "clickShare---2222");
            com.yunke.helper.w0.h(1500);
            com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.T("逐条转发"));
        }
        com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "clickShare---3333");
        com.yunke.helper.a0.n().p().p0(0);
        com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "开启开启开启");
        com.yunke.helper.w0.h(300);
        this.h();
        return;
    }

    private boolean g()
    {
        this.l();
        com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "findChooseChecked  findChooseChecked");
        int v0_6 = this.i();
        if (v0_6 != 0) {
            float v3_0 = 0;
            while (v3_0 < v0_6.getChildCount()) {
                long v4_1 = v0_6.getChild(v3_0);
                if (v4_1 != 0) {
                    boolean v5_1 = com.yunke.helper.accessibility.n.G(v4_1, "android.widget.CheckBox");
                    long v4_2 = com.yunke.helper.accessibility.n.N(v4_1, com.yunke.helper.util.WechatUI.ID_CHATTING_VIEW);
                    if ((v5_1) && ((v5_1.isChecked()) && (v4_2 != 0))) {
                        com.yunke.helper.w0.i();
                        int v0_2 = new android.graphics.Rect();
                        v4_2.getBoundsInScreen(v0_2);
                        com.yunke.helper.accessibility.n.T0(((float) (com.yunke.common.utils.h.c(com.yunke.helper.a0.n().p().a()) / 2)), (((float) v0_2.top) + (((float) v0_2.height()) / 1073741824)), 500);
                        com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "AccessibilityHelper.performClick(nodeInfosById);");
                        return 1;
                    }
                }
                v3_0++;
            }
        }
        return 0;
    }

    private void h()
    {
        com.yunke.helper.w0.i();
        String v0_3 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NOT_ADDED_POP));
        if (!android.text.TextUtils.isEmpty(v0_3)) {
            com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", v0_3);
            com.yunke.helper.task.TaskId.stop("你选择的消息中，语音、动画表情、名片、游戏、支付消息、卡券、特殊消息不能转发给朋友");
        }
        return;
    }

    private android.view.accessibility.AccessibilityNodeInfo i()
    {
        com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "getListView--000");
        android.view.accessibility.AccessibilityNodeInfo v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHAT_LIST);
        if (v0_2 == null) {
            com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "getListView--111");
            com.yunke.helper.w0.j();
            v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHAT_LIST);
        }
        return v0_2;
    }

    private void j()
    {
        long v0_4 = ((int) ((Math.random() * 4657715973212602368) + 4647503709213818880));
        String v1_2 = new StringBuilder();
        v1_2.append("随机数");
        v1_2.append(v0_4);
        com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", v1_2.toString());
        com.yunke.helper.w0.h(((long) v0_4));
        return;
    }

    private void k(android.view.accessibility.AccessibilityNodeInfo p6)
    {
        com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "-----longCLickView----");
        if (p6 != null) {
            String v0_1 = (p6.getChildCount() - 1);
            while (v0_1 >= null) {
                String v3_4 = com.yunke.rpa.api.By.a;
                boolean v4_1 = v3_4.y(p6.getChild(v0_1));
                if (v4_1) {
                    String v3_2 = v4_1.I(v3_4.f0(1).w0(1));
                    if (!v3_2.isEmpty()) {
                        java.util.Iterator v6_2 = new StringBuilder();
                        v6_2.append("-----longCLickView---hhhhh---");
                        v6_2.append(v0_1);
                        v6_2.append("----uiObjects---");
                        v6_2.append(v3_2.size());
                        com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", v6_2.toString());
                        java.util.Iterator v6_4 = v3_2.iterator();
                        while (v6_4.hasNext()) {
                            String v0_6 = ((com.yunke.rpa.uni.UiObject) v6_4.next());
                            if ((v0_6 == null) || ((v0_6.F() == null) || (!android.text.TextUtils.equals(v0_6.F(), "头像")))) {
                                com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "长按--长按--");
                                com.yunke.helper.accessibility.n.b1(v0_6, 3000);
                            } else {
                                com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "当前头像");
                            }
                        }
                    }
                }
                v0_1--;
            }
        }
        return;
    }

    private void l()
    {
        if (com.yunke.helper.task.TaskId.get().notifyType) {
            com.yunke.helper.task.TaskId v0_7 = new StringBuilder();
            v0_7.append("TaskId.get().notifyTime:  ");
            v0_7.append(com.yunke.helper.task.TaskId.get().notifyTime);
            com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", v0_7.toString());
            com.yunke.helper.w0.h(3000);
            com.yunke.helper.task.TaskId.get().notifyTime = Long.valueOf(System.currentTimeMillis());
            com.yunke.helper.task.TaskId.get().notifyType = 0;
        }
        return;
    }

    private void m(com.yunke.util.h p4)
    {
        long v0_1 = new StringBuilder();
        v0_1.append("scrollBottom  scrollBottom--");
        v0_1.append(p4.c);
        com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", v0_1.toString());
        long v0_2 = this.i();
        if (v0_2 != 0) {
            p4.b = "";
            v0_2.refresh();
            p4.b = com.yunke.util.h.b(v0_2);
            if ((p4.c()) && (p4.c < 15)) {
                com.yunke.helper.accessibility.n.z0(v0_2);
                com.yunke.helper.w0.h(1300);
                this.m(p4);
            }
        }
        return;
    }

    private void n(android.view.accessibility.AccessibilityNodeInfo p8)
    {
        this.l();
        if (p8 != null) {
            int v0_4 = new StringBuilder();
            v0_4.append("nodeListView.getChildCount(): ");
            v0_4.append(p8.getChildCount());
            com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", v0_4.toString());
            int v0_2 = (p8.getChildCount() - 1);
            while (v0_2 >= 0) {
                String v3_1 = new StringBuilder();
                v3_1.append("----index---");
                v3_1.append(v0_2);
                com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", v3_1.toString());
                String v3_3 = p8.getChild(v0_2);
                com.yunke.rpa.uni.UiObject v4_1 = com.yunke.helper.util.h.o(v3_3);
                String v3_4 = com.yunke.helper.accessibility.n.N(v3_3, com.yunke.helper.util.WechatUI.ID_CHAT_PHOTO);
                if (v4_1 == null) {
                    if (v3_4 == null) {
                        com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "333333");
                        if (v0_2 != 0) {
                            v0_2--;
                        } else {
                            com.yunke.helper.task.TaskId.stop("当前聊天内容不支持转发， 请不要纯文字内容");
                            return;
                        }
                    } else {
                        com.yunke.helper.accessibility.n.a1(v3_4, 1500);
                        com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "2222222");
                        return;
                    }
                } else {
                    com.yunke.helper.accessibility.n.b1(v4_1, 1500);
                    com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "1111111");
                    return;
                }
            }
            if (!com.yunke.helper.accessibility.n.F1(p8)) {
                com.yunke.helper.task.TaskId.stop("当前聊天内容不支持转发， 请不要纯文字内容");
            } else {
                com.yunke.helper.w0.i();
                this.n(this.i());
                return;
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p6)
    {
        if ((com.yunke.helper.task.TaskId.get().mCurrentId > 0) && (com.yunke.helper.task.data.j.q() > 0)) {
            com.yunke.helper.a0.n().p().Q(String.valueOf(com.yunke.helper.task.data.j.q()));
            com.yunke.helper.w0.h((((long) com.yunke.helper.task.data.j.q()) * 1000));
            if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                com.yunke.helper.a0.n().p().Q(0);
            }
        }
        if (!com.yunke.helper.task.TaskId.assertTaskId(148)) {
            if ((com.yunke.helper.task.data.j.l() != 1) || (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.j.g(1)))) {
                if ((com.yunke.helper.task.TaskId.get().mCurrentId > 0) && (com.yunke.helper.task.data.j.j() > 0)) {
                    String v6_43 = com.yunke.helper.a0.n().p();
                    long v3_3 = new StringBuilder();
                    v3_3.append("（正在执行，请勿操作，已发送 ");
                    v3_3.append(com.yunke.helper.task.data.j.j());
                    v3_3.append(" 人）");
                    v6_43.c0(v3_3.toString());
                }
                com.yunke.helper.a0.n().p().p0(1);
                com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "LibInstance.getInstance().getTaskListener().updateStartBtnX(true);");
                com.yunke.helper.task.data.j.C();
                com.yunke.helper.w0.h(1500);
                this.l();
                String v6_48 = this.i();
                if (v6_48 != null) {
                    if (com.yunke.helper.accessibility.n.G(v6_48.getChild(0), "android.widget.CheckBox") != null) {
                        com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "进来发现存在啊啊啊啊啊啊啊啊啊啊");
                        com.yunke.helper.w0.i();
                        com.yunke.helper.accessibility.n.L0();
                        com.yunke.helper.w0.i();
                    }
                    this.m(new com.yunke.util.h());
                    com.yunke.helper.w0.i();
                    this.n(this.i());
                    com.yunke.helper.w0.j();
                    if (!this.d()) {
                        com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "没有长按成功，重新获取长按一下");
                        this.k(this.i());
                        com.yunke.helper.w0.h(2000);
                        if (!this.d()) {
                            com.yunke.helper.task.TaskId.stop("长按失败");
                            return;
                        }
                    }
                    com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "长按成功，去选中");
                    com.yunke.helper.w0.h(1000);
                    if (!this.g()) {
                        String v6_13 = (com.yunke.common.utils.h.c(com.yunke.helper.a0.n().p().a()) / 2);
                        long v0_4 = (com.yunke.common.utils.h.b(com.yunke.helper.a0.n().p().a()) / 2);
                        com.yunke.helper.accessibility.n.j1(v6_13, v0_4, v6_13, ((long) (v0_4 + 300)));
                        com.yunke.helper.w0.h(1300);
                        if (!this.g()) {
                            com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "MDFFFFFF");
                        } else {
                            com.yunke.helper.w0.i();
                            this.m(new com.yunke.util.h());
                            this.e();
                            com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "----22222");
                            this.b(com.yunke.helper.task.data.j.i());
                            return;
                        }
                    } else {
                        com.yunke.helper.w0.i();
                        this.m(new com.yunke.util.h());
                        this.e();
                        com.yunke.util.j.c("ActionChattingChooseMessageGroupSend", "----11111");
                        this.b(com.yunke.helper.task.data.j.i());
                        return;
                    }
                }
                return;
            } else {
                com.yunke.helper.task.data.j.E(1);
                com.yunke.helper.task.TaskId.stop();
                return;
            }
        } else {
            this.m(new com.yunke.util.h());
            this.n(this.i());
            com.yunke.helper.w0.g();
            this.c();
            return;
        }
    }
}
