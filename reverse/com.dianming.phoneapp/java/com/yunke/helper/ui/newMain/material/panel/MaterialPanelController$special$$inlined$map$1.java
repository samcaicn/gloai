package com.yunke.helper.ui.newMain.material.panel;
public final class MaterialPanelController$special$$inlined$map$1 implements kotlinx.coroutines.flow.Flow {
    final synthetic kotlinx.coroutines.flow.Flow a;

    public MaterialPanelController$special$$inlined$map$1(kotlinx.coroutines.flow.Flow p1)
    {
        this.a = p1;
        return;
    }

    public Object collect(kotlinx.coroutines.flow.FlowCollector p3, kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v3_1 = this.a.collect(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$special$$inlined$map$1$2(p3), p4);
        if (v3_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v3_1;
        }
    }
}
