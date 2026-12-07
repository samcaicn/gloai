package com.yunke.helper.ui.newMain.material.screen;
final class MaterialLibraryScreenKt$MaterialSearchBar$1$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic String a;
    final synthetic androidx.compose.ui.text.TextStyle b;

    MaterialLibraryScreenKt$MaterialSearchBar$1$2(String p1, androidx.compose.ui.text.TextStyle p2)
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

    public final void invoke(kotlin.jvm.functions.Function2 p36, androidx.compose.runtime.Composer p37, int p38)
    {
        Integer v3_1;
        androidx.compose.runtime.Composer v2_1 = p37;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "innerTextField");
        if ((p38 & 14) != 0) {
            v3_1 = p38;
        } else {
            Integer v3_0;
            if (!p37.changedInstance(p36)) {
                v3_0 = 2;
            } else {
                v3_0 = 4;
            }
            v3_1 = (p38 | v3_0);
        }
        if (((v3_1 & 91) == 18) && (p37.getSkipping())) {
            p37.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(569326077, v3_1, -1, "com.yunke.helper.ui.newMain.material.screen.MaterialSearchBar.<anonymous>.<anonymous> (MaterialLibraryScreen.kt:868)");
            }
            long v4_8 = this.a;
            androidx.compose.ui.text.TextStyle v5_2 = this.b;
            p37.startReplaceableGroup(733328855);
            androidx.compose.runtime.SkippableUpdater v7_2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, p37, 0);
            p37.startReplaceableGroup(-1323940314);
            int v9_5 = ((androidx.compose.ui.unit.Density) p37.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v10_5 = ((androidx.compose.ui.unit.LayoutDirection) p37.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v11_5 = ((androidx.compose.ui.platform.ViewConfiguration) p37.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v13_3 = v12_1.getConstructor();
            long v6_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(androidx.compose.ui.Modifier.Companion);
            if (p37.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p37.startReusableNode();
            if (!p37.getInserting()) {
                p37.useNode();
            } else {
                p37.createNode(v13_3);
            }
            int v27;
            p37.disableReusing();
            int v13_4 = androidx.compose.runtime.Updater.constructor-impl(p37);
            androidx.compose.runtime.Updater.set-impl(v13_4, v7_2, v12_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_4, v9_5, v12_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_4, v10_5, v12_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_4, v11_5, v12_1.getSetViewConfiguration());
            p37.enableReusing();
            v6_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p37)), p37, Integer.valueOf(0));
            p37.startReplaceableGroup(2058660585);
            p37.startReplaceableGroup(-804001481);
            if (v4_8.length() != 0) {
                v27 = v3_1;
            } else {
                v27 = v3_1;
                androidx.compose.material3.TextKt.Text--4IGK_g("搜索标题、正文、关键词、附件名", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, androidx.compose.ui.text.TextStyle.copy-CXVQc50$default(v5_2, com.yunke.helper.compose.theme.AppColors.a.X1(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194302, 0), p37, 6, 3072, 57342);
                v2_1 = p37;
            }
            v2_1.endReplaceableGroup();
            p36.invoke(v2_1, Integer.valueOf((v27 & 14)));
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
