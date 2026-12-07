package com.yunke.helper.ui.newMain.material.components;
public final class MaterialTypeSheetKt {
    private static final androidx.compose.ui.graphics.Brush TypeLabelBrush;

    static MaterialTypeSheetKt()
    {
        java.util.List v1_0 = com.yunke.helper.compose.theme.AppColors.a;
        com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt.TypeLabelBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v1_0.K1()), androidx.compose.ui.graphics.Color.box-impl(v1_0.J1())})), 0, 0, 0, 14, 0);
        return;
    }

    public static final void MaterialTypeSheet(kotlin.jvm.functions.Function1 p42, kotlin.jvm.functions.Function0 p43, androidx.compose.runtime.Composer p44, int p45)
    {
        int v4_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p42, "onSelect");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p43, "onClose");
        androidx.compose.runtime.Composer v10_3 = p44.startRestartGroup(1345571914);
        if ((p45 & 14) != 0) {
            v4_1 = p45;
        } else {
            int v4_3;
            if (!v10_3.changedInstance(p42)) {
                v4_3 = 2;
            } else {
                v4_3 = 4;
            }
            v4_1 = (p45 | v4_3);
        }
        if ((p45 & 112) == 0) {
            float v6_8;
            if (!v10_3.changedInstance(p43)) {
                v6_8 = 16;
            } else {
                v6_8 = 32;
            }
            v4_1 |= v6_8;
        }
        if (((v4_1 & 91) == 18) && (v10_3.getSkipping())) {
            v10_3.skipToGroupEnd();
            kotlin.jvm.functions.Function1 v13_11 = p42;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1345571914, v4_1, -1, "com.yunke.helper.ui.newMain.material.components.MaterialTypeSheet (MaterialTypeSheet.kt:51)");
            }
            int v12_6 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v29 = com.yunke.helper.compose.theme.AppDimensions.a;
            kotlin.jvm.functions.Function0 v8_16 = com.yunke.helper.compose.theme.AppColors.a;
            androidx.compose.ui.Modifier v9_30 = androidx.compose.foundation.layout.WindowInsetsPadding_androidKt.navigationBarsPadding(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v12_6, 0, 1, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(v29.ge(), v29.ge(), 0, 0, 12, 0)), androidx.compose.ui.graphics.Brush$Companion.verticalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v8_16.B2()), androidx.compose.ui.graphics.Color.box-impl(v8_16.A2())})), 0, 0, 0, 14, 0), 0, 0, 6, 0), 0, 0, 0, v29.fe(), 7, 0));
            v10_3.startReplaceableGroup(-483455358);
            int v11_17 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Alignment$Companion v30 = androidx.compose.ui.Alignment.Companion;
            kotlin.jvm.functions.Function1 v13_1 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v11_17.getTop(), v30.getStart(), v10_3, 0);
            v10_3.startReplaceableGroup(-1323940314);
            float v5_2 = ((androidx.compose.ui.unit.Density) v10_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier$Companion v14_4 = ((androidx.compose.ui.unit.LayoutDirection) v10_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v15_3 = ((androidx.compose.ui.platform.ViewConfiguration) v10_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v31 = androidx.compose.ui.node.ComposeUiNode.Companion;
            com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt$MaterialTypeSheet$1$3$1$1 v3_0 = v31.getConstructor();
            androidx.compose.ui.Modifier v9_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v9_30);
            if (v10_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_3.startReusableNode();
            if (!v10_3.getInserting()) {
                v10_3.useNode();
            } else {
                v10_3.createNode(v3_0);
            }
            v10_3.disableReusing();
            com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt$MaterialTypeSheet$1$3$1$1 v3_1 = androidx.compose.runtime.Updater.constructor-impl(v10_3);
            androidx.compose.runtime.Updater.set-impl(v3_1, v13_1, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v3_1, v5_2, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v3_1, v14_4, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v3_1, v15_3, v31.getSetViewConfiguration());
            v10_3.enableReusing();
            v9_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_3)), v10_3, Integer.valueOf(0));
            v10_3.startReplaceableGroup(2058660585);
            float v6_3 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v12_6, 0, 1, 0);
            v10_3.startReplaceableGroup(733328855);
            androidx.compose.ui.Modifier v9_2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v30.getTopStart(), 0, v10_3, 0);
            v10_3.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier$Companion v14_7 = ((androidx.compose.ui.unit.Density) v10_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v15_6 = ((androidx.compose.ui.unit.LayoutDirection) v10_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            float v5_10 = ((androidx.compose.ui.platform.ViewConfiguration) v10_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            com.yunke.helper.ui.newMain.material.model.MaterialMsgType v7_0 = v31.getConstructor();
            float v6_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_3);
            if (v10_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_3.startReusableNode();
            if (!v10_3.getInserting()) {
                v10_3.useNode();
            } else {
                v10_3.createNode(v7_0);
            }
            v10_3.disableReusing();
            com.yunke.helper.ui.newMain.material.model.MaterialMsgType v7_1 = androidx.compose.runtime.Updater.constructor-impl(v10_3);
            androidx.compose.runtime.Updater.set-impl(v7_1, v9_2, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_1, v14_7, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_1, v15_6, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_1, v5_10, v31.getSetViewConfiguration());
            v10_3.enableReusing();
            v6_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_3)), v10_3, Integer.valueOf(0));
            v10_3.startReplaceableGroup(2058660585);
            float v5_13 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            int v11_0 = v12_6;
            androidx.compose.runtime.Composer v25_0 = v10_3;
            int v36 = v4_1;
            int v38 = 0;
            com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt$MaterialTypeSheet$1$3$1$1 v3_6 = v11_0;
            com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt$MaterialTypeSheet$1$3$2$1 v2_0 = v11_17;
            boolean v0_1 = v5_13;
            androidx.compose.material3.TextKt.Text--4IGK_g("选择消息类型", v5_13.align(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v11_0, v29.ie(), v29.ke(), 0, 0, 12, 0), v30.getTopStart()), v8_16.A3(), v29.je(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v25_0, 200070, 0, 131024);
            androidx.compose.runtime.Composer v10_1 = v25_0;
            int v4_5 = v30.getCenter();
            boolean v0_4 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v0_1.align(v3_6, v30.getTopEnd()), 0, v29.ke(), v29.Pd(), 0, 9, 0), v29.Qd()), p43, v10_1, (v36 & 112));
            v10_1.startReplaceableGroup(733328855);
            int v4_6 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v4_5, 0, v10_1, 6);
            v10_1.startReplaceableGroup(-1323940314);
            float v5_21 = ((androidx.compose.ui.unit.Density) v10_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            float v6_15 = ((androidx.compose.ui.unit.LayoutDirection) v10_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            com.yunke.helper.ui.newMain.material.model.MaterialMsgType v7_8 = ((androidx.compose.ui.platform.ViewConfiguration) v10_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            kotlin.jvm.functions.Function0 v8_1 = v31.getConstructor();
            boolean v0_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_4);
            if (v10_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_1.startReusableNode();
            if (!v10_1.getInserting()) {
                v10_1.useNode();
            } else {
                v10_1.createNode(v8_1);
            }
            v10_1.disableReusing();
            kotlin.jvm.functions.Function0 v8_2 = androidx.compose.runtime.Updater.constructor-impl(v10_1);
            androidx.compose.runtime.Updater.set-impl(v8_2, v4_6, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_2, v5_21, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_2, v6_15, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_2, v7_8, v31.getSetViewConfiguration());
            v10_1.enableReusing();
            v0_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_1)), v10_1, Integer.valueOf(0));
            v10_1.startReplaceableGroup(2058660585);
            int v11_3 = v10_1;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231624, v10_1, 0), "关闭", androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v3_6, v29.Rd()), 0, 0, 0, 0, v11_3, 440, 120);
            v10_3 = v11_3;
            v10_3.endReplaceableGroup();
            v10_3.endNode();
            v10_3.endReplaceableGroup();
            v10_3.endReplaceableGroup();
            v10_3.endReplaceableGroup();
            v10_3.endNode();
            v10_3.endReplaceableGroup();
            v10_3.endReplaceableGroup();
            boolean v0_10 = v2_0.spacedBy-0680j_4(v29.Hd());
            int v4_14 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v3_6, v29.Sd(), 0, 2, 0);
            v10_3.startReplaceableGroup(693286680);
            boolean v0_11 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v0_10, v30.getTop(), v10_3, 6);
            v10_3.startReplaceableGroup(-1323940314);
            com.yunke.helper.ui.newMain.material.model.MaterialMsgType v7_16 = ((androidx.compose.ui.unit.Density) v10_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function0 v8_6 = ((androidx.compose.ui.unit.LayoutDirection) v10_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.Modifier v9_12 = ((androidx.compose.ui.platform.ViewConfiguration) v10_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_4 = v31.getConstructor();
            int v4_15 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_14);
            if (v10_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_3.startReusableNode();
            if (!v10_3.getInserting()) {
                v10_3.useNode();
            } else {
                v10_3.createNode(v11_4);
            }
            v10_3.disableReusing();
            int v11_5 = androidx.compose.runtime.Updater.constructor-impl(v10_3);
            androidx.compose.runtime.Updater.set-impl(v11_5, v0_11, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_5, v7_16, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_5, v8_6, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_5, v9_12, v31.getSetViewConfiguration());
            v10_3.enableReusing();
            v4_15.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_3)), v10_3, Integer.valueOf(0));
            v10_3.startReplaceableGroup(2058660585);
            int v11_6 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            float v5_25 = v29.Yd();
            float v6_22 = v29.Xd();
            v10_3.startReplaceableGroup(1157296644);
            androidx.compose.ui.Modifier v9_13 = v10_3.changed(p42);
            int v12_10 = v10_3.rememberedValue();
            if ((v9_13 != null) || (v12_10 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v12_10 = new com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt$MaterialTypeSheet$1$2$1$1(p42);
                v10_3.updateRememberedValue(v12_10);
            }
            v10_3.endReplaceableGroup();
            int v12_13 = v3_6;
            com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt$MaterialTypeSheet$1$3$1$1 v3 = -1323940314;
            int v15_14 = v11_6;
            androidx.compose.ui.Modifier$Companion v14_15 = v12_13;
            com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt.TypeCard-ZUYZQmM(2131231627, v5_25, v6_22, com.yunke.helper.ui.newMain.material.model.MaterialMsgType.c, ((kotlin.jvm.functions.Function0) v12_10), androidx.compose.foundation.layout.RowScope.weight$default(v11_6, v12_13, 1065353216, 0, 2, 0), v10_3, 3504, 0);
            float v5_26 = v29.Wd();
            float v6_23 = v29.Vd();
            v10_3.startReplaceableGroup(1157296644);
            int v4_18 = v10_3.changed(p42);
            kotlin.jvm.functions.Function0 v8_10 = v10_3.rememberedValue();
            if ((v4_18 != 0) || (v8_10 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v8_10 = new com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt$MaterialTypeSheet$1$2$2$1(p42);
                v10_3.updateRememberedValue(v8_10);
            }
            v10_3.endReplaceableGroup();
            int v11_8 = v15_14;
            int v12_15 = v14_15;
            int v15_17 = v11_8;
            androidx.compose.ui.Modifier$Companion v14_17 = v12_15;
            com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt.TypeCard-ZUYZQmM(2131231626, v5_26, v6_23, com.yunke.helper.ui.newMain.material.model.MaterialMsgType.d, ((kotlin.jvm.functions.Function0) v8_10), androidx.compose.foundation.layout.RowScope.weight$default(v11_8, v12_15, 1065353216, 0, 2, 0), v10_3, 3504, 0);
            float v5_27 = v29.ae();
            float v6_24 = v29.Zd();
            v10_3.startReplaceableGroup(1157296644);
            int v4_22 = v10_3.changed(p42);
            kotlin.jvm.functions.Function0 v8_13 = v10_3.rememberedValue();
            if ((v4_22 != 0) || (v8_13 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v8_13 = new com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt$MaterialTypeSheet$1$2$3$1(p42);
                v10_3.updateRememberedValue(v8_13);
            }
            v10_3.endReplaceableGroup();
            int v12_17 = v14_17;
            androidx.compose.ui.Modifier$Companion v14_20 = v12_17;
            com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt.TypeCard-ZUYZQmM(2131231628, v5_27, v6_24, com.yunke.helper.ui.newMain.material.model.MaterialMsgType.e, ((kotlin.jvm.functions.Function0) v8_13), androidx.compose.foundation.layout.RowScope.weight$default(v15_17, v12_17, 1065353216, 0, 2, 0), v10_3, 3504, 0);
            v10_3.endReplaceableGroup();
            v10_3.endNode();
            v10_3.endReplaceableGroup();
            v10_3.endReplaceableGroup();
            com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt$MaterialTypeSheet$1$3$2$1 v2_1 = v2_0.spacedBy-0680j_4(v29.Hd());
            int v11_12 = v14_20;
            androidx.compose.ui.Modifier$Companion v14_22 = v11_12;
            com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt$MaterialTypeSheet$1$3$1$1 v3_11 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v11_12, 0, v29.Id(), 0, 0, 13, 0), v29.Sd(), 0, 2, 0);
            v10_3.startReplaceableGroup(693286680);
            com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt$MaterialTypeSheet$1$3$2$1 v2_2 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v2_1, v30.getTop(), v10_3, 6);
            v10_3.startReplaceableGroup(-1323940314);
            float v5_33 = ((androidx.compose.ui.unit.Density) v10_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            float v6_28 = ((androidx.compose.ui.unit.LayoutDirection) v10_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            com.yunke.helper.ui.newMain.material.model.MaterialMsgType v7_24 = ((androidx.compose.ui.platform.ViewConfiguration) v10_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            kotlin.jvm.functions.Function0 v8_18 = v31.getConstructor();
            com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt$MaterialTypeSheet$1$3$1$1 v3_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_11);
            if (v10_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_3.startReusableNode();
            if (!v10_3.getInserting()) {
                v10_3.useNode();
            } else {
                v10_3.createNode(v8_18);
            }
            v10_3.disableReusing();
            kotlin.jvm.functions.Function0 v8_19 = androidx.compose.runtime.Updater.constructor-impl(v10_3);
            androidx.compose.runtime.Updater.set-impl(v8_19, v2_2, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_19, v5_33, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_19, v6_28, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_19, v7_24, v31.getSetViewConfiguration());
            v10_3.enableReusing();
            v3_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_3)), v10_3, Integer.valueOf(0));
            v10_3.startReplaceableGroup(2058660585);
            float v5_35 = v29.Ud();
            float v6_29 = v29.Td();
            v10_3.startReplaceableGroup(1157296644);
            com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt$MaterialTypeSheet$1$3$2$1 v2_9 = v10_3.changed(p42);
            com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt$MaterialTypeSheet$1$3$1$1 v3_13 = v10_3.rememberedValue();
            if ((v2_9 != null) || (v3_13 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v3_13 = new com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt$MaterialTypeSheet$1$3$1$1(p42);
                v10_3.updateRememberedValue(v3_13);
            }
            v10_3.endReplaceableGroup();
            v13_11 = p42;
            com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt.TypeCard-ZUYZQmM(2131231625, v5_35, v6_29, com.yunke.helper.ui.newMain.material.model.MaterialMsgType.f, ((kotlin.jvm.functions.Function0) v3_13), androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v14_22, v29.Od()), v10_3, 200112, 0);
            float v5_36 = v29.ce();
            float v6_30 = v29.be();
            v10_3.startReplaceableGroup(1157296644);
            boolean v0_20 = v10_3.changed(p42);
            com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt$MaterialTypeSheet$1$3$2$1 v2_13 = v10_3.rememberedValue();
            if ((v0_20) || (v2_13 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v2_13 = new com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt$MaterialTypeSheet$1$3$2$1(p42);
                v10_3.updateRememberedValue(v2_13);
            }
            v10_3.endReplaceableGroup();
            com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt.TypeCard-ZUYZQmM(2131231629, v5_36, v6_30, com.yunke.helper.ui.newMain.material.model.MaterialMsgType.g, ((kotlin.jvm.functions.Function0) v2_13), androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v14_22, v29.Od()), v10_3, 200112, 0);
            v10_3.endReplaceableGroup();
            v10_3.endNode();
            v10_3.endReplaceableGroup();
            v10_3.endReplaceableGroup();
            v10_3.endReplaceableGroup();
            v10_3.endNode();
            v10_3.endReplaceableGroup();
            v10_3.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v0_25 = v10_3.endRestartGroup();
        if (v0_25) {
            v0_25.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt$MaterialTypeSheet$2(v13_11, p43, p45));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialTypeSheetPreview(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(1447550279);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1447550279, p4, -1, "com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetPreview (MaterialTypeSheet.kt:225)");
            }
            com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt.MaterialTypeSheet(com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt$MaterialTypeSheetPreview$1.a, com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt$MaterialTypeSheetPreview$2.a, v3_1, 54);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt$MaterialTypeSheetPreview$3(p4));
            return;
        } else {
            return;
        }
    }

    private static final void TypeCard-ZUYZQmM(int p62, float p63, float p64, com.yunke.helper.ui.newMain.material.model.MaterialMsgType p65, kotlin.jvm.functions.Function0 p66, androidx.compose.ui.Modifier p67, androidx.compose.runtime.Composer p68, int p69, int p70)
    {
        boolean v4_1;
        androidx.compose.ui.text.font.FontWeight v15_1 = p68.startRestartGroup(505374695);
        if ((p70 & 1) == 0) {
            if ((p69 & 14) != 0) {
                v4_1 = p69;
            } else {
                boolean v4_3;
                if (!v15_1.changed(p62)) {
                    v4_3 = 2;
                } else {
                    v4_3 = 4;
                }
                v4_1 = (v4_3 | p69);
            }
        } else {
            v4_1 = (p69 | 6);
        }
        if ((p70 & 2) == 0) {
            if ((p69 & 112) == 0) {
                int v6_9;
                if (!v15_1.changed(p63)) {
                    v6_9 = 16;
                } else {
                    v6_9 = 32;
                }
                v4_1 |= v6_9;
            }
        } else {
            v4_1 |= 48;
        }
        if ((p70 & 4) == 0) {
            if ((p69 & 896) == 0) {
                int v6_15;
                if (!v15_1.changed(p64)) {
                    v6_15 = 128;
                } else {
                    v6_15 = 256;
                }
                v4_1 |= v6_15;
            }
        } else {
            v4_1 |= 384;
        }
        if ((p70 & 8) == 0) {
            if ((p69 & 7168) == 0) {
                String v8_4;
                if (!v15_1.changed(p65)) {
                    v8_4 = 1024;
                } else {
                    v8_4 = 2048;
                }
                v4_1 |= v8_4;
            }
        } else {
            v4_1 |= 3072;
        }
        if ((p70 & 16) == 0) {
            if ((57344 & p69) == 0) {
                String v8_9;
                if (!v15_1.changedInstance(p66)) {
                    v8_9 = 8192;
                } else {
                    v8_9 = 16384;
                }
                v4_1 |= v8_9;
            }
        } else {
            v4_1 |= 24576;
        }
        int v9_9;
        String v8_10 = (p70 & 32);
        if (v8_10 == null) {
            if ((458752 & p69) != 0) {
                v9_9 = p67;
            } else {
                long v10_12;
                v9_9 = p67;
                if (!v15_1.changed(p67)) {
                    v10_12 = 65536;
                } else {
                    v10_12 = 131072;
                }
                v4_1 |= v10_12;
            }
        } else {
            v4_1 |= 196608;
        }
        if (((374491 & v4_1) == 74898) && (v15_1.getSkipping())) {
            v15_1.skipToGroupEnd();
            int v6_14 = v9_9;
            androidx.compose.runtime.Composer v29 = v15_1;
        } else {
            String v8_11;
            if (v8_10 == null) {
                v8_11 = v9_9;
            } else {
                v8_11 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(505374695, v4_1, -1, "com.yunke.helper.ui.newMain.material.components.TypeCard (MaterialTypeSheet.kt:168)");
            }
            int v0_0 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v18_0 = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_0.Ld());
            int v9_1 = androidx.compose.ui.Alignment.Companion;
            long v10_1 = v9_1.getCenterHorizontally();
            int v11_1 = androidx.compose.foundation.layout.Arrangement.INSTANCE.getCenter();
            long v12_1 = com.yunke.helper.compose.theme.AppColors.a;
            int v14_0 = v18_0;
            int v6_2 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.BorderKt.border-xT4_qwU(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v8_11, v0_0.Jd()), v0_0.Md(), v18_0, 0, v12_1.y2(), v12_1.y2(), 4, 0), v14_0), androidx.compose.ui.graphics.Brush$Companion.verticalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v12_1.z2()), androidx.compose.ui.graphics.Color.box-impl(v12_1.x2())})), 0, 0, 0, 14, 0), 0, 0, 6, 0), v0_0.Nd(), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), v14_0), p66, v15_1, ((v4_1 >> 9) & 112));
            v15_1.startReplaceableGroup(-483455358);
            androidx.compose.runtime.Composer v7_4 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v11_1, v10_1, v15_1, 54);
            v15_1.startReplaceableGroup(-1323940314);
            int v11_4 = ((androidx.compose.ui.unit.Density) v15_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v12_7 = ((androidx.compose.ui.unit.LayoutDirection) v15_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v13_5 = ((androidx.compose.ui.platform.ViewConfiguration) v15_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v14_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v10_3 = v14_1.getConstructor();
            int v6_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_2);
            if (v15_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v15_1.startReusableNode();
            if (!v15_1.getInserting()) {
                v15_1.useNode();
            } else {
                v15_1.createNode(v10_3);
            }
            v15_1.disableReusing();
            long v10_4 = androidx.compose.runtime.Updater.constructor-impl(v15_1);
            com.yunke.helper.compose.theme.AppDimensions v68_1 = v0_0;
            androidx.compose.runtime.Updater.set-impl(v10_4, v7_4, v14_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_4, v11_4, v14_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_4, v12_7, v14_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_4, v13_5, v14_1.getSetViewConfiguration());
            v15_1.enableReusing();
            v6_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_1)), v15_1, Integer.valueOf(0));
            v15_1.startReplaceableGroup(2058660585);
            int v6_6 = v9_1.getCenter();
            int v9_2 = androidx.compose.ui.Modifier.Companion;
            long v10_7 = androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v9_2, v68_1.Kd());
            v15_1.startReplaceableGroup(733328855);
            int v6_7 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v6_6, 0, v15_1, 6);
            v15_1.startReplaceableGroup(-1323940314);
            int v11_10 = ((androidx.compose.ui.unit.Density) v15_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v12_10 = ((androidx.compose.ui.unit.LayoutDirection) v15_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v13_8 = ((androidx.compose.ui.platform.ViewConfiguration) v15_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v7_6 = v14_1.getConstructor();
            long v10_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v10_7);
            if (v15_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v15_1.startReusableNode();
            if (!v15_1.getInserting()) {
                v15_1.useNode();
            } else {
                v15_1.createNode(v7_6);
            }
            v15_1.disableReusing();
            androidx.compose.runtime.Composer v7_7 = androidx.compose.runtime.Updater.constructor-impl(v15_1);
            androidx.compose.runtime.Updater.set-impl(v7_7, v6_7, v14_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_7, v11_10, v14_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_7, v12_10, v14_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_7, v13_8, v14_1.getSetViewConfiguration());
            v15_1.enableReusing();
            v10_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_1)), v15_1, Integer.valueOf(0));
            v15_1.startReplaceableGroup(2058660585);
            int v0_17 = v8_11;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p62, v15_1, (v4_1 & 14)), p65.b(), androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v9_2, p63, p64), 0, 0, 0, 0, v15_1, 8, 120);
            v29 = v15_1;
            v29.endReplaceableGroup();
            v29.endNode();
            v29.endReplaceableGroup();
            v29.endReplaceableGroup();
            String v8_1 = p65.b();
            long v12_12 = v68_1.ee();
            androidx.compose.ui.text.font.FontWeight v15_0 = androidx.compose.ui.text.font.FontWeight.Companion.getMedium();
            long v17_4 = v68_1.de();
            androidx.compose.ui.text.TextStyle v28 = new androidx.compose.ui.text.TextStyle;
            v28(com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt.TypeLabelBrush, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554430, 0);
            androidx.compose.material3.TextKt.Text--4IGK_g(v8_1, 0, 0, v12_12, 0, v15_0, 0, v17_4, 0, 0, 0, 0, 0, 0, 0, 0, v28, v29, 12782592, 1572864, 65366);
            v29.endReplaceableGroup();
            v29.endNode();
            v29.endReplaceableGroup();
            v29.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v6_14 = v0_17;
        }
        int v9_6 = v29.endRestartGroup();
        if (v9_6 != 0) {
            v9_6.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt$TypeCard$2(p62, p63, p64, p65, p66, v6_14, p69, p70));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$MaterialTypeSheetPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt.MaterialTypeSheetPreview(p0, p1);
        return;
    }

    public static final synthetic void access$TypeCard-ZUYZQmM(int p0, float p1, float p2, com.yunke.helper.ui.newMain.material.model.MaterialMsgType p3, kotlin.jvm.functions.Function0 p4, androidx.compose.ui.Modifier p5, androidx.compose.runtime.Composer p6, int p7, int p8)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialTypeSheetKt.TypeCard-ZUYZQmM(p0, p1, p2, p3, p4, p5, p6, p7, p8);
        return;
    }
}
