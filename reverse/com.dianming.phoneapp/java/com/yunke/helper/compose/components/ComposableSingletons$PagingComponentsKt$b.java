package com.yunke.helper.compose.components;
final class ComposableSingletons$PagingComponentsKt$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    public static final com.yunke.helper.compose.components.ComposableSingletons$PagingComponentsKt$b a;

    static ComposableSingletons$PagingComponentsKt$b()
    {
        com.yunke.helper.compose.components.ComposableSingletons$PagingComponentsKt$b.a = new com.yunke.helper.compose.components.ComposableSingletons$PagingComponentsKt$b();
        return;
    }

    ComposableSingletons$PagingComponentsKt$b()
    {
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p26, androidx.compose.runtime.Composer p27, int p28)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "$this$item");
        if (((p28 & 81) == 16) && (p27.getSkipping())) {
            p27.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-495566812, p28, -1, "com.yunke.helper.compose.components.ComposableSingletons$PagingComponentsKt.lambda-2.<anonymous> (PagingComponents.kt:79)");
            }
            int v1_4 = androidx.compose.ui.Alignment.Companion.getCenter();
            com.yunke.helper.compose.theme.AppDimensions v3_2 = com.yunke.helper.compose.theme.AppDimensions.a;
            long v2_6 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), v3_2.Xe());
            p27.startReplaceableGroup(733328855);
            int v1_5 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v1_4, 0, p27, 6);
            p27.startReplaceableGroup(-1323940314);
            long v4_9 = ((androidx.compose.ui.unit.Density) p27.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_3 = ((androidx.compose.ui.unit.LayoutDirection) p27.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v7_3 = ((androidx.compose.ui.platform.ViewConfiguration) p27.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v9_1 = v8_1.getConstructor();
            long v2_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_6);
            if (p27.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p27.startReusableNode();
            if (!p27.getInserting()) {
                p27.useNode();
            } else {
                p27.createNode(v9_1);
            }
            p27.disableReusing();
            long v9_2 = androidx.compose.runtime.Updater.constructor-impl(p27);
            androidx.compose.runtime.Updater.set-impl(v9_2, v1_5, v8_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_2, v4_9, v8_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_2, v6_3, v8_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_2, v7_3, v8_1.getSetViewConfiguration());
            p27.enableReusing();
            v2_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p27)), p27, Integer.valueOf(0));
            p27.startReplaceableGroup(2058660585);
            androidx.compose.material.TextKt.Text--4IGK_g("— 没有更多了 —", 0, com.yunke.helper.compose.theme.AppColors.a.J3(), v3_2.wg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p27, 3462, 0, 131058);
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

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((androidx.compose.foundation.lazy.LazyItemScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
