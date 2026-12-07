package com.yunke.helper.ui.newMain.material.components;
final class MaterialConfirmDialogKt$MaterialConfirmDialog$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic String a;
    final synthetic int b;
    final synthetic String c;
    final synthetic kotlin.jvm.functions.Function0 d;
    final synthetic String e;
    final synthetic kotlin.jvm.functions.Function0 f;

    MaterialConfirmDialogKt$MaterialConfirmDialog$1(String p1, int p2, String p3, kotlin.jvm.functions.Function0 p4, String p5, kotlin.jvm.functions.Function0 p6)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p42, int p43)
    {
        if (((p43 & 11) == 2) && (p42.getSkipping())) {
            p42.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-856719714, p43, -1, "com.yunke.helper.ui.newMain.material.components.MaterialConfirmDialog.<anonymous> (MaterialConfirmDialog.kt:59)");
            }
            androidx.compose.ui.Alignment$Companion v26 = androidx.compose.ui.Alignment.Companion;
            String v1_6 = v26.getCenterHorizontally();
            kotlin.jvm.functions.Function0 v2_4 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v27 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.ui.graphics.Color$Companion v28 = androidx.compose.ui.graphics.Color.Companion;
            long v4_11 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v2_4, v27.G9()), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v27.L9())), v28.getWhite-0d7_KjU(), 0, 2, 0), 0, v27.O9(), 0, 0, 13, 0), 0, 0, 0, v27.A9(), 7, 0);
            androidx.compose.runtime.Composer v5_7 = this.a;
            int v6_7 = this.b;
            androidx.compose.ui.Modifier v7_10 = this.c;
            int v9_8 = this.d;
            int v10_7 = this.e;
            int v11_2 = this.f;
            p42.startReplaceableGroup(-483455358);
            int v12_6 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            String v1_34 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v12_6.getTop(), v1_6, p42, 48);
            p42.startReplaceableGroup(-1323940314);
            long v14_7 = ((androidx.compose.ui.unit.Density) p42.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier$Companion v15_4 = ((androidx.compose.ui.unit.LayoutDirection) p42.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.graphics.Brush v3_13 = ((androidx.compose.ui.platform.ViewConfiguration) p42.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v29_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.ui.text.style.TextAlign v13_7 = v29_1.getConstructor();
            long v4_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_11);
            if (p42.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p42.startReusableNode();
            if (!p42.getInserting()) {
                p42.useNode();
            } else {
                p42.createNode(v13_7);
            }
            p42.disableReusing();
            androidx.compose.ui.text.style.TextAlign v13_0 = androidx.compose.runtime.Updater.constructor-impl(p42);
            androidx.compose.runtime.Updater.set-impl(v13_0, v1_34, v29_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_0, v14_7, v29_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_0, v15_4, v29_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_0, v3_13, v29_1.getSetViewConfiguration());
            p42.enableReusing();
            v4_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p42)), p42, Integer.valueOf(0));
            p42.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.theme.AppColors v31_0 = com.yunke.helper.compose.theme.AppColors.a;
            String v32_0 = v5_7;
            androidx.compose.foundation.layout.Arrangement v40 = v12_6;
            int v0_8 = v2_4;
            kotlin.jvm.functions.Function0 v38_1 = v11_2;
            String v37_1 = v10_7;
            kotlin.jvm.functions.Function0 v36_1 = v9_8;
            String v35_1 = v7_10;
            int v34_1 = v6_7;
            androidx.compose.material3.TextKt.Text--4IGK_g("提 示", 0, v31_0.y1(), v27.N9(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p42, 200070, 0, 131026);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_8, v27.M9()), p42, 6);
            androidx.compose.material3.TextKt.Text--4IGK_g(v32_0, androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v0_8, v27.J9(), 0, 2, 0), v31_0.a2(), v27.K9(), 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(androidx.compose.ui.text.style.TextAlign.Companion.getCenter-e0LSkKk()), v27.I9(), 0, 0, 0, 0, 0, 0, p42, (((v34_1 >> 3) & 14) | 3504), 6, 129520);
            androidx.compose.runtime.Composer v8_4 = p42;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_8, v27.H9()), p42, 6);
            if ((v35_1 == null) || (v36_1 == null)) {
                String v1_15 = v37_1;
                kotlin.jvm.functions.Function0 v2_6 = v38_1;
                p42.startReplaceableGroup(-32730762);
                com.yunke.helper.ui.newMain.material.components.MaterialConfirmDialogKt.access$DialogButton-fWhpE4E(v1_15, v2_6, com.yunke.helper.ui.newMain.material.components.MaterialConfirmDialogKt.access$getConfirmButtonBrush$p(), v28.getWhite-0d7_KjU(), 1, androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v0_8, v27.D9()), p42, ((((v34_1 >> 12) & 14) | 224640) | ((v34_1 >> 6) & 112)), 0);
                p42.endReplaceableGroup();
            } else {
                p42.startReplaceableGroup(-32731784);
                String v1_18 = v40.spacedBy-0680j_4(v27.B9());
                p42.startReplaceableGroup(693286680);
                String v1_19 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v1_18, v26.getTop(), p42, 6);
                p42.startReplaceableGroup(-1323940314);
                kotlin.jvm.functions.Function0 v2_13 = ((androidx.compose.ui.unit.Density) p42.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                androidx.compose.ui.graphics.Brush v3_7 = ((androidx.compose.ui.unit.LayoutDirection) p42.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                long v4_8 = ((androidx.compose.ui.platform.ViewConfiguration) p42.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                androidx.compose.runtime.Composer v5_5 = v29_1.getConstructor();
                int v6_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_8);
                if (p42.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                p42.startReusableNode();
                if (!p42.getInserting()) {
                    p42.useNode();
                } else {
                    p42.createNode(v5_5);
                }
                p42.disableReusing();
                androidx.compose.runtime.Composer v5_6 = androidx.compose.runtime.Updater.constructor-impl(p42);
                androidx.compose.runtime.Updater.set-impl(v5_6, v1_19, v29_1.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v5_6, v2_13, v29_1.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v5_6, v3_7, v29_1.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v5_6, v4_8, v29_1.getSetViewConfiguration());
                p42.enableReusing();
                v6_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8_4)), v8_4, Integer.valueOf(0));
                p42.startReplaceableGroup(2058660585);
                String v1_27 = (v34_1 >> 15);
                com.yunke.helper.ui.newMain.material.components.MaterialConfirmDialogKt.access$DialogButton-fWhpE4E(v35_1, v36_1, 0, v31_0.G1(), 0, androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v0_8, v27.F9()), p42, (((v1_27 & 14) | 224640) | (v1_27 & 112)), 0);
                com.yunke.helper.ui.newMain.material.components.MaterialConfirmDialogKt.access$DialogButton-fWhpE4E(v37_1, v38_1, com.yunke.helper.ui.newMain.material.components.MaterialConfirmDialogKt.access$getConfirmButtonBrush$p(), v28.getWhite-0d7_KjU(), 1, androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v0_8, v27.F9()), p42, ((((v34_1 >> 12) & 14) | 224640) | ((v34_1 >> 6) & 112)), 0);
                p42.endReplaceableGroup();
                p42.endNode();
                p42.endReplaceableGroup();
                p42.endReplaceableGroup();
                p42.endReplaceableGroup();
            }
            p42.endReplaceableGroup();
            p42.endNode();
            p42.endReplaceableGroup();
            p42.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
