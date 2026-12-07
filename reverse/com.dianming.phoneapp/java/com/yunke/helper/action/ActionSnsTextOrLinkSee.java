package com.yunke.helper.action;
public class ActionSnsTextOrLinkSee implements com.yunke.helper.action.Action {

    public ActionSnsTextOrLinkSee()
    {
        return;
    }

    private static void b()
    {
        com.yunke.util.j.c("wxz", "----backNext---");
        com.yunke.helper.accessibility.n.L0();
        com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.sns.ui.SnsUserUI");
        return;
    }

    public static void c(int p10)
    {
        com.yunke.helper.w0.h(2000);
        java.util.ArrayList v3_1 = new java.util.ArrayList();
        android.view.accessibility.AccessibilityNodeInfo v4_1 = com.yunke.helper.accessibility.n.I("android.widget.ListView");
        if (v4_1 != null) {
            int v5 = 0;
            while (v5 < v4_1.getChildCount()) {
                String v6_2 = new StringBuilder();
                v6_2.append("---index--");
                v6_2.append(v5);
                v6_2.append("----list.getChildCount()--");
                v6_2.append(v4_1.getChildCount());
                com.yunke.util.j.c("wxz", v6_2.toString());
                String v6_4 = v4_1.getChild(v5);
                if (v6_4 != null) {
                    String v7_4 = com.yunke.helper.accessibility.n.N(v6_4, com.yunke.helper.util.WechatUI.ID_SNS_COMMENTS);
                    String v8_1 = com.yunke.helper.accessibility.n.g0(v7_4).trim();
                    if ((v7_4 != null) && (!android.text.TextUtils.isEmpty(v8_1))) {
                        String v7_7 = new StringBuilder();
                        v7_7.append("---snsText--");
                        v7_7.append(v8_1);
                        com.yunke.util.j.c("wxz", v7_7.toString());
                        if (!v3_1.contains(v8_1)) {
                            com.yunke.util.j.c("wxz", "---当前没有重复，下一个--");
                            v3_1.add(v8_1);
                        } else {
                            com.yunke.helper.accessibility.n.N0(v6_4);
                            com.yunke.helper.w0.h(2000);
                            String v6_7 = com.yunke.helper.accessibility.n.C("android.widget.TextView", "删除");
                            if (v6_7 != null) {
                                com.yunke.util.j.c("wxz", "---点击删除--");
                                com.yunke.helper.accessibility.n.N0(v6_7);
                                com.yunke.helper.w0.h(2000);
                                v4_1.refresh();
                            }
                        }
                    }
                }
                v5++;
            }
            if (p10 > 1) {
                com.yunke.util.j.c("wxz", "---滑动超出上限，直接结束--");
                com.yunke.helper.task.TaskId.stop();
            } else {
                com.yunke.helper.accessibility.n.z0(v4_1);
                com.yunke.helper.w0.h(1300);
                com.yunke.util.j.c("wxz", "---可以滑动一次--");
                com.yunke.helper.action.ActionSnsTextOrLinkSee.c((p10 + 1));
            }
        }
        com.yunke.helper.task.TaskId.stop();
        return;
    }

