package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialLibraryViewModel$deleteGroup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel c;
    final synthetic int d;

    MaterialLibraryViewModel$deleteGroup$1(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel p1, int p2, kotlin.coroutines.Continuation p3)
    {
        this.c = p1;
        this.d = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$deleteGroup$1(this.c, this.d, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$deleteGroup$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p28)
    {
        String v2_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v0_12 = this.b;
        try {
            if (v0_12 == null) {
                kotlin.ResultKt.throwOnFailure(p28);
                Throwable v5_2 = this.d;
                Object v0_0 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.d(this.c);
                this.b = 1;
                if (v0_0.b(v5_2, this) != v2_1) {
                    Object v0_9 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    Throwable v5_1 = this.c;
                    int v6 = this.d;
                    if (kotlin.Result.isSuccess-impl(v0_9)) {
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.k(v5_1, 0);
                        kotlinx.coroutines.flow.MutableStateFlow v7_2 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.f(v5_1);
                        while(true) {
                            int v11_4;
                            boolean v9_1 = v7_2.getValue();
                            com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState v10_2 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) v9_1);
                            int v11_2 = ((Integer) v10_2.B().get(com.yunke.helper.ui.newMain.material.model.MaterialViewType.h));
                            if ((v11_2 == 0) || (v11_2.intValue() != v6)) {
                                v11_4 = 0;
                            } else {
                                v11_4 = 1;
                            }
                            int v12_1 = v10_2.t();
                            int v13_1 = new java.util.ArrayList();
                            int v12_2 = v12_1.iterator();
                            while (v12_2.hasNext()) {
                                java.util.Map v14_0 = v12_2.next();
                                if (((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) v14_0).g() != v6) {
                                    v13_1.add(v14_0);
                                }
                            }
                            int v12_5;
                            int v12_3 = v10_2.w();
                            if ((v12_3 == 0) || (v12_3.intValue() != v6)) {
                                v12_5 = v10_2.w();
                            } else {
                                v12_5 = 0;
                            }
                            int v23 = v12_5;
                            int v11_5;
                            if (v11_4 == 0) {
                                v11_5 = v10_2.B();
                            } else {
                                v11_5 = kotlin.collections.MapsKt.minus(v10_2.B(), com.yunke.helper.ui.newMain.material.model.MaterialViewType.h);
                            }
                            if (v7_2.compareAndSet(v9_1, com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState.p(v10_2, 0, 0, 0, v11_5, 0, 0, 0, 0, 0, 0, v13_1, 0, v23, 0, 11255, 0))) {
                                com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.h(v5_1, new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$deleteGroup$1$2$2(v6));
                                com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.g(v5_1);
                            }
                        }
                    }
                    com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$deleteGroup$1$2$2 v4_2 = this.c;
                    if (kotlin.Result.exceptionOrNull-impl(v0_9) != null) {
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.k(v4_2, 0);
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$deleteGroup$1$2$2 v4_3 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.e(v4_2);
                        this.a = v0_9;
                        this.b = 2;
                        if (v4_3.send("删除分组失败", this) == v2_1) {
                            return v2_1;
                        }
                    }
                } else {
                    return v2_1;
                }
            } else {
                if (v0_12 == 1) {
                    kotlin.ResultKt.throwOnFailure(p28);
                } else {
                    if (v0_12 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p28);
                    }
                }
            }
        } catch (Object v0_11) {
            v0_9 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_11));
        } catch (Object v0_10) {
            throw v0_10;
        } catch (Object v0_7) {
            v0_9 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_7));
        }
        return kotlin.Unit.INSTANCE;
    }
}
