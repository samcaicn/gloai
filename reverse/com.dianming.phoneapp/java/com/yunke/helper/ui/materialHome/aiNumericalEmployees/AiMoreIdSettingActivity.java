package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiMoreIdSettingActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ActivityAiMoreIdSettingBinding a;
    private com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiMultipleAccountsAdapter b;
    private final kotlin.Lazy c;
    private boolean d;

    static AiMoreIdSettingActivity()
    {
        return;
    }

    public AiMoreIdSettingActivity()
    {
        this.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiMoreIdSettingViewModel), new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity.Q(p0, p1, p2, p3);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity.R(p0, p1);
        return;
    }

    public static final synthetic Object L(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity p0, String p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return p0.O(p1, p2, p3);
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiMultipleAccountsAdapter M(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity p0)
    {
        return p0.b;
    }

    private final Object O(String p5, int p6, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$getAppInfo$1 v0_2;
        if (!(p7 instanceof com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$getAppInfo$1)) {
            v0_2 = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$getAppInfo$1(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$getAppInfo$1) p7);
            Object v1_2 = ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$getAppInfo$1) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$getAppInfo$1) p7).c = (v1_2 - -2147483648);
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

    private final com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiMoreIdSettingViewModel P()
    {
        return ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiMoreIdSettingViewModel) this.c.getValue());
    }

    private static final void Q(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity p2, com.chad.library.adapter.base.BaseQuickAdapter p3, android.view.View p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "<anonymous parameter 1>");
        String v3_1 = p2.b;
        int v4_1 = 0;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_1 = 0;
        }
        if (v3_1.getItemViewType(p5) != 1) {
            String v3_3 = p2.b;
            if (v3_3 != null) {
                v4_1 = v3_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            String v3_5 = ((com.yunke.repository.db.table.AppInstanceModel) v4_1.getItem(p5));
            if (v3_5.getErrorType() > 0) {
                String v3_7;
                if (v3_5.getErrorType() != 3) {
                    if (v3_5.getErrorType() != 4) {
                        v3_7 = "此账号获取异常，请更新账号数据后重试";
                    } else {
                        v3_7 = "请先安装app";
                    }
                } else {
                    v3_7 = "请更新账号数据";
                }
                com.yunke.common.util.a.b(p2, v3_7);
                return;
            } else {
                v3_5.setSelect((v3_5.getSelect() ^ 1));
                com.yunke.repository.db.AppDB.Companion.get(p2).getAppInstanceDao().updateSelectById(v3_5.getId(), v3_5.getSelect());
                p2.T(v3_5.getCategoryName());
                return;
            }
        } else {
            return;
        }
    }

    private static final void R(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.finish();
        return;
    }

    private final void U(int p3, android.widget.RadioButton p4)
    {
        android.graphics.drawable.Drawable v3_1 = this.getResources().getDrawable(p3);
        v3_1.setBounds(0, 0, 38, 38);
        p4.setCompoundDrawables(v3_1, 0, 0, 0);
        return;
    }

    private final void initRv()
    {
        this.b = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiMultipleAccountsAdapter();
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.g v0_6 = new androidx.recyclerview.widget.GridLayoutManager(this, 3);
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$initRv$1 v1_0 = this.a;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiMultipleAccountsAdapter v3 = 0;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        v1_0.rv.setLayoutManager(v0_6);
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$initRv$1 v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$initRv$1 v1_3 = v1_2.rv;
        int v2_0 = this.b;
        if (v2_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v2_0 = 0;
        }
        v1_3.setAdapter(v2_0);
        v0_6.setSpanSizeLookup(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$initRv$1(this));
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.g v0_2 = this.b;
        if (v0_2 != null) {
            v3 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v3.setOnItemClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.g(this));
        return;
    }

    public final void N()
    {
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getMain()), 0, 0, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$getAllAppInfo$1(this, com.yunke.helper.util.g.G("com.tencent.mm"), com.yunke.helper.util.g.G("com.ss.android.ugc.aweme"), com.yunke.helper.util.g.G("com.xingin.xhs"), com.yunke.helper.util.g.G("com.smile.gifmaker"), com.yunke.helper.util.g.G("com.tencent.wework"), com.yunke.helper.util.g.G("com.zhiliaoapp.musically"), 0), 3, 0);
        return;
    }

    public final Object S(long p5, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$openSleep$1 v0_2;
        if (!(p7 instanceof com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$openSleep$1)) {
            v0_2 = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$openSleep$1(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$openSleep$1) p7);
            Object v1_2 = ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$openSleep$1) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$openSleep$1) p7).c = (v1_2 - -2147483648);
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

    public final void T(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "name");
        com.yunke.repository.db.table.AppInstanceModel v0_4 = this.b;
        java.util.Iterator v1 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_4 = 0;
        }
        com.yunke.repository.db.table.AppInstanceModel v0_5 = v0_4.getData();
        int v3_1 = new java.util.ArrayList();
        com.yunke.repository.db.table.AppInstanceModel v0_1 = v0_5.iterator();
        while (v0_1.hasNext()) {
            boolean v4_6 = v0_1.next();
            int v5_1 = ((com.yunke.repository.db.table.AppInstanceModel) v4_6);
            if ((kotlin.jvm.internal.Intrinsics.areEqual(v5_1.getCategoryName(), p8)) && (v5_1.getIndex() == -1)) {
                v3_1.add(v4_6);
            }
        }
        com.yunke.repository.db.table.AppInstanceModel v0_3 = ((com.yunke.repository.db.table.AppInstanceModel) kotlin.collections.CollectionsKt.first(v3_1));
        java.util.Iterator v8_1 = com.yunke.repository.db.AppDB.Companion.get(this).getAppInstanceDao().getAccountsByCategory(p8);
        int v3_5 = 0;
        if ((v8_1 != null) && (!v8_1.isEmpty())) {
            java.util.Iterator v8_2 = v8_1.iterator();
            while (v8_2.hasNext()) {
                if (((com.yunke.repository.db.table.AppInstanceModel) v8_2.next()).getSelect()) {
                    v3_5++;
                    if (v3_5 < 0) {
                        kotlin.collections.CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        v0_3.setErrorType(v3_5);
        java.util.Iterator v8_3 = this.b;
        if (v8_3 != null) {
            v1 = v8_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v1.notifyDataSetChanged();
        return;
    }

    public final Object V(String p18, String p19, kotlin.coroutines.Continuation p20)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$startAppGetInfo$1 v4_1;
        String v1_0 = p18;
        int v2_1 = p19;
        if (!(p20 instanceof com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$startAppGetInfo$1)) {
            v4_1 = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$startAppGetInfo$1(this, p20);
        } else {
            v4_1 = ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$startAppGetInfo$1) p20);
            Object v5_2 = ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$startAppGetInfo$1) p20).h;
            if ((v5_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$startAppGetInfo$1) p20).h = (v5_2 - -2147483648);
            }
        }
        int v7_1;
        String v10_0;
        int v2_0;
        int v2_2;
        String v1_9;
        int v6_1;
        String v1_2;
        int v6_0;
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
                        v10_0 = v6_0;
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
                                v4_1.a = v10_0;
                                v4_1.b = v7_1;
                                v4_1.c = v6_1;
                                v4_1.d = v2_0;
                                v4_1.e = v1_2;
                                v4_1.h = 6;
                                if (v10_0.S(2000, v4_1) != v5_1) {
                                    v4_1.a = v10_0;
                                    v4_1.b = v7_1;
                                    v4_1.c = v6_1;
                                    v4_1.d = v2_0;
                                    v4_1.e = v1_2;
                                    v4_1.h = 7;
                                    if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c(v6_1, v1_2, v4_1) != v5_1) {
                                        v4_1.a = v10_0;
                                        v4_1.b = v7_1;
                                        v4_1.c = v6_1;
                                        v4_1.d = v2_0;
                                        v4_1.e = v1_2;
                                        v4_1.h = 8;
                                        if (v10_0.O(v6_1, v1_2, v4_1) != v5_1) {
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
                                v4_1.a = v10_0;
                                v4_1.b = v1_0;
                                v4_1.c = v6_1;
                                v4_1.d = v2_0;
                                v4_1.e = v7_2;
                                v4_1.h = 5;
                                if (v10_0.S(2000, v4_1) != v5_1) {
                                    v7_1 = v1_0;
                                    v1_2 = v7_2;
                                    com.yunke.helper.script.util.XhsScriptUtil.a.j(v10_0);
                                } else {
                                }
                            }
                        }
                    } else {
                        com.yunke.util.j.c("AutoTaskQueueService", "--说明只有一个，没有双开--");
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v2_1, "小红书")) {
                            com.yunke.helper.script.util.XhsScriptUtil.a.j(v6_0);
                            v4_1.a = v6_0;
                            v4_1.b = v2_1;
                            v4_1.c = 0;
                            v4_1.h = 2;
                            if (v6_0.S(2000, v4_1) == v5_1) {
                            }
                        }
                        v1_9 = v2_1;
                        v2_2 = v6_0;
                        v4_1.a = v2_2;
                        v4_1.b = v1_9;
                        v4_1.c = 0;
                        v4_1.h = 3;
                        if (v2_2.S(2000, v4_1) != v5_1) {
                            com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil v3_21 = new StringBuilder();
                            v3_21.append("启动默认的---");
                            v3_21.append(v1_9);
                            com.yunke.util.j.a("AutoTaskQueueService", v3_21.toString());
                            v4_1.a = 0;
                            v4_1.b = 0;
                            v4_1.h = 4;
                            String v1_10 = v2_2.O(v1_9, 0, v4_1);
                            if (v1_10 != v5_1) {
                                return v1_10;
                            } else {
                            }
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                String v1_16 = ((String) v4_1.c);
                int v2_7 = ((String) v4_1.b);
                v6_0 = ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                v2_1 = v1_16;
                v1_0 = v2_7;
                break;
            case 2:
                v1_9 = ((String) v4_1.b);
                v2_2 = ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 3:
                v1_9 = ((String) v4_1.b);
                v2_2 = ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity) v4_1.a);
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
                v10_0 = ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 6:
                v1_2 = v4_1.e;
                v2_0 = v4_1.d;
                v6_1 = ((String) v4_1.c);
                v7_1 = ((String) v4_1.b);
                v10_0 = ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 7:
                v1_2 = v4_1.e;
                v2_0 = v4_1.d;
                v6_1 = ((String) v4_1.c);
                v7_1 = ((String) v4_1.b);
                v10_0 = ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 8:
                v1_2 = v4_1.e;
                v2_0 = v4_1.d;
                v6_1 = ((String) v4_1.c);
                v7_1 = ((String) v4_1.b);
                v10_0 = ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v5_1;
    }

    public final Object W(boolean p12, boolean p13, boolean p14, boolean p15, boolean p16, boolean p17, kotlin.coroutines.Continuation p18)
    {
        kotlinx.coroutines.CancellableContinuationImpl v0_1 = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(p18), 1);
        v0_1.initCancellability();
        com.yunke.helper.script.CoroutineScriptExecutor.a.m(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$updateAppBase$2$1(this, p12, p13, p14, p15, p16, p17, 0), "获取账号信息", com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$updateAppBase$2$2.a, com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$updateAppBase$2$3.a, 0);
        Object v12_3 = v0_1.getResult();
        if (v12_3 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(p18);
        }
        return v12_3;
    }

    public final Object X(boolean p6, boolean p7, boolean p8, boolean p9, boolean p10, boolean p11, kotlin.coroutines.Continuation p12)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$updateAppInfo$1 v0_2;
        if (!(p12 instanceof com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$updateAppInfo$1)) {
            v0_2 = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$updateAppInfo$1(this, p12);
        } else {
            v0_2 = ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$updateAppInfo$1) p12);
            Object v1_2 = ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$updateAppInfo$1) p12).i;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$updateAppInfo$1) p12).i = (v1_2 - -2147483648);
            }
        }
        Class v9_2;
        String v10_10;
        Class v6_2;
        Object v12_2;
        Class v9_1;
        Class v6_1;
        Class v7_4;
        Class v8_1;
        Class v6_5;
        Class v7_8;
        Class v7_5;
        Class v6_25;
        Class v8_4;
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
                                        v12_1 = v7_8.V("com.tencent.wework", "企业微信", v0_2);
                                        if (v12_1 != v1_1) {
                                            v6_5 = v7_8;
                                            v12_2 = ((String) v12_1);
                                            v7_8 = v6_5;
                                        } else {
                                            return v1_1;
                                        }
                                    }
                                } else {
                                    com.yunke.repository.db.AppDB.Companion.get(v8_4).getAppInstanceDao().deleteAppInstanceFromNameModel("快手");
                                    v0_2.a = v8_4;
                                    v0_2.b = v6_2;
                                    v0_2.i = 5;
                                    v12_1 = v8_4.V("com.smile.gifmaker", "快手", v0_2);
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
                                v12_1 = v9_2.V("com.xingin.xhs", "小红书", v0_2);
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
                            v12_1 = v9_2.V("com.zhiliaoapp.musically", "TikTok", v0_2);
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
                        v12_1 = v10_10.V("com.ss.android.ugc.aweme", "抖音", v0_2);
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
                    v12_1 = this.V("com.tencent.mm", "微信", v0_2);
                    if (v12_1 != v1_1) {
                        v6_25 = this;
                        v12_2 = ((String) v12_1);
                        v10_10 = v6_25;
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
                v6_25 = ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 2:
                v6_1 = v0_2.e;
                v7_4 = v0_2.d;
                v8_1 = v0_2.c;
                v9_1 = v0_2.b;
                v10_10 = ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 3:
                v6_2 = v0_2.d;
                v7_5 = v0_2.c;
                p8 = v0_2.b;
                v9_2 = ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 4:
                v6_2 = v0_2.c;
                v7_5 = v0_2.b;
                v8_4 = ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 5:
                v6_2 = v0_2.b;
                v7_8 = ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 6:
                v6_5 = ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v12_2, "主动中断")) {
            if (!com.yunke.helper.script.Script.a.h()) {
                v7_8.P().d();
                com.yunke.common.utils.b0.p("KEY_GET_MORE_APP_INFO", 1);
                Class v6_19 = new android.content.Intent();
                v6_19.addFlags(268468224);
                v6_19.putExtra("isFromGetDetails", 1);
                v6_19.setClass(v7_8, com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity);
                v7_8.startActivity(v6_19);
            }
            return v12_2;
        } else {
            v7_8.finish();
            com.yunke.util.j.c("AutoTaskQueueService", "-错误中断11111");
            return "错误中断";
        }
    }

    public final void initLiveData()
    {
        this.P().c().observe(this, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$initLiveData$1(this)));
        return;
    }

    protected void initView()
    {
        boolean v0_0 = this.a;
        String v1_0 = 0;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        boolean v0_13 = v0_0.radio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_13, "binding.radio");
        this.U(2131232853, v0_13);
        boolean v0_1 = this.a;
        if (!v0_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.slRadio.setOnClickListener(this);
        boolean v0_3 = this.a;
        if (!v0_3) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.slUpdate.setOnClickListener(this);
        boolean v0_5 = this.a;
        if (!v0_5) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.view.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.h(this));
        boolean v0_7 = this.a;
        if (!v0_7) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.clBtn.setOnClickListener(this);
        boolean v0_9 = this.a;
        if (v0_9) {
            v1_0 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.clBtn.setSelected(1);
        this.d = this.getIntent().getBooleanExtra("isBackGetModel", 0);
        this.initRv();
        this.initLiveData();
        return;
    }

    public void onClick(android.view.View p6)
    {
        kotlin.Pair[] v6_1;
        String v0_0 = 0;
        if (p6 == null) {
            v6_1 = 0;
        } else {
            v6_1 = Integer.valueOf(p6.getId());
        }
        com.yunke.helper.ui.databinding.ActivityAiMoreIdSettingBinding v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiMoreIdSettingBinding v1_2 = v1_0.slRadio.getId();
        if ((v6_1 == null) || (v6_1.intValue() != v1_2)) {
            com.yunke.helper.ui.databinding.ActivityAiMoreIdSettingBinding v1_4 = this.a;
            if (v1_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_4 = 0;
            }
            com.yunke.helper.ui.databinding.ActivityAiMoreIdSettingBinding v1_6 = v1_4.slUpdate.getId();
            if ((v6_1 == null) || (v6_1.intValue() != v1_6)) {
                com.yunke.helper.ui.databinding.ActivityAiMoreIdSettingBinding v1_7 = this.a;
                if (v1_7 != null) {
                    v0_0 = v1_7;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                String v0_5 = v0_0.clBtn.getId();
                if ((v6_1 != null) && (v6_1.intValue() == v0_5)) {
                    com.yunke.common.utils.b0.p("KEY_GET_MORE_APP_INFO", 1);
                    com.demon.corektx.ActivityResultApiKt.finishResult(this, new kotlin.Pair[] {kotlin.TuplesKt.to("refresh", Boolean.TRUE)}));
                }
            } else {
                if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(this)) {
                    this.N();
                    return;
                }
            }
            return;
        } else {
            kotlin.Pair[] v6_2 = this.a;
            if (v6_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_2 = 0;
            }
            kotlin.Pair[] v6_3 = v6_2.radio;
            com.yunke.helper.ui.databinding.ActivityAiMoreIdSettingBinding v1_3 = this.a;
            if (v1_3 != null) {
                v0_0 = v1_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v6_3.setChecked((v0_0.radio.isChecked() ^ 1));
            return;
        }
    }

    protected void onResume()
    {
        super.onResume();
        this.P().b();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_5 = this.getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "window.decorView");
        v0_5.setSystemUiVisibility(1280);
        this.getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAiMoreIdSettingBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…AiMoreIdSettingActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
