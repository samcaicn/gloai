package com.yunke.helper.script;
public final class XHSScriptSendPrivateMsg {
    public static final com.yunke.helper.script.XHSScriptSendPrivateMsg a;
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

    static XHSScriptSendPrivateMsg()
    {
        com.yunke.helper.script.XHSScriptSendPrivateMsg.a = new com.yunke.helper.script.XHSScriptSendPrivateMsg();
        com.yunke.helper.script.XHSScriptSendPrivateMsg.b = "";
        com.yunke.helper.script.XHSScriptSendPrivateMsg.c = new java.util.ArrayList();
        com.yunke.helper.script.XHSScriptSendPrivateMsg.d = new java.util.ArrayList();
        com.yunke.helper.script.XHSScriptSendPrivateMsg.f = 1;
        com.yunke.helper.script.XHSScriptSendPrivateMsg.g = "";
        String v4 = "拒绝";
        String v6 = "暂不公开";
        String v8 = "以后再说";
        String v10 = "知道了";
        String v12 = "仅在使用该应用时允许";
        com.yunke.helper.script.XHSScriptSendPrivateMsg.i = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"同意", "本次使用允许"}));
        com.yunke.helper.script.XHSScriptSendPrivateMsg.n = 8;
        return;
    }

    private XHSScriptSendPrivateMsg()
    {
        return;
    }

    public static synthetic void a()
    {
        com.yunke.helper.script.XHSScriptSendPrivateMsg.e();
        return;
    }

    private final boolean c()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = com.yunke.helper.script.XHSScriptSendPrivateMsg.m;
            if (v2_1 == null) {
                com.yunke.helper.script.XHSScriptSendPrivateMsg.m = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
                this.k(com.yunke.helper.script.XHSScriptSendPrivateMsg.b, 1);
            }
        }
        return v1;
    }

    private final void d()
    {
        int v0_1;
        int v0_0 = com.yunke.helper.script.XHSScriptSendPrivateMsg.l;
        if (v0_0 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.submit(new com.yunke.helper.script.j());
        }
        com.yunke.helper.script.XHSScriptSendPrivateMsg.k = v0_1;
        return;
    }

    private static final void e()
    {
        while ((!com.yunke.helper.script.XHSScriptSendPrivateMsg.j) && ((!com.yunke.helper.script.XHSScriptSendPrivateMsg.a.c()) && (!com.yunke.helper.script.XHSScriptSendPrivateMsg.j))) {
            java.util.Iterator v0_1 = com.yunke.helper.script.XHSScriptSendPrivateMsg.i.iterator();
            while (v0_1.hasNext()) {
                String v2_0 = com.yunke.helper.script.XHSScriptSendPrivateMsg.a;
                if ((!v2_0.c()) && (!com.yunke.helper.script.XHSScriptSendPrivateMsg.j)) {
                    try {
                        String v1_3 = v2_0.g(((String) v0_1.next()));
                    } catch (Exception) {
                        com.yunke.helper.script.XHSScriptSendPrivateMsg.a.u();
                    }
                    if (v1_3 != null) {
                        com.yunke.rpa.uni.UiObject.u(v1_3, 0, 0, 2, 0);
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "小红书---------关闭弹窗");
                        Thread.sleep(50);
                    }
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "小红书---------弹窗循环");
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
            this.h();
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

    private final boolean h()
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
                this.o();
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

    private final boolean j(String p16)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备查询好友");
        while (!this.c()) {
            if (com.yunke.helper.script.XHSScriptSendPrivateMsg.c.size() != 0) {
                if (com.yunke.helper.script.XHSScriptSendPrivateMsg.h <= 6) {
                    int v0_16 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").P(2000);
                    if (v0_16 != 0) {
                        int v3_3 = v0_16.p();
                        int v4_2 = com.yunke.helper.script.Script.a.n();
                        com.yunke.rpa.api.By v5_9 = new StringBuilder();
                        v5_9.append("count==");
                        v5_9.append(v3_3);
                        com.yunke.util.j.a(v4_2, v5_9.toString());
                        int v4_0 = 0;
                        while (v4_0 < v3_3) {
                            if (!this.c()) {
                                com.yunke.rpa.api.By v5_12 = v0_16.o(v4_0);
                                int v7 = (v3_3 - 1);
                                if (v4_0 != v7) {
                                    if (v5_12 != null) {
                                        if (v5_12.isVisibleToUser()) {
                                            com.yunke.rpa.api.By v5_13 = v5_12.N(com.yunke.rpa.api.By.a.q("android.widget.RelativeLayout"));
                                            if ((v5_13 != null) && (v5_13.isVisibleToUser())) {
                                                long v8_6 = v5_13.F();
                                                int v9_2 = com.yunke.helper.script.Script.a.n();
                                                String v10_7 = new StringBuilder();
                                                v10_7.append("count==");
                                                v10_7.append(v8_6);
                                                com.yunke.util.j.a(v9_2, v10_7.toString());
                                                if ((!android.text.TextUtils.isEmpty(v8_6)) && (v8_6 != 0)) {
                                                    int v9_5 = com.yunke.helper.script.XHSScriptSendPrivateMsg.c.size();
                                                    String v10_9 = 0;
                                                    while (v10_9 < v9_5) {
                                                        String v13_0 = ((String) com.yunke.helper.script.XHSScriptSendPrivateMsg.c.get(v10_9));
                                                        if (!kotlin.text.StringsKt.contains$default(v8_6, v13_0, 0, 2, 0)) {
                                                            v10_9++;
                                                        } else {
                                                            long v8_7 = 1;
                                                        }
                                                        if (v8_7 != 0) {
                                                            com.yunke.helper.script.XHSScriptSendPrivateMsg.c.remove(v13_0);
                                                            if ((!v5_13.isClickable()) || (!v5_13.isEnabled())) {
                                                                com.yunke.rpa.uni.UiObject.s0(v5_13, 0, 0, 2, 0);
                                                            } else {
                                                                com.yunke.rpa.uni.UiObject.u(v5_13, 0, 0, 2, 0);
                                                            }
                                                            if (!this.c()) {
                                                                if (this.q(p16)) {
                                                                    com.yunke.rpa.api.By v5_3 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                                    String v10_1 = new StringBuilder();
                                                                    v10_1.append(v13_0);
                                                                    v10_1.append("私信发送完成");
                                                                    v5_3.f(v10_1.toString());
                                                                    com.yunke.rpa.api.By v5_5 = com.yunke.helper.script.Script.a.n();
                                                                    String v10_4 = new StringBuilder();
                                                                    v10_4.append(v13_0);
                                                                    v10_4.append("私信发送完成");
                                                                    com.yunke.util.j.a(v5_5, v10_4.toString());
                                                                    com.yunke.rpa.api.By.a.P0(3000);
                                                                }
                                                                com.yunke.rpa.api.By v5_7 = com.yunke.rpa.api.By.a;
                                                                com.yunke.rpa.api.By.h(v5_7, 0, 0, 2, 0);
                                                                v5_7.P0(3000);
                                                                if (v4_0 == v7) {
                                                                    com.yunke.helper.script.XHSScriptSendPrivateMsg.h = (com.yunke.helper.script.XHSScriptSendPrivateMsg.h + 1);
                                                                    this.m();
                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入下一轮");
                                                                }
                                                            } else {
                                                                return 0;
                                                            }
                                                        }
                                                    }
                                                    v13_0 = "";
                                                    v8_7 = 0;
                                                }
                                            }
                                        } else {
                                            if (v4_0 == v7) {
                                                com.yunke.helper.script.XHSScriptSendPrivateMsg.h = (com.yunke.helper.script.XHSScriptSendPrivateMsg.h + 1);
                                                this.m();
                                                break;
                                            }
                                        }
                                    }
                                    v4_0++;
                                } else {
                                    com.yunke.helper.script.XHSScriptSendPrivateMsg.h = (com.yunke.helper.script.XHSScriptSendPrivateMsg.h + 1);
                                    this.m();
                                    break;
                                }
                            } else {
                                return 0;
                            }
                        }
                    } else {
                        return 0;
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
        com.yunke.rpa.api.By.I0(com.yunke.rpa.api.By.a, (com.blankj.utilcode.util.g1.d() / 2), ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4605380978949069210)), (com.blankj.utilcode.util.g1.d() / 2), 0, 1500, 0, 0, 64, 0);
        return;
    }

    private final boolean p(String p11, java.util.List p12)
    {
        String v11_1 = new java.util.ArrayList();
        v11_1.addAll(p12);
        while (v11_1.size() != 0) {
            boolean v1_0 = ((String) v11_1.get(0));
            v11_1.remove(v1_0);
            int v2_1 = com.yunke.rpa.api.By.a;
            int v4_3 = v2_1.q("EditText").o0("发消息").r(1).P(2000);
            if (v4_3 == 0) {
                v4_3 = v2_1.q("EditText").r0("输入你的问题").r(1).P(2000);
            }
            if (v4_3 == 0) {
                v4_3 = v2_1.q("EditText").r(1).P(2000);
            }
            String v6_0;
            com.yunke.helper.script.Script v3_3 = com.yunke.helper.script.Script.a;
            int v5_2 = v3_3.n();
            if (v4_3 == 0) {
                v6_0 = 0;
            } else {
                v6_0 = 1;
            }
            int v7_2 = new StringBuilder();
            v7_2.append("checkContacts eitNode =");
            v7_2.append(v6_0);
            v7_2.append(" ");
            com.yunke.util.j.a(v5_2, v7_2.toString());
            if (v4_3 != 0) {
                com.yunke.rpa.uni.UiObject.s0(v4_3, 0, 0, 2, 0);
                v2_1.P0(1000);
                v4_3.K0(v1_0, 0);
                v2_1.P0(1000);
                com.yunke.rpa.api.By.h(v2_1, 0, 0, 2, 0);
                v2_1.P0(1000);
                boolean v1_7 = v2_1.q("TextView").n0("发送").r(1).F(2000);
                if (v1_7) {
                    String v0_3;
                    if (v1_7.size() <= 1) {
                        v0_3 = v1_7.get(0);
                    } else {
                        v0_3 = v1_7.get(1);
                    }
                    String v0_4 = ((com.yunke.rpa.uni.UiObject) v0_3);
                    if (!this.c()) {
                        if ((!v0_4.isClickable()) || (!v0_4.isEnabled())) {
                            com.yunke.rpa.uni.UiObject.s0(v0_4, 0, 0, 2, 0);
                            com.yunke.util.j.a(v3_3.n(), "sendNode oldClicks=");
                        } else {
                            com.yunke.rpa.uni.UiObject.u(v0_4, 0, 0, 2, 0);
                            com.yunke.util.j.a(v3_3.n(), "sendNode click=");
                        }
                    } else {
                        return 0;
                    }
                } else {
                    com.yunke.rpa.api.By.h(v2_1, 0, 0, 2, 0);
                    String v11_2 = v3_3.n();
                    boolean v1_2 = new StringBuilder();
                    v1_2.append("发送私信 =");
                    v1_2.append(1);
                    v1_2.append(" ");
                    com.yunke.util.j.a(v11_2, v1_2.toString());
                    return 0;
                }
            } else {
                com.yunke.rpa.api.By.h(v2_1, 0, 0, 2, 0);
                return 0;
            }
        }
        return 1;
    }

    private final boolean q(String p6)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发送私信内容");
        com.yunke.rpa.api.By v0_2 = com.yunke.rpa.api.By.a;
        long v1_1 = com.yunke.rpa.uni.BySelector.G(v0_2.q("TextView").o0(com.yunke.helper.script.XHSScriptSendPrivateMsg.g), 0, 1, 0);
        if ((v1_1 != 0) && (!v1_1.isEmpty())) {
            if (com.yunke.helper.script.XHSScriptSendPrivateMsg.f) {
                if (this.p(p6, com.yunke.helper.script.XHSScriptSendPrivateMsg.d)) {
                    v0_2.P0(2000);
                } else {
                    return 0;
                }
            }
            if (com.yunke.helper.script.XHSScriptSendPrivateMsg.e) {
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

    private final boolean r(String p1)
    {
        return 1;
    }

    private final void s()
    {
        com.yunke.helper.script.XHSScriptSendPrivateMsg.j = 0;
        if (com.yunke.helper.script.XHSScriptSendPrivateMsg.l == null) {
            com.yunke.helper.script.XHSScriptSendPrivateMsg.l = java.util.concurrent.Executors.newSingleThreadScheduledExecutor();
        }
        this.d();
        return;
    }

    private final void u()
    {
        com.yunke.helper.script.XHSScriptSendPrivateMsg.j = 1;
        String v1_1 = com.yunke.helper.script.XHSScriptSendPrivateMsg.l;
        if (v1_1 != null) {
            v1_1.shutdownNow();
        }
        com.yunke.helper.script.XHSScriptSendPrivateMsg.l = 0;
        String v1_3 = com.yunke.helper.script.XHSScriptSendPrivateMsg.k;
        if (v1_3 != null) {
            v1_3.cancel(1);
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "小红书---------停止弹窗");
        return;
    }

    private final boolean v()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入消息列表页");
        int v0_3 = com.yunke.rpa.api.By.a;
        long v1_2 = v0_3.D("消息，").d0("com.xingin.xhs").m("android.view.ViewGroup").P(200);
        if (v1_2 != 0) {
            com.yunke.rpa.uni.UiObject.s0(v1_2, 0, 0, 2, 0);
            v0_3.P0(1000);
            return 1;
        } else {
            return 0;
        }
    }

    public final void b()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.util.LogUtils.a;
        v0_0.c("尝试返回 ... ");
        String v1_3 = com.yunke.rpa.api.By.a;
        if (!com.yunke.rpa.api.By.h(v1_3, 0, 0, 2, 0)) {
            v0_0.c("尝试返回 ... 2222");
            com.yunke.rpa.uni.UiObject v0_3 = v1_3.q("android.widget.Button").v("返回").P(20);
            if (v0_3 != null) {
                com.yunke.rpa.uni.UiObject.s0(v0_3, 0, 0, 2, 0);
            }
        } else {
            v0_0.c("尝试返回 ... 1111");
            com.yunke.rpa.uni.UiObject v0_6 = v1_3.q("android.widget.Button").n0("取消").P(20);
            if (v0_6 != null) {
                com.yunke.rpa.uni.UiObject.s0(v0_6, 0, 0, 2, 0);
                return;
            }
        }
        return;
    }

    public final boolean i()
    {
        if (!com.yunke.helper.script.util.XhsScriptUtil.a.e()) {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在返回小红书首页，请勿操作");
            int v3_0 = 0;
            while (v3_0 <= 15) {
                if (!com.yunke.helper.script.Script.a.h()) {
                    if (!com.yunke.helper.script.util.XhsScriptUtil.a.e()) {
                        com.yunke.util.LogUtils.a.c("---开始返回首页---");
                        this.b();
                        com.yunke.rpa.api.By.a.P0(2000);
                        v3_0++;
                    } else {
                        com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
                        return 1;
                    }
                } else {
                    return 1;
                }
            }
            return 0;
        } else {
            com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
            return 1;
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
            com.yunke.helper.script.XHSScriptSendPrivateMsg.g = p8;
            com.yunke.helper.script.XHSScriptSendPrivateMsg.c.clear();
            com.yunke.helper.script.XHSScriptSendPrivateMsg.d.clear();
            com.yunke.helper.script.XHSScriptSendPrivateMsg.h = 0;
            com.yunke.helper.script.XHSScriptSendPrivateMsg.c.addAll(p6);
            com.yunke.helper.script.XHSScriptSendPrivateMsg.d.addAll(p7);
            if (com.blankj.utilcode.util.h.R("com.xingin.xhs")) {
                if (!this.c()) {
                    com.yunke.util.ActivityUtil v6_13 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                    v6_13.a().f("正在启动小红书...");
                    com.yunke.helper.utils.WindowConsoleLogUtils v8_5 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_5, "mContext");
                    com.yunke.helper.script.util.XhsScriptUtil.a.i(v8_5);
                    com.yunke.helper.utils.WindowConsoleLogUtils v8_6 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_6, "mContext");
                    android.app.Application v7_6 = com.yunke.helper.utils.AppUtils.a.l(v8_6);
                    long v2_1 = new StringBuilder();
                    v2_1.append("appVersion:");
                    v2_1.append(v7_6);
                    com.yunke.util.LogUtils.a.c(v2_1.toString());
                    com.yunke.helper.utils.WindowConsoleLogUtils v8_8 = v6_13.a();
                    long v2_4 = new StringBuilder();
                    v2_4.append("已装版本：小红书V");
                    v2_4.append(v7_6);
                    v8_8.f(v2_4.toString());
                    com.yunke.helper.script.util.WeworkScriptUtil.a.l();
                    if (!this.c()) {
                        this.s();
                        com.yunke.rpa.api.By.a.P0(3000);
                        if (this.i()) {
                            if (!this.c()) {
                                if (!this.c()) {
                                    v6_13.a().f("进入首页...");
                                    if (!this.c()) {
                                        this.u();
                                        if ((this.v()) || (this.v())) {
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
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装小红书");
                return 0;
            }
        } else {
            return 0;
        }
    }
}
