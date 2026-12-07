package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingEmployeeEditScreenKt$ModelCard$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic int c;

    HostingEmployeeEditScreenKt$ModelCard$1(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState p1, kotlin.jvm.functions.Function0 p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.layout.BoxScope p66, androidx.compose.runtime.Composer p67, int p68)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p66, "$this$HostingCard");
        if (((p68 & 81) == 16) && (p67.getSkipping())) {
            p67.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(2134275890, p68, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.ModelCard.<anonymous> (HostingEmployeeEditScreen.kt:748)");
            }
            String v1_5 = androidx.compose.ui.Modifier.Companion;
            int v26_0 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v2_20 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v1_5, v26_0.n(), 0, 2, 0), 0, v26_0.w(), 1, 0);
            long v3_24 = this.a;
            int v8_5 = this.b;
            int v9_2 = this.c;
            p67.startReplaceableGroup(-483455358);
            long v27_0 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Alignment$Companion v28 = androidx.compose.ui.Alignment.Companion;
            long v10_8 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v27_0.getTop(), v28.getStart(), p67, 0);
            p67.startReplaceableGroup(-1323940314);
            int v13_8 = ((androidx.compose.ui.unit.Density) p67.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v14_10 = ((androidx.compose.ui.unit.LayoutDirection) p67.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v15_5 = ((androidx.compose.ui.platform.ViewConfiguration) p67.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v29_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v4_12 = v29_1.getConstructor();
            int v2_25 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_20);
            if (p67.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p67.startReusableNode();
            if (!p67.getInserting()) {
                p67.useNode();
            } else {
                p67.createNode(v4_12);
            }
            long v3_6;
            p67.disableReusing();
            int v4_13 = androidx.compose.runtime.Updater.constructor-impl(p67);
            androidx.compose.runtime.Updater.set-impl(v4_13, v10_8, v29_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v4_13, v13_8, v29_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v4_13, v14_10, v29_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v4_13, v15_5, v29_1.getSetViewConfiguration());
            p67.enableReusing();
            v2_25.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p67)), p67, Integer.valueOf(0));
            p67.startReplaceableGroup(2058660585);
            androidx.compose.ui.text.PlatformTextStyle v30_0 = com.yunke.helper.compose.theme.AppColors.a;
            int v33_0 = v9_2;
            int v34_1 = v3_24;
            int v64_0 = v8_5;
            boolean v0_1 = v1_5;
            androidx.compose.material3.TextKt.Text--4IGK_g("大模型设置", 0, v30_0.O3(), v26_0.E(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), p67, 200070, 0, 65490);
            long v5_2 = p67;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_1, v26_0.R()), p67, 6);
            String v1_3 = v28.getCenterVertically();
            int v2_7 = androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_1, 0, 1, 0), v30_0.l0(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v26_0.E5()));
            p67.startReplaceableGroup(-1520770366);
            if (!v34_1.s()) {
                v3_6 = v0_1;
            } else {
                v3_6 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v0_1, v64_0, p67, ((v33_0 & 112) | 6));
            }
            p67.endReplaceableGroup();
            int v2_9 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(v2_7.then(v3_6), v26_0.S(), v26_0.T());
            p67.startReplaceableGroup(693286680);
            String v1_6 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v27_0.getStart(), v1_3, p67, 48);
            p67.startReplaceableGroup(-1323940314);
            long v3_15 = ((androidx.compose.ui.unit.Density) p67.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v4_8 = ((androidx.compose.ui.unit.LayoutDirection) p67.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.text.TextStyle v6_6 = ((androidx.compose.ui.platform.ViewConfiguration) p67.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v7_1 = v29_1.getConstructor();
            int v2_11 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_9);
            if (p67.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p67.startReusableNode();
            if (!p67.getInserting()) {
                p67.useNode();
            } else {
                p67.createNode(v7_1);
            }
            String v1_18;
            int v13_3;
            p67.disableReusing();
            int v7_2 = androidx.compose.runtime.Updater.constructor-impl(p67);
            androidx.compose.runtime.Updater.set-impl(v7_2, v1_6, v29_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_2, v3_15, v29_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_2, v4_8, v29_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_2, v6_6, v29_1.getSetViewConfiguration());
            p67.enableReusing();
            v2_11.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v5_2)), v5_2, Integer.valueOf(0));
            p67.startReplaceableGroup(2058660585);
            if (v34_1.v().h().length() <= 0) {
                p67.startReplaceableGroup(1943840243);
                v13_3 = 0;
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131232364, p67, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v0_1, v26_0.P()), 0, 0, 0, 0, p67, 440, 120);
                v1_18 = p67;
                p67.endReplaceableGroup();
            } else {
                p67.startReplaceableGroup(1943839976);
                com.yunke.helper.ui.newMain.aiHosting.components.HostingFuncIconKt.HostingFuncIcon-DzVHIIc(v34_1.v().h(), v26_0.P(), 0, 2131232364, p67, 48, 4);
                p67.endReplaceableGroup();
                v1_18 = p67;
                v13_3 = 0;
            }
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v0_1, v26_0.Q()), v1_18, 6);
            int v2_21 = v34_1.v().i();
            if (kotlin.text.StringsKt.isBlank(v2_21)) {
                v2_21 = "请选择大模型";
            }
            long v3_26;
            if (!kotlin.text.StringsKt.isBlank(v34_1.v().i())) {
                v3_26 = v30_0.O3();
            } else {
                v3_26 = v30_0.f();
            }
            androidx.compose.runtime.Composer v22_2 = v1_18;
            boolean v0_3 = v13_3;
            androidx.compose.material3.TextKt.Text--4IGK_g(v2_21, androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v0_1, 1065353216, 0, 2, 0), v3_26, v26_0.F(), 0, 0, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextOverflow.Companion.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(v13_3), 0, 0, 0, 3932159, 0), v22_2, 3072, 3120, 55280);
            v22_2.startReplaceableGroup(-1520768462);
            if (v34_1.s()) {
                androidx.compose.material3.TextKt.Text--4IGK_g("更换", 0, v30_0.g(), v26_0.M(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(v0_3), 0, 0, 0, 3932159, 0), p67, 3462, 0, 65522);
            }
            p67.endReplaceableGroup();
            p67.endReplaceableGroup();
            p67.endNode();
            p67.endReplaceableGroup();
            p67.endReplaceableGroup();
            p67.endReplaceableGroup();
            p67.endNode();
            p67.endReplaceableGroup();
            p67.endReplaceableGroup();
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
