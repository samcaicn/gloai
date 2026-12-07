package com.yunke.helper.ui.newMain.aiHosting.viewModel;
final class HostingHomeViewModel$loadRobotConfig$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel c;
    final synthetic String d;
    final synthetic int e;

    HostingHomeViewModel$loadRobotConfig$1(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel p1, String p2, int p3, kotlin.coroutines.Continuation p4)
    {
        this.c = p1;
        this.d = p2;
        this.e = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel$loadRobotConfig$1(this.c, this.d, this.e, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel$loadRobotConfig$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p21)
    {
        int v5_0;
        Object v2_6;
        kotlin.Unit v0_14 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v2_7 = this.b;
        try {
            if (v2_7 == null) {
                kotlin.ResultKt.throwOnFailure(p21);
                v2_6 = this.c;
                int v5_2 = this.d;
                Boolean v6_0 = this.e;
                boolean v7_0 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.d(v2_6);
                this.a = v2_6;
                this.b = 1;
                v5_0 = v7_0.u(v5_2, v6_0, this);
                if (v5_0 != v0_14) {
                    int v5_1 = ((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) v5_0);
                    Boolean v6_1 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.i(v2_6);
                    v6_1.o(v5_1);
                    com.yunke.common.utils.b0.s("key_custody_time", com.yunke.util.GsonUtils.a.d(v6_1));
                    boolean v7_2 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "mContext");
                    com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.n(v7_2, 0);
                    Boolean v6_4 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.f(v2_6);
                    do {
                        int v10_3;
                        boolean v7_3 = v6_4.getValue();
                        com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState v9_1 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) v7_3);
                        int v10_0 = v5_1.getWorkStart();
                        int v11_0 = v5_1.getWorkEnd();
                        String v12_1 = new StringBuilder();
                        v12_1.append(v10_0);
                        v12_1.append("-");
                        v12_1.append(v11_0);
                        String v12_2 = v12_1.toString();
                        if (v5_1.getIdleTime() <= 0) {
                            v10_3 = 5;
                        } else {
                            v10_3 = v5_1.getIdleTime();
                        }
                    } while(!v6_4.compareAndSet(v7_3, com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState.j(v9_1, 0, 0, v12_2, v10_3, 0, 0, 0, 0, 243, 0)));
                    if (!com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.c(v2_6)) {
                        kotlin.Unit v0_4 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    } else {
                        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeEvent$KickFirstRound v4_2 = kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.f(v2_6).getValue()).o(), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1));
                        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.j(v2_6, 0);
                        if (v4_2 == null) {
                        } else {
                            Object v2_8 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.e(v2_6);
                            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeEvent$KickFirstRound v4_4 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeEvent$KickFirstRound(v5_1);
                            this.a = 0;
                            this.b = 2;
                            if (v2_8.send(v4_4, this) != v0_14) {
                            } else {
                                return v0_14;
                            }
                        }
                    }
                } else {
                    return v0_14;
                }
            } else {
                if (v2_7 == 1) {
                    v2_6 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel) this.a);
                    kotlin.ResultKt.throwOnFailure(p21);
                    v5_0 = p21;
                } else {
                    if (v2_7 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p21);
                    }
                }
            }
        } catch (kotlin.Unit v0_6) {
            v0_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_6));
        } catch (kotlin.Unit v0_5) {
            throw v0_5;
        } catch (kotlin.Unit v0_2) {
            v0_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_2));
        }
        kotlin.Unit v0_9 = kotlin.Result.exceptionOrNull-impl(v0_4);
        if (v0_9 != null) {
            kotlin.Unit v0_10 = v0_9.getMessage();
            Object v2_3 = new StringBuilder();
            v2_3.append("getConfig 失败：");
            v2_3.append(v0_10);
            com.yunke.util.j.c("HostingHome", v2_3.toString());
        }
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.h(this.c);
        return kotlin.Unit.INSTANCE;
    }
}
