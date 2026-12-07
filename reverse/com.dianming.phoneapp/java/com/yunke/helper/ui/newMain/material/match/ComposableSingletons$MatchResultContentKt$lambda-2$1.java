package com.yunke.helper.ui.newMain.material.match;
final class ComposableSingletons$MatchResultContentKt$lambda-2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.ui.newMain.material.match.ComposableSingletons$MatchResultContentKt$lambda-2$1 a;

    static ComposableSingletons$MatchResultContentKt$lambda-2$1()
    {
        com.yunke.helper.ui.newMain.material.match.ComposableSingletons$MatchResultContentKt$lambda-2$1.a = new com.yunke.helper.ui.newMain.material.match.ComposableSingletons$MatchResultContentKt$lambda-2$1();
        return;
    }

    ComposableSingletons$MatchResultContentKt$lambda-2$1()
    {
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p27, int p28)
    {
        if (((p28 & 11) == 2) && (p27.getSkipping())) {
            p27.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(957962445, p28, -1, "com.yunke.helper.ui.newMain.material.match.ComposableSingletons$MatchResultContentKt.lambda-2.<anonymous> (MatchResultContent.kt:345)");
            }
            com.yunke.helper.compose.theme.AppDimensions v25 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.material3.TextKt.Text--4IGK_g("素材库·命中素材·4条", 0, com.yunke.helper.compose.theme.AppColors.a.C1(), v25.vg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p27, 3462, 0, 131058);
            boolean v0_4 = p27;
            com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel v1_9 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_9, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4))), p27, 6);
            int v2_16 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(v25.bd());
            p27.startReplaceableGroup(-483455358);
            int v2_17 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v2_16, androidx.compose.ui.Alignment.Companion.getStart(), p27, 6);
            p27.startReplaceableGroup(-1323940314);
            int v3_9 = ((androidx.compose.ui.unit.Density) p27.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            String v4_8 = ((androidx.compose.ui.unit.LayoutDirection) p27.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v5_2 = ((androidx.compose.ui.platform.ViewConfiguration) p27.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v6_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v7_1 = v6_1.getConstructor();
            com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel v1_11 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_9);
            if (p27.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p27.startReusableNode();
            if (!p27.getInserting()) {
                p27.useNode();
            } else {
                p27.createNode(v7_1);
            }
            p27.disableReusing();
            androidx.compose.runtime.Composer v7_2 = androidx.compose.runtime.Updater.constructor-impl(p27);
            androidx.compose.runtime.Updater.set-impl(v7_2, v2_17, v6_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_2, v3_9, v6_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_2, v4_8, v6_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_2, v5_2, v6_1.getSetViewConfiguration());
            p27.enableReusing();
            v1_11.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v0_4)), v0_4, Integer.valueOf(0));
            p27.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.access$MatchRowPreview(com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.access$previewMatchRow("r1", kotlin.collections.CollectionsKt.listOf(new String[] {"产品介绍", "报价", "售后政策", "退换货流程"}))), 1, p27, 48);
            p27.endReplaceableGroup();
            p27.endNode();
            p27.endReplaceableGroup();
            p27.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
