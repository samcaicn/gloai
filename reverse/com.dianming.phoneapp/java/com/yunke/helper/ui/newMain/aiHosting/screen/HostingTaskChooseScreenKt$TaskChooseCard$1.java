package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingTaskChooseScreenKt$TaskChooseCard$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic kotlin.jvm.functions.Function0 a;
    final synthetic int b;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskChooseUiModel c;
    final synthetic kotlin.jvm.functions.Function0 d;

    HostingTaskChooseScreenKt$TaskChooseCard$1(kotlin.jvm.functions.Function0 p1, int p2, com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskChooseUiModel p3, kotlin.jvm.functions.Function0 p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.layout.BoxScope p63, androidx.compose.runtime.Composer p64, int p65)
    {
        int v3_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p63, "$this$HostingCard");
        if ((p65 & 14) != 0) {
            v3_3 = p65;
        } else {
            int v3_2;
            if (!p64.changed(p63)) {
                v3_2 = 2;
            } else {
                v3_2 = 4;
            }
            v3_3 = (v3_2 | p65);
        }
        if (((v3_3 & 91) == 18) && (p64.getSkipping())) {
            p64.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-274039413, p65, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.TaskChooseCard.<anonymous> (HostingTaskChooseScreen.kt:171)");
            }
            p64.startReplaceableGroup(-1700220481);
            kotlin.jvm.functions.Function0 v2_10 = this.a;
            if (v2_10 != null) {
                com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt.access$SettingTag(v2_10, p63.align(androidx.compose.ui.Modifier.Companion, androidx.compose.ui.Alignment.Companion.getTopEnd()), p64, ((this.b >> 6) & 14), 0);
            }
            p64.endReplaceableGroup();
            boolean v1_16 = androidx.compose.ui.Alignment.Companion;
            kotlin.jvm.functions.Function0 v2_16 = v1_16.getCenterVertically();
            long v10_8 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v26 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v3_26 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v10_8, 0, 1, 0), v26.n(), v26.u6(), androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)), v26.u6());
            int v5_10 = this.c;
            int v6_7 = this.d;
            p64.startReplaceableGroup(693286680);
            int v16_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            kotlin.jvm.functions.Function0 v2_17 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v16_4.getStart(), v2_16, p64, 48);
            p64.startReplaceableGroup(-1323940314);
            int v13_11 = ((androidx.compose.ui.unit.Density) p64.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v14_10 = ((androidx.compose.ui.unit.LayoutDirection) p64.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v15_8 = ((androidx.compose.ui.platform.ViewConfiguration) p64.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v17_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.ui.Modifier$Companion v11_8 = v17_2.getConstructor();
            int v3_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_26);
            if (p64.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p64.startReusableNode();
            if (!p64.getInserting()) {
                p64.useNode();
            } else {
                p64.createNode(v11_8);
            }
            p64.disableReusing();
            androidx.compose.ui.Modifier$Companion v11_0 = androidx.compose.runtime.Updater.constructor-impl(p64);
            androidx.compose.runtime.Updater.set-impl(v11_0, v2_17, v17_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_0, v13_11, v17_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_0, v14_10, v17_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_0, v15_8, v17_2.getSetViewConfiguration());
            p64.enableReusing();
            v3_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p64)), p64, Integer.valueOf(0));
            p64.startReplaceableGroup(2058660585);
            androidx.compose.ui.Modifier$Companion v11_2 = v10_8;
            long v10_1 = androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v11_2, 1065353216, 0, 2, 0);
            p64.startReplaceableGroup(-483455358);
            int v12_4 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v16_4.getTop(), v1_16.getStart(), p64, 0);
            p64.startReplaceableGroup(-1323940314);
            int v13_4 = ((androidx.compose.ui.unit.Density) p64.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v14_3 = ((androidx.compose.ui.unit.LayoutDirection) p64.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v15_3 = ((androidx.compose.ui.platform.ViewConfiguration) p64.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v9_0 = v17_2.getConstructor();
            long v10_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v10_1);
            if (p64.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p64.startReusableNode();
            if (!p64.getInserting()) {
                p64.useNode();
            } else {
                p64.createNode(v9_0);
            }
            p64.disableReusing();
            int v9_1 = androidx.compose.runtime.Updater.constructor-impl(p64);
            androidx.compose.runtime.Updater.set-impl(v9_1, v12_4, v17_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_1, v13_4, v17_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_1, v14_3, v17_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_1, v15_3, v17_2.getSetViewConfiguration());
            p64.enableReusing();
            v10_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p64)), p64, Integer.valueOf(0));
            p64.startReplaceableGroup(2058660585);
            boolean v1_1 = v1_16.getCenterVertically();
            p64.startReplaceableGroup(693286680);
            boolean v1_2 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v16_4.getStart(), v1_1, p64, 48);
            p64.startReplaceableGroup(-1323940314);
            int v3_9 = ((androidx.compose.ui.unit.Density) p64.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_3 = ((androidx.compose.ui.unit.LayoutDirection) p64.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v8_10 = ((androidx.compose.ui.platform.ViewConfiguration) p64.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v9_3 = v17_2.getConstructor();
            long v10_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v11_2);
            if (p64.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p64.startReusableNode();
            if (!p64.getInserting()) {
                p64.useNode();
            } else {
                p64.createNode(v9_3);
            }
            p64.disableReusing();
            int v9_4 = androidx.compose.runtime.Updater.constructor-impl(p64);
            androidx.compose.runtime.Updater.set-impl(v9_4, v1_2, v17_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_4, v3_9, v17_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_4, v7_3, v17_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_4, v8_10, v17_2.getSetViewConfiguration());
            p64.enableReusing();
            v10_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p64)), p64, Integer.valueOf(0));
            p64.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskChooseUiModel v27 = v5_10;
            kotlin.jvm.functions.Function0 v28 = v6_7;
            com.yunke.helper.ui.newMain.aiHosting.components.HostingFuncIconKt.HostingFuncIcon-DzVHIIc(v5_10.i(), v26.y6(), 0, 0, p64, 48, 12);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v11_2, v26.z6()), p64, 6);
            com.yunke.helper.compose.theme.AppColors v29 = com.yunke.helper.compose.theme.AppColors.a;
            androidx.compose.ui.Modifier$Companion v31_1 = v11_2;
            androidx.compose.material3.TextKt.Text--4IGK_g(v27.k(), 0, v29.O3(), v26.v6(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getSemiBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), p64, 200064, 0, 65490);
            p64.endReplaceableGroup();
            p64.endNode();
            p64.endReplaceableGroup();
            p64.endReplaceableGroup();
            long v10_6 = v31_1;
            boolean v0_3 = v10_6;
            androidx.compose.material3.TextKt.Text--4IGK_g(v27.l(), androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v10_6, 0, v26.B6(), 0, 0, 13, 0), v29.O(), v26.s6(), 0, 0, 0, 0, 0, 0, v26.t6(), androidx.compose.ui.text.style.TextOverflow.Companion.getEllipsis-gIe3tQ8(), 0, 2, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), p64, 3504, 3126, 54256);
            p64.endReplaceableGroup();
            p64.endNode();
            p64.endReplaceableGroup();
            p64.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v0_3, v26.z6()), p64, 6);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt.access$ToggleAction(v27.m(), v28, 0, p64, 48, 4);
            p64.endReplaceableGroup();
            p64.endNode();
            p64.endReplaceableGroup();
            p64.endReplaceableGroup();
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
