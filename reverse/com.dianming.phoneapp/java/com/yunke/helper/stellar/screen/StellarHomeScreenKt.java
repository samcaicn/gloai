package com.yunke.helper.stellar.screen;
public final class StellarHomeScreenKt {

    private static final void CommandSection(String p72, kotlin.jvm.functions.Function1 p73, String p74, boolean p75, kotlin.jvm.functions.Function0 p76, androidx.compose.runtime.Composer p77, int p78)
    {
        androidx.compose.foundation.shape.RoundedCornerShape v3_0;
        androidx.compose.runtime.Composer v10_2 = p77.startRestartGroup(1797621925);
        if ((p78 & 14) != 0) {
            v3_0 = p78;
        } else {
            androidx.compose.foundation.shape.RoundedCornerShape v3_2;
            if (!v10_2.changed(p72)) {
                v3_2 = 2;
            } else {
                v3_2 = 4;
            }
            v3_0 = (v3_2 | p78);
        }
        if ((p78 & 112) == 0) {
            long v9_4;
            if (!v10_2.changedInstance(p73)) {
                v9_4 = 16;
            } else {
                v9_4 = 32;
            }
            v3_0 |= v9_4;
        }
        if ((p78 & 896) == 0) {
            long v11_13;
            if (!v10_2.changed(p74)) {
                v11_13 = 128;
            } else {
                v11_13 = 256;
            }
            v3_0 |= v11_13;
        }
        if ((p78 & 7168) == 0) {
            long v11_17;
            if (!v10_2.changed(p75)) {
                v11_17 = 1024;
            } else {
                v11_17 = 2048;
            }
            v3_0 |= v11_17;
        }
        if ((57344 & p78) == 0) {
            long v11_23;
            if (!v10_2.changedInstance(p76)) {
                v11_23 = 8192;
            } else {
                v11_23 = 16384;
            }
            v3_0 |= v11_23;
        }
        if (((46811 & v3_0) == 9362) && (v10_2.getSkipping())) {
            v10_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1797621925, v3_0, -1, "com.yunke.helper.stellar.screen.CommandSection (StellarHomeScreen.kt:216)");
            }
            boolean v0_16 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppColors v32 = com.yunke.helper.compose.theme.AppColors.a;
            androidx.compose.ui.Modifier v8_34 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_16, 0, 1, 0), v32.G0(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)))), androidx.compose.ui.unit.Dp.constructor-impl(((float) 15)));
            v10_2.startReplaceableGroup(-483455358);
            androidx.compose.foundation.layout.Arrangement v33 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Alignment$Companion v34 = androidx.compose.ui.Alignment.Companion;
            long v9_0 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v33.getTop(), v34.getStart(), v10_2, 0);
            v10_2.startReplaceableGroup(-1323940314);
            long v11_4 = ((androidx.compose.ui.unit.Density) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_2 = ((androidx.compose.ui.unit.LayoutDirection) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v13_2 = ((androidx.compose.ui.platform.ViewConfiguration) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v35 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v14_1 = v35.getConstructor();
            androidx.compose.ui.Modifier v8_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v8_34);
            if (v10_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_2.startReusableNode();
            if (!v10_2.getInserting()) {
                v10_2.useNode();
            } else {
                v10_2.createNode(v14_1);
            }
            v10_2.disableReusing();
            int v14_2 = androidx.compose.runtime.Updater.constructor-impl(v10_2);
            androidx.compose.runtime.Updater.set-impl(v14_2, v9_0, v35.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_2, v11_4, v35.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_2, v12_2, v35.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_2, v13_2, v35.getSetViewConfiguration());
            v10_2.enableReusing();
            v8_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_2)), v10_2, Integer.valueOf(0));
            v10_2.startReplaceableGroup(2058660585);
            androidx.compose.runtime.Composer v28_0 = v10_2;
            String v77_1 = v3_0;
            androidx.compose.material3.TextKt.Text--4IGK_g("特权命令", 0, v32.O3(), androidx.compose.ui.unit.TextUnitKt.getSp(16), 0, androidx.compose.ui.text.font.FontWeight.Companion.getBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v28_0, 200070, 0, 131026);
            androidx.compose.runtime.Composer v10_0 = v28_0;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_16, androidx.compose.ui.unit.Dp.constructor-impl(((float) 10))), v10_0, 6);
            int v27_2 = androidx.compose.ui.text.font.FontFamily.Companion;
            int v23_3 = v28_0;
            androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField(p72, p73, androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_16, 0, 1, 0), v32.Q3(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 5)))), androidx.compose.ui.unit.Dp.constructor-impl(((float) 13)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 12))), 0, 0, androidx.compose.ui.text.TextStyle.copy-CXVQc50$default(((androidx.compose.ui.text.TextStyle) v10_0.consume(androidx.compose.material3.TextKt.getLocalTextStyle())), v32.O3(), androidx.compose.ui.unit.TextUnitKt.getSp(14), 0, 0, 0, v27_2.getMonospace(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194268, 0), 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, v23_3, (((v77_1 & 14) | 100663296) | (v77_1 & 112)), 0, 65240);
            v10_2 = v23_3;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_16, androidx.compose.ui.unit.Dp.constructor-impl(((float) 12))), v10_2, 6);
            String v7_16 = v34.getCenterVertically();
            v10_2.startReplaceableGroup(693286680);
            String v7_17 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v33.getStart(), v7_16, v10_2, 48);
            v10_2.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v8_13 = ((androidx.compose.ui.unit.Density) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v9_12 = ((androidx.compose.ui.unit.LayoutDirection) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v11_12 = ((androidx.compose.ui.platform.ViewConfiguration) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_4 = v35.getConstructor();
            int v13_9 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_16);
            if (v10_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_2.startReusableNode();
            if (!v10_2.getInserting()) {
                v10_2.useNode();
            } else {
                v10_2.createNode(v12_4);
            }
            boolean v0_3;
            v10_2.disableReusing();
            int v12_5 = androidx.compose.runtime.Updater.constructor-impl(v10_2);
            androidx.compose.runtime.Updater.set-impl(v12_5, v7_17, v35.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_5, v8_13, v35.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_5, v9_12, v35.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_5, v11_12, v35.getSetViewConfiguration());
            v10_2.enableReusing();
            v13_9.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_2)), v10_2, Integer.valueOf(0));
            v10_2.startReplaceableGroup(2058660585);
            int v14_12 = v0_16;
            String v7_24 = v14_12;
            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v14_12, 1065353216, 0, 2, 0), v10_2, 0);
            v10_2.startReplaceableGroup(-73040541);
            if (!p75) {
                v0_3 = v7_24;
            } else {
                int v14_13 = v10_2;
                v0_3 = v7_24;
                androidx.compose.material3.ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v7_24, androidx.compose.ui.unit.Dp.constructor-impl(((float) 18))), androidx.compose.ui.unit.Dp.constructor-impl(((float) 18))), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 2)), 0, 0, v14_13, 390, 26);
                v10_2 = v14_13;
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v0_3, androidx.compose.ui.unit.Dp.constructor-impl(((float) 8))), v10_2, 6);
            }
            String v7_30;
            v10_2.endReplaceableGroup();
            if (!p75) {
                v7_30 = "执行";
            } else {
                v7_30 = "执行中";
            }
            androidx.compose.ui.Modifier v8_23 = Boolean.valueOf(p75);
            v10_2.startReplaceableGroup(511388516);
            androidx.compose.ui.Modifier v8_25 = (v10_2.changed(v8_23) | v10_2.changed(p76));
            long v9_15 = v10_2.rememberedValue();
            if ((v8_25 != null) || (v9_15 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v9_15 = new com.yunke.helper.stellar.screen.StellarHomeScreenKt$a(p75, p76);
                v10_2.updateRememberedValue(v9_15);
            }
            v10_2.endReplaceableGroup();
            com.yunke.helper.compose.components.ButtonsKt.StartBtn(v7_30, ((kotlin.jvm.functions.Function0) v9_15), 0, v10_2, 0, 4);
            v10_2.endReplaceableGroup();
            v10_2.endNode();
            v10_2.endReplaceableGroup();
            v10_2.endReplaceableGroup();
            v10_2.startReplaceableGroup(-448778726);
            if (p74.length() > 0) {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_3, androidx.compose.ui.unit.Dp.constructor-impl(((float) 12))), v10_2, 6);
                androidx.compose.runtime.Composer v28_2 = v10_2;
                androidx.compose.material3.TextKt.Text--4IGK_g(p74, androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_3, 0, 1, 0), v32.Q3(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 5)))), androidx.compose.ui.unit.Dp.constructor-impl(((float) 13))), v32.O3(), androidx.compose.ui.unit.TextUnitKt.getSp(12), 0, 0, v27_2.getMonospace(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v28_2, (((v77_1 >> 6) & 14) | 3456), 0, 130992);
                v10_2 = v28_2;
            }
            v10_2.endReplaceableGroup();
            v10_2.endReplaceableGroup();
            v10_2.endNode();
            v10_2.endReplaceableGroup();
            v10_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        String v7_37 = v10_2.endRestartGroup();
        if (v7_37 != null) {
            v7_37.updateScope(new com.yunke.helper.stellar.screen.StellarHomeScreenKt$b(p72, p73, p74, p75, p76, p78));
            return;
        } else {
            return;
        }
    }

    private static final void FreezerDebugSection(boolean p41, kotlin.jvm.functions.Function0 p42, kotlin.jvm.functions.Function0 p43, kotlin.jvm.functions.Function0 p44, androidx.compose.runtime.Composer p45, int p46)
    {
        String v6_0;
        kotlin.jvm.functions.Function0 v4_9 = p44;
        androidx.compose.runtime.Composer v9_1 = p45.startRestartGroup(1660713289);
        if ((p46 & 14) != 0) {
            v6_0 = p46;
        } else {
            String v6_4;
            if (!v9_1.changed(p41)) {
                v6_4 = 2;
            } else {
                v6_4 = 4;
            }
            v6_0 = (v6_4 | p46);
        }
        if ((p46 & 112) == 0) {
            int v8_4;
            if (!v9_1.changedInstance(p42)) {
                v8_4 = 16;
            } else {
                v8_4 = 32;
            }
            v6_0 |= v8_4;
        }
        if ((p46 & 896) == 0) {
            int v8_9;
            if (!v9_1.changedInstance(p43)) {
                v8_9 = 128;
            } else {
                v8_9 = 256;
            }
            v6_0 |= v8_9;
        }
        if ((p46 & 7168) == 0) {
            int v8_15;
            if (!v9_1.changedInstance(p44)) {
                v8_15 = 1024;
            } else {
                v8_15 = 2048;
            }
            v6_0 |= v8_15;
        }
        if (((v6_0 & 5851) == 1170) && (v9_1.getSkipping())) {
            v9_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1660713289, v6_0, -1, "com.yunke.helper.stellar.screen.FreezerDebugSection (StellarHomeScreen.kt:173)");
            }
            boolean v0_11 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppColors v31 = com.yunke.helper.compose.theme.AppColors.a;
            String v6_36 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_11, 0, 1, 0), v31.G0(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)))), androidx.compose.ui.unit.Dp.constructor-impl(((float) 15)));
            v9_1.startReplaceableGroup(-483455358);
            int v11_21 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Alignment$Companion v32 = androidx.compose.ui.Alignment.Companion;
            kotlin.jvm.functions.Function2 v12_9 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v11_21.getTop(), v32.getStart(), v9_1, 0);
            v9_1.startReplaceableGroup(-1323940314);
            int v15_13 = ((androidx.compose.ui.unit.Density) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function0 v7_0 = ((androidx.compose.ui.unit.LayoutDirection) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v10_2 = ((androidx.compose.ui.platform.ViewConfiguration) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v33 = androidx.compose.ui.node.ComposeUiNode.Companion;
            com.yunke.helper.stellar.screen.StellarHomeScreenKt$f v13_0 = v33.getConstructor();
            String v6_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_36);
            if (v9_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_1.startReusableNode();
            if (!v9_1.getInserting()) {
                v9_1.useNode();
            } else {
                v9_1.createNode(v13_0);
            }
            v9_1.disableReusing();
            com.yunke.helper.stellar.screen.StellarHomeScreenKt$f v13_1 = androidx.compose.runtime.Updater.constructor-impl(v9_1);
            androidx.compose.runtime.Updater.set-impl(v13_1, v12_9, v33.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_1, v15_13, v33.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_1, v7_0, v33.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_1, v10_2, v33.getSetViewConfiguration());
            v9_1.enableReusing();
            v6_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_1)), v9_1, Integer.valueOf(0));
            v9_1.startReplaceableGroup(2058660585);
            androidx.compose.runtime.Composer v27 = v9_1;
            kotlin.jvm.functions.Function0 v4_0 = v11_21;
            androidx.compose.material3.TextKt.Text--4IGK_g("Freezer 调试", 0, v31.O3(), androidx.compose.ui.unit.TextUnitKt.getSp(16), 0, androidx.compose.ui.text.font.FontWeight.Companion.getBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v27, 200070, 0, 131026);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_11, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4))), v27, 6);
            androidx.compose.material3.TextKt.Text--4IGK_g("后台卡住时先点\"关闭\"再复测；结果追加在下方命令输出区", 0, v31.J3(), androidx.compose.ui.unit.TextUnitKt.getSp(13), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v27, 3462, 0, 131058);
            v9_1 = v27;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_11, androidx.compose.ui.unit.Dp.constructor-impl(((float) 12))), v9_1, 6);
            kotlin.jvm.functions.Function0 v4_1 = v4_0.spacedBy-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)));
            v9_1.startReplaceableGroup(693286680);
            kotlin.jvm.functions.Function0 v4_2 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v4_1, v32.getTop(), v9_1, 6);
            v9_1.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.SkippableUpdater v5_8 = ((androidx.compose.ui.unit.Density) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            String v6_17 = ((androidx.compose.ui.unit.LayoutDirection) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function0 v7_10 = ((androidx.compose.ui.platform.ViewConfiguration) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_5 = v33.getConstructor();
            int v10_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_11);
            if (v9_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_1.startReusableNode();
            if (!v9_1.getInserting()) {
                v9_1.useNode();
            } else {
                v9_1.createNode(v8_5);
            }
            v9_1.disableReusing();
            int v8_7 = androidx.compose.runtime.Updater.constructor-impl(v9_1);
            androidx.compose.runtime.Updater.set-impl(v8_7, v4_2, v33.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_7, v5_8, v33.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_7, v6_17, v33.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_7, v7_10, v33.getSetViewConfiguration());
            v9_1.enableReusing();
            v10_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_1)), v9_1, Integer.valueOf(0));
            v9_1.startReplaceableGroup(2058660585);
            kotlin.jvm.functions.Function2 v12_4 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            com.yunke.helper.stellar.screen.StellarHomeScreenKt$f v13_5 = v0_11;
            boolean v0_0 = androidx.compose.foundation.layout.RowScope.weight$default(v12_4, v13_5, 1065353216, 0, 2, 0);
            v9_1.startReplaceableGroup(733328855);
            String v6_19 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v32.getTopStart(), 0, v9_1, 0);
            v9_1.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function0 v7_13 = ((androidx.compose.ui.unit.Density) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v8_12 = ((androidx.compose.ui.unit.LayoutDirection) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v10_11 = ((androidx.compose.ui.platform.ViewConfiguration) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_3 = v33.getConstructor();
            boolean v0_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_0);
            if (v9_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_1.startReusableNode();
            if (!v9_1.getInserting()) {
                v9_1.useNode();
            } else {
                v9_1.createNode(v11_3);
            }
            boolean v0_2;
            v9_1.disableReusing();
            int v11_4 = androidx.compose.runtime.Updater.constructor-impl(v9_1);
            androidx.compose.runtime.Updater.set-impl(v11_4, v6_19, v33.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_4, v7_13, v33.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_4, v8_12, v33.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_4, v10_11, v33.getSetViewConfiguration());
            v9_1.enableReusing();
            v0_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_1)), v9_1, Integer.valueOf(0));
            v9_1.startReplaceableGroup(2058660585);
            if (!p41) {
                v0_2 = "关闭";
            } else {
                v0_2 = "执行中";
            }
            String v6_25 = v0_2;
            boolean v0_3 = Boolean.valueOf(p41);
            v9_1.startReplaceableGroup(511388516);
            boolean v0_5 = (v9_1.changed(v0_3) | v9_1.changed(p42));
            kotlin.jvm.functions.Function0 v7_16 = v9_1.rememberedValue();
            if ((v0_5) || (v7_16 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v7_16 = new com.yunke.helper.stellar.screen.StellarHomeScreenKt$c(p41, p42);
                v9_1.updateRememberedValue(v7_16);
            }
            v9_1.endReplaceableGroup();
            com.yunke.helper.compose.components.ButtonsKt.StartBtn(v6_25, ((kotlin.jvm.functions.Function0) v7_16), 0, v9_1, 0, 4);
            v9_1.endReplaceableGroup();
            v9_1.endNode();
            v9_1.endReplaceableGroup();
            v9_1.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v7_19 = androidx.compose.foundation.layout.RowScope.weight$default(v12_4, v13_5, 1065353216, 0, 2, 0);
            v9_1.startReplaceableGroup(733328855);
            int v8_18 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v32.getTopStart(), 0, v9_1, 0);
            v9_1.startReplaceableGroup(-1323940314);
            int v10_15 = ((androidx.compose.ui.unit.Density) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v11_8 = ((androidx.compose.ui.unit.LayoutDirection) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v14_8 = ((androidx.compose.ui.platform.ViewConfiguration) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v15_8 = v33.getConstructor();
            kotlin.jvm.functions.Function0 v7_20 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_19);
            if (v9_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_1.startReusableNode();
            if (!v9_1.getInserting()) {
                v9_1.useNode();
            } else {
                v9_1.createNode(v15_8);
            }
            v9_1.disableReusing();
            int v15_9 = androidx.compose.runtime.Updater.constructor-impl(v9_1);
            androidx.compose.runtime.Updater.set-impl(v15_9, v8_18, v33.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_9, v10_15, v33.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_9, v11_8, v33.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_9, v14_8, v33.getSetViewConfiguration());
            v9_1.enableReusing();
            v7_20.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_1)), v9_1, Integer.valueOf(0));
            v9_1.startReplaceableGroup(2058660585);
            com.yunke.helper.stellar.screen.StellarHomeScreenKt$e v3_8 = Boolean.valueOf(p41);
            v9_1.startReplaceableGroup(511388516);
            com.yunke.helper.stellar.screen.StellarHomeScreenKt$e v3_10 = (v9_1.changed(v3_8) | v9_1.changed(p43));
            kotlin.jvm.functions.Function0 v7_22 = v9_1.rememberedValue();
            if ((v3_10 != null) || (v7_22 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v7_22 = new com.yunke.helper.stellar.screen.StellarHomeScreenKt$d(p41, p43);
                v9_1.updateRememberedValue(v7_22);
            }
            v9_1.endReplaceableGroup();
            com.yunke.helper.compose.components.ButtonsKt.StartBtn("恢复", ((kotlin.jvm.functions.Function0) v7_22), 0, v9_1, 6, 4);
            v9_1.endReplaceableGroup();
            v9_1.endNode();
            v9_1.endReplaceableGroup();
            v9_1.endReplaceableGroup();
            String v6_28 = androidx.compose.foundation.layout.RowScope.weight$default(v12_4, v13_5, 1065353216, 0, 2, 0);
            v9_1.startReplaceableGroup(733328855);
            androidx.compose.runtime.SkippableUpdater v5_13 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v32.getTopStart(), 0, v9_1, 0);
            v9_1.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function0 v7_28 = ((androidx.compose.ui.unit.Density) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v8_26 = ((androidx.compose.ui.unit.LayoutDirection) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v10_19 = ((androidx.compose.ui.platform.ViewConfiguration) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_11 = v33.getConstructor();
            String v6_29 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_28);
            if (v9_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_1.startReusableNode();
            if (!v9_1.getInserting()) {
                v9_1.useNode();
            } else {
                v9_1.createNode(v11_11);
            }
            v9_1.disableReusing();
            int v11_13 = androidx.compose.runtime.Updater.constructor-impl(v9_1);
            androidx.compose.runtime.Updater.set-impl(v11_13, v5_13, v33.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_13, v7_28, v33.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_13, v8_26, v33.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_13, v10_19, v33.getSetViewConfiguration());
            v9_1.enableReusing();
            v6_29.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_1)), v9_1, Integer.valueOf(0));
            v9_1.startReplaceableGroup(2058660585);
            boolean v0_13 = Boolean.valueOf(p41);
            v9_1.startReplaceableGroup(511388516);
            v4_9 = p44;
            boolean v0_15 = (v9_1.changed(v0_13) | v9_1.changed(p44));
            com.yunke.helper.stellar.screen.StellarHomeScreenKt$e v3_15 = v9_1.rememberedValue();
            if ((v0_15) || (v3_15 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v3_15 = new com.yunke.helper.stellar.screen.StellarHomeScreenKt$e(p41, p44);
                v9_1.updateRememberedValue(v3_15);
            }
            v9_1.endReplaceableGroup();
            com.yunke.helper.compose.components.ButtonsKt.StartBtn("查询", ((kotlin.jvm.functions.Function0) v3_15), 0, v9_1, 6, 4);
            v9_1.endReplaceableGroup();
            v9_1.endNode();
            v9_1.endReplaceableGroup();
            v9_1.endReplaceableGroup();
            v9_1.endReplaceableGroup();
            v9_1.endNode();
            v9_1.endReplaceableGroup();
            v9_1.endReplaceableGroup();
            v9_1.endReplaceableGroup();
            v9_1.endNode();
            v9_1.endReplaceableGroup();
            v9_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        String v6_34 = v9_1.endRestartGroup();
        if (v6_34 != null) {
            v6_34.updateScope(new com.yunke.helper.stellar.screen.StellarHomeScreenKt$f(p41, p42, p43, v4_9, p46));
            return;
        } else {
            return;
        }
    }

    private static final void StatusCard(com.yunke.helper.stellar.StellarState p33, kotlin.jvm.functions.Function0 p34, kotlin.jvm.functions.Function0 p35, kotlin.jvm.functions.Function0 p36, androidx.compose.runtime.Composer p37, int p38)
    {
        float v2_5;
        androidx.compose.runtime.Composer v9 = p37.startRestartGroup(742515988);
        if ((p38 & 14) != 0) {
            v2_5 = p38;
        } else {
            float v2_4;
            if (!v9.changed(p33)) {
                v2_4 = 2;
            } else {
                v2_4 = 4;
            }
            v2_5 = (v2_4 | p38);
        }
        if ((p38 & 112) == 0) {
            String v6_1;
            if (!v9.changedInstance(p34)) {
                v6_1 = 16;
            } else {
                v6_1 = 32;
            }
            v2_5 |= v6_1;
        }
        if ((p38 & 896) == 0) {
            kotlin.jvm.functions.Function0 v7_6;
            if (!v9.changedInstance(p35)) {
                v7_6 = 128;
            } else {
                v7_6 = 256;
            }
            v2_5 |= v7_6;
        }
        if ((p38 & 7168) == 0) {
            int v8_13;
            if (!v9.changedInstance(p36)) {
                v8_13 = 1024;
            } else {
                v8_13 = 2048;
            }
            v2_5 |= v8_13;
        }
        if (((v2_5 & 5851) == 1170) && (v9.getSkipping())) {
            v9.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(742515988, v2_5, -1, "com.yunke.helper.stellar.screen.StatusCard (StellarHomeScreen.kt:107)");
            }
            int v0_16 = androidx.compose.ui.Modifier.Companion;
            int v10_8 = com.yunke.helper.compose.theme.AppColors.a;
            int v8_21 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_16, 0, 1, 0), v10_8.G0(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)))), androidx.compose.ui.unit.Dp.constructor-impl(((float) 15)));
            v9.startReplaceableGroup(-483455358);
            int v11_12 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            int v14_6 = androidx.compose.ui.Alignment.Companion;
            int v12_3 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v11_12.getTop(), v14_6.getStart(), v9, 0);
            v9.startReplaceableGroup(-1323940314);
            String v4_0 = ((androidx.compose.ui.unit.Density) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v15_2 = ((androidx.compose.ui.unit.LayoutDirection) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v32 = v2_5;
            float v2_3 = ((androidx.compose.ui.platform.ViewConfiguration) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v17_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v3_0 = v17_0.getConstructor();
            int v8_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v8_21);
            if (v9.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9.startReusableNode();
            if (!v9.getInserting()) {
                v9.useNode();
            } else {
                v9.createNode(v3_0);
            }
            v9.disableReusing();
            int v3_1 = androidx.compose.runtime.Updater.constructor-impl(v9);
            androidx.compose.runtime.Updater.set-impl(v3_1, v12_3, v17_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v3_1, v4_0, v17_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v3_1, v15_2, v17_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v3_1, v2_3, v17_0.getSetViewConfiguration());
            v9.enableReusing();
            v8_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9)), v9, Integer.valueOf(0));
            v9.startReplaceableGroup(2058660585);
            int v3_4 = v14_6.getCenterVertically();
            v9.startReplaceableGroup(693286680);
            int v3_5 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v11_12.getStart(), v3_4, v9, 48);
            v9.startReplaceableGroup(-1323940314);
            String v4_8 = ((androidx.compose.ui.unit.Density) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v5_6 = ((androidx.compose.ui.unit.LayoutDirection) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v8_3 = ((androidx.compose.ui.platform.ViewConfiguration) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_0 = v17_0.getConstructor();
            int v12_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_16);
            if (v9.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9.startReusableNode();
            if (!v9.getInserting()) {
                v9.useNode();
            } else {
                v9.createNode(v11_0);
            }
            v9.disableReusing();
            int v11_1 = androidx.compose.runtime.Updater.constructor-impl(v9);
            androidx.compose.runtime.Updater.set-impl(v11_1, v3_5, v17_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_1, v4_8, v17_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_1, v5_6, v17_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_1, v8_3, v17_0.getSetViewConfiguration());
            v9.enableReusing();
            v12_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9)), v9, Integer.valueOf(0));
            v9.startReplaceableGroup(2058660585);
            androidx.compose.runtime.Composer v27 = v9;
            androidx.compose.material3.TextKt.Text--4IGK_g("Stellar 服务", 0, v10_8.O3(), androidx.compose.ui.unit.TextUnitKt.getSp(16), 0, androidx.compose.ui.text.font.FontWeight.Companion.getBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v27, 200070, 0, 131026);
            v9 = v27;
            v9.endReplaceableGroup();
            v9.endNode();
            v9.endReplaceableGroup();
            v9.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_16, androidx.compose.ui.unit.Dp.constructor-impl(((float) 10))), v9, 6);
            if (!(p33 instanceof com.yunke.helper.stellar.StellarState$NotInstalled)) {
                if (!(p33 instanceof com.yunke.helper.stellar.StellarState$NotRunning)) {
                    if (!(p33 instanceof com.yunke.helper.stellar.StellarState$Unauthorized)) {
                        if (!(p33 instanceof com.yunke.helper.stellar.StellarState$Connected)) {
                            v9.startReplaceableGroup(102327748);
                            v9.endReplaceableGroup();
                        } else {
                            String v4_13;
                            v9.startReplaceableGroup(102327398);
                            if (!((com.yunke.helper.stellar.StellarState$Connected) p33).h()) {
                                v4_13 = "ADB";
                            } else {
                                v4_13 = "Root";
                            }
                            String v6_6 = new StringBuilder();
                            v6_6.append("已连接（");
                            v6_6.append(v4_13);
                            v6_6.append(" 模式）");
                            String v4_15 = v6_6.toString();
                            String v6_7 = ((com.yunke.helper.stellar.StellarState$Connected) p33).f();
                            float v2_20 = ((com.yunke.helper.stellar.StellarState$Connected) p33).g();
                            kotlin.jvm.functions.Function0 v7_3 = new StringBuilder();
                            v7_3.append("服务 UID: ");
                            v7_3.append(v6_7);
                            v7_3.append(" | API 版本: ");
                            v7_3.append(v2_20);
                            com.yunke.helper.stellar.screen.StellarHomeScreenKt.StatusText(v4_15, v7_3.toString(), v9, 0);
                            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_16, androidx.compose.ui.unit.Dp.constructor-impl(((float) 12))), v9, 6);
                            com.yunke.helper.compose.components.ButtonsKt.StartBtn("刷新状态", p35, 0, v9, (((v32 >> 3) & 112) | 6), 4);
                            v9.endReplaceableGroup();
                        }
                    } else {
                        v9.startReplaceableGroup(102327149);
                        com.yunke.helper.stellar.screen.StellarHomeScreenKt.StatusText("等待授权", "Stellar 服务已连接，需要授权本应用使用", v9, 54);
                        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_16, androidx.compose.ui.unit.Dp.constructor-impl(((float) 12))), v9, 6);
                        com.yunke.helper.compose.components.ButtonsKt.StartBtn("请求授权", p34, 0, v9, ((v32 & 112) | 6), 4);
                        v9.endReplaceableGroup();
                    }
                } else {
                    v9.startReplaceableGroup(102326888);
                    com.yunke.helper.stellar.screen.StellarHomeScreenKt.StatusText("服务未启动", "请先在管理器中通过 ADB 或 Root 启动 Stellar 服务，然后返回刷新", v9, 54);
                    androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_16, androidx.compose.ui.unit.Dp.constructor-impl(((float) 12))), v9, 6);
                    com.yunke.helper.compose.components.ButtonsKt.StartBtn("刷新状态", p35, 0, v9, (((v32 >> 3) & 112) | 6), 4);
                    v9.endReplaceableGroup();
                }
            } else {
                v9.startReplaceableGroup(102326632);
                com.yunke.helper.stellar.screen.StellarHomeScreenKt.StatusText("Stellar 管理器未安装", "特权功能需要先安装 Stellar 管理器", v9, 54);
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_16, androidx.compose.ui.unit.Dp.constructor-impl(((float) 12))), v9, 6);
                com.yunke.helper.compose.components.ButtonsKt.StartBtn("打开/安装管理器", p36, 0, v9, (((v32 >> 6) & 112) | 6), 4);
                v9.endReplaceableGroup();
            }
            v9.endReplaceableGroup();
            v9.endNode();
            v9.endReplaceableGroup();
            v9.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        String v6_17 = v9.endRestartGroup();
        if (v6_17 != null) {
            v6_17.updateScope(new com.yunke.helper.stellar.screen.StellarHomeScreenKt$g(p33, p34, p35, p36, p38));
            return;
        } else {
            return;
        }
    }

    private static final void StatusText(String p30, String p31, androidx.compose.runtime.Composer p32, int p33)
    {
        int v4_3;
        String v3_2 = p32.startRestartGroup(-2116390597);
        if ((p33 & 14) != 0) {
            v4_3 = p33;
        } else {
            int v4_2;
            if (!v3_2.changed(p30)) {
                v4_2 = 2;
            } else {
                v4_2 = 4;
            }
            v4_3 = (p33 | v4_2);
        }
        if ((p33 & 112) == 0) {
            int v6_2;
            if (!v3_2.changed(p31)) {
                v6_2 = 16;
            } else {
                v6_2 = 32;
            }
            v4_3 |= v6_2;
        }
        if (((v4_3 & 91) == 18) && (v3_2.getSkipping())) {
            v3_2.skipToGroupEnd();
            String v0_1 = p31;
            androidx.compose.runtime.Composer v21 = v3_2;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2116390597, v4_3, -1, "com.yunke.helper.stellar.screen.StatusText (StellarHomeScreen.kt:160)");
            }
            com.yunke.helper.compose.theme.AppColors v25 = com.yunke.helper.compose.theme.AppColors.a;
            v21 = v3_2;
            int v27 = v4_3;
            androidx.compose.material3.TextKt.Text--4IGK_g(p30, 0, v25.O3(), androidx.compose.ui.unit.TextUnitKt.getSp(15), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v21, ((v4_3 & 14) | 3456), 0, 131058);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.ui.Modifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4))), v21, 6);
            v0_1 = p31;
            androidx.compose.material3.TextKt.Text--4IGK_g(p31, 0, v25.J3(), androidx.compose.ui.unit.TextUnitKt.getSp(13), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v21, (((v27 >> 3) & 14) | 3456), 0, 131058);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v1_4 = v21.endRestartGroup();
        if (v1_4 != null) {
            v1_4.updateScope(new com.yunke.helper.stellar.screen.StellarHomeScreenKt$h(p30, v0_1, p33));
            return;
        } else {
            return;
        }
    }

    public static final void StellarHomeScreen(com.yunke.helper.stellar.StellarViewModel p31, kotlin.jvm.functions.Function1 p32, kotlin.jvm.functions.Function0 p33, kotlin.jvm.functions.Function0 p34, kotlin.jvm.functions.Function0 p35, kotlin.jvm.functions.Function0 p36, androidx.compose.ui.Modifier p37, androidx.compose.runtime.Composer p38, int p39, int p40)
    {
        androidx.compose.ui.Modifier v7;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "viewModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "onShowToast");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "onOpenManager");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p34, "onRequestPermission");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "onRefresh");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "onExecute");
        androidx.compose.runtime.Composer v13_1 = p38.startRestartGroup(916912811);
        if ((p40 & 64) == 0) {
            v7 = p37;
        } else {
            v7 = androidx.compose.ui.Modifier.Companion;
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(916912811, p39, -1, "com.yunke.helper.stellar.screen.StellarHomeScreen (StellarHomeScreen.kt:45)");
        }
        com.yunke.helper.stellar.screen.StellarHomeScreenKt$n v0_20 = androidx.compose.runtime.SnapshotStateKt.collectAsState(p31.h(), 0, v13_1, 8, 1);
        int v15_1 = androidx.compose.runtime.SnapshotStateKt.collectAsState(p31.e(), 0, v13_1, 8, 1);
        androidx.compose.runtime.State v16 = androidx.compose.runtime.SnapshotStateKt.collectAsState(p31.g(), 0, v13_1, 8, 1);
        androidx.compose.runtime.State v17 = androidx.compose.runtime.SnapshotStateKt.collectAsState(p31.f(), 0, v13_1, 8, 1);
        kotlin.jvm.functions.Function0 v4_4 = androidx.compose.runtime.SnapshotStateKt.collectAsState(p31.i(), 0, v13_1, 8, 1);
        androidx.compose.runtime.EffectsKt.LaunchedEffect(com.yunke.helper.stellar.screen.StellarHomeScreenKt.StellarHomeScreen$lambda$4(v4_4), new com.yunke.helper.stellar.screen.StellarHomeScreenKt$i(v4_4, p32, p31, 0), v13_1, 64);
        kotlin.jvm.functions.Function0 v5_4 = ((float) 15);
        kotlin.jvm.functions.Function0 v4_9 = androidx.compose.foundation.layout.WindowInsetsPadding_androidKt.imePadding(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v7, 0, 1, 0), com.yunke.helper.compose.theme.AppColors.a.E0(), 0, 2, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v13_1, 0, 1), 0, 0, 0, 14, 0), androidx.compose.ui.unit.Dp.constructor-impl(v5_4), androidx.compose.ui.unit.Dp.constructor-impl(v5_4)));
        kotlin.jvm.functions.Function0 v5_6 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 15)));
        v13_1.startReplaceableGroup(-483455358);
        kotlin.jvm.functions.Function0 v5_0 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v5_6, androidx.compose.ui.Alignment.Companion.getStart(), v13_1, 6);
        v13_1.startReplaceableGroup(-1323940314);
        int v9_5 = ((androidx.compose.ui.unit.Density) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        androidx.compose.runtime.Composer v14_3 = ((androidx.compose.ui.unit.LayoutDirection) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        kotlin.jvm.functions.Function0 v3_2 = ((androidx.compose.ui.platform.ViewConfiguration) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.ui.node.ComposeUiNode$Companion v18_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
        androidx.compose.runtime.State v38_1 = v0_20;
        com.yunke.helper.stellar.screen.StellarHomeScreenKt$n v0_1 = v18_0.getConstructor();
        kotlin.jvm.functions.Function0 v4_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_9);
        if (v13_1.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v13_1.startReusableNode();
        if (!v13_1.getInserting()) {
            v13_1.useNode();
        } else {
            v13_1.createNode(v0_1);
        }
        v13_1.disableReusing();
        com.yunke.helper.stellar.screen.StellarHomeScreenKt$n v0_3 = androidx.compose.runtime.Updater.constructor-impl(v13_1);
        androidx.compose.runtime.Updater.set-impl(v0_3, v5_0, v18_0.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v0_3, v9_5, v18_0.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v0_3, v14_3, v18_0.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v0_3, v3_2, v18_0.getSetViewConfiguration());
        v13_1.enableReusing();
        v4_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_1)), v13_1, Integer.valueOf(0));
        v13_1.startReplaceableGroup(2058660585);
        com.yunke.helper.stellar.screen.StellarHomeScreenKt.StatusCard(com.yunke.helper.stellar.screen.StellarHomeScreenKt.StellarHomeScreen$lambda$0(v38_1), p34, p35, p33, v13_1, (((p39 >> 6) & 1008) | ((p39 << 3) & 7168)));
        v13_1.startReplaceableGroup(-886433868);
        if ((com.yunke.helper.stellar.screen.StellarHomeScreenKt.StellarHomeScreen$lambda$0(v38_1) instanceof com.yunke.helper.stellar.StellarState$Connected)) {
            com.yunke.helper.stellar.screen.StellarHomeScreenKt.FreezerDebugSection(com.yunke.helper.stellar.screen.StellarHomeScreenKt.StellarHomeScreen$lambda$3(v17), new com.yunke.helper.stellar.screen.StellarHomeScreenKt$j(p31), new com.yunke.helper.stellar.screen.StellarHomeScreenKt$k(p31), new com.yunke.helper.stellar.screen.StellarHomeScreenKt$l(p31), v13_1, 0);
            androidx.compose.runtime.Composer v14_6 = v13_1;
            com.yunke.helper.stellar.screen.StellarHomeScreenKt.CommandSection(com.yunke.helper.stellar.screen.StellarHomeScreenKt.StellarHomeScreen$lambda$1(v15_1), new com.yunke.helper.stellar.screen.StellarHomeScreenKt$m(p31), com.yunke.helper.stellar.screen.StellarHomeScreenKt.StellarHomeScreen$lambda$2(v16), com.yunke.helper.stellar.screen.StellarHomeScreenKt.StellarHomeScreen$lambda$3(v17), p36, v14_6, ((p39 >> 3) & 57344));
            v13_1 = v14_6;
        }
        v13_1.endReplaceableGroup();
        v13_1.endReplaceableGroup();
        v13_1.endNode();
        v13_1.endReplaceableGroup();
        v13_1.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v10_5 = v13_1.endRestartGroup();
        if (v10_5 != null) {
            v10_5.updateScope(new com.yunke.helper.stellar.screen.StellarHomeScreenKt$n(p31, p32, p33, p34, p35, p36, v7, p39, p40));
            return;
        } else {
            return;
        }
    }

    private static final com.yunke.helper.stellar.StellarState StellarHomeScreen$lambda$0(androidx.compose.runtime.State p0)
    {
        return ((com.yunke.helper.stellar.StellarState) p0.getValue());
    }

    private static final String StellarHomeScreen$lambda$1(androidx.compose.runtime.State p0)
    {
        return ((String) p0.getValue());
    }

    private static final String StellarHomeScreen$lambda$2(androidx.compose.runtime.State p0)
    {
        return ((String) p0.getValue());
    }

    private static final boolean StellarHomeScreen$lambda$3(androidx.compose.runtime.State p0)
    {
        return ((Boolean) p0.getValue()).booleanValue();
    }

    private static final String StellarHomeScreen$lambda$4(androidx.compose.runtime.State p0)
    {
        return ((String) p0.getValue());
    }

    private static final void StellarHomeScreenPreview(androidx.compose.runtime.Composer p4, int p5)
    {
        androidx.compose.runtime.ScopeUpdateScope v4_1 = p4.startRestartGroup(-1260118342);
        if ((p5 == 0) && (v4_1.getSkipping())) {
            v4_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1260118342, p5, -1, "com.yunke.helper.stellar.screen.StellarHomeScreenPreview (StellarHomeScreen.kt:280)");
            }
            com.yunke.helper.compose.theme.M3ThemeKt.WxzM3Theme(0, com.yunke.helper.stellar.screen.ComposableSingletons$StellarHomeScreenKt.INSTANCE.getLambda-1$ui_yxz_dRelease(), v4_1, 48, 1);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v4_2 = v4_1.endRestartGroup();
        if (v4_2 != null) {
            v4_2.updateScope(new com.yunke.helper.stellar.screen.StellarHomeScreenKt$o(p5));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$CommandSection(String p0, kotlin.jvm.functions.Function1 p1, String p2, boolean p3, kotlin.jvm.functions.Function0 p4, androidx.compose.runtime.Composer p5, int p6)
    {
        com.yunke.helper.stellar.screen.StellarHomeScreenKt.CommandSection(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final synthetic void access$FreezerDebugSection(boolean p0, kotlin.jvm.functions.Function0 p1, kotlin.jvm.functions.Function0 p2, kotlin.jvm.functions.Function0 p3, androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.stellar.screen.StellarHomeScreenKt.FreezerDebugSection(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$StatusCard(com.yunke.helper.stellar.StellarState p0, kotlin.jvm.functions.Function0 p1, kotlin.jvm.functions.Function0 p2, kotlin.jvm.functions.Function0 p3, androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.stellar.screen.StellarHomeScreenKt.StatusCard(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$StatusText(String p0, String p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.stellar.screen.StellarHomeScreenKt.StatusText(p0, p1, p2, p3);
        return;
    }

    public static final synthetic String access$StellarHomeScreen$lambda$4(androidx.compose.runtime.State p0)
    {
        return com.yunke.helper.stellar.screen.StellarHomeScreenKt.StellarHomeScreen$lambda$4(p0);
    }

    public static final synthetic void access$StellarHomeScreenPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.stellar.screen.StellarHomeScreenKt.StellarHomeScreenPreview(p0, p1);
        return;
    }
}
