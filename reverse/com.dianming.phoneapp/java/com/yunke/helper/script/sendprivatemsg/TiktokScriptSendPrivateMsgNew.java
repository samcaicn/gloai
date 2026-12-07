package com.yunke.helper.script.sendprivatemsg;
public final class TiktokScriptSendPrivateMsgNew {
    public static final com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew a;
    private static String b;
    private static java.util.List c;
    private static java.util.List d;
    private static final java.util.List e;
    private static volatile boolean f;
    private static java.util.concurrent.Future g;
    private static java.util.concurrent.ScheduledExecutorService h;
    private static int i;
    public static final int j;

    static TiktokScriptSendPrivateMsgNew()
    {
        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.a = new com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew();
        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.b = "";
        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.c = new java.util.ArrayList();
        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.d = new java.util.ArrayList();
        String v3 = "拒绝";
        String v5 = "暂不公开";
        String v7 = "以后再说";
        String v9 = "知道了";
        String v11 = "仅在使用该应用时允许";
        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.e = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"同意", "本次使用允许"}));
        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.j = 8;
        return;
    }

    private TiktokScriptSendPrivateMsgNew()
    {
        return;
    }

    public static synthetic boolean A(com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew p0, String p1, com.yunke.repository.db.table.AggregateChatModel p2, com.yunke.repository.db.table.AppInstanceModel p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.z(p1, p2, p3);
    }

    private final void B()
    {
        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.f = 1;
        String v1_1 = com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.h;
        if (v1_1 != null) {
            v1_1.shutdownNow();
        }
        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.h = 0;
        String v1_3 = com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.g;
        if (v1_3 != null) {
            v1_3.cancel(1);
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------停止弹窗");
        return;
    }

    private final boolean C()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入消息列表页");
        int v0_6 = com.yunke.rpa.api.By.a;
        boolean v1_3 = v0_6.R0("消息").v("消息，按钮").d0("com.ss.android.ugc.aweme").m("TextView").P(200);
        if (v1_3) {
            com.yunke.rpa.uni.UiObject.s0(v1_3, 0, 0, 2, 0);
            v0_6.P0(1000);
            int v0_4 = v0_6.q("android.widget.Button").v("搜索").P(2000);
            if (v0_4 != 0) {
                if ((!v0_4.isClickable()) || (!v0_4.isEnabled())) {
                    com.yunke.rpa.uni.UiObject.s0(v0_4, 0, 0, 2, 0);
                } else {
                    com.yunke.rpa.uni.UiObject.u(v0_4, 0, 0, 2, 0);
                }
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
        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.e();
        return;
    }

    private final boolean b()
    {
        if (!this.c()) {
            com.yunke.rpa.api.By v0_1 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.uni.UiObject v2_1 = v0_1.q("android.widget.EditText").w0(1).P(2000);
            if (v2_1 != null) {
                String v6_2 = ((String) com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.d.get(0));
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
            String v2_1 = com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.i;
            if (v2_1 == null) {
                com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.i = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
            }
        }
        return v1;
    }

    private final void d()
    {
        int v0_1;
        int v0_0 = com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.h;
        if (v0_0 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.submit(new com.yunke.helper.script.sendprivatemsg.g());
        }
        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.g = v0_1;
        return;
    }

    private static final void e()
    {
        while ((!com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.f) && ((!com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.a.c()) && (!com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.f))) {
            java.util.Iterator v0_1 = com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.e.iterator();
            while (v0_1.hasNext()) {
                String v2_0 = com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.a;
                if ((!v2_0.c()) && (!com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.f)) {
                    try {
                        String v1_3 = v2_0.h(((String) v0_1.next()));
                    } catch (Exception) {
                        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.a.B();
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

    private final boolean f(int p22)
    {
        String v9_4;
        boolean v0_0 = com.yunke.rpa.api.By.a;
        v0_0.P0(5000);
        com.yunke.rpa.uni.UiObject v1_3 = v0_0.q("TextView").n0("所有照片").P(1000);
        int v5_3 = com.yunke.helper.script.Script.a;
        int v6_0 = v5_3.n();
        if (v1_3 == null) {
            v9_4 = 0;
        } else {
            v9_4 = 1;
        }
        String v10_7 = new StringBuilder();
        v10_7.append("所有照片");
        v10_7.append(v9_4);
        com.yunke.util.j.a(v6_0, v10_7.toString());
        if (v1_3 != null) {
            com.yunke.rpa.uni.UiObject.s0(v1_3, 0, 0, 2, 0);
            v0_0.P0(2000);
            this.l();
            v0_0.P0(1500);
        }
        if (!this.c()) {
            String v10_11;
            com.yunke.rpa.uni.UiObject v1_11 = v0_0.q("androidx.viewpager.widget.ViewPager").w0(1).P(2000);
            String v9_12 = v5_3.n();
            if (v1_11 != null) {
                v10_11 = 0;
            } else {
                v10_11 = 1;
            }
            String v11_22 = new StringBuilder();
            v11_22.append("vpNode");
            v11_22.append(v10_11);
            com.yunke.util.j.a(v9_12, v11_22.toString());
            if (v1_11 != null) {
                boolean v0_5 = v1_11.I(v0_0.q("androidx.recyclerview.widget.RecyclerView").w0(1));
                if (v0_5) {
                    boolean v0_6;
                    if (v0_5.size() <= 1) {
                        v0_6 = v0_5.get(0);
                    } else {
                        v0_6 = v0_5.get((v0_5.size() - 1));
                    }
                    boolean v0_7 = ((com.yunke.rpa.uni.UiObject) v0_6);
                    com.yunke.rpa.uni.UiObject v1_17 = v0_7.p();
                    if (v1_17 != null) {
                        if (p22 <= v1_17) {
                            v1_17 = p22;
                        }
                        String v9_15 = v0_7.getChildCount();
                        if (v9_15 < v1_17) {
                            v1_17 = v9_15;
                        }
                        int v5_4 = v5_3.n();
                        String v10_14 = new StringBuilder();
                        v10_14.append("recyclerView");
                        v10_14.append(0);
                        v10_14.append("---");
                        v10_14.append(v1_17);
                        v10_14.append("---");
                        v10_14.append(v9_15);
                        com.yunke.util.j.a(v5_4, v10_14.toString());
                        int v5_0 = 0;
                        while (v5_0 < v1_17) {
                            String v9_3 = v0_7.o(v5_0);
                            if (v9_3 != null) {
                                String v10_2 = com.yunke.helper.script.Script.a;
                                String v11_1 = v10_2.n();
                                int v12_1 = new StringBuilder();
                                v12_1.append("recyclerView--复选框--");
                                v12_1.append(v5_0);
                                com.yunke.util.j.a(v11_1, v12_1.toString());
                                com.yunke.rpa.api.By v14 = com.yunke.rpa.api.By.a;
                                String v11_6 = v9_3.N(v14.q("com.bytedance.ies.dmt.ui.widget.DmtTextView").w("复选框").w0(1));
                                if (v11_6 == null) {
                                    v11_6 = v9_3.N(v14.X("com.ss.android.ugc.aweme:id/obb").w0(1));
                                }
                                if (v11_6 == null) {
                                    v11_6 = v9_3.N(v14.X("com.ss.android.ugc.aweme:id/n92").w0(1));
                                }
                                if (v11_6 != null) {
                                    String v9_6 = v14.y(v11_6.unwrap());
                                    if (v9_6 != null) {
                                        com.yunke.rpa.uni.UiObject.s0(v9_6, 0, 0, 2, 0);
                                    }
                                    String v9_7 = v10_2.n();
                                    String v10_4 = new StringBuilder();
                                    v10_4.append("recyclerView--复选框--");
                                    v10_4.append(v5_0);
                                    v10_4.append("--点击");
                                    com.yunke.util.j.a(v9_7, v10_4.toString());
                                } else {
                                    com.yunke.rpa.api.By.t0(v14, (v9_3.l().right - ((v9_3.l().right - v9_3.l().left) / 25)), (v9_3.l().top + ((v9_3.l().bottom - v9_3.l().top) / 25)), 0, 0, 8, 0);
                                    String v9_10 = v10_2.n();
                                    String v10_9 = new StringBuilder();
                                    v10_9.append("recyclerView111--复选框--");
                                    v10_9.append(v5_0);
                                    v10_9.append("--坐标点击");
                                    com.yunke.util.j.a(v9_10, v10_9.toString());
                                }
                                v14.P0(1000);
                                v5_0++;
                            } else {
                                return 0;
                            }
                        }
                        String v9_1;
                        boolean v0_1 = com.yunke.rpa.api.By.a;
                        com.yunke.rpa.uni.UiObject v1_5 = v0_1.q("android.widget.Button").o0("发送").P(3000);
                        int v5_2 = com.yunke.helper.script.Script.a.n();
                        if (v1_5 != null) {
                            v9_1 = 0;
                        } else {
                            v9_1 = 1;
                        }
                        String v10_1 = new StringBuilder();
                        v10_1.append("发送===");
                        v10_1.append(v9_1);
                        com.yunke.util.j.a(v5_2, v10_1.toString());
                        if (v1_5 == null) {
                            com.yunke.rpa.api.By.h(v0_1, 0, 0, 2, 0);
                            com.yunke.rpa.api.By.h(v0_1, 0, 0, 2, 0);
                        } else {
                            com.yunke.rpa.uni.UiObject.s0(v1_5, 0, 0, 2, 0);
                            v0_1.P0(3000);
                            com.yunke.rpa.api.By.h(v0_1, 0, 0, 2, 0);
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
        String v1_6 = v0_1.R0("我").v("我，按钮").d0("com.ss.android.ugc.aweme").m("TextView").P(200);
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

    private final boolean l()
    {
        int v1_0 = 0;
        while (v1_0 < 5) {
            int v11;
            com.yunke.rpa.api.By v2_2 = com.yunke.rpa.api.By.a;
            long v6_0 = com.yunke.common.b.b();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_0, "getSaveDownFile()");
            long v6_3 = v2_2.R0(v6_0).m("TextView").P(1000);
            String v9_1 = com.yunke.helper.script.Script.a.n();
            String v10_0 = com.yunke.common.b.b();
            if (v6_3 != 0) {
                v11 = 0;
            } else {
                v11 = 1;
            }
            StringBuilder v12_1 = new StringBuilder();
            v12_1.append(v10_0);
            v12_1.append(v11);
            com.yunke.util.j.a(v9_1, v12_1.toString());
            if (v6_3 != 0) {
                com.yunke.rpa.uni.UiObject.s0(v6_3, 0, 0, 2, 0);
                int v1_1 = 1;
            } else {
                this.s();
                v2_2.P0(1000);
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

    private final boolean o(String p12, com.yunke.repository.db.table.AggregateChatModel p13)
    {
        if (!this.c()) {
            if (com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.d.size() != 0) {
                if (this.b()) {
                    String v0_3 = com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.d;
                    v0_3.remove(v0_3.get(0));
                    String v0_6 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").F(2000);
                    if ((v0_6 != null) && (!v0_6.isEmpty())) {
                        String v0_8 = ((com.yunke.rpa.uni.UiObject) v0_6.get(0));
                        int v3_4 = v0_8.p();
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备查询好友");
                        int v4_4 = com.yunke.helper.script.Script.a.n();
                        int v5_3 = new StringBuilder();
                        v5_3.append("准备查询发送列表");
                        v5_3.append(v3_4);
                        com.yunke.util.j.a(v4_4, v5_3.toString());
                        int v4_0 = 0;
                        while (v4_0 < v3_4) {
                            if (!this.c()) {
                                int v5_6 = v0_8.o(v4_0);
                                if (v5_6 != 0) {
                                    String v6_1 = com.yunke.rpa.api.By.a;
                                    com.yunke.rpa.uni.UiObject v7_3 = v5_6.N(v6_1.q("com.bytedance.ies.dmt.ui.widget.DmtTextView").n0("发私信"));
                                    if (v7_3 == null) {
                                        v7_3 = v5_6.N(v6_1.R0("发私信").w0(1));
                                    }
                                    String v8_1;
                                    int v5_7 = com.yunke.helper.script.Script.a;
                                    String v6_4 = v5_7.n();
                                    if (v7_3 != null) {
                                        v8_1 = 0;
                                    } else {
                                        v8_1 = 1;
                                    }
                                    StringBuilder v9_1 = new StringBuilder();
                                    v9_1.append("准备查询发送人");
                                    v9_1.append(v8_1);
                                    com.yunke.util.j.a(v6_4, v9_1.toString());
                                    if (v7_3 != null) {
                                        if ((!v7_3.isClickable()) || (!v7_3.isEnabled())) {
                                            com.yunke.rpa.uni.UiObject.s0(v7_3, 0, 0, 2, 0);
                                        } else {
                                            com.yunke.rpa.uni.UiObject.u(v7_3, 0, 0, 2, 0);
                                        }
                                        if (!this.c()) {
                                            if (!this.u(p12, p13)) {
                                                break;
                                            }
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("私信发送完成");
                                            com.yunke.util.j.a(v5_7.n(), "私信发送完成");
                                            this.g(p13);
                                            this.n(p13);
                                            return 1;
                                        } else {
                                            return 0;
                                        }
                                    } else {
                                        if (v4_0 == (v3_4 - 1)) {
                                            break;
                                        }
                                    }
                                }
                                v4_0++;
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

    private final void p()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_2);
        v0_1.j(v2_1.toString());
        return;
    }

    private final void q()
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

    private final void r()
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

    private final boolean t(String p11, java.util.List p12)
    {
        String v11_1 = new java.util.ArrayList();
        v11_1.addAll(p12);
        String v12_10 = com.yunke.helper.script.Script.a.n();
        String v0_7 = new StringBuilder();
        v0_7.append("发送内容");
        v0_7.append(v11_1);
        com.yunke.util.j.a(v12_10, v0_7.toString());
        while(true) {
            String v12_8 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.api.By.Q0(v12_8, 0, 1, 0);
            if (v11_1.size() != 0) {
                String v1_2 = ((com.yunke.repository.db.model.MsgContent) v11_1.get(0));
                v11_1.remove(v1_2);
                com.yunke.helper.script.Script v4 = com.yunke.helper.script.Script.a;
                String v5_0 = v4.n();
                int v6_1 = new StringBuilder();
                v6_1.append("msg剩余个数");
                v6_1.append(v11_1);
                com.yunke.util.j.a(v5_0, v6_1.toString());
                if (!android.text.TextUtils.isEmpty(v1_2.getAnswer())) {
                    String v7_1;
                    String v5_6 = v12_8.q("EditText").w0(1).P(3000);
                    int v6_4 = v4.n();
                    if (v5_6 == null) {
                        v7_1 = 0;
                    } else {
                        v7_1 = 1;
                    }
                    long v8_1 = new StringBuilder();
                    v8_1.append("checkContacts eitNode =");
                    v8_1.append(v7_1);
                    v8_1.append(" ");
                    com.yunke.util.j.a(v6_4, v8_1.toString());
                    if (v5_6 != null) {
                        com.yunke.rpa.uni.UiObject.s0(v5_6, 0, 0, 2, 0);
                        v12_8.P0(1000);
                        v5_6.K0(String.valueOf(v1_2.getAnswer()), 0);
                        v12_8.P0(1000);
                        com.yunke.rpa.api.By.h(v12_8, 0, 0, 2, 0);
                        v12_8.P0(1000);
                        String v1_10 = v12_8.q("ImageView").v("发送").r(1).P(2000);
                        com.yunke.util.j.a(v4.n(), "checkContacts eitNode 777 ");
                        if (v1_10 != null) {
                            if (this.c()) {
                                break;
                            }
                            com.yunke.util.j.a(v4.n(), "checkContacts eitNode 888 ");
                            if ((!v1_10.isClickable()) || (!v1_10.isEnabled())) {
                                com.yunke.rpa.uni.UiObject.s0(v1_10, 0, 0, 2, 0);
                                com.yunke.util.j.a(v4.n(), "sendNode oldClicks=");
                            } else {
                                com.yunke.rpa.uni.UiObject.u(v1_10, 0, 0, 2, 0);
                                com.yunke.util.j.a(v4.n(), "sendNode click=");
                            }
                        } else {
                            com.yunke.rpa.api.By.h(v12_8, 0, 0, 2, 0);
                            String v11_2 = v4.n();
                            String v12_6 = new StringBuilder();
                            v12_6.append("privateLetterSendNode =");
                            v12_6.append(0);
                            v12_6.append(" ");
                            com.yunke.util.j.a(v11_2, v12_6.toString());
                            return 0;
                        }
                    } else {
                        com.yunke.rpa.api.By.h(v12_8, 0, 0, 2, 0);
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

    private final boolean u(String p12, com.yunke.repository.db.table.AggregateChatModel p13)
    {
        int v1_3;
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        v0.P0(1000);
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发送私信内容");
        int v1_1 = this.j(com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.c);
        int v2_2 = this.k(com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.c).size();
        String v3_0 = com.yunke.helper.script.Script.a;
        String v4_0 = v3_0.n();
        long v5_1 = com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.c.size();
        int v6 = v1_1.size();
        int v7_1 = new StringBuilder();
        v7_1.append("size===");
        v7_1.append(v5_1);
        v7_1.append("---");
        v7_1.append(v6);
        com.yunke.util.j.a(v4_0, v7_1.toString());
        if (v1_1.isEmpty()) {
            v1_3 = 0;
        } else {
            if (this.t(p12, v1_1)) {
                v1_3 = 1;
            } else {
                com.yunke.rpa.api.By.h(v0, 0, 0, 2, 0);
                v0.P0(2000);
                return 0;
            }
        }
        com.yunke.util.j.a(v3_0.n(), "文本发送完成");
        if (v2_2 > 0) {
            if (this.v(p12, v2_2)) {
                v0.P0(5000);
                v1_3 = 1;
            } else {
                return 0;
            }
        }
        if (v1_3 != 0) {
            this.g(p13);
        }
        com.yunke.rpa.api.By.h(v0, 0, 0, 2, 0);
        v0.P0(2000);
        return 1;
    }

    private final boolean v(String p9, int p10)
    {
        p9 = com.yunke.rpa.api.By.a;
        if (p9.q("android.widget.Button").v("关闭面板").w0(1).P(2000) == null) {
            com.yunke.rpa.uni.UiObject v0_4 = p9.q("android.widget.Button").v("更多面板").w0(1).P(2000);
            if (v0_4 != null) {
                com.yunke.rpa.uni.UiObject.s0(v0_4, 0, 0, 2, 0);
            } else {
                return 0;
            }
        }
        com.yunke.rpa.uni.UiObject v0_8 = p9.q("android.widget.TextView").n0("相册").P(2000);
        if (v0_8 != null) {
            com.yunke.rpa.uni.UiObject.s0(v0_8, 0, 0, 2, 0);
            if (!this.f(p10)) {
                com.yunke.rpa.api.By.h(p9, 0, 0, 2, 0);
            }
            return 1;
        } else {
            return 0;
        }
    }

    private final void w()
    {
        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.f = 0;
        if (com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.h == null) {
            com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.h = java.util.concurrent.Executors.newSingleThreadScheduledExecutor();
        }
        this.d();
        return;
    }

    public static synthetic boolean y(com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew p0, String p1, com.yunke.repository.db.table.AggregateChatModel p2, com.yunke.repository.db.table.AppInstanceModel p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.x(p1, p2, p3);
    }

    public final void D(com.yunke.repository.db.table.AggregateChatModel p4)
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

    public final java.util.List j(java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "list");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        java.util.Iterator v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            com.yunke.repository.db.model.MsgContent v1_1 = ((com.yunke.repository.db.model.MsgContent) v5_1.next());
            if ((!android.text.TextUtils.isEmpty(v1_1.getAnswer())) && (kotlin.jvm.internal.Intrinsics.areEqual(v1_1.getAnswerType(), "1"))) {
                v0_2.add(v1_1);
            }
        }
        return v0_2;
    }

    public final java.util.List k(java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "list");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        String v5_2 = p5.iterator();
        while (v5_2.hasNext()) {
            String v1_3 = ((com.yunke.repository.db.model.MsgContent) v5_2.next());
            if ((!android.text.TextUtils.isEmpty(v1_3.getFile_url())) && ((kotlin.jvm.internal.Intrinsics.areEqual(v1_3.getAnswerType(), "2")) || (kotlin.jvm.internal.Intrinsics.areEqual(v1_3.getAnswerType(), "3")))) {
                v0_2.add(v1_3);
            }
        }
        String v5_1 = com.yunke.helper.script.Script.a.n();
        String v1_0 = v0_2.size();
        boolean v2_1 = new StringBuilder();
        v2_1.append("图片、视频个数");
        v2_1.append(v1_0);
        com.yunke.util.j.a(v5_1, v2_1.toString());
        return v0_2;
    }

    public final boolean m()
    {
        String v0_7 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
        if ((v0_7 != null) && (!v0_7.isEmpty())) {
            String v0_2 = ((com.yunke.rpa.uni.UiObject) v0_7.get(0));
            int v3_1 = v0_2.p();
            int v4_1 = Math.max((v3_1 - 2), 0);
            int v3_2 = (v3_1 - 1);
            if (v4_1 > v3_2) {
                return 0;
            }
            while(true) {
                com.yunke.rpa.uni.UiObject v5_0 = v0_2.o(v3_2);
                if (v5_0 != null) {
                    if (v5_0.N(com.yunke.rpa.api.By.a.q("android.widget.TextView").r0("对方回复或关注你之前，不能再发送消息给对方")) != null) {
                        break;
                    }
                } else {
                    if (v3_2 == 0) {
                        return 0;
                    }
                }
                if (v3_2 != v4_1) {
                    v3_2--;
                }
            }
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "对方回复或关注你之前，不能再发送消息给对方,忽略当前私信内容");
            return 1;
        }
        return 0;
    }

    public final void n(com.yunke.repository.db.table.AggregateChatModel p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "model");
        if ((com.yunke.util.TaskAutoManager.a.k()) && (!android.text.TextUtils.isEmpty(p20.getLogId()))) {
            android.content.Intent v2_1 = new android.content.Intent();
            v2_1.putExtra("type", 66);
            com.yunke.common.net.entity.PostAutoTaskLogModel v4_2 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
            v4_2.setType("message_reply_tiktok");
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

    public final void s()
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.api.By.M0(v0, 0, 0, 2, 0);
        v0.P0(1300);
        return;
    }

    public final boolean x(String p4, com.yunke.repository.db.table.AggregateChatModel p5, com.yunke.repository.db.table.AppInstanceModel p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskConfig");
        if (p5 != null) {
            boolean v1_1;
            com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_TIKTOK_SEND_MSG");
            if (!android.text.TextUtils.isEmpty(p5.getCusWxId())) {
                v1_1 = p5.getCusWxId();
            } else {
                v1_1 = p5.getCusNickName();
            }
            if (!android.text.TextUtils.isEmpty(v1_1)) {
                com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.b = "";
                com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.c.clear();
                com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.d.clear();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
                com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.d.add(v1_1);
                if (!com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.d.isEmpty()) {
                    return this.z(p4, p5, p6);
                } else {
                    this.g(p5);
                    return 0;
                }
            } else {
                this.g(p5);
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final boolean z(String p7, com.yunke.repository.db.table.AggregateChatModel p8, com.yunke.repository.db.table.AppInstanceModel p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "taskConfig");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "model");
        this.p();
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), p7);
        String v0_1 = com.yunke.helper.service.PrivateSendMessageUtil.a.h(p8);
        if (v0_1 != null) {
            com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.c.addAll(v0_1);
        }
        if (!com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.c.isEmpty()) {
            if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
                if (!this.c()) {
                    com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.b = p8.getLogId();
                    if (!p9) {
                        com.yunke.helper.utils.AppUtils.a.u();
                    }
                    String v0_10 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                    v0_10.a().f("启动抖音中...");
                    boolean v3_1 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "mContext");
                    com.yunke.helper.script.util.TiktokScriptUtil v2_2 = com.yunke.helper.utils.AppUtils.a.i(v3_1);
                    long v4_2 = new StringBuilder();
                    v4_2.append("appVersion:");
                    v4_2.append(v2_2);
                    com.yunke.util.LogUtils.a.c(v4_2.toString());
                    boolean v3_3 = v0_10.a();
                    long v4_5 = new StringBuilder();
                    v4_5.append("已装版本：抖音V");
                    v4_5.append(v2_2);
                    v3_3.f(v4_5.toString());
                    com.yunke.helper.script.util.TiktokScriptUtil v2_4 = com.yunke.helper.script.util.TiktokScriptUtil.a;
                    v2_4.h();
                    if (!this.c()) {
                        this.w();
                        com.yunke.rpa.api.By.a.P0(3000);
                        if (!this.c()) {
                            if (v2_4.q(p9)) {
                                if (!this.c()) {
                                    v0_10.a().f("进入首页...");
                                    if (!this.c()) {
                                        this.B();
                                        if ((this.C()) || (this.C())) {
                                            if (!this.c()) {
                                                boolean v7_4 = this.o(p7, p8);
                                                if (!v7_4) {
                                                    this.D(p8);
                                                    return v7_4;
                                                } else {
                                                    this.g(p8);
                                                    return v7_4;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            this.D(p8);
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
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装抖音");
                this.g(p8);
                return 0;
            }
        } else {
            this.g(p8);
            return 0;
        }
    }
}
