package com.yunke.helper.script.util;
public final class MultipleAccountSelectionUtil {
    public static final com.yunke.helper.script.util.MultipleAccountSelectionUtil a = None;
    public static final String b = "com.miui.securitycore";
    public static final String c = "com.huawei.android.internal.app";
    public static final String d = "com.android.intentresolver";
    public static final String e = "com.vivo.doubleinstance";
    public static final String f = "com.hihonor.android.internal.app";
    public static final String g = "tv.danmaku.bili";
    public static final String h = "com.dianping.v1";
    public static final String i = "哔哩哔哩";
    public static final String j = "微信";
    public static final String k = "抖音";
    public static final String l = "TikTok";
    public static final String m = "小红书";
    public static final String n = "快手";
    public static final String o = "企业微信";
    public static final int p;

    static MultipleAccountSelectionUtil()
    {
        com.yunke.helper.script.util.MultipleAccountSelectionUtil.a = new com.yunke.helper.script.util.MultipleAccountSelectionUtil();
        return;
    }

    private MultipleAccountSelectionUtil()
    {
        return;
    }

    public static synthetic Object A(com.yunke.helper.script.util.MultipleAccountSelectionUtil p0, String p1, int p2, boolean p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.z(p1, p2, p3, p4);
    }

    public static synthetic int d(com.yunke.helper.script.util.MultipleAccountSelectionUtil p0, String p1, String p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.c(p1, p2, p3);
    }

