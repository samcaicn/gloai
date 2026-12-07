package com.yunke.helper.ui.newMain.material.panel;
final class MaterialPanelController$materialPagedList$2$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic Integer a;

    MaterialPanelController$materialPagedList$2$1$1(Integer p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(int p19)
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.c().getValue()).x(), this.a)) {
            kotlinx.coroutines.flow.MutableStateFlow v0_2 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.c();
            do {
                boolean v2_0 = v0_2.getValue();
            } while(!v0_2.compareAndSet(v2_0, com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState.n(((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) v2_0), 0, 0, 0, 0, 0, 0, 0, 0, 0, Integer.valueOf(p19), 0, 0, 3583, 0)));
        }
        return;
    }
}
