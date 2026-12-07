package com.yunke.helper.ui.newMain.screen;
final class MaterialRecommendSectionKt$materialRecommendSection$9 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic boolean a;
    final synthetic int b;

    MaterialRecommendSectionKt$materialRecommendSection$9(boolean p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p10, androidx.compose.runtime.Composer p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "$this$item");
        if (((p12 & 81) == 16) && (p11.getSkipping())) {
            p11.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1287943061, p12, -1, "com.yunke.helper.ui.newMain.screen.materialRecommendSection.<anonymous> (MaterialRecommendSection.kt:180)");
            }
            androidx.compose.runtime.SkippableUpdater v12_11;
            androidx.compose.ui.unit.LayoutDirection v2_0 = androidx.compose.ui.Modifier.Companion;
            boolean v10_7 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_0, 0, 1, 0);
            p11.startReplaceableGroup(698909505);
            if ((!this.a) || (this.b <= 0)) {
                v12_11 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v2_0, 0, com.yunke.helper.compose.theme.AppDimensions.a.e8(), 0, 0, 13, 0);
            } else {
                androidx.compose.runtime.SkippableUpdater v12_14 = ((androidx.compose.ui.unit.Density) p11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                v12_11 = androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v2_0, v12_14.toDp-u2uoSUM((this.b - v12_14.roundToPx-0680j_4(com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt.access$getRecommendStickyPanelH$p()))));
            }
            androidx.compose.runtime.SkippableUpdater v12_18;
            p11.endReplaceableGroup();
            boolean v10_8 = v10_7.then(v12_11);
            if (!this.a) {
                v12_18 = androidx.compose.ui.Alignment.Companion.getTopCenter();
            } else {
                v12_18 = androidx.compose.ui.Alignment.Companion.getCenter();
            }
            p11.startReplaceableGroup(733328855);
            androidx.compose.runtime.SkippableUpdater v12_20 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v12_18, 0, p11, 0);
            p11.startReplaceableGroup(-1323940314);
            Integer v1_7 = ((androidx.compose.ui.unit.Density) p11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v2_3 = ((androidx.compose.ui.unit.LayoutDirection) p11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v3_3 = ((androidx.compose.ui.platform.ViewConfiguration) p11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v4_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v5_2 = v4_1.getConstructor();
            boolean v10_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v10_8);
            if (p11.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p11.startReusableNode();
            if (!p11.getInserting()) {
                p11.useNode();
            } else {
                p11.createNode(v5_2);
            }
            p11.disableReusing();
            androidx.compose.runtime.Composer v5_0 = androidx.compose.runtime.Updater.constructor-impl(p11);
            androidx.compose.runtime.Updater.set-impl(v5_0, v12_20, v4_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v5_0, v1_7, v4_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v5_0, v2_3, v4_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v5_0, v3_3, v4_1.getSetViewConfiguration());
            p11.enableReusing();
            v10_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p11)), p11, Integer.valueOf(0));
            p11.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt.access$RecommendEmptyContent(p11, 0);
            p11.endReplaceableGroup();
            p11.endNode();
            p11.endReplaceableGroup();
            p11.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((androidx.compose.foundation.lazy.LazyItemScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
