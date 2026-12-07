package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialLibraryViewModel$onGroupDragEnd$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    Object b;
    int c;
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel d;
    final synthetic Integer e;
    final synthetic int f;
    final synthetic int g;

    MaterialLibraryViewModel$onGroupDragEnd$1(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel p1, Integer p2, int p3, int p4, kotlin.coroutines.Continuation p5)
    {
        this.d = p1;
        this.e = p2;
        this.f = p3;
        this.g = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        return new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$onGroupDragEnd$1(this.d, this.e, this.f, this.g, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$onGroupDragEnd$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p9)
    {
        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel v0_3;
        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel v1_1 = this.c;
        try {
            if (v1_1 == null) {
                kotlin.ResultKt.throwOnFailure(p9);
                com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel v1_4 = this.e;
                int v4_1 = this.f;
                Object v5_0 = this.g;
                Object v9_4 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.d(this.d);
                com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel v1_0 = v1_4.intValue();
                this.c = 1;
                if (v9_4.l(v1_0, v4_1, v5_0, this) != v0_0) {
                    Object v9_8 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel v1_2 = this.d;
                    if (kotlin.Result.isSuccess-impl(v9_8)) {
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.k(v1_2, 0);
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$onGroupDragEnd$1$2$1 v3_7 = kotlin.collections.CollectionsKt.withIndex(((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.f(v1_2).getValue()).t());
                        java.util.LinkedHashMap v6_2 = new java.util.LinkedHashMap(kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.MapsKt.mapCapacity(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v3_7, 10)), 16));
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$onGroupDragEnd$1$2$1 v3_8 = v3_7.iterator();
                        while (v3_8.hasNext()) {
                            Object v5_11 = ((kotlin.collections.IndexedValue) v3_8.next());
                            Object v5_3 = kotlin.TuplesKt.to(kotlin.coroutines.jvm.internal.Boxing.boxInt(((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) v5_11.component2()).g()), kotlin.coroutines.jvm.internal.Boxing.boxInt(v5_11.component1()));
                            v6_2.put(v5_3.getFirst(), v5_3.getSecond());
                        }
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.h(v1_2, new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$onGroupDragEnd$1$2$1(v6_2));
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.g(v1_2);
                    }
                    com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel v1_3 = this.d;
                    if (kotlin.Result.exceptionOrNull-impl(v9_8) != null) {
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.k(v1_3, 0);
                        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$onGroupDragEnd$1$2$1 v3_12 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.e(v1_3);
                        this.a = v9_8;
                        this.b = v1_3;
                        this.c = 2;
                        if (v3_12.send("调整顺序失败", this) != v0_0) {
                            v0_3 = v1_3;
                            v0_3.B();
                        } else {
                            return v0_0;
                        }
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 == 1) {
                    kotlin.ResultKt.throwOnFailure(p9);
                } else {
                    if (v1_1 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v0_3 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel) this.b);
                        kotlin.ResultKt.throwOnFailure(p9);
                    }
                }
            }
        } catch (Object v9_10) {
            v9_8 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v9_10));
        } catch (Object v9_9) {
            throw v9_9;
        } catch (Object v9_6) {
            v9_8 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v9_6));
        }
        return kotlin.Unit.INSTANCE;
    }
}
