package com.yunke.helper.action;
public class ActionUserSnsUi implements com.yunke.helper.action.Action {

    public ActionUserSnsUi()
    {
        return;
    }

    private static void b()
    {
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.sns.ui.SnsUserUI")) {
            com.yunke.helper.accessibility.n.L0();
            com.yunke.helper.w0.h(500);
            com.yunke.helper.action.ActionUserSnsUi.b();
        }
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.ContactInfoUI")) {
            com.yunke.helper.accessibility.n.L0();
            com.yunke.helper.w0.h(500);
            com.yunke.helper.action.ActionUserSnsUi.b();
        }
        return;
    }

    public static void c(com.yunke.util.h p7)
    {
        if (com.yunke.helper.task.data.m0.l() > 0) {
            long v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_LIST_VIEW);
            if (v0_3 != 0) {
                p7.b = "";
                boolean v2_0 = 0;
                while (v2_0 < (v0_3.getChildCount() - 1)) {
                    String v3_2 = v0_3.getChild(v2_0);
                    if (v3_2 != null) {
                        com.yunke.helper.w0.h(200);
                        android.view.accessibility.AccessibilityNodeInfo v4_2 = com.yunke.helper.accessibility.n.N(v3_2, com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_DAY_TEXT);
                        String v5_1 = com.yunke.helper.accessibility.n.N(v3_2, com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_MONTH_TEXT);
                        android.view.accessibility.AccessibilityNodeInfo v4_3 = com.yunke.helper.accessibility.n.g0(v4_2);
                        String v5_2 = com.yunke.helper.accessibility.n.g0(v5_1);
                        if ((!android.text.TextUtils.isEmpty(v4_3)) && (!android.text.TextUtils.isEmpty(v5_2))) {
                            String v6_3 = new StringBuilder();
                            v6_3.append(v5_2);
                            v6_3.append(v4_3);
                            if (com.yunke.helper.action.ActionUserSnsUi.d(v6_3.toString())) {
                                com.yunke.util.j.d("---当前超出14天，删除这个人的数据，返回---");
                                com.yunke.helper.task.data.m0.e();
                                com.yunke.helper.w0.h(500);
                                com.yunke.helper.action.ActionUserSnsUi.b();
                                return;
                            }
                        }
                        android.view.accessibility.AccessibilityNodeInfo v4_7 = com.yunke.helper.accessibility.n.N(v3_2, com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_NOTE);
                        if (v4_7 == null) {
                            v4_7 = com.yunke.helper.accessibility.n.N(v3_2, com.yunke.helper.util.WechatUI.ID_USER_SNS_TEXT);
                        }
                        String v3_3 = com.yunke.helper.accessibility.n.g0(v4_7);
                        p7.b = v3_3;
                        if (!android.text.TextUtils.isEmpty(v3_3)) {
                            String v5_5 = new StringBuilder();
                            v5_5.append("----当前朋友圈内容---");
                            v5_5.append(v3_3);
                            com.yunke.util.j.d(v5_5.toString());
                            if (!com.yunke.helper.task.data.m0.s(v3_3)) {
                                com.yunke.util.j.d("--当前内容不存在--下一个");
                            } else {
                                com.yunke.helper.accessibility.n.N0(v4_7);
                                return;
                            }
                        }
                    }
                    v2_0++;
                }
                if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p7.c())) {
                    com.yunke.util.j.d("滑动到顶部，没有找到数据");
                    com.yunke.helper.action.ActionUserSnsUi.f(0);
                } else {
                    com.yunke.helper.accessibility.n.z0(v0_3);
                    com.yunke.helper.w0.h(1300);
                    com.yunke.helper.action.ActionUserSnsUi.c(p7);
                    return;
                }
            }
            return;
        } else {
            com.yunke.util.j.d("---当前总数没数据了，直接结束任务----");
            com.yunke.helper.accessibility.n.L0();
            com.yunke.helper.task.TaskId.stop();
            return;
        }
    }

    public static boolean d(String p6)
    {
        int v0_1 = new StringBuilder();
        v0_1.append("---当前日期---");
        v0_1.append(p6);
        com.yunke.util.j.d(v0_1.toString());
        int v0_7 = java.time.LocalDate.now();
        int v6_1 = p6.split("月");
        int v6_6 = ((int) java.time.temporal.ChronoUnit.DAYS.between(java.time.LocalDate.of(v0_7.getYear(), Integer.parseInt(v6_1[0]), Integer.parseInt(v6_1[1].replace("日", ""))), v0_7));
        int v0_3 = new StringBuilder();
        v0_3.append("---判断日期差是否超过14天--");
        v0_3.append(v6_6);
        com.yunke.util.j.d(v0_3.toString());
        if (v6_6 <= 14) {
            return 0;
        } else {
            return 1;
        }
    }

    private static void e()
    {
        String v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_LIST_VIEW);
        if (v0_2 == null) {
            com.yunke.helper.w0.h(3000);
            v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_LIST_VIEW);
        }
        if (v0_2 == null) {
            com.yunke.helper.w0.h(3000);
            v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_LIST_VIEW);
        }
        if (v0_2 == null) {
            com.yunke.helper.task.TaskId.stop("加载数据异常");
        }
        return;
    }

    private static void f(boolean p3)
    {
        if (com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("正在加载...").P(100) == null) {
            if (p3 != null) {
                com.yunke.helper.w0.h(300);
                com.yunke.helper.action.ActionUserSnsUi.c(new com.yunke.util.h());
                return;
            } else {
                com.yunke.util.j.d("真的滑不懂了---删除这个人的数据，直接去找下个人---");
                com.yunke.helper.task.data.m0.e();
                com.yunke.helper.action.ActionUserSnsUi.b();
                return;
            }
        } else {
            com.yunke.helper.w0.h(2000);
            com.yunke.helper.action.ActionUserSnsUi.f(1);
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        com.yunke.util.j.d("---到达好友朋友圈界面----");
        com.yunke.helper.w0.h(1000);
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.sns.ui.SnsUserUI")) {
            if (!com.yunke.helper.task.data.m0.y()) {
                com.yunke.util.j.d("----当前首次进来，去等待一下---");
                com.yunke.helper.w0.h(3000);
                com.yunke.helper.task.data.m0.I(1);
            }
            if (com.yunke.helper.task.data.m0.k() <= 0) {
                com.yunke.util.j.d("---这个人没数据了，删除一下--返回出去----");
                com.yunke.helper.task.data.m0.e();
                com.yunke.helper.action.ActionUserSnsUi.b();
                return;
            } else {
                com.yunke.util.j.d("---还有数据，接着找----");
                com.yunke.helper.action.ActionUserSnsUi.e();
                com.yunke.helper.a0.n().p().o("fl_window_task_cancel");
                com.yunke.helper.action.ActionUserSnsUi.c(new com.yunke.util.h());
                return;
            }
        } else {
            com.yunke.util.j.d("----进入错误---直接不管");
            return;
        }
    }
}
