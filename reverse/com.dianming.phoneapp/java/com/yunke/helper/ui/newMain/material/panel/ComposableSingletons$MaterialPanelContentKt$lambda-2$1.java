package com.yunke.helper.ui.newMain.material.panel;
final class ComposableSingletons$MaterialPanelContentKt$lambda-2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt$lambda-2$1 a;

    static ComposableSingletons$MaterialPanelContentKt$lambda-2$1()
    {
        com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt$lambda-2$1.a = new com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt$lambda-2$1();
        return;
    }

    ComposableSingletons$MaterialPanelContentKt$lambda-2$1()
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
                androidx.compose.runtime.ComposerKt.traceEventStart(900446741, p18, -1, "com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt.lambda-2.<anonymous> (MaterialPanelContent.kt:1212)");
            }
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.access$PanelTabHeader(com.yunke.helper.ui.newMain.material.model.MaterialViewType.e, 0, com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.access$getNoOp$p(), p17, 438);
            boolean v0_9 = androidx.compose.ui.Modifier.Companion;
            int v1_11 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_9, v1_11.Yc()), p17, 6);
            int v1_13 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(v1_11.bd());
            p17.startReplaceableGroup(-483455358);
            int v1_14 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v1_13, androidx.compose.ui.Alignment.Companion.getStart(), p17, 6);
            p17.startReplaceableGroup(-1323940314);
            int v2_20 = ((androidx.compose.ui.unit.Density) p17.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function0 v4_10 = ((androidx.compose.ui.unit.LayoutDirection) p17.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v5_3 = ((androidx.compose.ui.platform.ViewConfiguration) p17.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v6_5 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v8_4 = v6_5.getConstructor();
            boolean v0_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_9);
            if (p17.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p17.startReusableNode();
            if (!p17.getInserting()) {
                p17.useNode();
            } else {
                p17.createNode(v8_4);
            }
            p17.disableReusing();
            int v8_5 = androidx.compose.runtime.Updater.constructor-impl(p17);
            androidx.compose.runtime.Updater.set-impl(v8_5, v1_14, v6_5.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_5, v2_20, v6_5.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_5, v4_10, v6_5.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_5, v5_3, v6_5.getSetViewConfiguration());
            p17.enableReusing();
            v0_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p17)), p17, Integer.valueOf(0));
            p17.startReplaceableGroup(2058660585);
            int v9_0 = com.yunke.helper.ui.newMain.material.model.MaterialSource.a;
            com.yunke.helper.ui.newMain.material.model.MaterialSource v10_1 = v9_0;
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelSlimRow(com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.previewRow$default("r1", v9_0, 0, 0, 0, 0, 60, 0), 0, 0, com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.access$getNoOp$p(), com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.access$getNoOp$p(), 0, 0, p17, 28080, 96);
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelSlimRow(com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.previewRow$default("r2", v10_1, 0, com.yunke.helper.ui.newMain.material.model.MaterialChgTag.a, 0, 0, 52, 0), 0, 0, com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.access$getNoOp$p(), com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.access$getNoOp$p(), 0, 0, p17, 28080, 96);
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelSlimRow(com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.previewRow$default("r3", com.yunke.helper.ui.newMain.material.model.MaterialSource.b, 0, 0, 0, 0, 60, 0), 0, 0, com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.access$getNoOp$p(), com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.access$getNoOp$p(), 0, 0, p17, 28080, 96);
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelSlimRow(com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.previewRow$default("r4", 0, "", 0, 0, 0, 56, 0), 0, 0, com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.access$getNoOp$p(), com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.access$getNoOp$p(), 0, 0, p17, 28080, 96);
            p17.endReplaceableGroup();
            p17.endNode();
            p17.endReplaceableGroup();
            p17.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
