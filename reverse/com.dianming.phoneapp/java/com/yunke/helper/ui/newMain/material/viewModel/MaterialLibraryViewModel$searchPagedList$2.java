package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialLibraryViewModel$searchPagedList$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel a;

    MaterialLibraryViewModel$searchPagedList$2(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final kotlinx.coroutines.flow.Flow a()
    {
        return kotlinx.coroutines.flow.FlowKt.combine(kotlinx.coroutines.flow.FlowKt.transformLatest(kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$searchPagedList$2$invoke$$inlined$map$1(this.a.y())), new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$searchPagedList$2$invoke$$inlined$flatMapLatest$1(0, this.a)), com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.a(this.a), new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$searchPagedList$2$3$1(0));
    }

    public bridge synthetic Object invoke()
    {
        return this.a();
    }
}
