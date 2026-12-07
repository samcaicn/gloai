package com.yunke.helper.ui.newMain.material.panel;
final class MaterialPanelContentKt$PanelList$1$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4 {
    final synthetic boolean a;
    final synthetic boolean b;
    final synthetic kotlin.jvm.functions.Function0 c;
    final synthetic int d;

    MaterialPanelContentKt$PanelList$1$3(boolean p1, boolean p2, kotlin.jvm.functions.Function0 p3, int p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(4);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p7, com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p8, androidx.compose.runtime.Composer p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "$this$items");
        if ((p10 & 112) == 0) {
            boolean v7_13;
            if (!p9.changed(p8)) {
                v7_13 = 16;
            } else {
                v7_13 = 32;
            }
            p10 |= v7_13;
        }
        if (((p10 & 721) == 144) && (p9.getSkipping())) {
            p9.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(802858085, p10, -1, "com.yunke.helper.ui.newMain.material.panel.PanelList.<anonymous>.<anonymous> (MaterialPanelContent.kt:619)");
            }
            if (p8 != null) {
                int v10_1 = this.d;
                com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.access$PanelRowItem(p8, this.a, this.b, this.c, p9, (((((p10 >> 3) & 14) | (v10_1 & 112)) | (v10_1 & 896)) | ((v10_1 >> 6) & 7168)));
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            } else {
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                    return;
                }
            }
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3, Object p4)
    {
        this.a(((androidx.compose.foundation.lazy.LazyItemScope) p1), ((com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel) p2), ((androidx.compose.runtime.Composer) p3), ((Number) p4).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
