package com.yunke.helper.action;
public class ActionInputPhoneName implements com.yunke.helper.action.Action {

    public ActionInputPhoneName()
    {
        return;
    }

    private static int b()
    {
        com.yunke.helper.action.ActionInputPhoneName.h();
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.fts.ui.FTSMainUI")) {
            com.yunke.util.j.c("wxz", "--------11111111");
        }
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.widget.a.d")) {
            com.yunke.util.j.c("wxz", "--------2222222");
        }
        if ((com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.widget.b.d")) || (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.widget.a.e"))) {
            com.yunke.util.j.c("wxz", "--------3333333");
        }
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.widget.dialog.")) {
            com.yunke.util.j.c("wxz", "--------4444444");
        }
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.base.w")) {
            com.yunke.util.j.c("wxz", "--------5555555");
        }
        int v11;
        android.view.accessibility.AccessibilityNodeInfo v7_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PP_DETAIL_ADD2CONTACTS);
        String v8_1 = new StringBuilder();
        v8_1.append("--------nodeBtn");
        if (v7_3 != null) {
            v11 = 0;
        } else {
            v11 = 1;
        }
        v8_1.append(v11);
        com.yunke.util.j.c("wxz", v8_1.toString());
        if ((!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.fts.ui.FTSMainUI")) && ((!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.widget.a.d")) && ((!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.widget.b.d")) && ((!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.widget.a.e")) && ((!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.widget.dialog.")) && ((!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.base.w")) && ((!com.yunke.helper.action.WechatCurrentActivity.r()) || (v7_3 != null)))))))) {
            return 0;
        } else {
            String v0_19 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NOT_ADDED_POP);
            int v1_5 = com.yunke.helper.accessibility.n.g0(v0_19);
            if ((v0_19 == null) || (android.text.TextUtils.isEmpty(v1_5))) {
                return 2;
            } else {
                String v0_22 = new StringBuilder();
                v0_22.append("搜索的账号异常-----");
                v0_22.append(v1_5);
                v0_22.append("-----TaskId: ");
                v0_22.append(com.yunke.helper.task.TaskId.get().mCurrentId);
                com.yunke.util.j.c("wxz", v0_22.toString());
                if (!android.text.TextUtils.equals(v1_5, "用户不存在")) {
                    if ((!v1_5.contains("操作过于频繁")) && (!android.text.TextUtils.equals(v1_5, "请稍后再试"))) {
                        String v0_8 = new StringBuilder();
                        v0_8.append("搜索的账号异常-----return 2;-----TaskId: ");
                        v0_8.append(com.yunke.helper.task.TaskId.get().mCurrentId);
                        com.yunke.util.j.c("wxz", v0_8.toString());
                        return 2;
                    } else {
                        return -1;
                    }
                } else {
                    return 1;
                }
            }
        }
    }

    private void c()
    {
        com.yunke.helper.w0.g();
        com.yunke.helper.accessibility.n.L0();
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.chatting.ChattingUI")) {
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_GROUP_OVER_RETURN);
            com.yunke.helper.w0.h(700);
        }
        int v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_BACK_PUSH);
        if (v0_1 != 0) {
            com.yunke.helper.accessibility.n.N0(v0_1);
            com.yunke.helper.w0.h(700);
        }
        int v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_HOME_MAIN_BOTTOM);
        if (v0_3 == 0) {
            com.yunke.helper.accessibility.n.L0();
            com.yunke.helper.w0.h(700);
            v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_HOME_MAIN_BOTTOM);
        }
        if (v0_3 != 0) {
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

    private android.view.accessibility.AccessibilityNodeInfo d(String p8)
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT);
        if (v0_1 != null) {
            com.yunke.helper.accessibility.n.N0(v0_1);
            com.yunke.helper.accessibility.n.C1(v0_1, p8);
            com.yunke.helper.w0.h(1500);
            android.view.accessibility.AccessibilityNodeInfo v0_3 = this.g();
            if (v0_3 != null) {
                int v2 = 0;
                while (v2 < v0_3.getChildCount()) {
                    android.view.accessibility.AccessibilityNodeInfo v3_2 = com.yunke.helper.accessibility.n.N(v0_3.getChild(v2), com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD);
                    boolean v4_1 = com.yunke.helper.accessibility.n.g0(v3_2);
                    if ((v3_2 == null) || ((android.text.TextUtils.isEmpty(v4_1)) || ((!p8.equals(v4_1)) && ((v4_1.lastIndexOf("…") <= 0) || (!p8.startsWith(v4_1.substring(0, v4_1.lastIndexOf("…")))))))) {
                        v2++;
                    } else {
                        return v3_2;
                    }
                }
            }
        }
        return 0;
    }

    private void e(String p6)
    {
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.fts.ui.FTSMainUI")) {
            com.yunke.helper.w0.j();
            com.yunke.helper.w0.j();
            android.view.accessibility.AccessibilityNodeInfo v0_2 = this.g();
            int v1 = 0;
            while ((v0_2 != null) && (v1 < v0_2.getChildCount())) {
                android.view.accessibility.AccessibilityNodeInfo v2_2 = com.yunke.helper.accessibility.n.N(v0_2.getChild(v1), com.yunke.helper.util.WechatUI.ID_WECHAT_WID);
                boolean v3_1 = com.yunke.helper.accessibility.n.g0(v2_2);
                if ((android.text.TextUtils.isEmpty(v3_1)) || (!v3_1.contains(p6))) {
                    v1++;
                } else {
                    com.yunke.helper.accessibility.n.N0(v2_2);
                    return;
                }
            }
        }
        return;
    }

    private android.view.accessibility.AccessibilityNodeInfo f(String p6)
    {
        android.view.accessibility.AccessibilityNodeInfo v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT);
        if (v0_2 != null) {
            com.yunke.helper.accessibility.n.N0(v0_2);
            com.yunke.helper.w0.i();
            com.yunke.helper.accessibility.n.C1(v0_2, p6);
            com.yunke.helper.w0.h(1500);
            android.view.accessibility.AccessibilityNodeInfo v0_1 = this.g();
            if (v0_1 != null) {
                int v1 = 0;
                while (v1 < v0_1.getChildCount()) {
                    android.view.accessibility.AccessibilityNodeInfo v2_2 = com.yunke.helper.accessibility.n.N(v0_1.getChild(v1), com.yunke.helper.util.WechatUI.ID_WECHAT_WID);
                    boolean v3_1 = com.yunke.helper.accessibility.n.g0(v2_2);
                    if ((v2_2 == null) || ((android.text.TextUtils.isEmpty(v3_1)) || (!p6.equals(v3_1.substring(5).trim())))) {
                        v1++;
                    } else {
                        return v2_2;
                    }
                }
            }
        }
        return 0;
    }

    private android.view.accessibility.AccessibilityNodeInfo g()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_LIST_VIEW);
        if ((v0_3 != null) && (v0_3.getChildCount() > 1)) {
            return v0_3;
        } else {
            com.yunke.helper.w0.h(1500);
            return com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_LIST_VIEW);
        }
    }

    private static void h()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.I("android.widget.ProgressBar");
        android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.T("正在查找");
        android.view.accessibility.AccessibilityNodeInfo vtmp3 = com.yunke.helper.accessibility.n.T("正在查找联系人");
        if ((v0_1 == null) && (v1_1 == null)) {
            if (vtmp3 != null) {
                com.yunke.helper.w0.h(1000);
                com.yunke.helper.action.ActionInputPhoneName.h();
            }
            return;
        } else {
            com.yunke.helper.w0.h(1000);
            com.yunke.helper.action.ActionInputPhoneName.h();
            return;
        }
    }

    private void i()
    {
        com.yunke.helper.task.data.g.E(0);
        android.view.accessibility.AccessibilityNodeInfo v0_2 = com.yunke.helper.task.data.g.f();
        if ((v0_2 == null) || (android.text.TextUtils.isEmpty(v0_2))) {
            com.yunke.helper.accessibility.n.L0();
            com.yunke.helper.task.TaskId.stop();
            return;
        } else {
            android.view.accessibility.AccessibilityNodeInfo v0_1 = this.d(v0_2);
            if (v0_1 == null) {
                com.yunke.helper.w0.i();
                this.i();
                return;
            } else {
                com.yunke.helper.accessibility.n.N0(v0_1);
                return;
            }
        }
    }

    private static void j(android.view.accessibility.AccessibilityNodeInfo p9)
    {
        if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
            int v0_9 = com.yunke.helper.task.data.t.d();
            if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                com.yunke.helper.a0.n().p().Q(String.valueOf((v0_9 / 1000)));
            }
            com.yunke.helper.w0.h(((long) v0_9));
            if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                com.yunke.helper.a0.n().p().Q(0);
            }
            int v0_7 = com.yunke.helper.task.data.t.c();
            if (v0_7 == 0) {
                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_BACK_PUSH);
                com.yunke.helper.task.TaskId.stop();
            } else {
                int v0_8 = v0_7.getCusPhone();
                if (!android.text.TextUtils.isEmpty(v0_8)) {
                    Long v1_5 = new StringBuilder();
                    v1_5.append("-----LZH----Input---");
                    v1_5.append(v0_8);
                    com.yunke.util.j.c("wxz", v1_5.toString());
                    com.yunke.helper.accessibility.n.N0(p9);
                    com.yunke.helper.w0.g();
                    com.yunke.helper.accessibility.n.C1(p9, v0_8);
                    com.yunke.helper.w0.h(1500);
                    String v9_7 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NEW_FRIEND_SEARCH_WINDOW);
                    if (v9_7 != null) {
                        com.yunke.helper.accessibility.n.N0(v9_7);
                        String v9_8 = com.yunke.helper.action.ActionInputPhoneName.b();
                        if (v9_8 <= null) {
                            if (v9_8 == -1) {
                                com.yunke.helper.task.TaskId.get().mBreak = 1;
                                com.yunke.helper.task.TaskId.get().mTaskWaiting = 0;
                                com.yunke.helper.task.TaskId.stop("操作过于频繁，请稍后再试");
                                return;
                            }
                        } else {
                            if (com.yunke.helper.task.TaskId.get().mTaskKey != null) {
                                String v9_12;
                                com.yunke.helper.a0$i v2_4 = com.yunke.helper.a0.n().p();
                                String v4 = String.valueOf(com.yunke.helper.task.data.t.b());
                                if (v9_8 != 1) {
                                    v9_12 = "5";
                                } else {
                                    v9_12 = "1";
                                }
                                v2_4.l(com.yunke.helper.task.TaskId.get().mTaskKey, v4, v9_12, 0, 0, "");
                            }
                            com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON));
                            com.yunke.helper.w0.j();
                            com.yunke.helper.action.ActionInputPhoneName.j(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT));
                            return;
                        }
                    }
                }
            }
        }
        return;
    }

    private static void k(android.view.accessibility.AccessibilityNodeInfo p9)
    {
        if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
            com.yunke.helper.w0.i();
            com.yunke.helper.a0$i v0_7 = com.yunke.helper.task.data.v0.g();
            if (android.text.TextUtils.isEmpty(v0_7)) {
                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_BACK_PUSH);
                com.yunke.helper.task.TaskId.stop();
            } else {
                if (com.yunke.helper.o0.c(com.yunke.common.utils.b0.d())) {
                    com.yunke.helper.accessibility.n.N0(p9);
                    com.yunke.helper.w0.g();
                    com.yunke.helper.accessibility.n.C1(p9, v0_7);
                    com.yunke.helper.w0.h(1500);
                    String v9_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NEW_FRIEND_SEARCH_WINDOW);
                    if (v9_3 != null) {
                        com.yunke.helper.accessibility.n.N0(v9_3);
                        String v9_4 = com.yunke.helper.action.ActionInputPhoneName.b();
                        if (v9_4 <= null) {
                            if (v9_4 == -1) {
                                com.yunke.helper.task.TaskId.get().mBreak = 1;
                                com.yunke.helper.task.TaskId.get().mTaskWaiting = 0;
                                if (com.yunke.helper.task.TaskId.get().mTaskKey != null) {
                                    com.yunke.util.j.c("wxz", "搜索的操作过于频繁，请稍后再试");
                                    com.yunke.helper.a0.n().p().l(com.yunke.helper.task.TaskId.get().mTaskKey, com.yunke.helper.task.data.v0.i(), "5", 1, 0, "");
                                }
                                com.yunke.helper.task.TaskId.stop("操作过于频繁，请稍后再试");
                                return;
                            }
                        } else {
                            if (com.yunke.helper.task.TaskId.get().mTaskKey != null) {
                                String v9_13;
                                String v2_1 = com.yunke.helper.a0.n().p();
                                int v4_1 = com.yunke.helper.task.data.v0.i();
                                if (v9_4 != 1) {
                                    v9_13 = "5";
                                } else {
                                    v9_13 = "1";
                                }
                                v2_1.l(com.yunke.helper.task.TaskId.get().mTaskKey, v4_1, v9_13, 0, com.yunke.helper.task.data.v0.l(), "");
                            }
                            com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON));
                            com.yunke.helper.w0.j();
                            com.yunke.helper.action.ActionInputPhoneName.k(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT));
                            return;
                        }
                    }
                }
            }
        }
        return;
    }

    private void l()
    {
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new com.yunke.helper.action.ActionInputPhoneName$3(this));
        return;
    }

    private void m()
    {
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new com.yunke.helper.action.ActionInputPhoneName$4(this));
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p8)
    {
        com.yunke.util.j.c("wxz", "进到了输入界面:   ActionInputPhoneName");
        com.yunke.helper.w0.h(1300);
        if ((!com.yunke.helper.task.TaskId.assertTaskId(41)) && (!com.yunke.helper.task.TaskId.assertTaskId(42))) {
            if (!com.yunke.helper.task.TaskId.assertTaskId(44)) {
                if (!com.yunke.helper.task.TaskId.assertTaskId(163)) {
                    if (!com.yunke.helper.task.TaskId.assertTaskId(164)) {
                        String v8_36 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT);
                        if (!com.yunke.helper.task.TaskId.assertTaskId(100)) {
                            if (!com.yunke.helper.task.TaskId.assertTaskId(95)) {
                                if (!com.yunke.helper.task.TaskId.assertTaskId(89)) {
                                    if (!com.yunke.helper.task.TaskId.assertTaskId(106)) {
                                        if ((!com.yunke.helper.task.TaskId.assertTaskId(12)) && (!com.yunke.helper.task.TaskId.assertTaskId(13))) {
                                            if ((!com.yunke.helper.task.TaskId.assertTaskId(40)) || (com.yunke.helper.task.data.y0.T())) {
                                                if (!com.yunke.helper.task.TaskId.assertTaskId(127)) {
                                                    if (!com.yunke.helper.task.TaskId.assertTaskId(133)) {
                                                        if ((!com.yunke.helper.task.TaskId.assertTaskId(72)) && (!com.yunke.helper.task.TaskId.assertTaskId(92))) {
                                                            if (!com.yunke.helper.task.TaskId.assertTaskId(79)) {
                                                                if (!com.yunke.helper.task.TaskId.assertTaskId(128)) {
                                                                    if (!com.yunke.helper.task.TaskId.assertTaskId(135)) {
                                                                        if ((!com.yunke.helper.task.TaskId.assertTaskId(136)) && (!com.yunke.helper.task.TaskId.assertTaskId(138))) {
                                                                            if (!com.yunke.helper.task.TaskId.assertTaskId(52)) {
                                                                                com.yunke.helper.w0.i();
                                                                                if ((!com.yunke.helper.task.TaskId.assertTaskId(40)) || (!com.yunke.helper.task.data.y0.T())) {
                                                                                    String v0_4;
                                                                                    if (com.yunke.helper.task.data.k.t()) {
                                                                                        v0_4 = com.yunke.helper.task.data.k.b;
                                                                                    } else {
                                                                                        v0_4 = com.yunke.helper.task.data.k.f();
                                                                                    }
                                                                                    if (android.text.TextUtils.isEmpty(v0_4)) {
                                                                                        if (com.yunke.helper.task.data.k.d()) {
                                                                                            com.yunke.helper.accessibility.n.f1(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_BACK_PUSH);
                                                                                            return;
                                                                                        }
                                                                                    } else {
                                                                                        com.yunke.helper.accessibility.n.C1(v8_36, v0_4);
                                                                                        com.yunke.helper.w0.h(1500);
                                                                                        com.yunke.helper.accessibility.n.f1(com.yunke.helper.util.WechatUI.ID_NEW_FRIEND_SEARCH_WINDOW);
                                                                                        return;
                                                                                    }
                                                                                } else {
                                                                                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_BACK_PUSH);
                                                                                    return;
                                                                                }
                                                                            } else {
                                                                                com.yunke.helper.w0.i();
                                                                                String v8_8 = this.d("微信运动");
                                                                                if (v8_8 == null) {
                                                                                    com.yunke.helper.task.TaskId.stop("查找微信运动失败");
                                                                                    return;
                                                                                } else {
                                                                                    com.yunke.helper.accessibility.n.N0(v8_8);
                                                                                    return;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            com.yunke.helper.w0.i();
                                                                            String v8_10 = this.d("文件传输助手");
                                                                            if (v8_10 == null) {
                                                                                com.yunke.helper.task.TaskId.stop("请先将文件传输助手添加到通讯录");
                                                                                return;
                                                                            } else {
                                                                                com.yunke.helper.accessibility.n.N0(v8_10);
                                                                                return;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        com.yunke.helper.w0.i();
                                                                        String v8_13 = com.yunke.helper.task.data.c.b();
                                                                        if (v8_13 != null) {
                                                                            if (!com.yunke.helper.task.data.c.c().startsWith("wxid_")) {
                                                                                String v8_15 = this.f(com.yunke.helper.task.data.c.c());
                                                                                if (v8_15 != null) {
                                                                                    com.yunke.helper.accessibility.n.N0(v8_15);
                                                                                    return;
                                                                                }
                                                                            } else {
                                                                                String v8_18 = this.d(v8_13.getNikeName());
                                                                                if (v8_18 != null) {
                                                                                    com.yunke.helper.accessibility.n.N0(v8_18);
                                                                                    return;
                                                                                }
                                                                            }
                                                                            com.yunke.helper.task.TaskId.stop("暂未搜索到好友");
                                                                            return;
                                                                        }
                                                                    }
                                                                } else {
                                                                    com.yunke.helper.w0.i();
                                                                    this.i();
                                                                    return;
                                                                }
                                                            } else {
                                                                com.yunke.helper.w0.g();
                                                                com.yunke.helper.task.data.w0.a().size();
                                                                if (com.yunke.helper.task.data.w0.a().size() <= 0) {
                                                                    com.yunke.helper.accessibility.n.L0();
                                                                    com.yunke.helper.task.TaskId.stop();
                                                                    return;
                                                                } else {
                                                                    com.yunke.helper.accessibility.n.C1(v8_36, com.yunke.helper.task.data.w0.c());
                                                                    com.yunke.helper.w0.h(1500);
                                                                    if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                                                                        String v8_24 = new StringBuilder();
                                                                        v8_24.append("恢复好友（正在执行，请勿操作微信）\n已检索");
                                                                        v8_24.append(com.yunke.helper.task.data.w0.e());
                                                                        v8_24.append("人，待检索");
                                                                        v8_24.append((com.yunke.helper.task.data.w0.b() - com.yunke.helper.task.data.w0.e()));
                                                                        v8_24.append("人");
                                                                        com.yunke.helper.a0.n().p().c0(v8_24.toString());
                                                                        com.yunke.helper.task.data.y0.d();
                                                                        String v8_28 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NEW_FRIEND_SEARCH_WINDOW);
                                                                        if (v8_28 != null) {
                                                                            com.yunke.helper.accessibility.n.N0(v8_28);
                                                                            return;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            com.yunke.helper.w0.g();
                                                            String v0_20 = com.yunke.helper.task.data.y0.h();
                                                            if ((com.yunke.helper.task.data.y0.r() > 20) || (v0_20 == null)) {
                                                                com.yunke.helper.accessibility.n.L0();
                                                                com.yunke.helper.task.TaskId.stop();
                                                                return;
                                                            } else {
                                                                com.yunke.helper.accessibility.n.C1(v8_36, v0_20);
                                                                com.yunke.helper.w0.h(1500);
                                                                if (!com.yunke.helper.task.TaskId.assertTaskId(72)) {
                                                                    String v8_33 = Integer.valueOf(com.yunke.helper.task.data.y0.m(v0_20)).intValue();
                                                                    String v0_22 = new java.util.ArrayList();
                                                                    v0_22.add(new com.yunke.common.net.request.AddAccurateGuestFriendBody$ListBean().setId(v8_33));
                                                                    if (com.yunke.helper.task.TaskId.assertTaskId(92)) {
                                                                        com.yunke.common.net.d.with().h0(new com.yunke.common.net.request.AddAccurateGuestFriendBody().setUserId(com.yunke.common.i.d().getUserId()).setList(v0_22)).enqueue(new com.yunke.helper.action.ActionInputPhoneName$2(this, v8_33));
                                                                    }
                                                                } else {
                                                                    com.yunke.common.net.d.with().a0(new com.yunke.common.net.request.SimpleBody().id(com.yunke.helper.task.data.y0.m(v0_20))).enqueue(new com.yunke.helper.action.ActionInputPhoneName$1(this));
                                                                }
                                                                com.yunke.helper.w0.j();
                                                                com.yunke.helper.task.data.y0.d();
                                                                String v8_39 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NEW_FRIEND_SEARCH_WINDOW);
                                                                if (v8_39 != null) {
                                                                    com.yunke.helper.accessibility.n.N0(v8_39);
                                                                    return;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        com.yunke.helper.action.ActionInputPhoneName.j(v8_36);
                                                        return;
                                                    }
                                                } else {
                                                    com.yunke.helper.action.ActionInputPhoneName.k(v8_36);
                                                    return;
                                                }
                                            } else {
                                                com.yunke.helper.w0.g();
                                                if ((com.yunke.common.i.d() != null) && ((android.text.TextUtils.isEmpty(com.yunke.common.i.d().getUserCompanyId())) && (!com.yunke.common.utils.b0.n()))) {
                                                    com.yunke.helper.task.TaskId.get();
                                                    int vtmp108 = com.yunke.helper.task.data.n.j();
                                                    if (com.yunke.helper.task.TaskId.get().mExperienceCount <= com.yunke.helper.task.data.n.j()) {
                                                        com.yunke.helper.task.TaskId.stop("今天的免费体验次数已经达到上限，开通会员可享受更多次数");
                                                        return;
                                                    }
                                                }
                                                if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.y0.w())) {
                                                    String v8_51 = this.f(com.yunke.helper.task.data.y0.w());
                                                    if (v8_51 != null) {
                                                        com.yunke.helper.accessibility.n.N0(v8_51);
                                                        return;
                                                    }
                                                }
                                                if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.y0.p())) {
                                                    String v8_55 = this.d(com.yunke.helper.task.data.y0.p());
                                                    if (v8_55 != null) {
                                                        com.yunke.helper.accessibility.n.N0(v8_55);
                                                        return;
                                                    }
                                                }
                                                if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.y0.s())) {
                                                    String v8_59 = this.d(com.yunke.helper.task.data.y0.s());
                                                    if (v8_59 != null) {
                                                        com.yunke.helper.accessibility.n.N0(v8_59);
                                                        return;
                                                    }
                                                }
                                                com.yunke.helper.task.TaskId.stop(40);
                                                return;
                                            }
                                        } else {
                                            com.yunke.helper.w0.g();
                                            String v0_33 = com.yunke.helper.task.data.k.f();
                                            if (!android.text.TextUtils.isEmpty(v0_33)) {
                                                com.yunke.helper.accessibility.n.C1(v8_36, v0_33);
                                                com.yunke.helper.w0.h(1500);
                                                return;
                                            }
                                        }
                                    } else {
                                        com.yunke.helper.w0.g();
                                        com.yunke.helper.accessibility.n.C1(v8_36, "文件传输助手");
                                        com.yunke.helper.w0.h(1500);
                                        String v8_63 = com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD), "文件传输助手");
                                        if (v8_63 != null) {
                                            com.yunke.helper.accessibility.n.N0(v8_63);
                                            return;
                                        }
                                    }
                                } else {
                                    String v0_35;
                                    if (com.yunke.helper.task.data.k.t()) {
                                        v0_35 = com.yunke.helper.task.data.k.b;
                                    } else {
                                        v0_35 = com.yunke.helper.task.data.k.f();
                                    }
                                    if (android.text.TextUtils.isEmpty(v0_35)) {
                                        if (com.yunke.helper.task.data.k.d()) {
                                            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_BACK_PUSH);
                                            return;
                                        }
                                    } else {
                                        com.yunke.helper.w0.i();
                                        com.yunke.helper.accessibility.n.C1(v8_36, "");
                                        com.yunke.helper.w0.i();
                                        com.yunke.helper.accessibility.n.C1(v8_36, v0_35);
                                        com.yunke.helper.w0.h(1500);
                                        String v8_68 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_WECHAT_WID).iterator();
                                        while (v8_68.hasNext()) {
                                            boolean v1_22 = ((android.view.accessibility.AccessibilityNodeInfo) v8_68.next());
                                            com.yunke.common.net.request.AddAccurateGuestFriendBody v2_4 = com.yunke.helper.accessibility.n.g0(v1_22);
                                            if ((!android.text.TextUtils.isEmpty(v2_4)) && ((v2_4.contains(v0_35)) && (!v2_4.contains("包含")))) {
                                                com.yunke.helper.accessibility.n.N0(v1_22);
                                                return;
                                            }
                                        }
                                        com.yunke.helper.task.data.k.g();
                                        return;
                                    }
                                }
                            } else {
                                com.yunke.common.net.request.AddAccurateGuestFriendBody v2_6 = com.yunke.helper.task.data.o0.j();
                                com.yunke.helper.accessibility.n.N0(v8_36);
                                com.yunke.helper.w0.g();
                                com.yunke.helper.accessibility.n.C1(v8_36, v2_6);
                                com.yunke.helper.w0.j();
                                com.yunke.helper.w0.j();
                                com.yunke.helper.w0.j();
                                String v8_71 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD).iterator();
                                while (v8_71.hasNext()) {
                                    String v3_9 = ((android.view.accessibility.AccessibilityNodeInfo) v8_71.next());
                                    boolean v4_5 = com.yunke.helper.accessibility.n.g0(v3_9);
                                    if ((!android.text.TextUtils.isEmpty(v4_5)) && (v4_5.equals(v2_6))) {
                                        com.yunke.helper.accessibility.n.N0(v3_9);
                                        com.yunke.helper.w0.j();
                                        com.yunke.helper.task.data.o0.O(1);
                                        com.yunke.helper.task.TaskId.stop();
                                        return;
                                    }
                                }
                                String v8_74 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_WECHAT_WID).iterator();
                                while (v8_74.hasNext()) {
                                    String v3_7 = ((android.view.accessibility.AccessibilityNodeInfo) v8_74.next());
                                    boolean v4_1 = com.yunke.helper.accessibility.n.g0(v3_7);
                                    if ((!android.text.TextUtils.isEmpty(v4_1)) && (!v4_1.contains("包含"))) {
                                        boolean v4_2;
                                        if (!v4_1.contains("微信号: ")) {
                                            v4_2 = v4_1.substring(4);
                                        } else {
                                            v4_2 = v4_1.substring(5).trim();
                                        }
                                        if (v4_2.equals(v2_6)) {
                                            com.yunke.helper.accessibility.n.N0(v3_7);
                                            com.yunke.helper.w0.j();
                                            com.yunke.helper.task.data.o0.O(1);
                                            com.yunke.helper.task.TaskId.stop();
                                            return;
                                        }
                                    }
                                }
                                String v8_76 = com.yunke.helper.accessibility.n.T("更多联系人");
                                if ((v8_76 == null) || (!v8_76.getClassName().toString().equals("android.widget.TextView"))) {
                                    com.yunke.helper.task.TaskId.stop(95, "搜索昵称完毕,暂未发现好友");
                                    return;
                                } else {
                                    com.yunke.helper.accessibility.n.N0(v8_76);
                                    return;
                                }
                            }
                        } else {
                            String v0_42 = com.yunke.helper.task.data.k.f();
                            if ((v0_42 == null) || (android.text.TextUtils.isEmpty(v0_42))) {
                                com.yunke.helper.accessibility.n.L0();
                                com.yunke.helper.task.TaskId.stop();
                                return;
                            } else {
                                com.yunke.helper.accessibility.n.C1(v8_36, v0_42);
                                com.yunke.helper.w0.h(1500);
                                this.e(v0_42);
                                return;
                            }
                        }
                    } else {
                        String v8_80 = b3.g.a(com.yunke.helper.task.data.s0.a(), Boolean.FALSE);
                        if (v8_80 == null) {
                            this.c();
                            return;
                        } else {
                            com.yunke.util.j.d("---搜索friendRemark正常");
                            com.yunke.helper.accessibility.n.N0(v8_80);
                            return;
                        }
                    }
                } else {
                    String v8_81 = com.yunke.helper.task.data.c0.a();
                    if (v8_81 != null) {
                        com.yunke.common.net.request.AddAccurateGuestFriendBody v2_8 = v8_81.getFriendWxAlias();
                        if (v8_81.getMsgType() != 1) {
                            String v8_83 = b3.g.a(v8_81.getFriendNickName(), Boolean.TRUE);
                            if (v8_83 == null) {
                                com.yunke.util.j.d("---搜索不到群组");
                                this.c();
                                return;
                            } else {
                                com.yunke.helper.accessibility.n.N0(v8_83);
                                return;
                            }
                        } else {
                            boolean v1_29 = b3.g.c(v2_8);
                            if (!v1_29) {
                                boolean v1_30 = v8_81.getFriendRemark();
                                String v8_85 = v8_81.getFriendNickName();
                                com.yunke.common.net.request.AddAccurateGuestFriendBody v2_9 = Boolean.FALSE;
                                boolean v1_31 = b3.g.a(v1_30, v2_9);
                                if (!v1_31) {
                                    String v8_86 = b3.g.a(v8_85, v2_9);
                                    if (v8_86 == null) {
                                        com.yunke.util.j.d("---需要去搜索手机号，暂时不管，结束吧");
                                        this.c();
                                        return;
                                    } else {
                                        com.yunke.util.j.d("---搜索friendNickName正常");
                                        com.yunke.helper.accessibility.n.N0(v8_86);
                                        return;
                                    }
                                } else {
                                    com.yunke.util.j.d("---搜索friendRemark正常");
                                    com.yunke.helper.accessibility.n.N0(v1_31);
                                    return;
                                }
                            } else {
                                com.yunke.util.j.d("---搜索微信号正常");
                                com.yunke.helper.accessibility.n.N0(v1_29);
                                return;
                            }
                        }
                    }
                }
            } else {
                String v8_89 = com.yunke.helper.task.data.t0.c();
                if ((v8_89 == null) || (android.text.TextUtils.isEmpty(v8_89.trim()))) {
                    String v8_90 = com.yunke.helper.task.data.t0.b();
                    if ((v8_90 != null) && (!android.text.TextUtils.isEmpty(v8_90.trim()))) {
                        String v8_91 = this.d(v8_90);
                        if (v8_91 == null) {
                            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_BACK_PUSH);
                            String v8_94 = new StringBuilder();
                            v8_94.append("获取微信号成功：");
                            v8_94.append(com.yunke.helper.a0.n().o());
                            com.yunke.helper.task.TaskId.stop(v8_94.toString());
                        } else {
                            com.yunke.helper.accessibility.n.N0(v8_91);
                            com.yunke.helper.task.TaskId.stop();
                            this.m();
                            return;
                        }
                    }
                } else {
                    String v8_96 = this.f(v8_89);
                    if (v8_96 == null) {
                        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_BACK_PUSH);
                        String v8_99 = new StringBuilder();
                        v8_99.append("获取微信号成功：");
                        v8_99.append(com.yunke.helper.a0.n().o());
                        com.yunke.helper.task.TaskId.stop(v8_99.toString());
                    } else {
                        com.yunke.helper.accessibility.n.N0(v8_96);
                        com.yunke.helper.task.data.t0.e();
                        com.yunke.helper.task.TaskId.stop(0);
                        this.m();
                        return;
                    }
                }
                com.yunke.helper.task.TaskId.stop();
                return;
            }
        } else {
            if (com.yunke.helper.task.data.y0.T()) {
                com.yunke.helper.accessibility.n.L0();
            }
        }
        return;
    }
}
