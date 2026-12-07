package com.yunke.helper.ui.newMain.material.panel;
public final class MaterialPanelController$special$$inlined$map$1$2 implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic kotlinx.coroutines.flow.FlowCollector a;

    public MaterialPanelController$special$$inlined$map$1$2(kotlinx.coroutines.flow.FlowCollector p1)
    {
        this.a = p1;
        return;
    }

    public final Object emit(Object p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$special$$inlined$map$1$2$1 v0_2;
        if (!(p6 instanceof com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$special$$inlined$map$1$2$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$special$$inlined$map$1$2$1(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$special$$inlined$map$1$2$1) p6);
            Object v1_2 = ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$special$$inlined$map$1$2$1) p6).b;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$special$$inlined$map$1$2$1) p6).b = (v1_2 - -2147483648);
            }
        }
        String v6_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.newMain.material.model.MaterialViewType v2_0 = v0_2.b;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            String v6_2 = this.a;
            kotlin.Unit v5_3 = kotlin.TuplesKt.to(((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) p5).z(), ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) p5).x());
            v0_2.b = 1;
            if (v6_2.emit(v5_3, v0_2) == v1_1) {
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
