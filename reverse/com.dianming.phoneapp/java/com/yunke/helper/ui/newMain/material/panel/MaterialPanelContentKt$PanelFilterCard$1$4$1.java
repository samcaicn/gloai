package com.yunke.helper.ui.newMain.material.panel;
final class MaterialPanelContentKt$PanelFilterCard$1$4$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState a;

    MaterialPanelContentKt$PanelFilterCard$1$4$1(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p8, int p9)
    {
        if (((p9 & 11) == 2) && (p8.getSkipping())) {
            p8.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1036862013, p9, -1, "com.yunke.helper.ui.newMain.material.panel.PanelFilterCard.<anonymous>.<anonymous>.<anonymous> (MaterialPanelContent.kt:401)");
            }
            p8.startReplaceableGroup(-492369756);
            java.util.Iterator v9_2 = p8.rememberedValue();
            if (v9_2 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
                v9_2 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelFilterCard$1$4$1$onAllClick$1$1.a;
                p8.updateRememberedValue(v9_2);
            }
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState v0_6;
            p8.endReplaceableGroup();
            if (this.a.x() != null) {
                v0_6 = 0;
            } else {
                v0_6 = 1;
            }
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.access$PanelFilterChip("全部", v0_6, ((kotlin.jvm.functions.Function0) v9_2), p8, 390);
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState v0_8 = this.a;
            java.util.Iterator v9_6 = this.a.r().iterator();
            while (v9_6.hasNext()) {
                int v3_3 = ((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) v9_6.next());
                String v4_2 = Integer.valueOf(v3_3.g());
                p8.startReplaceableGroup(1157296644);
                String v4_3 = p8.changed(v4_2);
                kotlin.jvm.functions.Function0 v5_1 = p8.rememberedValue();
                if ((v4_3 != null) || (v5_1 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v5_1 = new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelFilterCard$1$4$1$1$onClick$1$1(v3_3);
                    p8.updateRememberedValue(v5_1);
                }
                int v3_5;
                p8.endReplaceableGroup();
                kotlin.jvm.functions.Function0 v5_3 = ((kotlin.jvm.functions.Function0) v5_1);
                String v4_6 = v3_3.h();
                int v6_0 = v0_8.x();
                int v3_4 = v3_3.g();
                if ((v6_0 == 0) || (v6_0.intValue() != v3_4)) {
                    v3_5 = 0;
                } else {
                    v3_5 = 1;
                }
                com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.access$PanelFilterChip(v4_6, v3_5, v5_3, p8, 0);
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
