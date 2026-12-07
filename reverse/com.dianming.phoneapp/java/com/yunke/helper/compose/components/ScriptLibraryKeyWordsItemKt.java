package com.yunke.helper.compose.components;
public final class ScriptLibraryKeyWordsItemKt {

    private static final void ScriptLibraryKeyItem(androidx.compose.runtime.Composer p9, int p10)
    {
        androidx.compose.runtime.ScopeUpdateScope v9_2 = p9.startRestartGroup(-357113868);
        if ((p10 == 0) && (v9_2.getSkipping())) {
            v9_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-357113868, p10, -1, "com.yunke.helper.compose.components.ScriptLibraryKeyItem (ScriptLibraryKeyWordsItem.kt:30)");
            }
            boolean v0_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(com.yunke.helper.compose.theme.AppDimensions.a.rf());
            v9_2.startReplaceableGroup(693286680);
            boolean v0_5 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v0_4, androidx.compose.ui.Alignment.Companion.getTop(), v9_2, 6);
            v9_2.startReplaceableGroup(-1323940314);
            Integer v2_6 = ((androidx.compose.ui.unit.Density) v9_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v4_2 = ((androidx.compose.ui.unit.LayoutDirection) v9_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v5_2 = ((androidx.compose.ui.platform.ViewConfiguration) v9_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v6 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v7_0 = v6.getConstructor();
            kotlin.jvm.functions.Function3 v1_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(androidx.compose.ui.Modifier.Companion);
            if (v9_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_2.startReusableNode();
            if (!v9_2.getInserting()) {
                v9_2.useNode();
            } else {
                v9_2.createNode(v7_0);
            }
            v9_2.disableReusing();
            androidx.compose.runtime.Composer v7_1 = androidx.compose.runtime.Updater.constructor-impl(v9_2);
            androidx.compose.runtime.Updater.set-impl(v7_1, v0_5, v6.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_1, v2_6, v6.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_1, v4_2, v6.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_1, v5_2, v6.getSetViewConfiguration());
            v9_2.enableReusing();
            v1_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_2)), v9_2, Integer.valueOf(0));
            v9_2.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.components.ScriptLibraryKeyWordsItemKt.ScriptLibraryKeyWordsItem("你好", v9_2, 6);
            com.yunke.helper.compose.components.ScriptLibraryKeyWordsItemKt.ScriptLibraryKeyWordsItem("哈哈", v9_2, 6);
            v9_2.endReplaceableGroup();
            v9_2.endNode();
            v9_2.endReplaceableGroup();
            v9_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v9_1 = v9_2.endRestartGroup();
        if (v9_1 != null) {
            v9_1.updateScope(new com.yunke.helper.compose.components.ScriptLibraryKeyWordsItemKt$a(p10));
            return;
        } else {
            return;
        }
    }

    public static final void ScriptLibraryKeyWordsItem(String p25, androidx.compose.runtime.Composer p26, int p27)
    {
        int v3_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "text");
        com.yunke.helper.compose.components.ScriptLibraryKeyWordsItemKt$b v2_2 = p26.startRestartGroup(-598112622);
        if ((p27 & 14) != 0) {
            v3_0 = p27;
        } else {
            int v3_2;
            if (!v2_2.changed(p25)) {
                v3_2 = 2;
            } else {
                v3_2 = 4;
            }
            v3_0 = (p27 | v3_2);
        }
        if (((v3_0 & 11) == 2) && (v2_2.getSkipping())) {
            v2_2.skipToGroupEnd();
            androidx.compose.runtime.Composer v21 = v2_2;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-598112622, v3_0, -1, "com.yunke.helper.compose.components.ScriptLibraryKeyWordsItem (ScriptLibraryKeyWordsItem.kt:17)");
            }
            long v4_3 = com.yunke.helper.compose.theme.AppColors.a;
            int v7_0 = com.yunke.helper.compose.theme.AppDimensions.a;
            v21 = v2_2;
            androidx.compose.material3.TextKt.Text--4IGK_g(p25, androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.ui.Modifier.Companion, v4_3.P3(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v7_0.Se())), v7_0.Se(), v7_0.uf()), v4_3.B3(), v7_0.wg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v21, ((v3_0 & 14) | 3456), 0, 131056);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v1_6 = v21.endRestartGroup();
        if (v1_6 != null) {
            v1_6.updateScope(new com.yunke.helper.compose.components.ScriptLibraryKeyWordsItemKt$b(p25, p27));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$ScriptLibraryKeyItem(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.compose.components.ScriptLibraryKeyWordsItemKt.ScriptLibraryKeyItem(p0, p1);
        return;
    }
}
