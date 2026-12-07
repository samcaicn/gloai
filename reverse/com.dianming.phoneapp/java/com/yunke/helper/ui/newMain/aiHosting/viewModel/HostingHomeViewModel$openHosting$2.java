package com.yunke.helper.ui.newMain.aiHosting.viewModel;
final class HostingHomeViewModel$openHosting$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    Object b;
    int c;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel d;

    HostingHomeViewModel$openHosting$2(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel$openHosting$2(this.d, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel$openHosting$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p14)
    {
        boolean v0_2;
        boolean v0_8;
        com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState v1_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v0_7 = this.c;
        try {
            if (!v0_7) {
                kotlin.ResultKt.throwOnFailure(p14);
                kotlin.Unit v14_3 = this.d;
                boolean v0_5 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.d(v14_3);
                this.a = v14_3;
                this.c = 1;
                boolean v0_6 = v0_5.C(this);
                if (v0_6 != v1_0) {
                    v0_8 = v14_3;
                    p14 = v0_6;
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.entity.YunkeStatusEntity) p14).getCode(), "10000")) {
                        int v7_3 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.e(v0_8);
                        kotlin.Unit v14_8 = ((com.yunke.entity.YunkeStatusEntity) p14).getMsg();
                        if (v14_8 == null) {
                            v14_8 = "开启失败，请重试";
                        }
                        int v8_3 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeEvent$Toast(v14_8);
                        this.a = v0_8;
                        this.c = 2;
                        if (v7_3.send(v8_3, this) != v1_0) {
                            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.j(v0_8, 0);
                            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.a(v0_8, 0);
                            kotlin.Unit v14_12 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                            v0_2 = this.d;
                            int v6_2 = kotlin.Result.exceptionOrNull-impl(v14_12);
                            if (v6_2 != 0) {
                                int v6_3 = v6_2.getMessage();
                                int v7_6 = new StringBuilder();
                                v7_6.append("startWork 失败：");
                                v7_6.append(v6_3);
                                com.yunke.util.j.c("HostingHome", v7_6.toString());
                                int v6_5 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.e(v0_2);
                                int v7_9 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeEvent$Toast("开启失败，请重试");
                                this.a = v14_12;
                                this.b = v0_2;
                                this.c = 3;
                                if (v6_5.send(v7_9, this) != v1_0) {
                                    com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.j(v0_2, 0);
                                    com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.a(v0_2, 0);
                                } else {
                                    return v1_0;
                                }
                            }
                        } else {
                            return v1_0;
                        }
                    } else {
                        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.g(v0_8);
                    }
                } else {
                    return v1_0;
                }
            } else {
                if (v0_7 == 1) {
                    v0_8 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel) this.a);
                    kotlin.ResultKt.throwOnFailure(p14);
                } else {
                    if (v0_7 == 2) {
                        v0_8 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel) this.a);
                        kotlin.ResultKt.throwOnFailure(p14);
                    } else {
                        if (v0_7 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel) this.b);
                            kotlin.ResultKt.throwOnFailure(p14);
                        }
                    }
                }
            }
        } catch (boolean v0_13) {
            v14_12 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_13));
        } catch (boolean v0_12) {
            throw v0_12;
        } catch (boolean v0_11) {
            v14_12 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_11));
        }
        kotlin.Unit v14_5 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.f(this.d);
        do {
            boolean v0_3 = v14_5.getValue();
        } while(!v14_5.compareAndSet(v0_3, com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState.j(((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) v0_3), 0, 0, 0, 0, 0, 0, 0, 0, 127, 0)));
        return kotlin.Unit.INSTANCE;
    }
}
