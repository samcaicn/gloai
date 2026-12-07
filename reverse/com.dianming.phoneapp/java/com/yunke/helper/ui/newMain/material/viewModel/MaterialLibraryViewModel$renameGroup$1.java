package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialLibraryViewModel$renameGroup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel c;
    final synthetic int d;
    final synthetic String e;

    MaterialLibraryViewModel$renameGroup$1(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel p1, int p2, String p3, kotlin.coroutines.Continuation p4)
    {
        this.c = p1;
        this.d = p2;
        this.e = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$renameGroup$1(this.c, this.d, this.e, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$renameGroup$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p33)
    {
        String v2_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v0_12 = this.b;
        try {
            if (v0_12 == null) {
                kotlin.ResultKt.throwOnFailure(p33);
                int v5_4 = this.d;
                com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel v6_0 = this.e;
                Object v0_0 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.d(this.c);
                this.b = 1;
                if (v0_0.i(v5_4, v6_0, this) != v2_1) {
                    Object v0_9 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    kotlinx.coroutines.flow.MutableStateFlow v4_0 = this.c;
                    int v5_3 = this.d;
                    int v8_1 = this.e;
                    if (kotlin.Result.isSuccess-impl(v0_9)) {
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.k(v4_0, 0);
                        int v13_1 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.f(v4_0);
                        while(true) {
                            int v14_1 = v13_1.getValue();
                            int v15_2 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) v14_1);
                            com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel v6_7 = v15_2.t();
                            int v7_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v6_7, 10));
                            int v16_1 = v6_7.iterator();
                            if (!v16_1.hasNext()) {
                                if (v13_1.compareAndSet(v14_1, com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState.p(v15_2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v7_3, 0, 0, 0, 11263, 0))) {
                                    com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.h(v4_0, new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$renameGroup$1$2$2(v5_3, v8_1));
                                    com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.g(v4_0);
                                }
                            } else {
                                kotlinx.coroutines.channels.Channel v3_1;
                                com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel v6_4 = ((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) v16_1.next());
                                if (v6_4.g() != v5_3) {
                                    v3_1 = v7_3;
                                } else {
                                    v3_1 = v7_3;
                                    v6_4 = com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel.e(v6_4, 0, v8_1, 0, 5, 0);
                                }
                                v3_1.add(v6_4);
                                v7_3 = v3_1;
                                while (v16_1.hasNext()) {
                                }
                            }
                        }
                    }
                    kotlinx.coroutines.channels.Channel v3_8 = this.c;
                    if (kotlin.Result.exceptionOrNull-impl(v0_9) != null) {
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.k(v3_8, 0);
                        kotlinx.coroutines.flow.MutableStateFlow v4_3 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.f(v3_8);
                        do {
                            int v5_0 = v4_3.getValue();
                            com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel v6_2 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) v5_0);
                            if (v6_2.w() != null) {
                                v6_2 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState.p(v6_2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 12287, 0);
                            }
                        } while(!v4_3.compareAndSet(v5_0, v6_2));
                        kotlinx.coroutines.channels.Channel v3_0 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.e(v3_8);
                        this.a = v0_9;
                        this.b = 2;
                        if (v3_0.send("重命名失败", this) == v2_1) {
                            return v2_1;
                        }
                    }
                } else {
                    return v2_1;
                }
            } else {
                if (v0_12 == 1) {
                    kotlin.ResultKt.throwOnFailure(p33);
                } else {
                    if (v0_12 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p33);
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
