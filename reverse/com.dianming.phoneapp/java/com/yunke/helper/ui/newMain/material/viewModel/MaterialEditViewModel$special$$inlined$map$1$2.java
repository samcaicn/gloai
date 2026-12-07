package com.yunke.helper.ui.newMain.material.viewModel;
public final class MaterialEditViewModel$special$$inlined$map$1$2 implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic kotlinx.coroutines.flow.FlowCollector a;
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel b;

    public MaterialEditViewModel$special$$inlined$map$1$2(kotlinx.coroutines.flow.FlowCollector p1, com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final Object emit(Object p8, kotlin.coroutines.Continuation p9)
    {
        com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$special$$inlined$map$1$2$1 v0_2;
        if (!(p9 instanceof com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$special$$inlined$map$1$2$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$special$$inlined$map$1$2$1(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$special$$inlined$map$1$2$1) p9);
            Object v1_2 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$special$$inlined$map$1$2$1) p9).b;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$special$$inlined$map$1$2$1) p9).b = (v1_2 - -2147483648);
            }
        }
        String v9_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v2_0 = v0_2.b;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            String v9_2 = this.a;
            Object v2_2 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.a(this.b);
            int v4 = 0;
            if (v2_2 != null) {
                if ((!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) p8).w(), v2_2.getFirst())) || ((!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) p8).F(), v2_2.getSecond())) || (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) p8).u(), v2_2.getThird())))) {
                    v4 = 1;
                }
            } else {
                if ((((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) p8).F().length() > 0) || ((((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) p8).u().length() > 0) || (!((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) p8).w().isEmpty()))) {
                }
            }
            Object v8_6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4);
            v0_2.b = 1;
            if (v9_2.emit(v8_6, v0_2) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v9_1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
