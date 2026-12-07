package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialLibraryViewModel$loadGroups$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel b;
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialViewType c;
    final synthetic int d;

    MaterialLibraryViewModel$loadGroups$2(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel p1, com.yunke.helper.ui.newMain.material.model.MaterialViewType p2, int p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$loadGroups$2(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$loadGroups$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p28)
    {
        String v2_3;
        kotlin.Unit v0_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_5 = this.a;
        try {
            if (v2_5 == null) {
                kotlin.ResultKt.throwOnFailure(p28);
                String v2_10 = new java.util.ArrayList();
                com.yunke.helper.ui.newMain.material.model.MaterialViewType v4_1 = this.b;
                com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState v5_0 = this.c;
                com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState v6_0 = this.d;
                int v7_1 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.d(v4_1);
                int v8_1 = v5_0.b();
                java.util.List v9_1 = new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$loadGroups$2$1$1(v2_10, v4_1, v6_0, v5_0);
                this.a = 1;
                v2_3 = v7_1.d(v8_1, v9_1, this);
                if (v2_3 != v0_3) {
                    kotlin.Unit v0_8 = kotlin.Result.constructor-impl(((java.util.List) v2_3));
                } else {
                    return v0_3;
                }
            } else {
                if (v2_5 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p28);
                    v2_3 = p28;
                }
            }
        } catch (kotlin.Unit v0_10) {
            v0_8 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_10));
        } catch (kotlin.Unit v0_9) {
            throw v0_9;
        } catch (kotlin.Unit v0_6) {
            v0_8 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_6));
        }
        String v2_7 = this.b;
        com.yunke.helper.ui.newMain.material.model.MaterialViewType v4_0 = this.c;
        if (kotlin.Result.isSuccess-impl(v0_8)) {
            java.util.List v9_3 = ((java.util.List) v0_8);
            if (com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.c(v2_7) == this.d) {
                com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.b(v2_7).put(v4_0, v9_3);
                String v2_8 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.f(v2_7);
                do {
                    com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState v5_7;
                    boolean v3_5 = v2_8.getValue();
                    com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState v6_2 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) v3_5);
                    com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState v5_6 = ((Integer) v6_2.B().get(v4_0));
                    if (v5_6 == null) {
                        v5_7 = v6_2.B();
                    } else {
                        if ((v9_3 == null) || (!v9_3.isEmpty())) {
                            int v7_3 = v9_3.iterator();
                            while (v7_3.hasNext()) {
                                if (((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) v7_3.next()).g() == v5_6.intValue()) {
                                }
                            }
                        }
                        v5_7 = kotlin.collections.MapsKt.minus(v6_2.B(), v4_0);
                    }
                    int v14_1 = v5_7;
                    com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState v5_1;
                    if (v6_2.F() != v4_0) {
                        v5_1 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState.p(v6_2, 0, 0, 0, v14_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16375, 0);
                    } else {
                        v5_1 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState.p(v6_2, 0, 0, v9_3, v14_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16371, 0);
                    }
                } while(!v2_8.compareAndSet(v3_5, v5_1));
            }
        }
        kotlin.Unit v0_0 = kotlin.Result.exceptionOrNull-impl(v0_8);
        if (v0_0 != null) {
            String v2_1 = new StringBuilder();
            v2_1.append("分组列表拉取失败，保留旧值：");
            v2_1.append(v0_0);
            com.yunke.util.j.a("MaterialLibraryVM", v2_1.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
