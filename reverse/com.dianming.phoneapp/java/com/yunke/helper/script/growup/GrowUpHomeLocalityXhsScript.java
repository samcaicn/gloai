package com.yunke.helper.script.growup;
public final class GrowUpHomeLocalityXhsScript {
    public static final com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript a;
    private static boolean b;
    private static com.yunke.repository.model.TiktokGrowUpTaskModel c;
    private static java.util.List d;
    private static java.util.List e;
    private static final java.util.List f;
    private static long g;
    private static long h;
    private static boolean i;
    private static long j;
    private static int k;
    private static String l;
    private static boolean m;
    public static final int n;

    static GrowUpHomeLocalityXhsScript()
    {
        com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.a = new com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript();
        com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.d = new java.util.ArrayList();
        com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.e = new java.util.ArrayList();
        com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.f = new java.util.ArrayList();
        com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.l = "";
        com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.n = 8;
        return;
    }

    private GrowUpHomeLocalityXhsScript()
    {
        return;
    }

    private final boolean A()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        v0_0.P0(1500);
        if ((v0_0.q("android.widget.TextView").p0("人看过").P(2000) == null) || (v0_0.q("android.widget.TextView").p0("赞").P(2000) == null)) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean B()
    {
        return com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.i;
    }

    private final boolean C()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        v0_0.P0(1000);
        com.yunke.rpa.uni.UiObject v1_1 = v0_0.q("TextView").n0("筛选").P(1500);
        if ((v0_0.q("androidx.viewpager.widget.ViewPager").P(1500) != null) && (v1_1 != null)) {
            return 1;
        } else {
            return 0;
        }
    }

    private final boolean D()
    {
        int v1_0 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.c;
        com.yunke.repository.model.TiktokGrowUpTaskModel v2 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_0 = 0;
        }
        if (com.yunke.helper.script.growup.TiktokGrowUpScript.a.o("1", v1_0.getInteraction())) {
            int v1_1 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.c;
            if (v1_1 != 0) {
                v2 = v1_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            }
            return com.yunke.helper.script.growup.XhsGrowUpScript.a.p(v2.getLikeFrequency());
        } else {
            return 0;
        }
    }

    private final boolean E(com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p18)
    {
        if (!this.d()) {
            p18.setType(3);
            if (!this.d()) {
                if (!this.x()) {
                    int v5_15;
                    com.yunke.rpa.api.By v1_1 = com.yunke.rpa.api.By.a;
                    v1_1.P0(5000);
                    if (v1_1.q("android.widget.TextView").v("评论框").P(2000) == null) {
                        int v5_14 = v1_1.q("android.widget.Button").z("评论").w0(1).P(2000);
                        if ((v5_14 == 0) || (!com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.a.h())) {
                            v5_15 = 0;
                        } else {
                            com.yunke.rpa.uni.UiObject.u(v5_14, 0, 0, 2, 0);
                            v5_15 = 1;
                        }
                    } else {
                        v5_15 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.a.h();
                    }
                    void v14_0;
                    if (v5_15 == 0) {
                        v14_0 = this;
                    } else {
                        long v12_14 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.c;
                        if (v12_14 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                            v12_14 = 0;
                        }
                        if ((v12_14.getReplyType() != 1) || (android.text.TextUtils.isEmpty(p18.getTitle()))) {
                        } else {
                            v14_0 = this.l(p18.getTitle(), String.valueOf(p18.getType()));
                        }
                    }
                    void v14_2 = v14_0.i();
                    long v12_22 = v1_1.q("android.widget.Button").z("点赞").P(2000);
                    if ((v12_22 != 0) && (com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.a.D())) {
                        if ((!v12_22.isEnabled()) || (!v12_22.isClickable())) {
                            com.yunke.rpa.uni.UiObject.s0(v12_22, 0, 0, 2, 0);
                        } else {
                            com.yunke.rpa.uni.UiObject.u(v12_22, 0, 0, 2, 0);
                        }
                        p18.setLike(1);
                        com.yunke.rpa.api.By.Q0(v1_1, 0, 1, 0);
                    }
                    String v9_1 = v1_1.q("android.widget.Button").z("收藏").P(2000);
                    if ((v9_1 != null) && (com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.a.g())) {
                        if ((!v9_1.isEnabled()) || (!v9_1.isClickable())) {
                            com.yunke.rpa.uni.UiObject.s0(v9_1, 0, 0, 2, 0);
                        } else {
                            com.yunke.rpa.uni.UiObject.u(v9_1, 0, 0, 2, 0);
                        }
                        p18.setCollection(1);
                        com.yunke.rpa.api.By.Q0(v1_1, 0, 1, 0);
                    }
                    String v9_2 = v14_2.q();
                    if ((v5_15 != 0) && (!android.text.TextUtils.isEmpty(v9_2))) {
                        com.yunke.rpa.uni.UiObject v3_1;
                        int v5_3 = v1_1.q("android.widget.TextView").v("评论框").P(2000);
                        if (v5_3 == 0) {
                            v3_1 = "android.widget.TextView";
                        } else {
                            if ((!v5_3.isEnabled()) || (!v5_3.isClickable())) {
                                com.yunke.rpa.uni.UiObject.s0(v5_3, 0, 0, 2, 0);
                            } else {
                                com.yunke.rpa.uni.UiObject.u(v5_3, 0, 0, 2, 0);
                            }
                            int v4_7;
                            v1_1.P0(1500);
                            com.yunke.rpa.uni.UiObject v3_4 = v1_1.q("android.widget.EditText").P(3000);
                            if (v3_4 == null) {
                                v3_1 = "android.widget.TextView";
                                v4_7 = 0;
                            } else {
                                v3_4.K0(com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.a.q(), 0);
                                com.yunke.rpa.api.By.Q0(v1_1, 0, 1, 0);
                                v3_1 = "android.widget.TextView";
                                int v4_5 = v1_1.q("android.widget.TextView").n0("发送").P(2000);
                                if (v4_5 == 0) {
                                } else {
                                    com.yunke.rpa.uni.UiObject.s0(v4_5, 0, 0, 2, 0);
                                    p18.setReply(1);
                                    p18.setReply(v9_2);
                                    com.yunke.rpa.api.By.Q0(v1_1, 0, 1, 0);
                                    v4_7 = kotlin.Unit.INSTANCE;
                                }
                            }
                            if (v4_7 != 0) {
                                if (!v14_2.d()) {
                                    if (!v14_2.x()) {
                                        com.yunke.rpa.api.By.h(v1_1, 0, 0, 2, 0);
                                        v1_1.P0(1000);
                                        return 1;
                                    } else {
                                        return 1;
                                    }
                                } else {
                                    return 0;
                                }
                            }
                        }
                        int v4_9 = v1_1.q("android.widget.EditText").P(3000);
                        if (v4_9 != 0) {
                            long v12_9 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.a;
                            v4_9.K0(v12_9.q(), 0);
                            com.yunke.rpa.api.By.Q0(v1_1, 0, 1, 0);
                            com.yunke.rpa.uni.UiObject v3_7 = v1_1.q(v3_1).n0("发送").P(2000);
                            if (v3_7 != null) {
                                long v12_10 = v12_9.L(0);
                                v1_1.P0(1000);
                                com.yunke.rpa.uni.UiObject.s0(v3_7, 0, 0, 2, 0);
                                p18.setReply(1);
                                p18.setReply(v9_2);
                                v12_10.L(1);
                                com.yunke.rpa.api.By.Q0(v1_1, 0, 1, 0);
                            }
                        }
                    }
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean F(com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p15)
    {
        if (!this.d()) {
            p15.setType(2);
            if (!this.d()) {
                if (!this.x()) {
                    void v6_3;
                    com.yunke.rpa.api.By v3_1 = com.yunke.rpa.api.By.a;
                    v3_1.P0(5000);
                    if (v3_1.q("android.widget.EditText").P(2000) == null) {
                        v6_3 = 0;
                    } else {
                        v6_3 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.a.h();
                    }
                    if (v6_3 != 0) {
                        String v10_0 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.c;
                        if (v10_0 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                            v10_0 = 0;
                        }
                        if ((v10_0.getReplyType() == 1) && (!android.text.TextUtils.isEmpty(p15.getTitle()))) {
                            this.l(p15.getTitle(), String.valueOf(p15.getType()));
                        }
                    }
                    this.j();
                    if (this.D()) {
                        String v10_7 = com.yunke.helper.script.util.WechatScriptUtil.a;
                        v10_7.r();
                        v3_1.P0(100);
                        v10_7.r();
                        v3_1.P0(100);
                        v10_7.r();
                        p15.setLike(1);
                        com.yunke.rpa.api.By.Q0(v3_1, 0, 1, 0);
                    }
                    String v7_2 = this.q();
                    if ((v6_3 != 0) && (!android.text.TextUtils.isEmpty(v7_2))) {
                        void v6_7 = v3_1.q("android.widget.EditText").P(3000);
                        if (v6_7 != 0) {
                            com.yunke.rpa.uni.UiObject.s0(v6_7, 0, 0, 2, 0);
                            v3_1.P0(1000);
                            com.yunke.rpa.uni.UiObject v5_3 = v3_1.q("android.widget.EditText").P(3000);
                            if (v5_3 != null) {
                                void v6_8 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.a;
                                v5_3.K0(v6_8.q(), 0);
                                com.yunke.rpa.api.By.Q0(v3_1, 0, 1, 0);
                                com.yunke.rpa.uni.UiObject v5_7 = v3_1.q("android.widget.TextView").n0("发送").P(2000);
                                if (v5_7 != null) {
                                    void v6_0 = v6_8.L(0);
                                    v3_1.P0(1000);
                                    com.yunke.rpa.uni.UiObject.s0(v5_7, 0, 0, 2, 0);
                                    p15.setReply(1);
                                    p15.setReply(v7_2);
                                    com.yunke.rpa.api.By.Q0(v3_1, 0, 1, 0);
                                    v6_0.L(1);
                                }
                            }
                        }
                    }
                    if (!this.d()) {
                        if (!this.x()) {
                            com.yunke.rpa.api.By.h(v3_1, 0, 0, 2, 0);
                            v3_1.P0(1000);
                            return 1;
                        } else {
                            return 1;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean G(com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p17)
    {
        if (!this.d()) {
            p17.setType(1);
            if (!this.d()) {
                if (!this.x()) {
                    void v5_7;
                    com.yunke.rpa.api.By v3_1 = com.yunke.rpa.api.By.a;
                    v3_1.P0(5000);
                    if (v3_1.q("android.widget.EditText").P(2000) == null) {
                        v5_7 = 0;
                    } else {
                        v5_7 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.a.h();
                    }
                    void v11_0;
                    if (v5_7 == 0) {
                        v11_0 = this;
                    } else {
                        com.yunke.helper.script.util.WechatScriptUtil v9_1 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.c;
                        if (v9_1 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                            v9_1 = 0;
                        }
                        if ((v9_1.getReplyType() != 1) || (android.text.TextUtils.isEmpty(p17.getTitle()))) {
                        } else {
                            v11_0 = this.l(p17.getTitle(), String.valueOf(p17.getType()));
                        }
                    }
                    void v11_2 = v11_0.j();
                    if (v11_2.D()) {
                        com.yunke.helper.script.util.WechatScriptUtil v9_11;
                        com.yunke.helper.script.util.WechatScriptUtil v9_10 = v3_1.q("android.widget.Button").z("点赞").P(2000);
                        if (v9_10 == null) {
                            v9_11 = 0;
                        } else {
                            if (com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.a.D()) {
                                if ((!v9_10.isEnabled()) || (!v9_10.isClickable())) {
                                    com.yunke.rpa.uni.UiObject.s0(v9_10, 0, 0, 2, 0);
                                } else {
                                    com.yunke.rpa.uni.UiObject.u(v9_10, 0, 0, 2, 0);
                                }
                            }
                            v9_11 = kotlin.Unit.INSTANCE;
                        }
                        if (v9_11 == null) {
                            com.yunke.helper.script.util.WechatScriptUtil v9_12 = com.yunke.helper.script.util.WechatScriptUtil.a;
                            v9_12.r();
                            v3_1.P0(100);
                            v9_12.r();
                            v3_1.P0(100);
                            v9_12.r();
                        }
                        p17.setLike(1);
                        com.yunke.rpa.api.By.Q0(v3_1, 0, 1, 0);
                    }
                    com.yunke.helper.script.util.WechatScriptUtil v9_15 = v3_1.q("android.widget.Button").z("收藏").P(2000);
                    if ((v9_15 != null) && (com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.a.g())) {
                        if ((!v9_15.isEnabled()) || (!v9_15.isClickable())) {
                            com.yunke.rpa.uni.UiObject.s0(v9_15, 0, 0, 2, 0);
                        } else {
                            com.yunke.rpa.uni.UiObject.u(v9_15, 0, 0, 2, 0);
                        }
                        p17.setCollection(1);
                        com.yunke.rpa.api.By.Q0(v3_1, 0, 1, 0);
                    }
                    com.yunke.helper.script.util.WechatScriptUtil v9_0 = v11_2.q();
                    if ((v5_7 != 0) && (!android.text.TextUtils.isEmpty(v9_0))) {
                        void v5_2 = v3_1.q("android.widget.EditText").P(3000);
                        if (v5_2 != 0) {
                            com.yunke.rpa.uni.UiObject.s0(v5_2, 0, 0, 2, 0);
                            v3_1.P0(1000);
                            com.yunke.rpa.uni.UiObject v4_1 = v3_1.q("android.widget.EditText").P(3000);
                            if (v4_1 != null) {
                                void v5_3 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.a;
                                v4_1.K0(v5_3.q(), 0);
                                com.yunke.rpa.api.By.Q0(v3_1, 0, 1, 0);
                                com.yunke.rpa.uni.UiObject v4_6 = v3_1.q("android.widget.TextView").n0("发送").P(2000);
                                if (v4_6 != null) {
                                    void v5_4 = v5_3.L(0);
                                    v3_1.P0(1000);
                                    com.yunke.rpa.uni.UiObject.s0(v4_6, 0, 0, 2, 0);
                                    p17.setReply(1);
                                    p17.setReply(v9_0);
                                    com.yunke.rpa.api.By.Q0(v3_1, 0, 1, 0);
                                    v5_4.L(1);
                                }
                            }
                        }
                    }
                    if (!v11_2.d()) {
                        if (!v11_2.x()) {
                            com.yunke.rpa.api.By.h(v3_1, 0, 0, 2, 0);
                            v3_1.P0(1000);
                            return 1;
                        } else {
                            return 1;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean H()
    {
        boolean v0_0 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.c;
        int v1_0 = 0;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v0_0 = 0;
        }
        if (v0_0.isOpenPrivateMsgType()) {
            com.yunke.repository.model.TiktokGrowUpTaskModel v3 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.c;
            if (v3 != null) {
                v1_0 = v3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            }
            return com.yunke.helper.script.growup.XhsGrowUpScript.a.p(v1_0.getMessageFrequency());
        } else {
            return 0;
        }
    }

    private final void I(String p7)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_0 = System.currentTimeMillis();
        if ((v0_0 - com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.j) > 1000) {
            com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.j = v0_0;
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p7);
        }
        return;
    }

    private final String J(String p7, java.util.List p8)
    {
        if (!android.text.TextUtils.isEmpty(p7)) {
            java.util.Iterator v8_1 = p8.iterator();
            String v0_1 = p7;
            while (v8_1.hasNext()) {
                v0_1 = kotlin.text.StringsKt.replace$default(v0_1, ((String) v8_1.next()), "", 0, 4, 0);
            }
            return v0_1;
        } else {
            return "";
        }
    }

    private final void K(boolean p8)
    {
        if ((p8 != null) && (com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.e.size() > 0)) {
            java.util.List v8_5 = com.yunke.helper.script.Script.a.n();
            int v0_0 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.e.size();
            kotlinx.coroutines.CoroutineScope v1_1 = new StringBuilder();
            v1_1.append("保存的视频信息");
            v1_1.append(v0_0);
            com.yunke.util.j.a(v8_5, v1_1.toString());
            kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript$a(this.r(), 0), 3, 0);
        }
        return;
    }

    private final void L(boolean p2)
    {
        com.yunke.helper.ui.windows.Windows.a.d0(p2);
        return;
    }

    public static synthetic boolean N(com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript p1, com.yunke.repository.model.TiktokGrowUpTaskModel p2, com.yunke.repository.db.table.AppInstanceModel p3, Boolean p4, com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback p5, long p6, int p8, Object p9)
    {
        if ((p8 & 2) != 0) {
            p3 = 0;
        }
        if ((p8 & 4) != 0) {
            p4 = Boolean.FALSE;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        return p1.M(p2, p3, p4, p5, p6);
    }

    private final boolean O(String p6, com.yunke.repository.db.table.AppInstanceModel p7)
    {
        int v0_2 = com.yunke.helper.script.Script.a.n();
        int v1_2 = new StringBuilder();
        v1_2.append("开始任务taskConfig=");
        v1_2.append(p6);
        com.yunke.util.j.a(v0_2, v1_2.toString());
        if (com.blankj.utilcode.util.h.R("com.xingin.xhs")) {
            if (!this.d()) {
                if (!this.x()) {
                    this.s();
                    if (p7) {
                        com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", p7.getIndex());
                        com.yunke.helper.script.growup.XhsGrowUpScript.a.n();
                    } else {
                        int v4_1 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "mContext");
                        com.yunke.helper.script.util.XhsScriptUtil.a.i(v4_1);
                        com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", 0);
                        com.yunke.helper.script.growup.XhsGrowUpScript.a.n();
                    }
                    android.app.Application v3_3 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "mContext");
                    com.yunke.helper.utils.AppUtils.a.i(v3_3);
                    if (!this.d()) {
                        com.yunke.helper.script.util.WeworkScriptUtil.a.l();
                        if (!this.d()) {
                            if (com.yunke.helper.script.growup.XhsGrowUpScript.a.u()) {
                                if (!this.d()) {
                                    this.I("进入首页...");
                                    com.yunke.rpa.api.By.a.P0(2000);
                                    if (!this.d()) {
                                        if ((this.t(p7)) || (this.t(p7))) {
                                            if (!this.d()) {
                                                if (!this.x()) {
                                                    boolean v6_23 = this.v();
                                                    if (!this.d()) {
                                                        this.B();
                                                        return v6_23;
                                                    } else {
                                                        return 0;
                                                    }
                                                } else {
                                                    return 1;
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
                        return 0;
                    }
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        } else {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装小红书");
            return 0;
        }
    }

    static synthetic boolean P(com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.O(p1, p2);
    }

    private final boolean Q(com.yunke.repository.db.table.AppInstanceModel p8)
    {
        android.app.Application v3_0;
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        long v1_7 = v0.R0("首页").m("TextView").P(1000);
        if (v1_7 == 0) {
            v3_0 = 0;
        } else {
            v3_0 = v1_7.u0();
        }
        if ((v3_0 == null) || ((!v3_0.isClickable()) || (!v3_0.isEnabled()))) {
            if (v1_7 == 0) {
                if (!this.d()) {
                    if (p8 == null) {
                        com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", 0);
                        com.yunke.helper.script.growup.XhsGrowUpScript.a.n();
                    } else {
                        com.yunke.helper.script.growup.XhsGrowUpScript.a.n();
                        android.app.Application v3_1 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "mContext");
                        com.yunke.helper.script.util.XhsScriptUtil.a.i(v3_1);
                        com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", p8.getIndex());
                        v0.P0(2000);
                    }
                    v0.P0(3000);
                } else {
                    return 0;
                }
            } else {
                com.yunke.rpa.uni.UiObject.s0(v1_7, 0, 0, 2, 0);
            }
        } else {
            com.yunke.rpa.uni.UiObject.u(v3_0, 0, 0, 2, 0);
        }
        return 1;
    }

    static synthetic boolean R(com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript p0, com.yunke.repository.db.table.AppInstanceModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.Q(p1);
    }

    public static final synthetic void a(String p0)
    {
        com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.l = p0;
        return;
    }

    public static final synthetic void b(boolean p0)
    {
        com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.m = p0;
        return;
    }

    private final void c(com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p5)
    {
        p5.setEndTime(com.yunke.common.util.DateUtils.a.i());
        java.util.ArrayList v0_8 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.d.iterator();
        while (v0_8.hasNext()) {
            com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel v1_0 = v0_8.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) v1_0).getKey(), p5.getKey())) {
            }
            com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel v1_1 = ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) v1_0);
            if (v1_1 == null) {
                com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.d.add(p5);
                java.util.ArrayList v0_4 = new java.util.ArrayList();
                v0_4.add(p5);
                com.yunke.helper.script.growup.XhsGrowUpScript.a.w(v0_4);
                return;
            } else {
                com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.d.remove(v1_1);
                com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.d.add(p5);
                return;
            }
        }
        v1_0 = 0;
    }

    private final boolean d()
    {
        int v1_2;
        String v0_0 = com.yunke.helper.script.Script.a;
        if ((!v0_0.h()) && (v0_0.o())) {
            v1_2 = 0;
        } else {
            v1_2 = 1;
        }
        if (v1_2 != 0) {
            int v3_0 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.k;
            if (v3_0 == 0) {
                com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.k = (v3_0 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
            }
        }
        return v1_2;
    }

    private final boolean e(com.yunke.rpa.uni.UiObject p25, String p26, com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p27)
    {
        if (!this.d()) {
            if (!this.x()) {
                if ((!android.text.TextUtils.isEmpty(p26)) && ((!kotlin.text.StringsKt.contains$default(p26, "相关评论", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(p26, "相关搜索", 0, 2, 0)))) {
                    if ((kotlin.text.StringsKt.contains$default(p26, "笔记", 0, 2, 0)) || ((kotlin.text.StringsKt.contains$default(p26, "视频", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(p26, "直播", 0, 2, 0)))) {
                        long v8_12 = com.yunke.helper.script.growup.XhsGrowUpScript.a;
                        int v11_2 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.c;
                        if (v11_2 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                            v11_2 = 0;
                        }
                        int v11_4 = v8_12.r("9", v11_2.getInteraction());
                        String v13_1 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.c;
                        if (v13_1 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                            v13_1 = 0;
                        }
                        boolean v12_2 = v8_12.r("10", v13_1.getInteraction());
                        String v13_3 = v8_12.i(p26);
                        String v14 = v8_12.f(p26);
                        String v15 = v8_12.g(p26);
                        String v5_9 = v8_12.e(p26);
                        com.yunke.helper.script.Script v16 = com.yunke.helper.script.Script.a;
                        int v4_15 = v16.n();
                        int v6_11 = new StringBuilder();
                        v6_11.append("contentType---");
                        v6_11.append(v13_3);
                        v6_11.append("---lastSendContent--");
                        v6_11.append(v15);
                        com.yunke.util.j.a(v4_15, v6_11.toString());
                        if (!kotlin.text.StringsKt.contains$default(v13_3, "直播", 0, 2, 0)) {
                            if (!kotlin.text.StringsKt.contains$default(v13_3, "笔记", 0, 2, 0)) {
                                if (!kotlin.text.StringsKt.contains$default(v13_3, "视频", 0, 2, 0)) {
                                    int v17_2 = 0;
                                    return v17_2;
                                } else {
                                    if (v11_4 == 0) {
                                        p27.setTitle(this.J(v5_9, kotlin.collections.CollectionsKt.listOf(new String[] {v14, v15}))));
                                    } else {
                                        return 0;
                                    }
                                }
                            } else {
                                p27.setTitle(this.J(v5_9, kotlin.collections.CollectionsKt.listOf(new String[] {v14, v15}))));
                            }
                        } else {
                            if (!v12_2) {
                                p27.setTitle(this.J(v8_12.h(p26), kotlin.collections.CollectionsKt.listOf(new String[] {v14, v15}))));
                            } else {
                                return 0;
                            }
                        }
                        p27.setPublisher(this.J(v15, kotlin.collections.CollectionsKt.listOf("来自")));
                        if (!android.text.TextUtils.isEmpty(p27.getPublisher())) {
                            if ((!p25.isClickable()) || (!p25.isEnabled())) {
                                com.yunke.rpa.api.By.x(com.yunke.rpa.api.By.a, p25.unwrap(), 0, 0, 4, 0);
                                com.yunke.util.j.a(v16.n(), "clickedItem---oldClicks");
                            } else {
                                com.yunke.rpa.uni.UiObject.u(p25, 0, 0, 2, 0);
                            }
                            int v4_8 = new StringBuilder();
                            v4_8.append("进入");
                            v4_8.append(p26);
                            void v0_1 = this.I(v4_8.toString());
                            p27.setStartTime(com.yunke.common.util.DateUtils.a.i());
                            String v1_4 = com.yunke.rpa.api.By.a;
                            v1_4.P0(2000);
                            if (!v0_1.d()) {
                                int v7_4 = v1_4.q("TextView").n0("点击领取").P(1500);
                                com.yunke.rpa.uni.UiObject vtmp56 = v1_4.q("TextView").n0("送你见面礼").P(800);
                                if ((v7_4 != 0) && (vtmp56 != null)) {
                                    com.yunke.rpa.api.By.h(v1_4, 0, 0, 2, 0);
                                    v1_4.P0(1000);
                                }
                                if (v1_4.R0("设备异常，请尝试关闭/卸载风险插件或重启试试").w0(1).P(2000) == null) {
                                    boolean v3_6;
                                    if (!kotlin.text.StringsKt.contains$default(v13_3, "笔记", 0, 2, 0)) {
                                        if (!kotlin.text.StringsKt.contains$default(v13_3, "直播", 0, 2, 0)) {
                                            v3_6 = v0_1.G(p27);
                                        } else {
                                            v3_6 = v0_1.F(p27);
                                        }
                                    } else {
                                        v3_6 = v0_1.E(p27);
                                    }
                                    if (v3_6) {
                                        v0_1 = v0_1.c(p27);
                                    }
                                    if (!v0_1.d()) {
                                        v1_4.P0(1000);
                                        return v3_6;
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.i = 1;
                                    com.yunke.util.j.a(v16.n(), "设备异常，请尝试关闭/卸载风险插件或重启试试");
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
                    v17_2 = 0;
                }
                return v17_2;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    private final void f()
    {
        com.yunke.helper.script.util.WeworkScriptUtil.a.l();
        com.yunke.rpa.api.By.a.P0(1000);
        return;
    }

    private final boolean g()
    {
        int v1_0 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.c;
        com.yunke.repository.model.TiktokGrowUpTaskModel v2 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_0 = 0;
        }
        if (com.yunke.helper.script.growup.TiktokGrowUpScript.a.o("2", v1_0.getInteraction())) {
            int v1_1 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.c;
            if (v1_1 != 0) {
                v2 = v1_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            }
            return com.yunke.helper.script.growup.XhsGrowUpScript.a.p(v2.getCollectFrequency());
        } else {
            return 0;
        }
    }

    private final boolean h()
    {
        int v1_0 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.c;
        com.yunke.repository.model.TiktokGrowUpTaskModel v2 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_0 = 0;
        }
        if (com.yunke.helper.script.growup.TiktokGrowUpScript.a.o("7", v1_0.getInteraction())) {
            boolean v0_2 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.c;
            if (!v0_2) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                v0_2 = 0;
            }
            if (android.text.TextUtils.isEmpty(v0_2.getReply())) {
                boolean v0_5 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.c;
                if (!v0_5) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                    v0_5 = 0;
                }
                if (v0_5.getReplyType() == 2) {
                    return 0;
                }
            }
            int v1_2 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.c;
            if (v1_2 != 0) {
                v2 = v1_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            }
            return com.yunke.helper.script.growup.XhsGrowUpScript.a.p(v2.getReplyFrequency());
        } else {
            return 0;
        }
    }

    private final void i()
    {
        if (!this.x()) {
            String v0_4 = (((long) 60000) * this.p());
            this.w(v0_4);
            String v2_0 = com.yunke.helper.script.Script.a.n();
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("当前视频查看");
            v3_1.append(v0_4);
            com.yunke.util.j.a(v2_0, v3_1.toString());
            return;
        } else {
            return;
        }
    }

    private final void j()
    {
        if (!this.x()) {
            String v0_4 = (((long) 60000) * this.p());
            this.y(v0_4);
            String v2_0 = com.yunke.helper.script.Script.a.n();
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("当前视频查看");
            v3_1.append(v0_4);
            com.yunke.util.j.a(v2_0, v3_1.toString());
            return;
        } else {
            return;
        }
    }

    private final boolean k()
    {
        boolean v0_0 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.c;
        int v1_0 = 0;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v0_0 = 0;
        }
        if (v0_0.isOpenFollowType()) {
            com.yunke.repository.model.TiktokGrowUpTaskModel v3 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.c;
            if (v3 != null) {
                v1_0 = v3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            }
            return com.yunke.helper.script.growup.XhsGrowUpScript.a.p(v1_0.getFollowFrequency());
        } else {
            return 0;
        }
    }

    private final void l(String p17, String p18)
    {
        com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.l = "";
        com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.m = 0;
        retrofit2.Call v0_3 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript$getCommentStr$2 v1_0 = new com.yunke.repository.model.GetCommentContentModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        v1_0.setAnalysisType("10");
        v1_0.setAnalysisSubType(p18);
        v1_0.setTitle(p17);
        v0_3.b(v1_0).enqueue(new com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript$getCommentStr$2());
        return;
    }

    private final boolean m(int p7)
    {
        int v0_1 = com.yunke.helper.script.Script.a.n();
        String v1_3 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.c;
        com.yunke.repository.model.TiktokGrowUpTaskModel v2 = 0;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_3 = 0;
        }
        String v1_0 = v1_3.getLookVideoNumber();
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("最多浏览数量");
        v4_1.append(v1_0);
        v4_1.append("---当前数量");
        v4_1.append(p7);
        com.yunke.util.j.a(v0_1, v4_1.toString());
        int v0_2 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.c;
        if (v0_2 != 0) {
            v2 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
        }
        if (p7 < v2.getLookVideoNumber()) {
            return 0;
        } else {
            return 1;
        }
    }

    private final com.yunke.rpa.uni.UiObject n()
    {
        String v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_2 = v0_0.q("TextView").n0("关注").P(1000);
        if (v2_2 == null) {
            v2_2 = v0_0.q("TextView").n0("已关注").P(1000);
        }
        if (v2_2 == null) {
            v2_2 = v0_0.q("TextView").n0("互相关注").P(1000);
        }
        String v1_2;
        String v0_4 = com.yunke.helper.script.Script.a.n();
        if (v2_2 != null) {
            v1_2 = 0;
        } else {
            v1_2 = 1;
        }
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("video-desc----");
        v3_1.append(v1_2);
        com.yunke.util.j.a(v0_4, v3_1.toString());
        return v2_2;
    }

    private final com.yunke.rpa.uni.UiObject o()
    {
        com.yunke.rpa.uni.UiObject v0_5 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(3000);
        if (v0_5 != null) {
            if (!v0_5.isEmpty()) {
                String v1_3 = com.yunke.helper.script.Script.a.n();
                String v2_1 = v0_5.size();
                Object v4 = v0_5.get(0);
                StringBuilder v5_1 = new StringBuilder();
                v5_1.append(v2_1);
                v5_1.append("----");
                v5_1.append(v4);
                com.yunke.util.j.a(v1_3, v5_1.toString());
                return ((com.yunke.rpa.uni.UiObject) v0_5.get(0));
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final long p()
    {
        int v1_0 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.c;
        int v2_0 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_0 = 0;
        }
        int v1_1 = v1_0.getFrequencyLeft();
        com.yunke.repository.model.TiktokGrowUpTaskModel v4 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.c;
        if (v4 != null) {
            v2_0 = v4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
        }
        return ((long) kotlin.random.Random.Default.nextInt(v1_1, (v2_0.getFrequencyRight() + 1)));
    }

    private final String q()
    {
        String v0_0 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.c;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v0_0 = 0;
        }
        String v0_1 = v0_0.getReply();
        String v3_1 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.c;
        if (v3_1 != null) {
            v1_0 = v3_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
        }
        if (v1_0.getReplyType() == 1) {
            v0_1 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.l;
        }
        String v1_3 = com.yunke.helper.script.Script.a.n();
        String v2_3 = new StringBuilder();
        v2_3.append("getReplyContent text=");
        v2_3.append(v0_1);
        com.yunke.util.j.a(v1_3, v2_3.toString());
        return v0_1;
    }

    private final java.util.List r()
    {
        java.util.Iterator v0_0 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.e;
        java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_0, 10));
        java.util.Iterator v0_1 = v0_0.iterator();
        while (v0_1.hasNext()) {
            String v2_1 = ((String) v0_1.next());
            com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel v3_1 = new com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
            v3_1.setKey(v2_1);
            v1_1.add(v3_1);
        }
        return v1_1;
    }

    private final void s()
    {
        com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.f.clear();
        com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.d.clear();
        com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.e.clear();
        return;
    }

    private final boolean t(com.yunke.repository.db.table.AppInstanceModel p9)
    {
        if (!this.d()) {
            if (this.Q(p9)) {
                String v9_5 = com.yunke.rpa.api.By.a;
                v9_5.P0(1000);
                this.I("正在进入本地频道，请稍等...");
                String v0_5 = v9_5.q("android.widget.HorizontalScrollView").w0(1).P(3000);
                if (v0_5 == null) {
                    return 0;
                } else {
                    String v0_6 = v0_5.o((v0_5.p() - 1));
                    if (v0_6 != null) {
                        if ((!v0_6.isClickable()) || (!v0_6.isEnabled())) {
                            com.yunke.rpa.uni.UiObject.s0(v0_6, 0, 0, 2, 0);
                        } else {
                            com.yunke.rpa.uni.UiObject.u(v0_6, 0, 0, 2, 0);
                        }
                        v9_5.P0(1000);
                        com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.a.f();
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击本地按钮");
                        return 1;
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
    }

    static synthetic boolean u(com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript p0, com.yunke.repository.db.table.AppInstanceModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.t(p1);
    }

    private final boolean v()
    {
        do {
            com.yunke.rpa.api.By.a.P0(1500);
            int v2_13 = 1;
            if (!this.x()) {
                if (!this.B()) {
                    if (!this.d()) {
                        if (!com.yunke.helper.script.growup.XhsGrowUpScript.a.t()) {
                            if (!this.m(com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.e.size())) {
                                String v1_20 = this.o();
                                if (v1_20 != null) {
                                    int v4 = v1_20.p();
                                    int v5 = 0;
                                    while (v5 < v4) {
                                        if (!this.B()) {
                                            if (!this.d()) {
                                                if (!this.m(com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.e.size())) {
                                                    if (!this.x()) {
                                                        int v6_12 = v1_20.o(v5);
                                                        if (v6_12 != 0) {
                                                            if (v6_12.isVisibleToUser()) {
                                                                com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel v8_2 = new com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8388607, 0);
                                                                long v7_1 = "";
                                                                v8_2.setKey("");
                                                                com.yunke.rpa.api.By v9_1 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.c;
                                                                if (v9_1 == null) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                                                                    v9_1 = 0;
                                                                }
                                                                v8_2.setBatchId(v9_1.getBatchId());
                                                                v8_2.setPlatform("xhs");
                                                                v8_2.setType(v2_13);
                                                                com.yunke.rpa.api.By v9_4 = com.yunke.rpa.api.By.a;
                                                                if (v6_12.N(v9_4.q("TextView").n0("大家都在搜")) == null) {
                                                                    com.yunke.helper.script.growup.XhsGrowUpScript v13_2 = com.yunke.helper.script.growup.XhsGrowUpScript.a;
                                                                    String v15_0 = com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.c;
                                                                    if (v15_0 == null) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                                                                        v15_0 = 0;
                                                                    }
                                                                    com.yunke.helper.script.Script v10_1 = v13_2.r("8", v15_0.getInteraction());
                                                                    int v16_0 = v2_13;
                                                                    int v2_2 = v6_12.N(v9_4.q("TextView").n0("赞助"));
                                                                    String v11_2 = v6_12.N(v9_4.q("TextView").n0("广告"));
                                                                    if ((v10_1 != null) || ((v2_2 == 0) && (v11_2 == null))) {
                                                                        int v2_4 = v6_12.I(v9_4.q("TextView"));
                                                                        com.yunke.helper.script.Script v10_4 = v6_12.N(v9_4.q("android.widget.FrameLayout"));
                                                                        if (v10_4 != null) {
                                                                            v7_1 = String.valueOf(v10_4.F());
                                                                        }
                                                                        if (android.text.TextUtils.isEmpty(v7_1)) {
                                                                            com.yunke.helper.script.Script v10_8 = v6_12.N(v9_4.q("android.widget.LinearLayout"));
                                                                            if (v10_8 != null) {
                                                                                v7_1 = String.valueOf(v10_8.F());
                                                                            }
                                                                        }
                                                                        com.yunke.helper.script.Script v10_9 = com.yunke.helper.script.Script.a;
                                                                        String v11_3 = v10_9.n();
                                                                        int v2_5 = v2_4.size();
                                                                        StringBuilder v12_1 = new StringBuilder();
                                                                        v12_1.append("列表第");
                                                                        v12_1.append(v5);
                                                                        v12_1.append("个--textViewList===----");
                                                                        v12_1.append(v2_5);
                                                                        v12_1.append("---");
                                                                        v12_1.append(v7_1);
                                                                        com.yunke.util.j.a(v11_3, v12_1.toString());
                                                                        if (!android.text.TextUtils.isEmpty(v7_1)) {
                                                                            v8_2.setKey(v7_1);
                                                                            if (!com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.e.contains(v8_2.getKey())) {
                                                                                com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.e.add(v8_2.getKey());
                                                                                this.e(v6_12, v7_1, v8_2);
                                                                                v9_4.P0(1000);
                                                                                if (this.z(0)) {
                                                                                    v2_13 = v16_0;
                                                                                } else {
                                                                                    com.yunke.rpa.api.By.h(v9_4, 0, 0, 2, 0);
                                                                                    v2_13 = v16_0;
                                                                                    com.yunke.rpa.api.By.Q0(v9_4, 0, v2_13, 0);
                                                                                }
                                                                                if (v5 != (v4 - 1)) {
                                                                                    v5++;
                                                                                } else {
                                                                                    if (v13_2.y(v1_20)) {
                                                                                        break;
                                                                                    }
                                                                                    com.yunke.util.j.a(v10_9.n(), "closed3");
                                                                                    return v2_13;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            if (v5 == (v4 - 1)) {
                                                                                if (v13_2.y(v1_20)) {
                                                                                    break;
                                                                                }
                                                                                com.yunke.util.j.a(v10_9.n(), "closed3");
                                                                                return v16_0;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        if (v5 == (v4 - 1)) {
                                                                            if (v13_2.y(v1_20)) {
                                                                                break;
                                                                            }
                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "closed3");
                                                                            return v16_0;
                                                                        }
                                                                    }
                                                                    v2_13 = v16_0;
                                                                } else {
                                                                    if (v5 == (v4 - 1)) {
                                                                    }
                                                                }
                                                            } else {
                                                                if (v5 == (v4 - 1)) {
                                                                    if (com.yunke.helper.script.growup.XhsGrowUpScript.a.y(v1_20)) {
                                                                        break;
                                                                    }
                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "closed2");
                                                                    return v2_13;
                                                                }
                                                            }
                                                        } else {
                                                            if (v5 == (v4 - 1)) {
                                                                if (com.yunke.helper.script.growup.XhsGrowUpScript.a.y(v1_20)) {
                                                                    break;
                                                                }
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "closed2");
                                                                return v2_13;
                                                            }
                                                        }
                                                    } else {
                                                        return v2_13;
                                                    }
                                                } else {
                                                    return v2_13;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            return v2_13;
                                        }
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 1;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 1;
                }
            } else {
                return 1;
            }
        } while(com.yunke.helper.script.growup.XhsGrowUpScript.a.y(v1_20));
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "closed3");
        return v2_13;
    }

    private final boolean w(long p6)
    {
        int v1 = 0;
        while (((long) v1) <= p6) {
            if (!this.x()) {
                if (!this.d()) {
                    com.yunke.rpa.api.By.a.P0(10000);
                    v1 += 10000;
                    com.yunke.helper.script.growup.XhsGrowUpScript.a.x();
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        }
        return 1;
    }

    private final boolean x()
    {
        int v0_2;
        if (com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.h > (System.currentTimeMillis() - com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.g)) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        if (v0_2 != 0) {
            String v1_1 = com.yunke.helper.script.Script.a.n();
            String v2_1 = (System.currentTimeMillis() - com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.g);
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append(v2_1);
            v6_1.append("----到时间了");
            v6_1.append(com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.h);
            com.yunke.util.j.a(v1_1, v6_1.toString());
        }
        return v0_2;
    }

    private final boolean y(long p6)
    {
        int v1 = 0;
        while (((long) v1) <= p6) {
            if (!this.x()) {
                if (!this.d()) {
                    com.yunke.rpa.api.By.a.P0(10000);
                    v1 += 10000;
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        }
        return 1;
    }

    private final boolean z(boolean p7)
    {
        String v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_4 = v0_0.q("android.widget.HorizontalScrollView").w0(1).P(3000);
        if (v1_4 != null) {
            com.yunke.rpa.uni.UiObject v1_1 = v1_4.N(v0_0.z("发现"));
            if (v1_1 != null) {
                if (p7 != null) {
                    if ((!v1_1.isClickable()) || (!v1_1.isEnabled())) {
                        com.yunke.rpa.uni.UiObject.s0(v1_1, 0, 0, 2, 0);
                    } else {
                        com.yunke.rpa.uni.UiObject.u(v1_1, 0, 0, 2, 0);
                    }
                    v0_0.P0(1000);
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击发现按钮");
                }
                return 1;
            }
        }
        return 0;
    }

    public final boolean M(com.yunke.repository.model.TiktokGrowUpTaskModel p1, com.yunke.repository.db.table.AppInstanceModel p2, Boolean p3, com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback p4, long p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "taskModel");
        if (p3 != 0) {
            com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.b = p3.booleanValue();
        }
        com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.i = 0;
        com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.c = p1;
        com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.h = p5;
        com.yunke.helper.script.growup.GrowUpHomeLocalityXhsScript.g = System.currentTimeMillis();
        boolean v1_2 = this.O("", p2);
        if (!this.d()) {
            return v1_2;
        } else {
            return 0;
        }
    }
}
