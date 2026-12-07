package com.yunke.helper.ui.newMain.aiHosting.viewModel;
final class HostingEmployeeChooseViewModel$refreshTab$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel c;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab d;

    HostingEmployeeChooseViewModel$refreshTab$1(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel p1, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab p2, kotlin.coroutines.Continuation p3)
    {
        this.c = p1;
        this.d = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$refreshTab$1(this.c, this.d, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$refreshTab$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p20)
    {
        String v2_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v0_6 = this.b;
        try {
            if (v0_6 == null) {
                kotlin.ResultKt.throwOnFailure(p20);
                Object v0_1 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.f(this.c);
                do {
                    boolean v7_3 = v0_1.getValue();
                } while(!v0_1.compareAndSet(v7_3, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState.j(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState) v7_3), 0, 0, 0, 0, 0, 1, 0, 0, 223, 0)));
                boolean v7_6 = this.c;
                Object v0_9 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$refreshTab$1$WhenMappings.a[this.d.ordinal()];
                if (v0_9 == 1) {
                    this.b = 1;
                    if (com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.k(v7_6, this) != v2_1) {
                        Object v0_15 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        kotlinx.coroutines.channels.Channel v4_3 = this.c;
                        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$ShowToast v5_5 = this.d;
                        if (kotlin.Result.isSuccess-impl(v0_15)) {
                            String v6_6 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.f(v4_3);
                            do {
                                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState v8_0;
                                boolean v7_7 = v6_6.getValue();
                                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState v8_7 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState) v7_7);
                                if (v8_7.p() != v5_5) {
                                    v8_0 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState.j(v8_7, 0, 0, 0, 0, 0, 0, 0, 0, 223, 0);
                                } else {
                                    int v9_2 = ((java.util.List) com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.d(v4_3).get(v5_5));
                                    if (v9_2 == 0) {
                                        v9_2 = kotlin.collections.CollectionsKt.emptyList();
                                    }
                                    v8_0 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState.j(v8_7, 0, 0, 0, 0, v9_2, 0, 0, 0, 207, 0);
                                }
                            } while(!v6_6.compareAndSet(v7_7, v8_0));
                        }
                        kotlinx.coroutines.channels.Channel v4_0 = this.c;
                        if (kotlin.Result.exceptionOrNull-impl(v0_15) == null) {
                            return kotlin.Unit.INSTANCE;
                        } else {
                            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$ShowToast v5_1 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.f(v4_0);
                            do {
                                String v6_0 = v5_1.getValue();
                            } while(!v5_1.compareAndSet(v6_0, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState.j(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState) v6_0), 0, 0, 0, 0, 0, 0, 0, 0, 223, 0)));
                            kotlinx.coroutines.channels.Channel v4_1 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.e(v4_0);
                            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$ShowToast v5_3 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$ShowToast("列表加载失败，请稍后重试");
                            this.a = v0_15;
                            this.b = 4;
                            if (v4_1.send(v5_3, this) != v2_1) {
                                return kotlin.Unit.INSTANCE;
                            }
                        }
                    } else {
                    }
                } else {
                    if (v0_9 == 2) {
                        this.b = 2;
                        if (com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.j(v7_6, this) != v2_1) {
                        } else {
                        }
                    } else {
                        if (v0_9 == 3) {
                            this.b = 3;
                            if (com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.i(v7_6, this) != v2_1) {
                            } else {
                            }
                        } else {
                        }
                    }
                }
            } else {
                if ((v0_6 == 1) || ((v0_6 == 2) || (v0_6 == 3))) {
                    kotlin.ResultKt.throwOnFailure(p20);
                } else {
                    if (v0_6 != 4) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p20);
                        return kotlin.Unit.INSTANCE;
                    }
                }
            }
        } catch (Object v0_17) {
            v0_15 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_17));
        } catch (Object v0_16) {
            throw v0_16;
        } catch (Object v0_13) {
            v0_15 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_13));
        }
        return v2_1;
    }
}
