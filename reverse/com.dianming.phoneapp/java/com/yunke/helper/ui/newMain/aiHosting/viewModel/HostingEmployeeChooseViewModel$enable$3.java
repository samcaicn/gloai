package com.yunke.helper.ui.newMain.aiHosting.viewModel;
final class HostingEmployeeChooseViewModel$enable$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel c;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel d;

    HostingEmployeeChooseViewModel$enable$3(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel p1, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel p2, kotlin.coroutines.Continuation p3)
    {
        this.c = p1;
        this.d = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$enable$3(this.c, this.d, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$enable$3) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p25)
    {
        Object v0_1;
        Object v0_8;
        String v2_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v0_7 = this.b;
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$ShowToast v7_4 = 1;
        try {
            if (v0_7 == null) {
                kotlin.ResultKt.throwOnFailure(p25);
                String v8_1 = this.d;
                String v8_7;
                Object v0_2 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.c(this.c);
                String v9_2 = v8_1.n();
                String v10_2 = v8_1.m();
                String v8_6 = kotlin.text.StringsKt.toIntOrNull(v8_1.o());
                if (v8_6 == null) {
                    v8_7 = 2;
                } else {
                    v8_7 = v8_6.intValue();
                }
                this.b = 1;
                v0_8 = v0_2.B(v9_2, v10_2, v8_7, this);
                if (v0_8 != v2_1) {
                    v0_1 = kotlin.Result.constructor-impl(((com.yunke.entity.YunkeStatusEntity) v0_8));
                    String v8_8 = this.c;
                    String v9_3 = this.d;
                    if (!kotlin.Result.isSuccess-impl(v0_1)) {
                        Object v5_3 = this.c;
                        if (kotlin.Result.exceptionOrNull-impl(v0_1) == null) {
                            return kotlin.Unit.INSTANCE;
                        } else {
                            kotlinx.coroutines.channels.Channel v6_1 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.f(v5_3);
                            do {
                                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$ShowToast v7_2 = v6_1.getValue();
                            } while(!v6_1.compareAndSet(v7_2, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState.j(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState) v7_2), 0, 0, 0, 0, 0, 0, 0, 0, 191, 0)));
                            Object v5_4 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.e(v5_3);
                            kotlinx.coroutines.channels.Channel v6_3 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$ShowToast("启用失败，请稍后重试");
                            this.a = v0_1;
                            this.b = 4;
                            if (v5_4.send(v6_3, this) != v2_1) {
                                return kotlin.Unit.INSTANCE;
                            }
                        }
                    } else {
                        String v10_5 = ((com.yunke.entity.YunkeStatusEntity) v0_1);
                        String v11_2 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.f(v8_8);
                        do {
                            boolean v12_1 = v11_2.getValue();
                        } while(!v11_2.compareAndSet(v12_1, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState.j(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState) v12_1), 0, 0, 0, 0, 0, 0, 0, 0, 191, 0)));
                        String v11_3 = v10_5.getCode();
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v11_3, "10000")) {
                            v7_4 = kotlin.jvm.internal.Intrinsics.areEqual(v11_3, "10001");
                        }
                        if (v7_4 == null) {
                            kotlinx.coroutines.channels.Channel v6_5 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.e(v8_8);
                            String v8_9 = v10_5.getMessage();
                            if (v8_9 == null) {
                                v8_9 = "启用失败，请稍后重试";
                            }
                            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$ShowToast v7_7 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$ShowToast(v8_9);
                            this.a = v0_1;
                            this.b = 3;
                            if (v6_5.send(v7_7, this) != v2_1) {
                            }
                        } else {
                            Object v5_1 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.e(v8_8);
                            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$ShowToast v7_1 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$FinishWithResult(v9_3.n(), v9_3.l(), v9_3.o(), v9_3.k());
                            this.a = v0_1;
                            this.b = 2;
                            if (v5_1.send(v7_1, this) != v2_1) {
                            }
                        }
                    }
                } else {
                }
            } else {
                if (v0_7 == 1) {
                    kotlin.ResultKt.throwOnFailure(p25);
                    v0_8 = p25;
                } else {
                    if ((v0_7 == 2) || (v0_7 == 3)) {
                        v0_1 = this.a;
                        kotlin.ResultKt.throwOnFailure(p25);
                    } else {
                        if (v0_7 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(p25);
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                }
            }
        } catch (Object v0_12) {
            v0_1 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_12));
        } catch (Object v0_11) {
            throw v0_11;
        } catch (Object v0_9) {
            v0_1 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_9));
        }
        return v2_1;
    }
}
