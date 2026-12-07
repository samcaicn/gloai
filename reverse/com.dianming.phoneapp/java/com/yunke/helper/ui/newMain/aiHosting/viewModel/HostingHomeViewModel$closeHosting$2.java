package com.yunke.helper.ui.newMain.aiHosting.viewModel;
final class HostingHomeViewModel$closeHosting$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    Object b;
    int c;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel d;

    HostingHomeViewModel$closeHosting$2(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel$closeHosting$2(this.d, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel$closeHosting$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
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
                kotlin.Unit v14_1 = this.d;
                boolean v0_5 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.d(v14_1);
                this.a = v14_1;
                this.c = 1;
                boolean v0_6 = v0_5.D(this);
                if (v0_6 != v1_0) {
                    v0_8 = v14_1;
                    p14 = v0_6;
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.entity.YunkeStatusEntity) p14).getCode(), "10000")) {
                        int v6_3 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.e(v0_8);
                        kotlin.Unit v14_7 = ((com.yunke.entity.YunkeStatusEntity) p14).getMsg();
                        if (v14_7 == null) {
                            v14_7 = "操作失败，请重试";
                        }
                        int v7_3 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeEvent$Toast(v14_7);
                        this.a = v0_8;
                        this.c = 2;
                        if (v6_3.send(v7_3, this) != v1_0) {
                            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.a(v0_8, 0);
                            kotlin.Unit v14_11 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                            v0_2 = this.d;
                            int v5_2 = kotlin.Result.exceptionOrNull-impl(v14_11);
                            if (v5_2 != 0) {
                                int v5_3 = v5_2.getMessage();
                                int v6_6 = new StringBuilder();
                                v6_6.append("stopWork 失败：");
                                v6_6.append(v5_3);
                                com.yunke.util.j.c("HostingHome", v6_6.toString());
                                int v5_5 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.e(v0_2);
                                int v6_9 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeEvent$Toast("操作失败，请重试");
                                this.a = v14_11;
                                this.b = v0_2;
                                this.c = 3;
                                if (v5_5.send(v6_9, this) != v1_0) {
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
            v14_11 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_13));
        } catch (boolean v0_12) {
            throw v0_12;
        } catch (boolean v0_11) {
            v14_11 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_11));
        }
        kotlin.Unit v14_4 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.f(this.d);
        do {
            boolean v0_3 = v14_4.getValue();
        } while(!v14_4.compareAndSet(v0_3, com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState.j(((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) v0_3), 0, 0, 0, 0, 0, 0, 0, 0, 127, 0)));
        return kotlin.Unit.INSTANCE;
    }
}
