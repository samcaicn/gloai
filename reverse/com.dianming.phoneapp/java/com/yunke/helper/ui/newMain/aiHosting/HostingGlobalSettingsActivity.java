package com.yunke.helper.ui.newMain.aiHosting;
public final class HostingGlobalSettingsActivity extends com.yunke.view.YunkeBaseActivity {
    public static final com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$Companion d;
    public static final int e;
    private final kotlin.Lazy a;
    private final androidx.activity.result.ActivityResultLauncher b;
    private final androidx.activity.result.ActivityResultLauncher c;

    static HostingGlobalSettingsActivity()
    {
        com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity.d = new com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$Companion(0);
        com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity.e = 8;
        return;
    }

    public HostingGlobalSettingsActivity()
    {
        this.a = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel), new com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$special$$inlined$viewModels$default$3(0, this));
        androidx.activity.result.ActivityResultLauncher v0_3 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$taskChooseLauncher$1(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "registerForActivityResul…)\n            }\n        }");
        this.b = v0_3;
        androidx.activity.result.ActivityResultLauncher v0_7 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$aiReplyLauncher$1(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "registerForActivityResul…,\n            )\n        }");
        this.c = v0_7;
        return;
    }

    public static final synthetic Object J(com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity p0, kotlin.coroutines.Continuation p1)
    {
        return p0.S(p1);
    }

    public static final synthetic androidx.activity.result.ActivityResultLauncher K(com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity p0)
    {
        return p0.c;
    }

    public static final synthetic Object L(com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity p0, String p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return p0.T(p1, p2, p3);
    }

    public static final synthetic androidx.activity.result.ActivityResultLauncher M(com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel N(com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity p0)
    {
        return p0.U();
    }

    public static final synthetic Object O(com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity p0, long p1, kotlin.coroutines.Continuation p3)
    {
        return p0.V(p1, p3);
    }

    public static final synthetic Object P(com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity p0, String p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return p0.W(p1, p2, p3);
    }

    public static final synthetic void Q(com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity p0)
    {
        p0.X();
        return;
    }

    public static final synthetic Object R(com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity p0, boolean p1, boolean p2, boolean p3, boolean p4, boolean p5, boolean p6, kotlin.coroutines.Continuation p7)
    {
        return p0.Y(p1, p2, p3, p4, p5, p6, p7);
    }

    private final Object S(kotlin.coroutines.Continuation p10)
    {
        return this.Y(com.yunke.helper.util.g.G("com.tencent.mm"), com.yunke.helper.util.g.G("com.ss.android.ugc.aweme"), com.yunke.helper.util.g.G("com.xingin.xhs"), com.yunke.helper.util.g.G("com.smile.gifmaker"), com.yunke.helper.util.g.G("com.tencent.wework"), com.yunke.helper.util.g.G("com.zhiliaoapp.musically"), p10);
    }

    private final Object T(String p2, int p3, kotlin.coroutines.Continuation p4)
    {
        switch (p2.hashCode()) {
            case -1789876998:
                if (p2.equals("TikTok")) {
                    return com.yunke.helper.script.GetAppInstanceScriptSuspend.a.e(p2, p3, p4);
                } else {
                }
            case 779763:
                if (p2.equals("微信")) {
                    return com.yunke.helper.script.GetAppInstanceScriptSuspend.a.f(p2, p3, p4);
                } else {
                }
            case 786368:
                if (p2.equals("快手")) {
                    return com.yunke.helper.script.GetAppInstanceScriptSuspend.a.b(p2, p3, p4);
                } else {
                }
            case 821277:
                if (p2.equals("抖音")) {
                    return com.yunke.helper.script.GetAppInstanceScriptSuspend.a.c(p2, p3, p4);
                } else {
                }
            case 23672915:
                if (p2.equals("小红书")) {
                    return com.yunke.helper.script.GetAppInstanceScriptSuspend.a.h(p2, p3, p4);
                } else {
                }
            case 622516972:
                if (p2.equals("企业微信")) {
                    return com.yunke.helper.script.GetAppInstanceScriptSuspend.a.g(p2, p3, p4);
                } else {
                }
            default:
        }
        return "";
    }

    private final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel U()
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel) this.a.getValue());
    }

    private final Object V(long p5, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$openSleep$1 v0_2;
        if (!(p7 instanceof com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$openSleep$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$openSleep$1(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$openSleep$1) p7);
            Object v1_2 = ((com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$openSleep$1) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$openSleep$1) p7).c = (v1_2 - -2147483648);
            }
        }
        Object v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        try {
            if (v2_0 == 0) {
                kotlin.ResultKt.throwOnFailure(v7_1);
                v0_2.c = 1;
                if (kotlinx.coroutines.DelayKt.delay(p5, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        } catch (Exception) {
        }
        return kotlin.Unit.INSTANCE;
    }

    private final Object W(String p18, String p19, kotlin.coroutines.Continuation p20)
    {
        com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$startAppGetInfo$1 v4_1;
        String v1_0 = p18;
        int v2_1 = p19;
        if (!(p20 instanceof com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$startAppGetInfo$1)) {
            v4_1 = new com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$startAppGetInfo$1(this, p20);
        } else {
            v4_1 = ((com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$startAppGetInfo$1) p20);
            Object v5_2 = ((com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$startAppGetInfo$1) p20).h;
            if ((v5_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$startAppGetInfo$1) p20).h = (v5_2 - -2147483648);
            }
        }
        String v1_2;
        String v11_0;
        int v6_0;
        int v2_2;
        int v7_1;
        int v2_0;
        String v1_8;
        int v6_1;
        com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil v3_0 = v4_1.f;
        Object v5_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v7_2 = 0;
        switch (v4_1.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v3_0);
                com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil v3_26 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                int v6_11 = new StringBuilder();
                v6_11.append("正在获取");
                v6_11.append(p19);
                v6_11.append("数量");
                v3_26.f(v6_11.toString());
                v4_1.a = this;
                v4_1.b = p18;
                v4_1.c = p19;
                v4_1.h = 1;
                v3_0 = com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.d(p18, p19, v4_1);
                if (v3_0 != v5_1) {
                    v6_0 = this;
                    com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil v3_2 = ((Number) v3_0).intValue();
                    String v14_1 = new StringBuilder();
                    v14_1.append("--installCount--");
                    v14_1.append(v3_2);
                    com.yunke.util.j.c("AutoTaskQueueService", v14_1.toString());
                    if (v3_2 != null) {
                        v11_0 = v6_0;
                        v6_1 = v2_1;
                        v2_0 = v3_2;
                        if (v7_2 >= v2_0) {
                            return "";
                        } else {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_1, "小红书")) {
                                if (v7_2 != 0) {
                                    com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.m(v1_0, v6_1, v7_2);
                                }
                                v7_1 = v1_0;
                                v1_2 = v7_2;
                                com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil v3_10 = new StringBuilder();
                                v3_10.append("启动了第");
                                v3_10.append(v1_2);
                                v3_10.append("个---");
                                v3_10.append(v6_1);
                                com.yunke.util.j.a("AutoTaskQueueService", v3_10.toString());
                                v4_1.a = v11_0;
                                v4_1.b = v7_1;
                                v4_1.c = v6_1;
                                v4_1.d = v2_0;
                                v4_1.e = v1_2;
                                v4_1.h = 6;
                                if (v11_0.V(2000, v4_1) != v5_1) {
                                    v4_1.a = v11_0;
                                    v4_1.b = v7_1;
                                    v4_1.c = v6_1;
                                    v4_1.d = v2_0;
                                    v4_1.e = v1_2;
                                    v4_1.h = 7;
                                    if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c(v6_1, v1_2, v4_1) != v5_1) {
                                        v4_1.a = v11_0;
                                        v4_1.b = v7_1;
                                        v4_1.c = v6_1;
                                        v4_1.d = v2_0;
                                        v4_1.e = v1_2;
                                        v4_1.h = 8;
                                        if (v11_0.T(v6_1, v1_2, v4_1) != v5_1) {
                                            v7_2 = (v1_2 + 1);
                                            v1_0 = v7_1;
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                                com.yunke.rpa.api.By.a.f();
                                v4_1.a = v11_0;
                                v4_1.b = v1_0;
                                v4_1.c = v6_1;
                                v4_1.d = v2_0;
                                v4_1.e = v7_2;
                                v4_1.h = 5;
                                if (v11_0.V(2000, v4_1) != v5_1) {
                                    v7_1 = v1_0;
                                    v1_2 = v7_2;
                                    com.yunke.helper.script.util.XhsScriptUtil.a.j(v11_0);
                                } else {
                                }
                            }
                        }
                    } else {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v2_1, "小红书")) {
                            com.yunke.helper.script.util.XhsScriptUtil.a.j(v6_0);
                            v4_1.a = v6_0;
                            v4_1.b = v2_1;
                            v4_1.c = 0;
                            v4_1.h = 2;
                            if (v6_0.V(2000, v4_1) == v5_1) {
                            }
                        }
                        v1_8 = v2_1;
                        v2_2 = v6_0;
                        v4_1.a = v2_2;
                        v4_1.b = v1_8;
                        v4_1.c = 0;
                        v4_1.h = 3;
                        if (v2_2.V(2000, v4_1) != v5_1) {
                            com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil v3_21 = new StringBuilder();
                            v3_21.append("启动默认的---");
                            v3_21.append(v1_8);
                            com.yunke.util.j.a("AutoTaskQueueService", v3_21.toString());
                            v4_1.a = 0;
                            v4_1.b = 0;
                            v4_1.h = 4;
                            String v1_9 = v2_2.T(v1_8, 0, v4_1);
                            if (v1_9 != v5_1) {
                                return v1_9;
                            } else {
                            }
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                String v1_15 = ((String) v4_1.c);
                int v2_7 = ((String) v4_1.b);
                v6_0 = ((com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                v2_1 = v1_15;
                v1_0 = v2_7;
                break;
            case 2:
                v1_8 = ((String) v4_1.b);
                v2_2 = ((com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 3:
                v1_8 = ((String) v4_1.b);
                v2_2 = ((com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v3_0);
                return v3_0;
            case 5:
                v1_2 = v4_1.e;
                v2_0 = v4_1.d;
                v6_1 = ((String) v4_1.c);
                v7_1 = ((String) v4_1.b);
                v11_0 = ((com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 6:
                v1_2 = v4_1.e;
                v2_0 = v4_1.d;
                v6_1 = ((String) v4_1.c);
                v7_1 = ((String) v4_1.b);
                v11_0 = ((com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 7:
                v1_2 = v4_1.e;
                v2_0 = v4_1.d;
                v6_1 = ((String) v4_1.c);
                v7_1 = ((String) v4_1.b);
                v11_0 = ((com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 8:
                v1_2 = v4_1.e;
                v2_0 = v4_1.d;
                v6_1 = ((String) v4_1.c);
                v7_1 = ((String) v4_1.b);
                v11_0 = ((com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v5_1;
    }

    private final void X()
    {
        if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(this)) {
            this.U().C();
            com.yunke.helper.script.CoroutineScriptExecutor.a.m(new com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$startCollectAccounts$1(this, 0), "获取账号信息", new com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$startCollectAccounts$2(this), new com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$startCollectAccounts$3(this), 0);
            return;
        } else {
            return;
        }
    }

    private final Object Y(boolean p6, boolean p7, boolean p8, boolean p9, boolean p10, boolean p11, kotlin.coroutines.Continuation p12)
    {
        com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$updateAppInfo$1 v0_2;
        if (!(p12 instanceof com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$updateAppInfo$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$updateAppInfo$1(this, p12);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$updateAppInfo$1) p12);
            Object v1_2 = ((com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$updateAppInfo$1) p12).j;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$updateAppInfo$1) p12).j = (v1_2 - -2147483648);
            }
        }
        String v10_1;
        com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity v11_1;
        String v9_1;
        Object v12_4;
        String v9_3;
        String v7_10;
        String v10_6;
        String v9_2;
        String v8_6;
        String v6_1;
        String v8_1;
        com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity v2_3;
        String v6_2;
        String v7_2;
        String v8_4;
        String v7_5;
        String v6_10;
        Object v12_3 = v0_2.h;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.j) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v12_3);
                Object v12_9 = com.yunke.repository.db.AppDB.Companion.get(this).getAppInstanceDao();
                if ((p6 == null) || (com.yunke.helper.script.Script.a.h())) {
                    v12_4 = "";
                    v6_2 = p10;
                    v10_6 = v12_9;
                    v2_3 = this;
                    if ((p7 == null) || (com.yunke.helper.script.Script.a.h())) {
                        v7_2 = p9;
                        v9_1 = v10_6;
                        v10_1 = v2_3;
                        if ((p11 == null) || (com.yunke.helper.script.Script.a.h())) {
                            if ((p8 == null) || (com.yunke.helper.script.Script.a.h())) {
                                v8_4 = v9_1;
                                v9_3 = v10_1;
                                if ((v7_2 == null) || (com.yunke.helper.script.Script.a.h())) {
                                    if ((v6_2 == null) || (com.yunke.helper.script.Script.a.h())) {
                                    } else {
                                        v8_4.deleteAppInstanceFromNameModel("企业微信");
                                        v0_2.a = 0;
                                        v0_2.b = 0;
                                        v0_2.j = 6;
                                        v12_3 = v9_3.W("com.tencent.wework", "企业微信", v0_2);
                                        if (v12_3 != v1_1) {
                                            v12_4 = ((String) v12_3);
                                        } else {
                                            return v1_1;
                                        }
                                    }
                                } else {
                                    v8_4.deleteAppInstanceFromNameModel("快手");
                                    v0_2.a = v9_3;
                                    v0_2.b = v8_4;
                                    v0_2.c = v6_2;
                                    v0_2.j = 5;
                                    v12_3 = v9_3.W("com.smile.gifmaker", "快手", v0_2);
                                    if (v12_3 != v1_1) {
                                        v7_10 = v8_4;
                                        v8_6 = v9_3;
                                        v12_4 = ((String) v12_3);
                                        v9_3 = v8_6;
                                        v8_4 = v7_10;
                                    } else {
                                        return v1_1;
                                    }
                                }
                            } else {
                                v9_1.deleteAppInstanceFromNameModel("小红书");
                                v0_2.a = v10_1;
                                v0_2.b = v9_1;
                                v0_2.c = v7_2;
                                v0_2.d = v6_2;
                                v0_2.j = 4;
                                v12_3 = v10_1.W("com.xingin.xhs", "小红书", v0_2);
                                if (v12_3 != v1_1) {
                                    v8_4 = v9_1;
                                    v9_3 = v10_1;
                                    v12_4 = ((String) v12_3);
                                } else {
                                    return v1_1;
                                }
                            }
                        } else {
                            v9_1.deleteAppInstanceFromNameModel("TikTok");
                            v0_2.a = v10_1;
                            v0_2.b = v9_1;
                            v0_2.c = p8;
                            v0_2.d = v7_2;
                            v0_2.e = v6_2;
                            v0_2.j = 3;
                            v12_3 = v10_1.W("com.zhiliaoapp.musically", "TikTok", v0_2);
                            if (v12_3 != v1_1) {
                                v12_4 = ((String) v12_3);
                            } else {
                                return v1_1;
                            }
                        }
                    } else {
                        v10_6.deleteAppInstanceFromNameModel("抖音");
                        v0_2.a = v2_3;
                        v0_2.b = v10_6;
                        v0_2.c = p8;
                        v0_2.d = p9;
                        v0_2.e = v6_2;
                        v0_2.f = p11;
                        v0_2.j = 2;
                        v12_3 = v2_3.W("com.ss.android.ugc.aweme", "抖音", v0_2);
                        if (v12_3 != v1_1) {
                            v9_2 = p8;
                            v8_1 = p9;
                            v7_5 = v6_2;
                            v6_1 = p11;
                            v11_1 = v2_3;
                            v12_4 = ((String) v12_3);
                            p11 = v6_1;
                            v6_2 = v7_5;
                            v7_2 = v8_1;
                            p8 = v9_2;
                            v9_1 = v10_6;
                            v10_1 = v11_1;
                        } else {
                            return v1_1;
                        }
                    }
                } else {
                    v12_9.deleteAppInstanceFromNameModel("微信");
                    v0_2.a = this;
                    v0_2.b = v12_9;
                    v0_2.c = p7;
                    v0_2.d = p8;
                    v0_2.e = p9;
                    v0_2.f = p10;
                    v0_2.g = p11;
                    v0_2.j = 1;
                    String v6_15 = this.W("com.tencent.mm", "微信", v0_2);
                    if (v6_15 != v1_1) {
                        v12_3 = v6_15;
                        v6_10 = v12_9;
                        v2_3 = this;
                        v12_4 = ((String) v12_3);
                        v10_6 = v6_10;
                        v6_2 = p10;
                    } else {
                        return v1_1;
                    }
                }
            case 1:
                p11 = v0_2.g;
                p10 = v0_2.f;
                p9 = v0_2.e;
                p8 = v0_2.d;
                p7 = v0_2.c;
                v6_10 = ((com.yunke.repository.db.dao.AppInstanceDao) v0_2.b);
                v2_3 = ((com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_3);
                break;
            case 2:
                v6_1 = v0_2.f;
                v7_5 = v0_2.e;
                v8_1 = v0_2.d;
                v9_2 = v0_2.c;
                v10_6 = ((com.yunke.repository.db.dao.AppInstanceDao) v0_2.b);
                v11_1 = ((com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_3);
                break;
            case 3:
                v6_2 = v0_2.e;
                v7_2 = v0_2.d;
                p8 = v0_2.c;
                v9_1 = ((com.yunke.repository.db.dao.AppInstanceDao) v0_2.b);
                v10_1 = ((com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_3);
                break;
            case 4:
                v6_2 = v0_2.d;
                v7_2 = v0_2.c;
                v8_4 = ((com.yunke.repository.db.dao.AppInstanceDao) v0_2.b);
                v9_3 = ((com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_3);
                break;
            case 5:
                v6_2 = v0_2.c;
                v7_10 = ((com.yunke.repository.db.dao.AppInstanceDao) v0_2.b);
                v8_6 = ((com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_3);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v12_3);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v12_4, "主动中断")) {
            return v12_4;
        } else {
            return "主动中断";
        }
    }

    protected void initView()
    {
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        this.getWindow().getDecorView().setSystemUiVisibility(9472);
        this.getWindow().setStatusBarColor(androidx.core.content.ContextCompat.getColor(this, 2131100677));
        androidx.compose.ui.platform.ComposeView v2_1 = new androidx.compose.ui.platform.ComposeView(this, 0, 0, 6, 0);
        v2_1.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(622753587, 1, new com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity$setContentId$view$1$1(this)));
        this.setRootView(v2_1);
        return 0;
    }
}
