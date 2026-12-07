package com.yunke.helper.compose.components;
final class ComposableSingletons$PagingComponentsKt$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    public static final com.yunke.helper.compose.components.ComposableSingletons$PagingComponentsKt$a a;

    static ComposableSingletons$PagingComponentsKt$a()
    {
        com.yunke.helper.compose.components.ComposableSingletons$PagingComponentsKt$a.a = new com.yunke.helper.compose.components.ComposableSingletons$PagingComponentsKt$a();
        return;
    }

    ComposableSingletons$PagingComponentsKt$a()
    {
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p13, androidx.compose.runtime.Composer p14, int p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "$this$item");
        if (((p15 & 81) == 16) && (p14.getSkipping())) {
            p14.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2063877849, p15, -1, "com.yunke.helper.compose.components.ComposableSingletons$PagingComponentsKt.lambda-1.<anonymous> (PagingComponents.kt:46)");
            }
            boolean v13_6 = androidx.compose.ui.Alignment.Companion.getCenter();
            androidx.compose.ui.Modifier$Companion v15_1 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v1_2 = com.yunke.helper.compose.theme.AppDimensions.a;
            kotlin.jvm.functions.Function3 v0_5 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v15_1, 0, 1, 0), v1_2.Xe());
            p14.startReplaceableGroup(733328855);
            boolean v13_8 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v13_6, 0, p14, 6);
            p14.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v2_8 = ((androidx.compose.ui.unit.Density) p14.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v4_2 = ((androidx.compose.ui.unit.LayoutDirection) p14.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            float v5_2 = ((androidx.compose.ui.platform.ViewConfiguration) p14.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v6_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v7_0 = v6_1.getConstructor();
            kotlin.jvm.functions.Function3 v0_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_5);
            if (p14.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p14.startReusableNode();
            if (!p14.getInserting()) {
                p14.useNode();
            } else {
                p14.createNode(v7_0);
            }
            p14.disableReusing();
            androidx.compose.runtime.Composer v7_1 = androidx.compose.runtime.Updater.constructor-impl(p14);
            androidx.compose.runtime.Updater.set-impl(v7_1, v13_8, v6_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_1, v2_8, v6_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_1, v4_2, v6_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_1, v5_2, v6_1.getSetViewConfiguration());
            p14.enableReusing();
            v0_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p14)), p14, Integer.valueOf(0));
            p14.startReplaceableGroup(2058660585);
            androidx.compose.material.ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v15_1, v1_2.gf()), com.yunke.helper.compose.theme.AppColors.a.I0(), v1_2.cf(), 0, 0, p14, 438, 24);
            p14.endReplaceableGroup();
            p14.endNode();
            p14.endReplaceableGroup();
            p14.endReplaceableGroup();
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
