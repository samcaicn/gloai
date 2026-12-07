package com.yunke.helper.autoTask;
public final class AiMoreAppInfoActivity extends com.yunke.helper.ui.base.BaseActivity {
    public static final int b = 8;
    private final kotlin.Lazy a;

    static AiMoreAppInfoActivity()
    {
        return;
    }

    public AiMoreAppInfoActivity()
    {
        this.a = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiMoreIdSettingViewModel), new com.yunke.helper.autoTask.AiMoreAppInfoActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.autoTask.AiMoreAppInfoActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.autoTask.AiMoreAppInfoActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    public static final synthetic Object J(com.yunke.helper.autoTask.AiMoreAppInfoActivity p0, String p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return p0.L(p1, p2, p3);
    }

    private final Object L(String p5, int p6, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.autoTask.AiMoreAppInfoActivity$b v0_2;
        if (!(p7 instanceof com.yunke.helper.autoTask.AiMoreAppInfoActivity$b)) {
            v0_2 = new com.yunke.helper.autoTask.AiMoreAppInfoActivity$b(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.autoTask.AiMoreAppInfoActivity$b) p7);
            Object v1_2 = ((com.yunke.helper.autoTask.AiMoreAppInfoActivity$b) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.autoTask.AiMoreAppInfoActivity$b) p7).c = (v1_2 - -2147483648);
            }
        }
        Object v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v7_1);
                switch (p5.hashCode()) {
                    case -1789876998:
                        if (p5.equals("TikTok")) {
                            v0_2.c = 4;
                            v7_1 = com.yunke.helper.script.GetAppInstanceScriptSuspend.a.e(p5, p6, v0_2);
                            if (v7_1 != v1_1) {
                                return ((String) v7_1);
                            } else {
                                return v1_1;
                            }
                        } else {
                        }
                    case 779763:
                        if (p5.equals("微信")) {
                            v0_2.c = 1;
                            v7_1 = com.yunke.helper.script.GetAppInstanceScriptSuspend.a.f(p5, p6, v0_2);
                            if (v7_1 != v1_1) {
                                return ((String) v7_1);
                            } else {
                                return v1_1;
                            }
                        } else {
                        }
                    case 786368:
                        if (p5.equals("快手")) {
                            v0_2.c = 5;
                            v7_1 = com.yunke.helper.script.GetAppInstanceScriptSuspend.a.b(p5, p6, v0_2);
                            if (v7_1 != v1_1) {
                                return ((String) v7_1);
                            } else {
                                return v1_1;
                            }
                        } else {
                        }
                    case 821277:
                        if (p5.equals("抖音")) {
                            v0_2.c = 3;
                            v7_1 = com.yunke.helper.script.GetAppInstanceScriptSuspend.a.c(p5, p6, v0_2);
                            if (v7_1 != v1_1) {
                                return ((String) v7_1);
                            } else {
                                return v1_1;
                            }
                        } else {
                        }
                    case 23672915:
                        if (p5.equals("小红书")) {
                            v0_2.c = 2;
                            v7_1 = com.yunke.helper.script.GetAppInstanceScriptSuspend.a.h(p5, p6, v0_2);
                            if (v7_1 != v1_1) {
                                return ((String) v7_1);
                            } else {
                                return v1_1;
                            }
                        } else {
                        }
                    case 622516972:
                        if (p5.equals("企业微信")) {
                            v0_2.c = 6;
                            v7_1 = com.yunke.helper.script.GetAppInstanceScriptSuspend.a.g(p5, p6, v0_2);
                            if (v7_1 != v1_1) {
                                return ((String) v7_1);
                            } else {
                                return v1_1;
                            }
                        } else {
                        }
                    default:
                }
                return "";
            case 1:
                kotlin.ResultKt.throwOnFailure(v7_1);
                return ((String) v7_1);
            case 2:
                kotlin.ResultKt.throwOnFailure(v7_1);
                return ((String) v7_1);
            case 3:
                kotlin.ResultKt.throwOnFailure(v7_1);
                return ((String) v7_1);
            case 4:
                kotlin.ResultKt.throwOnFailure(v7_1);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v7_1);
                return ((String) v7_1);
            case 6:
                kotlin.ResultKt.throwOnFailure(v7_1);
                return ((String) v7_1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return ((String) v7_1);
    }

    private final com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiMoreIdSettingViewModel M()
    {
        return ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiMoreIdSettingViewModel) this.a.getValue());
    }

    private final void N(String p1)
    {
        this.K(p1);
        return;
    }

    private final void Q()
    {
        com.yunke.helper.script.Script.a.T(0);
        com.yunke.helper.ui.windows.Windows v0_6 = com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.e(0);
        if (v0_6 > null) {
            com.yunke.util.TaskGlobalTimesManager.a.l("key_start_time");
            com.yunke.helper.ui.windows.Windows v0_2 = new android.content.Intent();
            v0_2.putExtra("type", "startTask");
            v0_2.putExtra("isFromMqtt", 0);
            v0_2.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.autoTask.AutoTaskQueueService);
            this.startService(v0_2);
            com.yunke.util.j.a("AiMoreAppInfoActivity-", "启动service");
            this.finish();
            return;
        } else {
            if (v0_6 != -2) {
                com.yunke.helper.ui.windows.Windows.a.H();
                this.finish();
                return;
            } else {
                this.finish();
                return;
            }
        }
    }

    public final void K(String p15)
    {
        kotlin.jvm.internal.Ref$BooleanRef v2_1 = new kotlin.jvm.internal.Ref$BooleanRef();
        kotlin.jvm.internal.Ref$BooleanRef v3_1 = new kotlin.jvm.internal.Ref$BooleanRef();
        kotlin.jvm.internal.Ref$BooleanRef v7_1 = new kotlin.jvm.internal.Ref$BooleanRef();
        kotlin.jvm.internal.Ref$BooleanRef v4_1 = new kotlin.jvm.internal.Ref$BooleanRef();
        kotlin.jvm.internal.Ref$BooleanRef v5_1 = new kotlin.jvm.internal.Ref$BooleanRef();
        kotlin.jvm.internal.Ref$BooleanRef v6_1 = new kotlin.jvm.internal.Ref$BooleanRef();
        if (android.text.TextUtils.isEmpty(p15)) {
            p15 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.m0();
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(p15);
        if ((kotlin.text.StringsKt.contains$default(p15, "wechat", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(p15, "微信", 0, 2, 0))) {
            v2_1.element = com.yunke.helper.util.g.G("com.tencent.mm");
        }
        if ((kotlin.text.StringsKt.contains$default(p15, "tiktok", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(p15, "抖音", 0, 2, 0))) {
            v3_1.element = com.yunke.helper.util.g.G("com.ss.android.ugc.aweme");
        }
        if ((kotlin.text.StringsKt.contains$default(p15, "tki", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(p15, "TikTok", 0, 2, 0))) {
            v7_1.element = com.yunke.helper.util.g.G("com.zhiliaoapp.musically");
        }
        if ((kotlin.text.StringsKt.contains$default(p15, "xhs", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(p15, "小红书", 0, 2, 0))) {
            v4_1.element = com.yunke.helper.util.g.G("com.xingin.xhs");
        }
        if ((kotlin.text.StringsKt.contains$default(p15, "ks", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(p15, "快手", 0, 2, 0))) {
            v5_1.element = com.yunke.helper.util.g.G("com.smile.gifmaker");
        }
        if ((kotlin.text.StringsKt.contains$default(p15, "qw", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(p15, "企业微信", 0, 2, 0))) {
            v6_1.element = com.yunke.helper.util.g.G("com.tencent.wework");
        }
        com.yunke.util.TaskAutoManager.a.w(1);
        com.yunke.util.j.a("", "aiMOreAppInfoActivity");
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getMain()), 0, 0, new com.yunke.helper.autoTask.AiMoreAppInfoActivity$a(this, v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, 0), 3, 0);
        return;
    }

    public final Object O(long p5, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.autoTask.AiMoreAppInfoActivity$c v0_2;
        if (!(p7 instanceof com.yunke.helper.autoTask.AiMoreAppInfoActivity$c)) {
            v0_2 = new com.yunke.helper.autoTask.AiMoreAppInfoActivity$c(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.autoTask.AiMoreAppInfoActivity$c) p7);
            Object v1_2 = ((com.yunke.helper.autoTask.AiMoreAppInfoActivity$c) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.autoTask.AiMoreAppInfoActivity$c) p7).c = (v1_2 - -2147483648);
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

    public final Object P(String p18, String p19, kotlin.coroutines.Continuation p20)
    {
        com.yunke.helper.autoTask.AiMoreAppInfoActivity$d v4_1;
        String v1_0 = p18;
        int v2_1 = p19;
        if (!(p20 instanceof com.yunke.helper.autoTask.AiMoreAppInfoActivity$d)) {
            v4_1 = new com.yunke.helper.autoTask.AiMoreAppInfoActivity$d(this, p20);
        } else {
            v4_1 = ((com.yunke.helper.autoTask.AiMoreAppInfoActivity$d) p20);
            Object v5_2 = ((com.yunke.helper.autoTask.AiMoreAppInfoActivity$d) p20).h;
            if ((v5_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.autoTask.AiMoreAppInfoActivity$d) p20).h = (v5_2 - -2147483648);
            }
        }
        String v1_10;
        String v7_3;
        String v7_1;
        int v2_0;
        String v1_3;
        String v13_0;
        String v1_2;
        int v6_7;
        int v6_0;
        int v2_2;
        com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil v3_11 = v4_1.f;
        Object v5_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v7_2 = 0;
        switch (v4_1.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v3_11);
                com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil v3_24 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                int v6_9 = new StringBuilder();
                v6_9.append("正在获取");
                v6_9.append(p19);
                v6_9.append("数量");
                v3_24.f(v6_9.toString());
                v4_1.a = this;
                v4_1.b = p18;
                v4_1.c = p19;
                v4_1.h = 1;
                v3_11 = com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.d(p18, p19, v4_1);
                if (v3_11 != v5_1) {
                    v6_7 = this;
                    com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil v3_0 = ((Number) v3_11).intValue();
                    int v14_1 = new StringBuilder();
                    v14_1.append("--installCount--");
                    v14_1.append(v3_0);
                    v14_1.append("---");
                    v14_1.append(v2_1);
                    com.yunke.util.j.c("AutoTaskQueueService", v14_1.toString());
                    if (v3_0 != null) {
                        v13_0 = v6_7;
                        v6_0 = v2_1;
                        v2_0 = v3_0;
                        if (v7_2 >= v2_0) {
                            return "";
                        } else {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_0, "小红书")) {
                                if (v7_2 == null) {
                                    com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil v3_8 = new StringBuilder();
                                    v3_8.append("启动了第");
                                    v3_8.append(v7_2);
                                    v3_8.append("个---");
                                    v3_8.append(v6_0);
                                    com.yunke.util.j.a("AutoTaskQueueService", v3_8.toString());
                                    v4_1.a = v13_0;
                                    v4_1.b = v1_0;
                                    v4_1.c = v6_0;
                                    v4_1.d = v2_0;
                                    v4_1.e = v7_2;
                                    v4_1.h = 6;
                                    if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c(v6_0, v7_2, v4_1) != v5_1) {
                                        v7_3 = v1_0;
                                        v1_3 = v7_2;
                                        v4_1.a = v13_0;
                                        v4_1.b = v7_3;
                                        v4_1.c = v6_0;
                                        v4_1.d = v2_0;
                                        v4_1.e = v1_3;
                                        v4_1.h = 7;
                                        if (v13_0.L(v6_0, v1_3, v4_1) != v5_1) {
                                            v7_2 = (v1_3 + 1);
                                            v1_0 = v7_3;
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.m(v1_0, v6_0, v7_2);
                                }
                            } else {
                                com.yunke.rpa.api.By.a.f();
                                v4_1.a = v13_0;
                                v4_1.b = v1_0;
                                v4_1.c = v6_0;
                                v4_1.d = v2_0;
                                v4_1.e = v7_2;
                                v4_1.h = 5;
                                if (v13_0.O(2000, v4_1) != v5_1) {
                                    v7_1 = v1_0;
                                    v1_2 = v7_2;
                                    com.yunke.helper.script.util.XhsScriptUtil.a.j(v13_0);
                                    v7_2 = v1_2;
                                    v1_0 = v7_1;
                                } else {
                                }
                            }
                        }
                    } else {
                        com.yunke.util.j.c("AutoTaskQueueService21", "--说明只有一个，没有双开--");
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v2_1, "小红书")) {
                            com.yunke.helper.script.util.XhsScriptUtil.a.j(v6_7);
                            v4_1.a = v6_7;
                            v4_1.b = v2_1;
                            v4_1.c = 0;
                            v4_1.h = 2;
                            if (v6_7.O(2000, v4_1) == v5_1) {
                            }
                        }
                        v1_10 = v2_1;
                        v2_2 = v6_7;
                        v4_1.a = v2_2;
                        v4_1.b = v1_10;
                        v4_1.c = 0;
                        v4_1.h = 3;
                        if (v2_2.O(2000, v4_1) != v5_1) {
                            com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil v3_19 = new StringBuilder();
                            v3_19.append("启动默认的---");
                            v3_19.append(v1_10);
                            com.yunke.util.j.a("AutoTaskQueueService", v3_19.toString());
                            v4_1.a = 0;
                            v4_1.b = 0;
                            v4_1.h = 4;
                            String v1_11 = v2_2.L(v1_10, 0, v4_1);
                            if (v1_11 != v5_1) {
                                return v1_11;
                            } else {
                            }
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                String v1_17 = ((String) v4_1.c);
                int v2_7 = ((String) v4_1.b);
                v6_7 = ((com.yunke.helper.autoTask.AiMoreAppInfoActivity) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_11);
                v2_1 = v1_17;
                v1_0 = v2_7;
                break;
            case 2:
                v1_10 = ((String) v4_1.b);
                v2_2 = ((com.yunke.helper.autoTask.AiMoreAppInfoActivity) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_11);
                break;
            case 3:
                v1_10 = ((String) v4_1.b);
                v2_2 = ((com.yunke.helper.autoTask.AiMoreAppInfoActivity) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_11);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v3_11);
                return v3_11;
            case 5:
                v1_2 = v4_1.e;
                v2_0 = v4_1.d;
                v6_0 = ((String) v4_1.c);
                v7_1 = ((String) v4_1.b);
                v13_0 = ((com.yunke.helper.autoTask.AiMoreAppInfoActivity) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_11);
                break;
            case 6:
                v1_3 = v4_1.e;
                v2_0 = v4_1.d;
                v6_0 = ((String) v4_1.c);
                v7_3 = ((String) v4_1.b);
                v13_0 = ((com.yunke.helper.autoTask.AiMoreAppInfoActivity) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_11);
                break;
            case 7:
                v1_3 = v4_1.e;
                v2_0 = v4_1.d;
                v6_0 = ((String) v4_1.c);
                v7_3 = ((String) v4_1.b);
                v13_0 = ((com.yunke.helper.autoTask.AiMoreAppInfoActivity) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_11);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v5_1;
    }

    public final Object R(boolean p12, boolean p13, boolean p14, boolean p15, boolean p16, boolean p17, kotlin.coroutines.Continuation p18)
    {
        kotlinx.coroutines.CancellableContinuationImpl v0_1 = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(p18), 1);
        v0_1.initCancellability();
        com.yunke.helper.script.CoroutineScriptExecutor.a.h(new com.yunke.helper.autoTask.AiMoreAppInfoActivity$e(this, p12, p13, p14, p15, p16, p17, 0), "获取账号信息", com.yunke.helper.autoTask.AiMoreAppInfoActivity$f.a, com.yunke.helper.autoTask.AiMoreAppInfoActivity$g.a, 0);
        Object v12_3 = v0_1.getResult();
        if (v12_3 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(p18);
        }
        return v12_3;
    }

    public final Object S(boolean p6, boolean p7, boolean p8, boolean p9, boolean p10, boolean p11, kotlin.coroutines.Continuation p12)
    {
        com.yunke.helper.autoTask.AiMoreAppInfoActivity$h v0_2;
        if (!(p12 instanceof com.yunke.helper.autoTask.AiMoreAppInfoActivity$h)) {
            v0_2 = new com.yunke.helper.autoTask.AiMoreAppInfoActivity$h(this, p12);
        } else {
            v0_2 = ((com.yunke.helper.autoTask.AiMoreAppInfoActivity$h) p12);
            Object v1_2 = ((com.yunke.helper.autoTask.AiMoreAppInfoActivity$h) p12).i;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.autoTask.AiMoreAppInfoActivity$h) p12).i = (v1_2 - -2147483648);
            }
        }
        String v7_8;
        String v8_1;
        String v6_4;
        String v7_4;
        String v9_1;
        String v6_21;
        String v10_10;
        String v7_5;
        String v9_2;
        Object v12_2;
        String v8_4;
        String v6_2;
        String v6_1;
        Object v12_1 = v0_2.g;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v12_1);
                if ((p6 == null) || (com.yunke.helper.script.Script.a.h())) {
                    v12_2 = "";
                    v6_2 = p10;
                    v10_10 = this;
                    if ((p7 == null) || (com.yunke.helper.script.Script.a.h())) {
                        v7_5 = p9;
                        v9_2 = v10_10;
                        if ((p11 == null) || (com.yunke.helper.script.Script.a.h())) {
                            if ((p8 == null) || (com.yunke.helper.script.Script.a.h())) {
                                v8_4 = v9_2;
                                if ((v7_5 == null) || (com.yunke.helper.script.Script.a.h())) {
                                    v7_8 = v8_4;
                                    if ((v6_2 == null) || (com.yunke.helper.script.Script.a.h())) {
                                    } else {
                                        com.yunke.repository.db.AppDB.Companion.get(v7_8).getAppInstanceDao().deleteAppInstanceFromNameModel("企业微信");
                                        v0_2.a = v7_8;
                                        v0_2.i = 6;
                                        v12_1 = v7_8.P("com.tencent.wework", "企业微信", v0_2);
                                        if (v12_1 != v1_1) {
                                            v6_4 = v7_8;
                                            v12_2 = ((String) v12_1);
                                            v7_8 = v6_4;
                                        } else {
                                            return v1_1;
                                        }
                                    }
                                } else {
                                    com.yunke.repository.db.AppDB.Companion.get(v8_4).getAppInstanceDao().deleteAppInstanceFromNameModel("快手");
                                    v0_2.a = v8_4;
                                    v0_2.b = v6_2;
                                    v0_2.i = 5;
                                    v12_1 = v8_4.P("com.smile.gifmaker", "快手", v0_2);
                                    if (v12_1 != v1_1) {
                                        v7_8 = v8_4;
                                        v12_2 = ((String) v12_1);
                                    } else {
                                        return v1_1;
                                    }
                                }
                            } else {
                                com.yunke.repository.db.AppDB.Companion.get(v9_2).getAppInstanceDao().deleteAppInstanceFromNameModel("小红书");
                                v0_2.a = v9_2;
                                v0_2.b = v7_5;
                                v0_2.c = v6_2;
                                v0_2.i = 4;
                                v12_1 = v9_2.P("com.xingin.xhs", "小红书", v0_2);
                                if (v12_1 != v1_1) {
                                    v8_4 = v9_2;
                                    v12_2 = ((String) v12_1);
                                } else {
                                    return v1_1;
                                }
                            }
                        } else {
                            com.yunke.repository.db.AppDB.Companion.get(v9_2).getAppInstanceDao().deleteAppInstanceFromNameModel("TikTok");
                            v0_2.a = v9_2;
                            v0_2.b = p8;
                            v0_2.c = v7_5;
                            v0_2.d = v6_2;
                            v0_2.i = 3;
                            v12_1 = v9_2.P("com.zhiliaoapp.musically", "TikTok", v0_2);
                            if (v12_1 != v1_1) {
                                v12_2 = ((String) v12_1);
                            } else {
                                return v1_1;
                            }
                        }
                    } else {
                        com.yunke.repository.db.AppDB.Companion.get(v10_10).getAppInstanceDao().deleteAppInstanceFromNameModel("抖音");
                        v0_2.a = v10_10;
                        v0_2.b = p8;
                        v0_2.c = p9;
                        v0_2.d = v6_2;
                        v0_2.e = p11;
                        v0_2.i = 2;
                        v12_1 = v10_10.P("com.ss.android.ugc.aweme", "抖音", v0_2);
                        if (v12_1 != v1_1) {
                            v9_1 = p8;
                            v8_1 = p9;
                            v7_4 = v6_2;
                            v6_1 = p11;
                            v12_2 = ((String) v12_1);
                            p11 = v6_1;
                            v6_2 = v7_4;
                            v7_5 = v8_1;
                            p8 = v9_1;
                        } else {
                            return v1_1;
                        }
                    }
                } else {
                    com.yunke.repository.db.AppDB.Companion.get(this).getAppInstanceDao().deleteAppInstanceFromNameModel("微信");
                    v0_2.a = this;
                    v0_2.b = p7;
                    v0_2.c = p8;
                    v0_2.d = p9;
                    v0_2.e = p10;
                    v0_2.f = p11;
                    v0_2.i = 1;
                    v12_1 = this.P("com.tencent.mm", "微信", v0_2);
                    if (v12_1 != v1_1) {
                        v6_21 = this;
                        v12_2 = ((String) v12_1);
                        v10_10 = v6_21;
                        v6_2 = p10;
                    } else {
                        return v1_1;
                    }
                }
            case 1:
                p11 = v0_2.f;
                p10 = v0_2.e;
                p9 = v0_2.d;
                p8 = v0_2.c;
                p7 = v0_2.b;
                v6_21 = ((com.yunke.helper.autoTask.AiMoreAppInfoActivity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 2:
                v6_1 = v0_2.e;
                v7_4 = v0_2.d;
                v8_1 = v0_2.c;
                v9_1 = v0_2.b;
                v10_10 = ((com.yunke.helper.autoTask.AiMoreAppInfoActivity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 3:
                v6_2 = v0_2.d;
                v7_5 = v0_2.c;
                p8 = v0_2.b;
                v9_2 = ((com.yunke.helper.autoTask.AiMoreAppInfoActivity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 4:
                v6_2 = v0_2.c;
                v7_5 = v0_2.b;
                v8_4 = ((com.yunke.helper.autoTask.AiMoreAppInfoActivity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 5:
                v6_2 = v0_2.b;
                v7_8 = ((com.yunke.helper.autoTask.AiMoreAppInfoActivity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 6:
                v6_4 = ((com.yunke.helper.autoTask.AiMoreAppInfoActivity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v7_8.M().d();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v12_2, "主动中断")) {
            v7_8.Q();
            return v12_2;
        } else {
            String v6_16 = new android.content.Intent();
            v6_16.putExtra("type", "cancel");
            v6_16.setClass(v7_8, com.yunke.helper.autoTask.AutoTaskQueueService);
            v7_8.startService(v6_16);
            v7_8.finish();
            return "错误中断";
        }
    }

    public final void initView()
    {
        com.yunke.helper.autoTask.AiTaskAutoUtil.a.A1(1);
        android.app.Application v0_4 = this.getIntent().getStringExtra("ids");
        String v1_7 = new StringBuilder();
        v1_7.append("json===");
        v1_7.append(v0_4);
        com.yunke.util.j.a("AiMoreAppInfoActivity-", v1_7.toString());
        if (v0_4 != null) {
            android.text.TextUtils.isEmpty(v0_4);
        }
        if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
            this.N(v0_4);
            return;
        } else {
            com.yunke.util.j.c("AiMoreAppInfoActivity-", "权限异常，直接提醒");
            com.yunke.common.util.a.b(com.yunke.helper.UiApp.mContext, "无障碍权限缺失");
            this.Q();
            return;
        }
    }

    protected void onCreate(android.os.Bundle p1)
    {
        super.onCreate(p1);
        this.initView();
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        com.yunke.util.TaskAutoManager.a.w(0);
        return;
    }

    protected void onResume()
    {
        super.onResume();
        return;
    }
}
