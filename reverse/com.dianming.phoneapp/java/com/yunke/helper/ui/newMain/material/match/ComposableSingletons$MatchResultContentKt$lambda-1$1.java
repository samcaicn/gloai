package com.yunke.helper.ui.newMain.material.match;
final class ComposableSingletons$MatchResultContentKt$lambda-1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.ui.newMain.material.match.ComposableSingletons$MatchResultContentKt$lambda-1$1 a;

    static ComposableSingletons$MatchResultContentKt$lambda-1$1()
    {
        com.yunke.helper.ui.newMain.material.match.ComposableSingletons$MatchResultContentKt$lambda-1$1.a = new com.yunke.helper.ui.newMain.material.match.ComposableSingletons$MatchResultContentKt$lambda-1$1();
        return;
    }

    ComposableSingletons$MatchResultContentKt$lambda-1$1()
    {
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p29, int p30)
    {
        if (((p30 & 11) == 2) && (p29.getSkipping())) {
            p29.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-987365070, p30, -1, "com.yunke.helper.ui.newMain.material.match.ComposableSingletons$MatchResultContentKt.lambda-1.<anonymous> (MatchResultContent.kt:317)");
            }
            com.yunke.helper.compose.theme.AppDimensions v25 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.material3.TextKt.Text--4IGK_g("素材库·命中素材·4条", 0, com.yunke.helper.compose.theme.AppColors.a.C1(), v25.vg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p29, 3462, 0, 131058);
            com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel v1_14 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_14, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4))), p29, 6);
            int v2_13 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(v25.bd());
            p29.startReplaceableGroup(-483455358);
            int v2_14 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v2_13, androidx.compose.ui.Alignment.Companion.getStart(), p29, 6);
            p29.startReplaceableGroup(-1323940314);
            int v3_6 = ((androidx.compose.ui.unit.Density) p29.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v4_10 = ((androidx.compose.ui.unit.LayoutDirection) p29.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v5_2 = ((androidx.compose.ui.platform.ViewConfiguration) p29.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v6_3 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v7_0 = v6_3.getConstructor();
            com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel v1_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_14);
            if (p29.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p29.startReusableNode();
            if (!p29.getInserting()) {
                p29.useNode();
            } else {
                p29.createNode(v7_0);
            }
            p29.disableReusing();
            androidx.compose.runtime.Composer v7_1 = androidx.compose.runtime.Updater.constructor-impl(p29);
            androidx.compose.runtime.Updater.set-impl(v7_1, v2_14, v6_3.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_1, v3_6, v6_3.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_1, v4_10, v6_3.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_1, v5_2, v6_3.getSetViewConfiguration());
            p29.enableReusing();
            v1_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p29)), p29, Integer.valueOf(0));
            p29.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.access$MatchRowPreview(com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.previewMatchRow$default("r1", 0, 2, 0), 0, p29, 48);
            com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.access$MatchRowPreview(com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.previewMatchRow$default("r2", 0, 2, 0), 0, p29, 48);
            com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.access$MatchRowPreview(com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.previewMatchRow$default("r3", 0, 2, 0), 0, p29, 48);
            p29.endReplaceableGroup();
            p29.endNode();
            p29.endReplaceableGroup();
            p29.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
