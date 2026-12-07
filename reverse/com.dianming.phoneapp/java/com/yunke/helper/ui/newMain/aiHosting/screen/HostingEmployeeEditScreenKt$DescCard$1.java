package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingEmployeeEditScreenKt$DescCard$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic kotlin.jvm.functions.Function0 a;
    final synthetic int b;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState c;
    final synthetic kotlin.jvm.functions.Function0 d;
    final synthetic kotlin.jvm.functions.Function1 e;

    HostingEmployeeEditScreenKt$DescCard$1(kotlin.jvm.functions.Function0 p1, int p2, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState p3, kotlin.jvm.functions.Function0 p4, kotlin.jvm.functions.Function1 p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.layout.BoxScope p102, androidx.compose.runtime.Composer p103, int p104)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p102, "$this$HostingCard");
        if (((p104 & 81) == 16) && (p103.getSkipping())) {
            p103.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(868217940, p104, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.DescCard.<anonymous> (HostingEmployeeEditScreen.kt:457)");
            }
            String v1_1 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v26 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v2_14 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v1_1, v26.n(), 0, 2, 0), 0, v26.w(), 1, 0);
            long v3_7 = this.a;
            int v7_4 = this.b;
            int v9_3 = this.c;
            long v10_4 = this.d;
            androidx.compose.ui.Modifier$Companion v11_1 = this.e;
            p103.startReplaceableGroup(-483455358);
            androidx.compose.foundation.layout.Arrangement v27 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Alignment$Companion v28 = androidx.compose.ui.Alignment.Companion;
            int v12_9 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v27.getTop(), v28.getStart(), p103, 0);
            p103.startReplaceableGroup(-1323940314);
            androidx.compose.ui.graphics.SolidColor v15_6 = ((androidx.compose.ui.unit.Density) p103.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v4_24 = ((androidx.compose.ui.unit.LayoutDirection) p103.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v5_28 = ((androidx.compose.ui.platform.ViewConfiguration) p103.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v29 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v6_18 = v29.getConstructor();
            int v2_29 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_14);
            if (p103.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p103.startReusableNode();
            if (!p103.getInserting()) {
                p103.useNode();
            } else {
                p103.createNode(v6_18);
            }
            p103.disableReusing();
            int v6_23 = androidx.compose.runtime.Updater.constructor-impl(p103);
            androidx.compose.runtime.Updater.set-impl(v6_23, v12_9, v29.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_23, v15_6, v29.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_23, v4_24, v29.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_23, v5_28, v29.getSetViewConfiguration());
            p103.enableReusing();
            v2_29.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p103)), p103, Integer.valueOf(0));
            p103.startReplaceableGroup(2058660585);
            int v4_2 = v28.getCenterVertically();
            p103.startReplaceableGroup(693286680);
            int v4_3 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v27.getStart(), v4_2, p103, 48);
            p103.startReplaceableGroup(-1323940314);
            int v6_3 = ((androidx.compose.ui.unit.Density) p103.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v14_2 = ((androidx.compose.ui.unit.LayoutDirection) p103.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.graphics.SolidColor v15_2 = ((androidx.compose.ui.platform.ViewConfiguration) p103.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v5_2 = v29.getConstructor();
            int v12_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_1);
            if (p103.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p103.startReusableNode();
            if (!p103.getInserting()) {
                p103.useNode();
            } else {
                p103.createNode(v5_2);
            }
            androidx.compose.ui.Modifier$Companion v11_0;
            p103.disableReusing();
            long v5_3 = androidx.compose.runtime.Updater.constructor-impl(p103);
            androidx.compose.runtime.Updater.set-impl(v5_3, v4_3, v29.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v5_3, v6_3, v29.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v5_3, v14_2, v29.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v5_3, v15_2, v29.getSetViewConfiguration());
            p103.enableReusing();
            v12_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p103)), p103, Integer.valueOf(0));
            p103.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.theme.AppColors v31 = com.yunke.helper.compose.theme.AppColors.a;
            androidx.compose.ui.text.font.FontWeight$Companion v32 = androidx.compose.ui.text.font.FontWeight.Companion;
            int v35 = v7_4;
            androidx.compose.ui.graphics.Brush v38_1 = v9_3;
            int v43_1 = v1_1;
            int v67_0 = v10_4;
            int v66_0 = v3_7;
            kotlin.jvm.functions.Function1 v33_2 = v11_1;
            androidx.compose.material3.TextKt.Text--4IGK_g("设定描述", 0, v31.O3(), v26.E(), 0, v32.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), p103, 200070, 0, 65490);
            long v3_3 = v31.h();
            long v5_7 = v26.E();
            int v8_2 = v32.getMedium();
            androidx.compose.ui.text.TextStyle v21_2 = new androidx.compose.ui.text.TextStyle;
            v21_2(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0);
            androidx.compose.material3.TextKt.Text--4IGK_g("*", 0, v3_3, v5_7, 0, v8_2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v21_2, p103, 200070, 0, 65490);
            p103.startReplaceableGroup(-1780074142);
            if (v38_1.s()) {
                v11_0 = v43_1;
            } else {
                v11_0 = v43_1;
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v11_0, v26.O()), p103, 6);
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231280, p103, 0), "锁定", androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v11_0, v26.N()), 0, 0, 0, 0, p103, 440, 120);
            }
            p103.endReplaceableGroup();
            int v6_6 = v11_0;
            long v3_6 = v6_6;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v6_6, 1065353216, 0, 2, 0), p103, 0);
            int v7_3 = v31.g();
            long v5_11 = v26.M();
            androidx.compose.ui.text.TextStyle v21_3 = new androidx.compose.ui.text.TextStyle;
            v21_3(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0);
            boolean v0_2 = v3_6;
            kotlin.jvm.functions.Function0 v99 = v67_0;
            androidx.compose.material3.TextKt.Text--4IGK_g("全屏", com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v3_6, v67_0, p103, 6), v7_3, v5_11, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v21_3, p103, 3462, 0, 65520);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v0_2, v26.O()), p103, 6);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231269, p103, 0), "全屏", com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v0_2, v26.L()), v99, p103, 6), 0, 0, 0, 0, p103, 56, 120);
            p103.endReplaceableGroup();
            p103.endNode();
            p103.endReplaceableGroup();
            p103.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_2, v26.R()), p103, 6);
            int v4_18 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_2, 0, 1, 0), v31.P(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v26.r2())), v26.x(), v26.y());
            p103.startReplaceableGroup(733328855);
            int v6_10 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v28.getTopStart(), 0, p103, 0);
            p103.startReplaceableGroup(-1323940314);
            int v9_8 = ((androidx.compose.ui.unit.Density) p103.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v10_8 = ((androidx.compose.ui.unit.LayoutDirection) p103.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.Modifier$Companion v11_4 = ((androidx.compose.ui.platform.ViewConfiguration) p103.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_7 = v29.getConstructor();
            int v4_19 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_18);
            if (p103.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p103.startReusableNode();
            if (!p103.getInserting()) {
                p103.useNode();
            } else {
                p103.createNode(v12_7);
            }
            p103.disableReusing();
            int v12_8 = androidx.compose.runtime.Updater.constructor-impl(p103);
            androidx.compose.runtime.Updater.set-impl(v12_8, v6_10, v29.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_8, v9_8, v29.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_8, v10_8, v29.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_8, v11_4, v29.getSetViewConfiguration());
            p103.enableReusing();
            v4_19.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p103)), p103, Integer.valueOf(0));
            p103.startReplaceableGroup(2058660585);
            int v9_10 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_2, 0, 1, 0);
            p103.startReplaceableGroup(733328855);
            long v5_17 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v28.getTopStart(), 0, p103, 0);
            p103.startReplaceableGroup(-1323940314);
            long v10_11 = ((androidx.compose.ui.unit.Density) p103.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier$Companion v11_7 = ((androidx.compose.ui.unit.LayoutDirection) p103.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_12 = ((androidx.compose.ui.platform.ViewConfiguration) p103.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v13_11 = v29.getConstructor();
            int v9_11 = androidx.compose.ui.layout.LayoutKt.materializerOf(v9_10);
            if (p103.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p103.startReusableNode();
            if (!p103.getInserting()) {
                p103.useNode();
            } else {
                p103.createNode(v13_11);
            }
            String v1_27;
            p103.disableReusing();
            int v13_12 = androidx.compose.runtime.Updater.constructor-impl(p103);
            androidx.compose.runtime.Updater.set-impl(v13_12, v5_17, v29.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_12, v10_11, v29.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_12, v11_7, v29.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_12, v12_12, v29.getSetViewConfiguration());
            p103.enableReusing();
            v9_11.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p103)), p103, Integer.valueOf(0));
            p103.startReplaceableGroup(2058660585);
            androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField(v38_1.r(), v33_2, androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_2, 0, 1, 0), v38_1.s(), 0, new androidx.compose.ui.text.TextStyle(v31.O3(), v26.B(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26.z(), 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3866620, 0), 0, 0, 0, 0, v26.A(), 0, 0, 0, new androidx.compose.ui.graphics.SolidColor(v31.g(), 0), 0, p103, ((v35 & 112) | 384), 24582, 48080);
            p103.startReplaceableGroup(-1780071055);
            if (v38_1.r().length() != 0) {
                v1_27 = p103;
            } else {
                long v3_14 = v31.f();
                long v5_26 = v26.B();
                long v14_15 = v26.z();
                androidx.compose.ui.text.TextStyle v21_4 = new androidx.compose.ui.text.TextStyle;
                v21_4(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0);
                androidx.compose.material3.TextKt.Text--4IGK_g("详细描写设定信息，示例：", androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v0_2, v28.getTopStart()), v3_14, v5_26, 0, 0, 0, 0, 0, 0, v14_15, 0, 0, 0, 0, 0, v21_4, p103, 3462, 6, 64496);
                v1_27 = p103;
            }
            v1_27.endReplaceableGroup();
            v1_27.endReplaceableGroup();
            v1_27.endNode();
            v1_27.endReplaceableGroup();
            v1_27.endReplaceableGroup();
            v1_27.endReplaceableGroup();
            v1_27.endNode();
            v1_27.endReplaceableGroup();
            v1_27.endReplaceableGroup();
            int v2_28 = v28.getCenterVertically();
            long v5_29 = v0_2;
            androidx.compose.ui.Modifier$Companion v11_10 = v5_29;
            boolean v0_4 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v5_29, 0, v26.Y(), 0, 0, 13, 0), v66_0, v1_27, (((v35 >> 6) & 112) | 6));
            v1_27.startReplaceableGroup(693286680);
            int v2_30 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v27.getStart(), v2_28, v1_27, 48);
            v1_27.startReplaceableGroup(-1323940314);
            long v3_23 = ((androidx.compose.ui.unit.Density) v1_27.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v4_28 = ((androidx.compose.ui.unit.LayoutDirection) v1_27.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v5_32 = ((androidx.compose.ui.platform.ViewConfiguration) v1_27.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v6_20 = v29.getConstructor();
            boolean v0_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_4);
            if (v1_27.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v1_27.startReusableNode();
            if (!v1_27.getInserting()) {
                v1_27.useNode();
            } else {
                v1_27.createNode(v6_20);
            }
            v1_27.disableReusing();
            int v6_21 = androidx.compose.runtime.Updater.constructor-impl(v1_27);
            androidx.compose.runtime.Updater.set-impl(v6_21, v2_30, v29.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_21, v3_23, v29.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_21, v4_28, v29.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_21, v5_32, v29.getSetViewConfiguration());
            v1_27.enableReusing();
            v0_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_27)), v1_27, Integer.valueOf(0));
            v1_27.startReplaceableGroup(2058660585);
            int v8_11 = v1_27;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231312, v1_27, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v11_10, v26.W()), 0, 0, 0, 0, v8_11, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v11_10, v26.V()), v8_11, 6);
            androidx.compose.material3.TextKt.Text--4IGK_g("智能润色", 0, v31.O3(), v26.X(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.aiHosting.components.HostingBrandGradientKt.getHostingBrandGradientBrush(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 0, 32505854, 0), p103, 3462, 0, 65522);
            p103.endReplaceableGroup();
            p103.endNode();
            p103.endReplaceableGroup();
            p103.endReplaceableGroup();
            p103.endReplaceableGroup();
            p103.endNode();
            p103.endReplaceableGroup();
            p103.endReplaceableGroup();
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
