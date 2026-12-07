package com.yunke.helper.script.growup;
public final class GrowUpHomeFindXhsScript {
    public static final com.yunke.helper.script.growup.GrowUpHomeFindXhsScript a;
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

    static GrowUpHomeFindXhsScript()
    {
        com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.a = new com.yunke.helper.script.growup.GrowUpHomeFindXhsScript();
        com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.d = new java.util.ArrayList();
        com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.e = new java.util.ArrayList();
        com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.f = new java.util.ArrayList();
        com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.l = "";
        com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.n = 8;
        return;
    }

    private GrowUpHomeFindXhsScript()
    {
        return;
    }

    private final boolean A()
    {
        int v1_0 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.c;
        com.yunke.repository.model.TiktokGrowUpTaskModel v2 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_0 = 0;
        }
        if (com.yunke.helper.script.growup.TiktokGrowUpScript.a.o("1", v1_0.getInteraction())) {
            int v1_1 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.c;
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

    private final boolean B(com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p18)
    {
        if (!this.d()) {
            p18.setType(3);
            if (!this.d()) {
                if (!this.v()) {
                    int v5_15;
                    com.yunke.rpa.api.By v1_1 = com.yunke.rpa.api.By.a;
                    v1_1.P0(5000);
                    if (v1_1.q("android.widget.TextView").v("评论框").P(2000) == null) {
                        int v5_14 = v1_1.q("android.widget.Button").z("评论").w0(1).P(2000);
                        if ((v5_14 == 0) || (!com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.a.g())) {
                            v5_15 = 0;
                        } else {
                            com.yunke.rpa.uni.UiObject.u(v5_14, 0, 0, 2, 0);
                            v5_15 = 1;
                        }
                    } else {
                        v5_15 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.a.g();
                    }
                    void v14_0;
                    if (v5_15 == 0) {
                        v14_0 = this;
                    } else {
                        long v12_14 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.c;
                        if (v12_14 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                            v12_14 = 0;
                        }
                        if ((v12_14.getReplyType() != 1) || (android.text.TextUtils.isEmpty(p18.getTitle()))) {
                        } else {
                            v14_0 = this.k(p18.getTitle(), String.valueOf(p18.getType()));
                        }
                    }
                    void v14_2 = v14_0.h();
                    long v12_22 = v1_1.q("android.widget.Button").z("点赞").P(2000);
                    if ((v12_22 != 0) && (com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.a.A())) {
                        if ((!v12_22.isEnabled()) || (!v12_22.isClickable())) {
                            com.yunke.rpa.uni.UiObject.s0(v12_22, 0, 0, 2, 0);
                        } else {
                            com.yunke.rpa.uni.UiObject.u(v12_22, 0, 0, 2, 0);
                        }
                        p18.setLike(1);
                        com.yunke.rpa.api.By.Q0(v1_1, 0, 1, 0);
                    }
                    String v9_1 = v1_1.q("android.widget.Button").z("收藏").P(2000);
                    if ((v9_1 != null) && (com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.a.f())) {
                        if ((!v9_1.isEnabled()) || (!v9_1.isClickable())) {
                            com.yunke.rpa.uni.UiObject.s0(v9_1, 0, 0, 2, 0);
                        } else {
                            com.yunke.rpa.uni.UiObject.u(v9_1, 0, 0, 2, 0);
                        }
                        p18.setCollection(1);
                        com.yunke.rpa.api.By.Q0(v1_1, 0, 1, 0);
                    }
                    String v9_2 = v14_2.o();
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
                            int v4_4;
                            v1_1.P0(1500);
                            com.yunke.rpa.uni.UiObject v3_4 = v1_1.q("android.widget.EditText").P(3000);
                            if (v3_4 == null) {
                                v3_1 = "android.widget.TextView";
                                v4_4 = 0;
                            } else {
                                v3_4.K0(v9_2, 0);
                                com.yunke.rpa.api.By.Q0(v1_1, 0, 1, 0);
                                v3_1 = "android.widget.TextView";
                                int v4_3 = v1_1.q("android.widget.TextView").n0("发送").P(2000);
                                if (v4_3 == 0) {
                                } else {
                                    com.yunke.rpa.uni.UiObject.s0(v4_3, 0, 0, 2, 0);
                                    p18.setReply(1);
                                    p18.setReply(v9_2);
                                    com.yunke.rpa.api.By.Q0(v1_1, 0, 1, 0);
                                    v4_4 = kotlin.Unit.INSTANCE;
                                }
                            }
                            if (v4_4 != 0) {
                                if (!v14_2.d()) {
                                    if (!v14_2.v()) {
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
                        int v4_7 = v1_1.q("android.widget.EditText").P(3000);
                        if (v4_7 != 0) {
                            long v12_9 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.a;
                            v4_7.K0(v12_9.o(), 0);
                            com.yunke.rpa.api.By.Q0(v1_1, 0, 1, 0);
                            com.yunke.rpa.uni.UiObject v3_7 = v1_1.q(v3_1).n0("发送").P(2000);
                            if (v3_7 != null) {
                                long v12_10 = v12_9.I(0);
                                v1_1.P0(1000);
                                com.yunke.rpa.uni.UiObject.s0(v3_7, 0, 0, 2, 0);
                                p18.setReply(1);
                                p18.setReply(v9_2);
                                v12_10.I(1);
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

    private final boolean C(com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p15)
    {
        if (!this.d()) {
            p15.setType(2);
            if (!this.d()) {
                if (!this.v()) {
                    void v6_2;
                    com.yunke.rpa.api.By v3_1 = com.yunke.rpa.api.By.a;
                    v3_1.P0(5000);
                    if (v3_1.q("android.widget.EditText").P(2000) == null) {
                        v6_2 = 0;
                    } else {
                        v6_2 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.a.g();
                    }
                    if (v6_2 != 0) {
                        String v10_0 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.c;
                        if (v10_0 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                            v10_0 = 0;
                        }
                        if ((v10_0.getReplyType() == 1) && (!android.text.TextUtils.isEmpty(p15.getTitle()))) {
                            this.k(p15.getTitle(), String.valueOf(p15.getType()));
                        }
                    }
                    this.i();
                    if (this.A()) {
                        String v10_7 = com.yunke.helper.script.util.WechatScriptUtil.a;
                        v10_7.r();
                        v3_1.P0(100);
                        v10_7.r();
                        v3_1.P0(100);
                        v10_7.r();
                        p15.setLike(1);
                        com.yunke.rpa.api.By.Q0(v3_1, 0, 1, 0);
                    }
                    long v7_3 = this.o();
                    if ((v6_2 != 0) && (!android.text.TextUtils.isEmpty(v7_3))) {
                        void v6_6 = v3_1.q("android.widget.EditText").P(3000);
                        if (v6_6 != 0) {
                            com.yunke.rpa.uni.UiObject.s0(v6_6, 0, 0, 2, 0);
                            v3_1.P0(1000);
                            com.yunke.rpa.uni.UiObject v5_3 = v3_1.q("android.widget.EditText").P(3000);
                            if (v5_3 != null) {
                                v5_3.K0(v7_3, 0);
                                com.yunke.rpa.api.By.Q0(v3_1, 0, 1, 0);
                                com.yunke.rpa.uni.UiObject v5_8 = v3_1.q("android.widget.TextView").n0("发送").P(2000);
                                if (v5_8 != null) {
                                    void v6_9 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.a.I(0);
                                    v3_1.P0(1000);
                                    com.yunke.rpa.uni.UiObject.s0(v5_8, 0, 0, 2, 0);
                                    p15.setReply(1);
                                    p15.setReply(v7_3);
                                    com.yunke.rpa.api.By.Q0(v3_1, 0, 1, 0);
                                    v6_9.I(1);
                                }
                            }
                        }
                    }
                    if (!this.d()) {
                        if (!this.v()) {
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

    private final boolean D(com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p17)
    {
        if (!this.d()) {
            p17.setType(1);
            if (!this.d()) {
                if (!this.v()) {
                    void v5_9;
                    com.yunke.rpa.api.By v3_1 = com.yunke.rpa.api.By.a;
                    v3_1.P0(5000);
                    if (v3_1.q("android.widget.EditText").P(2000) == null) {
                        v5_9 = 0;
                    } else {
                        v5_9 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.a.g();
                    }
                    void v11_0;
                    if (v5_9 == 0) {
                        v11_0 = this;
                    } else {
                        com.yunke.helper.script.util.WechatScriptUtil v9_1 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.c;
                        if (v9_1 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                            v9_1 = 0;
                        }
                        if ((v9_1.getReplyType() != 1) || (android.text.TextUtils.isEmpty(p17.getTitle()))) {
                        } else {
                            v11_0 = this.k(p17.getTitle(), String.valueOf(p17.getType()));
                        }
                    }
                    void v11_2 = v11_0.i();
                    if (v11_2.A()) {
                        com.yunke.helper.script.util.WechatScriptUtil v9_11;
                        com.yunke.helper.script.util.WechatScriptUtil v9_10 = v3_1.q("android.widget.Button").z("点赞").P(2000);
                        if (v9_10 == null) {
                            v9_11 = 0;
                        } else {
                            if (com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.a.A()) {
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
                    if ((v9_15 != null) && (com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.a.f())) {
                        if ((!v9_15.isEnabled()) || (!v9_15.isClickable())) {
                            com.yunke.rpa.uni.UiObject.s0(v9_15, 0, 0, 2, 0);
                        } else {
                            com.yunke.rpa.uni.UiObject.u(v9_15, 0, 0, 2, 0);
                        }
                        p17.setCollection(1);
                        com.yunke.rpa.api.By.Q0(v3_1, 0, 1, 0);
                    }
                    com.yunke.helper.script.util.WechatScriptUtil v9_0 = v11_2.o();
                    if ((v5_9 != 0) && (!android.text.TextUtils.isEmpty(v9_0))) {
                        void v5_2 = v3_1.q("android.widget.EditText").P(3000);
                        if (v5_2 != 0) {
                            com.yunke.rpa.uni.UiObject.s0(v5_2, 0, 0, 2, 0);
                            v3_1.P0(1000);
                            com.yunke.rpa.uni.UiObject v4_1 = v3_1.q("android.widget.EditText").P(3000);
                            if (v4_1 != null) {
                                v4_1.K0(v9_0, 0);
                                com.yunke.rpa.api.By.Q0(v3_1, 0, 1, 0);
                                com.yunke.rpa.uni.UiObject v4_6 = v3_1.q("android.widget.TextView").n0("发送").P(2000);
                                if (v4_6 != null) {
                                    void v5_6 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.a.I(0);
                                    v3_1.P0(1000);
                                    com.yunke.rpa.uni.UiObject.s0(v4_6, 0, 0, 2, 0);
                                    p17.setReply(1);
                                    p17.setReply(v9_0);
                                    com.yunke.rpa.api.By.Q0(v3_1, 0, 1, 0);
                                    v5_6.I(1);
                                }
                            }
                        }
                    }
                    if (!v11_2.d()) {
                        if (!v11_2.v()) {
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

    private final boolean E()
    {
        boolean v0_0 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.c;
        int v1_0 = 0;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v0_0 = 0;
        }
        if (v0_0.isOpenPrivateMsgType()) {
            com.yunke.repository.model.TiktokGrowUpTaskModel v3 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.c;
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

    private final void F(String p7)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_0 = System.currentTimeMillis();
        if ((v0_0 - com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.j) > 1000) {
            com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.j = v0_0;
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p7);
        }
        return;
    }

    private final String G(String p7, java.util.List p8)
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

    private final void H(boolean p8)
    {
        if ((p8 != null) && (com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.e.size() > 0)) {
            java.util.List v8_5 = com.yunke.helper.script.Script.a.n();
            int v0_0 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.e.size();
            kotlinx.coroutines.CoroutineScope v1_1 = new StringBuilder();
            v1_1.append("保存的视频信息");
            v1_1.append(v0_0);
            com.yunke.util.j.a(v8_5, v1_1.toString());
            kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.helper.script.growup.GrowUpHomeFindXhsScript$a(this.p(), 0), 3, 0);
        }
        return;
    }

    private final void I(boolean p2)
    {
        com.yunke.helper.ui.windows.Windows.a.d0(p2);
        return;
    }

    public static synthetic boolean K(com.yunke.helper.script.growup.GrowUpHomeFindXhsScript p1, com.yunke.repository.model.TiktokGrowUpTaskModel p2, com.yunke.repository.db.table.AppInstanceModel p3, Boolean p4, com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback p5, long p6, int p8, Object p9)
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
        return p1.J(p2, p3, p4, p5, p6);
    }

    private final boolean L(String p6, com.yunke.repository.db.table.AppInstanceModel p7)
    {
        int v0_2 = com.yunke.helper.script.Script.a.n();
        int v1_2 = new StringBuilder();
        v1_2.append("开始任务taskConfig=");
        v1_2.append(p6);
        com.yunke.util.j.a(v0_2, v1_2.toString());
        if (com.blankj.utilcode.util.h.R("com.xingin.xhs")) {
            if (!this.d()) {
                if (!this.v()) {
                    this.q();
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
                                    this.F("进入首页...");
                                    com.yunke.rpa.api.By.a.P0(2000);
                                    if (!this.d()) {
                                        if ((this.r(p7)) || (this.r(p7))) {
                                            if (!this.d()) {
                                                if (!this.v()) {
                                                    boolean v6_22 = this.t();
                                                    if (!this.d()) {
                                                        return v6_22;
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

    static synthetic boolean M(com.yunke.helper.script.growup.GrowUpHomeFindXhsScript p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.L(p1, p2);
    }

    private final boolean N(com.yunke.repository.db.table.AppInstanceModel p8)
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

    static synthetic boolean O(com.yunke.helper.script.growup.GrowUpHomeFindXhsScript p0, com.yunke.repository.db.table.AppInstanceModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.N(p1);
    }

    public static final synthetic void a(String p0)
    {
        com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.l = p0;
        return;
    }

    public static final synthetic void b(boolean p0)
    {
        com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.m = p0;
        return;
    }

    private final void c(com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p5)
    {
        p5.setEndTime(com.yunke.common.util.DateUtils.a.i());
        java.util.ArrayList v0_8 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.d.iterator();
        while (v0_8.hasNext()) {
            com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel v1_0 = v0_8.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) v1_0).getKey(), p5.getKey())) {
            }
            com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel v1_1 = ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) v1_0);
            if (v1_1 == null) {
                com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.d.add(p5);
                java.util.ArrayList v0_4 = new java.util.ArrayList();
                v0_4.add(p5);
                com.yunke.helper.script.growup.XhsGrowUpScript.a.w(v0_4);
                return;
            } else {
                com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.d.remove(v1_1);
                com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.d.add(p5);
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
            int v3_0 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.k;
            if (v3_0 == 0) {
                com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.k = (v3_0 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
            }
        }
        return v1_2;
    }

    private final boolean e(com.yunke.rpa.uni.UiObject p23, String p24, com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p25)
    {
        if (!this.d()) {
            if (!this.v()) {
                if ((!android.text.TextUtils.isEmpty(p24)) && ((!kotlin.text.StringsKt.contains$default(p24, "相关评论", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(p24, "相关搜索", 0, 2, 0)))) {
                    if ((kotlin.text.StringsKt.contains$default(p24, "笔记", 0, 2, 0)) || ((kotlin.text.StringsKt.contains$default(p24, "视频", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(p24, "直播", 0, 2, 0)))) {
                        com.yunke.rpa.uni.UiObject v8_7 = com.yunke.helper.script.growup.XhsGrowUpScript.a;
                        com.yunke.rpa.uni.BySelector v11_5 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.c;
                        if (v11_5 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                            v11_5 = 0;
                        }
                        com.yunke.rpa.uni.BySelector v11_7 = v8_7.r("9", v11_5.getInteraction());
                        String v13_1 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.c;
                        if (v13_1 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                            v13_1 = 0;
                        }
                        int v12_5 = v8_7.r("10", v13_1.getInteraction());
                        String v13_3 = v8_7.i(p24);
                        long v14_3 = v8_7.f(p24);
                        String v15 = v8_7.g(p24);
                        String v5_18 = v8_7.e(p24);
                        if (!kotlin.text.StringsKt.contains$default(v13_3, "直播", 0, 2, 0)) {
                            if (!kotlin.text.StringsKt.contains$default(v13_3, "笔记", 0, 2, 0)) {
                                if (!kotlin.text.StringsKt.contains$default(v13_3, "视频", 0, 2, 0)) {
                                    return 0;
                                } else {
                                    if (v11_7 == null) {
                                        p25.setTitle(this.G(v5_18, kotlin.collections.CollectionsKt.listOf(new String[] {v14_3, v15}))));
                                    } else {
                                        return 0;
                                    }
                                }
                            } else {
                                p25.setTitle(this.G(v5_18, kotlin.collections.CollectionsKt.listOf(new String[] {v14_3, v15}))));
                            }
                        } else {
                            if (v12_5 == 0) {
                                p25.setTitle(this.G(v8_7.h(p24), kotlin.collections.CollectionsKt.listOf(new String[] {v14_3, v15}))));
                            } else {
                                return 0;
                            }
                        }
                        p25.setPublisher(this.G(v15, kotlin.collections.CollectionsKt.listOf("来自")));
                        if (!android.text.TextUtils.isEmpty(p25.getPublisher())) {
                            if ((!p23.isClickable()) || (!p23.isEnabled())) {
                                com.yunke.rpa.api.By.x(com.yunke.rpa.api.By.a, p23.unwrap(), 0, 0, 4, 0);
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "clickedItem---oldClicks");
                            } else {
                                com.yunke.rpa.uni.UiObject.u(p23, 0, 0, 2, 0);
                            }
                            String v5_11 = new StringBuilder();
                            v5_11.append("进入");
                            v5_11.append(p24);
                            void v0_1 = this.F(v5_11.toString());
                            p25.setStartTime(com.yunke.common.util.DateUtils.a.i());
                            String v1_4 = com.yunke.rpa.api.By.a;
                            v1_4.P0(2000);
                            if (!v0_1.d()) {
                                com.yunke.rpa.uni.BySelector v11_2 = v1_4.q("TextView").n0("点击领取").P(1500);
                                com.yunke.rpa.uni.UiObject vtmp50 = v1_4.q("TextView").n0("送你见面礼").P(800);
                                if ((v11_2 != null) && (vtmp50 != null)) {
                                    com.yunke.rpa.api.By.h(v1_4, 0, 0, 2, 0);
                                    v1_4.P0(1000);
                                }
                                if (v1_4.R0("设备异常，请尝试关闭/卸载风险插件或重启试试").w0(1).P(2000) == null) {
                                    boolean v3_5;
                                    if (!kotlin.text.StringsKt.contains$default(v13_3, "笔记", 0, 2, 0)) {
                                        if (!kotlin.text.StringsKt.contains$default(v13_3, "直播", 0, 2, 0)) {
                                            v3_5 = v0_1.D(p25);
                                        } else {
                                            v3_5 = v0_1.C(p25);
                                        }
                                    } else {
                                        v3_5 = v0_1.B(p25);
                                    }
                                    if (v3_5) {
                                        v0_1 = v0_1.c(p25);
                                    }
                                    if (!v0_1.d()) {
                                        v1_4.P0(1000);
                                        return v3_5;
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "设备异常，请尝试关闭/卸载风险插件或重启试试");
                                    com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.i = 1;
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
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    private final boolean f()
    {
        int v1_0 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.c;
        com.yunke.repository.model.TiktokGrowUpTaskModel v2 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_0 = 0;
        }
        if (com.yunke.helper.script.growup.TiktokGrowUpScript.a.o("2", v1_0.getInteraction())) {
            int v1_1 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.c;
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

    private final boolean g()
    {
        int v1_0 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.c;
        com.yunke.repository.model.TiktokGrowUpTaskModel v2 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_0 = 0;
        }
        if (com.yunke.helper.script.growup.TiktokGrowUpScript.a.o("7", v1_0.getInteraction())) {
            boolean v0_2 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.c;
            if (!v0_2) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                v0_2 = 0;
            }
            if (android.text.TextUtils.isEmpty(v0_2.getReply())) {
                boolean v0_5 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.c;
                if (!v0_5) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                    v0_5 = 0;
                }
                if (v0_5.getReplyType() == 2) {
                    return 0;
                }
            }
            int v1_2 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.c;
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

    private final void h()
    {
        if (!this.v()) {
            String v0_4 = (((long) 60000) * this.n());
            this.u(v0_4);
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

    private final void i()
    {
        if (!this.v()) {
            String v0_4 = (((long) 60000) * this.n());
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

    private final boolean j()
    {
        boolean v0_0 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.c;
        int v1_0 = 0;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v0_0 = 0;
        }
        if (v0_0.isOpenFollowType()) {
            com.yunke.repository.model.TiktokGrowUpTaskModel v3 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.c;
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

    private final void k(String p17, String p18)
    {
        com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.l = "";
        com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.m = 0;
        retrofit2.Call v0_3 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.helper.script.growup.GrowUpHomeFindXhsScript$getCommentStr$2 v1_0 = new com.yunke.repository.model.GetCommentContentModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        v1_0.setAnalysisType("10");
        v1_0.setAnalysisSubType(p18);
        v1_0.setTitle(p17);
        v0_3.b(v1_0).enqueue(new com.yunke.helper.script.growup.GrowUpHomeFindXhsScript$getCommentStr$2());
        return;
    }

    private final boolean l(int p7)
    {
        int v0_1 = com.yunke.helper.script.Script.a.n();
        String v1_3 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.c;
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
        int v0_2 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.c;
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

    private final com.yunke.rpa.uni.UiObject m()
    {
        com.yunke.rpa.uni.UiObject v0_9 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(3000);
        if (v0_9 != null) {
            if (!v0_9.isEmpty()) {
                if (v0_9.size() != 1) {
                    if (v0_9.size() != 2) {
                        return ((com.yunke.rpa.uni.UiObject) v0_9.get((v0_9.size() - 1)));
                    } else {
                        int v2_6 = ((com.yunke.rpa.uni.UiObject) v0_9.get(0));
                        com.yunke.rpa.uni.UiObject v0_5 = ((com.yunke.rpa.uni.UiObject) v0_9.get(1));
                        if (v2_6.l().bottom <= v0_5.l().bottom) {
                            return v0_5;
                        } else {
                            return v2_6;
                        }
                    }
                } else {
                    return ((com.yunke.rpa.uni.UiObject) v0_9.get(0));
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final long n()
    {
        int v1_0 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.c;
        int v2_0 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_0 = 0;
        }
        int v1_1 = v1_0.getFrequencyLeft();
        com.yunke.repository.model.TiktokGrowUpTaskModel v4 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.c;
        if (v4 != null) {
            v2_0 = v4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
        }
        return ((long) kotlin.random.Random.Default.nextInt(v1_1, (v2_0.getFrequencyRight() + 1)));
    }

    private final String o()
    {
        String v0_0 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.c;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v0_0 = 0;
        }
        String v0_1 = v0_0.getReply();
        String v3_1 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.c;
        if (v3_1 != null) {
            v1_0 = v3_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
        }
        if (v1_0.getReplyType() == 1) {
            v0_1 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.l;
        }
        String v1_3 = com.yunke.helper.script.Script.a.n();
        String v2_3 = new StringBuilder();
        v2_3.append("getReplyContent text=");
        v2_3.append(v0_1);
        com.yunke.util.j.a(v1_3, v2_3.toString());
        return v0_1;
    }

    private final java.util.List p()
    {
        java.util.Iterator v0_0 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.e;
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

    private final void q()
    {
        com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.f.clear();
        com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.d.clear();
        com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.e.clear();
        return;
    }

    private final boolean r(com.yunke.repository.db.table.AppInstanceModel p3)
    {
        if (!this.d()) {
            if (this.N(p3)) {
                com.yunke.rpa.api.By.a.P0(1000);
                this.F("正在进入发现频道，请稍等...");
                return this.x(1);
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    static synthetic boolean s(com.yunke.helper.script.growup.GrowUpHomeFindXhsScript p0, com.yunke.repository.db.table.AppInstanceModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.r(p1);
    }

    private final boolean t()
    {
        while(true) {
            com.yunke.rpa.api.By.a.P0(1500);
            if (!this.v()) {
                if (!this.y()) {
                    if (!this.d()) {
                        if (!com.yunke.helper.script.growup.XhsGrowUpScript.a.t()) {
                            if (!this.l(com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.e.size())) {
                                String v1_14 = this.m();
                                if (v1_14 != null) {
                                    int v4 = v1_14.p();
                                    int v5 = 0;
                                    while (v5 < v4) {
                                        if (!this.y()) {
                                            if (!this.d()) {
                                                if (!this.l(com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.e.size())) {
                                                    if (!this.v()) {
                                                        int v6_13 = v1_14.o(v5);
                                                        if (v6_13 != 0) {
                                                            if (v6_13.isVisibleToUser()) {
                                                                int v8_3 = new com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8388607, 0);
                                                                v8_3.setKey("");
                                                                int v7_12 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.c;
                                                                if (v7_12 == 0) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                                                                    v7_12 = 0;
                                                                }
                                                                v8_3.setBatchId(v7_12.getBatchId());
                                                                v8_3.setPlatform("xhs");
                                                                v8_3.setType(1);
                                                                int v7_15 = com.yunke.rpa.api.By.a;
                                                                if (v6_13.N(v7_15.q("TextView").n0("大家都在搜")) == null) {
                                                                    StringBuilder v12_2 = com.yunke.helper.script.growup.XhsGrowUpScript.a;
                                                                    String v14_0 = com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.c;
                                                                    if (v14_0 == null) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                                                                        v14_0 = 0;
                                                                    }
                                                                    java.util.List v9_1 = v12_2.r("8", v14_0.getInteraction());
                                                                    String v14_4 = v6_13.N(v7_15.q("TextView").n0("赞助"));
                                                                    com.yunke.helper.script.Script v10_2 = v6_13.N(v7_15.q("TextView").n0("广告"));
                                                                    if ((v9_1 != null) || ((v14_4 == null) && (v10_2 == null))) {
                                                                        java.util.List v9_3 = v6_13.I(v7_15.q("TextView"));
                                                                        int v7_3 = v6_13.I(v7_15.q("android.widget.FrameLayout").w0(1)).iterator();
                                                                        while (v7_3.hasNext()) {
                                                                            com.yunke.helper.script.Script v10_5 = v7_3.next();
                                                                            if (!android.text.TextUtils.isEmpty(String.valueOf(((com.yunke.rpa.uni.UiObject) v10_5).F()))) {
                                                                            }
                                                                            int v7_4;
                                                                            com.yunke.helper.script.Script v10_6 = ((com.yunke.rpa.uni.UiObject) v10_5);
                                                                            if (v10_6 == null) {
                                                                                v7_4 = 0;
                                                                            } else {
                                                                                v7_4 = v10_6.F();
                                                                            }
                                                                            int v7_5 = String.valueOf(v7_4);
                                                                            if (android.text.TextUtils.isEmpty(v7_5)) {
                                                                                com.yunke.helper.script.Script v10_10 = v6_13.N(com.yunke.rpa.api.By.a.q("android.widget.LinearLayout"));
                                                                                if (v10_10 != null) {
                                                                                    v7_5 = String.valueOf(v10_10.F());
                                                                                }
                                                                            }
                                                                            com.yunke.helper.script.Script v10_11 = com.yunke.helper.script.Script.a;
                                                                            long v11_6 = v10_11.n();
                                                                            java.util.List v9_4 = v9_3.size();
                                                                            StringBuilder v12_4 = new StringBuilder();
                                                                            v12_4.append("列表第");
                                                                            v12_4.append(v5);
                                                                            v12_4.append("个--textViewList===----");
                                                                            v12_4.append(v9_4);
                                                                            v12_4.append("---");
                                                                            v12_4.append(v7_5);
                                                                            com.yunke.util.j.a(v11_6, v12_4.toString());
                                                                            if (!android.text.TextUtils.isEmpty(v7_5)) {
                                                                                v8_3.setKey(v7_5);
                                                                                if ((!android.text.TextUtils.isEmpty(v7_5)) && (!com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.e.contains(v8_3.getKey()))) {
                                                                                    com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.e.add(v8_3.getKey());
                                                                                    this.e(v6_13, v7_5, v8_3);
                                                                                    int v6_0 = com.yunke.rpa.api.By.a;
                                                                                    v6_0.P0(1000);
                                                                                    if (!this.x(0)) {
                                                                                        com.yunke.rpa.api.By.h(v6_0, 0, 0, 2, 0);
                                                                                        com.yunke.rpa.api.By.Q0(v6_0, 0, 1, 0);
                                                                                    }
                                                                                    if (v5 == (v4 - 1)) {
                                                                                        if (!com.yunke.helper.script.growup.XhsGrowUpScript.a.y(v1_14)) {
                                                                                            com.yunke.util.j.a(v10_11.n(), "closed3");
                                                                                            return 1;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                if (v5 == (v4 - 1)) {
                                                                                    if (!com.yunke.helper.script.growup.XhsGrowUpScript.a.y(v1_14)) {
                                                                                        com.yunke.util.j.a(v10_11.n(), "closed3");
                                                                                        return 1;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        v10_5 = 0;
                                                                    } else {
                                                                        if (v5 == (v4 - 1)) {
                                                                            if (v12_2.y(v1_14)) {
                                                                                break;
                                                                            }
                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "closed3");
                                                                            return 1;
                                                                        }
                                                                    }
                                                                } else {
                                                                    if (v5 == (v4 - 1)) {
                                                                        if (com.yunke.helper.script.growup.XhsGrowUpScript.a.y(v1_14)) {
                                                                            break;
                                                                        }
                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "closed3");
                                                                        return 1;
                                                                    }
                                                                }
                                                            } else {
                                                                if (v5 == (v4 - 1)) {
                                                                    if (com.yunke.helper.script.growup.XhsGrowUpScript.a.y(v1_14)) {
                                                                        break;
                                                                    }
                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "closed2");
                                                                    return 1;
                                                                }
                                                            }
                                                        } else {
                                                            if (v5 == (v4 - 1)) {
                                                                if (com.yunke.helper.script.growup.XhsGrowUpScript.a.y(v1_14)) {
                                                                    break;
                                                                }
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "closed2");
                                                                return 1;
                                                            }
                                                        }
                                                        v5++;
                                                    } else {
                                                        return 1;
                                                    }
                                                } else {
                                                    return 1;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            return 1;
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
        }
    }

    private final boolean u(long p6)
    {
        int v1 = 0;
        while (((long) v1) <= p6) {
            if (!this.v()) {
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

    private final boolean v()
    {
        int v0_2;
        if (com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.h > (System.currentTimeMillis() - com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.g)) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        if (v0_2 != 0) {
            String v1_1 = com.yunke.helper.script.Script.a.n();
            String v2_1 = (System.currentTimeMillis() - com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.g);
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append(v2_1);
            v6_1.append("----到时间了");
            v6_1.append(com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.h);
            com.yunke.util.j.a(v1_1, v6_1.toString());
        }
        return v0_2;
    }

    private final boolean w(long p6)
    {
        int v1 = 0;
        while (((long) v1) <= p6) {
            if (!this.v()) {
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

    private final boolean x(boolean p7)
    {
        String v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_4 = v0_0.q("android.widget.HorizontalScrollView").w0(1).P(3000);
        if (v1_4 != null) {
            com.yunke.rpa.uni.UiObject v1_1 = v1_4.N(v0_0.z("发现"));
            if (v1_1 != null) {
                if (p7) {
                    if ((!v1_1.isClickable()) || (!v1_1.isEnabled())) {
                        com.yunke.rpa.uni.UiObject.s0(v1_1, 0, 0, 2, 0);
                    } else {
                        com.yunke.rpa.uni.UiObject.u(v1_1, 0, 0, 2, 0);
                    }
                    v0_0.P0(1000);
                }
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击发现按钮");
                return 1;
            }
        }
        return 0;
    }

    private final boolean y()
    {
        return com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.i;
    }

    private final boolean z()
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

    public final boolean J(com.yunke.repository.model.TiktokGrowUpTaskModel p1, com.yunke.repository.db.table.AppInstanceModel p2, Boolean p3, com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback p4, long p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "taskModel");
        if (p3 != 0) {
            com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.b = p3.booleanValue();
        }
        com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.i = 0;
        com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.c = p1;
        com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.h = p5;
        com.yunke.helper.script.growup.GrowUpHomeFindXhsScript.g = System.currentTimeMillis();
        boolean v1_2 = this.L("", p2);
        if (!this.d()) {
            return v1_2;
        } else {
            return 0;
        }
    }
}
