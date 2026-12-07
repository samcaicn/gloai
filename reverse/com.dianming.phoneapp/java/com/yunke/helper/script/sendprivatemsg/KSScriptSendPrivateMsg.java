package com.yunke.helper.script.sendprivatemsg;
public final class KSScriptSendPrivateMsg {
    public static final com.yunke.helper.script.sendprivatemsg.KSScriptSendPrivateMsg a;
    private static String b;
    private static java.util.List c;
    private static java.util.List d;
    private static int e;
    public static final int f;

    static KSScriptSendPrivateMsg()
    {
        com.yunke.helper.script.sendprivatemsg.KSScriptSendPrivateMsg.a = new com.yunke.helper.script.sendprivatemsg.KSScriptSendPrivateMsg();
        com.yunke.helper.script.sendprivatemsg.KSScriptSendPrivateMsg.b = "";
        com.yunke.helper.script.sendprivatemsg.KSScriptSendPrivateMsg.c = new java.util.ArrayList();
        com.yunke.helper.script.sendprivatemsg.KSScriptSendPrivateMsg.d = new java.util.ArrayList();
        com.yunke.helper.script.sendprivatemsg.KSScriptSendPrivateMsg.f = 8;
        return;
    }

    private KSScriptSendPrivateMsg()
    {
        return;
    }

