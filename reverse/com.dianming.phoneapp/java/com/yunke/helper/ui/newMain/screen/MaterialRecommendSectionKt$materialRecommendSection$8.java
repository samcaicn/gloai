package com.yunke.helper.ui.newMain.screen;
final class MaterialRecommendSectionKt$materialRecommendSection$8 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic boolean a;
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter b;
    final synthetic kotlin.jvm.functions.Function1 c;

    MaterialRecommendSectionKt$materialRecommendSection$8(boolean p1, com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter p2, kotlin.jvm.functions.Function1 p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p10, androidx.compose.runtime.Composer p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "$this$stickyHeader");
        if (((p12 & 81) == 16) && (p11.getSkipping())) {
            p11.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1467860733, p12, -1, "com.yunke.helper.ui.newMain.screen.materialRecommendSection.<anonymous> (MaterialRecommendSection.kt:150)");
            }
            boolean v10_5 = com.yunke.helper.compose.theme.AppDimensions.a;
            com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter v12_1 = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(v10_5.z8(), v10_5.z8(), 0, 0, 12, 0);
            kotlin.jvm.functions.Function1 v0_3 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.runtime.SkippableUpdater v1_8 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_3, 0, 1, 0);
            if (this.a) {
                v0_3 = androidx.compose.foundation.BackgroundKt.background-bw27NRU(v0_3, androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), v12_1);
            }
            boolean v10_8 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0(v1_8.then(v0_3), v10_5.q8(), v10_5.y8(), v10_5.q8(), v10_5.x8());
            com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter v12_3 = this.b;
            kotlin.jvm.functions.Function1 v0_6 = this.c;
            p11.startReplaceableGroup(-483455358);
            androidx.compose.runtime.SkippableUpdater v1_13 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), p11, 0);
            p11.startReplaceableGroup(-1323940314);
            Integer v2_12 = ((androidx.compose.ui.unit.Density) p11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v4_3 = ((androidx.compose.ui.unit.LayoutDirection) p11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v5_3 = ((androidx.compose.ui.platform.ViewConfiguration) p11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v6 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v7_0 = v6.getConstructor();
            boolean v10_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v10_8);
            if (p11.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p11.startReusableNode();
            if (!p11.getInserting()) {
                p11.useNode();
            } else {
                p11.createNode(v7_0);
            }
            p11.disableReusing();
            androidx.compose.runtime.Composer v7_1 = androidx.compose.runtime.Updater.constructor-impl(p11);
            androidx.compose.runtime.Updater.set-impl(v7_1, v1_13, v6.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_1, v2_12, v6.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_1, v4_3, v6.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_1, v5_3, v6.getSetViewConfiguration());
            p11.enableReusing();
            v10_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p11)), p11, Integer.valueOf(0));
            p11.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt.access$FilterChipsRow(v12_3, v0_6, p11, 0);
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
