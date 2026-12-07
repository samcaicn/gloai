package com.yunke.helper.script;
public final class TiktokSearchNameScript {
    public static final com.yunke.helper.script.TiktokSearchNameScript a;
    private static long b;
    private static int c;
    private static boolean d;
    public static final int e;

    static TiktokSearchNameScript()
    {
        com.yunke.helper.script.TiktokSearchNameScript.a = new com.yunke.helper.script.TiktokSearchNameScript();
        com.yunke.helper.script.TiktokSearchNameScript.e = 8;
        return;
    }

    private TiktokSearchNameScript()
    {
        return;
    }

    private final boolean a()
    {
        if (!com.yunke.helper.script.TiktokSearchNameScript.d) {
            int v2_0;
            String v0_2 = com.yunke.helper.script.Script.a;
            if ((!v0_2.h()) && (v0_2.o())) {
                v2_0 = 0;
            } else {
                v2_0 = 1;
            }
            if (v2_0 != 0) {
                int v3_0 = com.yunke.helper.script.TiktokSearchNameScript.c;
                if (v3_0 == 0) {
                    com.yunke.helper.script.TiktokSearchNameScript.c = (v3_0 + 1);
                    com.yunke.util.j.a(v0_2.n(), "任务主动中断");
                }
            }
            return v2_0;
        } else {
            return 1;
        }
    }

    private final void b(String p7)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_0 = System.currentTimeMillis();
        if ((v0_0 - com.yunke.helper.script.TiktokSearchNameScript.b) > 1000) {
            com.yunke.helper.script.TiktokSearchNameScript.b = v0_0;
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p7);
        }
        return;
    }

    public final boolean c(String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "name");
        if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
            long v1_6 = com.yunke.helper.utils.AppUtils.a;
            int v3_3 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "mContext");
            int v3_0 = v1_6.i(v3_3);
            boolean v5_1 = new StringBuilder();
            v5_1.append("appVersion:");
            v5_1.append(v3_0);
            com.yunke.util.LogUtils.a.c(v5_1.toString());
            String v4_2 = new StringBuilder();
            v4_2.append("已装版本：抖音V");
            v4_2.append(v3_0);
            this.b(v4_2.toString());
            v1_6.n("com.ss.android.ugc.aweme");
            this.b("启动抖音中，请稍等...");
            if (!this.a()) {
                com.yunke.rpa.api.By v0_4 = com.yunke.helper.script.util.TiktokScriptUtil.a;
                v0_4.h();
                if (v0_4.p()) {
                    if (!this.a()) {
                        String v6_1;
                        this.b("正在进入搜索频道，请稍等...");
                        com.yunke.helper.script.util.TikTokStartUtil.d(com.yunke.helper.script.util.TikTokStartUtil.a, 0, 1, 0);
                        com.yunke.rpa.api.By v0_9 = com.yunke.rpa.api.By.a;
                        long v1_5 = v0_9.q("EditText").r(1).P(4000);
                        String v4_4 = com.yunke.helper.script.Script.a;
                        boolean v5_4 = v4_4.n();
                        if (v1_5 == 0) {
                            v6_1 = 0;
                        } else {
                            v6_1 = 1;
                        }
                        String v7_1 = new StringBuilder();
                        v7_1.append("checkTiktokHome   searchEditNode!=null ");
                        v7_1.append(v6_1);
                        v7_1.append(" ");
                        com.yunke.util.j.a(v5_4, v7_1.toString());
                        if (v1_5 != 0) {
                            if (!this.a()) {
                                String v4_5 = v4_4.n();
                                boolean v5_6 = v1_5.s();
                                String v10_3 = v1_5.K0(p10, 0);
                                long v1_8 = new StringBuilder();
                                v1_8.append("checkTiktokHome   searchClickState click ");
                                v1_8.append(v5_6);
                                v1_8.append(" text=");
                                v1_8.append(v10_3);
                                v1_8.append(" ");
                                com.yunke.util.j.a(v4_5, v1_8.toString());
                                v0_9.P0(1000);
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
                    this.b("未找到主界面...");
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            this.b("未安装抖音...");
            return 0;
        }
    }
}
