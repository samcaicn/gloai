package com.yunke.helper.ui.newMain.material.panel;
final class ComposableSingletons$MaterialPanelContentKt$lambda-4$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt$lambda-4$1 a;

    static ComposableSingletons$MaterialPanelContentKt$lambda-4$1()
    {
        com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt$lambda-4$1.a = new com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt$lambda-4$1();
        return;
    }

    ComposableSingletons$MaterialPanelContentKt$lambda-4$1()
    {
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p17, int p18)
    {
        if (((p18 & 11) == 2) && (p17.getSkipping())) {
            p17.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1980002323, p18, -1, "com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt.lambda-4.<anonymous> (MaterialPanelContent.kt:1243)");
            }
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.access$PanelTabHeader(com.yunke.helper.ui.newMain.material.model.MaterialViewType.e, 0, com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.access$getNoOp$p(), p17, 438);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.ui.Modifier.Companion, com.yunke.helper.compose.theme.AppDimensions.a.Yc()), p17, 6);
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelExpandedCard(com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.previewRow$default("r1", com.yunke.helper.ui.newMain.material.model.MaterialSource.b, 0, 0, 0, kotlin.collections.CollectionsKt.emptyList(), 28, 0), 0, 0, com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.access$getNoOp$p(), com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.access$getNoOp$p(), 0, 0, p17, 28080, 96);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
