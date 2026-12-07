package com.yunke.helper.ui.newMain.material.screen;
final class MaterialLibraryScreenKt$MaterialMomentsList$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic int c;

    MaterialLibraryScreenKt$MaterialMomentsList$1$1(com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec p1, kotlin.jvm.functions.Function0 p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p11, androidx.compose.runtime.Composer p12, int p13)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "$this$item");
        if ((p13 & 14) != 0) {
            v0_1 = p13;
        } else {
            com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec v0_10;
            if (!p12.changed(p11)) {
                v0_10 = 2;
            } else {
                v0_10 = 4;
            }
            v0_1 = (v0_10 | p13);
        }
        if (((v0_1 & 91) == 18) && (p12.getSkipping())) {
            p12.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-612432760, p13, -1, "com.yunke.helper.ui.newMain.material.screen.MaterialMomentsList.<anonymous>.<anonymous> (MaterialLibraryScreen.kt:1024)");
            }
            boolean v11_6 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.foundation.lazy.LazyItemScope.fillParentMaxHeight$default(p11, androidx.compose.ui.Modifier.Companion, 0, 1, 0), 0, 1, 0);
            androidx.compose.runtime.SkippableUpdater v13_3 = androidx.compose.ui.Alignment.Companion.getCenter();
            com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec v0_8 = this.a;
            kotlin.jvm.functions.Function0 v1_3 = this.b;
            int v2_2 = this.c;
            p12.startReplaceableGroup(733328855);
            androidx.compose.runtime.SkippableUpdater v13_4 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v13_3, 0, p12, 6);
            p12.startReplaceableGroup(-1323940314);
            Integer v3_5 = ((androidx.compose.ui.unit.Density) p12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v5_2 = ((androidx.compose.ui.unit.LayoutDirection) p12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v6_2 = ((androidx.compose.ui.platform.ViewConfiguration) p12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v7 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v8_0 = v7.getConstructor();
            boolean v11_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v11_6);
            if (p12.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p12.startReusableNode();
            if (!p12.getInserting()) {
                p12.useNode();
            } else {
                p12.createNode(v8_0);
            }
            p12.disableReusing();
            androidx.compose.runtime.Composer v8_1 = androidx.compose.runtime.Updater.constructor-impl(p12);
            androidx.compose.runtime.Updater.set-impl(v8_1, v13_4, v7.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_1, v3_5, v7.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_1, v5_2, v7.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_1, v6_2, v7.getSetViewConfiguration());
            p12.enableReusing();
            v11_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p12)), p12, Integer.valueOf(0));
            p12.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.access$MaterialLibraryEmptyState(v0_8, v1_3, p12, ((v2_2 >> 24) & 126));
            p12.endReplaceableGroup();
            p12.endNode();
            p12.endReplaceableGroup();
            p12.endReplaceableGroup();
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
