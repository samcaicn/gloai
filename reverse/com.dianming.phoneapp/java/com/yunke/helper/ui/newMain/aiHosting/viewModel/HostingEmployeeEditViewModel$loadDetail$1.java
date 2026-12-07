package com.yunke.helper.ui.newMain.aiHosting.viewModel;
final class HostingEmployeeEditViewModel$loadDetail$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel b;

    HostingEmployeeEditViewModel$loadDetail$1(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$loadDetail$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$loadDetail$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p27)
    {
        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v0_17 = this.a;
        try {
            if (v0_17 == null) {
                kotlin.ResultKt.throwOnFailure(p27);
                Object v0_12 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.e(this.b);
                do {
                    kotlinx.coroutines.flow.MutableStateFlow v8_1 = v0_12.getValue();
                } while(!v0_12.compareAndSet(v8_1, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState.p(((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) v8_1), 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16382, 0)));
                if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.c(this.b), "5")) {
                    Object v0_21 = this.b;
                    this.a = 3;
                    if (com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.g(v0_21, this) != v2_2) {
                        Object v0_3 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        if (kotlin.Result.isSuccess-impl(v0_3)) {
                        } else {
                            Object v0_8 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.d(this.b);
                            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent$ShowToast v5_1 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent$ShowToast("配置加载失败，请稍后重试");
                            this.a = 4;
                            if (v0_8.send(v5_1, this) != v2_2) {
                            } else {
                                return v2_2;
                            }
                        }
                        kotlin.ResultKt.throwOnFailure(p27);
                    } else {
                        return v2_2;
                    }
                } else {
                    com.yunke.helper.jq.JQAiUtils.a.b();
                    Object v0_24 = this.b;
                    this.a = 1;
                    if (com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.f(v0_24, this) != v2_2) {
                        Object v0_28 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        if (!kotlin.Result.isSuccess-impl(v0_28)) {
                            Object v0_35 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.d(this.b);
                            kotlin.Result$Companion v4_2 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent$ShowToast("配置加载失败，请稍后重试");
                            this.a = 2;
                            if (v0_35.send(v4_2, this) == v2_2) {
                                return v2_2;
                            }
                        }
                    } else {
                        return v2_2;
                    }
                }
            } else {
                if (v0_17 == 1) {
                    kotlin.ResultKt.throwOnFailure(p27);
                } else {
                    if (v0_17 != 2) {
                        if (v0_17 == 3) {
                            kotlin.ResultKt.throwOnFailure(p27);
                        } else {
                            if (v0_17 != 4) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                }
            }
        } catch (Object v0_30) {
            v0_28 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_30));
        } catch (Object v0_29) {
            throw v0_29;
        } catch (Object v0_26) {
            v0_28 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_26));
        } catch (Object v0_1) {
            v0_3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_1));
        } catch (Object v0_0) {
            throw v0_0;
        } catch (Object v0_37) {
            v0_3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_37));
        }
        kotlinx.coroutines.flow.MutableStateFlow v8_0 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.e(this.b);
        do {
            Object v0_14 = v8_0.getValue();
        } while(!v8_0.compareAndSet(v0_14, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState.p(((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) v0_14), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16382, 0)));
        return kotlin.Unit.INSTANCE;
    }
}
