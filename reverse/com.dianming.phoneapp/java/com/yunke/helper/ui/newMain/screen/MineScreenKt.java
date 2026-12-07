package com.yunke.helper.ui.newMain.screen;
public final class MineScreenKt {

    private static final void FunctionCard(String p40, java.util.List p41, kotlin.jvm.functions.Function1 p42, androidx.compose.runtime.Composer p43, int p44)
    {
        androidx.compose.runtime.Composer v11_2 = p43.startRestartGroup(-955770891);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-955770891, p44, -1, "com.yunke.helper.ui.newMain.screen.FunctionCard (MineScreen.kt:274)");
        }
        int v12_0 = androidx.compose.ui.Modifier.Companion;
        int v3_0 = com.yunke.helper.compose.theme.AppDimensions.a;
        String v4_1 = ((float) 13);
        int v5_17 = com.yunke.helper.compose.theme.AppColors.a;
        int v9_8 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v12_0, v3_0.ze(), androidx.compose.ui.unit.Dp.constructor-impl(v4_1), androidx.compose.ui.unit.Dp.constructor-impl(v4_1), 0, 8, 0), 0, 1, 0), v3_0.W7(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v3_0.Pe()), 0, v5_17.R0(), v5_17.R0(), 4, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v3_0.Pe())), v5_17.G0(), 0, 2, 0), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 15)), 1, 0);
        v11_2.startReplaceableGroup(-483455358);
        long v13_15 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v11_2, 0);
        v11_2.startReplaceableGroup(-1323940314);
        int v6_17 = ((androidx.compose.ui.unit.Density) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        int v7_8 = ((androidx.compose.ui.unit.LayoutDirection) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        long v8_10 = ((androidx.compose.ui.platform.ViewConfiguration) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.foundation.layout.RowScopeInstance v16_11 = androidx.compose.ui.node.ComposeUiNode.Companion;
        int v10_19 = v16_11.getConstructor();
        int v9_9 = androidx.compose.ui.layout.LayoutKt.materializerOf(v9_8);
        if (v11_2.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v11_2.startReusableNode();
        if (!v11_2.getInserting()) {
            v11_2.useNode();
        } else {
            v11_2.createNode(v10_19);
        }
        v11_2.disableReusing();
        int v10_0 = androidx.compose.runtime.Updater.constructor-impl(v11_2);
        androidx.compose.runtime.Updater.set-impl(v10_0, v13_15, v16_11.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v10_0, v6_17, v16_11.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v10_0, v7_8, v16_11.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v10_0, v8_10, v16_11.getSetViewConfiguration());
        v11_2.enableReusing();
        v9_9.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_2)), v11_2, Integer.valueOf(0));
        v11_2.startReplaceableGroup(2058660585);
        int v33 = -1323940314;
        int v2_1 = 1;
        int v1_0 = 0;
        androidx.compose.runtime.Composer v25_1 = v11_2;
        int v3_3 = 0;
        androidx.compose.material.TextKt.Text--4IGK_g(p40, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v12_0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 18)), 0, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)), 6, 0), v5_17.O3(), v3_0.Ag(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getSemiBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v25_1, ((p44 & 14) | 200112), 0, 131024);
        androidx.compose.runtime.Composer v11_1 = v25_1;
        v11_1.startReplaceableGroup(1157296644);
        String v4_4 = v11_1.changed(p41);
        int v5_7 = v11_1.rememberedValue();
        int v14_3 = 4;
        if ((v4_4 != null) || (v5_7 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
            v5_7 = kotlin.collections.CollectionsKt.chunked(p41, 4);
            v11_1.updateRememberedValue(v5_7);
        }
        v11_1.endReplaceableGroup();
        java.util.List v29_2 = ((java.util.List) v5_7);
        v11_1.startReplaceableGroup(389717225);
        java.util.Iterator v30 = v29_2.iterator();
        int v15_3 = 0;
        while (v30.hasNext()) {
            String v4_10 = v30.next();
            int v31 = (v15_3 + 1);
            if (v15_3 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            java.util.List v32_1 = ((java.util.List) v4_10);
            String v4_12 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, v3_3, v2_1, v1_0);
            v11_1.startReplaceableGroup(693286680);
            int v7_2 = 0;
            int v5_13 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), androidx.compose.ui.Alignment.Companion.getTop(), v11_1, 0);
            int v6_8 = -1323940314;
            v11_1.startReplaceableGroup(-1323940314);
            long v8_3 = ((androidx.compose.ui.unit.Density) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v9_2 = ((androidx.compose.ui.unit.LayoutDirection) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v10_5 = ((androidx.compose.ui.platform.ViewConfiguration) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_3 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v13_5 = v12_3.getConstructor();
            String v4_13 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_12);
            if (v11_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_1.startReusableNode();
            if (!v11_1.getInserting()) {
                v11_1.useNode();
            } else {
                v11_1.createNode(v13_5);
            }
            v11_1.disableReusing();
            long v13_6 = androidx.compose.runtime.Updater.constructor-impl(v11_1);
            androidx.compose.runtime.Updater.set-impl(v13_6, v5_13, v12_3.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_6, v8_3, v12_3.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_6, v9_2, v12_3.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_6, v10_5, v12_3.getSetViewConfiguration());
            v11_1.enableReusing();
            v4_13.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_1)), v11_1, Integer.valueOf(0));
            int v1_9 = 2058660585;
            v11_1.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.RowScopeInstance v16_5 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            v11_1.startReplaceableGroup(2031357250);
            java.util.Iterator v34 = v32_1.iterator();
            while (v34.hasNext()) {
                String v4_23 = ((com.yunke.helper.ui.newMain.MineFunctionUiModel) v34.next());
                long v17_7 = androidx.compose.ui.Modifier.Companion;
                int v22_2 = androidx.compose.foundation.layout.RowScope.weight$default(v16_5, v17_7, 1065353216, 0, 2, 0);
                androidx.compose.foundation.layout.RowScopeInstance v35_1 = v16_5;
                long v8_5 = v17_7;
                v11_1.startReplaceableGroup(511388516);
                int v10_7 = (v11_1.changed(p42) | v11_1.changed(v4_23));
                int v12_5 = v11_1.rememberedValue();
                if ((v10_7 != 0) || (v12_5 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v12_5 = new com.yunke.helper.ui.newMain.screen.MineScreenKt$FunctionCard$1$1$1$1$1$1(p42, v4_23);
                    v11_1.updateRememberedValue(v12_5);
                }
                v11_1.endReplaceableGroup();
                int v10_10 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v22_2, 0, 0, 0, ((kotlin.jvm.functions.Function0) v12_5), 7, 0);
                int v12_8 = androidx.compose.ui.Alignment.Companion.getCenterHorizontally();
                v11_1.startReplaceableGroup(-483455358);
                int v2_4 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v12_8, v11_1, 48);
                v11_1.startReplaceableGroup(v6_8);
                int v3_11 = ((androidx.compose.ui.unit.Density) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v12_11 = ((androidx.compose.ui.unit.LayoutDirection) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v5_20 = ((androidx.compose.ui.platform.ViewConfiguration) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                long v17_9 = androidx.compose.ui.node.ComposeUiNode.Companion;
                int v6_10 = v17_9.getConstructor();
                int v10_11 = androidx.compose.ui.layout.LayoutKt.materializerOf(v10_10);
                if (v11_1.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v11_1.startReusableNode();
                if (!v11_1.getInserting()) {
                    v11_1.useNode();
                } else {
                    v11_1.createNode(v6_10);
                }
                v11_1.disableReusing();
                int v6_11 = androidx.compose.runtime.Updater.constructor-impl(v11_1);
                androidx.compose.runtime.Updater.set-impl(v6_11, v2_4, v17_9.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v6_11, v3_11, v17_9.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v6_11, v12_11, v17_9.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v6_11, v5_20, v17_9.getSetViewConfiguration());
                v11_1.enableReusing();
                v10_11.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_1)), v11_1, Integer.valueOf(v7_2));
                v11_1.startReplaceableGroup(v1_9);
                int v3_13 = com.yunke.helper.compose.theme.AppDimensions.a;
                int v1_13 = v8_5;
                long v17_11 = v4_23;
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(v4_23.e(), v11_1, v7_2), v4_23.f(), androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v8_5, v3_13.Be()), 0, 0, 0, 0, v11_1, 392, 120);
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_13, androidx.compose.ui.unit.Dp.constructor-impl(((float) 2))), v11_1, 6);
                androidx.compose.runtime.Composer v25_3 = v11_1;
                int v1_16 = v15_3;
                androidx.compose.material.TextKt.Text--4IGK_g(v17_11.f(), 0, com.yunke.helper.compose.theme.AppColors.a.O3(), v3_13.wg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v25_3, 3456, 0, 131058);
                v11_1 = v25_3;
                v11_1.endReplaceableGroup();
                v11_1.endNode();
                v11_1.endReplaceableGroup();
                v11_1.endReplaceableGroup();
                v15_3 = v1_16;
                v14_3 = 4;
                v16_5 = v35_1;
                v6_8 = -1323940314;
                v1_9 = 2058660585;
                int v3 = 0;
                v7_2 = 0;
            }
            int v37 = v6_8;
            int v3_7 = v14_3;
            int v1_10 = v15_3;
            androidx.compose.foundation.layout.RowScopeInstance v35_0 = v16_5;
            v11_1.endReplaceableGroup();
            v11_1.startReplaceableGroup(495224159);
            String v4_19 = (4 - v32_1.size());
            int v15_4 = 0;
            while (v15_4 < v4_19) {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(v35_0, androidx.compose.ui.Modifier.Companion, 1065353216, 0, 2, 0), v11_1, 0);
                v15_4++;
            }
            v11_1.endReplaceableGroup();
            v11_1.endReplaceableGroup();
            v11_1.endNode();
            v11_1.endReplaceableGroup();
            v11_1.endReplaceableGroup();
            if (v1_10 < kotlin.collections.CollectionsKt.getLastIndex(v29_2)) {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.ui.Modifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(((float) 13))), v11_1, 6);
            }
            v14_3 = v3_7;
            v15_3 = v31;
            v1_0 = 0;
            v2_1 = 1;
            v3_3 = 0;
        }
        v11_1.endReplaceableGroup();
        v11_1.endReplaceableGroup();
        v11_1.endNode();
        v11_1.endReplaceableGroup();
        v11_1.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        int v1_2 = v11_1.endRestartGroup();
        if (v1_2 != 0) {
            v1_2.updateScope(new com.yunke.helper.ui.newMain.screen.MineScreenKt$FunctionCard$2(p40, p41, p42, p44));
            return;
        } else {
            return;
        }
    }

    private static final void MineHeader(com.yunke.helper.ui.newMain.MineUiState p35, kotlin.jvm.functions.Function0 p36, androidx.compose.runtime.Composer p37, int p38)
    {
        boolean v2_3;
        String v9_9 = p37.startRestartGroup(1822514157);
        if ((p38 & 14) != 0) {
            v2_3 = p38;
        } else {
            boolean v2_2;
            if (!v9_9.changed(p35)) {
                v2_2 = 2;
            } else {
                v2_2 = 4;
            }
            v2_3 = (v2_2 | p38);
        }
        if ((p38 & 112) == 0) {
            androidx.compose.ui.Modifier v3_10;
            if (!v9_9.changedInstance(p36)) {
                v3_10 = 16;
            } else {
                v3_10 = 32;
            }
            v2_3 |= v3_10;
        }
        if (((v2_3 & 91) == 18) && (v9_9.getSkipping())) {
            v9_9.skipToGroupEnd();
            kotlin.jvm.functions.Function0 v1_0 = p36;
            androidx.compose.runtime.Composer v16_2 = v9_9;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1822514157, p38, -1, "com.yunke.helper.ui.newMain.screen.MineHeader (MineScreen.kt:107)");
            }
            v9_9.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v1_3 = v9_9.rememberedValue();
            if (v1_3 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
                kotlin.jvm.functions.Function0 v1_4 = com.yunke.helper.compose.theme.AppColors.a;
                v1_3 = androidx.compose.ui.graphics.Brush$Companion.linearGradient-mHitzGk$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v1_4.I2()), androidx.compose.ui.graphics.Color.box-impl(v1_4.H2())})), 0, 0, 0, 14, 0);
                v9_9.updateRememberedValue(v1_3);
            }
            v9_9.endReplaceableGroup();
            int v10_15 = ((androidx.compose.ui.graphics.Brush) v1_3);
            kotlin.jvm.functions.Function0 v1_7 = androidx.compose.ui.Modifier.Companion;
            boolean v2_33 = ((float) 20);
            boolean v2_34 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v1_7, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(v2_33), androidx.compose.ui.unit.Dp.constructor-impl(((float) 28)), androidx.compose.ui.unit.Dp.constructor-impl(v2_33), 0, 8, 0);
            androidx.compose.ui.Alignment$Companion v19_1 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.ui.Modifier v3_28 = v19_1.getCenterVertically();
            v9_9.startReplaceableGroup(693286680);
            int v20_2 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Modifier v3_0 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v20_2.getStart(), v3_28, v9_9, 48);
            v9_9.startReplaceableGroup(-1323940314);
            com.yunke.helper.compose.theme.AppColors v4_3 = ((androidx.compose.ui.unit.Density) v9_9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_3 = ((androidx.compose.ui.unit.LayoutDirection) v9_9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.runtime.Composer v7_2 = ((androidx.compose.ui.platform.ViewConfiguration) v9_9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v21_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v15_0 = v21_0.getConstructor();
            boolean v2_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_34);
            if (v9_9.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_9.startReusableNode();
            if (!v9_9.getInserting()) {
                v9_9.useNode();
            } else {
                v9_9.createNode(v15_0);
            }
            v9_9.disableReusing();
            int v15_1 = androidx.compose.runtime.Updater.constructor-impl(v9_9);
            androidx.compose.runtime.Updater.set-impl(v15_1, v3_0, v21_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_1, v4_3, v21_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_1, v6_3, v21_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_1, v7_2, v21_0.getSetViewConfiguration());
            v9_9.enableReusing();
            v2_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_9)), v9_9, Integer.valueOf(0));
            v9_9.startReplaceableGroup(2058660585);
            boolean v2_5 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v1_7, 0, 0, 0, p36, 7, 0);
            androidx.compose.ui.Modifier v3_8 = v1_7;
            v1_0 = p36;
            v9_9.startReplaceableGroup(733328855);
            float v5_2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v19_1.getTopStart(), 0, v9_9, 0);
            v9_9.startReplaceableGroup(-1323940314);
            int v6_7 = ((androidx.compose.ui.unit.Density) v9_9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.runtime.Composer v7_6 = ((androidx.compose.ui.unit.LayoutDirection) v9_9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            com.yunke.helper.compose.theme.AppColors v4_9 = ((androidx.compose.ui.platform.ViewConfiguration) v9_9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v12_0 = v21_0.getConstructor();
            boolean v2_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_5);
            if (v9_9.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_9.startReusableNode();
            if (!v9_9.getInserting()) {
                v9_9.useNode();
            } else {
                v9_9.createNode(v12_0);
            }
            v9_9.disableReusing();
            androidx.compose.runtime.Composer v12_1 = androidx.compose.runtime.Updater.constructor-impl(v9_9);
            androidx.compose.runtime.Updater.set-impl(v12_1, v5_2, v21_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_1, v6_7, v21_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_1, v7_6, v21_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_1, v4_9, v21_0.getSetViewConfiguration());
            v9_9.enableReusing();
            v2_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_9)), v9_9, Integer.valueOf(0));
            v9_9.startReplaceableGroup(2058660585);
            androidx.compose.runtime.Composer v12_2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            com.yunke.helper.compose.theme.AppDimensions v34 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v10_0 = v3_8;
            boolean v2_12 = androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.DrawModifierKt.drawBehind(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v3_8, v34.ye()), com.yunke.helper.ui.newMain.screen.MineScreenKt$MineHeader$1$1$1.a), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()), v10_15, 0, 0, 6, 0);
            v9_9.startReplaceableGroup(733328855);
            androidx.compose.ui.Modifier v3_14 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v19_1.getTopStart(), 0, v9_9, 0);
            v9_9.startReplaceableGroup(-1323940314);
            com.yunke.helper.compose.theme.AppColors v4_17 = ((androidx.compose.ui.unit.Density) v9_9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            float v5_10 = ((androidx.compose.ui.unit.LayoutDirection) v9_9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v6_11 = ((androidx.compose.ui.platform.ViewConfiguration) v9_9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v7_8 = v21_0.getConstructor();
            boolean v2_13 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_12);
            if (v9_9.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_9.startReusableNode();
            if (!v9_9.getInserting()) {
                v9_9.useNode();
            } else {
                v9_9.createNode(v7_8);
            }
            float v5_11;
            androidx.compose.runtime.Composer v7_10;
            com.yunke.helper.compose.theme.AppColors v4_19;
            boolean v2_19;
            androidx.compose.ui.Modifier v3_20;
            int v6_12;
            v9_9.disableReusing();
            androidx.compose.runtime.Composer v7_9 = androidx.compose.runtime.Updater.constructor-impl(v9_9);
            androidx.compose.runtime.Updater.set-impl(v7_9, v3_14, v21_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_9, v4_17, v21_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_9, v5_10, v21_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_9, v6_11, v21_0.getSetViewConfiguration());
            v9_9.enableReusing();
            v2_13.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_9)), v9_9, Integer.valueOf(0));
            v9_9.startReplaceableGroup(2058660585);
            boolean v2_15 = p35.k();
            if ((v2_15) && (!kotlin.text.StringsKt.isBlank(v2_15))) {
                v9_9.startReplaceableGroup(1200225842);
                androidx.compose.runtime.Composer v16_3 = v9_9;
                v3_20 = v10_0;
                v2_19 = 0;
                v4_19 = v12_2;
                v5_11 = -1323940314;
                v6_12 = 2058660585;
                com.yunke.helper.compose.components.GlideCircleAvatarKt.GlideCircleAvatar-GQHYyFg(p35.k(), v34.ye(), 0, 2131231659, androidx.compose.ui.unit.Dp.constructor-impl(((float) 0)), 0, v16_3, 24624, 36);
                v7_10 = v16_3;
                v7_10.endReplaceableGroup();
            } else {
                v7_10 = v9_9;
                v3_20 = v10_0;
                v2_19 = 0;
                v4_19 = v12_2;
                v5_11 = -1323940314;
                v6_12 = 2058660585;
                v7_10.startReplaceableGroup(1200225510);
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231659, v7_10, 0), 0, androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v3_20, 0, 1, 0), 0, androidx.compose.ui.layout.ContentScale.Companion.getCrop(), 0, 0, v7_10, 25016, 104);
                v7_10.endReplaceableGroup();
            }
            v7_10.endReplaceableGroup();
            v7_10.endNode();
            v7_10.endReplaceableGroup();
            v7_10.endReplaceableGroup();
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231662, v7_10, v2_19), "编辑资料", androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v4_19.align(v3_20, v19_1.getBottomEnd()), v34.Ae()), 0, 0, 0, 0, v7_10, 56, 120);
            v7_10.endReplaceableGroup();
            v7_10.endNode();
            v7_10.endReplaceableGroup();
            v7_10.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v3_20, androidx.compose.ui.unit.Dp.constructor-impl(((float) 13))), v7_10, 6);
            v7_10.startReplaceableGroup(-483455358);
            com.yunke.helper.compose.theme.AppColors v4_27 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v20_2.getTop(), v19_1.getStart(), v7_10, v2_19);
            v7_10.startReplaceableGroup(v5_11);
            float v5_14 = ((androidx.compose.ui.unit.Density) v7_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v10_11 = ((androidx.compose.ui.unit.LayoutDirection) v7_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v11_8 = ((androidx.compose.ui.platform.ViewConfiguration) v7_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v12_7 = v21_0.getConstructor();
            long v13_9 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_20);
            if (v7_10.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v7_10.startReusableNode();
            if (!v7_10.getInserting()) {
                v7_10.useNode();
            } else {
                v7_10.createNode(v12_7);
            }
            v7_10.disableReusing();
            androidx.compose.runtime.Composer v12_8 = androidx.compose.runtime.Updater.constructor-impl(v7_10);
            androidx.compose.runtime.Updater.set-impl(v12_8, v4_27, v21_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_8, v5_14, v21_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_8, v10_11, v21_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_8, v11_8, v21_0.getSetViewConfiguration());
            v7_10.enableReusing();
            v13_9.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v7_10)), v7_10, Integer.valueOf(v2_19));
            v7_10.startReplaceableGroup(v6_12);
            com.yunke.helper.compose.theme.AppColors v4_34 = com.yunke.helper.compose.theme.AppColors.a;
            androidx.compose.runtime.Composer v30 = v7_10;
            androidx.compose.material.TextKt.Text--4IGK_g(p35.n(), 0, v4_34.A3(), v34.Dg(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getSemiBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v30, 200064, 0, 131026);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_20, androidx.compose.ui.unit.Dp.constructor-impl(((float) 5))), v7_10, 6);
            androidx.compose.material.TextKt.Text--4IGK_g(p35.m(), 0, v4_34.D3(), v34.wg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v30, 3456, 0, 131058);
            v16_2 = v30;
            v16_2.endReplaceableGroup();
            v16_2.endNode();
            v16_2.endReplaceableGroup();
            v16_2.endReplaceableGroup();
            v16_2.endReplaceableGroup();
            v16_2.endNode();
            v16_2.endReplaceableGroup();
            v16_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v2_30 = v16_2.endRestartGroup();
        if (v2_30) {
            v2_30.updateScope(new com.yunke.helper.ui.newMain.screen.MineScreenKt$MineHeader$2(p35, v1_0, p38));
            return;
        } else {
            return;
        }
    }

    public static final void MineScreen(com.yunke.helper.ui.newMain.MineUiState p24, kotlin.jvm.functions.Function0 p25, kotlin.jvm.functions.Function0 p26, kotlin.jvm.functions.Function1 p27, androidx.compose.runtime.Composer p28, int p29)
    {
        java.util.List v5_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "uiState");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "onEditProfile");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "onVipCardClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "onFunctionClick");
        androidx.compose.runtime.Composer v7_0 = p28.startRestartGroup(1797095861);
        if ((p29 & 14) != 0) {
            v5_2 = p29;
        } else {
            java.util.List v5_4;
            if (!v7_0.changed(p24)) {
                v5_4 = 2;
            } else {
                v5_4 = 4;
            }
            v5_2 = (v5_4 | p29);
        }
        if ((p29 & 112) == 0) {
            kotlin.jvm.functions.Function0 v6_14;
            if (!v7_0.changedInstance(p25)) {
                v6_14 = 16;
            } else {
                v6_14 = 32;
            }
            v5_2 |= v6_14;
        }
        if ((p29 & 896) == 0) {
            kotlin.jvm.functions.Function0 v6_17;
            if (!v7_0.changedInstance(p26)) {
                v6_17 = 128;
            } else {
                v6_17 = 256;
            }
            v5_2 |= v6_17;
        }
        if ((p29 & 7168) == 0) {
            kotlin.jvm.functions.Function0 v6_20;
            if (!v7_0.changedInstance(p27)) {
                v6_20 = 1024;
            } else {
                v6_20 = 2048;
            }
            v5_2 |= v6_20;
        }
        if (((v5_2 & 5851) == 1170) && (v7_0.getSkipping())) {
            v7_0.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1797095861, v5_2, -1, "com.yunke.helper.ui.newMain.screen.MineScreen (MineScreen.kt:54)");
            }
            int v4_8 = androidx.compose.ui.Modifier.Companion;
            int v11_5 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v4_8, 0, 1, 0), com.yunke.helper.compose.theme.AppColors.a.G0(), 0, 2, 0);
            v7_0.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v20 = androidx.compose.ui.Alignment.Companion;
            kotlin.jvm.functions.Function1 v12_12 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v20.getTopStart(), 0, v7_0, 0);
            v7_0.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function2 v15_10 = ((androidx.compose.ui.unit.Density) v7_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.runtime.Composer v14_9 = ((androidx.compose.ui.unit.LayoutDirection) v7_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function0 v6_1 = ((androidx.compose.ui.platform.ViewConfiguration) v7_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v22 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v8_0 = v22.getConstructor();
            int v11_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v11_5);
            if (v7_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v7_0.startReusableNode();
            if (!v7_0.getInserting()) {
                v7_0.useNode();
            } else {
                v7_0.createNode(v8_0);
            }
            v7_0.disableReusing();
            int v8_1 = androidx.compose.runtime.Updater.constructor-impl(v7_0);
            androidx.compose.runtime.Updater.set-impl(v8_1, v12_12, v22.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_1, v15_10, v22.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_1, v14_9, v22.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_1, v6_1, v22.getSetViewConfiguration());
            v7_0.enableReusing();
            v11_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v7_0)), v7_0, Integer.valueOf(0));
            v7_0.startReplaceableGroup(2058660585);
            int v17_1 = v7_0;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131230930, v7_0, 0), 0, androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v4_8, 0, 1, 0), 0, androidx.compose.ui.layout.ContentScale.Companion.getFillWidth(), 0, 0, v17_1, 25016, 104);
            int v10_5 = v17_1;
            kotlin.jvm.functions.Function0 v6_7 = androidx.compose.foundation.ScrollKt.verticalScroll$default(com.yunke.helper.compose.components.AppStatusBarPaddingKt.appStatusBarPadding(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v4_8, 0, 1, 0), v10_5, 6), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v10_5, 0, 1), 0, 0, 0, 14, 0);
            v10_5.startReplaceableGroup(-483455358);
            androidx.compose.runtime.Composer v7_5 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v20.getStart(), v10_5, 0);
            v10_5.startReplaceableGroup(-1323940314);
            int v8_9 = ((androidx.compose.ui.unit.Density) v10_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function1 v12_5 = ((androidx.compose.ui.unit.LayoutDirection) v10_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v13_4 = ((androidx.compose.ui.platform.ViewConfiguration) v10_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v14_3 = v22.getConstructor();
            kotlin.jvm.functions.Function0 v6_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_7);
            if (v10_5.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_5.startReusableNode();
            if (!v10_5.getInserting()) {
                v10_5.useNode();
            } else {
                v10_5.createNode(v14_3);
            }
            v10_5.disableReusing();
            androidx.compose.runtime.Composer v14_4 = androidx.compose.runtime.Updater.constructor-impl(v10_5);
            androidx.compose.runtime.Updater.set-impl(v14_4, v7_5, v22.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_4, v8_9, v22.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_4, v12_5, v22.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_4, v13_4, v22.getSetViewConfiguration());
            v10_5.enableReusing();
            v6_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_5)), v10_5, Integer.valueOf(0));
            v10_5.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.screen.MineScreenKt.MineHeader(p24, p25, v10_5, (v5_2 & 126));
            androidx.compose.runtime.Composer v7_11 = v5_2;
            int v10_6 = v7_11;
            v7_0 = v10_5;
            kotlin.jvm.functions.Function1 v12_7 = v4_8;
            com.yunke.helper.ui.newMain.screen.MineScreenKt.VipCard(p24.r(), p24.p(), p24.q(), p26, v7_0, ((v7_11 << 3) & 7168));
            int v4_5 = (((v10_6 >> 3) & 896) | 70);
            com.yunke.helper.ui.newMain.screen.MineScreenKt.FunctionCard("常用功能", p24.l(), p27, v7_0, v4_5);
            com.yunke.helper.ui.newMain.screen.MineScreenKt.FunctionCard("其他功能", p24.o(), p27, v7_0, v4_5);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v12_7, androidx.compose.ui.unit.Dp.constructor-impl(((float) 60))), v7_0, 6);
            v7_0.endReplaceableGroup();
            v7_0.endNode();
            v7_0.endReplaceableGroup();
            v7_0.endReplaceableGroup();
            v7_0.endReplaceableGroup();
            v7_0.endNode();
            v7_0.endReplaceableGroup();
            v7_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        kotlin.jvm.functions.Function0 v6_13 = v7_0.endRestartGroup();
        if (v6_13 != null) {
            v6_13.updateScope(new com.yunke.helper.ui.newMain.screen.MineScreenKt$MineScreen$2(p24, p25, p26, p27, p29));
            return;
        } else {
            return;
        }
    }

    private static final void MineScreenPreview(androidx.compose.runtime.Composer p18, int p19)
    {
        androidx.compose.runtime.Composer v6 = p18.startRestartGroup(1107008572);
        if ((p19 == 0) && (v6.getSkipping())) {
            v6.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1107008572, p19, -1, "com.yunke.helper.ui.newMain.screen.MineScreenPreview (MineScreen.kt:345)");
            }
            com.yunke.helper.ui.newMain.screen.MineScreenKt$MineScreenPreview$4 v2_2 = new com.yunke.helper.ui.newMain.MineUiState;
            v2_2("张晓强", "测试公司-yunkecn", 0, "智能托管版会员", "到期时间 2025-06-08", com.yunke.helper.ui.newMain.model.MineVipTier.h, kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.MineFunctionUiModel[] {new com.yunke.helper.ui.newMain.MineFunctionUiModel("上传日志", 2131231664), new com.yunke.helper.ui.newMain.MineFunctionUiModel("功能介绍", 2131231663), new com.yunke.helper.ui.newMain.MineFunctionUiModel("版本更新", 2131231667), new com.yunke.helper.ui.newMain.MineFunctionUiModel("AI点数明细", 2131231658), new com.yunke.helper.ui.newMain.MineFunctionUiModel("清除缓存", 2131231661)})), kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.MineFunctionUiModel[] {new com.yunke.helper.ui.newMain.MineFunctionUiModel("关于我们", 2131231657), new com.yunke.helper.ui.newMain.MineFunctionUiModel("隐私协议", 2131231665), new com.yunke.helper.ui.newMain.MineFunctionUiModel("注销账户", 2131231660), new com.yunke.helper.ui.newMain.MineFunctionUiModel("在线客服", 2131231666)})), 4, 0);
            com.yunke.helper.ui.newMain.screen.MineScreenKt.MineScreen(v2_2, com.yunke.helper.ui.newMain.screen.MineScreenKt$MineScreenPreview$1.a, com.yunke.helper.ui.newMain.screen.MineScreenKt$MineScreenPreview$2.a, com.yunke.helper.ui.newMain.screen.MineScreenKt$MineScreenPreview$3.a, v6, 3504);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v1_8 = v6.endRestartGroup();
        if (v1_8 != null) {
            v1_8.updateScope(new com.yunke.helper.ui.newMain.screen.MineScreenKt$MineScreenPreview$4(p19));
            return;
        } else {
            return;
        }
    }

    private static final void VipCard(String p65, String p66, com.yunke.helper.ui.newMain.model.MineVipTier p67, kotlin.jvm.functions.Function0 p68, androidx.compose.runtime.Composer p69, int p70)
    {
        float v1_0;
        com.yunke.helper.ui.newMain.model.MineVipTier v3_2;
        androidx.compose.runtime.Composer v13_0 = p69.startRestartGroup(-1517736710);
        if ((p70 & 14) != 0) {
            v1_0 = p65;
            v3_2 = p70;
        } else {
            com.yunke.helper.ui.newMain.model.MineVipTier v3_1;
            v1_0 = p65;
            if (!v13_0.changed(p65)) {
                v3_1 = 2;
            } else {
                v3_1 = 4;
            }
            v3_2 = (v3_1 | p70);
        }
        kotlin.jvm.functions.Function0 v4_1;
        if ((p70 & 112) != 0) {
            v4_1 = p66;
        } else {
            androidx.compose.ui.graphics.painter.Painter v6_1;
            v4_1 = p66;
            if (!v13_0.changed(p66)) {
                v6_1 = 16;
            } else {
                v6_1 = 32;
            }
            v3_2 |= v6_1;
        }
        androidx.compose.ui.graphics.painter.Painter v6_9;
        if ((p70 & 896) != 0) {
            v6_9 = p67;
        } else {
            int v7_10;
            v6_9 = p67;
            if (!v13_0.changed(p67)) {
                v7_10 = 128;
            } else {
                v7_10 = 256;
            }
            v3_2 |= v7_10;
        }
        int v7_16;
        if ((p70 & 7168) != 0) {
            v7_16 = p68;
        } else {
            androidx.compose.ui.Modifier v8_21;
            v7_16 = p68;
            if (!v13_0.changedInstance(p68)) {
                v8_21 = 1024;
            } else {
                v8_21 = 2048;
            }
            v3_2 |= v8_21;
        }
        if (((v3_2 & 5851) == 1170) && (v13_0.getSkipping())) {
            v13_0.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1517736710, v3_2, -1, "com.yunke.helper.ui.newMain.screen.VipCard (MineScreen.kt:197)");
            }
            int v14_22 = androidx.compose.ui.Modifier.Companion;
            boolean v0_6 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.ui.Modifier v8_31 = v14_22;
            float v2_17 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v14_22, v0_6.ze(), androidx.compose.ui.unit.Dp.constructor-impl(((float) 2)), v0_6.ze(), 0, 8, 0), 0, 1, 0), 0, 0, 0, v7_16, 7, 0);
            v13_0.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v31 = androidx.compose.ui.Alignment.Companion;
            int v12_10 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v31.getTopStart(), 0, v13_0, 0);
            v13_0.startReplaceableGroup(-1323940314);
            int v14_1 = ((androidx.compose.ui.unit.Density) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v15_2 = ((androidx.compose.ui.unit.LayoutDirection) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v7_2 = ((androidx.compose.ui.platform.ViewConfiguration) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v22_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v9_0 = v22_0.getConstructor();
            float v2_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_17);
            if (v13_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_0.startReusableNode();
            if (!v13_0.getInserting()) {
                v13_0.useNode();
            } else {
                v13_0.createNode(v9_0);
            }
            v13_0.disableReusing();
            int v9_1 = androidx.compose.runtime.Updater.constructor-impl(v13_0);
            androidx.compose.runtime.Updater.set-impl(v9_1, v12_10, v22_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_1, v14_1, v22_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_1, v15_2, v22_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_1, v7_2, v22_0.getSetViewConfiguration());
            v13_0.enableReusing();
            v2_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_0)), v13_0, Integer.valueOf(0));
            v13_0.startReplaceableGroup(2058660585);
            int v14_2 = v8_31;
            int v12_0 = v14_2;
            int v10_7 = androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v14_2, 0, v0_6.Ee(), 0, 0, 13, 0), 0, 1, 0), v0_6.Ce()), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 12))));
            v13_0.startReplaceableGroup(733328855);
            int v14_11 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v31.getTopStart(), 0, v13_0, 0);
            v13_0.startReplaceableGroup(-1323940314);
            int v15_7 = ((androidx.compose.ui.unit.Density) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v9_6 = ((androidx.compose.ui.unit.LayoutDirection) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_2 = ((androidx.compose.ui.platform.ViewConfiguration) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.Modifier v8_1 = v22_0.getConstructor();
            int v10_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v10_7);
            if (v13_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_0.startReusableNode();
            if (!v13_0.getInserting()) {
                v13_0.useNode();
            } else {
                v13_0.createNode(v8_1);
            }
            v13_0.disableReusing();
            androidx.compose.ui.Modifier v8_2 = androidx.compose.runtime.Updater.constructor-impl(v13_0);
            androidx.compose.runtime.Updater.set-impl(v8_2, v14_11, v22_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_2, v15_7, v22_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_2, v9_6, v22_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_2, v11_2, v22_0.getSetViewConfiguration());
            v13_0.enableReusing();
            v10_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_0)), v13_0, Integer.valueOf(0));
            v13_0.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.screen.MineScreenKt$VipCard$2 v69_1 = v0_6;
            boolean v0_1 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            float v2_11 = v12_0;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(v6_9.b(), v13_0, 0), 0, androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v12_0, 0, 1, 0), 0, androidx.compose.ui.layout.ContentScale.Companion.getFillBounds(), 0, 0, v13_0, 25016, 104);
            androidx.compose.ui.graphics.painter.Painter v6_10 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v0_1.align(v2_11, v31.getTopStart()), androidx.compose.ui.unit.Dp.constructor-impl(((float) 13)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 20)), 0, 0, 12, 0);
            v13_0.startReplaceableGroup(-483455358);
            int v7_8 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Modifier v8_7 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v7_8.getTop(), v31.getStart(), v13_0, 0);
            v13_0.startReplaceableGroup(-1323940314);
            int v10_14 = ((androidx.compose.ui.unit.Density) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v11_7 = ((androidx.compose.ui.unit.LayoutDirection) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_4 = ((androidx.compose.ui.platform.ViewConfiguration) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v14_14 = v22_0.getConstructor();
            androidx.compose.ui.graphics.painter.Painter v6_11 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_10);
            if (v13_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_0.startReusableNode();
            if (!v13_0.getInserting()) {
                v13_0.useNode();
            } else {
                v13_0.createNode(v14_14);
            }
            v13_0.disableReusing();
            int v14_15 = androidx.compose.runtime.Updater.constructor-impl(v13_0);
            androidx.compose.runtime.Updater.set-impl(v14_15, v8_7, v22_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_15, v10_14, v22_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_15, v11_7, v22_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_15, v12_4, v22_0.getSetViewConfiguration());
            v13_0.enableReusing();
            v6_11.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_0)), v13_0, Integer.valueOf(0));
            v13_0.startReplaceableGroup(2058660585);
            androidx.compose.ui.graphics.painter.Painter v6_13 = v31.getCenterVertically();
            v13_0.startReplaceableGroup(693286680);
            androidx.compose.ui.graphics.painter.Painter v6_14 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v7_8.getStart(), v6_13, v13_0, 48);
            v13_0.startReplaceableGroup(-1323940314);
            int v7_15 = ((androidx.compose.ui.unit.Density) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier v8_17 = ((androidx.compose.ui.unit.LayoutDirection) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v9_14 = ((androidx.compose.ui.platform.ViewConfiguration) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v10_16 = v22_0.getConstructor();
            int v11_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_11);
            if (v13_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_0.startReusableNode();
            if (!v13_0.getInserting()) {
                v13_0.useNode();
            } else {
                v13_0.createNode(v10_16);
            }
            v13_0.disableReusing();
            int v10_17 = androidx.compose.runtime.Updater.constructor-impl(v13_0);
            androidx.compose.runtime.Updater.set-impl(v10_17, v6_14, v22_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_17, v7_15, v22_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_17, v8_17, v22_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_17, v9_14, v22_0.getSetViewConfiguration());
            v13_0.enableReusing();
            v11_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_0)), v13_0, Integer.valueOf(0));
            v13_0.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p67.d(), v13_0, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v2_11, v69_1.Ge()), 0, 0, 0, 0, v13_0, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v2_11, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4620130267728707584))), v13_0, 6);
            int v10_19 = v69_1.Bg();
            androidx.compose.ui.graphics.painter.Painter v6_28 = androidx.compose.ui.text.font.FontWeight.Companion.getMedium();
            int v26_1 = new androidx.compose.ui.text.TextStyle;
            v26_1(androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, p67.f(), 0, 0, 0, 14, 0), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554430, 0);
            androidx.compose.runtime.Composer v27_1 = v13_0;
            androidx.compose.material.TextKt.Text--4IGK_g(v1_0, 0, 0, v10_19, 0, v6_28, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26_1, v27_1, ((v3_2 & 14) | 199680), 0, 65494);
            androidx.compose.runtime.Composer v13_2 = v27_1;
            v13_2.endReplaceableGroup();
            v13_2.endNode();
            v13_2.endReplaceableGroup();
            v13_2.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v2_11, androidx.compose.ui.unit.Dp.constructor-impl(((float) 6))), v13_2, 6);
            androidx.compose.material.TextKt.Text--4IGK_g(v4_1, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v2_11, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4609434218613702656)), 0, 0, 0, 14, 0), p67.e(), v69_1.vg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v27_1, (((v3_2 >> 3) & 14) | 3120), 0, 131056);
            v13_0 = v27_1;
            v13_0.endReplaceableGroup();
            v13_0.endNode();
            v13_0.endReplaceableGroup();
            v13_0.endReplaceableGroup();
            v13_0.endReplaceableGroup();
            v13_0.endNode();
            v13_0.endReplaceableGroup();
            v13_0.endReplaceableGroup();
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p67.c(), v13_0, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v0_1.align(v2_11, v31.getTopEnd()), v69_1.Fe(), v69_1.De()), 0, 0, 0, 0, v13_0, 56, 120);
            v13_0.endReplaceableGroup();
            v13_0.endNode();
            v13_0.endReplaceableGroup();
            v13_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.ui.graphics.painter.Painter v6_34 = v13_0.endRestartGroup();
        if (v6_34 != null) {
            v6_34.updateScope(new com.yunke.helper.ui.newMain.screen.MineScreenKt$VipCard$2(p65, p66, p67, p68, p70));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$FunctionCard(String p0, java.util.List p1, kotlin.jvm.functions.Function1 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.screen.MineScreenKt.FunctionCard(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$MineHeader(com.yunke.helper.ui.newMain.MineUiState p0, kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.screen.MineScreenKt.MineHeader(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$MineScreenPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.screen.MineScreenKt.MineScreenPreview(p0, p1);
        return;
    }

    public static final synthetic void access$VipCard(String p0, String p1, com.yunke.helper.ui.newMain.model.MineVipTier p2, kotlin.jvm.functions.Function0 p3, androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.ui.newMain.screen.MineScreenKt.VipCard(p0, p1, p2, p3, p4, p5);
        return;
    }
}
