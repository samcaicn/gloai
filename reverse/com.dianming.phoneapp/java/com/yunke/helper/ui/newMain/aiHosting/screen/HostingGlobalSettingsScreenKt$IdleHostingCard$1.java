package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingGlobalSettingsScreenKt$IdleHostingCard$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic int c;

    HostingGlobalSettingsScreenKt$IdleHostingCard$1(com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration p1, kotlin.jvm.functions.Function1 p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.layout.BoxScope p27, androidx.compose.runtime.Composer p28, int p29)
    {
        androidx.compose.runtime.Composer v8 = p28;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "$this$HostingCard");
        if (((p29 & 81) == 16) && (p28.getSkipping())) {
            p28.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(733821963, p29, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.IdleHostingCard.<anonymous> (HostingGlobalSettingsScreen.kt:327)");
            }
            int v9_3 = androidx.compose.ui.Modifier.Companion;
            int v1_7 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v2_5 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v9_3, v1_7.n(), 0, 2, 0);
            com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration v3_3 = this.a;
            kotlin.jvm.functions.Function1 v6_1 = this.b;
            p28.startReplaceableGroup(-483455358);
            int v7_7 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration v16_2 = androidx.compose.ui.Alignment.Companion;
            int v10_13 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v7_7.getTop(), v16_2.getStart(), p28, 0);
            p28.startReplaceableGroup(-1323940314);
            androidx.compose.foundation.layout.RowScopeInstance v13_4 = ((androidx.compose.ui.unit.Density) p28.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v14_8 = ((androidx.compose.ui.unit.LayoutDirection) p28.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v15_5 = ((androidx.compose.ui.platform.ViewConfiguration) p28.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            kotlin.jvm.functions.Function1 v17_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration[] v11_8 = v17_2.getConstructor();
            int v2_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_5);
            if (p28.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p28.startReusableNode();
            if (!p28.getInserting()) {
                p28.useNode();
            } else {
                p28.createNode(v11_8);
            }
            p28.disableReusing();
            com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration[] v11_9 = androidx.compose.runtime.Updater.constructor-impl(p28);
            androidx.compose.runtime.Updater.set-impl(v11_9, v10_13, v17_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_9, v13_4, v17_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_9, v14_8, v17_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_9, v15_5, v17_2.getSetViewConfiguration());
            p28.enableReusing();
            v2_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p28)), p28, Integer.valueOf(0));
            p28.startReplaceableGroup(2058660585);
            int v2_1 = 0;
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.access$SectionTitle("手机闲置以下时间后，自动启动托管", androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v9_3, 0, v1_7.P6(), 0, 0, 13, 0), p28, 54, 0);
            int v7_0 = v7_7.spacedBy-0680j_4(v1_7.l2());
            int v1_0 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v9_3, 0, 1, 0), 0, v1_7.q2(), 0, v1_7.P6(), 5, 0);
            p28.startReplaceableGroup(693286680);
            int v4_2 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v7_0, v16_2.getTop(), p28, 6);
            p28.startReplaceableGroup(-1323940314);
            int v5_4 = ((androidx.compose.ui.unit.Density) p28.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_3 = ((androidx.compose.ui.unit.LayoutDirection) p28.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v9_2 = ((androidx.compose.ui.platform.ViewConfiguration) p28.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v10_3 = v17_2.getConstructor();
            int v1_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_0);
            if (p28.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p28.startReusableNode();
            if (!p28.getInserting()) {
                p28.useNode();
            } else {
                p28.createNode(v10_3);
            }
            p28.disableReusing();
            int v10_4 = androidx.compose.runtime.Updater.constructor-impl(p28);
            androidx.compose.runtime.Updater.set-impl(v10_4, v4_2, v17_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_4, v5_4, v17_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_4, v7_3, v17_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_4, v9_2, v17_2.getSetViewConfiguration());
            p28.enableReusing();
            v1_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p28)), p28, Integer.valueOf(0));
            p28.startReplaceableGroup(2058660585);
            p28.startReplaceableGroup(265778911);
            com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration[] v11_5 = com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration.values();
            int v1_5 = v11_5.length;
            int v4_9 = 0;
            while (v4_9 < v1_5) {
                int v5_6 = v11_5[v4_9];
                int v7_4 = v1_5;
                int v1_8 = v5_6.b();
                int v9_4 = v2_1;
                if (v5_6 == v3_3) {
                    v2_1 = 1;
                }
                v8.startReplaceableGroup(511388516);
                int v10_7 = (v8.changed(v6_1) | v8.changed(v5_6));
                int v14_2 = v8.rememberedValue();
                if ((v10_7 != 0) || (v14_2 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v14_2 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$IdleHostingCard$1$1$1$1$1$1(v6_1, v5_6);
                    v8.updateRememberedValue(v14_2);
                }
                v8.endReplaceableGroup();
                int v14_5 = v9_4;
                int v15_2 = v4_9;
                com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration v16_1 = v3_3;
                kotlin.jvm.functions.Function1 v17_1 = v6_1;
                int v18_1 = v7_4;
                com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientChipKt.HostingGradientChip-3GLzNTs(v1_8, v2_1, ((kotlin.jvm.functions.Function0) v14_2), androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, androidx.compose.ui.Modifier.Companion, 1065353216, 0, 2, 0), 0, 0, 0, v8, 0, 112);
                v4_9 = (v15_2 + 1);
                v8 = p28;
                v2_1 = v14_5;
                v3_3 = v16_1;
                v6_1 = v17_1;
                v1_5 = v18_1;
            }
            p28.endReplaceableGroup();
            p28.endReplaceableGroup();
            p28.endNode();
            p28.endReplaceableGroup();
            p28.endReplaceableGroup();
            p28.endReplaceableGroup();
            p28.endNode();
            p28.endReplaceableGroup();
            p28.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((androidx.compose.foundation.layout.BoxScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
