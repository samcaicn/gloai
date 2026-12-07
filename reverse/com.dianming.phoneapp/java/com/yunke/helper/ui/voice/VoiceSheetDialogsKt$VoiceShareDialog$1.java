package com.yunke.helper.ui.voice;
final class VoiceSheetDialogsKt$VoiceShareDialog$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function0 a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic int c;
    final synthetic kotlin.jvm.functions.Function0 d;

    VoiceSheetDialogsKt$VoiceShareDialog$1(kotlin.jvm.functions.Function0 p1, kotlin.jvm.functions.Function0 p2, int p3, kotlin.jvm.functions.Function0 p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p13, int p14)
    {
        if (((p14 & 11) == 2) && (p13.getSkipping())) {
            p13.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-740699162, p14, -1, "com.yunke.helper.ui.voice.VoiceShareDialog.<anonymous> (VoiceSheetDialogs.kt:376)");
            }
            int v14_9 = this.a;
            kotlin.jvm.functions.Function0 v0_2 = this.b;
            int v1_2 = this.c;
            String v2_2 = this.d;
            p13.startReplaceableGroup(-483455358);
            String v4_4 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), p13, 0);
            p13.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function0 v5_8 = ((androidx.compose.ui.unit.Density) p13.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_3 = ((androidx.compose.ui.unit.LayoutDirection) p13.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v8_2 = ((androidx.compose.ui.platform.ViewConfiguration) p13.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v9 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v10_0 = v9.getConstructor();
            kotlin.jvm.functions.Function0 v3_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(androidx.compose.ui.Modifier.Companion);
            if (p13.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p13.startReusableNode();
            if (!p13.getInserting()) {
                p13.useNode();
            } else {
                p13.createNode(v10_0);
            }
            p13.disableReusing();
            androidx.compose.runtime.Composer v10_1 = androidx.compose.runtime.Updater.constructor-impl(p13);
            androidx.compose.runtime.Updater.set-impl(v10_1, v4_4, v9.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_1, v5_8, v9.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_1, v7_3, v9.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_1, v8_2, v9.getSetViewConfiguration());
            p13.enableReusing();
            v3_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p13)), p13, Integer.valueOf(0));
            p13.startReplaceableGroup(2058660585);
            p13.startReplaceableGroup(511388516);
            String v4_11 = (p13.changed(v14_9) | p13.changed(v0_2));
            kotlin.jvm.functions.Function0 v5_1 = p13.rememberedValue();
            if ((v4_11 != null) || (v5_1 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v5_1 = new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceShareDialog$1$1$1$1(v14_9, v0_2);
                p13.updateRememberedValue(v5_1);
            }
            p13.endReplaceableGroup();
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.access$VoiceActionRow(2131231950, "群发微信好友", ((kotlin.jvm.functions.Function0) v5_1), p13, 48);
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.access$RowDivider(p13, 0);
            p13.startReplaceableGroup(511388516);
            int v14_3 = (p13.changed(v2_2) | p13.changed(v0_2));
            kotlin.jvm.functions.Function0 v3_1 = p13.rememberedValue();
            if ((v14_3 != 0) || (v3_1 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v3_1 = new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceShareDialog$1$1$2$1(v2_2, v0_2);
                p13.updateRememberedValue(v3_1);
            }
            p13.endReplaceableGroup();
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.access$VoiceActionRow(2131231949, "群发微信群", ((kotlin.jvm.functions.Function0) v3_1), p13, 48);
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.access$SectionDivider(p13, 0);
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.access$CancelRow(v0_2, p13, ((v1_2 >> 6) & 14));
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
}
