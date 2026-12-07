package com.yunke.helper.action;
public class ActionChooseFriendsFromAllPeople implements com.yunke.helper.action.Action {

    public ActionChooseFriendsFromAllPeople()
    {
        return;
    }

    private void b()
    {
        String v0_0 = com.yunke.helper.task.data.o.h();
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("--ActionChooseFriendsFromAllPeople---labelName: ");
        v1_2.append(v0_0);
        com.yunke.util.j.c("分享小程序", v1_2.toString());
        if (android.text.TextUtils.isEmpty(v0_0)) {
            com.yunke.util.j.c("分享小程序", "--ActionChooseFriendsFromAllPeople--标签都选完了");
            if (com.yunke.helper.task.data.o.l() >= 0) {
                com.yunke.util.j.c("分享小程序", "--ActionChooseFriendsFromAllPeople--标签都选完了--1111");
                if (!com.yunke.helper.action.ActionChooseFriendsFromAllPeople.c()) {
                    com.yunke.util.j.c("分享小程序", "--ActionChooseFriendsFromAllPeople--标签都选完了--3333");
                    com.yunke.helper.accessibility.n.L0();
                    com.yunke.util.j.c("分享小程序", "--ActionChooseFriendsFromAllPeople--标签都选完了--4444");
                    com.yunke.helper.task.TaskId.stop();
                } else {
                    com.yunke.util.j.c("分享小程序", "--ActionChooseFriendsFromAllPeople--标签都选完了--2222");
                    com.yunke.helper.task.data.o.w();
                    return;
                }
            }
            return;
        } else {
            StringBuilder v1_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_LABLE);
            int v3_0 = 0;
            while ((v1_4 != null) && (v3_0 < v1_4.getChildCount())) {
                android.view.accessibility.AccessibilityNodeInfo v4_1 = v1_4.getChild(v3_0);
                if (!android.text.TextUtils.equals(v0_0, com.yunke.helper.accessibility.n.g0(v4_1))) {
                    v3_0++;
                } else {
                    StringBuilder v1_6 = new StringBuilder();
                    v1_6.append("--ActionChooseFriendsFromAllPeople--当前点击的标签--");
                    v1_6.append(v0_0);
                    com.yunke.util.j.c("分享小程序", v1_6.toString());
                    com.yunke.helper.accessibility.n.N0(v4_1);
                    return;
                }
            }
            com.yunke.helper.task.data.o.O();
            com.yunke.helper.w0.h(1000);
            this.b();
            return;
        }
    }

    private static boolean c()
    {
        int v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
        if ((v0_2 == 0) || (!v0_2.isEnabled())) {
            return 0;
        } else {
            com.yunke.helper.accessibility.n.N0(v0_2);
            return 1;
        }
    }

    private static boolean d(java.util.Set p0, String p1)
    {
        if (!p0.contains(p1)) {
            return 0;
        } else {
            return 1;
        }
    }

    public static void e(android.view.accessibility.AccessibilityNodeInfo p9, int p10, java.util.Set p11, String p12, int p13)
    {
        String v3_1;
        String v0_1 = new StringBuilder();
        v0_1.append("----scrollChoose-111--");
        int v1_0 = 0;
        if (p9 == null) {
            v3_1 = 0;
        } else {
            v3_1 = 1;
        }
        v0_1.append(v3_1);
        com.yunke.util.j.c("分享小程序", v0_1.toString());
        String v0_3 = "";
        while ((p9 != null) && (v1_0 < p9.getChildCount())) {
            boolean v5_16;
            String v0_4 = p9.getChild(v1_0);
            boolean v4_10 = com.yunke.helper.accessibility.n.N(v0_4, com.yunke.helper.util.WechatUI.ID_FRIEND_CHOOSE_BOX);
            if (!com.yunke.helper.util.g.j(com.yunke.helper.a0.n().p().a())) {
                v5_16 = com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD;
            } else {
                v5_16 = com.yunke.helper.util.WechatUI.ID_FROM_BOOK_FRIENG;
            }
            String v0_5 = com.yunke.helper.accessibility.n.N(v0_4, v5_16);
            com.yunke.helper.task.data.o.N(1);
            v0_3 = com.yunke.helper.accessibility.n.g0(v0_5);
            if ((!v4_10) || ((android.text.TextUtils.isEmpty(v0_3)) || (com.yunke.helper.task.data.o.e(v0_3)))) {
                if (p10 == 0) {
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                    return;
                }
            } else {
                boolean v5_1 = new StringBuilder();
                v5_1.append("---当前好友---");
                v5_1.append(v0_3);
                com.yunke.util.j.c("分享小程序", v5_1.toString());
                if (com.yunke.helper.task.data.o0.d()) {
                    com.yunke.helper.task.data.o0.a();
                    if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.o.j())) {
                        com.yunke.helper.accessibility.n.N0(v4_10);
                        com.yunke.util.j.c("分享小程序", "---click---333");
                        com.yunke.helper.w0.h(1000);
                        if (!com.yunke.helper.action.SayHelloMem.k()) {
                            com.yunke.helper.task.data.n.e();
                            p10--;
                        }
                    } else {
                        if (!"1".equals(com.yunke.helper.task.data.o.k())) {
                            if (("2".equals(com.yunke.helper.task.data.o.k())) && (!com.yunke.helper.action.ActionChooseFriendsFromAllPeople.d(p11, v0_3))) {
                                com.yunke.helper.accessibility.n.N0(v4_10);
                                com.yunke.util.j.c("分享小程序", "---click---222");
                                if (!com.yunke.helper.action.SayHelloMem.k()) {
                                    p10--;
                                    com.yunke.helper.task.data.n.e();
                                }
                                com.yunke.helper.w0.h(1000);
                            }
                        } else {
                            if (com.yunke.helper.action.ActionChooseFriendsFromAllPeople.d(p11, v0_3)) {
                                com.yunke.helper.accessibility.n.N0(v4_10);
                                if (!com.yunke.helper.action.SayHelloMem.k()) {
                                    com.yunke.util.j.c("分享小程序", "---click---111");
                                    p10--;
                                    com.yunke.helper.task.data.n.e();
                                }
                                com.yunke.helper.w0.h(1000);
                            }
                        }
                    }
                    com.yunke.helper.task.data.o.a(v0_3);
                } else {
                    com.yunke.util.j.c("分享小程序", "---未到位置放弃选择---");
                    com.yunke.helper.task.data.o.a(v0_3);
                }
            }
            v1_0++;
        }
        if (p10 != 0) {
            int v1_3 = new StringBuilder();
            v1_3.append("--ActionChooseFriendsFromAllPeople--count != 0-----");
            v1_3.append(p10);
            com.yunke.util.j.c("分享小程序", v1_3.toString());
            if (p13 >= 3) {
                com.yunke.util.j.c("分享小程序", "--ActionChooseFriendsFromAllPeople-hhh---111");
                if (com.yunke.helper.action.SayHelloMem.k()) {
                    com.yunke.util.j.c("分享小程序", "--ActionChooseFriendsFromAllPeople-hhh---555");
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                    com.yunke.helper.task.data.o.E();
                } else {
                    if (com.yunke.helper.action.ActionChooseFriendsFromAllPeople.c()) {
                        com.yunke.util.j.c("分享小程序", "--ActionChooseFriendsFromAllPeople-hhh---444");
                        com.yunke.helper.task.data.o.E();
                        return;
                    } else {
                        com.yunke.util.j.c("分享小程序", "--ActionChooseFriendsFromAllPeople-hhh---333");
                        com.yunke.helper.accessibility.n.L0();
                        com.yunke.helper.task.data.o0.K(1);
                        com.yunke.helper.task.TaskId.stop();
                        return;
                    }
                }
            } else {
                if (v0_3.equals(p12)) {
                    p13++;
                }
                com.yunke.helper.accessibility.n.z0(p9);
                com.yunke.helper.w0.h(1500);
                com.yunke.util.j.c("分享小程序", "--ActionChooseFriendsFromAllPeople-perform_scroll_forward");
                com.yunke.helper.w0.g();
                String v9_11 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND);
                if (v9_11 == null) {
                    v9_11 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MORE_FRIEND_LIST);
                }
                com.yunke.helper.action.ActionChooseFriendsFromAllPeople.e(v9_11, p10, p11, v0_3, p13);
                return;
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p8)
    {
        com.yunke.helper.w0.h(1000);
        com.yunke.util.j.c("分享小程序", "--ActionChooseFriendsFromAllPeople--");
        if ((com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.contact.SelectContactUI")) || (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.contact.select.MvvmSelectContactUI"))) {
            if ((android.text.TextUtils.isEmpty(com.yunke.helper.task.data.o.j())) || ((!"1".equals(com.yunke.helper.task.data.o.k())) || (!com.yunke.helper.task.TaskId.assertTaskId(53)))) {
                com.yunke.util.j.c("分享小程序", "--ActionChooseFriendsFromAllPeople--6666");
                if (!com.yunke.helper.task.data.o.z()) {
                    if (((!com.yunke.helper.task.TaskId.assertTaskId(60)) && ((!com.yunke.helper.task.TaskId.assertTaskId(61)) && (!com.yunke.helper.task.TaskId.assertTaskId(104)))) || (com.yunke.helper.task.data.o.z())) {
                        String v8_37 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND);
                        if (v8_37 == null) {
                            v8_37 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MORE_FRIEND_LIST);
                        }
                        java.util.HashSet v0_3 = new java.util.HashSet();
                        if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.o.j())) {
                            int v1_6 = new java.util.ArrayList(java.util.Arrays.asList(com.yunke.helper.task.data.o.j().split(",")));
                            java.util.Iterator v4_5 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
                            if (!android.text.TextUtils.isEmpty(v4_5)) {
                                java.util.Iterator v4_7 = ((java.util.List) new com.google.gson.Gson().fromJson(v4_5, new com.yunke.helper.action.ActionChooseFriendsFromAllPeople$1(this).getType()));
                                if (v4_7.size() > 0) {
                                    java.util.Iterator v4_8 = v4_7.iterator();
                                    while (v4_8.hasNext()) {
                                        java.util.Set v5_1 = ((com.yunke.helper.task.data.LabelEntity) v4_8.next());
                                        if (v1_6.contains(v5_1.getLabelName())) {
                                            v0_3.addAll(v5_1.getLabelFriends());
                                        }
                                    }
                                }
                            }
                        }
                        com.yunke.helper.w0.h(((long) (com.yunke.helper.action.SayHelloMem.r() * 1000)));
                        com.yunke.helper.action.ActionChooseFriendsFromAllPeople.e(v8_37, 9, v0_3, "", 0);
                        return;
                    } else {
                        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_CHOOSE_ONE_GROUP);
                        return;
                    }
                } else {
                    if (!com.yunke.helper.action.ActionChooseFriendsFromAllPeople.c()) {
                        com.yunke.util.j.c("ActionChooseFriendsFromAllPeople", "保存按钮点击失败--111");
                        com.yunke.helper.accessibility.n.L0();
                        com.yunke.helper.task.TaskId.stop();
                    }
                    return;
                }
            } else {
                com.yunke.util.j.c("分享小程序", "--ActionChooseFriendsFromAllPeople--1111");
                if (com.yunke.helper.task.data.o.l() < 9) {
                    com.yunke.util.j.c("分享小程序", "--ActionChooseFriendsFromAllPeople--4444");
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_RECIPIENT_TEXT_BOX);
                    com.yunke.helper.w0.i();
                    String v8_9 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_LABLE);
                    if (v8_9 == null) {
                        com.yunke.helper.w0.h(1500);
                        v8_9 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_LABLE);
                    }
                    if ((v8_9 == null) || (v8_9.getChildCount() > 0)) {
                        this.b();
                    } else {
                        com.yunke.helper.task.TaskId.stop("根据微信改版，请至少存在两行标签");
                        return;
                    }
                } else {
                    com.yunke.util.j.c("分享小程序", "--ActionChooseFriendsFromAllPeople--2222");
                    if (!com.yunke.helper.action.ActionChooseFriendsFromAllPeople.c()) {
                        com.yunke.util.j.c("ActionChooseFriendsFromAllPeople", "保存按钮点击失败");
                        com.yunke.helper.task.TaskId.stop();
                    } else {
                        com.yunke.util.j.c("分享小程序", "--ActionChooseFriendsFromAllPeople--3333");
                        com.yunke.helper.task.data.o.w();
                    }
                }
                com.yunke.util.j.c("分享小程序", "--ActionChooseFriendsFromAllPeople--5555");
                return;
            }
        } else {
            com.yunke.util.j.c("分享小程序", "--ActionChooseFriendsFromAllPeople--当前重复进入，直接return--");
            return;
        }
    }
}
