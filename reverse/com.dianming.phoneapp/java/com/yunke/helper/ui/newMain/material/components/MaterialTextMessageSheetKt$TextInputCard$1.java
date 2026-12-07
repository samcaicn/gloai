package com.yunke.helper.ui.newMain.material.components;
final class MaterialTextMessageSheetKt$TextInputCard$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic androidx.compose.ui.Modifier a;
    final synthetic androidx.compose.foundation.shape.RoundedCornerShape b;
    final synthetic String c;
    final synthetic androidx.compose.ui.text.TextStyle d;

    MaterialTextMessageSheetKt$TextInputCard$1(androidx.compose.ui.Modifier p1, androidx.compose.foundation.shape.RoundedCornerShape p2, String p3, androidx.compose.ui.text.TextStyle p4)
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

    public final void invoke(kotlin.jvm.functions.Function2 p52, androidx.compose.runtime.Composer p53, int p54)
    {
        androidx.compose.runtime.SkippableUpdater v3_1;
        androidx.compose.runtime.Composer v2_1 = p53;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p52, "innerTextField");
        if ((p54 & 14) != 0) {
            v3_1 = p54;
        } else {
            androidx.compose.runtime.SkippableUpdater v3_0;
            if (!p53.changedInstance(p52)) {
                v3_0 = 2;
            } else {
                v3_0 = 4;
            }
            v3_1 = (p54 | v3_0);
        }
        if (((v3_1 & 91) == 18) && (p53.getSkipping())) {
            p53.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1538221869, v3_1, -1, "com.yunke.helper.ui.newMain.material.components.TextInputCard.<anonymous> (MaterialTextMessageSheet.kt:106)");
            }
            androidx.compose.ui.unit.Density v4_13 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v18_2 = com.yunke.helper.compose.theme.AppColors.a;
            androidx.compose.ui.unit.Density v4_15 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(this.a, 0, 1, 0), v4_13.kb(), this.b, 0, v18_2.U1(), v18_2.U1(), 4, 0), this.b), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), 0, 2, 0), v4_13.Bd()), v4_13.Cd(), v4_13.Dd());
            kotlin.jvm.functions.Function2 v8_11 = this.c;
            int v9_7 = this.d;
            p53.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v49 = androidx.compose.ui.Alignment.Companion;
            int v11_6 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v49.getTopStart(), 0, p53, 0);
            p53.startReplaceableGroup(-1323940314);
            int v14_7 = ((androidx.compose.ui.unit.Density) p53.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v15_6 = ((androidx.compose.ui.unit.LayoutDirection) p53.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.unit.LayoutDirection v5_13 = ((androidx.compose.ui.platform.ViewConfiguration) p53.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v50 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.ui.platform.ViewConfiguration v6_13 = v50.getConstructor();
            androidx.compose.ui.unit.Density v4_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_15);
            if (p53.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p53.startReusableNode();
            if (!p53.getInserting()) {
                p53.useNode();
            } else {
                p53.createNode(v6_13);
            }
            kotlin.jvm.functions.Function2 v1_1;
            androidx.compose.ui.Modifier v28_0;
            boolean v0_1;
            p53.disableReusing();
            androidx.compose.ui.platform.ViewConfiguration v6_0 = androidx.compose.runtime.Updater.constructor-impl(p53);
            androidx.compose.runtime.Updater.set-impl(v6_0, v11_6, v50.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_0, v14_7, v50.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_0, v15_6, v50.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_0, v5_13, v50.getSetViewConfiguration());
            p53.enableReusing();
            v4_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p53)), p53, Integer.valueOf(0));
            p53.startReplaceableGroup(2058660585);
            p53.startReplaceableGroup(438020713);
            if (v8_11.length() != 0) {
                v28_0 = v3_1;
                v0_1 = 0;
                v1_1 = 1;
            } else {
                v28_0 = v3_1;
                int v30 = -1323940314;
                int v32 = 733328855;
                v1_1 = 1;
                v0_1 = 0;
                androidx.compose.material3.TextKt.Text--4IGK_g("请输入文本内容", androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(androidx.compose.ui.Modifier.Companion, v49.getTopStart()), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, androidx.compose.ui.text.TextStyle.copy-CXVQc50$default(v9_7, v18_2.M1(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194302, 0), p53, 6, 0, 65532);
                v2_1 = p53;
            }
            v2_1.endReplaceableGroup();
            kotlin.jvm.functions.Function2 v1_2 = androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(androidx.compose.ui.Modifier.Companion, v0_1, v1_1, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v2_1, 0, v1_1), 0, 0, 0, 14, 0);
            v2_1.startReplaceableGroup(733328855);
            androidx.compose.runtime.SkippableUpdater v3_5 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v49.getTopStart(), 0, v2_1, 0);
            v2_1.startReplaceableGroup(-1323940314);
            androidx.compose.ui.unit.Density v4_10 = ((androidx.compose.ui.unit.Density) v2_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v5_8 = ((androidx.compose.ui.unit.LayoutDirection) v2_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v6_10 = ((androidx.compose.ui.platform.ViewConfiguration) v2_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v7_7 = v50.getConstructor();
            kotlin.jvm.functions.Function2 v1_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_2);
            if (v2_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v2_1.startReusableNode();
            if (!v2_1.getInserting()) {
                v2_1.useNode();
            } else {
                v2_1.createNode(v7_7);
            }
            v2_1.disableReusing();
            androidx.compose.runtime.Composer v7_8 = androidx.compose.runtime.Updater.constructor-impl(v2_1);
            androidx.compose.runtime.Updater.set-impl(v7_8, v3_5, v50.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_8, v4_10, v50.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_8, v5_8, v50.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_8, v6_10, v50.getSetViewConfiguration());
            v2_1.enableReusing();
            v1_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v2_1)), v2_1, Integer.valueOf(0));
            v2_1.startReplaceableGroup(2058660585);
            p52.invoke(v2_1, Integer.valueOf((v28_0 & 14)));
            v2_1.endReplaceableGroup();
            v2_1.endNode();
            v2_1.endReplaceableGroup();
            v2_1.endReplaceableGroup();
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
