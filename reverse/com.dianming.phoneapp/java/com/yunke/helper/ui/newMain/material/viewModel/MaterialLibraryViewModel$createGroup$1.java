package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialLibraryViewModel$createGroup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel c;
    final synthetic String d;

    MaterialLibraryViewModel$createGroup$1(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.c = p1;
        this.d = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$createGroup$1(this.c, this.d, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$createGroup$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p35)
    {
        Object v0_6;
        String v2_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v0_12 = this.b;
        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel v4_2 = 1;
        try {
            if (v0_12 == null) {
                kotlin.ResultKt.throwOnFailure(p35);
                Throwable v5_2 = this.d;
                Object v0_0 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.d(this.c);
                this.b = 1;
                v0_6 = v0_0.a(v5_2, this);
                if (v0_6 != v2_1) {
                    Object v0_9 = kotlin.Result.constructor-impl(kotlin.coroutines.jvm.internal.Boxing.boxInt(((Number) v0_6).intValue()));
                    Throwable v5_1 = this.c;
                    String v8 = this.d;
                    if (kotlin.Result.isSuccess-impl(v0_9)) {
                        int v7 = ((Number) v0_9).intValue();
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.k(v5_1, 0);
                        boolean v13 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.f(v5_1).getValue()).C();
                        kotlinx.coroutines.flow.MutableStateFlow v14 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.f(v5_1);
                        while(true) {
                            boolean v26;
                            Object v15 = v14.getValue();
                            com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState v16_1 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) v15);
                            com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel v33 = v4_2;
                            java.util.List vtmp20 = kotlin.collections.CollectionsKt.plus(v16_1.t(), new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel(v7, v8, 0, 4, 0));
                            if (!v13) {
                                v26 = v16_1.C();
                            } else {
                                v26 = 0;
                            }
                            boolean v25;
                            if (!v13) {
                                v25 = v16_1.D();
                            } else {
                                v25 = v33;
                            }
                            if (v14.compareAndSet(v15, com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState.p(v16_1, 0, 0, 0, 0, 0, 0, 0, 0, v25, v26, vtmp20, 0, 0, (v16_1.v() + 1), 6399, 0))) {
                                break;
                            }
                            v4_2 = v33;
                        }
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.h(v5_1, new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$createGroup$1$2$2(v7, v8));
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.g(v5_1);
                    }
                    com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel v4_5 = this.c;
                    if (kotlin.Result.exceptionOrNull-impl(v0_9) != null) {
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.k(v4_5, 0);
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel v4_6 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.e(v4_5);
                        this.a = v0_9;
                        this.b = 2;
                        if (v4_6.send("新建分组失败", this) == v2_1) {
                            return v2_1;
                        }
                    }
                } else {
                    return v2_1;
                }
            } else {
                if (v0_12 == 1) {
                    kotlin.ResultKt.throwOnFailure(p35);
                    v0_6 = p35;
                } else {
                    if (v0_12 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p35);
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
