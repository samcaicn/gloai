package com.yunke.helper.script;
public final class XhsSearchNameScript {
    public static final com.yunke.helper.script.XhsSearchNameScript a;
    private static int b;
    private static long c;
    public static final int d;

    static XhsSearchNameScript()
    {
        com.yunke.helper.script.XhsSearchNameScript.a = new com.yunke.helper.script.XhsSearchNameScript();
        com.yunke.helper.script.XhsSearchNameScript.d = 8;
        return;
    }

    private XhsSearchNameScript()
    {
        return;
    }

    private final boolean b()
    {
        int v1_2;
        String v0_0 = com.yunke.helper.script.Script.a;
        if ((!v0_0.h()) && (v0_0.o())) {
            v1_2 = 0;
        } else {
            v1_2 = 1;
        }
        if (v1_2 != 0) {
            int v3_0 = com.yunke.helper.script.XhsSearchNameScript.b;
            if (v3_0 == 0) {
                com.yunke.helper.script.XhsSearchNameScript.b = (v3_0 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
            }
        }
        return v1_2;
    }

    private final void d(String p7)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_0 = System.currentTimeMillis();
        if ((v0_0 - com.yunke.helper.script.XhsSearchNameScript.c) > 1000) {
            com.yunke.helper.script.XhsSearchNameScript.c = v0_0;
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p7);
        }
        return;
    }

    private final boolean f(String p12)
    {
        this.d("正在启动小红书，请勿操作");
        StringBuilder v0_1 = com.yunke.helper.script.util.XhsScriptUtil.a;
        int v1_3 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "mContext");
        v0_1.i(v1_3);
        int v1_5 = com.yunke.helper.script.util.WeworkScriptUtil.a;
        v1_5.l();
        int v4 = 0;
        if (this.c()) {
            if (!this.b()) {
                String v3_2 = com.yunke.rpa.api.By.a;
                v3_2.P0(2000);
                v1_5.l();
                if (!this.b()) {
                    String v6_0;
                    v3_2.P0(1000);
                    this.d("正在进入搜索频道，请稍等...");
                    int v1_2 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "mContext");
                    v0_1.l(v1_2);
                    v3_2.P0(2000);
                    StringBuilder v0_5 = v3_2.q("EditText").r(1).P(5000);
                    String v2_1 = com.yunke.helper.script.Script.a;
                    String v5_2 = v2_1.n();
                    if (v0_5 == null) {
                        v6_0 = 0;
                    } else {
                        v6_0 = 1;
                    }
                    String v9_1 = new StringBuilder();
                    v9_1.append("进入搜索页searchEditNode!=null ");
                    v9_1.append(v6_0);
                    v9_1.append(" ");
                    com.yunke.util.j.a(v5_2, v9_1.toString());
                    if (v0_5 != null) {
                        v0_5.s();
                        v3_2.P0(1000);
                        v0_5.K0(p12, 0);
                        this.d("开始查用户，请稍等...");
                        StringBuilder v0_11 = v3_2.q("Button").n0("搜索").w0(1).P(3000);
                        String v2_2 = v2_1.n();
                        if (v0_11 != null) {
                            v4 = 1;
                        }
                        StringBuilder v0_13 = new StringBuilder();
                        v0_13.append("搜索页搜索点击   searchTvNode!=null ");
                        v0_13.append(v4);
                        v0_13.append("---");
                        v0_13.append(p12);
                        v0_13.append(" ");
                        com.yunke.util.j.a(v2_2, v0_13.toString());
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
    }

    public final void a()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.util.LogUtils.a;
        v0_0.c("尝试返回 ... ");
        String v1_3 = com.yunke.rpa.api.By.a;
        if (!v1_3.f()) {
            v0_0.c("尝试返回 ... 2222");
            com.yunke.rpa.uni.UiObject v0_3 = v1_3.q("android.widget.Button").v("返回").P(20);
            if (v0_3 != null) {
                v0_3.q0();
            }
        } else {
            v0_0.c("尝试返回 ... 1111");
            com.yunke.rpa.uni.UiObject v0_6 = v1_3.q("android.widget.Button").n0("取消").P(20);
            if (v0_6 != null) {
                v0_6.q0();
                return;
            }
        }
        return;
    }

    public final boolean c()
    {
        if (!com.yunke.helper.script.util.XhsScriptUtil.a.e()) {
            this.d("正在返回小红书首页，请勿操作");
            int v3 = 0;
            while (v3 <= 15) {
                if (!com.yunke.helper.script.Script.a.h()) {
                    if (!com.yunke.helper.script.util.XhsScriptUtil.a.e()) {
                        com.yunke.util.LogUtils.a.c("---开始返回首页---");
                        this.a();
                        com.yunke.rpa.api.By.a.P0(2000);
                        v3++;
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

    public final boolean e(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        return this.f(p2);
    }
}
