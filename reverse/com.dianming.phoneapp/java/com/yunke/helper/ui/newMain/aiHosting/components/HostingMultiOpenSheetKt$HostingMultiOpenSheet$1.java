package com.yunke.helper.ui.newMain.aiHosting.components;
final class HostingMultiOpenSheetKt$HostingMultiOpenSheet$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function0 a;
    final synthetic int b;
    final synthetic boolean c;
    final synthetic java.util.List d;
    final synthetic kotlin.jvm.functions.Function2 e;
    final synthetic kotlin.jvm.functions.Function0 f;
    final synthetic kotlin.jvm.functions.Function0 g;

    HostingMultiOpenSheetKt$HostingMultiOpenSheet$1(kotlin.jvm.functions.Function0 p1, int p2, boolean p3, java.util.List p4, kotlin.jvm.functions.Function2 p5, kotlin.jvm.functions.Function0 p6, kotlin.jvm.functions.Function0 p7)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p69, int p70)
    {
        if (((p70 & 11) == 2) && (p69.getSkipping())) {
            p69.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1701854145, p70, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheet.<anonymous> (HostingMultiOpenSheet.kt:73)");
            }
            int v11_0 = androidx.compose.ui.Modifier.Companion;
            kotlin.jvm.functions.Function0 v1_7 = androidx.compose.foundation.layout.SizeKt.heightIn-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v11_0, 0, 1, 0), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) (((android.content.res.Configuration) p69.consume(androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalConfiguration())).screenHeightDp - 90))), 1, 0);
            androidx.compose.foundation.layout.BoxScopeInstance v2_31 = this.a;
            androidx.compose.ui.Modifier v3_8 = this.b;
            int v4_10 = this.c;
            androidx.compose.runtime.Composer v5_10 = this.d;
            int v6_10 = this.e;
            int v7_12 = this.f;
            kotlin.jvm.functions.Function0 v9_5 = this.g;
            p69.startReplaceableGroup(733328855);
            int v16_0 = androidx.compose.ui.Alignment.Companion;
            kotlin.jvm.functions.Function0 v10_15 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v16_0.getTopStart(), 0, p69, 0);
            int v18_1 = v2_31;
            p69.startReplaceableGroup(-1323940314);
            int v12_15 = ((androidx.compose.ui.unit.Density) p69.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v14_7 = ((androidx.compose.ui.unit.LayoutDirection) p69.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v15_5 = ((androidx.compose.ui.platform.ViewConfiguration) p69.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v22_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.foundation.layout.BoxScopeInstance v2_54 = v22_1.getConstructor();
            kotlin.jvm.functions.Function0 v1_41 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_7);
            if (p69.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p69.startReusableNode();
            if (!p69.getInserting()) {
                p69.useNode();
            } else {
                p69.createNode(v2_54);
            }
            p69.disableReusing();
            androidx.compose.foundation.layout.BoxScopeInstance v2_55 = androidx.compose.runtime.Updater.constructor-impl(p69);
            androidx.compose.runtime.Updater.set-impl(v2_55, v10_15, v22_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v2_55, v12_15, v22_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v2_55, v14_7, v22_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v2_55, v15_5, v22_1.getSetViewConfiguration());
            p69.enableReusing();
            v1_41.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p69)), p69, Integer.valueOf(0));
            p69.startReplaceableGroup(2058660585);
            int v14_0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            kotlin.jvm.functions.Function0 v1_0 = v14_0.matchParentSize(v11_0);
            p69.startReplaceableGroup(-483455358);
            int v15_0 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.foundation.layout.BoxScopeInstance v2_4 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v15_0.getTop(), v16_0.getStart(), p69, 0);
            p69.startReplaceableGroup(-1323940314);
            int v12_4 = ((androidx.compose.ui.unit.Density) p69.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function0 v10_5 = ((androidx.compose.ui.unit.LayoutDirection) p69.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v13_3 = ((androidx.compose.ui.platform.ViewConfiguration) p69.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            boolean v0_1 = v22_1.getConstructor();
            kotlin.jvm.functions.Function0 v1_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_0);
            if (p69.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p69.startReusableNode();
            if (!p69.getInserting()) {
                p69.useNode();
            } else {
                p69.createNode(v0_1);
            }
            p69.disableReusing();
            boolean v0_2 = androidx.compose.runtime.Updater.constructor-impl(p69);
            int v27_2 = v3_8;
            androidx.compose.runtime.Updater.set-impl(v0_2, v2_4, v22_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v0_2, v12_4, v22_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v0_2, v10_5, v22_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v0_2, v13_3, v22_1.getSetViewConfiguration());
            p69.enableReusing();
            v1_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p69)), p69, Integer.valueOf(0));
            p69.startReplaceableGroup(2058660585);
            androidx.compose.runtime.Composer$Companion v28_0 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE;
            androidx.compose.foundation.layout.BoxScopeInstance v34 = v14_0;
            kotlin.jvm.functions.Function0 v36 = v18_1;
            kotlin.jvm.functions.Function0 v35 = v9_5;
            androidx.compose.ui.text.TextStyle v37_0 = v5_10;
            int v23_0 = v4_10;
            long v38_0 = v6_10;
            int v18_0 = v7_12;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131230866, p69, 0), 0, androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v11_0, 0, 1, 0), 0, androidx.compose.ui.layout.ContentScale.Companion.getFillWidth(), 0, 0, p69, 25016, 104);
            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.ColumnScope.weight$default(v28_0, androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v11_0, 0, 1, 0), 1065353216, 0, 2, 0), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), 0, 2, 0), p69, 0);
            p69.endReplaceableGroup();
            p69.endNode();
            p69.endReplaceableGroup();
            p69.endReplaceableGroup();
            androidx.compose.ui.Modifier v3_4 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v11_0, 0, 1, 0);
            p69.startReplaceableGroup(-483455358);
            boolean v0_13 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v15_0.getTop(), v16_0.getStart(), p69, 0);
            p69.startReplaceableGroup(-1323940314);
            androidx.compose.foundation.layout.BoxScopeInstance v2_19 = ((androidx.compose.ui.unit.Density) p69.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v4_4 = ((androidx.compose.ui.unit.LayoutDirection) p69.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.runtime.Composer v5_4 = ((androidx.compose.ui.platform.ViewConfiguration) p69.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v6_2 = v22_1.getConstructor();
            androidx.compose.ui.Modifier v3_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_4);
            if (p69.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p69.startReusableNode();
            if (!p69.getInserting()) {
                p69.useNode();
            } else {
                p69.createNode(v6_2);
            }
            p69.disableReusing();
            int v6_3 = androidx.compose.runtime.Updater.constructor-impl(p69);
            androidx.compose.runtime.Updater.set-impl(v6_3, v0_13, v22_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_3, v2_19, v22_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_3, v4_4, v22_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_3, v5_4, v22_1.getSetViewConfiguration());
            p69.enableReusing();
            v3_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p69)), p69, Integer.valueOf(0));
            p69.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt.access$MultiOpenSheetHeader(p69, 0);
            boolean v0_20 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v6_5 = v11_0;
            int v13_6 = v6_5;
            com.yunke.helper.compose.theme.AppDimensions v70_1 = v15_0;
            androidx.compose.foundation.lazy.LazyDslKt.LazyColumn(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.ColumnScope.weight$default(v28_0, v6_5, 1065353216, 0, 2, 0), v0_20.Q3(), 0, 2, 0), 0, androidx.compose.foundation.layout.PaddingKt.PaddingValues-a9UjIt4$default(0, v0_20.S3(), 0, v0_20.R3(), 5, 0), 0, v15_0.spacedBy-0680j_4(v0_20.M3()), 0, 0, 0, new com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt$HostingMultiOpenSheet$1$1$2$1(v37_0, v38_0, v27_2), p69, 24960, 234);
            p69.startReplaceableGroup(-492369756);
            int v7_9 = p69.rememberedValue();
            androidx.compose.runtime.Composer$Companion v28_1 = androidx.compose.runtime.Composer.Companion;
            if (v7_9 == v28_1.getEmpty()) {
                kotlin.jvm.functions.Function0 v1_9 = v18_0;
                p69.updateRememberedValue(v1_9);
                v7_9 = v1_9;
            }
            androidx.compose.foundation.layout.BoxScopeInstance v2_33;
            p69.endReplaceableGroup();
            int v7_10 = ((kotlin.jvm.functions.Function0) v7_9);
            kotlin.jvm.functions.Function0 v1_10 = v16_0.getCenter();
            androidx.compose.ui.Modifier vtmp95 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v13_6, 0, 1, 0), v0_20.a6(), 0, 2, 0);
            if (v23_0 == 0) {
                v2_33 = 1065353216;
            } else {
                v2_33 = 1056964608;
            }
            int v17_0 = com.yunke.helper.compose.theme.AppColors.a;
            androidx.compose.foundation.layout.BoxScopeInstance v2_37 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.BorderKt.border-xT4_qwU(androidx.compose.ui.draw.AlphaKt.alpha(vtmp95, v2_33), v0_20.l4(), v17_0.d0(), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()), v7_10, p69, 48), 0, v0_20.k4(), 1, 0);
            p69.startReplaceableGroup(733328855);
            kotlin.jvm.functions.Function0 v1_11 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v1_10, 0, p69, 6);
            p69.startReplaceableGroup(-1323940314);
            int v7_15 = ((androidx.compose.ui.unit.Density) p69.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function0 v9_7 = ((androidx.compose.ui.unit.LayoutDirection) p69.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function0 v10_12 = ((androidx.compose.ui.platform.ViewConfiguration) p69.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v4_15 = v22_1.getConstructor();
            androidx.compose.foundation.layout.BoxScopeInstance v2_38 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_37);
            if (p69.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p69.startReusableNode();
            if (!p69.getInserting()) {
                p69.useNode();
            } else {
                p69.createNode(v4_15);
            }
            p69.disableReusing();
            int v4_16 = androidx.compose.runtime.Updater.constructor-impl(p69);
            androidx.compose.runtime.Updater.set-impl(v4_16, v1_11, v22_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v4_16, v7_15, v22_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v4_16, v9_7, v22_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v4_16, v10_12, v22_1.getSetViewConfiguration());
            p69.enableReusing();
            v2_38.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p69)), p69, Integer.valueOf(0));
            p69.startReplaceableGroup(2058660585);
            kotlin.jvm.functions.Function0 v1_18 = v16_0.getCenterVertically();
            p69.startReplaceableGroup(693286680);
            kotlin.jvm.functions.Function0 v1_19 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v70_1.getStart(), v1_18, p69, 48);
            p69.startReplaceableGroup(-1323940314);
            androidx.compose.foundation.layout.BoxScopeInstance v2_43 = ((androidx.compose.ui.unit.Density) p69.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier v3_15 = ((androidx.compose.ui.unit.LayoutDirection) p69.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v4_20 = ((androidx.compose.ui.platform.ViewConfiguration) p69.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v5_13 = v22_1.getConstructor();
            int v7_16 = androidx.compose.ui.layout.LayoutKt.materializerOf(v13_6);
            if (p69.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p69.startReusableNode();
            if (!p69.getInserting()) {
                p69.useNode();
            } else {
                p69.createNode(v5_13);
            }
            p69.disableReusing();
            androidx.compose.runtime.Composer v5_14 = androidx.compose.runtime.Updater.constructor-impl(p69);
            androidx.compose.runtime.Updater.set-impl(v5_14, v1_19, v22_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v5_14, v2_43, v22_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v5_14, v3_15, v22_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v5_14, v4_20, v22_1.getSetViewConfiguration());
            p69.enableReusing();
            v7_16.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p69)), p69, Integer.valueOf(0));
            p69.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231300, p69, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v13_6, v0_20.j4()), 0, 0, 0, 0, p69, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v13_6, v0_20.i4()), p69, 6);
            int v31 = 0;
            com.yunke.helper.compose.theme.AppDimensions v70_2 = v0_20;
            boolean v0_21 = v13_6;
            androidx.compose.foundation.layout.BoxScopeInstance v67 = v34;
            androidx.compose.material3.TextKt.Text--4IGK_g("更新账号数据", 0, v17_0.e0(), v0_20.m4(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), p69, 3462, 0, 65522);
            p69.endReplaceableGroup();
            p69.endNode();
            p69.endReplaceableGroup();
            p69.endReplaceableGroup();
            p69.endReplaceableGroup();
            p69.endNode();
            p69.endReplaceableGroup();
            p69.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_21, v70_2.I3()), p69, 6);
            p69.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v9_13 = p69.rememberedValue();
            if (v9_13 == v28_1.getEmpty()) {
                kotlin.jvm.functions.Function0 v10_18 = v35;
                p69.updateRememberedValue(v10_18);
                v9_13 = v10_18;
            }
            p69.endReplaceableGroup();
            com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientButtonKt.HostingGradientButton("保存设置", ((kotlin.jvm.functions.Function0) v9_13), androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_21, 0, 1, 0), v70_2.a6(), 0, 2, 0), 0, p69, 438, 8);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_21, v70_2.T5()), p69, 6);
            p69.endReplaceableGroup();
            p69.endNode();
            p69.endReplaceableGroup();
            p69.endReplaceableGroup();
            com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt.access$MultiOpenCloseButton(v67, v36, p69, (((v27_2 >> 6) & 112) | 6));
            p69.endReplaceableGroup();
            p69.endNode();
            p69.endReplaceableGroup();
            p69.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
