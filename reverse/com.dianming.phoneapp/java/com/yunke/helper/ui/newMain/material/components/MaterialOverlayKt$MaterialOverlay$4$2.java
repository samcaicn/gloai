package com.yunke.helper.ui.newMain.material.components;
final class MaterialOverlayKt$MaterialOverlay$4$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic androidx.compose.ui.Alignment a;
    final synthetic kotlin.jvm.functions.Function2 b;
    final synthetic int c;

    MaterialOverlayKt$MaterialOverlay$4$2(androidx.compose.ui.Alignment p1, kotlin.jvm.functions.Function2 p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.compose.animation.AnimatedVisibilityScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.animation.AnimatedVisibilityScope p18, androidx.compose.runtime.Composer p19, int p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "$this$AnimatedVisibility");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-309030481, p20, -1, "com.yunke.helper.ui.newMain.material.components.MaterialOverlay.<anonymous>.<anonymous> (MaterialOverlay.kt:106)");
        }
        Integer v2_1 = androidx.compose.ui.Modifier.Companion;
        int v3_2 = androidx.compose.foundation.layout.SizeKt.wrapContentSize$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v2_1, 0, 1, 0), this.a, 0, 2, 0);
        kotlin.jvm.functions.Function2 v4_3 = this.b;
        int v5_2 = this.c;
        p19.startReplaceableGroup(733328855);
        androidx.compose.ui.unit.Density v8_4 = androidx.compose.ui.Alignment.Companion;
        androidx.compose.ui.unit.LayoutDirection v9_4 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v8_4.getTopStart(), 0, p19, 0);
        p19.startReplaceableGroup(-1323940314);
        androidx.compose.runtime.Composer v11_4 = ((androidx.compose.ui.unit.Density) p19.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        kotlin.jvm.functions.Function2 v12_5 = ((androidx.compose.ui.unit.LayoutDirection) p19.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        androidx.compose.ui.platform.ViewConfiguration v13_2 = ((androidx.compose.ui.platform.ViewConfiguration) p19.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.ui.node.ComposeUiNode$Companion v14 = androidx.compose.ui.node.ComposeUiNode.Companion;
        androidx.compose.runtime.Composer v15_0 = v14.getConstructor();
        int v3_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_2);
        if (p19.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        p19.startReusableNode();
        if (!p19.getInserting()) {
            p19.useNode();
        } else {
            p19.createNode(v15_0);
        }
        p19.disableReusing();
        androidx.compose.runtime.Composer v15_1 = androidx.compose.runtime.Updater.constructor-impl(p19);
        androidx.compose.runtime.Updater.set-impl(v15_1, v9_4, v14.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v15_1, v11_4, v14.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v15_1, v12_5, v14.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v15_1, v13_2, v14.getSetViewConfiguration());
        p19.enableReusing();
        v3_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p19)), p19, Integer.valueOf(0));
        p19.startReplaceableGroup(2058660585);
        Integer v2_8 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v2_1, com.yunke.helper.ui.newMain.material.components.MaterialOverlayKt$MaterialOverlay$4$2$1$1.a, p19, 54);
        p19.startReplaceableGroup(733328855);
        androidx.compose.runtime.SkippableUpdater v6_8 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v8_4.getTopStart(), 0, p19, 0);
        p19.startReplaceableGroup(-1323940314);
        androidx.compose.ui.unit.Density v8_3 = ((androidx.compose.ui.unit.Density) p19.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        androidx.compose.ui.unit.LayoutDirection v9_2 = ((androidx.compose.ui.unit.LayoutDirection) p19.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        androidx.compose.ui.platform.ViewConfiguration v10_2 = ((androidx.compose.ui.platform.ViewConfiguration) p19.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.runtime.Composer v11_0 = v14.getConstructor();
        Integer v2_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_8);
        if (p19.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        p19.startReusableNode();
        if (!p19.getInserting()) {
            p19.useNode();
        } else {
            p19.createNode(v11_0);
        }
        p19.disableReusing();
        androidx.compose.runtime.Composer v11_1 = androidx.compose.runtime.Updater.constructor-impl(p19);
        androidx.compose.runtime.Updater.set-impl(v11_1, v6_8, v14.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v11_1, v8_3, v14.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v11_1, v9_2, v14.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v11_1, v10_2, v14.getSetViewConfiguration());
        p19.enableReusing();
        v2_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p19)), p19, Integer.valueOf(0));
        p19.startReplaceableGroup(2058660585);
        v4_3.invoke(p19, Integer.valueOf(((v5_2 >> 18) & 14)));
        p19.endReplaceableGroup();
        p19.endNode();
        p19.endReplaceableGroup();
        p19.endReplaceableGroup();
        p19.endReplaceableGroup();
        p19.endNode();
        p19.endReplaceableGroup();
        p19.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
