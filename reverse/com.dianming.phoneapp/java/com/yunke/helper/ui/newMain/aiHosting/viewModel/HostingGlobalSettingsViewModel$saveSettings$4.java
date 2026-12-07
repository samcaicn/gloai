package com.yunke.helper.ui.newMain.aiHosting.viewModel;
final class HostingGlobalSettingsViewModel$saveSettings$4 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    Object b;
    int c;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel d;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState e;

    HostingGlobalSettingsViewModel$saveSettings$4(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel p1, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState p2, kotlin.coroutines.Continuation p3)
    {
        this.d = p1;
        this.e = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel$saveSettings$4(this.d, this.e, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel$saveSettings$4) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p31)
    {
        Object v1_3;
        kotlinx.coroutines.channels.Channel v0_2;
        kotlinx.coroutines.channels.Channel v0_6;
        kotlinx.coroutines.channels.Channel v0_12;
        Object v6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlinx.coroutines.channels.Channel v0_11 = this.c;
        Object v7_0 = 0;
        try {
            if (v0_11 == null) {
                kotlin.ResultKt.throwOnFailure(p31);
                Object v1_1 = this.e;
                Object v3_12;
                kotlinx.coroutines.channels.Channel v0_1 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel.b(this.d);
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsEvent$ShowToast v2_9 = v1_1;
                Object v1_5 = v2_9.B();
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_9.A(), "次日00:00")) {
                    v3_12 = v2_9.A();
                } else {
                    v3_12 = "00:00";
                }
                int v4_10 = v2_9.s().c();
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsEvent$ShowToast v2_14 = kotlin.collections.CollectionsKt.joinToString$default(v2_9.z(), ",", 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel$saveSettings$4$1$1.a, 30, 0);
                this.c = 1;
                v0_12 = v0_1.z(v1_5, v3_12, v4_10, v2_14, this);
                if (v0_12 != v6) {
                    v0_6 = kotlin.Result.constructor-impl(((com.yunke.entity.YunkeStatusEntity) v0_12));
                    Object v1_8 = this.d;
                    if (!kotlin.Result.isSuccess-impl(v0_6)) {
                        Object v1_4 = this.d;
                        if (kotlin.Result.exceptionOrNull-impl(v0_6) == null) {
                            return kotlin.Unit.INSTANCE;
                        } else {
                            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsEvent$ShowToast v2_11 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel.d(v1_4);
                            do {
                                Object v3_7 = v2_11.getValue();
                            } while(!v2_11.compareAndSet(v3_7, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState.o(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) v3_7), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 7935, 0)));
                            Object v1_6 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel.c(v1_4);
                            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsEvent$ShowToast v2_13 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsEvent$ShowToast("保存失败，请稍后重试");
                            this.a = v0_6;
                            this.c = 5;
                            if (v1_6.send(v2_13, this) != v6) {
                                return kotlin.Unit.INSTANCE;
                            }
                        }
                    } else {
                        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsEvent$ShowToast v2_18 = ((com.yunke.entity.YunkeStatusEntity) v0_6);
                        Object v3_14 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel.d(v1_8);
                        do {
                            int v4_12 = v3_14.getValue();
                        } while(!v3_14.compareAndSet(v4_12, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState.o(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) v4_12), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 7935, 0)));
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_18.getCode(), "10000")) {
                            Object v1_0 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel.c(v1_8);
                            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsEvent$ShowToast v2_3 = kotlin.collections.CollectionsKt.listOf(new String[] {v2_18.getMessage(), v2_18.getMsg()})).iterator();
                            while (v2_3.hasNext()) {
                                int v4_5;
                                Object v3_4 = v2_3.next();
                                int v4_3 = ((String) v3_4);
                                if ((v4_3 != 0) && (!kotlin.text.StringsKt.isBlank(v4_3))) {
                                    v4_5 = 0;
                                } else {
                                    v4_5 = 1;
                                }
                                if (v4_5 == 0) {
                                    v7_0 = v3_4;
                                    break;
                                }
                            }
                            Object v7_1 = ((String) v7_0);
                            if (v7_1 == null) {
                                v7_1 = "保存失败";
                            }
                            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsEvent$ShowToast v2_5 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsEvent$ShowToast(v7_1);
                            this.a = v0_6;
                            this.c = 4;
                            if (v1_0.send(v2_5, this) != v6) {
                            }
                        } else {
                            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsEvent$ShowToast v2_6 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel.c(v1_8);
                            Object v3_6 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsEvent$ShowToast("保存成功");
                            this.a = v0_6;
                            this.b = v1_8;
                            this.c = 2;
                            if (v2_6.send(v3_6, this) != v6) {
                                v1_3 = v0_6;
                                v0_2 = v1_8;
                                kotlinx.coroutines.channels.Channel v0_4 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel.c(v0_2);
                                this.a = v1_3;
                                this.b = 0;
                                this.c = 3;
                                if (v0_4.send(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsEvent$Finish.a, this) != v6) {
                                    v0_6 = v1_3;
                                }
                            }
                        }
                    }
                } else {
                }
            } else {
                if (v0_11 == 1) {
                    kotlin.ResultKt.throwOnFailure(p31);
                    v0_12 = p31;
                } else {
                    if (v0_11 == 2) {
                        v0_2 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel) this.b);
                        v1_3 = this.a;
                        kotlin.ResultKt.throwOnFailure(p31);
                    } else {
                        if ((v0_11 == 3) || (v0_11 == 4)) {
                            v0_6 = this.a;
                            kotlin.ResultKt.throwOnFailure(p31);
                        } else {
                            if (v0_11 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(p31);
                                return kotlin.Unit.INSTANCE;
                            }
                        }
                    }
                }
            }
        } catch (kotlinx.coroutines.channels.Channel v0_16) {
            v0_6 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_16));
        } catch (kotlinx.coroutines.channels.Channel v0_15) {
            throw v0_15;
        } catch (kotlinx.coroutines.channels.Channel v0_13) {
            v0_6 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_13));
        }
        return v6;
    }
}
