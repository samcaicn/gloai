package com.yunke.helper.ui.newMain.material.panel;
final class MaterialPanelController$loadGroups$1$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic java.util.List a;
    final synthetic int b;

    MaterialPanelController$loadGroups$1$1$1(java.util.List p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "page");
        kotlin.collections.CollectionsKt.addAll(this.a, p20);
        if (com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.a() == this.b) {
            kotlinx.coroutines.flow.MutableStateFlow v1_1 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.c();
            java.util.List v2_0 = this.a;
            do {
                boolean v3_0 = v1_1.getValue();
            } while(!v1_1.compareAndSet(v3_0, com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState.n(((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) v3_0), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, kotlin.collections.CollectionsKt.toList(v2_0), 0, 1023, 0)));
        }
        return;
    }
}
