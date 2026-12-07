package com.yunke.helper.ui.voice;
final class VoiceSheetDialogsKt$VoiceMoreDialog$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.voice.VoiceUiModel a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic kotlin.jvm.functions.Function0 c;
    final synthetic int d;
    final synthetic androidx.compose.runtime.MutableState e;

    VoiceSheetDialogsKt$VoiceMoreDialog$3(com.yunke.helper.ui.voice.VoiceUiModel p1, kotlin.jvm.functions.Function0 p2, kotlin.jvm.functions.Function0 p3, int p4, androidx.compose.runtime.MutableState p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p14, int p15)
    {
        if (((p15 & 11) == 2) && (p14.getSkipping())) {
            p14.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-453704509, p15, -1, "com.yunke.helper.ui.voice.VoiceMoreDialog.<anonymous> (VoiceSheetDialogs.kt:347)");
            }
            int v15_13 = this.a;
            kotlin.jvm.functions.Function0 v0_7 = this.b;
            kotlin.jvm.functions.Function0 v1_2 = this.c;
            int v2_1 = this.d;
            String v3_1 = this.e;
            p14.startReplaceableGroup(-483455358);
            int v5_2 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), p14, 0);
            p14.startReplaceableGroup(-1323940314);
            Integer v6_5 = ((androidx.compose.ui.unit.Density) p14.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v8_2 = ((androidx.compose.ui.unit.LayoutDirection) p14.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v9_2 = ((androidx.compose.ui.platform.ViewConfiguration) p14.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v10 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v11_0 = v10.getConstructor();
            kotlin.jvm.functions.Function0 v4_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(androidx.compose.ui.Modifier.Companion);
            if (p14.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p14.startReusableNode();
            if (!p14.getInserting()) {
                p14.useNode();
            } else {
                p14.createNode(v11_0);
            }
            p14.disableReusing();
            androidx.compose.runtime.Composer v11_1 = androidx.compose.runtime.Updater.constructor-impl(p14);
            androidx.compose.runtime.Updater.set-impl(v11_1, v5_2, v10.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_1, v6_5, v10.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_1, v8_2, v10.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_1, v9_2, v10.getSetViewConfiguration());
            p14.enableReusing();
            v4_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p14)), p14, Integer.valueOf(0));
            p14.startReplaceableGroup(2058660585);
            if (!v15_13.u()) {
                p14.startReplaceableGroup(-669100891);
                p14.startReplaceableGroup(511388516);
                int v15_1 = (p14.changed(v0_7) | p14.changed(v1_2));
                kotlin.jvm.functions.Function0 v4_1 = p14.rememberedValue();
                if ((v15_1 != 0) || (v4_1 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v4_1 = new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceMoreDialog$3$1$2$1(v0_7, v1_2);
                    p14.updateRememberedValue(v4_1);
                }
                p14.endReplaceableGroup();
                com.yunke.helper.ui.voice.VoiceSheetDialogsKt.access$VoiceActionRow(2131231952, "收藏", ((kotlin.jvm.functions.Function0) v4_1), p14, 48);
                p14.endReplaceableGroup();
            } else {
                p14.startReplaceableGroup(-669101065);
                p14.startReplaceableGroup(511388516);
                int v15_7 = (p14.changed(v0_7) | p14.changed(v1_2));
                kotlin.jvm.functions.Function0 v4_5 = p14.rememberedValue();
                if ((v15_7 != 0) || (v4_5 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v4_5 = new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceMoreDialog$3$1$1$1(v0_7, v1_2);
                    p14.updateRememberedValue(v4_5);
                }
                p14.endReplaceableGroup();
                com.yunke.helper.ui.voice.VoiceSheetDialogsKt.access$VoiceActionRow(2131231951, "取消收藏", ((kotlin.jvm.functions.Function0) v4_5), p14, 48);
                p14.endReplaceableGroup();
            }
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.access$RowDivider(p14, 0);
            p14.startReplaceableGroup(1157296644);
            int v15_12 = p14.changed(v3_1);
            kotlin.jvm.functions.Function0 v0_4 = p14.rememberedValue();
            if ((v15_12 != 0) || (v0_4 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v0_4 = new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceMoreDialog$3$1$3$1(v3_1);
                p14.updateRememberedValue(v0_4);
            }
            p14.endReplaceableGroup();
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.access$VoiceActionRow(2131231943, "删除", ((kotlin.jvm.functions.Function0) v0_4), p14, 48);
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.access$SectionDivider(p14, 0);
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.access$CancelRow(v1_2, p14, ((v2_1 >> 9) & 14));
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
}
