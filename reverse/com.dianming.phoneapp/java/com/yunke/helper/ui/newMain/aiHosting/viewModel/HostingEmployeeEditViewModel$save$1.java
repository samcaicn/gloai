package com.yunke.helper.ui.newMain.aiHosting.viewModel;
final class HostingEmployeeEditViewModel$save$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    Object b;
    int c;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel d;
    final synthetic boolean e;

    HostingEmployeeEditViewModel$save$1(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel p1, boolean p2, kotlin.coroutines.Continuation p3)
    {
        this.d = p1;
        this.e = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$save$1(this.d, this.e, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$save$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p28)
    {
        try {
            Object v5_1;
            kotlinx.coroutines.channels.Channel v0_10;
            Object v5_6;
            int v6_13;
            kotlinx.coroutines.channels.Channel v0_4;
            kotlinx.coroutines.channels.Channel v0_5;
            kotlinx.coroutines.channels.Channel v0_2;
            kotlinx.coroutines.flow.MutableStateFlow v2_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            kotlin.Result$Companion v3_0 = "保存失败，请稍后重试";
            switch (this.c) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(p28);
                    kotlinx.coroutines.channels.Channel v0_17 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.e(this.d);
                    do {
                        Object v5_13 = v0_17.getValue();
                    } while(!v0_17.compareAndSet(v5_13, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState.p(((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) v5_13), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 12287, 0)));
                    kotlinx.coroutines.channels.Channel v0_31 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.e(this.d).getValue()).t();
                    Object v5_16 = new java.util.ArrayList();
                    kotlinx.coroutines.channels.Channel v0_32 = v0_31.iterator();
                    while (v0_32.hasNext()) {
                        int v6_20 = v0_32.next();
                        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent$ShowToast v7_17 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel) v6_20);
                        if ((v7_17.p().length() > 0) && (v7_17.n().length() == 0)) {
                            v5_16.add(v6_20);
                        }
                    }
                    v0_10 = v5_16.iterator();
                    if (!v0_10.hasNext()) {
                        Object v5_18 = this.d;
                        if (!this.e) {
                            this.a = 0;
                            this.b = 0;
                            this.c = 4;
                            v0_5 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.j(v5_18, this);
                            if (v0_5 != v2_0) {
                                v0_2 = kotlin.Result.constructor-impl(((com.yunke.entity.YunkeStatusEntity) v0_5));
                                Object v5_0 = this.d;
                                if (!kotlin.Result.isSuccess-impl(v0_2)) {
                                    Object v5_4 = this.d;
                                    int v6_8 = kotlin.Result.exceptionOrNull-impl(v0_2);
                                    if (v6_8 == 0) {
                                        return kotlin.Unit.INSTANCE;
                                    } else {
                                        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent$ShowToast v7_8 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.e(v5_4);
                                        do {
                                            int v8_5 = v7_8.getValue();
                                        } while(!v7_8.compareAndSet(v8_5, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState.p(((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) v8_5), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 12287, 0)));
                                        Object v5_7 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.d(v5_4);
                                        int v6_9 = v6_8.getMessage();
                                        if (v6_9 != 0) {
                                            v3_0 = v6_9;
                                        }
                                        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent$ShowToast v7_10 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent$ShowToast(v3_0);
                                        this.a = v0_2;
                                        this.b = 0;
                                        this.c = 8;
                                        if (v5_7.send(v7_10, this) != v2_0) {
                                            return kotlin.Unit.INSTANCE;
                                        } else {
                                        }
                                    }
                                } else {
                                    int v6_2 = ((com.yunke.entity.YunkeStatusEntity) v0_2);
                                    com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent$ShowToast v7_0 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.e(v5_0);
                                    do {
                                        int v8_0 = v7_0.getValue();
                                    } while(!v7_0.compareAndSet(v8_0, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState.p(((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) v8_0), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 12287, 0)));
                                    if ((v6_2 != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v6_2.getCode(), "10000"))) {
                                        Object v5_2 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.d(v5_0);
                                        int v6_3 = v6_2.getMessage();
                                        if (v6_3 == 0) {
                                            v6_3 = "保存失败，请稍后重试";
                                        }
                                        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent$ShowToast v7_4 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent$ShowToast(v6_3);
                                        this.a = v0_2;
                                        this.b = 0;
                                        this.c = 7;
                                        if (v5_2.send(v7_4, this) != v2_0) {
                                        } else {
                                        }
                                    } else {
                                        int v6_5 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.d(v5_0);
                                        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent$ShowToast v7_6 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent$ShowToast("保存成功");
                                        this.a = v0_2;
                                        this.b = v5_0;
                                        this.c = 5;
                                        if (v6_5.send(v7_6, this) != v2_0) {
                                            v5_1 = v0_2;
                                            v0_4 = v5_0;
                                            kotlinx.coroutines.channels.Channel v0_6 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.d(v0_4);
                                            this.a = v5_1;
                                            this.b = 0;
                                            this.c = 6;
                                            if (v0_6.send(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent$SaveSuccess.a, this) != v2_0) {
                                                v0_2 = v5_1;
                                            } else {
                                            }
                                        } else {
                                        }
                                    }
                                }
                            } else {
                            }
                        } else {
                            this.a = 0;
                            this.b = 0;
                            this.c = 3;
                            v0_5 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.i(v5_18, this);
                            if (v0_5 != v2_0) {
                            } else {
                            }
                        }
                    } else {
                        v5_6 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel) v0_10.next());
                        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.h(this.d, v5_6.o(), com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$save$1$2.a);
                        int v6_12 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.b(this.d);
                        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent$ShowToast v7_13 = new java.io.File(v5_6.p());
                        int v8_9 = v5_6.o();
                        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v9_7 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.c(this.d);
                        this.a = v0_10;
                        this.b = v5_6;
                        this.c = 1;
                        v6_13 = v6_12.G(v7_13, v8_9, v9_7, this);
                        if (v6_13 != v2_0) {
                            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.h(this.d, v5_6.o(), new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$save$1$3(((String) v6_13)));
                        } else {
                        }
                    }
                case 1:
                    v5_6 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel) this.b);
                    v0_10 = ((java.util.Iterator) this.a);
                    kotlin.ResultKt.throwOnFailure(p28);
                    v6_13 = p28;
                    break;
                case 2:
                    kotlin.ResultKt.throwOnFailure(p28);
                    kotlinx.coroutines.flow.MutableStateFlow v2_1 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.e(this.d);
                    do {
                        kotlinx.coroutines.channels.Channel v0_22 = v2_1.getValue();
                    } while(!v2_1.compareAndSet(v0_22, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState.p(((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) v0_22), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 12287, 0)));
                    return kotlin.Unit.INSTANCE;
                case 3:
                    kotlin.ResultKt.throwOnFailure(p28);
                    v0_5 = p28;
                    break;
                case 4:
                    kotlin.ResultKt.throwOnFailure(p28);
                    v0_5 = p28;
                    break;
                case 5:
                    v0_4 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel) this.b);
                    v5_1 = this.a;
                    kotlin.ResultKt.throwOnFailure(p28);
                    break;
                case 6:
                case 7:
                    v0_2 = this.a;
                    kotlin.ResultKt.throwOnFailure(p28);
                    break;
                case 8:
                    kotlin.ResultKt.throwOnFailure(p28);
                    return kotlin.Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (kotlinx.coroutines.channels.Channel v0_15) {
            if ((v0_15 instanceof java.util.concurrent.CancellationException)) {
                throw v0_15;
            } else {
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.h(this.d, v5_6.o(), new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$save$1$4(v0_15));
                kotlin.Result$Companion v3_4 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.d(this.d);
                kotlinx.coroutines.channels.Channel v0_16 = v0_15.getMessage();
                if (v0_16 == null) {
                    v0_16 = "文件上传失败，请重试";
                }
                Object v5_11 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent$ShowToast(v0_16);
                this.a = 0;
                this.b = 0;
                this.c = 2;
                if (v3_4.send(v5_11, this) != v2_0) {
                } else {
                }
            }
        }
        return v2_0;
    }
}
