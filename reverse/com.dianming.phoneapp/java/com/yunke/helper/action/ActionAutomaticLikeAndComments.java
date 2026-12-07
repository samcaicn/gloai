package com.yunke.helper.action;
 class ActionAutomaticLikeAndComments implements com.yunke.helper.action.Action {

    ActionAutomaticLikeAndComments()
    {
        return;
    }

    private int b()
    {
        if ((com.yunke.common.i.d() == null) || ((!android.text.TextUtils.isEmpty(com.yunke.common.i.d().getUserCompanyId())) || (com.yunke.common.utils.b0.n()))) {
            return com.yunke.helper.task.data.f.c();
        } else {
            return com.yunke.helper.task.TaskId.get().mExperienceCount;
        }
    }

    private boolean c(android.view.accessibility.AccessibilityNodeInfo p10)
    {
        com.yunke.util.j.c("wxz", "22----------------getLike ");
        if (p10 != null) {
            int v3_6 = new StringBuilder();
            v3_6.append("22----------------getLike nodeInfo");
            v3_6.append(p10.getChildCount());
            com.yunke.util.j.c("wxz", v3_6.toString());
            int v3_2 = new StringBuilder();
            v3_2.append("22----------------getLike nodeInfo");
            v3_2.append(p10.getChildCount());
            com.yunke.util.j.a("wxz--点赞弹窗", v3_2.toString());
            int v3_4 = 0;
            while (v3_4 < p10.getChildCount()) {
                boolean v4_2 = p10.getChild(v3_4);
                if (v4_2) {
                    String v5_1 = com.yunke.helper.accessibility.n.f0(v4_2);
                    boolean v4_3 = com.yunke.helper.accessibility.n.g0(v4_2);
                    if (android.text.TextUtils.isEmpty(v5_1)) {
                        if (!android.text.TextUtils.isEmpty(v4_3)) {
                            String v5_4 = new StringBuilder();
                            v5_4.append("221111----------------getLike child.getText()   ");
                            v5_4.append(v4_3);
                            com.yunke.util.j.c("wxz", v5_4.toString());
                            String v5_7 = new StringBuilder();
                            v5_7.append("221111----------------getLike child.getText()   ");
                            v5_7.append(v4_3);
                            com.yunke.util.j.a("wxz--点赞弹窗", v5_7.toString());
                            if ("赞".equals(v4_3)) {
                                return 1;
                            }
                        }
                    } else {
                        boolean v4_6 = new StringBuilder();
                        v4_6.append("220000----------------getLike child.getContentDescription()   ");
                        v4_6.append(v5_1);
                        com.yunke.util.j.c("wxz", v4_6.toString());
                        boolean v4_9 = new StringBuilder();
                        v4_9.append("220000----------------getLike child.getContentDescription()   ");
                        v4_9.append(v5_1);
                        com.yunke.util.j.a("wxz--点赞弹窗", v4_9.toString());
                        if ("赞".equals(v5_1)) {
                            return 1;
                        }
                    }
                }
                v3_4++;
            }
        }
        com.yunke.util.j.c("wxz", "22----------------getLike 赞不存在啊啊");
        com.yunke.util.j.a("wxz--点赞弹窗", "22----------------getLike 赞不存在啊啊");
        return 0;
    }

    private android.view.accessibility.AccessibilityNodeInfo d()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_LIST_VIEW);
        if ((com.yunke.helper.util.g.j(com.yunke.helper.a0.n().p().a())) && (v0_2 == null)) {
            v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SNS_RECYCLERVIEW_8033);
        }
        return v0_2;
    }

    private int e()
    {
        int v0_10 = com.yunke.rpa.api.By.a.z("拍照分享").w0(1).P(-1);
        if (v0_10 == 0) {
            int v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
            if (v0_2 == 0) {
                return 0;
            } else {
                return com.yunke.helper.accessibility.n.j0(v0_2).bottom;
            }
        } else {
            return v0_10.l().bottom;
        }
    }

    private void f(android.view.accessibility.AccessibilityNodeInfo p22, int p23, com.yunke.util.h p24, int p25)
    {
        String v1_0 = p22;
        if (p22 == null) {
            com.yunke.helper.task.TaskId.stop("暂未数据");
            return;
        } else {
            com.yunke.util.j.c("wxz", "listView存在存在");
            p24.b = com.yunke.util.h.b(p22);
            int v6 = p23;
            String v7_0 = 0;
            while (v7_0 < v1_0.getChildCount()) {
                int v23_1;
                String v8_4 = v1_0.getChild(v7_0);
                if (v8_4 == null) {
                    v23_1 = v7_0;
                } else {
                    com.yunke.helper.w0.h(500);
                    android.view.accessibility.AccessibilityNodeInfo v11_1 = com.yunke.helper.accessibility.n.N(v8_4, com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_FRAME_LAYOUT);
                    if (v11_1 == null) {
                        v11_1 = com.yunke.helper.accessibility.n.N(v8_4, com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_FRAME_LAYOUT_8030);
                        com.yunke.util.j.c("wxz", "nodeInfosById1 == null 使用8030");
                    }
                    if (v11_1 == null) {
                        v23_1 = v7_0;
                        com.yunke.util.j.c("wxz", "nodeInfosById1 还是 null FK");
                    } else {
                        com.yunke.util.j.c("wxz", "nodeInfosById1 != null");
                        String v8_10 = com.yunke.helper.accessibility.n.N(v11_1, com.yunke.helper.util.WechatUI.ID_SNS_ADVERTISING);
                        android.view.accessibility.AccessibilityNodeInfo v12_1 = com.yunke.helper.accessibility.n.N(v11_1, com.yunke.helper.util.WechatUI.ID_FROM_BOOK_FRIENG);
                        android.view.accessibility.AccessibilityNodeInfo v13_1 = com.yunke.helper.accessibility.n.N(v11_1, com.yunke.helper.util.WechatUI.ID_COMMENTS_PUSH);
                        android.view.accessibility.AccessibilityNodeInfo v14_1 = com.yunke.helper.accessibility.n.N(v11_1, com.yunke.helper.util.WechatUI.ID_USER_SNS_TEXT);
                        android.view.accessibility.AccessibilityNodeInfo v11_3 = com.yunke.helper.accessibility.n.N(v11_1, com.yunke.helper.util.WechatUI.ID_SNS_SINGLE_LINE_TEXT);
                        if (v13_1 == null) {
                            v23_1 = v7_0;
                            com.yunke.util.j.c("wxz", "nodeInfosById2=====nullnullnull");
                        } else {
                            com.yunke.util.j.c("wxz", "nodeInfosById2存在存在");
                            if (v8_10 == null) {
                                if (v13_1.isVisibleToUser()) {
                                    if (com.yunke.helper.accessibility.n.j0(v13_1).top > p25) {
                                        String v8_14 = com.yunke.helper.accessibility.n.g0(v12_1);
                                        long v15_5 = new StringBuilder();
                                        v15_5.append("22----------------当前人员：  ");
                                        v15_5.append(v8_14);
                                        com.yunke.util.j.c("wxz", v15_5.toString());
                                        if ((v12_1 == null) || (!com.yunke.helper.task.data.f.h(v8_14))) {
                                            v23_1 = v7_0;
                                            com.yunke.util.j.c("wxz", "----------------当前不满足点赞或者已经存在");
                                        } else {
                                            String v4_2 = new StringBuilder();
                                            v4_2.append("----------------满足点赞人员：  ");
                                            v4_2.append(v8_14);
                                            com.yunke.util.j.c("wxz", v4_2.toString());
                                            long v15_1 = "";
                                            if (("0".equals(com.yunke.helper.task.data.f.g())) || ("2".equals(com.yunke.helper.task.data.f.g()))) {
                                                String v4_9 = com.yunke.helper.accessibility.n.f0(v14_1);
                                                long v16_0 = com.yunke.helper.accessibility.n.g0(v14_1);
                                                if ((v14_1 == null) || ((android.text.TextUtils.isEmpty(v4_9)) && (android.text.TextUtils.isEmpty(v16_0)))) {
                                                    if ((v11_3 == null) || ((android.text.TextUtils.isEmpty(com.yunke.helper.accessibility.n.g0(v11_3))) || (com.yunke.helper.task.data.f.f(com.yunke.helper.accessibility.n.g0(v11_3))))) {
                                                    }
                                                } else {
                                                    if (!android.text.TextUtils.isEmpty(v4_9)) {
                                                        v15_1 = v4_9;
                                                    }
                                                    if (!android.text.TextUtils.isEmpty(v16_0)) {
                                                        v15_1 = v16_0;
                                                    }
                                                    if (com.yunke.helper.task.data.f.f(v15_1)) {
                                                    }
                                                }
                                            }
                                            int v18_1;
                                            android.view.accessibility.AccessibilityNodeInfo v19;
                                            if ("2".equals(com.yunke.helper.task.data.f.g())) {
                                                v23_1 = v7_0;
                                                v19 = 500;
                                                v18_1 = 0;
                                            } else {
                                                com.yunke.helper.accessibility.n.N0(v13_1);
                                                com.yunke.util.j.c("wxz", "----------------点击点赞评论窗口111");
                                                com.yunke.helper.w0.h(1500);
                                                String v4_20 = com.yunke.helper.accessibility.n.e0(com.yunke.helper.util.WechatUI.ID_COMMENTS_POPUP);
                                                if (v4_20 == null) {
                                                    com.yunke.helper.w0.h(1000);
                                                    v4_20 = com.yunke.helper.accessibility.n.e0(com.yunke.helper.util.WechatUI.ID_COMMENTS_POPUP);
                                                }
                                                v18_1 = 1;
                                                if (v4_20 == null) {
                                                    v23_1 = v7_0;
                                                    v19 = 500;
                                                } else {
                                                    v19 = 500;
                                                    com.yunke.util.j.c("wxz", "----------------nodeInfosById3 != null");
                                                    String v9_2 = com.yunke.helper.accessibility.n.e0(com.yunke.helper.util.WechatUI.ID_PRAISE_PUSH);
                                                    if (v9_2 == null) {
                                                        v23_1 = v7_0;
                                                        com.yunke.helper.accessibility.n.N0(v13_1);
                                                        com.yunke.helper.w0.h(500);
                                                        com.yunke.util.j.c("wxz", "----------------收回去弹框");
                                                    } else {
                                                        com.yunke.util.j.c("wxz", "----------------nodeInfosById4 != null");
                                                        com.yunke.util.j.a("wxz--点赞弹窗", "----------------nodeInfosById4 != null");
                                                        if (v6 != 0) {
                                                            if (!this.c(v9_2)) {
                                                                if (!com.yunke.helper.o0.g()) {
                                                                    v23_1 = v7_0;
                                                                    com.yunke.util.j.c("wxz", "----------------点击点赞评论窗口333333333333");
                                                                } else {
                                                                    String v10_4 = new StringBuilder();
                                                                    v23_1 = v7_0;
                                                                    v10_4.append("111RealmStatistic方法进入11111---");
                                                                    v10_4.append(v9_2.getChildCount());
                                                                    com.yunke.util.j.a("wxz--点赞弹窗", v10_4.toString());
                                                                    if (v9_2.getChildCount() != 0) {
                                                                        com.yunke.util.j.c("wxz", "----------------点击点赞评论窗口44444444444444");
                                                                    } else {
                                                                        String v7_6 = com.yunke.helper.accessibility.n.e0(com.yunke.helper.util.WechatUI.ID_COMMENTS_POPUP_CLICK);
                                                                        if (v7_6 == null) {
                                                                            com.yunke.util.j.a("wxz--点赞弹窗", "sendGiveLike方法进入----");
                                                                            String v7_9 = new android.graphics.Rect();
                                                                            v4_20.getBoundsInScreen(v7_9);
                                                                            String v4_22 = v7_9.left;
                                                                            String v9_4 = (((float) v4_22) + (((float) (v7_9.right - v4_22)) / 1092616192));
                                                                            String v4_25 = v7_9.top;
                                                                            String v10_9 = (((float) v4_25) + (((float) (v7_9.bottom - v4_25)) / 1073741824));
                                                                            com.yunke.helper.accessibility.n.S0(v9_4, v10_9);
                                                                            com.yunke.helper.w0.h(1000);
                                                                            com.yunke.helper.task.data.f.a(com.yunke.helper.accessibility.n.g0(v12_1));
                                                                            if ("1".equals(com.yunke.helper.task.data.f.g())) {
                                                                                v6--;
                                                                                String v4_32 = new StringBuilder();
                                                                                v4_32.append("---点赞成功333---");
                                                                                v4_32.append(v6);
                                                                                com.yunke.util.j.c("wxz", v4_32.toString());
                                                                                com.yunke.helper.task.data.n.e();
                                                                            }
                                                                            String v4_35 = new StringBuilder();
                                                                            v4_35.append("22----------------点赞成功--x==");
                                                                            v4_35.append(v9_4);
                                                                            v4_35.append("y==");
                                                                            v4_35.append(v10_9);
                                                                            com.yunke.util.j.a("wxz--点赞弹窗", v4_35.toString());
                                                                        } else {
                                                                            com.yunke.util.j.c("wxz", "----------------点击点赞评论窗口55555555555");
                                                                            String v4_39 = new StringBuilder();
                                                                            v4_39.append("----------------点击点赞评论窗口6666666----");
                                                                            v4_39.append(v7_6.getParent().getParent().getChildCount());
                                                                            com.yunke.util.j.c("wxz", v4_39.toString());
                                                                            String v4_43 = com.yunke.helper.accessibility.n.R(v7_6.getParent().getParent(), "赞");
                                                                            String v7_17 = com.yunke.helper.accessibility.n.f0(v4_43);
                                                                            if (android.text.TextUtils.isEmpty(v7_17)) {
                                                                                com.yunke.util.j.c("wxz", "----------------点击点赞评论窗口7777777777777777");
                                                                            } else {
                                                                                String v9_11 = new StringBuilder();
                                                                                v9_11.append("----------------点击点赞评论窗口6666666----desc--");
                                                                                v9_11.append(v7_17);
                                                                                com.yunke.util.j.c("wxz", v9_11.toString());
                                                                                if (v7_17.contains("取消")) {
                                                                                    com.yunke.util.j.c("wxz", "----------------点击点赞评论窗口888888888888888");
                                                                                } else {
                                                                                    com.yunke.helper.accessibility.n.N0(v4_43);
                                                                                    com.yunke.helper.w0.h(1000);
                                                                                    com.yunke.helper.task.data.f.a(com.yunke.helper.accessibility.n.g0(v12_1));
                                                                                    if ("1".equals(com.yunke.helper.task.data.f.g())) {
                                                                                        v6--;
                                                                                        String v4_49 = new StringBuilder();
                                                                                        v4_49.append("---点赞成功222---");
                                                                                        v4_49.append(v6);
                                                                                        com.yunke.util.j.c("wxz", v4_49.toString());
                                                                                        com.yunke.helper.task.data.n.e();
                                                                                    }
                                                                                    com.yunke.util.j.a("wxz--点赞弹窗", "22----------------点赞成功--nodeInfosById77");
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                if (!com.yunke.helper.o0.g()) {
                                                                    com.yunke.util.j.a("wxz--点赞弹窗", "RealmStatistic方法没进入");
                                                                    v23_1 = v7_0;
                                                                } else {
                                                                    com.yunke.helper.accessibility.n.N0(v9_2);
                                                                    com.yunke.helper.w0.h(1000);
                                                                    com.yunke.helper.task.data.f.a(com.yunke.helper.accessibility.n.g0(v12_1));
                                                                    if ("1".equals(com.yunke.helper.task.data.f.g())) {
                                                                        v6--;
                                                                        String v1_17 = new StringBuilder();
                                                                        v1_17.append("---点赞成功---");
                                                                        v1_17.append(v6);
                                                                        com.yunke.util.j.c("wxz", v1_17.toString());
                                                                    }
                                                                    com.yunke.helper.task.data.n.e();
                                                                    com.yunke.util.j.c("wxz", "22----------------点赞成功");
                                                                    v23_1 = v7_0;
                                                                }
                                                            }
                                                        } else {
                                                            com.yunke.helper.task.TaskId.stop();
                                                            com.yunke.util.j.a("wxz--点赞弹窗", "----------------任务结束");
                                                            return;
                                                        }
                                                    }
                                                }
                                            }
                                            if (!"1".equals(com.yunke.helper.task.data.f.g())) {
                                                com.yunke.helper.w0.h(1000);
                                                if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.f.e())) {
                                                    com.yunke.helper.w0.h(v19);
                                                    com.yunke.helper.accessibility.n.N0(v13_1);
                                                    if (this.g(com.yunke.helper.task.data.f.e())) {
                                                        if (v14_1 == null) {
                                                            if (v11_3 != null) {
                                                                com.yunke.helper.task.data.f.b(com.yunke.helper.accessibility.n.g0(v11_3));
                                                            }
                                                        } else {
                                                            com.yunke.helper.task.data.f.b(v15_1);
                                                        }
                                                        com.yunke.helper.task.data.f.a(com.yunke.helper.accessibility.n.g0(v12_1));
                                                        if (!"1".equals(com.yunke.helper.task.data.f.g())) {
                                                            v6--;
                                                            String v1_31 = new StringBuilder();
                                                            v1_31.append("---点赞成功555---");
                                                            v1_31.append(v6);
                                                            com.yunke.util.j.c("wxz", v1_31.toString());
                                                            com.yunke.helper.task.data.n.e();
                                                        }
                                                        com.yunke.helper.w0.h(1000);
                                                    }
                                                } else {
                                                    if (!"1".equals(com.yunke.helper.task.data.f.g())) {
                                                        if (v14_1 == null) {
                                                            if (v11_3 != null) {
                                                                com.yunke.helper.task.data.f.b(com.yunke.helper.accessibility.n.g0(v11_3));
                                                            }
                                                        } else {
                                                            com.yunke.helper.task.data.f.b(v15_1);
                                                        }
                                                        com.yunke.helper.task.data.f.a(com.yunke.helper.accessibility.n.g0(v12_1));
                                                        v6--;
                                                        com.yunke.helper.task.data.n.e();
                                                        String v1_38 = new StringBuilder();
                                                        v1_38.append("---点赞成功444---");
                                                        v1_38.append(v6);
                                                        com.yunke.util.j.c("wxz", v1_38.toString());
                                                        if (v18_1 != 0) {
                                                            com.yunke.helper.accessibility.n.N0(v13_1);
                                                            com.yunke.helper.w0.h(v19);
                                                            com.yunke.util.j.c("wxz", "----------------点赞评论收回去弹框");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        if (v6 == 0) {
                                            com.yunke.helper.task.TaskId.stop();
                                            return;
                                        }
                                    } else {
                                        com.yunke.util.j.c("wxz", "nodeInfosById2在顶部，和拍照按钮冲突，略过");
                                    }
                                } else {
                                    com.yunke.util.j.c("wxz", "nodeInfosById2不可见，不可见");
                                }
                            }
                        }
                    }
                }
                v7_0 = (v23_1 + 1);
                v1_0 = p22;
            }
            if (v6 != 0) {
                com.yunke.helper.w0.i();
                if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                    if (!p24.c()) {
                        com.yunke.util.j.c("wxz", "滑不动了 停止任务 返回");
                        com.yunke.helper.task.TaskId.stop();
                    } else {
                        com.yunke.helper.accessibility.n.z0(p22);
                        com.yunke.helper.w0.h(1300);
                        this.f(this.d(), v6, p24, p25);
                        return;
                    }
                }
                return;
            } else {
                com.yunke.helper.task.TaskId.stop();
                return;
            }
        }
    }

    private boolean g(String p3)
    {
        com.yunke.helper.w0.h(500);
        String v0_1 = com.yunke.helper.accessibility.n.e0(com.yunke.helper.util.WechatUI.ID_COMMENTS_POPUP);
        if (v0_1 == null) {
            com.yunke.helper.w0.h(1000);
            v0_1 = com.yunke.helper.accessibility.n.e0(com.yunke.helper.util.WechatUI.ID_COMMENTS_POPUP);
        }
        if (v0_1 != null) {
            String v0_3 = com.yunke.helper.accessibility.n.e0(com.yunke.helper.util.WechatUI.ID_COMMENTS_POPUP_CLICK);
            if (v0_3 != null) {
                com.yunke.helper.accessibility.n.N0(v0_3);
                com.yunke.helper.w0.i();
                String v0_7 = com.yunke.helper.accessibility.n.N(com.yunke.helper.accessibility.n.I("android.widget.EditText"), com.yunke.helper.util.WechatUI.ID_COMMENTS_INPUT_BOX);
                com.yunke.helper.w0.j();
                com.yunke.helper.accessibility.n.C1(v0_7, p3);
                com.yunke.helper.w0.h(1300);
                String v0_10 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_COMMENTS_INPUT_TEXT_SEND_PUSH);
                if (v0_10 == null) {
                    com.yunke.helper.w0.h(2000);
                    v0_10 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_COMMENTS_INPUT_TEXT_SEND_PUSH);
                }
                com.yunke.helper.accessibility.n.N0(v0_10);
                String v0_14 = new StringBuilder();
                v0_14.append("22----------------输入评论内容成功： ");
                v0_14.append(p3);
                com.yunke.util.j.c("wxz", v0_14.toString());
                return 1;
            }
        }
        return 0;
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        if (!com.yunke.helper.task.data.f.j()) {
            com.yunke.helper.a0$i v4_5 = new StringBuilder();
            v4_5.append("ActionAutomaticLikeAndComments---.getmType()");
            v4_5.append(com.yunke.helper.task.data.f.g());
            v4_5.append("--ismFirst");
            v4_5.append(com.yunke.helper.task.data.f.i());
            com.yunke.util.j.c("wxz", v4_5.toString());
            com.yunke.helper.task.data.f.o(1);
            int v0_3 = this.b();
            com.yunke.helper.a0.n().p().c0(0);
            com.yunke.helper.a0.n().p().O(1);
            this.f(this.d(), v0_3, new com.yunke.util.h(), this.e());
            com.yunke.helper.a0.n().p().O(0);
        }
        return;
    }
}
