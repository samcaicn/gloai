package com.yunke.helper.ui.newMain.material.match;
final class ComposableSingletons$MatchResultContentKt$lambda-3$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.ui.newMain.material.match.ComposableSingletons$MatchResultContentKt$lambda-3$1 a;

    static ComposableSingletons$MatchResultContentKt$lambda-3$1()
    {
        com.yunke.helper.ui.newMain.material.match.ComposableSingletons$MatchResultContentKt$lambda-3$1.a = new com.yunke.helper.ui.newMain.material.match.ComposableSingletons$MatchResultContentKt$lambda-3$1();
        return;
    }

    ComposableSingletons$MatchResultContentKt$lambda-3$1()
    {
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p9, int p10)
    {
        if (((p10 & 11) == 2) && (p9.getSkipping())) {
            p9.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(54177567, p10, -1, "com.yunke.helper.ui.newMain.material.match.ComposableSingletons$MatchResultContentKt.lambda-3.<anonymous> (MatchResultContent.kt:397)");
            }
            com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.access$MatchHeaderBackPreviewRow(4, p9, 6);
            int v2_1 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v2_1, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4))), p9, 6);
            com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel v10_9 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(com.yunke.helper.compose.theme.AppDimensions.a.bd());
            p9.startReplaceableGroup(-483455358);
            com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel v10_10 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v10_9, androidx.compose.ui.Alignment.Companion.getStart(), p9, 6);
            p9.startReplaceableGroup(-1323940314);
            int v0_7 = ((androidx.compose.ui.unit.Density) p9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v3_9 = ((androidx.compose.ui.unit.LayoutDirection) p9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v4_2 = ((androidx.compose.ui.platform.ViewConfiguration) p9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v5 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v6_0 = v5.getConstructor();
            int v2_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_1);
            if (p9.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p9.startReusableNode();
            if (!p9.getInserting()) {
                p9.useNode();
            } else {
                p9.createNode(v6_0);
            }
            p9.disableReusing();
            androidx.compose.runtime.Composer v6_1 = androidx.compose.runtime.Updater.constructor-impl(p9);
            androidx.compose.runtime.Updater.set-impl(v6_1, v10_10, v5.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_1, v0_7, v5.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_1, v3_9, v5.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_1, v4_2, v5.getSetViewConfiguration());
            p9.enableReusing();
            v2_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p9)), p9, Integer.valueOf(0));
            p9.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.access$MatchRowPreview(com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.previewMatchRow$default("r1", 0, 2, 0), 0, p9, 48);
            com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.access$MatchRowPreview(com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.previewMatchRow$default("r2", 0, 2, 0), 0, p9, 48);
            p9.endReplaceableGroup();
            p9.endNode();
            p9.endReplaceableGroup();
            p9.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
