package com.yunke.helper.ui.newMain.material.viewModel;
public final class MaterialEditViewModel$special$$inlined$map$1 implements kotlinx.coroutines.flow.Flow {
    final synthetic kotlinx.coroutines.flow.Flow a;
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel b;

    public MaterialEditViewModel$special$$inlined$map$1(kotlinx.coroutines.flow.Flow p1, com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public Object collect(kotlinx.coroutines.flow.FlowCollector p4, kotlin.coroutines.Continuation p5)
    {
        kotlin.Unit v4_1 = this.a.collect(new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$special$$inlined$map$1$2(p4, this.b), p5);
        if (v4_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v4_1;
        }
    }
}
