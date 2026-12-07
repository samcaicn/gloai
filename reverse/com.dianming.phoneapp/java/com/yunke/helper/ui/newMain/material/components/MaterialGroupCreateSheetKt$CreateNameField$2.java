package com.yunke.helper.ui.newMain.material.components;
final class MaterialGroupCreateSheetKt$CreateNameField$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic String a;
    final synthetic androidx.compose.ui.text.TextStyle b;

    MaterialGroupCreateSheetKt$CreateNameField$2(String p1, androidx.compose.ui.text.TextStyle p2)
    {
        this.a = p1;
        this.b = p2;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((kotlin.jvm.functions.Function2) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(kotlin.jvm.functions.Function2 p39, androidx.compose.runtime.Composer p40, int p41)
    {
        Integer v3_1;
        androidx.compose.runtime.Composer v2_1 = p40;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p39, "innerTextField");
        if ((p41 & 14) != 0) {
            v3_1 = p41;
        } else {
            Integer v3_0;
            if (!p40.changedInstance(p39)) {
                v3_0 = 2;
            } else {
                v3_0 = 4;
            }
            v3_1 = (p41 | v3_0);
        }
        if (((v3_1 & 91) == 18) && (p40.getSkipping())) {
            p40.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1594044146, v3_1, -1, "com.yunke.helper.ui.newMain.material.components.CreateNameField.<anonymous> (MaterialGroupCreateSheet.kt:102)");
            }
            long v4_15 = androidx.compose.ui.Alignment.Companion.getCenterStart();
            long v6_4 = com.yunke.helper.compose.theme.AppDimensions.a;
            com.yunke.helper.compose.theme.AppColors v5_4 = com.yunke.helper.compose.theme.AppColors.a;
            long v6_6 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v6_4.da())), v5_4.L1(), 0, 2, 0), v6_4.ba(), v6_4.ca());
            String v7_4 = this.a;
            int v8_5 = this.b;
            p40.startReplaceableGroup(733328855);
            long v4_16 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v4_15, 0, p40, 6);
            p40.startReplaceableGroup(-1323940314);
            int v9_10 = ((androidx.compose.ui.unit.Density) p40.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v11_6 = ((androidx.compose.ui.unit.LayoutDirection) p40.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v12_3 = ((androidx.compose.ui.platform.ViewConfiguration) p40.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v13_4 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v14_4 = v13_4.getConstructor();
            long v6_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_6);
            if (p40.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p40.startReusableNode();
            if (!p40.getInserting()) {
                p40.useNode();
            } else {
                p40.createNode(v14_4);
            }
            int v27_0;
            p40.disableReusing();
            int v14_0 = androidx.compose.runtime.Updater.constructor-impl(p40);
            androidx.compose.runtime.Updater.set-impl(v14_0, v4_16, v13_4.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_0, v9_10, v13_4.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_0, v11_6, v13_4.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_0, v12_3, v13_4.getSetViewConfiguration());
            p40.enableReusing();
            v6_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p40)), p40, Integer.valueOf(0));
            p40.startReplaceableGroup(2058660585);
            p40.startReplaceableGroup(-1329708051);
            if (v7_4.length() != 0) {
                v27_0 = v3_1;
            } else {
                v27_0 = v3_1;
                androidx.compose.material3.TextKt.Text--4IGK_g("请输入分组名称", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, androidx.compose.ui.text.TextStyle.copy-CXVQc50$default(v8_5, v5_4.M1(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194302, 0), p40, 6, 3072, 57342);
                v2_1 = p40;
            }
            v2_1.endReplaceableGroup();
            p39.invoke(v2_1, Integer.valueOf((v27_0 & 14)));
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