    private void d(java.util.List p12, int p13, int p14)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("-----getSnsText-");
        v0_1.append(p13);
        com.yunke.util.j.c("wxz", v0_1.toString());
        String v0_2 = com.yunke.helper.accessibility.n.I("android.widget.ListView");
        if (v0_2 == null) {
            com.yunke.util.j.c("wxz", "-----getSnsText---listView=====null--");
            com.yunke.helper.w0.h(2000);
            com.yunke.helper.action.ActionSnsTextOrLinkSee.b();
            return;
        } else {
            com.yunke.util.j.c("wxz", "-----getSnsText---listView != null--");
            int v4_0 = 0;
            while (v4_0 < v0_2.getChildCount()) {
                String v5_10 = com.yunke.helper.accessibility.n.N(v0_2.getChild(v4_0), com.yunke.helper.util.WechatUI.ID_SNS_COMMENTS);
                String v6_2 = com.yunke.helper.accessibility.n.g0(v5_10).trim();
                if ((v5_10 != null) && (!android.text.TextUtils.isEmpty(v6_2))) {
                    String v5_2 = new StringBuilder();
                    v5_2.append("nodeInfosById.getText(): ");
                    v5_2.append(v6_2);
                    com.yunke.util.j.c("wxz", v5_2.toString());
                    String v5_4 = p12.iterator();
                    while (v5_4.hasNext()) {
                        String v7_3 = ((String) v5_4.next());
                        if (!v7_3.equals(v6_2)) {
                            if (((int) (com.yunke.helper.util.c.c(v7_3, v6_2) * 4636737291354636288)) > 80) {
                                v5_4.remove();
                                com.yunke.util.j.c("wxz", "-----getSnsText-iterator.remove()-11111");
                            }
                        } else {
                            v5_4.remove();
                            com.yunke.util.j.c("wxz", "-----getSnsText-iterator.remove()-0000");
                        }
                    }
                }
                v4_0++;
            }
            if ((p14 > 1) || (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI"))) {
                if (p13 >= 1) {
                    if (p12.isEmpty()) {
                        com.yunke.util.j.c("wxz", "-----getSnsText-虽然重试次数达到上限，但文本列表为空，说明全部发送成功");
                        com.yunke.helper.w0.h(2000);
                        com.yunke.helper.task.data.y0.r0(1);
                        com.yunke.helper.action.ActionSnsTextOrLinkSee.b();
                        return;
                    } else {
                        com.yunke.util.j.c("wxz", "-----getSnsText-重试三次都没成功，返回出去在进来");
                        java.util.Iterator v13_3 = p12.iterator();
                        while (v13_3.hasNext()) {
                            v13_3.next();
                        }
                        com.yunke.helper.task.data.y0.O0(p12);
                        com.yunke.helper.action.ActionSnsTextOrLinkSee.b();
                        com.yunke.util.j.c("wxz", "-----getSnsText-backabckacbak，触发");
                        return;
                    }
                } else {
                    String v0_4 = new StringBuilder();
                    v0_4.append("-----getSnsText---snsCount--");
                    v0_4.append(p13);
                    com.yunke.util.j.c("wxz", v0_4.toString());
                    if (p12.isEmpty()) {
                        com.yunke.util.j.c("wxz", "-----getSnsText-全部发送成功");
                        com.yunke.helper.task.data.y0.r0(1);
                        com.yunke.helper.w0.h(2000);
                        com.yunke.helper.action.ActionSnsTextOrLinkSee.b();
                        return;
                    } else {
                        java.util.Iterator v13_4 = (p13 + 1);
                        String v0_9 = new StringBuilder();
                        v0_9.append("-----getSnsText-发现还有未发送成功的");
                        v0_9.append(v13_4);
                        com.yunke.util.j.c("wxz", v0_9.toString());
                        this.e(p12, v13_4, p14);
                        return;
                    }
                }
            } else {
                com.yunke.helper.accessibility.n.z0(v0_2);
                com.yunke.helper.w0.h(1300);
                this.d(p12, p13, (p14 + 1));
                return;
            }
        }
    }

    private void e(java.util.List p7, int p8, int p9)
    {
        java.util.Iterator v0_1 = new StringBuilder();
        v0_1.append("-----setSnsText");
        v0_1.append(p8);
        com.yunke.util.j.c("wxz", v0_1.toString());
        java.util.Iterator v0_2 = p7.iterator();
        while (v0_2.hasNext()) {
            long v2_2 = ((String) v0_2.next());
            com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.I("android.widget.EditText"));
            com.yunke.helper.w0.h(1000);
            com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.I("android.widget.EditText"), v2_2);
            StringBuilder v3_3 = new StringBuilder();
            v3_3.append("-----setSnsText输入： ");
            v3_3.append(v2_2);
            com.yunke.util.j.c("wxz", v3_3.toString());
            com.yunke.helper.w0.h(500);
            com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_COMMENTS_INPUT_TEXT_SEND_PUSH));
            com.yunke.helper.w0.h(2000);
        }
        this.d(p7, p8, p9);
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p5)
    {
        com.yunke.helper.w0.h(2000);
        com.yunke.util.j.c("wxz", "-----ActionSnsTextOrLinkSee----");
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI")) {
            com.yunke.helper.a0.n().p().O(1);
            com.yunke.helper.w0.h(1000);
            if ((!com.yunke.helper.task.TaskId.assertTaskId(43)) && (!com.yunke.helper.task.TaskId.assertTaskId(35))) {
                if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_COMMENTS_PUSH) == null) {
                    com.yunke.helper.task.data.h0.p0(1);
                    if ("1".equals(com.yunke.helper.task.data.h0.G())) {
                        com.yunke.helper.task.data.h0.j();
                    }
                }
                com.yunke.helper.task.data.h0.l();
                com.yunke.helper.accessibility.n.L0();
                return;
            } else {
                if (!com.yunke.helper.task.data.y0.R()) {
                    boolean v5_12 = com.yunke.helper.task.data.y0.E();
                    String v2_2 = new StringBuilder();
                    v2_2.append("-----strings");
                    v2_2.append(v5_12.size());
                    com.yunke.util.j.c("wxz", v2_2.toString());
                    this.e(v5_12, 0, 0);
                    return;
                } else {
                    com.yunke.util.j.c("wxz", "-----去删除重复评论内容---");
                    com.yunke.helper.action.ActionSnsTextOrLinkSee.c(0);
                    return;
                }
            }
        } else {
            com.yunke.util.j.c("wxz", "-----ActionSnsTextOrLinkSee----当前界面不对返回---");
            return;
        }
    }
}
