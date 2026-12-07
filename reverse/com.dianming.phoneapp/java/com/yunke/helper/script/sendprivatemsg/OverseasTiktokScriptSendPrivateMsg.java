package com.yunke.helper.script.sendprivatemsg;
public final class OverseasTiktokScriptSendPrivateMsg {
    public static final com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg a;
    private static String b;
    private static java.util.List c;
    private static java.util.List d;
    private static final java.util.List e;
    private static volatile boolean f;
    private static java.util.concurrent.Future g;
    private static java.util.concurrent.ScheduledExecutorService h;
    private static int i;
    public static final int j;

    static OverseasTiktokScriptSendPrivateMsg()
    {
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.a = new com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg();
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.b = "";
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.c = new java.util.ArrayList();
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.d = new java.util.ArrayList();
        String v3 = "拒绝";
        String v5 = "暂不公开";
        String v7 = "以后再说";
        String v9 = "知道了";
        String v11 = "仅在使用该应用时允许";
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.e = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"同意", "本次使用允许"}));
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.j = 8;
        return;
    }

    private OverseasTiktokScriptSendPrivateMsg()
    {
        return;
    }

    private final boolean A()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入收件箱列表页");
        com.yunke.rpa.api.By v2 = com.yunke.rpa.api.By.a;
        int v0_2 = v2.z("收件箱").m("android.widget.FrameLayout").P(200);
        if (v0_2 == 0) {
            v0_2 = v2.z("Inbox").m("android.widget.FrameLayout").P(200);
        }
        if (v0_2 != 0) {
            kotlin.Unit v4_0 = 0;
            com.yunke.rpa.uni.UiObject.s0(v0_2, 0, 0, 2, 0);
            v2.P0(1000);
            int v0_8 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.a.f(kotlin.collections.CollectionsKt.listOf(new String[] {"Inbox page", "收件箱页面"})), "android.widget.TextView");
            if (v0_8 != 0) {
                com.yunke.rpa.api.By.t0(v2, (com.blankj.utilcode.util.g1.i() - ((v0_8.l().right - v0_8.l().left) / 2)), (v0_8.l().top + ((v0_8.l().bottom - v0_8.l().top) / 2)), 0, 0, 8, 0);
                v4_0 = kotlin.Unit.INSTANCE;
            }
            if (v4_0 != null) {
                return 1;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static synthetic void a()
    {
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.e();
        return;
    }

    private final boolean b()
    {
        if (!this.c()) {
            com.yunke.rpa.api.By v0_1 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.uni.UiObject v2_1 = v0_1.q("android.widget.EditText").w0(1).P(2000);
            if (v2_1 != null) {
                String v6_2 = ((String) com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.d.get(0));
                String v7_1 = com.yunke.helper.script.Script.a.n();
                String v8_1 = new StringBuilder();
                v8_1.append("查询内容");
                v8_1.append(v6_2);
                com.yunke.util.j.a(v7_1, v8_1.toString());
                v2_1.K0(v6_2, 0);
                v0_1.P0(2000);
                return 1;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean c()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.i;
            if (v2_1 == null) {
                com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.i = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
            }
        }
        return v1;
    }

    private final void d()
    {
        int v0_1;
        int v0_0 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.h;
        if (v0_0 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.submit(new com.yunke.helper.script.sendprivatemsg.b());
        }
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.g = v0_1;
        return;
    }

    private static final void e()
    {
        while ((!com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.f) && ((!com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.a.c()) && (!com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.f))) {
            java.util.Iterator v0_1 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.e.iterator();
            while (v0_1.hasNext()) {
                String v2_0 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.a;
                if ((!v2_0.c()) && (!com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.f)) {
                    try {
                        String v1_3 = v2_0.h(((String) v0_1.next()));
                    } catch (Exception) {
                        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.a.z();
                    }
                    if (v1_3 != null) {
                        com.yunke.rpa.uni.UiObject.u(v1_3, 0, 0, 2, 0);
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------关闭弹窗");
                        Thread.sleep(50);
                    }
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------弹窗循环");
                }
            }
        }
        return;
    }

    private final boolean f(int p14)
    {
        int v11;
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        v0_0.P0(2000);
        String v3_0 = v0_0.q("TextView").n0("所有照片").P(1000);
        com.yunke.helper.script.Script v7 = com.yunke.helper.script.Script.a;
        int v8_0 = v7.n();
        if (v3_0 == null) {
            v11 = 0;
        } else {
            v11 = 1;
        }
        StringBuilder v12_1 = new StringBuilder();
        v12_1.append("所有照片");
        v12_1.append(v11);
        com.yunke.util.j.a(v8_0, v12_1.toString());
        if (v3_0 != null) {
            com.yunke.rpa.uni.UiObject.s0(v3_0, 0, 0, 2, 0);
            v0_0.P0(2000);
            this.k();
            v0_0.P0(1000);
        }
        if (!this.c()) {
            String v3_5;
            int v1_2 = v0_0.q("androidx.viewpager.widget.ViewPager").P(2000);
            com.yunke.rpa.uni.UiObject v2_1 = v7.n();
            if (v1_2 != 0) {
                v3_5 = 0;
            } else {
                v3_5 = 1;
            }
            String v5_1 = new StringBuilder();
            v5_1.append("vpNode");
            v5_1.append(v3_5);
            com.yunke.util.j.a(v2_1, v5_1.toString());
            if (v1_2 != 0) {
                com.yunke.rpa.uni.UiObject v0_2 = v1_2.N(v0_0.q("androidx.recyclerview.widget.RecyclerView"));
                if (v0_2 != null) {
                    int v1_3 = v7.n();
                    com.yunke.rpa.uni.UiObject v2_4 = new StringBuilder();
                    v2_4.append("recyclerView");
                    v2_4.append(0);
                    com.yunke.util.j.a(v1_3, v2_4.toString());
                    int v1_4 = v0_2.p();
                    if (v1_4 != 0) {
                        if (p14 > v1_4) {
                            p14 = v1_4;
                        }
                        int v1_1 = 0;
                        while (v1_1 < p14) {
                            com.yunke.rpa.uni.UiObject v2_0 = v0_2.o(v1_1);
                            if (v2_0 != null) {
                                com.yunke.rpa.uni.UiObject.s0(v2_0, 0, 0, 2, 0);
                                v1_1++;
                            } else {
                                return 0;
                            }
                        }
                        String v5_3;
                        boolean v14_2 = com.yunke.rpa.api.By.a;
                        com.yunke.rpa.uni.UiObject v0_6 = v14_2.q("android.widget.Button").n0("发送").P(3000);
                        String v3_11 = com.yunke.helper.script.Script.a.n();
                        if (v0_6 != null) {
                            v5_3 = 0;
                        } else {
                            v5_3 = 1;
                        }
                        com.yunke.util.j.a(v3_11, String.valueOf(v5_3));
                        if (v0_6 == null) {
                            com.yunke.rpa.api.By.h(v14_2, 0, 0, 2, 0);
                            com.yunke.rpa.api.By.h(v14_2, 0, 0, 2, 0);
                        } else {
                            com.yunke.rpa.uni.UiObject.s0(v0_6, 0, 0, 2, 0);
                            v14_2.P0(3000);
                            com.yunke.rpa.api.By.h(v14_2, 0, 0, 2, 0);
                        }
                        if (!this.c()) {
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

    private final com.yunke.rpa.uni.UiObject h(String p8)
    {
        try {
            com.yunke.rpa.api.By v3 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.uni.UiObject v4_0 = v3.q("Button").n0(p8).P(50);
        } catch (Exception) {
            return 0;
        }
        if (v4_0 != null) {
            return v4_0;
        } else {
            int v1_3 = v3.q("Button").v(p8).P(50);
            if (v1_3 == 0) {
                v1_3 = v3.q("TextView").n0(p8).P(50);
                if (v1_3 == 0) {
                    int v0_3 = v3.q("TextView").v(p8).P(50);
                    if (v0_3 != 0) {
                        return v0_3;
                    } else {
                        com.yunke.rpa.uni.UiObject v8_2 = v3.q("ImageView").v(p8).P(50);
                        if ((v8_2 == null) || ((v8_2.l().left <= 100) || (v8_2.l().top <= 100))) {
                            return 0;
                        } else {
                            return v8_2;
                        }
                    }
                }
            }
            return v1_3;
        }
    }

    private final com.yunke.repository.model.TiktokSendActionModel i()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面...");
        com.yunke.repository.model.TiktokSendActionModel v2_0 = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
        com.yunke.rpa.api.By v0_1 = com.yunke.rpa.api.By.a;
        String v1_6 = v0_1.R0("我").v("我，按钮").d0("com.zhiliaoapp.musically").m("TextView").P(200);
        String v6_1 = 0;
        if (v1_6 != null) {
            com.yunke.rpa.uni.UiObject.s0(v1_6, 0, 0, 2, 0);
        }
        com.yunke.rpa.uni.UiObject v9_1;
        v0_1.P0(1000);
        String v1_10 = v0_1.q("TextView").r0("抖音号：").P(200);
        String v4_2 = "";
        if (v1_10 == null) {
            v9_1 = "";
        } else {
            String v1_11 = v1_10.getText();
            if (v1_11 == null) {
            } else {
                String v1_12 = v1_11.toString();
                if (v1_12 == null) {
                } else {
                    String v1_14 = kotlin.text.StringsKt.trim(v1_12).toString();
                    if (v1_14 != null) {
                        v9_1 = v1_14;
                    }
                }
            }
        }
        String v1_18 = ((String) kotlin.collections.CollectionsKt.lastOrNull(kotlin.text.StringsKt.split$default(v9_1, new String[] {"："}), 0, 0, 6, 0)));
        if (v1_18 != null) {
            String v1_19 = v1_18.toString();
            if (v1_19 != null) {
                v4_2 = v1_19;
            }
        }
        String v1_25;
        v2_0.setId(v4_2);
        String v1_23 = v0_1.q("ImageView").v("切换账号").P(500);
        if (v1_23 == null) {
            v1_25 = 0;
        } else {
            String v1_24 = v1_23.u0();
            if (v1_24 == null) {
            } else {
                v1_25 = v1_24.N(v0_1.q("TextView"));
            }
        }
        if (v1_25 != null) {
            v6_1 = v1_25.getText();
        }
        v2_0.setName(String.valueOf(v6_1));
        String v1_0 = com.yunke.helper.script.Script.a.n();
        String v3_0 = v2_0.getId();
        String v4_0 = v2_0.getName();
        StringBuilder v5_2 = new StringBuilder();
        v5_2.append("抖音---------id");
        v5_2.append(v3_0);
        v5_2.append("-----name");
        v5_2.append(v4_0);
        com.yunke.util.j.a(v1_0, v5_2.toString());
        v0_1.P0(1000);
        return v2_0;
    }

    private final java.util.List j(java.util.List p5)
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

    private final boolean k()
    {
        long v1_0 = 0;
        while (v1_0 < 5) {
            int v7;
            com.yunke.rpa.api.By v2_2 = com.yunke.rpa.api.By.a;
            int v4_4 = com.yunke.common.b.b();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "getSaveDownFile()");
            int v4_2 = v2_2.R0(v4_4).m("TextView").P(1000);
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
                this.q();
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

    private final boolean m(String p10, com.yunke.repository.db.table.AggregateChatModel p11)
    {
        if (!this.c()) {
            if (com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.d.size() != 0) {
                String v0_2 = ((String) com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.d.get(0));
                if (this.b()) {
                    com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.d.remove(v0_2);
                    int v3_5 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
                    if ((v3_5 != 0) && (!v3_5.isEmpty())) {
                        int v3_7 = ((com.yunke.rpa.uni.UiObject) v3_5.get(0));
                        int v4_3 = v3_7.p();
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备查询好友");
                        int v5_2 = 0;
                        while (v5_2 < v4_3) {
                            if (!this.c()) {
                                int v6_2 = v3_7.o(v5_2);
                                if (v6_2 != 0) {
                                    int v6_3 = v6_2.N(com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(v0_2).w0(1));
                                    if (v6_3 != 0) {
                                        if ((!v6_3.isClickable()) || (!v6_3.isEnabled())) {
                                            com.yunke.rpa.uni.UiObject.s0(v6_3, 0, 0, 2, 0);
                                        } else {
                                            com.yunke.rpa.uni.UiObject.u(v6_3, 0, 0, 2, 0);
                                        }
                                        if (!this.c()) {
                                            if (!this.s(p10)) {
                                                break;
                                            }
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("私信发送完成");
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "私信发送完成");
                                            this.g(p11);
                                            this.l(p11);
                                            return 1;
                                        } else {
                                            return 0;
                                        }
                                    } else {
                                        if (v5_2 == (v4_3 - 1)) {
                                            break;
                                        }
                                    }
                                }
                                v5_2++;
                            } else {
                                return 0;
                            }
                        }
                    }
                    return 0;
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

    private final void n()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_2);
        v0_1.j(v2_1.toString());
        return;
    }

    private final void o()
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

    private final void p()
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

    private final void q()
    {
        com.yunke.rpa.api.By.M0(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
        return;
    }

    private final boolean r(String p17, java.util.List p18)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        v0_1.addAll(p18);
        int v1_5 = com.yunke.helper.script.Script.a.n();
        int v2_7 = new StringBuilder();
        v2_7.append("发送内容");
        v2_7.append(v0_1);
        com.yunke.util.j.a(v1_5, v2_7.toString());
        do {
            com.yunke.rpa.api.By v3_0 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.api.By.Q0(v3_0, 0, 1, 0);
            if (v0_1.size() != 0) {
                int v7_2 = ((com.yunke.repository.db.model.MsgContent) v0_1.get(0));
                v0_1.remove(v7_2);
                if (!android.text.TextUtils.isEmpty(v7_2.getAnswer())) {
                    com.yunke.rpa.uni.UiObject v13_0;
                    int v9_3 = v3_0.q("android.widget.EditText").w0(1).P(3000);
                    int v12_1 = com.yunke.helper.script.Script.a.n();
                    if (v9_3 == 0) {
                        v13_0 = 0;
                    } else {
                        v13_0 = 1;
                    }
                    String v14_1 = new StringBuilder();
                    v14_1.append("checkContacts eitNode =");
                    v14_1.append(v13_0);
                    v14_1.append(" ");
                    com.yunke.util.j.a(v12_1, v14_1.toString());
                    if (v9_3 != 0) {
                        com.yunke.rpa.uni.UiObject.s0(v9_3, 0, 0, 2, 0);
                        v3_0.P0(1000);
                        v9_3.K0(String.valueOf(v7_2.getAnswer()), 0);
                        v3_0.P0(1000);
                        com.yunke.rpa.api.By.h(v3_0, 0, 0, 2, 0);
                        v3_0.P0(1000);
                        int v9_4 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.a;
                        com.yunke.rpa.uni.UiObject v13_7 = v9_4.f(kotlin.collections.CollectionsKt.listOf(new String[] {"发送", "Send"})), "android.widget.ImageView");
                        if (v13_7 == null) {
                            int v1_9 = v3_0.q("android.widget.EditText").o0(String.valueOf(v7_2.getAnswer())).w0(1).P(3000);
                            if (v1_9 != 0) {
                                int v2_0 = v9_4.f(kotlin.collections.CollectionsKt.listOf(new String[] {"查看更多", "More"})), "android.widget.ImageView");
                            }
                        } else {
                            com.yunke.rpa.uni.UiObject.s0(v13_7, 0, 0, 2, 0);
                            com.yunke.rpa.api.By.Q0(v3_0, 0, 1, 0);
                        }
                    } else {
                        com.yunke.rpa.api.By.h(v3_0, 0, 0, 2, 0);
                        return 0;
                    }
                } else {
                    return 1;
                }
            } else {
                return 1;
            }
        } while(v2_0 == 0);
        com.yunke.rpa.api.By.t0(v3_0, (com.blankj.utilcode.util.g1.i() - ((v2_0.l().right - v2_0.l().left) / 2)), (((v1_9.l().bottom - v1_9.l().top) / 2) + v1_9.l().top), 0, 0, 8, 0);
    }

    private final boolean s(String p8)
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        v0.P0(1000);
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发送私信内容");
        int v1_1 = this.j(com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.c);
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.c.size();
        v1_1.size();
        int v2_2 = com.yunke.helper.script.Script.a.n();
        long v3_1 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.c.size();
        int v4 = v1_1.size();
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("size===");
        v5_1.append(v3_1);
        v5_1.append("---");
        v5_1.append(v4);
        com.yunke.util.j.a(v2_2, v5_1.toString());
        if ((v1_1.isEmpty()) || (this.r(p8, v1_1))) {
            v0.f();
            v0.P0(2000);
            return 1;
        } else {
            com.yunke.rpa.api.By.h(v0, 0, 0, 2, 0);
            v0.P0(2000);
            return 0;
        }
    }

    private final boolean t(String p8, int p9)
    {
        int v8_0 = com.yunke.rpa.api.By.a;
        if (v8_0.q("android.widget.Button").v("关闭面板").P(2000) == null) {
            com.yunke.rpa.uni.UiObject v0_3 = v8_0.q("android.widget.Button").v("更多面板").P(2000);
            if (v0_3 != null) {
                com.yunke.rpa.uni.UiObject.s0(v0_3, 0, 0, 2, 0);
            } else {
                return 0;
            }
        }
        com.yunke.rpa.uni.UiObject v0_7 = v8_0.q("android.widget.TextView").n0("相册").P(2000);
        if (v0_7 != null) {
            com.yunke.rpa.uni.UiObject.s0(v0_7, 0, 0, 2, 0);
            if (!this.f(p9)) {
                com.yunke.rpa.api.By.h(v8_0, 0, 0, 2, 0);
            }
            return 1;
        } else {
            return 0;
        }
    }

    private final void u()
    {
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.f = 0;
        if (com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.h == null) {
            com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.h = java.util.concurrent.Executors.newSingleThreadScheduledExecutor();
        }
        this.d();
        return;
    }

    public static synthetic boolean w(com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AggregateChatModel p2, com.yunke.repository.db.table.AppInstanceModel p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.v(p1, p2, p3);
    }

    public static synthetic boolean y(com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AggregateChatModel p2, com.yunke.repository.db.table.AppInstanceModel p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.x(p1, p2, p3);
    }

    private final void z()
    {
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.f = 1;
        String v1_1 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.h;
        if (v1_1 != null) {
            v1_1.shutdownNow();
        }
        com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.h = 0;
        String v1_3 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.g;
        if (v1_3 != null) {
            v1_3.cancel(1);
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------停止弹窗");
        return;
    }

    public final void B(com.yunke.repository.db.table.AggregateChatModel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "model");
        p4.setFailuresNumber((p4.getFailuresNumber() + 1));
        android.app.Application v1 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "mContext");
        com.yunke.helper.service.PrivateSendMessageUtil.a.k(v1, p4);
        return;
    }

    public final void g(com.yunke.repository.db.table.AggregateChatModel p4)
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

    public final void l(com.yunke.repository.db.table.AggregateChatModel p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "model");
        if ((com.yunke.util.TaskAutoManager.a.k()) && (!android.text.TextUtils.isEmpty(p20.getLogId()))) {
            android.content.Intent v2_1 = new android.content.Intent();
            v2_1.putExtra("type", 66);
            com.yunke.common.net.entity.PostAutoTaskLogModel v4_2 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
            v4_2.setType("message_reply_tiktok_international");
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

    public final boolean v(String p5, com.yunke.repository.db.table.AggregateChatModel p6, com.yunke.repository.db.table.AppInstanceModel p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "taskConfig");
        if (p6 != null) {
            boolean v1_0;
            if (!android.text.TextUtils.isEmpty(p6.getCusWxId())) {
                v1_0 = p6.getCusWxId();
            } else {
                v1_0 = p6.getCusNickName();
            }
            if (!android.text.TextUtils.isEmpty(v1_0)) {
                com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_TIKTOK_OVERSEAS_SEND_MSG");
                com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.b = "";
                com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.c.clear();
                com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.d.clear();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
                com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.d.add(v1_0);
                if (!com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.d.isEmpty()) {
                    return this.x(p5, p6, p7);
                } else {
                    this.g(p6);
                    return 0;
                }
            } else {
                this.g(p6);
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final boolean x(String p7, com.yunke.repository.db.table.AggregateChatModel p8, com.yunke.repository.db.table.AppInstanceModel p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "taskConfig");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "model");
        this.n();
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), p7);
        String v0_1 = com.yunke.helper.service.PrivateSendMessageUtil.a.h(p8);
        if (v0_1 != null) {
            com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.c.addAll(v0_1);
        }
        if (!com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.c.isEmpty()) {
            if (com.blankj.utilcode.util.h.R("com.zhiliaoapp.musically")) {
                if (!this.c()) {
                    com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptSendPrivateMsg.b = p8.getLogId();
                    if (!p9) {
                        com.yunke.helper.utils.AppUtils.a.t();
                    }
                    String v0_10 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                    v0_10.a().f("启动Tiktok中...");
                    long v3_1 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "mContext");
                    com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg v2_2 = com.yunke.helper.utils.AppUtils.a.e(v3_1);
                    StringBuilder v4_2 = new StringBuilder();
                    v4_2.append("appVersion:");
                    v4_2.append(v2_2);
                    com.yunke.util.LogUtils.a.c(v4_2.toString());
                    long v3_3 = v0_10.a();
                    StringBuilder v4_5 = new StringBuilder();
                    v4_5.append("已装版本：ToktokV");
                    v4_5.append(v2_2);
                    v3_3.f(v4_5.toString());
                    com.yunke.helper.script.util.TiktokScriptUtil.a.h();
                    if (!this.c()) {
                        this.u();
                        com.yunke.rpa.api.By.a.P0(3000);
                        if (!this.c()) {
                            if (com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.a.x(p9)) {
                                if (!this.c()) {
                                    v0_10.a().f("进入首页...");
                                    if (!this.c()) {
                                        this.z();
                                        if ((this.A()) || (this.A())) {
                                            if (!this.c()) {
                                                boolean v7_1 = this.m(p7, p8);
                                                if (!v7_1) {
                                                    this.B(p8);
                                                    return v7_1;
                                                } else {
                                                    this.g(p8);
                                                    return v7_1;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            this.B(p8);
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                v0_10.a().f("未找到主界面...");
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
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装Tiktok");
                this.g(p8);
                return 0;
            }
        } else {
            this.g(p8);
            return 0;
        }
    }
}
