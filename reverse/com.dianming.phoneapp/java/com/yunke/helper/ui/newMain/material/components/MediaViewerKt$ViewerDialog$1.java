package com.yunke.helper.ui.newMain.material.components;
final class MediaViewerKt$ViewerDialog$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function3 a;
    final synthetic int b;

    MediaViewerKt$ViewerDialog$1(kotlin.jvm.functions.Function3 p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p11, int p12)
    {
        if (((p12 & 11) == 2) && (p11.getSkipping())) {
            p11.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(562558705, p12, -1, "com.yunke.helper.ui.newMain.material.components.ViewerDialog.<anonymous> (MediaViewer.kt:120)");
            }
            androidx.compose.foundation.layout.BoxScopeInstance v12_8;
            androidx.compose.foundation.layout.BoxScopeInstance v12_7 = ((android.view.View) p11.consume(androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalView())).getParent();
            if (!(v12_7 instanceof androidx.compose.ui.window.DialogWindowProvider)) {
                v12_8 = 0;
            } else {
                v12_8 = ((androidx.compose.ui.window.DialogWindowProvider) v12_7);
            }
            androidx.compose.foundation.layout.BoxScopeInstance v12_9;
            if (v12_8 == null) {
                v12_9 = 0;
            } else {
                v12_9 = v12_8.getWindow();
            }
            androidx.compose.runtime.EffectsKt.SideEffect(new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ViewerDialog$1$1(v12_9), p11, 0);
            Integer v0_11 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$getViewerBlack$p(), 0, 2, 0);
            kotlin.jvm.functions.Function3 v1_3 = this.a;
            int v2_4 = ((this.b << 6) & 7168);
            p11.startReplaceableGroup(733328855);
            androidx.compose.runtime.SkippableUpdater v3_8 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, p11, 0);
            p11.startReplaceableGroup(-1323940314);
            androidx.compose.ui.unit.Density v4_4 = ((androidx.compose.ui.unit.Density) p11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v5_3 = ((androidx.compose.ui.unit.LayoutDirection) p11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v6_2 = ((androidx.compose.ui.platform.ViewConfiguration) p11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v7_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v8_1 = v7_1.getConstructor();
            Integer v0_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_11);
            if (p11.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p11.startReusableNode();
            if (!p11.getInserting()) {
                p11.useNode();
            } else {
                p11.createNode(v8_1);
            }
            p11.disableReusing();
            androidx.compose.runtime.Composer v8_2 = androidx.compose.runtime.Updater.constructor-impl(p11);
            androidx.compose.runtime.Updater.set-impl(v8_2, v3_8, v7_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_2, v4_4, v7_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_2, v5_3, v7_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_2, v6_2, v7_1.getSetViewConfiguration());
            p11.enableReusing();
            v0_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p11)), p11, Integer.valueOf(0));
            p11.startReplaceableGroup(2058660585);
            v1_3.invoke(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE, p11, Integer.valueOf((((v2_4 >> 6) & 112) | 6)));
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
}
