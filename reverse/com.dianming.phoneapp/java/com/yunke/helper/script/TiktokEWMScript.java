package com.yunke.helper.script;
public final class TiktokEWMScript {
    public static final com.yunke.helper.script.TiktokEWMScript a;
    private static String b;
    private static final java.util.List c;
    private static volatile boolean d;
    private static java.util.concurrent.Future e;
    private static java.util.concurrent.ScheduledExecutorService f;
    private static int g;
    public static final int h;

    static TiktokEWMScript()
    {
        com.yunke.helper.script.TiktokEWMScript.a = new com.yunke.helper.script.TiktokEWMScript();
        com.yunke.helper.script.TiktokEWMScript.b = "";
        String v3 = "拒绝";
        String v5 = "暂不公开";
        String v7 = "以后再说";
        String v9 = "知道了";
        String v11 = "仅在使用该应用时允许";
        com.yunke.helper.script.TiktokEWMScript.c = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"同意", "本次使用允许"}));
        com.yunke.helper.script.TiktokEWMScript.h = 8;
        return;
    }

    private TiktokEWMScript()
    {
        return;
    }

    public static synthetic void a()
    {
        com.yunke.helper.script.TiktokEWMScript.d();
        return;
    }

    private final boolean b()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            int v2_2 = com.yunke.helper.script.TiktokEWMScript.g;
            if (v2_2 == 0) {
                com.yunke.helper.script.TiktokEWMScript.g = (v2_2 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
                this.i(com.yunke.helper.script.TiktokEWMScript.b, 0);
            }
        }
        return v1;
    }

    private final void c()
    {
        int v0_1;
        int v0_0 = com.yunke.helper.script.TiktokEWMScript.f;
        if (v0_0 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.submit(new com.yunke.helper.script.f());
        }
        com.yunke.helper.script.TiktokEWMScript.e = v0_1;
        return;
    }

    private static final void d()
    {
        while ((!com.yunke.helper.script.TiktokEWMScript.d) && ((!com.yunke.helper.script.TiktokEWMScript.a.b()) && (!com.yunke.helper.script.TiktokEWMScript.d))) {
            java.util.Iterator v0_1 = com.yunke.helper.script.TiktokEWMScript.c.iterator();
            while (v0_1.hasNext()) {
                String v2_0 = com.yunke.helper.script.TiktokEWMScript.a;
                if ((!v2_0.b()) && (!com.yunke.helper.script.TiktokEWMScript.d)) {
                    try {
                        String v1_3 = v2_0.f(((String) v0_1.next()));
                    } catch (Exception) {
                        com.yunke.helper.script.TiktokEWMScript.a.n();
                    }
                    if (v1_3 != null) {
                        v1_3.s();
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------关闭弹窗");
                        Thread.sleep(50);
                    }
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------弹窗循环");
                }
            }
        }
        return;
    }

    private final boolean e()
    {
        boolean v0_2 = com.yunke.helper.script.Script.a.n();
        int v1_6 = new StringBuilder();
        v1_6.append("抖音---------相册选择");
        v1_6.append(1);
        com.yunke.util.j.a(v0_2, v1_6.toString());
        boolean v0_1 = com.yunke.rpa.api.By.a;
        v0_1.P0(3000);
        int v3_3 = com.yunke.rpa.uni.BySelector.Q(v0_1.q("TextView").n0("多选"), 0, 1, 0);
        if (v3_3 != 0) {
            v3_3.q0();
            v0_1.P0(1000);
        }
        if (!this.b()) {
            int v1_5 = v0_1.q("TextView").n0("所有照片").P(1000);
            if (v1_5 != 0) {
                int v3_6 = v1_5.u0();
                if (v3_6 == 0) {
                    v1_5.q0();
                } else {
                    v3_6.q0();
                }
                com.yunke.rpa.api.By.Q0(v0_1, 0, 1, 0);
                this.h();
                v0_1.P0(2000);
            }
            int v1_9 = com.yunke.rpa.uni.BySelector.Q(v0_1.q("androidx.viewpager.widget.ViewPager"), 0, 1, 0);
            if (v1_9 != 0) {
                boolean v0_4 = v1_9.I(v0_1.q("androidx.recyclerview.widget.RecyclerView"));
                if (v0_4) {
                    v0_4.size();
                    boolean v0_6 = ((com.yunke.rpa.uni.UiObject) v0_4.get(0));
                    int v1_10 = v0_6.p();
                    int v2_1 = 0;
                    while (v2_1 < v1_10) {
                        if (!this.b()) {
                            int v3_10;
                            int v3_9 = v0_6.o(v2_1);
                            if (v3_9 == 0) {
                                v3_10 = 0;
                            } else {
                                v3_9.q0();
                                v3_10 = kotlin.Unit.INSTANCE;
                            }
                            if (v3_10 != 0) {
                                v2_1++;
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    }
                    return this.g();
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    private final com.yunke.rpa.uni.UiObject f(String p8)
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

    private final boolean g()
    {
        do {
            com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
            v0_0.P0(1000);
            int v3_3 = v0_0.R0("同意授权").P(2000);
            if (v3_3 == 0) {
            } else {
                v3_3.q0();
                v0_0.P0(1000);
                com.yunke.rpa.uni.UiObject v0_4 = com.yunke.rpa.uni.BySelector.Q(v0_0.z("同意"), 0, 1, 0);
                if (v0_4 == null) {
                    return 0;
                } else {
                    v0_4.q0();
                    return 1;
                }
            }
        } while(v0_0.R0("该二维码已过期").P(3000) == null);
        com.yunke.rpa.uni.UiObject v0_2 = v0_0.R0("退出").P(3000);
        if (v0_2 != null) {
            v0_2.q0();
        }
        return 0;
    }

    private final boolean h()
    {
        int v0_0 = 0;
        while (v0_0 < 5) {
            com.yunke.rpa.api.By v1_1 = com.yunke.rpa.api.By.a;
            long v2_3 = com.yunke.common.b.b();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "getSaveDownFile()");
            long v2_1 = v1_1.R0(v2_3).m("TextView").P(500);
            if (v2_1 != 0) {
                v2_1.q0();
                break;
            } else {
                v1_1.P0(500);
                this.k();
                v1_1.P0(1500);
                v0_0++;
            }
        }
        return 1;
    }

    private final void i(String p3, boolean p4)
    {
        com.yunke.util.LogUtils v4_1;
        if (p4 != null) {
            v4_1 = 3;
        } else {
            v4_1 = -1;
        }
        StringBuilder v0_4 = new com.yunke.common.net.request.TaskCompleteBody();
        v0_4.setUserId(com.yunke.common.i.d().getUserId());
        v0_4.setTaskKey(p3);
        v0_4.setDoStatus(v4_1);
        String v3_5 = com.yunke.util.GsonUtils.a.d(com.yunke.common.net.d.with().O0(v0_4).execute().body());
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("上传数据---");
        v0_2.append(v3_5);
        com.yunke.util.LogUtils.a.c(v0_2.toString());
        return;
    }

    private final void j()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_2);
        v0_1.j(v2_1.toString());
        return;
    }

    private final void k()
    {
        com.yunke.rpa.api.By.M0(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
        return;
    }

    private final void l()
    {
        com.yunke.helper.script.TiktokEWMScript.d = 0;
        if (com.yunke.helper.script.TiktokEWMScript.f == null) {
            com.yunke.helper.script.TiktokEWMScript.f = java.util.concurrent.Executors.newSingleThreadScheduledExecutor();
        }
        this.c();
        return;
    }

    private final void n()
    {
        com.yunke.helper.script.TiktokEWMScript.d = 1;
        String v1_1 = com.yunke.helper.script.TiktokEWMScript.f;
        if (v1_1 != null) {
            v1_1.shutdownNow();
        }
        com.yunke.helper.script.TiktokEWMScript.f = 0;
        String v1_3 = com.yunke.helper.script.TiktokEWMScript.e;
        if (v1_3 != null) {
            v1_3.cancel(1);
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------停止弹窗");
        return;
    }

    public final boolean m(String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "taskConfig");
        this.j();
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), p7);
        if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
            if (!this.b()) {
                String v0_6 = com.yunke.helper.utils.AppUtils.a;
                v0_6.n("com.ss.android.ugc.aweme");
                boolean v7_8 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                v7_8.a().f("启动抖音中...");
                com.yunke.rpa.api.By v2_1 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "mContext");
                String v0_7 = v0_6.i(v2_1);
                kotlin.Unit v3_4 = new StringBuilder();
                v3_4.append("appVersion:");
                v3_4.append(v0_7);
                com.yunke.util.LogUtils.a.c(v3_4.toString());
                com.yunke.rpa.api.By v2_3 = v7_8.a();
                kotlin.Unit v3_7 = new StringBuilder();
                v3_7.append("已装版本：抖音V");
                v3_7.append(v0_7);
                v2_3.f(v3_7.toString());
                String v0_10 = com.yunke.helper.script.util.TiktokScriptUtil.a;
                v0_10.h();
                if (!this.b()) {
                    this.l();
                    com.yunke.rpa.api.By v2_5 = com.yunke.rpa.api.By.a;
                    v2_5.P0(5000);
                    if (!this.b()) {
                        if (v0_10.p()) {
                            if (!this.b()) {
                                v7_8.a().f("进入首页...");
                                if (!this.b()) {
                                    v7_8.a().f("正在进入搜索频道，请稍等...");
                                    kotlin.Unit v3_0 = 0;
                                    com.yunke.helper.script.util.TikTokStartUtil.d(com.yunke.helper.script.util.TikTokStartUtil.a, 0, 1, 0);
                                    boolean v7_15 = v2_5.q("android.widget.FrameLayout").v("扫一扫").P(2000);
                                    if (!v7_15) {
                                        return 0;
                                    } else {
                                        if ((!v7_15.isClickable()) || (!v7_15.isEnabled())) {
                                            v7_15.q0();
                                        } else {
                                            v7_15.s();
                                        }
                                        boolean v7_3 = v2_5.q("android.widget.TextView").n0("相册").P(1000);
                                        if (v7_3) {
                                            v7_3.q0();
                                            v3_0 = kotlin.Unit.INSTANCE;
                                        }
                                        if (v3_0 != null) {
                                            boolean v7_4 = this.e();
                                            this.i(com.yunke.helper.script.TiktokEWMScript.b, v7_4);
                                            return v7_4;
                                        } else {
                                            return 0;
                                        }
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            v7_8.a().f("未找到主界面...");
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
    }
}