    private final boolean a()
    {
        if (!this.b()) {
            com.yunke.rpa.api.By v0_1 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.uni.UiObject v2_1 = v0_1.q("android.widget.EditText").w0(1).P(2000);
            if (v2_1 != null) {
                String v6_2 = ((String) com.yunke.helper.script.sendprivatemsg.KSScriptSendPrivateMsg.d.get(0));
                com.yunke.rpa.uni.UiObject v7_1 = com.yunke.helper.script.Script.a.n();
                long v8_1 = new StringBuilder();
                v8_1.append("查询内容");
                v8_1.append(v6_2);
                com.yunke.util.j.a(v7_1, v8_1.toString());
                v2_1.K0(v6_2, 0);
                v0_1.P0(2000);
                com.yunke.rpa.uni.UiObject v7_5 = v0_1.q("android.widget.TextView").n0("联系人").w0(1).P(2000);
                kotlin.Unit v11 = 0;
                if (v7_5 != null) {
                    com.yunke.rpa.uni.UiObject.s0(v7_5, 0, 0, 2, 0);
                    v0_1.P0(1000);
                }
                com.yunke.rpa.uni.UiObject v2_7 = v0_1.q("android.widget.TextView").n0(v6_2).w0(1).P(2000);
                if (v2_7 != null) {
                    com.yunke.rpa.uni.UiObject.s0(v2_7, 0, 0, 2, 0);
                    v0_1.P0(1000);
                    v11 = kotlin.Unit.INSTANCE;
                }
                if (v11 != null) {
                    return 1;
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean b()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = com.yunke.helper.script.sendprivatemsg.KSScriptSendPrivateMsg.e;
            if (v2_1 == null) {
                com.yunke.helper.script.sendprivatemsg.KSScriptSendPrivateMsg.e = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
            }
        }
        return v1;
    }

    private final boolean c(int p9)
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        v0_0.P0(2000);
        if (!this.b()) {
            int v3_2;
            int v1_2 = v0_0.q("androidx.viewpager.widget.ViewPager").w0(1).P(2000);
            String v2_1 = com.yunke.helper.script.Script.a.n();
            if (v1_2 != 0) {
                v3_2 = 0;
            } else {
                v3_2 = 1;
            }
            int v6_1 = new StringBuilder();
            v6_1.append("vpNode");
            v6_1.append(v3_2);
            com.yunke.util.j.a(v2_1, v6_1.toString());
            if (v1_2 != 0) {
                com.yunke.rpa.uni.UiObject v0_3 = v1_2.N(v0_0.q("androidx.recyclerview.widget.RecyclerView").w0(1));
                if (v0_3 != null) {
                    int v1_3 = v0_3.p();
                    if (v1_3 != 0) {
                        if (p9 > v1_3) {
                            p9 = v1_3;
                        }
                        int v1_1 = 0;
                        while (v1_1 < p9) {
                            String v2_3 = v0_3.o(v1_1);
                            if (v2_3 != null) {
                                int v3_9 = com.yunke.rpa.api.By.a;
                                String v2_4 = v2_3.N(v3_9.X("com.smile.gifmaker:id/media_pick_num_area").w0(1));
                                if (v2_4 != null) {
                                    v2_4.q0();
                                }
                                v3_9.P0(1000);
                                String v2_6 = com.yunke.helper.script.Script.a.n();
                                int v3_12 = new StringBuilder();
                                v3_12.append("----");
                                v3_12.append(v1_1);
                                com.yunke.util.j.a(v2_6, v3_12.toString());
                                v1_1++;
                            } else {
                                return 0;
                            }
                        }
                        int v6_2;
                        boolean v9_1 = com.yunke.rpa.api.By.a;
                        com.yunke.rpa.uni.UiObject v0_8 = v9_1.q("android.widget.Button").o0("发送").w0(1).P(3000);
                        int v3_6 = com.yunke.helper.script.Script.a.n();
                        if (v0_8 != null) {
                            v6_2 = 0;
                        } else {
                            v6_2 = 1;
                        }
                        com.yunke.util.j.a(v3_6, String.valueOf(v6_2));
                        if (v0_8 == null) {
                            com.yunke.rpa.api.By.h(v9_1, 0, 0, 2, 0);
                            com.yunke.rpa.api.By.h(v9_1, 0, 0, 2, 0);
                        } else {
                            v0_8.q0();
                            v9_1.P0(3000);
                            com.yunke.rpa.api.By.h(v9_1, 0, 0, 2, 0);
                        }
                        if (!this.b()) {
                            return 1;
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    private final java.util.List e(java.util.List p5)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            com.yunke.repository.db.model.MsgContent v1_0 = ((com.yunke.repository.db.model.MsgContent) v5_1.next());
            if ((!android.text.TextUtils.isEmpty(v1_0.getAnswer())) && (kotlin.jvm.internal.Intrinsics.areEqual(v1_0.getAnswerType(), "1"))) {
                v0_1.add(v1_0);
            }
        }
        return v0_1;
    }

    private final boolean f()
    {
        long v1_0 = 0;
        while (v1_0 < 5) {
            int v7;
            com.yunke.rpa.api.By v2_2 = com.yunke.rpa.api.By.a;
            int v4_4 = com.yunke.common.b.b();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "getSaveDownFile()");
            int v4_2 = v2_2.R0(v4_4).m("android.widget.TextView").P(1000);
            int v5_3 = com.yunke.helper.script.Script.a.n();
            long v6_0 = com.yunke.common.b.b();
            if (v4_2 != 0) {
                v7 = 0;
            } else {
                v7 = 1;
            }
            StringBuilder v8_1 = new StringBuilder();
            v8_1.append(v6_0);
            v8_1.append(v7);
            com.yunke.util.j.a(v5_3, v8_1.toString());
            if (v4_2 != 0) {
                v4_2.q0();
                long v1_1 = 1;
            } else {
                this.l();
                v2_2.P0(1500);
                v1_0++;
            }
            if (v1_1 == 0) {
                com.yunke.rpa.api.By v2_1 = com.yunke.rpa.api.By.a;
                com.yunke.rpa.api.By.h(v2_1, 0, 0, 2, 0);
                com.yunke.rpa.api.By.Q0(v2_1, 0, 1, 0);
            }
            return v1_1;
        }
        v1_1 = 0;
    }

    private final boolean h(String p6, com.yunke.repository.db.table.AggregateChatModel p7)
    {
        if (!this.b()) {
            if (com.yunke.helper.script.sendprivatemsg.KSScriptSendPrivateMsg.d.size() != 0) {
                if (this.a()) {
                    String v0_2 = com.yunke.helper.script.sendprivatemsg.KSScriptSendPrivateMsg.d;
                    v0_2.remove(v0_2.get(0));
                    String v0_3 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                    v0_3.a().f("准备查询好友");
                    if (!this.n(p6)) {
                        return 0;
                    } else {
                        v0_3.a().f("私信发送完成");
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "私信发送完成");
                        this.d(p7);
                        this.g(p7);
                        return 1;
                    }
                } else {
                    return 0;
                }
            } else {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有好友了");
                return 1;
            }
        } else {
            return 0;
        }
    }

    private final void i()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_2);
        v0_1.j(v2_1.toString());
        return;
    }

    private final void j()
    {
        com.blankj.utilcode.util.g1.c();
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        long v1_3 = com.yunke.rpa.api.By.M0(v0, 0, 0, 2, 0);
        String v2_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("列表滚动 scroll=");
        v3_1.append(v1_3);
        com.yunke.util.j.a(v2_2, v3_1.toString());
        v0.P0(1000);
        return;
    }

    private final void k()
    {
        com.blankj.utilcode.util.g1.c();
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        long v1_3 = com.yunke.rpa.api.By.K0(v0, 0, 0, 2, 0);
        String v2_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("列表滚动 scroll=");
        v3_1.append(v1_3);
        com.yunke.util.j.a(v2_2, v3_1.toString());
        v0.P0(1000);
        return;
    }

    private final void l()
    {
        com.yunke.rpa.api.By.M0(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
        return;
    }

    private final boolean m(String p13, java.util.List p14)
    {
        String v13_1 = new java.util.ArrayList();
        v13_1.addAll(p14);
        String v14_6 = com.yunke.helper.script.Script.a.n();
        String v0_4 = new StringBuilder();
        v0_4.append("发送内容");
        v0_4.append(v13_1);
        com.yunke.util.j.a(v14_6, v0_4.toString());
        while(true) {
            String v14_4 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.api.By.Q0(v14_4, 0, 1, 0);
            if (v13_1.size() != 0) {
                String v5_3 = ((com.yunke.repository.db.model.MsgContent) v13_1.get(0));
                v13_1.remove(v5_3);
                if (!android.text.TextUtils.isEmpty(v5_3.getAnswer())) {
                    String v9_0;
                    boolean v6_5 = v14_4.q("android.widget.EditText").w0(1).P(3000);
                    com.yunke.helper.script.Script v7_1 = com.yunke.helper.script.Script.a;
                    int v8_0 = v7_1.n();
                    if (!v6_5) {
                        v9_0 = 0;
                    } else {
                        v9_0 = 1;
                    }
                    String v10_1 = new StringBuilder();
                    v10_1.append("checkContacts eitNode =");
                    v10_1.append(v9_0);
                    v10_1.append(" ");
                    com.yunke.util.j.a(v8_0, v10_1.toString());
                    if (v6_5) {
                        v6_5.q0();
                        v14_4.P0(1000);
                        v6_5.K0(String.valueOf(v5_3.getAnswer()), 0);
                        v14_4.P0(1000);
                        com.yunke.rpa.api.By.h(v14_4, 0, 0, 2, 0);
                        v14_4.P0(1000);
                        String v5_11 = v14_4.X("com.smile.gifmaker:id/send_btn").m("android.widget.ImageView").r(1).w0(1).P(2000);
                        com.yunke.util.j.a(v7_1.n(), "checkContacts eitNode 777 ");
                        if (v5_11 != null) {
                            if (this.b()) {
                                break;
                            }
                            com.yunke.util.j.a(v7_1.n(), "checkContacts eitNode 888 ");
                            if ((!v5_11.isClickable()) || (!v5_11.isEnabled())) {
                                com.yunke.rpa.uni.UiObject.s0(v5_11, 0, 0, 2, 0);
                                com.yunke.util.j.a(v7_1.n(), "sendNode oldClicks=");
                            } else {
                                com.yunke.rpa.uni.UiObject.u(v5_11, 0, 0, 2, 0);
                                com.yunke.util.j.a(v7_1.n(), "sendNode click=");
                            }
                            com.yunke.rpa.api.By.Q0(v14_4, 0, 1, 0);
                        } else {
                            com.yunke.rpa.api.By.h(v14_4, 0, 0, 2, 0);
                            String v13_2 = v7_1.n();
                            String v14_2 = new StringBuilder();
                            v14_2.append("privateLetterSendNode =");
                            v14_2.append(0);
                            v14_2.append(" ");
                            com.yunke.util.j.a(v13_2, v14_2.toString());
                            return 0;
                        }
                    } else {
                        com.yunke.rpa.api.By.h(v14_4, 0, 0, 2, 0);
                        return 0;
                    }
                } else {
                    return 1;
                }
            } else {
                return 1;
            }
        }
        return 0;
    }

    private final boolean n(String p10)
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        v0.P0(1000);
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发送私信内容");
        long v1_1 = this.e(com.yunke.helper.script.sendprivatemsg.KSScriptSendPrivateMsg.c);
        int v2_2 = (com.yunke.helper.script.sendprivatemsg.KSScriptSendPrivateMsg.c.size() - v1_1.size());
        boolean v3_2 = com.yunke.helper.script.Script.a.n();
        long v4_1 = com.yunke.helper.script.sendprivatemsg.KSScriptSendPrivateMsg.c.size();
        int v5 = v1_1.size();
        int v6_1 = new StringBuilder();
        v6_1.append("size===");
        v6_1.append(v4_1);
        v6_1.append("---");
        v6_1.append(v5);
        com.yunke.util.j.a(v3_2, v6_1.toString());
        if ((v1_1.isEmpty()) || (this.m(p10, v1_1))) {
            if (v2_2 > 0) {
                if (this.o(p10, v2_2)) {
                    v0.P0(5000);
                } else {
                    return 0;
                }
            }
            com.yunke.rpa.api.By.h(v0, 0, 0, 2, 0);
            v0.P0(2000);
            return 1;
        } else {
            com.yunke.rpa.api.By.h(v0, 0, 0, 2, 0);
            v0.P0(2000);
            return 0;
        }
    }

    private final boolean o(String p13, int p14)
    {
        p13 = com.yunke.rpa.api.By.a;
        p13.P0(1000);
        String v3_0 = p13.X("com.smile.gifmaker:id/more_btn").w0(1).P(2000);
        if (v3_0 != null) {
            com.yunke.rpa.uni.UiObject.s0(v3_0, 0, 0, 2, 0);
            p13.P0(1000);
        }
        com.yunke.rpa.uni.UiObject v10_2 = p13.q("android.widget.TextView").n0("相册").P(2000);
        if (v10_2 == null) {
            int v2_3 = p13.X("com.smile.gifmaker:id/more_btn").w0(1).P(2000);
            if (v2_3 != 0) {
                int v2_7;
                com.yunke.rpa.uni.UiObject.s0(v2_3, 0, 0, 2, 0);
                p13.P0(1000);
                int v2_6 = p13.q("android.widget.TextView").n0("相册").P(2000);
                if (v2_6 == 0) {
                    v2_7 = 0;
                } else {
                    v2_6.q0();
                    v2_7 = kotlin.Unit.INSTANCE;
                }
                if (v2_7 == 0) {
                    return 0;
                }
            }
        } else {
            com.yunke.rpa.uni.UiObject.s0(v10_2, 0, 0, 2, 0);
        }
        p13.P0(1000);
        if (!this.c(p14)) {
            com.yunke.rpa.api.By.h(p13, 0, 0, 2, 0);
        }
        return 1;
    }

    public static synthetic boolean q(com.yunke.helper.script.sendprivatemsg.KSScriptSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AggregateChatModel p2, com.yunke.repository.db.table.AppInstanceModel p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.p(p1, p2, p3);
    }

    public static synthetic boolean s(com.yunke.helper.script.sendprivatemsg.KSScriptSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AggregateChatModel p2, com.yunke.repository.db.table.AppInstanceModel p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.r(p1, p2, p3);
    }

    private final boolean t()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入消息列表页");
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "正在进入消息列表页");
        com.yunke.rpa.api.By v0_4 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_4 = v0_4.q("android.widget.CheckedTextView").n0("消息").w0(1).P(1000);
        if (v1_4 != null) {
            v1_4.q0();
            v0_4.P0(1000);
            com.yunke.rpa.uni.UiObject v1_10 = v0_4.q("android.widget.ImageButton").v("查找").w0(1).P(2000);
            if (v1_10 == null) {
                v1_10 = v0_4.X("com.smile.gifmaker:id/search_btn").w0(1).P(1000);
                if (v1_10 == null) {
                    return 0;
                }
            }
            if ((!v1_10.isClickable()) || (!v1_10.isEnabled())) {
                com.yunke.rpa.uni.UiObject.s0(v1_10, 0, 0, 2, 0);
            } else {
                com.yunke.rpa.uni.UiObject.u(v1_10, 0, 0, 2, 0);
            }
            v0_4.P0(3000);
            return 1;
        } else {
            return 0;
        }
    }

    public final void d(com.yunke.repository.db.table.AggregateChatModel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "model");
        if (!android.text.TextUtils.isEmpty(p4.getId())) {
            android.app.Application v1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "mContext");
            String v4_1 = p4.getId();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1);
            com.yunke.helper.service.PrivateSendMessageUtil.a.a(v1, v4_1);
            return;
        } else {
            return;
        }
    }

    public final void g(com.yunke.repository.db.table.AggregateChatModel p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "model");
        if ((com.yunke.util.TaskAutoManager.a.k()) && (!android.text.TextUtils.isEmpty(p20.getLogId()))) {
            android.content.Intent v2_1 = new android.content.Intent();
            v2_1.putExtra("type", 66);
            com.yunke.common.net.entity.PostAutoTaskLogModel v4_2 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
            v4_2.setType("message_reply_kuaishou");
            v4_2.setId(p20.getLogId());
            v4_2.setAssId(p20.getLogId());
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil v5_5 = k3.d.A(System.currentTimeMillis());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "timestampToLocalizedDate…stem.currentTimeMillis())");
            v4_2.setStartTime(v5_5);
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil v5_6 = k3.d.A(System.currentTimeMillis());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_6, "timestampToLocalizedDate…stem.currentTimeMillis())");
            v4_2.setEndTime(v5_6);
            android.app.Application v0_1 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.q(p20);
            if (v0_1 != null) {
                v4_2.setCustomers(kotlin.collections.CollectionsKt.listOf(v0_1));
            }
            v2_1.putExtra("body", com.yunke.util.GsonUtils.a.d(v4_2));
            v2_1.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
            com.yunke.helper.UiApp.mContext.startService(v2_1);
        }
        return;
    }

    public final boolean p(String p6, com.yunke.repository.db.table.AggregateChatModel p7, com.yunke.repository.db.table.AppInstanceModel p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "taskConfig");
        if (p7 != null) {
            boolean v1_0;
            if (!android.text.TextUtils.isEmpty(p7.getCusNickName())) {
                v1_0 = p7.getCusNickName();
            } else {
                v1_0 = "";
            }
            if (!android.text.TextUtils.isEmpty(v1_0)) {
                com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_KS_SEND_MSG");
                com.yunke.helper.script.sendprivatemsg.KSScriptSendPrivateMsg.b = "";
                com.yunke.helper.script.sendprivatemsg.KSScriptSendPrivateMsg.c.clear();
                com.yunke.helper.script.sendprivatemsg.KSScriptSendPrivateMsg.d.clear();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
                com.yunke.helper.script.sendprivatemsg.KSScriptSendPrivateMsg.d.add(v1_0);
                if (!com.yunke.helper.script.sendprivatemsg.KSScriptSendPrivateMsg.d.isEmpty()) {
                    return this.r(p6, p7, p8);
                } else {
                    this.d(p7);
                    return 0;
                }
            } else {
                this.d(p7);
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final boolean r(String p6, com.yunke.repository.db.table.AggregateChatModel p7, com.yunke.repository.db.table.AppInstanceModel p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "taskConfig");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "model");
        this.i();
        String v0_3 = com.yunke.helper.script.Script.a;
        com.yunke.util.j.a(v0_3.n(), p6);
        String v1_0 = com.yunke.helper.service.PrivateSendMessageUtil.a.h(p7);
        if (v1_0 != null) {
            com.yunke.helper.script.sendprivatemsg.KSScriptSendPrivateMsg.c.addAll(v1_0);
        }
        if (!com.yunke.helper.script.sendprivatemsg.KSScriptSendPrivateMsg.c.isEmpty()) {
            if (com.blankj.utilcode.util.h.R("com.smile.gifmaker")) {
                if (!this.b()) {
                    com.yunke.helper.script.sendprivatemsg.KSScriptSendPrivateMsg.b = p7.getLogId();
                    if (!p8) {
                        com.yunke.helper.utils.AppUtils.a.s();
                    }
                    boolean v8_3 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                    v8_3.a().f("启动快手中...");
                    long v3_1 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "mContext");
                    String v1_9 = com.yunke.helper.utils.AppUtils.a.d(v3_1);
                    String v0_2 = v0_3.n();
                    long v3_3 = new StringBuilder();
                    v3_3.append("appVersion:");
                    v3_3.append(v1_9);
                    com.yunke.util.j.a(v0_2, v3_3.toString());
                    String v0_4 = v8_3.a();
                    long v3_6 = new StringBuilder();
                    v3_6.append("已装版本：快手V");
                    v3_6.append(v1_9);
                    v0_4.f(v3_6.toString());
                    com.yunke.helper.script.util.TiktokScriptUtil.a.h();
                    if (!this.b()) {
                        com.yunke.rpa.api.By.a.P0(3000);
                        if (!this.b()) {
                            if (com.yunke.helper.script.util.KSScriptUtil.a.g()) {
                                if (!this.b()) {
                                    v8_3.a().f("进入首页...");
                                    if (!this.b()) {
                                        if ((this.t()) || (this.t())) {
                                            if (!this.b()) {
                                                boolean v6_4 = this.h(p6, p7);
                                                if (!v6_4) {
                                                    this.u(p7);
                                                    return v6_4;
                                                } else {
                                                    this.d(p7);
                                                    return v6_4;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            this.u(p7);
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                v8_3.a().f("未找到主界面...");
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装快手");
                this.d(p7);
                return 0;
            }
        } else {
            this.d(p7);
            return 0;
        }
    }

    public final void u(com.yunke.repository.db.table.AggregateChatModel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "model");
        p4.setFailuresNumber((p4.getFailuresNumber() + 1));
        android.app.Application v1 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "mContext");
        com.yunke.helper.service.PrivateSendMessageUtil.a.k(v1, p4);
        return;
    }
}