    private final boolean e(java.util.List p9, String p10, int p11, boolean p12)
    {
        int v1_2;
        if (p9 == null) {
            v1_2 = 0;
        } else {
            v1_2 = Integer.valueOf(p9.size());
        }
        String v2_2 = new StringBuilder();
        v2_2.append("---itemsList---size: ");
        v2_2.append(v1_2);
        com.yunke.util.j.c("AutoTaskQueueService", v2_2.toString());
        if (p9 != null) {
            java.util.Iterator v3_0 = p9.iterator();
            while (v3_0.hasNext()) {
                boolean v5_4;
                com.yunke.rpa.uni.UiObject v4_2 = ((com.yunke.rpa.uni.UiObject) v3_0.next());
                boolean v5_0 = v4_2.Q0();
                int v6_1 = new StringBuilder();
                v6_1.append("item----");
                v6_1.append(v5_0);
                com.yunke.util.j.c("AutoTaskQueueService", v6_1.toString());
                if (!android.text.TextUtils.isEmpty(v4_2.Q0())) {
                    v5_4 = v4_2.Q0();
                } else {
                    v5_4 = v4_2.F();
                }
                if (v5_4) {
                    int v6_3 = new StringBuilder();
                    v6_3.append("textOrDesc----");
                    v6_3.append(v5_4);
                    com.yunke.util.j.c("AutoTaskQueueService", v6_3.toString());
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_4, p10)) {
                        if ((kotlin.text.StringsKt.contains$default(v5_4, p10, 0, 2, 0)) && (p11 > 0)) {
                            com.yunke.util.j.c("AutoTaskQueueService", "item----22222");
                            if (!p12) {
                                v4_2.q0();
                                com.yunke.util.j.c("AutoTaskQueueService", "item----22222---item.oldClicks()");
                            }
                            return 1;
                        }
                    } else {
                        if (p11 != 0) {
                            if ((kotlin.jvm.internal.Intrinsics.areEqual(v4_2, kotlin.collections.CollectionsKt.last(p9))) && (p11 > 0)) {
                                com.yunke.util.j.c("AutoTaskQueueService", "---有可能名字一样，直接点吧");
                                if (!p12) {
                                    v4_2.q0();
                                }
                                return 1;
                            }
                        } else {
                            com.yunke.util.j.c("AutoTaskQueueService", "item----11111");
                            if (!p12) {
                                v4_2.q0();
                            }
                            return 1;
                        }
                    }
                }
            }
        }
        return 0;
    }

    private final boolean f()
    {
        if (com.yunke.rpa.api.By.a.S0("选择要使用的应用程序").m("android.widget.TextView").P(-1) == null) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean g(String p3)
    {
        if (com.yunke.rpa.api.By.a.x0(p3).P(-1) == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public static synthetic int k(com.yunke.helper.script.util.MultipleAccountSelectionUtil p0, String p1, int p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.j(p1, p2, p3);
    }

    public static synthetic int m(com.yunke.helper.script.util.MultipleAccountSelectionUtil p0, String p1, int p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.l(p1, p2, p3);
    }

    public static synthetic int o(com.yunke.helper.script.util.MultipleAccountSelectionUtil p0, String p1, int p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.n(p1, p2, p3);
    }

    public static synthetic int q(com.yunke.helper.script.util.MultipleAccountSelectionUtil p0, String p1, int p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.p(p1, p2, p3);
    }

    public static synthetic int s(com.yunke.helper.script.util.MultipleAccountSelectionUtil p0, String p1, int p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.r(p1, p2, p3);
    }

    public static synthetic int u(com.yunke.helper.script.util.MultipleAccountSelectionUtil p0, String p1, int p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.t(p1, p2, p3);
    }

    public static synthetic int x(com.yunke.helper.script.util.MultipleAccountSelectionUtil p0, String p1, int p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.w(p1, p2, p3);
    }

    public final void a(String p14, int p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "appName");
        boolean v0_5 = new StringBuilder();
        v0_5.append("------chooseApp----");
        v0_5.append(p14);
        v0_5.append("----");
        v0_5.append(p15);
        com.yunke.util.j.c("AutoTaskQueueService", v0_5.toString());
        this.v(2000);
        boolean v0_2 = com.yunke.helper.script.Script.a;
        String v2_1 = v0_2.h();
        int v3_2 = new StringBuilder();
        v3_2.append("------chooseApp----11111---Script.checkInterrupt()--");
        v3_2.append(v2_1);
        com.yunke.util.j.c("AutoTaskQueueService", v3_2.toString());
        if (!v0_2.h()) {
            com.yunke.util.j.c("AutoTaskQueueService", "------chooseApp----22222");
            if (!this.g("com.miui.securitycore")) {
                if (!this.g("com.huawei.android.internal.app")) {
                    if (!this.g("com.android.intentresolver")) {
                        if (!this.g("com.vivo.doubleinstance")) {
                            if (!this.g("com.hihonor.android.internal.app")) {
                                if ((!this.f()) && (!com.yunke.common.utils.b0.b("key_motorola", 0))) {
                                    com.yunke.helper.script.util.MultipleAccountSelectionUtil.k(this, p14, p15, 0, 4, 0);
                                    return;
                                } else {
                                    com.yunke.helper.script.util.MultipleAccountSelectionUtil.s(this, p14, p15, 0, 4, 0);
                                    return;
                                }
                            } else {
                                com.yunke.helper.script.util.MultipleAccountSelectionUtil.m(this, p14, p15, 0, 4, 0);
                                return;
                            }
                        } else {
                            com.yunke.helper.script.util.MultipleAccountSelectionUtil.u(this, p14, p15, 0, 4, 0);
                            return;
                        }
                    } else {
                        com.yunke.helper.script.util.MultipleAccountSelectionUtil.x(this, p14, p15, 0, 4, 0);
                        return;
                    }
                } else {
                    com.yunke.helper.script.util.MultipleAccountSelectionUtil.o(this, p14, p15, 0, 4, 0);
                    return;
                }
            } else {
                com.yunke.helper.script.util.MultipleAccountSelectionUtil.q(this, p14, p15, 0, 4, 0);
                return;
            }
        } else {
            return;
        }
    }

    public final int b(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "appName");
        return this.c(p2, p3, 0);
    }

    public final int c(String p5, String p6, boolean p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "appName");
        int v0_5 = new StringBuilder();
        v0_5.append("packageName:");
        v0_5.append(p5);
        v0_5.append(" -- appName: ");
        v0_5.append(p6);
        v0_5.append("---");
        v0_5.append(p7);
        com.yunke.util.j.c("AutoTaskQueueService", v0_5.toString());
        if (p7 != 0) {
            com.yunke.util.j.c("AutoTaskQueueService", "忽略2500毫秒");
        } else {
            com.yunke.helper.utils.AppUtils.a.n(p5);
            this.v(2500);
            com.yunke.util.j.c("AutoTaskQueueService", "没有忽略2500毫秒");
        }
        com.yunke.helper.script.util.WeworkScriptUtil.a.l();
        int v5_4 = com.yunke.helper.script.Script.a;
        if (!v5_4.h()) {
            if (!this.h(p6)) {
                if (!v5_4.h()) {
                    if (!this.g("com.miui.securitycore")) {
                        if (!this.g("com.huawei.android.internal.app")) {
                            if (!this.g("com.android.intentresolver")) {
                                if (!this.g("com.vivo.doubleinstance")) {
                                    if (!this.g("com.hihonor.android.internal.app")) {
                                        if (!this.f()) {
                                            return this.j(p6, 0, 1);
                                        } else {
                                            return this.r(p6, 0, 1);
                                        }
                                    } else {
                                        return this.l(p6, 0, 1);
                                    }
                                } else {
                                    return this.t(p6, 0, 1);
                                }
                            } else {
                                return this.w(p6, 0, 1);
                            }
                        } else {
                            return this.n(p6, 0, 1);
                        }
                    } else {
                        return this.p(p6, 0, 1);
                    }
                } else {
                    return 0;
                }
            } else {
                com.yunke.util.j.c("AutoTaskQueueService", "--isWechatMainUi--");
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final boolean h(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "appName");
        if ((com.yunke.helper.util.WechatUI.ID_MAIN_ADDRESSBOOK == null) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p2, "微信")) || (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MAIN_ADDRESSBOOK) == null))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void i(String p4, String p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "appName");
        String v0_6 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_5 = new StringBuilder();
        v1_5.append("正在启动");
        v1_5.append(p5);
        v0_6.f(v1_5.toString());
        String v0_2 = new StringBuilder();
        v0_2.append("packageName:");
        v0_2.append(p4);
        v0_2.append(" -- appName: ");
        v0_2.append(p5);
        v0_2.append(" -- index: ");
        v0_2.append(p6);
        com.yunke.util.j.c("AutoTaskQueueService", v0_2.toString());
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, "微信")) {
            com.yunke.helper.utils.AppUtils.a.n(p4);
            return;
        } else {
            com.yunke.helper.util.g.S(com.yunke.helper.UiApp.mContext);
            return;
        }
    }

    public final int j(String p7, int p8, boolean p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "packageName");
        java.util.List v0_6 = new StringBuilder();
        v0_6.append("---openGeneralApp---packageName");
        v0_6.append(p7);
        v0_6.append("---index");
        v0_6.append(p8);
        com.yunke.util.j.c("AutoTaskQueueService", v0_6.toString());
        java.util.List v0_2 = com.yunke.rpa.api.By.a;
        java.util.List v1_2 = com.yunke.rpa.uni.BySelector.G(v0_2.S0(p7), 0, 1, 0);
        if (!this.e(v1_2, p7, p8, p9)) {
            java.util.List v0_5 = com.yunke.rpa.uni.BySelector.G(v0_2.A(p7), 0, 1, 0);
            this.e(v0_5, p7, p8, p9);
            if (v0_5 == null) {
                return 0;
            } else {
                return v0_5.size();
            }
        } else {
            if (v1_2 == null) {
                return 0;
            } else {
                return v1_2.size();
            }
        }
    }

    public final int l(String p4, int p5, boolean p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "packageName");
        int v0_5 = new StringBuilder();
        v0_5.append("--openHuaWeiRongYao---packageName");
        v0_5.append(p4);
        com.yunke.util.j.c("AutoTaskQueueService", v0_5.toString());
        com.yunke.rpa.uni.UiObject v4_2 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("TextView").n0(p4), 0, 1, 0);
        if (p6 == 0) {
            if ((v4_2 != null) && ((!v4_2.isEmpty()) && (p5 < v4_2.size()))) {
                ((com.yunke.rpa.uni.UiObject) v4_2.get(p5)).q0();
            }
            return 0;
        } else {
            if (v4_2 == null) {
                return 0;
            } else {
                return v4_2.size();
            }
        }
    }

    public final int n(String p8, int p9, boolean p10)
    {
        String v4_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "packageName");
        com.yunke.util.j.c("AutoTaskQueueService", "--openHuaweiWechat--");
        com.yunke.util.LogUtils v0_4 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_2 = v0_4.q("TextView").v(p8).w0(1).P(-1);
        com.yunke.util.LogUtils v0_1 = v0_4.q("TextView");
        int v1_1 = new StringBuilder();
        v1_1.append(p8);
        v1_1.append("分身");
        com.yunke.rpa.uni.UiObject v8_5 = v0_1.v(v1_1.toString()).w0(1).P(-1);
        com.yunke.util.LogUtils v0_3 = com.yunke.util.LogUtils.a;
        int v1_3 = 0;
        if (v2_2 == null) {
            v4_1 = 0;
        } else {
            v4_1 = 1;
        }
        String v4_3;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("wx1--");
        v5_1.append(v4_1);
        v0_3.c(v5_1.toString());
        if (v8_5 == null) {
            v4_3 = 0;
        } else {
            v4_3 = 1;
        }
        StringBuilder v5_3 = new StringBuilder();
        v5_3.append("wx2--");
        v5_3.append(v4_3);
        v0_3.c(v5_3.toString());
        if (!p10) {
            if (p9 != 0) {
                if (v8_5 != null) {
                    v8_5.q0();
                }
            } else {
                if (v2_2 != null) {
                    v2_2.q0();
                }
            }
        }
        if (v2_2 != null) {
            v1_3 = 1;
        }
        if (v8_5 != null) {
            v1_3++;
        }
        return v1_3;
    }

    public final int p(String p8, int p9, boolean p10)
    {
        String v4_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "packageName");
        com.yunke.util.j.c("AutoTaskQueueService", "--openMiuiWechat--");
        com.yunke.util.LogUtils v0_4 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_2 = v0_4.q("android.widget.ImageView").v(p8).w0(1).P(-1);
        com.yunke.util.LogUtils v0_1 = v0_4.q("android.widget.ImageView");
        int v1_1 = new StringBuilder();
        v1_1.append("双开");
        v1_1.append(p8);
        com.yunke.rpa.uni.UiObject v8_4 = v0_1.v(v1_1.toString()).w0(1).P(-1);
        com.yunke.util.LogUtils v0_3 = com.yunke.util.LogUtils.a;
        int v1_3 = 0;
        if (v2_2 == null) {
            v4_1 = 0;
        } else {
            v4_1 = 1;
        }
        String v4_3;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("wx1--");
        v5_1.append(v4_1);
        v0_3.c(v5_1.toString());
        if (v8_4 == null) {
            v4_3 = 0;
        } else {
            v4_3 = 1;
        }
        StringBuilder v5_3 = new StringBuilder();
        v5_3.append("wx2--");
        v5_3.append(v4_3);
        v0_3.c(v5_3.toString());
        if (!p10) {
            if (p9 != 0) {
                if (v8_4 != null) {
                    v8_4.q0();
                }
            } else {
                if (v2_2 != null) {
                    v2_2.q0();
                }
            }
        }
        if (v2_2 != null) {
            v1_3 = 1;
        }
        if (v8_4 != null) {
            v1_3++;
        }
        return v1_3;
    }

    public final int r(String p10, int p11, boolean p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "packageName");
        java.util.ArrayList v0_5 = new StringBuilder();
        v0_5.append("---openMtlaWechat---packageName");
        v0_5.append(p10);
        v0_5.append("---index");
        v0_5.append(p11);
        com.yunke.util.j.c("AutoTaskQueueService", v0_5.toString());
        java.util.ArrayList v0_3 = new java.util.ArrayList();
        this.v(1000);
        java.util.Iterator v2_1 = com.yunke.rpa.api.By.a;
        String v4_1 = v2_1.q("android.widget.ListView").P(-1);
        if (v4_1 != null) {
            v4_1.C0();
        }
        String v10_1;
        this.v(1500);
        v2_1.F0();
        String v3_2 = v2_1.q("android.widget.ListView").P(-1);
        if (v3_2 == null) {
            v10_1 = 0;
        } else {
            java.util.Iterator v2_4 = v3_2.I(v2_1.q("android.widget.TextView").o0(p10));
            String v3_3 = v2_4.size();
            String v4_4 = new StringBuilder();
            v4_4.append("--Matching items count: ");
            v4_4.append(v3_3);
            v4_4.append("--");
            com.yunke.util.j.c("AutoTaskQueueService", v4_4.toString());
            java.util.Iterator v2_5 = v2_4.iterator();
            while (v2_5.hasNext()) {
                String v4_8 = ((com.yunke.rpa.uni.UiObject) v2_5.next());
                boolean v5_2 = v4_8.Q0();
                String v6_1 = new StringBuilder();
                v6_1.append("--Item text: ");
                v6_1.append(v5_2);
                v6_1.append("--");
                com.yunke.util.j.c("AutoTaskQueueService", v6_1.toString());
                if (p12) {
                    if (!v0_3.contains(v4_8.Q0())) {
                        v0_3.add(v4_8.Q0());
                    }
                } else {
                    boolean v5_6;
                    if (p11 <= null) {
                        v5_6 = p10;
                    } else {
                        boolean v5_8 = new StringBuilder();
                        v5_8.append(p10);
                        v5_8.append(" ");
                        v5_8.append(p11);
                        v5_6 = v5_8.toString();
                    }
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v4_8.Q0(), v5_6)) {
                        com.yunke.util.j.c("AutoTaskQueueService", "----click----");
                        v4_8.q0();
                        break;
                    }
                }
            }
            v10_1 = kotlin.Unit.INSTANCE;
        }
        if (v10_1 == null) {
            com.yunke.util.LogUtils.a.c("ListView not found");
        }
        return v0_3.size();
    }

    public final int t(String p11, int p12, boolean p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "packageName");
        kotlin.jvm.internal.Ref$ObjectRef v0_2 = new kotlin.jvm.internal.Ref$ObjectRef();
        kotlin.jvm.internal.Ref$ObjectRef v1_1 = new kotlin.jvm.internal.Ref$ObjectRef();
        com.yunke.rpa.api.By v2_5 = new StringBuilder();
        v2_5.append("--openOppoTwo---packageName");
        v2_5.append(p11);
        com.yunke.util.j.c("AutoTaskQueueService", v2_5.toString());
        com.yunke.rpa.api.By v2_2 = com.yunke.helper.accessibility.n.W("android:id/text1");
        int v3_0 = 0;
        if (v2_2 != null) {
            Object v4_0 = v2_2.iterator();
            do {
                boolean v5_1;
                Object v6 = 0;
                if (!v4_0.hasNext()) {
                    v5_1 = 0;
                    break;
                } else {
                    v5_1 = v4_0.next();
                }
            } while(!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.accessibility.n.g0(((android.view.accessibility.AccessibilityNodeInfo) v5_1)).toString(), p11));
            v0_2.element = v5_1;
            com.yunke.rpa.api.By v2_3 = v2_2.iterator();
            while (v2_3.hasNext()) {
                Object v4_2 = v2_3.next();
                boolean v5_3 = ((android.view.accessibility.AccessibilityNodeInfo) v4_2);
                String v7_6 = com.yunke.helper.accessibility.n.g0(v5_3).toString();
                String v8_1 = new StringBuilder();
                v8_1.append("·");
                v8_1.append(p11);
                if (!kotlin.text.StringsKt.endsWith$default(v7_6, v8_1.toString(), 0, 2, 0)) {
                    boolean v5_5 = com.yunke.helper.accessibility.n.g0(v5_3).toString();
                    String v7_9 = new StringBuilder();
                    v7_9.append(p11);
                    v7_9.append("(");
                    if (kotlin.text.StringsKt.startsWith$default(v5_5, v7_9.toString(), 0, 2, 0)) {
                    }
                }
                v6 = v4_2;
                break;
            }
            v1_1.element = v6;
        }
        if (p13 == null) {
            if (p12 == null) {
                com.yunke.rpa.api.By v13_1 = v0_2.element;
                if (v13_1 != null) {
                    com.yunke.rpa.api.By v13_3 = com.yunke.rpa.api.By.a.y(((android.view.accessibility.AccessibilityNodeInfo) v13_1));
                    if (v13_3 != null) {
                        v13_3.q0();
                    }
                }
            }
            if (p12 == 1) {
                com.yunke.rpa.uni.UiObject v12_4 = v1_1.element;
                if (v12_4 != null) {
                    com.yunke.rpa.uni.UiObject v12_6 = com.yunke.rpa.api.By.a.y(((android.view.accessibility.AccessibilityNodeInfo) v12_4));
                    if (v12_6 != null) {
                        v12_6.q0();
                    }
                }
            }
        }
        if (((android.view.accessibility.AccessibilityNodeInfo) v0_2.element) != null) {
            v3_0 = 1;
        }
        if (((android.view.accessibility.AccessibilityNodeInfo) v1_1.element) != null) {
            v3_0++;
        }
        return v3_0;
    }

    public final void v(long p2)
    {
        try {
            com.yunke.rpa.api.By.a.P0(p2);
        } catch (Exception) {
        }
        return;
    }

    public final int w(String p10, int p11, boolean p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "packageName");
        com.yunke.rpa.uni.BySelector v0_3 = new StringBuilder();
        v0_3.append("--openVivoWechat---packageName");
        v0_3.append(p10);
        com.yunke.util.j.c("AutoTaskQueueService", v0_3.toString());
        com.yunke.rpa.uni.BySelector v0_1 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_3 = v0_1.q("TextView").n0(p10).w0(1).P(-1);
        com.yunke.rpa.uni.UiObject v6_0 = v0_1.q("TextView");
        String v7_1 = new StringBuilder();
        v7_1.append("·");
        v7_1.append(p10);
        com.yunke.rpa.uni.UiObject v6_3 = v6_0.o0(v7_1.toString()).w0(1).P(-1);
        if (v6_3 == null) {
            com.yunke.rpa.uni.UiObject v6_4 = v0_1.q("TextView");
            String v7_4 = new StringBuilder();
            v7_4.append(p10);
            v7_4.append("(");
            v6_3 = v6_4.o0(v7_4.toString()).w0(1).P(-1);
            if (v6_3 == null) {
                com.yunke.rpa.uni.BySelector v0_4 = v0_1.q("TextView");
                StringBuilder v1_3 = new StringBuilder();
                v1_3.append(p10);
                v1_3.append("2");
                v6_3 = v0_4.o0(v1_3.toString()).w0(1).P(-1);
            }
        }
        if (!p12) {
            if (p11 != 0) {
                if (v6_3 != null) {
                    v6_3.q0();
                }
            } else {
                if (v2_3 != null) {
                    v2_3.q0();
                }
            }
        }
        int v10_5;
        if (v2_3 == null) {
            v10_5 = 0;
        } else {
            v10_5 = 1;
        }
        if (v6_3 != null) {
            v10_5++;
        }
        return v10_5;
    }

    public final Object y(String p13, int p14, kotlin.coroutines.Continuation p15)
    {
        Object v0_3;
        if (!(p15 instanceof com.yunke.helper.script.util.MultipleAccountSelectionUtil$a)) {
            v0_3 = new com.yunke.helper.script.util.MultipleAccountSelectionUtil$a(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.script.util.MultipleAccountSelectionUtil$a) p15);
            com.yunke.helper.script.util.MultipleAccountSelectionUtil v1_4 = ((com.yunke.helper.script.util.MultipleAccountSelectionUtil$a) p15).f;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.MultipleAccountSelectionUtil$a) p15).f = (v1_4 - -2147483648);
            }
        }
        int v6_0;
        com.yunke.helper.script.util.MultipleAccountSelectionUtil$a v5 = v0_3;
        Object v15_1 = v5.d;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.util.MultipleAccountSelectionUtil v1_1 = v5.f;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v15_1);
            v5.a = this;
            v5.b = p13;
            v5.c = p14;
            v5.f = 1;
            if (kotlinx.coroutines.DelayKt.delay(2000, v5) != v0_1) {
                v6_0 = this;
                com.yunke.util.j.c("AutoTaskQueueService", "------啊啊啊啊----啊啊啊啊----");
                if (!v6_0.g("com.miui.securitycore")) {
                    if (!v6_0.g("com.huawei.android.internal.app")) {
                        if (!v6_0.g("com.android.intentresolver")) {
                            if (!v6_0.g("com.vivo.doubleinstance")) {
                                if (!v6_0.g("com.hihonor.android.internal.app")) {
                                    if ((!v6_0.f()) && (!com.yunke.common.utils.b0.b("key_motorola", 0))) {
                                        com.yunke.helper.script.util.MultipleAccountSelectionUtil.k(v6_0, p13, p14, 0, 4, 0);
                                    } else {
                                        v5.a = 0;
                                        v5.b = 0;
                                        v5.f = 2;
                                        if (com.yunke.helper.script.util.MultipleAccountSelectionUtil.A(v6_0, p13, p14, 0, v5, 4, 0) != v0_1) {
                                            return kotlin.Unit.INSTANCE;
                                        } else {
                                            return v0_1;
                                        }
                                    }
                                } else {
                                    com.yunke.helper.script.util.MultipleAccountSelectionUtil.m(v6_0, p13, p14, 0, 4, 0);
                                }
                            } else {
                                com.yunke.helper.script.util.MultipleAccountSelectionUtil.u(v6_0, p13, p14, 0, 4, 0);
                            }
                        } else {
                            com.yunke.helper.script.util.MultipleAccountSelectionUtil.x(v6_0, p13, p14, 0, 4, 0);
                        }
                    } else {
                        com.yunke.helper.script.util.MultipleAccountSelectionUtil.o(v6_0, p13, p14, 0, 4, 0);
                    }
                } else {
                    com.yunke.helper.script.util.MultipleAccountSelectionUtil.q(v6_0, p13, p14, 0, 4, 0);
                }
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v1_1 == 1) {
                p14 = v5.c;
                p13 = ((String) v5.b);
                com.yunke.helper.script.util.MultipleAccountSelectionUtil v1_3 = ((com.yunke.helper.script.util.MultipleAccountSelectionUtil) v5.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                v6_0 = v1_3;
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v15_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object z(String p15, int p16, boolean p17, kotlin.coroutines.Continuation p18)
    {
        int v3_1;
        String v1_0 = p16;
        if (!(p18 instanceof com.yunke.helper.script.util.MultipleAccountSelectionUtil$b)) {
            v3_1 = new com.yunke.helper.script.util.MultipleAccountSelectionUtil$b(this, p18);
        } else {
            v3_1 = ((com.yunke.helper.script.util.MultipleAccountSelectionUtil$b) p18);
            java.util.Iterator v4_2 = ((com.yunke.helper.script.util.MultipleAccountSelectionUtil$b) p18).g;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.MultipleAccountSelectionUtil$b) p18).g = (v4_2 - -2147483648);
            }
        }
        String v0_7;
        java.util.Iterator v4_3;
        java.util.Iterator v2_10;
        int v3_5;
        String v5_9;
        String v0_9;
        java.util.Iterator v2_5 = v3_1.e;
        java.util.Iterator v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v5_4 = v3_1.g;
        if (v5_4 == null) {
            kotlin.ResultKt.throwOnFailure(v2_5);
            java.util.Iterator v2_7 = new StringBuilder();
            v2_7.append("---openMtlaWechat---packageName");
            v2_7.append(p15);
            v2_7.append("---index");
            v2_7.append(p16);
            com.yunke.util.j.c("AutoTaskQueueService", v2_7.toString());
            v2_10 = new kotlin.jvm.internal.Ref$ObjectRef();
            v2_10.element = new java.util.ArrayList();
            v3_1.a = p15;
            v3_1.b = v2_10;
            v3_1.c = p16;
            v5_9 = p17;
            v3_1.d = p17;
            v3_1.g = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v3_1) != v4_1) {
                v0_7 = p15;
                boolean v10_6 = com.yunke.rpa.api.By.a.q("android.widget.ListView").P(-1);
                if (v10_6) {
                    kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10_6.C0());
                }
                v3_1.a = v0_7;
                v3_1.b = v2_10;
                v3_1.c = v1_0;
                v3_1.d = v5_9;
                v3_1.g = 2;
                if (kotlinx.coroutines.DelayKt.delay(1500, v3_1) != v4_1) {
                    v3_5 = v0_7;
                    v4_3 = v2_10;
                    v0_9 = v5_9;
                } else {
                    return v4_1;
                }
            }
        } else {
            if (v5_4 == 1) {
                String v0_8 = v3_1.d;
                v1_0 = v3_1.c;
                String v5_11 = ((kotlin.jvm.internal.Ref$ObjectRef) v3_1.b);
                boolean v10_3 = ((String) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_5);
                v2_10 = v5_11;
                v5_9 = v0_8;
                v0_7 = v10_3;
            } else {
                if (v5_4 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_9 = v3_1.d;
                    v1_0 = v3_1.c;
                    v4_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v3_1.b);
                    v3_5 = ((String) v3_1.a);
                    kotlin.ResultKt.throwOnFailure(v2_5);
                }
            }
        }
        String v0_0;
        java.util.Iterator v2_11 = com.yunke.rpa.api.By.a;
        v2_11.F0();
        String v5_1 = v2_11.q("android.widget.ListView").P(-1);
        if (v5_1 == null) {
            v0_0 = 0;
        } else {
            java.util.Iterator v2_3 = v5_1.I(v2_11.q("android.widget.TextView").o0(v3_5));
            String v5_2 = v2_3.size();
            String v6_2 = new StringBuilder();
            v6_2.append("--Matching items count: ");
            v6_2.append(v5_2);
            v6_2.append("--");
            com.yunke.util.j.c("AutoTaskQueueService", v6_2.toString());
            java.util.Iterator v2_4 = v2_3.iterator();
            while (v2_4.hasNext()) {
                String v6_6 = ((com.yunke.rpa.uni.UiObject) v2_4.next());
                boolean v7_1 = v6_6.Q0();
                String v8_1 = new StringBuilder();
                v8_1.append("--Item text: ");
                v8_1.append(v7_1);
                v8_1.append("--");
                com.yunke.util.j.c("AutoTaskQueueService", v8_1.toString());
                if (v0_9 != null) {
                    if (!((java.util.ArrayList) v4_3.element).contains(v6_6.Q0())) {
                        ((java.util.ArrayList) v4_3.element).add(v6_6.Q0());
                    }
                } else {
                    boolean v7_8;
                    if (v1_0 <= null) {
                        v7_8 = v3_5;
                    } else {
                        boolean v7_10 = new StringBuilder();
                        v7_10.append(v3_5);
                        v7_10.append(" ");
                        v7_10.append(v1_0);
                        v7_8 = v7_10.toString();
                    }
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v6_6.Q0(), v7_8)) {
                        com.yunke.util.j.c("AutoTaskQueueService", "----click----");
                        v6_6.q0();
                        break;
                    }
                }
            }
            v0_0 = kotlin.Unit.INSTANCE;
        }
        if (v0_0 == null) {
            com.yunke.util.LogUtils.a.c("ListView not found");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxInt(((java.util.ArrayList) v4_3.element).size());
    }
}
