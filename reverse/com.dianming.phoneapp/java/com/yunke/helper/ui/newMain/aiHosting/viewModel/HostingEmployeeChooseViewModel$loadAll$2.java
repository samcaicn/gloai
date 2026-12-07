package com.yunke.helper.ui.newMain.aiHosting.viewModel;
final class HostingEmployeeChooseViewModel$loadAll$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    Object b;
    int c;
    private synthetic Object d;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel e;

    HostingEmployeeChooseViewModel$loadAll$2(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$loadAll$2 v0_1 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$loadAll$2(this.e, p4);
        v0_1.d = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$loadAll$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p24)
    {
        kotlinx.coroutines.flow.MutableStateFlow v8_1;
        boolean v4_1;
        kotlinx.coroutines.Deferred v5_2;
        kotlinx.coroutines.flow.MutableStateFlow v8_3;
        kotlin.Unit v0_20;
        kotlin.Unit v0_2;
        int v6_4;
        kotlin.Unit v0_26;
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.Unit v0_23 = this.c;
        try {
            if (v0_23 == null) {
                kotlin.ResultKt.throwOnFailure(p24);
                v8_1 = ((kotlinx.coroutines.CoroutineScope) this.d);
                com.yunke.helper.jq.JQAiUtils.a.b();
                kotlin.Unit v0_12 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.c(this.e);
                this.d = v8_1;
                this.c = 1;
                v0_20 = v0_12.v(this);
                if (v0_20 != v2_2) {
                    v0_26 = kotlin.Result.constructor-impl(((com.yunke.repository.model.GetChooseEnterpriseBodyModel) v0_20));
                    if (kotlin.Result.isFailure-impl(v0_26)) {
                        v0_26 = 0;
                    }
                    kotlin.Unit v0_31 = ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) v0_26);
                    if (v0_31 != null) {
                        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.o(this.e, v0_31.isModify());
                        if (kotlin.text.StringsKt.isBlank(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.a(this.e))) {
                            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.m(this.e, v0_31.getRobotId());
                            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.n(this.e, v0_31.getRobotType());
                        }
                    }
                    int v10_6;
                    int v9_14 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.g(this.e);
                    if ((v9_14 == 0) && ((v0_31 == null) || (v0_31.getType() != 2))) {
                        v10_6 = com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab.c;
                    } else {
                        v10_6 = com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab.d;
                    }
                    int v15_1 = v10_6;
                    int v10_8 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.f(this.e);
                    do {
                        java.util.List v12_2 = v10_8.getValue();
                    } while(!v10_8.compareAndSet(v12_2, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState.j(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState) v12_2), 0, 0, (v9_14 ^ 1), v15_1, 0, 0, 0, 0, 243, 0)));
                    int v6_3 = kotlinx.coroutines.BuildersKt.async$default(v8_1, 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$loadAll$2$szygDeferred$1(this.e, 0), 3, 0);
                    int v14_0 = kotlinx.coroutines.BuildersKt.async$default(v8_1, 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$loadAll$2$otherDeferred$1(this.e, 0), 3, 0);
                    kotlinx.coroutines.flow.MutableStateFlow v8_2 = kotlinx.coroutines.BuildersKt.async$default(v8_1, 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel$loadAll$2$alDeferred$1(this.e, 0), 3, 0);
                    this.d = v0_31;
                    this.a = v14_0;
                    this.b = v8_2;
                    this.c = 2;
                    if (v6_3.await(this) != v2_2) {
                        v8_3 = v0_31;
                        v0_2 = v8_2;
                        v5_2 = v14_0;
                        this.d = v8_3;
                        this.a = v0_2;
                        this.b = 0;
                        this.c = 3;
                        if (v5_2.await(this) != v2_2) {
                            v4_1 = v8_3;
                            this.d = v4_1;
                            this.a = 0;
                            this.c = 4;
                            if (v0_2.await(this) != v2_2) {
                                v6_4 = v4_1;
                            } else {
                                return v2_2;
                            }
                        }
                    }
                } else {
                    return v2_2;
                }
            } else {
                if (v0_23 == 1) {
                    v8_1 = ((kotlinx.coroutines.CoroutineScope) this.d);
                    kotlin.ResultKt.throwOnFailure(p24);
                    v0_20 = p24;
                } else {
                    if (v0_23 == 2) {
                        v0_2 = ((kotlinx.coroutines.Deferred) this.b);
                        v5_2 = ((kotlinx.coroutines.Deferred) this.a);
                        v8_3 = ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) this.d);
                        kotlin.ResultKt.throwOnFailure(p24);
                    } else {
                        if (v0_23 == 3) {
                            v0_2 = ((kotlinx.coroutines.Deferred) this.a);
                            v4_1 = ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) this.d);
                            kotlin.ResultKt.throwOnFailure(p24);
                        } else {
                            if (v0_23 != 4) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.Unit v0_10 = ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) this.d);
                                kotlin.ResultKt.throwOnFailure(p24);
                                v6_4 = v0_10;
                            }
                        }
                    }
                }
            }
        } catch (kotlin.Unit v0_28) {
            v0_26 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_28));
        } catch (kotlin.Unit v0_27) {
            throw v0_27;
        } catch (kotlin.Unit v0_24) {
            v0_26 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_24));
        }
        kotlin.Unit v0_11 = this.e;
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel v2_1 = kotlin.collections.CollectionsKt.createListBuilder();
        v2_1.add(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab.c);
        boolean v4_3 = com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab.d;
        boolean v3_3 = ((java.util.List) com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.d(v0_11).get(v4_3));
        if (!v3_3) {
            v3_3 = kotlin.collections.CollectionsKt.emptyList();
        }
        if (!v3_3.isEmpty()) {
            v2_1.add(v4_3);
        }
        boolean v3_5 = com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab.e;
        kotlin.Unit v0_15 = ((java.util.List) com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.d(v0_11).get(v3_5));
        if (v0_15 == null) {
            v0_15 = kotlin.collections.CollectionsKt.emptyList();
        }
        if (!v0_15.isEmpty()) {
            v2_1.add(v3_5);
        }
        kotlinx.coroutines.flow.MutableStateFlow v8_5 = kotlin.collections.CollectionsKt.build(v2_1);
        int v9_5 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.l(this.e, v6_4, v8_5);
        kotlin.Unit v0_19 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.f(this.e);
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel v2_3 = this.e;
        while(true) {
            boolean v3_6 = v0_19.getValue();
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState v7_1 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState) v3_6);
            boolean v4_6 = ((java.util.List) com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.d(v2_3).get(v9_5));
            if (!v4_6) {
                v4_6 = kotlin.collections.CollectionsKt.emptyList();
            }
            if ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.b(v2_3)) || ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel.h(v2_3)) || ((v6_4 != 0) && (!v6_4.isModify())))) {
                int v15_0 = 0;
            } else {
                v15_0 = 1;
            }
            if (v0_19.compareAndSet(v3_6, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState.j(v7_1, v8_5, v9_5, 0, 0, v4_6, 0, 0, v15_0, 76, 0))) {
                break;
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
