package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialEditViewModel$loadGroups$2$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic java.util.List a;
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel b;
    final synthetic int c;

    MaterialEditViewModel$loadGroups$2$1$1(java.util.List p1, com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p23)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "pageGroups");
        kotlin.collections.CollectionsKt.addAll(this.a, p23);
        if (com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.c(this.b) == this.c) {
            kotlinx.coroutines.flow.MutableStateFlow v1_2 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.g(this.b);
            java.util.List v2_0 = this.a;
            do {
                boolean v3_0 = v1_2.getValue();
                com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState v4_1 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v3_0);
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_1.s(), v2_0)) {
                    v4_1 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(v4_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, kotlin.collections.CollectionsKt.toList(v2_0), 0, 8191, 0);
                }
            } while(!v1_2.compareAndSet(v3_0, v4_1));
        }
        return;
    }
}
