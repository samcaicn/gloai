package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialLibraryViewModel$loadGroups$2$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic java.util.List a;
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel b;
    final synthetic int c;
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialViewType d;

    MaterialLibraryViewModel$loadGroups$2$1$1(java.util.List p1, com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel p2, int p3, com.yunke.helper.ui.newMain.material.model.MaterialViewType p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "pageGroups");
        kotlin.collections.CollectionsKt.addAll(this.a, p22);
        if ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.c(this.b) == this.c) && (((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.f(this.b).getValue()).F() == this.d)) {
            kotlinx.coroutines.flow.MutableStateFlow v1_7 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.f(this.b);
            java.util.List v2_2 = this.a;
            do {
                boolean v3_0 = v1_7.getValue();
                com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState v4_1 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) v3_0);
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_1.s(), v2_2)) {
                    v4_1 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState.p(v4_1, 0, 0, kotlin.collections.CollectionsKt.toList(v2_2), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16379, 0);
                }
            } while(!v1_7.compareAndSet(v3_0, v4_1));
        }
        return;
    }
}
