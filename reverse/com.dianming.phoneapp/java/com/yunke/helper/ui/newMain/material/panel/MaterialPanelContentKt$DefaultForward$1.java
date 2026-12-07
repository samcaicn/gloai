package com.yunke.helper.ui.newMain.material.panel;
final class MaterialPanelContentKt$DefaultForward$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$DefaultForward$1 a;

    static MaterialPanelContentKt$DefaultForward$1()
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$DefaultForward$1.a = new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$DefaultForward$1();
        return;
    }

    MaterialPanelContentKt$DefaultForward$1()
    {
        super(2);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p2, kotlin.jvm.functions.Function0 p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "row");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onConsumed");
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.a.h(p2, p3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel) p1), ((kotlin.jvm.functions.Function0) p2));
        return kotlin.Unit.INSTANCE;
    }
}
