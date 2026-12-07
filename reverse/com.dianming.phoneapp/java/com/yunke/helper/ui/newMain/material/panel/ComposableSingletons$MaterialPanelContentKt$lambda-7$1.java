package com.yunke.helper.ui.newMain.material.panel;
final class ComposableSingletons$MaterialPanelContentKt$lambda-7$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt$lambda-7$1 a;

    static ComposableSingletons$MaterialPanelContentKt$lambda-7$1()
    {
        com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt$lambda-7$1.a = new com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt$lambda-7$1();
        return;
    }

    ComposableSingletons$MaterialPanelContentKt$lambda-7$1()
    {
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p4, int p5)
    {
        if (((p5 & 11) == 2) && (p4.getSkipping())) {
            p4.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-220680652, p5, -1, "com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt.lambda-7.<anonymous> (MaterialPanelContent.kt:1283)");
            }
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.access$PanelSearchHint("暂无搜索内容，换个关键词试试～", p4, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
