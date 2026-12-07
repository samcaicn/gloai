package com.yunke.helper.ui.newMain.material.screen;
final class MaterialLibraryScreenKt$MaterialLibraryList$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic int c;
    final synthetic int d;

    MaterialLibraryScreenKt$MaterialLibraryList$1$1(com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec p1, kotlin.jvm.functions.Function0 p2, int p3, int p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p12, androidx.compose.runtime.Composer p13, int p14)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "$this$item");
        if ((p14 & 14) != 0) {
            v0_1 = p14;
        } else {
            com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec v0_10;
            if (!p13.changed(p12)) {
                v0_10 = 2;
            } else {
                v0_10 = 4;
            }
            v0_1 = (v0_10 | p14);
        }
        if (((v0_1 & 91) == 18) && (p13.getSkipping())) {
            p13.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1624708384, p14, -1, "com.yunke.helper.ui.newMain.material.screen.MaterialLibraryList.<anonymous>.<anonymous> (MaterialLibraryScreen.kt:922)");
            }
            boolean v12_7 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.foundation.lazy.LazyItemScope.fillParentMaxHeight$default(p12, androidx.compose.ui.Modifier.Companion, 0, 1, 0), 0, 1, 0);
            int v14_5 = androidx.compose.ui.Alignment.Companion.getCenter();
            com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec v0_8 = this.a;
            kotlin.jvm.functions.Function0 v1_3 = this.b;
            int v2_2 = this.c;
            int v3 = this.d;
            p13.startReplaceableGroup(733328855);
            int v14_6 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v14_5, 0, p13, 6);
            p13.startReplaceableGroup(-1323940314);
            Integer v4_6 = ((androidx.compose.ui.unit.Density) p13.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v6_2 = ((androidx.compose.ui.unit.LayoutDirection) p13.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v7_2 = ((androidx.compose.ui.platform.ViewConfiguration) p13.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v8 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v9_0 = v8.getConstructor();
            boolean v12_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v12_7);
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
            androidx.compose.runtime.Updater.set-impl(v9_1, v14_6, v8.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_1, v4_6, v8.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_1, v6_2, v8.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_1, v7_2, v8.getSetViewConfiguration());
            p13.enableReusing();
            v12_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p13)), p13, Integer.valueOf(0));
            p13.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.access$MaterialLibraryEmptyState(v0_8, v1_3, p13, (((v2_2 >> 27) & 14) | ((v3 << 3) & 112)));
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

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((androidx.compose.foundation.lazy.LazyItemScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
