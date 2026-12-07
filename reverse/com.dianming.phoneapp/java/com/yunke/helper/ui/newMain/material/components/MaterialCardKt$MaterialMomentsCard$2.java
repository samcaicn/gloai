package com.yunke.helper.ui.newMain.material.components;
final class MaterialCardKt$MaterialMomentsCard$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic int c;

    MaterialCardKt$MaterialMomentsCard$2(com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel p1, kotlin.jvm.functions.Function1 p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p13, int p14)
    {
        if (((p14 & 11) == 2) && (p13.getSkipping())) {
            p13.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1108289893, p14, -1, "com.yunke.helper.ui.newMain.material.components.MaterialMomentsCard.<anonymous> (MaterialCard.kt:394)");
            }
            com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel v14_2 = this.a;
            kotlin.jvm.functions.Function1 v4 = this.b;
            String v0_3 = this.c;
            p13.startReplaceableGroup(-483455358);
            java.util.List v1_5 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel v2_7 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), p13, 0);
            p13.startReplaceableGroup(-1323940314);
            int v3_6 = ((androidx.compose.ui.unit.Density) p13.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_3 = ((androidx.compose.ui.unit.LayoutDirection) p13.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v7_3 = ((androidx.compose.ui.platform.ViewConfiguration) p13.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v8 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v9_0 = v8.getConstructor();
            kotlin.jvm.functions.Function3 v10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_5);
            if (p13.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p13.startReusableNode();
            if (!p13.getInserting()) {
                p13.useNode();
            } else {
                p13.createNode(v9_0);
            }
            p13.disableReusing();
            androidx.compose.runtime.Composer v9_1 = androidx.compose.runtime.Updater.constructor-impl(p13);
            androidx.compose.runtime.Updater.set-impl(v9_1, v2_7, v8.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_1, v3_6, v8.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_1, v6_3, v8.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_1, v7_3, v8.getSetViewConfiguration());
            p13.enableReusing();
            v10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p13)), p13, Integer.valueOf(0));
            p13.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel v2_14 = v14_2.k();
            p13.startReplaceableGroup(1453493118);
            if (v2_14 != null) {
                com.yunke.helper.ui.newMain.material.components.MaterialCardKt.access$MaterialPostedRow(v2_14, p13, 0);
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_5, com.yunke.helper.compose.theme.AppDimensions.a.Tb()), p13, 6);
            }
            p13.endReplaceableGroup();
            com.yunke.helper.ui.newMain.material.components.MaterialMomentsMediaKt.MaterialMomentsMedia(v14_2.l(), v14_2.j(), v14_2.n(), 0, v4, p13, (((v0_3 >> 6) & 57344) | 64), 8);
            p13.endReplaceableGroup();
            p13.endNode();
            p13.endReplaceableGroup();
            p13.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
