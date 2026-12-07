package com.yunke.helper.ui.newMain.material.viewModel;
public final class MaterialLibraryViewModel$searchPagedList$2$invoke$$inlined$map$1$2 implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic kotlinx.coroutines.flow.FlowCollector a;

    public MaterialLibraryViewModel$searchPagedList$2$invoke$$inlined$map$1$2(kotlinx.coroutines.flow.FlowCollector p1)
    {
        this.a = p1;
        return;
    }

    public final Object emit(Object p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$searchPagedList$2$invoke$$inlined$map$1$2$1 v0_2;
        if (!(p6 instanceof com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$searchPagedList$2$invoke$$inlined$map$1$2$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$searchPagedList$2$invoke$$inlined$map$1$2$1(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$searchPagedList$2$invoke$$inlined$map$1$2$1) p6);
            Object v1_2 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$searchPagedList$2$invoke$$inlined$map$1$2$1) p6).b;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$searchPagedList$2$invoke$$inlined$map$1$2$1) p6).b = (v1_2 - -2147483648);
            }
        }
        String v6_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.b;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            String v6_2 = this.a;
            kotlin.Unit v5_4 = kotlin.TuplesKt.to(((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) p5).E(), kotlin.coroutines.jvm.internal.Boxing.boxInt(((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) p5).y()));
            v0_2.b = 1;
            if (v6_2.emit(v5_4, v0_2) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v6_1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
