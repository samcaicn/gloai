package com.yunke.helper.ui.newMain.material.screen;
final class MaterialEditScreenKt$EditTextField$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic String a;
    final synthetic androidx.compose.ui.text.TextStyle b;
    final synthetic String c;
    final synthetic int d;

    MaterialEditScreenKt$EditTextField$1(String p1, androidx.compose.ui.text.TextStyle p2, String p3, int p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((kotlin.jvm.functions.Function2) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(kotlin.jvm.functions.Function2 p41, androidx.compose.runtime.Composer p42, int p43)
    {
        Integer v3_1;
        androidx.compose.runtime.Composer v2_1 = p42;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p41, "innerTextField");
        if ((p43 & 14) != 0) {
            v3_1 = p43;
        } else {
            Integer v3_0;
            if (!p42.changedInstance(p41)) {
                v3_0 = 2;
            } else {
                v3_0 = 4;
            }
            v3_1 = (p43 | v3_0);
        }
        if (((v3_1 & 91) == 18) && (p42.getSkipping())) {
            p42.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(547949080, v3_1, -1, "com.yunke.helper.ui.newMain.material.screen.EditTextField.<anonymous> (MaterialEditScreen.kt:681)");
            }
            long v4_16 = androidx.compose.ui.Alignment.Companion.getCenterStart();
            long v6_5 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v5_7 = com.yunke.helper.compose.theme.AppColors.a;
            long v6_7 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v6_5.da())), v5_7.L1(), 0, 2, 0), v6_5.ba(), v6_5.ca());
            String v7_4 = this.a;
            int v8_5 = this.b;
            int v9_4 = this.c;
            int v10_2 = this.d;
            p42.startReplaceableGroup(733328855);
            long v4_17 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v4_16, 0, p42, 6);
            p42.startReplaceableGroup(-1323940314);
            int v13_7 = ((androidx.compose.ui.unit.Density) p42.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v14_5 = ((androidx.compose.ui.unit.LayoutDirection) p42.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v15_5 = ((androidx.compose.ui.platform.ViewConfiguration) p42.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v16_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v11_8 = v16_1.getConstructor();
            long v6_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_7);
            if (p42.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p42.startReusableNode();
            if (!p42.getInserting()) {
                p42.useNode();
            } else {
                p42.createNode(v11_8);
            }
            int v27_0;
            p42.disableReusing();
            long v11_0 = androidx.compose.runtime.Updater.constructor-impl(p42);
            androidx.compose.runtime.Updater.set-impl(v11_0, v4_17, v16_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_0, v13_7, v16_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_0, v14_5, v16_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_0, v15_5, v16_1.getSetViewConfiguration());
            p42.enableReusing();
            v6_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p42)), p42, Integer.valueOf(0));
            p42.startReplaceableGroup(2058660585);
            p42.startReplaceableGroup(867725224);
            if (v7_4.length() != 0) {
                v27_0 = v3_1;
            } else {
                v27_0 = v3_1;
                androidx.compose.material3.TextKt.Text--4IGK_g(v9_4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, androidx.compose.ui.text.TextStyle.copy-CXVQc50$default(v8_5, v5_7.M1(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194302, 0), p42, ((v10_2 >> 6) & 14), 3072, 57342);
                v2_1 = p42;
            }
            v2_1.endReplaceableGroup();
            p41.invoke(v2_1, Integer.valueOf((v27_0 & 14)));
            v2_1.endReplaceableGroup();
            v2_1.endNode();
            v2_1.endReplaceableGroup();
            v2_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
