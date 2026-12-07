package com.yunke.helper.ui.voice;
final class VoiceSheetDialogsKt$RemarkCardBody$3$1$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic androidx.compose.runtime.MutableState a;

    VoiceSheetDialogsKt$RemarkCardBody$3$1$2(androidx.compose.runtime.MutableState p1)
    {
        this.a = p1;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((kotlin.jvm.functions.Function2) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(kotlin.jvm.functions.Function2 p30, androidx.compose.runtime.Composer p31, int p32)
    {
        Integer v2_1;
        androidx.compose.runtime.Composer v1_0 = p31;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "innerField");
        if ((p32 & 14) != 0) {
            v2_1 = p32;
        } else {
            Integer v2_0;
            if (!p31.changedInstance(p30)) {
                v2_0 = 2;
            } else {
                v2_0 = 4;
            }
            v2_1 = (p32 | v2_0);
        }
        if (((v2_1 & 91) == 18) && (p31.getSkipping())) {
            p31.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1109170450, v2_1, -1, "com.yunke.helper.ui.voice.RemarkCardBody.<anonymous>.<anonymous>.<anonymous> (VoiceSheetDialogs.kt:279)");
            }
            long v3_11 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0);
            long v5_5 = this.a;
            p31.startReplaceableGroup(733328855);
            androidx.compose.runtime.SkippableUpdater v6_4 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, p31, 0);
            p31.startReplaceableGroup(-1323940314);
            int v8_5 = ((androidx.compose.ui.unit.Density) p31.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v9_4 = ((androidx.compose.ui.unit.LayoutDirection) p31.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v10_4 = ((androidx.compose.ui.platform.ViewConfiguration) p31.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v11 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v12_2 = v11.getConstructor();
            long v3_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_11);
            if (p31.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p31.startReusableNode();
            if (!p31.getInserting()) {
                p31.useNode();
            } else {
                p31.createNode(v12_2);
            }
            int v26;
            p31.disableReusing();
            int v12_3 = androidx.compose.runtime.Updater.constructor-impl(p31);
            androidx.compose.runtime.Updater.set-impl(v12_3, v6_4, v11.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_3, v8_5, v11.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_3, v9_4, v11.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_3, v10_4, v11.getSetViewConfiguration());
            p31.enableReusing();
            v3_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p31)), p31, Integer.valueOf(0));
            p31.startReplaceableGroup(2058660585);
            p31.startReplaceableGroup(-2136700485);
            if (com.yunke.helper.ui.voice.VoiceSheetDialogsKt.access$RemarkCardBody$lambda$6(v5_5).length() != 0) {
                v26 = v2_1;
            } else {
                v26 = v2_1;
                androidx.compose.material3.TextKt.Text--4IGK_g("请输入", 0, androidx.compose.ui.graphics.ColorKt.Color(4291611852), androidx.compose.ui.unit.TextUnitKt.getSp(15), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p31, 3462, 0, 131058);
                v1_0 = p31;
            }
            v1_0.endReplaceableGroup();
            p30.invoke(v1_0, Integer.valueOf((v26 & 14)));
            v1_0.endReplaceableGroup();
            v1_0.endNode();
            v1_0.endReplaceableGroup();
            v1_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
