package com.yunke.helper.ui.newMain.material.panel;
final class MaterialPanelContentKt$PanelFilterCard$1$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState a;

    MaterialPanelContentKt$PanelFilterCard$1$2(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState p1)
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

    public final void invoke(androidx.compose.runtime.Composer p7, int p8)
    {
        if (((p8 & 11) == 2) && (p7.getSkipping())) {
            p7.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1299487656, p8, -1, "com.yunke.helper.ui.newMain.material.panel.PanelFilterCard.<anonymous>.<anonymous> (MaterialPanelContent.kt:366)");
            }
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState v8_1 = com.yunke.helper.ui.newMain.material.model.MaterialViewType.values();
            java.util.Iterator v0_3 = new java.util.ArrayList();
            int v1_2 = v8_1.length;
            String v3_0 = 0;
            while (v3_0 < v1_2) {
                kotlin.jvm.functions.Function0 v4_3 = v8_1[v3_0];
                if (v4_3 != com.yunke.helper.ui.newMain.material.model.MaterialViewType.j) {
                    v0_3.add(v4_3);
                }
                v3_0++;
            }
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState v8_2 = this.a;
            java.util.Iterator v0_4 = v0_3.iterator();
            while (v0_4.hasNext()) {
                int v1_5 = ((com.yunke.helper.ui.newMain.material.model.MaterialViewType) v0_4.next());
                p7.startReplaceableGroup(1157296644);
                String v3_2 = p7.changed(v1_5);
                kotlin.jvm.functions.Function0 v4_0 = p7.rememberedValue();
                if ((v3_2 != null) || (v4_0 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v4_0 = new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelFilterCard$1$2$2$onClick$1$1(v1_5);
                    p7.updateRememberedValue(v4_0);
                }
                int v1_6;
                p7.endReplaceableGroup();
                kotlin.jvm.functions.Function0 v4_2 = ((kotlin.jvm.functions.Function0) v4_0);
                String v3_5 = v1_5.c();
                if (v8_2.z() != v1_5) {
                    v1_6 = 0;
                } else {
                    v1_6 = 1;
                }
                com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.access$PanelFilterChip(v3_5, v1_6, v4_2, p7, 0);
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
