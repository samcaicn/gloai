package com.yunke.helper.ui.voice;
final class VoiceSheetDialogsKt$VoiceBottomSheet$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function2 a;
    final synthetic int b;

    VoiceSheetDialogsKt$VoiceBottomSheet$1(kotlin.jvm.functions.Function2 p1, int p2)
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

    public final void invoke(androidx.compose.runtime.Composer p25, int p26)
    {
        if (((p26 & 11) == 2) && (p25.getSkipping())) {
            p25.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(9240396, p26, -1, "com.yunke.helper.ui.voice.VoiceBottomSheet.<anonymous> (VoiceSheetDialogs.kt:60)");
            }
            Integer v2_3 = androidx.compose.ui.Alignment.Companion;
            int v3_3 = v2_3.getBottomCenter();
            Integer v5_15 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.ui.unit.LayoutDirection v6_9 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v5_15, 0, 0, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)), 7, 0), 0, 1, 0);
            kotlin.jvm.functions.Function2 v10_1 = this.a;
            int v11_1 = this.b;
            p25.startReplaceableGroup(733328855);
            int v3_5 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v3_3, 0, p25, 6);
            p25.startReplaceableGroup(-1323940314);
            androidx.compose.ui.unit.Density v15_2 = ((androidx.compose.ui.unit.Density) p25.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v13_5 = ((androidx.compose.ui.unit.LayoutDirection) p25.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v14_3 = ((androidx.compose.ui.platform.ViewConfiguration) p25.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v17 = androidx.compose.ui.node.ComposeUiNode.Companion;
            kotlin.jvm.functions.Function3 v4_6 = v17.getConstructor();
            androidx.compose.ui.unit.LayoutDirection v6_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_9);
            if (p25.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p25.startReusableNode();
            if (!p25.getInserting()) {
                p25.useNode();
            } else {
                p25.createNode(v4_6);
            }
            p25.disableReusing();
            kotlin.jvm.functions.Function3 v4_7 = androidx.compose.runtime.Updater.constructor-impl(p25);
            androidx.compose.runtime.Updater.set-impl(v4_7, v3_5, v17.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v4_7, v15_2, v17.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v4_7, v13_5, v17.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v4_7, v14_3, v17.getSetViewConfiguration());
            p25.enableReusing();
            v6_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p25)), p25, Integer.valueOf(0));
            p25.startReplaceableGroup(2058660585);
            kotlin.jvm.functions.Function3 v4_3 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.WindowInsetsPadding_androidKt.navigationBarsPadding(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v5_15, 0, 1, 0)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)), 0, 2, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 11)))), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), 0, 2, 0);
            p25.startReplaceableGroup(-483455358);
            Integer v2_1 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v2_3.getStart(), p25, 0);
            p25.startReplaceableGroup(-1323940314);
            Integer v5_12 = ((androidx.compose.ui.unit.Density) p25.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v6_4 = ((androidx.compose.ui.unit.LayoutDirection) p25.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v7_3 = ((androidx.compose.ui.platform.ViewConfiguration) p25.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v8_0 = v17.getConstructor();
            kotlin.jvm.functions.Function3 v4_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_3);
            if (p25.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p25.startReusableNode();
            if (!p25.getInserting()) {
                p25.useNode();
            } else {
                p25.createNode(v8_0);
            }
            p25.disableReusing();
            androidx.compose.runtime.Composer v8_1 = androidx.compose.runtime.Updater.constructor-impl(p25);
            androidx.compose.runtime.Updater.set-impl(v8_1, v2_1, v17.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_1, v5_12, v17.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_1, v6_4, v17.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_1, v7_3, v17.getSetViewConfiguration());
            p25.enableReusing();
            v4_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p25)), p25, Integer.valueOf(0));
            p25.startReplaceableGroup(2058660585);
            v10_1.invoke(p25, Integer.valueOf(((v11_1 >> 3) & 14)));
            p25.endReplaceableGroup();
            p25.endNode();
            p25.endReplaceableGroup();
            p25.endReplaceableGroup();
            p25.endReplaceableGroup();
            p25.endNode();
            p25.endReplaceableGroup();
            p25.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
