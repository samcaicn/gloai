package com.yunke.helper.script.sendprivatemsg;
public final class TiktokScriptSendPrivateMsg {
    public static final com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg a;
    private static String b;
    private static java.util.List c;
    private static java.util.List d;
    private static boolean e;
    private static boolean f;
    private static String g;
    private static int h;
    private static final java.util.List i;
    private static volatile boolean j;
    private static java.util.concurrent.Future k;
    private static java.util.concurrent.ScheduledExecutorService l;
    private static int m;
    public static final int n;

    static TiktokScriptSendPrivateMsg()
    {
        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.a = new com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg();
        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.b = "";
        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.c = new java.util.ArrayList();
        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.d = new java.util.ArrayList();
        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.f = 1;
        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.g = "";
        String v4 = "拒绝";
        String v6 = "暂不公开";
        String v8 = "以后再说";
        String v10 = "知道了";
        String v12 = "仅在使用该应用时允许";
        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.i = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"同意", "本次使用允许"}));
        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.n = 8;
        return;
    }

    private TiktokScriptSendPrivateMsg()
    {
        return;
    }

    public static synthetic void a()
    {
        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.e();
        return;
    }

    private final boolean b(String p8)
    {
        if (!this.c()) {
            com.yunke.rpa.uni.UiObject v8_3 = com.yunke.rpa.api.By.a;
            String v1_2 = v8_3.q("android.widget.EditText").w0(1).n0("搜索").P(2000);
            if (v1_2 != null) {
                v1_2.K0(((String) com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.c.get(0)), 0);
                v8_3.P0(1000);
                if (v8_3.q("androidx.recyclerview.widget.RecyclerView").P(2000) != null) {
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

    private final boolean c()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.m;
            if (v2_1 == null) {
                com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.m = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
                this.k(com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.b, 1);
            }
        }
        return v1;
    }

    private final void d()
    {
        int v0_1;
        int v0_0 = com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.l;
        if (v0_0 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.submit(new com.yunke.helper.script.sendprivatemsg.f());
        }
        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.k = v0_1;
        return;
    }

    private static final void e()
    {
        while ((!com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.j) && ((!com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.a.c()) && (!com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.j))) {
            java.util.Iterator v0_1 = com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.i.iterator();
            while (v0_1.hasNext()) {
                String v2_0 = com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.a;
                if ((!v2_0.c()) && (!com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.j)) {
                    try {
                        String v1_3 = v2_0.g(((String) v0_1.next()));
                    } catch (Exception) {
                        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.a.u();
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

    private final boolean f()
    {
        int v11;
        boolean v0_0 = com.yunke.rpa.api.By.a;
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
            this.i();
            v0_0.P0(1000);
        }
        if (!this.c()) {
            String v3_5;
            com.yunke.rpa.uni.UiObject v1_1 = v0_0.q("androidx.viewpager.widget.ViewPager").P(2000);
            long v2_0 = v7.n();
            if (v1_1 != null) {
                v3_5 = 0;
            } else {
                v3_5 = 1;
            }
            String v5_1 = new StringBuilder();
            v5_1.append("vpNode");
            v5_1.append(v3_5);
            com.yunke.util.j.a(v2_0, v5_1.toString());
            if (v1_1 != null) {
                com.yunke.rpa.uni.UiObject v1_2 = v1_1.N(v0_0.q("androidx.recyclerview.widget.RecyclerView"));
                if (v1_2 != null) {
                    long v2_3 = v7.n();
                    String v3_9 = new StringBuilder();
                    v3_9.append("recyclerView");
                    v3_9.append(0);
                    com.yunke.util.j.a(v2_3, v3_9.toString());
                    com.yunke.rpa.uni.UiObject v1_3 = v1_2.o(0);
                    if (v1_3 != null) {
                        String v6_1;
                        com.yunke.rpa.uni.UiObject.s0(v1_3, 0, 0, 2, 0);
                        com.yunke.rpa.uni.UiObject v1_7 = v0_0.q("android.widget.Button").n0("发送").P(3000);
                        String v5_3 = v7.n();
                        if (v1_7 != null) {
                            v6_1 = 0;
                        } else {
                            v6_1 = 1;
                        }
                        com.yunke.util.j.a(v5_3, String.valueOf(v6_1));
                        if (v1_7 == null) {
                            com.yunke.rpa.api.By.h(v0_0, 0, 0, 2, 0);
                            com.yunke.rpa.api.By.h(v0_0, 0, 0, 2, 0);
                        } else {
                            com.yunke.rpa.uni.UiObject.s0(v1_7, 0, 0, 2, 0);
                            v0_0.P0(3000);
                            com.yunke.rpa.api.By.h(v0_0, 0, 0, 2, 0);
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

    private final com.yunke.rpa.uni.UiObject g(String p8)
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

    private final com.yunke.repository.model.TiktokSendActionModel h()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面...");
        com.yunke.repository.model.TiktokSendActionModel v2_0 = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
        com.yunke.rpa.api.By v0_1 = com.yunke.rpa.api.By.a;
        String v1_5 = v0_1.R0("我").v("我，按钮").d0("com.ss.android.ugc.aweme").m("TextView").P(200);
        if (v1_5 != null) {
            v1_5.q0();
        }
        String v8_2;
        v0_1.P0(1000);
        String v1_9 = v0_1.q("TextView").r0("抖音号：").P(200);
        String v4_2 = "";
        if (v1_9 == null) {
            v8_2 = "";
        } else {
            String v1_10 = v1_9.getText();
            if (v1_10 == null) {
            } else {
                String v1_11 = v1_10.toString();
                if (v1_11 == null) {
                } else {
                    String v1_13 = kotlin.text.StringsKt.trim(v1_11).toString();
                    if (v1_13 != null) {
                        v8_2 = v1_13;
                    }
                }
            }
        }
        String v1_17 = ((String) kotlin.collections.CollectionsKt.lastOrNull(kotlin.text.StringsKt.split$default(v8_2, new String[] {"："}), 0, 0, 6, 0)));
        if (v1_17 != null) {
            String v1_18 = v1_17.toString();
            if (v1_18 != null) {
                v4_2 = v1_18;
            }
        }
        String v1_24;
        v2_0.setId(v4_2);
        String v1_22 = v0_1.q("ImageView").v("切换账号").P(500);
        String v4_5 = 0;
        if (v1_22 == null) {
            v1_24 = 0;
        } else {
            String v1_23 = v1_22.u0();
            if (v1_23 == null) {
            } else {
                v1_24 = v1_23.N(v0_1.q("TextView"));
            }
        }
        if (v1_24 != null) {
            v4_5 = v1_24.getText();
        }
        v2_0.setName(String.valueOf(v4_5));
        String v1_27 = com.yunke.helper.script.Script.a.n();
        String v3_0 = v2_0.getId();
        String v4_0 = v2_0.getName();
        StringBuilder v5_2 = new StringBuilder();
        v5_2.append("抖音---------id");
        v5_2.append(v3_0);
        v5_2.append("-----name");
        v5_2.append(v4_0);
        com.yunke.util.j.a(v1_27, v5_2.toString());
        v0_1.P0(1000);
        return v2_0;
    }

    private final boolean i()
    {
        int v1_0 = 0;
        while (v1_0 < 5) {
            int v9;
            com.yunke.rpa.api.By v2_2 = com.yunke.rpa.api.By.a;
            long v6_0 = com.yunke.common.b.b();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_0, "getSaveDownFile()");
            long v6_3 = v2_2.R0(v6_0).m("TextView").P(1000);
            String v7_4 = com.yunke.helper.script.Script.a.n();
            String v8_0 = com.yunke.common.b.b();
            if (v6_3 != 0) {
                v9 = 0;
            } else {
                v9 = 1;
            }
            StringBuilder v10_1 = new StringBuilder();
            v10_1.append(v8_0);
            v10_1.append(v9);
            com.yunke.util.j.a(v7_4, v10_1.toString());
            if (v6_3 != 0) {
                com.yunke.rpa.uni.UiObject.s0(v6_3, 0, 0, 2, 0);
                int v1_1 = 1;
            } else {
                this.o();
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

    private final boolean j(String p17)
    {
        int v1_0 = 0;
        while (!this.c()) {
            if (com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.c.size() != 0) {
                if (com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.h <= 6) {
                    String v2_4 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").F(2000);
                    if ((v2_4 != null) && (!v2_4.isEmpty())) {
                        String v2_7;
                        int v4_5 = v2_4.size();
                        if (v4_5 == 1) {
                            v2_7 = ((com.yunke.rpa.uni.UiObject) v2_4.get(0));
                        } else {
                            if (v4_5 == 2) {
                                v2_7 = ((com.yunke.rpa.uni.UiObject) v2_4.get(1));
                            } else {
                                v2_7 = 0;
                            }
                        }
                        if (v2_7 != null) {
                            int v1_10 = v2_7.p();
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备查询好友");
                            int v4_2 = 0;
                            while (v4_2 < v1_10) {
                                if (!this.c()) {
                                    com.yunke.rpa.api.By v7_10 = v2_7.o(v4_2);
                                    int v8 = (v1_10 - 1);
                                    if (v4_2 != v8) {
                                        if (v7_10 != null) {
                                            if (v7_10.isVisibleToUser()) {
                                                com.yunke.rpa.api.By v7_11 = v7_10.N(com.yunke.rpa.api.By.a.q("Button"));
                                                if (v7_11 != null) {
                                                    long v9_8 = v7_11.F();
                                                    if ((v9_8 != 0) && (!android.text.TextUtils.isEmpty(v9_8))) {
                                                        int v10_3 = com.yunke.helper.script.Script.a.n();
                                                        String v11_8 = new StringBuilder();
                                                        v11_8.append("desc---");
                                                        v11_8.append(v9_8);
                                                        com.yunke.util.j.a(v10_3, v11_8.toString());
                                                        int v10_5 = com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.c.size();
                                                        String v11_0 = 0;
                                                        while (v11_0 < v10_5) {
                                                            String v13_0 = ((String) com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.c.get(v11_0));
                                                            boolean v14_2 = com.yunke.helper.script.Script.a.n();
                                                            String v15_2 = new StringBuilder();
                                                            v15_2.append("desc---");
                                                            v15_2.append(v13_0);
                                                            com.yunke.util.j.a(v14_2, v15_2.toString());
                                                            if (!kotlin.text.StringsKt.contains$default(v9_8, v13_0, 0, 2, 0)) {
                                                                v11_0++;
                                                            } else {
                                                                long v9_0 = 1;
                                                            }
                                                            if (v9_0 != 0) {
                                                                com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.c.remove(v13_0);
                                                                if ((!v7_11.isClickable()) || (!v7_11.isEnabled())) {
                                                                    com.yunke.rpa.uni.UiObject.s0(v7_11, 0, 0, 2, 0);
                                                                } else {
                                                                    com.yunke.rpa.uni.UiObject.u(v7_11, 0, 0, 2, 0);
                                                                }
                                                                if (!this.c()) {
                                                                    if (this.q(p17)) {
                                                                        com.yunke.rpa.api.By v7_3 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                                        String v11_2 = new StringBuilder();
                                                                        v11_2.append(v13_0);
                                                                        v11_2.append("私信发送完成");
                                                                        v7_3.f(v11_2.toString());
                                                                        com.yunke.rpa.api.By v7_5 = com.yunke.helper.script.Script.a.n();
                                                                        String v11_5 = new StringBuilder();
                                                                        v11_5.append(v13_0);
                                                                        v11_5.append("私信发送完成");
                                                                        com.yunke.util.j.a(v7_5, v11_5.toString());
                                                                        com.yunke.rpa.api.By.a.P0(3000);
                                                                    }
                                                                    com.yunke.rpa.api.By v7_7 = com.yunke.rpa.api.By.a;
                                                                    com.yunke.rpa.api.By.h(v7_7, 0, 0, 2, 0);
                                                                    v7_7.P0(3000);
                                                                    if (v4_2 == v8) {
                                                                        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.h = (com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.h + 1);
                                                                        this = this.m();
                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入下一轮");
                                                                        v1_0 = 1;
                                                                        if (v1_0 == 0) {
                                                                            return 1;
                                                                        }
                                                                        return 0;
                                                                    }
                                                                } else {
                                                                    return 0;
                                                                }
                                                            }
                                                        }
                                                        v13_0 = "";
                                                        v9_0 = 0;
                                                    }
                                                }
                                            } else {
                                                if (v4_2 == v8) {
                                                    com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.h = (com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.h + 1);
                                                    this = this.m();
                                                    break;
                                                }
                                            }
                                        }
                                        v4_2++;
                                    } else {
                                        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.h = (com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.h + 1);
                                        this = this.m();
                                        break;
                                    }
                                } else {
                                    return 0;
                                }
                            }
                        }
                    }
                } else {
                    return 1;
                }
            } else {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有好友了");
                return 1;
            }
        }
        return 0;
    }

    private final void k(String p3, boolean p4)
    {
        com.yunke.util.LogUtils v4_2;
        if (!this.c()) {
            v4_2 = 3;
        } else {
            v4_2 = -1;
        }
        StringBuilder v0_4 = new com.yunke.common.net.request.TaskCompleteBody();
        v0_4.setUserId(com.yunke.common.i.d().getUserId());
        v0_4.setTaskKey(p3);
        v0_4.setDoStatus(v4_2);
        String v3_5 = com.yunke.util.GsonUtils.a.d(com.yunke.common.net.d.with().O0(v0_4).execute().body());
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("上传数据---");
        v0_2.append(v3_5);
        com.yunke.util.LogUtils.a.c(v0_2.toString());
        return;
    }

    private final void l()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_2);
        v0_1.j(v2_1.toString());
        return;
    }

    private final void m()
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

    private final void n()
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

    private final void o()
    {
        com.yunke.rpa.api.By.M0(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
        return;
    }

    private final boolean p(String p13, java.util.List p14)
    {
        String v13_1 = new java.util.ArrayList();
        v13_1.addAll(p14);
        while(true) {
            String v0_4 = 1;
            if (v13_1.size() != 0) {
                boolean v1_0 = ((String) v13_1.get(0));
                v13_1.remove(v1_0);
                com.yunke.rpa.api.By v2 = com.yunke.rpa.api.By.a;
                String v4_4 = v2.q("EditText").n0("发送消息").w0(v0_4).r(v0_4).P(2000);
                if (v4_4 == null) {
                    v4_4 = v2.q("EditText").w0(1).r0("输入你的问题").r(1).P(2000);
                }
                if (v4_4 == null) {
                    v4_4 = v2.q("EditText").w0(1).r(1).P(2000);
                }
                String v8_0;
                com.yunke.helper.script.Script v3_4 = com.yunke.helper.script.Script.a;
                int v7_1 = v3_4.n();
                if (v4_4 == null) {
                    v8_0 = 0;
                } else {
                    v8_0 = 1;
                }
                int v9_1 = new StringBuilder();
                v9_1.append("checkContacts eitNode =");
                v9_1.append(v8_0);
                v9_1.append(" ");
                com.yunke.util.j.a(v7_1, v9_1.toString());
                if (v4_4 != null) {
                    com.yunke.rpa.uni.UiObject.s0(v4_4, 0, 0, 2, 0);
                    v2.P0(1000);
                    v4_4.K0(v1_0, 0);
                    v2.P0(1000);
                    com.yunke.rpa.api.By.h(v2, 0, 0, 2, 0);
                    v2.P0(1000);
                    String v0_6 = v2.q("ImageView").v("发送").r(1).P(2000);
                    if (v0_6 != null) {
                        if (this.c()) {
                            break;
                        }
                        if ((!v0_6.isClickable()) || (!v0_6.isEnabled())) {
                            com.yunke.rpa.uni.UiObject.s0(v0_6, 0, 0, 2, 0);
                            com.yunke.util.j.a(v3_4.n(), "sendNode oldClicks=");
                        } else {
                            com.yunke.rpa.uni.UiObject.u(v0_6, 0, 0, 2, 0);
                            com.yunke.util.j.a(v3_4.n(), "sendNode click=");
                        }
                    } else {
                        com.yunke.rpa.api.By.h(v2, 0, 0, 2, 0);
                        String v13_2 = v3_4.n();
                        String v0_2 = new StringBuilder();
                        v0_2.append("privateLetterSendNode =");
                        v0_2.append(0);
                        v0_2.append(" ");
                        com.yunke.util.j.a(v13_2, v0_2.toString());
                        return 0;
                    }
                } else {
                    com.yunke.rpa.api.By.h(v2, 0, 0, 2, 0);
                    return 0;
                }
            } else {
                return 1;
            }
        }
        return 0;
    }

    private final boolean q(String p6)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发送私信内容");
        com.yunke.rpa.api.By v0_2 = com.yunke.rpa.api.By.a;
        long v1_1 = com.yunke.rpa.uni.BySelector.G(v0_2.q("TextView").o0(com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.g), 0, 1, 0);
        if ((v1_1 != 0) && (!v1_1.isEmpty())) {
            if (com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.f) {
                if (this.p(p6, com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.d)) {
                    v0_2.P0(2000);
                } else {
                    return 0;
                }
            }
            if (com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.e) {
                if (this.r(p6)) {
                    v0_2.P0(3000);
                } else {
                    return 0;
                }
            }
            return 1;
        } else {
            return 0;
        }
    }

    private final boolean r(String p8)
    {
        int v8_0 = com.yunke.rpa.api.By.a;
        if (v8_0.q("android.widget.Button").v("关闭面板").P(2000) == null) {
            boolean v0_3 = v8_0.q("android.widget.Button").v("更多面板").P(2000);
            if (v0_3) {
                com.yunke.rpa.uni.UiObject.s0(v0_3, 0, 0, 2, 0);
            } else {
                return 0;
            }
        }
        boolean v0_7 = v8_0.q("android.widget.TextView").n0("相册").P(2000);
        if (v0_7) {
            com.yunke.rpa.uni.UiObject.s0(v0_7, 0, 0, 2, 0);
            if (!this.f()) {
                com.yunke.rpa.api.By.h(v8_0, 0, 0, 2, 0);
            }
            return 1;
        } else {
            return 0;
        }
    }

    private final void s()
    {
        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.j = 0;
        if (com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.l == null) {
            com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.l = java.util.concurrent.Executors.newSingleThreadScheduledExecutor();
        }
        this.d();
        return;
    }

    private final void u()
    {
        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.j = 1;
        String v1_1 = com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.l;
        if (v1_1 != null) {
            v1_1.shutdownNow();
        }
        com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.l = 0;
        String v1_3 = com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.k;
        if (v1_3 != null) {
            v1_3.cancel(1);
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------停止弹窗");
        return;
    }

    private final boolean v()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入消息列表页");
        int v0_3 = com.yunke.rpa.api.By.a;
        long v1_3 = v0_3.R0("消息").v("消息，按钮").d0("com.ss.android.ugc.aweme").m("TextView").P(200);
        if (v1_3 != 0) {
            com.yunke.rpa.uni.UiObject.s0(v1_3, 0, 0, 2, 0);
            v0_3.P0(1000);
            return 1;
        } else {
            return 0;
        }
    }

    public final boolean t(String p5, java.util.List p6, java.util.List p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "taskConfig");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "postNameList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "postMsgList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "msg");
        this.l();
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), p5);
        int v1 = 0;
        if ((!p7.isEmpty()) && (!p6.isEmpty())) {
            com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.g = p8;
            com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.c.clear();
            com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.d.clear();
            com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.h = 0;
            com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.c.addAll(p6);
            com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsg.d.addAll(p7);
            if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
                if (!this.c()) {
                    android.app.Application v7_5 = com.yunke.helper.utils.AppUtils.a;
                    v7_5.n("com.ss.android.ugc.aweme");
                    com.yunke.util.ActivityUtil v6_13 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                    v6_13.a().f("启动抖音中...");
                    String v8_5 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_5, "mContext");
                    android.app.Application v7_6 = v7_5.i(v8_5);
                    long v2_1 = new StringBuilder();
                    v2_1.append("appVersion:");
                    v2_1.append(v7_6);
                    com.yunke.util.LogUtils.a.c(v2_1.toString());
                    String v8_7 = v6_13.a();
                    long v2_4 = new StringBuilder();
                    v2_4.append("已装版本：抖音V");
                    v2_4.append(v7_6);
                    v8_7.f(v2_4.toString());
                    android.app.Application v7_8 = com.yunke.helper.script.util.TiktokScriptUtil.a;
                    v7_8.h();
                    if (!this.c()) {
                        this.s();
                        com.yunke.rpa.api.By.a.P0(3000);
                        if (!this.c()) {
                            if (v7_8.p()) {
                                if (!this.c()) {
                                    com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_TIKTOK_SEND_MSG");
                                    v6_13.a().f("进入首页...");
                                    if (!this.c()) {
                                        this.u();
                                        if ((this.v()) || (this.v())) {
                                            if (!this.c()) {
                                                if (this.c()) {
                                                    return 0;
                                                }
                                                while (v1 < 8) {
                                                    this.n();
                                                    v1++;
                                                }
                                                if (this.j(p5)) {
                                                    int v5_3 = new android.content.Intent();
                                                    v5_3.setClassName(com.yunke.helper.a0.n().p().a(), "com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity");
                                                    android.app.Application v7_2 = com.yunke.helper.UiApp.mContext;
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "mContext");
                                                    com.yunke.util.ActivityUtil.a.a(v7_2, v5_3);
                                                }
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
                                } else {
                                    return 0;
                                }
                            } else {
                                v6_13.a().f("未找到主界面...");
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
                return 0;
            }
        } else {
            return 0;
        }
    }
}
